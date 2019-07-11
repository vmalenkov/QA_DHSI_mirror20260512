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

public class INVSPRAction extends BaseAction {

	public static void NavigateSupplierPurchaseRequisitions(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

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

			action = "Inventory [Supplier Purchase Requisitions]";
			INVPage.click_SupplierPurchaseRequisitionsButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}

	public static void ValidateINV_SPRSearchPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_SPRSearchPg INV_SPRSearchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_SPRSearchPg.class);
			pageObjects.Panorama.INV_SPRSearchPg INV_SPRSearchPg=(pageObjects.Panorama.INV_SPRSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_SPRSearchPg.PAGE, driver);
			action = "INV_SPRSearchPg [PageTitleLabel]";
			if (INV_SPRSearchPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SPRSearchPg [SPRStatusDropDown]";
			if (INV_SPRSearchPg.verifyPresent_SPRStatusDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SPRSearchPg [SPRNumberTextBox]";
			if (INV_SPRSearchPg.verifyPresent_SPRNumberTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SPRSearchPg [ProdAltIDTextBox]";
			if (INV_SPRSearchPg.verifyPresent_ProdAltIDTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SPRSearchPg [SearchButton]";
			if (INV_SPRSearchPg.verifyPresent_SearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SPRSearchPg [UpdateButton]";
			if (INV_SPRSearchPg.verifyPresent_UpdateButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SPRSearchPg [CreateNewSPRButton]";
			if (INV_SPRSearchPg.verifyPresent_CreateNewSPRButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_SPRSearchPg INV_SPRSearchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_SPRSearchPg.class);
			pageObjects.Panorama.INV_SPRSearchPg INV_SPRSearchPg=(pageObjects.Panorama.INV_SPRSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_SPRSearchPg.PAGE, driver);
			action = "Search or Add Supplier Purchase Requisition [Search Button]";
			INV_SPRSearchPg.click_SearchButton(properties);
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
		//	pageObjects.Panorama.INV_SPRSearchPg INV_SPRSearchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_SPRSearchPg.class);
			pageObjects.Panorama.INV_SPRSearchPg INV_SPRSearchPg=(pageObjects.Panorama.INV_SPRSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_SPRSearchPg.PAGE, driver);
			action = "Search or Add Supplier Purchase Requisition [Results First Row CheckBox]";
			INV_SPRSearchPg.select_SearchResultRow1CheckBox(properties);
			test.pass(action + " - selected");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateUpdateSPR(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_SPRSearchPg INV_SPRSearchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_SPRSearchPg.class);
			pageObjects.Panorama.INV_SPRSearchPg INV_SPRSearchPg=(pageObjects.Panorama.INV_SPRSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_SPRSearchPg.PAGE, driver);
			action = "Search or Add Supplier Purchase Requisition [Update  Button]";
			INV_SPRSearchPg.click_UpdateButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateCreateNewSPR(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_SPRSearchPg INV_SPRSearchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_SPRSearchPg.class);
			pageObjects.Panorama.INV_SPRSearchPg INV_SPRSearchPg=(pageObjects.Panorama.INV_SPRSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_SPRSearchPg.PAGE, driver);
			action = "Search or Add Supplier Purchase Requisition [Create New SPR Button]";
			INV_SPRSearchPg.click_CreateNewSPRButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void ValidateINV_SPRDetailsPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_SPRDetailsPg INV_SPRDetailsPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_SPRDetailsPg.class);
			pageObjects.Panorama.INV_SPRDetailsPg INV_SPRDetailsPg=(pageObjects.Panorama.INV_SPRDetailsPg)BasePage.getWebPage(pageObjects.Panorama.INV_SPRDetailsPg.PAGE, driver);
			action = "INV_SPRDetailsPg [PageTitleLabel]";
			if (INV_SPRDetailsPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SPRDetailsPg [SPRTypeDropDown]";
			if (INV_SPRDetailsPg.verifyPresent_SPRTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SPRDetailsPg [SPRDateYTextBox]";
			if (INV_SPRDetailsPg.verifyPresent_SPRDateYTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SPRDetailsPg [SPRDateMTextBox]";
			if (INV_SPRDetailsPg.verifyPresent_SPRDateMTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SPRDetailsPg [SPRDateDTextBox]";
			if (INV_SPRDetailsPg.verifyPresent_SPRDateDTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SPRDetailsPg [ReqByDateYTextBox]";
			if (INV_SPRDetailsPg.verifyPresent_ReqByDateYTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SPRDetailsPg [ReqByDateMTextBox]";
			if (INV_SPRDetailsPg.verifyPresent_ReqByDateMTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SPRDetailsPg [ReqByDateDTextBox]";
			if (INV_SPRDetailsPg.verifyPresent_ReqByDateDTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SPRDetailsPg [HPNameDropDown]";
			if (INV_SPRDetailsPg.verifyPresent_HPNameDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SPRDetailsPg [DeleteCIButton]";
			if (INV_SPRDetailsPg.verifyPresent_DeleteCIButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SPRDetailsPg [AddCIButton]";
			if (INV_SPRDetailsPg.verifyPresent_AddCIButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SPRDetailsPg [ItemsTableWebElement]";
			if (INV_SPRDetailsPg.verifyPresent_ItemsTableWebElement(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SPRDetailsPg [CancelSPRButton]";
			if (INV_SPRDetailsPg.verifyPresent_CancelSPRButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SPRDetailsPg [ReadyToSubmitSPRButton]";
			if (INV_SPRDetailsPg.verifyPresent_ReadyToSubmitSPRButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SPRDetailsPg [SuspendSPRButton]";
			if (INV_SPRDetailsPg.verifyPresent_SuspendSPRButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SPRDetailsPg [SaveSPRButton]";
			if (INV_SPRDetailsPg.verifyPresent_SaveSPRButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SPRDetailsPg [CancelButton]";
			if (INV_SPRDetailsPg.verifyPresent_CancelButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateSPRCancell(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_SPRDetailsPg INV_SPRDetailsPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_SPRDetailsPg.class);
			pageObjects.Panorama.INV_SPRDetailsPg INV_SPRDetailsPg=(pageObjects.Panorama.INV_SPRDetailsPg)BasePage.getWebPage(pageObjects.Panorama.INV_SPRDetailsPg.PAGE, driver);
			action = "Supplier Purchase Requisition [Cancel Button]";
			INV_SPRDetailsPg.click_CancelButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
}
