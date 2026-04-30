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

public class SelectMassImmEventActions extends BaseAction {
	public static void ValidateSelectMassImmEvent(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";

		try {
			pageObjects.REACT.SelectMassImmEvent SelectMassImmEvent = (pageObjects.REACT.SelectMassImmEvent) BasePage
					.getWebPage(pageObjects.REACT.SelectMassImmEvent.PAGE, driver);

			action = "SelectMassImmEvent [SearchByColumnSetailsTextBox]";
			if (SelectMassImmEvent.verifyPresent_SearchByColumnSetailsTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMassImmEvent [EventIDHeaderLabel]";
			if (SelectMassImmEvent.verifyPresent_EventIDHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMassImmEvent [EventTitleHeaderLabel]";
			if (SelectMassImmEvent.verifyPresent_EventTitleHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMassImmEvent [SDLHeaderLabel]";
			if (SelectMassImmEvent.verifyPresent_SDLHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMassImmEvent [EventDateHeaderLabel]";
			if (SelectMassImmEvent.verifyPresent_EventDateHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMassImmEvent [NoOfClientsHeaderLabel]";
			if (SelectMassImmEvent.verifyPresent_NoOfClientsHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMassImmEvent [SelectEventRadioButton]";
			if (SelectMassImmEvent.verifyPresent_SelectEventRadioButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMassImmEvent [EventParameterLabel]";
			if (SelectMassImmEvent.verifyPresent_EventParameterLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			if (test.getStatus() != Status.PASS) {
				BaseAction.takeScreenShot(action, test, driver, reportFolder);
			}
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void SelectFirstEvent(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";		

		try {
			pageObjects.REACT.SelectMassImmEvent SelectMassImmEvent = (pageObjects.REACT.SelectMassImmEvent) BasePage
					.getWebPage(pageObjects.REACT.SelectMassImmEvent.PAGE, driver);
			
			action = "SelectMassImmEvent [Select Event RadioButton]";
			if (SelectMassImmEvent.verifyPresent_SelectEventRadioButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				SelectMassImmEvent.select_SelectEventRadioButton(properties);
				test.pass(action + " - selected");
			}

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}
}
