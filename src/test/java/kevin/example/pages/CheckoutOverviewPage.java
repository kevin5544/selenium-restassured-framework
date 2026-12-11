package kevin.example.pages;

import io.qameta.allure.Step;
import kevin.example.base.BasePage;
import org.openqa.selenium.By;

public class CheckoutOverviewPage extends BasePage {
    private final By total = By.cssSelector("[data-test='total-label']");
    private final By title = By.cssSelector("[data-test='title']");
    private final By titlePaymentInfo = By.cssSelector("[data-test='payment-info-label']");
    private final By buttonFinish = By.id("finish");

    //metodo para obtener el titulo
    @Step("Obtener el titulo")
    public String getTitle(){
        return getText(title);
    }
    @Step("Obtener el titulo de la informacion de pago")
    public String getTitlePaymentInfo(){
        return getText(titlePaymentInfo);
    }

    @Step("Obtener la cantidad total de la compra")
    public String getTotal(){
        return getText(total);
    }

    @Step("Confirmar la compra")
    public CheckoutCompletePage finishCheckoutPayment(){
        click(buttonFinish);
        return new CheckoutCompletePage();
    }

}
