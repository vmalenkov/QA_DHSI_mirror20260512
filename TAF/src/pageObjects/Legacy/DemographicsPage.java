package pageObjects.Legacy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DemographicsPage {
	
	private static WebElement element = null;
	
	public static WebElement DemographicsPageTitle(WebDriver driver){
		 
	    element = driver.findElement(By.id("Demographics"));
	 
	 return element;
	 
	    }
	public static WebElement DemographicsPageClientID(WebDriver driver){
		 
	    element = driver.findElement(By.id("Client ID"));
	 
	 return element;
	 
	    }
	public static WebElement DemographicsPageName(WebDriver driver){
		 
	    element = driver.findElement(By.id("Name"));
	 
	 return element;
	 
	    }
	public static WebElement DemographicsPageDOB(WebDriver driver){
		 
	    element = driver.findElement(By.id("Date of Birth"));
	 
	 return element;
	 
	    }
	public static WebElement DemographicsPageAge(WebDriver driver){
		 
	    element = driver.findElement(By.id("Age"));
	 
	 return element;
	 
	    }
	public static WebElement DemographicsPageGender(WebDriver driver){
		 
	    element = driver.findElement(By.id("Gender"));
	 
	 return element;
	 
	    }
	public static WebElement DemographicsPageHCN(WebDriver driver){
		 
	    element = driver.findElement(By.id("Health Card No."));
	 
	 return element;
	 
	    }
	public static WebElement DemographicsPagePhone(WebDriver driver){
		 
	    element = driver.findElement(By.id("Phone Number"));
	 
	 return element;
	 
	    }
	public static WebElement DemographicsPageAddress(WebDriver driver){
		 
	    element = driver.findElement(By.id("Address"));
	 
	 return element;
	 
	    }
	public static WebElement DemographicsPageGuardian(WebDriver driver){
		 
	    element = driver.findElement(By.id("Guardian"));
	 
	 return element;
	 
	    }

}
