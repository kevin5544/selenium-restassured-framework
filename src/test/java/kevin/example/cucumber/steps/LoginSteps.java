package kevin.example.cucumber.steps;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import kevin.example.config.ConfigReader;
import kevin.example.driver.DriverFactory;
import kevin.example.pages.InventoryPage;
import kevin.example.pages.LoginPage;
import org.testng.Assert;

public class LoginSteps {

    @Dado("que estoy en la página de login")
    public void openLogin() {
        DriverFactory.getDriver().get(ConfigReader.get("baseUrl"));
    }

    @Dado("que inicié sesión como {string}")
    public void loginComo(String usuario) {
        openLogin();
        new LoginPage().loginComo(usuario, ConfigReader.get("password"));
    }

    @Cuando("inicio sesión con el usuario {string}")
    public void loginWithUser(String usuario) {
        new LoginPage().loginComo(usuario, ConfigReader.get("password"));
    }

    @Cuando("inicio sesión con el usuario {string} y la contraseña {string}")
    public void loginWithError(String usuario, String password) {
        new LoginPage().loginWithError(usuario, password);
    }

    @Entonces("veo la página de productos")
    public void verifyTitle() {
        Assert.assertEquals(new InventoryPage().getTitle(), "Products");
    }

    @Entonces("veo el mensaje de error {string}")
    public void verifyMessageError(String messageExpected) {
        String messageActual = new LoginPage().getMessageError();
        Assert.assertTrue(messageActual.contains(messageExpected),
                "Esperado: '" + messageExpected + "' | Real: '" + messageActual + "'");
    }
}