package appModules.PEAR;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class PEARLoginPageAction extends BaseAction{	
	public static void navigateLoginPage(WebDriver driver,Properties properties, ExtentTest test, String URL) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			//pageObjects.PEAR.LoginPage LoginPage=(pageObjects.PEAR.LoginPage)BasePage.getWebPage(pageObjects.PEAR.LoginPage.PAGE, driver);
			  
			  action = "PEAR [Login Page]";
			  driver.navigate().to(URL); //driver.get(URL);

	 		 // if(LoginPage.verifyPresent_UserIDTextBox(driver, properties)!= null){	
				  test.pass(action + " - navigated [" + URL + "]");
			//  }else{
			//	  test.fail(action + " - cannot navigate [" + URL + "]");
			//  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	public static void ValidateLoginPage(WebDriver driver,ExtentTest test,Properties properties) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
		pageObjects.PEAR.LoginPage LoginPage=(pageObjects.PEAR.LoginPage)BasePage.getWebPage(pageObjects.PEAR.LoginPage.PAGE, driver);

		action = "LoginPage [UserIDTextBox]";
		if(LoginPage.verifyPresent_UserIDTextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "LoginPage [PasswordTextBox]";
		if(LoginPage.verifyPresent_PasswordTextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "LoginPage [SignInButton]";
		if(LoginPage.verifyPresent_SignInButton(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}


		if (test.getStatus() != Status.PASS) {
		BaseAction.takeScreenShot(action, test, driver, reportFolder);
		}
		}catch (Exception e){
		test.fail(action + " - failed");
		throw e;
		}
		}
	
	public static void Enter_UserID(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.LoginPage LoginPage=(pageObjects.PEAR.LoginPage)BasePage.getWebPage(pageObjects.PEAR.LoginPage.PAGE, driver);
			
			action = "PEAR Login [UserID]";
						
			if (LoginPage.verifyEnabled_UserIDTextBox(properties) != null) {
				LoginPage.fill_UserIDTextBox(inputdata, properties.waitShort);
				if (LoginPage.verifyAttribute_UserIDTextBox("value", inputdata)) {
					test.pass(action + " - filled [" + inputdata + "]");
				}else {
					test.fail(action + " - not filled [" + inputdata + "]");
				}					
			}
						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void Enter_Password(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.LoginPage LoginPage=(pageObjects.PEAR.LoginPage)BasePage.getWebPage(pageObjects.PEAR.LoginPage.PAGE, driver);
			
			action = "PEAR Login [Password]";
						
			if (LoginPage.verifyEnabled_PasswordTextBox(properties) != null) {
				LoginPage.fill_PasswordTextBox(inputdata, properties.waitShort);
				if (LoginPage.verifyAttribute_PasswordTextBox("value", inputdata)) {
					test.pass(action + " - filled [" + inputdata + "]");
				}else {
					test.fail(action + " - not filled [" + inputdata + "]");
				}					
			}
						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void SignIn(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.LoginPage LoginPage=(pageObjects.PEAR.LoginPage)BasePage.getWebPage(pageObjects.PEAR.LoginPage.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);
			action = "PEAR Login [Sign In]";
			LoginPage.click_SignInButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
		}
	}
}
