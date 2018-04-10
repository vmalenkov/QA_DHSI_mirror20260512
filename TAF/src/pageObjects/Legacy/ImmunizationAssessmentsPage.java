package pageObjects.Legacy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ImmunizationAssessmentsPage {
	
private static WebElement element = null;
	
	public static WebElement ImmunizationAssessmentsButton(WebDriver driver){
		 
	    element = driver.findElement(By.id("3"));
	 
	 return element;
	 
	    }
	public static WebElement ImmunizationHistoryText(WebDriver driver){
		 
	    element = driver.findElement(By.id("Immunization History"));
	 
	 return element;
	 
	    }
	public static WebElement ForecastByAgentText(WebDriver driver){
		 
	    element = driver.findElement(By.id("Forecast by Agent"));
	 
	 return element;
	 
	    }
	public static WebElement ForecastByDisease(WebDriver driver){
		 
	    element = driver.findElement(By.id("Forecast by Disease"));
	 
	 return element;
	 
	    }

}
