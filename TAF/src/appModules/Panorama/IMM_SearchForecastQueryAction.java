package appModules.Panorama;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Random;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotVisibleException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;
import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class IMM_SearchForecastQueryAction extends BaseAction{	
	
	public static void SearchForecastQuery(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		
		try{
			  pageObjects.Panorama.IMM_ForecastQuery createForecastQuery=(pageObjects.Panorama.IMM_ForecastQuery)BasePage.getWebPage(pageObjects.Panorama.IMM_ForecastQuery.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
			  
			  action = "Navigate to Search Forecast Query Page";
			  try {
				  iMMPage258.click_SearchReminderRecallLink();
			  } catch (ElementNotVisibleException e1)
			  {
				  iMMPage258.click_ReportingAnalysisLink();
				  Thread.sleep(Properties.waitShort);
				  iMMPage258.click_SearchReminderRecallLink();
			  } catch (NoSuchElementException e1)
			  { 
				  try {
				  iMMPage.click_SearchForecastQueryLink();
				  } catch (ElementNotVisibleException e2)
				  {
					  iMMPage.click_ReportingAnalysisLink();
					  Thread.sleep(Properties.waitShort);
					  iMMPage.click_SearchForecastQueryLink();
				  }
			  }
			  
			  if(Util.isAlertPresent()){
		            System.out.println(Util.isAlertPresent());
		            Properties.driver.switchTo().alert().accept();
		            Thread.sleep(Properties.waitLong * 2);
		        }
			  
			  if(createForecastQuery.verifyPresent_SearchForecastQueryLabel()!= null) {
				  if(createForecastQuery.verifyText_SearchForecastQueryLabel(createForecastQuery.defaultvalue_SearchForecastQueryLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + createForecastQuery.getText_SearchForecastQueryLabel() 
					  				+ "] doesn't match expected [" + createForecastQuery.defaultvalue_SearchForecastQueryLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Enter Query ID";
			  if(createForecastQuery.verifyPresent_QueryIDTextBox()!= null) {
				  createForecastQuery.fill_QueryIDTextBox(IMM_CreateForecastQueryAction.forecastQueryId, 100);
				  //createForecastQuery.fill_QueryIDTextBox("238821", 1000);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			 action = "Click Search button";
			 if(createForecastQuery.verifyPresent_SearchButton()!= null) {
				  createForecastQuery.click_SearchButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			 
			 Thread.sleep(Properties.waitShort);
			 
			 action = "Verify search result display";
			  if(createForecastQuery.verifyPresent_Total1Label()!= null) {
				  if(createForecastQuery.verifyText_Total1Label(createForecastQuery.defaultvalue_Total1Label())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + createForecastQuery.getText_Total1Label() 
					  				+ "] doesn't match expected [" + createForecastQuery.defaultvalue_Total1Label() + "]");
				  }
			  }else {
				  test.fail(action + " - not verified");
			  }
			  
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			//Util.isUIblocked();
			throw e;
		}
	}
	
}
