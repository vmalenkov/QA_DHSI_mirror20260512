package appModules.Panorama;

import java.time.Duration;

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

public class INV_RO0030Action extends INV_ROBaseAction {

	public static void NavigateFilterPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "Reports [RO0030 Navigate]";
			INV_ReportsPg.click_RO0030Link(properties);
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

			action = "INV_ReportFilterPg [RO0030ReportLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0030ReportLabel(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0030ReportOutputExcelRadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0030ReportOutputExcelRadioButton(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0030StartDateTextBox]";
			if (INV_ReportFilterPg.verifyPresent_RO0030StartDateTextBox(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0030EndDateTextBox]";
			if (INV_ReportFilterPg.verifyPresent_RO0030EndDateTextBox(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0030HPLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0030HPLabel(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0030HPList]";
			if (INV_ReportFilterPg.verifyPresent_RO0030HPList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0030AvailableCICategoryList]";
			if (INV_ReportFilterPg.verifyPresent_RO0030AvailableCICategoryList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0030SelectedCICategoryList]";
			if (INV_ReportFilterPg.verifyPresent_RO0030SelectedCICategoryList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0030SelecteAllCICategoryButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0030SelecteAllCICategoryButton(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0030AvailableProductAlternateIDList]";
			if (INV_ReportFilterPg.verifyPresent_RO0030AvailableProductAlternateIDList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0030SelectedProductAlternateIDList]";
			if (INV_ReportFilterPg.verifyPresent_RO0030SelectedProductAlternateIDList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0030SelecteAllProductAlternateIDButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0030SelecteAllProductAlternateIDButton(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void Enter_StartDate(WebDriver driver, Properties properties, ExtentTest test, String inputData, String ExpectedInputData) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0030 Filters [Enter StartDate]";
			INV_ReportFilterPg.fill_RO0030StartDateTextBox(inputData, properties.waitShort);
			
			if(INV_ReportFilterPg.verifyAttribute_RO0030StartDateTextBox("value", ExpectedInputData)) {
				test.pass(action + " - filled with [" + inputData + "]");
			}else {
				test.fail(action + " - not filled with [" + inputData + "]");
			}
			
			//Thread.sleep(Properties.waitLong);
						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void Enter_EndDate(WebDriver driver, Properties properties, ExtentTest test, String inputData, String ExpectedInputData) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0030 Filters [Enter EndDate]";
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0030EndDateTextBox(driver, properties), properties);
			INV_ReportFilterPg.fill_RO0030EndDateTextBox(inputData, properties.waitShort);
			
			if(INV_ReportFilterPg.verifyAttribute_RO0030EndDateTextBox("value",ExpectedInputData)) {
				test.pass(action + " - filled with [" + inputData + "]");
			}else {
				test.fail(action + " - not filled with [" + inputData + "]");
			}
			
			//Thread.sleep(Properties.waitLong);
						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void Select_HP(WebDriver driver, Properties properties, ExtentTest test, String HP) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(properties.waitShort/1000));
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0030HPLabel(driver, properties), properties);
			action = "RO0030 Filters [HP Label]";
			INV_ReportFilterPg.click_RO0030HPLabel(properties);
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			//INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0030HPList(driver, properties), properties);

			action = "RO0030 Filters [HP List]";
			WebDriverWait wait = new WebDriverWait(driver,java.time.Duration.ofSeconds(properties.waitLong/1000));
			wait.until(ExpectedConditions.visibilityOf(INV_ReportFilterPg.getElement_RO0030HPList(driver, properties)));
			if (INV_ReportFilterPg.verifyPresent_RO0030HPList(driver, properties) != null) {
				if(HP.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0030HPList(DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0030HPList(HP, properties);
					if (INV_ReportFilterPg.verifyText_RO0030HPLabel(HP)) {
						test.pass(action + " - selected [" + HP + "]");
					}else {
						test.fail(action + " - not selected [" + HP + "]");
					}
				}	
				
				//test.pass(action + " - selected [" + (HP.equalsIgnoreCase("NA")?"1":HP) + "]");
			}
						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void SelectAll_AvailableCICategory(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0030 Filters [Available CI Category All]";
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0030SelecteAllCICategoryButton(driver, properties), properties);
			INV_ReportFilterPg.click_RO0030SelecteAllCICategoryButton(properties);
			test.pass(action + " - clicked");
									
		} catch (Exception e) {
			test.fail(action + " - not clicked");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void SelectAll_AvailableProdAltID(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0030 Filters [Available Prod Alt ID All]";
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0030SelecteAllProductAlternateIDButton(driver, properties), properties);
			INV_ReportFilterPg.click_RO0030SelecteAllProductAlternateIDButton(properties);
			test.pass(action + " - clicked");
									
		} catch (Exception e) {
			test.fail(action + " - not clicked");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
}
