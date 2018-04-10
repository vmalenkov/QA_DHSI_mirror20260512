package pageObjects.Legacy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class UserPolicyPage {
	
	 private static WebElement element = null;
	 
	 public static WebElement titleUserPolicy(WebDriver driver){
		 
		    element = driver.findElement(By.id("Acceptable Use Policy"));
		 
		    return element;
		 
		    }
	 
	 public static WebElement AgreeButton(WebDriver driver){
	 
	    element = driver.findElement(By.id("Agree"));
	 
	    return element;
	 
	    }
	 
	 public static WebElement DisagreeButton(WebDriver driver){
	 
	    element = driver.findElement(By.id("Disagree"));
	 
	 return element;
	 
	    }

}
