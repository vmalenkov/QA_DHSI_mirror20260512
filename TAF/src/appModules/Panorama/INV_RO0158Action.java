package appModules.Panorama;

import java.time.Duration;

//import java.util.List;
//import java.util.concurrent.TimeUnit;

//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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

public class INV_RO0158Action extends INV_ROBaseAction {

	public static void NavigateFilterPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "Reports [RO0158 Navigate]";
			INV_ReportsPg.click_RO0158Link_JavascriptExecutor(driver, properties);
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

//			action = "INV_ReportFilterPg [RO0158ReportLabel]";
//			if (INV_ReportFilterPg.verifyPresent_RO0158ReportLabel(driver, properties) == null) {
//			test.fail(action + " - not present");
//			} else {
//			test.pass(action + " - verified");
//			}
			boolean isFound = false;			
			for (int i= 0; i<100; i++) {
				isFound = (INV_ReportFilterPg.getElement_RO0158ReportLabel(driver, properties)!=null);
				if(isFound) {
					break;
				}
			}
			if(isFound) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}

			action = "INV_ReportFilterPg [RO0158ReportOutputExcelRadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0158ReportOutputExcelRadioButton(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158DrilldownLevelLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0158DrilldownLevelLabel(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158DrilldownLevelList]";
			if (INV_ReportFilterPg.verifyPresent_RO0158DrilldownLevelList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158ReturnToHPLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0158ReturnToHPLabel(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158ReturnToHPList]";
			if (INV_ReportFilterPg.verifyPresent_RO0158ReturnToHPList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158StartDateTextBox]";
			if (INV_ReportFilterPg.verifyPresent_RO0158StartDateTextBox(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158EndDateTextBox]";
			if (INV_ReportFilterPg.verifyPresent_RO0158EndDateTextBox(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158ReturnTypeLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0158ReturnTypeLabel(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158ReturnTypeList]";
			if (INV_ReportFilterPg.verifyPresent_RO0158ReturnTypeList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158AvailableReturnStatusList]";
			if (INV_ReportFilterPg.verifyPresent_RO0158AvailableReturnStatusList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158SelectedReturnStatusList]";
			if (INV_ReportFilterPg.verifyPresent_RO0158SelectedReturnStatusList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158SelecteAllReturnStatusButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0158SelecteAllReturnStatusButton(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158AvailableCatalogueCategoryList]";
			if (INV_ReportFilterPg.verifyPresent_RO0158AvailableCatalogueCategoryList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158SelectedCatalogueCategoryList]";
			if (INV_ReportFilterPg.verifyPresent_RO0158SelectedCatalogueCategoryList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158SelecteAllCatalogueCategoryButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0158SelecteAllCatalogueCategoryButton(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158AvailableAlternateIDList]";
			if (INV_ReportFilterPg.verifyPresent_RO0158AvailableAlternateIDList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158SelectedAlternateIDList]";
			if (INV_ReportFilterPg.verifyPresent_RO0158SelectedAlternateIDList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158SelecteAllAlternateIDButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0158SelecteAllAlternateIDButton(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}	
	
	public static void Select_DrilldownLevel(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0158 Filters [DrilldownLevel Label]";
			INV_ReportFilterPg.click_RO0158DrilldownLevelLabel(properties);
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			//INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0158DrilldownLevelList(driver, properties), properties);
			
			action = "RO0158 Filters [DrilldownLevel List]";
			WebDriverWait wait = new WebDriverWait(driver,java.time.Duration.ofSeconds(properties.waitLong/1000));
			wait.until(ExpectedConditions.visibilityOf(INV_ReportFilterPg.getElement_RO0158DrilldownLevelList(driver, properties)));
			if (INV_ReportFilterPg.verifyPresent_RO0158DrilldownLevelList(driver, properties) != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0158DrilldownLevelList(DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0158DrilldownLevelList(inputdata, properties);
					if (INV_ReportFilterPg.verifyText_RO0158DrilldownLevelLabel(inputdata)) {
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

	public static void Select_ReturnToHP(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0158 Filters [DrilldownLevel Label]";
			INV_ReportFilterPg.click_RO0158ReturnToHPLabel(properties);
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			//INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0158ReturnToHPList(driver, properties), properties);

			action = "RO0158 Filters [ReturnToHP List]";
			WebDriverWait wait = new WebDriverWait(driver,java.time.Duration.ofSeconds(properties.waitLong/1000));
			wait.until(ExpectedConditions.visibilityOf(INV_ReportFilterPg.getElement_RO0158ReturnToHPList(driver, properties)));
			if (INV_ReportFilterPg.verifyPresent_RO0158ReturnToHPList(driver, properties) != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0158ReturnToHPList(DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0158ReturnToHPList(inputdata, properties);
					if (INV_ReportFilterPg.verifyText_RO0158ReturnToHPLabel(inputdata)) {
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
	
	public static void Enter_StartDateTextBox(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			action = "RO0158 Filters [StartDate Box]";
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0158StartDateTextBox(driver, properties), properties);			
			if (INV_ReportFilterPg.verifyEnabled_RO0158StartDateTextBox(properties) != null) {
				INV_ReportFilterPg.fill_RO0158StartDateTextBox(inputdata, properties.waitShort);
				if (INV_ReportFilterPg.verifyAttribute_RO0158StartDateTextBox("value", inputdata)) {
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
	
	public static void Enter_EndDateTextBox(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			action = "RO0158 Filters [EndDate Box]";
			//INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0158EndDateTextBox(driver, properties), properties);
			boolean isFound = false;			
			for (int i= 0; i<100; i++) {
				isFound = (INV_ReportFilterPg.getElement_RO0158EndDateTextBox(driver, properties)!=null);
				if(isFound) {
					break;
				}
			}
			
			if (INV_ReportFilterPg.verifyEnabled_RO0158EndDateTextBox(properties) != null) {
				INV_ReportFilterPg.fill_RO0158EndDateTextBox(inputdata, properties.waitShort);
				if (INV_ReportFilterPg.verifyAttribute_RO0158EndDateTextBox("value", inputdata)) {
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
