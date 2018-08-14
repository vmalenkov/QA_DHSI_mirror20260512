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

public class INV_RO0160Action extends INV_ROBaseAction{

	public static void NavigateFilterPage(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "Reports [RO0160 Navigate]";
			INV_ReportsPg.click_RO0160Link_JavascriptExecutor(driver);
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

			action = "INV_ReportFilterPg [RO0160ReportLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0160ReportLabel() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0160ReportOutputPDFRadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0160ReportOutputPDFRadioButton() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}

			action = "INV_ReportFilterPg [RO0160ReqTypeLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0160ReqTypeLabel() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0160ReqTypeList]";
			if (INV_ReportFilterPg.verifyPresent_RO0160ReqTypeList() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			
			action = "INV_ReportFilterPg [RO0160ReqStatusLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0160ReqStatusLabel() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0160ReqStatusList]";
			if (INV_ReportFilterPg.verifyPresent_RO0160ReqStatusList() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0160AvailableReqIDList]";
			if (INV_ReportFilterPg.verifyPresent_RO0160AvailableReqIDList() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0160SelectedReqIDList]";
			if (INV_ReportFilterPg.verifyPresent_RO0160SelectedReqIDList() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0160SelecteAllReqIDButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0160SelecteAllReqIDButton() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0160NumberOfLabelsTextBox]";
			if (INV_ReportFilterPg.verifyPresent_RO0160NumberOfLabelsTextBox() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void Select_ReqType(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);
			
			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0160 Filters [Req Type Label]";
			INV_ReportFilterPg.click_RO0160ReqTypeLabel();
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0160ReqTypeList());
			
			action = "RO0160 Filters [Req Type List]";
			if (INV_ReportFilterPg.verifyPresent_RO0160ReqTypeList() != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0160ReqTypeList(DefaultListElementIndex);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0160ReqTypeList(inputdata);
					if (INV_ReportFilterPg.verifyText_RO0160ReqTypeLabel(inputdata)) {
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
	
	public static void Select_ReqStatus(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0160 Filters [Req Status Label]";
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0160ReqStatusLabel());

			INV_ReportFilterPg.click_RO0160ReqStatusLabel();
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			action = "RO0160 Filters [Req Status List]";
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0160ReqStatusList());
			if (INV_ReportFilterPg.verifyPresent_RO0160ReqStatusList() != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0160ReqStatusList(DefaultListElementIndex);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0160ReqStatusList(inputdata);
					if (INV_ReportFilterPg.verifyText_RO0160ReqStatusLabel(inputdata)) {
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
	
	public static void SelectAll_AvailableReqID(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0160 Filters [Selecte All ReqID]";
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0160SelecteAllReqIDButton());
			INV_ReportFilterPg.click_RO0160SelecteAllReqIDButton();
			
			/*try {
				INV_ReportFilterPg.click_RO0160SelecteAllReqIDButton();
			}catch(org.openqa.selenium.WebDriverException e) {
				Thread.sleep(Properties.waitShort);
				INV_ReportFilterPg.click_RO0160SelecteAllReqIDButton_JavascriptExecutor(driver);
			}*/
			test.pass(action + " - clicked");
									
		} catch (Exception e) {
			test.fail(action + " - not clicked");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void Enter_NumberOfLabels(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0160NumberOfLabelsTextBox());
			action = "RO0160 Filters [NumberOfLabels TextBox]";
			if (INV_ReportFilterPg.verifyPresent_RO0160NumberOfLabelsTextBox() != null) {
				INV_ReportFilterPg.fill_RO0160NumberOfLabelsTextBox(inputdata, 0);
				
				INV_ReportFilterPg.getElement_RO0160NumberOfLabelsTextBox().sendKeys(Keys.TAB);
				//Remove focus from the text box to update 
				//Thread.sleep(Properties.waitImplicit);
				//INV_ReportFilterPg.click_RO0160ReqTypeLabel();//.click_RO0160ReportLabel();
				//Thread.sleep(Properties.waitShort);
				
				if (INV_ReportFilterPg.verifyAttribute_RO0160NumberOfLabelsTextBox("value", inputdata)) {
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
