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

	public static void NavigateMoveInventory(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		try {
			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);

			driver.manage().timeouts().implicitlyWait(properties.waitShort, TimeUnit.MILLISECONDS);

			if (INVPage.verifyPresent_InventoryMaintenanceButton(driver, properties) != null) {
				action = "Inventory [Inventory Maintenance]";
				INVPage.click_InventoryMaintenanceButton(properties);
				test.pass(action + " - clicked");
			}

			action = "Inventory [Move Inventory]";
			INVPage.click_MoveInventoryButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}

	public static void ValidateINV_MoveInventoryPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_MoveInventoryPg INV_MoveInventoryPg = (pageObjects.Panorama.INV_MoveInventoryPg)BasePage.getWebPage(pageObjects.Panorama.INV_MoveInventoryPg.PAGE, driver);
			
			INV_MoveInventoryPg.ValidatePage(driver, test, properties);

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_MoveInvExistMovePg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			//pageObjects.Panorama.INV_MoveInvExistMovePg INV_MoveInvExistMovePg = PageFactory.initElements(driver,pageObjects.Panorama.INV_MoveInvExistMovePg.class);
			pageObjects.Panorama.INV_MoveInvExistMovePg INV_MoveInvExistMovePg=(pageObjects.Panorama.INV_MoveInvExistMovePg)BasePage.getWebPage(pageObjects.Panorama.INV_MoveInvExistMovePg.PAGE, driver);
			action = "INV_MoveInvExistMovePg [PageTitleLabel]";
			if (INV_MoveInvExistMovePg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MoveInvExistMovePg [HPLFromLabel]";
			if (INV_MoveInvExistMovePg.verifyPresent_HPLFromLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MoveInvExistMovePg [HPLToLink]";
			if (INV_MoveInvExistMovePg.verifyPresent_HPLToLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MoveInvExistMovePg [ReasonToMoveDropDown]";
			if (INV_MoveInvExistMovePg.verifyPresent_ReasonToMoveDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MoveInvExistMovePg [QTYToMoveLabel]";
			if (INV_MoveInvExistMovePg.verifyPresent_QTYToMoveLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MoveInvExistMovePg [PrintButton]";
			if (INV_MoveInvExistMovePg.verifyPresent_PrintButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MoveInvExistMovePg [CancelButton]";
			if (INV_MoveInvExistMovePg.verifyPresent_CancelButton(driver, properties) != null) {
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

			pageObjects.Panorama.INV_MoveInventoryPg INV_MoveInventoryPg = (pageObjects.Panorama.INV_MoveInventoryPg)BasePage.getWebPage(pageObjects.Panorama.INV_MoveInventoryPg.PAGE, driver);
			
			action = "Move Inventory Items within a Holding Point [Search Button]";
			INV_MoveInventoryPg.click_SearchButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateHPSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_MoveInventoryPg INV_MoveInventoryPg = (pageObjects.Panorama.INV_MoveInventoryPg)BasePage.getWebPage(pageObjects.Panorama.INV_MoveInventoryPg.PAGE, driver);
			
			action = "Move Inventory Items within a Holding Point [HPSearch Link]";
			INV_MoveInventoryPg.click_HPSearchLink(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateCatalogueSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_MoveInventoryPg INV_MoveInventoryPg = (pageObjects.Panorama.INV_MoveInventoryPg)BasePage.getWebPage(pageObjects.Panorama.INV_MoveInventoryPg.PAGE, driver);
			
			action = "Move Inventory Items within a Holding Point [Search Catalogue]";
			INV_MoveInventoryPg.click_SearchCIButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void VerifyHPTextBox(WebDriver driver, Properties properties, ExtentTest test, String expectedValue) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_MoveInventoryPg INV_MoveInventoryPg = (pageObjects.Panorama.INV_MoveInventoryPg)BasePage.getWebPage(pageObjects.Panorama.INV_MoveInventoryPg.PAGE, driver);
			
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
	
	public static void FillHPLTextBox(WebDriver driver, Properties properties, ExtentTest test, String expectedValue) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_MoveInventoryPg INV_MoveInventoryPg = (pageObjects.Panorama.INV_MoveInventoryPg)BasePage.getWebPage(pageObjects.Panorama.INV_MoveInventoryPg.PAGE, driver);
			
			action = "Move Inventory Items within a Holding Point [HPL TextBox]";
			if (expectedValue.equalsIgnoreCase("NA")) {
				test.pass(action + " - fill skipped");
			}
			INV_MoveInventoryPg.fill_HPLTextBox(expectedValue, properties.waitShort);
			
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - filled");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}	

	public static boolean ValidatePresentResultsFistRow(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		boolean isResultsFirstRowPresent = false;
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_MoveInventoryPg INV_MoveInventoryPg = (pageObjects.Panorama.INV_MoveInventoryPg)BasePage.getWebPage(pageObjects.Panorama.INV_MoveInventoryPg.PAGE, driver);
			
			action = "Move Inventory Items within a Holding Point [Results First Row]";
			isResultsFirstRowPresent = (INV_MoveInventoryPg.verifyPresent_SearchResultRow1Link(driver, properties) != null);
			if (isResultsFirstRowPresent) {
				test.info(action + " - present");
			} else {
				test.info(action + " - not present");
			}
			
			return isResultsFirstRowPresent;
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateResultsFistRow(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_MoveInventoryPg INV_MoveInventoryPg = (pageObjects.Panorama.INV_MoveInventoryPg)BasePage.getWebPage(pageObjects.Panorama.INV_MoveInventoryPg.PAGE, driver);
			
			action = "Move Inventory Items within a Holding Point [Results First Row Link]";
			INV_MoveInventoryPg.click_SearchResultRow1Link(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
}
