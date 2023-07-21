package appModules.Panorama;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

public class INVAction extends BaseAction{	

	public static void ValidateINVPage(WebDriver driver,ExtentTest test,Properties properties) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
		pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);

		action = "INVPage [InventoryMaintenanceButton]";
		if(INVPage.verifyPresent_InventoryMaintenanceButton(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "INVPage [InventoryReplenishmentButton]";
		if(INVPage.verifyPresent_InventoryReplenishmentButton(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "INVPage [InventorySetupButton]";
		if(INVPage.verifyPresent_InventorySetupButton(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "INVPage [ReportingAndAnalysisButton]";
		if(INVPage.verifyPresent_ReportingAndAnalysisButton(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}


		if (test.getStatus() != Status.PASS) {
		BaseAction.takeScreenShot(action, test, driver, reportFolder);
		}
		}catch (Exception e){
		test.fail(action + " - failed");
		throw e;
		}
		}
}
