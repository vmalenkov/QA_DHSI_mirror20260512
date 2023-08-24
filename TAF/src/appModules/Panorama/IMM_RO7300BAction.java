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
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotVisibleException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class IMM_RO7300BAction extends BaseAction{	
	
	public static void RO7300B(WebDriver driver,Properties properties, ExtentTest test,String queryID,String HCN,String clientID,String grade,String phone,String address,String parent,String disease,String history) throws Exception{
		String action = "";
		boolean isPass = true;
		
		
			  pageObjects.Panorama.IMM_Reports reports=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
			  try{	  
				       action = "Navigate to Standard Reports Page";
					   try {
							  iMMPage.click_StandardReportsLink_JavascriptExecutor(driver, properties);
						  } catch (ElementNotVisibleException e1)
						  {
							  iMMPage.click_ReportingAnalysisLink_JavascriptExecutor(driver, properties);
							  Thread.sleep(properties.waitShort);
							  iMMPage.click_StandardReportsLink_JavascriptExecutor(driver, properties);
						  } catch (NoSuchElementException e1)
						  { 
							  try {
							  iMMPage258.click_StandardReportsLink_JavascriptExecutor(driver, properties);
							  } catch (ElementNotVisibleException e2)
							  {
								  iMMPage258.click_ReportingAnalysisLink_JavascriptExecutor(driver, properties);
								  Thread.sleep(properties.waitShort);
								  iMMPage258.click_StandardReportsLink_JavascriptExecutor(driver, properties);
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
									 
			  Thread.sleep(properties.waitShort);
			  action = "Click RO7300B";
			 // ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,400)");
			  if(reports.verifyPresent_RO7300BLink(driver, properties)!= null) {
				  reports.click_RO7300BLink_JavascriptExecutor(driver, properties);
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
			    action = "Verify Query ID text box";
			    if(reports.verifyPresent_RO7300BQueryIDTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  Thread.sleep(properties.waitShort);
			  if(!queryID.equals(""))
			  {
			    action = "Enter Query ID";
			    if(reports.verifyPresent_RO7300BQueryIDTextBox(driver, properties)!= null) {
			    	reports.waitForDisabledElement(driver, reports.getElement_RO7300BQueryIDTextBox(driver, properties), properties);
			    	Thread.sleep(properties.waitShort);
			    	reports.fill_RO7300BQueryIDTextBox(queryID, 1000);
			    	test.pass(action + " - entered");
			    }else {
			    	test.fail(action + " - not present");
		        } 
			  }
			  Thread.sleep(properties.waitShort);
			  pageObjects.Panorama.IMM_Reports reports0=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			  reports0.click_ReportFiltersLabel(properties);
			  Thread.sleep(properties.waitLong);
			  action = "Select results set value";
			    if(reports0.verifyPresent_RO7300BForecastQueryClientList(driver, properties)!= null) {
			    	reports0.click_ReportFiltersLabel(properties);
			    	Thread.sleep(properties.waitShort);
			    	reports0.waitForDisabledElement(driver, reports0.getElement_RO7300BForecastQueryClientLabel(driver, properties), properties);
			    	//Thread.sleep(properties.waitShort);
			    	reports0.click_RO7300BForecastQueryClientLabel_JavascriptExecutor(driver, properties);
			    	//Thread.sleep(Properties.waitShort);
			    	reports0.waitForDisabledElement(driver, reports0.getElement_RO7300BForecastQueryClientList(driver, properties), properties);
			    	reports0.getElement_RO7300BForecastQueryClientList(driver, properties).click();
				    test.pass(action + " - selected");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    pageObjects.Panorama.IMM_Reports reports1=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			   
			    //Thread.sleep(properties.waitShort);
			    try {
			    	reports1.getElement_RO7300BHCNList(driver, properties);
			    }catch(StaleElementReferenceException e) {
			    	reports1=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			    	reports1.getElement_RO7300BHCNList(driver, properties);
			    }
			    
			    reports1.getElement_RO7300BHCNList(driver, properties);
			    action = "Verify Include HCN drop down";
			    if(reports1.verifyPresent_RO7300BHCNList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!HCN.equals(""))
				  {
				    action = "Select Grade value";
				    if(reports1.verifyPresent_RO7300BHCNList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(properties.waitShort);
				    	reports1.waitForDisabledElement(driver, reports1.getElement_RO7300BHCNLabel(driver, properties), properties);
				    	reports1.click_RO7300BHCNLabel(properties);
				    	reports1.waitForDisabledElement(driver, reports1.getElement_RO7300BHCNList(driver, properties), properties);
				    	WebElement hcnList = reports1.getElement_RO7300BHCNList(driver, properties);
				    	List<WebElement> options = hcnList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(HCN)) {
				    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    	break;}
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    pageObjects.Panorama.IMM_Reports reports11=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			    
			    //Thread.sleep(properties.waitShort);
			    try {
			    	reports11.getElement_RO7300BClientIDOIIDList(driver, properties);
			    }catch(StaleElementReferenceException e) {
			    	reports11=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			    	reports11.getElement_RO7300BClientIDOIIDList(driver, properties);
			    }
			    
			    
			    action = "Verify Include Client ID/OIID drop down";
			    if(reports11.verifyPresent_RO7300BClientIDOIIDList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!clientID.equals(""))
				  {
				    action = "Select Client ID/OIID value";
				    if(reports11.verifyPresent_RO7300BClientIDOIIDList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(properties.waitShort);
				    	reports11.waitForDisabledElement(driver, reports11.getElement_RO7300BClientIDOIIDLabel(driver, properties), properties);

				    	reports11.click_RO7300BClientIDOIIDLabel(properties);
				    	reports11.waitForDisabledElement(driver, reports11.getElement_RO7300BClientIDOIIDList(driver, properties), properties);
				    	WebElement clientIdList = reports11.getElement_RO7300BClientIDOIIDList(driver, properties);
				    	List<WebElement> options = clientIdList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(clientID)) {
				    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    	break;}
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    pageObjects.Panorama.IMM_Reports reports12=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			    
			    //Thread.sleep(properties.waitShort);
			    try {
			    	reports12.getElement_RO7300BGradeClassList(driver, properties);
			    }catch(StaleElementReferenceException e) {
			    	reports12=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			    	reports12.getElement_RO7300BGradeClassList(driver, properties);
			    }
			    
			    
			    action = "Verify Include Grade and Class drop down";
			    if(reports12.verifyPresent_RO7300BGradeClassList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!grade.equals(""))
				  {
				    action = "Select Grade and Class value";
				    if(reports12.verifyPresent_RO7300BGradeClassList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(properties.waitShort);
				    	reports12.waitForDisabledElement(driver, reports12.getElement_RO7300BGradeClassLabel(driver, properties), properties);

				    	reports12.click_RO7300BGradeClassLabel(properties);
				    	reports12.waitForDisabledElement(driver, reports12.getElement_RO7300BGradeClassList(driver, properties), properties);
				    	WebElement gradeClassList = reports12.getElement_RO7300BGradeClassList(driver, properties);
				    	List<WebElement> options = gradeClassList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(grade)) {
				    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    	break;}
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    pageObjects.Panorama.IMM_Reports reports13=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			    
			    //Thread.sleep(properties.waitShort);
			    try {
			    	reports13.getElement_RO7300BPhoneList(driver, properties);
			    }catch(StaleElementReferenceException e) {
			    	reports13=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			    	reports13.getElement_RO7300BPhoneList(driver, properties);
			    }
			    
			   
			    action = "Verify Include phone number drop down";
			    if(reports13.verifyPresent_RO7300BPhoneList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!phone.equals(""))
				  {
				    action = "Select phone number value";
				    if(reports13.verifyPresent_RO7300BPhoneList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(properties.waitShort);
				    	reports13.waitForDisabledElement(driver, reports13.getElement_RO7300BPhoneLabel(driver, properties), properties);
				    	reports13.click_RO7300BPhoneLabel(properties);
				    	reports13.waitForDisabledElement(driver, reports13.getElement_RO7300BPhoneList(driver, properties), properties);
				    	WebElement phoneList = reports13.getElement_RO7300BPhoneList(driver, properties);
				    	List<WebElement> options = phoneList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(phone)) {
				    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    	break;}
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    pageObjects.Panorama.IMM_Reports reports2=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			    
			    //Thread.sleep(properties.waitShort);
			    try {
			    	reports2.getElement_RO7300BAddressList(driver, properties);
			    }catch(StaleElementReferenceException e) {
			    	reports2=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			    	reports2.getElement_RO7300BAddressList(driver, properties);
			    }
			    
			    reports2.getElement_RO7300BAddressList(driver, properties);
			    action = "Verify Include address drop down";
			    if(reports2.verifyPresent_RO7300BAddressList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!address.equals(""))
				  {
				    action = "Select address value";
				    if(reports2.verifyPresent_RO7300BAddressList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
				    	Thread.sleep(properties.waitShort);
				    	reports2.waitForDisabledElement(driver, reports2.getElement_RO7300BAddressLabel(driver, properties), properties);
				    	reports2.click_RO7300BAddressLabel(properties);
				    	reports2.waitForDisabledElement(driver, reports2.getElement_RO7300BAddressList(driver, properties), properties);
				    	WebElement addressList = reports2.getElement_RO7300BAddressList(driver, properties);
				    	List<WebElement> options = addressList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(address)) {
				    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    	break;}
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    pageObjects.Panorama.IMM_Reports reports21=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			    
			    //Thread.sleep(properties.waitShort);
			    try {
			    	reports21.getElement_RO7300BParentInfoList(driver, properties);
			    }catch(StaleElementReferenceException e) {
			    	reports21=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			    	reports21.getElement_RO7300BParentInfoList(driver, properties);
			    }
			    
			    
			    action = "Verify Include Parent/Guardian info drop down";
			    if(reports21.verifyPresent_RO7300BParentInfoList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!parent.equals(""))
				  {
				    action = "Select Parent/Guardian info value";
				    if(reports21.verifyPresent_RO7300BParentInfoList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
				    	Thread.sleep(properties.waitShort);
				    	reports21.waitForDisabledElement(driver, reports21.getElement_RO7300BParentInfoLabel(driver, properties), properties);
				    	reports21.click_RO7300BParentInfoLabel(properties);
				    	reports21.waitForDisabledElement(driver, reports21.getElement_RO7300BParentInfoList(driver, properties), properties);
				    	WebElement parentInfoList = reports21.getElement_RO7300BParentInfoList(driver, properties);
				    	List<WebElement> options = parentInfoList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(parent)) {
				    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    	break;}
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    pageObjects.Panorama.IMM_Reports reports22=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			    
			    //Thread.sleep(properties.waitShort);
			    try {
			    	reports22.getElement_RO7300BDiseaseList(driver, properties);
			    }catch(StaleElementReferenceException e) {
			    	reports22=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			    	reports22.getElement_RO7300BDiseaseList(driver, properties);
			    }
			    
			    
			    action = "Verify Include  Disease(s) / Agent(s) drop down";
			    if(reports22.verifyPresent_RO7300BDiseaseList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!disease.equals(""))
				  {
				    action = "Select  Disease(s) / Agent(s) value";
				    if(reports22.verifyPresent_RO7300BDiseaseList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
				    	Thread.sleep(properties.waitShort);
				    	reports22.waitForDisabledElement(driver, reports22.getElement_RO7300BDiseaseLabel(driver, properties), properties);
				    	reports22.click_RO7300BDiseaseLabel(properties);
				    	reports22.waitForDisabledElement(driver, reports22.getElement_RO7300BDiseaseList(driver, properties), properties);
				    	WebElement diseaseList = reports22.getElement_RO7300BDiseaseList(driver, properties);
				    	List<WebElement> options = diseaseList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(disease)) {
				    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    	break;}
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    
			    //Thread.sleep(properties.waitShort);
			    pageObjects.Panorama.IMM_Reports reports23=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			    
			    //Thread.sleep(properties.waitShort);
			    try {
			    	reports23.getElement_RO7300BHistoryList(driver, properties);
			    }catch(StaleElementReferenceException e) {
			    	reports23=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			    	reports23.getElement_RO7300BHistoryList(driver, properties);
			    }
			    
			    
			    action = "Verify Include  Imms History and Meningococcal flag for ISPA drop down";
			    if(reports23.verifyPresent_RO7300BHistoryList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!history.equals(""))
				  {
				    action = "Select  Imms History and Meningococcal flag for ISPA value";
				    if(reports23.verifyPresent_RO7300BHistoryList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,100)");
				    	Thread.sleep(properties.waitShort);
				    	reports23.waitForDisabledElement(driver, reports23.getElement_RO7300BHistoryLabel(driver, properties), properties);
				    	reports23.click_RO7300BHistoryLabel(properties);
				    	reports23.waitForDisabledElement(driver, reports23.getElement_RO7300BHistoryList(driver, properties), properties);
				    	WebElement historyList = reports23.getElement_RO7300BHistoryList(driver, properties);
				    	List<WebElement> options = historyList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(history)) {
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
			  reports23.click_ReportFiltersLabel(properties);
			  Thread.sleep(properties.waitShort);
			  String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
			  String res = "";
			  action = "Verify Generate button";
			  if(reports2.verifyPresent_GenerateReportButton(driver, properties)!= null) {
				  WebElement generateButton = reports23.getElement_GenerateReportButton(driver, properties);
				  if(generateButton.isEnabled())
				  {
					  //Provide form id in BaseAction.buildRequest method for which encoded key value paired request build is required to generate report
					  res = BaseAction.postFormData(driver, properties, properties.host, request, "POST", properties.user, properties.psw, BaseAction.buildRequest(driver, "displayreport"), "excel").replaceAll("[^A-Za-z0-9]+", "");
					 //System.out.println(res);
				  test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - not clickable");  
				  }
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  action = "Verify RO7300B generated successfully";
			  if(res != null)
			  {
				  if(res.contains("Diphtheria"))
			      {
			       test.pass(action + " - verified");
			      } else {
				          test.fail(action + " Diphtheria - is not in report text");  
			             }
			  }
			  else {
			         test.fail(action + " - report not generated");
		           }				  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
}
