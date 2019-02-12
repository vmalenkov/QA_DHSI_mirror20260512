package appModules.PHIX;


import java.util.List;


import org.junit.Assert;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;


import com.aventstack.extentreports.ExtentTest;



import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;


public class PHIXDashboardAction extends BaseAction{	

	public static void verifyPageLoaded(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
		//	  pageObjects.PHIX.PHIXDashboardPage PHIXDashboardPage=PageFactory.initElements(driver, pageObjects.PHIX.PHIXDashboardPage.class);
			  pageObjects.PHIX.PHIXDashboardPage PHIXDashboardPage=(pageObjects.PHIX.PHIXDashboardPage)BasePage.getWebPage(pageObjects.PHIX.PHIXDashboardPage.PAGE, driver);
			  action = "PHIX [Dashboard]";			  
			  Assert.assertTrue(PHIXDashboardPage.getText_HeaderTitleLabel().equalsIgnoreCase(PHIXDashboardPage.defaultvalue_HeaderTitleLabel()));				
			  test.pass(action + " - loaded");			  

		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void filterClientsGrid(WebDriver driver, Properties properties, ExtentTest test, String ICONReferenceNumber) throws Exception{
		String action = "";
		try{
			//  pageObjects.PHIX.PHIXDashboardPage PHIXDashboardPage=PageFactory.initElements(driver, pageObjects.PHIX.PHIXDashboardPage.class);
			  pageObjects.PHIX.PHIXDashboardPage PHIXDashboardPage=(pageObjects.PHIX.PHIXDashboardPage)BasePage.getWebPage(pageObjects.PHIX.PHIXDashboardPage.PAGE, driver);
			  action = "PHIX [Dashboard - FilterSource]";	
			  
			  PHIXDashboardPage.fill_GridFilterSourceTextBox(ICONReferenceNumber + Keys.RETURN, 0);
			  test.pass(action + " - filter entrered [" + ICONReferenceNumber + "]");
			  
			  WebElement clientGrid = null;
			  List <WebElement> clientGridRows = null;
			  boolean isFiltered = false;
			  
			  for(int i=0;i<properties.numberOfRetries;i++){
				  Util.printLog(test,action + " - #" + i,6, properties);
				  Thread.sleep(properties.waitLong);
				  clientGrid = PHIXDashboardPage.verifyPresent_ClientGridWebElement(driver, properties);
			
				  if(clientGrid == null){
					  throw new Exception(action + " Error: Cannot find ClientGrid");
				  }
				  
				  clientGridRows = clientGrid.findElements(By.xpath("./tr[./td[not (contains(.,'No pending clients'))]]"));
				  
				  //if(clientGridRows.size() != 1){
				  //  throw new Exception(action + " Error: to many rows for ICONReferenceNumber [" + ICONReferenceNumber + "]");
				  //}
				  
				  if(clientGridRows.size() == 1){
					  System.out.println(clientGridRows.get(0).getText());
					  isFiltered = true;
					  break;
				  }
			  }
			  if(!isFiltered){
			    throw new Exception(action + " Error: cannot find record for ReferenceNumber [" + ICONReferenceNumber + "]");
			  }
			  test.pass(action + " - filtered");	
			  
			  action  = "PHIX [Dashboard - Client Row]";
			  clientGridRows.get(0).click();
			  test.pass(action + " - clicked");	

		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateFileUpload(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			//  pageObjects.PHIX.PHIXDashboardPage PHIXDashboardPage=PageFactory.initElements(driver, pageObjects.PHIX.PHIXDashboardPage.class);
			  pageObjects.PHIX.PHIXDashboardPage PHIXDashboardPage=(pageObjects.PHIX.PHIXDashboardPage)BasePage.getWebPage(pageObjects.PHIX.PHIXDashboardPage.PAGE, driver);
			  action = "PHIX [File Upload tab]";			  
			  PHIXDashboardPage.click_FileUploadButton_JavascriptExecutor(driver, properties);//.click_FileUploadButton();	
			  test.pass(action + " - navigated");			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
}
