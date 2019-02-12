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

	public static void NavigateToPHIX(WebDriver driver,Properties properties,ExtentTest test) throws Exception{
		String action = "";
		try{
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
			  
			  action = "PanoramaDashboard [PHIX Link]";
			  panoramaDashboardPage.click_PHIXLink(properties);
			  Thread.sleep(properties.waitLong);			  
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
			  if (appModules.BaseAction.waitForWindow(driver, "phix",properties)){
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
	
	public static void NavigateToINV(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
			  
			  action = "PanoramaDashboard [Inventory Button]";
			  panoramaDashboardPage.click_InventoryButton(properties);
			  Thread.sleep(properties.waitShort);			  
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
	
	public static void NavigateToIMM(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
			  
			  action = "PanoramaDashboard [Immunizatio Button]";
			  panoramaDashboardPage.click_ImmunizationButton(properties);
			  Thread.sleep(properties.waitShort);			  
			  test.pass(action + " - clicked");			  
		  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void VarifyDashboard(WebDriver driver, Properties properties, ExtentTest test, String title, String version) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
			  
			  Util.initResultSwitch(true);
			  
			  action = "DashboardPage [PageTitle]" + " " + title;
			  if(panoramaDashboardPage.verifyPresent_PageTitleLabel(driver,properties)!= null) {
				  if(panoramaDashboardPage.getElement_PageTitleLabel(driver, properties).getText().contains(title)) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + panoramaDashboardPage.getText_PageTitleLabel() 
					  				+ "] doesn't match expected [" + title + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "DashboardPage [Panorama Version]" + " " + version;
			  if(panoramaDashboardPage.verifyPresent_DashBoardVersionLabel(driver,properties)!= null) {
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
			  if(panoramaDashboardPage.verifyPresent_SDLWebElement(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "DashboardPage [WorkloadButton]";
			  if(panoramaDashboardPage.verifyPresent_WorkloadButton(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "DashboardPage [ReportingButton]";
			  if(panoramaDashboardPage.verifyPresent_ReportingButton(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "DashboardPage [DocMngtButton]";
			  if(panoramaDashboardPage.verifyPresent_DocMngtButton(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "DashboardPage [ScreenFlowButton]";
			  if(panoramaDashboardPage.verifyPresent_ScreenFlowButton(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void VarifyDashboardHelp(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
			pageObjects.Panorama.IMM_HelpWindow helpWindow=(pageObjects.Panorama.IMM_HelpWindow)BasePage.getWebPage(pageObjects.Panorama.IMM_HelpWindow.PAGE, driver);  
			  Util.initResultSwitch(true);
			  
			  action = "DashboardPage [Help] Link Available";
			  if(panoramaDashboardPage.verifyPresent_HelpTopLink(driver,properties)!= null) {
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
				  panoramaDashboardPage.click_HelpTopLink(properties);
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
			  
			  if(helpWindow.verifyPresent_LogoWebElement(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [IMM Online Help Link]";
			  if(helpWindow.verifyPresent_IMMOnlineHelpLink(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [IMM Knowledge Base Link]";
			  if(helpWindow.verifyPresent_IMMKnowledgeBaseLink(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [INV Online Help Link]";
			  if(helpWindow.verifyPresent_INVOnlineHelpLink(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [INVKnowledgeBaseLink]";
			  if(helpWindow.verifyPresent_INVKnowledgeBaseLink(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [INVOGPMSSOnlineHelpLink]";
			  if(helpWindow.verifyPresent_INVOGPMSSOnlineHelpLink(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			
			  action = "Help Window [Contact Us Link]";
			  if(helpWindow.verifyPresent_ContactUsLink(driver,properties)!=null) {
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
	
	public static void VarifyDashboardHelpDesk(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
			pageObjects.Panorama.IMM_HelpWindow helpWindow=(pageObjects.Panorama.IMM_HelpWindow)BasePage.getWebPage(pageObjects.Panorama.IMM_HelpWindow.PAGE, driver);  
			  Util.initResultSwitch(true);
			  
			  action = "DashboardPage [Help Desk] Link Available";
			  if(panoramaDashboardPage.verifyPresent_HelpDeskLink(driver,properties)!= null) {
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
				  panoramaDashboardPage.click_HelpDeskLink(properties);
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
			  
			  if(helpWindow.verifyPresent_LogoWebElement(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [IMM Online Help Link]";
			  if(helpWindow.verifyPresent_IMMOnlineHelpLink(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [IMM Knowledge Base Link]";
			  if(helpWindow.verifyPresent_IMMKnowledgeBaseLink(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [INV Online Help Link]";
			  if(helpWindow.verifyPresent_INVOnlineHelpLink(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [INVKnowledgeBaseLink]";
			  if(helpWindow.verifyPresent_INVKnowledgeBaseLink(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [INVOGPMSSOnlineHelpLink]";
			  if(helpWindow.verifyPresent_INVOGPMSSOnlineHelpLink(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [Contact Us Link]";
			  if(helpWindow.verifyPresent_ContactUsLink(driver,properties)!=null) {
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
	
	public static void VarifyDashboardContactUs(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
			pageObjects.Panorama.IMM_ContactUsWindow contactUsWindow=(pageObjects.Panorama.IMM_ContactUsWindow)BasePage.getWebPage(pageObjects.Panorama.IMM_ContactUsWindow.PAGE, driver);  
			  Util.initResultSwitch(true);
			  
			  action = "DashboardPage [Contact Us top] Link Available";
			  if(panoramaDashboardPage.verifyPresent_ContactUsTopLink(driver,properties)!= null) {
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
				  panoramaDashboardPage.click_ContactUsTopLink(properties);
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
			  
			  if(contactUsWindow.verifyPresent_ContactUsBannerLabel(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Contact Us Window [Close button]";
			  if(contactUsWindow.verifyPresent_CloseXButton(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  driver.close();
			  driver.switchTo().window(winHandleBefore);
			  
			  action = "DashboardPage [Contact Us bottom] Link Available";
			  if(panoramaDashboardPage.verifyPresent_ContactUsBottomLink(driver,properties)!= null) {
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
				  panoramaDashboardPage.click_ContactUsBottomLink(properties);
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
			  
			  if(contactUsWindow.verifyPresent_ContactUsBannerLabel(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Contact Us Window [Close button]";
			  if(contactUsWindow.verifyPresent_CloseXButton(driver,properties)!=null) {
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
	
	public static void VerifyPHIXWindow(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
		//	pageObjects.PHIX.PHIXDashboardPage PHIXDashboardPage=PageFactory.initElements(driver, pageObjects.PHIX.PHIXDashboardPage.class);
			pageObjects.PHIX.PHIXDashboardPage PHIXDashboardPage=(pageObjects.PHIX.PHIXDashboardPage)BasePage.getWebPage(pageObjects.PHIX.PHIXDashboardPage.PAGE, driver);  
			action = "DashboardPage [Extension Links: PHIX] Click on Link";
			try{
				panoramaDashboardPage.click_PHIXLink(properties);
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
			
			if(PHIXDashboardPage.verifyPresent_HeaderTitleLabel(driver,properties)!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "PHIX Window [FileUploadButton]";
			if(PHIXDashboardPage.verifyPresent_FileUploadButton(driver,properties)!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "PHIX Window [GridFilterSourceTextBox]";
			if(PHIXDashboardPage.verifyPresent_GridFilterSourceTextBox(driver,properties)!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "PHIX Window [ClientGridWebElement]";
			if(PHIXDashboardPage.verifyPresent_ClientGridWebElement(driver,properties)!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "PHIX Window [ClientGridHeaders]";
			if(PHIXDashboardPage.verifyPresent_ClientGridHeadersWebElement(driver,properties)!=null) {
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
	
	public static void VerifySTIXWindow(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
			//pageObjects.STIX.FilesPage STIXFilesPage=PageFactory.initElements(driver, pageObjects.STIX.FilesPage.class);
			
			action = "DashboardPage [Extension Links: STIX] Click on Link";
			try{
				panoramaDashboardPage.click_STIXLink(properties);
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
			if(STIXFilesPage.verifyPresent_FilesButton(driver,properties)!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "STIX Window [Schools Button]";
			if(STIXFilesPage.verifyPresent_SchoolsButton(driver,properties)!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "STIX Window [Students Button]";
			if(STIXFilesPage.verifyPresent_StudentsButton(driver,properties)!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "STIX Window [StudentDetails Button]";
			if(STIXFilesPage.verifyPresent_StudentDetailsButton(driver,properties)!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "STIX Window [Messages Button]";
			if(STIXFilesPage.verifyPresent_SchoolsButton(driver,properties)!=null) {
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
	
	public static void VerifyOIAWindow(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
			//pageObjects.OIA.WelcomePage OIAWelcomePage=(pageObjects.OIA.WelcomePage)BasePage.getWebPage(pageObjects.OIA.WelcomePage.PAGE, driver);
			
			action = "DashboardPage [Extension Links: OIA] Click on Link";
			try{
				panoramaDashboardPage.click_OIAAdminLink(properties);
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
			if(OIAWelcomePage.verifyPresent_HeaderTitleLabel(driver,properties)!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIA Window [NOVA Button]";
			if(OIAWelcomePage.verifyPresent_NOVAButton(driver,properties)!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIA Window [IFIS Button]";
			if(OIAWelcomePage.verifyPresent_IFISButton(driver,properties)!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIA Window [Support Button]";
			if(OIAWelcomePage.verifyPresent_SupportButton(driver,properties)!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIA Window [Requisition Button]";
			if(OIAWelcomePage.verifyPresent_RequisitionButton(driver,properties)!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIA Window [Product Button]";
			if(OIAWelcomePage.verifyPresent_ProductButton(driver,properties)!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIA Window [BackToPanorama Button]";
			if(OIAWelcomePage.verifyPresent_BackToPanoramaButton(driver,properties)!=null) {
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

	public static void VerifyExtensionLinks(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
			
			action = "DashboardPage [Extension Links: STIX] STIX Link Available";
			if(panoramaDashboardPage.verifyPresent_STIXLink(driver,properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + "- verified");
			}
			
			//PHIX Link locator contains a preceding whitespace in PPE 
			//versus no preceding whitespace in DTE
			action = "DashboardPage [Extension Links: PHIX] PHIX Link Available";
			if(panoramaDashboardPage.verifyPresent_PHIXLink(driver,properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + "- verified");
			}
			
			action = "DashboardPage [Extension Links: OIA] OIA Link Available";
			if(panoramaDashboardPage.verifyPresent_OIAAdminLink(driver,properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + "- verified");
			}
			
			action = "DashboardPage [Extension Links: OIIDPINTool] OIIDPINTool Link Available";
			if(panoramaDashboardPage.verifyPresent_OIIDPINToolLink(driver,properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + "- verified");
			}
			
		} catch (Exception e){
	 		test.fail(action + " - failed");
	 		throw e;
	 	}
	}
	
	public static void VerifyOIIDPINToolWindow(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			
			pageObjects.Panorama.PanoramaDashboardPage panoramaDashboardPage=(pageObjects.Panorama.PanoramaDashboardPage)BasePage.getWebPage(pageObjects.Panorama.PanoramaDashboardPage.PAGE, driver);
			//pageObjects.OIIDPINTool.SearchPage OIIDPINToolSearchPage=(pageObjects.OIIDPINTool.SearchPage)BasePage.getWebPage(pageObjects.OIIDPINTool.SearchPage.PAGE, driver);
			
			action = "DashboardPage [Extension Links: OIIDPINTool] Click on Link";
			try{
				panoramaDashboardPage.click_OIIDPINToolLink(properties);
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
			if(OIIDPINToolSearchPage.verifyPresent_HeaderTitleLabel(driver,properties)!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIIDPINTool Window [OIIDSearch TextBox]";
			if(OIIDPINToolSearchPage.verifyPresent_OIIDSearchTextBox(driver,properties)!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIIDPINTool Window [OIIDSearch Button]";
			if(OIIDPINToolSearchPage.verifyPresent_OIIDSearchButton(driver,properties)!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIIDPINTool Window [OIIDClear Button]";
			if(OIIDPINToolSearchPage.verifyPresent_OIIDClearButton(driver,properties)!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIIDPINTool Window [ResetPIN Button]";
			if(OIIDPINToolSearchPage.verifyPresent_ResetPINButton(driver,properties)!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIIDPINTool Window [UpdateEmail Button]";
			if(OIIDPINToolSearchPage.verifyPresent_UpdateEmailButton(driver,properties)!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIIDPINTool Window [DisablePIN Button]";
			if(OIIDPINToolSearchPage.verifyPresent_DisablePINButton(driver,properties)!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIIDPINTool Window [ClientTab Button]";
			if(OIIDPINToolSearchPage.verifyPresent_ClientTabButton(driver,properties)!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIIDPINTool Window [LoginAttempts Button]";
			if(OIIDPINToolSearchPage.verifyPresent_LoginAttemptsButton(driver,properties)!=null) {
				test.pass(action + " - verified");
			}else {
				test.fail(action + " - not present");
			}
			
			action = "OIIDPINTool Window [LastRequestHistory Button]";
			if(OIIDPINToolSearchPage.verifyPresent_LastRequestHistoryButton(driver,properties)!=null) {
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
