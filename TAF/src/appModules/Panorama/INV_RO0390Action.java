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

	public static void NavigateFilterPage(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "Reports [RO0390 Navigate]";
			INV_ReportsPg.click_RO0390Link_JavascriptExecutor(driver);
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
			INV_ROBaseAction.ValidateINV_ReportFilterPg(driver, test);
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			action = "INV_ReportFilterPg [RO0390ReportLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0390ReportLabel() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0390ReportOutputExcelRadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0390ReportOutputExcelRadioButton() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}

			action = "INV_ReportFilterPg [RO0390ReportOutputExcelDataOnlyRadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0390ReportOutputExcelDataOnlyRadioButton() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0390StartDateTextBox]";
			if (INV_ReportFilterPg.verifyPresent_RO0390StartDateTextBox() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0390EndDateTextBox]";
			if (INV_ReportFilterPg.verifyPresent_RO0390EndDateTextBox() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void Enter_StartDate(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			action = "RO0390 Filters [StartDate Box]";
						
			if (INV_ReportFilterPg.verifyEnabled_RO0390StartDateTextBox() != null) {
				INV_ReportFilterPg.fill_RO0390StartDateTextBox(inputdata, Properties.waitShort);
				INV_ReportFilterPg.getElement_RO0390StartDateTextBox().sendKeys(Keys.TAB);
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
	
	public static void Enter_EndDate(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			action = "RO0390 Filters [EndDate Box]";
			/*if (INV_ReportFilterPg.verifyEnabled_RO0390EndDateTextBox() == null) {
				//Thread.sleep(Properties.waitImplicit);
				
			}*/
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0390EndDateTextBox());
			if (INV_ReportFilterPg.verifyEnabled_RO0390EndDateTextBox() != null) {
				INV_ReportFilterPg.fill_RO0390EndDateTextBox(inputdata, Properties.waitShort);
				INV_ReportFilterPg.getElement_RO0390EndDateTextBox().sendKeys(Keys.TAB);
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
	
}