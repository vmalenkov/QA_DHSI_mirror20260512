package appModules.Panorama;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import pageObjects.Panorama.IMMPage;
import utility.Properties;
import utility.Util;

//import org.sikuli.script.FindFailed;
//import org.sikuli.script.Screen;
//import org.sikuli.script.Pattern;

public class IMMAction extends BaseAction{	

	public static void ValidatePage(WebDriver driver,Properties properties,ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			  pageObjects.Panorama.IMMPage IMM_Page = (pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE,driver );
			  Util.initResultSwitch(true);
			  
			  action = "IMMPage [PageTitle]";
			  if(IMM_Page.verifyPresent_ImmunizationLabel(driver,properties)!= null) {
				  if(IMM_Page.verifyText_ImmunizationLabel(IMM_Page.defaultvalue_ImmunizationLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + IMM_Page.getText_ImmunizationLabel() 
					  				+ "] doesn't match expected [" + IMM_Page.defaultvalue_ImmunizationLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
		//	  try
		//	  {
			  action = "IMMPage [ClientLink]";
			  if(IMM_Page.verifyPresent_ClientLink(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
		/*	  }catch(NoSuchElementException e1)
			  {
				  driver.manage().window().maximize();
				  Screen screen = new Screen();
				 // Pattern clientLink = new Pattern("C:\\Users\\kapadiaam\\Documents\\Lightshot\\SearchClient.png",10);
				  screen.wait("C:\\Users\\kapadiaam\\Documents\\Lightshot\\SearchClient.png", 10);
			  }     */
			  action = "IMMPage [CohortLink]";
			  if(IMM_Page.verifyPresent_CohortLink(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "IMMPage [ImmunizationsLink]";
			  if(IMM_Page.verifyPresent_ImmunizationsLink(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "IMMPage [ReportingAnalysisLink]";
			  if(IMM_Page.verifyPresent_ReportingAnalysisLink(driver,properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
}
