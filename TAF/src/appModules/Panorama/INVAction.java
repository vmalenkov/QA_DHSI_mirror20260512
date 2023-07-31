package appModules.Panorama;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

public class INVAction extends BaseAction {

	public static void ValidateINVPage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INVPage INVPage = (pageObjects.Panorama.INVPage) BasePage
					.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);

			action = "INVPage [InventoryMaintenanceAllButton]";
			if (INVPage.verifyPresent_InventoryMaintenanceAllButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVPage [InventoryReplenishmentAllButton]";
			if (INVPage.verifyPresent_InventoryReplenishmentAllButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVPage [InventorySetupAllButton]";
			if (INVPage.verifyPresent_InventorySetupAllButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INVPage [ReportingAndAnalysisAllButton]";
			if (INVPage.verifyPresent_ReportingAndAnalysisAllButton(driver, properties) != null) {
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
}
