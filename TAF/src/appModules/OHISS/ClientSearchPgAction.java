package appModules.OHISS;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.ExcelUtils;
import utility.Properties;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;

public class ClientSearchPgAction extends BaseAction {

	public static void ValidateClientSearchPg(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.OHISS.ClientSearchPg ClientSearchPg = (pageObjects.OHISS.ClientSearchPg) BasePage
					.getWebPage(pageObjects.OHISS.ClientSearchPg.PAGE, driver);

			action = "ClientSearchPg [ClientSearchTypeHSORadioButton]";
			if (ClientSearchPg.verifyPresent_ClientSearchTypeHSORadioButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientSearchPg [ClientSearchTypeOSDCPRadioButton]";
			if (ClientSearchPg.verifyPresent_ClientSearchTypeOSDCPRadioButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientSearchPg [ClientSearchTypeLastNameTextBox]";
			if (ClientSearchPg.verifyPresent_ClientSearchTypeLastNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientSearchPg [ClientSearchTypeOSDCPIDTextBox]";
			if (ClientSearchPg.verifyPresent_ClientSearchTypeOSDCPIDTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientSearchPg [ClientSearchTypeFirstNameTextBox]";
			if (ClientSearchPg.verifyPresent_ClientSearchTypeFirstNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientSearchPg [ClientSearchTypeDateOfBirthTextBox]";
			if (ClientSearchPg.verifyPresent_ClientSearchTypeDateOfBirthTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientSearchPg [ClientSearchTypeResultSummaryRadioButton]";
			if (ClientSearchPg.verifyPresent_ClientSearchTypeResultSummaryRadioButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientSearchPg [ClientSearchTypeResultDetailsRadioButton]";
			if (ClientSearchPg.verifyPresent_ClientSearchTypeResultDetailsRadioButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientSearchPg [SearchButton]";
			if (ClientSearchPg.verifyPresent_SearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientSearchPg [ResetButton]";
			if (ClientSearchPg.verifyPresent_ResetButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientSearchPg [GoBackButton]";
			if (ClientSearchPg.verifyPresent_GoBackButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientSearchPg [ScreeningRecipientMatchNameLabel]";
			if (ClientSearchPg.verifyPresent_ScreeningRecipientMatchNameLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientSearchPg [ScreeningRecipientMatchOHCNLabel]";
			if (ClientSearchPg.verifyPresent_ScreeningRecipientMatchOHCNLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientSearchPg [ScreeningRecipientMatchDOBLabel]";
			if (ClientSearchPg.verifyPresent_ScreeningRecipientMatchDOBLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientSearchPg [ScreeningRecipientMatchSexLabel]";
			if (ClientSearchPg.verifyPresent_ScreeningRecipientMatchSexLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientSearchPg [ScreeningRecipientMatchGuardianNameLabel]";
			if (ClientSearchPg.verifyPresent_ScreeningRecipientMatchGuardianNameLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientSearchPg [ScreeningRecipientMatchAddressLabel]";
			if (ClientSearchPg.verifyPresent_ScreeningRecipientMatchAddressLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientSearchPg [ScreeningRecipientMatchHomePhoneLabel]";
			if (ClientSearchPg.verifyPresent_ScreeningRecipientMatchHomePhoneLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientSearchPg [ScreeningRecipientMatchWorkPhoneLabel]";
			if (ClientSearchPg.verifyPresent_ScreeningRecipientMatchWorkPhoneLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientSearchPg [NoClientMatchButton]";
			if (ClientSearchPg.verifyPresent_NoClientMatchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void FillDOB(WebDriver driver, Properties properties, ExtentTest test,String input) throws Exception {
		String action = "";
		
		try{
			pageObjects.OHISS.ClientSearchPg ClientSearchPg = (pageObjects.OHISS.ClientSearchPg) BasePage
					.getWebPage(pageObjects.OHISS.ClientSearchPg.PAGE, driver);
			
			action = "Client Search [DOB]";
			ClientSearchPg.fill_ClientSearchTypeDateOfBirthTextBox(input, 0);
		    
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void FillLastName(WebDriver driver, Properties properties, ExtentTest test,String input) throws Exception {
		String action = "";
		
		try{
			pageObjects.OHISS.ClientSearchPg ClientSearchPg = (pageObjects.OHISS.ClientSearchPg) BasePage
					.getWebPage(pageObjects.OHISS.ClientSearchPg.PAGE, driver);
			
			action = "Client Search [Last Name]";
			ClientSearchPg.fill_ClientSearchTypeLastNameTextBox(input, 0);
		    
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	public static void FillFirstName(WebDriver driver, Properties properties, ExtentTest test,String input) throws Exception {
		String action = "";
		
		try{
			pageObjects.OHISS.ClientSearchPg ClientSearchPg = (pageObjects.OHISS.ClientSearchPg) BasePage
					.getWebPage(pageObjects.OHISS.ClientSearchPg.PAGE, driver);
			
			action = "Client Search [First Name]";
			ClientSearchPg.fill_ClientSearchTypeFirstNameTextBox(input, 0);
		    
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void Search(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		
		try{
			pageObjects.OHISS.ClientSearchPg ClientSearchPg = (pageObjects.OHISS.ClientSearchPg) BasePage
					.getWebPage(pageObjects.OHISS.ClientSearchPg.PAGE, driver);
			
			action = "Client Search [Search Client]";
			ClientSearchPg.click_SearchButton(properties);
		    
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static boolean DoNoClientFoundLabelPresent(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		
		try{
			pageObjects.OHISS.ClientSearchPg ClientSearchPg = (pageObjects.OHISS.ClientSearchPg) BasePage
					.getWebPage(pageObjects.OHISS.ClientSearchPg.PAGE, driver);
			
			action = "Client Search [NoClientFound Label]";
			return (ClientSearchPg.verifyPresent_NoClientFoundLabel(driver, properties)!=null);
			
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void ClickNoClientMatch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		
		try{
			pageObjects.OHISS.ClientSearchPg ClientSearchPg = (pageObjects.OHISS.ClientSearchPg) BasePage
					.getWebPage(pageObjects.OHISS.ClientSearchPg.PAGE, driver);
			
			action = "Client Search [No Client Match Button]";
			ClientSearchPg.click_NoClientMatchButton(properties);
			
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}

}
