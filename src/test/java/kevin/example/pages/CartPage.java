package kevin.example.pages;

import io.qameta.allure.Step;
import kevin.example.base.BasePage;
import org.openqa.selenium.By;

import java.util.List;

public class CartPage extends BasePage {
    private final By productNames = By.cssSelector("[data-test='inventory-item-name']");
    private final By buttonCheckout = By.id("checkout");

    //Metodo para obtener los productos
    @Step("Obtener los nombres productos existentes")
    public List<String> getProducts(){
        return getTexts(productNames);
    }

    //Metodo para ir a la compra
    @Step("Ir a la pagina de compra")
    public CheckoutInfoPage goToCheckout(){
        click(buttonCheckout);
        return new CheckoutInfoPage();
    }
}
