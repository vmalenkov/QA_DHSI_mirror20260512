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

public class IMM_RO7002Action extends BaseAction{	
	
	public static void RO7002(WebDriver driver,ExtentTest test,String clientID,String HCN,String userID,String roAction,String startDate,String endDate) throws Exception{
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
			  action = "Click RO7002";
			 //((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  if(reports.verifyPresent_RO7002Link()!= null) {
				  reports.click_RO7002Link_JavascriptExecutor(driver);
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
			  
			  action = "Verify Client ID text box";
			  if(reports.verifyPresent_RO7002ClientIDTextBox()!= null) {
				 test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  if(!clientID.equals(""))
			  {
			    action = "Enter Client ID";
			    if(reports.verifyPresent_RO7002ClientIDTextBox()!= null) {
				  reports.fill_RO7002ClientIDTextBox(clientID, 1000);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			    action = "Verify Health Card Number text box";
			    if(reports.verifyPresent_RO7002HCNTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  if(!HCN.equals(""))
			  {
			    action = "Enter User ID";
			    if(reports.verifyPresent_RO7002HCNTextBox()!= null) {
				  reports.fill_RO7002HCNTextBox(HCN, 100);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			  action = "Verify User ID text box";
			    if(reports.verifyPresent_RO7002UserIDTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			  
			  if(!userID.equals(""))
			  {
			    action = "Enter Client ID";
			    if(reports.verifyPresent_RO7002UserIDTextBox()!= null) {
				  reports.fill_RO7002UserIDTextBox(userID, 100);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			  action = "Verify Action drop down";
			    if(reports.verifyPresent_RO7002ActionList()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!roAction.equals(""))
				  {
				    action = "Select action value";
				    if(reports.verifyPresent_RO7002ActionList()!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(Properties.waitShort);
				    	reports.click_RO7002ActionLabel();
				    	//Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7002ActionList());
				       	reports.select_RO7002ActionList(roAction);
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  Thread.sleep(Properties.waitShort);
			  action = "Verify Date from text box";
			    if(reports.verifyPresent_DateFromTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			  //Thread.sleep(Properties.waitShort);
			  if(!startDate.equals(""))
			  {
			    action = "Enter DOB from Date";
			    if(reports.verifyPresent_DateFromTextBox()!= null) {
				  reports.fill_DateFromTextBox(startDate, 1000);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Verify Date To text box";
			    if(reports.verifyPresent_DateToTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  //Thread.sleep(Properties.waitShort);  
			  if(!endDate.equals(""))
			  {
			    action = "Enter End date";
			    if(reports.verifyPresent_DateToTextBox()!= null) {
			    	reports.waitForDisabledElement(driver, reports.getElement_DateToTextBox());
			    	reports.fill_DateToTextBox(endDate, 1000);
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
					  //System.out.println(res);
				  test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - not clickable");  
				  }
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  action = "Verify RO7002 generated successfully";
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
				  if(!HCN.equals(""))
				    {
				      if(res.contains(HCN))
				    {
				       test.pass(action + " - verified");
				     } else {
					          test.fail(action + " " +HCN + " - is not in report text");  
				             }
			         }
				  if(!userID.equals(""))
				    {
				      if(res.contains(userID))
				    {
				       test.pass(action + " - verified");
				     } else {
					          test.fail(action + " " +userID + " - is not in report text");  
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
