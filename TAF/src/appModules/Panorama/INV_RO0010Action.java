package appModules.Panorama;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class INV_RO0010Action extends INV_ROBaseAction {

	public static void NavigateFilterPage(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "Reports [RO0010 Navigate]";
			INV_ReportsPg.click_RO0010Link();
			test.pass(action + " - clicked");
						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void ValidateINV_ReportFilterPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);


			action = "INV_ReportFilterPg [ReportRO0010Label]";
			if (INV_ReportFilterPg.verifyPresent_ReportRO0010Label() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [ReportOutputRO0010RadioButton]";
			if (INV_ReportFilterPg.verifyPresent_ReportOutputRO0010RadioButton() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [HPCRO0010Label]";
			if (INV_ReportFilterPg.verifyPresent_HPCRO0010Label() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [HPCRO0010List]";
			if (INV_ReportFilterPg.verifyPresent_HPCRO0010List() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [HPLTypeRO0010Label]";
			if (INV_ReportFilterPg.verifyPresent_HPLTypeRO0010Label() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [HPLTypeRO0010List]";
			if (INV_ReportFilterPg.verifyPresent_HPLTypeRO0010List() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [AvailableLotStatusRO0010List]";
			if (INV_ReportFilterPg.verifyPresent_AvailableLotStatusRO0010List() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [SelectedLotStatusRO0010List]";
			if (INV_ReportFilterPg.verifyPresent_SelectedLotStatusRO0010List() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [ProductAltIDRO0010Label]";
			if (INV_ReportFilterPg.verifyPresent_ProductAltIDRO0010Label() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [ProductAltIDRO0010List]";
			if (INV_ReportFilterPg.verifyPresent_ProductAltIDRO0010List() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [MonthsToExpiryRO0010Label]";
			if (INV_ReportFilterPg.verifyPresent_MonthsToExpiryRO0010Label() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [MonthsToExpiryRO0010List]";
			if (INV_ReportFilterPg.verifyPresent_MonthsToExpiryRO0010List() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			INV_ROBaseAction.ValidateINV_ReportFilterPg(driver, test);

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void Select_HPC(WebDriver driver, ExtentTest test, String HPC) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0010 Filters [HPC Label]";
			INV_ReportFilterPg.click_HPCRO0010Label();
			test.pass(action + " - clicked");
			Thread.sleep(Properties.waitLong);
			
			action = "RO0010 Filters [HPC List]";
			if (INV_ReportFilterPg.verifyPresent_HPCRO0010List() != null) {
				if(HPC.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_HPCRO0010List(1);
					test.pass(action + " - selected [1]");
				}else {
					INV_ReportFilterPg.select_HPCRO0010List(HPC);
					if (INV_ReportFilterPg.verifyText_HPCRO0010Label(HPC)) {
						test.pass(action + " - selected [" + HPC + "]");
					}else {
						test.fail(action + " - not selected [" + HPC + "]");
					}
				}	
				
				test.pass(action + " - selected [" + (HPC.equalsIgnoreCase("NA")?"1":HPC) + "]");
			}
						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void Select_HPLType(WebDriver driver, ExtentTest test, String HPLType) throws Exception {
		String action = "";
		try {
			
			if(HPLType.equalsIgnoreCase("NA")) {
				test.pass("HPLType [" + HPLType + "]");
				return;
			}
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0010 Filters [HPL Type Label]";
			INV_ReportFilterPg.click_HPLTypeRO0010Label();
			test.pass(action + " - clicked");
			Thread.sleep(Properties.waitLong);
			
			action = "RO0010 Filters [HPL Type List]";
			if (INV_ReportFilterPg.verifyPresent_HPLTypeRO0010List() != null) {
				if(HPLType.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_HPLTypeRO0010List(1);
					test.pass(action + " - selected [1]");
				}else {
					INV_ReportFilterPg.select_HPLTypeRO0010List(HPLType);
					if (INV_ReportFilterPg.verifyText_HPLTypeRO0010Label(HPLType)) {
						test.pass(action + " - selected [" + HPLType + "]");
					}else {
						test.fail(action + " - not selected [" + HPLType + "]");
					}
				}				
			}
						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void Select_MonthstoExpiry(WebDriver driver, ExtentTest test, String MonthstoExpiry) throws Exception {
		String action = "";
		try {
			
			if(MonthstoExpiry.equalsIgnoreCase("NA")) {
				test.pass("MonthstoExpiry [" + MonthstoExpiry + "]");
				return;
			}
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0010 Filters [Months to Expiry Label]";
			INV_ReportFilterPg.click_MonthsToExpiryRO0010Label();
			test.pass(action + " - clicked");
			Thread.sleep(Properties.waitLong);
			
			action = "RO0010 Filters [Months to Expiry List]";
			if (INV_ReportFilterPg.verifyPresent_HPLTypeRO0010List() != null) {
				if(MonthstoExpiry.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_ProductAltIDRO0010List(1);
					test.pass(action + " - selected [1]");
				}else {
					INV_ReportFilterPg.select_MonthsToExpiryRO0010List(MonthstoExpiry);
					if (INV_ReportFilterPg.verifyText_MonthsToExpiryRO0010Label(MonthstoExpiry)) {
						test.pass(action + " - selected [" + MonthstoExpiry + "]");
					}else {
						test.fail(action + " - not selected [" + MonthstoExpiry + "]");
					}
				}		
				
				test.pass(action + " - selected [" + (MonthstoExpiry.equalsIgnoreCase("NA")?"1":MonthstoExpiry) + "]");
			}
						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void SelectAll_AvailableLotStatus(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0010 Filters [Available Lot Status All]";
			INV_ReportFilterPg.click_SlectAllLotStatusRO0010Button();
			test.pass(action + " - clicked");
									
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
}
