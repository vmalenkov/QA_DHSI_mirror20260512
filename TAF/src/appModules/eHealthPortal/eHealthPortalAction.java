package appModules.eHealthPortal;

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
			
//			action = "LoginPage_PPE [eHealth Portal]";
//			eHealthPortalPage.validatePageLoaded(driver);
//			test.pass(action + " - loaded");
			
//			action = "LoginPage_PPE [eHealth Portal - Login Button]";
//			eHealthPortalPage.click_LoginButton();  
//			test.pass(action + " - selected");
			  
			action = "LoginPage_PROD [eHealth Portal - Login Credentials]";
			EnterCredentialsAndLogin(eHealthPortalPage,new String[]{ user, psw},properties);
			test.pass(action + " - submitted");
			
			
//			action = "LoginPage_PPE [eHealth Portal - Application Menu]";
//			eHealthPortalPage.hoverover_ApplicationMenuLink(driver);
//			test.pass(action + " - hovered over");
//		  
//			action = "LoginPage_PPE [eHealth Portal - Panorama Menu]";
//			eHealthPortalPage.click_PanoramaMenuLink();
//			test.pass(action + " - clicked");
			Thread.sleep(properties.waitShort);
			action = "LoginPage_PROD [eHealth Portal - Panorama 3.1 Link]";
			try {
				eHealthPortalPage.findObj(driver, IdentifierType.xpath, ".//a[@alt='Panorama Immunization']", false,properties.waitShort/1000, properties).click();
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
			//change tab
			//BaseAction.switchToWindow(driver, "gateway");
			
		    //action = "LoginPage_PPE [eHealth Portal - I Agree to the above terms]";
		    //eHealthPortalPage.findObj(driver, IdentifierType.xpath, "html/body/div[2]/form/input[1]", false,Properties.waitShort/1000).click();
			//test.pass(action + " - selected");
			
			//action = "LoginPage_PPE [eHealth Portal - Launch Panorama Immunization 3.1 Application]";
		    //eHealthPortalPage.findObj(driver, IdentifierType.xpath, "html/body/div[2]/form/input[2]", false,Properties.waitShort/1000).click();
			//test.pass(action + " - clicked");

		    
			test.pass(action + " - clicked");
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void LoginPPE(WebDriver driver,Properties properties, ExtentTest test, String user, String psw) throws Exception{
		String action = "";
		
		try{
			pageObjects.eHealthPortal.eHealthPortalPage eHealthPortalPage = (pageObjects.eHealthPortal.eHealthPortalPage)BasePage.getWebPage(pageObjects.eHealthPortal.eHealthPortalPage.PAGE, driver);
			
//			action = "LoginPage_PPE [eHealth Portal]";
//			eHealthPortalPage.validatePageLoaded(driver);
//			test.pass(action + " - loaded");
			//AK: update with new portal page 06 June 2018
//			action = "LoginPage_PPE [eHealth Portal - Login Button]";
//			eHealthPortalPage.click_LoginButton();  
//			test.pass(action + " - selected");
			  
			action = "LoginPage_PPE [eHealth Portal - Login Credentials]";
			EnterCredentialsAndLogin(eHealthPortalPage,new String[]{ user, psw},properties);
			test.pass(action + " - submitted");
			
			
//			action = "LoginPage_PPE [eHealth Portal - Application Menu]";
//			eHealthPortalPage.hoverover_ApplicationMenuLink(driver);
//			test.pass(action + " - hovered over");
//		  
//			action = "LoginPage_PPE [eHealth Portal - Panorama Menu]";
//			eHealthPortalPage.click_PanoramaMenuLink();
//			test.pass(action + " - clicked");
			
			action = "LoginPage_PPE [eHealth Portal - Panorama 3.1 Link]";
			//eHealthPortalPage.wait_PanoramaLink(driver);
			//eHealthPortalPage.click_PanoramaLink();  AK
			eHealthPortalPage.hoverover_ApplicationMenuLink(driver, properties);
			eHealthPortalPage.click_PanoramaImmunization31Link(properties);
			test.pass(action + " - clicked");
		  
		    action = "LoginPage_PPE [eHealth Portal - Panorama Immunization 3.1 Link]";
		    //for(int i = 0; i < Properties.numberOfRetries;i++){
		    	
		    	//eHealthPortalPage.click_PanoramaImmunizationLink(); AK
		    eHealthPortalPage.click_AgreeButton(properties);
		    //	if(eHealthPortalPage.verifyPresent_PanoramaImmunizationLink()== null){
		    //		break;
		    //	}else{
		    //		Thread.sleep(Properties.waitLong);
		    //	}
		    //}
		    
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

}
