package appModules.OHISS;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

public class SelectPHUOfficePgAction extends BaseAction {

	public static void ValidateSelectPHUOfficePg(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		
		try {
			pageObjects.OHISS.SelectPHUOfficePg SelectPHUOfficePg = (pageObjects.OHISS.SelectPHUOfficePg) BasePage
					.getWebPage(pageObjects.OHISS.SelectPHUOfficePg.PAGE, driver);

			action = "SelectPHUOfficePg [phuSelectDropDown]";
			if (SelectPHUOfficePg.verifyPresent_phuSelectDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectPHUOfficePg [GoButton]";
			if (SelectPHUOfficePg.verifyPresent_GoButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void Select_PHUOffice(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.OHISS.SelectPHUOfficePg SelectPHUOfficePg=(pageObjects.OHISS.SelectPHUOfficePg)BasePage.getWebPage(pageObjects.OHISS.SelectPHUOfficePg.PAGE, driver);

			action = "Select PHU Office [" + inputdata + "]";
			SelectPHUOfficePg.select_phuSelectDropDown(inputdata, properties);
			
			action = "Click Go button";
			SelectPHUOfficePg.click_GoButton(properties);						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
}
