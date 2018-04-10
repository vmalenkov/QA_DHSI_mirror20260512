package pageObjects.Legacy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AlertsPage {
	
    private static WebElement element = null;
	
	public static WebElement AlertButton(WebDriver driver){
		 
	    element = driver.findElement(By.id("2"));
	 
	 return element;
	 
	    }

}
