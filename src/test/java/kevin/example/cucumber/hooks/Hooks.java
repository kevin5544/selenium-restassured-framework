package kevin.example.cucumber.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import kevin.example.driver.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.ByteArrayInputStream;

public class Hooks {

    @Before("@ui")
    public void setUp() {
        DriverFactory.initDriver();
    }

    @After("@ui")
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed() && DriverFactory.hasDriver()) {
            byte[] foto = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(foto, "image/png", "Captura al fallar");
            Allure.addAttachment("Captura al fallar", "image/png", new ByteArrayInputStream(foto), "png");
        }
        DriverFactory.quitDriver();
    }
}