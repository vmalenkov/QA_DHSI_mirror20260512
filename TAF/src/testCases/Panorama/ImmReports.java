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

public class ImmReports extends BaseTestCase{
	
	public String RO10229(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO10229";
 		   appModules.Panorama.IMM_RO10229Action.RO10229(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String RO6016(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO6016";
 		   appModules.Panorama.IMM_RO6016Action.RO6016(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 7)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 8)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 9)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String RO6016B(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO6016B";
 		   appModules.Panorama.IMM_RO6016BAction.RO6016B(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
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
	
	public String RO6800(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO6800";
 		   appModules.Panorama.IMM_RO6800Action.RO6800(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String RO7002(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO7002";
 		   appModules.Panorama.IMM_RO7002Action.RO7002(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String RO7010(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO7010";
 		   appModules.Panorama.IMM_RO7010Action.RO7010(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String RO7012(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO7012";
 		   appModules.Panorama.IMM_RO7012Action.RO7012(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
                                                                     (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
                                                                     (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String RO7014(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO7014";
 		   appModules.Panorama.IMM_RO7014Action.RO7014(driver, test);
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String RO7015B(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO7015B";
 		   appModules.Panorama.IMM_RO7015BAction.RO7015B(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	
	}
	
	public String RO7020B(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO7020B";
 		   appModules.Panorama.IMM_RO7020BAction.RO7020B(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 7)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	}
	
	public String RO7030(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO7030";
 		   appModules.Panorama.IMM_RO7030Action.RO7030(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	}
	
	public String RO7030B(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO7030B";
 		   appModules.Panorama.IMM_RO7030BAction.RO7030B(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 7)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	}
	
	public String RO7040(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO7040";
 		   appModules.Panorama.IMM_RO7040Action.RO7040(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 7)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 7)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	}
	
	public String RO7040B(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO7040B";
 		   appModules.Panorama.IMM_RO7040BAction.RO7040B(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 7)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 8)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 9)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	}
	
	public String RO7070(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO7070";
 		   appModules.Panorama.IMM_RO7070Action.RO7070(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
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
	
	public String RO7090(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO7090";
 		   appModules.Panorama.IMM_RO7090Action.RO7090(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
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
	
	public String RO7090B(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO7090B";
 		   appModules.Panorama.IMM_RO7090BAction.RO7090B(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	}
	
	public String RO7110(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO7110";
 		   appModules.Panorama.IMM_RO7110Action.RO7110(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	}
	
	public String RO7120(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO7120";
 		   appModules.Panorama.IMM_RO7120Action.RO7120(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	}
	
	public String RO7130(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO7130";
 		   appModules.Panorama.IMM_RO7130Action.RO7130(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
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
	
	public String RO7200(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO7200";
 		   appModules.Panorama.IMM_RO7200Action.RO7200(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	}
	
	public String RO7300B(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO7300B";
 		   appModules.Panorama.IMM_RO7300BAction.RO7300B(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 7)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 8)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 9)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	}
	
	public String RO7301(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO7301";
 		   appModules.Panorama.IMM_RO7301Action.RO7301(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	}
	
	public String RO7400(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO7400";
 		   appModules.Panorama.IMM_RO7400Action.RO7400(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 7)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	}
	
	public String RO7450(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "RO7450";
 		   appModules.Panorama.IMM_RO7450Action.RO7450(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)));
		  
		  if(test.getStatus() != Status.PASS){
			  result = "Fail";
		  }
		}catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
   		}
		Util.printLog(test,action + " - " + result,5);
		return result; 
	}
	
	public String CORO0001(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		String action = ""; 
		try {
 		   //Thread.sleep(10000);
 		   Boolean testPass = true;
 		   result = "Pass";
 		    		   
 		   action = "CORO0001";
 		   appModules.Panorama.IMM_CORO0001Action.CORO0001(driver, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 7)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 8)),
                                                                       (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 9)));
		  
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
