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

	public static void NavigateAdjustInventory(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			NavigateInventory(driver, test);

			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);

			action = "Inventory [Search/Add Physical Inventory Count Navigate]";
			INVPage.click_AdjustInventoryButton();
			// Thread.sleep(Properties.waitShort);

			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_AdjsInvItmSearchPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_AdjsInvItmSearchPg.class);

			action = "INV_AdjsInvItmSearchPg [PageTitleLabel]";
			if (INV_AdjsInvItmSearchPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjsInvItmSearchPg [ReconciliationTypeDropDown]";
			if (INV_AdjsInvItmSearchPg.verifyPresent_ReconciliationTypeDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjsInvItmSearchPg [HPTextBox]";
			if (INV_AdjsInvItmSearchPg.verifyPresent_HPTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjsInvItmSearchPg [HPSearchLink]";
			if (INV_AdjsInvItmSearchPg.verifyPresent_HPSearchLink() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjsInvItmSearchPg [ProdAltIDTextBox]";
			if (INV_AdjsInvItmSearchPg.verifyPresent_ProdAltIDTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjsInvItmSearchPg [CICodeTextBox]";
			if (INV_AdjsInvItmSearchPg.verifyPresent_CICodeTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjsInvItmSearchPg [CICodeSearchLink]";
			if (INV_AdjsInvItmSearchPg.verifyPresent_CICodeSearchLink() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjsInvItmSearchPg [OverrideHPSecurityCheckBox]";
			if (INV_AdjsInvItmSearchPg.verifyPresent_OverrideHPSecurityCheckBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjsInvItmSearchPg [SearchButton]";
			if (INV_AdjsInvItmSearchPg.verifyPresent_SearchButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjsInvItmSearchPg [ClearButton]";
			if (INV_AdjsInvItmSearchPg.verifyPresent_ClearButton() != null) {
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

	public static void SelectReconciliationType(WebDriver driver, ExtentTest test, String ReconciliationType)
			throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_AdjsInvItmSearchPg.class);

			action = "Inventory Adjustments and Reconciliation [ReconciliationType]";
			INV_AdjsInvItmSearchPg.select_ReconciliationTypeDropDown(ReconciliationType);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void FillHP(WebDriver driver, ExtentTest test, String HPPDescription) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_AdjsInvItmSearchPg.class);

			action = "Inventory Adjustments and Reconciliation [Holding Point]";
			INV_AdjsInvItmSearchPg.fill_HPTextBox(HPPDescription, Properties.waitShort);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - filled");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateHPSearch(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_AdjsInvItmSearchPg.class);

			action = "Inventory Adjustments and Reconciliation [HP Search]";
			INV_AdjsInvItmSearchPg.click_HPSearchLink();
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

			pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_AdjsInvItmSearchPg.class);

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

	public static void NavigateNewAdjust(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			NavigateInventory(driver, test);

			pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_AdjsInvItmSearchPg.class);

			action = "Inventory Adjustments and Reconciliation [New Adjust]";
			INV_AdjsInvItmSearchPg.click_NewAjustButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_AdjustCldChnQtyPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_AdjustCldChnQtyPg INV_AdjustCldChnQtyPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_AdjustCldChnQtyPg.class);

			action = "INV_AdjustCldChnQtyPg [PageTitleLabel]";
			if (INV_AdjustCldChnQtyPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjustCldChnQtyPg [CancelButton]";
			if (INV_AdjustCldChnQtyPg.verifyPresent_CancelButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjustCldChnQtyPg [CreateSubLotButton]";
			if (INV_AdjustCldChnQtyPg.verifyPresent_CreateSubLotButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AdjustCldChnQtyPg [SearchResultsTableWebElement]";
			if (INV_AdjustCldChnQtyPg.verifyPresent_SearchResultsTableWebElement() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void VerifyCICodeTextBox(WebDriver driver, ExtentTest test, String expectedValue) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_AdjsInvItmSearchPg.class);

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

	public static void NavigateCISearch(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_AdjsInvItmSearchPg INV_AdjsInvItmSearchPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_AdjsInvItmSearchPg.class);

			action = "Inventory Adjustments and Reconciliation [CI Search Link]";
			INV_AdjsInvItmSearchPg.click_CICodeSearchLink();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_ValueAdjDetailsPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_ValueAdjDetailsPg INV_ValueAdjDetailsPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_ValueAdjDetailsPg.class);

			action = "INV_ValueAdjDetailsPg [PageTitleLabel]";
			if (INV_ValueAdjDetailsPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ValueAdjDetailsPg [GrossAdjustmentAmountTextBox]";
			if (INV_ValueAdjDetailsPg.verifyPresent_GrossAdjustmentAmountTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ValueAdjDetailsPg [AddAttachmentButton]";
			if (INV_ValueAdjDetailsPg.verifyPresent_AddAttachmentButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ValueAdjDetailsPg [AdjustWeightedAverageCostButton]";
			if (INV_ValueAdjDetailsPg.verifyPresent_AdjustWeightedAverageCostButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_PostAdjPage(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_PostAdjPage INV_PostAdjPage = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_PostAdjPage.class);

			action = "INV_PostAdjPage [PageTitleLabel]";
			if (INV_PostAdjPage.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PostAdjPage [ConfirmButton]";
			if (INV_PostAdjPage.verifyPresent_ConfirmButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void FillGrossAdjustmentAmount(WebDriver driver, ExtentTest test, String GrossAdjustmentAmount)
			throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_ValueAdjDetailsPg INV_ValueAdjDetailsPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_ValueAdjDetailsPg.class);

			action = "Value Adjustment Details [GrossAdjustmentAmount TextBox]";
			INV_ValueAdjDetailsPg.fill_GrossAdjustmentAmountTextBox(GrossAdjustmentAmount, Properties.waitShort);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - filled");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateAdjustWeightedAverageCost(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_ValueAdjDetailsPg INV_ValueAdjDetailsPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_ValueAdjDetailsPg.class);

			action = "Value Adjustment Details [AdjustWeightedAverageCost Button]";
			INV_ValueAdjDetailsPg.click_AdjustWeightedAverageCostButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_QOHAdjDetailsPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_QOHAdjDetailsPg INV_QOHAdjDetailsPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_QOHAdjDetailsPg.class);

			action = "INV_QOHAdjDetailsPg [PageTitleLabel]";
			if (INV_QOHAdjDetailsPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_QOHAdjDetailsPg [AdjustButton]";
			if (INV_QOHAdjDetailsPg.verifyPresent_AdjustButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_QOHAdjDetailsPg [AddProductButton]";
			if (INV_QOHAdjDetailsPg.verifyPresent_AddProductButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_QOHAdjDetailsPg [CancelButton]";
			if (INV_QOHAdjDetailsPg.verifyPresent_CancelButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_QOHAdjAddProductPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_QOHAdjAddProductPg INV_QOHAdjAddProductPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_QOHAdjAddProductPg.class);

			action = "INV_QOHAdjAddProductPg [PageTitleLabel]";
			if (INV_QOHAdjAddProductPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_QOHAdjAddProductPg [LotNumberRow1DropDown]";
			if (INV_QOHAdjAddProductPg.verifyPresent_LotNumberRow1DropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_QOHAdjAddProductPg [HPLRow1DropDown]";
			if (INV_QOHAdjAddProductPg.verifyPresent_HPLRow1DropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_QOHAdjAddProductPg [QtyToHPLRow1TextBox]";
			if (INV_QOHAdjAddProductPg.verifyPresent_QtyToHPLRow1TextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_QOHAdjAddProductPg [ConfirmButton]";
			if (INV_QOHAdjAddProductPg.verifyPresent_ConfirmButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_QOHAdjAddProductPg [CancelButton]";
			if (INV_QOHAdjAddProductPg.verifyPresent_CancelButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateQOHAdjustmentsAddProduct(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_QOHAdjDetailsPg INV_QOHAdjDetailsPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_QOHAdjDetailsPg.class);

			action = "QOH Adjustment Details [AddProduct Button]";
			INV_QOHAdjDetailsPg.click_AddProductButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	private static void NavigateInventory(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {
			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);

			driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);

			if (INVPage.verifyPresent_InventoryMaintenanceButton() != null) {
				action = "Inventory [Inventory Maintenance Expand]";
				INVPage.click_InventoryMaintenanceButton();
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
}
