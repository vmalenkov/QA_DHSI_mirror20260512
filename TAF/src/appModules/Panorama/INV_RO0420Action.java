package appModules.Panorama;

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

public class INV_RO0420Action extends INV_ROBaseAction {

	public static void NavigateFilterPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "Reports [RO0420 Navigate]";
			INV_ReportsPg.click_RO0420Link_JavascriptExecutor(driver, properties);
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

			action = "INV_ReportFilterPg [RO0420ReportLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0420ReportLabel(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0420ReportOutputPDFRadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0420ReportOutputPDFRadioButton(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0420ProdDeliveryRequestNumberTextBox]";
			if (INV_ReportFilterPg.verifyPresent_RO0420ProdDeliveryRequestNumberTextBox(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void Enter_ProdDeliveryRequestNumber(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			action = "RO0420 Filters [ProdDeliveryRequestNumber TextBox]";
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0420ProdDeliveryRequestNumberTextBox(driver, properties), properties);
			if (INV_ReportFilterPg.verifyPresent_RO0420ProdDeliveryRequestNumberTextBox(driver, properties) != null) {
				INV_ReportFilterPg.fill_RO0420ProdDeliveryRequestNumberTextBox(inputdata, 0);

				//Remove focus from the text box to update 
				//Thread.sleep(Properties.waitImplicit);
				INV_ReportFilterPg.click_RO0420ReportLabel(properties);
				
				if (INV_ReportFilterPg.verifyAttribute_RO0420ProdDeliveryRequestNumberTextBox("value", inputdata)) {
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