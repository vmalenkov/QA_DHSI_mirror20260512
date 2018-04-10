package appModules.ICON;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;


import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;

public class WelcomePageAction extends BaseAction{	
	
	public static void navigateWelcomePage(WebDriver driver,ExtentTest test, String URL) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
			  
			  action = "ICON [WelcomePage - PHULogo]";	
			  driver.navigate().to(URL);
	 		  if(WelcomePage.verifyPresent_PHULogoWebElement()!= null){	
				  test.pass(action + " - navigated [" + URL + "]");
			  }else{
				  test.fail(action + " - cannot navigate [" + URL + "]");
			  }			  
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void verifyWellcomePage_PHULogo(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
			  
			  action = "ICON [WelcomePage - PHULogo]";			  
			  if(WelcomePage.verifyPresent_PHULogoWebElement()!= null){	
				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");

			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void verifyWellcomePage_PHUName(WebDriver driver,ExtentTest test,String phuName) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
			  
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
	
	public static void verifyWellcomePage_Sections(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
			  
			  action = "ICON [WelcomePage - 'Use this site to view and update your immunization record']";			  
			  if(WelcomePage.verifyPresent_UseThisSiteLabel()!= null){	
				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");
			  }
			  
			  action = "ICON [WelcomePage - 'An Ontario Immunization ID and PIN let you do more, faster!']";			  
			  if(WelcomePage.verifyPresent_OntarioImmIDPINLabel()!= null){	
				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");
			  }
			  
			  action = "ICON [WelcomePage - 'Don't have an Ontario Immunization ID and PIN?']";			  
			  if(WelcomePage.verifyPresent_DontHaveOntarioImmIDPINLabel()!= null){	
				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");
			  }
			  
			  action = "ICON [WelcomePage - 'Ontario's Immunization Schedule']";			  
			  if(WelcomePage.verifyPresent_OntarioImmScheduleLabel()!= null){	
				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");
			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void verifyWellcomePage_Hyperlinks(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
			  
			  action = "ICON [WelcomePage - 'Immunization of Schools Pupil Act, 1990 (ISPA)']";			  
			  if(WelcomePage.verifyPresent_ImmunizationSchoolsPupilActLink()!= null){	
				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");
			  }
			  
			  action = "ICON [WelcomePage - 'Child Care and Early Years Act, 2014 (CCEYA).']";			  
			  if(WelcomePage.verifyPresent_ChildCareActLink()!= null){	
				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");
			  }
			  
			  action = "ICON [WelcomePage - 'View an immunization record (Yellow Card)']";			  
			  if(WelcomePage.verifyPresent_ViewYellowCardButton()!= null){	
				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");
			  }
			  
			  action = "ICON [WelcomePage - 'Check for needed and upcoming immunizations']";			  
			  if(WelcomePage.verifyPresent_CheckUpcomingImmButton()!= null){	
				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");
			  }
			  
			  action = "ICON [WelcomePage - 'Learn more']";			  
			  if(WelcomePage.verifyPresent_LearnMoreLink()!= null){	
				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");
			  }
			  
			  action = "ICON [WelcomePage - 'Ontario Immunization ID and PIN']";			  
			  if(WelcomePage.verifyPresent_OntarioImmunizationIDandPINLink()!= null){	
				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");
			  }
			  
			  action = "ICON [WelcomePage - 'Submit immunizations and additional information']";			  
			  if(WelcomePage.verifyPresent_AuthSubmitImmButton()!= null){	
				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");
			  }
			  
			  action = "ICON [WelcomePage - 'Download Printable Schedule']";			  
			  if(WelcomePage.verifyPresent_DownloadPrintableScheduleLink()!= null){	
				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");
			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void verifyPHUHomePageNavigate(WebDriver driver,ExtentTest test, String phuName, String reportFolder) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
			  
			  action = "ICON [PHUNameLink]";			  
			  WelcomePage.click_PHUNameLink();	
			  test.pass(action + " - clicked");
			  
			  action = "ICON [PHUHomePage]";
			  if(driver.getPageSource().indexOf(phuName)>-1){
				  test.pass(action + " - navigated");
				  BaseAction.takeScreenShot(action, test, driver, reportFolder);
			  }else{
				  test.fail(action + " - not navigated [" + phuName + "]");
			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void verifyLanguageSelectLink(WebDriver driver,ExtentTest test, String phuName, String reportFolder) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
			  
			  action = "ICON [LanguageSelectLink]";			  
			  WelcomePage.click_LanguageSelectLink_Actions(driver);
			  test.pass(action + " - clicked");
			  
			  action = "ICON [PHUNameLink - Text]";
			  if(WelcomePage.verifyText_PHUNameLink(phuName)){
				  test.pass(action + " - language matches");
				  
			  }else{
				  test.fail(action + " - language actual [" + WelcomePage.getText_PHUNameLink() + "] doesn't match expected [" + phuName + "]");
			  }	
			  BaseAction.takeScreenShot(action, test, driver, reportFolder);
			  
			  //action = "ICON [LanguageSelectLink]";			  
			  //WelcomePage.click_LanguageSelectLink_Actions(driver);
			  //test.pass(action + " - clicked");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateImmunizationSchoolsPupilActLink(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
			  
			  action = "ICON [WelcomePage - ImmunizationSchoolsPupilActLink]";
			  
			  if(WelcomePage.verifyPresent_ImmunizationSchoolsPupilActLink()==null){
				  new Exception(action + "Error: ChildCareAct Link not found");
			  }
			  WelcomePage.verifyPresent_ImmunizationSchoolsPupilActLink().sendKeys ("");
			  
			  WelcomePage.click_ImmunizationSchoolsPupilActLink_Actions(driver);
			  test.pass(action + " - clicked");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateChildCareActLink(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
			  
			  action = "ICON [WelcomePage - navigateChildCareActLink]";	
			  
			  if(WelcomePage.verifyPresent_ChildCareActLink()==null){
				  new Exception(action + "Error: ChildCareAct Link not found");
			  }
			  WelcomePage.verifyPresent_ChildCareActLink().sendKeys ("");
			  
			  WelcomePage.click_ChildCareActLink_Actions(driver);
			  test.pass(action + " - clicked");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateViewYellowCardLink(WebDriver driver,ExtentTest test,String reportFolder) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
			  
			  action = "ICON [WelcomePage - YellowCardButton]";				  
			  if(WelcomePage.verifyPresent_ViewYellowCardButton()==null){
				  new Exception(action + "Error: not found");
			  }
			  WelcomePage.verifyPresent_ViewYellowCardButton().sendKeys ("");
			  
			  WelcomePage.click_ViewYellowCardButton_Actions(driver);
			  test.pass(action + " - clicked");
			  
			  action = "ICON [Modal MySelf]";			  
			  if(WelcomePage.verifyPresent_ModalMySelfButton()==null){
				  throw new Exception(action + "Error: not found");
			  }
			  test.pass(action + " - navigated");
			  BaseAction.takeScreenShot(action, test, driver, reportFolder);
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateCheckUpcomingImmButton(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
			  
			  action = "ICON [WelcomePage - CheckUpcomingImmButton]";				  
			  if(WelcomePage.verifyPresent_CheckUpcomingImmButton()==null){
				  new Exception(action + "Error: not found");
			  }
			  WelcomePage.verifyPresent_CheckUpcomingImmButton().sendKeys ("");
			  
			  WelcomePage.click_CheckUpcomingImmButton_Actions(driver);
			  test.pass(action + " - clicked");
			  
			  action = "ICON [Modal MySelf]";			  
			  if(WelcomePage.verifyPresent_ModalMySelfButton()==null){
				  throw new Exception(action + "Error: not found");
			  }
			  test.pass(action + " - navigated");
			  			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateAuthSubmitImmButton(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
			  
			  action = "ICON [WelcomePage - AuthSubmitImmButton]";				  
			  if(WelcomePage.verifyPresent_AuthSubmitImmButton()==null){
				  new Exception(action + "Error: not found");
			  }
			  WelcomePage.verifyPresent_AuthSubmitImmButton().sendKeys ("");
			  
			  WelcomePage.click_AuthSubmitImmButton_Actions(driver);
			  test.pass(action + " - clicked");
			  
			  action = "ICON [Modal MySelf]";			  
			  if(WelcomePage.verifyPresent_ModalMySelfButton()==null){
				  throw new Exception(action + "Error: not found");
			  }
			  test.pass(action + " - navigated");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateLearnMoreLink(WebDriver driver,ExtentTest test,String reportFolder) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
			  
			  action = "ICON [WelcomePage - LearnMoreLink]";				  
			  if(WelcomePage.verifyPresent_LearnMoreLink()==null){
				  new Exception(action + "Error: not found");
			  }
			  WelcomePage.verifyPresent_LearnMoreLink().sendKeys ("");
			  
			  WelcomePage.click_LearnMoreLink_Actions(driver);
			  test.pass(action + " - clicked");
			  
			  action = "ICON [Modal - LearnMore]";			  
			  if(WelcomePage.verifyPresent_ModalLearnMoreCloseButton()==null){
				  throw new Exception(action + "Error: not found");
			  }
			  test.pass(action + " - navigated");
			  BaseAction.takeScreenShot(action, test, driver, reportFolder);
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void closeModalLearnMore(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
			  
			  action = "ICON [Modal - LearnMoreCloseButton]";				  
			  if(WelcomePage.verifyPresent_ModalLearnMoreCloseButton()==null){
				  new Exception(action + "Error: not found");
			  }
			  WelcomePage.verifyPresent_ModalLearnMoreCloseButton().sendKeys ("");
			  
			  WelcomePage.click_ModalLearnMoreCloseButton_Actions(driver);
			  test.pass(action + " - clicked");		
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateOntarioImmunizationIDandPINLink(WebDriver driver,ExtentTest test,String reportFolder) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
			  
			  action = "ICON [WelcomePage - OntarioImmunizationIDandPINLink]";				  
			  if(WelcomePage.verifyPresent_OntarioImmunizationIDandPINLink()==null){
				  new Exception(action + "Error: not found");
			  }
			  WelcomePage.verifyPresent_OntarioImmunizationIDandPINLink().sendKeys ("");
			  
			  WelcomePage.click_OntarioImmunizationIDandPINLink_Actions(driver);
			  test.pass(action + " - clicked");
			  
			  action = "ICON [Modal LearnMore]";			  
			  if(WelcomePage.verifyPresent_ModalLearnMoreCloseButton()==null){
				  throw new Exception(action + "Error: not found");
			  }
			  test.pass(action + " - navigated");
			  BaseAction.takeScreenShot(action, test, driver, reportFolder);
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void verifyModalPopup(WebDriver driver,ExtentTest test,String reportFolder) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
			  
			  action = "ICON [WelcomePage/ModalPopup - ModalMySelfButton]";				  
			  if(WelcomePage.verifyPresent_ModalMySelfButton()==null){
				  new Exception(action + "Error: not found");
			  }
			  test.pass(action + " - verified");
			  
			  action = "ICON [WelcomePage/ModalPopup - ModalCloseButton]";				  
			  if(WelcomePage.verifyPresent_ModalCloseButton()==null){
				  new Exception(action + "Error: not found");
			  }
			  test.pass(action + " - verified");
			  BaseAction.takeScreenShot(action, test, driver, reportFolder);
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void closeModalPopup(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
			  
			  action = "ICON [WelcomePage - ModalCloseButton]";				  
			  if(WelcomePage.verifyPresent_ModalCloseButton()==null){
				  new Exception(action + "Error: not found");
			  }
			  WelcomePage.verifyPresent_ModalCloseButton().sendKeys ("");
			  
			  WelcomePage.click_ModalCloseButton_Actions(driver);
			  test.pass(action + " - clicked");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateDownloadPrintableScheduleLink(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
			  
			  action = "ICON [WelcomePage - DownloadPrintableSchedule Link]";	
			  
			  if(WelcomePage.verifyPresent_DownloadPrintableScheduleLink()==null){
				  new Exception(action + "Error: DownloadPrintableSchedule Link not found");
			  }
			  WelcomePage.verifyPresent_DownloadPrintableScheduleLink().sendKeys ("");
			  
			  WelcomePage.click_DownloadPrintableScheduleLink_Actions(driver);
			  test.pass(action + " - clicked");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateScrollToTopButton(WebDriver driver,ExtentTest test,String reportFolder) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
			  
			  action = "ICON [WelcomePage - ScrollToTop Button]";				  
			  if(WelcomePage.verifyPresent_ScrollToTopButton()==null){
				  new Exception(action + "Error: not found");
			  }
			  WelcomePage.verifyPresent_ScrollToTopButton().sendKeys ("");
			  
			  WelcomePage.click_ScrollToTopButton_Actions(driver);
			  test.pass(action + " - clicked");
			  
			  BaseAction.takeScreenShot(action, test, driver, reportFolder);
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigatePHUPhoneLink(WebDriver driver,ExtentTest test,String reportFolder) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
			  
			  action = "ICON [WelcomePage - PHUPhone Link]";				  
			  if(WelcomePage.verifyPresent_PHUPhoneLink()==null){
				  new Exception(action + "Error: not found");
			  }
			  WelcomePage.verifyPresent_PHUPhoneLink().sendKeys ("");
			  
			  WelcomePage.click_PHUPhoneLink_Actions(driver);
			  test.pass(action + " - clicked");
			  
			  BaseAction.takeScreenShot(action, test, driver, reportFolder);
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void validatePHUPhoneLink(WebDriver driver,ExtentTest test,String reportFolder) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
			  
			  action = "ICON [WelcomePage - PHUPhone Link]";				  
			  if(WelcomePage.verifyPresent_PHUPhoneLink()==null){
				  new Exception(action + "Error: not found");
			  }
			  test.pass(action + " - valid");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateImmSubmit(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
		  
			  action = "ICON [WelcomePage AnonSubmit]";			  
			  WelcomePage.click_SubmitImmunizationsButton_Actions(driver);	
			  test.pass(action + " - clicked");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateModalMySelfButton(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);			  
			  
			  action = "ICON [Modal MySelfButton]";			  
			  WelcomePage.click_ModalMySelfButton();
			  test.pass(action + " - clicked");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateModalDependentButton(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);			  
			  
			  action = "ICON [Modal DependentButton]";			  
			  WelcomePage.click_ModalDependentButton();
			  test.pass(action + " - clicked");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void acceptModalUsePolicy(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
			  
			  action = "ICON [Accept Use Policy]";			  
			  WelcomePage.click_AcceptUsePolicyButton_JavascriptExecutor(driver);
			  test.pass(action + " - accepted");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void declineModalUsePolicy(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.WelcomePage WelcomePage=PageFactory.initElements(driver, pageObjects.ICON.WelcomePage.class);
			  
			  action = "ICON [Accept Use Policy]";			  
			  WelcomePage.click_DeclineUsePolicyButton_JavascriptExecutor(driver);
			  test.pass(action + " - accepted");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
}
