package appModules.Panorama;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class PanoramaDashboardAction extends BaseAction{	

	public static void NavigateToPHIX(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		try{
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
			  
			  action = "PanoramaDashboard [PHIX Link]";
			  panoramaDashboardPage.click_PHIXLink();
			  Thread.sleep(Properties.waitLong);			  
//			  for(int i=0;i<=Properties.numberOfRetries; i++){
//				  panoramaDashboardPage.click_PHIXLink_JavascriptExecutor(driver);
//				  System.out.println(action + " - click_PHIXLink_JavascriptExecutor[# " + Integer.toString(i) + "]");
//				  Thread.sleep(2000);
//				  if(panoramaDashboardPage.verifyPresent_PHIXLink()==null){
//					  System.out.println(action + " cleared");
//					  test.pass(action + " - entered");
//					  break;
//				  }			  
//			  }
			  test.pass(action + " - clicked");			  

			  //Switch window: Panorama-IMMU-AUP
			  action = "PanoramaDashboard [PHIX Window]";
			  if (appModules.BaseAction.waitForWindow(driver, "phix")){
				  test.pass(action + " - switch");
			  }else {
				  throw new Exception(action);
			  };		  
			  
			  appModules.BaseAction.clickOverridelink(driver);
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateToINV(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		try{
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
			  
			  action = "PanoramaDashboard [Inventory Button]";
			  panoramaDashboardPage.click_InventoryButton();
			  Thread.sleep(Properties.waitShort);			  
//			  for(int i=0;i<=Properties.numberOfRetries; i++){
//				  panoramaDashboardPage.click_PHIXLink_JavascriptExecutor(driver);
//				  System.out.println(action + " - click_PHIXLink_JavascriptExecutor[# " + Integer.toString(i) + "]");
//				  Thread.sleep(2000);
//				  if(panoramaDashboardPage.verifyPresent_PHIXLink()==null){
//					  System.out.println(action + " cleared");
//					  test.pass(action + " - entered");
//					  break;
//				  }			  
//			  }
			  test.pass(action + " - clicked");			  
		  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateToIMM(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		try{
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
			  
			  action = "PanoramaDashboard [Immunizatio Button]";
			  panoramaDashboardPage.click_ImmunizationButton();
			  Thread.sleep(Properties.waitShort);			  
			  test.pass(action + " - clicked");			  
		  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void VarifyDashboard(WebDriver driver,ExtentTest test, String title, String version) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
			  
			  Util.initResultSwitch(true);
			  
			  action = "DashboardPage [PageTitle]" + " " + title;
			  if(panoramaDashboardPage.verifyPresent_PageTitleLabel()!= null) {
				  if(panoramaDashboardPage.getElement_PageTitleLabel().getText().contains(title)) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + panoramaDashboardPage.getText_PageTitleLabel() 
					  				+ "] doesn't match expected [" + title + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "DashboardPage [Panorama Version]" + " " + version;
			  if(panoramaDashboardPage.verifyPresent_DashBoardVersionLabel()!= null) {
				  if(panoramaDashboardPage.verifyText_DashBoardVersionLabel(version)) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + panoramaDashboardPage.getText_DashBoardVersionLabel() 
					  				+ "] doesn't match expected [" + version + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  	
			  action = "DashboardPage [SDL]";
			  if(panoramaDashboardPage.verifyPresent_SDLWebElement()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "DashboardPage [WorkloadButton]";
			  if(panoramaDashboardPage.verifyPresent_WorkloadButton()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "DashboardPage [ReportingButton]";
			  if(panoramaDashboardPage.verifyPresent_ReportingButton()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "DashboardPage [DocMngtButton]";
			  if(panoramaDashboardPage.verifyPresent_DocMngtButton()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "DashboardPage [ScreenFlowButton]";
			  if(panoramaDashboardPage.verifyPresent_ScreenFlowButton()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void VarifyDashboardHelp(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
			pageObjects.Panorama.IMM_HelpWindow helpWindow=(pageObjects.Panorama.IMM_HelpWindow)BasePage.getWebPage(pageObjects.Panorama.IMM_HelpWindow.PAGE, driver);  
			  Util.initResultSwitch(true);
			  
			  action = "DashboardPage [Help] Link Available";
			  if(panoramaDashboardPage.verifyPresent_HelpTopLink()!= null) {
				  if(panoramaDashboardPage.verifyText_HelpTopLink(panoramaDashboardPage.defaultvalue_HelpTopLink())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + panoramaDashboardPage.getText_HelpTopLink() 
					  				+ "] doesn't match expected [" + panoramaDashboardPage.defaultvalue_HelpTopLink() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "DashboardPage [Help] Click on Link";
			  try{
				  panoramaDashboardPage.click_HelpTopLink();
				  test.pass(action + " - clicked");
			  }catch (Exception e){
					test.fail(action + " - failed");
					throw e;
				}
			  	
			  action = "Help Window [Panorama Logo]";
			  String winHandleBefore = driver.getWindowHandle();
			  
			  for(String winHandle : driver.getWindowHandles()){
				    driver.switchTo().window(winHandle);
				}
			  
			  if(helpWindow.verifyPresent_LogoWebElement()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [IMM Online Help Link]";
			  if(helpWindow.verifyPresent_IMMOnlineHelpLink()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [IMM Knowledge Base Link]";
			  if(helpWindow.verifyPresent_IMMKnowledgeBaseLink()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [INV Online Help Link]";
			  if(helpWindow.verifyPresent_INVOnlineHelpLink()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [INVKnowledgeBaseLink]";
			  if(helpWindow.verifyPresent_INVKnowledgeBaseLink()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [INVOGPMSSOnlineHelpLink]";
			  if(helpWindow.verifyPresent_INVOGPMSSOnlineHelpLink()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			
			  action = "Help Window [Contact Us Link]";
			  if(helpWindow.verifyPresent_ContactUsLink()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  driver.close();
			  driver.switchTo().window(winHandleBefore);
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void VarifyDashboardHelpDesk(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
			pageObjects.Panorama.IMM_HelpWindow helpWindow=(pageObjects.Panorama.IMM_HelpWindow)BasePage.getWebPage(pageObjects.Panorama.IMM_HelpWindow.PAGE, driver);  
			  Util.initResultSwitch(true);
			  
			  action = "DashboardPage [Help Desk] Link Available";
			  if(panoramaDashboardPage.verifyPresent_HelpDeskLink()!= null) {
				  if(panoramaDashboardPage.verifyText_HelpDeskLink(panoramaDashboardPage.defaultvalue_HelpDeskLink())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + panoramaDashboardPage.getText_HelpDeskLink() 
					  				+ "] doesn't match expected [" + panoramaDashboardPage.defaultvalue_HelpDeskLink() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "DashboardPage [Help Desk] Click on Link";
			  try{
				  panoramaDashboardPage.click_HelpDeskLink();
				  test.pass(action + " - clicked");
			  }catch (Exception e){
					test.fail(action + " - failed");
					throw e;
				}
			  	
			  action = "Help Window [Panorama Logo]";
			  String winHandleBefore = driver.getWindowHandle();
			  
			  for(String winHandle : driver.getWindowHandles()){
				    driver.switchTo().window(winHandle);
				}
			  
			  if(helpWindow.verifyPresent_LogoWebElement()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [IMM Online Help Link]";
			  if(helpWindow.verifyPresent_IMMOnlineHelpLink()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [IMM Knowledge Base Link]";
			  if(helpWindow.verifyPresent_IMMKnowledgeBaseLink()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [INV Online Help Link]";
			  if(helpWindow.verifyPresent_INVOnlineHelpLink()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [INVKnowledgeBaseLink]";
			  if(helpWindow.verifyPresent_INVKnowledgeBaseLink()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [INVOGPMSSOnlineHelpLink]";
			  if(helpWindow.verifyPresent_INVOGPMSSOnlineHelpLink()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [Contact Us Link]";
			  if(helpWindow.verifyPresent_ContactUsLink()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  driver.close();
			  driver.switchTo().window(winHandleBefore);
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void VarifyDashboardContactUs(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
			pageObjects.Panorama.IMM_ContactUsWindow contactUsWindow=(pageObjects.Panorama.IMM_ContactUsWindow)BasePage.getWebPage(pageObjects.Panorama.IMM_ContactUsWindow.PAGE, driver);  
			  Util.initResultSwitch(true);
			  
			  action = "DashboardPage [Contact Us top] Link Available";
			  if(panoramaDashboardPage.verifyPresent_ContactUsTopLink()!= null) {
				  if(panoramaDashboardPage.verifyText_ContactUsTopLink(panoramaDashboardPage.defaultvalue_ContactUsTopLink())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + panoramaDashboardPage.getText_ContactUsTopLink() 
					  				+ "] doesn't match expected [" + panoramaDashboardPage.defaultvalue_ContactUsTopLink() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "DashboardPage [Contact Us top] Click on Link";
			  try{
				  panoramaDashboardPage.click_ContactUsTopLink();
				  test.pass(action + " - clicked");
			  }catch (Exception e){
					test.fail(action + " - failed");
					throw e;
				}
			  	
			  action = "Contact Us Window [Title]";
			  String winHandleBefore = driver.getWindowHandle();
			  
			  for(String winHandle : driver.getWindowHandles()){
				    driver.switchTo().window(winHandle);
				}
			  
			  if(contactUsWindow.verifyPresent_ContactUsBannerLabel()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Contact Us Window [Close button]";
			  if(contactUsWindow.verifyPresent_CloseXButton()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  driver.close();
			  driver.switchTo().window(winHandleBefore);
			  
			  action = "DashboardPage [Contact Us bottom] Link Available";
			  if(panoramaDashboardPage.verifyPresent_ContactUsBottomLink()!= null) {
				  if(panoramaDashboardPage.verifyText_ContactUsBottomLink(panoramaDashboardPage.defaultvalue_ContactUsBottomLink())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + panoramaDashboardPage.getText_ContactUsBottomLink() 
					  				+ "] doesn't match expected [" + panoramaDashboardPage.defaultvalue_ContactUsBottomLink() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "DashboardPage [Contact Us bottom] Click on Link";
			  try{
				  panoramaDashboardPage.click_ContactUsBottomLink();
				  test.pass(action + " - clicked");
			  }catch (Exception e){
					test.fail(action + " - failed");
					throw e;
				}
			  	
			  action = "Contact Us Window [Title]";
			  winHandleBefore = driver.getWindowHandle();
			  
			  for(String winHandle : driver.getWindowHandles()){
				    driver.switchTo().window(winHandle);
				}
			  
			  if(contactUsWindow.verifyPresent_ContactUsBannerLabel()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Contact Us Window [Close button]";
			  if(contactUsWindow.verifyPresent_CloseXButton()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  driver.close();
			  driver.switchTo().window(winHandleBefore);
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void VerifyPHIXWindow(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
			pageObjects.PHIX.PHIXDashboardPage PHIXDashboardPage=PageFactory.initElements(driver, pageObjects.PHIX.PHIXDashboardPage.class);
			  
			action = "DashboardPage [Extension Links: PHIX] Click on Link";
			try{
				panoramaDashboardPage.click_PHIXLink();
				test.pass(action + " - clicked");
			}catch (Exception e){
				test.fail(action + " - failed");
				throw e;
			}
			
			action = "PHIX Window [HeaderTitleLabel]";
			String winHandleBefore = driver.getWindowHandle();
		  
			for(String winHandle : driver.getWindowHandles()){
			    driver.switchTo().window(winHandle);
			}
			
			if(PHIXDashboardPage.verifyPresent_HeaderTitleLabel()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "PHIX Window [FileUploadButton]";
			if(PHIXDashboardPage.verifyPresent_FileUploadButton()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "PHIX Window [GridFilterSourceTextBox]";
			if(PHIXDashboardPage.verifyPresent_GridFilterSourceTextBox()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "PHIX Window [ClientGridWebElement]";
			if(PHIXDashboardPage.verifyPresent_ClientGridWebElement()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "PHIX Window [ClientGridHeaders]";
			if(PHIXDashboardPage.verifyPresent_ClientGridHeadersWebElement()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			driver.close();
			driver.switchTo().window(winHandleBefore);  
			
	 	}catch (Exception e){
	 		test.fail(action + " - failed");
	 		throw e;
	 	}
	}
	
	public static void VerifySTIXWindow(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
			//pageObjects.STIX.FilesPage STIXFilesPage=PageFactory.initElements(driver, pageObjects.STIX.FilesPage.class);
			
			action = "DashboardPage [Extension Links: STIX] Click on Link";
			try{
				panoramaDashboardPage.click_STIXLink();
				test.pass(action + " - clicked");
			}catch (Exception e){
				test.fail(action + " - failed");
				throw e;
			}
			
			String winHandleBefore = driver.getWindowHandle();
		  
			for(String winHandle : driver.getWindowHandles()){
			    driver.switchTo().window(winHandle);
			}
		  
			pageObjects.STIX.FilesPage STIXFilesPage=(pageObjects.STIX.FilesPage)BasePage.getWebPage(pageObjects.STIX.FilesPage.PAGE, driver);

			action = "STIX Window [Files Button]";
			if(STIXFilesPage.verifyPresent_FilesButton()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "STIX Window [Schools Button]";
			if(STIXFilesPage.verifyPresent_SchoolsButton()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "STIX Window [Students Button]";
			if(STIXFilesPage.verifyPresent_StudentsButton()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "STIX Window [StudentDetails Button]";
			if(STIXFilesPage.verifyPresent_StudentDetailsButton()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "STIX Window [Messages Button]";
			if(STIXFilesPage.verifyPresent_SchoolsButton()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			driver.close();
			driver.switchTo().window(winHandleBefore);
			
		}catch (Exception e){
	 		test.fail(action + " - failed");
	 		throw e;
	 	}
	}
	
	public static void VerifyOIAWindow(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
			//pageObjects.OIA.WelcomePage OIAWelcomePage=(pageObjects.OIA.WelcomePage)BasePage.getWebPage(pageObjects.OIA.WelcomePage.PAGE, driver);
			
			action = "DashboardPage [Extension Links: OIA] Click on Link";
			try{
				panoramaDashboardPage.click_OIAAdminLink();
				test.pass(action + " - clicked");
			}catch (Exception e){
				test.fail(action + " - failed");
				throw e;
			}
			
			String winHandleBefore = driver.getWindowHandle();
			  
			for(String winHandle : driver.getWindowHandles()){
			    driver.switchTo().window(winHandle);
			}
			
			pageObjects.OIA.WelcomePage OIAWelcomePage=(pageObjects.OIA.WelcomePage)BasePage.getWebPage(pageObjects.OIA.WelcomePage.PAGE, driver);

			action = "OIA Window [Header Title Label]";
			if(OIAWelcomePage.verifyPresent_HeaderTitleLabel()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIA Window [NOVA Button]";
			if(OIAWelcomePage.verifyPresent_NOVAButton()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIA Window [IFIS Button]";
			if(OIAWelcomePage.verifyPresent_IFISButton()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIA Window [Support Button]";
			if(OIAWelcomePage.verifyPresent_SupportButton()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIA Window [Requisition Button]";
			if(OIAWelcomePage.verifyPresent_RequisitionButton()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIA Window [Product Button]";
			if(OIAWelcomePage.verifyPresent_ProductButton()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIA Window [BackToPanorama Button]";
			if(OIAWelcomePage.verifyPresent_BackToPanoramaButton()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			driver.close();
			driver.switchTo().window(winHandleBefore);
			
		}catch (Exception e){
	 		test.fail(action + " - failed");
	 		throw e;
	 	}
	}

	public static void VerifyExtensionLinks(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
			
			action = "DashboardPage [Extension Links: STIX] STIX Link Available";
			if(panoramaDashboardPage.verifyPresent_STIXLink() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + "- verified");
			}
			
			//PHIX Link locator contains a preceding whitespace in PPE 
			//versus no preceding whitespace in DTE
			action = "DashboardPage [Extension Links: PHIX] PHIX Link Available";
			if(panoramaDashboardPage.verifyPresent_PHIXLink() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + "- verified");
			}
			
			action = "DashboardPage [Extension Links: OIA] OIA Link Available";
			if(panoramaDashboardPage.verifyPresent_OIAAdminLink() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + "- verified");
			}
			
			action = "DashboardPage [Extension Links: OIIDPINTool] OIIDPINTool Link Available";
			if(panoramaDashboardPage.verifyPresent_OIIDPINToolLink() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + "- verified");
			}
			
		} catch (Exception e){
	 		test.fail(action + " - failed");
	 		throw e;
	 	}
	}
	
	public static void VerifyOIIDPINToolWindow(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
			//pageObjects.OIIDPINTool.SearchPage OIIDPINToolSearchPage=(pageObjects.OIIDPINTool.SearchPage)BasePage.getWebPage(pageObjects.OIIDPINTool.SearchPage.PAGE, driver);
			
			action = "DashboardPage [Extension Links: OIIDPINTool] Click on Link";
			try{
				panoramaDashboardPage.click_OIIDPINToolLink();
				test.pass(action + " - clicked");
			}catch (Exception e){
				test.fail(action + " - failed");
				throw e;
			}
			
			String winHandleBefore = driver.getWindowHandle();
			  
			for(String winHandle : driver.getWindowHandles()){
			    driver.switchTo().window(winHandle);
			}
			
			pageObjects.OIIDPINTool.SearchPage OIIDPINToolSearchPage=(pageObjects.OIIDPINTool.SearchPage)BasePage.getWebPage(pageObjects.OIIDPINTool.SearchPage.PAGE, driver);

			action = "OIIDPINTool Window [Header Title Label]";
			if(OIIDPINToolSearchPage.verifyPresent_HeaderTitleLabel()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIIDPINTool Window [OIIDSearch TextBox]";
			if(OIIDPINToolSearchPage.verifyPresent_OIIDSearchTextBox()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIIDPINTool Window [OIIDSearch Button]";
			if(OIIDPINToolSearchPage.verifyPresent_OIIDSearchButton()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIIDPINTool Window [OIIDClear Button]";
			if(OIIDPINToolSearchPage.verifyPresent_OIIDClearButton()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIIDPINTool Window [ResetPIN Button]";
			if(OIIDPINToolSearchPage.verifyPresent_ResetPINButton()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIIDPINTool Window [UpdateEmail Button]";
			if(OIIDPINToolSearchPage.verifyPresent_UpdateEmailButton()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIIDPINTool Window [DisablePIN Button]";
			if(OIIDPINToolSearchPage.verifyPresent_DisablePINButton()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIIDPINTool Window [ClientTab Button]";
			if(OIIDPINToolSearchPage.verifyPresent_ClientTabButton()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIIDPINTool Window [LoginAttempts Button]";
			if(OIIDPINToolSearchPage.verifyPresent_LoginAttemptsButton()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIIDPINTool Window [LastRequestHistory Button]";
			if(OIIDPINToolSearchPage.verifyPresent_LastRequestHistoryButton()!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
		} catch (Exception e){
	 		test.fail(action + " - failed");
	 		throw e;
	 	}
	}
}
