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

public class RecordConsentActions extends BaseAction {
	public static void ValidateRecordConsent(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.REACT.RecordConsent RecordConsent = (pageObjects.REACT.RecordConsent) BasePage
					.getWebPage(pageObjects.REACT.RecordConsent.PAGE, driver);

			action = "RecordConsent [AgentLabel]";
			if (RecordConsent.verifyPresent_AgentLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordConsent [TradeNameLabel]";
			if (RecordConsent.verifyPresent_TradeNameLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordConsent [LotNumberLabel]";
			if (RecordConsent.verifyPresent_LotNumberLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordConsent [GrantConsentForServiceRadioButton]";
			if (RecordConsent.verifyPresent_GrantConsentForServiceRadioButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordConsent [RefuseConsentForServiceRadioButton]";
			if (RecordConsent.verifyPresent_RefuseConsentForServiceRadioButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordConsent [SkipAgentRadioButton]";
			if (RecordConsent.verifyPresent_SkipAgentRadioButton(driver, properties) != null) {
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

	public static void SelectGivenByClient(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";
		try {

			pageObjects.REACT.RecordConsent RecordConsent = (pageObjects.REACT.RecordConsent) BasePage
					.getWebPage(pageObjects.REACT.RecordConsent.PAGE, driver);

			action = "Record Consent [GivenByClient RadioButton]";
			RecordConsent.select_GivenByClientRadioButton(properties);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SelectGrantConsentForService(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";
		try {

			pageObjects.REACT.RecordConsent RecordConsent = (pageObjects.REACT.RecordConsent) BasePage
					.getWebPage(pageObjects.REACT.RecordConsent.PAGE, driver);

			action = "Record Consent [GrantConsentForService RadioButton]";
			RecordConsent.select_GrantConsentForServiceRadioButton(properties);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void GrantConsentToAllAgents(WebDriver driver, Properties properties, ExtentTest test, boolean isOptional)
			throws Exception {
		String action = "";
		try {

			pageObjects.REACT.RecordConsent RecordConsent = (pageObjects.REACT.RecordConsent) BasePage
					.getWebPage(pageObjects.REACT.RecordConsent.PAGE, driver);

			action = "Record Consent [GrantConsentToAllAgents Button]";
			if (RecordConsent.verifyPresent_GrantConsentToAllAgentsButton(driver, properties) == null) {
				if(isOptional) {
					test.info(action + " - skip");
				}else {
					test.fail(action + " - not present");
				}
			}else {
				RecordConsent.click_GrantConsentToAllAgentsButton(properties);
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
}
