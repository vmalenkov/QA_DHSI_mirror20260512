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

public class INVContractAction extends BaseAction {

	public static void NavigateContract(WebDriver driver, ExtentTest test) throws Exception {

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

			action = "Inventory [Contract]";
			INVPage.click_ContractButton();
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}

	public static void ValidateINV_ContractSrchAddPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_ContractSrchAddPg INV_ContractSrchAddPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_ContractSrchAddPg.class);

			action = "INV_ContractSrchAddPg [PageTitleLabel]";
			if (INV_ContractSrchAddPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractSrchAddPg [SupplierCodeTextBox]";
			if (INV_ContractSrchAddPg.verifyPresent_SupplierCodeTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractSrchAddPg [SupplierNameTextBox]";
			if (INV_ContractSrchAddPg.verifyPresent_SupplierNameTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractSrchAddPg [SupplierTypeDropDown]";
			if (INV_ContractSrchAddPg.verifyPresent_SupplierTypeDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractSrchAddPg [StatusDropDown]";
			if (INV_ContractSrchAddPg.verifyPresent_StatusDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractSrchAddPg [ContractNbDropDown]";
			if (INV_ContractSrchAddPg.verifyPresent_ContractNbDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractSrchAddPg [SearchButton]";
			if (INV_ContractSrchAddPg.verifyPresent_SearchButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractSrchAddPg [UpdateButton]";
			if (INV_ContractSrchAddPg.verifyPresent_UpdateButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractSrchAddPg [AddContractButton]";
			if (INV_ContractSrchAddPg.verifyPresent_AddContractButton() != null) {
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

			pageObjects.Panorama.INV_ContractSrchAddPg INV_ContractSrchAddPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_ContractSrchAddPg.class);

			action = "Search or Add Contrac [Search Button]";
			INV_ContractSrchAddPg.click_SearchButton();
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
			pageObjects.Panorama.INV_ContractSrchAddPg INV_ContractSrchAddPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_ContractSrchAddPg.class);

			action = "Search or Add Contract [Results First Row CheckBox]";
			if (INV_ContractSrchAddPg.verifyPresent_SearchResultsRow1CheckBox() != null) {
				INV_ContractSrchAddPg.select_SearchResultsRow1CheckBox();
				test.pass(action + " - selected");
			}else {
				test.warning(action + " - Search Results are empty");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateUpdate(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_ContractSrchAddPg INV_ContractSrchAddPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_ContractSrchAddPg.class);

			action = "Search or Add Contract [Update Button]";
			INV_ContractSrchAddPg.click_UpdateButton();
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateAddContract(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_ContractSrchAddPg INV_ContractSrchAddPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_ContractSrchAddPg.class);

			action = "Search or Add Contract [Add Contract Button]";
			INV_ContractSrchAddPg.click_AddContractButton();
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void ValidateINV_ContractDetailsPG(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_ContractDetailsPG INV_ContractDetailsPG = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_ContractDetailsPG.class);

			action = "INV_ContractDetailsPG [PageTitleLabel]";
			if (INV_ContractDetailsPG.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [SupplierCodeDropDown]";
			if (INV_ContractDetailsPG.verifyPresent_SupplierCodeDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [ContractTypeDropDown]";
			if (INV_ContractDetailsPG.verifyPresent_ContractTypeDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [StatusLabel]";
			if (INV_ContractDetailsPG.verifyPresent_StatusLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [EffectiveFromYTextBox]";
			if (INV_ContractDetailsPG.verifyPresent_EffectiveFromYTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [EffectiveFromMTextBox]";
			if (INV_ContractDetailsPG.verifyPresent_EffectiveFromMTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [EffectiveFromDTextBox]";
			if (INV_ContractDetailsPG.verifyPresent_EffectiveFromDTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [EffectiveToYTextBox]";
			if (INV_ContractDetailsPG.verifyPresent_EffectiveToYTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [EffectiveToMTextBox]";
			if (INV_ContractDetailsPG.verifyPresent_EffectiveToMTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [EffectiveToDTextBox]";
			if (INV_ContractDetailsPG.verifyPresent_EffectiveToDTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [ProcurementLeadTimeTextBox]";
			if (INV_ContractDetailsPG.verifyPresent_ProcurementLeadTimeTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [ProcurementLeadTimeUOMDropDown]";
			if (INV_ContractDetailsPG.verifyPresent_ProcurementLeadTimeUOMDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [RemoveFromContractButton]";
			if (INV_ContractDetailsPG.verifyPresent_RemoveFromContractButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [AddHPsButton]";
			if (INV_ContractDetailsPG.verifyPresent_AddHPsButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [CancelProductButton]";
			if (INV_ContractDetailsPG.verifyPresent_CancelProductButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [AddProductButton]";
			if (INV_ContractDetailsPG.verifyPresent_AddProductButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [AmendContractButton]";
			if (INV_ContractDetailsPG.verifyPresent_AmendContractButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [ViewHistoryButton]";
			if (INV_ContractDetailsPG.verifyPresent_ViewHistoryButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [SuspendContractButton]";
			if (INV_ContractDetailsPG.verifyPresent_SuspendContractButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [LandContractButton]";
			if (INV_ContractDetailsPG.verifyPresent_LandContractButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [AddAttachmentsButton]";
			if (INV_ContractDetailsPG.verifyPresent_AddAttachmentsButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [CreateCopyButton]";
			if (INV_ContractDetailsPG.verifyPresent_CreateCopyButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [SaveContractButton]";
			if (INV_ContractDetailsPG.verifyPresent_SaveContractButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [CancelButton]";
			if (INV_ContractDetailsPG.verifyPresent_CancelButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateContractDetailsCancell(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_ContractDetailsPG INV_ContractDetailsPG = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_ContractDetailsPG.class);

			action = "Contract Details [Cancel Button]";
			INV_ContractDetailsPG.click_CancelButton();
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
}
