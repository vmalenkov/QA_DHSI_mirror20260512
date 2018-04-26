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

public class INVForecastProductDemandAction extends BaseAction {
	public static void ValidateINVFrcstPrdDemandPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INVFrcstPrdDemandPg INVFrcstPrdDemandPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVFrcstPrdDemandPg.class);

			action = "INVFrcstPrdDemandPg [PageTitleLabel]";
			if (INVFrcstPrdDemandPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [ApplyBaselineAdjustmentandConstraintFactorsforDropDown]";
			if (INVFrcstPrdDemandPg.verifyPresent_ApplyBaselineAdjustmentandConstraintFactorsforDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [StartPeriodLabel]";
			if (INVFrcstPrdDemandPg.verifyPresent_StartPeriodLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [EndPeriodLabel]";
			if (INVFrcstPrdDemandPg.verifyPresent_EndPeriodLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [HPCodeLabel]";
			if (INVFrcstPrdDemandPg.verifyPresent_HPCodeLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [CICodeLabel]";
			if (INVFrcstPrdDemandPg.verifyPresent_CICodeLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [ProductAlternateIDLabel]";
			if (INVFrcstPrdDemandPg.verifyPresent_ProductAlternateIDLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [CINameLabel]";
			if (INVFrcstPrdDemandPg.verifyPresent_CINameLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [CalculateButton]";
			if (INVFrcstPrdDemandPg.verifyPresent_CalculateButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [BaselineAdjustmentA1TextBox]";
			if (INVFrcstPrdDemandPg.verifyPresent_BaselineAdjustmentA1TextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [ApplyFactorstoallProductsinthegroupButton]";
			if (INVFrcstPrdDemandPg.verifyPresent_ApplyFactorstoallProductsinthegroupButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [SaveButton]";
			if (INVFrcstPrdDemandPg.verifyPresent_SaveButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [DisplayPreviousButton]";
			if (INVFrcstPrdDemandPg.verifyPresent_DisplayPreviousButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [DisplayNextButton]";
			if (INVFrcstPrdDemandPg.verifyPresent_DisplayNextButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [CancelButton]";
			if (INVFrcstPrdDemandPg.verifyPresent_CancelButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [PrintButton]";
			if (INVFrcstPrdDemandPg.verifyPresent_PrintButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			if (test.getStatus() != Status.PASS) {
				BaseAction.takeScreenShot(action, test, driver, reportFolder);
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINVSrchFrcstPrdDmndPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchFrcstPrdDmndPg.class);

			action = "INVSrchFrcstPrdDmndPg [PageTitleLabel]";
			if (INVSrchFrcstPrdDmndPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchFrcstPrdDmndPg [StartYearDropDown]";
			if (INVSrchFrcstPrdDmndPg.verifyPresent_StartYearDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchFrcstPrdDmndPg [StartPeriodDropDown]";
			if (INVSrchFrcstPrdDmndPg.verifyPresent_StartPeriodDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchFrcstPrdDmndPg [EndYearDropDown]";
			if (INVSrchFrcstPrdDmndPg.verifyPresent_EndYearDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchFrcstPrdDmndPg [EndPeriodDropDown]";
			if (INVSrchFrcstPrdDmndPg.verifyPresent_EndPeriodDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchFrcstPrdDmndPg [SearchHPButton]";
			if (INVSrchFrcstPrdDmndPg.verifyPresent_SearchHPButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchFrcstPrdDmndPg [Level2RadioButton]";
			if (INVSrchFrcstPrdDmndPg.verifyPresent_Level2RadioButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchFrcstPrdDmndPg [Level5RadioButton]";
			if (INVSrchFrcstPrdDmndPg.verifyPresent_Level5RadioButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchFrcstPrdDmndPg [SearchCIButton]";
			if (INVSrchFrcstPrdDmndPg.verifyPresent_SearchCIButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchFrcstPrdDmndPg [ShowDemandForecastButton]";
			if (INVSrchFrcstPrdDmndPg.verifyPresent_ShowDemandForecastButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			if (test.getStatus() != Status.PASS) {
				BaseAction.takeScreenShot(action, test, driver, reportFolder);
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateForecastProductDemand(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		try {
			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);

			driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);

			if (INVPage.verifyPresent_InventoryReplenishmentButton() != null) {
				action = "Inventory [Inventory Replenishment]";
				INVPage.click_InventoryReplenishmentButton();
				test.pass(action + " - clicked");
			}

			action = "Inventory [Forecast Product Demand]";
			INVPage.click_ForecastProductDemandButton();
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}

	public static void NavigateSearchHoldingPoint(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchFrcstPrdDmndPg.class);

			action = "Demand Forecasting Search [HP Search]";
			INVSrchFrcstPrdDmndPg.click_SearchHPButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateSearchCatalogue(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchFrcstPrdDmndPg.class);

			action = "Demand Forecasting Search [CI Search]";
			INVSrchFrcstPrdDmndPg.click_SearchCIButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectLevel2(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchFrcstPrdDmndPg.class);

			action = "Demand Forecasting Search [Level2]";
			INVSrchFrcstPrdDmndPg.select_Level2RadioButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectLevel5(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchFrcstPrdDmndPg.class);

			action = "Demand Forecasting Search [Level5]";
			INVSrchFrcstPrdDmndPg.select_Level5RadioButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectStartYear(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchFrcstPrdDmndPg.class);

			action = "Demand Forecasting Search [StartYear]";
			INVSrchFrcstPrdDmndPg.select_StartYearDropDown(inputdata);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectStartPeriod(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchFrcstPrdDmndPg.class);

			action = "Demand Forecasting Search [StartPeriod]";
			INVSrchFrcstPrdDmndPg.select_StartPeriodDropDown(inputdata);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectEndYear(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchFrcstPrdDmndPg.class);

			action = "Demand Forecasting Search [EndYear]";
			INVSrchFrcstPrdDmndPg.select_EndYearDropDown(inputdata);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectEndPeriod(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchFrcstPrdDmndPg.class);

			action = "Demand Forecasting Search [EndPeriod]";
			INVSrchFrcstPrdDmndPg.select_EndPeriodDropDown(inputdata);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateShowDemandForecast(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INVSrchFrcstPrdDmndPg.class);

			action = "Demand Forecasting Search [Show Demand Forecast Button]";
			INVSrchFrcstPrdDmndPg.click_ShowDemandForecastButton();
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

}
