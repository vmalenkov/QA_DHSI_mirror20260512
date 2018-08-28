package testCases.Panorama;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.IOException;
//import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.UnhandledAlertException;
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import testCases.BaseTestCase;
//import appModules.EnterPINAction;
//import pageObjects.EnterPINPage;
//import pageObjects.UserPolicyPage;
import utility.ExcelUtils;
import utility.ScreenShot;
import utility.Util;

public class Immunization extends BaseTestCase{
	
	public String SearchSetInContextTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(60000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    
 		   action = "Search Client [Verify page]";
 		   appModules.Panorama.IMM_SearchClientAction.VerifyClientSearchPage(driver, test);	 
 		   
 		   action = "Search Client [Search and set in context]";
 		   appModules.Panorama.IMM_SearchClientAction.SearchSetInContext(driver, test,(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
 				                                                                    (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
 				                                                                    (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)),
 				                                                                    (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)),
 				                                                                    (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String ClientQuickEntryTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Client Quick Entry";
 		   appModules.Panorama.IMM_ClientQuickEntryAction.ClientQuickEntry(driver, test, dataRowNumber, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
 				                                                                                        (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
 				                                                                                        (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)),
 				                                                                                        (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)),
 				                                                                                        (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5)),
 				                                                                                        (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6)),
 				                                                                                        (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 7)),
 				                                                                                        (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 8)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String VerifyHelpButtonTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Verify Help Button";
 		   appModules.Panorama.IMM_ClientQuickEntryAction.VarifyHelpButton(driver, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String VerifyContactUsLinkTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Verify Contact Us Link";
 		   appModules.Panorama.IMM_ClientQuickEntryAction.VarifyContactUsLink(driver, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String CreateDuplicateTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Create Duplicate client";
 		   appModules.Panorama.IMM_ClientQuickEntryAction.CreateDuplicate(driver, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String ClientRelationshipsTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Add client relationships";
 		   appModules.Panorama.IMM_ClientRelationshipsAction.AddClientRelationship(driver, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String OccupationEducationTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Add client education";
 		   appModules.Panorama.IMM_OccupationEducationAction.AddClientOccuEdu(driver, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String RecordAndUpdateImmsTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Add client immunization";
 		   appModules.Panorama.IMM_ImmunizationsAction.AddImmunizations(driver, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String AddNoteTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Add Note";
 		   appModules.Panorama.IMM_NotesAction.AddNote(driver, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String AddWarningTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Add Warning";
 		   appModules.Panorama.IMM_WarningsAction.AddWarning(driver, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String AddSpecialConsiderationTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Add Special Consideration";
 		   appModules.Panorama.IMM_SpecialConsiderationAction.AddSpecialConsideration(driver, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String SubjectSummaryEncounterTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Verify subject summary encounter";
 		   appModules.Panorama.IMM_SubjectSummaryAction.SubjectSummary(driver, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String VerifyADGRefreshTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Verify ADG refresh";
 		  appModules.Panorama.IMM_ADGRefreshAction.ADGRefresh(driver, test);
 		  // appModules.Panorama.IMM_MVRefreshAction2.MVRefresh(driver, test);
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String MassImmsAssessImmunizeTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Mass Imms Event";
 		   appModules.Panorama.IMM_MassImmsAction.MassImms(driver, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String SearchCohortTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Search Cohort";
 		   appModules.Panorama.IMM_CohortAction.Cohort(driver, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String CreateForecastQueryTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Create Forecast Query";
 		   appModules.Panorama.IMM_CreateForecastQueryAction.CreateForecastQuery(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String SearchForecastQueryTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Search Forecast Query";
 		   appModules.Panorama.IMM_SearchForecastQueryAction.SearchForecastQuery(driver, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String GenerateCTLetterTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Generate Communication Letter";
 		   appModules.Panorama.IMM_GenerateCTLetterAction.GenerateCTLetter(driver, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String ClientMergeTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Merge Client";
 		   appModules.Panorama.IMM_ClientMergeAction.ClientMerge(driver, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String ResolvedClientMatchesTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Resolved Client Matches Test";
 		   appModules.Panorama.IMM_ResolvedClientMatchesAction.ResolvedClientMatches(driver, test);
		  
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
