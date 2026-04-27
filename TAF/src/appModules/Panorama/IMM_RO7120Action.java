package appModules.Panorama;

import org.openqa.selenium.ElementNotVisibleException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class IMM_RO7120Action extends IMMAction {

	public static void RO7120(WebDriver driver, Properties properties, ExtentTest test, String massImmsEventID)
			throws Exception {
		String action = "";

		pageObjects.Panorama.IMM_Reports reports = (pageObjects.Panorama.IMM_Reports) BasePage
				.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);

		Util.initResultSwitch(true);
		try {

			action = "Navigate to Standard Reports Page";
			NavigateReports(driver, properties, test);
			if (test.getStatus() != Status.PASS) {
				return;
			}

			action = "Click Immunization Standard reports folder";
			if (reports.verifyPresent_ShowImmReportButton(driver, properties) != null) {
				reports.click_ShowImmReportButton(properties);
				test.pass(action + " - clicked");
			} else {
				test.fail(action + " - not present");
				return;
			}

			// Thread.sleep(Properties.waitShort);
			action = "Click RO7120";
			// ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,400)");
			if (reports.verifyPresent_RO7120Link(driver, properties) != null) {
				reports.click_RO7120Link_JavascriptExecutor(driver, properties);
				test.pass(action + " - clicked");
			} else {
				test.fail(action + " - not present");
			}

			// Thread.sleep(Properties.waitShort);
			action = "Verify report filter page displays";
			if (reports.verifyPresent_ReportFiltersLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			// Thread.sleep(Properties.waitShort);
			action = "Select PDF report output radio button";
			if (reports.verifyPresent_PDFRadioButton(driver, properties) != null) {
				reports.select_PDFRadioButton(properties);
				test.pass(action + " - entered");
			} else {
				test.fail(action + " - not present");
			}

			// Thread.sleep(Properties.waitShort);
			action = "Verify Mass Imms Event ID text box";
			if (reports.verifyPresent_RO7120EventIDTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			if (!massImmsEventID.equals("")) {
				action = "Enter Mass imms event ID";
				if (reports.verifyPresent_RO7120EventIDTextBox(driver, properties) != null) {
					reports.waitForDisabledElement(driver, reports.getElement_RO7120EventIDTextBox(driver, properties),
							properties);
					reports.fill_RO7120EventIDTextBox(massImmsEventID, 1000);
					test.pass(action + " - entered");
				} else {
					test.fail(action + " - not present");
				}
			}

			((JavascriptExecutor) driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			Thread.sleep(properties.waitShort);
			reports.click_ReportFiltersLabel(properties);
			Thread.sleep(properties.waitShort);
			String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
			String res = "";
			action = "Verify Generate button";
			if (reports.verifyPresent_GenerateReportButton(driver, properties) != null) {
				WebElement generateButton = reports.getElement_GenerateReportButton(driver, properties);
				if (generateButton.isEnabled()) {
					// Provide form id in BaseAction.buildRequest method for which encoded key value
					// paired request build is required to generate report
					res = BaseAction
							.postFormData(driver, properties, properties.host, request, "POST", properties.user,
									properties.psw, BaseAction.buildRequest(driver, "displayreport"), "pdf")
							.replaceAll("[^A-Za-z0-9]+", "");
					// System.out.println(res);
					test.pass(action + " - verified");
				} else {
					test.fail(action + " - not clickable");
				}
			} else {
				test.fail(action + " - not present");
			}

			action = "Verify RO7120 Report";
			if (res != null && res.contains("RO7120")) {
				test.pass(action + " - verified");

				if (!res.contains(massImmsEventID)) {
					test.info(action + " [" + massImmsEventID + "] - is not in report text");
				}
			} else {
				test.fail(action + " - report not generated");
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

}
