package appModules.Legacy;

import org.openqa.selenium.WebDriver;

import pageObjects.Legacy.ClinicDetailsPage;

public class ClinicDetailsPageAction {
	
	public static void clickFirstNeededClient(WebDriver driver){
		 
		ClinicDetailsPage.FirstNeededCellClinicDeatilsPage(driver).click();
		 
	   }

}
