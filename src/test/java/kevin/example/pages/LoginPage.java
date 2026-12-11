package kevin.example.pages;
import kevin.example.base.BasePage;
import org.openqa.selenium.By;
import io.qameta.allure.Step;
public class LoginPage extends BasePage {
    private final By inputUser = By.id("user-name");
    private final By inputPassword = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By messageError = By.cssSelector("h3[data-test='error']");

    //metodo privado para hacer login
    private void fillLogin(String usuario, String password){
        write(inputUser, usuario);
        write(inputPassword,password);
        click(loginButton);
    }

    //metodo para obtener el mensaje de error
    @Step("Leer el mensaje de error")
    public String getMessageError(){
        return getText(messageError);
    }


    //metodo para logearse con error visible
    @Step("Login fallido con usuario '{usuario}'")
    public LoginPage loginWithError(String usuario, String password){
        fillLogin(usuario, password);
        return this;
    }

    //metodo para logearse correctamente
    @Step("Login con usuario '{usuario}'")
    public InventoryPage loginComo(String usuario, String password){
        fillLogin(usuario,password);
        return new InventoryPage();
    }

}
