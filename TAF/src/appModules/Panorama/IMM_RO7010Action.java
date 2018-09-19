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
	
	public static void RO7010(WebDriver driver,ExtentTest test,String babyBirthEvent,String SDL,String startDate,String endDate) throws Exception{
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
					    reports.click_ShowImmReportButton();
						test.pass(action + " - clicked");
					  } catch(NoSuchElementException ne1)
					  {
					   action = "Navigate to Standard Reports Page";
					   try {
						  iMMPage258.click_StandardReportsLink();
					     } catch (ElementNotVisibleException e1)
					     {
						  iMMPage258.click_ReportingAnalysisLink();
						  Thread.sleep(Properties.waitShort);
						  iMMPage258.click_StandardReportsLink();
					     } catch (NoSuchElementException e1)
					       { 
						    try {
						         iMMPage.click_StandardReportsLink();
						        } catch (ElementNotVisibleException e2)
						          {
							       iMMPage.click_ReportingAnalysisLink();
							       Thread.sleep(Properties.waitShort);
							       iMMPage.click_StandardReportsLink();
						          }
						  
					         }
					  
					      if(Util.isAlertPresent()){
				            System.out.println(Util.isAlertPresent());
				            Properties.driver.switchTo().alert().accept();
				            Thread.sleep(Properties.waitLong * 2);
				            }
					  
					      if(reports.verifyPresent_StandardReportsLabel()!= null) {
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
					     if(reports.verifyPresent_ShowImmReportButton()!= null) {
					    	 reports.click_ShowImmReportButton();
						    test.pass(action + " - clicked");
					       }else {
					              test.fail(action + " - not present");
				           }
					  } 
			  
			  Thread.sleep(Properties.waitShort);
			  action = "Click RO7010";
			  //((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  if(reports.verifyPresent_RO7010Link()!= null) {
				  reports.click_RO7010Link_JavascriptExecutor(driver);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Verify report filter page displays";
			  if(reports.verifyPresent_ReportFiltersLabel()!= null) {
				 test.pass(action + " - verified");
			 }else {
			     test.fail(action + " - not present");
		     }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Select PDF report output radio button";
			  if(reports.verifyPresent_PDFRadioButton()!= null) {
				  reports.select_PDFRadioButton();
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			    action = "Verify Jurisdictional Organization drop down";
			    if(reports.verifyPresent_RO7010BabyBirthEventList()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!babyBirthEvent.equals(""))
				  {
				    action = "Select Jurisdictional Organization value";
				    if(reports.verifyPresent_RO7010BabyBirthEventList()!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7010BabyBirthEventLabel());
				    	//Thread.sleep(Properties.waitShort);
				    	reports.click_RO7010BabyBirthEventLabel();
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7010BabyBirthEventList());
				    	//Thread.sleep(Properties.waitShort);
				       	//reports.select_RO7010BabyBirthEventList(babyBirthEvent);
				    	WebElement orglList = reports.getElement_RO7010BabyBirthEventList();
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
			    Thread.sleep(Properties.waitShort);
			    action = "Verify SDL drop down";
			    if(reports.verifyPresent_RO7010SDLList()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!SDL.equals(""))
				  {
				    action = "Select SDL value";
				    if(reports.verifyPresent_RO7010SDLList()!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7010SDLLabel());
				    	reports.click_RO7010SDLLabel();
				    	//Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7010SDLList());
				       	//reports.select_RO7010SDLList(SDL);
				    	WebElement sdllList = reports.getElement_RO7010SDLList();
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
			  Thread.sleep(Properties.waitShort);  
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  Thread.sleep(Properties.waitShort);
			  action = "Verify Date from text box";
			    if(reports.verifyPresent_RO7010FromDateTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			  Thread.sleep(Properties.waitShort);
			  if(!startDate.equals(""))
			  {
			    action = "Enter Immunization from Date";
			    if(reports.verifyPresent_RO7010FromDateTextBox()!= null) {
			    	reports.waitForDisabledElement(driver, reports.getElement_RO7010FromDateTextBox());
			    	reports.fill_RO7010FromDateTextBox(startDate, 1000);
			    	test.pass(action + " - entered");
			    }else {
			    	test.fail(action + " - not present");
		        } 
			  }
			  
			  Thread.sleep(Properties.waitShort);
			  action = "Verify Date To text box";
			    if(reports.verifyPresent_RO7010ToDateTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  Thread.sleep(Properties.waitShort);  
			  if(!endDate.equals(""))
			  {
			    action = "Enter Immunization To date";
			    if(reports.verifyPresent_RO7010ToDateTextBox()!= null) {
			    	reports.waitForDisabledElement(driver, reports.getElement_RO7010ToDateTextBox());
			    	reports.fill_RO7010ToDateTextBox(endDate, 1000);
			    	test.pass(action + " - entered");
			    }else {
			    	test.fail(action + " - not present");
		        } 
			  }
			  Thread.sleep(Properties.waitShort);
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  Thread.sleep(Properties.waitShort);  
			  reports.click_ReportFiltersLabel();
			  Thread.sleep(Properties.waitShort);
			  String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
			  String res = "";
			  action = "Verify Generate button";
			  if(reports.verifyPresent_GenerateReportButton()!= null) {
				  WebElement generateButton = reports.getElement_GenerateReportButton();
				  if(generateButton.isEnabled())
				  {
					  //Provide form id in BaseAction.buildRequest method for which encoded key value paired request build is required to generate report
					  res = BaseAction.postFormData(driver, Properties.host, request, "POST", Properties.user, Properties.psw, BaseAction.buildRequest(driver, "displayreport"), "pdf").replaceAll("[^A-Za-z0-9]+", "");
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
			    if(reports.verifyPresent_ReturnButton()!= null) {
			       reports.click_ReturnButton();
				   test.pass(action + " - clicked");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			reports.click_ReturnButton();
			//Util.isUIblocked();
			throw e;
		}
	}
	
}
