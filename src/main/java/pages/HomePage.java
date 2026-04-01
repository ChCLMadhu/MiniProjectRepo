package pages;

import org.openqa.selenium.*;
 
import org.openqa.selenium.support.ui.ExpectedConditions;
 
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
 
import java.util.List;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver){
 
        this.driver = driver;
 
    }

    // Handle cookies popup
 
    public void handlePopup(){
 
        try{
 
            List<WebElement> cookies = driver.findElements(By.xpath("//*[@id=\"root\"]/div[3]/div/div[2]/div[1]"));
 
            if(!cookies.isEmpty()){
 
                cookies.get(0).click();
 
                System.out.println("Cookies accepted");
 
            }
 
        } catch(Exception e){
 
            System.out.println("No popup");
 
        }
 
    }

    // Search ship
 
    
 
    public void searchCruise(String text) {

    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
 
        WebElement search = wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//*[@id=\"global-nav-search-button\"]/a"))));

        org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
 
        js.executeScript("arguments[0].click();", search);

        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//*[@id=\"root\"]/div[1]/div/div/div/input"))));
 
        input.sendKeys(text);

        System.out.println("Search one");
 
   //     WebElement innersearch = wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//*[@id=\"root\"]/div[1]/div/div/div/div"))));
 
     //   System.out.println("Search one");
 
       // js.executeScript("arguments[1].click()", innersearch);

       // search.sendKeys(Keys.ENTER);
 
        input.sendKeys(Keys.ENTER);
 
        System.out.println("Search executed");
 
    }
 
}
 