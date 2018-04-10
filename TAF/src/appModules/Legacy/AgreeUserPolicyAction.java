package appModules.Legacy;

import org.openqa.selenium.WebDriver;

import pageObjects.Legacy.UserPolicyPage;


public class AgreeUserPolicyAction {
	
	public static void clickAgreeButton(WebDriver driver){
		 
		UserPolicyPage.AgreeButton(driver).click();
		 
	   }
	
	public static void clickDisAgreeButton(WebDriver driver){
		 
		UserPolicyPage.DisagreeButton(driver).click();
		 
	   }

}
