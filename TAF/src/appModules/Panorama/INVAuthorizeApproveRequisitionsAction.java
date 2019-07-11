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

public class INVAuthorizeApproveRequisitionsAction extends INVProductRequisitionsAction {

	public static void NavigateAuthorizeApprove(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		try {

			INVAuthorizeApproveRequisitionsAction.NavigateProductRequisitions(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
				  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);

				action = "Inventory [Authorize/Approve]";
				INVPage.click_AuthorizeApproveButton(properties);
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_AuthAppReqSearchPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_AuthAppReqSearchPg INV_AuthAppReqSearchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_AuthAppReqSearchPg.class);
			pageObjects.Panorama.INV_AuthAppReqSearchPg INV_AuthAppReqSearchPg=(pageObjects.Panorama.INV_AuthAppReqSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_AuthAppReqSearchPg.PAGE, driver);
			action = "INV_AuthAppReqSearchPg [PageTitleLabel]";
			if (INV_AuthAppReqSearchPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AuthAppReqSearchPg [ShipToHPTextBox]";
			if (INV_AuthAppReqSearchPg.verifyPresent_ShipToHPTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AuthAppReqSearchPg [ShipToHPSearchLink]";
			if (INV_AuthAppReqSearchPg.verifyPresent_ShipToHPSearchLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AuthAppReqSearchPg [ShipFromHPDropDown]";
			if (INV_AuthAppReqSearchPg.verifyPresent_ShipFromHPDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AuthAppReqSearchPg [ReqStatusDropDown]";
			if (INV_AuthAppReqSearchPg.verifyPresent_ReqStatusDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AuthAppReqSearchPg [ReqIDTextBox]";
			if (INV_AuthAppReqSearchPg.verifyPresent_ReqIDTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AuthAppReqSearchPg [OverrideHPSecurityCheckBox]";
			if (INV_AuthAppReqSearchPg.verifyPresent_OverrideHPSecurityCheckBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AuthAppReqSearchPg [SearchButton]";
			if (INV_AuthAppReqSearchPg.verifyPresent_SearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AuthAppReqSearchPg [ApproveButton]";
			if (INV_AuthAppReqSearchPg.verifyPresent_ApproveButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AuthAppReqSearchPg [AuthorizeButton]";
			if (INV_AuthAppReqSearchPg.verifyPresent_AuthorizeButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AuthAppReqSearchPg [ChangeToPendingApprovalButton]";
			if (INV_AuthAppReqSearchPg.verifyPresent_ChangeToPendingApprovalButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectStatus(WebDriver driver, Properties properties, ExtentTest test, String status) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_AuthAppReqSearchPg INV_AuthAppReqSearchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_AuthAppReqSearchPg.class);
			pageObjects.Panorama.INV_AuthAppReqSearchPg INV_AuthAppReqSearchPg=(pageObjects.Panorama.INV_AuthAppReqSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_AuthAppReqSearchPg.PAGE, driver);
			action = "Approve / Authoriz - Search Requisitions [Status List]";
			INV_AuthAppReqSearchPg.select_ReqStatusDropDown(status, properties);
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

		//	pageObjects.Panorama.INV_AuthAppReqSearchPg INV_AuthAppReqSearchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_AuthAppReqSearchPg.class);
			pageObjects.Panorama.INV_AuthAppReqSearchPg INV_AuthAppReqSearchPg=(pageObjects.Panorama.INV_AuthAppReqSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_AuthAppReqSearchPg.PAGE, driver);
			action = "Approve / Authoriz - Search Requisitions [OverrideHPSecurity CheckBox]";
			if (doCheck) {
				INV_AuthAppReqSearchPg.select_OverrideHPSecurityCheckBox(properties);
			} else {
				INV_AuthAppReqSearchPg.deSelect_OverrideHPSecurityCheckBox(properties);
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

		//	pageObjects.Panorama.INV_AuthAppReqSearchPg INV_AuthAppReqSearchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_AuthAppReqSearchPg.class);
			pageObjects.Panorama.INV_AuthAppReqSearchPg INV_AuthAppReqSearchPg=(pageObjects.Panorama.INV_AuthAppReqSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_AuthAppReqSearchPg.PAGE, driver);
			action = "Approve / Authoriz - Search Requisitions [ShipToHPSearch List]";
			INV_AuthAppReqSearchPg.click_ShipToHPSearchLink(properties);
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

		//	pageObjects.Panorama.INV_AuthAppReqSearchPg INV_AuthAppReqSearchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_AuthAppReqSearchPg.class);
			pageObjects.Panorama.INV_AuthAppReqSearchPg INV_AuthAppReqSearchPg=(pageObjects.Panorama.INV_AuthAppReqSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_AuthAppReqSearchPg.PAGE, driver);
			action = "Approve / Authoriz - Search Requisitions [Search Button]";
			INV_AuthAppReqSearchPg.click_SearchButton(properties);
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

		//	pageObjects.Panorama.INV_AuthAppReqSearchPg INV_AuthAppReqSearchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_AuthAppReqSearchPg.class);
			pageObjects.Panorama.INV_AuthAppReqSearchPg INV_AuthAppReqSearchPg=(pageObjects.Panorama.INV_AuthAppReqSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_AuthAppReqSearchPg.PAGE, driver);
			action = "Approve / Authoriz - Search Requisitions [SearchResultRow1 CheckBox]";
			if (INV_AuthAppReqSearchPg.verifyPresent_SearchResultRow1CheckBox(driver, properties) != null) {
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

		//	pageObjects.Panorama.INV_AuthAppReqSearchPg INV_AuthAppReqSearchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_AuthAppReqSearchPg.class);
			pageObjects.Panorama.INV_AuthAppReqSearchPg INV_AuthAppReqSearchPg=(pageObjects.Panorama.INV_AuthAppReqSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_AuthAppReqSearchPg.PAGE, driver);
			action = "Approve / Authoriz - Search Requisitions [SearchResultRow1 CheckBox]";
			INV_AuthAppReqSearchPg.select_SearchResultRow1CheckBox(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - checked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateApprove(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_AuthAppReqSearchPg INV_AuthAppReqSearchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_AuthAppReqSearchPg.class);
			pageObjects.Panorama.INV_AuthAppReqSearchPg INV_AuthAppReqSearchPg=(pageObjects.Panorama.INV_AuthAppReqSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_AuthAppReqSearchPg.PAGE, driver);
			action = "Approve / Authoriz - Search Requisitions [Approve Button]";
			INV_AuthAppReqSearchPg.click_ApproveButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - checked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_ApproveReqPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ApproveReqPg INV_ApproveReqPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_ApproveReqPg.class);
			pageObjects.Panorama.INV_ApproveReqPg INV_ApproveReqPg=(pageObjects.Panorama.INV_ApproveReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_ApproveReqPg.PAGE, driver);
			action = "INV_ApproveReqPg [PageTitleLabel]";
			if (INV_ApproveReqPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [ReqIDLabel]";
			if (INV_ApproveReqPg.verifyPresent_ReqIDLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [ReqTypeLabel]";
			if (INV_ApproveReqPg.verifyPresent_ReqTypeLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [ShipToHPLabel]";
			if (INV_ApproveReqPg.verifyPresent_ShipToHPLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [RequstorReqDateLabel]";
			if (INV_ApproveReqPg.verifyPresent_RequstorReqDateLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [PickDateYTextBox]";
			if (INV_ApproveReqPg.verifyPresent_PickDateYTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [PickDateMTextBox]";
			if (INV_ApproveReqPg.verifyPresent_PickDateMTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [PickDateDTextBox]";
			if (INV_ApproveReqPg.verifyPresent_PickDateDTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [RequiredDeliveryDropDown]";
			if (INV_ApproveReqPg.verifyPresent_RequiredDeliveryDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [PreferredDeliveryMethodDropDown]";
			if (INV_ApproveReqPg.verifyPresent_PreferredDeliveryMethodDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [ShipFromHPLabel]";
			if (INV_ApproveReqPg.verifyPresent_ShipFromHPLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [ReqStatusLabel]";
			if (INV_ApproveReqPg.verifyPresent_ReqStatusLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [SelectAllButton]";
			if (INV_ApproveReqPg.verifyPresent_SelectAllButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [DeselectAllButton]";
			if (INV_ApproveReqPg.verifyPresent_DeselectAllButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [AddLineItemButton]";
			if (INV_ApproveReqPg.verifyPresent_AddLineItemButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [CancelLineItemButton]";
			if (INV_ApproveReqPg.verifyPresent_CancelLineItemButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [DenyLineItemButton]";
			if (INV_ApproveReqPg.verifyPresent_DenyLineItemButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [AssignLotsHPLsButton]";
			if (INV_ApproveReqPg.verifyPresent_AssignLotsHPLsButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [FirstLIStatusLabel]";
			if (INV_ApproveReqPg.verifyPresent_FirstLIStatusLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [FirstLIApprovedQTYTextBox]";
			if (INV_ApproveReqPg.verifyPresent_FirstLIApprovedQTYTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [FirstLineItemCheckBox]";
			if (INV_ApproveReqPg.verifyPresent_FirstLineItemCheckBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [SaveReqButton]";
			if (INV_ApproveReqPg.verifyPresent_SaveReqButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [ApproveReqButton]";
			if (INV_ApproveReqPg.verifyPresent_ApproveReqButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [ApproveAndPickButton]";
			if (INV_ApproveReqPg.verifyPresent_ApproveAndPickButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [DenyReqButton]";
			if (INV_ApproveReqPg.verifyPresent_DenyReqButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [CancelReqButton]";
			if (INV_ApproveReqPg.verifyPresent_CancelReqButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ApproveReqPg [CancelButton]";
			if (INV_ApproveReqPg.verifyPresent_CancelButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateApproveRequisitionPgCancell(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ApproveReqPg INV_ApproveReqPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_ApproveReqPg.class);
			pageObjects.Panorama.INV_ApproveReqPg INV_ApproveReqPg=(pageObjects.Panorama.INV_ApproveReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_ApproveReqPg.PAGE, driver);
			action = "Approve Requisition [Cancel Button]";
			INV_ApproveReqPg.click_CancelButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
}
