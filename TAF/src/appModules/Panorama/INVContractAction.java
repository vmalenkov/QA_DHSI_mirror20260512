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

	public static void NavigateContract(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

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

			action = "Inventory [Contract]";
			INVPage.click_ContractButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}

	public static void ValidateINV_ContractSrchAddPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ContractSrchAddPg INV_ContractSrchAddPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_ContractSrchAddPg.class);
			pageObjects.Panorama.INV_ContractSrchAddPg INV_ContractSrchAddPg=(pageObjects.Panorama.INV_ContractSrchAddPg)BasePage.getWebPage(pageObjects.Panorama.INV_ContractSrchAddPg.PAGE, driver);
			action = "INV_ContractSrchAddPg [PageTitleLabel]";
			if (INV_ContractSrchAddPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractSrchAddPg [SupplierCodeTextBox]";
			if (INV_ContractSrchAddPg.verifyPresent_SupplierCodeTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractSrchAddPg [SupplierNameTextBox]";
			if (INV_ContractSrchAddPg.verifyPresent_SupplierNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractSrchAddPg [SupplierTypeDropDown]";
			if (INV_ContractSrchAddPg.verifyPresent_SupplierTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractSrchAddPg [StatusDropDown]";
			if (INV_ContractSrchAddPg.verifyPresent_StatusDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractSrchAddPg [ContractNbDropDown]";
			if (INV_ContractSrchAddPg.verifyPresent_ContractNbDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractSrchAddPg [SearchButton]";
			if (INV_ContractSrchAddPg.verifyPresent_SearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractSrchAddPg [UpdateButton]";
			if (INV_ContractSrchAddPg.verifyPresent_UpdateButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractSrchAddPg [AddContractButton]";
			if (INV_ContractSrchAddPg.verifyPresent_AddContractButton(driver, properties) != null) {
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

		//	pageObjects.Panorama.INV_ContractSrchAddPg INV_ContractSrchAddPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_ContractSrchAddPg.class);
			pageObjects.Panorama.INV_ContractSrchAddPg INV_ContractSrchAddPg=(pageObjects.Panorama.INV_ContractSrchAddPg)BasePage.getWebPage(pageObjects.Panorama.INV_ContractSrchAddPg.PAGE, driver);
			action = "Search or Add Contrac [Search Button]";
			INV_ContractSrchAddPg.click_SearchButton(properties);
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
		//	pageObjects.Panorama.INV_ContractSrchAddPg INV_ContractSrchAddPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_ContractSrchAddPg.class);
			pageObjects.Panorama.INV_ContractSrchAddPg INV_ContractSrchAddPg=(pageObjects.Panorama.INV_ContractSrchAddPg)BasePage.getWebPage(pageObjects.Panorama.INV_ContractSrchAddPg.PAGE, driver);
			action = "Search or Add Contract [Results First Row CheckBox]";
			if (INV_ContractSrchAddPg.verifyPresent_SearchResultsRow1CheckBox(driver, properties) != null) {
				INV_ContractSrchAddPg.select_SearchResultsRow1CheckBox(properties);
				test.pass(action + " - selected");
			}else {
				test.warning(action + " - Search Results are empty");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateUpdate(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ContractSrchAddPg INV_ContractSrchAddPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_ContractSrchAddPg.class);
			pageObjects.Panorama.INV_ContractSrchAddPg INV_ContractSrchAddPg=(pageObjects.Panorama.INV_ContractSrchAddPg)BasePage.getWebPage(pageObjects.Panorama.INV_ContractSrchAddPg.PAGE, driver);
			action = "Search or Add Contract [Update Button]";
			INV_ContractSrchAddPg.click_UpdateButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateAddContract(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ContractSrchAddPg INV_ContractSrchAddPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_ContractSrchAddPg.class);
			pageObjects.Panorama.INV_ContractSrchAddPg INV_ContractSrchAddPg=(pageObjects.Panorama.INV_ContractSrchAddPg)BasePage.getWebPage(pageObjects.Panorama.INV_ContractSrchAddPg.PAGE, driver);
			action = "Search or Add Contract [Add Contract Button]";
			INV_ContractSrchAddPg.click_AddContractButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void ValidateINV_ContractDetailsPG(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ContractDetailsPG INV_ContractDetailsPG = PageFactory.initElements(driver,	pageObjects.Panorama.INV_ContractDetailsPG.class);
			pageObjects.Panorama.INV_ContractDetailsPG INV_ContractDetailsPG=(pageObjects.Panorama.INV_ContractDetailsPG)BasePage.getWebPage(pageObjects.Panorama.INV_ContractDetailsPG.PAGE, driver);
			action = "INV_ContractDetailsPG [PageTitleLabel]";
			if (INV_ContractDetailsPG.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [SupplierCodeDropDown]";
			if (INV_ContractDetailsPG.verifyPresent_SupplierCodeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [ContractTypeDropDown]";
			if (INV_ContractDetailsPG.verifyPresent_ContractTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [StatusLabel]";
			if (INV_ContractDetailsPG.verifyPresent_StatusLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [EffectiveFromYTextBox]";
			if (INV_ContractDetailsPG.verifyPresent_EffectiveFromYTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [EffectiveFromMTextBox]";
			if (INV_ContractDetailsPG.verifyPresent_EffectiveFromMTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [EffectiveFromDTextBox]";
			if (INV_ContractDetailsPG.verifyPresent_EffectiveFromDTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [EffectiveToYTextBox]";
			if (INV_ContractDetailsPG.verifyPresent_EffectiveToYTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [EffectiveToMTextBox]";
			if (INV_ContractDetailsPG.verifyPresent_EffectiveToMTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [EffectiveToDTextBox]";
			if (INV_ContractDetailsPG.verifyPresent_EffectiveToDTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [ProcurementLeadTimeTextBox]";
			if (INV_ContractDetailsPG.verifyPresent_ProcurementLeadTimeTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [ProcurementLeadTimeUOMDropDown]";
			if (INV_ContractDetailsPG.verifyPresent_ProcurementLeadTimeUOMDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [RemoveFromContractButton]";
			if (INV_ContractDetailsPG.verifyPresent_RemoveFromContractButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [AddHPsButton]";
			if (INV_ContractDetailsPG.verifyPresent_AddHPsButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [CancelProductButton]";
			if (INV_ContractDetailsPG.verifyPresent_CancelProductButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [AddProductButton]";
			if (INV_ContractDetailsPG.verifyPresent_AddProductButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [AmendContractButton]";
			if (INV_ContractDetailsPG.verifyPresent_AmendContractButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [ViewHistoryButton]";
			if (INV_ContractDetailsPG.verifyPresent_ViewHistoryButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [SuspendContractButton]";
			if (INV_ContractDetailsPG.verifyPresent_SuspendContractButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [LandContractButton]";
			if (INV_ContractDetailsPG.verifyPresent_LandContractButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [AddAttachmentsButton]";
			if (INV_ContractDetailsPG.verifyPresent_AddAttachmentsButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [CreateCopyButton]";
			if (INV_ContractDetailsPG.verifyPresent_CreateCopyButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [SaveContractButton]";
			if (INV_ContractDetailsPG.verifyPresent_SaveContractButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ContractDetailsPG [CancelButton]";
			if (INV_ContractDetailsPG.verifyPresent_CancelButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateContractDetailsCancell(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ContractDetailsPG INV_ContractDetailsPG = PageFactory.initElements(driver,	pageObjects.Panorama.INV_ContractDetailsPG.class);
			pageObjects.Panorama.INV_ContractDetailsPG INV_ContractDetailsPG=(pageObjects.Panorama.INV_ContractDetailsPG)BasePage.getWebPage(pageObjects.Panorama.INV_ContractDetailsPG.PAGE, driver);
			action = "Contract Details [Cancel Button]";
			INV_ContractDetailsPG.click_CancelButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
}
