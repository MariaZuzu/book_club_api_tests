package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import models.clubs.ClubModel;
import models.clubs.CreateClubBodyModel;
import models.login.LoginBodyModel;
import models.login.SuccessfulLoginResponseModel;
import models.registration.RegistrationBodyModel;
import models.registration.SuccessfulRegistrationResponseModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.qameta.allure.Allure.step;
import static org.assertj.core.api.Assertions.assertThat;

@Feature("Клубы")
public class ClubTests extends TestBase {

    String username;
    String password;

    @BeforeEach
    public void prepareTestData() {
        username = faker.name().firstName();
        password = "12345";
    }

    @Test
    @Description("Регистрация и логин через API, создание клуба, имитация сессии в localStorage, переход на страницу клуба. " +
            "Ожидается: при попытке выйти из клуба как владелец показывается ошибка «Не удалось покинуть клуб».")
    @DisplayName("[API] Владелец клуба не может покинуть клуб")
    @Severity(SeverityLevel.CRITICAL)
    public void cantLeaveClubAsOwnerTest(){
        SuccessfulLoginResponseModel loginResponse = clubPage.openBlankPageWithNewUser();
        String accessToken = loginResponse.access();

        ClubModel createdClub = api.clubs.createRandomClub(accessToken);
        String clubId = createdClub.id().toString();

        clubPage.openPageById(clubId)
                .pressLeaveClubButton()
                .assertOwnerCannotLeaveClub();
    }

    @Test
    @Disabled("Требуются расширения @WithNewUser / @WithNewClub; без них страница и сессия не подготовлены.")
    @Description("Проверка UI при уже подготовленной странице клуба (данные задаются расширениями JUnit). " +
            "После подтверждения выхода отображается сообщение о невозможности покинуть клуб.")
    @DisplayName("[API] Владелец клуба не может покинуть клуб (расширения JUnit)")
    @Severity(SeverityLevel.NORMAL)

    public void cantLeaveClubAsOwnerTest_with_extensions (){
        clubPage.assertOwnerCannotLeaveClub();
    }

    @Test
    @Description("После регистрации пользователя и получения access-токена вызывается POST создания клуба. " +
            "Ответ сравнивается с отправленными полями; владелец клуба совпадает с id пользователя.")
    @DisplayName("[API] Создание клуба")
    @Severity(SeverityLevel.CRITICAL)
    public void createClubByApiTest() {
        String bookTitle = "API Club " + faker.book().title();
        String bookAuthors = faker.book().author();
        Integer publicationYear = 2020;
        String description = faker.lorem().sentence();
        String telegramChatLink = "https://t.me/qa_guru_" + faker.internet().uuid();

        RegistrationBodyModel registrationData = new RegistrationBodyModel(username, password);
        SuccessfulRegistrationResponseModel registrationResponse = api.registrationApiClient.registerUser(registrationData);

        LoginBodyModel loginData = new LoginBodyModel(username, password);
        SuccessfulLoginResponseModel loginResponse = api.loginApiClient.loginUser(loginData);

        String accessToken = loginResponse.access();

        CreateClubBodyModel createClubBody = new CreateClubBodyModel(
                bookTitle,
                bookAuthors,
                publicationYear,
                description,
                telegramChatLink
        );

        ClubModel createdClub = api.clubs.createClub(accessToken, createClubBody);

        step("Проверка, что bookTitle совпадает с отправленным", () ->
        assertThat(createdClub.bookTitle()).isEqualTo(bookTitle));
        step("Проверка, что bookAuthors совпадает с отправленным", () ->
        assertThat(createdClub.bookAuthors()).isEqualTo(bookAuthors));
        step("Проверка, что publicationYear совпадает с отправленным", () ->
        assertThat(createdClub.publicationYear()).isEqualTo(publicationYear));
        step("Проверка, что description совпадает с отправленным", () ->
        assertThat(createdClub.description()).isEqualTo(description));
        step("Проверка, что telegramChatLink совпадает с отправленным", () ->
        assertThat(createdClub.telegramChatLink()).isEqualTo(telegramChatLink));
        step("Проверка, что владелец клуба совпадает с id зарегистрированного пользователя", () ->
        assertThat(createdClub.owner()).isEqualTo(registrationResponse.id()));
    }

}
