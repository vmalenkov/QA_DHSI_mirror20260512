package appModules.IPHIS;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

public class SysUseAgreePageActions extends BaseAction{
	
	public static void verify_SysUseAgree_Page(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			pageObjects.IPHIS.SysUseAgree SysUseAgree = (pageObjects.IPHIS.SysUseAgree)BasePage.getWebPage(pageObjects.IPHIS.SysUseAgree.PAGE, driver);
			
			action = "I Accept Button";
			if(SysUseAgree.verifyPresent_IacceptButton(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
		}catch (Exception e){
			test.fail(action + " - verified failed: " + e.getMessage());	
			throw e;
		}
	}
	
	public static void Accept_SystemUserAgreement(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			pageObjects.IPHIS.SysUseAgree SysUseAgree = (pageObjects.IPHIS.SysUseAgree)BasePage.getWebPage(pageObjects.IPHIS.SysUseAgree.PAGE, driver);

			action = "I Accept Button";			  
			SysUseAgree.click_IacceptButton(properties);	
			test.pass(action + " - clicked");
		}catch (Exception e){
			test.fail(action + " - clicked failed: " + e.getMessage());	
			throw e;
		}
	}
}
