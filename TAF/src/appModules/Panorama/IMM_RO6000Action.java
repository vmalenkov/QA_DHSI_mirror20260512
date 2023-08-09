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

public class IMM_RO6000Action extends BaseAction{	
	
	public static void RO6000(WebDriver driver,Properties properties, ExtentTest test, String school,
			                  String grade,String preMappingValues,String genderOutput) throws Exception{
		String action = "";
		boolean isPass = true;
		
		      pageObjects.Panorama.IMM_Reports reports=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			  //pageObjects.Panorama.IMM_Reports reports=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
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
			  action = "Click reports";
			 // ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,400)");
			  if(reports.verifyPresent_RO6000Link(driver, properties)!= null) {
				  reports.click_RO6000Link_JavascriptExecutor(driver, properties);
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
			  action = "Select Excel report output radio button";
			  if(reports.verifyPresent_BExcelRadioButton(driver, properties)!= null) {
				  reports.select_BExcelRadioButton(properties);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
		       Thread.sleep(properties.waitShort);
			   
			    action = "Verify school drop down";
			    if(reports.verifyPresent_RO6000SchoolList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!school.equals(""))
				  {
				    action = "Select school value";
				    if(reports.verifyPresent_RO6000SchoolList(driver, properties)!= null) {
				    	reports.click_RO6000SchoolLabel(properties);
				    	Thread.sleep(properties.waitShort);
				    	//reports.select_RO6016BSchoolList(school);
				    	WebElement schoolList = reports.getElement_RO6000SchoolList(driver, properties);
				    	List<WebElement> options = schoolList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(school)) {
				    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    	//option.click();
				    	break;}
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    //((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			    Thread.sleep(properties.waitShort);
			    
			    action = "Verify grade drop down";
			    if(reports.verifyPresent_RO6000GradeList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!grade.equals(""))
				  {
				    action = "Select grade value";
				    if(reports.verifyPresent_RO6000GradeList(driver, properties)!= null) {
				    	reports.click_RO6000GradeLabel(properties);
				    	Thread.sleep(properties.waitShort);
				    	WebElement gradeList = reports.getElement_RO6000GradeList(driver, properties);
				    	List<WebElement> options = gradeList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(grade)) {
				    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    	//option.click();
				    	break;}
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			  
			    Thread.sleep(properties.waitShort);
			    action = "Verify Class text box";
			    if(reports.verifyPresent_RO6000ClassTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    action = "Verify Show pre-mapping values drop down";
			    if(reports.verifyPresent_RO6000PreMappingValuesList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!preMappingValues.equals(""))
				  {
				    action = "Select Show pre-mapping value";
				    if(reports.verifyPresent_RO6000PreMappingValuesList(driver, properties)!= null) {
				    	reports.click_RO6000PreMappingValuesLabel(properties);
				    	Thread.sleep(properties.waitShort);
				    	WebElement preMappingList = reports.getElement_RO6000PreMappingValuesList(driver, properties);
				    	List<WebElement> options = preMappingList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(preMappingValues)) {
				    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    	//option.click();
				    	break;}
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    
			    Thread.sleep(properties.waitShort);
			    action = "Verify Select Gender Output drop down";
			    if(reports.verifyPresent_RO6000GenderOutputList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!genderOutput.equals(""))
				  {
				    action = "Select Gender Output value";
				    if(reports.verifyPresent_RO6000GenderOutputList(driver, properties)!= null) {
				    	reports.click_RO6000GenderOutputLabel(properties);
				    	Thread.sleep(properties.waitShort);
				    	WebElement preMappingList = reports.getElement_RO6000GenderOutputList(driver, properties);
				    	List<WebElement> options = preMappingList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(genderOutput)) {
				    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    	//option.click();
				    	break;}
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    
			  String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
			  String res = "";
			  action = "Verify Generate button";
			  if(reports.verifyPresent_GenerateReportButton(driver, properties)!= null) {
				  WebElement generateButton = reports.getElement_GenerateReportButton(driver, properties);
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
			  
			  action = "Verify RO6000 generated successfully";
			  if(res != null){
				  test.pass(action + " - verified");
			  }else{
			      test.fail(action + " - report not generated");
		      }
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
}
