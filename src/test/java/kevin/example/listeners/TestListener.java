package kevin.example.listeners;

import io.qameta.allure.Allure;
import kevin.example.driver.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Driver;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TestListener implements ITestListener {
    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("Inicia: " + nameOf(result));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Paso: " + nameOf(result));
    }

    @Override
    public void onTestFailure(ITestResult result) {
        if(DriverFactory.hasDriver()){
            System.out.println("Fallo: " + nameOf(result) + " -> " + result.getThrowable().getMessage());
            takeScreenshot(nameOf(result));
        }

    }

    @Override
    public void onTestSkipped(ITestResult result){
        System.out.println("saltado: " + nameOf(result));
    }

    private void takeScreenshot(String nombre) {
        try {
            byte[] imagen = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
            String hora =
                    LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            Path archivo = Paths.get("target", "screenshots", nombre + '_' + hora
                    + ".png");
            Files.createDirectories(archivo.getParent());
            Files.write(archivo, imagen);
            System.out.println("captura guardada en: " + archivo.toAbsolutePath());
            Allure.addAttachment("Captura al fallar", "image/png", new ByteArrayInputStream(imagen), "png");
        } catch (IllegalStateException | IOException e) {
            System.out.println("⚠ No se pudo tomar la captura: " + e.getMessage());
        }
    }


    private String nameOf(ITestResult result){
        String nombre = result.getMethod().getMethodName();
        Object[] datos = result.getParameters();
        if (datos.length > 0){
            nombre += "_" + String.valueOf(datos[0]).replaceAll("[^a-zA-Z0-9_-]","");
        }
        return nombre;
    }
}