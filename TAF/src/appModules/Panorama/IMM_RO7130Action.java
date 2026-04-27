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

public class IMM_RO7130Action extends IMMAction {

	public static void RO7130(WebDriver driver, Properties properties, ExtentTest test, String school, String grade,
			String dobFrom, String dobTo, String HCN) throws Exception {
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
			action = "Click RO7130";
			// ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			if (reports.verifyPresent_RO7130Link(driver, properties) != null) {
				reports.click_RO7130Link_JavascriptExecutor(driver, properties);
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

			action = "Verify School drop down";
			if (reports.verifyPresent_RO7130SchoolList(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			if (!school.equals("")) {
				action = "Select School value";
				if (reports.verifyPresent_RO7130SchoolList(driver, properties) != null) {
					((JavascriptExecutor) driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
					Thread.sleep(properties.waitShort);
					reports.click_RO7130SchoolLabel(properties);
					// Thread.sleep(Properties.waitShort);
					reports.waitForDisabledElement(driver, reports.getElement_RO7130SchoolLabel(driver, properties),
							properties);
					WebElement schoolList = reports.getElement_RO7130SchoolList(driver, properties);
					List<WebElement> options = schoolList.findElements(By.xpath("//following::li"));
					for (WebElement option : options) {
						if (option.getText().equalsIgnoreCase(school)) {
							((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);
							break;
						}
					}
					test.pass(action + " - selected");
				} else {
					test.fail(action + " - not present");
				}
			}

			Thread.sleep(properties.waitLong);
			action = "Verify Grade drop down";
			if (reports.verifyPresent_RO7130GradeList(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			if (!grade.equals("")) {
				action = "Select Grade value";
				if (reports.verifyPresent_RO7130GradeList(driver, properties) != null) {
					((JavascriptExecutor) driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
					Thread.sleep(properties.waitShort);
					reports.waitForDisabledElement(driver, reports.getElement_RO7130GradeLabel(driver, properties),
							properties);
					reports.click_RO7130GradeLabel(properties);
					// Thread.sleep(Properties.waitShort);
					reports.waitForDisabledElement(driver, reports.getElement_RO7130GradeList(driver, properties),
							properties);
					reports.select_RO7130GradeList(grade, properties);
					test.pass(action + " - selected");
				} else {
					test.fail(action + " - not present");
				}
			}

			// Thread.sleep(Properties.waitShort);
			action = "Verify Available Gender text box";
			if (reports.verifyPresent_AvailableGenderTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			// Thread.sleep(Properties.waitShort);
			action = "Verify Selected Gender text box";
			if (reports.verifyPresent_SelectedGenderTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			// Thread.sleep(Properties.waitShort);
			action = "Verify Select All Gender";
			if (reports.verifyPresent_SelectAllGenderButton(driver, properties) != null) {
				reports.waitForDisabledElement(driver, reports.getElement_SelectAllGenderButton(driver, properties),
						properties);
				reports.click_SelectAllGenderButton(properties);
				test.pass(action + " - selected");
			} else {
				test.fail(action + " - not present");
			}

			action = "Verify Date of birth from text box";
			if (reports.verifyPresent_DateFromTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			// Thread.sleep(Properties.waitShort);
			if (!dobFrom.equals("")) {
				action = "Enter DOB from Date";
				if (reports.verifyPresent_DateFromTextBox(driver, properties) != null) {
					reports.waitForDisabledElement(driver, reports.getElement_DateFromTextBox(driver, properties),
							properties);
					reports.fill_DateFromTextBox(dobFrom, 1000);
					test.pass(action + " - entered");
				} else {
					test.fail(action + " - not present");
				}
			}

			// Thread.sleep(Properties.waitShort);
			action = "Verify Date of birth To text box";
			if (reports.verifyPresent_DateToTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			// Thread.sleep(Properties.waitShort);
			if (!dobTo.equals("")) {
				action = "Enter DOB to date";
				if (reports.verifyPresent_DateToTextBox(driver, properties) != null) {
					reports.waitForDisabledElement(driver, reports.getElement_DateToTextBox(driver, properties),
							properties);
					reports.fill_DateToTextBox(dobTo, 1000);
					test.pass(action + " - entered");
				} else {
					test.fail(action + " - not present");
				}
			}

			// Thread.sleep(Properties.waitShort);
			action = "Verify HCN drop down";
			if (reports.verifyPresent_RO7130HCNList(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			// Thread.sleep(Properties.waitShort);
			if (!HCN.equals("")) {
				action = "Select HCN value";
				if (reports.verifyPresent_RO7130HCNList(driver, properties) != null) {
					((JavascriptExecutor) driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
					Thread.sleep(properties.waitShort);
					reports.waitForDisabledElement(driver, reports.getElement_RO7130HCNLabel(driver, properties),
							properties);
					reports.click_RO7130HCNLabel(properties);
					// Thread.sleep(Properties.waitShort);
					reports.waitForDisabledElement(driver, reports.getElement_RO7130HCNList(driver, properties),
							properties);
					reports.select_RO7130HCNList(HCN, properties);
					test.pass(action + " - selected");
				} else {
					test.fail(action + " - not present");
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

			action = "Verify RO7130 generated successfully";
			if (res != null) {
				if (res.contains("RO7130")) {
					test.pass(action + " - verified");
				} else {
					test.fail(action + " RO7130 - is not in report text");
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
