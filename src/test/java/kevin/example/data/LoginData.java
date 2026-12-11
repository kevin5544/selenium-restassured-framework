package kevin.example.data;

import org.testng.annotations.DataProvider;

public class LoginData {

    @DataProvider(name = "usuariosValidos", parallel = true)
    public static Object[][] usuariosValidos(){
        return new Object[][]{
                {"standard_user"},
                {"problem_user"},
                {"performance_glitch_user"},
                {"visual_user"}
        };
    }

    @DataProvider(name = "credencialesInvalidas",parallel = true)
    public static Object[][] usuariosInvalidos(){
        return new Object[][]{
                {"locked_out_user","secret_sauce","Sorry, this user has been locked out."},
                {"standard_user","password_mala","Username and password do not match any user in this service"},
                {"", "secret_sauce","Username is required"},
                {"standard_user","","Password is required"}
        };
    }
}
