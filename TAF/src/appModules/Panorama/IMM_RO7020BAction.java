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

public class IMM_RO7020BAction extends BaseAction{	
	
	public static void RO7020B(WebDriver driver,Properties properties, ExtentTest test,String school,String grade,String dobFrom,String dobTo,String disease,String antigen,String upToDate) throws Exception{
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
			  action = "Click RO7020B";
			  //((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  if(reports.verifyPresent_RO7020BLink(driver, properties)!= null) {
				  reports.click_RO7020BLink_JavascriptExecutor(driver, properties);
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
			  
			  Date date = new Date();
			  DateFormat format = new SimpleDateFormat("yyyy/MM/dd");
			  String sDate = format.format(date).toString();
			  
			  action = "Verify At Risk Date text box";
			    if(reports.verifyPresent_RO7020BAtRiskDateTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			    action = "Enter At Risk Date";
			    if(reports.verifyPresent_RO7020BAtRiskDateTextBox(driver, properties)!= null) {
			    	reports.fill_RO7020BAtRiskDateTextBox(sDate, 1000);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			    action = "Verify School drop down";
			    if(reports.verifyPresent_RO7020BSchoolList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!school.equals(""))
				  {
				    action = "Select School value";
				    if(reports.verifyPresent_RO7020BSchoolList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(properties.waitShort);
				    	reports.click_RO7020BSchoolLabel(properties);
				    	//Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7020BSchoolList(driver, properties), properties);
				        WebElement schoolList = reports.getElement_RO7020BSchoolList(driver, properties);
				    	List<WebElement> options = schoolList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(school)) {
				    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    	break;}
				    	}  
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    
			    Thread.sleep(properties.waitLong);
			    action = "Verify Grade drop down";
			    if(reports.verifyPresent_RO7020BGradeList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!grade.equals(""))
				  {
				    action = "Select Grade value";
				    if(reports.verifyPresent_RO7020BGradeList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(properties.waitShort);
				    	reports.click_RO7020BGradeLabel(properties);
				    	//Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7020BGradeList(driver, properties), properties);
				       	reports.select_RO7020BGradeList(grade, properties);
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			  
			    action = "Verify Date of birth from text box";
			    if(reports.verifyPresent_DateFromTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			  //Thread.sleep(Properties.waitShort);
			  if(!dobFrom.equals(""))
			  {
			    action = "Enter DOB from Date";
			    if(reports.verifyPresent_DateFromTextBox(driver, properties)!= null) {
			    	reports.fill_DateFromTextBox(dobFrom, 1000);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Verify Date of birth To text box";
			    if(reports.verifyPresent_DateToTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  //Thread.sleep(Properties.waitShort);  
			  if(!dobTo.equals(""))
			  {
			    action = "Enter DOB to date";
			    if(reports.verifyPresent_DateToTextBox(driver, properties)!= null) {
			    	reports.waitForDisabledElement(driver, reports.getElement_DateToTextBox(driver, properties), properties);
			    	reports.fill_DateToTextBox(dobTo, 1000);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Verify Disease drop down";
			    if(reports.verifyPresent_RO7020BDiseaseList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!disease.equals(""))
				  {
				    action = "Select Disease value";
				    if(reports.verifyPresent_RO7020BDiseaseList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7020BDiseaseLabel(driver, properties), properties);
				    	//Thread.sleep(Properties.waitShort);
				    	reports.click_RO7020BDiseaseLabel(properties);
				    	//Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7020BDiseaseList(driver, properties), properties);
				    	WebElement diseaseList = reports.getElement_RO7020BDiseaseList(driver, properties);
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
			    
			      Thread.sleep(properties.waitShort);
				  action = "Verify Antigen drop down";
				    if(reports.verifyPresent_RO7020BAntigenList(driver, properties)!= null) {
					   test.pass(action + " - verified");
				    }else {
				     test.fail(action + " - not present");
			        } 
				    //Thread.sleep(Properties.waitShort*2); 
				    reports.waitForDisabledElement(driver, reports.getElement_RO7020BAntigenLabel(driver, properties), properties);
				    if(!antigen.equals(""))
					  {
					    action = "Select Antigen value";
					    if(reports.verifyPresent_RO7020BAntigenList(driver, properties)!= null) {
					    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
					    	Thread.sleep(properties.waitShort);
					    	reports.click_RO7020BAntigenLabel(properties);
					    	//Thread.sleep(Properties.waitShort);
					    	reports.waitForDisabledElement(driver, reports.getElement_RO7020BAntigenList(driver, properties), properties);
					       	//reports.select_RO7020BAntigenList(antigen);
					    	WebElement antigenList = reports.getElement_RO7020BAntigenList(driver, properties);
					    	List<WebElement> options = antigenList.findElements(By.xpath("//following::li"));
					    	for (WebElement option : options) 
					    	{
					    	if (option.getText().equalsIgnoreCase(antigen)) {
					    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
					    	break;}
					    	} 
						    test.pass(action + " - selected");
					    }else {
					     test.fail(action + " - not present");
				        } 
					  }
				    
				      Thread.sleep(properties.waitShort);
					  action = "Verify Clients Up to Date or Eligible drop down";
					    if(reports.verifyPresent_RO7020BUptodateList(driver, properties)!= null) {
						   test.pass(action + " - verified");
					    }else {
					     test.fail(action + " - not present");
				        } 
					    
					    if(!upToDate.equals(""))
						  {
						    action = "Select Clients Up to Date or Eligible value";
						    if(reports.verifyPresent_RO7020BUptodateList(driver, properties)!= null) {
						    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
						    	Thread.sleep(properties.waitShort);
						    	reports.waitForDisabledElement(driver, reports.getElement_RO7020BUptodateLabel(driver, properties), properties);
						    	reports.click_RO7020BUptodateLabel(properties);
						    	reports.waitForDisabledElement(driver, reports.getElement_RO7020BUptodateList(driver, properties), properties);
						    	//Thread.sleep(Properties.waitShort);
						       	reports.select_RO7020BUptodateList(upToDate, properties);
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
					  res = BaseAction.postFormData(driver, properties, properties.host, request, "POST", properties.user, properties.psw, BaseAction.buildRequest(driver, "displayreport"), "excel").replaceAll("[^A-Za-z0-9]+", "");
					 //System.out.println(res);
				  test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - not clickable");  
				  }
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  action = "Verify RO7020B generated successfully";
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
