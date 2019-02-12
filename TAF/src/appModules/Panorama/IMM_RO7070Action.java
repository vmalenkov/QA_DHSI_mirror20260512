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

public class IMM_RO7070Action extends BaseAction{	
	
	public static void RO7070(WebDriver driver,Properties properties, ExtentTest test,String clientID,String resultSetID,String MieID,String HCNorOIID,String includeContra) throws Exception{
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
			  action = "Click RO7070";
			  //((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  if(reports.verifyPresent_RO7070Link(driver, properties)!= null) {
				  reports.click_RO7070Link_JavascriptExecutor(driver, properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  Thread.sleep(properties.waitShort);
			  action = "Verify report filter page displays";
			  if(reports.verifyPresent_ReportFiltersLabel(driver, properties)!= null) {
				 test.pass(action + " - verified");
			 }else {
			     test.fail(action + " - not present");
		     }
			  
			    action = "Verify Selected Client ID text box";
			    if(reports.verifyPresent_RO7070ClientIDTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			     if(!clientID.equals(""))
				  {
				    action = "Select client ID value";
				    if(reports.verifyPresent_RO7070ClientIDTextBox(driver, properties)!= null) {
				    	//((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7070ClientIDTextBox(driver, properties), properties);
				    	reports.fill_RO7070ClientIDTextBox(clientID, 1000);
				        test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			     
			     action = "Verify Selected Result Set ID text box";
				    if(reports.verifyPresent_RO7070ResultSetIDTextBox(driver, properties)!= null) {
					   test.pass(action + " - verified");
				    }else {
				     test.fail(action + " - not present");
			        } 
				    
				     if(!resultSetID.equals(""))
					  {
					    action = "Select result set ID value";
					    if(reports.verifyPresent_RO7070ResultSetIDTextBox(driver, properties)!= null) {
					    	//((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
					    	reports.waitForDisabledElement(driver, reports.getElement_RO7070ResultSetIDTextBox(driver, properties), properties);
					    	reports.fill_RO7070ResultSetIDTextBox(resultSetID, 1000);
					        test.pass(action + " - selected");
					    }else {
					     test.fail(action + " - not present");
				        } 
					  }
				     
				     action = "Verify Selected MIE ID text box";
					    if(reports.verifyPresent_RO7070MIEIDTextBox(driver, properties)!= null) {
						   test.pass(action + " - verified");
					    }else {
					     test.fail(action + " - not present");
				        } 
					    
					     if(!MieID.equals(""))
						  {
						    action = "Select result set ID value";
						    if(reports.verifyPresent_RO7070MIEIDTextBox(driver, properties)!= null) {
						    	reports.waitForDisabledElement(driver, reports.getElement_RO7070MIEIDTextBox(driver, properties), properties);
						    	//((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
						    	reports.fill_RO7070MIEIDTextBox(MieID, 1000);
						        test.pass(action + " - selected");
						    }else {
						     test.fail(action + " - not present");
					        } 
						  }
			   
			    Thread.sleep(properties.waitLong);
			    action = "Verify display HCN or OIID drop down";
			    if(reports.verifyPresent_RO7070HCNOrOIIDList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!HCNorOIID.equals(""))
				  {
				    action = "Select HCN Or OIID";
				    if(reports.verifyPresent_RO7070HCNOrOIIDList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7070HCNOrOIIDLabel(driver, properties), properties);
				    	reports.click_RO7070HCNOrOIIDLabel(properties);
				    	//Thread.sleep(Properties.waitShort);
				       	//reports.select_RO7070GradeList(grade);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7070HCNOrOIIDList(driver, properties), properties);
				    	WebElement gradeList = reports.getElement_RO7070HCNOrOIIDList(driver, properties);
				    	List<WebElement> options = gradeList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(HCNorOIID)) {
				    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    	break;}
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    
			    //Thread.sleep(Properties.waitLong);
			    action = "Verify include contra drop down";
			    if(reports.verifyPresent_RO7070IncludeContraList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    			    
			    if(!includeContra.equals(""))
				  {
				    action = "Select include contra Yes or No";
				    if(reports.verifyPresent_RO7070IncludeContraList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(properties.waitShort);
				    	reports.click_RO7070IncludeContraLabel(properties);
				    	//Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7070IncludeContraList(driver, properties), properties);
				       	//reports.select_RO7070GradeList(grade);
				    	WebElement gradeList = reports.getElement_RO7070IncludeContraList(driver, properties);
				    	List<WebElement> options = gradeList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(includeContra)) {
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
					 //System.out.println(res);
				  test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - not clickable");  
				  }
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  action = "Verify RO7070 generated successfully";
			  if(res != null)
			  {
				   if(res.contains("Mumps"))
				      {
				       test.pass(action + " - verified");
				      } else {
					          test.fail(action + " Mumps - is not in report text");  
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
