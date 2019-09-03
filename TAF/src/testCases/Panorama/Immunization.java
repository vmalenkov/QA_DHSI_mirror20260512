package testCases.Panorama;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.IOException;
//import java.util.concurrent.TimeUnit;
import java.util.Set;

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

import ae.common.data.DiseaseMap;
import ae.common.data.ImmMap;
import appModules.BaseAction;
import testCases.BaseTestCase;
//import appModules.EnterPINAction;
//import pageObjects.EnterPINPage;
//import pageObjects.UserPolicyPage;
import utility.ExcelUtils;
import utility.Properties;
import utility.ScreenShot;
import utility.Util;

public class Immunization extends BaseTestCase{
	
	public String SearchSetInContextTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(60000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    
 		   action = "Search Client [Verify page]";
 		   appModules.Panorama.IMM_SearchClientAction.VerifyClientSearchPage(driver, properties, test);	 
 		   
 		   action = "Search Client [Search and set in context]";
 		   appModules.Panorama.IMM_SearchClientAction.SearchSetInContext(driver,  properties, test,(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
 				                                                                    (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
 				                                                                    (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)),
 				                                                                    (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)),
 				                                                                    (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String VerifyICONRecordsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = "";
		
		DiseaseMap diseaseMap = new DiseaseMap();
		String currentSheetName = ExcelUtils.getCurrentSheetName();
		try {
			
			ExcelUtils.setExcelSheet("DiseaseMap");
			int mapCount = ExcelUtils.getRowCount("DiseaseMap");
			Set<String> mapList = ExcelUtils.getColumnList();
			
			for(int i= 0;i<mapCount;i++ ){
				for(String mapListNm:mapList){
					diseaseMap.addMap(mapListNm, i, ExcelUtils.getCellData(i, mapListNm).toLowerCase());
				}
				
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally{
			try {
				ExcelUtils.setExcelSheet(currentSheetName);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

		try {
 		   //Thread.sleep(60000);
			
 		   Boolean testPass = true;
 		   result = "Pass";
 		    
 		   action = "Search Client [Verify page]";
 		   appModules.Panorama.IMM_SearchClientAction.VerifyClientSearchPage(driver, properties, test);	 
 		   
 		   action = "Search Client [Search Client]";
 		   appModules.Panorama.IMM_SearchClientAction.SearchClientICON(driver, properties, test);
 		   
 		   action = "Client Imms Profile - [Verify Patient Demographics]";
 		   appModules.Panorama.IMM_ImmunizationsAction.VerifyPatientInfoICON(driver, properties, test);
 		   
 		   action = "Client Imms Profile - [Verify Imms Records]";
		   appModules.Panorama.IMM_ImmunizationsAction.VerifyImmsRecordsICON(driver, properties, test);
		   
		   action = "Client Imms Profile - [Verify Overdue List]";
		   appModules.Panorama.IMM_ImmunizationsAction.VerifyOverdueListICON(driver, properties, test, diseaseMap);
		   
		   if(test.getStatus() != Status.PASS){
			  result = "Fail";
		   }
		   //Thread.sleep(properties.waitShort);
		   //driver.close();
		/*   Thread.sleep(properties.waitShort);
		   for(String winHandle : driver.getWindowHandles()){
			   if (driver.switchTo().window(winHandle).getTitle().contains("Panorama Immunization")) {
			       driver.close();
			       break;
			   } 
			}
		/*   Thread.sleep(properties.waitShort);
		   for(String winHandle : driver.getWindowHandles()){
			   if (driver.switchTo().window(winHandle).getTitle().contains("Panorama")) {
			       driver.close();
			       break;
			   } 
			} */
	/*	   Thread.sleep(properties.waitShort);
		  for(String winHandle : driver.getWindowHandles()){
			   if (driver.switchTo().window(winHandle).getTitle().contains("Immunization Connect")) {
			       break;
			   } 
			} */
		   
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	}
	
	public String ClientQuickEntryTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Client Quick Entry";
 		   appModules.Panorama.IMM_ClientQuickEntryAction.ClientQuickEntry(driver,  properties, test, dataRowNumber, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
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
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String VerifyHelpButtonTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Verify Help Button";
 		   appModules.Panorama.IMM_ClientQuickEntryAction.VarifyHelpButton(driver,  properties, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String VerifyContactUsLinkTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Verify Contact Us Link";
 		   appModules.Panorama.IMM_ClientQuickEntryAction.VarifyContactUsLink(driver,  properties, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String CreateDuplicateTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Create Duplicate client";
 		   appModules.Panorama.IMM_ClientQuickEntryAction.CreateDuplicate(driver,  properties, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String ClientRelationshipsTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Add client relationships";
 		   appModules.Panorama.IMM_ClientRelationshipsAction.AddClientRelationship(driver,  properties, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String OccupationEducationTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Add client education";
 		   appModules.Panorama.IMM_OccupationEducationAction.AddClientOccuEdu(driver, properties, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String RecordAndUpdateImmsTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Add client immunization";
 		   appModules.Panorama.IMM_ImmunizationsAction.AddImmunizations(driver,  properties, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String AddNoteTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Add Note";
 		   appModules.Panorama.IMM_NotesAction.AddNote(driver,  properties, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String AddWarningTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Add Warning";
 		   appModules.Panorama.IMM_WarningsAction.AddWarning(driver,  properties, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String AddSpecialConsiderationTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Add Special Consideration";
 		   appModules.Panorama.IMM_SpecialConsiderationAction.AddSpecialConsideration(driver,  properties, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String SubjectSummaryEncounterTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Verify subject summary encounter";
 		   appModules.Panorama.IMM_SubjectSummaryAction.SubjectSummary(driver,  properties, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String VerifyADGRefreshTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Verify ADG refresh";
 		  appModules.Panorama.IMM_ADGRefreshAction.ADGRefresh(driver,  properties, test);
 		  // appModules.Panorama.IMM_MVRefreshAction2.MVRefresh(driver, test);
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String MassImmsAssessImmunizeTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Mass Imms Event";
 		   appModules.Panorama.IMM_MassImmsAction.MassImms(driver,  properties, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String SearchCohortTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Search Cohort";
 		   appModules.Panorama.IMM_CohortAction.Cohort(driver,  properties, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String CreateForecastQueryTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Create Forecast Query";
 		   appModules.Panorama.IMM_CreateForecastQueryAction.CreateForecastQuery(driver,  properties, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String SearchForecastQueryTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Search Forecast Query";
 		   appModules.Panorama.IMM_SearchForecastQueryAction.SearchForecastQuery(driver,  properties, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String GenerateCTLetterTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Generate Communication Letter";
 		   appModules.Panorama.IMM_GenerateCTLetterAction.GenerateCTLetter(driver,  properties, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String ClientMergeTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Merge Client";
 		   appModules.Panorama.IMM_ClientMergeAction.ClientMerge(driver,  properties, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String ResolvedClientMatchesTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "Resolved Client Matches Test";
 		   appModules.Panorama.IMM_ResolvedClientMatchesAction.ResolvedClientMatches(driver,  properties, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String InDeDucRO6800ImmsProfileTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "In DeDuc RO6800 from Imms profile Test";
 		   appModules.Panorama.IMM_InDeDucRO6800ImmsProfileAction.InDeDucRO6800Action(driver,  properties, test, ExcelUtils, dataRowNumber);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String InDeDucRO7070ImmsProfileTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		   	   
 		   action = "In DeDuc RO7070 from Imms profile Test";
 		   appModules.Panorama.IMM_InDeDucRO7070ImmsProfileAction.InDeDucRO7070Action(driver,  properties, test, ExcelUtils, dataRowNumber);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String InDeDucRO6800MassImmsTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "In DeDuc RO6800 from Mass Imms worksheet Test";
 		   appModules.Panorama.IMM_InDeDucRO6800MassImmsAction.InDeDucRO6800Action(driver,  properties, test, ExcelUtils, dataRowNumber);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String InDeDucRO7090MassImmsTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "In DeDuc RO7090 from Mass Imms worksheet Test";
 		   appModules.Panorama.IMM_InDeDucRO7090MassImmsAction.InDeDucRO7090Action(driver,  properties, test, ExcelUtils, dataRowNumber);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String InDeDucRO7090BMassImmsTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "In DeDuc RO7090B from Mass Imms worksheet Test";
 		   appModules.Panorama.IMM_InDeDucRO7090BMassImmsAction.InDeDucRO7090BAction(driver,  properties, test, ExcelUtils, dataRowNumber);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
	
	public String InDeDucRO7120MassImmsTest(WebDriver driver,Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "In DeDuc RO7120 from Mass Imms worksheet Test";
 		   appModules.Panorama.IMM_InDeDucRO7120MassImmsAction.InDeDucRO7120Action(driver,  properties, test, ExcelUtils, dataRowNumber);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result; 
	
	}
}
