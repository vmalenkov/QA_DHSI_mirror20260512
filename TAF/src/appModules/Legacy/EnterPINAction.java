package appModules.Legacy;

import org.openqa.selenium.WebDriver;

import pageObjects.Legacy.EnterPINPage;

public class EnterPINAction {
	
	public static void EnterPIN(WebDriver driver,String PIN){
		 
		EnterPINPage.PINTextBox(driver).sendKeys(PIN);
	    EnterPINPage.SubmitPIN(driver).click();
		 
	   }

}
