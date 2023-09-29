package appModules.IPHIS;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;


public class CaseSrhPageActions extends BaseAction{
	
	public static void verify_searchCase_Page(WebDriver driver, Properties properties, ExtentTest test) {
		String action = "";
		try {
			pageObjects.IPHIS.CaseSrh CaseSrh = (pageObjects.IPHIS.CaseSrh)BasePage.getWebPage(pageObjects.IPHIS.CaseSrh.PAGE, driver);
			
			action = "Outbreak Type DropDown in Case search page";
			if(CaseSrh.verifyPresent_OutbreakTypeDropDown(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
				
			action = "Outbreak Name Textbox in Case search page";
			if(CaseSrh.verifyPresent_OutbreakNameTextBox(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
		
			action = "Search button in Case search page";
			if(CaseSrh.verifyPresent_SearchButton(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }

		} catch (Exception e) {
			test.fail(action + " - verified failed: " + e.getMessage());	
			e.printStackTrace();
		}
	}
	
	public static void fillInValueInSearchFilter(WebDriver driver, Properties properties, ExtentTest test, String outBreakName) {
		String action = "";
		try {
			pageObjects.IPHIS.CaseSrh CaseSrh = (pageObjects.IPHIS.CaseSrh)BasePage.getWebPage(pageObjects.IPHIS.CaseSrh.PAGE, driver);
			
			action = "Case search by Outbreak Name TextBox Selected";
			int iWaitingTime_millisSeconds = 0;
			CaseSrh.fill_OutbreakNameTextBox(outBreakName, iWaitingTime_millisSeconds);
			test.pass(action + " - with value("+outBreakName+")");
			
			if(properties.reportingLevel == 10) 
			{//for demo purpose, to waiting 2 seconds
				Thread.sleep(properties.waitShort*2);
			}
		} catch (Exception e) {
			test.fail(action + " - failed: " + e.getMessage());	
			e.printStackTrace();
		}
	}
	
	public static void searchCase(WebDriver driver, Properties properties, ExtentTest test) {
		String action = "";
		try {
			pageObjects.IPHIS.CaseSrh CaseSrh = (pageObjects.IPHIS.CaseSrh)BasePage.getWebPage(pageObjects.IPHIS.CaseSrh.PAGE, driver);
			
			action = "Case search by click Search button";
			CaseSrh.click_SearchButton_JavascriptExecutor(driver, properties);
			test.pass(action + " - pass");
		} catch (Exception e) {
			test.fail(action + " - failed: " + e.getMessage());	
			e.printStackTrace();
		}
	}

}
