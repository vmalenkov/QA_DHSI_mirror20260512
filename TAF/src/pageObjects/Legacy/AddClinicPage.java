package pageObjects.Legacy;

//import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AddClinicPage {
	
	//private static List<WebElement> elements = null;
	private static WebElement element = null; 
	
	public static WebElement titleCancel(WebDriver driver){
		 
	    element = driver.findElement(By.id("Cancel"));
	 
	 return element;
	 
	    }
	
	public static WebElement titleAddClinic(WebDriver driver){
		 
	    element = driver.findElement(By.id("Add Clinic"));
	 
	 return element;
	 
	    }
	
	 public static WebElement ClinicID(WebDriver driver, String clinicID){
	 /*
	    elements = driver.findElements(By.id(clinicID));
	    if(elements.size() > 1)
	    {
	        element = elements.get(1);
	    }
	    else
	    {
	    	element = elements.get(0);
	    }
	    */
		 element = driver.findElement(By.xpath("//XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/"
		 		+ "XCUIElementTypeTable/XCUIElementTypeCell/XCUIElementTypeStaticText[contains(@value,'" + clinicID + "')]"));
	     //element = element.getText().contains("194400")
		 return element;
	 
	    }

}
