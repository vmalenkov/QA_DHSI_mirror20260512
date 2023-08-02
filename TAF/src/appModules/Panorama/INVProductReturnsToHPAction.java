package appModules.Panorama;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class INVProductReturnsToHPAction extends BaseAction {

	public static void ValidateINVSrchRtnToHPPckShpPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg = PageFactory.initElements(driver, pageObjects.Panorama.INVSrchRtnToHPPckShpPg.class);
			pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg=(pageObjects.Panorama.INVSrchRtnToHPPckShpPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchRtnToHPPckShpPg.PAGE, driver);
			action = "INVSrchRtnToHPPckShpPg [PageTitleLabel]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [ShipFromHPDropDown]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_ShipFromHPDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [ShipToHPSearchLink]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_ShipToHPSearchLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [ShipToHPWebElement]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_ShipToHPTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [RetStatusDropDown]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_RetStatusDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [RetTypeDropDown]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_RetTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [RetIDTextBox]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_RetIDTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [OverrideHPSecurityCheckBox]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_OverrideHPSecurityCheckBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [SearchButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_SearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [DeliveredButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_DeliveredButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [PickListButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_PickListButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [PrintPickListButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_PrintPickListButton(driver, properties)!= null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [PackShipButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_PackShipButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [FastTrackPackButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_FastTrackPackButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [CreateManifestButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_CreateManifestButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [ResetToPackedButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_ResetToPackedButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [ShipButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_ShipButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [ShipToTransitPointButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_ShipToTransitPointButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [PackingReportsDropDown]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_PackingReportsDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [PackingReportsButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_PackingReportsButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [ShippingLabelsDropDown]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_ShippingLabelsDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [ShippingLabelsTextBox]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_ShippingLabelsTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [ShippingLabelsButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_ShippingLabelsButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [ManifestReportsDropDown]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_ManifestReportsDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnToHPPckShpPg [ManifestReportsButton]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_ManifestReportsButton(driver, properties) != null) {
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

	public static void ValidateINV_RtnToHPPickShpPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_RtnToHPPickShpPg INV_RtnToHPPickShpPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_RtnToHPPickShpPg.class);
			pageObjects.Panorama.INV_RtnToHPPickShpPg INV_RtnToHPPickShpPg=(pageObjects.Panorama.INV_RtnToHPPickShpPg)BasePage.getWebPage(pageObjects.Panorama.INV_RtnToHPPickShpPg.PAGE, driver);
			action = "INV_RtnToHPPickShpPg [PageTitleLabel]";
			if (INV_RtnToHPPickShpPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [ShipFromHPLabel]";
			if (INV_RtnToHPPickShpPg.verifyPresent_ShipFromHPLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [ShipToHPLabel]";
			if (INV_RtnToHPPickShpPg.verifyPresent_ShipToHPLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [ReturnTypeLabel]";
			if (INV_RtnToHPPickShpPg.verifyPresent_ReturnTypeLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [RetStatusLabel]";
			if (INV_RtnToHPPickShpPg.verifyPresent_RetStatusLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [RetIDLabel]";
			if (INV_RtnToHPPickShpPg.verifyPresent_RetIDLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [DeliveryMethodDropDown]";
			if (INV_RtnToHPPickShpPg.verifyPresent_DeliveryMethodDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [CarrierTrackingNumberTextBox]";
			if (INV_RtnToHPPickShpPg.verifyPresent_CarrierTrackingNumberTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [ShippingPaymentTypeCheckBox]";
			if (INV_RtnToHPPickShpPg.verifyPresent_ShippingPaymentTypeCheckBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [ShippingCommentsTextBox]";
			if (INV_RtnToHPPickShpPg.verifyPresent_ShippingCommentsTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [CompletePickingButton]";
			if (INV_RtnToHPPickShpPg.verifyPresent_CompletePickingButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [CompletePickingToPackingButton]";
			if (INV_RtnToHPPickShpPg.verifyPresent_CompletePickingToPackingButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [PickQTY1TextBox]";
			if (INV_RtnToHPPickShpPg.verifyPresent_PickQTY1TextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPickShpPg [CancelButton]";
			if (INV_RtnToHPPickShpPg.verifyPresent_CancelButton(driver, properties) != null) {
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

	public static void ValidateINV_RtnToHPPackPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_RtnToHPPackPg INV_RtnToHPPackPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_RtnToHPPackPg.class);
			pageObjects.Panorama.INV_RtnToHPPackPg INV_RtnToHPPackPg=(pageObjects.Panorama.INV_RtnToHPPackPg)BasePage.getWebPage(pageObjects.Panorama.INV_RtnToHPPackPg.PAGE, driver);
			action = "INV_RtnToHPPackPg [PageTitleLabel]";
			if (INV_RtnToHPPackPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [ShipFromHPLabel]";
			if (INV_RtnToHPPackPg.verifyPresent_ShipFromHPLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [ShipToHPLabel]";
			if (INV_RtnToHPPackPg.verifyPresent_ShipToHPLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [ReturnTypeLabel]";
			if (INV_RtnToHPPackPg.verifyPresent_ReturnTypeLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [RetStatusLabel]";
			if (INV_RtnToHPPackPg.verifyPresent_RetStatusLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [RetIDLabel]";
			if (INV_RtnToHPPackPg.verifyPresent_RetIDLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [DeliveryMethodDropDown]";
			if (INV_RtnToHPPackPg.verifyPresent_DeliveryMethodDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [CarrierTrackingNumberTextBox]";
			if (INV_RtnToHPPackPg.verifyPresent_CarrierTrackingNumberTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [ShippingPaymentTypeCheckBox]";
			if (INV_RtnToHPPackPg.verifyPresent_ShippingPaymentTypeCheckBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [ShippingCommentsTextBox]";
			if (INV_RtnToHPPackPg.verifyPresent_ShippingCommentsTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [Container1CheckBox]";
			if (INV_RtnToHPPackPg.verifyPresent_Container1CheckBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [ContainerWaight1TextBox]";
			if (INV_RtnToHPPackPg.verifyPresent_ContainerWaight1TextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [ShippingLabelTextBox]";
			if (INV_RtnToHPPackPg.verifyPresent_ShippingLabelTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [ShippingLabelDropDown]";
			if (INV_RtnToHPPackPg.verifyPresent_ShippingLabelDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [ShippingLabelButton]";
			if (INV_RtnToHPPackPg.verifyPresent_ShippingLabelButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [PackingReportDropDown]";
			if (INV_RtnToHPPackPg.verifyPresent_PackingReportDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [PackingReportButton]";
			if (INV_RtnToHPPackPg.verifyPresent_PackingReportButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [NotDeliveredButton]";
			if (INV_RtnToHPPackPg.verifyPresent_NotDeliveredButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [ResetToPackedButton]";
			if (INV_RtnToHPPackPg.verifyPresent_ResetToPackedButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [DeliveredButton]";
			if (INV_RtnToHPPackPg.verifyPresent_DeliveredButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [CompletePackingButton]";
			if (INV_RtnToHPPackPg.verifyPresent_CompletePackingButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [CompleteShippingButton]";
			if (INV_RtnToHPPackPg.verifyPresent_CompleteShippingButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [SaveAsDraftButton]";
			if (INV_RtnToHPPackPg.verifyPresent_SaveAsDraftButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [CompletePackingToTransitShippingButton]";
			if (INV_RtnToHPPackPg.verifyPresent_CompletePackingToTransitShippingButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [GenerateShippingManifestButton]";
			if (INV_RtnToHPPackPg.verifyPresent_GenerateShippingManifestButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnToHPPackPg [CancelButton]";
			if (INV_RtnToHPPackPg.verifyPresent_CancelButton(driver, properties) != null) {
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

	public static void ValidateINV_SrchRtnToHPApprPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_SrchRtnToHPApprPg.class);
			pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg=(pageObjects.Panorama.INV_SrchRtnToHPApprPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchRtnToHPApprPg.PAGE, driver);
			action = "INV_SrchRtnToHPApprPg [PageTitleLabel]";
			if (INV_SrchRtnToHPApprPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnToHPApprPg [ShipFromHPTextBox]";
			if (INV_SrchRtnToHPApprPg.verifyPresent_ShipFromHPTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnToHPApprPg [ShipFromHPSearchLink]";
			if (INV_SrchRtnToHPApprPg.verifyPresent_ShipFromHPSearchLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnToHPApprPg [ShipToHPDropDown]";
			if (INV_SrchRtnToHPApprPg.verifyPresent_ShipToHPDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnToHPApprPg [RetStatusDropDown]";
			if (INV_SrchRtnToHPApprPg.verifyPresent_RetStatusDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnToHPApprPg [RetTypeDropDown]";
			if (INV_SrchRtnToHPApprPg.verifyPresent_RetTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnToHPApprPg [RetIDTextBox]";
			if (INV_SrchRtnToHPApprPg.verifyPresent_RetIDTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnToHPApprPg [OverrideHPSecurityCheckBox]";
			if (INV_SrchRtnToHPApprPg.verifyPresent_OverrideHPSecurityCheckBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnToHPApprPg [SearchButton]";
			if (INV_SrchRtnToHPApprPg.verifyPresent_SearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnToHPApprPg [ApproveButton]";
			if (INV_SrchRtnToHPApprPg.verifyPresent_ApproveButton(driver, properties) != null) {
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

	public static void ValidateINV_RtnProdToHPApprPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_RtnProdToHPApprPg INV_RtnProdToHPApprPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_RtnProdToHPApprPg.class);
			pageObjects.Panorama.INV_RtnProdToHPApprPg INV_RtnProdToHPApprPg=(pageObjects.Panorama.INV_RtnProdToHPApprPg)BasePage.getWebPage(pageObjects.Panorama.INV_RtnProdToHPApprPg.PAGE, driver);
			action = "INV_RtnProdToHPApprPg [PageTitleLabel]";
			if (INV_RtnProdToHPApprPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [ShipFromHPLabel]";
			if (INV_RtnProdToHPApprPg.verifyPresent_ShipFromHPLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [ShipToHPLabel]";
			if (INV_RtnProdToHPApprPg.verifyPresent_ShipToHPLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [ReturnTypeDropDown]";
			if (INV_RtnProdToHPApprPg.verifyPresent_ReturnTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [RequisitionReturnDateLabel]";
			if (INV_RtnProdToHPApprPg.verifyPresent_RequisitionReturnDateLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [RetStatusLabel]";
			if (INV_RtnProdToHPApprPg.verifyPresent_RetStatusLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [RetIDLabel]";
			if (INV_RtnProdToHPApprPg.verifyPresent_RetIDLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [DenyLineItemButton]";
			if (INV_RtnProdToHPApprPg.verifyPresent_DenyLineItemButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [CancelLineItemButton]";
			if (INV_RtnProdToHPApprPg.verifyPresent_CancelLineItemButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [DenyReturnButton]";
			if (INV_RtnProdToHPApprPg.verifyPresent_DenyReturnButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [ApproveReturnButton]";
			if (INV_RtnProdToHPApprPg.verifyPresent_ApproveReturnButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [CancelReturnButton]";
			if (INV_RtnProdToHPApprPg.verifyPresent_CancelReturnButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPApprPg [CancelButton]";
			if (INV_RtnProdToHPApprPg.verifyPresent_CancelButton(driver, properties) != null) {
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

	public static void ValidateINV_SrchRtnPrdToHPPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_SrchRtnPrdToHPPg.class);
			pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg=(pageObjects.Panorama.INV_SrchRtnPrdToHPPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchRtnPrdToHPPg.PAGE, driver);
			action = "INV_SrchRtnPrdToHPPg [PageTitleLabel]";
			if (INV_SrchRtnPrdToHPPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnPrdToHPPg [ShipFromHPTextBox]";
			if (INV_SrchRtnPrdToHPPg.verifyPresent_ShipFromHPTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnPrdToHPPg [ShipFromHPSearchLink]";
			if (INV_SrchRtnPrdToHPPg.verifyPresent_ShipFromHPSearchLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnPrdToHPPg [ShipToHPDropDown]";
			if (INV_SrchRtnPrdToHPPg.verifyPresent_ShipToHPDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnPrdToHPPg [RetStatusDropDown]";
			if (INV_SrchRtnPrdToHPPg.verifyPresent_RetStatusDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnPrdToHPPg [RetTypeDropDown]";
			if (INV_SrchRtnPrdToHPPg.verifyPresent_RetTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnPrdToHPPg [RetIDTextBox]";
			if (INV_SrchRtnPrdToHPPg.verifyPresent_RetIDTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnPrdToHPPg [OverrideHPSecurityCheckBox]";
			if (INV_SrchRtnPrdToHPPg.verifyPresent_OverrideHPSecurityCheckBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnPrdToHPPg [SearchButton]";
			if (INV_SrchRtnPrdToHPPg.verifyPresent_SearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SrchRtnPrdToHPPg [CreateNewReturnButton]";
			if (INV_SrchRtnPrdToHPPg.verifyPresent_CreateNewReturnButton(driver, properties) != null) {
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

	public static void ValidateINV_RtnProdToHPPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_RtnProdToHPPg INV_RtnProdToHPPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_RtnProdToHPPg.class);
			pageObjects.Panorama.INV_RtnProdToHPPg INV_RtnProdToHPPg=(pageObjects.Panorama.INV_RtnProdToHPPg)BasePage.getWebPage(pageObjects.Panorama.INV_RtnProdToHPPg.PAGE, driver);
			action = "INV_RtnProdToHPPg [PageTitleLabel]";
			WebDriverWait wait = new WebDriverWait(driver,java.time.Duration.ofSeconds(properties.waitLong/1000));
			wait.until(ExpectedConditions.visibilityOf(INV_RtnProdToHPPg.getElement_PageTitleLabel(driver, properties)));
			if (INV_RtnProdToHPPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [ShipFromHPLabel]";
			if (INV_RtnProdToHPPg.verifyPresent_ShipFromHPLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [ShipToHPLabel]";
			if (INV_RtnProdToHPPg.verifyPresent_ShipToHPLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [ReturnTypeDropDown]";
			if (INV_RtnProdToHPPg.verifyPresent_ReturnTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [RetStatusLabel]";
			if (INV_RtnProdToHPPg.verifyPresent_RetStatusLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [RetIDLabel]";
			if (INV_RtnProdToHPPg.verifyPresent_RetIDLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [AddAdditionalLineItemButton]";
			if (INV_RtnProdToHPPg.verifyPresent_AddAdditionalLineItemButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [CancelLineItemButton]";
			if (INV_RtnProdToHPPg.verifyPresent_CancelLineItemButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [ResetInvoiceStatusButton]";
			if (INV_RtnProdToHPPg.verifyPresent_ResetInvoiceStatusButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [DuplicateLineItemButton]";
			if (INV_RtnProdToHPPg.verifyPresent_DuplicateLineItemButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [FilterLineItemButton]";
			if (INV_RtnProdToHPPg.verifyPresent_FilterLineItemButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [SubmitReturnButton]";
			if (INV_RtnProdToHPPg.verifyPresent_SubmitReturnButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [CancelButton]";
			if (INV_RtnProdToHPPg.verifyPresent_CancelButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnProdToHPPg [CancelReturnButton]";
			if (INV_RtnProdToHPPg.verifyPresent_CancelReturnButton(driver, properties) != null) {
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

	public static void NavigateProductReturnsToHP(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		try {
			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
			
			driver.manage().timeouts().implicitlyWait(properties.waitShort, TimeUnit.MILLISECONDS);

			if (INVPage.verifyPresent_InventoryReplenishmentButton(driver, properties) != null) {
				action = "Inventory [Inventory Replenishment]";
				INVPage.click_InventoryReplenishmentButton(properties);
				test.pass(action + " - clicked");
			}

			if (INVPage.verifyPresent_ProductReturnsToHPButton(driver, properties) != null) {
				action = "Inventory [Product Returns To HP]";
				INVPage.click_ProductReturnsToHPButton(properties);
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}

	public static void NavigateManageReturns(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		try {

			INVProductReturnsToHPAction.NavigateProductReturnsToHP(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
				  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
						
				action = "Inventory [Manage Returns]";
				INVPage.click_ReturnsToHPManageReturnButton(properties);
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateApprove(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		try {

			INVProductReturnsToHPAction.NavigateProductReturnsToHP(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
				  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
				
				action = "Inventory [Approve Returns]";
				INVPage.click_ReturnsToHPApproveButton(properties);
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigatePickPackShip(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		try {

			INVProductReturnsToHPAction.NavigateProductReturnsToHP(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
				  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
				
				action = "Inventory [Pick/Pack/Ship]";
				INVPage.click_ReturnsToHPPickPackShipButton(properties);
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateReceiveProduct(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		try {

			INVProductReturnsToHPAction.NavigateProductReturnsToHP(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
				  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
				
				action = "Inventory [Receive Product]";
				INVPage.click_ReturnsToHPReceiveProductButton(properties);
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateShipFromHPSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_SrchRtnPrdToHPPg.class);
			pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg=(pageObjects.Panorama.INV_SrchRtnPrdToHPPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchRtnPrdToHPPg.PAGE, driver);
			action = "Return Product To Holding Point Search [ShipFromHPSearch Link]";
			INV_SrchRtnPrdToHPPg.click_ShipFromHPSearchLink(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateApprovePgShipFromHPSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_SrchRtnToHPApprPg.class);
			pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg=(pageObjects.Panorama.INV_SrchRtnToHPApprPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchRtnToHPApprPg.PAGE, driver);
			action = "Approve Search Returns [ShipFromHPSearch Link]";
			INV_SrchRtnToHPApprPg.click_ShipFromHPSearchLink(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigatePickShipPgShipToHPSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg = PageFactory.initElements(driver, pageObjects.Panorama.INVSrchRtnToHPPckShpPg.class);
			pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg=(pageObjects.Panorama.INVSrchRtnToHPPckShpPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchRtnToHPPckShpPg.PAGE, driver);
			action = "Search Pick / Ship Returns [ShipFromHPSearch Link]";
			INVSrchRtnToHPPckShpPg.click_ShipToHPSearchLink(properties);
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

		//	pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_SrchRtnPrdToHPPg.class);
			pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg=(pageObjects.Panorama.INV_SrchRtnPrdToHPPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchRtnPrdToHPPg.PAGE, driver);
			action = "Return Product To Holding Point Search [Search Button]";
			INV_SrchRtnPrdToHPPg.click_SearchButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateApprovePgSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_SrchRtnToHPApprPg.class);
			pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg=(pageObjects.Panorama.INV_SrchRtnToHPApprPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchRtnToHPApprPg.PAGE, driver);
			action = "Approve Search Returns  [Search Button]";
			INV_SrchRtnToHPApprPg.click_SearchButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigatePickShipPgSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg = PageFactory.initElements(driver, pageObjects.Panorama.INVSrchRtnToHPPckShpPg.class);
			pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg=(pageObjects.Panorama.INVSrchRtnToHPPckShpPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchRtnToHPPckShpPg.PAGE, driver);
			action = "Search Pick / Ship Returns [Search Button]";
			INVSrchRtnToHPPckShpPg.click_SearchButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static boolean VerifyReturnFound(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		boolean isFound = false;
		String action = "";
		try {

		//	pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_SrchRtnPrdToHPPg.class);
			pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg=(pageObjects.Panorama.INV_SrchRtnPrdToHPPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchRtnPrdToHPPg.PAGE, driver);
			action = "Return Product To Holding Point Search [SearchResultRow1 Link]";
			if (INV_SrchRtnPrdToHPPg.verifyPresent_SearchResultRow1Link(driver, properties) != null) {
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

	public static boolean VerifyApprovePgReturnFound(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		boolean isFound = false;
		String action = "";
		try {

		//	pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_SrchRtnToHPApprPg.class);
			pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg=(pageObjects.Panorama.INV_SrchRtnToHPApprPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchRtnToHPApprPg.PAGE, driver);
			action = "Approve Search Returns [SearchResultRow1 Link]";
			if (INV_SrchRtnToHPApprPg.verifyPresent_SearchResultRow1RadioButton(driver, properties) != null) {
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
	
	public static boolean VerifyPickShipPgReturnFound(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		boolean isFound = false;
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg = PageFactory.initElements(driver, pageObjects.Panorama.INVSrchRtnToHPPckShpPg.class);
			pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg=(pageObjects.Panorama.INVSrchRtnToHPPckShpPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchRtnToHPPckShpPg.PAGE, driver);
			action = "Search Pick / Ship Returns [SearchResultRow1 Link]";
			if (INVSrchRtnToHPPckShpPg.verifyPresent_SearchResultRow1CheckBox(driver, properties) != null) {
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

	public static void SelectOverrideHPSecurity(WebDriver driver, Properties properties, ExtentTest test, boolean doCheck) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_SrchRtnPrdToHPPg.class);
			pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg=(pageObjects.Panorama.INV_SrchRtnPrdToHPPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchRtnPrdToHPPg.PAGE, driver);
			action = "Return Product To Holding Point Search[OverrideHPSecurity CheckBox]";
			if (doCheck) {
				INV_SrchRtnPrdToHPPg.select_OverrideHPSecurityCheckBox(properties);
			} else {
				INV_SrchRtnPrdToHPPg.deSelect_OverrideHPSecurityCheckBox(properties);
			}
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectApprovePgOverrideHPSecurity(WebDriver driver, Properties properties, ExtentTest test, boolean doCheck)
			throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_SrchRtnToHPApprPg.class);
			pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg=(pageObjects.Panorama.INV_SrchRtnToHPApprPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchRtnToHPApprPg.PAGE, driver);
			action = "Approve Search Returns [OverrideHPSecurity CheckBox]";
			if (doCheck) {
				INV_SrchRtnToHPApprPg.select_OverrideHPSecurityCheckBox(properties);
			} else {
				INV_SrchRtnToHPApprPg.deSelect_OverrideHPSecurityCheckBox(properties);
			}
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SelectPickShipPgOverrideHPSecurity(WebDriver driver, Properties properties, ExtentTest test, boolean doCheck)
			throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg = PageFactory.initElements(driver, pageObjects.Panorama.INVSrchRtnToHPPckShpPg.class);
			pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg=(pageObjects.Panorama.INVSrchRtnToHPPckShpPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchRtnToHPPckShpPg.PAGE, driver);
			action = "Search Pick / Ship Returns [OverrideHPSecurity CheckBox]";
			if (doCheck) {
				INVSrchRtnToHPPckShpPg.select_OverrideHPSecurityCheckBox(properties);
			} else {
				INVSrchRtnToHPPckShpPg.deSelect_OverrideHPSecurityCheckBox(properties);
			}
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectStatus(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_SrchRtnPrdToHPPg.class);
			pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg=(pageObjects.Panorama.INV_SrchRtnPrdToHPPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchRtnPrdToHPPg.PAGE, driver);
			action = "Return Product To Holding Point Search [Status List]";
			INV_SrchRtnPrdToHPPg.select_RetStatusDropDown(inputdata, properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectApprovePgStatus(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_SrchRtnToHPApprPg.class);
			pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg=(pageObjects.Panorama.INV_SrchRtnToHPApprPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchRtnToHPApprPg.PAGE, driver);
			action = "Approve Search Returns [Status List]";
			INV_SrchRtnToHPApprPg.select_RetStatusDropDown(inputdata, properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SelectPickShipPgStatus(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg = PageFactory.initElements(driver, pageObjects.Panorama.INVSrchRtnToHPPckShpPg.class);
			pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg=(pageObjects.Panorama.INVSrchRtnToHPPckShpPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchRtnToHPPckShpPg.PAGE, driver);
			action = "Search Pick / Ship Returns [Status List]";
			INVSrchRtnToHPPckShpPg.select_RetStatusDropDown(inputdata, properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectShipToHP(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_SrchRtnPrdToHPPg.class);
			pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg=(pageObjects.Panorama.INV_SrchRtnPrdToHPPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchRtnPrdToHPPg.PAGE, driver);
			action = "Return Product To Holding Point Search [Ship To HP]";
			INV_SrchRtnPrdToHPPg.select_ShipToHPDropDown(inputdata, properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectApprovePgShipToHP(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_SrchRtnToHPApprPg.class);
			pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg=(pageObjects.Panorama.INV_SrchRtnToHPApprPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchRtnToHPApprPg.PAGE, driver);
			action = "Approve Search Returns [Ship To HP]";
			INV_SrchRtnToHPApprPg.select_ShipToHPDropDown(inputdata, properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateCreateNewReturn(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_SrchRtnPrdToHPPg.class);
			pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg=(pageObjects.Panorama.INV_SrchRtnPrdToHPPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchRtnPrdToHPPg.PAGE, driver);
			action = "Return Product To Holding Point Search [Create New Return Button]";
			INV_SrchRtnPrdToHPPg.click_CreateNewReturnButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateApproveReturn(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_SrchRtnToHPApprPg.class);
			pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg=(pageObjects.Panorama.INV_SrchRtnToHPApprPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchRtnToHPApprPg.PAGE, driver);
			action = "Approve Search Returns [Approve Return Button]";
			INV_SrchRtnToHPApprPg.click_ApproveButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigatePickList(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg = PageFactory.initElements(driver, pageObjects.Panorama.INVSrchRtnToHPPckShpPg.class);
			pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg=(pageObjects.Panorama.INVSrchRtnToHPPckShpPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchRtnToHPPckShpPg.PAGE, driver);
			action = "Search Pick / Ship Returns [PickList Button]";
			INVSrchRtnToHPPckShpPg.click_PickListButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigatePackShip(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg = PageFactory.initElements(driver, pageObjects.Panorama.INVSrchRtnToHPPckShpPg.class);
			pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg=(pageObjects.Panorama.INVSrchRtnToHPPckShpPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchRtnToHPPckShpPg.PAGE, driver);
			action = "Search Pick / Ship Returns [Pack/Ship Button]";
			INVSrchRtnToHPPckShpPg.click_PackShipButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateRequisitionIDLink(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_SrchRtnPrdToHPPg.class);
			pageObjects.Panorama.INV_SrchRtnPrdToHPPg INV_SrchRtnPrdToHPPg=(pageObjects.Panorama.INV_SrchRtnPrdToHPPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchRtnPrdToHPPg.PAGE, driver);
			action = "Return Product To Holding Point Search [SearchResultRow1 Link]";
			INV_SrchRtnPrdToHPPg.click_SearchResultRow1Link(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateRtnProdToHPPgCancell(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_RtnProdToHPPg INV_RtnProdToHPPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_RtnProdToHPPg.class);
			pageObjects.Panorama.INV_RtnProdToHPPg INV_RtnProdToHPPg=(pageObjects.Panorama.INV_RtnProdToHPPg)BasePage.getWebPage(pageObjects.Panorama.INV_RtnProdToHPPg.PAGE, driver);
			action = "Return Product to Holding Point [Cancel Button]";
			INV_RtnProdToHPPg.click_CancelButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void SelectApproveReturnSearchResultRadioButton(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_SrchRtnToHPApprPg.class);
			pageObjects.Panorama.INV_SrchRtnToHPApprPg INV_SrchRtnToHPApprPg=(pageObjects.Panorama.INV_SrchRtnToHPApprPg)BasePage.getWebPage(pageObjects.Panorama.INV_SrchRtnToHPApprPg.PAGE, driver);
			action = "Approve Search Returns [SearchResultRow1 RadioButton]";
			INV_SrchRtnToHPApprPg.select_SearchResultRow1RadioButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SelectSrchRtnToHPPckShpPgResultCheckBox(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg = PageFactory.initElements(driver, pageObjects.Panorama.INVSrchRtnToHPPckShpPg.class);
			pageObjects.Panorama.INVSrchRtnToHPPckShpPg INVSrchRtnToHPPckShpPg=(pageObjects.Panorama.INVSrchRtnToHPPckShpPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchRtnToHPPckShpPg.PAGE, driver);
			action = "Search Pick / Ship Returns [SearchResultRow1 CheckBox]";
			INVSrchRtnToHPPckShpPg.select_SearchResultRow1CheckBox(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateRtnProdToHPPgApprovePgCancell(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_RtnProdToHPApprPg INV_RtnProdToHPApprPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_RtnProdToHPApprPg.class);
			pageObjects.Panorama.INV_RtnProdToHPApprPg INV_RtnProdToHPApprPg=(pageObjects.Panorama.INV_RtnProdToHPApprPg)BasePage.getWebPage(pageObjects.Panorama.INV_RtnProdToHPApprPg.PAGE, driver);
			action = "Return Product to Holding Point/Approve Return [Cancel Button]";
			INV_RtnProdToHPApprPg.click_CancelButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
	
	public static void NavigatePickShipReturnPgCancell(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_RtnToHPPickShpPg INV_RtnToHPPickShpPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_RtnToHPPickShpPg.class);
			pageObjects.Panorama.INV_RtnToHPPickShpPg INV_RtnToHPPickShpPg=(pageObjects.Panorama.INV_RtnToHPPickShpPg)BasePage.getWebPage(pageObjects.Panorama.INV_RtnToHPPickShpPg.PAGE, driver);
			action = "Return Product to Holding Point/Pick / Ship Return [Cancel Button]";
			INV_RtnToHPPickShpPg.click_CancelButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
	
	public static void NavigatePackReturnPgCancell(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_RtnToHPPackPg INV_RtnToHPPackPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_RtnToHPPackPg.class);
			pageObjects.Panorama.INV_RtnToHPPackPg INV_RtnToHPPackPg=(pageObjects.Panorama.INV_RtnToHPPackPg)BasePage.getWebPage(pageObjects.Panorama.INV_RtnToHPPackPg.PAGE, driver);
			action = "Return Product to Holding Point/Pack Return [Cancel Button]";
			INV_RtnToHPPackPg.click_CancelButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

}
