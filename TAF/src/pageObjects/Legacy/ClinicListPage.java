package pageObjects.Legacy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ClinicListPage {
	private static WebElement element = null;
	
	public static WebElement titleClinics(WebDriver driver){
		 
	    element = driver.findElement(By.id("Clinics"));
	 
	    return element;
	 
	    }
	 
	 public static WebElement SharingButton(WebDriver driver){
	 
	    element = driver.findElement(By.id("Sharing OFF"));
	 
	    return element;
	 
	    }
	 
	 public static WebElement AddClinicsButton(WebDriver driver){
	 
	    element = driver.findElement(By.id("Add"));
	 
	 return element;
	 
	    }
	 
	 public static WebElement UserButton(WebDriver driver){
		 
		    element = driver.findElement(By.id("user"));
		 
		 return element;
		 
		    }
	 
	 public static WebElement IDButton(WebDriver driver){
		 
		    element = driver.findElement(By.id("ID"));
		 
		 return element;
		 
		    }

	 public static WebElement TitleButton(WebDriver driver){
		 
		    element = driver.findElement(By.id("TITLE"));
		 
		 return element;
		 
		    }
	 
	 public static WebElement ShareableButton(WebDriver driver){
		 
		    element = driver.findElement(By.id("SHAREABLE"));
		 
		 return element;
		 
		    }
	 
	 public static WebElement DatesButton(WebDriver driver){
		 
		    element = driver.findElement(By.id("DATE(S)"));
		 
		 return element;
		 
		    }
	 
	 public static WebElement ClientsButton(WebDriver driver){
		 
		    element = driver.findElement(By.id("CLIENTS"));
		 
		 return element;
		 
		    }
	 
	 public static WebElement DownloadedButton(WebDriver driver){
		 
		    element = driver.findElement(By.id("DOWNLOADED"));
		 
		 return element;
		 
		    }
	 
	 public static WebElement StatusButton(WebDriver driver){
		 
		    element = driver.findElement(By.id("STATUS"));
		 
		 return element;
		 
		    }
	 
	 public static WebElement DeleteButton(WebDriver driver){
		 
		    element = driver.findElement(By.id("Delete"));
		 
		 return element;
		 
		    }
	 
	 public static WebElement ClinicIDinList(WebDriver driver, String clinicID){
		 
		    element = driver.findElement(By.id(clinicID));
		 
		 return element;
		 
		    }
	 
}
