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

public class INVSupplierAction extends BaseAction {

	public static void NavigateSuppliert(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		try {
			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
			
			driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);

			if (INVPage.verifyPresent_InventorySetupButton() != null) {
				action = "Inventory [Inventory Setup]";
				INVPage.click_InventorySetupButton();
				test.pass(action + " - clicked");
			}

			action = "Inventory [Supplier]";
			INVPage.click_SupplierButton();
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}

	public static void ValidateINV_SupplierSrchAddPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_SupplierSrchAddPg INV_SupplierSrchAddPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SupplierSrchAddPg.class);

			action = "INV_SupplierSrchAddPg [PageTitleLabel]";
			if (INV_SupplierSrchAddPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SupplierSrchAddPg [SupplierCodeTextBox]";
			if (INV_SupplierSrchAddPg.verifyPresent_SupplierCodeTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SupplierSrchAddPg [SupplierNameTextBox]";
			if (INV_SupplierSrchAddPg.verifyPresent_SupplierNameTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SupplierSrchAddPg [SupplierTypeDropDown]";
			if (INV_SupplierSrchAddPg.verifyPresent_SupplierTypeDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SupplierSrchAddPg [StatusDropDown]";
			if (INV_SupplierSrchAddPg.verifyPresent_StatusDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SupplierSrchAddPg [UpdateSupplierButton]";
			if (INV_SupplierSrchAddPg.verifyPresent_UpdateSupplierButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SupplierSrchAddPg [PlanButton]";
			if (INV_SupplierSrchAddPg.verifyPresent_PlanButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SupplierSrchAddPg [CreateNewSupplierButton]";
			if (INV_SupplierSrchAddPg.verifyPresent_CreateNewSupplierButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SupplierSrchAddPg [SearchButton]";
			if (INV_SupplierSrchAddPg.verifyPresent_SearchButton() != null) {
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

			pageObjects.Panorama.INV_SupplierSrchAddPg INV_SupplierSrchAddPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SupplierSrchAddPg.class);

			action = "Search / Add Supplier [Search Button]";
			INV_SupplierSrchAddPg.click_SearchButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectResultsFistRow(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_SupplierSrchAddPg INV_SupplierSrchAddPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SupplierSrchAddPg.class);

			action = "Search / Add Supplier [Results First Row CheckBox]";
			INV_SupplierSrchAddPg.select_SearchResultsRow1CheckBox();
			test.pass(action + " - selected");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateUpdateSupplier(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_SupplierSrchAddPg INV_SupplierSrchAddPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SupplierSrchAddPg.class);

			action = "Search / Add Supplier [Update Supplier Button]";
			INV_SupplierSrchAddPg.click_UpdateSupplierButton();
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateCreateNewSupplier(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_SupplierSrchAddPg INV_SupplierSrchAddPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SupplierSrchAddPg.class);

			action = "Search / Add Supplier [Create New Supplier Button]";
			INV_SupplierSrchAddPg.click_CreateNewSupplierButton();
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void ValidateINV_SupplierMntnInfoPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_SupplierMntnInfoPg INV_SupplierMntnInfoPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SupplierMntnInfoPg.class);

			action = "INV_SupplierMntnInfoPg [PageTitleLabel]";
			if (INV_SupplierMntnInfoPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SupplierMntnInfoPg [SupplierCodeTextBox]";
			if (INV_SupplierMntnInfoPg.verifyPresent_SupplierCodeTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SupplierMntnInfoPg [SupplierNameTextBox]";
			if (INV_SupplierMntnInfoPg.verifyPresent_SupplierNameTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SupplierMntnInfoPg [SupplierTypeDropDown]";
			if (INV_SupplierMntnInfoPg.verifyPresent_SupplierTypeDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SupplierMntnInfoPg [StatusLabel]";
			if (INV_SupplierMntnInfoPg.verifyPresent_StatusLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SupplierMntnInfoPg [EffectiveFromYTextBox]";
			if (INV_SupplierMntnInfoPg.verifyPresent_EffectiveFromYTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SupplierMntnInfoPg [EffectiveFromMTextBox]";
			if (INV_SupplierMntnInfoPg.verifyPresent_EffectiveFromMTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SupplierMntnInfoPg [EffectiveFromDTextBox]";
			if (INV_SupplierMntnInfoPg.verifyPresent_EffectiveFromDTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SupplierMntnInfoPg [UpdateAddressButton]";
			if (INV_SupplierMntnInfoPg.verifyPresent_UpdateAddressButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SupplierMntnInfoPg [DeleteAddressButton]";
			if (INV_SupplierMntnInfoPg.verifyPresent_DeleteAddressButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SupplierMntnInfoPg [AddNewAddressButton]";
			if (INV_SupplierMntnInfoPg.verifyPresent_AddNewAddressButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SupplierMntnInfoPg [UpdateContactButton]";
			if (INV_SupplierMntnInfoPg.verifyPresent_UpdateContactButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SupplierMntnInfoPg [DeleteContactButton]";
			if (INV_SupplierMntnInfoPg.verifyPresent_DeleteContactButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SupplierMntnInfoPg [AddNewContactButton]";
			if (INV_SupplierMntnInfoPg.verifyPresent_AddNewContactButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SupplierMntnInfoPg [SaveButton]";
			if (INV_SupplierMntnInfoPg.verifyPresent_SaveButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_SupplierMntnInfoPg [CancelButton]";
			if (INV_SupplierMntnInfoPg.verifyPresent_CancelButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateMaintainSupplierInformationCancell(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_SupplierMntnInfoPg INV_SupplierMntnInfoPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SupplierMntnInfoPg.class);

			action = "Maintain Supplier Information [Cancel Button]";
			INV_SupplierMntnInfoPg.click_CancelButton();
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
}
