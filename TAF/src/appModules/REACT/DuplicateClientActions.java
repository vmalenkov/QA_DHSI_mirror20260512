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

public class DuplicateClientActions extends BaseAction {

	public static void ValidateDuplicateClient(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";

		try {
			pageObjects.REACT.DuplicateClient DuplicateClient = (pageObjects.REACT.DuplicateClient) BasePage
					.getWebPage(pageObjects.REACT.DuplicateClient.PAGE, driver);

			action = "DuplicateClient [DuplicateClientLabel]";
			if (DuplicateClient.verifyPresent_DuplicateClientLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "DuplicateClient [SelectRadioButton]";
			if (DuplicateClient.verifyPresent_SelectRadioButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "DuplicateClient [ClientIDLabel]";
			if (DuplicateClient.verifyPresent_ClientIDLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "DuplicateClient [ClientNameLabel]";
			if (DuplicateClient.verifyPresent_ClientNameLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "DuplicateClient [DOBLabel]";
			if (DuplicateClient.verifyPresent_DOBLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "DuplicateClient [GenderLabel]";
			if (DuplicateClient.verifyPresent_GenderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "DuplicateClient [HCNLabel]";
			if (DuplicateClient.verifyPresent_HCNLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "DuplicateClient [AdditionalIDLabel]";
			if (DuplicateClient.verifyPresent_AdditionalIDLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "DuplicateClient [CancelButton]";
			if (DuplicateClient.verifyPresent_CancelButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "DuplicateClient [ConfirmButton]";
			if (DuplicateClient.verifyPresent_ConfirmButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "DuplicateClient [ContinueWithSelectedClientButton]";
			if (DuplicateClient.verifyPresent_ContinueWithSelectedClientButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "DuplicateClient [CloseButton]";
			if (DuplicateClient.verifyPresent_CloseButton(driver, properties) != null) {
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

	public static void SelectFirstClient(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
		String action = "";
		
		try {
			pageObjects.REACT.DuplicateClient DuplicateClient = (pageObjects.REACT.DuplicateClient) BasePage
					.getWebPage(pageObjects.REACT.DuplicateClient.PAGE, driver);

			action = "Duplicate Client [Select First Client]";
			if (DuplicateClient.verifyPresent_SelectRadioButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				DuplicateClient.select_SelectRadioButton(properties);
				test.pass(action + " - selected");
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void Confirm(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
		String action = "";
		
		try {
			pageObjects.REACT.DuplicateClient DuplicateClient = (pageObjects.REACT.DuplicateClient) BasePage
					.getWebPage(pageObjects.REACT.DuplicateClient.PAGE, driver);

			action = "Duplicate Client [Confirm]";
			if (DuplicateClient.verifyPresent_ConfirmButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				DuplicateClient.click_ConfirmButton(properties);
				test.pass(action + " - clicked");
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

}
