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
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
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

public class IMM_ADGRefreshAction extends BaseAction{	

	public static void ADGRefresh(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		
		try{
			  pageObjects.Panorama.IMM_RO7090B ro7090b=(pageObjects.Panorama.IMM_RO7090B)BasePage.getWebPage(pageObjects.Panorama.IMM_RO7090B.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
			  
			  action = "Navigate to Standard Reports Page";
			  //driver.findElement(By.xpath(".//*[@id='7']")).click();
			  //driver.findElement(By.xpath(".//*[@id='7_1']")).click();
			  try {
				  iMMPage258.click_StandardReportsLink(properties);
			  } catch (ElementNotVisibleException e1)
			  {
				  iMMPage258.click_ReportingAnalysisLink(properties);
				  Thread.sleep(properties.waitShort);
				  iMMPage258.click_StandardReportsLink(properties);
			  } catch (NoSuchElementException e1)
			  { 
				  try {
				  iMMPage.click_StandardReportsLink(properties);
				  } catch (ElementNotVisibleException e2)
				  {
					  iMMPage.click_ReportingAnalysisLink(properties);
					  Thread.sleep(properties.waitShort);
					  iMMPage.click_StandardReportsLink(properties);
				  }
				  catch (ElementNotInteractableException e2)
				  {
					  iMMPage.click_ReportingAnalysisLink(properties);
					  Thread.sleep(properties.waitShort);
					  iMMPage.click_StandardReportsLink(properties);
				  }
			  }catch (ElementNotInteractableException e2)
			  {
				  iMMPage258.click_ReportingAnalysisLink(properties);
				  Thread.sleep(properties.waitShort);
				  iMMPage258.click_StandardReportsLink(properties);
			  }
			  
			  if(Util.isAlertPresent(driver)){
		            System.out.println(Util.isAlertPresent(driver));
		            driver.switchTo().alert().accept();
		            Thread.sleep(properties.waitLong * 2);
		        }
			  
			  if(ro7090b.verifyPresent_StandardReportsLabel(driver, properties)!= null) {
				  if(ro7090b.verifyText_StandardReportsLabel(ro7090b.defaultvalue_StandardReportsLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + ro7090b.getText_StandardReportsLabel() 
					  				+ "] doesn't match expected [" + ro7090b.defaultvalue_StandardReportsLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  Thread.sleep(properties.waitLong);
			  action = "Click Immunization Standard reports folder";
			  if(ro7090b.verifyPresent_ShowImmReportButton(driver, properties)!= null) {
				  ro7090b.click_ShowImmReportButton_JavascriptExecutor(driver, properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Click RO7090B";
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,400)");
			  if(ro7090b.verifyPresent_RO7090BLink(driver, properties)!= null) {
				  ro7090b.click_RO7090BLink_JavascriptExecutor(driver, properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  Date date = new Date();
			  DateFormat format = new SimpleDateFormat("yyyy/MM/dd");
			  String sDate = format.format(date).toString();
			  String[] temp = sDate.split("/");
			 
			  action = "Select report output radio button";
			  if(ro7090b.verifyPresent_ReportOutputRadioButton(driver, properties)!= null) {
				  ro7090b.select_ReportOutputRadioButton(properties);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Enter date from";
			  if(ro7090b.verifyPresent_DateFromTextBox(driver, properties)!= null) {
				  ro7090b.fill_DateFromTextBox(sDate, 1000);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Enter date to";
			  if(ro7090b.verifyPresent_DateToTextBox(driver, properties)!= null) {
				  ro7090b.waitForDisabledElement(driver, ro7090b.getElement_DateToTextBox(driver, properties), properties);
				  ro7090b.fill_DateToTextBox(sDate, 1000);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  Thread.sleep(properties.waitShort);
			  String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
			  
			  String res = "";
			  action = "Verify Generate button";
			  if(ro7090b.verifyPresent_GenerateReportButton(driver, properties)!= null) {
				  WebElement generateButton = ro7090b.getElement_GenerateReportButton(driver, properties);
				  if(generateButton.isEnabled())
				  {
					  res = BaseAction.postFormData(driver, properties, properties.host, request, "POST", properties.user, properties.psw, BaseAction.buildRequest(driver, "displayreport"), "excel").replaceAll("[^A-Za-z0-9]+", "");
				      //System.out.println(res);
				      test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - not clickable");  
				  }
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  action = "Verify ADG refreshed";
			  if(res != null){
				  if(res.contains(Client.LastName))
				  {
				  test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - not refreshed client name [" + Client.LastName +"] is not in report");  
				  }
			  }else{
			      test.fail(action + " - report not generated");
		      }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			//Util.isUIblocked();
			throw e;
		}
	}
	
}
