package kevin.example.pages;

import io.qameta.allure.Step;
import kevin.example.base.BasePage;
import org.openqa.selenium.By;

public class InventoryPage extends BasePage {
    private final By title = By.cssSelector("[data-test='title']");
    private final By iconCart = By.cssSelector("[data-test='shopping-cart-link']");    // ✅
    private final By countCart = By.cssSelector("[data-test='shopping-cart-badge']");

    @Step("Agregar al carrito: {producto}")
    private By botonAgregar(String producto){
        return By.xpath("//div[@data-test='inventory-item-name' and text()='"
                + producto + "']" + "/ancestor::div[@data-test='inventory-item']//button");
    }

    //metodo para obtener el titulo
    @Step("Obtener el titulo")
    public String getTitle(){
        return getText(title);
    }

    //metodo para anadir al carrito
    @Step("Anadir un producto al carrito")
    public InventoryPage addToCart(String producto){
        click(botonAgregar(producto));
        return this;
    }

    //metodo para obtener el contador del carrito
    @Step("Obtener el contador en el carrito")
    public int getCountInCart(){
        return Integer.parseInt(getText(countCart));
    }

    //metodo para ir a la compra
    @Step("Ir al carrito")
    public CartPage goToCart(){
        click(iconCart);
        return new CartPage();
    }
}
