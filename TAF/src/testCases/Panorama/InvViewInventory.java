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
	
	public String SearchTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [View Inventory - Navigate]";
			appModules.Panorama.INVViewInventoryAction.NavigateViewInventory(driver, properties, test);

			action = "Product Inventory - Search Holding Point Inventory [Verify Page]";
			appModules.Panorama.INVViewInventoryAction.ValidateINV_HPInventorySrchPg(driver, properties, test);
			
			action = "Product Inventory - Search Holding Point Inventory [Search]";
			appModules.Panorama.INVViewInventoryAction.NavigateSearch(driver, properties, test);
			Calendar cal;
			
			if (!appModules.Panorama.INVViewInventoryAction.VerifyFistRowFound(driver, properties, test)){
				action = "Product Inventory - Search Holding Point Inventory [Set Expiery From Date]";
				
				cal = Calendar.getInstance();
			    cal.add(Calendar.MONTH, -1);
			    //Date date = cal.getTime();
			    
				appModules.Panorama.INVViewInventoryAction.SetExpieryFromDate(driver, properties, test,
										String.valueOf(cal.get(Calendar.YEAR)),
										String.valueOf(cal.get(Calendar.MONTH) +1),
										String.valueOf(cal.get(Calendar.DATE)));
				
				action = "Product Inventory - Search Holding Point Inventory [Search]";
				appModules.Panorama.INVViewInventoryAction.NavigateSearch(driver, properties, test);
			}
			
			if (!appModules.Panorama.INVViewInventoryAction.VerifyFistRowFound(driver, properties, test)){
				action = "Product Inventory - Search Holding Point Inventory [Set Expiery From Date]";
				
				cal = Calendar.getInstance();
			    cal.add(Calendar.DATE, -7);
			    //Date date = cal.getTime();
			    
				appModules.Panorama.INVViewInventoryAction.SetExpieryFromDate(driver, properties, test,
										String.valueOf(cal.get(Calendar.YEAR)),
										String.valueOf(cal.get(Calendar.MONTH) +1),
										String.valueOf(cal.get(Calendar.DATE)));
				
				action = "Product Inventory - Search Holding Point Inventory [Search]";
				appModules.Panorama.INVViewInventoryAction.NavigateSearch(driver, properties, test);
			}
			
			if (!appModules.Panorama.INVViewInventoryAction.VerifyFistRowFound(driver, properties, test)){
				action = "Product Inventory - Search Holding Point Inventory [Set Expiery From Date]";
				appModules.Panorama.INVViewInventoryAction.NavigateHPSearch(driver, properties, test);
				appModules.Panorama.INVHPPAction.AddHoldingPoint(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "");
								
				action = "Product Inventory - Search Holding Point Inventory [Search]";
				appModules.Panorama.INVViewInventoryAction.NavigateSearch(driver, properties, test);
			}
			
			if (!appModules.Panorama.INVViewInventoryAction.VerifyFistRowFound(driver, properties, test)){
				action = "Product Inventory - Search Holding Point Inventory [Set ProdAltID]";
				appModules.Panorama.INVViewInventoryAction.SetProdAltID(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
								
				action = "Product Inventory - Search Holding Point Inventory [Search]";
				appModules.Panorama.INVViewInventoryAction.NavigateSearch(driver, properties, test);
			}
			
			if (!appModules.Panorama.INVViewInventoryAction.VerifyFistRowFound(driver, properties, test)){
				throw new Exception(action + " - cannot find record or search returns too many records");
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.Panorama.INVViewInventoryAction.acceptAlert(driver, properties);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;

	}

	public String HPLDetailsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);	
			action = "Product Inventory - Search Holding Point Inventory [Search]";
			appModules.Panorama.INVViewInventoryAction.NavigateSearch(driver, properties, test);
			
			//if(appModules.Panorama.INVViewInventoryAction.)
			action = "Product Inventory - Search Holding Point Inventory [Select ResultsFistRow]";
			appModules.Panorama.INVViewInventoryAction.SelectResultsFistRow(driver, properties, test);

			action = "Product Inventory - Search Holding Point Inventory [Navigate ShowHPLDetails]";
			appModules.Panorama.INVViewInventoryAction.NavigateShowHPLDetails(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Product Inventory - Holding Point Location Details [Verify Page]";
				appModules.Panorama.INVViewInventoryAction.ValidateINV_ProdInvHPLDetPg(driver, properties, test);

				action = "Product Inventory - Holding Point Location Details [Close]";
				appModules.Panorama.INVViewInventoryAction.NavigateShowHPLDetailsClose(driver, properties, test);
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.Panorama.INVViewInventoryAction.acceptAlert(driver, properties);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;

	}

	public String ProductDetailsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Product Inventory - Search Holding Point Inventory [Search]";
			appModules.Panorama.INVViewInventoryAction.NavigateSearch(driver, properties, test);

			action = "Product Inventory - Search Holding Point Inventory [Select ResultsFistRow]";
			appModules.Panorama.INVViewInventoryAction.SelectResultsFistRow(driver, properties, test);

			action = "Product Inventory - Search Holding Point Inventory [Navigate ShowProductDetails]";
			appModules.Panorama.INVViewInventoryAction.NavigateShowProductDetails(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Product Inventory - Product Details [Verify Page]";
				appModules.Panorama.INVViewInventoryAction.ValidateINV_ProdInvProdDetPg(driver, properties, test);

				action = "Product Inventory - Product Details [Close]";
				appModules.Panorama.INVViewInventoryAction.NavigateShowProductDetailsClose(driver, properties, test);
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.Panorama.INVViewInventoryAction.acceptAlert(driver, properties);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;

	}

	public String QtyInDosesTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Product Inventory - Search Holding Point Inventory [Search]";
			appModules.Panorama.INVViewInventoryAction.NavigateSearch(driver, properties, test);

			action = "Product Inventory - Search Holding Point Inventory [Select ResultsFistRow]";
			appModules.Panorama.INVViewInventoryAction.SelectResultsFistRow(driver, properties, test);

			action = "Product Inventory - Search Holding Point Inventory [Navigate ShowQTYInDoses]";
			appModules.Panorama.INVViewInventoryAction.NavigateShowQTYInDoses(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Product Inventory - Quantity In Doses [Verify Page]";
				appModules.Panorama.INVViewInventoryAction.ValidateINV_ProdInvQTYInDssPg(driver, properties, test);

				action = "Product Inventory - Quantity In Doses [Close]";
				appModules.Panorama.INVViewInventoryAction.NavigateShowQTYInDosesClose(driver, properties, test);
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.Panorama.INVViewInventoryAction.acceptAlert(driver, properties);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;

	}	
}
