package api;

public class ApiClient {

    public final RegistrationApiClient registrationApiClient = new RegistrationApiClient();
    public final LoginApiClient loginApiClient = new LoginApiClient();
    public final ClubsApiClient clubs = new ClubsApiClient();


    public RegistrationApiClient registration() {
        return registrationApiClient;
    }

    public LoginApiClient login() {
        return loginApiClient;
    }

}