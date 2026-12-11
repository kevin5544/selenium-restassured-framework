package kevin.example.tests;

import kevin.example.base.BaseTest;
import kevin.example.config.ConfigReader;
import kevin.example.data.LoginData;
import kevin.example.pages.InventoryPage;
import kevin.example.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestWithDataLogin extends BaseTest {

    @Test(groups = {"smoke", "regression"})
    public void loginExitoso() {
        InventoryPage inventory = openLogin()
                .loginComo(ConfigReader.get("user.standard"), ConfigReader.get("password"));
        Assert.assertEquals(inventory.getTitle(), "Productos");
        Assert.assertTrue(inventory.getUrl().contains("inventory.html"));
    }

    @Test(groups = "regression", dataProvider = "usuariosValidos", dataProviderClass = LoginData.class)
    public void loginUsuariosValidos(String usuario) {
        InventoryPage inventory = openLogin()
                .loginComo(usuario, ConfigReader.get("password"));
        Assert.assertEquals(inventory.getTitle(), "Products", "Falló el login de: " + usuario);
    }

    @Test(groups = "regression",
            dataProvider = "credencialesInvalidas", dataProviderClass = LoginData.class)
    public void loginFallido(String usuario, String password, String mensajeEsperado) {
        LoginPage login = openLogin().loginWithError(usuario, password);
        Assert.assertTrue(login.getMessageError().contains(mensajeEsperado),
                "Mensaje incorrecto. Esperado: '" + mensajeEsperado
                        + "' | Real: '" + login.getMessageError() + "'");
    }
}