package appModules.Panorama;

import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class INVAdjustInventoryAction extends BaseAction {

	public static void NavigateAdjustInventory(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			NavigateInventory(driver, properties, test);

			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);

			action = "Inventory [Search/Add Physical Inventory Count Navigate]";
			INVPage.click_AdjustInventoryButton(properties);
			// Thread.sleep(Properties.waitShort);

			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_AdjsInvItmSearchPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_AdjsInvItmSearchPg.class);
			pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = (pageObjects.Panorama.INV_AdjsInvItmSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_AdjsInvItmSearchPg.PAGE, driver);
			action = "INV_AdjsInvItmSearchPg [PageTitleLabel]";
			if (INV_AdjsInvItmSearchPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjsInvItmSearchPg [ReconciliationTypeDropDown]";
			if (INV_AdjsInvItmSearchPg.verifyPresent_ReconciliationTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjsInvItmSearchPg [HPTextBox]";
			if (INV_AdjsInvItmSearchPg.verifyPresent_HPTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjsInvItmSearchPg [HPSearchLink]";
			if (INV_AdjsInvItmSearchPg.verifyPresent_HPSearchLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjsInvItmSearchPg [ProdAltIDTextBox]";
			if (INV_AdjsInvItmSearchPg.verifyPresent_ProdAltIDTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjsInvItmSearchPg [CICodeTextBox]";
			if (INV_AdjsInvItmSearchPg.verifyPresent_CICodeTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjsInvItmSearchPg [CICodeSearchLink]";
			if (INV_AdjsInvItmSearchPg.verifyPresent_CICodeSearchLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjsInvItmSearchPg [OverrideHPSecurityCheckBox]";
			if (INV_AdjsInvItmSearchPg.verifyPresent_OverrideHPSecurityCheckBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjsInvItmSearchPg [SearchButton]";
			if (INV_AdjsInvItmSearchPg.verifyPresent_SearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjsInvItmSearchPg [ClearButton]";
			if (INV_AdjsInvItmSearchPg.verifyPresent_ClearButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			/*
			 * action = "INV_AdjsInvItmSearchPg [NewAjustButton]"; if
			 * (INV_AdjsInvItmSearchPg.verifyPresent_NewAjustButton() != null) {
			 * test.pass(action + " - verified"); } else { test.fail(action +
			 * " - not present"); }
			 * 
			 * action = "INV_AdjsInvItmSearchPg [ErrorMsgsButton]"; if
			 * (INV_AdjsInvItmSearchPg.verifyPresent_ErrorMsgsButton() != null) {
			 * test.pass(action + " - verified"); } else { test.fail(action +
			 * " - not present"); }
			 * 
			 * action = "INV_AdjsInvItmSearchPg [SearchResultsTableWebElement]"; if
			 * (INV_AdjsInvItmSearchPg.verifyPresent_SearchResultsTableWebElement() != null)
			 * { test.pass(action + " - verified"); } else { test.fail(action +
			 * " - not present"); }
			 */

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectReconciliationType(WebDriver driver, Properties properties, ExtentTest test, String ReconciliationType)
			throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_AdjsInvItmSearchPg.class);
			pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = (pageObjects.Panorama.INV_AdjsInvItmSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_AdjsInvItmSearchPg.PAGE, driver);
			action = "Inventory Adjustments and Reconciliation [ReconciliationType]";
			INV_AdjsInvItmSearchPg.select_ReconciliationTypeDropDown(ReconciliationType, properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void FillHP(WebDriver driver, Properties properties, ExtentTest test, String HPPDescription) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_AdjsInvItmSearchPg.class);
			pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = (pageObjects.Panorama.INV_AdjsInvItmSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_AdjsInvItmSearchPg.PAGE, driver);
			action = "Inventory Adjustments and Reconciliation [Holding Point]";
			INV_AdjsInvItmSearchPg.fill_HPTextBox(HPPDescription, properties.waitShort);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - filled");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateHPSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_AdjsInvItmSearchPg.class);
			pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = (pageObjects.Panorama.INV_AdjsInvItmSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_AdjsInvItmSearchPg.PAGE, driver);
			action = "Inventory Adjustments and Reconciliation [HP Search]";
			INV_AdjsInvItmSearchPg.click_HPSearchLink(properties);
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

		//	pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_AdjsInvItmSearchPg.class);
			pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = (pageObjects.Panorama.INV_AdjsInvItmSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_AdjsInvItmSearchPg.PAGE, driver);
			action = "Inventory Adjustments and Reconciliation [HPTextBox]";
			String actualValue = INV_AdjsInvItmSearchPg.getText_HPTextBox();

			if (actualValue.length() == 0) {
				test.fail(action + " - HPTextBox is not filled]");
			} else {
				if (expectedValue.length() > 0) {
					if (INV_AdjsInvItmSearchPg.verifyText_HPTextBox(expectedValue)) {
						// Thread.sleep(Properties.waitShort);
						test.pass(action + " - verified");
					} else {
						test.fail(action + " - HPTextBox expected [" + expectedValue + "] doesn't match actual ["
								+ INV_AdjsInvItmSearchPg.getText_HPTextBox() + "]");
					}
				}
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateNewAdjust(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			NavigateInventory(driver, properties, test);

		//	pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_AdjsInvItmSearchPg.class);
			pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = (pageObjects.Panorama.INV_AdjsInvItmSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_AdjsInvItmSearchPg.PAGE, driver);
			action = "Inventory Adjustments and Reconciliation [New Adjust]";
			INV_AdjsInvItmSearchPg.click_NewAjustButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_AdjustCldChnQtyPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_AdjustCldChnQtyPg INV_AdjustCldChnQtyPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_AdjustCldChnQtyPg.class);
			pageObjects.Panorama.INV_AdjustCldChnQtyPg INV_AdjustCldChnQtyPg = (pageObjects.Panorama.INV_AdjustCldChnQtyPg)BasePage.getWebPage(pageObjects.Panorama.INV_AdjustCldChnQtyPg.PAGE, driver);
			action = "INV_AdjustCldChnQtyPg [PageTitleLabel]";
			if (INV_AdjustCldChnQtyPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjustCldChnQtyPg [CancelButton]";
			if (INV_AdjustCldChnQtyPg.verifyPresent_CancelButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjustCldChnQtyPg [CreateSubLotButton]";
			if (INV_AdjustCldChnQtyPg.verifyPresent_CreateSubLotButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjustCldChnQtyPg [SearchResultsTableWebElement]";
			if (INV_AdjustCldChnQtyPg.verifyPresent_SearchResultsTableWebElement(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void VerifyCICodeTextBox(WebDriver driver, Properties properties, ExtentTest test, String expectedValue) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_AdjsInvItmSearchPg.class);
			pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = (pageObjects.Panorama.INV_AdjsInvItmSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_AdjsInvItmSearchPg.PAGE, driver);
			action = "Inventory Adjustments and Reconciliation [CICodeTextBox]";
			String actualValue = INV_AdjsInvItmSearchPg.getText_CICodeTextBox();

			if (actualValue.length() == 0) {
				test.fail(action + " - CICodeTextBox is not filled]");
			} else {
				if (expectedValue.length() > 0) {
					if (INV_AdjsInvItmSearchPg.verifyText_HPTextBox(expectedValue)) {
						// Thread.sleep(Properties.waitShort);
						test.pass(action + " - verified");
					} else {
						test.fail(action + " - CICodeTextBox expected [" + expectedValue + "] doesn't match actual ["
								+ INV_AdjsInvItmSearchPg.getText_HPTextBox() + "]");
					}
				}
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateCISearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_AdjsInvItmSearchPg.class);
			pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = (pageObjects.Panorama.INV_AdjsInvItmSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_AdjsInvItmSearchPg.PAGE, driver);
			action = "Inventory Adjustments and Reconciliation [CI Search Link]";
			INV_AdjsInvItmSearchPg.click_CICodeSearchLink(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_ValueAdjDetailsPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ValueAdjDetailsPg INV_ValueAdjDetailsPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_ValueAdjDetailsPg.class);
			pageObjects.Panorama.INV_ValueAdjDetailsPg INV_ValueAdjDetailsPg = (pageObjects.Panorama.INV_ValueAdjDetailsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ValueAdjDetailsPg.PAGE, driver);
			action = "INV_ValueAdjDetailsPg [PageTitleLabel]";
			if (INV_ValueAdjDetailsPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ValueAdjDetailsPg [GrossAdjustmentAmountTextBox]";
			if (INV_ValueAdjDetailsPg.verifyPresent_GrossAdjustmentAmountTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ValueAdjDetailsPg [AddAttachmentButton]";
			if (INV_ValueAdjDetailsPg.verifyPresent_AddAttachmentButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ValueAdjDetailsPg [AdjustWeightedAverageCostButton]";
			if (INV_ValueAdjDetailsPg.verifyPresent_AdjustWeightedAverageCostButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_PostAdjPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_PostAdjPage INV_PostAdjPage = PageFactory.initElements(driver,	pageObjects.Panorama.INV_PostAdjPage.class);
			pageObjects.Panorama.INV_PostAdjPage INV_PostAdjPage = (pageObjects.Panorama.INV_PostAdjPage)BasePage.getWebPage(pageObjects.Panorama.INV_PostAdjPage.PAGE, driver);
			action = "INV_PostAdjPage [PageTitleLabel]";
			if (INV_PostAdjPage.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PostAdjPage [ConfirmButton]";
			if (INV_PostAdjPage.verifyPresent_ConfirmButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void FillGrossAdjustmentAmount(WebDriver driver, Properties properties, ExtentTest test, String GrossAdjustmentAmount)
			throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_ValueAdjDetailsPg INV_ValueAdjDetailsPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_ValueAdjDetailsPg.class);
			pageObjects.Panorama.INV_ValueAdjDetailsPg INV_ValueAdjDetailsPg = (pageObjects.Panorama.INV_ValueAdjDetailsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ValueAdjDetailsPg.PAGE, driver);
			action = "Value Adjustment Details [GrossAdjustmentAmount TextBox]";
			INV_ValueAdjDetailsPg.fill_GrossAdjustmentAmountTextBox(GrossAdjustmentAmount, properties.waitShort);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - filled");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateAdjustWeightedAverageCost(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_ValueAdjDetailsPg INV_ValueAdjDetailsPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_ValueAdjDetailsPg.class);
			pageObjects.Panorama.INV_ValueAdjDetailsPg INV_ValueAdjDetailsPg = (pageObjects.Panorama.INV_ValueAdjDetailsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ValueAdjDetailsPg.PAGE, driver);
			action = "Value Adjustment Details [AdjustWeightedAverageCost Button]";
			INV_ValueAdjDetailsPg.click_AdjustWeightedAverageCostButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_QOHAdjDetailsPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_QOHAdjDetailsPg INV_QOHAdjDetailsPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_QOHAdjDetailsPg.class);
			pageObjects.Panorama.INV_QOHAdjDetailsPg INV_QOHAdjDetailsPg = (pageObjects.Panorama.INV_QOHAdjDetailsPg)BasePage.getWebPage(pageObjects.Panorama.INV_QOHAdjDetailsPg.PAGE, driver);
			action = "INV_QOHAdjDetailsPg [PageTitleLabel]";
			if (INV_QOHAdjDetailsPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_QOHAdjDetailsPg [AdjustButton]";
			if (INV_QOHAdjDetailsPg.verifyPresent_AdjustButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_QOHAdjDetailsPg [AddProductButton]";
			if (INV_QOHAdjDetailsPg.verifyPresent_AddProductButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_QOHAdjDetailsPg [CancelButton]";
			if (INV_QOHAdjDetailsPg.verifyPresent_CancelButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_QOHAdjAddProductPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_QOHAdjAddProductPg INV_QOHAdjAddProductPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_QOHAdjAddProductPg.class);
			pageObjects.Panorama.INV_QOHAdjAddProductPg INV_QOHAdjAddProductPg = (pageObjects.Panorama.INV_QOHAdjAddProductPg)BasePage.getWebPage(pageObjects.Panorama.INV_QOHAdjAddProductPg.PAGE, driver);
			action = "INV_QOHAdjAddProductPg [PageTitleLabel]";
			if (INV_QOHAdjAddProductPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_QOHAdjAddProductPg [LotNumberRow1DropDown]";
			if (INV_QOHAdjAddProductPg.verifyPresent_LotNumberRow1DropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_QOHAdjAddProductPg [HPLRow1DropDown]";
			if (INV_QOHAdjAddProductPg.verifyPresent_HPLRow1DropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_QOHAdjAddProductPg [QtyToHPLRow1TextBox]";
			if (INV_QOHAdjAddProductPg.verifyPresent_QtyToHPLRow1TextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_QOHAdjAddProductPg [ConfirmButton]";
			if (INV_QOHAdjAddProductPg.verifyPresent_ConfirmButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_QOHAdjAddProductPg [CancelButton]";
			if (INV_QOHAdjAddProductPg.verifyPresent_CancelButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateQOHAdjustmentsAddProduct(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_QOHAdjDetailsPg INV_QOHAdjDetailsPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_QOHAdjDetailsPg.class);
			pageObjects.Panorama.INV_QOHAdjDetailsPg INV_QOHAdjDetailsPg = (pageObjects.Panorama.INV_QOHAdjDetailsPg)BasePage.getWebPage(pageObjects.Panorama.INV_QOHAdjDetailsPg.PAGE, driver);
			action = "QOH Adjustment Details [AddProduct Button]";
			INV_QOHAdjDetailsPg.click_AddProductButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	private static void NavigateInventory(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);

			driver.manage().timeouts().implicitlyWait(properties.waitShort, TimeUnit.MILLISECONDS);

			if (INVPage.verifyPresent_InventoryMaintenanceExpButton(driver, properties) == null) {
				action = "Inventory [Inventory Maintenance Expand]";
				INVPage.click_InventoryMaintenanceButton(properties);
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
}
