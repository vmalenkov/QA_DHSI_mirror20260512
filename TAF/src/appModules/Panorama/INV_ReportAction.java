package appModules.Panorama;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

public class INV_ReportAction extends BaseAction {

	public static void NavigateReports(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INVPage INVPage = (pageObjects.Panorama.INVPage) BasePage
					.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(properties.waitShort,
			// TimeUnit.MILLISECONDS);
			driver.manage().timeouts().implicitlyWait(Duration.ofMillis(properties.waitShort));

			WebElement Reports31Button = INVPage.verifyPresent_Reports31Button(driver, properties);
			if (Reports31Button != null) {
				if (!Reports31Button.isDisplayed() || !Reports31Button.isEnabled()) {
					action = "Leftside Menue [ReportingAndAnalysis 3.1 Link]";
					INVPage.click_ReportingAndAnalysis31Button_JavascriptExecutor(driver, properties);// .click_ReportingAndAnalysis31Button();
					test.pass(action + " - clicked");
				}
				action = "Leftside Menue [Reports 3.1 Link]";
				INVPage.click_Reports31Button_JavascriptExecutor(driver, properties);// .click_Reports31Button();
				test.pass(action + " - clicked");
				return;
			}

			if (INVPage.verifyPresent_ReportingAndAnalysisButton(driver, properties) != null) {
				action = "Leftside Menue [Reporting & Analysis Link]";
				INVPage.click_ReportingAndAnalysisButton_JavascriptExecutor(driver, properties);// .click_ReportingAndAnalysisButton();
				test.pass(action + " - clicked");
			}

			if (INVPage.verifyPresent_ReportsButton(driver, properties) != null) {
				action = "Leftside Menue [Reports Link]";
				INVPage.click_ReportsButton_JavascriptExecutor(driver, properties);// .click_ReportsButton();
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
			driver.manage().timeouts().implicitlyWait(Duration.ofMillis(properties.waitImplicit));
		}
	}

	public static void ValidateINV_ReportsPg(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";
		// boolean isPass = true;
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg = (pageObjects.Panorama.INV_ReportsPg) BasePage
					.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

//			action = "Reports [Validate Page]";
//			INV_ReportsPg.ValidatePage(driver, test, properties);
//			test.pass(action + " - selected");
//			

			action = "INV_ReportsPg [PageTitleLabel]";
			if (INV_ReportsPg.verifyPresent_PageTitleLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportsPg [InventorySectionLabel]";
			if (INV_ReportsPg.verifyPresent_InventorySectionLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			action = "INV_ReportsPg [InventoryReportsButton]";
			if (INV_ReportsPg.verifyPresent_InventoryReportsButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateInventoryReports(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg = (pageObjects.Panorama.INV_ReportsPg) BasePage
					.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);
			action = "Reports [Inventory Reports Navigate]";
			INV_ReportsPg.click_InventoryReportsButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
}
