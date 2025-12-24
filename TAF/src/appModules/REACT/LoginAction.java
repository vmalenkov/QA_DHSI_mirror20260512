package appModules.REACT;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.Select;
//import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

import com.aventstack.extentreports.ExtentTest;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

//import utility.ExcelUtils;

public class LoginAction extends BaseAction{
		
	public static void Login(WebDriver driver,Properties properties, ExtentTest test, String user, String psw, String org, String role) throws Exception{
		String action = "";
		pageObjects.REACT.Login login = (pageObjects.REACT.Login)BasePage.getWebPage(pageObjects.REACT.Login.PAGE, driver);
		Thread.sleep(4000);
		try{
			
			action = "Login";
			
				EnterCredentialsAndLogin(login,new String[]{ user, psw},properties);
			
				Thread.sleep(4000);
			action = "Verify login is successfull";
			if(login.verifyPresent_RoleAndLanguageLabel(driver, properties)!=null) {
				  test.pass(action);
				  
			  }else {
				  test.fail(action + " - not present");
			  }
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
		Thread.sleep(4000);
		try {
			action = "Org and Role Selection";
			RoleAndLanguageSelection(driver, login, properties, org, role);
			test.pass(action);
		}catch(Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
		
		try {
			action = "Click Next button";
			login.click_NextButton(properties);
			test.pass(action);
		}catch(Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
		
		action = "Verify Dashboard displays";
		if(login.verifyPresent_DashboardLabel(driver, properties)!=null) {
			  test.pass(action);
			  
		  }else {
			  test.fail(action + " - not present");
		  }
		
	}
	
	public static void EnterCredentialsAndLogin(pageObjects.REACT.Login login,String [] credentials, Properties properties) throws Exception{
		login.fill_UserNameTextBox(credentials[0],0);
		login.fill_PasswordTextBox(credentials[1],0);
		login.click_SignInButton(properties);
	}
	
	public static void RoleAndLanguageSelection(WebDriver driver, pageObjects.REACT.Login login, Properties properties, String org, String role) throws Exception{
		
		String roleXpath = "//text()[contains(.,'" + org + "')]/following::*[@aria-label='" + role + "'][1]";
		login.click_DropdownLabel(properties);
		Thread.sleep(1000);
		
		//Actions keyDown = new Actions(driver);
		//keyDown.sendKeys(Keys.chord(Keys.DOWN)).perform();
		driver.findElement(By.xpath(roleXpath)).click();
		Thread.sleep(1000);
		
		
	}

}
