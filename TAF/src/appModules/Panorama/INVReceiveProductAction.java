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

	public static void ValidateINV_SrchReceiveReqPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchReceiveReqPg.class);

			action = "INV_SrchReceiveReqPg [PageTitleLabel]";
			if (INV_SrchReceiveReqPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchReceiveReqPg [ShipToHPDropDown]";
			if (INV_SrchReceiveReqPg.verifyPresent_ShipToHPDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchReceiveReqPg [ShipToHPSearchLink]";
			if (INV_SrchReceiveReqPg.verifyPresent_ShipToHPSearchLink() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchReceiveReqPg [ShipFromHPDropDown]";
			if (INV_SrchReceiveReqPg.verifyPresent_ShipFromHPDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchReceiveReqPg [ReqStatusDropDown]";
			if (INV_SrchReceiveReqPg.verifyPresent_ReqStatusDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchReceiveReqPg [ReqTypeDropDown]";
			if (INV_SrchReceiveReqPg.verifyPresent_ReqTypeDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchReceiveReqPg [ReqIDTextBox]";
			if (INV_SrchReceiveReqPg.verifyPresent_ReqIDTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchReceiveReqPg [OverrideHPSecurityCheckBox]";
			if (INV_SrchReceiveReqPg.verifyPresent_OverrideHPSecurityCheckBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchReceiveReqPg [SearchButton]";
			if (INV_SrchReceiveReqPg.verifyPresent_SearchButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchReceiveReqPg [ReceiveRequsitionButton]";
			if (INV_SrchReceiveReqPg.verifyPresent_ReceiveRequsitionButton() != null) {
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

	public static void ValidateINV_ReceiveShipmentPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_ReceiveShipmentPg INV_ReceiveShipmentPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_ReceiveShipmentPg.class);

			action = "INV_ReceiveShipmentPg [PageTitleLabel]";
			if (INV_ReceiveShipmentPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [ShipToHPLabel]";
			if (INV_ReceiveShipmentPg.verifyPresent_ShipToHPLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [RequisitionTypeLabel]";
			if (INV_ReceiveShipmentPg.verifyPresent_RequisitionTypeLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [PickupDateDropDown]";
			if (INV_ReceiveShipmentPg.verifyPresent_PickupDateDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [ReqStatusLabel]";
			if (INV_ReceiveShipmentPg.verifyPresent_ReqStatusLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [ReqIDLabel]";
			if (INV_ReceiveShipmentPg.verifyPresent_ReqIDLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [DeliveryMethodDropDown]";
			if (INV_ReceiveShipmentPg.verifyPresent_DeliveryMethodDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [ColdChainQuarCheckBox]";
			if (INV_ReceiveShipmentPg.verifyPresent_ColdChainQuarCheckBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [HPLDropDown]";
			if (INV_ReceiveShipmentPg.verifyPresent_HPLDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [Container1CheckBox]";
			if (INV_ReceiveShipmentPg.verifyPresent_Container1CheckBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [ExpandContainer1Button]";
			if (INV_ReceiveShipmentPg.verifyPresent_ExpandContainer1Button() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [SaveAsDraftButton]";
			if (INV_ReceiveShipmentPg.verifyPresent_SaveAsDraftButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [ReceiveCompleteButton]";
			if (INV_ReceiveShipmentPg.verifyPresent_ReceiveCompleteButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ReceiveShipmentPg [CancelButton]";
			if (INV_ReceiveShipmentPg.verifyPresent_CancelButton() != null) {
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

	public static void NavigateReqReceiveProduct(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		try {

			INVReceiveProductAction.NavigateProductRequisitions(driver, test);

			if (test.getStatus() == Status.PASS) {
				//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
				  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
				
				action = "Inventory [ReceiveReqProduct]";
				INVPage.click_ReceiveReqProductButton();
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectStatus(WebDriver driver, ExtentTest test, String status) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchReceiveReqPg.class);

			action = "Search Receive Requisition [Status List]";
			INV_SrchReceiveReqPg.select_ReqStatusDropDown(status);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectRequisitionType(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchReceiveReqPg.class);

			action = "Search Receive Requisition [Status Type]";
			INV_SrchReceiveReqPg.select_ReqTypeDropDown(inputdata);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectOverrideHPSecurity(WebDriver driver, ExtentTest test, boolean doCheck) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchReceiveReqPg.class);

			action = "Search Receive Requisition [OverrideHPSecurity CheckBox]";
			if (doCheck) {
				INV_SrchReceiveReqPg.select_OverrideHPSecurityCheckBox();
			} else {
				INV_SrchReceiveReqPg.deSelect_OverrideHPSecurityCheckBox();
			}
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateShipToHPSearch(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchReceiveReqPg.class);

			action = "Search Receive Requisition [ShipToHPSearch List]";
			INV_SrchReceiveReqPg.click_ShipToHPSearchLink();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateSearch(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchReceiveReqPg.class);

			action = "Search Receive Requisition [Search Button]";
			INV_SrchReceiveReqPg.click_SearchButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static boolean VerifyRequisitionFound(WebDriver driver, ExtentTest test) throws Exception {
		boolean isFound = false;
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchReceiveReqPg.class);

			action = "Search Receive Requisition [SearchResultRow1 RadioButton]";
			if (INV_SrchReceiveReqPg.verifyPresent_SearchResultRow1RadioButton() != null) {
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

	public static void SelectRequisition(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchReceiveReqPg.class);

			action = "Search Receive Requisition [SearchResultRow1 RadioButton]";
			INV_SrchReceiveReqPg.select_SearchResultRow1RadioButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - checked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateReceiveRequisition(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchReceiveReqPg INV_SrchReceiveReqPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchReceiveReqPg.class);

			action = "Search Receive Requisition [ReceiveRequsition Button]";
			INV_SrchReceiveReqPg.waitForDisabledElement(driver, INV_SrchReceiveReqPg.verifyPresent_ReceiveRequsitionButton());
			INV_SrchReceiveReqPg.click_ReceiveRequsitionButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - checked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}


}
