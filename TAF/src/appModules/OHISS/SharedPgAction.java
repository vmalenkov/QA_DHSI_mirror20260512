package appModules.OHISS;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.ExcelUtils;
import utility.Properties;
import org.openqa.selenium.JavascriptExecutor;

public class SharedPgAction extends BaseAction {

	public static void ValidateSharedPg(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
		String action = "";
		
		try {
			pageObjects.OHISS.SharedPg SharedPg = (pageObjects.OHISS.SharedPg) BasePage
					.getWebPage(pageObjects.OHISS.SharedPg.PAGE, driver);

			action = "SharedPg [SkipToContentLink]";
			if (SharedPg.verifyPresent_SkipToContentLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SharedPg [ClaimSearchTypeDropDown]";
			if (SharedPg.verifyPresent_ClaimSearchTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SharedPg [ClaimSearchCriteriaTextBox]";
			if (SharedPg.verifyPresent_ClaimSearchCriteriaTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SharedPg [ClaimSearchButton]";
			if (SharedPg.verifyPresent_ClaimSearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SharedPg [HomeLink]";
			if (SharedPg.verifyPresent_HomeLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SharedPg [ClientSearchLink]";
			if (SharedPg.verifyPresent_ClientSearchLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SharedPg [CaseLink]";
			if (SharedPg.verifyPresent_CaseLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SharedPg [ScreeningLink]";
			if (SharedPg.verifyPresent_ScreeningLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SharedPg [ProviderLink]";
			if (SharedPg.verifyPresent_ProviderLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SharedPg [FacilityLink]";
			if (SharedPg.verifyPresent_FacilityLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SharedPg [ManageUserRolesLink]";
			if (SharedPg.verifyPresent_ManageUserRolesLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SharedPg [UserTablesLink]";
			if (SharedPg.verifyPresent_UserTablesLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SharedPg [HealthUnitLink]";
			if (SharedPg.verifyPresent_HealthUnitLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SharedPg [LogoutLink]";
			if (SharedPg.verifyPresent_LogoutLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateSearchFacility(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		
		try{
			pageObjects.OHISS.SharedPg SharedPg = (pageObjects.OHISS.SharedPg)BasePage.getWebPage(pageObjects.OHISS.SharedPg.PAGE, driver);
			
			if(SharedPg.getElement_FacilityLink(driver, properties).getAttribute("aria-expanded") == null) {
				action = "OHISS [Expand Facility sub-Menu]";
				SharedPg.click_FacilityLink(properties);
			}
			
			action = "OHISS [Navigate Facility Search]";
			SharedPg.click_SearchFacilityLink(properties);
		    
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateNewFacility(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		
		try{
			pageObjects.OHISS.SharedPg SharedPg = (pageObjects.OHISS.SharedPg)BasePage.getWebPage(pageObjects.OHISS.SharedPg.PAGE, driver);
			
			if(SharedPg.getElement_FacilityLink(driver, properties).getAttribute("aria-expanded") == null) {
				action = "OHISS [Expand Facility sub-Menu]";
				SharedPg.click_FacilityLink(properties);
			}
			
			action = "OHISS [Navigate Facility Search]";
			SharedPg.click_NewFacilityLink(properties);
		    
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateManageClassLists(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		
		try{
			pageObjects.OHISS.SharedPg SharedPg = (pageObjects.OHISS.SharedPg)BasePage.getWebPage(pageObjects.OHISS.SharedPg.PAGE, driver);
			
//			if(SharedPg.getElement_ScreeningLink(driver, properties).getAttribute("aria-expanded") == null) {
//				action = "OHISS [Expand Screening sub-Menu]";
//				SharedPg.click_ScreeningLink(properties);
//			}
			SharedPgAction.ExpandScreeningLftMenu(driver,properties,test);
			
			action = "OHISS [Navigate ManageClassLists]";
			SharedPg.click_ManageClassListsLink(properties);
		    
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateScreeningSessions(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		
		try{
			pageObjects.OHISS.SharedPg SharedPg = (pageObjects.OHISS.SharedPg)BasePage.getWebPage(pageObjects.OHISS.SharedPg.PAGE, driver);
			
//			if(SharedPg.getElement_ScreeningLink(driver, properties).getAttribute("aria-expanded") == null) {
//				action = "OHISS [Expand Screening sub-Menu]";
//				SharedPg.click_ScreeningLink(properties);
//			}			
			SharedPgAction.ExpandScreeningLftMenu(driver,properties,test);
			
			action = "OHISS [Navigate ScreeningSessions]";
			SharedPg.click_ScreeningSessionsLink(properties);
		    
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void ExpandScreeningLftMenu(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		
		try{
			pageObjects.OHISS.SharedPg SharedPg = (pageObjects.OHISS.SharedPg)BasePage.getWebPage(pageObjects.OHISS.SharedPg.PAGE, driver);
			
			if(SharedPg.getElement_ScreeningLink(driver, properties).getAttribute("aria-expanded") == null) {
				action = "OHISS [Expand Screening sub-Menu]";
				SharedPg.click_ScreeningLink(properties);
			}
		    
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
}
