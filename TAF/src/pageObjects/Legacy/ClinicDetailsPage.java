package pageObjects.Legacy;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ClinicDetailsPage {
	private static WebElement element = null;
	//private static List<WebElement> elements = null;
	
	public static WebElement FirstCellClinicDeatilsPage(WebDriver driver){
		 
	    element = driver.findElement(By.xpath("//XCUIElementTypeCell[1]/XCUIElementTypeStaticText[3]"));
	 
	 return element;
	 
	    }
	
	public static WebElement FirstNeededCellClinicDeatilsPage(WebDriver driver){
		
		//element = driver.findElement(By.id("Needed"));
		element = driver.findElement(By.xpath("(//XCUIElementTypeButton[@name='Needed']/parent::XCUIElementTypeCell)[1]"));
	 
	 return element;
	 
	    }

	public static WebElement BackToClinicListButton(WebDriver driver){
		 
	    element = driver.findElement(By.id("Clinics"));
	 
	 return element;
	 
	    }
	public static WebElement AddClientButton(WebDriver driver){
		 
	    element = driver.findElement(By.id("Add"));
	 
	 return element;
	 
	    }
	public static WebElement DashboardButton(WebDriver driver){
		 
	    element = driver.findElement(By.id("dashboard"));
	 
	 return element;
	 
	    }
	public static WebElement InfoButton(WebDriver driver){
		 
	    element = driver.findElement(By.id("info"));
	 
	 return element;
	 
	    }
	public static WebElement NameButton(WebDriver driver){
		 
	    element = driver.findElement(By.id("NAME"));
	 
	 return element;
	 
	    }
	public static WebElement DateOfBirthButton(WebDriver driver){
		 
	    element = driver.findElement(By.id("DATE OF BIRTH"));
	 
	 return element;
	 
	    }
	public static WebElement GenderButton(WebDriver driver){
		 
	    element = driver.findElement(By.id("GENDER"));
	 
	 return element;
	 
	    }
	public static WebElement ClientIDButton(WebDriver driver){
		 
	    element = driver.findElement(By.id("CLIENT ID"));
	 
	 return element;
	 
	    }
	public static WebElement ServiceButton(WebDriver driver){
		 
	    element = driver.findElement(By.id("SERVICE"));
	 
	 return element;
	 
	    }
}
