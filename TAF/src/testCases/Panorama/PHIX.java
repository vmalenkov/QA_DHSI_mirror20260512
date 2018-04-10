package testCases.Panorama;

import java.io.IOException;
//import java.util.concurrent.TimeUnit;
import java.util.Set;

//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import ae.common.data.Client;
import ae.common.data.ImmMap;
import testCases.BaseTestCase;
//import appModules.EnterPINAction;
//import pageObjects.EnterPINPage;
//import pageObjects.UserPolicyPage;
import utility.ExcelUtils;
import utility.ScreenShot;
import utility.Util;

public class PHIX extends BaseTestCase{
	private ImmMap immMap = null;
	
	public PHIX(){
		immMap = new ImmMap();
		String currentSheetName = ExcelUtils.getCurrentSheetName();
		try {
			
			ExcelUtils.setExcelFile("ImmMap");
			int mapCount = ExcelUtils.getRowCount("ImmMap");
			Set<String> mapList = ExcelUtils.getColumnList();
			
			for(int i= 0;i<mapCount;i++ ){
				for(String mapListNm:mapList){
					immMap.addMap(mapListNm, i, ExcelUtils.getCellData(i, mapListNm).toLowerCase());
				}
				
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally{
			try {
				ExcelUtils.setExcelFile(currentSheetName);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}
	public String DashboardTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = "PHIX.DashboardTest"; 
		try {
 		   //Thread.sleep(60000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    
 		   //action = "PHIX Dashboard [Page Loaded]";
 		   appModules.PHIX.PHIXDashboardAction.verifyPageLoaded(driver, test);	   
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}	
	
	public String FilterClientGridTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "PHIX.FilterClientGridTest";
		try {
			result = "Pass";

			Util.mapClientComplete(dataRowNumber);
			if(Client.ICONReferenceNumber == null || Client.ICONReferenceNumber.equalsIgnoreCase("NA")){
				throw new Exception ("Client.ICONReferenceNumber is not provided");
			}
			appModules.PHIX.PHIXDashboardAction.filterClientsGrid(driver, test, Client.ICONReferenceNumber);
			
			if (!appModules.PHIX.ClientInfoPageAction.verifyClientInfoPageLoaded(driver, test)){
				throw new Exception(action + " - Error: ClientInfo Page not loaded");
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5);
		return result;

	}
	
	public String NavigateFileUploadTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = "PHIX.NavigateFileUploadTest"; 
		try {
 		   //Thread.sleep(60000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    
 		   appModules.PHIX.PHIXDashboardAction.navigateFileUpload(driver, test);	   
 		   
 		   if(test.getStatus() != Status.PASS){
 			   result = "Fail";
 		   }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String BrowseFileTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = "PHIX.BrowseFileTest"; 
		try {
 		   //Thread.sleep(60000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    
 		   appModules.PHIX.PHIXFileUploadAction.browseFile( driver, test
 				   											,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1, 8));
		  
 		   if(test.getStatus() != Status.PASS){
 			   result = "Fail";
 		   }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String ValidateSelectedFileTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = "PHIX.ValidateSelectedFileTest"; 
		try {
 		   //Thread.sleep(60000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    
 		   appModules.PHIX.PHIXFileUploadAction.validateFileSelected(driver, test
 				   											,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1, 8));
		  
 		   if(test.getStatus() != Status.PASS){
 			   result = "Fail";
 		   }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5);
		return result; 	
	}	
	
	public String UploadFileTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = "PHIX.UploadFileTest"; 
		try {
 		   result = "Pass";
 		    
 		   appModules.PHIX.PHIXFileUploadAction.uploadFile(driver, test
 				   											,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1, 5)
 				   											,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1, 9));
		  
 		   if(test.getStatus() != Status.PASS){
 			   result = "Fail";
 		   }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5);
		return result; 	
	}	
	
	public String VerifyClientInformationTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "PHIX.VerifyClientInformationTest";
		try {
			// Thread.sleep(60000);
			Boolean testPass = true;
			result = "Pass";

			Util.mapClientComplete(dataRowNumber);
			
			appModules.PHIX.ClientInfoPageAction.verifyClientInfo(driver, test);
			
			appModules.PHIX.ClientInfoPageAction.verifyImmInfo(driver, test, immMap);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5);
		return result;
	}
}
