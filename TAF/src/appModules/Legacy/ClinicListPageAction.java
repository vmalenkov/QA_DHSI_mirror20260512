package appModules.Legacy;

import org.openqa.selenium.WebDriver;

import pageObjects.Legacy.ClinicListPage;

public class ClinicListPageAction {
	
	public static void AddClinicsButton(WebDriver driver) {
		ClinicListPage.AddClinicsButton(driver).click();
		
	}
	
	public static void SharingButton(WebDriver driver) {
		ClinicListPage.SharingButton(driver).click();
		
	}
	
	public static void UserButton(WebDriver driver) {
		ClinicListPage.UserButton(driver).click();
		
	}

	public static void DeleteButton(WebDriver driver) {
		ClinicListPage.DeleteButton(driver).click();
		
	}
	
	public static void clickClinicIDinList(WebDriver driver, String clinicID) {
		ClinicListPage.ClinicIDinList(driver, clinicID).click();
		
	}
}
