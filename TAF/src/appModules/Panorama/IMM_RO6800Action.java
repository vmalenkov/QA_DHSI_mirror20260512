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

public class IMM_RO6800Action extends BaseAction{	
	
	public static void RO6800(WebDriver driver,ExtentTest test,String clientID,String massImmsEventID,String resultSetID) throws Exception{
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
			  action = "Click RO6800";
			 // ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,400)");
			  if(reports.verifyPresent_RO6800Link()!= null) {
				  reports.click_RO6800Link_JavascriptExecutor(driver);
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
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Verify Client ID text box";
			  if(reports.verifyPresent_RO6800ClientIDTextBox()!= null) {
				 test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  if(!clientID.equals(""))
			  {
			    action = "Enter Client ID";
			    if(reports.verifyPresent_RO6800ClientIDTextBox()!= null) {
				  reports.fill_RO6800ClientIDTextBox(clientID, 100);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Mass Imms Event ID text box";
			    if(reports.verifyPresent_RO6800MassImmsIDTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  if(!massImmsEventID.equals(""))
			  {
			    action = "Enter User ID";
			    if(reports.verifyPresent_RO6800MassImmsIDTextBox()!= null) {
				  reports.fill_RO6800MassImmsIDTextBox(massImmsEventID, 100);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Verify Result Set ID text box";
			    if(reports.verifyPresent_RO6800ResultSetIDTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			  
			  if(!resultSetID.equals(""))
			  {
			    action = "Enter Client ID";
			    if(reports.verifyPresent_RO6800ResultSetIDTextBox()!= null) {
				  reports.fill_RO6800ResultSetIDTextBox(resultSetID, 100);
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
			  
			  action = "Verify RO6800 generated successfully";
			  if(res != null)
			  {
				  if(!clientID.equals(""))
				    {
				      if(res.contains(clientID))
				    {
				       test.pass(action + " - verified");
				     } else {
					          test.fail(action + " " +clientID + " - is not in report text");  
				             }
			         }
				  if(!massImmsEventID.equals(""))
				    {
				      if(res.contains(massImmsEventID))
				    {
				       test.pass(action + " - verified");
				     } else {
					          test.fail(action + " " +massImmsEventID + " - is not in report text");  
				             }
			         }
				  if(!resultSetID.equals(""))
				    {
				      if(res.contains(resultSetID))
				    {
				       test.pass(action + " - verified");
				     } else {
					          test.fail(action + " " +resultSetID + " - is not in report text");  
				             }
			         }
			  }
			  else {
			         test.fail(action + " - report not generated");
		           }
			  
			  action = "Verify logo present on report";
			  if(res != null)
			  {
				   if(res.contains("Logo present") || res.contains("Logopresent"))
				      {
				       test.pass(action + " - verified");
				      } else {
					          test.fail(action + " Logo not present on report");  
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
