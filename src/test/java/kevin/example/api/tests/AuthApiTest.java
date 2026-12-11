package kevin.example.api.tests;

import io.restassured.response.Response;
import kevin.example.api.base.BaseApiTest;
import kevin.example.api.clients.AuthClient;
import kevin.example.config.ConfigReader;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.emptyOrNullString;

public class AuthApiTest extends BaseApiTest {
    private final AuthClient auth = new AuthClient(spec);

    @Test(groups = {"api","smoke","regression"})
    public void loginSuccessfullReturnToken(){
        auth.login(ConfigReader.get("api.user"), ConfigReader.get("api.password"))
                .then()
                .statusCode(200)
                .time(lessThan(5000L))
                .body("username", equalTo(ConfigReader.get("api.user")))
                .body("accessToken", not(emptyOrNullString()));
    }

    @Test(groups = {"api", "regression"})
    public void loginWithPasswordIncorrectReturn400(){
        auth.login(ConfigReader.get("api.user"), "password_mala")
                .then()
                .statusCode(400)
                .body("message",equalTo("Invalid credentials"));
    }

    @Test(groups = {"api", "regression"})
    public void profileWithTokenReturnUser(){
        String token = auth.getToken(ConfigReader.get("api.user"),ConfigReader.get("api.password"));
        Response perfil = auth.myProfile(token);
        perfil.then()
                .statusCode(200)
                .body("username",equalTo(ConfigReader.get("api.user")));
    }
    @Test(groups = {"api", "regression"})
    public void profileWithoutTokenReturn401(){
        auth.myProfileWithoutToken()
                .then()
                .statusCode(401)
                .body("message",equalTo("Access Token is required"));
    }
}
