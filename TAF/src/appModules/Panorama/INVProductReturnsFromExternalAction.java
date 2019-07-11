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

public class INVProductReturnsFromExternalAction extends BaseAction {
	public static void ValidateINV_RtnFrmExtlPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_RtnFrmExtlPg INV_RtnFrmExtlPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_RtnFrmExtlPg.class);
			pageObjects.Panorama.INV_RtnFrmExtlPg INV_RtnFrmExtlPg=(pageObjects.Panorama.INV_RtnFrmExtlPg)BasePage.getWebPage(pageObjects.Panorama.INV_RtnFrmExtlPg.PAGE, driver);
			action = "INV_RtnFrmExtlPg [PageTitleLabel]";
			if (INV_RtnFrmExtlPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnFrmExtlPg [ShipFromHPLabel]";
			if (INV_RtnFrmExtlPg.verifyPresent_ShipFromHPLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnFrmExtlPg [ShipToHPLabel]";
			if (INV_RtnFrmExtlPg.verifyPresent_ShipToHPLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnFrmExtlPg [RetStatusLabel]";
			if (INV_RtnFrmExtlPg.verifyPresent_RetStatusLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnFrmExtlPg [RetTypeDropDown]";
			if (INV_RtnFrmExtlPg.verifyPresent_RetTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnFrmExtlPg [RetIDLabel]";
			if (INV_RtnFrmExtlPg.verifyPresent_RetIDLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnFrmExtlPg [CancelLineItemButton]";
			if (INV_RtnFrmExtlPg.verifyPresent_CancelLineItemButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnFrmExtlPg [ResetInvoiceStatusButton]";
			if (INV_RtnFrmExtlPg.verifyPresent_ResetInvoiceStatusButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnFrmExtlPg [DuplicateLineItemButton]";
			if (INV_RtnFrmExtlPg.verifyPresent_DuplicateLineItemButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnFrmExtlPg [AddCatalogueItemButton]";
			if (INV_RtnFrmExtlPg.verifyPresent_AddCatalogueItemButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnFrmExtlPg [SaveAsDraftButton]";
			if (INV_RtnFrmExtlPg.verifyPresent_SaveAsDraftButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnFrmExtlPg [SubmitReturnButton]";
			if (INV_RtnFrmExtlPg.verifyPresent_SubmitReturnButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnFrmExtlPg [CancelReturnButton]";
			if (INV_RtnFrmExtlPg.verifyPresent_CancelReturnButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RtnFrmExtlPg [CancelButton]";
			if (INV_RtnFrmExtlPg.verifyPresent_CancelButton(driver, properties) != null) {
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

	public static void ValidateINVSrchRtnFrmExtlMngPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INVSrchRtnFrmExtlMngPg INVSrchRtnFrmExtlMngPg = PageFactory.initElements(driver, pageObjects.Panorama.INVSrchRtnFrmExtlMngPg.class);
			pageObjects.Panorama.INVSrchRtnFrmExtlMngPg INVSrchRtnFrmExtlMngPg=(pageObjects.Panorama.INVSrchRtnFrmExtlMngPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchRtnFrmExtlMngPg.PAGE, driver);
			action = "INVSrchRtnFrmExtlMngPg [PageTitleLabel]";
			if (INVSrchRtnFrmExtlMngPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnFrmExtlMngPg [ShipFromHPTextBox]";
			if (INVSrchRtnFrmExtlMngPg.verifyPresent_ShipFromHPTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnFrmExtlMngPg [ShipFromHPSearchLink]";
			if (INVSrchRtnFrmExtlMngPg.verifyPresent_ShipFromHPSearchLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnFrmExtlMngPg [ShipToHPDropDown]";
			if (INVSrchRtnFrmExtlMngPg.verifyPresent_ShipToHPDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnFrmExtlMngPg [RetStatusDropDown]";
			if (INVSrchRtnFrmExtlMngPg.verifyPresent_RetStatusDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnFrmExtlMngPg [RetTypeDropDown]";
			if (INVSrchRtnFrmExtlMngPg.verifyPresent_RetTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnFrmExtlMngPg [RetIDTextBox]";
			if (INVSrchRtnFrmExtlMngPg.verifyPresent_RetIDTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnFrmExtlMngPg [OverrideHPSecurityCheckBox]";
			if (INVSrchRtnFrmExtlMngPg.verifyPresent_OverrideHPSecurityCheckBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnFrmExtlMngPg [SearchButton]";
			if (INVSrchRtnFrmExtlMngPg.verifyPresent_SearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchRtnFrmExtlMngPg [CreateNewReturnFromExternalCustomerButton]";
			if (INVSrchRtnFrmExtlMngPg.verifyPresent_CreateNewReturnFromExternalCustomerButton(driver, properties) != null) {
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

	public static void NavigateProductReturnsFromExternal(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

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

			if (INVPage.verifyPresent_ProductReturnsFromExternalButton(driver, properties) != null) {
				action = "Inventory [Product Returns To HP]";
				INVPage.click_ProductReturnsFromExternalButton(properties);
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

			INVProductReturnsFromExternalAction.NavigateProductReturnsFromExternal(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
				  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
				
				action = "Inventory [Manage Returns]";
				INVPage.click_ProductReturnsFromExternalManageReturnButton(properties);
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateReceiveProduct(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		try {

			INVProductReturnsFromExternalAction.NavigateProductReturnsFromExternal(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {
				//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
				  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
				
				action = "Inventory [Receive Product]";
				INVPage.click_ProductReturnsFromExternalReceiveProductButton(properties);
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateManageReturnSrchPgShipFromHPSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchRtnFrmExtlMngPg INVSrchRtnFrmExtlMngPg = PageFactory.initElements(driver, pageObjects.Panorama.INVSrchRtnFrmExtlMngPg.class);
			pageObjects.Panorama.INVSrchRtnFrmExtlMngPg INVSrchRtnFrmExtlMngPg=(pageObjects.Panorama.INVSrchRtnFrmExtlMngPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchRtnFrmExtlMngPg.PAGE, driver);
			action = "Return Product From External Customer Search [ShipFromHPSearch Link]";
			INVSrchRtnFrmExtlMngPg.click_ShipFromHPSearchLink(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateManageReturnSrchPgSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchRtnFrmExtlMngPg INVSrchRtnFrmExtlMngPg = PageFactory.initElements(driver, pageObjects.Panorama.INVSrchRtnFrmExtlMngPg.class);
			pageObjects.Panorama.INVSrchRtnFrmExtlMngPg INVSrchRtnFrmExtlMngPg=(pageObjects.Panorama.INVSrchRtnFrmExtlMngPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchRtnFrmExtlMngPg.PAGE, driver);
			action = "Return Product From External Customer Search [Search Button]";
			INVSrchRtnFrmExtlMngPg.click_SearchButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static boolean VerifyManageReturnSrchPgReturnFound(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		boolean isFound = false;
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchRtnFrmExtlMngPg INVSrchRtnFrmExtlMngPg = PageFactory.initElements(driver, pageObjects.Panorama.INVSrchRtnFrmExtlMngPg.class);
			pageObjects.Panorama.INVSrchRtnFrmExtlMngPg INVSrchRtnFrmExtlMngPg=(pageObjects.Panorama.INVSrchRtnFrmExtlMngPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchRtnFrmExtlMngPg.PAGE, driver);
			action = "Return Product From External Customer Search [SearchResultRow1 Link]";
			if (INVSrchRtnFrmExtlMngPg.verifyPresent_SearchResultRow1Link(driver, properties) != null) {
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

	public static void SelectManageReturnSrchPgOverrideHPSecurity(WebDriver driver, Properties properties, ExtentTest test, boolean doCheck)
			throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchRtnFrmExtlMngPg INVSrchRtnFrmExtlMngPg = PageFactory.initElements(driver, pageObjects.Panorama.INVSrchRtnFrmExtlMngPg.class);
			pageObjects.Panorama.INVSrchRtnFrmExtlMngPg INVSrchRtnFrmExtlMngPg=(pageObjects.Panorama.INVSrchRtnFrmExtlMngPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchRtnFrmExtlMngPg.PAGE, driver);
			action = "Return Product From External Customer Search [OverrideHPSecurity CheckBox]";
			if (doCheck) {
				INVSrchRtnFrmExtlMngPg.select_OverrideHPSecurityCheckBox(properties);
			} else {
				INVSrchRtnFrmExtlMngPg.deSelect_OverrideHPSecurityCheckBox(properties);
			}
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectManageReturnSrchPgStatus(WebDriver driver, Properties properties, ExtentTest test, String inputdata)
			throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchRtnFrmExtlMngPg INVSrchRtnFrmExtlMngPg = PageFactory.initElements(driver, pageObjects.Panorama.INVSrchRtnFrmExtlMngPg.class);
			pageObjects.Panorama.INVSrchRtnFrmExtlMngPg INVSrchRtnFrmExtlMngPg=(pageObjects.Panorama.INVSrchRtnFrmExtlMngPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchRtnFrmExtlMngPg.PAGE, driver);
			action = "Return Product From External Customer Search [Status List]";
			INVSrchRtnFrmExtlMngPg.select_RetStatusDropDown(inputdata, properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectManageReturnSrchPgShipToHP(WebDriver driver, Properties properties, ExtentTest test, String inputdata)
			throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchRtnFrmExtlMngPg INVSrchRtnFrmExtlMngPg = PageFactory.initElements(driver, pageObjects.Panorama.INVSrchRtnFrmExtlMngPg.class);
			pageObjects.Panorama.INVSrchRtnFrmExtlMngPg INVSrchRtnFrmExtlMngPg=(pageObjects.Panorama.INVSrchRtnFrmExtlMngPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchRtnFrmExtlMngPg.PAGE, driver);
			action = "Return Product From External Customer Search [Ship To HP]";
			INVSrchRtnFrmExtlMngPg.select_ShipToHPDropDown(inputdata, properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateShipFromHPSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchRtnFrmExtlMngPg INVSrchRtnFrmExtlMngPg = PageFactory.initElements(driver, pageObjects.Panorama.INVSrchRtnFrmExtlMngPg.class);
			pageObjects.Panorama.INVSrchRtnFrmExtlMngPg INVSrchRtnFrmExtlMngPg=(pageObjects.Panorama.INVSrchRtnFrmExtlMngPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchRtnFrmExtlMngPg.PAGE, driver);
			action = "Return Product From External Customer Search [Ship From HP Search]";
			INVSrchRtnFrmExtlMngPg.click_ShipFromHPSearchLink(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateManageReturnSrchPgCreateNewReturn(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchRtnFrmExtlMngPg INVSrchRtnFrmExtlMngPg = PageFactory.initElements(driver, pageObjects.Panorama.INVSrchRtnFrmExtlMngPg.class);
			pageObjects.Panorama.INVSrchRtnFrmExtlMngPg INVSrchRtnFrmExtlMngPg=(pageObjects.Panorama.INVSrchRtnFrmExtlMngPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchRtnFrmExtlMngPg.PAGE, driver);
			action = "Return Product From External Customer Search [Create New Return Button]";
			INVSrchRtnFrmExtlMngPg.click_CreateNewReturnFromExternalCustomerButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateManageReturnSrchPgReturnIDLink(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchRtnFrmExtlMngPg INVSrchRtnFrmExtlMngPg = PageFactory.initElements(driver, pageObjects.Panorama.INVSrchRtnFrmExtlMngPg.class);
			pageObjects.Panorama.INVSrchRtnFrmExtlMngPg INVSrchRtnFrmExtlMngPg=(pageObjects.Panorama.INVSrchRtnFrmExtlMngPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchRtnFrmExtlMngPg.PAGE, driver);
			action = "Return Product From External Customer Search [SearchResultRow1 Link]";
			INVSrchRtnFrmExtlMngPg.click_SearchResultRow1Link(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateINV_RtnFrmExtlPgCancell(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_RtnFrmExtlPg INV_RtnFrmExtlPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_RtnFrmExtlPg.class);
			pageObjects.Panorama.INV_RtnFrmExtlPg INV_RtnFrmExtlPg=(pageObjects.Panorama.INV_RtnFrmExtlPg)BasePage.getWebPage(pageObjects.Panorama.INV_RtnFrmExtlPg.PAGE, driver);
			action = "Return Product From External Customer [Cancel Button]";
			INV_RtnFrmExtlPg.click_CancelButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

}
