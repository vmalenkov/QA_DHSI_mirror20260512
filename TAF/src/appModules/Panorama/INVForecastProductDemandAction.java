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
	public static void ValidateINVFrcstPrdDemandPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INVFrcstPrdDemandPg INVFrcstPrdDemandPg = PageFactory.initElements(driver,	pageObjects.Panorama.INVFrcstPrdDemandPg.class);
			pageObjects.Panorama.INVFrcstPrdDemandPg INVFrcstPrdDemandPg=(pageObjects.Panorama.INVFrcstPrdDemandPg)BasePage.getWebPage(pageObjects.Panorama.INVFrcstPrdDemandPg.PAGE, driver);
			action = "INVFrcstPrdDemandPg [PageTitleLabel]";
			if (INVFrcstPrdDemandPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [ApplyBaselineAdjustmentandConstraintFactorsforDropDown]";
			if (INVFrcstPrdDemandPg.verifyPresent_ApplyBaselineAdjustmentandConstraintFactorsforDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [StartPeriodLabel]";
			if (INVFrcstPrdDemandPg.verifyPresent_StartPeriodLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [EndPeriodLabel]";
			if (INVFrcstPrdDemandPg.verifyPresent_EndPeriodLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [HPCodeLabel]";
			if (INVFrcstPrdDemandPg.verifyPresent_HPCodeLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [CICodeLabel]";
			if (INVFrcstPrdDemandPg.verifyPresent_CICodeLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [ProductAlternateIDLabel]";
			if (INVFrcstPrdDemandPg.verifyPresent_ProductAlternateIDLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [CINameLabel]";
			if (INVFrcstPrdDemandPg.verifyPresent_CINameLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [CalculateButton]";
			if (INVFrcstPrdDemandPg.verifyPresent_CalculateButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [BaselineAdjustmentA1TextBox]";
			if (INVFrcstPrdDemandPg.verifyPresent_BaselineAdjustmentA1TextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [ApplyFactorstoallProductsinthegroupButton]";
			if (INVFrcstPrdDemandPg.verifyPresent_ApplyFactorstoallProductsinthegroupButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [SaveButton]";
			if (INVFrcstPrdDemandPg.verifyPresent_SaveButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [DisplayPreviousButton]";
			if (INVFrcstPrdDemandPg.verifyPresent_DisplayPreviousButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [DisplayNextButton]";
			if (INVFrcstPrdDemandPg.verifyPresent_DisplayNextButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [CancelButton]";
			if (INVFrcstPrdDemandPg.verifyPresent_CancelButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVFrcstPrdDemandPg [PrintButton]";
			if (INVFrcstPrdDemandPg.verifyPresent_PrintButton(driver, properties) != null) {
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

	public static void ValidateINVSrchFrcstPrdDmndPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg = PageFactory.initElements(driver,	pageObjects.Panorama.INVSrchFrcstPrdDmndPg.class);
			pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg=(pageObjects.Panorama.INVSrchFrcstPrdDmndPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchFrcstPrdDmndPg.PAGE, driver);
			action = "INVSrchFrcstPrdDmndPg [PageTitleLabel]";
			if (INVSrchFrcstPrdDmndPg.verifyPresent_PageTitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchFrcstPrdDmndPg [StartYearDropDown]";
			if (INVSrchFrcstPrdDmndPg.verifyPresent_StartYearDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchFrcstPrdDmndPg [StartPeriodDropDown]";
			if (INVSrchFrcstPrdDmndPg.verifyPresent_StartPeriodDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchFrcstPrdDmndPg [EndYearDropDown]";
			if (INVSrchFrcstPrdDmndPg.verifyPresent_EndYearDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchFrcstPrdDmndPg [EndPeriodDropDown]";
			if (INVSrchFrcstPrdDmndPg.verifyPresent_EndPeriodDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchFrcstPrdDmndPg [SearchHPButton]";
			if (INVSrchFrcstPrdDmndPg.verifyPresent_SearchHPButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchFrcstPrdDmndPg [Level2RadioButton]";
			if (INVSrchFrcstPrdDmndPg.verifyPresent_Level2RadioButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchFrcstPrdDmndPg [Level5RadioButton]";
			if (INVSrchFrcstPrdDmndPg.verifyPresent_Level5RadioButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchFrcstPrdDmndPg [SearchCIButton]";
			if (INVSrchFrcstPrdDmndPg.verifyPresent_SearchCIButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVSrchFrcstPrdDmndPg [ShowDemandForecastButton]";
			if (INVSrchFrcstPrdDmndPg.verifyPresent_ShowDemandForecastButton(driver, properties) != null) {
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

	public static void NavigateForecastProductDemand(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		try {
			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);

			driver.manage().timeouts().implicitlyWait(properties.waitShort, TimeUnit.MILLISECONDS);

			if (INVPage.verifyPresent_InventoryReplenishmentButton(driver, properties) != null) {
				action = "Inventory [Inventory Replenishment]";
				INVPage.click_InventoryReplenishmentButton(properties);
				test.pass(action + " - clicked");
			}

			action = "Inventory [Forecast Product Demand]";
			INVPage.click_ForecastProductDemandButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}

	public static void NavigateSearchHoldingPoint(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg = PageFactory.initElements(driver,	pageObjects.Panorama.INVSrchFrcstPrdDmndPg.class);
			pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg=(pageObjects.Panorama.INVSrchFrcstPrdDmndPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchFrcstPrdDmndPg.PAGE, driver);
			action = "Demand Forecasting Search [HP Search]";
			INVSrchFrcstPrdDmndPg.click_SearchHPButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateSearchCatalogue(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg = PageFactory.initElements(driver,	pageObjects.Panorama.INVSrchFrcstPrdDmndPg.class);
			pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg=(pageObjects.Panorama.INVSrchFrcstPrdDmndPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchFrcstPrdDmndPg.PAGE, driver);
			action = "Demand Forecasting Search [CI Search]";
			INVSrchFrcstPrdDmndPg.click_SearchCIButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectLevel2(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg = PageFactory.initElements(driver,	pageObjects.Panorama.INVSrchFrcstPrdDmndPg.class);
			pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg=(pageObjects.Panorama.INVSrchFrcstPrdDmndPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchFrcstPrdDmndPg.PAGE, driver);
			action = "Demand Forecasting Search [Level2]";
			INVSrchFrcstPrdDmndPg.select_Level2RadioButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectLevel5(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg = PageFactory.initElements(driver,	pageObjects.Panorama.INVSrchFrcstPrdDmndPg.class);
			pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg=(pageObjects.Panorama.INVSrchFrcstPrdDmndPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchFrcstPrdDmndPg.PAGE, driver);
			action = "Demand Forecasting Search [Level5]";
			INVSrchFrcstPrdDmndPg.select_Level5RadioButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectStartYear(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg = PageFactory.initElements(driver,	pageObjects.Panorama.INVSrchFrcstPrdDmndPg.class);
			pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg=(pageObjects.Panorama.INVSrchFrcstPrdDmndPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchFrcstPrdDmndPg.PAGE, driver);
			action = "Demand Forecasting Search [StartYear]";
			INVSrchFrcstPrdDmndPg.select_StartYearDropDown(inputdata, properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectStartPeriod(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg = PageFactory.initElements(driver,	pageObjects.Panorama.INVSrchFrcstPrdDmndPg.class);
			pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg=(pageObjects.Panorama.INVSrchFrcstPrdDmndPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchFrcstPrdDmndPg.PAGE, driver);
			action = "Demand Forecasting Search [StartPeriod]";
			INVSrchFrcstPrdDmndPg.select_StartPeriodDropDown(inputdata, properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectEndYear(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg = PageFactory.initElements(driver,	pageObjects.Panorama.INVSrchFrcstPrdDmndPg.class);
			pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg=(pageObjects.Panorama.INVSrchFrcstPrdDmndPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchFrcstPrdDmndPg.PAGE, driver);
			action = "Demand Forecasting Search [EndYear]";
			INVSrchFrcstPrdDmndPg.select_EndYearDropDown(inputdata, properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectEndPeriod(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg = PageFactory.initElements(driver,	pageObjects.Panorama.INVSrchFrcstPrdDmndPg.class);
			pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg=(pageObjects.Panorama.INVSrchFrcstPrdDmndPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchFrcstPrdDmndPg.PAGE, driver);
			action = "Demand Forecasting Search [EndPeriod]";
			INVSrchFrcstPrdDmndPg.select_EndPeriodDropDown(inputdata, properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateShowDemandForecast(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg = PageFactory.initElements(driver,	pageObjects.Panorama.INVSrchFrcstPrdDmndPg.class);
			pageObjects.Panorama.INVSrchFrcstPrdDmndPg INVSrchFrcstPrdDmndPg=(pageObjects.Panorama.INVSrchFrcstPrdDmndPg)BasePage.getWebPage(pageObjects.Panorama.INVSrchFrcstPrdDmndPg.PAGE, driver);
			action = "Demand Forecasting Search [Show Demand Forecast Button]";
			INVSrchFrcstPrdDmndPg.click_ShowDemandForecastButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

}
