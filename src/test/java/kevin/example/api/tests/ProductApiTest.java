package kevin.example.api.tests;

import kevin.example.api.base.BaseApiTest;
import kevin.example.api.clients.ProductClient;
import kevin.example.api.models.Product;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.math.BigDecimal;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.notNullValue;


public class ProductApiTest extends BaseApiTest {
    private final ProductClient products = new ProductClient(spec);

    @Test(groups = {"api", "smoke", "regression"})
    public void getProductById(){
        Product product = products.getProductId(1)
                .then()
                .statusCode(200)
                .extract().as(Product.class);

        Assert.assertEquals(product.id(),1);
        Assert.assertEquals(product.title(), "Essence Mascara Lash Princess");
        Assert.assertEquals(product.price(), new BigDecimal("9.99"));
    }

    @Test(groups = {"api", "regression"})
    public void productInexistenteReturn404(){
        products.getProductId(9999)
                .then()
                .statusCode(404)
                .body("message", containsString("not found"));
    }

    @Test(groups = {"api","regression"})
    public void filtrarPorCategoriaRespetaElLimite() {
        products.getByCategory("smartphones", 3)
                .then()
                .statusCode(200)
                .body("products", hasSize(3))
                .body("products.category", everyItem(equalTo("smartphones")))
                .body("limit", equalTo(3));
    }

    @Test(groups = {"api","regression"})
    public void createProductReturnTheSameProduct(){
        Product nuevo = new Product(null, "Tarjeta de debito", "finanzas", new BigDecimal("0.00"),10);

        products.createProduct(nuevo)
                .then()
                .statusCode(201)
                .body("id",notNullValue())
                .body("title",equalTo("Tarjeta de debito"))
                .body("stock", equalTo(10));
    }



}
