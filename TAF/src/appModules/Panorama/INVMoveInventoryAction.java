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

public class INVMoveInventoryAction extends BaseAction {

	public static void NavigateMoveInventory(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		try {
			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);

			driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);

			if (INVPage.verifyPresent_InventoryMaintenanceButton() != null) {
				action = "Inventory [Inventory Maintenance]";
				INVPage.click_InventoryMaintenanceButton();
				test.pass(action + " - clicked");
			}

			action = "Inventory [Move Inventory]";
			INVPage.click_MoveInventoryButton();
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}

	public static void ValidateINV_MoveInventoryPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_MoveInventoryPg INV_MoveInventoryPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_MoveInventoryPg.class);

			action = "INV_MoveInventoryPg [PageTitleLabel]";
			if (INV_MoveInventoryPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MoveInventoryPg [HPLDisabledTextBox]";
			if (INV_MoveInventoryPg.verifyPresent_HPLDisabledTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MoveInventoryPg [HPCodeTextBox]";
			if (INV_MoveInventoryPg.verifyPresent_HPCodeTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MoveInventoryPg [HPSearchLink]";
			if (INV_MoveInventoryPg.verifyPresent_HPSearchLink() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MoveInventoryPg [OverrideHPSecurityCheckBox]";
			if (INV_MoveInventoryPg.verifyPresent_OverrideHPSecurityCheckBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MoveInventoryPg [SearchButton]";
			if (INV_MoveInventoryPg.verifyPresent_SearchButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MoveInventoryPg [NewMoveButton]";
			if (INV_MoveInventoryPg.verifyPresent_NewMoveButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_MoveInvExistMovePg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_MoveInvExistMovePg INV_MoveInvExistMovePg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_MoveInvExistMovePg.class);

			action = "INV_MoveInvExistMovePg [PageTitleLabel]";
			if (INV_MoveInvExistMovePg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MoveInvExistMovePg [HPLFromLabel]";
			if (INV_MoveInvExistMovePg.verifyPresent_HPLFromLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MoveInvExistMovePg [HPLToLink]";
			if (INV_MoveInvExistMovePg.verifyPresent_HPLToLink() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MoveInvExistMovePg [ReasonToMoveDropDown]";
			if (INV_MoveInvExistMovePg.verifyPresent_ReasonToMoveDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MoveInvExistMovePg [QTYToMoveLabel]";
			if (INV_MoveInvExistMovePg.verifyPresent_QTYToMoveLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MoveInvExistMovePg [PrintButton]";
			if (INV_MoveInvExistMovePg.verifyPresent_PrintButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MoveInvExistMovePg [CancelButton]";
			if (INV_MoveInvExistMovePg.verifyPresent_CancelButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateSearch(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_MoveInventoryPg INV_MoveInventoryPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_MoveInventoryPg.class);

			action = "Move Inventory Items within a Holding Point [Search Button]";
			INV_MoveInventoryPg.click_SearchButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateHPSearch(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_MoveInventoryPg INV_MoveInventoryPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_MoveInventoryPg.class);

			action = "Move Inventory Items within a Holding Point [HPSearch Link]";
			INV_MoveInventoryPg.click_HPSearchLink();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void VerifyHPTextBox(WebDriver driver, ExtentTest test, String expectedValue) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_MoveInventoryPg INV_MoveInventoryPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_MoveInventoryPg.class);

			action = "Inventory Adjustments and Reconciliation [HPTextBox]";
			String actualValue = INV_MoveInventoryPg.getText_HPCodeTextBox();

			if (actualValue.length() == 0) {
				test.fail(action + " - HPTextBox is not filled]");
			} else {
				if (expectedValue.length() > 0) {
					if (INV_MoveInventoryPg.verifyText_HPCodeTextBox(expectedValue)) {
						// Thread.sleep(Properties.waitShort);
						test.pass(action + " - verified");
					} else {
						test.fail(action + " - HPTextBox expected [" + expectedValue + "] doesn't match actual ["
								+ INV_MoveInventoryPg.getText_HPCodeTextBox() + "]");
					}
				}
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void FillHPLTextBox(WebDriver driver, ExtentTest test, String expectedValue) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_MoveInventoryPg INV_MoveInventoryPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_MoveInventoryPg.class);

			action = "Move Inventory Items within a Holding Point [HPL TextBox]";
			if (expectedValue.equalsIgnoreCase("NA")) {
				test.pass(action + " - fill skipped");
			}
			INV_MoveInventoryPg.fill_HPLTextBox(expectedValue, Properties.waitShort);
			
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - filled");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static boolean ValidatePresentResultsFistRow(WebDriver driver, ExtentTest test) throws Exception {
		boolean isResultsFirstRowPresent = false;
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_MoveInventoryPg INV_MoveInventoryPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_MoveInventoryPg.class);

			action = "Move Inventory Items within a Holding Point [Results First Row]";
			isResultsFirstRowPresent = (INV_MoveInventoryPg.verifyPresent_SearchResultRow1Link() != null);
			if (isResultsFirstRowPresent) {
				test.info(action + " - present");
			} else {
				test.info(action + " - not present");
			}
			test.pass(action + " - selected");
			return isResultsFirstRowPresent;
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateResultsFistRow(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_MoveInventoryPg INV_MoveInventoryPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_MoveInventoryPg.class);

			action = "Move Inventory Items within a Holding Point [Results First Row Link]";
			INV_MoveInventoryPg.click_SearchResultRow1Link();
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
}
