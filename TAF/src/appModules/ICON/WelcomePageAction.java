package appModules.ICON;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.ExcelUtils;
import utility.ObjectRepository;
import utility.Properties;

public class WelcomePageAction extends BaseAction{	
	
	public static void navigateWelcomePage(WebDriver driver,Properties properties, ExtentTest test, String URL) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=(pageObjects.ICON.WelcomePage)BasePage.getWebPage(pageObjects.ICON.WelcomePage.PAGE, driver);
			  
			  action = "ICON [WelcomePage - Header]";
			  driver.navigate().to(URL);

	 		  if(WelcomePage.verifyPresent_HeaderLabel(driver, properties)!= null){	
				  test.pass(action + " - navigated [" + URL + "]");
			  }else{
				  test.fail(action + " - cannot navigate [" + URL + "]");
			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void verifyWelcomePage_PHULogo(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=(pageObjects.ICON.WelcomePage)BasePage.getWebPage(pageObjects.ICON.WelcomePage.PAGE, driver);
			  
			  action = "ICON [WelcomePage - PHULogo]";			  
			  if(WelcomePage.verifyPresent_PHULogoWebElement(driver, properties)!= null){	
				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");

			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	

	public static void verifyWelcomePage_PHUName(WebDriver driver, Properties properties, ExtentTest test,String phuName) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=(pageObjects.ICON.WelcomePage)BasePage.getWebPage(pageObjects.ICON.WelcomePage.PAGE, driver);
			  
			  action = "ICON [WelcomePage - PHUName]";			  
			  if(WelcomePage.getText_PHUNameLink()!= null){	
				  test.pass(action + " - present");
				  
				  if(WelcomePage.verifyText_PHUNameLink(phuName)){	
					  test.pass(action + " - text verified");
				  }else{
					  test.fail(action + " - actual text [" + WelcomePage.getText_PHUNameLink()+"] does not match expected [ "+phuName+"]");
				  }
			  }else{
				  test.fail(action + " - missing");

			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	

	public static void verifyWelcomePage_Sections(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=(pageObjects.ICON.WelcomePage)BasePage.getWebPage(pageObjects.ICON.WelcomePage.PAGE, driver);
			  
			  action = "ICON [WelcomePage - Verify 'Use this site to view and update your immunization record' Label]";			  
			  if(WelcomePage.verifyPresent_UseThisSiteLabel(driver, properties)!= null){	
				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");
			  }
			  

			  action = "ICON [WelcomePage - Verify 'You may also need your immunization record for:' Label]";			  
			  if(WelcomePage.verifyPresent_NeedImmsRecordLabel(driver, properties)!= null){	

				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");
			  }
			  

			  action = "ICON [WelcomePage - Verify 'How do I use this site?' Label]";			  
			  if(WelcomePage.verifyPresent_HowToUseLabel(driver, properties)!= null){	
				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");
			  }
			  

			  action = "ICON [WelcomePage - Verify 'Ontario's Immunization Schedule' Label]";			  
			  if(WelcomePage.verifyPresent_OntarioImmScheduleLabel(driver, properties)!= null){	
				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");
			  }
			  
			  action = "ICON [WelcomePage - Verify Ontario's Immunization Schedule WebElement]";			  
			  if(WelcomePage.verifyPresent_OntarioImmScheduleWebElement(driver, properties)!= null){	
				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");
			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	

	public static void validateWelcomePage_Hyperlinks(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=(pageObjects.ICON.WelcomePage)BasePage.getWebPage(pageObjects.ICON.WelcomePage.PAGE, driver);
			  

			  action = "Welcome Page - ['Immunization of Schools Pupil Act, 1990 (ISPA)']";			  
			  if(WelcomePage.verifyPresent_ImmunizationSchoolsPupilActLink(driver, properties)!= null){	
				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");
			  }

			  action = "Welcome Page - ['Child Care and Early Years Act, 2014 (CCEYA).']";			  
			  if(WelcomePage.verifyPresent_ChildCareActLink(driver, properties)!= null){	

				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");
			  }
			  
			  action = "WelcomePage - ['Download Printable Schedule']";			  
			  if(WelcomePage.verifyPresent_DownloadPrintableScheduleLink(driver, properties)!= null){	
				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");
			  }
			 
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void verifyPHUHomePageNavigate(WebDriver driver,Properties properties, ExtentTest test, String phuName, String reportFolder) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=(pageObjects.ICON.WelcomePage)BasePage.getWebPage(pageObjects.ICON.WelcomePage.PAGE, driver);
			  
			  action = "ICON [PHUNameLink]";			  
			  WelcomePage.click_PHUNameLink(properties);	
			  test.pass(action + " - clicked");
			  
			  action = "ICON [Verify PHUHomePage]";
			  if(driver.getPageSource().indexOf(phuName)>-1){
				  test.pass(action + " - navigated");
			  }else{
				  test.fail(action + " - not navigated [" + phuName + "]");
			  }
			  
			  driver.navigate().back();
			 
			  action = "ICON [PHUName Footer Link]";
			  WelcomePage.click_PHUNameFooterLink(properties);
			  test.pass(action + " clicked");
			  
			  action = "ICON [Verify PHUHomePage]";
			  if(driver.getPageSource().indexOf(phuName)>-1){
				  test.pass(action + " - navigated");
			  }else{
				  test.fail(action + " - not navigated [" + phuName + "]");
			  }
			  driver.navigate().back();
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void verifyLanguageSelectLink(WebDriver driver,Properties properties, ExtentTest test, String phuName, String reportFolder) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=(pageObjects.ICON.WelcomePage)BasePage.getWebPage(pageObjects.ICON.WelcomePage.PAGE, driver);
			  
			  action = "ICON [LanguageSelectLink]";			  
			  WelcomePage.click_LanguageSelectLink(properties);

			  test.pass(action + " - clicked");
			  
			  action = "ICON [PHUNameLink - Text]";
			  if(WelcomePage.verifyText_PHUNameLink(phuName)){
				  test.pass(action + " - language matches");
				  
			  }else{
				  test.fail(action + " - language actual [" + WelcomePage.getText_PHUNameLink() + "] doesn't match expected [" + phuName + "]");
			  }	
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateImmunizationSchoolsPupilActLink(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=(pageObjects.ICON.WelcomePage)BasePage.getWebPage(pageObjects.ICON.WelcomePage.PAGE, driver);
			  
			  action = "ICON [WelcomePage - ImmunizationSchoolsPupilActLink]";
			  
			  if(WelcomePage.verifyPresent_ImmunizationSchoolsPupilActLink(driver, properties)==null){
				  new Exception(action + "Error: ChildCareAct Link not found");
			  }
			  //WelcomePage.verifyPresent_ImmunizationSchoolsPupilActLink().sendKeys ("");
			  
			  WelcomePage.click_ImmunizationSchoolsPupilActLink(properties);
			  test.pass(action + " - clicked");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateChildCareActLink(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=(pageObjects.ICON.WelcomePage)BasePage.getWebPage(pageObjects.ICON.WelcomePage.PAGE, driver);
			  
			  action = "ICON [WelcomePage - navigateChildCareActLink]";	
			  
			  if(WelcomePage.verifyPresent_ChildCareActLink(driver, properties)==null){
				  new Exception(action + "Error: ChildCareAct Link not found");
			  }
			  
			  WelcomePage.click_ChildCareActLink(properties);

			  test.pass(action + " - clicked");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateDownloadPrintableScheduleLink(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=(pageObjects.ICON.WelcomePage)BasePage.getWebPage(pageObjects.ICON.WelcomePage.PAGE, driver);
			  
			  action = "ICON [WelcomePage - DownloadPrintableSchedule Link]";	
			  
			  if(WelcomePage.verifyPresent_DownloadPrintableScheduleLink(driver, properties)==null){
				  new Exception(action + "Error: DownloadPrintableSchedule Link not found");
			  }
			  
			  WelcomePage.click_DownloadPrintableScheduleLink(properties);
			  
			  test.pass(action + " - clicked");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateScrollToTopButton(WebDriver driver,Properties properties, ExtentTest test,String reportFolder) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=(pageObjects.ICON.WelcomePage)BasePage.getWebPage(pageObjects.ICON.WelcomePage.PAGE, driver);
			  

			  action = "ICON [WelcomePage - ScrollToTop Button]";	  
			  if(WelcomePage.verifyPresent_ScrollToTopButton(driver, properties)==null){
				  new Exception(action + "Error: not found");
			  }
			  
			  WelcomePage.click_ScrollToTopButton(properties);
			  test.pass(action + " - clicked");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigatePHUPhoneLink(WebDriver driver,Properties properties, ExtentTest test,String reportFolder) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=(pageObjects.ICON.WelcomePage)BasePage.getWebPage(pageObjects.ICON.WelcomePage.PAGE, driver);
			  
			  action = "ICON [WelcomePage - PHUPhone Link]";				  
			  if(WelcomePage.verifyPresent_PHUPhoneLink(driver, properties)==null){
				  new Exception(action + "Error: not found");
			  }
 
			  WelcomePage.click_PHUPhoneLink(properties);
			  test.pass(action + " - clicked");

			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void validatePHUPhoneLink(WebDriver driver,Properties properties, ExtentTest test,String reportFolder) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=(pageObjects.ICON.WelcomePage)BasePage.getWebPage(pageObjects.ICON.WelcomePage.PAGE, driver);
			  
			  action = "ICON [WelcomePage - PHUPhone Link]";				  
			  if(WelcomePage.verifyPresent_PHUPhoneLink(driver, properties)==null){
				  new Exception(action + "Error: not found");
			  }
			  test.pass(action + " - valid");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}


	public static void navigateGetStartedModal(WebDriver driver, Properties properties, ExtentTest test) throws Exception{

		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			pageObjects.ICON.WelcomePage WelcomePage=(pageObjects.ICON.WelcomePage)BasePage.getWebPage(pageObjects.ICON.WelcomePage.PAGE, driver);
			  
			action = "WelcomePage - [GetStarted Modal]";	
					
			WelcomePage.click_ViewOrSubmitImmsButton(properties);
			
			action = "Welcome Page - [Personal Device Button]";
			if(WelcomePage.verifyPresent_PersonalDeviceButton(driver, properties)==null){
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "Welcome Page - [Public Device Button]";
			if(WelcomePage.verifyPresent_PublicDeviceButton(driver, properties)==null){
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
  

		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void navigatePersonalDevice(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			pageObjects.ICON.WelcomePage WelcomePage=(pageObjects.ICON.WelcomePage)BasePage.getWebPage(pageObjects.ICON.WelcomePage.PAGE, driver);
			pageObjects.ICON.TermsOfUsePage TermsOfUsePage=(pageObjects.ICON.TermsOfUsePage)BasePage.getWebPage(pageObjects.ICON.TermsOfUsePage.PAGE, driver);
			action = "ICON [WelcomePage - GetStarted Modal: Select Personal Device]";	
			
			if(WelcomePage.verifyPresent_PersonalDeviceButton(driver, properties)==null){
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			WelcomePage.click_PersonalDeviceButton(properties);

			action = "Terms of Use - [Accept Use Policy Button]";
			if(TermsOfUsePage.verifyPresent_AcceptUsePolicyButton(driver, properties)==null){
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "Terms of Use - [Decline Use Policy Button]";
			if(TermsOfUsePage.verifyPresent_DeclineUsePolicyButton(driver, properties)==null){
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigatePublicDevice(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{

			pageObjects.ICON.WelcomePage WelcomePage=(pageObjects.ICON.WelcomePage)BasePage.getWebPage(pageObjects.ICON.WelcomePage.PAGE, driver);
			pageObjects.ICON.TermsOfUsePage TermsOfUsePage=(pageObjects.ICON.TermsOfUsePage)BasePage.getWebPage(pageObjects.ICON.TermsOfUsePage.PAGE, driver);
			action = "ICON [WelcomePage - GetStarted Modal: Select Public Device]";	
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOf(WelcomePage.getElement_PublicDeviceButton(driver, properties)));
			WelcomePage.click_PublicDeviceButton(properties);
			
			action = "Terms of Use - [Accept Use Policy Button]";
			if(TermsOfUsePage.verifyPresent_AcceptUsePolicyButton(driver, properties)==null){
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "Terms of Use - [Decline Use Policy Button]";
			if(TermsOfUsePage.verifyPresent_DeclineUsePolicyButton(driver, properties)==null){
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
