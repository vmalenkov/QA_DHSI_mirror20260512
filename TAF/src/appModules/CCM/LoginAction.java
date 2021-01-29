package appModules.CCM;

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

//import utility.ExcelUtils;

public class LoginAction extends BaseAction{
		
	public static void Login(WebDriver driver,Properties properties, ExtentTest test, String user, String psw) throws Exception{
		String action = "";
		
		try{
			pageObjects.CCM.Login login = (pageObjects.CCM.Login)BasePage.getWebPage(pageObjects.CCM.Login.PAGE, driver);
			action = "LoginPage";
			EnterCredentialsAndLogin(login,new String[]{ user, psw},properties);
			test.pass(action + " - submitted");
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
			if(login.verifyPresent_AUPLabel(driver, properties)!=null) {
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
			Thread.sleep(properties.waitShort * 5);
			action = "Verify Contact Tracing title present";
			if(login.verifyPresent_ContactTracingLabel(driver, properties)!=null) {
				  test.pass(action);
				  
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
			try {
			     ModulesAction.closeAllTabs(driver, properties, test);
			}catch (NoSuchElementException e){
				
			}
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void EnterCredentialsAndLogin(pageObjects.CCM.Login login,String [] credentials, Properties properties) throws Exception{
		login.fill_UserNameTextBox(credentials[0],0);
		login.fill_PasswordTextBox(credentials[1],0);
		login.click_LoginButton(properties);
	}

}
