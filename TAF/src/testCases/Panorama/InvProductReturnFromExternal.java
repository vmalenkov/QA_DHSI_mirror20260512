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

public class InvProductReturnFromExternal extends BaseTestCase {

	public String ManageReturnTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Returns From External / Manage Returns - Navigate]";
			appModules.Panorama.INVProductReturnsFromExternalAction.NavigateManageReturns(driver, test);

			action = "Return Product From External Customer Search [Verify Page]";
			appModules.Panorama.INVProductReturnsFromExternalAction.ValidateINVSrchRtnFrmExtlMngPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "Return Product From External Customer Search [Select Status - Pending Receipt]";
				appModules.Panorama.INVProductReturnsFromExternalAction.SelectManageReturnSrchPgStatus(driver, test, "Pending Receipt");

				action = "Return Product From External Customer Search [Search Returns]";
				appModules.Panorama.INVProductReturnsFromExternalAction.NavigateManageReturnSrchPgSearch(driver, test);

				if (!appModules.Panorama.INVProductReturnsFromExternalAction.VerifyManageReturnSrchPgReturnFound(driver, test)) {
					action = "Return Product From External Customer Search [Select ManageReturnSrchPgOverrideHPSecurity]";
					appModules.Panorama.INVProductReturnsFromExternalAction.SelectManageReturnSrchPgOverrideHPSecurity(driver, test, true);

					action = "Return Product From External Customer Search [Search Returns]";
					appModules.Panorama.INVProductReturnsFromExternalAction.NavigateManageReturnSrchPgSearch(driver, test);
				}

				if (appModules.Panorama.INVProductReturnsFromExternalAction.VerifyManageReturnSrchPgReturnFound(driver, test)) {
					action = "Return Product From External Customer Search [Navigate Return ID]";
					appModules.Panorama.INVProductReturnsFromExternalAction.NavigateManageReturnSrchPgReturnIDLink(driver, test);
//TODO: Check return details page
					if (test.getStatus() == Status.PASS) {
						action = "Return Product From External Customer [Verify Page]";
						appModules.Panorama.INVProductReturnsFromExternalAction.ValidateINV_RtnFrmExtlPg(driver, test);

						action = "Return Product From External Customer [Cancel Edit Return]";
						appModules.Panorama.INVProductReturnsFromExternalAction.NavigateINV_RtnFrmExtlPgCancell(driver, test);
					}
				} else {
					test.info(action + " - cannot find Pending Receipt Return");
				}

//TODO: Create New Return
				action = "Return Product From External Customer Search [Add Ship From HP]";
				appModules.Panorama.INVProductReturnsFromExternalAction.NavigateShipFromHPSearch(driver, test);
				appModules.Panorama.INVHPPAction.AddHoldingPoint(driver, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1),
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));

//				action = "Return Product To Holding Point Search [Select Ship To HP]";
//				appModules.Panorama.INVProductReturnsToHPAction.SelectShipToHP(driver, test, "OGPMSS");

				action = "Return Product From External Customer Search [Create New Return]";
				appModules.Panorama.INVProductReturnsFromExternalAction.NavigateManageReturnSrchPgCreateNewReturn(driver, test);

				action = "Return Product From External Customer [Verify Page]";
				appModules.Panorama.INVProductReturnsFromExternalAction.ValidateINV_RtnFrmExtlPg(driver, test);

				action = "Return Product From External Customer [Cancel Edit Return]";
				appModules.Panorama.INVProductReturnsFromExternalAction.NavigateINV_RtnFrmExtlPgCancell(driver, test);
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			appModules.BaseAction.acceptAlert(driver);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;
	}
}
