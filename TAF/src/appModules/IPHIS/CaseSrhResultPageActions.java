package appModules.IPHIS;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;


public class CaseSrhResultPageActions extends BaseAction{
	
	public static void verify_CaseSearchResult_Page(WebDriver driver, Properties properties, ExtentTest test) {
		String action = "";
		try {
			pageObjects.IPHIS.CaseSrhResult CaseSrhResult = (pageObjects.IPHIS.CaseSrhResult)BasePage.getWebPage(pageObjects.IPHIS.CaseSrhResult.PAGE, driver);
			
			action = "Outbreak Number header in Case search result page";
			if(CaseSrhResult.verifyPresent_OutbreakNumber_HeaderTextBox(driver, properties)!=null) {
				  test.pass(action + " - verified. Case search return result");
			  }else {
				  test.fail(action + " - not present");
			  }

		} catch (Exception e) {		
			test.fail(action + " - verified failed: " + e.getMessage());	
			e.printStackTrace();
		}
	}
}
