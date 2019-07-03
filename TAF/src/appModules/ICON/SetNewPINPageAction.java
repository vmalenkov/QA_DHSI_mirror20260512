package appModules.ICON;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;

import ae.common.data.Client;
import pageObjects.BasePage;
import testCases.ICON.WelcomePage;
import utility.Properties;

public class SetNewPINPageAction {

	public static void validateSetNewPINPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try {
				
			pageObjects.ICON.PINResetPage PINResetPage=(pageObjects.ICON.PINResetPage)BasePage.getWebPage(pageObjects.ICON.PINResetPage.PAGE, driver);
			Thread.sleep(properties.waitLong);
			action = "PIN Reset Page - [Verify PIN Reset page loaded]";
			if(PINResetPage.verifyPresent_PINResetLabel(driver, properties)!= null){
				if(PINResetPage.getText_PINResetLabel().contains(PINResetPage.defaultvalue_PINResetLabel()));
				test.pass(action + " - verified");
			}else{
				test.fail(action + " - not present");
			}
			
			action = "PIN Reset Page - [OIID Textbox]";
			if (PINResetPage.verifyPresent_PatientOIIDTextBox(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "PIN Reset Page - [OIID Belongs To Me button]";
			if (PINResetPage.verifyPresent_BelongsToMeButton(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "PIN Reset Page - [OIID Belongs To Dependant button]";
			if (PINResetPage.verifyPresent_BelongsToDependantButton(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "PIN Reset Page - [Set PIN Textbox]";
			if (PINResetPage.verifyPresent_SetPINTextBox(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "PIN Reset Page - [Confirm PIN Textbox]";
			if (PINResetPage.verifyPresent_ConfirmPINTextBox(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "PIN Reset Page - [Reset PIN button]";
			if (PINResetPage.verifyPresent_ResetPINButton(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
		
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SetNewPIN(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try {
				
			pageObjects.ICON.PINResetPage PINResetPage=(pageObjects.ICON.PINResetPage)BasePage.getWebPage(pageObjects.ICON.PINResetPage.PAGE, driver);
			
			action = "ICON [SetNewPINPage - Enter OIID]";
			if (!Client.OIID.equalsIgnoreCase("NA")) {
				PINResetPage.fill_PatientOIIDTextBox(Client.OIID, 100);
				test.pass(action + " - entered");
			} else {
				test.fail(action + " - OIID missing");
			}
			
			action = "ICON [SetNewPINPage - Select Belongs To Me]";
			if (PINResetPage.verifyPresent_BelongsToMeButton(driver, properties) != null) {
				PINResetPage.click_BelongsToMeButton(properties);
				test.pass(action + " - selected");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "ICON [SetNewPINPage - Enter New PIN]";
			if (!Client.PIN.equalsIgnoreCase("NA")) {
				PINResetPage.fill_SetPINTextBox(Client.PIN, 100);
				test.pass(action + " - entered");
			} else {
				test.fail(action + " - PIN missing");
			}
			
			action = "ICON [SetNewPINPage - Confirm New PIN]";
			if (!Client.PIN.equalsIgnoreCase("NA")) {
				PINResetPage.fill_ConfirmPINTextBox(Client.PIN, 100);
				test.pass(action + " - entered");
			} else {
				test.fail(action + " - PIN missing");
			}
		
			action = "ICON [SetNewPINPage - Click Reset PIN button]";
			if (PINResetPage.verifyPresent_ResetPINButton(driver, properties) != null) {
				PINResetPage.click_ResetPINButton(properties);
				test.pass(action + " - clicked");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "ICON [SetNewPINPage - Verify PIN Reset confrimation]";
			if(PINResetPage.verifyPresent_NotificationHeaderLabel(driver, properties)!= null){
				if(PINResetPage.getText_NotificationHeaderLabel().contains(PINResetPage.defaultvalue_NotificationHeaderLabel()));
				test.pass(action + " - verified");
			}else{
				test.fail(action + " - not present");
			}
			
			action = "ICON [SetNewPINPage - Click OK button]";
			if (PINResetPage.verifyPresent_NotificationOKButton(driver, properties) != null) {
				PINResetPage.click_NotificationOKButton(properties);
				test.pass(action + " - clicked");
			} else {
				test.fail(action + " - missing");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	

}
