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

	public static void NavigateSearchAddPhysicalInventoryCount(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			NavigatePhysicalInventory(driver, properties, test);

			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
			
			action = "Inventory [Search/Add Physical Inventory Count Navigate]";
			INVPage.click_ManageCountButton(properties);
			// Thread.sleep(Properties.waitShort);

			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_SearchAddPhInCntPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_SearchAddPhInCntPg INV_SearchAddPhInCntPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_SearchAddPhInCntPg.class);
			pageObjects.Panorama.INV_SearchAddPhInCntPg INV_SearchAddPhInCntPg = (pageObjects.Panorama.INV_SearchAddPhInCntPg)BasePage.getWebPage(pageObjects.Panorama.INV_SearchAddPhInCntPg.PAGE, driver);
			action = "INV_SearchAddPhInCntPg [PageTitleLabel]";
			if (INV_SearchAddPhInCntPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			action = "INV_SearchAddPhInCntPg [SearchButton]";
			if (INV_SearchAddPhInCntPg.verifyPresent_SearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			action = "INV_SearchAddPhInCntPg [TableWebElement]";
			if (INV_SearchAddPhInCntPg.verifyPresent_TableWebElement(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			action = "INV_SearchAddPhInCntPg [CreateNewCountButton]";
			if (INV_SearchAddPhInCntPg.verifyPresent_CreateNewCountButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateCreateNewCount(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_SearchAddPhInCntPg INV_SearchAddPhInCntPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_SearchAddPhInCntPg.class);
			pageObjects.Panorama.INV_SearchAddPhInCntPg INV_SearchAddPhInCntPg = (pageObjects.Panorama.INV_SearchAddPhInCntPg)BasePage.getWebPage(pageObjects.Panorama.INV_SearchAddPhInCntPg.PAGE, driver);
			action = "Search/Add Physical Inventory Count [Create/Edit Count Parameters Navigate]";
			INV_SearchAddPhInCntPg.click_CreateNewCountButton(properties);
			// Thread.sleep(Properties.waitShort);

			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_CreateEditCntPrPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_CreateEditCntPrPg INV_CreateEditCntPrPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_CreateEditCntPrPg.class);
			pageObjects.Panorama.INV_CreateEditCntPrPg INV_CreateEditCntPrPg = (pageObjects.Panorama.INV_CreateEditCntPrPg)BasePage.getWebPage(pageObjects.Panorama.INV_CreateEditCntPrPg.PAGE, driver);
			action = "INV_CreateEditCntPrPg [PageTitleLabel]";
			if (INV_CreateEditCntPrPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			action = "INV_CreateEditCntPrPg [CountDateYTextBox]";
			if (INV_CreateEditCntPrPg.verifyPresent_CountDateYTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			action = "INV_CreateEditCntPrPg [CountDateMTextBox]";
			if (INV_CreateEditCntPrPg.verifyPresent_CountDateMTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			action = "INV_CreateEditCntPrPg [CountDateDTextBox]";
			if (INV_CreateEditCntPrPg.verifyPresent_CountDateDTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			action = "INV_CreateEditCntPrPg [HPDropDown]";
			if (INV_CreateEditCntPrPg.verifyPresent_HPDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			action = "INV_CreateEditCntPrPg [CountTypeDropDown]";
			if (INV_CreateEditCntPrPg.verifyPresent_CountTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			action = "INV_CreateEditCntPrPg [SaveButton]";
			if (INV_CreateEditCntPrPg.verifyPresent_SaveButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			action = "INV_CreateEditCntPrPg [AddCatalogueItemsButton]";
			if (INV_CreateEditCntPrPg.verifyPresent_AddCatalogueItemsButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			action = "INV_CreateEditCntPrPg [ShowSelectedParametersButton]";
			if (INV_CreateEditCntPrPg.verifyPresent_ShowSelectedParametersButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateEnterRecountData(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			NavigatePhysicalInventory(driver, properties, test);

			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
			  
			action = "Inventory [Physical Inventory / Recount Data Navigate]";
			INVPage.click_EnterRecountDataButton(properties);
			// Thread.sleep(Properties.waitShort);

			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_PhsInvCntRecountPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_PhsInvCntRecountPg INV_PhsInvCntRecountPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_PhsInvCntRecountPg.class);
			pageObjects.Panorama.INV_PhsInvCntRecountPg INV_PhsInvCntRecountPg = (pageObjects.Panorama.INV_PhsInvCntRecountPg)BasePage.getWebPage(pageObjects.Panorama.INV_PhsInvCntRecountPg.PAGE, driver);
			action = "INV_PhsInvCntRecountPg [PageTitleLabel]";
			if (INV_PhsInvCntRecountPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PhsInvCntRecountPg [CountNumberTextBox]";
			if (INV_PhsInvCntRecountPg.verifyPresent_CountNumberTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PhsInvCntRecountPg [SearchButton]";
			if (INV_PhsInvCntRecountPg.verifyPresent_SearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PhsInvCntRecountPg [ReturnItemTableWebElement]";
			if (INV_PhsInvCntRecountPg.verifyPresent_ReturnItemTableWebElement(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PhsInvCntRecountPg [SaveButton]";
			if (INV_PhsInvCntRecountPg.verifyPresent_SaveButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PhsInvCntRecountPg [CountIsCompleteButton]";
			if (INV_PhsInvCntRecountPg.verifyPresent_CountIsCompleteButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_PhsInvCntRecountPg [CreateVarianceReportButton]";
			if (INV_PhsInvCntRecountPg.verifyPresent_CreateVarianceReportButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateProcessVarianceReport(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			NavigatePhysicalInventory(driver, properties, test);

			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
			
			action = "Inventory [Process Variance Report Navigate]";
			INVPage.click_ProcessVarianceReportButton(properties);
			// Thread.sleep(Properties.waitShort);

			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_RecncVarncPrmPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_RecncVarncPrmPg INV_RecncVarncPrmPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_RecncVarncPrmPg.class);
			pageObjects.Panorama.INV_RecncVarncPrmPg INV_RecncVarncPrmPg = (pageObjects.Panorama.INV_RecncVarncPrmPg)BasePage.getWebPage(pageObjects.Panorama.INV_RecncVarncPrmPg.PAGE, driver);
			action = "INV_RecncVarncPrmPg [PageTitleLabel]";
			if (INV_RecncVarncPrmPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RecncVarncPrmPg [CountNumberTextBox]";
			if (INV_RecncVarncPrmPg.verifyPresent_CountNumberTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RecncVarncPrmPg [RetrieveCountButton]";
			if (INV_RecncVarncPrmPg.verifyPresent_RetrieveCountButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RecncVarncPrmPg [SortSequenceDropDown]";
			if (INV_RecncVarncPrmPg.verifyPresent_SortSequenceDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RecncVarncPrmPg [CreateVarianceReportButton]";
			if (INV_RecncVarncPrmPg.verifyPresent_CreateVarianceReportButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_RecncVarncPrmPg [RecountButton]";
			if (INV_RecncVarncPrmPg.verifyPresent_RecountButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	private static void NavigatePhysicalInventory(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
			
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);

			if (INVPage.verifyPresent_InventoryMaintenanceButton(driver, properties) != null) {
				action = "Inventory [Inventory Maintenance]";
				INVPage.click_InventoryMaintenanceButton(properties);
				test.pass(action + " - clicked");
			}

			if (INVPage.verifyPresent_PhysicalInventoryButton(driver, properties) != null) {
				action = "Inventory [Physical Inventory]";
				INVPage.click_PhysicalInventoryButton(properties);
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
