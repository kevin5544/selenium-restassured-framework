package kevin.example.driver;

import kevin.example.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.time.Duration;
import java.util.HashMap;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.net.URI;
import java.util.Map;

public final class DriverFactory {
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private DriverFactory(){}

    public static void initDriver(){
        String browser = ConfigReader.get("browser").toLowerCase();
        boolean headless = ConfigReader.getBoolean("headless");
        String gridUrl = ConfigReader.get("gridUrl");
        //        WebDriver nuevo = switch (browser) {
        //case "chrome" -> new ChromeDriver(chromeOptions(headless));
        //case "edge" -> new EdgeDriver(edgeOptions(headless));
        //default -> throw new IllegalArgumentException("navegador no soportado: " + browser);
        //};
        WebDriver nuevo = gridUrl.isBlank() ? localDriver(browser, headless) : remoteDriver(browser, headless, gridUrl);
        nuevo.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(ConfigReader.getInt("pageLoadTimeout")));
        driver.set(nuevo);
    }

    public static WebDriver getDriver() {
        if(driver.get() == null){
            throw new IllegalStateException("El driver no está iniciado. ¿Llamaste a initDriver()?");
        }
        return driver.get();
    }
    public static boolean hasDriver(){
        return driver.get() != null;
    }
    public static void quitDriver(){
        if(driver.get() != null){
            driver.get().quit();
            driver.remove();
            }
    }
    private static WebDriver localDriver(String browser, boolean headless){
        return switch (browser){
            case "chrome" -> new ChromeDriver(chromeOptions(headless));
            case "edge" -> new EdgeDriver(edgeOptions(headless));
            default -> throw new IllegalArgumentException("navegador no soportado: "+ browser);
        };
    }
    private static WebDriver remoteDriver(String browser, boolean headless, String gridUrl){
        MutableCapabilities options = switch (browser){
            case "chrome" -> chromeOptions(headless);
            case "edge" -> edgeOptions(headless);
            default -> throw new IllegalArgumentException("navegador no soportado: " + browser);
        };
        try{
            return new RemoteWebDriver(URI.create(gridUrl).toURL(), options);
        }catch (MalformedURLException e){
            throw new IllegalArgumentException("gridUrl invalida: "+ gridUrl,e);
        }
    }
    private static ChromeOptions chromeOptions(boolean headless){
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service",false);
        prefs.put("profile.password_manager_enabled",false);
        prefs.put("profile.password_manager_leak_detection",false);
        options.setExperimentalOption("prefs",prefs);
        options.addArguments("--window-size=1920,1080");
        if(headless){
            options.addArguments("--headless=new");
        }
        return options;
    }
    private static EdgeOptions edgeOptions(boolean headless){
        EdgeOptions options = new EdgeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service",false);
        prefs.put("profile.password_manager_enabled",false);
        prefs.put("profile.password_manager_leak_detection",false);
        options.setExperimentalOption("prefs",prefs);
        options.addArguments("--window-size=1920,1080");
        if (headless){
            options.addArguments("--headless=new");
        }
        return options;
        }
    }
