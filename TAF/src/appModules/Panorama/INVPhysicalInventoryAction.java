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

public class INVPhysicalInventoryAction extends BaseAction {

	public static void NavigateSearchAddPhysicalInventoryCount(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			NavigatePhysicalInventory(driver, test);

			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
			
			action = "Inventory [Search/Add Physical Inventory Count Navigate]";
			INVPage.click_ManageCountButton();
			// Thread.sleep(Properties.waitShort);

			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_SearchAddPhInCntPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_SearchAddPhInCntPg INV_SearchAddPhInCntPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SearchAddPhInCntPg.class);

			action = "INV_SearchAddPhInCntPg [PageTitleLabel]";
			if (INV_SearchAddPhInCntPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			action = "INV_SearchAddPhInCntPg [SearchButton]";
			if (INV_SearchAddPhInCntPg.verifyPresent_SearchButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			action = "INV_SearchAddPhInCntPg [TableWebElement]";
			if (INV_SearchAddPhInCntPg.verifyPresent_TableWebElement() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			action = "INV_SearchAddPhInCntPg [CreateNewCountButton]";
			if (INV_SearchAddPhInCntPg.verifyPresent_CreateNewCountButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateCreateNewCount(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INV_SearchAddPhInCntPg INV_SearchAddPhInCntPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_SearchAddPhInCntPg.class);

			action = "Search/Add Physical Inventory Count [Create/Edit Count Parameters Navigate]";
			INV_SearchAddPhInCntPg.click_CreateNewCountButton();
			// Thread.sleep(Properties.waitShort);

			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_CreateEditCntPrPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_CreateEditCntPrPg INV_CreateEditCntPrPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_CreateEditCntPrPg.class);

			action = "INV_CreateEditCntPrPg [PageTitleLabel]";
			if (INV_CreateEditCntPrPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			action = "INV_CreateEditCntPrPg [CountDateYTextBox]";
			if (INV_CreateEditCntPrPg.verifyPresent_CountDateYTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			action = "INV_CreateEditCntPrPg [CountDateMTextBox]";
			if (INV_CreateEditCntPrPg.verifyPresent_CountDateMTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			action = "INV_CreateEditCntPrPg [CountDateDTextBox]";
			if (INV_CreateEditCntPrPg.verifyPresent_CountDateDTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			action = "INV_CreateEditCntPrPg [HPDropDown]";
			if (INV_CreateEditCntPrPg.verifyPresent_HPDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			action = "INV_CreateEditCntPrPg [CountTypeDropDown]";
			if (INV_CreateEditCntPrPg.verifyPresent_CountTypeDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			action = "INV_CreateEditCntPrPg [SaveButton]";
			if (INV_CreateEditCntPrPg.verifyPresent_SaveButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			action = "INV_CreateEditCntPrPg [AddCatalogueItemsButton]";
			if (INV_CreateEditCntPrPg.verifyPresent_AddCatalogueItemsButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			action = "INV_CreateEditCntPrPg [ShowSelectedParametersButton]";
			if (INV_CreateEditCntPrPg.verifyPresent_ShowSelectedParametersButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateEnterRecountData(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			NavigatePhysicalInventory(driver, test);

			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
			  
			action = "Inventory [Physical Inventory / Recount Data Navigate]";
			INVPage.click_EnterRecountDataButton();
			// Thread.sleep(Properties.waitShort);

			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_PhsInvCntRecountPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_PhsInvCntRecountPg INV_PhsInvCntRecountPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_PhsInvCntRecountPg.class);

			action = "INV_PhsInvCntRecountPg [PageTitleLabel]";
			if (INV_PhsInvCntRecountPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PhsInvCntRecountPg [CountNumberTextBox]";
			if (INV_PhsInvCntRecountPg.verifyPresent_CountNumberTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PhsInvCntRecountPg [SearchButton]";
			if (INV_PhsInvCntRecountPg.verifyPresent_SearchButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PhsInvCntRecountPg [ReturnItemTableWebElement]";
			if (INV_PhsInvCntRecountPg.verifyPresent_ReturnItemTableWebElement() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PhsInvCntRecountPg [SaveButton]";
			if (INV_PhsInvCntRecountPg.verifyPresent_SaveButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PhsInvCntRecountPg [CountIsCompleteButton]";
			if (INV_PhsInvCntRecountPg.verifyPresent_CountIsCompleteButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PhsInvCntRecountPg [CreateVarianceReportButton]";
			if (INV_PhsInvCntRecountPg.verifyPresent_CreateVarianceReportButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateProcessVarianceReport(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			NavigatePhysicalInventory(driver, test);

			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
			
			action = "Inventory [Process Variance Report Navigate]";
			INVPage.click_ProcessVarianceReportButton();
			// Thread.sleep(Properties.waitShort);

			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_RecncVarncPrmPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_RecncVarncPrmPg INV_RecncVarncPrmPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_RecncVarncPrmPg.class);

			action = "INV_RecncVarncPrmPg [PageTitleLabel]";
			if (INV_RecncVarncPrmPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RecncVarncPrmPg [CountNumberTextBox]";
			if (INV_RecncVarncPrmPg.verifyPresent_CountNumberTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RecncVarncPrmPg [RetrieveCountButton]";
			if (INV_RecncVarncPrmPg.verifyPresent_RetrieveCountButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RecncVarncPrmPg [SortSequenceDropDown]";
			if (INV_RecncVarncPrmPg.verifyPresent_SortSequenceDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RecncVarncPrmPg [CreateVarianceReportButton]";
			if (INV_RecncVarncPrmPg.verifyPresent_CreateVarianceReportButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RecncVarncPrmPg [RecountButton]";
			if (INV_RecncVarncPrmPg.verifyPresent_RecountButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	private static void NavigatePhysicalInventory(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {
			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
			
			driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);

			if (INVPage.verifyPresent_InventoryMaintenanceButton() != null) {
				action = "Inventory [Inventory Maintenance]";
				INVPage.click_InventoryMaintenanceButton();
				test.pass(action + " - clicked");
			}

			if (INVPage.verifyPresent_PhysicalInventoryButton() != null) {
				action = "Inventory [Physical Inventory]";
				INVPage.click_PhysicalInventoryButton();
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
