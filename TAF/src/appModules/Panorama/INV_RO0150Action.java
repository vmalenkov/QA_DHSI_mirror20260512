package appModules.Panorama;

import java.time.Duration;

//import java.util.List;
//import java.util.concurrent.TimeUnit;

//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;
//import com.aventstack.extentreports.Status;

//import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
//import utility.Util;

public class INV_RO0150Action extends INV_ROBaseAction {

	public static void NavigateFilterPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "Reports [RO0150 Navigate]";
			INV_ReportsPg.click_RO0150Link_JavascriptExecutor(driver, properties);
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
			
			action = "INV_ReportFilterPg [Wait For Page]";
			BasePage.waitForPageLoaded(new WebDriverWait(driver, Duration.ofSeconds(30)));
			
			action = "INV_ReportFilterPg [RO0150ReportLabel]";			
			if (INV_ReportFilterPg.verifyPresent_RO0150ReportLabel(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0150ReportOutputPDFRadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0150ReportOutputPDFRadioButton(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0150ReqTypeLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0150ReqTypeLabel(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0150ReqTypeList]";
			if (INV_ReportFilterPg.verifyPresent_RO0150ReqTypeList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0150AvailableDeliveryZoneList]";
			if (INV_ReportFilterPg.verifyPresent_RO0150AvailableDeliveryZoneList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0150SelectedDeliveryZoneList]";
			if (INV_ReportFilterPg.verifyPresent_RO0150SelectedDeliveryZoneList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0150SelecteAllDeliveryZoneButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0150SelecteAllDeliveryZoneButton(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0150AvailableReqIDList]";
			if (INV_ReportFilterPg.verifyPresent_RO0150AvailableReqIDList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0150SelectedReqIDList]";
			if (INV_ReportFilterPg.verifyPresent_RO0150SelectedReqIDList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0150SelecteAllReqIDButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0150SelecteAllReqIDButton(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0150OriginalRePrintLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0150OriginalRePrintLabel(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0150OriginalRePrintList]";
			if (INV_ReportFilterPg.verifyPresent_RO0150OriginalRePrintList(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0150ReqTypeFO2Label]";
			if (INV_ReportFilterPg.verifyPresent_RO0150ReqTypeFO2Label(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0150ReqTypeFO2List]";
			if (INV_ReportFilterPg.verifyPresent_RO0150ReqTypeFO2List(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0150ReqIDTextBox]";
			if (INV_ReportFilterPg.verifyPresent_RO0150ReqIDTextBox(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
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
			action = "RO0150 Filters [ReqType Label]";
			INV_ReportFilterPg.click_RO0150ReqTypeLabel(properties);
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0150ReqTypeList(driver, properties), properties);
			
			action = "RO0150 Filters [ReqType List]";
			if (INV_ReportFilterPg.verifyPresent_RO0150ReqTypeList(driver, properties) != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0150ReqTypeList(DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0150ReqTypeList(inputdata, properties);
					if (INV_ReportFilterPg.verifyText_RO0150ReqTypeLabel(inputdata)) {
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

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0150 Filters [Selecte All DeliveryZone]";
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0150SelecteAllDeliveryZoneButton(driver, properties), properties);
			INV_ReportFilterPg.click_RO0150SelecteAllDeliveryZoneButton(properties);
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

			action = "RO0150 Filters [Selecte DeliveryZone]";
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0150AvailableDeliveryZoneList(driver, properties), properties);
			if (INV_ReportFilterPg.verifyPresent_RO0150AvailableDeliveryZoneList(driver, properties) != null) {
				if(DeliveryZone.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0150AvailableDeliveryZoneList(0, properties);
					DeliveryZone = "0";
				}else {
					INV_ReportFilterPg.select_RO0150AvailableDeliveryZoneList(DeliveryZone, properties);
					
				}	
				
				if (INV_ReportFilterPg.verifyEnabled_RO0150SelectDeliveryZoneButton(properties) != null) {
					action = "RO0150 Filters [Add DeliveryZone to Selected]";
					INV_ReportFilterPg.click_RO0150SelectDeliveryZoneButton(properties);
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
			action = "RO0150 Filters [Selecte All ReqID]";
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0150SelecteAllReqIDButton(driver, properties), properties);
			INV_ReportFilterPg.click_RO0150SelecteAllReqIDButton(properties);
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

			action = "RO0150 Filters [Selecte ReqID]";
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0150AvailableReqIDList(driver, properties), properties);
			if (INV_ReportFilterPg.verifyPresent_RO0150AvailableReqIDList(driver, properties) != null) {
				if(ReqID.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0150AvailableReqIDList(0, properties);
					ReqID = "0";
				}else {
					INV_ReportFilterPg.select_RO0150AvailableReqIDList(ReqID, properties);
					
				}	
				
				if (INV_ReportFilterPg.verifyEnabled_RO0150SelectReqIDButton(properties) != null) {
					action = "RO0150 Filters [Add ReqID to Selected]";
					INV_ReportFilterPg.click_RO0150SelectReqIDButton(properties);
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
	
	public static void Select_OriginalRePrint(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0150 Filters [OriginalRePrint Label]";
			INV_ReportFilterPg.click_RO0150OriginalRePrintLabel(properties);
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0150OriginalRePrintList(driver, properties), properties);
			
			action = "RO0150 Filters [OriginalRePrint List]";
			if (INV_ReportFilterPg.verifyPresent_RO0150OriginalRePrintList(driver, properties) != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0150OriginalRePrintList(DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0150OriginalRePrintList(inputdata, properties);
					if (INV_ReportFilterPg.verifyText_RO0150OriginalRePrintLabel(inputdata)) {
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
	
	public static void Select_ReqTypeFO2(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0150 Filters [ReqTypeFO2 Label]";
			INV_ReportFilterPg.click_RO0150ReqTypeFO2Label(properties);
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0150ReqTypeFO2List(driver, properties), properties);
			
			action = "RO0150 Filters [ReqTypeFO2 List]";
			if (INV_ReportFilterPg.verifyPresent_RO0150ReqTypeFO2List(driver, properties) != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0150ReqTypeFO2List(DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0150ReqTypeFO2List(inputdata, properties);
					if (INV_ReportFilterPg.verifyText_RO0150ReqTypeFO2Label(inputdata)) {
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
	
	public static void Select_ReqIDTextBox(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			action = "RO0150 Filters [ReqIDText Box]";
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0150ReqIDTextBox(driver, properties), properties);
			if (INV_ReportFilterPg.verifyPresent_RO0150ReqIDTextBox(driver, properties) != null) {
				INV_ReportFilterPg.fill_RO0150ReqIDTextBox(inputdata, 0);
				if (INV_ReportFilterPg.verifyText_RO0150ReqIDTextBox(inputdata)) {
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
