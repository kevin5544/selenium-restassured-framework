package kevin.example.pages;

import io.qameta.allure.Step;
import kevin.example.base.BasePage;
import org.openqa.selenium.By;

public class CheckoutCompletePage extends BasePage {
    private final By title = By.cssSelector("[data-test='title']");
    private final By checkoutPaymentText = By.cssSelector("[data-test='complete-header']");

    //metodo para obtener el titulo
    @Step("obtener el titulo de la pagina de pago")
    public String getTitle(){
        return getText(title);
    }

    @Step("Obtener el titulo de compra finalizada de la pagina de pago completo")
    public String getTextCheckoutPaymentFinished(){
        return getText(checkoutPaymentText);
    }

}
