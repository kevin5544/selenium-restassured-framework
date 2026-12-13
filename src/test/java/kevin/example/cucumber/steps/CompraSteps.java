package kevin.example.cucumber.steps;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import kevin.example.pages.CartPage;
import kevin.example.pages.CheckoutCompletePage;
import kevin.example.pages.CheckoutOverviewPage;
import kevin.example.pages.InventoryPage;
import org.testng.Assert;

import java.util.List;

public class CompraSteps {

    private List<String> productsAdded;

    @Cuando("agrego al carrito los productos:")
    public void addToCart(List<String> productos) {
        InventoryPage inventory = new InventoryPage();
        for (String producto : productos) {
            inventory.addToCart(producto);
        }
        productsAdded = productos;
    }

    @Entonces("el contador del carrito muestra {int}")
    public void verifyCountInCart(int countExpected) {
        Assert.assertEquals(new InventoryPage().getCountInCart(), countExpected);
    }

    @Cuando("voy al carrito")
    public void goToCart() {
        new InventoryPage().goToCart();
    }

    @Entonces("veo los productos que agregué")
    public void verifyProducts() {
        Assert.assertEquals(new CartPage().getProducts(), productsAdded);
    }

    @Cuando("completo mis datos con nombre {string}, apellido {string} y código postal {string}")
    public void fillInfo(String name, String lastName, String codigoPostal) {
        new CartPage().goToCheckout().fillInfo(name, lastName, codigoPostal);
    }

    @Entonces("el total es {string}")
    public void verifyTotal(String totalExpected) {
        Assert.assertEquals(new CheckoutOverviewPage().getTotal(), totalExpected);
    }

    @Cuando("finalizo la compra")
    public void finishCheckoutPayment() {
        new CheckoutOverviewPage().finishCheckoutPayment();
    }

    @Entonces("veo el mensaje {string}")
    public void verifyTextCheckoutPaymentFinished(String messageExpected) {
        Assert.assertEquals(new CheckoutCompletePage().getTextCheckoutPaymentFinished(), messageExpected);
    }
}