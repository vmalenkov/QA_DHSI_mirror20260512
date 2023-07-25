package appModules.Panorama;

//import java.util.List;
//import java.util.concurrent.TimeUnit;

//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;
//import com.aventstack.extentreports.Status;

//import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
//import utility.Util;

public class INV_RO0010Action extends INV_ROBaseAction {

	public static void NavigateFilterPage(WebDriver driver, Properties properties,ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "Reports [RO0010 Navigate]";
			INV_ReportsPg.click_RO0010Link(properties);
			test.pass(action + " - clicked");
						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void ValidateINV_ReportFilterPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			INV_ROBaseAction.ValidateINV_ReportFilterPg(driver, properties, test);
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);


			action = "INV_ReportFilterPg [ReportRO0010Label]";
			if (INV_ReportFilterPg.verifyPresent_ReportRO0010Label(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [ReportOutputRO0010RadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0010ReportOutputRadioButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [HPCRO0010Label]";
			if (INV_ReportFilterPg.verifyPresent_RO0010HPCLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [HPCRO0010List]";
			if (INV_ReportFilterPg.verifyPresent_RO0010HPCList(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [HPLTypeRO0010Label]";
			if (INV_ReportFilterPg.verifyPresent_RO0010HPLTypeLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [HPLTypeRO0010List]";
			if (INV_ReportFilterPg.verifyPresent_RO0010HPLTypeList(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [AvailableLotStatusRO0010List]";
			if (INV_ReportFilterPg.verifyPresent_RO0010AvailableLotStatusList(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [SelectedLotStatusRO0010List]";
			if (INV_ReportFilterPg.verifyPresent_RO0010SelectedLotStatusList(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [ProductAltIDRO0010Label]";
			if (INV_ReportFilterPg.verifyPresent_RO0010ProductAltIDLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [ProductAltIDRO0010List]";
			if (INV_ReportFilterPg.verifyPresent_RO0010ProductAltIDList(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [MonthsToExpiryRO0010Label]";
			if (INV_ReportFilterPg.verifyPresent_RO0010MonthsToExpiryLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [MonthsToExpiryRO0010List]";
			if (INV_ReportFilterPg.verifyPresent_RO0010MonthsToExpiryList(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void Select_HPC(WebDriver driver, Properties properties, ExtentTest test, String HPC) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0010 Filters [HPC Label]";
			INV_ReportFilterPg.click_RO0010HPCLabel(properties);
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			//INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0010HPCList(driver, properties), properties);
			WebDriverWait wait = new WebDriverWait(driver,java.time.Duration.ofSeconds(properties.waitLong/1000));
			wait.until(ExpectedConditions.visibilityOf(INV_ReportFilterPg.getElement_RO0010HPCList(driver, properties)));
			
			action = "RO0010 Filters [HPC List]";
			if (INV_ReportFilterPg.verifyPresent_RO0010HPCList(driver, properties) != null) {
				if(HPC.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0010HPCList(1, properties);
					test.pass(action + " - selected [1]");
				}else {
					INV_ReportFilterPg.select_RO0010HPCList(HPC, properties);
					if (INV_ReportFilterPg.verifyText_RO0010HPCLabel(HPC)) {
						test.pass(action + " - selected [" + HPC + "]");
					}else {
						test.fail(action + " - not selected [" + HPC + "]");
					}
				}	
				
				//test.pass(action + " - selected [" + (HPC.equalsIgnoreCase("NA")?"1":HPC) + "]");
			}
						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void Select_HPLType(WebDriver driver, Properties properties, ExtentTest test, String HPLType) throws Exception {
		String action = "";
		try {
			
			if(HPLType.equalsIgnoreCase("NA")) {
				test.pass("HPLType [" + HPLType + "]");
				return;
			}
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0010 Filters [HPL Type Label]";
			INV_ReportFilterPg.click_RO0010HPLTypeLabel(properties);
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			//INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0010HPLTypeList(driver, properties), properties);
			WebDriverWait wait = new WebDriverWait(driver,java.time.Duration.ofSeconds(properties.waitLong/1000));
			wait.until(ExpectedConditions.visibilityOf(INV_ReportFilterPg.getElement_RO0010HPLTypeList(driver, properties)));
			
			action = "RO0010 Filters [HPL Type List]";
			if (INV_ReportFilterPg.verifyPresent_RO0010HPLTypeList(driver, properties) != null) {
				if(HPLType.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0010HPLTypeList(1, properties);
					test.pass(action + " - selected [1]");
				}else {
					INV_ReportFilterPg.select_RO0010HPLTypeList(HPLType, properties);
					if (INV_ReportFilterPg.verifyText_RO0010HPLTypeLabel(HPLType)) {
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
	
	public static void Select_MonthstoExpiry(WebDriver driver, Properties properties, ExtentTest test, String MonthstoExpiry) throws Exception {
		String action = "";
		try {
			
			if(MonthstoExpiry.equalsIgnoreCase("NA")) {
				test.pass("MonthstoExpiry [" + MonthstoExpiry + "]");
				return;
			}
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0010 Filters [Months to Expiry Label]";
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0010MonthsToExpiryLabel(driver, properties), properties);
			INV_ReportFilterPg.click_RO0010MonthsToExpiryLabel(properties);
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			action = "RO0010 Filters [Months to Expiry List]";
			//INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0010MonthsToExpiryList(driver, properties), properties);
			WebDriverWait wait = new WebDriverWait(driver,java.time.Duration.ofSeconds(properties.waitLong/1000));
			wait.until(ExpectedConditions.visibilityOf(INV_ReportFilterPg.getElement_RO0010MonthsToExpiryList(driver, properties)));
			//driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(properties.waitShort/1000));			
			if (INV_ReportFilterPg.verifyPresent_RO0010HPLTypeList(driver, properties) != null) {
				if(MonthstoExpiry.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0010ProductAltIDList(1, properties);
					test.pass(action + " - selected [1]");
				}else {
					INV_ReportFilterPg.select_RO0010MonthsToExpiryList(MonthstoExpiry, properties);					
					if (INV_ReportFilterPg.verifyText_RO0010MonthsToExpiryLabel(MonthstoExpiry)) {
						test.pass(action + " - selected [" + MonthstoExpiry + "]");
					}else {
						test.fail(action + " - not selected [" + MonthstoExpiry + "]");
					}
				}		
				
				//test.pass(action + " - selected [" + (MonthstoExpiry.equalsIgnoreCase("NA")?"1":MonthstoExpiry) + "]");
			}
						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void SelectAll_AvailableLotStatus(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0010 Filters [Available Lot Status All]";
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0010SlectAllLotStatusButton(driver, properties), properties);
			INV_ReportFilterPg.click_RO0010SlectAllLotStatusButton(properties);
			test.pass(action + " - clicked");
									
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
}
