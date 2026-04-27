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

public class IMM_RO7450Action extends IMMAction {

	public static void RO7450(WebDriver driver, Properties properties, ExtentTest test, String dateFrom, String dateTo)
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

			Thread.sleep(properties.waitShort);
			action = "Click RO7450";
			// ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			if (reports.verifyPresent_RO7450Link(driver, properties) != null) {
				reports.click_RO7450Link_JavascriptExecutor(driver, properties);
				test.pass(action + " - clicked");
			} else {
				test.fail(action + " - not present");
			}

			Thread.sleep(properties.waitShort);
			action = "Verify report filter page displays";
			if (reports.verifyPresent_ReportFiltersLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			Thread.sleep(properties.waitShort);
			action = "Select PDF report output radio button";
			if (reports.verifyPresent_PDFRadioButton(driver, properties) != null) {
				reports.select_PDFRadioButton(properties);
				test.pass(action + " - entered");
			} else {
				test.fail(action + " - not present");
			}
			Thread.sleep(properties.waitShort);
			action = "Verify Date from text box";
			if (reports.verifyPresent_DateFromTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			Thread.sleep(properties.waitShort);
			if (!dateFrom.equals("")) {
				if (dateFrom.equals("!CURRENTDATE!")) {
					action = "Enter from Date";
					if (reports.verifyPresent_DateFromTextBox(driver, properties) != null) {
						reports.fill_DateFromTextBox(Util.getTimeStamp("yyyy/MM/dd"), 1000);
						test.pass(action + " - entered");
					} else {
						test.fail(action + " - not present");
					}
				} else {
					action = "Enter from Date";
					if (reports.verifyPresent_DateFromTextBox(driver, properties) != null) {
						reports.fill_DateFromTextBox(dateFrom, 1000);
						test.pass(action + " - entered");
					} else {
						test.fail(action + " - not present");
					}
				}
			}

			Thread.sleep(properties.waitShort);
			action = "Verify Date To text box";
			if (reports.verifyPresent_DateToTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			Thread.sleep(properties.waitShort);
			if (!dateTo.equals("")) {
				if (dateFrom.equals("!CURRENTDATE!")) {
					action = "Enter To Date";
					if (reports.verifyPresent_DateToTextBox(driver, properties) != null) {
						reports.fill_DateToTextBox(Util.getTimeStamp("yyyy/MM/dd"), 1000);
						test.pass(action + " - entered");
					} else {
						test.fail(action + " - not present");
					}
				} else {
					action = "Enter To date";
					if (reports.verifyPresent_DateToTextBox(driver, properties) != null) {
						reports.fill_DateToTextBox(dateTo, 1000);
						test.pass(action + " - entered");
					} else {
						test.fail(action + " - not present");
					}
				}
			}

			Thread.sleep(properties.waitShort);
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

			action = "Verify RO7450 generated successfully";
			if (res != null) {
				if (res.contains("Total")) {
					test.pass(action + " - verified");
				} else {
					test.fail(action + " Total - is not in report text");
				}
			} else {
				test.fail(action + " - report not generated");
			}

			action = "Verify logo present on report";
			if (res != null) {
				if (res.contains("Logo present") || res.contains("Logopresent")) {
					test.pass(action + " - verified");
				} else {
					test.fail(action + " Logo not present on report");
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
