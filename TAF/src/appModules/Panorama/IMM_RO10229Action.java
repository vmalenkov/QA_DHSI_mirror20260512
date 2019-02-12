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

public class IMM_RO10229Action extends BaseAction{	
	
	public static void RO10229(WebDriver driver,Properties properties, ExtentTest test,String accName,String userID,String clientID,String startDate,String endDate,String groupBy) throws Exception{
		String action = "";
		boolean isPass = true;
		
		
			  pageObjects.Panorama.IMM_Reports ro10229=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
	    try{	  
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
			  
			  if(ro10229.verifyPresent_StandardReportsLabel(driver, properties)!= null) {
				  if(ro10229.verifyText_StandardReportsLabel(ro10229.defaultvalue_StandardReportsLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + ro10229.getText_StandardReportsLabel() 
					  				+ "] doesn't match expected [" + ro10229.defaultvalue_StandardReportsLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  action = "Click Immunization Standard reports folder";
			  if(ro10229.verifyPresent_ShowImmReportButton(driver, properties)!= null) {
				  ro10229.click_ShowImmReportButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Click ro10229";
			 // ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,400)");
			  if(ro10229.verifyPresent_RO10229Link(driver, properties)!= null) {
				  ro10229.click_RO10229Link_JavascriptExecutor(driver, properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Verify report filter page displays";
			  if(ro10229.verifyPresent_ReportFiltersLabel(driver, properties)!= null) {
				 test.pass(action + " - verified");
			 }else {
			     test.fail(action + " - not present");
		     }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Select PDF report output radio button";
			  if(ro10229.verifyPresent_PDFRadioButton(driver, properties)!= null) {
				  ro10229.select_PDFRadioButton(properties);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify Excel report output radio button";
			  if(ro10229.verifyPresent_ExcelRadioButton(driver, properties)!= null) {
				 test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify Exceldata report output radio button";
			  if(ro10229.verifyPresent_DataRadioButton(driver, properties)!= null) {
				 test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify Organization text box";
			  if(ro10229.verifyPresent_RO10229OrgTextBox(driver, properties)!= null) {
				 test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Verify Account Name text box";
			    if(ro10229.verifyPresent_RO10229AccNameTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  if(!accName.equals(""))
			  {
			    action = "Enter Account Name";
			    if(ro10229.verifyPresent_RO10229AccNameTextBox(driver, properties)!= null) {
				  ro10229.fill_RO10229AccNameTextBox(accName, 1000);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			    action = "Verify User ID text box";
			    if(ro10229.verifyPresent_RO10229UserIDTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  if(!userID.equals(""))
			  {
			    action = "Enter User ID";
			    if(ro10229.verifyPresent_RO10229UserIDTextBox(driver, properties)!= null) {
				  ro10229.fill_RO10229UserIDTextBox(userID, 1000);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			  action = "Verify Client ID text box";
			    if(ro10229.verifyPresent_RO10229ClientIDTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  if(!clientID.equals(""))
			  {
			    action = "Enter Client ID";
			    if(ro10229.verifyPresent_RO10229ClientIDTextBox(driver, properties)!= null) {
				  ro10229.fill_RO10229ClientIDTextBox(clientID, 1000);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			  action = "Verify Start Date text box";
			    if(ro10229.verifyPresent_DateFromTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  if(!startDate.equals(""))
			  {
			    action = "Enter Start Date";
			    if(ro10229.verifyPresent_DateFromTextBox(driver, properties)!= null) {
				  ro10229.fill_DateFromTextBox(startDate, 1000);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Verify End Date text box";
			    if(ro10229.verifyPresent_DateToTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  if(!endDate.equals(""))
			  {
			    action = "Enter End date";
			    if(ro10229.verifyPresent_DateToTextBox(driver, properties)!= null) {
				  ro10229.fill_DateToTextBox(endDate, 1000);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  //Thread.sleep(Properties.waitShort);
			  //((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  //ro10229.click_ReportFiltersLabel();
			  
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Available business context text box";
			    if(ro10229.verifyPresent_RO10229AvailableBussTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Selected business context text box";
			    if(ro10229.verifyPresent_RO10229selectedBussTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Group by drop down";
			    if(ro10229.verifyPresent_GroupbyList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!groupBy.equals(""))
				  {
				    action = "Select Group by value";
				    if(ro10229.verifyPresent_GroupbyList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,500)");
				    	Thread.sleep(properties.waitShort);
				    	ro10229.waitForDisabledElement(driver, ro10229.getElement_GroupbyLabel(driver, properties), properties);
				    	//Thread.sleep(Properties.waitShort);
				    	ro10229.click_GroupbyLabel(properties);
				    	//Thread.sleep(Properties.waitShort);
				    	ro10229.waitForDisabledElement(driver, ro10229.getElement_GroupbyList(driver, properties), properties);
				      	ro10229.select_GroupbyList(groupBy, properties);
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			      Thread.sleep(properties.waitShort);
				  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				  Thread.sleep(properties.waitShort);  
				  ro10229.click_ReportFiltersLabel(properties);
				  Thread.sleep(properties.waitShort);   
			  
			  String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
			  String res = "";
			  action = "Verify Generate button";
			  if(ro10229.verifyPresent_GenerateReportButton(driver, properties)!= null) {
				  WebElement generateButton = ro10229.getElement_GenerateReportButton(driver, properties);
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
			  
			  action = "Verify RO10229 generated successfully";
			  if(res != null){
				  if(res.contains("Timestamp"))
				  {
				  test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - Timestamp is not in report text");  
				  }
			  }else{
			      test.fail(action + " - report not generated");
		      }
			  
			  action = "Click Return to go back to reports folder";
			    if(ro10229.verifyPresent_ReturnButton(driver, properties)!= null) {
			       ro10229.click_ReturnButton(properties);
				   test.pass(action + " - clicked");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			ro10229.click_ReturnButton(properties);
			//Util.isUIblocked();
			throw e;
		}
	}
	
}
