package appModules.ICON;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;

import ae.common.data.Address;
import ae.common.data.Client;
import appModules.BaseAction;
import utility.Properties;

public class TwoOptionsPageAction extends BaseAction{		
	
	public static void navigateSubmitForDependent(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			pageObjects.ICON.TwoOptionsPage TwoOptionsPage=PageFactory.initElements(driver, pageObjects.ICON.TwoOptionsPage.class);
				
			action = "ICON [TwoOptionsPage SubmitForDependent Button]";	
			TwoOptionsPage.click_SubmitForDependentButton_JavascriptExecutor(driver, properties);
			test.pass(action + " - clicked");
				  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	public static void navigateSubmitForMyself(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			pageObjects.ICON.TwoOptionsPage TwoOptionsPage=PageFactory.initElements(driver, pageObjects.ICON.TwoOptionsPage.class);
				
			action = "ICON [TwoOptionsPage SubmitForMyself Button]";	
			TwoOptionsPage.click_SubmitForMyselfButton_JavascriptExecutor(driver, properties);
			test.pass(action + " - clicked");
				  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
}
