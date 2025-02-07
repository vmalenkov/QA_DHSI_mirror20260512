package appModules.OHISS;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

public class AcceptableUsePolicyPgAction extends BaseAction {

	public static void ValidateAcceptableUsePolicyPg(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		
		try {
			pageObjects.OHISS.AcceptableUsePolicyPg AcceptableUsePolicyPg = (pageObjects.OHISS.AcceptableUsePolicyPg) BasePage
					.getWebPage(pageObjects.OHISS.AcceptableUsePolicyPg.PAGE, driver);

			action = "AcceptableUsePolicyPg [AcceptButton]";
			if (AcceptableUsePolicyPg.verifyPresent_AcceptButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void Accept(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.OHISS.AcceptableUsePolicyPg AcceptableUsePolicyPg = (pageObjects.OHISS.AcceptableUsePolicyPg) BasePage
					.getWebPage(pageObjects.OHISS.AcceptableUsePolicyPg.PAGE, driver);

			action = "Click Accept button";
			AcceptableUsePolicyPg.click_AcceptButton(properties);						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
}
