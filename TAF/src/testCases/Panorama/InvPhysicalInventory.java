package testCases.Panorama;

import java.awt.event.KeyEvent;
import java.io.IOException;
//import java.util.concurrent.TimeUnit;
import java.util.Date;
import java.util.concurrent.TimeUnit;

//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import testCases.BaseTestCase;
//import appModules.EnterPINAction;
//import pageObjects.EnterPINPage;
//import pageObjects.UserPolicyPage;
import utility.ExcelUtils;
import utility.Properties;
import utility.ScreenShot;
import utility.Util;

public class InvPhysicalInventory extends BaseTestCase {

	public String ManageCount_CreateNewTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,
			ExtentReports report, ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "PhysicalInventory [Manage Count Navigate]";
			appModules.Panorama.INVPhysicalInventoryAction.NavigateSearchAddPhysicalInventoryCount(driver, properties, test);

			// Verify Page
			action = "Search / Add Physical Inventory Count [Verify Page]";
			appModules.Panorama.INVPhysicalInventoryAction.ValidateINV_SearchAddPhInCntPg(driver, properties, test);

			action = "Search / Add Physical Inventory Count [Create New Count Navigate]";
			appModules.Panorama.INVPhysicalInventoryAction.NavigateCreateNewCount(driver, properties, test);

			action = "Create/Edit Count Parameters [Verify Page]";
			appModules.Panorama.INVPhysicalInventoryAction.ValidateINV_CreateEditCntPrPg(driver, properties, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;

	}

	public String EnterRecountCountTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
			result = "Pass";

			action = "PhysicalInventory [Recount Data Navigate]";
			appModules.Panorama.INVPhysicalInventoryAction.NavigateEnterRecountData(driver, properties, test);

			// Verify Page
			action = "Search / Add Physical Inventory Count [Verify Page]";
			appModules.Panorama.INVPhysicalInventoryAction.ValidateINV_PhsInvCntRecountPg(driver, properties, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;

	}

	public String ProcessVarianceReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,
			ExtentReports report, ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "PhysicalInventory [Process Variance Report Navigate]";
			appModules.Panorama.INVPhysicalInventoryAction.NavigateProcessVarianceReport(driver, properties, test);

			// Verify Page
			action = "Reconcile Variance Parameters [Verify Page]";
			appModules.Panorama.INVPhysicalInventoryAction.ValidateINV_RecncVarncPrmPg(driver, properties, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;

	}

}
