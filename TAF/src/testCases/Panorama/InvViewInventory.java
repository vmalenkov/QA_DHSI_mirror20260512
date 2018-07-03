package testCases.Panorama;

import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.Calendar;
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

public class InvViewInventory extends BaseTestCase {
	
	public String SearchTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [View Inventory - Navigate]";
			appModules.Panorama.INVViewInventoryAction.NavigateViewInventory(driver, test);

			action = "Product Inventory - Search Holding Point Inventory [Verify Page]";
			appModules.Panorama.INVViewInventoryAction.ValidateINV_HPInventorySrchPg(driver, test);
			
			action = "Product Inventory - Search Holding Point Inventory [Search]";
			appModules.Panorama.INVViewInventoryAction.NavigateSearch(driver, test);
			Calendar cal;
			
			if (!appModules.Panorama.INVViewInventoryAction.VerifyFistRowFound(driver, test)){
				action = "Product Inventory - Search Holding Point Inventory [Set Expiery From Date]";
				
				cal = Calendar.getInstance();
			    cal.add(Calendar.MONTH, -1);
			    //Date date = cal.getTime();
			    
				appModules.Panorama.INVViewInventoryAction.SetExpieryFromDate(driver, test,
										String.valueOf(cal.get(Calendar.YEAR)),
										String.valueOf(cal.get(Calendar.MONTH) +1),
										String.valueOf(cal.get(Calendar.DATE)));
				
				action = "Product Inventory - Search Holding Point Inventory [Search]";
				appModules.Panorama.INVViewInventoryAction.NavigateSearch(driver, test);
			}
			
			if (!appModules.Panorama.INVViewInventoryAction.VerifyFistRowFound(driver, test)){
				action = "Product Inventory - Search Holding Point Inventory [Set Expiery From Date]";
				
				cal = Calendar.getInstance();
			    cal.add(Calendar.DATE, -7);
			    //Date date = cal.getTime();
			    
				appModules.Panorama.INVViewInventoryAction.SetExpieryFromDate(driver, test,
										String.valueOf(cal.get(Calendar.YEAR)),
										String.valueOf(cal.get(Calendar.MONTH) +1),
										String.valueOf(cal.get(Calendar.DATE)));
				
				action = "Product Inventory - Search Holding Point Inventory [Search]";
				appModules.Panorama.INVViewInventoryAction.NavigateSearch(driver, test);
			}
			
			if (!appModules.Panorama.INVViewInventoryAction.VerifyFistRowFound(driver, test)){
				action = "Product Inventory - Search Holding Point Inventory [Set Expiery From Date]";
				appModules.Panorama.INVViewInventoryAction.NavigateHPSearch(driver, test);
				appModules.Panorama.INVHPPAction.AddHoldingPoint(driver, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "");
								
				action = "Product Inventory - Search Holding Point Inventory [Search]";
				appModules.Panorama.INVViewInventoryAction.NavigateSearch(driver, test);
			}
			
			if (!appModules.Panorama.INVViewInventoryAction.VerifyFistRowFound(driver, test)){
				action = "Product Inventory - Search Holding Point Inventory [Set ProdAltID]";
				appModules.Panorama.INVViewInventoryAction.SetProdAltID(driver, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
								
				action = "Product Inventory - Search Holding Point Inventory [Search]";
				appModules.Panorama.INVViewInventoryAction.NavigateSearch(driver, test);
			}
			
			if (!appModules.Panorama.INVViewInventoryAction.VerifyFistRowFound(driver, test)){
				throw new Exception(action + " - cannot find record or search returns too many records");
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			appModules.Panorama.INVViewInventoryAction.acceptAlert(driver);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;

	}

	public String HPLDetailsTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);	
			action = "Product Inventory - Search Holding Point Inventory [Search]";
			appModules.Panorama.INVViewInventoryAction.NavigateSearch(driver, test);
			
			//if(appModules.Panorama.INVViewInventoryAction.)
			action = "Product Inventory - Search Holding Point Inventory [Select ResultsFistRow]";
			appModules.Panorama.INVViewInventoryAction.SelectResultsFistRow(driver, test);

			action = "Product Inventory - Search Holding Point Inventory [Navigate ShowHPLDetails]";
			appModules.Panorama.INVViewInventoryAction.NavigateShowHPLDetails(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "Product Inventory - Holding Point Location Details [Verify Page]";
				appModules.Panorama.INVViewInventoryAction.ValidateINV_ProdInvHPLDetPg(driver, test);

				action = "Product Inventory - Holding Point Location Details [Close]";
				appModules.Panorama.INVViewInventoryAction.NavigateShowHPLDetailsClose(driver, test);
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			appModules.Panorama.INVViewInventoryAction.acceptAlert(driver);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;

	}

	public String ProductDetailsTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Product Inventory - Search Holding Point Inventory [Search]";
			appModules.Panorama.INVViewInventoryAction.NavigateSearch(driver, test);

			action = "Product Inventory - Search Holding Point Inventory [Select ResultsFistRow]";
			appModules.Panorama.INVViewInventoryAction.SelectResultsFistRow(driver, test);

			action = "Product Inventory - Search Holding Point Inventory [Navigate ShowProductDetails]";
			appModules.Panorama.INVViewInventoryAction.NavigateShowProductDetails(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "Product Inventory - Product Details [Verify Page]";
				appModules.Panorama.INVViewInventoryAction.ValidateINV_ProdInvProdDetPg(driver, test);

				action = "Product Inventory - Product Details [Close]";
				appModules.Panorama.INVViewInventoryAction.NavigateShowProductDetailsClose(driver, test);
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			appModules.Panorama.INVViewInventoryAction.acceptAlert(driver);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;

	}

	public String QtyInDosesTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Product Inventory - Search Holding Point Inventory [Search]";
			appModules.Panorama.INVViewInventoryAction.NavigateSearch(driver, test);

			action = "Product Inventory - Search Holding Point Inventory [Select ResultsFistRow]";
			appModules.Panorama.INVViewInventoryAction.SelectResultsFistRow(driver, test);

			action = "Product Inventory - Search Holding Point Inventory [Navigate ShowQTYInDoses]";
			appModules.Panorama.INVViewInventoryAction.NavigateShowQTYInDoses(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "Product Inventory - Quantity In Doses [Verify Page]";
				appModules.Panorama.INVViewInventoryAction.ValidateINV_ProdInvQTYInDssPg(driver, test);

				action = "Product Inventory - Quantity In Doses [Close]";
				appModules.Panorama.INVViewInventoryAction.NavigateShowQTYInDosesClose(driver, test);
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			appModules.Panorama.INVViewInventoryAction.acceptAlert(driver);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;

	}	
}
