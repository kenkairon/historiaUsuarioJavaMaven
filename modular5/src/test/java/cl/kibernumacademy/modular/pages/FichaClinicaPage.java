package cl.kibernumacademy.modular.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import cl.kibernumacademy.modular.hooks.DriverHolder;


public class FichaClinicaPage{

    private WebDriver driver;

    private By nombreField = By.id("nombre");
    private By diagnosticoField = By.id("diagnostico");
    private By edadField = By.id("edad");
    private By tratamientoField = By.id("tratamiento");
    private By submitButton = By.cssSelector("button[type=submit]");
    private By recordMessage = By.id("record-message");

    // retornar driver web
    public FichaClinicaPage() {
        this.driver =  DriverHolder.get();
    }

    public void ingresarNombre(String nombre){
        driver.findElement(nombreField).clear();
        driver.findElement(nombreField).sendKeys(nombre);
    }
    public void ingresarDiagnostico(String diagnostico){
        driver.findElement(diagnosticoField).clear();
        driver.findElement(diagnosticoField).sendKeys(diagnostico);
    }
    public void ingresarEdad(String edad){
        driver.findElement(edadField).clear();
        driver.findElement(edadField).sendKeys(edad);
    }
    public void ingresarTratamiento(String tratamiento){
        driver.findElement(tratamientoField).clear();
        driver.findElement(tratamientoField).sendKeys(tratamiento);
    }
    public String obtenerRecordMessage(){
        //WebDriver driver = getDriver();
        return driver.findElement(recordMessage).getText();
    }

    public void guardarFicha(){
       // WebDriver driver = getDriver();
        driver.findElement(submitButton).click();
    }


}
