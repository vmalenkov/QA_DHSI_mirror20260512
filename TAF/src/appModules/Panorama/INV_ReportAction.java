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
import utility.Properties;
import utility.Util;

public class INV_ReportAction extends BaseAction {

	public static void ValidateCISearchPage(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_CISearchPage INV_CISearchPage = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_CISearchPage.class);

			Util.initResultSwitch(true);

			action = "INV_CISearchPage [PageTitle]";
			if (INV_CISearchPage.verifyPresent_PageTitleLabel() != null) {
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
			if (INV_CISearchPage.verifyPresent_Level5RadioButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CISearchPage [Level6RadioButton]";
			if (INV_CISearchPage.verifyPresent_Level6RadioButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CISearchPage [CatalogueItemCodeTextBox]";
			if (INV_CISearchPage.verifyPresent_CatalogueItemCodeTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CISearchPage [CatalogueItemCodeTextBox]";
			if (INV_CISearchPage.verifyPresent_ProductAlternateIdTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CISearchPage [CatalogueItemCodeTextBox]";
			if (INV_CISearchPage.verifyPresent_SubmitButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_AddCISearchPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_AddCISearchPg INV_AddCISearchPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_AddCISearchPg.class);

			action = "INV_AddCISearchPg [PageTitleLabel]";
			if (INV_AddCISearchPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AddCISearchPg [CICodeTextBox]";
			if (INV_AddCISearchPg.verifyPresent_CICodeTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AddCISearchPg [ProductAlternateIdTextBox]";
			if (INV_AddCISearchPg.verifyPresent_ProductAlternateIdTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AddCISearchPg [SearchButton]";
			if (INV_AddCISearchPg.verifyPresent_SearchButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AddCISearchPg [FirstRowSelectCheckBox]";
			if (INV_AddCISearchPg.verifyPresent_FirstRowSelectCheckBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AddCISearchPg [SelectAllButton]";
			if (INV_AddCISearchPg.verifyPresent_SelectAllButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_AddCISearchPg [AddCIButton]";
			if (INV_AddCISearchPg.verifyPresent_AddCIButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void AddCI(WebDriver driver, ExtentTest test, String CICode, String ProductAlternateID)
			throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_AddCISearchPg INV_AddCISearchPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_AddCISearchPg.class);

			if (!CICode.isEmpty()) {
				action = "AddCISearch [CICode TextBox]";
				INV_AddCISearchPg.fill_CICodeTextBox(CICode, Properties.waitShort);
				test.pass(action + " - filled");
			}

			if (!ProductAlternateID.isEmpty()) {
				action = "AddCISearch [HPDescription TextBox]";
				INV_AddCISearchPg.fill_ProductAlternateIdTextBox(ProductAlternateID, Properties.waitShort);
				test.pass(action + " - filled");
			}

			action = "AddCISearch [Search Button]";
			INV_AddCISearchPg.click_SearchButton();
			test.pass(action + " - clicked");

			action = "AddCISearch [Add Item]";
			List<WebElement> rows = INV_AddCISearchPg.verifyPresent_SearchResultsTableBodyWebElement()
					.findElements(By.xpath(".//tr"));

			if (rows.size() == 1) {
				INV_AddCISearchPg.click_SelectAllButton();
			} else if (rows.size() > 1) {
				INV_AddCISearchPg.select_FirstRowSelectCheckBox();
			} else {
				throw new Exception(action + "CI [" + CICode + "; " + ProductAlternateID + "] - not found");
			}

			INV_AddCISearchPg.click_AddCIButton();
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateReports(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {
			//pageObjects.Panorama.INVPage INVPage = PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
			
			//pageObjects.Panorama.INVPage.ObjectRepositoryJSON

			driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);

			if (INVPage.verifyPresent_ReportingAndAnalysisButton() != null) {
				action = "Inventory [Reporting & Analysis]";
				INVPage.click_ReportingAndAnalysisButton();
				test.pass(action + " - clicked");
			}
			
			if (INVPage.verifyPresent_ReportsButton() != null) {
				action = "Inventory [Reports Button]";
				INVPage.click_ReportsButton();
				test.pass(action + " - clicked");
			}


		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void NavigateCISearch(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INVPage INVPage = PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);

			driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);

			if (INVPage.verifyPresent_InventorySetupButton() != null) {
				action = "Inventory [Inventory Setup]";
				INVPage.click_InventorySetupButton();
				test.pass(action + " - clicked");
			}

			action = "Inventory [Catalogue Item]";
			INVPage.click_CatalogueItemButton();
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void SearchAllCI(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_CISearchPage INV_CISearchPage = PageFactory.initElements(driver, pageObjects.Panorama.INV_CISearchPage.class);

			action = "Catalogue Item Search [Search Button]";
			INV_CISearchPage.click_SubmitButton();
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} 
	}
	
	public static void NavigateFirstCIFound(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_CISearchPage INV_CISearchPage = PageFactory.initElements(driver, pageObjects.Panorama.INV_CISearchPage.class);

			action = "Catalogue Item Search [CI Code Link]";
			INV_CISearchPage.click_CICodeRow1Link();
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} 
	}

	public static void ValidateINV_CIDetailsPage(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_CIDetailsPage INV_CIDetailsPage = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_CIDetailsPage.class);

			action = "INV_CIDetailsPage [Level1TitleLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level1TitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [Level1DataLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level1DataLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [Level2TitleLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level2TitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [Level2DataLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level2DataLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [Level3TitleLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level3TitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [Level3DataLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level3DataLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [Level4TitleLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level4TitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [Level4DataLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level4DataLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [Level5TitleLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level5TitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [Level5DataLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level5DataLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [Level6TitleLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level6TitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [Level6DataLabel]";
			if (INV_CIDetailsPage.verifyPresent_Level6DataLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [AttachDocumentButton]";
			if (INV_CIDetailsPage.verifyPresent_AttachDocumentButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [DeleteButton]";
			if (INV_CIDetailsPage.verifyPresent_DeleteButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [SaveButton]";
			if (INV_CIDetailsPage.verifyPresent_SaveButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_CIDetailsPage [CancelButton]";
			if (INV_CIDetailsPage.verifyPresent_CancelButton() != null) {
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
