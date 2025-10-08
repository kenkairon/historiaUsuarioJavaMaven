package cl.kibernumacademy.modular.pages;

import java.time.Duration;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import cl.kibernumacademy.modular.hooks.DriverHolder;

public class LoginPage{

    private By userNameField = By.id("username");
    private By passwordField = By.id("password");
    private By btnLogin = By.cssSelector("#login-form button[type='submit']");
    //private By messageError = By.cssSelector("#login-message .alert.alert-danger");
    private By messageResult = By.cssSelector("#login-message .alert"); // Selector que captura el mensaje

    
    private WebDriverWait wait;
    private WebDriver driver;
    
    /*private WebDriver getDriver() {
        return DriverHolder.get();
    }*/
    
    
    public LoginPage(){
      this.driver = DriverHolder.get();
      this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void abrir() {
        driver.get("https://clinica-modular.netlify.app/");
    }
    
    

    public void login(String usuario, String password) {
        //WebDriver driver = getDriver();
        WebElement usernameElement = wait.until(ExpectedConditions.elementToBeClickable(userNameField));
        usernameElement.clear(); 
        usernameElement.sendKeys(usuario);
        WebElement passwordElement = wait.until(ExpectedConditions.elementToBeClickable(passwordField));
        passwordElement.clear();
        passwordElement.sendKeys(password);
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(btnLogin));
        loginButton.click();
    }

    public String obtenerError() {
        WebElement messeElement = wait.until(ExpectedConditions.presenceOfElementLocated(messageResult));
        return messeElement.getText().trim();
    }

    public boolean estaEnFichaClinica(){
        String urlActual= driver.getCurrentUrl();
        return urlActual.contains("/ficha");
    }

}