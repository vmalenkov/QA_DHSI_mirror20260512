package appModules.Panorama;

import java.util.List;
import org.openqa.selenium.By;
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

public class IMM_RO7110Action extends IMMAction {

	public static void RO7110(WebDriver driver, Properties properties, ExtentTest test, String sdl, String dateFrom,
			String dateTo, String status) throws Exception {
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
			action = "Click RO7110";
			// ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			if (reports.verifyPresent_RO7110Link(driver, properties) != null) {
				reports.click_RO7110Link_JavascriptExecutor(driver, properties);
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
			action = "Verify Location drop down";
			if (reports.verifyPresent_RO7110LocationList(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			if (!sdl.equals("")) {
				action = "Select Location value";
				if (reports.verifyPresent_RO7110LocationList(driver, properties) != null) {
					((JavascriptExecutor) driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
					Thread.sleep(properties.waitShort);
					reports.waitForDisabledElement(driver, reports.getElement_RO7110LocationLabel(driver, properties),
							properties);
					reports.click_RO7110LocationLabel(properties);
					reports.waitForDisabledElement(driver, reports.getElement_RO7110LocationList(driver, properties),
							properties);
					WebElement locationList = reports.getElement_RO7110LocationList(driver, properties);
					List<WebElement> options = locationList.findElements(By.xpath("//following::li"));
					for (WebElement option : options) {
						if (option.getText().equalsIgnoreCase(sdl)) {
							((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);
							// option.click();
							break;
						}
					}
					test.pass(action + " - selected");
				} else {
					test.fail(action + " - not present");
				}
			}

			// Thread.sleep(Properties.waitShort);
			action = "Verify Date - From text box";
			if (reports.verifyPresent_DateFromTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			Thread.sleep(properties.waitShort);
			if (!dateFrom.equals("")) {
				action = "Enter from Date";
				if (reports.verifyPresent_DateFromTextBox(driver, properties) != null) {
					reports.getElement_DateFromTextBox(driver, properties).clear();
					Thread.sleep(properties.waitShort);
					reports.getElement_DateFromTextBox(driver, properties).sendKeys(dateFrom);
					test.pass(action + " - entered");
				} else {
					test.fail(action + " - not present");
				}
			}

			// Thread.sleep(Properties.waitShort);
			action = "Verify Date - To text box";
			if (reports.verifyPresent_DateToTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			Thread.sleep(properties.waitShort);
			if (!dateTo.equals("")) {
				action = "Enter To date";
				if (reports.verifyPresent_DateToTextBox(driver, properties) != null) {
					reports.getElement_DateToTextBox(driver, properties).clear();
					Thread.sleep(properties.waitShort);
					reports.getElement_DateToTextBox(driver, properties).sendKeys(dateTo);
					test.pass(action + " - entered");
				} else {
					test.fail(action + " - not present");
				}
			}

			// Thread.sleep(Properties.waitShort);
			action = "Verify Status drop down";
			if (reports.verifyPresent_RO7110StatusList(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			if (!status.equals("")) {
				action = "Select Status value";
				if (reports.verifyPresent_RO7110StatusList(driver, properties) != null) {
					((JavascriptExecutor) driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
					Thread.sleep(properties.waitShort);
					reports.waitForDisabledElement(driver, reports.getElement_RO7110StatusLabel(driver, properties),
							properties);
					reports.click_RO7110StatusLabel(properties);
					reports.waitForDisabledElement(driver, reports.getElement_RO7110StatusList(driver, properties),
							properties);
					WebElement statusList = reports.getElement_RO7110StatusList(driver, properties);
					List<WebElement> options = statusList.findElements(By.xpath("//following::li"));
					for (WebElement option : options) {
						if (option.getText().equalsIgnoreCase(status)) {
							((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);
							// option.click();
							break;
						}
					}
					test.pass(action + " - selected");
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

			action = "Verify RO7110 generated successfully";
			if (res != null) {
				if (res.contains("RO7110")) {
					test.pass(action + " - verified");
				} else {
					test.fail(action + "RO7110 - is not in report text");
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
