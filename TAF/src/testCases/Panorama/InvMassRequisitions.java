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

public class InvMassRequisitions extends BaseTestCase {

	public String SearchTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Inventory Mass Requisitions Search [Navigate]";
			appModules.Panorama.INVMassReqAction.NavigateMassReqSearch(driver, properties, test);

			// Click Search
			action = "Inventory Mass Requisitions Search [Search]";
			if (appModules.Panorama.INVMassReqAction.SearchMassReq(driver,  properties, test, "")) {
				test.pass(action);
			}else {
				if(appModules.Panorama.INVMassReqAction.SearchMassReqByStatus(driver, properties, test, "Shipped")) {
					test.pass(action);
				}else {
					test.fail(action);
				}
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;

	}

	public String CreateTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Inventory Mass Requisitions Create [Navigate]";
			appModules.Panorama.INVMassReqAction.NavigateMassReqMaintain(driver,  properties, test);

			// Verify Page
			action = "Inventory Mass Requisitions Maintain [Verify Page]";
			appModules.Panorama.INVMassReqAction.ValidateMaintainMassRequisitionPage(driver,  properties, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;

	}

	
}
