package appModules.Panorama;

import java.util.List;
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

public class INVReceiveProductAction extends INVProductRequisitionsAction {

	public static void ValidateINV_SrchReceiveReqPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_SrchReceiveReqPg.class);
			pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg=(pageObjects.Panorama.INV_SrchReceiveReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchReceiveReqPg.PAGE, driver);
			action = "INV_SrchReceiveReqPg [PageTitleLabel]";
			if (INV_SrchReceiveReqPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchReceiveReqPg [ShipToHPDropDown]";
			if (INV_SrchReceiveReqPg.verifyPresent_ShipToHPDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchReceiveReqPg [ShipToHPSearchLink]";
			if (INV_SrchReceiveReqPg.verifyPresent_ShipToHPSearchLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchReceiveReqPg [ShipFromHPDropDown]";
			if (INV_SrchReceiveReqPg.verifyPresent_ShipFromHPDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchReceiveReqPg [ReqStatusDropDown]";
			if (INV_SrchReceiveReqPg.verifyPresent_ReqStatusDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchReceiveReqPg [ReqTypeDropDown]";
			if (INV_SrchReceiveReqPg.verifyPresent_ReqTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchReceiveReqPg [ReqIDTextBox]";
			if (INV_SrchReceiveReqPg.verifyPresent_ReqIDTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchReceiveReqPg [OverrideHPSecurityCheckBox]";
			if (INV_SrchReceiveReqPg.verifyPresent_OverrideHPSecurityCheckBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchReceiveReqPg [SearchButton]";
			if (INV_SrchReceiveReqPg.verifyPresent_SearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchReceiveReqPg [ReceiveRequsitionButton]";
			if (INV_SrchReceiveReqPg.verifyPresent_ReceiveRequsitionButton(driver, properties) != null) {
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

	public static void ValidateINV_ReceiveShipmentPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ReceiveShipmentPg INV_ReceiveShipmentPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_ReceiveShipmentPg.class);
			pageObjects.Panorama.INV_ReceiveShipmentPg INV_ReceiveShipmentPg=(pageObjects.Panorama.INV_ReceiveShipmentPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReceiveShipmentPg.PAGE, driver);
			action = "INV_ReceiveShipmentPg [PageTitleLabel]";
			if (INV_ReceiveShipmentPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [ShipToHPLabel]";
			if (INV_ReceiveShipmentPg.verifyPresent_ShipToHPLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [RequisitionTypeLabel]";
			if (INV_ReceiveShipmentPg.verifyPresent_RequisitionTypeLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [PickupDateDropDown]";
			if (INV_ReceiveShipmentPg.verifyPresent_PickupDateDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [ReqStatusLabel]";
			if (INV_ReceiveShipmentPg.verifyPresent_ReqStatusLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [ReqIDLabel]";
			if (INV_ReceiveShipmentPg.verifyPresent_ReqIDLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [DeliveryMethodDropDown]";
			if (INV_ReceiveShipmentPg.verifyPresent_DeliveryMethodDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [ColdChainQuarCheckBox]";
			if (INV_ReceiveShipmentPg.verifyPresent_ColdChainQuarCheckBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [HPLDropDown]";
			if (INV_ReceiveShipmentPg.verifyPresent_HPLDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [Container1CheckBox]";
			if (INV_ReceiveShipmentPg.verifyPresent_Container1CheckBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [ExpandContainer1Button]";
			if (INV_ReceiveShipmentPg.verifyPresent_ExpandContainer1Button(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [SaveAsDraftButton]";
			if (INV_ReceiveShipmentPg.verifyPresent_SaveAsDraftButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [ReceiveCompleteButton]";
			if (INV_ReceiveShipmentPg.verifyPresent_ReceiveCompleteButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [CancelButton]";
			if (INV_ReceiveShipmentPg.verifyPresent_CancelButton(driver, properties) != null) {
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

	public static void NavigateReqReceiveProduct(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		try {

			INVReceiveProductAction.NavigateProductRequisitions(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
				  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
				
				action = "Inventory [ReceiveReqProduct]";
				INVPage.click_ReceiveReqProductButton(properties);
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

		//	pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_SrchReceiveReqPg.class);
			pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg=(pageObjects.Panorama.INV_SrchReceiveReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchReceiveReqPg.PAGE, driver);
			action = "Search Receive Requisition [Status List]";
			INV_SrchReceiveReqPg.select_ReqStatusDropDown(status, properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectRequisitionType(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_SrchReceiveReqPg.class);
			pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg=(pageObjects.Panorama.INV_SrchReceiveReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchReceiveReqPg.PAGE, driver);
			action = "Search Receive Requisition [Status Type]";
			INV_SrchReceiveReqPg.select_ReqTypeDropDown(inputdata, properties);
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

		//	pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_SrchReceiveReqPg.class);
			pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg=(pageObjects.Panorama.INV_SrchReceiveReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchReceiveReqPg.PAGE, driver);
			action = "Search Receive Requisition [OverrideHPSecurity CheckBox]";
			if (doCheck) {
				INV_SrchReceiveReqPg.select_OverrideHPSecurityCheckBox(properties);
			} else {
				INV_SrchReceiveReqPg.deSelect_OverrideHPSecurityCheckBox(properties);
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

		//	pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_SrchReceiveReqPg.class);
			pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg=(pageObjects.Panorama.INV_SrchReceiveReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchReceiveReqPg.PAGE, driver);
			action = "Search Receive Requisition [ShipToHPSearch List]";
			INV_SrchReceiveReqPg.click_ShipToHPSearchLink(properties);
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

		//	pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_SrchReceiveReqPg.class);
			pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg=(pageObjects.Panorama.INV_SrchReceiveReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchReceiveReqPg.PAGE, driver);
			action = "Search Receive Requisition [Search Button]";
			INV_SrchReceiveReqPg.click_SearchButton(properties);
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

		//	pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_SrchReceiveReqPg.class);
			pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg=(pageObjects.Panorama.INV_SrchReceiveReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchReceiveReqPg.PAGE, driver);
			action = "Search Receive Requisition [SearchResultRow1 RadioButton]";
			if (INV_SrchReceiveReqPg.verifyPresent_SearchResultRow1RadioButton(driver, properties) != null) {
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

		//	pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_SrchReceiveReqPg.class);
			pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg=(pageObjects.Panorama.INV_SrchReceiveReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchReceiveReqPg.PAGE, driver);
			action = "Search Receive Requisition [SearchResultRow1 RadioButton]";
			INV_SrchReceiveReqPg.select_SearchResultRow1RadioButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - checked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateReceiveRequisition(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_SrchReceiveReqPg.class);
			pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg=(pageObjects.Panorama.INV_SrchReceiveReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchReceiveReqPg.PAGE, driver);
			action = "Search Receive Requisition [ReceiveRequsition Button]";
			INV_SrchReceiveReqPg.waitForDisabledElement(driver, INV_SrchReceiveReqPg.verifyPresent_ReceiveRequsitionButton(driver, properties), properties);
			INV_SrchReceiveReqPg.click_ReceiveRequsitionButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - checked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}


}
