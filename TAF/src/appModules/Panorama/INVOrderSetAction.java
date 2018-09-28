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

public class INVOrderSetAction extends BaseAction {

	public static void NavigateOrderSet(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		try {
			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);

			driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);

			if (INVPage.verifyPresent_InventorySetupButton() != null) {
				action = "Inventory [Inventory Setup]";
				INVPage.click_InventorySetupButton();
				test.pass(action + " - clicked");
			}

			action = "Inventory [Order Set]";
			INVPage.click_OrderSetButton();
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}

	public static void ValidateINV_OrderSetSearchPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_OrderSetSearchPg INV_OrderSetSearchPg = (pageObjects.Panorama.INV_OrderSetSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_OrderSetSearchPg.PAGE, driver);
			//pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);
			
			action = "INV_OrderSetSearchPg [Validate Page]";
			INV_OrderSetSearchPg.ValidatePage(driver, test);
			test.pass(action + " - selected");

/*			action = "INV_OrderSetSearchPg [PageTitleLabel]";
			if (INV_OrderSetSearchPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetSearchPg [OSNameDropDown]";
			if (INV_OrderSetSearchPg.verifyPresent_OSNameDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetSearchPg [OSStatusDropDown]";
			if (INV_OrderSetSearchPg.verifyPresent_OSStatusDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetSearchPg [ReplenishmentSrsDropDown]";
			if (INV_OrderSetSearchPg.verifyPresent_ReplenishmentSrsDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetSearchPg [HPSearchLink]";
			if (INV_OrderSetSearchPg.verifyPresent_HPSearchLink() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetSearchPg [CISearchLink]";
			if (INV_OrderSetSearchPg.verifyPresent_CISearchLink() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetSearchPg [SearchButton]";
			if (INV_OrderSetSearchPg.verifyPresent_SearchButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetSearchPg [UpdateOSButton]";
			if (INV_OrderSetSearchPg.verifyPresent_UpdateOSButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetSearchPg [DeleteOSButton]";
			if (INV_OrderSetSearchPg.verifyPresent_DeleteOSButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetSearchPg [CreateOSButton]";
			if (INV_OrderSetSearchPg.verifyPresent_CreateOSButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
*/
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateSearch(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_OrderSetSearchPg INV_OrderSetSearchPg = (pageObjects.Panorama.INV_OrderSetSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_OrderSetSearchPg.PAGE, driver);
			//pageObjects.Panorama.INV_OrderSetSearchPg INV_OrderSetSearchPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_OrderSetSearchPg.class);

			action = "Order Set Search [Search Button]";
			INV_OrderSetSearchPg.click_SearchButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectResultsFistRow(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_OrderSetSearchPg INV_OrderSetSearchPg = (pageObjects.Panorama.INV_OrderSetSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_OrderSetSearchPg.PAGE, driver);
			//pageObjects.Panorama.INV_OrderSetSearchPg INV_OrderSetSearchPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_OrderSetSearchPg.class);

			action = "Order Set Search [Results First Row CheckBox]";
			INV_OrderSetSearchPg.waitForDisabledElement(driver, INV_OrderSetSearchPg.getElement_SearchResultRow1CheckBox());
			INV_OrderSetSearchPg.select_SearchResultRow1CheckBox();
			test.pass(action + " - selected");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateUpdateOrderSet(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_OrderSetSearchPg INV_OrderSetSearchPg = (pageObjects.Panorama.INV_OrderSetSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_OrderSetSearchPg.PAGE, driver);
			//pageObjects.Panorama.INV_OrderSetSearchPg INV_OrderSetSearchPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_OrderSetSearchPg.class);

			action = "Order Set Search [Update Program Button]";
			INV_OrderSetSearchPg.waitForDisabledElement(driver, INV_OrderSetSearchPg.getElement_UpdateOSButton());
			INV_OrderSetSearchPg.click_UpdateOSButton();
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateCreateOrderSet(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_OrderSetSearchPg INV_OrderSetSearchPg = (pageObjects.Panorama.INV_OrderSetSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_OrderSetSearchPg.PAGE, driver);
			//pageObjects.Panorama.INV_OrderSetSearchPg INV_OrderSetSearchPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_OrderSetSearchPg.class);

			action = "Order Set Search [Create Program Button]";
			INV_OrderSetSearchPg.click_CreateOSButton();
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void ValidateINV_OrderSetDetailsPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_OrderSetDetailsPg INV_OrderSetDetailsPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_OrderSetDetailsPg.class);

			action = "INV_OrderSetDetailsPg [PageTitleLabel]";
			if (INV_OrderSetDetailsPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetDetailsPg [OSNameTextBox]";
			if (INV_OrderSetDetailsPg.verifyPresent_OSNameTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetDetailsPg [EffectiveFromYTextBox]";
			if (INV_OrderSetDetailsPg.verifyPresent_EffectiveFromYTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetDetailsPg [EffectiveFromMTextBox]";
			if (INV_OrderSetDetailsPg.verifyPresent_EffectiveFromMTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetDetailsPg [EffectiveFromDTextBox]";
			if (INV_OrderSetDetailsPg.verifyPresent_EffectiveFromDTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetDetailsPg [SafetyStockLevelTextBox]";
			if (INV_OrderSetDetailsPg.verifyPresent_SafetyStockLevelTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetDetailsPg [SafetyStockMaximumMeasureDropDown]";
			if (INV_OrderSetDetailsPg.verifyPresent_SafetyStockMaximumMeasureDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetDetailsPg [UOMDropDown]";
			if (INV_OrderSetDetailsPg.verifyPresent_UOMDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetDetailsPg [InventoryGroupLink]";
			if (INV_OrderSetDetailsPg.verifyPresent_InventoryGroupLink() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetDetailsPg [MaxStockLevelTextBox]";
			if (INV_OrderSetDetailsPg.verifyPresent_MaxStockLevelTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetDetailsPg [RemoveCIButton]";
			if (INV_OrderSetDetailsPg.verifyPresent_RemoveCIButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetDetailsPg [AddCIButton]";
			if (INV_OrderSetDetailsPg.verifyPresent_AddCIButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetDetailsPg [CITableWebElement]";
			if (INV_OrderSetDetailsPg.verifyPresent_CITableWebElement() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetDetailsPg [RemoveHPButton]";
			if (INV_OrderSetDetailsPg.verifyPresent_RemoveHPButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetDetailsPg [AddHPButton]";
			if (INV_OrderSetDetailsPg.verifyPresent_AddHPButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetDetailsPg [HPTableWebElement]";
			if (INV_OrderSetDetailsPg.verifyPresent_HPTableWebElement() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetDetailsPg [SaveButton]";
			if (INV_OrderSetDetailsPg.verifyPresent_SaveButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_OrderSetDetailsPg [CancelButton]";
			if (INV_OrderSetDetailsPg.verifyPresent_CancelButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateOrderSetDetailsCancell(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_OrderSetDetailsPg INV_OrderSetDetailsPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_OrderSetDetailsPg.class);

			action = "Order Set Details [Cancel Button]";
			INV_OrderSetDetailsPg.click_CancelButton();
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
}
