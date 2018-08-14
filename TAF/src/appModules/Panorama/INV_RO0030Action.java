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

public class INV_RO0030Action extends INV_ROBaseAction {

	public static void NavigateFilterPage(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "Reports [RO0030 Navigate]";
			INV_ReportsPg.click_RO0030Link();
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

			action = "INV_ReportFilterPg [RO0030ReportLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0030ReportLabel() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0030ReportOutputExcelRadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0030ReportOutputExcelRadioButton() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0030ReportOutputExcelDataOnlyRadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0030ReportOutputExcelDataOnlyRadioButton() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0030StartDateTextBox]";
			if (INV_ReportFilterPg.verifyPresent_RO0030StartDateTextBox() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0030EndDateTextBox]";
			if (INV_ReportFilterPg.verifyPresent_RO0030EndDateTextBox() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0030HPLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0030HPLabel() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0030HPList]";
			if (INV_ReportFilterPg.verifyPresent_RO0030HPList() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0030AvailableCICategoryList]";
			if (INV_ReportFilterPg.verifyPresent_RO0030AvailableCICategoryList() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0030SelectedCICategoryList]";
			if (INV_ReportFilterPg.verifyPresent_RO0030SelectedCICategoryList() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0030SelecteAllCICategoryButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0030SelecteAllCICategoryButton() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0030AvailableProductAlternateIDList]";
			if (INV_ReportFilterPg.verifyPresent_RO0030AvailableProductAlternateIDList() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0030SelectedProductAlternateIDList]";
			if (INV_ReportFilterPg.verifyPresent_RO0030SelectedProductAlternateIDList() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0030SelecteAllProductAlternateIDButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0030SelecteAllProductAlternateIDButton() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void Enter_StartDate(WebDriver driver, ExtentTest test, String inputData, String ExpectedInputData) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0030 Filters [Enter StartDate]";
			INV_ReportFilterPg.fill_RO0030StartDateTextBox(inputData, Properties.waitShort);
			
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
	
	public static void Enter_EndDate(WebDriver driver, ExtentTest test, String inputData, String ExpectedInputData) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0030 Filters [Enter EndDate]";
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0030EndDateTextBox());
			INV_ReportFilterPg.fill_RO0030EndDateTextBox(inputData, Properties.waitShort);
			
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
	
	public static void Select_HP(WebDriver driver, ExtentTest test, String HP) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0030 Filters [HP Label]";
			INV_ReportFilterPg.click_RO0030HPLabel();
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0030HPList());

			action = "RO0030 Filters [HP List]";
			if (INV_ReportFilterPg.verifyPresent_RO0030HPList() != null) {
				if(HP.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0030HPList(DefaultListElementIndex);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0030HPList(HP);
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
	
	public static void SelectAll_AvailableCICategory(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0030 Filters [Available CI Category All]";
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0030SelecteAllCICategoryButton());
			INV_ReportFilterPg.click_RO0030SelecteAllCICategoryButton();
			test.pass(action + " - clicked");
									
		} catch (Exception e) {
			test.fail(action + " - not clicked");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void SelectAll_AvailableProdAltID(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0030 Filters [Available Prod Alt ID All]";
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0030SelecteAllProductAlternateIDButton());
			INV_ReportFilterPg.click_RO0030SelecteAllProductAlternateIDButton();
			test.pass(action + " - clicked");
									
		} catch (Exception e) {
			test.fail(action + " - not clicked");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
}
