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

public class IMM_RO6016BAction extends IMMAction {

	public static void RO6016B(WebDriver driver, Properties properties, ExtentTest test, String school,
			String schoolYear, String grade, String dobFrom, String dobTo) throws Exception {
		String action = "";

		pageObjects.Panorama.IMM_Reports reports = (pageObjects.Panorama.IMM_Reports) BasePage
				.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);

		Util.initResultSwitch(true);
		try {

			action = "Navigate to Standard Reports Page";
			IMMAction.NavigateReports(driver, properties, test);

			if (test.getStatus() == Status.PASS) {

				action = "Click Immunization Standard reports folder";
				if (reports.verifyPresent_ShowImmReportButton(driver, properties) != null) {
					reports.click_ShowImmReportButton(properties);
					test.pass(action + " - clicked");
				} else {
					test.fail(action + " - not present");
					return;
				}

				Thread.sleep(properties.waitShort);
				action = "Click reports";
				// ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,400)");
				if (reports.verifyPresent_RO6016BLink(driver, properties) != null) {
					reports.click_RO6016BLink_JavascriptExecutor(driver, properties);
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
				action = "Select Excel report output radio button";
				if (reports.verifyPresent_BExcelRadioButton(driver, properties) != null) {
					reports.select_BExcelRadioButton(properties);
					test.pass(action + " - entered");
				} else {
					test.fail(action + " - not present");
				}

				Thread.sleep(properties.waitShort);

				action = "Verify school drop down";
				if (reports.verifyPresent_RO6016BSchoolList(driver, properties) != null) {
					test.pass(action + " - verified");
				} else {
					test.fail(action + " - not present");
				}

				if (!school.equals("")) {
					action = "Select school value";
					if (reports.verifyPresent_RO6016BSchoolList(driver, properties) != null) {
						reports.click_RO6016BSchoolLabel(properties);
						Thread.sleep(properties.waitShort);
						// reports.select_RO6016BSchoolList(school);
						WebElement schoolList = reports.getElement_RO6016BSchoolList(driver, properties);
						List<WebElement> options = schoolList.findElements(By.xpath("//following::li"));
						for (WebElement option : options) {
							if (option.getText().equalsIgnoreCase(school)) {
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
				Thread.sleep(properties.waitLong);
				action = "Verify school year drop down";
				if (reports.verifyPresent_RO6016BSchoolYearList(driver, properties) != null) {
					test.pass(action + " - verified");
				} else {
					test.fail(action + " - not present");
				}

				if (!schoolYear.equals("")) {
					action = "Select school year value";
					if (reports.verifyPresent_RO6016BSchoolYearList(driver, properties) != null) {
						((JavascriptExecutor) driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
						Thread.sleep(properties.waitShort);
						reports.click_RO6016BSchoolYearLabel(properties);
						// Thread.sleep(Properties.waitShort);
						reports.waitForDisabledElement(driver,
								reports.getElement_RO6016BSchoolYearList(driver, properties), properties);
						reports.select_RO6016BSchoolYearList(schoolYear, properties);
						test.pass(action + " - selected");
					} else {
						test.fail(action + " - not present");
					}
				}

				Thread.sleep(properties.waitLong);
				action = "Verify grade drop down";
				if (reports.verifyPresent_RO6016BGradeList(driver, properties) != null) {
					test.pass(action + " - verified");
				} else {
					test.fail(action + " - not present");
				}

				if (!grade.equals("")) {
					action = "Select grade value";
					if (reports.verifyPresent_RO6016BGradeList(driver, properties) != null) {
						((JavascriptExecutor) driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
						Thread.sleep(properties.waitShort);
						reports.click_RO6016BGradeLabel(properties);
						// Thread.sleep(Properties.waitShort);
						reports.waitForDisabledElement(driver, reports.getElement_RO6016BGradeList(driver, properties),
								properties);
						reports.select_RO6016BGradeList(grade, properties);
						test.pass(action + " - selected");
					} else {
						test.fail(action + " - not present");
					}
				}

				// Thread.sleep(Properties.waitLong);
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

				// Thread.sleep(Properties.waitLong);
				action = "Verify Select All Gender";
				if (reports.verifyPresent_SelectAllGenderButton(driver, properties) != null) {
					reports.waitForDisabledElement(driver, reports.getElement_SelectAllGenderButton(driver, properties),
							properties);
					reports.click_SelectAllGenderButton(properties);
					test.pass(action + " - selected");
				} else {
					test.fail(action + " - not present");
				}

				// Thread.sleep(Properties.waitLong);
				action = "Verify Date of birth from text box";
				if (reports.verifyPresent_DateFromTextBox(driver, properties) != null) {
					test.pass(action + " - verified");
				} else {
					test.fail(action + " - not present");
				}

				// Thread.sleep(Properties.waitLong);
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

				// Thread.sleep(Properties.waitLong);
				action = "Verify Date of birth To text box";
				if (reports.verifyPresent_DateToTextBox(driver, properties) != null) {
					test.pass(action + " - verified");
				} else {
					test.fail(action + " - not present");
				}

				Thread.sleep(properties.waitShort);
				if (!dobTo.equals("")) {
					action = "Enter End date";
					if (reports.verifyPresent_DateToTextBox(driver, properties) != null) {
						reports.getElement_DateToTextBox(driver, properties).clear();
						Thread.sleep(properties.waitShort);
						reports.getElement_DateToTextBox(driver, properties).sendKeys(dobTo);
						test.pass(action + " - entered");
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
										properties.psw, BaseAction.buildRequest(driver, "displayreport"), "excel")
								.replaceAll("[^A-Za-z0-9]+", "");
						// System.out.println(res);
						test.pass(action + " - verified");
					} else {
						test.fail(action + " - not clickable");
					}
				} else {
					test.fail(action + " - not present");
				}

				action = "Verify RO6016B generated successfully";
				if (res != null) {
					test.pass(action + " - verified");
				} else {
					test.fail(action + " - report not generated");
				}
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

}
