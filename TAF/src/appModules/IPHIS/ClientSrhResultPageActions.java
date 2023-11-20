package appModules.IPHIS;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;


public class ClientSrhResultPageActions extends BaseAction{
	
	public static void verify_ClientSearchResult_FoundClient(WebDriver driver, Properties properties, ExtentTest test) {
		String action = "";
		try {
			pageObjects.IPHIS.ClientSrhResult ClientSrhResult = (pageObjects.IPHIS.ClientSrhResult)BasePage.getWebPage(pageObjects.IPHIS.ClientSrhResult.PAGE, driver);

			action = "Details button in 1st record from client search result page";
			if(ClientSrhResult.verifyPresent_Detail_1st_ClientButton(driver, properties)!=null) {
				  test.pass(action + " - verified. Client search return result");
			 }else {
				  test.pass(action + " - not present");
			 }
		} catch (Exception e) {		
			test.fail(action + " - verified failed: " + e.getMessage());	
			e.printStackTrace();
		}
	}
	
	public static void getClientID(WebDriver driver, Properties properties, ExtentTest test) {
		String action = "";
		try {
			pageObjects.IPHIS.ClientSrhResult ClientSrhResult = (pageObjects.IPHIS.ClientSrhResult)BasePage.getWebPage(pageObjects.IPHIS.ClientSrhResult.PAGE, driver);

			action = "retrieve Client ID from 1st client record in Client Search result page";
			String stClientID = ClientSrhResult.getText_ClientID_1st_ClientWebElement();
			properties.iPHIS_PC.setClientID(stClientID);
			test.pass(action + " - pass");
		} catch (Exception e) {
			test.fail(action + " - failed: " + e.getMessage());	
			e.printStackTrace();
		}
	}
	
	public static void clickClient_Select(WebDriver driver, Properties properties, ExtentTest test) {
		String action = "";
		try {
			pageObjects.IPHIS.ClientSrhResult ClientSrhResult = (pageObjects.IPHIS.ClientSrhResult)BasePage.getWebPage(pageObjects.IPHIS.ClientSrhResult.PAGE, driver);
			
			action = "click Select button from 1st client record in Client Search result page";
			ClientSrhResult.click_Select_1st_ClientButton_JavascriptExecutor(driver, properties);
			test.pass(action + " - pass");
		} catch (Exception e) {
			test.fail(action + " - failed: " + e.getMessage());	
			e.printStackTrace();
		}
	}
	
	public static void clickClient_Details(WebDriver driver, Properties properties, ExtentTest test) {
		String action = "";
		try {
			pageObjects.IPHIS.ClientSrhResult ClientSrhResult = (pageObjects.IPHIS.ClientSrhResult)BasePage.getWebPage(pageObjects.IPHIS.ClientSrhResult.PAGE, driver);
			
			action = "click Details button from 1st client record in Client Search result page";
			ClientSrhResult.click_Detail_1st_ClientButton_JavascriptExecutor(driver, properties);
			test.pass(action + " - pass");
		} catch (Exception e) {
			test.fail(action + " - failed: " + e.getMessage());	
			e.printStackTrace();
		}
	}
	
	public static void verify_ClientSearchResult_NoClient(WebDriver driver, Properties properties, ExtentTest test) {
		String action = "";
		try {
			pageObjects.IPHIS.ClientSrhResult ClientSrhResult = (pageObjects.IPHIS.ClientSrhResult)BasePage.getWebPage(pageObjects.IPHIS.ClientSrhResult.PAGE, driver);
	
			action = "In client search result page";
			if(ClientSrhResult.verifyPresent_ClientSrhResult_NoClientLabel(driver, properties) != null) {
				 test.pass(action + " - No clients meet your search criteria");
				  
				 action = "Add Client Button";
				 if(ClientSrhResult.verifyPresent_AddClientButton(driver, properties)!=null) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - not present");
				  }
			 }else {
				  test.fail(action + " - Found client(s) meet your search criteria");
			 }

		} catch (Exception e) {		
			test.fail(action + " - verified failed: " + e.getMessage());	
			e.printStackTrace();
		}
	}
	
	public static void addNewClient(WebDriver driver, Properties properties, ExtentTest test) {
		String action = "";
		try {
			pageObjects.IPHIS.ClientSrhResult ClientSrhResult = (pageObjects.IPHIS.ClientSrhResult)BasePage.getWebPage(pageObjects.IPHIS.ClientSrhResult.PAGE, driver);
			
			action = "click Add Client button in Client Search result page";
			ClientSrhResult.click_AddClientButton_JavascriptExecutor(driver, properties);
			test.pass(action + " - pass");
		} catch (Exception e) {
			test.fail(action + " - failed: " + e.getMessage());	
			e.printStackTrace();
		}
	}
}
