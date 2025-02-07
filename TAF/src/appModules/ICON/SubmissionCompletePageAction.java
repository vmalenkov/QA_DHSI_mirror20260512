package appModules.ICON;

import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;

import ae.common.data.Client;
import ae.common.data.Immunization;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class SubmissionCompletePageAction extends BaseAction{	
	
	public static void extractReferenceNumber(WebDriver driver, Properties properties, ExtentTest test, String PHUName) throws Exception{
		String action = "";
		try{
			  pageObjects.ICON.SubmissionCompletePage SubmissionCompletePage=(pageObjects.ICON.SubmissionCompletePage)BasePage.getWebPage(pageObjects.ICON.SubmissionCompletePage.PAGE, driver);
			  
			  //Possibly add a wait for the modal/blockUI to be removed?  May have issues when slow submitting new immunization
			  //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(180));
			 // wait.until(ExpectedConditions.elementToBeClickable(SubmissionCompletePage.getElement_ReferenceNumberLabel(driver, properties)));
			  Util.fluentWait(driver, 180, 4, ".//span[contains(text(),'REFERENCE NUMBER for tracking only')]");

			  action = "Submission Complete Page - [Map Reference Number]";	
			  String ReferenceNumber = SubmissionCompletePage.getText_ReferenceNumberLabel();
			  if(ReferenceNumber.length()> 0 && ReferenceNumber.contains(PHUName) ){
				  Client.ICONReferenceNumber = ReferenceNumber;
				  test.pass(action + " - " + ReferenceNumber);
			  }else{
				  throw new Exception(action + " Error: ReferenceNumber is missing");
			  }
			  
			  navigateDownloadPrintableFileButton(driver,properties, test, ReferenceNumber);
		
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}finally{
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
			
		}
	}
	
	public static void navigateDownloadPrintableFileButton(WebDriver driver,Properties properties, ExtentTest test, String referenceNumber) throws Exception{
		String action = "";

		try{
			  pageObjects.ICON.SubmissionCompletePage SubmissionCompletePage=(pageObjects.ICON.SubmissionCompletePage)BasePage.getWebPage(pageObjects.ICON.SubmissionCompletePage.PAGE, driver);
			  pageObjects.ICON.VerifyImmunizationsPage ImmunizationsPage=(pageObjects.ICON.VerifyImmunizationsPage)BasePage.getWebPage(pageObjects.ICON.VerifyImmunizationsPage.PAGE, driver);
			  
			  action = "ICON [SubmissionCompletePage - DownloadPrintableFileButton]";	
			  
			  if(SubmissionCompletePage.verifyPresent_DownloadPrintableFileButton(driver, properties)==null){
				  new Exception(action + "Error: DownloadPrintableFileButton not found");
			  } else {
			  SubmissionCompletePage.verifyPresent_DownloadPrintableFileButton(driver, properties).sendKeys ("");
			  
			  SubmissionCompletePage.click_DownloadPrintableFileButton_Actions(driver, properties);
			  test.pass(action + " - clicked");
			  
			  action = "Printable PDF - [Click Download File Button]";
				if (ImmunizationsPage.verifyPresent_DownloadFileButton(driver, properties) != null) {
					ImmunizationsPage.click_DownloadFileButton(properties);
					test.pass(action);
				} else {
					test.fail(action);
				}
			  
			  action = "Verify Submission confrimation PDF contains reference number";
				try {
				Util.getTabFocus(driver, "Confirmation PDF");
				} catch(Exception e) {
					test.fail("PDF window is not open");
				}
				action = "Confirmation PDF - [Verify confirmation number on PDF]";
				//String referenceNumberXpath = ".//div/span[@id='p6R_mc14']/span[contains(text(),'" + referenceNumber +"')]";
				String referenceNumberXpath = "//html/body/div[1]/div[2]/div[2]/div[2]/div/div[2]/span[17]/span[2] | //html/body/div[1]/div[2]/div[2]/div[2]/div/div[2]/span[16]/span[2]";
				try {
					if (driver.findElement(By.xpath(referenceNumberXpath)).getText().equals(referenceNumber)) {
						driver.close();
						test.pass(action + " - verified");
					} else {
						driver.close();
						test.fail(action + " - not present");
					} 
				}catch(Exception e) {
						test.fail(action + " - not present");
				}
				
				try {
					switchToWindow(driver, "Immunization Connect", properties);
					} catch(Exception e) {
						test.fail("ICON window is not open");
					}
			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	

	public static void navigateContinueButton(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";

		try{
			  pageObjects.ICON.SubmissionCompletePage SubmissionCompletePage=(pageObjects.ICON.SubmissionCompletePage)BasePage.getWebPage(pageObjects.ICON.SubmissionCompletePage.PAGE, driver);
			  action = "Submission Complete Page - [Continue Button]";
			  if (SubmissionCompletePage.verifyPresent_ContinueGetStartedButton(driver, properties) == null) {
				  test.fail(action + " - not present");
			  } else {
				  test.pass(action + " - verified");
			  }

			  SubmissionCompletePage.click_ContinueGetStartedButton(properties);
			  test.pass(action + " - clicked");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
			  
	}
	
	public static void navigateTakeQuickSurveyButton(WebDriver driver, Properties properties, ExtentTest test, String dataRowNumber, String surveyLink) throws Exception{
		String action = "";
		try{

			  pageObjects.ICON.SubmissionCompletePage SubmissionCompletePage=(pageObjects.ICON.SubmissionCompletePage)BasePage.getWebPage(pageObjects.ICON.SubmissionCompletePage.PAGE, driver);
			  
			  action = "ICON [SubmissionCompletePage - TakeQuickSurveyButton]";	
			  if(SubmissionCompletePage.verifyPresent_TakeQuickSurveyButton(driver, properties)==null){
				  new Exception(action + "Error: TakeQuickSurveyButton not found");
			  }
			  
			  String currentUrl = driver.getCurrentUrl();
			  SubmissionCompletePage.click_TakeQuickSurveyButton(null);
			  test.pass(action + " - clicked");
			  
			  if (appModules.BaseAction.waitForWindow(driver,
				  surveyLink, properties)) {
				  test.pass(action + " - switched");
			  } else {
				  test.fail(action + " - not switched");
			  }
				
			  appModules.BaseAction.closeSubWindow(driver);
			  action = "ICON [Submission Complete Page]";
				if (!appModules.BaseAction.waitForWindow(driver, currentUrl, properties)) {
					throw new Exception(action + "Error: cannot switch to URL [" + currentUrl + "]");
				}
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateReturnHomeButton(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			  pageObjects.ICON.SubmissionCompletePage SubmissionCompletePage=(pageObjects.ICON.SubmissionCompletePage)BasePage.getWebPage(pageObjects.ICON.SubmissionCompletePage.PAGE, driver);
			  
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
			  pageObjects.ICON.SubmissionCompletePage SubmissionCompletePage=(pageObjects.ICON.SubmissionCompletePage)BasePage.getWebPage(pageObjects.ICON.SubmissionCompletePage.PAGE, driver);
			  pageObjects.ICON.WelcomePage WelcomePage=(pageObjects.ICON.WelcomePage)BasePage.getWebPage(pageObjects.ICON.WelcomePage.PAGE, driver);

			  action = "ICON [SubmissionCompletePage - ModalPersonalHealthInformationCloseButton]";	
			  
			  if(SubmissionCompletePage.verifyPresent_ModalPersonalHealthInformationCloseButton(driver, properties)==null){
				  //new Exception(action + "Error: TakeQuickSurveyButton not found");
				  Util.printLog(null,action + " - modal not found",5, properties);
				  return;
			  }

			  SubmissionCompletePage.click_ModalPersonalHealthInformationCloseButton(properties);
			  test.pass(action + " - clicked");
			  
			  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
			  
			  action = "WelcomePage - [GetStarted Button]";	
			  wait.until(ExpectedConditions.numberOfElementsToBe(By.xpath(".//*[@uib-modal-window='modal-window']"), 0));
			  if(WelcomePage.verifyPresent_ViewOrSubmitImmsButton(driver, properties)==null){
				  test.fail(action + " - not present");
			  } else {
				  test.pass(action + " - verified");
			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
}
