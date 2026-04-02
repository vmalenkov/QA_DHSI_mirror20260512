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

public class CDPersonalInfoActions extends BaseAction {
	public static void ValidateCDPersonalInfo(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.REACT.CDPersonalInfo CDPersonalInfo = (pageObjects.REACT.CDPersonalInfo) BasePage
					.getWebPage(pageObjects.REACT.CDPersonalInfo.PAGE, driver);

			action = "CDPersonalInfo [HCNTextBox]";
			if (CDPersonalInfo.verifyPresent_HCNTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CDPersonalInfo [LastNameTextBox]";
			if (CDPersonalInfo.verifyPresent_LastNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CDPersonalInfo [FirstNameTextBox]";
			if (CDPersonalInfo.verifyPresent_FirstNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CDPersonalInfo [GenderTextBox]";
			if (CDPersonalInfo.verifyPresent_GenderTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CDPersonalInfo [DOBTextBox]";
			if (CDPersonalInfo.verifyPresent_DOBTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CDPersonalInfo [AddAdditionalButton]";
			if (CDPersonalInfo.verifyPresent_AddAdditionalButton(driver, properties) != null) {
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

}
