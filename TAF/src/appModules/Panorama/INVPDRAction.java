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

public class INVPDRAction extends BaseAction {

	public static void NavigateProductDeliveryRequest(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		try {
			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);

			driver.manage().timeouts().implicitlyWait(properties.waitShort, TimeUnit.MILLISECONDS);

			if (INVPage.verifyPresent_InventorySetupButton(driver, properties) != null) {
				action = "Inventory [Inventory Setup]";
				INVPage.click_InventorySetupButton(properties);
				test.pass(action + " - clicked");
			}

			if (INVPage.verifyPresent_ProductDeliveryRequestButton(driver, properties) != null) {
				action = "Inventory [Product Delivery Request]";
				INVPage.click_ProductDeliveryRequestButton(properties);
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}

	public static void NavigateManagePDRs(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		try {

			NavigateProductDeliveryRequest(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
				  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);

				action = "Inventory [Manage PDRs]";
				INVPage.click_ManagePDRsButton(properties);
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateReceiveProduct(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		try {

			NavigateProductDeliveryRequest(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
				  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);

				action = "Inventory [Manage PDRs]";
				INVPage.click_ReceivePDRProductButton(properties);
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_PDRSearchPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			//pageObjects.Panorama.INV_PDRSearchPg INV_PDRSearchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_PDRSearchPg.class);
			pageObjects.Panorama.INV_PDRSearchPg INV_PDRSearchPg=(pageObjects.Panorama.INV_PDRSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_PDRSearchPg.PAGE, driver);
			action = "INV_PDRSearchPg [PageTitleLabel]";
			if (INV_PDRSearchPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRSearchPg [ProdAltIDTextBox]";
			if (INV_PDRSearchPg.verifyPresent_ProdAltIDTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRSearchPg [OverrideHPSecurityCheckBox]";
			if (INV_PDRSearchPg.verifyPresent_OverrideHPSecurityCheckBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRSearchPg [PDRNumberTextBox]";
			if (INV_PDRSearchPg.verifyPresent_PDRNumberTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRSearchPg [HPTextBox]";
			if (INV_PDRSearchPg.verifyPresent_HPTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRSearchPg [AddHPSearchLink]";
			if (INV_PDRSearchPg.verifyPresent_AddHPSearchLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRSearchPg [SearchButton]";
			if (INV_PDRSearchPg.verifyPresent_SearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRSearchPg [CreateNewPDRButton]";
			if (INV_PDRSearchPg.verifyPresent_CreateNewPDRButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRSearchPg [PDRStatusDropDown]";
			if (INV_PDRSearchPg.verifyPresent_PDRStatusDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectStatus(WebDriver driver, Properties properties, ExtentTest test, String PDRStatus) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_PDRSearchReceivePg INV_PDRSearchReceivePg = PageFactory.initElements(driver, pageObjects.Panorama.INV_PDRSearchReceivePg.class);
			pageObjects.Panorama.INV_PDRSearchReceivePg INV_PDRSearchReceivePg=(pageObjects.Panorama.INV_PDRSearchReceivePg)BasePage.getWebPage(pageObjects.Panorama.INV_PDRSearchReceivePg.PAGE, driver);
			action = "Product Delivery Request (PDR) Search [PDR Status List]";
			INV_PDRSearchReceivePg.select_PDRStatusDropDown(PDRStatus, properties);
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

			//pageObjects.Panorama.INV_PDRSearchReceivePg INV_PDRSearchReceivePg = PageFactory.initElements(driver, pageObjects.Panorama.INV_PDRSearchReceivePg.class);
			pageObjects.Panorama.INV_PDRSearchReceivePg INV_PDRSearchReceivePg=(pageObjects.Panorama.INV_PDRSearchReceivePg)BasePage.getWebPage(pageObjects.Panorama.INV_PDRSearchReceivePg.PAGE, driver);
			action = "Product Delivery Request (PDR) Search [OverrideHPSecurity CheckBox]";
			if (doCheck) {
				INV_PDRSearchReceivePg.select_OverrideHPSecurityCheckBox(properties);
			} else {
				INV_PDRSearchReceivePg.deSelect_OverrideHPSecurityCheckBox(properties);
			}
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static boolean VerifyPDRFound(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		boolean isFound = false;
		String action = "";
		try {

			//pageObjects.Panorama.INV_PDRSearchReceivePg INV_PDRSearchReceivePg = PageFactory.initElements(driver,pageObjects.Panorama.INV_PDRSearchReceivePg.class);
			pageObjects.Panorama.INV_PDRSearchReceivePg INV_PDRSearchReceivePg=(pageObjects.Panorama.INV_PDRSearchReceivePg)BasePage.getWebPage(pageObjects.Panorama.INV_PDRSearchReceivePg.PAGE, driver);
			action = "Product Delivery Request (PDR) Search [SearchResultRow1 Link]";
			if (INV_PDRSearchReceivePg.verifyPresent_SearchResultRow1Link(driver, properties) != null) {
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

	public static void NavigateSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			//pageObjects.Panorama.INV_PDRSearchPg INV_PDRSearchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_PDRSearchPg.class);
			pageObjects.Panorama.INV_PDRSearchPg INV_PDRSearchPg=(pageObjects.Panorama.INV_PDRSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_PDRSearchPg.PAGE, driver);
			action = "Product Delivery Request (PDR) Search [Search Button]";
			INV_PDRSearchPg.click_SearchButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	// pageObjects.Panorama.INV_PDRSearchReceivePg INV_PDRSearchReceivePg =
	// PageFactory.initElements(driver,
	// pageObjects.Panorama.INV_PDRSearchReceivePg.class);
	public static void NavigateSearchForReceive(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			//pageObjects.Panorama.INV_PDRSearchReceivePg INV_PDRSearchReceivePg = PageFactory.initElements(driver,pageObjects.Panorama.INV_PDRSearchReceivePg.class);
			pageObjects.Panorama.INV_PDRSearchReceivePg INV_PDRSearchReceivePg=(pageObjects.Panorama.INV_PDRSearchReceivePg)BasePage.getWebPage(pageObjects.Panorama.INV_PDRSearchReceivePg.PAGE, driver);
			action = "Product Delivery Request (PDR) Search [Search Button]";
			INV_PDRSearchReceivePg.click_SearchButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectResultsFistRow(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			//pageObjects.Panorama.INV_PDRSearchPg INV_PDRSearchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_PDRSearchPg.class);
			pageObjects.Panorama.INV_PDRSearchPg INV_PDRSearchPg=(pageObjects.Panorama.INV_PDRSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_PDRSearchPg.PAGE, driver);
			action = "Product Delivery Request (PDR) Search [Results First Row Link]";
			INV_PDRSearchPg.click_SearchResultRow1Link(properties);
			test.pass(action + " - selected");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateCreateNewPDR(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			//pageObjects.Panorama.INV_PDRSearchPg INV_PDRSearchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_PDRSearchPg.class);
			pageObjects.Panorama.INV_PDRSearchPg INV_PDRSearchPg=(pageObjects.Panorama.INV_PDRSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_PDRSearchPg.PAGE, driver);
			action = "Product Delivery Request (PDR) Search [Create New PDR Button]";
			INV_PDRSearchPg.click_CreateNewPDRButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void ValidateINV_PDRCreateNewPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			//pageObjects.Panorama.INV_PDRCreateNewPg INV_PDRCreateNewPg = PageFactory.initElements(driver,pageObjects.Panorama.INV_PDRCreateNewPg.class);
			pageObjects.Panorama.INV_PDRCreateNewPg INV_PDRCreateNewPg=(pageObjects.Panorama.INV_PDRCreateNewPg)BasePage.getWebPage(pageObjects.Panorama.INV_PDRCreateNewPg.PAGE, driver);
			action = "INV_PDRCreateNewPg [PageTitleLabel]";
			if (INV_PDRCreateNewPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRCreateNewPg [RequestorDropDown]";
			if (INV_PDRCreateNewPg.verifyPresent_RequestorDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRCreateNewPg [RequestorContactNameTextBox]";
			if (INV_PDRCreateNewPg.verifyPresent_RequestorContactNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRCreateNewPg [RequestorPhoneAreaTextBox]";
			if (INV_PDRCreateNewPg.verifyPresent_RequestorPhoneAreaTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRCreateNewPg [RequestorPhone1TextBox]";
			if (INV_PDRCreateNewPg.verifyPresent_RequestorPhone1TextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRCreateNewPg [RequestorPhone2TextBox]";
			if (INV_PDRCreateNewPg.verifyPresent_RequestorPhone2TextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRCreateNewPg [DeliveryDateYTextBox]";
			if (INV_PDRCreateNewPg.verifyPresent_DeliveryDateYTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRCreateNewPg [DeliveryDateMTextBox]";
			if (INV_PDRCreateNewPg.verifyPresent_DeliveryDateMTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRCreateNewPg [DeliveryDateDTextBox]";
			if (INV_PDRCreateNewPg.verifyPresent_DeliveryDateDTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRCreateNewPg [ShipToAddressDropDown]";
			if (INV_PDRCreateNewPg.verifyPresent_ShipToAddressDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRCreateNewPg [BillToAddressDropDown]";
			if (INV_PDRCreateNewPg.verifyPresent_BillToAddressDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRCreateNewPg [ContractNbDropDown]";
			if (INV_PDRCreateNewPg.verifyPresent_ContractNbDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRCreateNewPg [CancelLineItemButton]";
			if (INV_PDRCreateNewPg.verifyPresent_CancelLineItemButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRCreateNewPg [CISearchButton]";
			if (INV_PDRCreateNewPg.verifyPresent_CISearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRCreateNewPg [ViewHistoryButton]";
			if (INV_PDRCreateNewPg.verifyPresent_ViewHistoryButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRCreateNewPg [SubmitButton]";
			if (INV_PDRCreateNewPg.verifyPresent_SubmitButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRCreateNewPg [SaveButton]";
			if (INV_PDRCreateNewPg.verifyPresent_SaveButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRCreateNewPg [CancelPDRButton]";
			if (INV_PDRCreateNewPg.verifyPresent_CancelPDRButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRCreateNewPg [CancelButton]";
			if (INV_PDRCreateNewPg.verifyPresent_CancelButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRCreateNewPg [PrintButton]";
			if (INV_PDRCreateNewPg.verifyPresent_PrintButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRCreateNewPg [ReasonCodeCancelDropDown]";
			if (INV_PDRCreateNewPg.verifyPresent_ReasonCodeCancelDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateNewEditPDRCancell(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			//pageObjects.Panorama.INV_PDRCreateNewPg INV_PDRCreateNewPg = PageFactory.initElements(driver,pageObjects.Panorama.INV_PDRCreateNewPg.class);
			pageObjects.Panorama.INV_PDRCreateNewPg INV_PDRCreateNewPg=(pageObjects.Panorama.INV_PDRCreateNewPg)BasePage.getWebPage(pageObjects.Panorama.INV_PDRCreateNewPg.PAGE, driver);
			action = "Create New / Edit PDR [Cancel Button]";
			INV_PDRCreateNewPg.click_CancelButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void ValidateINV_PDRReceiveProdPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			//pageObjects.Panorama.INV_PDRReceiveProdPg INV_PDRReceiveProdPg = PageFactory.initElements(driver,pageObjects.Panorama.INV_PDRReceiveProdPg.class);
			pageObjects.Panorama.INV_PDRReceiveProdPg INV_PDRReceiveProdPg=(pageObjects.Panorama.INV_PDRReceiveProdPg)BasePage.getWebPage(pageObjects.Panorama.INV_PDRReceiveProdPg.PAGE, driver);
			action = "INV_PDRReceiveProdPg [PageTitleLabel]";
			if (INV_PDRReceiveProdPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRReceiveProdPg [PDRNumberLabel]";
			if (INV_PDRReceiveProdPg.verifyPresent_PDRNumberLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRReceiveProdPg [PDRStatusLabel]";
			if (INV_PDRReceiveProdPg.verifyPresent_PDRStatusLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRReceiveProdPg [HPLabel]";
			if (INV_PDRReceiveProdPg.verifyPresent_HPLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRReceiveProdPg [ContactNameLabel]";
			if (INV_PDRReceiveProdPg.verifyPresent_ContactNameLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRReceiveProdPg [ContactPhoneLabel]";
			if (INV_PDRReceiveProdPg.verifyPresent_ContactPhoneLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRReceiveProdPg [ContractNbLabel]";
			if (INV_PDRReceiveProdPg.verifyPresent_ContractNbLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRReceiveProdPg [ReceivedPDRButton]";
			if (INV_PDRReceiveProdPg.verifyPresent_ReceivedPDRButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRReceiveProdPg [CancelReceivedItemButton]";
			if (INV_PDRReceiveProdPg.verifyPresent_CancelReceivedItemButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRReceiveProdPg [AddReceivedItemButton]";
			if (INV_PDRReceiveProdPg.verifyPresent_AddReceivedItemButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRReceiveProdPg [PrintLabelButton]";
			if (INV_PDRReceiveProdPg.verifyPresent_PrintLabelButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRReceiveProdPg [SaveButton]";
			if (INV_PDRReceiveProdPg.verifyPresent_SaveButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRReceiveProdPg [CancelButton]";
			if (INV_PDRReceiveProdPg.verifyPresent_CancelButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRReceiveProdPg [PrintButton]";
			if (INV_PDRReceiveProdPg.verifyPresent_PrintButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_PDRSearchReceivePg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			//pageObjects.Panorama.INV_PDRSearchReceivePg INV_PDRSearchReceivePg = PageFactory.initElements(driver,pageObjects.Panorama.INV_PDRSearchReceivePg.class);
			pageObjects.Panorama.INV_PDRSearchReceivePg INV_PDRSearchReceivePg=(pageObjects.Panorama.INV_PDRSearchReceivePg)BasePage.getWebPage(pageObjects.Panorama.INV_PDRSearchReceivePg.PAGE, driver);
			action = "INV_PDRSearchReceivePg [PageTitleLabel]";
			if (INV_PDRSearchReceivePg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRSearchReceivePg [ProdAltIDTextBox]";
			if (INV_PDRSearchReceivePg.verifyPresent_ProdAltIDTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRSearchReceivePg [OverrideHPSecurityCheckBox]";
			if (INV_PDRSearchReceivePg.verifyPresent_OverrideHPSecurityCheckBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRSearchReceivePg [PDRNumberTextBox]";
			if (INV_PDRSearchReceivePg.verifyPresent_PDRNumberTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRSearchReceivePg [HPTextBox]";
			if (INV_PDRSearchReceivePg.verifyPresent_HPTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRSearchReceivePg [AddHPSearchLink]";
			if (INV_PDRSearchReceivePg.verifyPresent_AddHPSearchLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRSearchReceivePg [SearchButton]";
			if (INV_PDRSearchReceivePg.verifyPresent_SearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRSearchReceivePg [CreateNewPDRButton]";
			if (INV_PDRSearchReceivePg.verifyPresent_CreateNewPDRButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PDRSearchReceivePg [PDRStatusDropDown]";
			if (INV_PDRSearchReceivePg.verifyPresent_PDRStatusDropDown(driver, properties) != null) {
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
