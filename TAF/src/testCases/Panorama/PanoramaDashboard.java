package testCases.Panorama;

import java.io.IOException;
//import java.util.concurrent.TimeUnit;

//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import testCases.BaseTestCase;
//import appModules.EnterPINAction;
//import pageObjects.EnterPINPage;
//import pageObjects.UserPolicyPage;
import utility.ExcelUtils;
import utility.ScreenShot;
import utility.Util;

public class PanoramaDashboard extends BaseTestCase{
	
	public String PHIXLinkTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(60000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    
 		   action = "Panorama Dashboard [Navigate To PHIX]";
 		   appModules.Panorama.PanoramaDashboardAction.NavigateToPHIX(driver, test);	   
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}	
	
	public String InventoryNavigateTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(60000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    
 		   action = "Panorama Dashboard [Navigate To Inventory]";
 		   appModules.Panorama.PanoramaDashboardAction.NavigateToINV(driver, test);	 
 		   
 		  action = "Panorama Inventory [Validate CI Search Page]";
 		  appModules.Panorama.INV_CatalogueItemAction.ValidateCISearchPage(driver, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}	
	
	public String ImmunizationNavigateTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(60000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    
 		   action = "Panorama Dashboard [Navigate To Immunization]";
 		   appModules.Panorama.PanoramaDashboardAction.NavigateToIMM(driver, test);	 
 		   
 		  action = "Panorama Immunization [Validate Immunization Page]";
 		  appModules.Panorama.IMMAction.ValidatePage(driver, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String VerifyDashboardTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(60000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    
 		   action = "Panorama Dashboard [Verify Dashboard]";
 		   appModules.Panorama.PanoramaDashboardAction.VarifyDashboard(driver, test,(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)), (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)));	 
 		   
 		 if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String VerifyDashboardHelpTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(60000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    
 		   action = "Panorama Dashboard [Help Link]";
 		   appModules.Panorama.PanoramaDashboardAction.VarifyDashboardHelp(driver, test);	 
 		   
 		 if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String VerifyDashboardHelpDeskTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(60000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    
 		   action = "Panorama Dashboard [Help Desk Link]";
 		   appModules.Panorama.PanoramaDashboardAction.VarifyDashboardHelpDesk(driver, test);	 
 		   
 		 if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String VarifyDashboardContactUsTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(60000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    
 		   action = "Panorama Dashboard [Contact Us Link]";
 		   appModules.Panorama.PanoramaDashboardAction.VarifyDashboardContactUs(driver, test);	 
 		   
 		 if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String VarifyDashboardLinksTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(60000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		   
 		   action = "Panorama Dashboard [Extension Links]";
 		   appModules.Panorama.PanoramaDashboardAction.VerifyExtensionLinks(driver, test);
 		   
 		   action = "Panorama Dashboard [Extension Links: PHIX]";
		   appModules.Panorama.PanoramaDashboardAction.VerifyPHIXWindow(driver, test);
 		   
 		   action = "Panorama Dashboard [Extension Links: STIX]";
		   appModules.Panorama.PanoramaDashboardAction.VerifySTIXWindow(driver, test);	
		  
 		   action = "Panorama Dashboard [Extension Links: OIA]";
		   appModules.Panorama.PanoramaDashboardAction.VerifyOIAWindow(driver, test);
 		   
 		   //Currently only usable in DTE
 		   //action = "Panorama Dashboard [Extension Links: OIIDTool]";
		   //appModules.Panorama.PanoramaDashboardAction.VerifyOIIDPINToolWindow(driver, test);	
 		   
 		 if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
}
