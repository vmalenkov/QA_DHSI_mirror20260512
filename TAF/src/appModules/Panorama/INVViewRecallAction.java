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

public class INVViewRecallAction extends BaseAction {

	public static void ValidateINVSrchPrcManfRecallPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INVSrchPrcManfRecallPg INVSrchPrcManfRecallPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchPrcManfRecallPg.class);

			action = "INVSrchPrcManfRecallPg [PageTitleLabel]";
			if (INVSrchPrcManfRecallPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchPrcManfRecallPg [CINameTextBox]";
			if (INVSrchPrcManfRecallPg.verifyPresent_CINameTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchPrcManfRecallPg [ProductAlternateIDTextBox]";
			if (INVSrchPrcManfRecallPg.verifyPresent_ProductAlternateIDTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchPrcManfRecallPg [ManufacturerCodeTextBox]";
			if (INVSrchPrcManfRecallPg.verifyPresent_ManufacturerCodeTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchPrcManfRecallPg [ProductTradeNameTextBox]";
			if (INVSrchPrcManfRecallPg.verifyPresent_ProductTradeNameTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchPrcManfRecallPg [LotNumberTextBox]";
			if (INVSrchPrcManfRecallPg.verifyPresent_LotNumberTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchPrcManfRecallPg [SearchButton]";
			if (INVSrchPrcManfRecallPg.verifyPresent_SearchButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchPrcManfRecallPg [ViewRecallButton]";
			if (INVSrchPrcManfRecallPg.verifyPresent_ViewRecallButton() != null) {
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

	public static void ValidateINV_PrcManfRecallPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_PrcManfRecallPg INV_PrcManfRecallPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_PrcManfRecallPg.class);

			action = "INV_PrcManfRecallPg [PageTitleLabel]";
			if (INV_PrcManfRecallPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PrcManfRecallPg [CICodeLabel]";
			if (INV_PrcManfRecallPg.verifyPresent_CICodeLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PrcManfRecallPg [ProductAlternateIDLabel]";
			if (INV_PrcManfRecallPg.verifyPresent_ProductAlternateIDLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PrcManfRecallPg [CINameLabel]";
			if (INV_PrcManfRecallPg.verifyPresent_CINameLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PrcManfRecallPg [ProductTradeNameLabel]";
			if (INV_PrcManfRecallPg.verifyPresent_ProductTradeNameLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PrcManfRecallPg [LotNumberLabel]";
			if (INV_PrcManfRecallPg.verifyPresent_LotNumberLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PrcManfRecallPg [ShowInventoryButton]";
			if (INV_PrcManfRecallPg.verifyPresent_ShowInventoryButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PrcManfRecallPg [ShowCurrentRequisitionsButton]";
			if (INV_PrcManfRecallPg.verifyPresent_ShowCurrentRequisitionsButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PrcManfRecallPg [ShowPreviousProductMovementsButton]";
			if (INV_PrcManfRecallPg.verifyPresent_ShowPreviousProductMovementsButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PrcManfRecallPg [CancellButton]";
			if (INV_PrcManfRecallPg.verifyPresent_CancellButton() != null) {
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

	public static void NavigateViewRecall(WebDriver driver, ExtentTest test) throws Exception {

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

			action = "Inventory [View Recall]";
			INVPage.click_ViewRecallButton();
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}

	public static void NavigateSearch(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INVSrchPrcManfRecallPg INVSrchPrcManfRecallPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchPrcManfRecallPg.class);

			action = "Search Process Manufacturer Recall [Search Button]";
			INVSrchPrcManfRecallPg.click_SearchButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static boolean VerifyRecallFound(WebDriver driver, ExtentTest test) throws Exception {
		boolean isFound = false;
		String action = "";
		try {

			pageObjects.Panorama.INVSrchPrcManfRecallPg INVSrchPrcManfRecallPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchPrcManfRecallPg.class);

			action = "Search Process Manufacturer Recall [SearchResultRow1 RadioButton]";
			if (INVSrchPrcManfRecallPg.verifyPresent_SearchResultRow1RadioButton() != null) {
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

	public static void SelectResultsFistRow(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INVSrchPrcManfRecallPg INVSrchPrcManfRecallPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchPrcManfRecallPg.class);

			action = "Search Process Manufacturer Recall [Results First Row RadioButton]";
			INVSrchPrcManfRecallPg.select_SearchResultRow1RadioButton();
			test.pass(action + " - selected");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateViewRecallDetails(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INVSrchPrcManfRecallPg INVSrchPrcManfRecallPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchPrcManfRecallPg.class);

			action = "Search Process Manufacturer Recall [View Recall  Button]";
			INVSrchPrcManfRecallPg.click_ViewRecallButton();
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
}
