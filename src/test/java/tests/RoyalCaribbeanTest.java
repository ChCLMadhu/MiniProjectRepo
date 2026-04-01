package tests;

import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import pages.HomePage;
import pages.CruisePage;
import utils.DriverSetup;
public class RoyalCaribbeanTest {
  @Test
  public void testExecution() {
	  
	  WebDriver driver = DriverSetup.getDriver("chrome");
	  
	  driver.get("https://www.royalcaribbean.com/alaska-cruises");
	  
	  HomePage home = new HomePage(driver);
	  home.handlePopup();
	  home.searchCruise("Rhapsody of the Seas");
	  
	  CruisePage cruise = new CruisePage(driver);
	  cruise.clickFirstResult();
	  cruise.clickBookNow();
	  cruise.applyFilters();
	  cruise.sortByPrice();
	  cruise.printResults();
	  
	  driver.quit();
  }
}
