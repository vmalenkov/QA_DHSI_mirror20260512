package pageObjects.Legacy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class EnterPINPage {
	
	private static WebElement element = null;
	 
	 public static WebElement PINTextBox(WebDriver driver){
	 
	    element = driver.findElement(By.xpath("//XCUIElementTypeSecureTextField"));
	 
	    return element;
	 
	    }
	 
	 public static WebElement SubmitPIN(WebDriver driver){
	 
	    element = driver.findElement(By.id("Submit"));
	 
	 return element;
	 
	    }
	 
	 public static WebElement titleMobile(WebDriver driver){
		 
		    element = driver.findElement(By.id("Mobile"));
		 
		 return element;
		 
		    }
	 
	 public static WebElement titleImmunizations(WebDriver driver){
		 
		    element = driver.findElement(By.id("Immunizations"));
		 
		 return element;
		 
		    }

}
