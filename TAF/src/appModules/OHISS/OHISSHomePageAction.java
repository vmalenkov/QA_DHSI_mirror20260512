package appModules.OHISS;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

public class OHISSHomePageAction extends BaseAction {

	public static void ValidateOHISSHomePage(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		
		try {
			pageObjects.OHISS.OHISSHomePage OHISSHomePage = (pageObjects.OHISS.OHISSHomePage) BasePage
					.getWebPage(pageObjects.OHISS.OHISSHomePage.PAGE, driver);

			action = "OHISSHomePage [TitleLabel]";
			if (OHISSHomePage.verifyPresent_TitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
}
