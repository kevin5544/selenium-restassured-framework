package kevin.example.api.base;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import kevin.example.config.ConfigReader;

public class BaseApiTest {

    protected static final RequestSpecification spec = new RequestSpecBuilder()
            .setBaseUri(ConfigReader.get("apiBaseUrl"))
            .setContentType(ContentType.JSON)
            .setAccept(ContentType.JSON)
            .addFilter(new AllureRestAssured())
            .log(LogDetail.URI)
            .build();
}
