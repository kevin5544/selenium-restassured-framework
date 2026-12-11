package kevin.example.base;

import kevin.example.config.ConfigReader;
import kevin.example.driver.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public abstract class BasePage{
    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected BasePage(){
        this.driver = DriverFactory.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("timeout")));
    }
    protected WebElement waitVisibile(By locator){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    protected void click(By locator){
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }
    protected void write(By locator, String texto){
        WebElement campo = waitVisibile(locator);
        campo.clear();
        campo.sendKeys(texto);
    }
    protected String getText(By locator){
        return waitVisibile(locator).getText();
    }
    protected Boolean isVisible(By locator){
        try{
            return waitVisibile(locator).isDisplayed();
        }catch (org.openqa.selenium.TimeoutException e){
            return false;
        }
    }
    protected List<String> getTexts(By locator){
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
        return driver.findElements(locator).stream().map(WebElement::getText).toList();
    }
    public String getUrl(){
        return driver.getCurrentUrl();
    }
}
