package appModules.Legacy;

import org.openqa.selenium.WebDriver;

import pageObjects.Legacy.AlertsPage;

public class AlertsPageAction {

	public static void ClickAlertButton(WebDriver driver) {
		AlertsPage.AlertButton(driver).click();
		
	}
}
