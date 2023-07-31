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

public class INV_RO0120Action extends INV_ROBaseAction {

	public static void NavigateFilterPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "Reports [RO0120 Navigate]";
			INV_ReportsPg.click_RO0120Link_JavascriptExecutor(driver, properties);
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

			action = "INV_ReportFilterPg [RO0120ReportLabel]";
			
			if (INV_ReportFilterPg.verifyPresent_RO0120ReportLabel(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0120ReportOutputExcelRadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0120ReportOutputExcelRadioButton(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0120AvailableCIList]";
			if (INV_ReportFilterPg.verifyPresent_RO0120AvailableCIList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0120SelectedCIList]";
			if (INV_ReportFilterPg.verifyPresent_RO0120SelectedCIList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0120SelecteAllCIButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0120SelecteAllCIButton(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0120HPCodeLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0120HPCodeLabel(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0120HPCodeList]";
			if (INV_ReportFilterPg.verifyPresent_RO0120HPCodeList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0120NumberofMonthsLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0120NumberofMonthsLabel(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0120NumberofMonthsList]";
			if (INV_ReportFilterPg.verifyPresent_RO0120NumberofMonthsList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}	
	
	public static void SelectAll_AvailableCatalogueCategory(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0120 Filters [Selecte All Catalogue Category]";
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0120SelecteAllCIButton(driver, properties), properties);
			
			INV_ReportFilterPg.click_RO0120SelecteAllCIButton(properties);
			test.pass(action + " - clicked");
									
		} catch (Exception e) {
			test.fail(action + " - not clicked");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void Select_AvailableCatalogueCategory(WebDriver driver, Properties properties, ExtentTest test, String CatalogueCategory) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0120 Filters [Selecte Catalogue Category]";
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0120AvailableCIList(driver, properties), properties);
			if (INV_ReportFilterPg.verifyPresent_RO0120AvailableCIList(driver, properties) != null) {
				if(CatalogueCategory.equalsIgnoreCase("ALL")) {
					INV_RO0120Action.SelectAll_AvailableCatalogueCategory(driver, properties, test);
					return;
				}else if(CatalogueCategory.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0120AvailableCIList(0, properties);
					CatalogueCategory = "0";
				}else {
					INV_ReportFilterPg.select_RO0120AvailableCIList(CatalogueCategory, properties);
					
				}	
				
				if (INV_ReportFilterPg.verifyEnabled_RO0120SelecteCIButton(properties) != null) {
					action = "RO0120 Filters [Add Catalogue Category to Selected]";
					INV_ReportFilterPg.click_RO0120SelecteCIButton(properties);
					test.pass(action + " - selected [" + CatalogueCategory + "]");
				}else {
					test.fail(action + " - not selected [" + CatalogueCategory + "]");
				}
				
			}
									
		} catch (Exception e) {
			test.fail(action + " - not clicked");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}	
	
	public static void Select_HPCode(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0120 Filters [HPCode Label]";
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0120HPCodeLabel(driver, properties), properties);
			INV_ReportFilterPg.click_RO0120HPCodeLabel(properties);
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			//INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0120HPCodeList(driver, properties), properties);
			
			action = "RO0120 Filters [HPCode List]";
			WebDriverWait wait = new WebDriverWait(driver,java.time.Duration.ofSeconds(properties.waitLong/1000));
			wait.until(ExpectedConditions.visibilityOf(INV_ReportFilterPg.getElement_RO0120HPCodeList(driver, properties)));
			if (INV_ReportFilterPg.verifyPresent_RO0120HPCodeList(driver, properties) != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0120HPCodeList(DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0120HPCodeList(inputdata, properties);
					if (INV_ReportFilterPg.verifyText_RO0120HPCodeLabel(inputdata)) {
						test.pass(action + " - selected [" + inputdata + "]");
					}else {
						test.fail(action + " - not selected [" + inputdata + "]");
					}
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
	
	public static void Select_NumberofMonths(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0120 Filters [NumberofMonths Label]";
			INV_ReportFilterPg.click_RO0120NumberofMonthsLabel(properties);
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			//INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0120NumberofMonthsList(driver, properties), properties);
			
			action = "RO0120 Filters [NumberofMonths List]";
			WebDriverWait wait = new WebDriverWait(driver,java.time.Duration.ofSeconds(properties.waitLong/1000));
			wait.until(ExpectedConditions.visibilityOf(INV_ReportFilterPg.getElement_RO0120NumberofMonthsList(driver, properties)));
			if (INV_ReportFilterPg.verifyPresent_RO0120NumberofMonthsList(driver, properties) != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0120NumberofMonthsList(DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0120NumberofMonthsList(inputdata, properties);
					if (INV_ReportFilterPg.verifyText_RO0120NumberofMonthsLabel(inputdata)) {
						test.pass(action + " - selected [" + inputdata + "]");
					}else {
						test.fail(action + " - not selected [" + inputdata + "]");
					}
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
