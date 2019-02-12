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

public class INVProgramAction extends BaseAction {

	public static void NavigateProgram(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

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

			action = "Inventory [Program]";
			INVPage.click_ProgramButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}

	public static void ValidateINV_ProgramSearchPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ProgramSearchPg INV_ProgramSearchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_ProgramSearchPg.class);
			pageObjects.Panorama.INV_ProgramSearchPg INV_ProgramSearchPg=(pageObjects.Panorama.INV_ProgramSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_ProgramSearchPg.PAGE, driver);
			action = "INV_ProgramSearchPg [PageTitleLabel]";
			if (INV_ProgramSearchPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProgramSearchPg [SearchButton]";
			if (INV_ProgramSearchPg.verifyPresent_SearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProgramSearchPg [UpdateProgramButton]";
			if (INV_ProgramSearchPg.verifyPresent_UpdateProgramButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProgramSearchPg [CreateProgramButton]";
			if (INV_ProgramSearchPg.verifyPresent_CreateProgramButton(driver, properties) != null) {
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

		//	pageObjects.Panorama.INV_ProgramSearchPg INV_ProgramSearchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_ProgramSearchPg.class);
			pageObjects.Panorama.INV_ProgramSearchPg INV_ProgramSearchPg=(pageObjects.Panorama.INV_ProgramSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_ProgramSearchPg.PAGE, driver);
			action = "Program Search [Search Button]";
			INV_ProgramSearchPg.click_SearchButton(properties);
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
		//	pageObjects.Panorama.INV_ProgramSearchPg INV_ProgramSearchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_ProgramSearchPg.class);
			pageObjects.Panorama.INV_ProgramSearchPg INV_ProgramSearchPg=(pageObjects.Panorama.INV_ProgramSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_ProgramSearchPg.PAGE, driver);
			action = "Program Search [Results First Row CheckBox]";
			INV_ProgramSearchPg.select_SearchResultsRow1CheckBox(properties);
			test.pass(action + " - selected");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateUpdateProgram(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ProgramSearchPg INV_ProgramSearchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_ProgramSearchPg.class);
			pageObjects.Panorama.INV_ProgramSearchPg INV_ProgramSearchPg=(pageObjects.Panorama.INV_ProgramSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_ProgramSearchPg.PAGE, driver);
			action = "Program Search [Update Program Button]";
			INV_ProgramSearchPg.click_UpdateProgramButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateCreateProgram(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ProgramSearchPg INV_ProgramSearchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_ProgramSearchPg.class);
			pageObjects.Panorama.INV_ProgramSearchPg INV_ProgramSearchPg=(pageObjects.Panorama.INV_ProgramSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_ProgramSearchPg.PAGE, driver);
			action = "Program Search [Create Program Button]";
			INV_ProgramSearchPg.click_CreateProgramButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void ValidateINV_ProgramMaintainPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ProgramMaintainPg INV_ProgramMaintainPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_ProgramMaintainPg.class);
			pageObjects.Panorama.INV_ProgramMaintainPg INV_ProgramMaintainPg=(pageObjects.Panorama.INV_ProgramMaintainPg)BasePage.getWebPage(pageObjects.Panorama.INV_ProgramMaintainPg.PAGE, driver);
			action = "INV_ProgramMaintainPg [PageTitleLabel]";
			if (INV_ProgramMaintainPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProgramMaintainPg [ProgramNameTextBox]";
			if (INV_ProgramMaintainPg.verifyPresent_ProgramNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProgramMaintainPg [ProgramCodeTextBox]";
			if (INV_ProgramMaintainPg.verifyPresent_ProgramCodeTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProgramMaintainPg [UpdateAddressButton]";
			if (INV_ProgramMaintainPg.verifyPresent_UpdateAddressButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProgramMaintainPg [DeleteAddressButton]";
			if (INV_ProgramMaintainPg.verifyPresent_DeleteAddressButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProgramMaintainPg [AddAddressButton]";
			if (INV_ProgramMaintainPg.verifyPresent_AddAddressButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProgramMaintainPg [AddressTableWebElement]";
			if (INV_ProgramMaintainPg.verifyPresent_AddressTableWebElement(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProgramMaintainPg [SaveButton]";
			if (INV_ProgramMaintainPg.verifyPresent_SaveButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProgramMaintainPg [CancelButton]";
			if (INV_ProgramMaintainPg.verifyPresent_CancelButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateMaintainProgramCancell(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ProgramMaintainPg INV_ProgramMaintainPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_ProgramMaintainPg.class);
			pageObjects.Panorama.INV_ProgramMaintainPg INV_ProgramMaintainPg=(pageObjects.Panorama.INV_ProgramMaintainPg)BasePage.getWebPage(pageObjects.Panorama.INV_ProgramMaintainPg.PAGE, driver);
			action = "Maintain Program [Cancel Button]";
			INV_ProgramMaintainPg.click_CancelButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
}
