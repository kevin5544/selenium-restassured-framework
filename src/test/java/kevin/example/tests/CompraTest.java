package kevin.example.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import kevin.example.base.BaseTest;
import kevin.example.config.ConfigReader;
import kevin.example.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class CompraTest extends BaseTest {
    @Test(groups = {"smoke", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Compra de dos productos de punta a punta, validando carrito y total")
    public void checkoutTwoProducts(){
        InventoryPage inventory = openLogin()
                .loginComo(ConfigReader.get("user.standard"), ConfigReader.get("password"))
                .addToCart("Sauce Labs Backpack")
                .addToCart("Sauce Labs Bike Light");
        Assert.assertEquals(inventory.getCountInCart(), 2);

        CartPage cart = inventory.goToCart();
        Assert.assertTrue(cart.getUrl().contains("cart.html"));
        Assert.assertEquals(cart.getProducts(), List.of("Sauce Labs Backpack", "Sauce Labs Bike Light"));

        CheckoutOverviewPage resume = cart.goToCheckout()
                .fillInfo("Kevin", "Alatorre", "54960");
        Assert.assertEquals(resume.getTotal(), "Total: $43.18");

        CheckoutCompletePage confirm = resume.finishCheckoutPayment();
        Assert.assertEquals(confirm.getTextCheckoutPaymentFinished(), "Thank you for your order!");
    }
}