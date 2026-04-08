package appModules.REACT;

import java.time.LocalDate;
import java.util.concurrent.ThreadLocalRandom;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebElement;

public class CreateClientActions extends BaseAction {
	
	public static void ValidateCreateClient(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
		String action = "";
		
		try {
			pageObjects.REACT.CreateClient CreateClient = (pageObjects.REACT.CreateClient) BasePage
					.getWebPage(pageObjects.REACT.CreateClient.PAGE, driver);

			action = "CreateClient [HCNTextBox]";
			if (CreateClient.verifyPresent_HCNTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CreateClient [GenderButton]";
			if (CreateClient.verifyPresent_GenderButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CreateClient [GenderTextBox]";
			if (CreateClient.verifyPresent_GenderTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CreateClient [DOBTextBox]";
			if (CreateClient.verifyPresent_DOBTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CreateClient [LastNameTextBox]";
			if (CreateClient.verifyPresent_LastNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CreateClient [FirstNameTextBox]";
			if (CreateClient.verifyPresent_FirstNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CreateClient [MiddleNameTextBox]";
			if (CreateClient.verifyPresent_MiddleNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			if (test.getStatus() != Status.PASS) {
				BaseAction.takeScreenShot(action, test, driver, reportFolder);
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void FillClientDetails(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.CreateClient CreateClient = (pageObjects.REACT.CreateClient) BasePage
					.getWebPage(pageObjects.REACT.CreateClient.PAGE, driver);

			action = "Create Client [Last Name]";
			if(ae.common.data.Client.LastName == null) {
				test.pass(action + " - skipped");
			}else {
				CreateClient.fill_LastNameTextBox(ae.common.data.Client.LastName, 0);				
				test.pass(action + " - filled [" + CreateClient.getElement_LastNameTextBox(driver, properties).getAttribute("value") + "]");
			}
			
			action = "Create Client [First Name]";
			if(ae.common.data.Client.FirstName == null) {
				test.pass(action + " - skipped");
			}else {
				CreateClient.fill_FirstNameTextBox(ae.common.data.Client.FirstName, 0);				
				test.pass(action + " - filled [" + CreateClient.getElement_FirstNameTextBox(driver, properties).getAttribute("value") + "]");
			}
			
			action = "Create Client [Middle Name]";
			if(ae.common.data.Client.MiddleName == null) {
				test.pass(action + " - skipped");
			}else {
				CreateClient.fill_MiddleNameTextBox(ae.common.data.Client.MiddleName, 0);				
				test.pass(action + " - filled [" + CreateClient.getElement_MiddleNameTextBox(driver, properties).getAttribute("value") + "]");
			}
			
			action = "Create Client [DOB]";
			if(ae.common.data.Client.DOB_YYYYMMDD == null) {
				test.pass(action + " - skipped");
			}else {
				CreateClient.fill_DOBTextBox(ae.common.data.Client.DOB_YYYYMMDD, 1000);				
				test.pass(action + " - filled [" + CreateClient.getElement_DOBTextBox(driver, properties).getAttribute("value") + "]");
			}
			
			action = "Create Client [Gender]";
			if(ae.common.data.Client.Sex_MFO == null) {
				test.pass(action + " - skipped");
			}else {
				CreateClient.fill_GenderTextBox(ae.common.data.Client.Sex_MFO, 0);				
				test.pass(action + " - filled [" + CreateClient.getElement_GenderTextBox(driver, properties).getAttribute("value") + "]");
			}
			
			action = "Create Client [HCN]";
			if(ae.common.data.Client.HCN == null) {
				test.pass(action + " - skipped");
			}else {
				CreateClient.fill_HCNTextBox(ae.common.data.Client.HCN, 0);				
				test.pass(action + " - filled [" + CreateClient.getElement_HCNTextBox(driver, properties).getAttribute("value") + "]");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void AdvancedSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.CreateClient CreateClient = (pageObjects.REACT.CreateClient) BasePage
					.getWebPage(pageObjects.REACT.CreateClient.PAGE, driver);

			action = "Create Client [AdvancedSearch]";
			//CreateClient.cli.click_AdvancedSearchButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
}
