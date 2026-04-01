package utils;

import org.openqa.selenium.WebDriver;
 
import org.openqa.selenium.chrome.ChromeDriver;
 
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class DriverSetup {

    public static WebDriver getDriver(String browser){

        WebDriver driver;

        if(browser.equalsIgnoreCase("firefox")){
 
            driver = new FirefoxDriver();
 
        } else {
 
            driver = new ChromeDriver();
 
        }
        
        driver.manage().window().maximize();
 
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        return driver;
 
    }
 
}
 