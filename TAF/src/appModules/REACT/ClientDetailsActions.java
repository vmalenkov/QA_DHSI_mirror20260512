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

public class ClientDetailsActions extends BaseAction {
	public static void ValidateClientDetails(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.REACT.ClientDetails ClientDetails = (pageObjects.REACT.ClientDetails) BasePage
					.getWebPage(pageObjects.REACT.ClientDetails.PAGE, driver);

			action = "ClientDetails [ClientLabel]";
			if (ClientDetails.verifyPresent_ClientLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientDetails [ClientIDLabel]";
			if (ClientDetails.verifyPresent_ClientIDLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientDetails [ClientDetailsLabel]";
			if (ClientDetails.verifyPresent_ClientDetailsLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientDetails [PersonalInformationLink]";
			if (ClientDetails.verifyPresent_PersonalInformationLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientDetails [ContactInformationLink]";
			if (ClientDetails.verifyPresent_ContactInformationLink(driver, properties) != null) {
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
	
	public static String ExtractClientID(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		String retValue = "";
		
		try {
			pageObjects.REACT.ClientDetails ClientDetails = (pageObjects.REACT.ClientDetails) BasePage
					.getWebPage(pageObjects.REACT.ClientDetails.PAGE, driver);

			action = "ClientDetails [ClientID]";
			if (ClientDetails.verifyPresent_ClientIDLabel(driver, properties) == null) {
				test.fail(action + " - not present");				
			} else {
				retValue = ClientDetails.getText_ClientIDLabel();
				test.pass(action + " - extracted [" + retValue + "]");
			}
			
			return retValue;
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateContactInformation(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.ClientDetails ClientDetails = (pageObjects.REACT.ClientDetails) BasePage
					.getWebPage(pageObjects.REACT.ClientDetails.PAGE, driver);

			action = "Create Details [Contact Information]";
			ClientDetails.click_ContactInformationLink(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigatePersonalInformation(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.ClientDetails ClientDetails = (pageObjects.REACT.ClientDetails) BasePage
					.getWebPage(pageObjects.REACT.ClientDetails.PAGE, driver);

			action = "Create Details [Personal Information]";
			ClientDetails.click_PersonalInformationLink(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

}
