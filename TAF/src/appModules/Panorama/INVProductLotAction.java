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

public class INVProductLotAction extends BaseAction {

	public static void NavigateProductLot(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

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

			action = "Inventory [Product Lot]";
			INVPage.click_ProductLotButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}

	public static void ValidateINV_ProductLotSearchPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ProductLotSearchPg INV_ProductLotSearch = PageFactory.initElements(driver,	pageObjects.Panorama.INV_ProductLotSearchPg.class);
			pageObjects.Panorama.INV_ProductLotSearchPg INV_ProductLotSearch=(pageObjects.Panorama.INV_ProductLotSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_ProductLotSearchPg.PAGE, driver);
			action = "INV_ProductLotSearch [PageTitleLabel]";
			if (INV_ProductLotSearch.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProductLotSearch [CICodeSearchLink]";
			if (INV_ProductLotSearch.verifyPresent_CICodeSearchLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProductLotSearch [CICodeLabel]";
			if (INV_ProductLotSearch.verifyPresent_CICodeLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProductLotSearch [LonNumberTextBox]";
			if (INV_ProductLotSearch.verifyPresent_LonNumberTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProductLotSearch [SearchButton]";
			if (INV_ProductLotSearch.verifyPresent_SearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProductLotSearch [UpdateProductLotButton]";
			if (INV_ProductLotSearch.verifyPresent_UpdateProductLotButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProductLotSearch [CreateCCSublotButton]";
			if (INV_ProductLotSearch.verifyPresent_CreateCCSublotButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProductLotSearch [CreateNewRepackagedSublotButton]";
			if (INV_ProductLotSearch.verifyPresent_CreateNewRepackagedSublotButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProductLotSearch [CreateNewLotButton]";
			if (INV_ProductLotSearch.verifyPresent_CreateNewLotButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateCatalogueSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_ProductLotSearchPg INV_ProductLotSearchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_ProductLotSearchPg.class);
			pageObjects.Panorama.INV_ProductLotSearchPg INV_ProductLotSearchPg=(pageObjects.Panorama.INV_ProductLotSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_ProductLotSearchPg.PAGE, driver);
			action = "Product Lot Search [Search Catalogue]";
			INV_ProductLotSearchPg.click_CICodeSearchLink(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void VerifyCICodeLabel(WebDriver driver, Properties properties, ExtentTest test, String expectedValue) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_ProductLotSearchPg INV_ProductLotSearchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_ProductLotSearchPg.class);
			pageObjects.Panorama.INV_ProductLotSearchPg INV_ProductLotSearchPg=(pageObjects.Panorama.INV_ProductLotSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_ProductLotSearchPg.PAGE, driver);
			action = "Product Lot Search [CICodeLabel]";
			String actualValue = INV_ProductLotSearchPg.getText_CICodeLabel();

			if (actualValue.length() == 0) {
				test.fail(action + " - CICodeLabel is not filled]");
			} else {
				if (expectedValue.length() > 0) {
					if (INV_ProductLotSearchPg.verifyText_CICodeLabel(expectedValue)) {
						// Thread.sleep(Properties.waitShort);
						test.pass(action + " - verified");
					} else {
						test.fail(action + " - CICodeLabel expected [" + expectedValue + "] doesn't match actual ["
								+ actualValue + "]");
					}
				}
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_ProductLotSearchPg INV_ProductLotSearchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_ProductLotSearchPg.class);
			pageObjects.Panorama.INV_ProductLotSearchPg INV_ProductLotSearchPg=(pageObjects.Panorama.INV_ProductLotSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_ProductLotSearchPg.PAGE, driver);
			action = "Product Lot Search [Search Button]";
			INV_ProductLotSearchPg.click_SearchButton(properties);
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
		//	pageObjects.Panorama.INV_ProductLotSearchPg INV_ProductLotSearchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_ProductLotSearchPg.class);
			pageObjects.Panorama.INV_ProductLotSearchPg INV_ProductLotSearchPg=(pageObjects.Panorama.INV_ProductLotSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_ProductLotSearchPg.PAGE, driver);
			action = "Product Lot Search [Results First Row CheckBox]";
			INV_ProductLotSearchPg.select_LotRow1CheckBox(properties);
			test.pass(action + " - selected");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateUpdateProductLot(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ProductLotSearchPg INV_ProductLotSearchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_ProductLotSearchPg.class);
			pageObjects.Panorama.INV_ProductLotSearchPg INV_ProductLotSearchPg=(pageObjects.Panorama.INV_ProductLotSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_ProductLotSearchPg.PAGE, driver);
			action = "Product Lot Search [Update Product Lot Button]";
			if(INV_ProductLotSearchPg.verifyEnabled_UpdateProductLotButton(properties)!=null) {
			INV_ProductLotSearchPg.click_UpdateProductLotButton(properties);
			test.pass(action + " - clicked");
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateCreateColdChainSublot(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ProductLotSearchPg INV_ProductLotSearchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_ProductLotSearchPg.class);
			pageObjects.Panorama.INV_ProductLotSearchPg INV_ProductLotSearchPg=(pageObjects.Panorama.INV_ProductLotSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_ProductLotSearchPg.PAGE, driver);
			action = "Product Lot Search [CreateColdChainSublot Button]";
			INV_ProductLotSearchPg.click_CreateCCSublotButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void ValidateINV_ProductLotCrtEdtPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ProductLotCrtEdtPg INV_ProductLotCrtEdtPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_ProductLotCrtEdtPg.class);
			pageObjects.Panorama.INV_ProductLotCrtEdtPg INV_ProductLotCrtEdtPg=(pageObjects.Panorama.INV_ProductLotCrtEdtPg)BasePage.getWebPage(pageObjects.Panorama.INV_ProductLotCrtEdtPg.PAGE, driver);
			action = "INV_ProductLotCrtEdtPg [PageTitleLabel]";
			if (INV_ProductLotCrtEdtPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProductLotCrtEdtPg [LotNumberTextBox]";
			if (INV_ProductLotCrtEdtPg.verifyPresent_LotNumberTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProductLotCrtEdtPg [CurrentExpiryDateYTextBox]";
			if (INV_ProductLotCrtEdtPg.verifyPresent_CurrentExpiryDateYTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProductLotCrtEdtPg [CurrentExpiryDateMTextBox]";
			if (INV_ProductLotCrtEdtPg.verifyPresent_CurrentExpiryDateMTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProductLotCrtEdtPg [CurrentExpiryDateDTextBox]";
			if (INV_ProductLotCrtEdtPg.verifyPresent_CurrentExpiryDateDTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProductLotCrtEdtPg [SaveButton]";
			if (INV_ProductLotCrtEdtPg.verifyPresent_SaveButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProductLotCrtEdtPg [AttachDocumentButton]";
			if (INV_ProductLotCrtEdtPg.verifyPresent_AttachDocumentButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProductLotCrtEdtPg [ViewHistoryButton]";
			if (INV_ProductLotCrtEdtPg.verifyPresent_ViewHistoryButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProductLotCrtEdtPg [PrintLotDetailsButton]";
			if (INV_ProductLotCrtEdtPg.verifyPresent_PrintLotDetailsButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProductLotCrtEdtPg [CancelButton]";
			if (INV_ProductLotCrtEdtPg.verifyPresent_CancelButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProductLotCrtEdtPg [LotTypeLabel]";
			if (INV_ProductLotCrtEdtPg.verifyPresent_LotTypeLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_ProductLotCrtEdtPg_LotType(WebDriver driver, Properties properties, ExtentTest test, String expected)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ProductLotCrtEdtPg INV_ProductLotCrtEdtPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_ProductLotCrtEdtPg.class);
			pageObjects.Panorama.INV_ProductLotCrtEdtPg INV_ProductLotCrtEdtPg=(pageObjects.Panorama.INV_ProductLotCrtEdtPg)BasePage.getWebPage(pageObjects.Panorama.INV_ProductLotCrtEdtPg.PAGE, driver);
			action = "INV_ProductLotCrtEdtPg [LotTypeLabel]";
			if (INV_ProductLotCrtEdtPg.verifyPresent_LotTypeLabel(driver, properties) != null) {
				if (INV_ProductLotCrtEdtPg.getText_LotTypeLabel().equalsIgnoreCase(expected)) {
					test.pass(action + " - verified");
				} else {
					test.fail(action + " - LotType actual [" + INV_ProductLotCrtEdtPg.getText_LotTypeLabel()
							+ "] doesn't match expected [" + expected + "]");
				}
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

}
