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

public class InvProductReturnToHP extends BaseTestCase {

	public String ManageReturnTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
/*			action = "Inventory Setup [Returns To HP / Manage Returns - Navigate]";
			appModules.Panorama.INVProductReturnsToHPAction.NavigateManageReturns(driver, test);

			action = "Return Product To Holding Point Search [Verify Page]";
			appModules.Panorama.INVProductReturnsToHPAction.ValidateINV_SrchRtnPrdToHPPg(driver, test);*/
			
			NavigateSearchReturnTest(driver, dataRowNumber, report, test,result, reportFolder);

			if (test.getStatus() == Status.PASS) {
				action = "Return Product To Holding Point Search [Select Status - Shipped]";
				appModules.Panorama.INVProductReturnsToHPAction.SelectStatus(driver, test, "Shipped");

				action = "Return Product To Holding Point Search [Search Returns]";
				appModules.Panorama.INVProductReturnsToHPAction.NavigateSearch(driver, test);

				if (!appModules.Panorama.INVProductReturnsToHPAction.VerifyReturnFound(driver, test)) {
					action = "Search / Add Requisition Produc [Select ManageReturnSrchPgOverrideHPSecurity]";
					appModules.Panorama.INVProductReturnsToHPAction.SelectOverrideHPSecurity(driver, test, true);

					action = "Return Product To Holding Point Search [Search Returns]";
					appModules.Panorama.INVProductReturnsToHPAction.NavigateSearch(driver, test);
				}

				if (appModules.Panorama.INVProductReturnsToHPAction.VerifyReturnFound(driver, test)) {
					action = "Return Product To Holding Point Search [Navigate Return ID]";
					appModules.Panorama.INVProductReturnsToHPAction.NavigateRequisitionIDLink(driver, test);

					if (test.getStatus() == Status.PASS) {
						action = "Return Product to Holding Point [Verify Page]";
						appModules.Panorama.INVProductReturnsToHPAction.ValidateINV_RtnProdToHPPg(driver, test);

						action = "Return Product to Holding Point [Cancel Edit Return]";
						appModules.Panorama.INVProductReturnsToHPAction.NavigateRtnProdToHPPgCancell(driver, test);
					}
				} else {
					test.info(action + " - cannot find Shipped Return");
				}

				// Create New Return
/*				action = "Return Product To Holding Point Search [Add Ship From HP]";
				appModules.Panorama.INVProductReturnsToHPAction.NavigateShipFromHPSearch(driver, test);
				appModules.Panorama.INVHPPAction.AddHoldingPoint(driver, test, "", "");

				action = "Return Product To Holding Point Search [Select Ship To HP]";
				appModules.Panorama.INVProductReturnsToHPAction.SelectShipToHP(driver, test, "OGPMSS");

				action = "Return Product To Holding Point Search [Create New Return]";
				appModules.Panorama.INVProductReturnsToHPAction.NavigateCreateNewReturn(driver, test);

				action = "Return Product to Holding Point [Verify Page]";
				appModules.Panorama.INVProductReturnsToHPAction.ValidateINV_RtnProdToHPPg(driver, test);

				action = "Return Product to Holding Point [Cancel Edit Return]";
				appModules.Panorama.INVProductReturnsToHPAction.NavigateRtnProdToHPPgCancell(driver, test);*/
				
				CreateReturnTest(driver, dataRowNumber, report, test, result,  reportFolder);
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
	
	public String NavigateSearchReturnTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Returns To HP / Manage Returns - Navigate]";
			appModules.Panorama.INVProductReturnsToHPAction.NavigateManageReturns(driver, test);

			action = "Return Product To Holding Point Search [Verify Page]";
			appModules.Panorama.INVProductReturnsToHPAction.ValidateINV_SrchRtnPrdToHPPg(driver, test);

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

