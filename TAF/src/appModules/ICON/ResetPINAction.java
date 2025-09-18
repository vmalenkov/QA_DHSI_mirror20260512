package appModules.ICON;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentTest;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class ResetPINAction extends BaseAction{

	public static void navigateToWebmail(WebDriver driver, Properties properties, ExtentTest test, String URL) throws Exception {
		String action = "";
		try {
			pageObjects.ICON.WebmailLoginPage LoginPage=(pageObjects.ICON.WebmailLoginPage)BasePage.getWebPage(pageObjects.ICON.WebmailLoginPage.PAGE, driver);

			action = "ICON [Webmail Login Screen]";	
			driver.navigate().to(URL);
			Thread.sleep(properties.waitShort);
			if(LoginPage.verifyPresent_SignInMainButton(driver, properties)!= null){	
				test.pass(action + " - navigated [" + URL + "]");
				LoginPage.click_SignInMainButton(properties);
				
			}else{
				test.fail(action + " - cannot navigate [" + URL + "]");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void validateLoginPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.ICON.WebmailLoginPage LoginPage=(pageObjects.ICON.WebmailLoginPage)BasePage.getWebPage(pageObjects.ICON.WebmailLoginPage.PAGE, driver);

			Util.getTabFocus(driver,"Sign in to Outlook");
				        
			action = "ICON [Webmail Login Page - Username]";
			if(LoginPage.verifyPresent_UsernameTextBox(driver, properties)!= null){	
				test.pass(action + " - present");
			}else{
				test.fail(action + " - missing");
			}
			
		/*	action = "ICON [Webmail Login Page - Password]";
			if(LoginPage.verifyPresent_PasswordTextBox(driver, properties)!= null){	
				test.pass(action + " - present");
			}else{
				test.fail(action + " - missing");
			}
			
			action = "ICON [Webmail Login Page - Sign In Button]";
			if(LoginPage.verifyPresent_SignInButton(driver, properties)!= null){	
				test.pass(action + " - present");
			}else{
				test.fail(action + " - missing");
			} */
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void navigateToEmails(WebDriver driver, Properties properties, ExtentTest test, String username, String password) throws Exception{
		String action = "";
		try {
			pageObjects.ICON.WebmailLoginPage LoginPage=(pageObjects.ICON.WebmailLoginPage)BasePage.getWebPage(pageObjects.ICON.WebmailLoginPage.PAGE, driver);
	
			action = "Webmail Login Page - [Enter Username]";
			LoginPage.fill_UsernameTextBox(username, properties.waitShort);
			if (LoginPage.verifyAttribute_UsernameTextBox("value", username)) {
				test.pass(action + " - filled [" + username + "]");
			}else {
				test.fail(action + " - not filled [" + username + "] is" + 
						  " [" + LoginPage.getElement_UsernameTextBox(driver, properties).getAttribute("value") + "]");
			}
			
			action = "Webmail Login Page - [Click Next Button]";
			LoginPage.click_NextButton(properties);
			test.pass(action + " - clicked");
			
			action = "Webmail Login Page - [Click Use Password]";
			LoginPage.click_UsePasswordButton(properties);
			test.pass(action + " - clicked");
			
			action = "Webmail Login Page - [Enter Password]";
			LoginPage.fill_PasswordTextBox(password, properties.waitShort);
			test.pass(action + " - filled password");
			
			if(LoginPage.verifyPresent_SignInButton(driver, properties) != null) {
			action = "Webmail Login Page - [Sign In Button]";
			LoginPage.click_SignInButton(properties);
			test.pass(action + " - clicked");
			} else {
				action = "Webmail Login Page - [Click Next Button]";
				LoginPage.click_NextButton(properties);
				test.pass(action + " - clicked");
			}
			
			action = "Webmail Login Page - [No to keep loggedin]";
			LoginPage.click_DeclineButton(properties);
			test.pass(action + " - clicked");
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void navigateToResetPINEmail(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		
		String action = "";
		try {
			pageObjects.ICON.WebmailInboxPage InboxPage=(pageObjects.ICON.WebmailInboxPage)BasePage.getWebPage(pageObjects.ICON.WebmailInboxPage.PAGE, driver);
	
			List<WebElement> resetPINEmails = driver.findElements(By.xpath(InboxPage.getXPATH(InboxPage.getElement_ResetPINEmailWebElement(driver, properties))));
			
			action = "Webmail Inbox Page - [Reset PIN Email]";
			if (resetPINEmails.size() > 0) {
				WebElement recentEmail = resetPINEmails.get(0);
				
				recentEmail.click();
				test.pass(action + " - opened");
				Thread.sleep(properties.waitShort*3);
			}

		} catch (Exception e) {
			throw e;
		}
	}

	public static void clickResetPIN(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try {
			pageObjects.ICON.WebmailInboxPage InboxPage=(pageObjects.ICON.WebmailInboxPage)BasePage.getWebPage(pageObjects.ICON.WebmailInboxPage.PAGE, driver);
			
			action = "Webmail Inbox Page - [Reset PIN Button]";
			if(InboxPage.verifyPresent_ResetPINButton(driver, properties)!= null){	
				test.pass(action + " - present");
			}else{
				test.fail(action + " - missing");
			}
			
			InboxPage.click_ResetPINButton(properties);
			test.pass(action + " - clicked");
			Thread.sleep(properties.waitShort*3);
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
		
	}
	
	public static void NavogateToSetNewPINURL(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentTest test) throws Exception{
		String action = "";
		try {
			//ArrayList<String> windowHandles = new ArrayList<String> (driver.getWindowHandles());
            //driver.switchTo().window(windowHandles.get(1));
			for(String winHandle : driver.getWindowHandles()){
			    driver.switchTo().window(winHandle);
		    }
		/*	String resetURL = driver.getCurrentUrl();
			String[] temp = resetURL.split("/");
			String evnURL = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1).split("/")[2];
			//System.out.println(evnURL);
			Thread.sleep(properties.waitShort);
			resetURL = "https://" + evnURL + "/" + temp[3] + "/" + temp[4] + "/" + temp[5];
			driver.get(resetURL); */
			test.pass(action + " - Navigated to Reset PIN URL");     

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
		
	}
	
	
}