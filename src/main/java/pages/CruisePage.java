package pages;

import org.openqa.selenium.*;
 
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
 
import java.util.List;

public class CruisePage {

    WebDriver driver;
 
    WebDriverWait wait;

    public CruisePage(WebDriver driver){
 
        this.driver = driver;
 
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
 
    }

    public void clickFirstResult(){
 
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText("Rhapsody of the Seas")));
 
        driver.findElement(By.xpath("//*[@id=\"root\"]/div[1]/div/div/div[6]/div[1]/a")).click();
 
        System.out.println("Clicked first result");
 
    }

    public void clickBookNow(){
 
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("BOOK NOW")));
 
        driver.findElement(By.id("navigationMenuComponent-117388165-5")).click();
 
        System.out.println("Clicked Book Now");
 
    }

    public void applyFilters(){
 
        System.out.println("Applying filters...");

        // NOTE: Replace locators after inspecting website
 
        List<WebElement> months = driver.findElements(By.name("month"));
 
        if(months.size() > 0) months.get(0).click();

        List<WebElement> ports = driver.findElements(By.name("departurePort"));
 
        if(ports.size() > 0) ports.get(0).click();

        List<WebElement> destinations = driver.findElements(By.name("destination"));
 
        if(destinations.size() > 0) destinations.get(0).click();
 
    }

    public void sortByPrice(){
 
        System.out.println("Sorting by lowest price...");
 
    }

    public void printResults(){
 
        List<WebElement> results = driver.findElements(By.className("result"));
 
        System.out.println("Total Results: " + results.size());
 
    }
 
}
 