	public String CreateReturnTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			if (test.getStatus() == Status.PASS) {
				// Create New Return
				action = "Return Product To Holding Point Search [Add Ship From HP]";
				appModules.Panorama.INVProductReturnsToHPAction.NavigateShipFromHPSearch(driver, test);
				appModules.Panorama.INVHPPAction.AddHoldingPoint(driver, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1),
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));

				action = "Return Product To Holding Point Search [Select Ship To HP]";
				appModules.Panorama.INVProductReturnsToHPAction.SelectShipToHP(driver, test, "OGPMSS");

				action = "Return Product To Holding Point Search [Create New Return]";
				appModules.Panorama.INVProductReturnsToHPAction.NavigateCreateNewReturn(driver, test);

				action = "Return Product to Holding Point [Verify Page]";
				appModules.Panorama.INVProductReturnsToHPAction.ValidateINV_RtnProdToHPPg(driver, test);

				action = "Return Product to Holding Point [Cancel Edit Return]";
				appModules.Panorama.INVProductReturnsToHPAction.NavigateRtnProdToHPPgCancell(driver, test);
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
	
	public String ApproveReturnTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Returns To HP / Approve - Navigate]";

			driver.navigate().refresh();
			appModules.BaseAction.acceptAlert(driver);
			appModules.Panorama.INVProductReturnsToHPAction.NavigateApprove(driver, test);

			action = "Search Returns [Verify Page]";
			appModules.Panorama.INVProductReturnsToHPAction.ValidateINV_SrchRtnToHPApprPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "Search Returns [Select Status - Pending Approval]";
				appModules.Panorama.INVProductReturnsToHPAction.SelectApprovePgStatus(driver, test, "Pending Approval");

				action = "Search Returns [Search Returns]";
				appModules.Panorama.INVProductReturnsToHPAction.NavigateApprovePgSearch(driver, test);

				if (!appModules.Panorama.INVProductReturnsToHPAction.VerifyApprovePgReturnFound(driver, test)) {
					action = "Search Returns [Select Override HP Security]";
					appModules.Panorama.INVProductReturnsToHPAction.SelectApprovePgOverrideHPSecurity(driver, test,
							true);

					action = "Search Returns [Search Returns]";
					appModules.Panorama.INVProductReturnsToHPAction.NavigateApprovePgSearch(driver, test);
				}

				if (appModules.Panorama.INVProductReturnsToHPAction.VerifyApprovePgReturnFound(driver, test)) {
					action = "Search Returns [Select Return]";
					appModules.Panorama.INVProductReturnsToHPAction.SelectApproveReturnSearchResultRadioButton(driver,
							test);

					action = "Search Returns [Select Return]";
					appModules.Panorama.INVProductReturnsToHPAction.NavigateApproveReturn(driver, test);

					if (test.getStatus() == Status.PASS) {
						action = "Approve Return [Verify Page]";
						appModules.Panorama.INVProductReturnsToHPAction.ValidateINV_RtnProdToHPApprPg(driver, test);

						action = "Approve Return [Cancel]";
						appModules.Panorama.INVProductReturnsToHPAction.NavigateRtnProdToHPPgApprovePgCancell(driver,
								test);
					}
				} else {
					test.info(action + " - cannot find Pending Approval");
				}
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

	public String PickPackShipTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Returns To HP / Pick/Pack/Ship - Navigate]";
			appModules.Panorama.INVProductReturnsToHPAction.NavigatePickPackShip(driver, test);

			action = "Search Pick / Ship Returns  [Verify Page]";
			appModules.Panorama.INVProductReturnsToHPAction.ValidateINVSrchRtnToHPPckShpPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "Search Pick / Ship Returns [Select Status - Packed]";
				appModules.Panorama.INVProductReturnsToHPAction.SelectPickShipPgStatus(driver, test, "Packed");

				action = "Search Pick / Ship Returns [Search Returns]";
				appModules.Panorama.INVProductReturnsToHPAction.NavigatePickShipPgSearch(driver, test);

				if (!appModules.Panorama.INVProductReturnsToHPAction.VerifyPickShipPgReturnFound(driver, test)) {
					action = "Search Pick / Ship Returns [Select Override HP Security]";
					appModules.Panorama.INVProductReturnsToHPAction.SelectPickShipPgOverrideHPSecurity(driver, test,
							true);

					action = "Search Pick / Ship Returns [Search Returns]";
					appModules.Panorama.INVProductReturnsToHPAction.NavigatePickShipPgSearch(driver, test);
				}

				if (appModules.Panorama.INVProductReturnsToHPAction.VerifyPickShipPgReturnFound(driver, test)) {
					action = "Search Pick / Ship Returns [Select Return]";
					appModules.Panorama.INVProductReturnsToHPAction.SelectSrchRtnToHPPckShpPgResultCheckBox(driver,
							test);

					if (test.getStatus() == Status.PASS) {
						action = "Search Pick / Ship Returns [Navigate Pick List]";
						appModules.Panorama.INVProductReturnsToHPAction.NavigatePickList(driver, test);

						if (test.getStatus() == Status.PASS) {
							action = "Pick / Ship Return [Verify Page]";
							appModules.Panorama.INVProductReturnsToHPAction.ValidateINV_RtnToHPPickShpPg(driver, test);

							action = "Pick / Ship Return [Cancel]";
							appModules.Panorama.INVProductReturnsToHPAction.NavigatePickShipReturnPgCancell(driver,
									test);
						}

						// TODO: reselect the row
						if (appModules.Panorama.INVProductReturnsToHPAction.VerifyPickShipPgReturnFound(driver, test)) {
							action = "Search Pick / Ship Returns [Select Return]";
							appModules.Panorama.INVProductReturnsToHPAction.SelectSrchRtnToHPPckShpPgResultCheckBox(driver,
									test);
							
							action = "Search Pick / Ship Returns [Navigate Pack/Ship]";
							appModules.Panorama.INVProductReturnsToHPAction.NavigatePackShip(driver, test);

							if (test.getStatus() == Status.PASS) {
								action = "Pack Return [Verify Page]";
								appModules.Panorama.INVProductReturnsToHPAction.ValidateINV_RtnToHPPackPg(driver, test);

								action = "Pack Return [Cancel]";
								appModules.Panorama.INVProductReturnsToHPAction.NavigatePackReturnPgCancell(driver,
										test);
							}
						}
					}
				} else {
					test.info(action + " - cannot find Pending Approval");
				}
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
