package tests;

import models.clubs.ClubModel;
import models.clubs.ClubReviewListModel;
import models.clubs.ClubReviewModel;
import models.login.LoginBodyModel;
import models.login.SuccessfulLoginResponseModel;
import models.registration.RegistrationBodyModel;
import models.registration.SuccessfulRegistrationResponseModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import testdata.ClubsTestData;

public class ReviewUiTests extends TestBase {

    String username;
    String password;

    @BeforeEach
    public void prepareTestData() {

        username = faker.name().firstName() + System.currentTimeMillis();
        password = "12345";
    }

    @Test
    @DisplayName("Отзыв, созданный через API, отображается на странице клуба")
    public void reviewCreatedViaApiIsVisibleOnClubPageTest() {

        SuccessfulRegistrationResponseModel registrationResponse =
                api.registrationApiClient.registerUser(new RegistrationBodyModel(username, password));

        SuccessfulLoginResponseModel loginResponse = api.loginApiClient.loginUser(new LoginBodyModel(username, password));
        String accessToken = loginResponse.access();

        ClubModel club = api.clubs.createRandomClub(accessToken);

        models.clubs.ClubReviewWriteBodyModel body = ClubsTestData.randomClubReviewBody(club.id());
        api.clubs.createClubReview(body, accessToken);

        putAuthToLocalStorage(registrationResponse, loginResponse);

        String snippet = body.review().length() > 120 ? body.review().substring(0, 120) : body.review();

        clubPage.openPageById(club.id().toString())
                .checkVisible()
                .checkReviewSnippetVisible(snippet);
    }

    @Test
    @DisplayName("Успешная проверка удаление отзыва DELETE /clubs/reviews/{id}/")
    public void successfulCheckDeleteClubReviewTest() {

        SuccessfulRegistrationResponseModel registrationResponse =
                api.registrationApiClient.registerUser(new RegistrationBodyModel(username, password));

        SuccessfulLoginResponseModel loginResponse = api.loginApiClient.loginUser(new LoginBodyModel(username, password));
        String accessToken = loginResponse.access();

        ClubModel club = api.clubs.createRandomClub(accessToken);

        models.clubs.ClubReviewWriteBodyModel body = ClubsTestData.randomClubReviewBody(club.id());

        ClubReviewModel review = api.clubs.createClubReview(body, accessToken);

        api.clubs.deleteClubReview(review.id(), accessToken);

        putAuthToLocalStorage(registrationResponse, loginResponse);

        clubPage.openPageById(club.id().toString())
                .checkEmptyReviewsMessage();

    }

    @Test
    @DisplayName("Отображение списка отзывов о клубе GET /clubs/reviews/")
    public void reviewsListDisplayOnClubPageNewUserTest() {

        SuccessfulRegistrationResponseModel registrationResponse =
                api.registrationApiClient.registerUser(new RegistrationBodyModel(username, password));

        SuccessfulLoginResponseModel loginResponse = api.loginApiClient.loginUser(new LoginBodyModel(username, password));
        String accessToken = loginResponse.access();

        ClubModel club = api.clubs.createRandomClub(accessToken);

        models.clubs.ClubReviewWriteBodyModel body = ClubsTestData.randomClubReviewBody(club.id());
        api.clubs.createClubReview(body, accessToken);

        putAuthToLocalStorage(registrationResponse, loginResponse);

        clubPage.openPageById(club.id().toString())
                .checkReviewSnippetVisible(body.review());
    }

    @Test
    @DisplayName("Просмотр списка отзывов под существующим пользователем")
    public void reviewsListDisplayOnClubPageOldUserTest() {
        username = "MashaMasha26";
        password = "MashaMasha2026";

        SuccessfulLoginResponseModel loginResponse = api.loginApiClient.loginUser(new LoginBodyModel(username, password));
        String accessToken = loginResponse.access();

        ClubReviewListModel getClubReviewList = api.clubs.getClubReviewList(2, 1, 10, accessToken);

        String expectedText = getClubReviewList.results().get(0).review();

        clubPage.openPageById("2")
                .checkReviewSnippetVisible(expectedText);
    }
}

