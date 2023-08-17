package appModules.Covax;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
//import org.junit.Assert;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;

import appModules.BaseAction;
import pageObjects.BasePage;
import pageObjects.BasePage.IdentifierType;
import utility.Properties;
import utility.Util;

//import utility.ExcelUtils;

public class LoginAction extends BaseAction{
	public static boolean isLoggedIn = false;	
	public static void Login(WebDriver driver,Properties properties, ExtentTest test, String user, String psw) throws Exception{
		String action = "";
		
		try{
			pageObjects.Covax.Home home = (pageObjects.Covax.Home)BasePage.getWebPage(pageObjects.Covax.Home.PAGE, driver);
			action = "Login";
			if(!isLoggedIn) {
				EnterCredentialsAndLogin(home,new String[]{ user, psw},properties);
			/*	if(properties.environment.equals("PROD")) {
					Util.fluentWait(driver, 60, 2, "//button[@class='slds-button slds-button_brand flow-button__FINISH']");
				} */
				
				try {
					Util.fluentWait(driver, 15, 2, "//button[@class='slds-button slds-button_brand flow-button__FINISH']");
				}catch(RuntimeException e) {}
				
				if(home.verifyPresent_AcceptPolicyButton(driver, properties)!=null)
					home.click_AcceptPolicyButton_JavascriptExecutor(driver, properties);
				Util.fluentWait(driver, 60, 2, "//h2[@class='truncate title'] | //h1[@class='truncate title']");
			}
			
			action = "Verify login is successfull";
			if(home.verifyPresent_ClientSearchTitleLabel(driver, properties)!=null) {
				  test.pass(action);
				  isLoggedIn = true;
			  }else {
				  test.fail(action + " - not present");
			  }
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void EnterCredentialsAndLogin(pageObjects.Covax.Home home,String [] credentials, Properties properties) throws Exception{
		home.fill_UserNameTextBox(credentials[0],0);
		home.fill_PasswordTextBox(credentials[1],0);
		home.click_LogInButton(properties);
	}

}
