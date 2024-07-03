package appModules.eHealthPortal;

import java.awt.Robot;
import java.awt.event.KeyEvent;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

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

public class eHealthPortalAction extends BaseAction{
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
	
	public static void LoginPPECl(WebDriver driver, Properties properties, ExtentTest test, String user, String psw) throws Exception{
		String action = "";
		
		try{
			pageObjects.eHealthPortal.eHealthPortalPage eHealthPortalPage = (pageObjects.eHealthPortal.eHealthPortalPage)BasePage.getWebPage(pageObjects.eHealthPortal.eHealthPortalPage.PAGE, driver);
			
			action = "LoginPage_PPECl [eHealth Portal - Click Sign in Button]";
		    eHealthPortalPage.click_SignInButton(properties);
		    
		    action = "LoginPage_PPECl [eHealth Portal - Click One Id Button]";
		    eHealthPortalPage.click_OneIdButton(properties);
			
			action = "LoginPage_PPECl [eHealth Portal - Login Credentials]";
			EnterCredentialsAndLoginCl(eHealthPortalPage,new String[]{ user, psw},properties);
			test.pass(action + " - submitted");

			//Manually enter security questions
			flowPauseForManualEntry();
			
                   
            if(eHealthPortalPage.getElement_PanoramaAUPButton(driver, properties) != null) {
            action = "LoginPage_PPECl [eHealth Portal - Click accept agreement checkbox]";
		    eHealthPortalPage.click_PanoramaAUPButton(properties);
		    
		    action = "LoginPage_PPECl [eHealth Portal - Click Continue Button]";
		    eHealthPortalPage.click_ContinueTermsButton(properties);
            }
            
			Thread.sleep(properties.waitShort);
			
			action = "LoginPage_PPECl [eHealth Portal - Click Continue Button]";
		    eHealthPortalPage.click_PanoramaImmunizationPPEClLink(properties);
		    
		    Thread.sleep(properties.waitShort);
			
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
