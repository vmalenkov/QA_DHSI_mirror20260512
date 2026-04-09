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

public class CDContactInfoActions extends BaseAction {
	public static void ValidateCDContactInformation(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.REACT.CDContactInformation CDContactInformation = (pageObjects.REACT.CDContactInformation) BasePage
					.getWebPage(pageObjects.REACT.CDContactInformation.PAGE, driver);

			action = "CDContactInformation [AddTelephoneNumberButton]";
			if (CDContactInformation.verifyPresent_AddTelephoneNumberButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CDContactInformation [AddAddressButton]";
			if (CDContactInformation.verifyPresent_AddAddressButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CDContactInformation [AddEmailAddressButton]";
			if (CDContactInformation.verifyPresent_AddEmailAddressButton(driver, properties) != null) {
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
	
	public static void NavigateAddAddress(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.CDContactInformation CDContactInformation = (pageObjects.REACT.CDContactInformation) BasePage
					.getWebPage(pageObjects.REACT.CDContactInformation.PAGE, driver);

			action = "Contact Information [Add Address]";
			CDContactInformation.click_AddAddressButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

}
