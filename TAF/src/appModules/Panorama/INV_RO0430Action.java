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

public class INV_RO0430Action extends INV_ROBaseAction {

	public static void NavigateFilterPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "Reports [RO0430 Navigate]";
			INV_ReportsPg.click_RO0430Link_JavascriptExecutor(driver, properties);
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

			action = "INV_ReportFilterPg [RO0430ReportLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0430ReportLabel(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0430ReportOutputPDFRadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0430ReportOutputPDFRadioButton(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0430ReportOutputExcelRadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0430ReportOutputExcelRadioButton(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0430StartDateTextBox]";
			if (INV_ReportFilterPg.verifyPresent_RO0430StartDateTextBox(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0430EndDateTextBox]";
			if (INV_ReportFilterPg.verifyPresent_RO0430EndDateTextBox(driver, properties) == null) {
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
		if(inputdata.equalsIgnoreCase("NA")) {
			return;
		}
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0430 Filters [Enter StartDate]";
			if (INV_ReportFilterPg.verifyEnabled_RO0430StartDateTextBox(properties) != null) {
				INV_ReportFilterPg.fill_RO0430StartDateTextBox(inputdata, properties.waitShort);
				//if (INV_ReportFilterPg.verifyAttribute_RO0430StartDateTextBox("value", inputdata)) {
				//	test.pass(action + " - filled [" + inputdata + "]");
				//}else {
				//	test.fail(action + " - not filled [" + inputdata + "]");
				//}					
				//test.pass(action + " - selected [" + (inputdata.equalsIgnoreCase("NA")?"" + DefaultListElementIndex + "":inputdata) + "]");
			}
			
			//Thread.sleep(Properties.waitLong);
						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void Enter_EndDate(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		if(inputdata.equalsIgnoreCase("NA")) {
			return;
		}
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0430 Filters [Enter EndDate]";
			/*if (INV_ReportFilterPg.verifyEnabled_RO0430EndDateTextBox() == null) {
				Thread.sleep(Properties.waitImplicit);
			}*/
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0430EndDateTextBox(driver, properties), properties);
			if (INV_ReportFilterPg.verifyEnabled_RO0430EndDateTextBox(properties) != null) {
				INV_ReportFilterPg.fill_RO0430EndDateTextBox(inputdata, properties.waitShort);
				//if (INV_ReportFilterPg.verifyAttribute_RO0430EndDateTextBox("value", inputdata)) {
				//	test.pass(action + " - filled [" + inputdata + "]");
				//}else {
				//	test.fail(action + " - not filled [" + inputdata + "]");
				//}					
				//test.pass(action + " - selected [" + (inputdata.equalsIgnoreCase("NA")?"" + DefaultListElementIndex + "":inputdata) + "]");
			}
			
			//Thread.sleep(Properties.waitLong);
						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
}
