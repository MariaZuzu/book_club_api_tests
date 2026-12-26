package tests;

import api.ApiClient;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import io.restassured.RestAssured;
import models.localstorage.LocalStorageAuthRequestBody;
import models.localstorage.UserData;
import models.login.SuccessfulLoginResponseModel;
import models.registration.SuccessfulRegistrationResponseModel;
import net.datafaker.Faker;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import pages.ClubPage;
import pages.LoginPage;

import static com.codeborne.selenide.Selenide.*;

public class TestBase {

    Faker faker = new Faker();
    protected static final ApiClient api = new ApiClient();

    ClubPage clubPage = new ClubPage();

    @BeforeAll
    public static void setUp() {
        RestAssured.baseURI = "https://book-club.qa.guru";
        RestAssured.basePath = "/api/v1";
        Configuration.browser = System.getProperty("browser", "chrome");
        Configuration.browserVersion = System.getProperty("browserVersion", "160.0");
        Configuration.browserSize = System.getProperty("browserSize", "1920x1080");
        Configuration.baseUrl = System.getProperty("baseUrl", "https://book-club.qa.guru");
        Configuration.remote = System.getProperty("remote");
        Configuration.timeout = 10000;
    }

    @BeforeEach
    void addListener() {
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide());
    }

    @AfterEach
    void addAttachments() {
        if (webdriver().driver().hasWebDriverStarted()) {
            closeWebDriver();
        }
    }

    protected void putAuthToLocalStorage(
            SuccessfulRegistrationResponseModel registrationResponse,
            SuccessfulLoginResponseModel loginResponse
    ) {
        open("/favicon.ico");

        UserData userData = new UserData(
                registrationResponse.id(),
                registrationResponse.username(),
                registrationResponse.firstName(),
                registrationResponse.lastName(),
                registrationResponse.email(),
                registrationResponse.remoteAddr()
        );
        LocalStorageAuthRequestBody authBody = new LocalStorageAuthRequestBody(
                userData,
                loginResponse.access(),
                loginResponse.refresh(),
                true
        );
        Selenide.localStorage().setItem("book_club_auth", authBody.toJson());
    }
}
