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

public class INVManageRequisitionsAction extends INVProductRequisitionsAction {

	public static void NavigateManageRequisitions(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		try {

			INVManageRequisitionsAction.NavigateProductRequisitions(driver, test);

			if (test.getStatus() == Status.PASS) {
				//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
				  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);

				action = "Inventory [Manage Requisitions]";
				INVPage.click_ManageRequisitionsButton();
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_SrchAddReqProdPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_SrchAddReqProdPg INV_SrchAddReqProdPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchAddReqProdPg.class);

			action = "INV_SrchAddReqProdPg [PageTitleLabel]";
			if (INV_SrchAddReqProdPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchAddReqProdPg [ShipToHPTextBox]";
			if (INV_SrchAddReqProdPg.verifyPresent_ShipToHPTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchAddReqProdPg [ShipToHPSearchLink]";
			if (INV_SrchAddReqProdPg.verifyPresent_ShipToHPSearchLink() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchAddReqProdPg [ShipFromHPDropDown]";
			if (INV_SrchAddReqProdPg.verifyPresent_ShipFromHPDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchAddReqProdPg [ReqStatusDropDown]";
			if (INV_SrchAddReqProdPg.verifyPresent_ReqStatusDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchAddReqProdPg [ReqIDTextBox]";
			if (INV_SrchAddReqProdPg.verifyPresent_ReqIDTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchAddReqProdPg [OverrideHPSecurityCheckBox]";
			if (INV_SrchAddReqProdPg.verifyPresent_OverrideHPSecurityCheckBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchAddReqProdPg [SearchButton]";
			if (INV_SrchAddReqProdPg.verifyPresent_SearchButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchAddReqProdPg [CreateReqButton]";
			if (INV_SrchAddReqProdPg.verifyPresent_CreateReqButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectStatus(WebDriver driver, ExtentTest test, String status) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchAddReqProdPg INV_SrchAddReqProdPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchAddReqProdPg.class);

			action = "Search / Add Requisition Product [Status List]";
			INV_SrchAddReqProdPg.select_ReqStatusDropDown(status);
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

			pageObjects.Panorama.INV_SrchAddReqProdPg INV_SrchAddReqProdPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchAddReqProdPg.class);

			action = "Search / Add Requisition Product [OverrideHPSecurity CheckBox]";
			if (doCheck) {
				INV_SrchAddReqProdPg.select_OverrideHPSecurityCheckBox();
			} else {
				INV_SrchAddReqProdPg.deSelect_OverrideHPSecurityCheckBox();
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

			pageObjects.Panorama.INV_SrchAddReqProdPg INV_SrchAddReqProdPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchAddReqProdPg.class);

			action = "Search / Add Requisition Product [ShipToHPSearch Link]";
			INV_SrchAddReqProdPg.click_ShipToHPSearchLink();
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

			pageObjects.Panorama.INV_SrchAddReqProdPg INV_SrchAddReqProdPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchAddReqProdPg.class);

			action = "Search / Add Requisition Product [Search Button]";
			INV_SrchAddReqProdPg.click_SearchButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateCreateRequisition(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchAddReqProdPg INV_SrchAddReqProdPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchAddReqProdPg.class);

			action = "Search / Add Requisition Product [Create Requistion Button]";
			INV_SrchAddReqProdPg.click_CreateReqButton();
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

			pageObjects.Panorama.INV_SrchAddReqProdPg INV_SrchAddReqProdPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchAddReqProdPg.class);

			action = "Search / Add Requisition Product [SearchResultRow1 Link]";
			if (INV_SrchAddReqProdPg.verifyPresent_SearchResultRow1Link() != null) {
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

	public static void NavigateRequisitionIDLink(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchAddReqProdPg INV_SrchAddReqProdPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchAddReqProdPg.class);

			action = "Search / Add Requisition Product [SearchResultRow1 Link]";
			INV_SrchAddReqProdPg.click_SearchResultRow1Link();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_ViewEditReqPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_ViewEditReqPg INV_ViewEditReqPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_ViewEditReqPg.class);

			action = "INV_ViewEditReqPg [PageTitleLabel]";
			if (INV_ViewEditReqPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [SaveReqTopButton]";
			if (INV_ViewEditReqPg.verifyPresent_SaveReqTopButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [SubmitReqTopButton]";
			if (INV_ViewEditReqPg.verifyPresent_SubmitReqTopButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [CreateNewReqTopButton]";
			if (INV_ViewEditReqPg.verifyPresent_CreateNewReqTopButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [CancelTopButton]";
			if (INV_ViewEditReqPg.verifyPresent_CancelTopButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [PrintTopButton]";
			if (INV_ViewEditReqPg.verifyPresent_PrintTopButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [ReqIDLabel]";
			if (INV_ViewEditReqPg.verifyPresent_ReqIDLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [ReqTypeLabel]";
			if (INV_ViewEditReqPg.verifyPresent_ReqTypeLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [ShipToHPTextBox]";
			if (INV_ViewEditReqPg.verifyPresent_ShipToHPTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [RequstorReqDateLabel]";
			if (INV_ViewEditReqPg.verifyPresent_RequstorReqDateLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [ShipToAddressDropDown]";
			if (INV_ViewEditReqPg.verifyPresent_ShipToAddressDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [BillToAddressDropDown]";
			if (INV_ViewEditReqPg.verifyPresent_BillToAddressDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [RequiredDeliveryDropDown]";
			if (INV_ViewEditReqPg.verifyPresent_RequiredDeliveryDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [RequestedDateLabel]";
			if (INV_ViewEditReqPg.verifyPresent_RequestedDateLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [PreferredDeliveryMethodDropDown]";
			if (INV_ViewEditReqPg.verifyPresent_PreferredDeliveryMethodDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [ShipFromHPDropDown]";
			if (INV_ViewEditReqPg.verifyPresent_ShipFromHPDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [ReqStatusLabel]";
			if (INV_ViewEditReqPg.verifyPresent_ReqStatusLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [ShowHistoryButton]";
			if (INV_ViewEditReqPg.verifyPresent_ShowHistoryButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [AddCatalogueItemsButton]";
			if (INV_ViewEditReqPg.verifyPresent_AddCatalogueItemsButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [AddOrderSetButton]";
			if (INV_ViewEditReqPg.verifyPresent_AddOrderSetButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [SelectAllButton]";
			if (INV_ViewEditReqPg.verifyPresent_SelectAllButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [DeselectAllButton]";
			if (INV_ViewEditReqPg.verifyPresent_DeselectAllButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [ReconcileButton]";
			if (INV_ViewEditReqPg.verifyPresent_ReconcileButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [RemoveLineItemsButton]";
			if (INV_ViewEditReqPg.verifyPresent_RemoveLineItemsButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [ResetInvoiceStatusButton]";
			if (INV_ViewEditReqPg.verifyPresent_ResetInvoiceStatusButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [FirstLineItemCheckBox]";
			if (INV_ViewEditReqPg.verifyPresent_FirstLineItemCheckBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [SaveReqButton]";
			if (INV_ViewEditReqPg.verifyPresent_SaveReqButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [SubmitReqButton]";
			if (INV_ViewEditReqPg.verifyPresent_SubmitReqButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [CreateNewReqButton]";
			if (INV_ViewEditReqPg.verifyPresent_CreateNewReqButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [CancelButton]";
			if (INV_ViewEditReqPg.verifyPresent_CancelButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [PrintButton]";
			if (INV_ViewEditReqPg.verifyPresent_PrintButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ViewEditReqPg [CancelRequisitionButton]";
			if (INV_ViewEditReqPg.verifyPresent_CancelRequisitionButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateViewEditReqPgCancell(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_ViewEditReqPg INV_ViewEditReqPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_ViewEditReqPg.class);

			action = "View/Edit Requisition [Cancel Button]";
			INV_ViewEditReqPg.click_CancelButton();
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateCreateNewReqPgCancell(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_CreateNewReqPg INV_CreateNewReqPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_CreateNewReqPg.class);

			action = "Create New Requisition [Cancel Button]";
			INV_CreateNewReqPg.click_CancelButton();
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void ValidateINV_CreateNewReqPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_CreateNewReqPg INV_CreateNewReqPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_CreateNewReqPg.class);

			action = "INV_CreateNewReqPg [PageTitleLabel]";
			if (INV_CreateNewReqPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [SaveReqTopButton]";
			if (INV_CreateNewReqPg.verifyPresent_SaveReqTopButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [SubmitReqTopButton]";
			if (INV_CreateNewReqPg.verifyPresent_SubmitReqTopButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [CreateNewReqTopButton]";
			if (INV_CreateNewReqPg.verifyPresent_CreateNewReqTopButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [CancelTopButton]";
			if (INV_CreateNewReqPg.verifyPresent_CancelTopButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [PrintTopButton]";
			if (INV_CreateNewReqPg.verifyPresent_PrintTopButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [ReqIDLabel]";
			if (INV_CreateNewReqPg.verifyPresent_ReqIDLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [ReqTypeLabel]";
			if (INV_CreateNewReqPg.verifyPresent_ReqTypeLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [ShipToHPTextBox]";
			if (INV_CreateNewReqPg.verifyPresent_ShipToHPTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [ShipToHPSearchTextBox]";
			if (INV_CreateNewReqPg.verifyPresent_ShipToHPSearchTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [RequstorReqDateYTextBox]";
			if (INV_CreateNewReqPg.verifyPresent_RequstorReqDateYTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [RequstorReqDateMTextBox]";
			if (INV_CreateNewReqPg.verifyPresent_RequstorReqDateMTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [RequstorReqDateDTextBox]";
			if (INV_CreateNewReqPg.verifyPresent_RequstorReqDateDTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [ShipToAddressDropDown]";
			if (INV_CreateNewReqPg.verifyPresent_ShipToAddressDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [BillToAddressDropDown]";
			if (INV_CreateNewReqPg.verifyPresent_BillToAddressDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [RequiredDeliveryDropDown]";
			if (INV_CreateNewReqPg.verifyPresent_RequiredDeliveryDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [RequestedDateLabel]";
			if (INV_CreateNewReqPg.verifyPresent_RequestedDateLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [PreferredDeliveryMethodDropDown]";
			if (INV_CreateNewReqPg.verifyPresent_PreferredDeliveryMethodDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [ShipFromHPDropDown]";
			if (INV_CreateNewReqPg.verifyPresent_ShipFromHPDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [ReqStatusLabel]";
			if (INV_CreateNewReqPg.verifyPresent_ReqStatusLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [ShowHistoryButton]";
			if (INV_CreateNewReqPg.verifyPresent_ShowHistoryButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [AddCatalogueItemsButton]";
			if (INV_CreateNewReqPg.verifyPresent_AddCatalogueItemsButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [AddOrderSetButton]";
			if (INV_CreateNewReqPg.verifyPresent_AddOrderSetButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [SelectAllButton]";
			if (INV_CreateNewReqPg.verifyPresent_SelectAllButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [DeselectAllButton]";
			if (INV_CreateNewReqPg.verifyPresent_DeselectAllButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [ReconcileButton]";
			if (INV_CreateNewReqPg.verifyPresent_ReconcileButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [RemoveLineItemsButton]";
			if (INV_CreateNewReqPg.verifyPresent_RemoveLineItemsButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [ResetInvoiceStatusButton]";
			if (INV_CreateNewReqPg.verifyPresent_ResetInvoiceStatusButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [SaveReqButton]";
			if (INV_CreateNewReqPg.verifyPresent_SaveReqButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [SubmitReqButton]";
			if (INV_CreateNewReqPg.verifyPresent_SubmitReqButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [CreateNewReqButton]";
			if (INV_CreateNewReqPg.verifyPresent_CreateNewReqButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [CancelButton]";
			if (INV_CreateNewReqPg.verifyPresent_CancelButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [PrintButton]";
			if (INV_CreateNewReqPg.verifyPresent_PrintButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CreateNewReqPg [CancelRequisitionButton]";
			if (INV_CreateNewReqPg.verifyPresent_CancelRequisitionButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

}
