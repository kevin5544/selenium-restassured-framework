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

    private List<String> productosAgregados;

    @Cuando("agrego al carrito los productos:")
    public void agregarProductos(List<String> productos) {
        InventoryPage inventory = new InventoryPage();
        for (String producto : productos) {
            inventory.addToCart(producto);
        }
        productosAgregados = productos;
    }

    @Entonces("el contador del carrito muestra {int}")
    public void contadorCarrito(int esperado) {
        Assert.assertEquals(new InventoryPage().getCountInCart(), esperado);
    }

    @Cuando("voy al carrito")
    public void irAlCarrito() {
        new InventoryPage().goToCart();
    }

    @Entonces("veo los productos que agregué")
    public void veoProductosAgregados() {
        Assert.assertEquals(new CartPage().getProducts(), productosAgregados);
    }

    @Cuando("completo mis datos con nombre {string}, apellido {string} y código postal {string}")
    public void completarDatos(String nombre, String apellido, String codigoPostal) {
        new CartPage().goToCheckout().fillInfo(nombre, apellido, codigoPostal);
    }

    @Entonces("el total es {string}")
    public void validarTotal(String total) {
        Assert.assertEquals(new CheckoutOverviewPage().getTotal(), total);
    }

    @Cuando("finalizo la compra")
    public void finalizarCompra() {
        new CheckoutOverviewPage().finishCheckoutPayment();
    }

    @Entonces("veo el mensaje {string}")
    public void veoMensajeFinal(String mensaje) {
        Assert.assertEquals(new CheckoutCompletePage().getTextCheckoutPaymentFinished(), mensaje);
    }
}