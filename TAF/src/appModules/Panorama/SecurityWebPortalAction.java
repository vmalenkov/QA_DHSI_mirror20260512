package appModules.Panorama;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import pageObjects.Panorama.SecurityWebPortalPage;
import utility.Properties;

import com.aventstack.extentreports.Status;

public class SecurityWebPortalAction extends BaseAction{	

	public static void SubmitOrgAndRole(WebDriver driver,Properties properties,ExtentTest test, String org, String role) throws Exception{
		String action = "";
		try{
			pageObjects.Panorama.SecurityWebPortalPage securityWebPortalPage = (SecurityWebPortalPage)BasePage.getWebPage(pageObjects.Panorama.SecurityWebPortalPage.PAGE,driver );
						  
			  if(!org.equals("NA")){
				  action = "LoginPage [Security WebPortal - Org [" + org + "]]";
				  securityWebPortalPage.select_orgSelectDropDown(org,properties);//.selectOrgSelect(org);
				  test.pass(action + " - selected");
			  }	  
			  			  
			  if(!role.equals("NA")){
				  action = "LoginPage [Security WebPortal - Role [" + role + "]]";
		 		  securityWebPortalPage.select_roleSelectDropDown(role,properties);//.selectRoleSelect( role);
				  test.pass(action + " - selected");
			  }
			  
			  action = "LoginPage [Security WebPortal - Submit Button]";
			  securityWebPortalPage.click_submitButton(properties);//.clickSubmitButton();
			  test.pass(action + " - clicked");
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}		

	}
	
	public static void ValidateSecurityWebPortalPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.SecurityWebPortalPage SecurityWebPortalPage = (SecurityWebPortalPage)BasePage.getWebPage(pageObjects.Panorama.SecurityWebPortalPage.PAGE,driver );
			
			//SecurityWebPortalPage.ValidatePage(driver, test);
			action = "SecurityWebPortalPage [orgSelectDropDown]";			

			if (test.getStatus() != Status.PASS) {
				BaseAction.takeScreenShot(action, test, driver, reportFolder);
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
}
