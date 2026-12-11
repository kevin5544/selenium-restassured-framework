package kevin.example.api.clients;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import kevin.example.api.models.LoginRequest;

import static io.restassured.RestAssured.given;
public class AuthClient {
    private final RequestSpecification spec;
    public AuthClient(RequestSpecification spec){
        this.spec = spec;
    }

    @Step("POST /auth/login con usuario '{usuario}'")
    public Response login(String usuario, String password){
        return given().spec(spec)
                .body(new LoginRequest(usuario,password))
                .when()
                .post("/auth/login");
    }

    @Step("Obtener token de '{usuario}'")
    public String getToken(String usuario, String password){
        return login(usuario, password)
                .then().statusCode(200)
                .extract().path("accessToken");

    }
    @Step("GET /auth/me")
    public Response myProfile(String token){
        return given().spec(spec)
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/auth/me");
    }

    @Step("GET /auth/me sin token")
    public Response myProfileWithoutToken(){
        return given().spec(spec)
                .when()
                .get("/auth/me");
    }
}
