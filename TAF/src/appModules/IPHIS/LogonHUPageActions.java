package appModules.IPHIS;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

public class LogonHUPageActions extends BaseAction{

	public static void verify_LogonHU_Page(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			pageObjects.IPHIS.LogonHU LogonHU = (pageObjects.IPHIS.LogonHU)BasePage.getWebPage(pageObjects.IPHIS.LogonHU.PAGE, driver);
			
			action = "Health Unit DropDown";
			if(LogonHU.verifyPresent_HealthUnitDropDown(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }

			action = "Next link";
			if(LogonHU.verifyPresent_NextLink(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
		}catch (Exception e){
			test.fail(action + " - verified failed: " + e.getMessage());	
			throw e;
		}
	}
	
	public static void SelectPHUandNext(WebDriver driver, Properties properties, ExtentTest test, String phu) throws Exception{
		String action = "";
		try{
			pageObjects.IPHIS.LogonHU LogonHU = (pageObjects.IPHIS.LogonHU)BasePage.getWebPage(pageObjects.IPHIS.LogonHU.PAGE, driver);
			 
			action = "HU dropdown value";
			LogonHU.select_HealthUnitDropDown(phu, properties);	
			test.pass(action + " - selected("+phu+")");
			
			if(properties.reportingLevel == 10) 
			{//for demo purpose, to waiting 2 seconds
				Thread.sleep(properties.waitShort*2);
			}
			action = "Next button";
			LogonHU.click_NextLink(properties);
			test.pass(action + " - clicked");
		}catch (Exception e){
			test.fail(action + " - selected/clicked failed: " + e.getMessage());	
			throw e;
		}
	}
}
