package appModules.Panorama;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class INVPickPackShipRequisitionsAction extends INVProductRequisitionsAction {

	public static void NavigatePickPackShipProduct(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		try {

			INVPickPackShipRequisitionsAction.NavigateProductRequisitions(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
				  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
				
				action = "Inventory [PickPackShipProduct]";
				INVPage.click_PickPackShipProductButton(properties);
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectStatus(WebDriver driver, Properties properties, ExtentTest test, String status) throws Exception {
		String action = "";
		try {

			//pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_SrchPickShipReqPg.class);			
			pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg=(pageObjects.Panorama.INV_SrchPickShipReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchPickShipReqPg.PAGE, driver);

			action = "Search Pick / Ship Requisitions [Status List]";
			INV_SrchPickShipReqPg.select_ReqStatusDropDown(status, properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectShipFrom(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {

			//pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_SrchPickShipReqPg.class);			
			pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg=(pageObjects.Panorama.INV_SrchPickShipReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchPickShipReqPg.PAGE, driver);
			
			if(inputdata.equalsIgnoreCase("NA")) {
				test.pass(action + " - ignored");
				return;
			}
			action = "Search Pick / Ship Requisitions [Status List]";
			INV_SrchPickShipReqPg.select_ShipFromHPDropDown(inputdata, properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SelectOverrideHPSecurity(WebDriver driver, Properties properties, ExtentTest test, boolean doCheck) throws Exception {
		String action = "";
		try {

			//pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_SrchPickShipReqPg.class);
			pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg=(pageObjects.Panorama.INV_SrchPickShipReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchPickShipReqPg.PAGE, driver);

			
			action = "Search Pick / Ship Requisitions [OverrideHPSecurity CheckBox]";
			if (doCheck) {
				INV_SrchPickShipReqPg.select_OverrideHPSecurityCheckBox(properties);
			} else {
				INV_SrchPickShipReqPg.deSelect_OverrideHPSecurityCheckBox(properties);
			}
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateShipToHPSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			//pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_SrchPickShipReqPg.class);
			pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg=(pageObjects.Panorama.INV_SrchPickShipReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchPickShipReqPg.PAGE, driver);

			action = "Search Pick / Ship Requisitions [ShipToHPSearch List]";
			INV_SrchPickShipReqPg.click_ShipToHPSearchLink(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			//pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_SrchPickShipReqPg.class);
			pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg=(pageObjects.Panorama.INV_SrchPickShipReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchPickShipReqPg.PAGE, driver);

			
			action = "Search Pick / Ship Requisitions [Search Button]";
			INV_SrchPickShipReqPg.click_SearchButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static boolean VerifyRequisitionFound(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		boolean isFound = false;
		String action = "";
		try {

			//pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_SrchPickShipReqPg.class);
			pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg=(pageObjects.Panorama.INV_SrchPickShipReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchPickShipReqPg.PAGE, driver);

			action = "Search Pick / Ship Requisitions [SearchResultRow1 CheckBox]";
			if (INV_SrchPickShipReqPg.verifyPresent_SearchResultRow1CheckBox(driver, properties) != null) {
				isFound = true;
				test.info(action + " - search returns results");
			} else {
				test.info(action + " - search doesn't return results");
			}
			// Thread.sleep(Properties.waitShort);

			return isFound;
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectRequisition(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			//pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_SrchPickShipReqPg.class);
			pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg=(pageObjects.Panorama.INV_SrchPickShipReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchPickShipReqPg.PAGE, driver);

			action = "Search Pick / Ship Requisitions [SearchResultRow1 CheckBox]";
			INV_SrchPickShipReqPg.select_SearchResultRow1CheckBox(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - checked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}	

	public static void NavigatePickList(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			//pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_SrchPickShipReqPg.class);
			pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg=(pageObjects.Panorama.INV_SrchPickShipReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchPickShipReqPg.PAGE, driver);

			action = "Search Pick / Ship Requisitions [PickList Button]";
			INV_SrchPickShipReqPg.click_PickListButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - checked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigatePackShip(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			//pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_SrchPickShipReqPg.class);
			pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg=(pageObjects.Panorama.INV_SrchPickShipReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchPickShipReqPg.PAGE, driver);

			action = "Search Pick / Ship Requisitions [PackShip Button]";
			INV_SrchPickShipReqPg.waitForDisabledElement(driver, INV_SrchPickShipReqPg.getElement_PackShipButton(driver, properties), properties);
			INV_SrchPickShipReqPg.click_PackShipButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - checked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigatePickShipRequisitionCancell(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			//pageObjects.Panorama.INV_PickShipReqPg INV_PickShipReqPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_PickShipReqPg.class);

			pageObjects.Panorama.INV_PickShipReqPg INV_PickShipReqPg=(pageObjects.Panorama.INV_PickShipReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_PickShipReqPg.PAGE, driver);

			action = "Pick / Ship Requisition [Cancel Button]";
			INV_PickShipReqPg.click_CancelButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
	
	public static void NavigateFastTrackPack(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			//pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_SrchPickShipReqPg.class);
			pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg=(pageObjects.Panorama.INV_SrchPickShipReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchPickShipReqPg.PAGE, driver);

			
			action = "Search Pick / Ship Requisitions [FastTrackPack Button]";
			INV_SrchPickShipReqPg.click_FastTrackPackButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}	
	
	public static boolean VerifyinfoMessage(WebDriver driver, Properties properties, ExtentTest test, String expectedValue) throws Exception {
		boolean isFound = false;
		String action = "";
		try {

			//pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_SrchPickShipReqPg.class);
			pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg=(pageObjects.Panorama.INV_SrchPickShipReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchPickShipReqPg.PAGE, driver);

			action = "Search Pick / Ship Requisitions [infoMessage_ClickAgain Label]";
			if (INV_SrchPickShipReqPg.verifyPresent_infoMessageLabel(driver, properties) != null) {
				isFound = true;
				test.info(action + " - found");
				
				if(INV_SrchPickShipReqPg.getText_infoMessageLabel().contains(expectedValue)) {
					isFound = true;
					test.info(action + " - verified");
				}else {
					isFound = false;
					test.info(action + " - expected value [" + expectedValue + "] does not match actual [" + INV_SrchPickShipReqPg.getText_infoMessageLabel() + "]");
				}
			} else {
				test.info(action + " - not found");
			}
			// Thread.sleep(Properties.waitShort);

			return isFound;
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SelectPackRequisitionPackingReport(WebDriver driver, Properties properties, ExtentTest test, String reportName) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			//pageObjects.Panorama.INV_PackReqPg INV_PackReqPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_PackReqPg.class);
			pageObjects.Panorama.INV_PackReqPg INV_PackReqPg=(pageObjects.Panorama.INV_PackReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_PackReqPg.PAGE, driver);
			//INV_PackReqPg.waitForDisabledElement(driver, INV_PackReqPg.getElement_PackingReportDropDown());
			action = "Pick / Ship Requisition [PackingReport DropDown - " + reportName + "]";
			INV_PackReqPg.select_PackingReportDropDown(reportName, properties);
			test.pass(action + " - selected");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
	
	public static void SelectPackRequisitionPrintShippingLabel(WebDriver driver, Properties properties, ExtentTest test, String reportName) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			//pageObjects.Panorama.INV_PackReqPg INV_PackReqPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_PackReqPg.class);
			pageObjects.Panorama.INV_PackReqPg INV_PackReqPg=(pageObjects.Panorama.INV_PackReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_PackReqPg.PAGE, driver);

			action = "Pick / Ship Requisition [PrintShippingLabel DropDown]";
			INV_PackReqPg.select_PrintShippingLabelDropDown(reportName, properties);
			test.pass(action + " - selected");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
	
	public static void NavigatePackRequisitionPrintReport(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			//pageObjects.Panorama.INV_PackReqPg INV_PackReqPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_PackReqPg.class);
			pageObjects.Panorama.INV_PackReqPg INV_PackReqPg=(pageObjects.Panorama.INV_PackReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_PackReqPg.PAGE, driver);

			action = "Pick / Ship Requisition [PrintReport Button]";
			INV_PackReqPg.click_PrintReportButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
	
	public static void NavigatePackRequisitionPrintLabels(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			//pageObjects.Panorama.INV_PackReqPg INV_PackReqPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_PackReqPg.class);
			pageObjects.Panorama.INV_PackReqPg INV_PackReqPg=(pageObjects.Panorama.INV_PackReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_PackReqPg.PAGE, driver);

			action = "Pick / Ship Requisition [PrintLabels Button]";
			INV_PackReqPg.click_PrintLabelsButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
	
	public static String ExtractPackRequisitionRequisitionID(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			//pageObjects.Panorama.INV_PackReqPg INV_PackReqPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_PackReqPg.class);
			pageObjects.Panorama.INV_PackReqPg INV_PackReqPg=(pageObjects.Panorama.INV_PackReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_PackReqPg.PAGE, driver);

			action = "Pick / Ship Requisition [Requisition ID]";
			action = INV_PackReqPg.getText_ReqIDLabel();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - extracted");
			return action;

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static String ExtractRO0160ShippingLabelID(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			//pageObjects.Panorama.INV_PackReqPg INV_PackReqPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_PackReqPg.class);
			pageObjects.Panorama.INV_PackReqPg INV_PackReqPg=(pageObjects.Panorama.INV_PackReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_PackReqPg.PAGE, driver);

			action = "Pick / Ship Requisition [RO0160 Shipping Label ID]";
			WebElement we = INV_PackReqPg.getElement_RO0160ShippingLabelWebElement(driver, properties);
			if (we != null) {
				action = we.getAttribute("value");
			}
			// Thread.sleep(Properties.waitShort);
			if(!action.isEmpty()) {
				test.pass(action + " - extracted");
			}
			return action;

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static String ExtractRO0150BPackingSlipID(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			//pageObjects.Panorama.INV_PackReqPg INV_PackReqPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_PackReqPg.class);
			pageObjects.Panorama.INV_PackReqPg INV_PackReqPg=(pageObjects.Panorama.INV_PackReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_PackReqPg.PAGE, driver);

			action = "Pick / Ship Requisition [RO0150B Packing Slip ID]";
			WebElement we = INV_PackReqPg.getElement_RO0150BPackingSlipWebElement(driver, properties);
			if (we != null) {
				action = we.getAttribute("value");
			}
			// Thread.sleep(Properties.waitShort);
			if(!action.isEmpty()) {
				test.pass(action + " - extracted");
			}
			return action;

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigatePackRequisitionCancell(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			//pageObjects.Panorama.INV_PackReqPg INV_PackReqPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_PackReqPg.class);
			pageObjects.Panorama.INV_PackReqPg INV_PackReqPg=(pageObjects.Panorama.INV_PackReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_PackReqPg.PAGE, driver);

			action = "Pack Requisition [Cancel Button]";
			INV_PackReqPg.waitForDisabledElement(driver, INV_PackReqPg.getElement_CancelButton(driver, properties), properties);
			INV_PackReqPg.click_CancelButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
	
	public static void ValidatePackRequisitionPrintLabels(WebDriver driver, Properties properties, ExtentTest test, String reportName,String urlparamsString,LinkedHashMap<String, String> urlparamsvalues, String [] expectedvalues) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			
			//pageObjects.Panorama.INV_PackReqPg INV_PackReqPg = PageFactory.initElements(driver,
			//																			pageObjects.Panorama.INV_PackReqPg.class);
			pageObjects.Panorama.INV_PackReqPg INV_PackReqPg=(pageObjects.Panorama.INV_PackReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_PackReqPg.PAGE, driver);

			action = "Pack Requisition [PrintLabelsButton]";
			if(INV_PackReqPg.verifyPresent_PrintLabelsButton(driver, properties)==null) {
				test.fail(action + " - not present");
			}else {		
				LinkedHashMap<String, String> urlparammap = parsemapURLParams(urlparamsString);
				mapURLParams(urlparammap,urlparamsvalues);
				read_validateReport(driver, test, "Pack Requisition [Shipping Label]", "/Inventory/servlets/LabelsServlet", urlparammap, expectedvalues, properties);
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
	
	public static void ValidatePackRequisitionPrintReport(WebDriver driver, Properties properties, ExtentTest test, String reportName,String urlparamsString,LinkedHashMap<String, String> urlparamsvalues, String [] expectedvalues) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			
			//pageObjects.Panorama.INV_PackReqPg INV_PackReqPg = PageFactory.initElements(driver,
			//																			pageObjects.Panorama.INV_PackReqPg.class);
			pageObjects.Panorama.INV_PackReqPg INV_PackReqPg=(pageObjects.Panorama.INV_PackReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_PackReqPg.PAGE, driver);

			action = "Pack Requisition [PrintReportButton]";
			if(INV_PackReqPg.verifyEnabled_PrintReportButton(properties)==null) {
				test.fail(action + " - not present");
			}else {		
				LinkedHashMap<String, String> urlparammap = parsemapURLParams(urlparamsString);
				mapURLParams(urlparammap,urlparamsvalues);
				read_validateReport(driver, test, "Pack Requisition [Packing Report]", "/Inventory/servlets/LabelsServlet", urlparammap, expectedvalues, properties);
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
	
	public static String RequisitionID = "requisitionid";
	public static String ReportId = "reportId";
	private static void mapURLParams(HashMap<String, String> urlparam, HashMap<String, String> urlparamvalues) {
		Set<String> valuesKeys = urlparamvalues.keySet();
		for(String valueKey : valuesKeys) {
			switch(valueKey.toLowerCase()) {
			case "requisitionid":
				if(urlparam.containsKey("objectId")) {
					urlparam.put("objectId", urlparamvalues.get(valueKey));
				}
				break;
			case "reportid":
				if(urlparam.containsKey("reportId")) {
					urlparam.put("reportId", urlparamvalues.get(valueKey));
				}
				break;	
			}
		}
	}
	
	public static void ValidateINV_SrchPickShipReqPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			//pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_SrchPickShipReqPg.class);
			pageObjects.Panorama.INV_SrchPickShipReqPg INV_SrchPickShipReqPg=(pageObjects.Panorama.INV_SrchPickShipReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchPickShipReqPg.PAGE, driver);

			action = "INV_SrchPickShipReqPg [PageTitleLabel]";
			if (INV_SrchPickShipReqPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [ShipToHPDropDown]";
			if (INV_SrchPickShipReqPg.verifyPresent_ShipToHPTextBox(driver, properties)!= null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [ShipToHPSearchLink]";
			if (INV_SrchPickShipReqPg.verifyPresent_ShipToHPSearchLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [ShipFromHPDropDown]";
			if (INV_SrchPickShipReqPg.verifyPresent_ShipFromHPDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [ReqStatusDropDown]";
			if (INV_SrchPickShipReqPg.verifyPresent_ReqStatusDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [ReqIDTextBox]";
			if (INV_SrchPickShipReqPg.verifyPresent_ReqIDTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [OverrideHPSecurityCheckBox]";
			if (INV_SrchPickShipReqPg.verifyPresent_OverrideHPSecurityCheckBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [SearchButton]";
			if (INV_SrchPickShipReqPg.verifyPresent_SearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [CancelReqButton]";
			if (INV_SrchPickShipReqPg.verifyPresent_CancelReqButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [DeliveredButton]";
			if (INV_SrchPickShipReqPg.verifyPresent_DeliveredButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [PickListButton]";
			if (INV_SrchPickShipReqPg.verifyPresent_PickListButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [PrintPickListButton]";
			if (INV_SrchPickShipReqPg.verifyPresent_PrintPickListButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [PackShipButton]";
			if (INV_SrchPickShipReqPg.verifyPresent_PackShipButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [FastTrackPackButton]";
			if (INV_SrchPickShipReqPg.verifyPresent_FastTrackPackButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [CreateManifestButton]";
			if (INV_SrchPickShipReqPg.verifyPresent_CreateManifestButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [ResetToPackedButton]";
			if (INV_SrchPickShipReqPg.verifyPresent_ResetToPackedButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [ShipButton]";
			if (INV_SrchPickShipReqPg.verifyPresent_ShipButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [ShipToTransitPointButton]";
			if (INV_SrchPickShipReqPg.verifyPresent_ShipToTransitPointButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [PreferredDeliveryMethosDropDown]";
			if (INV_SrchPickShipReqPg.verifyPresent_PreferredDeliveryMethosDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [UpdateButton]";
			if (INV_SrchPickShipReqPg.verifyPresent_UpdateButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [PackingReportsDropDown]";
			if (INV_SrchPickShipReqPg.verifyPresent_PackingReportsDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [PrintPackingReportButton]";
			if (INV_SrchPickShipReqPg.verifyPresent_PrintPackingReportButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [ShippingLabelsDropDown]";
			if (INV_SrchPickShipReqPg.verifyPresent_ShippingLabelsDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [NoOfLabelsDropDown]";
			if (INV_SrchPickShipReqPg.verifyPresent_NoOfLabelsDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [PrintShippingLabelsButton]";
			if (INV_SrchPickShipReqPg.verifyPresent_PrintShippingLabelsButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [ManifestReportsDropDown]";
			if (INV_SrchPickShipReqPg.verifyPresent_ManifestReportsDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchPickShipReqPg [PrintManifestReportButton]";
			if (INV_SrchPickShipReqPg.verifyPresent_PrintManifestReportButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			if (test.getStatus() != Status.PASS) {
				BaseAction.takeScreenShot(action, test, driver, reportFolder);
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_PickShipReqPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			//pageObjects.Panorama.INV_PickShipReqPg INV_PickShipReqPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_PickShipReqPg.class);
			pageObjects.Panorama.INV_PickShipReqPg INV_PickShipReqPg=(pageObjects.Panorama.INV_PickShipReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_PickShipReqPg.PAGE, driver);

			action = "INV_PickShipReqPg [PageTitleLabel]";
			if (INV_PickShipReqPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PickShipReqPg [ShipToHPLabel]";
			if (INV_PickShipReqPg.verifyPresent_ShipToHPLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PickShipReqPg [RequisitionTypeLabel]";
			if (INV_PickShipReqPg.verifyPresent_RequisitionTypeLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PickShipReqPg [PickupDateDropDown]";
			if (INV_PickShipReqPg.verifyPresent_PickupDateDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PickShipReqPg [ReqStatusLabel]";
			if (INV_PickShipReqPg.verifyPresent_ReqStatusLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PickShipReqPg [ReqIDLabel]";
			if (INV_PickShipReqPg.verifyPresent_ReqIDLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PickShipReqPg [DeliveryMethodDropDown]";
			if (INV_PickShipReqPg.verifyPresent_DeliveryMethodDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PickShipReqPg [PickQTYRow1TextBox]";
			if (INV_PickShipReqPg.verifyPresent_PickQTYRow1TextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PickShipReqPg [CancelReqButton]";
			if (INV_PickShipReqPg.verifyPresent_CancelReqButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PickShipReqPg [AttachDocButton]";
			if (INV_PickShipReqPg.verifyPresent_AttachDocButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PickShipReqPg [SaveAsDraftButton]";
			if (INV_PickShipReqPg.verifyPresent_SaveAsDraftButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PickShipReqPg [CompletePickingButton]";
			if (INV_PickShipReqPg.verifyPresent_CompletePickingButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PickShipReqPg [CompletePickingToPackingButton]";
			if (INV_PickShipReqPg.verifyPresent_CompletePickingToPackingButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PickShipReqPg [CancelButton]";
			if (INV_PickShipReqPg.verifyPresent_CancelButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			if (test.getStatus() != Status.PASS) {
				BaseAction.takeScreenShot(action, test, driver, reportFolder);
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_PackReqPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {

			//pageObjects.Panorama.INV_PackReqPg INV_PackReqPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_PackReqPg.class);
			pageObjects.Panorama.INV_PackReqPg INV_PackReqPg=(pageObjects.Panorama.INV_PackReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_PackReqPg.PAGE, driver);

			action = "INV_PackReqPg [PageTitleLabel]";
			if (INV_PackReqPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PackReqPg [ShipToHPLabel]";
			if (INV_PackReqPg.verifyPresent_ShipToHPLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PackReqPg [RequisitionTypeLabel]";
			if (INV_PackReqPg.verifyPresent_RequisitionTypeLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PackReqPg [PickupDateDropDown]";
			if (INV_PackReqPg.verifyPresent_PickupDateDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PackReqPg [ReqStatusLabel]";
			if (INV_PackReqPg.verifyPresent_ReqStatusLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PackReqPg [ReqIDLabel]";
			if (INV_PackReqPg.verifyPresent_ReqIDLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PackReqPg [DeliveryMethodDropDown]";
			if (INV_PackReqPg.verifyPresent_DeliveryMethodDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

//			action = "INV_PackReqPg [AddContainerButton]";
//			if (INV_PackReqPg.verifyPresent_AddContainerButton() != null) {
//				test.pass(action + " - verified");
//			} else {
//				test.fail(action + " - not present");
//			}

			action = "INV_PackReqPg [PrintShippingLabelDropDown]";
			if (INV_PackReqPg.verifyPresent_PrintShippingLabelDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PackReqPg [PrintLabelsButton]";
			if (INV_PackReqPg.verifyPresent_PrintLabelsButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PackReqPg [PackingReportDropDown]";
			if (INV_PackReqPg.verifyPresent_PackingReportDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PackReqPg [PrintReportButton]";
			if (INV_PackReqPg.verifyPresent_PrintReportButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PackReqPg [CancelRequisitionButton]";
			if (INV_PackReqPg.verifyPresent_CancelRequisitionButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PackReqPg [NotDeliveredButton]";
			if (INV_PackReqPg.verifyPresent_NotDeliveredButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PackReqPg [ResetToPackedButton]";
			if (INV_PackReqPg.verifyPresent_ResetToPackedButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PackReqPg [DeliveredButton]";
			if (INV_PackReqPg.verifyPresent_DeliveredButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PackReqPg [AttachDocumentButton]";
			if (INV_PackReqPg.verifyPresent_AttachDocumentButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PackReqPg [CompletePackingButton]";
			if (INV_PackReqPg.verifyPresent_CompletePackingButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PackReqPg [CompleteShippingButton]";
			if (INV_PackReqPg.verifyPresent_CompleteShippingButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PackReqPg [SaveAsDraftButton]";
			if (INV_PackReqPg.verifyPresent_SaveAsDraftButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PackReqPg [CompletePackingToTransitShippingButton]";
			if (INV_PackReqPg.verifyPresent_CompletePackingToTransitShippingButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PackReqPg [GenerateShippingManifestButton]";
			if (INV_PackReqPg.verifyPresent_GenerateShippingManifestButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PackReqPg [CancelButton]";
			if (INV_PackReqPg.verifyPresent_CancelButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			
			if (test.getStatus() != Status.PASS) {
				BaseAction.takeScreenShot(action, test, driver, reportFolder);
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	
}
