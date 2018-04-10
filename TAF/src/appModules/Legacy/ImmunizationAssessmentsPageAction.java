package appModules.Legacy;

import org.openqa.selenium.WebDriver;

import pageObjects.Legacy.ImmunizationAssessmentsPage;

public class ImmunizationAssessmentsPageAction {
	
	public static void ClickImmunizationAssessmentsButtonn(WebDriver driver) {
		
		ImmunizationAssessmentsPage.ImmunizationAssessmentsButton(driver).click();
		
	}

}
