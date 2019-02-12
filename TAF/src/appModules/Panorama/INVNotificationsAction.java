package appModules.Panorama;

import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class INVNotificationsAction extends BaseAction{	

	public static void ValidateSearchJNsPage(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
		//	  pageObjects.Panorama.INV_SearchJNsPage INV_SearchJNsPage=PageFactory.initElements(driver, pageObjects.Panorama.INV_SearchJNsPage.class);
			  pageObjects.Panorama.INV_SearchJNsPage INV_SearchJNsPage=(pageObjects.Panorama.INV_SearchJNsPage)BasePage.getWebPage(pageObjects.Panorama.INV_SearchJNsPage.PAGE, driver);
			  action = "INV_SearchJNsPage [PageTitle]";
			  if(INV_SearchJNsPage.verifyPresent_PageTitleLabel(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  
			  action = "INV_SearchJNsPage [Search Button]";
			  if(INV_SearchJNsPage.verifyPresent_SearchButton(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_SearchJNsPage [CreateJN Button]";
			  if(INV_SearchJNsPage.verifyPresent_CreateJNButton(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_SearchJNsPage [Search Results Table]";
			  if(INV_SearchJNsPage.verifyPresent_TableWebElement(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }

		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateSearchJNs(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			NavigateJurisdictionJNs(driver, properties, test);

			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);

			action = "Inventory [SearchJNs Navigate]";
			INVPage.click_SearchJNsButton(properties);
			// Thread.sleep(Properties.waitShort);

			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateViewDraftJNs(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			NavigateJurisdictionJNs(driver, properties, test);

			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
			  
			action = "Inventory [View Draft JNs Navigate]";
			INVPage.click_ViewDraftJNsButton(properties);
			// Thread.sleep(Properties.waitShort);

			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void ValidateViewDraftJNsPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
		//	  pageObjects.Panorama.INV_ViewDraftJNsPage INV_ViewDraftJNsPage=PageFactory.initElements(driver, pageObjects.Panorama.INV_ViewDraftJNsPage.class);
			  pageObjects.Panorama.INV_ViewDraftJNsPage INV_ViewDraftJNsPage=(pageObjects.Panorama.INV_ViewDraftJNsPage)BasePage.getWebPage(pageObjects.Panorama.INV_ViewDraftJNsPage.PAGE, driver);
			  action = "INV_ViewDraftJNsPage [PageTitle]";
			  if(INV_ViewDraftJNsPage.verifyPresent_PageTitleLabel(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  
			  action = "INV_ViewDraftJNsPage [Remove Button]";
			  if(INV_ViewDraftJNsPage.verifyPresent_RemoveButton(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_ViewDraftJNsPage [CreateJN Button]";
			  if(INV_ViewDraftJNsPage.verifyPresent_CreateJNButton(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_ViewDraftJNsPage [Draft JNs Table]";
			  if(INV_ViewDraftJNsPage.verifyPresent_TableWebElement(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }

		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateViewPostedJNs(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			NavigateJurisdictionJNs(driver, properties, test);

			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);

			action = "Inventory [View Posted JNs Navigate]";
			INVPage.click_ViewPostedJNButton(properties);
			// Thread.sleep(Properties.waitShort);

			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void ValidateViewPostedJNsPage(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
		//	  pageObjects.Panorama.INV_ViewPostedJNsPage INV_ViewPostedJNsPage=PageFactory.initElements(driver, pageObjects.Panorama.INV_ViewPostedJNsPage.class);
			  pageObjects.Panorama.INV_ViewPostedJNsPage INV_ViewPostedJNsPage=(pageObjects.Panorama.INV_ViewPostedJNsPage)BasePage.getWebPage(pageObjects.Panorama.INV_ViewPostedJNsPage.PAGE, driver);
			  action = "INV_ViewPostedJNsPage [PageTitle]";
			  if(INV_ViewPostedJNsPage.verifyPresent_PageTitleLabel(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  
			  action = "INV_ViewPostedJNsPage [Remove Button]";
			  if(INV_ViewPostedJNsPage.verifyPresent_RemoveButton(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_ViewPostedJNsPage [CreateJN Button]";
			  if(INV_ViewPostedJNsPage.verifyPresent_CreateJNButton(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_ViewPostedJNsPage [View Posted JNs Table]";
			  if(INV_ViewPostedJNsPage.verifyPresent_TableWebElement(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }

		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateCreateNewJN(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			NavigateJurisdictionJNs(driver, properties, test);

			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);

			action = "Inventory [Create New JNs Navigate]";
			INVPage.click_CreateNewJNButton(properties);
			// Thread.sleep(Properties.waitShort);

			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void ValidateCreateNewJNPage(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
		//	  pageObjects.Panorama.INV_CreateNewJNsPage INV_CreateNewJNsPage=PageFactory.initElements(driver, pageObjects.Panorama.INV_CreateNewJNsPage.class);
			  pageObjects.Panorama.INV_CreateNewJNsPage INV_CreateNewJNsPage=(pageObjects.Panorama.INV_CreateNewJNsPage)BasePage.getWebPage(pageObjects.Panorama.INV_CreateNewJNsPage.PAGE, driver);
			  action = "INV_CreateNewJNsPage [PageTitle]";
			  if(INV_CreateNewJNsPage.verifyPresent_PageTitleLabel(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  
			  action = "INV_CreateNewJNsPage [PostJN1 Button]";
			  if(INV_CreateNewJNsPage.verifyPresent_PostJN1Button(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_CreateNewJNsPage [SaveAsDraft1 Button]";
			  if(INV_CreateNewJNsPage.verifyPresent_SaveAsDraft1Button(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_CreateNewJNsPage [Cancel1 Button]";
			  if(INV_CreateNewJNsPage.verifyPresent_Cancel1Button(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_CreateNewJNsPage [PostJN2 Button]";
			  if(INV_CreateNewJNsPage.verifyPresent_PostJN2Button(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_CreateNewJNsPage [SaveAsDraft2 Button]";
			  if(INV_CreateNewJNsPage.verifyPresent_SaveAsDraft2Button(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_CreateNewJNsPage [Cancel2 Button]";
			  if(INV_CreateNewJNsPage.verifyPresent_Cancel2Button(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_CreateNewJNsPage [ReportingSource Section]";
			  if(INV_CreateNewJNsPage.verifyPresent_ReportingSourceLabel(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_CreateNewJNsPage [SensitivityPriority Section]";
			  if(INV_CreateNewJNsPage.verifyPresent_SensitivityPriorityLabel(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_CreateNewJNsPage [RecipientsTO Section]";
			  if(INV_CreateNewJNsPage.verifyPresent_RecipientsTOLabel(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_CreateNewJNsPage [JrNotificationDetails Section]";
			  if(INV_CreateNewJNsPage.verifyPresent_JrNotificationDetailsLabel(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }

		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	private static void NavigateJurisdictionJNs(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
			  
			  driver.manage().timeouts().implicitlyWait(properties.waitShort, TimeUnit.MILLISECONDS);
			  
			  if (INVPage.verifyPresent_NotificationsButton(driver, properties)!= null) {
				  action = "Inventory [Notifications Expand]";
				  INVPage.click_NotificationsButton(properties);
				  test.pass(action + " - clicked");	
			  }
			  
			  if (INVPage.verifyPresent_JurisdictionNotificationsButton(driver, properties)!= null) {
				  action = "Inventory [Jurisdiction (JNs) Expand]";
				  INVPage.click_JurisdictionNotificationsButton(properties);
				  test.pass(action + " - clicked");	
			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}finally {
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
}
