package appModules.ICON;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;

import ae.common.data.Address;
import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class TermsOfUsePageAction extends BaseAction{		
	
	public static void validateAUPPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try{
			pageObjects.ICON.TermsOfUsePage TermsOfUsePage=(pageObjects.ICON.TermsOfUsePage)BasePage.getWebPage(pageObjects.ICON.TermsOfUsePage.PAGE, driver);
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(TermsOfUsePage.getElement_AUPHeaderWebElement(driver, properties)));
			
			action = "AUP Page - [Accept Use Policy Button]";			  
			if (TermsOfUsePage.verifyPresent_AcceptUsePolicyButton(driver, properties)!= null){	
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "AUP Page - [Decline Use Policy Button]";
			if (TermsOfUsePage.verifyPresent_DeclineUsePolicyButton(driver, properties)!= null){	
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
//			commented for TPH
//			action = "AUP Page - [Read Terms of Use Link]";
//			if (TermsOfUsePage.verifyPresent_ReadTermsOfUseLink(driver, properties)!= null){	
//				test.pass(action + " - present");
//			} else {
//				test.fail(action + " - missing");
//			}
			
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void acceptUsePolicy(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			pageObjects.ICON.TermsOfUsePage TermsOfUsePage=(pageObjects.ICON.TermsOfUsePage)BasePage.getWebPage(pageObjects.ICON.TermsOfUsePage.PAGE, driver);
				
			action = "AUP Page - [Accept Use Button]";
			TermsOfUsePage.click_AcceptUsePolicyButton(properties);
			test.pass(action + " - clicked");
				  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void declineUsePolicy(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			pageObjects.ICON.TermsOfUsePage TermsOfUsePage=(pageObjects.ICON.TermsOfUsePage)BasePage.getWebPage(pageObjects.ICON.TermsOfUsePage.PAGE, driver);
				
			action = "AUP Page - [Decline Use Button]";	
			TermsOfUsePage.click_DeclineUsePolicyButton(properties);
			test.pass(action + " - clicked");
				  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateReadTermsOfUse(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";

		try{
			pageObjects.ICON.TermsOfUsePage TermsOfUsePage=(pageObjects.ICON.TermsOfUsePage)BasePage.getWebPage(pageObjects.ICON.TermsOfUsePage.PAGE, driver);
				
			action = "ICON [TermsOfUse Read Terms Of Use]";	
			TermsOfUsePage.click_ReadTermsOfUseLink(properties);
			test.pass(action + " - clicked");
			
			
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
}
