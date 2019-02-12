package appModules.Panorama;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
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

public class IMM_RO7010Action extends BaseAction{	
	
	public static void RO7010(WebDriver driver,Properties properties, ExtentTest test,String babyBirthEvent,String SDL,String startDate,String endDate) throws Exception{
		String action = "";
		boolean isPass = true;
		
		
			  pageObjects.Panorama.IMM_Reports reports=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
			  try{	  
					 try
					  {
					    action = "Click Immunization Standard reports folder";
					    reports.click_ShowImmReportButton(properties);
						test.pass(action + " - clicked");
					  } catch(NoSuchElementException ne1)
					  {
					   action = "Navigate to Standard Reports Page";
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
						  
					         }
					  
					      if(Util.isAlertPresent(driver)){
				            System.out.println(Util.isAlertPresent(driver));
				            properties.driver.switchTo().alert().accept();
				            Thread.sleep(properties.waitLong * 2);
				            }
					  
					      if(reports.verifyPresent_StandardReportsLabel(driver, properties)!= null) {
						  if(reports.verifyText_StandardReportsLabel(reports.defaultvalue_StandardReportsLabel())) {
							  test.pass(action + " - verified");
						  }else {
							  test.fail(action + " - Title [" + reports.getText_StandardReportsLabel() 
							  				+ "] doesn't match expected [" + reports.defaultvalue_StandardReportsLabel() + "]");
						  }
					      }else {
						  test.fail(action + " - not present");
					      }
					  
					     action = "Click Immunization Standard reports folder";
					     if(reports.verifyPresent_ShowImmReportButton(driver, properties)!= null) {
					    	 reports.click_ShowImmReportButton(properties);
						    test.pass(action + " - clicked");
					       }else {
					              test.fail(action + " - not present");
				           }
					  } 
			  
			  Thread.sleep(properties.waitShort);
			  action = "Click RO7010";
			  //((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  if(reports.verifyPresent_RO7010Link(driver, properties)!= null) {
				  reports.click_RO7010Link_JavascriptExecutor(driver, properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Verify report filter page displays";
			  if(reports.verifyPresent_ReportFiltersLabel(driver, properties)!= null) {
				 test.pass(action + " - verified");
			 }else {
			     test.fail(action + " - not present");
		     }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Select PDF report output radio button";
			  if(reports.verifyPresent_PDFRadioButton(driver, properties)!= null) {
				  reports.select_PDFRadioButton(properties);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			    action = "Verify Jurisdictional Organization drop down";
			    if(reports.verifyPresent_RO7010BabyBirthEventList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!babyBirthEvent.equals(""))
				  {
				    action = "Select Jurisdictional Organization value";
				    if(reports.verifyPresent_RO7010BabyBirthEventList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7010BabyBirthEventLabel(driver, properties), properties);
				    	//Thread.sleep(Properties.waitShort);
				    	reports.click_RO7010BabyBirthEventLabel(properties);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7010BabyBirthEventList(driver, properties), properties);
				    	//Thread.sleep(Properties.waitShort);
				       	//reports.select_RO7010BabyBirthEventList(babyBirthEvent);
				    	WebElement orglList = reports.getElement_RO7010BabyBirthEventList(driver, properties);
				    	List<WebElement> options = orglList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(babyBirthEvent)) {
				    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    	break;}
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    
			    ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			    Thread.sleep(properties.waitShort);
			    action = "Verify SDL drop down";
			    if(reports.verifyPresent_RO7010SDLList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!SDL.equals(""))
				  {
				    action = "Select SDL value";
				    if(reports.verifyPresent_RO7010SDLList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7010SDLLabel(driver, properties), properties);
				    	reports.click_RO7010SDLLabel(properties);
				    	//Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7010SDLList(driver, properties), properties);
				       	//reports.select_RO7010SDLList(SDL);
				    	WebElement sdllList = reports.getElement_RO7010SDLList(driver, properties);
				    	List<WebElement> options = sdllList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(SDL)) {
				    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    	break;}
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			  Thread.sleep(properties.waitShort);  
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  Thread.sleep(properties.waitShort);
			  action = "Verify Date from text box";
			    if(reports.verifyPresent_RO7010FromDateTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			  Thread.sleep(properties.waitShort);
			  if(!startDate.equals(""))
			  {
			    action = "Enter Immunization from Date";
			    if(reports.verifyPresent_RO7010FromDateTextBox(driver, properties)!= null) {
			    	reports.waitForDisabledElement(driver, reports.getElement_RO7010FromDateTextBox(driver, properties), properties);
			    	reports.fill_RO7010FromDateTextBox(startDate, 1000);
			    	test.pass(action + " - entered");
			    }else {
			    	test.fail(action + " - not present");
		        } 
			  }
			  
			  Thread.sleep(properties.waitShort);
			  action = "Verify Date To text box";
			    if(reports.verifyPresent_RO7010ToDateTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  Thread.sleep(properties.waitShort);  
			  if(!endDate.equals(""))
			  {
			    action = "Enter Immunization To date";
			    if(reports.verifyPresent_RO7010ToDateTextBox(driver, properties)!= null) {
			    	reports.waitForDisabledElement(driver, reports.getElement_RO7010ToDateTextBox(driver, properties), properties);
			    	reports.fill_RO7010ToDateTextBox(endDate, 1000);
			    	test.pass(action + " - entered");
			    }else {
			    	test.fail(action + " - not present");
		        } 
			  }
			  Thread.sleep(properties.waitShort);
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  Thread.sleep(properties.waitShort);  
			  reports.click_ReportFiltersLabel(properties);
			  Thread.sleep(properties.waitShort);
			  String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
			  String res = "";
			  action = "Verify Generate button";
			  if(reports.verifyPresent_GenerateReportButton(driver, properties)!= null) {
				  WebElement generateButton = reports.getElement_GenerateReportButton(driver, properties);
				  if(generateButton.isEnabled())
				  {
					  //Provide form id in BaseAction.buildRequest method for which encoded key value paired request build is required to generate report
					  res = BaseAction.postFormData(driver, properties, properties.host, request, "POST", properties.user, properties.psw, BaseAction.buildRequest(driver, "displayreport"), "pdf").replaceAll("[^A-Za-z0-9]+", "");
					 // System.out.println(res);
				  test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - not clickable");  
				  }
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  action = "Verify RO7010 generated successfully";
			  if(res != null)
			  {
				    if(res.contains("Gender"))
				      {
				       test.pass(action + " - verified");
				      } else {
					          test.fail(action + "Gender - is not in report text");  
				             }
			  }
			  else {
			         test.fail(action + " - report not generated");
		           }
			  
			  
			  action = "Click Return to go back to reports folder";
			    if(reports.verifyPresent_ReturnButton(driver, properties)!= null) {
			       reports.click_ReturnButton(properties);
				   test.pass(action + " - clicked");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			reports.click_ReturnButton(properties);
			//Util.isUIblocked();
			throw e;
		}
	}
	
}
