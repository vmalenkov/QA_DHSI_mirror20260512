package testCases.Panorama;

import java.awt.event.KeyEvent;
import java.io.IOException;
//import java.util.concurrent.TimeUnit;
import java.util.Date;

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

	public String ManageCount_CreateNewTest(WebDriver driver, String dataRowNumber,
			ExtentReports report, ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "PhysicalInventory [Manage Count Navigate]";
			appModules.Panorama.INVPhysicalInventoryAction.NavigateSearchAddPhysicalInventoryCount(driver, test);

			// Verify Page
			action = "Search / Add Physical Inventory Count [Verify Page]";
			appModules.Panorama.INVPhysicalInventoryAction.ValidateINV_SearchAddPhInCntPg(driver, test);

			action = "Search / Add Physical Inventory Count [Create New Count Navigate]";
			appModules.Panorama.INVPhysicalInventoryAction.NavigateCreateNewCount(driver, test);

			action = "Create/Edit Count Parameters [Verify Page]";
			appModules.Panorama.INVPhysicalInventoryAction.ValidateINV_CreateEditCntPrPg(driver, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;

	}

	public String EnterRecountCountTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "PhysicalInventory [Recount Data Navigate]";
			appModules.Panorama.INVPhysicalInventoryAction.NavigateEnterRecountData(driver, test);

			// Verify Page
			action = "Search / Add Physical Inventory Count [Verify Page]";
			appModules.Panorama.INVPhysicalInventoryAction.ValidateINV_PhsInvCntRecountPg(driver, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;

	}

	public String ProcessVarianceReportTest(WebDriver driver, String dataRowNumber,
			ExtentReports report, ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "PhysicalInventory [Process Variance Report Navigate]";
			appModules.Panorama.INVPhysicalInventoryAction.NavigateProcessVarianceReport(driver, test);

			// Verify Page
			action = "Reconcile Variance Parameters [Verify Page]";
			appModules.Panorama.INVPhysicalInventoryAction.ValidateINV_RecncVarncPrmPg(driver, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;

	}

}
