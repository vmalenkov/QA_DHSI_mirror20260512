package appModules.Covax;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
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
				Util.fluentWait(driver, 60000, 2000, "//h2[@class='truncate title']");
			}
			/*			test.pass(action + " - Pass");
		    if(properties.environment.equals("PROD"))
			{
			 JFrame frame = new JFrame();
             frame.setVisible(true);
             frame.toFront();
             frame.setAlwaysOnTop(true);
			 JOptionPane.showMessageDialog(frame, "Autheticate on app", "Authentication", JOptionPane.INFORMATION_MESSAGE);
			 frame.setVisible(false);
             frame.dispose();
			}
			action = "ACCEPTABLE USE POLICY";
			if(home.verifyPresent_AUPLabel(driver, properties)!=null) {
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
			
			action = "Click I Accept";
			if(login.verifyPresent_IAcceptButton(driver, properties)!=null) {
				login.click_IAcceptButton_JavascriptExecutor(driver, properties);  
				test.pass(action);
				  
			  } else
			if(login.verifyPresent_FinishButton(driver, properties)!=null) {
				action = "Click Finish";
				login.click_FinishButton_JavascriptExecutor(driver, properties);  
				test.pass(action);
				  
			  } else {
				  test.fail(action + " - not present");
			  }
			Thread.sleep(properties.waitShort * 5);  */
			action = "Verify login is successfull";
			if(home.verifyPresent_ClientSearchTitleLabel(driver, properties)!=null) {
				  test.pass(action);
				  isLoggedIn = true;
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
			try {
			     //ModulesAction.closeAllTabs(driver, properties, test);
			}catch (NoSuchElementException e){
				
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
