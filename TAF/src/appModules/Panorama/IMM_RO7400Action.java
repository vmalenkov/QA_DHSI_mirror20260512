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

public class IMM_RO7400Action extends BaseAction{	
	
	public static void RO7400(WebDriver driver,Properties properties, ExtentTest test,String school,String sortOrder,String clientID,String age,String disease,String phone,String guardian) throws Exception{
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
			  action = "Click RO7400";
			  //((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  if(reports.verifyPresent_RO7400Link(driver, properties)!= null) {
				  reports.click_RO7400Link_JavascriptExecutor(driver, properties);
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
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Verify School drop down";
			    if(reports.verifyPresent_RO7400AvailableSchoolTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    action = "Verify Selected School text box";
			    if(reports.verifyPresent_RO7400SelectedSchoolTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    action = "Verify School list";
			    if(reports.verifyPresent_RO7400SelectSchoolList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!school.equals(""))
				  {
				    action = "Select School value";
				    if(reports.verifyPresent_RO7400SelectSchoolList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(properties.waitShort);
				    	//reports.click_RO7030BSchoolLabel();
				    	//Thread.sleep(Properties.waitShort);
				    	//reports.waitForDisabledElement(driver, reports.getElement_RO7400AvailableSchoolTextBox());
				    	reports.fill_RO7400AvailableSchoolTextBox(school, 1000);
				        WebElement schoolList = reports.getElement_RO7400SelectSchoolList(driver, properties);
				    	List<WebElement> options = schoolList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(school)) {
				    		//((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    		option.click();
				    		//((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    	break;}
				    	}
				    	Thread.sleep(properties.waitShort);
				    	reports.click_RO7400SelectSchoolButton(properties);
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			   
			   //Thread.sleep(Properties.waitShort);
				  action = "Verify Student Sort Order drop down";
				    if(reports.verifyPresent_RO7400SortOrderList(driver, properties)!= null) {
					   test.pass(action + " - verified");
				    }else {
				     test.fail(action + " - not present");
			        } 
				    
				   if(!sortOrder.equals(""))
					  {
					    action = "Select Sort Order Year value";
					    if(reports.verifyPresent_RO7400SortOrderList(driver, properties)!= null) {
					    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
					    	Thread.sleep(properties.waitShort);
					    	reports.click_RO7400SortOrderLabel(properties);
					    	//Thread.sleep(Properties.waitShort);
					    	reports.waitForDisabledElement(driver, reports.getElement_RO7400SortOrderLabel(driver, properties), properties);
					    	//reports.fill_RO7400AvailableSchoolTextBox(school, 1000);
					        WebElement sortOrderList = reports.getElement_RO7400SortOrderList(driver, properties);
					    	List<WebElement> options = sortOrderList.findElements(By.xpath("//following::li"));
					    	for (WebElement option : options) 
					    	{
					    	if (option.getText().equalsIgnoreCase(sortOrder)) {
					    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
					    		//option.click();
					    	break;}
					    	}
					    	Thread.sleep(properties.waitShort);
					    	//reports.click_RO7400SelectSchoolButton();
						    test.pass(action + " - selected");
					    }else {
					     test.fail(action + " - not present");
				        } 
					  }
			    
			    //Thread.sleep(Properties.waitLong);
			    action = "Verify Include Client ID drop down";
			    if(reports.verifyPresent_RO7400ClientIDList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!clientID.equals(""))
				  {
				    action = "Select Include Client ID value";
				    if(reports.verifyPresent_RO7400ClientIDList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(properties.waitShort);
				    	reports.click_RO7400ClientIDLabel(properties);
				    	//Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7400SortOrderLabel(driver, properties), properties);
				       	//reports.select_RO7400GradeList(grade);
				    	WebElement clientIDList = reports.getElement_RO7400ClientIDList(driver, properties);
				    	List<WebElement> options = clientIDList.findElements(By.xpath("//following::li"));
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
			    
			    //Thread.sleep(Properties.waitLong);
			    action = "Verify Include Age drop down";
			    if(reports.verifyPresent_RO7400AgeList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!age.equals(""))
				  {
				    action = "Select Include Age value";
				    if(reports.verifyPresent_RO7400AgeList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,400)");
				    	Thread.sleep(properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7400AgeLabel(driver, properties), properties);
				    	reports.click_RO7400AgeLabel(properties);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7400AgeList(driver, properties), properties);

				    	//Thread.sleep(Properties.waitShort);
				       	//reports.select_RO7400GradeList(grade);
				    	WebElement ageList = reports.getElement_RO7400AgeList(driver, properties);
				    	List<WebElement> options = ageList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(age)) {
				    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    	break;}
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    
			    //((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,300)");
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Disease drop down";
			    if(reports.verifyPresent_RO7400DiseaseList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!disease.equals(""))
				  {
				    action = "Select Disease value";
				    if(reports.verifyPresent_RO7400DiseaseList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7400DiseaseLabel(driver, properties), properties);
				    	reports.click_RO7400DiseaseLabel_Actions(driver, properties);
				    	//reports.click_RO7400DiseaseLabel();
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7400DiseaseList(driver, properties), properties);
				    	//Thread.sleep(Properties.waitShort);
				       	//reports.select_RO7400DiseaseList(disease);
				    	WebElement diseaseList = reports.getElement_RO7400DiseaseList(driver, properties);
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
			    
			      //Thread.sleep(Properties.waitShort);
				  action = "Verify Include Phone Number drop down";
				    if(reports.verifyPresent_RO7400PhoneList(driver, properties)!= null) {
					   test.pass(action + " - verified");
				    }else {
				     test.fail(action + " - not present");
			        } 
				    //Thread.sleep(Properties.waitShort); 
				    if(!phone.equals(""))
					  {
					    action = "Select Include Phone Number value";
					    if(reports.verifyPresent_RO7400PhoneList(driver, properties)!= null) {
					    	//((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
					    	reports.click_RO7400PhoneLabel(properties);
					    	reports.waitForDisabledElement(driver, reports.getElement_RO7400PhoneList(driver, properties), properties);
					    	//Thread.sleep(Properties.waitShort);
					    	WebElement phoneList = reports.getElement_RO7400PhoneList(driver, properties);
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
			  			  		    
			      //Thread.sleep(Properties.waitShort);
				  action = "Verify Include Guardian Information drop down";
				    if(reports.verifyPresent_RO7400GuardianInfoList(driver, properties)!= null) {
					   test.pass(action + " - verified");
				    }else {
				     test.fail(action + " - not present");
			        } 
				    //Thread.sleep(Properties.waitShort); 
				    if(!guardian.equals(""))
					  {
					    action = "Select Include Guardian Information value";
					    if(reports.verifyPresent_RO7400GuardianInfoList(driver, properties)!= null) {
					    	//((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
					    	reports.click_RO7400GuardianInfoLabel(properties);
					    	//Thread.sleep(Properties.waitShort);
					    	reports.waitForDisabledElement(driver, reports.getElement_RO7400GuardianInfoList(driver, properties), properties);
					    	WebElement guardianList = reports.getElement_RO7400GuardianInfoList(driver, properties);
					    	List<WebElement> options = guardianList.findElements(By.xpath("//following::li"));
					    	for (WebElement option : options) 
					    	{
					    	if (option.getText().equalsIgnoreCase(guardian)) {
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
			  
			  action = "Verify RO7400 generated successfully";
			  if(res != null)
			  {
				   if(res.contains("RO7400"))
				      {
				       test.pass(action + " - verified");
				      } else {
					          test.fail(action + " RO7400 - is not in report text");  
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
