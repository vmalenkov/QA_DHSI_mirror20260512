package appModules.Panorama;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.reporters.Files;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class INV_ROBaseAction extends BaseAction {
	protected static int DefaultListElementIndex = 1;
	
	public static void ValidateINV_ReportFilterPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		// boolean isPass = true;
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg = (pageObjects.Panorama.INV_ReportFilterPg) BasePage
					.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			action = "INV_ReportFilterPg [GenerateReportNowButton]";
			if (INV_ReportFilterPg.verifyPresent_GenerateReportNowButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [ScheduleReportButton]";
			if (INV_ReportFilterPg.verifyPresent_ScheduleReportButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [ResetButton]";
			if (INV_ReportFilterPg.verifyPresent_ResetButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [ReturnButton]";
			if (INV_ReportFilterPg.verifyPresent_ReturnButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void GenerateReportNow(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg = (pageObjects.Panorama.INV_ReportFilterPg) BasePage
					.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);
			action = "RO0010 [Select HPC By Ind]";
			INV_ReportFilterPg.click_GenerateReportNowButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
		}
	}

	// res = BaseAction.postFormData(driver, Properties.host, request, "POST",
	// Properties.user, Properties.psw, BaseAction.buildRequest(driver,
	// "displayreport"), "pdf").replaceAll("[^A-Za-z0-9]+", "");
	// System.out.println(res);
	
	public static void GenerateReportNowAndVerify(WebDriver driver, Properties properties, ExtentTest test, String formId,
			String expectedValue, String reportName) throws Exception {
		GenerateReportNowAndVerify(driver, properties, test, properties.boReportRequest, formId,
				expectedValue, reportName);
	}

	public static void GenerateReportNowAndVerify(WebDriver driver, Properties properties, ExtentTest test, String request, String formId,
			String expectedValue, String reportName) throws Exception {
		String action = "";
		try {

			// String request =
			// "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
			// String request =
			// "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
			// String formId = excel , pdf
			action = "Generate Report Now [" + reportName + "]";
			long unixTime = System.currentTimeMillis();
			String report = BaseAction.postFormData(driver, properties, properties.host, request, "POST", properties.user,
					properties.psw, BaseAction.buildRequest(driver, "displayreport"), formId)
					.replaceAll("[^A-Za-z0-9]+", "");
			unixTime = System.currentTimeMillis() - unixTime;
			if (report.isEmpty()) {
				test.fail(action + " - not generated [processing time (ms)=" + String.valueOf(unixTime) + "]");
				return;
			}
			test.pass(action + " - generated [processing time =" + String.valueOf(unixTime)
							 + " ms; size =" + String.valueOf(report.length()) 
							 + " chars/" + String.valueOf(report.getBytes().length) +" bytes]");
			
			//TODO: save report
/*			String resultsPath = properties.testSuite.substring(0, properties.testSuite.lastIndexOf("/")-1) + reportName;
			byte[] buffer;
			File targetFile;
			OutputStream outStream;
			
			//TODO: save report
			resultsPath += ".pdf";				
			buffer = new byte[inputStream.available()];
			inputStream.read(buffer);			 
		    targetFile = new File(resultsPath);
		    outStream = new FileOutputStream(targetFile);
		    outStream.write(buffer);*/
			
			if (!expectedValue.isEmpty()) {
				action = "Verify Report [" + reportName + "]";
				if (report.toLowerCase().contains(expectedValue.toLowerCase().replaceAll("[^a-z0-9]",""))) {
					test.pass(action + " - verified");
				} else {
					test.fail(action + " - expected value [" + expectedValue + "] not found in the report txt ["
							+ report + "]");
				}
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
		}
	}

}
