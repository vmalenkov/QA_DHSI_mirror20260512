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

public class INV_RO0200Action extends INV_ROBaseAction {

	public static void NavigateFilterPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "Reports [RO0200 Navigate]";
			INV_ReportsPg.click_RO0200Link_JavascriptExecutor(driver, properties);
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

			action = "INV_ReportFilterPg [RO0200ReportLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0200ReportLabel(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0200ReportOutputExcelRadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0200ReportOutputExcelRadioButton(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0200ReplenishmentSourceLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0200ReplenishmentSourceLabel(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0200ReplenishmentSourceList]";
			if (INV_ReportFilterPg.verifyPresent_RO0200ReplenishmentSourceList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0200OSStatusLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0200OSStatusLabel(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0200OSStatusList]";
			if (INV_ReportFilterPg.verifyPresent_RO0200OSStatusList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0200AvailableOSList]";
			if (INV_ReportFilterPg.verifyPresent_RO0200AvailableOSList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0200SelectedOSList]";
			if (INV_ReportFilterPg.verifyPresent_RO0200SelectedOSList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0200SelecteAllOSButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0200SelecteAllOSButton(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void Select_ReplenishmentSource(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0200 Filters [ReplenishmentSource Label]";
			INV_ReportFilterPg.click_RO0200ReplenishmentSourceLabel(properties);
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			//INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0200ReplenishmentSourceList(driver, properties), properties);
			
			action = "RO0200 Filters [ReplenishmentSource List]";
			WebDriverWait wait = new WebDriverWait(driver,java.time.Duration.ofSeconds(properties.waitLong/1000));
			wait.until(ExpectedConditions.visibilityOf(INV_ReportFilterPg.getElement_RO0200ReplenishmentSourceList(driver, properties)));
			if (INV_ReportFilterPg.verifyPresent_RO0200ReplenishmentSourceList(driver, properties) != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0200ReplenishmentSourceList(DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0200ReplenishmentSourceList(inputdata, properties);
					if (INV_ReportFilterPg.verifyText_RO0200ReplenishmentSourceLabel(inputdata)) {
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
	
	public static void Select_OSStatus(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0200OSStatusLabel(driver, properties), properties);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0200 Filters [OSStatus Label]";
			INV_ReportFilterPg.click_RO0200OSStatusLabel(properties);
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			//INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0200OSStatusList(driver, properties), properties);

			action = "RO0200 Filters [OSStatus List]";
			WebDriverWait wait = new WebDriverWait(driver,java.time.Duration.ofSeconds(properties.waitLong/1000));
			wait.until(ExpectedConditions.visibilityOf(INV_ReportFilterPg.getElement_RO0200OSStatusList(driver, properties)));
			if (INV_ReportFilterPg.verifyPresent_RO0200OSStatusList(driver, properties) != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0200OSStatusList(DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0200OSStatusList(inputdata, properties);
					if (INV_ReportFilterPg.verifyText_RO0200OSStatusLabel(inputdata)) {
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
	
	public static void SelectAll_AvailableOS(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);
			
			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0200 Filters [Selecte All OS]";
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0200SelecteAllOSButton(driver, properties), properties);

			INV_ReportFilterPg.click_RO0200SelecteAllOSButton(properties);
			test.pass(action + " - clicked");
									
		} catch (Exception e) {
			test.fail(action + " - not clicked");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
}
