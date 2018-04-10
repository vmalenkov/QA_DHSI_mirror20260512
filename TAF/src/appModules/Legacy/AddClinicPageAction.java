package appModules.Legacy;

import org.openqa.selenium.WebDriver;

import pageObjects.Legacy.AddClinicPage;

public class AddClinicPageAction {
	
	public static void DownloadClinic(WebDriver driver,String clinicId){
		 
	    AddClinicPage.ClinicID(driver, clinicId).click();
		 
	   }

}
