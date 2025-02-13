package appModules.OneId;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class MyWorkspaceAction extends BaseAction {

	public static void NavigateOHISSUAT(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "";
		
		try{
			pageObjects.OneId.MyWorkspace MyWorkspace = (pageObjects.OneId.MyWorkspace)BasePage.getWebPage(pageObjects.OneId.MyWorkspace.PAGE, driver);
			
			action = "MyWorkspace [Navigate OHISS UAT]";
			MyWorkspace.click_OHISUATLink(properties);
		    
		    Thread.sleep(properties.waitShort);
			
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigatePanoramaImmsPPE(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		
		try{
			pageObjects.OneId.MyWorkspace MyWorkspace = (pageObjects.OneId.MyWorkspace)BasePage.getWebPage(pageObjects.OneId.MyWorkspace.PAGE, driver);
			
			action = "MyWorkspace [Navigate Panorama Imms PPE]";
			MyWorkspace.click_PanoramaImmLink(properties);
		    
		    Thread.sleep(properties.waitShort);
			
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
}
