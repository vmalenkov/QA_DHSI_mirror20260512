package appModules.Panorama;

import java.util.List;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotVisibleException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class IMM_RO7301Action extends IMMAction {

	public static void RO7301(WebDriver driver, Properties properties, ExtentTest test, String queryID,
			String agentDisease) throws Exception {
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
			action = "Click RO7301";
			// ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,400)");
			if (reports.verifyPresent_RO7301Link(driver, properties) != null) {
				reports.click_RO7301Link_JavascriptExecutor(driver, properties);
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
			action = "Verify Query ID text box";
			if (reports.verifyPresent_RO7301QueryIDTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			Thread.sleep(properties.waitShort);
			if (!queryID.equals("")) {
				action = "Enter Query ID";
				if (reports.verifyPresent_RO7301QueryIDTextBox(driver, properties) != null) {
					reports.waitForDisabledElement(driver, reports.getElement_RO7301QueryIDTextBox(driver, properties),
							properties);
					Thread.sleep(properties.waitShort);
					reports.fill_RO7301QueryIDTextBox(queryID, 1000);
					test.pass(action + " - entered");
				} else {
					test.fail(action + " - not present");
				}
			}
			Thread.sleep(properties.waitShort);
			reports.click_ReportFiltersLabel(properties);
			// Thread.sleep(properties.waitShort);
			Thread.sleep(properties.waitLong);
			action = "Select results set value";
			if (reports.verifyPresent_RO7301ForecastQueryClientList(driver, properties) != null) {
				reports.click_ReportFiltersLabel(properties);
				Thread.sleep(properties.waitShort);
				reports.waitForDisabledElement(driver,
						reports.getElement_RO7301ForecastQueryClientLabel(driver, properties), properties);
				// Thread.sleep(properties.waitShort);
				reports.click_RO7301ForecastQueryClientLabel_JavascriptExecutor(driver, properties);
				reports.waitForDisabledElement(driver,
						reports.getElement_RO7301ForecastQueryClientList(driver, properties), properties);

				// Thread.sleep(Properties.waitShort);
				reports.getElement_RO7301ForecastQueryClientList(driver, properties).click();
				test.pass(action + " - selected");
			} else {
				test.fail(action + " - not present");
			}

			// Thread.sleep(Properties.waitShort);

			// Thread.sleep(properties.waitShort);
			try {
				reports.getElement_RO7301DiseaseList(driver, properties);
			} catch (StaleElementReferenceException e) {
				reports = (pageObjects.Panorama.IMM_Reports) BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE,
						driver);
				reports.getElement_RO7301DiseaseList(driver, properties);
			}

			action = "Verify Include Agents And Diseases drop down";
			if (reports.verifyPresent_RO7301DiseaseList(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			if (!agentDisease.equals("")) {
				action = "Select Include Agents And Diseases value";
				if (reports.verifyPresent_RO7301DiseaseList(driver, properties) != null) {
					((JavascriptExecutor) driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
					Thread.sleep(properties.waitShort);
					reports.waitForDisabledElement(driver, reports.getElement_RO7301DiseaseLabel(driver, properties),
							properties);
					reports.click_RO7301DiseaseLabel(properties);
					reports.waitForDisabledElement(driver, reports.getElement_RO7301DiseaseList(driver, properties),
							properties);

					// Thread.sleep(Properties.waitShort);
					// reports.select_RO7040GradeList(grade);
					WebElement diseaseList = reports.getElement_RO7301DiseaseList(driver, properties);
					List<WebElement> options = diseaseList.findElements(By.xpath("//following::li"));
					for (WebElement option : options) {
						if (option.getText().equalsIgnoreCase(agentDisease)) {
							((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);
							break;
						}
					}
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

			action = "Verify RO7301 generated successfully";
			if (res != null) {
				boolean result = Pattern.compile("\\d{10}").matcher(res).find();
				if (result) {
					test.pass(action + " - verified");
				} else {
					test.fail(action + "10 digit client id - is not in report text");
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
