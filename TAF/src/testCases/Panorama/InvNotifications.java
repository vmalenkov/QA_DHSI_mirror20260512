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

public class InvNotifications extends BaseTestCase {

	public String SearchJNsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Notifications SearchJNs [Navigate]";
			appModules.Panorama.INVNotificationsAction.NavigateSearchJNs(driver, properties, test);

			// Verify Page
			action = "Notifications SearchJNs [Verify Page]";
			appModules.Panorama.INVNotificationsAction.ValidateSearchJNsPage(driver,  properties, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;

	}

	public String ViewDraftJNsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Notifications ViewDraftJNs [Navigate]";
			appModules.Panorama.INVNotificationsAction.NavigateViewDraftJNs(driver,  properties, test);

			// Verify Page
			action = "Notifications ViewDraftJNs [Verify Page]";
			appModules.Panorama.INVNotificationsAction.ValidateViewDraftJNsPage(driver,  properties, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;

	}

	public String ViewPostedJNsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Notifications ViewPostedJNs [Navigate]";
			appModules.Panorama.INVNotificationsAction.NavigateViewPostedJNs(driver,  properties, test);

			// Verify Page
			action = "Notifications ViewPostedJNs [Verify Page]";
			appModules.Panorama.INVNotificationsAction.ValidateViewPostedJNsPage(driver,  properties, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;

	}

	public String CreateNewJNTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Notifications CreateNewJN [Navigate]";
			appModules.Panorama.INVNotificationsAction.NavigateCreateNewJN(driver,  properties, test);

			// Verify Page
			action = "Notifications CreateNewJN [Verify Page]";
			appModules.Panorama.INVNotificationsAction.ValidateCreateNewJNPage(driver,  properties, test);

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
