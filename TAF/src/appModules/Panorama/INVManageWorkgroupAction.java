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

public class INVManageWorkgroupAction extends BaseAction{	

	public static void ValidateManageWorkgroupPage(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
		//	  pageObjects.Panorama.INV_ManageWorkgroupPg INV_ManageWorkgroupPg=PageFactory.initElements(driver, pageObjects.Panorama.INV_ManageWorkgroupPg.class);
			  pageObjects.Panorama.INV_ManageWorkgroupPg INV_ManageWorkgroupPg=(pageObjects.Panorama.INV_ManageWorkgroupPg)BasePage.getWebPage(pageObjects.Panorama.INV_ManageWorkgroupPg.PAGE, driver);
			  action = "INV_ManageWorkgroupPg [PageTitle]";
			  if(INV_ManageWorkgroupPg.verifyPresent_PageTitleLabel(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  
			  action = "INV_ManageWorkgroupPg [Search Button]";
			  if(INV_ManageWorkgroupPg.verifyPresent_SearchButton(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_ManageWorkgroupPg [Update Button]";
			  if(INV_ManageWorkgroupPg.verifyPresent_UpdateButton(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_ManageWorkgroupPg [Create Button]";
			  if(INV_ManageWorkgroupPg.verifyPresent_CreateButton(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
		  

		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateWorkgroups(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);

			action = "Inventory [Workgroups Navigate]";
			INVPage.click_WorkgroupsButton(properties);
			// Thread.sleep(Properties.waitShort);

			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
}
