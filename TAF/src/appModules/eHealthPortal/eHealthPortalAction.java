package appModules.eHealthPortal;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

//import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import appModules.BaseAction;
import pageObjects.BasePage;
import pageObjects.BasePage.IdentifierType;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

//import utility.ExcelUtils;

public class eHealthPortalAction extends BaseAction{
	
	static boolean PPEClloggedin = false;
	
	public static void LoginPROD(WebDriver driver, Properties properties, ExtentTest test, String user, String psw) throws Exception{
		String action = "";
				
		try{
			pageObjects.eHealthPortal.eHealthPortalPage eHealthPortalPage = (pageObjects.eHealthPortal.eHealthPortalPage)BasePage.getWebPage(pageObjects.eHealthPortal.eHealthPortalPage.PAGE, driver);
			  
			action = "LoginPage_PROD [eHealth Portal - Login Credentials]";
			EnterCredentialsAndLogin(eHealthPortalPage,new String[]{ user, psw},properties);
			test.pass(action + " - submitted");

			Thread.sleep(properties.waitShort);
			action = "LoginPage_PROD [eHealth Portal - Panorama 3.1 Link]";
			try {
				//PROD
				eHealthPortalPage.findObj(driver, IdentifierType.xpath, ".//a[@alt='Panorama Immunization']", false,properties.waitShort/1000, properties).click();
				//GDC
				//eHealthPortalPage.hoverover_ApplicationMenuLink(driver, properties);
				//eHealthPortalPage.click_ImmunizationsGDCLink(properties);
				//GDC end
				test.pass(action + " - clicked");
			}catch(Exception e) {
				test.info(action + " - Panorama Immunization 3.1 is not accessible");
				//eHealthPortalPage.wait_PanoramaLink(driver);
				//eHealthPortalPage.click_PanoramaLink(); // AK
				//eHealthPortalPage.hoverover_ApplicationMenuLink(driver);
				//eHealthPortalPage.click_PanoramaMenu31Link();
				//eHealthPortalPage.findObj(driver, IdentifierType.xpath, ".//*[@id='pt-portlet-content-19869']/a", false,Properties.waitShort/1000).click();
				//test.pass(action + " - clicked");
				eHealthPortalPage.hoverover_ApplicationMenuLink(driver, properties);
				eHealthPortalPage.click_ImmunizationsLink(properties);
				
				test.pass(action + " - clicked");
				
			}
			if(eHealthPortalPage.getElement_AgreeButton(driver, properties) != null)
			{
			eHealthPortalPage.click_AgreeButton(properties);
			} else
			{
				eHealthPortalPage.findObj(driver, IdentifierType.xpath, ".//a[contains(text(),'Panorama Immunization')]", false,properties.waitShort/1000, properties).click();	
				eHealthPortalPage.click_AgreeButton(properties);
			}
			
			test.pass(action + " - clicked");
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void LoginPPECl(WebDriver driver, Properties properties, ExtentTest test, String user, String psw, String ans1, String ans2) throws Exception{
		String action = "";
		
		try{
			pageObjects.eHealthPortal.eHealthPortalPage eHealthPortalPage = (pageObjects.eHealthPortal.eHealthPortalPage)BasePage.getWebPage(pageObjects.eHealthPortal.eHealthPortalPage.PAGE, driver);
			pageObjects.OneId.MyWorkspace MyWorkspace = (pageObjects.OneId.MyWorkspace)BasePage.getWebPage(pageObjects.OneId.MyWorkspace.PAGE, driver);
			pageObjects.OneId.Login LoginPage = (pageObjects.OneId.Login)BasePage.getWebPage(pageObjects.OneId.Login.PAGE, driver);
			
			
			if(!PPEClloggedin) {
				//Manual login
				flowPauseForManualEntry();
				/*	action = "LoginPage_PPECl [eHealth Portal - Click Sign in Button]";
			    eHealthPortalPage.click_SignInButton(properties);
			    
			    action = "LoginPage_PPECl [eHealth Portal - Click One Id Button]";
			    eHealthPortalPage.click_OneIdButton(properties);
			    //Manually enter security questions
				flowPauseForManualEntry();
			   action = "LoginPage_PPECl [eHealth Portal - Select work stream  Mock Ontario Health - Panorama Immunization]";
			    MyWorkspace.click_WorkCategoryPPELabel(properties);
			    Thread.sleep(properties.waitShort);
			    MyWorkspace.click_ContinuePPEButton_JavascriptExecutor(driver, properties);
			    
			    action = "LoginPage_PPECl [eHealth Portal - Click Panorama Immunization Open link]";
			    appModules.OneId.MyWorkspaceAction.NavigatePanoramaImmsPPE(driver, properties, test);
				
			    try {
					Util.getTabFocus(driver, "Log in - ONE ID");
					} catch(Exception e) {
						test.fail("Log in - ONE ID window is not open");
					}
			    
				action = "LoginPage_PPECl [eHealth Portal - Login Credentials]";
				//EnterCredentialsAndLoginCl(eHealthPortalPage,new String[]{ user, psw},properties);
				action = "OneId Portal [Set Login Id]";
				LoginPage.fill_LoginIDTextBox(user, 0);
				action = "OneId Portal [Set Login Id]";
				LoginPage.fill_PasswordTextBox(psw, 0);
				
				action = "OneId Portal [Click Login Button]";
			    LoginPage.click_LoginButton(properties);
			    
			    Thread.sleep(properties.waitLong*2);
				//test.pass(action + " - submitted");
				
				try {
					Util.getTabFocus(driver, "Security questions");
					} catch(Exception e) {
						test.fail("Security questions window is not open");
					}
				Thread.sleep(properties.waitLong*2);
				//Manually enter security questions
				//flowPauseForManualEntry();
				Util.fluentWait(driver, 60, 2, "//*[@for='answer']");
				action = "OneId Portal [Enter security question 1 answer]";
				if(LoginPage.getText_QuestionLabel().contains("car")) {
					LoginPage.fill_AnswerTextBox(ans1, 0);
					LoginPage.click_ContinueButton(properties);
				}
				
				Thread.sleep(properties.waitShort*2);
				
				Util.fluentWait(driver, 60, 2, "//*[@for='answer']");
				action = "OneId Portal [Enter security question 2 answer]";
				if(LoginPage.getText_QuestionLabel().contains("name")) {
					LoginPage.fill_AnswerTextBox(ans2, 0);
					LoginPage.click_ContinueButton(properties);
				} */
				
				Thread.sleep(properties.waitShort*2);       
	       /*    if(eHealthPortalPage.getElement_PanoramaAUPButton(driver, properties) != null) {
	            action = "LoginPage_PPECl [eHealth Portal - Click accept agreement checkbox]";
			    eHealthPortalPage.click_PanoramaAUPButton(properties);
			    
			    action = "LoginPage_PPECl [eHealth Portal - Click Continue Button]";
			    eHealthPortalPage.click_ContinueTermsButton(properties);
	            }
	            
				Thread.sleep(properties.waitShort);
				
				action = "LoginPage_PPECl [eHealth Portal - Click Continue Button]";
			    eHealthPortalPage.click_PanoramaImmunizationPPEClLink(properties);  */
				PPEClloggedin = true;
				
			    //Thread.sleep(properties.waitShort*2);
			} else {
				driver.get("https://panoramadhir.ppe.ehealthontario.ca:8005");
			}
			
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void LoginPPE(WebDriver driver,Properties properties, ExtentTest test, String user, String psw) throws Exception{
		String action = "";
		
		try{
			pageObjects.eHealthPortal.eHealthPortalPage eHealthPortalPage = (pageObjects.eHealthPortal.eHealthPortalPage)BasePage.getWebPage(pageObjects.eHealthPortal.eHealthPortalPage.PAGE, driver);
			
			action = "LoginPage_PPE [eHealth Portal - Login Credentials]";
			EnterCredentialsAndLogin(eHealthPortalPage,new String[]{ user, psw},properties);
			test.pass(action + " - submitted");
			
			action = "LoginPage_PPE [eHealth Portal - Panorama Immunization Link]";
			//eHealthPortalPage.wait_PanoramaLink(driver);
			//eHealthPortalPage.click_PanoramaLink(); //AK
			//eHealthPortalPage.hoverover_ApplicationMenuLink(driver, properties);
			//Thread.sleep(properties.waitShort*2);
			eHealthPortalPage.click_PanoramaImmunizationPPELink(properties);
			test.pass(action + " - clicked");
		  
		    action = "LoginPage_PPE [eHealth Portal - Agree Button]";
		    eHealthPortalPage.click_AgreeButton(properties);
		    
			test.pass(action + " - clicked");
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void EnterCredentialsAndLogin(pageObjects.eHealthPortal.eHealthPortalPage eHealthPortalPage,String [] credentials, Properties properties) throws Exception{
		eHealthPortalPage.fill_LoginTextBox(credentials[0],0);
		eHealthPortalPage.fill_PasswordTextBox(credentials[1],0);
		eHealthPortalPage.click_PanoramaLoginButton(properties);
	}
	
	public static void EnterCredentialsAndLoginCl(pageObjects.eHealthPortal.eHealthPortalPage eHealthPortalPage,String [] credentials, Properties properties) throws Exception{
		eHealthPortalPage.fill_LoginIdTextBox(credentials[0],0);
		eHealthPortalPage.fill_PasswordIdTextBox(credentials[1],0);
		eHealthPortalPage.click_LoginIdButton(properties);
	}
	
	public static void flowPauseForManualEntry() throws Exception{
		JFrame frame = new JFrame();
        frame.setVisible(true);
        frame.toFront();
        frame.setAlwaysOnTop(true);
		JOptionPane.showMessageDialog(frame, "Enter PIN/Token and confirm", "Authentication", JOptionPane.INFORMATION_MESSAGE);
		frame.setVisible(false);
        frame.dispose();
	}

}
