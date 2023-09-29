package appModules.IPHIS;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;


public class ClientSrhPageActions extends BaseAction{
	
	public static void verify_searchClient_Page(WebDriver driver, Properties properties, ExtentTest test) {
		String action = "";
		try {
			pageObjects.IPHIS.ClientSrh ClientSrh = (pageObjects.IPHIS.ClientSrh)BasePage.getWebPage(pageObjects.IPHIS.ClientSrh.PAGE, driver);
			
			action = "HN Textbox in client search page";
			if(ClientSrh.verifyPresent_HNTextBox(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
				
			action = "Last Name Textbox in client search page";
			if(ClientSrh.verifyPresent_LNTextBox(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			
			action = "First Name Textbox in client search page";
			if(ClientSrh.verifyPresent_FNTextBox(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			
			action = "Gender DropDown in client search page";
			if(ClientSrh.verifyPresent_GenderDropDown(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }

			action = "Client ID Textbox in client search page";
			if(ClientSrh.verifyPresent_ClientIDTextBox(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
		
			action = "Search button in client search page";
			if(ClientSrh.verifyPresent_SearchButton(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }

		} catch (Exception e) {
			test.fail(action + " - verified failed: " + e.getMessage());	
			e.printStackTrace();
		}
	}
	
	public static void fillInValueInSearchFilter_LN(WebDriver driver, Properties properties, ExtentTest test, String lastName) {
		String action = "";
		try {
			pageObjects.IPHIS.ClientSrh ClientSrh = (pageObjects.IPHIS.ClientSrh)BasePage.getWebPage(pageObjects.IPHIS.ClientSrh.PAGE, driver);
			
			action = "Client search by Last Name";
			int iWaitingTime_millisSeconds = 0;
			ClientSrh.fill_LNTextBox(lastName, iWaitingTime_millisSeconds);
			test.pass(action + " - with value("+lastName+")");
		} catch (Exception e) {
			test.fail(action + " - failed: " + e.getMessage());	
			e.printStackTrace();
		}
	}
	
	public static void fillInValueInSearchFilter_HCN(WebDriver driver, Properties properties, ExtentTest test, String HCN) {
		String action = "";
		try {
			pageObjects.IPHIS.ClientSrh ClientSrh = (pageObjects.IPHIS.ClientSrh)BasePage.getWebPage(pageObjects.IPHIS.ClientSrh.PAGE, driver);
			
			action = "Client search by HCN";
			int iWaitingTime_millisSeconds = 0;
			ClientSrh.fill_HNTextBox(HCN, iWaitingTime_millisSeconds);
			test.pass(action + " - with value("+HCN+")");
		} catch (Exception e) {
			test.fail(action + " - failed: " + e.getMessage());	
			e.printStackTrace();
		}
	}

	public static void fillInValueInSearchFilter_FN_LN(WebDriver driver, Properties properties, ExtentTest test, String firstName, String lastName) {
		String action = "";
		try {
			pageObjects.IPHIS.ClientSrh ClientSrh = (pageObjects.IPHIS.ClientSrh)BasePage.getWebPage(pageObjects.IPHIS.ClientSrh.PAGE, driver);
			int iWaitingTime_millisSeconds = 0;
			
			action = "Client search by First Name";
			ClientSrh.fill_FNTextBox(firstName, iWaitingTime_millisSeconds);
			test.pass(action + " - with value("+firstName+")");

			action = "Client search by Last Name";
			ClientSrh.fill_LNTextBox(lastName, iWaitingTime_millisSeconds);
			test.pass(action + " - with value("+lastName+")");

		} catch (Exception e) {
			test.fail(action + " - failed: " + e.getMessage());	
			e.printStackTrace();
		}
	}
	
	public static void searchClient(WebDriver driver, Properties properties, ExtentTest test) {
		String action = "";
		try {
			pageObjects.IPHIS.ClientSrh ClientSrh = (pageObjects.IPHIS.ClientSrh)BasePage.getWebPage(pageObjects.IPHIS.ClientSrh.PAGE, driver);
			
			action = "Client search by click Search button";
			ClientSrh.click_SearchButton_JavascriptExecutor(driver, properties);
			test.pass(action + " - pass");
		} catch (Exception e) {
			test.fail(action + " - failed: " + e.getMessage());	
			e.printStackTrace();
		}
	}
	

}
