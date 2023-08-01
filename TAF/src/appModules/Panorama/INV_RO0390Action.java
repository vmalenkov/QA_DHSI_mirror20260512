 package appModules.Panorama;

import org.openqa.selenium.Keys;

//import java.util.List;
//import java.util.concurrent.TimeUnit;

//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;
//import com.aventstack.extentreports.Status;

//import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
//import utility.Util;

public class INV_RO0390Action extends INV_ROBaseAction {

	public static void NavigateFilterPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "Reports [RO0390 Navigate]";
			INV_ReportsPg.click_RO0390Link_JavascriptExecutor(driver, properties);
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

			action = "INV_ReportFilterPg [RO0390ReportLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0390ReportLabel(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0390ReportOutputExcelRadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0390ReportOutputExcelRadioButton(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}

			action = "INV_ReportFilterPg [RO0390StartDateTextBox]";
			if (INV_ReportFilterPg.verifyPresent_RO0390StartDateTextBox(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0390EndDateTextBox]";
			if (INV_ReportFilterPg.verifyPresent_RO0390EndDateTextBox(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void Enter_StartDate(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			action = "RO0390 Filters [StartDate Box]";
						
			if (INV_ReportFilterPg.verifyEnabled_RO0390StartDateTextBox(properties) != null) {
				INV_ReportFilterPg.fill_RO0390StartDateTextBox(inputdata, properties.waitShort);
				INV_ReportFilterPg.getElement_RO0390StartDateTextBox(driver, properties).sendKeys(Keys.TAB);
				if (INV_ReportFilterPg.verifyAttribute_RO0390StartDateTextBox("value", inputdata)) {
					test.pass(action + " - filled [" + inputdata + "]");
				}else {
					test.fail(action + " - not filled [" + inputdata + "]");
				}					
				//test.pass(action + " - selected [" + (inputdata.equalsIgnoreCase("NA")?"" + DefaultListElementIndex + "":inputdata) + "]");
			}
						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void Enter_EndDate(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			action = "RO0390 Filters [EndDate Box]";
			/*if (INV_ReportFilterPg.verifyEnabled_RO0390EndDateTextBox() == null) {
				//Thread.sleep(Properties.waitImplicit);
				
			}*/
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0390EndDateTextBox(driver, properties), properties);
			if (INV_ReportFilterPg.verifyEnabled_RO0390EndDateTextBox(properties) != null) {
				INV_ReportFilterPg.fill_RO0390EndDateTextBox(inputdata, properties.waitShort);
				INV_ReportFilterPg.getElement_RO0390EndDateTextBox(driver, properties).sendKeys(Keys.TAB);
				if (INV_ReportFilterPg.verifyAttribute_RO0390EndDateTextBox("value", inputdata)) {
					test.pass(action + " - filled [" + inputdata + "]");
				}else {
					test.fail(action + " - not filled [" + inputdata + "]");
				}					
				//test.pass(action + " - selected [" + (inputdata.equalsIgnoreCase("NA")?"" + DefaultListElementIndex + "":inputdata) + "]");
			}
						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void Select_HPChartAccountsCategory(WebDriver driver, Properties properties, ExtentTest test, String HPType) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0390 Filters [Selecte Available HP Chart of Accounts Category]";
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0390AvailableHPChartList(driver, properties), properties);
			if (INV_ReportFilterPg.verifyPresent_RO0390AvailableHPChartList(driver, properties) != null) {
				if(HPType.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0390AvailableHPChartList(0, properties);
					HPType = "0";
				}else {
					INV_ReportFilterPg.select_RO0390AvailableHPChartList(HPType, properties);
					
				}	
				
				if (INV_ReportFilterPg.verifyEnabled_RO0390SelectHPChartButton(properties) != null) {
					action = "RO0390 Filters [Add HP Chart of Accounts Category to Selected]";
					INV_ReportFilterPg.click_RO0390SelectHPChartButton(properties);
					test.pass(action + " - selected [" + HPType + "]");
				}else {
					test.fail(action + " - not selected [" + HPType + "]");
				}
				
				//test.pass(action + " - selected [" + (HPC.equalsIgnoreCase("NA")?"1":HPC) + "]");
			}
									
		} catch (Exception e) {
			test.fail(action + " - not clicked");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
}