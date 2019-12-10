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

	public static void NavigateFilterPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "Reports [RO0160 Navigate]";
			INV_ReportsPg.click_RO0160Link_JavascriptExecutor(driver, properties);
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

			action = "INV_ReportFilterPg [RO0160ReportLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0160ReportLabel(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0160ReportOutputPDFRadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0160ReportOutputPDFRadioButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}

			action = "INV_ReportFilterPg [RO0160ReqTypeLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0160ReqTypeLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0160ReqTypeList]";
			if (INV_ReportFilterPg.verifyPresent_RO0160ReqTypeList(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			
			action = "INV_ReportFilterPg [RO0160ReqStatusLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0160ReqStatusLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0160ReqStatusList]";
			if (INV_ReportFilterPg.verifyPresent_RO0160ReqStatusList(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			//DeliveryZone
			action = "INV_ReportFilterPg [RO0160AvailableDeliveryZoneList]";
			if (INV_ReportFilterPg.verifyPresent_RO0160AvailableDeliveryZoneList(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0160SelectedDeliveryZoneList]";
			if (INV_ReportFilterPg.verifyPresent_RO0160SelectedDeliveryZoneList(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0160SelecteAllDeliveryZoneButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0160SelecteAllDeliveryZoneButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0160AvailableReqIDList]";
			if (INV_ReportFilterPg.verifyPresent_RO0160AvailableReqIDList(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0160SelectedReqIDList]";
			if (INV_ReportFilterPg.verifyPresent_RO0160SelectedReqIDList(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0160SelecteAllReqIDButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0160SelecteAllReqIDButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0160NumberOfLabelsTextBox]";
			for(int i=0;i<properties.numberOfRetries;i++){
				if (INV_ReportFilterPg.verifyPresent_RO0160NumberOfLabelsTextBox(driver, properties) == null) {
					test.fail(action + " - not present [retry#=" + String.valueOf(i)+"]");
				} else {
					test.pass(action + " - verified");
					break;
				}
			}
			
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void Select_ReqType(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);
			
			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0160 Filters [Req Type Label]";
			INV_ReportFilterPg.click_RO0160ReqTypeLabel(properties);
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0160ReqTypeList(driver, properties), properties);
			
			action = "RO0160 Filters [Req Type List]";
			if (INV_ReportFilterPg.verifyPresent_RO0160ReqTypeList(driver, properties) != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0160ReqTypeList(DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0160ReqTypeList(inputdata, properties);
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
	
	public static void Select_ReqStatus(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0160 Filters [Req Status Label]";
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0160ReqStatusLabel(driver, properties), properties);

			INV_ReportFilterPg.click_RO0160ReqStatusLabel(properties);
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			action = "RO0160 Filters [Req Status List]";
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0160ReqStatusList(driver, properties), properties);
			if (INV_ReportFilterPg.verifyPresent_RO0160ReqStatusList(driver, properties) != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0160ReqStatusList(DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0160ReqStatusList(inputdata, properties);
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
	
	public static void SelectAll_AvailableDeliveryZone(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			action = "RO0160 Filters [Selecte All DeliveryZone]";
			
			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
						
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0160AvailableDeliveryZoneList(driver, properties), properties);
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0160SelecteAllDeliveryZoneButton(driver, properties), properties);
			INV_ReportFilterPg.click_RO0160SelecteAllDeliveryZoneButton(properties);
			
			test.pass(action + " - clicked");
									
		} catch (Exception e) {
			test.fail(action + " - not clicked");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void Select_AvailableDeliveryZone(WebDriver driver, Properties properties, ExtentTest test, String DeliveryZone) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			action = "RO0160 Filters [Selecte DeliveryZone]";
			
			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0160AvailableDeliveryZoneList(driver, properties), properties);
			if (INV_ReportFilterPg.verifyPresent_RO0160AvailableDeliveryZoneList(driver, properties) != null) {
				if(DeliveryZone.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0160AvailableDeliveryZoneList(0, properties);
					DeliveryZone = "0";
				}else {
					INV_ReportFilterPg.select_RO0160AvailableDeliveryZoneList(DeliveryZone, properties);
					
				}	
				
				if (INV_ReportFilterPg.verifyEnabled_RO0160SelectDeliveryZoneButton(properties) != null) {
					action = "RO0160 Filters [Add DeliveryZone to Selected]";
					INV_ReportFilterPg.click_RO0160SelectDeliveryZoneButton(properties);
					test.pass(action + " - selected [" + DeliveryZone + "]");
				}else {
					test.fail(action + " - not selected [" + DeliveryZone + "]");
				}
				
			}
									
		} catch (Exception e) {
			test.fail(action + " - not clicked");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void SelectAll_AvailableReqID(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0160 Filters [Selecte All ReqID]";
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0160AvailableReqIDList(driver, properties), properties);
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0160SelecteAllReqIDButton(driver, properties), properties);
			INV_ReportFilterPg.click_RO0160SelecteAllReqIDButton(properties);
			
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
	
	public static void Select_AvailableReqID(WebDriver driver, Properties properties, ExtentTest test, String ReqID) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			action = "RO0160 Filters [Selecte ReqID]";
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0160AvailableReqIDList(driver, properties), properties);
			if (INV_ReportFilterPg.verifyPresent_RO0160AvailableReqIDList(driver, properties) != null) {
				if(ReqID.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0160AvailableReqIDList(0, properties);
					ReqID = "0";
				}else {
					INV_ReportFilterPg.select_RO0160AvailableReqIDList(ReqID, properties);
					
				}	
				
				if (INV_ReportFilterPg.verifyEnabled_RO0160SelectReqIDButton(properties) != null) {
					action = "RO0160 Filters [Add Req to Selected]";
					INV_ReportFilterPg.click_RO0160SelectReqIDButton(properties);
					test.pass(action + " - selected [" + ReqID + "]");
				}else {
					test.fail(action + " - not selected [" + ReqID + "]");
				}
				
			}
									
		} catch (Exception e) {
			test.fail(action + " - not clicked");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}	
	
	public static void Enter_NumberOfLabels(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0160NumberOfLabelsTextBox(driver, properties), properties);
			action = "RO0160 Filters [NumberOfLabels TextBox]";
			if (INV_ReportFilterPg.verifyPresent_RO0160NumberOfLabelsTextBox(driver, properties) != null) {
				INV_ReportFilterPg.fill_RO0160NumberOfLabelsTextBox(inputdata, 0);
				
				INV_ReportFilterPg.getElement_RO0160NumberOfLabelsTextBox(driver, properties).sendKeys(Keys.TAB);
				
				INV_ReportFilterPg.getElement_RO0160AvailableReqIDList(driver, properties).click();
								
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
