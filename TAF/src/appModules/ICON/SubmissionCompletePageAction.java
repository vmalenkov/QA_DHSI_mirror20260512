package appModules.ICON;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;

import ae.common.data.Client;
import ae.common.data.Immunization;
import appModules.BaseAction;
import utility.Properties;
import utility.Util;

public class SubmissionCompletePageAction extends BaseAction{	
	
	public static void extractReferenceNumber(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			  pageObjects.ICON.SubmissionCompletePage SubmissionCompletePage=PageFactory.initElements(driver, pageObjects.ICON.SubmissionCompletePage.class);
			  
			  action = "ICON [SubmissionCompletePage ReferenceNumber]";	
			  driver.manage().timeouts().implicitlyWait(properties.waitImplicit*5, TimeUnit.MILLISECONDS);
			  String ReferenceNumber = SubmissionCompletePage.getText_ReferenceNumberLabel();	  
			  if(ReferenceNumber.length()> 0 ){
				  Client.ICONReferenceNumber = ReferenceNumber;
				  test.pass(action + " - " + ReferenceNumber);
			  }else{
				  throw new Exception(action + " Error: ReferenceNumber is missing");
			  }
		
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}finally{
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void navigateDownloadPrintableFileButton(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.SubmissionCompletePage SubmissionCompletePage=PageFactory.initElements(driver, pageObjects.ICON.SubmissionCompletePage.class);
			  
			  action = "ICON [SubmissionCompletePage - DownloadPrintableFileButton]";	
			  
			  if(SubmissionCompletePage.verifyPresent_DownloadPrintableFileButton(driver, properties)==null){
				  new Exception(action + "Error: ChildCareAct Link not found");
			  }
			  SubmissionCompletePage.verifyPresent_DownloadPrintableFileButton(driver, properties).sendKeys ("");
			  
			  SubmissionCompletePage.click_DownloadPrintableFileButton_Actions(driver, properties);
			  test.pass(action + " - clicked");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateTakeQuickSurveyButton(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			  pageObjects.ICON.SubmissionCompletePage SubmissionCompletePage=PageFactory.initElements(driver, pageObjects.ICON.SubmissionCompletePage.class);
			  
			  action = "ICON [SubmissionCompletePage - TakeQuickSurveyButton]";	
			  
			  if(SubmissionCompletePage.verifyPresent_TakeQuickSurveyButton(driver, properties)==null){
				  new Exception(action + "Error: TakeQuickSurveyButton not found");
			  }
			  SubmissionCompletePage.verifyPresent_TakeQuickSurveyButton(driver, properties).sendKeys (Keys.ENTER);
			  
			  test.pass(action + " - clicked");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateReturnHomeButton(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			  pageObjects.ICON.SubmissionCompletePage SubmissionCompletePage=PageFactory.initElements(driver, pageObjects.ICON.SubmissionCompletePage.class);
			  
			  action = "ICON [SubmissionCompletePage - ReturnHomeButton]";	
			  
			  if(SubmissionCompletePage.verifyPresent_CompletionHomeButton(driver, properties)==null){				  
				  new Exception(action + "Error: ReturnHomeButton not found");
			  }			  
			  //SubmissionCompletePage.verifyPresent_CompletionHomeButton().sendKeys ("");
			  
			  //SubmissionCompletePage.click_CompletionHomeButton_Actions(driver);
			  
			  pageObjects.BasePage.clickButton(SubmissionCompletePage.verifyPresent_CompletionHomeButton(driver, properties), driver, test, 3, action, properties);
			  Thread.sleep(500);
			  
			  test.pass(action + " - clicked");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateModalPersonalHealthInformationCloseButton(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			  pageObjects.ICON.SubmissionCompletePage SubmissionCompletePage=PageFactory.initElements(driver, pageObjects.ICON.SubmissionCompletePage.class);
			  
			  action = "ICON [SubmissionCompletePage - ModalPersonalHealthInformationCloseButton]";	
			  
			  if(SubmissionCompletePage.verifyPresent_ModalPersonalHealthInformationCloseButton(driver, properties)==null){
				  //new Exception(action + "Error: TakeQuickSurveyButton not found");
				  Util.printLog(null,action + " - modal not found",5, properties);
				  return;
			  }
			  SubmissionCompletePage.verifyPresent_ModalPersonalHealthInformationCloseButton(driver, properties).sendKeys("");
			  Thread.sleep(500);
			  SubmissionCompletePage.click_ModalPersonalHealthInformationCloseButton_Actions(driver, properties);
			  Util.printLog(null,action + " - modal clicked",5, properties);
			  Thread.sleep(500);
			  test.pass(action + " - clicked");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
}
