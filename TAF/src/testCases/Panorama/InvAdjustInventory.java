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

public class InvAdjustInventory extends BaseTestCase {

	public String SearchTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
			result = "Pass";

			action = "AdjustInventory [Navigate]";
			appModules.Panorama.INVAdjustInventoryAction.NavigateAdjustInventory(driver, properties, test);
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
			// Verify Page
			action = "Inventory Adjustments and Reconciliation [Inventory Item Search - Verify Page]";
			appModules.Panorama.INVAdjustInventoryAction.ValidateINV_AdjsInvItmSearchPg(driver,  properties, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;

	}

	public String AdjustInventorySubTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder, String ReconciliationType, String HPType, String CICode) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "AdjustInventory [Navigate]";
			appModules.Panorama.INVAdjustInventoryAction.NavigateAdjustInventory(driver,  properties, test);

			// Verify Page
			action = "Inventory Adjustments and Reconciliation [Inventory Item Search - Verify Page]";
			appModules.Panorama.INVAdjustInventoryAction.ValidateINV_AdjsInvItmSearchPg(driver,  properties, test);

			// Select Cold Chain Adjustment type
			action = "Inventory Adjustments and Reconciliation [Reconciliation Type - Select]";
			appModules.Panorama.INVAdjustInventoryAction.SelectReconciliationType(driver,  properties, test, ReconciliationType);

			// Search HP
			action = "Inventory Adjustments and Reconciliation [HPSearch - Navigate]";
			appModules.Panorama.INVAdjustInventoryAction.NavigateHPSearch(driver,  properties, test);
			action = "HP Search [Add HP]";
			appModules.Panorama.INVHPPAction.AddHoldingPoint(driver,  properties, test, HPType, "");
			action = "Inventory Adjustments and Reconciliation [ HP - Verify]";
			appModules.Panorama.INVAdjustInventoryAction.VerifyHPTextBox(driver,  properties, test, "");

			if (test.getStatus() == Status.PASS) {
				// continue
				// TODO:Search CI
				action = "Inventory Adjustments and Reconciliation [CISearch - Navigate]";
				appModules.Panorama.INVAdjustInventoryAction.NavigateCISearch(driver,  properties, test);
				action = "HP Search [Add CI]";
				appModules.Panorama.INV_CatalogueItemAction.AddCI(driver,  properties, test, CICode, "");
				action = "Inventory Adjustments and Reconciliation [ CI Code - Verify]";
				appModules.Panorama.INVAdjustInventoryAction.VerifyCICodeTextBox(driver,  properties, test, "");

				if (test.getStatus() == Status.PASS) {
					// New Adjust
					action = "Inventory Adjustments and Reconciliation [ NewAdjust Navigate]";
					appModules.Panorama.INVAdjustInventoryAction.NavigateNewAdjust(driver,  properties, test);
				}
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;

	}

	public String ColdChainAdjustmentTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			driver.manage().timeouts().implicitlyWait(properties.waitLong, TimeUnit.MILLISECONDS);

			result = AdjustInventorySubTest(driver,  properties, ExcelUtils, dataRowNumber, report, test, result, reportFolder,
					"Cold Chain Adjustment",ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));

			if (test.getStatus() == Status.PASS) {
				action = "Inventory Adjustments and Reconciliation [Adjust Cold-Chain Quantity - Verify Page]";
				appModules.Panorama.INVAdjustInventoryAction.ValidateINV_AdjustCldChnQtyPg(driver,  properties, test);
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;

	}

	public String ValueAdjustmentTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			result = AdjustInventorySubTest(driver,  properties, ExcelUtils, dataRowNumber, report, test, result, reportFolder,
					"Value Adjustment",ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));

			if (test.getStatus() == Status.PASS) {
				action = "Inventory Adjustments and Reconciliation [Value Adjustment Details - Verify Page]";
				appModules.Panorama.INVAdjustInventoryAction.ValidateINV_ValueAdjDetailsPg(driver,  properties, test);

				if (test.getStatus() == Status.PASS) {
					action = "Inventory Adjustments and Reconciliation [Value Adjustment Details - Fill GrossAdjustmentAmount]";
					appModules.Panorama.INVAdjustInventoryAction.FillGrossAdjustmentAmount(driver,  properties, test, "100");

					action = "Inventory Adjustments and Reconciliation [Value Adjustment Details - Navigate AdjustWeightedAverageCost]";
					appModules.Panorama.INVAdjustInventoryAction.NavigateAdjustWeightedAverageCost(driver,  properties, test);

					action = "Inventory Adjustments and Reconciliation [PostAdjustment - Verify Page]";
					appModules.Panorama.INVAdjustInventoryAction.ValidateINV_PostAdjPage(driver,  properties, test);
				}
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;

	}

	public String QOHAdjustmentTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			result = AdjustInventorySubTest(driver,  properties, ExcelUtils, dataRowNumber, report, test, result, reportFolder,
					"Quantity On Hand Adjustment","","");

			if (test.getStatus() == Status.PASS) {
				action = "Inventory Adjustments and Reconciliation [QOH Adjustment Details - Verify Page]";
				appModules.Panorama.INVAdjustInventoryAction.ValidateINV_QOHAdjDetailsPg(driver,  properties, test);

				if (test.getStatus() == Status.PASS) {
					action = "Inventory Adjustments and Reconciliation [Add Product - Navigate]";
					appModules.Panorama.INVAdjustInventoryAction.NavigateQOHAdjustmentsAddProduct(driver,  properties, test);

					action = "Inventory Adjustments and Reconciliation [Add Product - Verify Page]";
					appModules.Panorama.INVAdjustInventoryAction.ValidateINV_QOHAdjAddProductPg(driver,  properties, test);

				}
			}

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
