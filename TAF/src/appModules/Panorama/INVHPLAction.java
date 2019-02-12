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

public class INVHPLAction extends BaseAction {

	public static void NavigateHoldingPointLocation(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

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

			action = "Inventory [Holding Point Location]";
			INVPage.click_HoldingPointLocationButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}

	public static void ValidateINV_HPLSearchPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_HPLSearchPg INV_HPLSearchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_HPLSearchPg.class);
			pageObjects.Panorama.INV_HPLSearchPg INV_HPLSearchPg=(pageObjects.Panorama.INV_HPLSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_HPLSearchPg.PAGE, driver);
			action = "INV_HPLSearchPg [PageTitleLabel]";
			if (INV_HPLSearchPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPLSearchPg [HPTextBox]";
			if (INV_HPLSearchPg.verifyPresent_HPTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPLSearchPg [HPSearchLink]";
			if (INV_HPLSearchPg.verifyPresent_HPSearchLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPLSearchPg [OverrideHPSecurityCheckBox]";
			if (INV_HPLSearchPg.verifyPresent_OverrideHPSecurityCheckBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPLSearchPg [SearchButton]";
			if (INV_HPLSearchPg.verifyPresent_SearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPLSearchPg [UpdateHPLButton]";
			if (INV_HPLSearchPg.verifyPresent_UpdateHPLButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPLSearchPg [CreateNewHPLButton]";
			if (INV_HPLSearchPg.verifyPresent_CreateNewHPLButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateHPSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_HPLSearchPg INV_HPLSearchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_HPLSearchPg.class);
			pageObjects.Panorama.INV_HPLSearchPg INV_HPLSearchPg=(pageObjects.Panorama.INV_HPLSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_HPLSearchPg.PAGE, driver);
			action = "Holding Point Location Search [HP Search]";
			INV_HPLSearchPg.click_HPSearchLink(properties);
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

		//	pageObjects.Panorama.INV_HPLSearchPg INV_HPLSearchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_HPLSearchPg.class);
			pageObjects.Panorama.INV_HPLSearchPg INV_HPLSearchPg=(pageObjects.Panorama.INV_HPLSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_HPLSearchPg.PAGE, driver);
			action = "Holding Point Location Search [HPTextBox]";
			String actualValue = INV_HPLSearchPg.getText_HPTextBox();

			if (actualValue.length() == 0) {
				test.fail(action + " - HPTextBox is not filled]");
			} else {
				if (expectedValue.length() > 0) {
					if (INV_HPLSearchPg.verifyText_HPTextBox(expectedValue)) {
						// Thread.sleep(Properties.waitShort);
						test.pass(action + " - verified");
					} else {
						test.fail(action + " - HPTextBox expected [" + expectedValue + "] doesn't match actual ["
								+ INV_HPLSearchPg.getText_HPTextBox() + "]");
					}
				}
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateHPLSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_HPLSearchPg INV_HPLSearchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_HPLSearchPg.class);
			pageObjects.Panorama.INV_HPLSearchPg INV_HPLSearchPg=(pageObjects.Panorama.INV_HPLSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_HPLSearchPg.PAGE, driver);
			action = "Holding Point Location Search [Search Button]";
			INV_HPLSearchPg.click_SearchButton(properties);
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
		//	pageObjects.Panorama.INV_HPLSearchPg INV_HPLSearchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_HPLSearchPg.class);
			pageObjects.Panorama.INV_HPLSearchPg INV_HPLSearchPg=(pageObjects.Panorama.INV_HPLSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_HPLSearchPg.PAGE, driver);
			action = "Holding Point Location Search [Results First Row CheckBox]";
			INV_HPLSearchPg.select_HPLRow1CheckBox(properties);
			test.pass(action + " - selected");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateUpdateHPL(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_HPLSearchPg INV_HPLSearchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_HPLSearchPg.class);
			pageObjects.Panorama.INV_HPLSearchPg INV_HPLSearchPg=(pageObjects.Panorama.INV_HPLSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_HPLSearchPg.PAGE, driver);
			action = "Holding Point Location Search [Update Button]";
			
			try {
				INV_HPLSearchPg.verifyEnabled_UpdateHPLButton(properties);				
			}catch(Exception e) {
				Thread.sleep(properties.waitLong);
			}
			
			INV_HPLSearchPg.click_UpdateHPLButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void ValidateINV_MaintainHPLInfoPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_MaintainHPLInfoPg INV_MaintainHPLInfoPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_MaintainHPLInfoPg.class);
			pageObjects.Panorama.INV_MaintainHPLInfoPg INV_MaintainHPLInfoPg=(pageObjects.Panorama.INV_MaintainHPLInfoPg)BasePage.getWebPage(pageObjects.Panorama.INV_MaintainHPLInfoPg.PAGE, driver);
			action = "INV_MaintainHPLInfoPg [PageTitleLabel]";
			if (INV_MaintainHPLInfoPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MaintainHPLInfoPg [HPTextBox]";
			if (INV_MaintainHPLInfoPg.verifyPresent_HPTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MaintainHPLInfoPg [HPSearchLink]";
			if (INV_MaintainHPLInfoPg.verifyPresent_HPSearchLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MaintainHPLInfoPg [HPLCodeTextBox]";
			if (INV_MaintainHPLInfoPg.verifyPresent_HPLCodeTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MaintainHPLInfoPg [HPLTypeCheckBox]";
			if (INV_MaintainHPLInfoPg.verifyPresent_HPLTypeCheckBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MaintainHPLInfoPg [CCCapableCheckBox]";
			if (INV_MaintainHPLInfoPg.verifyPresent_CCCapableCheckBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MaintainHPLInfoPg [SaveButton]";
			if (INV_MaintainHPLInfoPg.verifyPresent_SaveButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_MaintainHPLInfoPg [CancelButton]";
			if (INV_MaintainHPLInfoPg.verifyPresent_CancelButton(driver, properties) != null) {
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
