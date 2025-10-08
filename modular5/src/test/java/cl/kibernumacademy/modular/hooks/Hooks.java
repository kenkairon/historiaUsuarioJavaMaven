package cl.kibernumacademy.modular.hooks;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

import java.util.Collections;

import java.util.HashMap;
import java.util.Map;

public class Hooks {
  public static WebDriver driver;
  @Before(order = 1)
  public void setUp() {
    // 1. Set up WebDriverManager to handle the ChromeDriver
    WebDriverManager.chromedriver().setup();
    
    
    // Create a HashMap to store Chrome preferences
    Map<String, Object> chromePrefs = new HashMap<>();
    
    // Disable the "save password" prompt
    chromePrefs.put("credentials_enable_service", false); 
    
    // Disable the password manager (which also helps with the "save password" prompt)
    chromePrefs.put("profile.password_manager_enabled", false); 
    
    // Disable the password leak detection warning
    chromePrefs.put("profile.password_manager_leak_detection", false); 

    // Create ChromeOptions object and set the preferences
    ChromeOptions options = new ChromeOptions();
    options.setExperimentalOption("prefs", chromePrefs);

    driver = new ChromeDriver(options);
    //WebDriver driver = WebDriverManager.chromedriver().create();
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    DriverHolder.set(driver);
    driver.get("https://clinica-modular.netlify.app/");
  }


  @After
    public void takeScreenshot(Scenario scenario) throws IOException {
        if (driver != null) {
            
            try {
                Path screenshotsDir = Paths.get("screenshots");
                if (!Files.exists(screenshotsDir)) {
                    Files.createDirectories(screenshotsDir);
                }

                File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

                String screenshotName = scenario.getName().replaceAll("[^a-zA-Z0-9.-]", "_") + ".png";

                Files.copy(
                        screenshot.toPath(),
                        screenshotsDir.resolve(screenshotName),
                        StandardCopyOption.REPLACE_EXISTING);
            } catch (Exception e) {
                System.err.println("No se pudo tomar o guardar el screenshot: " + e.getMessage());
            } finally {
                driver.quit(); // siempre cerramos el navegador
            }
            
            
        }
    }
}