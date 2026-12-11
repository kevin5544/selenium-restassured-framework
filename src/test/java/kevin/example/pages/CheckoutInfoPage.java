package kevin.example.pages;

import io.qameta.allure.Step;
import kevin.example.base.BasePage;
import org.openqa.selenium.By;

public class CheckoutInfoPage extends BasePage {
    private final By inputName = By.id("first-name");
    private final By inputLastName = By.id("last-name");
    private final By inputCodigoPostal = By.id("postal-code");
    private final By buttonContinue = By.id("continue");

    @Step("Llenar la informacion personal antes del pago")
    public CheckoutOverviewPage fillInfo(String name, String lastName, String codigoPostal){
        write(inputName, name);
        write(inputLastName, lastName);
        write(inputCodigoPostal, codigoPostal);
        click(buttonContinue);
        return new CheckoutOverviewPage();
    }
}
