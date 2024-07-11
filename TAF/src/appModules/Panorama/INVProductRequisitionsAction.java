package appModules.Panorama;

import java.util.concurrent.TimeUnit;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

public class INVProductRequisitionsAction extends BaseAction {

	public static void NavigateProductRequisitions(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		try {
			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
			
			driver.manage().timeouts().implicitlyWait(properties.waitShort, TimeUnit.MILLISECONDS);

			if (INVPage.verifyPresent_InventoryReplenishmentButton(driver, properties) != null) {
				action = "Inventory [Inventory Replenishmentp]";
				INVPage.click_InventoryReplenishmentButton(properties);
				test.pass(action + " - clicked");
			}

			if (INVPage.verifyPresent_ProductRequisitionsButton(driver, properties) != null) {
				action = "Inventory [Product Delivery Request]";
				INVPage.click_ProductRequisitionsButton(properties);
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
