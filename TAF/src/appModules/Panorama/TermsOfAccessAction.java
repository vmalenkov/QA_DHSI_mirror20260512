package appModules.Panorama;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

public class TermsOfAccessAction extends BaseAction{
	
/*	public static void agreeToTermsOfAccess(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			pageObjects.Panorama.TermsOfAccessPage termsOfAccessPage = (pageObjects.Panorama.TermsOfAccessPage)BasePage.getWebPage(pageObjects.Panorama.TermsOfAccessPage.PAGE, driver);
			
			action = "LoginPage_PPE [Terms Of Access - Agree CheckBox]";
			termsOfAccessPage.select_AgreeCheckBox(properties);//.clickAgreeCheckBox(driver);
			test.pass(action + " - clicked");
			Thread.sleep(properties.waitShort);  
			action = "LoginPage_PPE [Terms Of Access - Launch Panorama Immunization 3.1 Application Button]";
			termsOfAccessPage.click_LaunchPanoramaImmunizationApplication31Button(properties);//.clickLaunchPanoramaImmunizationApplicationButton(driver);
			test.pass(action + " - clicked");
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}*/
	

	
}
