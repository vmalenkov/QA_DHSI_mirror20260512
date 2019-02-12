package appModules.Panorama;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.ObjectRepository;
import utility.Properties;
import utility.Util;

public class INV_CatalogueItemAction extends BaseAction {

	public static void ValidateCISearchPage(WebDriver driver, Properties properties,ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_CISearchPage INV_CISearchPage = PageFactory.initElements(driver,
		//			pageObjects.Panorama.INV_CISearchPage.class);
			pageObjects.Panorama.INV_CISearchPage INV_CISearchPage = (pageObjects.Panorama.INV_CISearchPage)BasePage.getWebPage(pageObjects.Panorama.INV_CISearchPage.PAGE, driver);

			Util.initResultSwitch(true);

			action = "INV_CISearchPage [PageTitle]";
			if (INV_CISearchPage.verifyPresent_PageTitleLabel(driver,properties) != null) {
				if (INV_CISearchPage.verifyText_PageTitleLabel(INV_CISearchPage.defaultvalue_PageTitleLabel())) {
					test.pass(action + " - verified");
				} else {
					test.fail(action + " - Tytle [" + INV_CISearchPage.getText_PageTitleLabel()
							+ "] doesn't match expected [" + INV_CISearchPage.defaultvalue_PageTitleLabel() + "]");
				}
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CISearchPage [Level5RadioButton]";
			if (INV_CISearchPage.verifyPresent_Level5RadioButton(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CISearchPage [Level6RadioButton]";
			if (INV_CISearchPage.verifyPresent_Level6RadioButton(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CISearchPage [CatalogueItemCodeTextBox]";
			if (INV_CISearchPage.verifyPresent_CatalogueItemCodeTextBox(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CISearchPage [CatalogueItemCodeTextBox]";
			if (INV_CISearchPage.verifyPresent_ProductAlternateIdTextBox(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CISearchPage [CatalogueItemCodeTextBox]";
			if (INV_CISearchPage.verifyPresent_SubmitButton(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_AddCISearchPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_AddCISearchPg INV_AddCISearchPg = PageFactory.initElements(driver,
		//			pageObjects.Panorama.INV_AddCISearchPg.class);
			pageObjects.Panorama.INV_AddCISearchPg INV_AddCISearchPg = (pageObjects.Panorama.INV_AddCISearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_AddCISearchPg.PAGE, driver);
			action = "INV_AddCISearchPg [PageTitleLabel]";
			if (INV_AddCISearchPg.verifyPresent_PageTitleLabel(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AddCISearchPg [CICodeTextBox]";
			if (INV_AddCISearchPg.verifyPresent_CICodeTextBox(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AddCISearchPg [ProductAlternateIdTextBox]";
			if (INV_AddCISearchPg.verifyPresent_ProductAlternateIdTextBox(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AddCISearchPg [SearchButton]";
			if (INV_AddCISearchPg.verifyPresent_SearchButton(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AddCISearchPg [FirstRowSelectCheckBox]";
			if (INV_AddCISearchPg.verifyPresent_FirstRowSelectCheckBox(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AddCISearchPg [SelectAllButton]";
			if (INV_AddCISearchPg.verifyPresent_SelectAllButton(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AddCISearchPg [AddCIButton]";
			if (INV_AddCISearchPg.verifyPresent_AddCIButton(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void AddCI(WebDriver driver, Properties properties, ExtentTest test, String CICode, String ProductAlternateID)
			throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_AddCISearchPg INV_AddCISearchPg = PageFactory.initElements(driver,
		//			pageObjects.Panorama.INV_AddCISearchPg.class);
			pageObjects.Panorama.INV_AddCISearchPg INV_AddCISearchPg = (pageObjects.Panorama.INV_AddCISearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_AddCISearchPg.PAGE, driver);
			if (!CICode.isEmpty()) {
				action = "AddCISearch [CICode TextBox]";
				INV_AddCISearchPg.fill_CICodeTextBox(CICode, properties.waitShort);
				test.pass(action + " - filled");
			}

			if (!ProductAlternateID.isEmpty()) {
				action = "AddCISearch [HPDescription TextBox]";
				INV_AddCISearchPg.fill_ProductAlternateIdTextBox(ProductAlternateID, properties.waitShort);
				test.pass(action + " - filled");
			}

			action = "AddCISearch [Search Button]";
			INV_AddCISearchPg.click_SearchButton(properties);
			test.pass(action + " - clicked");

			action = "AddCISearch [Add Item]";
			List<WebElement> rows = INV_AddCISearchPg.verifyPresent_SearchResultsTableBodyWebElement(driver,properties)
					.findElements(By.xpath(".//tr"));

			if (rows.size() == 1) {
				INV_AddCISearchPg.click_SelectAllButton(properties);
			} else if (rows.size() > 1) {
				INV_AddCISearchPg.select_FirstRowSelectCheckBox(properties);
			} else {
				throw new Exception(action + "CI [" + CICode + "; " + ProductAlternateID + "] - not found");
			}

			INV_AddCISearchPg.click_AddCIButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateCISearch(WebDriver driver, Properties properties,ExtentTest test) throws Exception {
		String action = "";
		try {
			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
			
			driver.manage().timeouts().implicitlyWait(properties.waitShort, TimeUnit.MILLISECONDS);

			if (INVPage.verifyPresent_InventorySetupButton(driver,properties) != null) {
				action = "Inventory [Inventory Setup]";
				INVPage.click_InventorySetupButton(properties);
				test.pass(action + " - clicked");
			}

			action = "Inventory [Catalogue Item]";
			INVPage.click_CatalogueItemButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void SearchAllCI(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
		//	pageObjects.Panorama.INV_CISearchPage INV_CISearchPage = PageFactory.initElements(driver, pageObjects.Panorama.INV_CISearchPage.class);
			pageObjects.Panorama.INV_CISearchPage INV_CISearchPage = (pageObjects.Panorama.INV_CISearchPage)BasePage.getWebPage(pageObjects.Panorama.INV_CISearchPage.PAGE, driver);
			action = "Catalogue Item Search [Search Button]";
			INV_CISearchPage.click_SubmitButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} 
	}
	
	public static void NavigateFirstCIFound(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
		//	pageObjects.Panorama.INV_CISearchPage INV_CISearchPage = PageFactory.initElements(driver, pageObjects.Panorama.INV_CISearchPage.class);
			pageObjects.Panorama.INV_CISearchPage INV_CISearchPage = (pageObjects.Panorama.INV_CISearchPage)BasePage.getWebPage(pageObjects.Panorama.INV_CISearchPage.PAGE, driver);
			action = "Catalogue Item Search [CI Code Link]";
			INV_CISearchPage.click_CICodeRow1Link(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} 
	}

	public static void ValidateINV_CIDetailsPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_CIDetailsPage INV_CIDetailsPage = PageFactory.initElements(driver,
		//			pageObjects.Panorama.INV_CIDetailsPage.class);
			pageObjects.Panorama.INV_CIDetailsPage INV_CIDetailsPage = (pageObjects.Panorama.INV_CIDetailsPage)BasePage.getWebPage(pageObjects.Panorama.INV_CIDetailsPage.PAGE, driver);
			action = "INV_CIDetailsPage [Level1TitleLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level1TitleLabel(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [Level1DataLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level1DataLabel(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [Level2TitleLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level2TitleLabel(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [Level2DataLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level2DataLabel(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [Level3TitleLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level3TitleLabel(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [Level3DataLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level3DataLabel(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [Level4TitleLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level4TitleLabel(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [Level4DataLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level4DataLabel(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [Level5TitleLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level5TitleLabel(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [Level5DataLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level5DataLabel(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [Level6TitleLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level6TitleLabel(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [Level6DataLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level6DataLabel(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [AttachDocumentButton]";
			if (INV_CIDetailsPage.verifyPresent_AttachDocumentButton(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [DeleteButton]";
			if (INV_CIDetailsPage.verifyPresent_DeleteButton(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [SaveButton]";
			if (INV_CIDetailsPage.verifyPresent_SaveButton(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [CancelButton]";
			if (INV_CIDetailsPage.verifyPresent_CancelButton(driver,properties) != null) {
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
