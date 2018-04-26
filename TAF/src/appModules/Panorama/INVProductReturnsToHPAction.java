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

public class INVProductReturnsToHPAction extends BaseAction {

	public static void ValidateINVSrchRtnToHPPckShpPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchRtnToHPPckShpPg.class);

			action = "INVSrchRtnToHPPckShpPg [PageTitleLabel]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [ShipFromHPDropDown]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_ShipFromHPDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [ShipToHPSearchLink]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_ShipToHPSearchLink() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [ShipToHPWebElement]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_ShipToHPWebElement() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [RetStatusDropDown]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_RetStatusDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [RetTypeDropDown]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_RetTypeDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [RetIDTextBox]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_RetIDTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [OverrideHPSecurityCheckBox]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_OverrideHPSecurityCheckBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [SearchButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_SearchButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [DeliveredButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_DeliveredButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [PickListButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_PickListButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [PrintPickListButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_PrintPickListButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [PackShipButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_PackShipButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [FastTrackPackButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_FastTrackPackButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [CreateManifestButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_CreateManifestButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [ResetToPackedButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_ResetToPackedButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [ShipButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_ShipButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [ShipToTransitPointButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_ShipToTransitPointButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [PackingReportsDropDown]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_PackingReportsDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [PackingReportsButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_PackingReportsButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [ShippingLabelsDropDown]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_ShippingLabelsDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [ShippingLabelsTextBox]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_ShippingLabelsTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [ShippingLabelsButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_ShippingLabelsButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [ManifestReportsDropDown]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_ManifestReportsDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [ManifestReportsButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_ManifestReportsButton() != null) {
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

	public static void ValidateINV_RtnToHPPickShpPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_RtnToHPPickShpPg INV_RtnToHPPickShpPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_RtnToHPPickShpPg.class);

			action = "INV_RtnToHPPickShpPg [PageTitleLabel]";
			if (INV_RtnToHPPickShpPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [ShipFromHPLabel]";
			if (INV_RtnToHPPickShpPg.verifyPresent_ShipFromHPLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [ShipToHPLabel]";
			if (INV_RtnToHPPickShpPg.verifyPresent_ShipToHPLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [ReturnTypeLabel]";
			if (INV_RtnToHPPickShpPg.verifyPresent_ReturnTypeLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [RetStatusLabel]";
			if (INV_RtnToHPPickShpPg.verifyPresent_RetStatusLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [RetIDLabel]";
			if (INV_RtnToHPPickShpPg.verifyPresent_RetIDLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [DeliveryMethodDropDown]";
			if (INV_RtnToHPPickShpPg.verifyPresent_DeliveryMethodDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [CarrierTrackingNumberTextBox]";
			if (INV_RtnToHPPickShpPg.verifyPresent_CarrierTrackingNumberTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [ShippingPaymentTypeCheckBox]";
			if (INV_RtnToHPPickShpPg.verifyPresent_ShippingPaymentTypeCheckBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [ShippingCommentsTextBox]";
			if (INV_RtnToHPPickShpPg.verifyPresent_ShippingCommentsTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [CompletePickingButton]";
			if (INV_RtnToHPPickShpPg.verifyPresent_CompletePickingButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [CompletePickingToPackingButton]";
			if (INV_RtnToHPPickShpPg.verifyPresent_CompletePickingToPackingButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [PickQTY1TextBox]";
			if (INV_RtnToHPPickShpPg.verifyPresent_PickQTY1TextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [CancelButton]";
			if (INV_RtnToHPPickShpPg.verifyPresent_CancelButton() != null) {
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

	public static void ValidateINV_RtnToHPPackPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_RtnToHPPackPg INV_RtnToHPPackPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_RtnToHPPackPg.class);

			action = "INV_RtnToHPPackPg [PageTitleLabel]";
			if (INV_RtnToHPPackPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [ShipFromHPLabel]";
			if (INV_RtnToHPPackPg.verifyPresent_ShipFromHPLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [ShipToHPLabel]";
			if (INV_RtnToHPPackPg.verifyPresent_ShipToHPLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [ReturnTypeLabel]";
			if (INV_RtnToHPPackPg.verifyPresent_ReturnTypeLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [RetStatusLabel]";
			if (INV_RtnToHPPackPg.verifyPresent_RetStatusLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [RetIDLabel]";
			if (INV_RtnToHPPackPg.verifyPresent_RetIDLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [DeliveryMethodDropDown]";
			if (INV_RtnToHPPackPg.verifyPresent_DeliveryMethodDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [CarrierTrackingNumberTextBox]";
			if (INV_RtnToHPPackPg.verifyPresent_CarrierTrackingNumberTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [ShippingPaymentTypeCheckBox]";
			if (INV_RtnToHPPackPg.verifyPresent_ShippingPaymentTypeCheckBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [ShippingCommentsTextBox]";
			if (INV_RtnToHPPackPg.verifyPresent_ShippingCommentsTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [Container1CheckBox]";
			if (INV_RtnToHPPackPg.verifyPresent_Container1CheckBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [ContainerWaight1TextBox]";
			if (INV_RtnToHPPackPg.verifyPresent_ContainerWaight1TextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [ShippingLabelTextBox]";
			if (INV_RtnToHPPackPg.verifyPresent_ShippingLabelTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [ShippingLabelDropDown]";
			if (INV_RtnToHPPackPg.verifyPresent_ShippingLabelDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [ShippingLabelButton]";
			if (INV_RtnToHPPackPg.verifyPresent_ShippingLabelButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [PackingReportDropDown]";
			if (INV_RtnToHPPackPg.verifyPresent_PackingReportDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [PackingReportButton]";
			if (INV_RtnToHPPackPg.verifyPresent_PackingReportButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [NotDeliveredButton]";
			if (INV_RtnToHPPackPg.verifyPresent_NotDeliveredButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [ResetToPackedButton]";
			if (INV_RtnToHPPackPg.verifyPresent_ResetToPackedButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [DeliveredButton]";
			if (INV_RtnToHPPackPg.verifyPresent_DeliveredButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [CompletePackingButton]";
			if (INV_RtnToHPPackPg.verifyPresent_CompletePackingButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [CompleteShippingButton]";
			if (INV_RtnToHPPackPg.verifyPresent_CompleteShippingButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [SaveAsDraftButton]";
			if (INV_RtnToHPPackPg.verifyPresent_SaveAsDraftButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [CompletePackingToTransitShippingButton]";
			if (INV_RtnToHPPackPg.verifyPresent_CompletePackingToTransitShippingButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [GenerateShippingManifestButton]";
			if (INV_RtnToHPPackPg.verifyPresent_GenerateShippingManifestButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [CancelButton]";
			if (INV_RtnToHPPackPg.verifyPresent_CancelButton() != null) {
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

	public static void ValidateINV_SrchRtnToHPApprPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchRtnToHPApprPg.class);

			action = "INV_SrchRtnToHPApprPg [PageTitleLabel]";
			if (INV_SrchRtnToHPApprPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnToHPApprPg [ShipFromHPTextBox]";
			if (INV_SrchRtnToHPApprPg.verifyPresent_ShipFromHPTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnToHPApprPg [ShipFromHPSearchLink]";
			if (INV_SrchRtnToHPApprPg.verifyPresent_ShipFromHPSearchLink() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnToHPApprPg [ShipToHPDropDown]";
			if (INV_SrchRtnToHPApprPg.verifyPresent_ShipToHPDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnToHPApprPg [RetStatusDropDown]";
			if (INV_SrchRtnToHPApprPg.verifyPresent_RetStatusDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnToHPApprPg [RetTypeDropDown]";
			if (INV_SrchRtnToHPApprPg.verifyPresent_RetTypeDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnToHPApprPg [RetIDTextBox]";
			if (INV_SrchRtnToHPApprPg.verifyPresent_RetIDTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnToHPApprPg [OverrideHPSecurityCheckBox]";
			if (INV_SrchRtnToHPApprPg.verifyPresent_OverrideHPSecurityCheckBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnToHPApprPg [SearchButton]";
			if (INV_SrchRtnToHPApprPg.verifyPresent_SearchButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnToHPApprPg [ApproveButton]";
			if (INV_SrchRtnToHPApprPg.verifyPresent_ApproveButton() != null) {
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

	public static void ValidateINV_RtnProdToHPApprPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_RtnProdToHPApprPg INV_RtnProdToHPApprPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_RtnProdToHPApprPg.class);

			action = "INV_RtnProdToHPApprPg [PageTitleLabel]";
			if (INV_RtnProdToHPApprPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [ShipFromHPLabel]";
			if (INV_RtnProdToHPApprPg.verifyPresent_ShipFromHPLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [ShipToHPLabel]";
			if (INV_RtnProdToHPApprPg.verifyPresent_ShipToHPLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [ReturnTypeDropDown]";
			if (INV_RtnProdToHPApprPg.verifyPresent_ReturnTypeDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [RequisitionReturnDateLabel]";
			if (INV_RtnProdToHPApprPg.verifyPresent_RequisitionReturnDateLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [RetStatusLabel]";
			if (INV_RtnProdToHPApprPg.verifyPresent_RetStatusLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [RetIDLabel]";
			if (INV_RtnProdToHPApprPg.verifyPresent_RetIDLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [DenyLineItemButton]";
			if (INV_RtnProdToHPApprPg.verifyPresent_DenyLineItemButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [CancelLineItemButton]";
			if (INV_RtnProdToHPApprPg.verifyPresent_CancelLineItemButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [DenyReturnButton]";
			if (INV_RtnProdToHPApprPg.verifyPresent_DenyReturnButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [ApproveReturnButton]";
			if (INV_RtnProdToHPApprPg.verifyPresent_ApproveReturnButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [CancelReturnButton]";
			if (INV_RtnProdToHPApprPg.verifyPresent_CancelReturnButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [CancelButton]";
			if (INV_RtnProdToHPApprPg.verifyPresent_CancelButton() != null) {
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

	public static void ValidateINV_SrchRtnPrdToHPPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchRtnPrdToHPPg.class);

			action = "INV_SrchRtnPrdToHPPg [PageTitleLabel]";
			if (INV_SrchRtnPrdToHPPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnPrdToHPPg [ShipFromHPTextBox]";
			if (INV_SrchRtnPrdToHPPg.verifyPresent_ShipFromHPTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnPrdToHPPg [ShipFromHPSearchLink]";
			if (INV_SrchRtnPrdToHPPg.verifyPresent_ShipFromHPSearchLink() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnPrdToHPPg [ShipToHPDropDown]";
			if (INV_SrchRtnPrdToHPPg.verifyPresent_ShipToHPDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnPrdToHPPg [RetStatusDropDown]";
			if (INV_SrchRtnPrdToHPPg.verifyPresent_RetStatusDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnPrdToHPPg [RetTypeDropDown]";
			if (INV_SrchRtnPrdToHPPg.verifyPresent_RetTypeDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnPrdToHPPg [RetIDTextBox]";
			if (INV_SrchRtnPrdToHPPg.verifyPresent_RetIDTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnPrdToHPPg [OverrideHPSecurityCheckBox]";
			if (INV_SrchRtnPrdToHPPg.verifyPresent_OverrideHPSecurityCheckBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnPrdToHPPg [SearchButton]";
			if (INV_SrchRtnPrdToHPPg.verifyPresent_SearchButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnPrdToHPPg [CreateNewReturnButton]";
			if (INV_SrchRtnPrdToHPPg.verifyPresent_CreateNewReturnButton() != null) {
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

	public static void ValidateINV_RtnProdToHPPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_RtnProdToHPPg INV_RtnProdToHPPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_RtnProdToHPPg.class);

			action = "INV_RtnProdToHPPg [PageTitleLabel]";
			if (INV_RtnProdToHPPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [ShipFromHPLabel]";
			if (INV_RtnProdToHPPg.verifyPresent_ShipFromHPLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [ShipToHPLabel]";
			if (INV_RtnProdToHPPg.verifyPresent_ShipToHPLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [ReturnTypeDropDown]";
			if (INV_RtnProdToHPPg.verifyPresent_ReturnTypeDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [RetStatusLabel]";
			if (INV_RtnProdToHPPg.verifyPresent_RetStatusLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [RetIDLabel]";
			if (INV_RtnProdToHPPg.verifyPresent_RetIDLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [AddAdditionalLineItemButton]";
			if (INV_RtnProdToHPPg.verifyPresent_AddAdditionalLineItemButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [CancelLineItemButton]";
			if (INV_RtnProdToHPPg.verifyPresent_CancelLineItemButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [ResetInvoiceStatusButton]";
			if (INV_RtnProdToHPPg.verifyPresent_ResetInvoiceStatusButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [DuplicateLineItemButton]";
			if (INV_RtnProdToHPPg.verifyPresent_DuplicateLineItemButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [FilterLineItemButton]";
			if (INV_RtnProdToHPPg.verifyPresent_FilterLineItemButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [SubmitReturnButton]";
			if (INV_RtnProdToHPPg.verifyPresent_SubmitReturnButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [CancelButton]";
			if (INV_RtnProdToHPPg.verifyPresent_CancelButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [CancelReturnButton]";
			if (INV_RtnProdToHPPg.verifyPresent_CancelReturnButton() != null) {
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

	public static void NavigateProductReturnsToHP(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		try {
			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
			
			driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);

			if (INVPage.verifyPresent_InventoryReplenishmentButton() != null) {
				action = "Inventory [Inventory Replenishment]";
				INVPage.click_InventoryReplenishmentButton();
				test.pass(action + " - clicked");
			}

			if (INVPage.verifyPresent_ProductReturnsToHPButton() != null) {
				action = "Inventory [Product Returns To HP]";
				INVPage.click_ProductReturnsToHPButton();
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}

	public static void NavigateManageReturns(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		try {

			INVProductReturnsToHPAction.NavigateProductReturnsToHP(driver, test);

			if (test.getStatus() == Status.PASS) {
				//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
				  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
						
				action = "Inventory [Manage Returns]";
				INVPage.click_ReturnsToHPManageReturnButton();
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateApprove(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		try {

			INVProductReturnsToHPAction.NavigateProductReturnsToHP(driver, test);

			if (test.getStatus() == Status.PASS) {
				//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
				  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
				
				action = "Inventory [Approve Returns]";
				INVPage.click_ReturnsToHPApproveButton();
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigatePickPackShip(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		try {

			INVProductReturnsToHPAction.NavigateProductReturnsToHP(driver, test);

			if (test.getStatus() == Status.PASS) {
				//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
				  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
				
				action = "Inventory [Pick/Pack/Ship]";
				INVPage.click_ReturnsToHPPickPackShipButton();
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateReceiveProduct(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		try {

			INVProductReturnsToHPAction.NavigateProductReturnsToHP(driver, test);

			if (test.getStatus() == Status.PASS) {
				//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
				  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
				
				action = "Inventory [Receive Product]";
				INVPage.click_ReturnsToHPReceiveProductButton();
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateShipFromHPSearch(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchRtnPrdToHPPg.class);

			action = "Return Product To Holding Point Search [ShipFromHPSearch Link]";
			INV_SrchRtnPrdToHPPg.click_ShipFromHPSearchLink();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateApprovePgShipFromHPSearch(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchRtnToHPApprPg.class);

			action = "Approve Search Returns [ShipFromHPSearch Link]";
			INV_SrchRtnToHPApprPg.click_ShipFromHPSearchLink();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigatePickShipPgShipToHPSearch(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchRtnToHPPckShpPg.class);

			action = "Search Pick / Ship Returns [ShipFromHPSearch Link]";
			INVSrchRtnToHPPckShpPg.click_ShipToHPSearchLink();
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

			pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchRtnPrdToHPPg.class);

			action = "Return Product To Holding Point Search [Search Button]";
			INV_SrchRtnPrdToHPPg.click_SearchButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateApprovePgSearch(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchRtnToHPApprPg.class);

			action = "Approve Search Returns  [Search Button]";
			INV_SrchRtnToHPApprPg.click_SearchButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigatePickShipPgSearch(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchRtnToHPPckShpPg.class);

			action = "Search Pick / Ship Returns [Search Button]";
			INVSrchRtnToHPPckShpPg.click_SearchButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static boolean VerifyReturnFound(WebDriver driver, ExtentTest test) throws Exception {
		boolean isFound = false;
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchRtnPrdToHPPg.class);

			action = "Return Product To Holding Point Search [SearchResultRow1 Link]";
			if (INV_SrchRtnPrdToHPPg.verifyPresent_SearchResultRow1Link() != null) {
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

	public static boolean VerifyApprovePgReturnFound(WebDriver driver, ExtentTest test) throws Exception {
		boolean isFound = false;
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchRtnToHPApprPg.class);

			action = "Approve Search Returns [SearchResultRow1 Link]";
			if (INV_SrchRtnToHPApprPg.verifyPresent_SearchResultRow1RadioButton() != null) {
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
	
	public static boolean VerifyPickShipPgReturnFound(WebDriver driver, ExtentTest test) throws Exception {
		boolean isFound = false;
		String action = "";
		try {

			pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchRtnToHPPckShpPg.class);

			action = "Search Pick / Ship Returns [SearchResultRow1 Link]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_SearchResultRow1CheckBox() != null) {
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

	public static void SelectOverrideHPSecurity(WebDriver driver, ExtentTest test, boolean doCheck) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchRtnPrdToHPPg.class);

			action = "Return Product To Holding Point Search[OverrideHPSecurity CheckBox]";
			if (doCheck) {
				INV_SrchRtnPrdToHPPg.select_OverrideHPSecurityCheckBox();
			} else {
				INV_SrchRtnPrdToHPPg.deSelect_OverrideHPSecurityCheckBox();
			}
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectApprovePgOverrideHPSecurity(WebDriver driver, ExtentTest test, boolean doCheck)
			throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchRtnToHPApprPg.class);

			action = "Approve Search Returns [OverrideHPSecurity CheckBox]";
			if (doCheck) {
				INV_SrchRtnToHPApprPg.select_OverrideHPSecurityCheckBox();
			} else {
				INV_SrchRtnToHPApprPg.deSelect_OverrideHPSecurityCheckBox();
			}
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SelectPickShipPgOverrideHPSecurity(WebDriver driver, ExtentTest test, boolean doCheck)
			throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchRtnToHPPckShpPg.class);

			action = "Search Pick / Ship Returns [OverrideHPSecurity CheckBox]";
			if (doCheck) {
				INVSrchRtnToHPPckShpPg.select_OverrideHPSecurityCheckBox();
			} else {
				INVSrchRtnToHPPckShpPg.deSelect_OverrideHPSecurityCheckBox();
			}
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectStatus(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchRtnPrdToHPPg.class);

			action = "Return Product To Holding Point Search [Status List]";
			INV_SrchRtnPrdToHPPg.select_RetStatusDropDown(inputdata);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectApprovePgStatus(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchRtnToHPApprPg.class);

			action = "Approve Search Returns [Status List]";
			INV_SrchRtnToHPApprPg.select_RetStatusDropDown(inputdata);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SelectPickShipPgStatus(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchRtnToHPPckShpPg.class);

			action = "Search Pick / Ship Returns [Status List]";
			INVSrchRtnToHPPckShpPg.select_RetStatusDropDown(inputdata);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectShipToHP(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchRtnPrdToHPPg.class);

			action = "Return Product To Holding Point Search [Ship To HP]";
			INV_SrchRtnPrdToHPPg.select_ShipToHPDropDown(inputdata);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectApprovePgShipToHP(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchRtnToHPApprPg.class);

			action = "Approve Search Returns [Ship To HP]";
			INV_SrchRtnToHPApprPg.select_ShipToHPDropDown(inputdata);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateCreateNewReturn(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchRtnPrdToHPPg.class);

			action = "Return Product To Holding Point Search [Create New Return Button]";
			INV_SrchRtnPrdToHPPg.click_CreateNewReturnButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateApproveReturn(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchRtnToHPApprPg.class);

			action = "Approve Search Returns [Approve Return Button]";
			INV_SrchRtnToHPApprPg.click_ApproveButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigatePickList(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchRtnToHPPckShpPg.class);

			action = "Search Pick / Ship Returns [PickList Button]";
			INVSrchRtnToHPPckShpPg.click_PickListButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigatePackShip(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchRtnToHPPckShpPg.class);

			action = "Search Pick / Ship Returns [Pack/Ship Button]";
			INVSrchRtnToHPPckShpPg.click_PackShipButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateRequisitionIDLink(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchRtnPrdToHPPg.class);

			action = "Return Product To Holding Point Search [SearchResultRow1 Link]";
			INV_SrchRtnPrdToHPPg.click_SearchResultRow1Link();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateRtnProdToHPPgCancell(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_RtnProdToHPPg INV_RtnProdToHPPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_RtnProdToHPPg.class);

			action = "Return Product to Holding Point [Cancel Button]";
			INV_RtnProdToHPPg.click_CancelButton();
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void SelectApproveReturnSearchResultRadioButton(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SrchRtnToHPApprPg.class);

			action = "Approve Search Returns [SearchResultRow1 RadioButton]";
			INV_SrchRtnToHPApprPg.select_SearchResultRow1RadioButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SelectSrchRtnToHPPckShpPgResultCheckBox(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchRtnToHPPckShpPg.class);

			action = "Search Pick / Ship Returns [SearchResultRow1 CheckBox]";
			INVSrchRtnToHPPckShpPg.select_SearchResultRow1CheckBox();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateRtnProdToHPPgApprovePgCancell(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_RtnProdToHPApprPg INV_RtnProdToHPApprPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_RtnProdToHPApprPg.class);

			action = "Return Product to Holding Point/Approve Return [Cancel Button]";
			INV_RtnProdToHPApprPg.click_CancelButton();
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
	
	public static void NavigatePickShipReturnPgCancell(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_RtnToHPPickShpPg INV_RtnToHPPickShpPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_RtnToHPPickShpPg.class);

			action = "Return Product to Holding Point/Pick / Ship Return [Cancel Button]";
			INV_RtnToHPPickShpPg.click_CancelButton();
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
	
	public static void NavigatePackReturnPgCancell(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_RtnToHPPackPg INV_RtnToHPPackPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_RtnToHPPackPg.class);

			action = "Return Product to Holding Point/Pack Return [Cancel Button]";
			INV_RtnToHPPackPg.click_CancelButton();
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

}
