package appModules.OHISS;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.ExcelUtils;
import utility.Properties;
import org.openqa.selenium.JavascriptExecutor;

public class ScreeningSessionSearchPgAction extends BaseAction {

	public static void ValidateScreeningSessionSearchPg(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		
		try {
			pageObjects.OHISS.ScreeningSessionSearchPg ScreeningSessionSearchPg = (pageObjects.OHISS.ScreeningSessionSearchPg) BasePage
					.getWebPage(pageObjects.OHISS.ScreeningSessionSearchPg.PAGE, driver);

			action = "ScreeningSessionSearchPg [SessionStatusDropDown]";
			if (ScreeningSessionSearchPg.verifyPresent_SessionStatusDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningSessionSearchPg [CreatedByDropDown]";
			if (ScreeningSessionSearchPg.verifyPresent_CreatedByDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningSessionSearchPg [FromDateTextBox]";
			if (ScreeningSessionSearchPg.verifyPresent_FromDateTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningSessionSearchPg [NewSessionButton]";
			if (ScreeningSessionSearchPg.verifyPresent_NewSessionButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningSessionSearchPg [SearchButton]";
			if (ScreeningSessionSearchPg.verifyPresent_SearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningSessionSearchPg [ResetButton]";
			if (ScreeningSessionSearchPg.verifyPresent_ResetButton(driver, properties) != null) {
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

	public static void NewSession(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";

		try {
			pageObjects.OHISS.ScreeningSessionSearchPg ScreeningSessionSearchPg = (pageObjects.OHISS.ScreeningSessionSearchPg) BasePage
					.getWebPage(pageObjects.OHISS.ScreeningSessionSearchPg.PAGE, driver);

			action = "Screening Session Search [Search]";
			ScreeningSessionSearchPg.click_NewSessionButton(properties);

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}	
}
