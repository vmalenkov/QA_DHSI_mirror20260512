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

public class InvViewRecall extends BaseTestCase {

	public String SearchProcessManufacturerRecallTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Maintenance [View Recall - Navigate]";
			appModules.Panorama.INVViewRecallAction.NavigateViewRecall(driver, properties, test);

			action = "Search Process Manufacturer Recall [Verify Page]";
			appModules.Panorama.INVViewRecallAction.ValidateINVSrchPrcManfRecallPg(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Search Process Manufacturer Recall [Search Recall]";
				appModules.Panorama.INVViewRecallAction.NavigateSearch(driver, properties, test);

				if (appModules.Panorama.INVViewRecallAction.VerifyRecallFound(driver, properties, test)) {
					action = "Search Process Manufacturer Recall [Select Recall]";
					appModules.Panorama.INVViewRecallAction.SelectResultsFistRow(driver, properties, test);
					
					action = "Search Process Manufacturer Recall [Navigate View Recall]";
					appModules.Panorama.INVViewRecallAction.NavigateViewRecallDetails(driver, properties, test);
	
					action = "Process Manufacturer Recall [Verify Page]";
					appModules.Panorama.INVViewRecallAction.ValidateINV_PrcManfRecallPg(driver, properties, test);
				} else {
					test.info(action + " - cannot find Shipped Return");
				}
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.BaseAction.acceptAlert(driver,properties);
		}
		Util.printLog(test, action + " - " + result, 5,properties);
		return result;
	}
}
