package appModules.IPHIS;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

public class LogonUserPageActions extends BaseAction{
	
	public static void verify_LogonUser_Page(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			pageObjects.IPHIS.LogonUser LogonUser = (pageObjects.IPHIS.LogonUser)BasePage.getWebPage(pageObjects.IPHIS.LogonUser.PAGE, driver);
			
			action = "User Name textbox";
			if(LogonUser.verifyPresent_UserNameTextBox(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			
			action = "Password textbox";
			if(LogonUser.verifyPresent_PasswordTextBox(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }

			action = "Login link";
			if(LogonUser.verifyPresent_LogInLink(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
		}catch (Exception e){
			test.fail(action + " - verified failed: " + e.getMessage());	
			throw e;
		}
	}
	
	public static void EnterCredentialsAndLogin(WebDriver driver, Properties properties, ExtentTest test, String user, String psw) throws Exception{
		String action = "";
		try{
			pageObjects.IPHIS.LogonUser LogonUser = (pageObjects.IPHIS.LogonUser)BasePage.getWebPage(pageObjects.IPHIS.LogonUser.PAGE, driver);
			int iWaitingTime_millisSeconds = 0;

			action = "UserName value";
			LogonUser.fill_UserNameTextBox(user, iWaitingTime_millisSeconds);	
			test.pass(action + " - input("+user+")");
			
			action = "Password value";
			LogonUser.fill_PasswordTextBox(psw, iWaitingTime_millisSeconds);	
			test.pass(action + " - input(***)");
						
			if(properties.reportingLevel == 10) 
			{//for demo purpose, to waiting 2 seconds
				Thread.sleep(properties.waitShort*2);
			}
			action = "Click Login Button";			  
			LogonUser.click_LogInLink(properties);	
			test.pass(action + " - clicked");
		}catch (Exception e){
			test.fail(action + " - input/Click failed: " + e.getMessage());	
			throw e;
		}
	}
}
