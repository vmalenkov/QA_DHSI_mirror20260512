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

public class INV_RO0290Action extends INV_ROBaseAction {

	public static void NavigateFilterPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "Reports [RO0290 Navigate]";
			INV_ReportsPg.click_RO0290Link_JavascriptExecutor(driver, properties);
			test.pass(action + " - clicked");
						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void ValidateINV_ReportFilterPg(WebDriver driver, Properties properties,ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			INV_ROBaseAction.ValidateINV_ReportFilterPg(driver, properties, test);
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			action = "INV_ReportFilterPg [RO0290ReportLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0290ReportLabel(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0290ReportOutputPDFRadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0290ReportOutputPDFRadioButton(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0290AvailableHPTypesList]";
			if (INV_ReportFilterPg.verifyPresent_RO0290AvailableHPTypesList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0290SelectedHPTypesList]";
			if (INV_ReportFilterPg.verifyPresent_RO0290SelectedHPTypesList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0290SelecteAllHPTypesButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0290SelecteAllHPTypesButton(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0290AvailableProductAlternateIDList]";
			if (INV_ReportFilterPg.verifyPresent_RO0290AvailableHPTypesList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0290SelectedProductAlternateIDList]";
			if (INV_ReportFilterPg.verifyPresent_RO0290SelectedProductAlternateIDList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0290SelecteAllProductAlternateIDButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0290SelecteAllProductAlternateIDButton(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SelectAll_AvailableHPTypes(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0290 Filters [Selecte All HP Types]";
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0290SelecteAllHPTypesButton(driver, properties), properties);
			INV_ReportFilterPg.click_RO0290SelecteAllHPTypesButton(properties);
			test.pass(action + " - clicked");
									
		} catch (Exception e) {
			test.fail(action + " - not clicked");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void Select_AvailableHPType(WebDriver driver, Properties properties, ExtentTest test, String HPType) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0290 Filters [Selecte HP Type]";
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0290AvailableHPTypesList(driver, properties), properties);
			if (INV_ReportFilterPg.verifyPresent_RO0290AvailableHPTypesList(driver, properties) != null) {
				if(HPType.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0290AvailableHPTypesList(0, properties);
					HPType = "0";
				}else {
					INV_ReportFilterPg.select_RO0290AvailableHPTypesList(HPType, properties);
					
				}	
				
				if (INV_ReportFilterPg.verifyEnabled_RO0290SelectHPTypeButton(properties) != null) {
					action = "RO0290 Filters [Add HP Type to Selected]";
					INV_ReportFilterPg.click_RO0290SelectHPTypeButton(properties);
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
	
	public static void Select_AvailableSelectProductAlternateID(WebDriver driver, Properties properties, ExtentTest test, String ProductAlternateID) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0290 Filters [Selecte ProductAlternateID]";
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0290AvailableProductAlternateIDList(driver, properties), properties);
			if (INV_ReportFilterPg.verifyPresent_RO0290AvailableProductAlternateIDList(driver, properties) != null) {
				if(ProductAlternateID.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0290AvailableProductAlternateIDList(0, properties);
					ProductAlternateID = "0";
				}else {
					INV_ReportFilterPg.select_RO0290AvailableProductAlternateIDList(ProductAlternateID, properties);
					
				}	
				
				if (INV_ReportFilterPg.verifyEnabled_RO0290SelectProductAlternateIDButton(properties) != null) {
					action = "RO0290 Filters [Add HP Type to Selected]";
					INV_ReportFilterPg.click_RO0290SelectProductAlternateIDButton(properties);
					test.pass(action + " - selected [" + ProductAlternateID + "]");
				}else {
					test.fail(action + " - not selected [" + ProductAlternateID + "]");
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
