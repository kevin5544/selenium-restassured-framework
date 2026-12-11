package kevin.example.api.clients;

import io.opentelemetry.api.trace.StatusCode;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import kevin.example.api.models.Product;

import static io.restassured.RestAssured.given;
public class ProductClient {
    private final RequestSpecification spec;

    public ProductClient(RequestSpecification spec){
        this.spec = spec;
    }
    @Step("GET /products/{id}")
    public Response getProductId(int id){
        return given().spec(spec)
                .pathParam("id",id)
                .when()
                .get("/products/{id}");
    }

    @Step("GET /products/category/{categoria} (limit limite}")
    public Response getByCategory(String category, int limit){
        return given().spec(spec)
                .pathParam("categoria",category)
                .queryParam("limit",limit)
                .when()
                .get("/products/category/{categoria}");

    }
    @Step("POST /products/add")
    public Response createProduct(Product producto){
        return given().spec(spec)
                .body(producto)
                .when()
                .post("/products/add");
    }
}
