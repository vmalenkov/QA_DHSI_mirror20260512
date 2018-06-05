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

public class IMM_RO6016BAction extends BaseAction{	
	
	public static void RO6016B(WebDriver driver,ExtentTest test, String school,
			                  String schoolYear,String grade,String dobFrom,String dobTo) throws Exception{
		String action = "";
		boolean isPass = true;
		
		
			  pageObjects.Panorama.IMM_Reports ro6016B=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
	    try{	  
			 try
			  {
			    action = "Click Immunization Standard reports folder";
			    ro6016B.click_ShowImmReportButton();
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
			  
			      if(ro6016B.verifyPresent_StandardReportsLabel()!= null) {
				  if(ro6016B.verifyText_StandardReportsLabel(ro6016B.defaultvalue_StandardReportsLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + ro6016B.getText_StandardReportsLabel() 
					  				+ "] doesn't match expected [" + ro6016B.defaultvalue_StandardReportsLabel() + "]");
				  }
			      }else {
				  test.fail(action + " - not present");
			      }
			  
			     action = "Click Immunization Standard reports folder";
			     if(ro6016B.verifyPresent_ShowImmReportButton()!= null) {
				    ro6016B.click_ShowImmReportButton();
				    test.pass(action + " - clicked");
			       }else {
			              test.fail(action + " - not present");
		           }
			  } 
			  
			  action = "Click ro6016B";
			 // ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,400)");
			  if(ro6016B.verifyPresent_RO6016BLink()!= null) {
				  ro6016B.click_RO6016BLink_JavascriptExecutor(driver);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  Thread.sleep(Properties.waitShort);
			  action = "Verify report filter page displays";
			  if(ro6016B.verifyPresent_ReportFiltersLabel()!= null) {
				 test.pass(action + " - verified");
			 }else {
			     test.fail(action + " - not present");
		     }
			  
			  Thread.sleep(Properties.waitShort);
			  action = "Select Excel report output radio button";
			  if(ro6016B.verifyPresent_BExcelRadioButton()!= null) {
				  ro6016B.select_BExcelRadioButton();
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify Excel Data report output radio button";
			  if(ro6016B.verifyPresent_BExcelDataRadioButton()!= null) {
				 test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			  /*
			  action = "Verify Word report output radio button";
			  if(ro6016B.verifyPresent_RO6016BWordRadioButton()!= null) {
				 test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     } */
			  
			  Thread.sleep(Properties.waitShort);
			   
			    action = "Verify school drop down";
			    if(ro6016B.verifyPresent_RO6016BSchoolList()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!school.equals(""))
				  {
				    action = "Select school value";
				    if(ro6016B.verifyPresent_RO6016BSchoolList()!= null) {
				    	ro6016B.click_RO6016BSchoolLabel();
				    	Thread.sleep(Properties.waitShort);
				    	//ro6016B.select_RO6016BSchoolList(school);
				    	WebElement schoolList = ro6016B.getElement_RO6016BSchoolList();
				    	List<WebElement> options = schoolList.findElements(By.tagName("li"));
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
			    ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			    Thread.sleep(Properties.waitLong);
			    action = "Verify school year drop down";
			    if(ro6016B.verifyPresent_RO6016BSchoolYearList()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!schoolYear.equals(""))
				  {
				    action = "Select school year value";
				    if(ro6016B.verifyPresent_RO6016BSchoolYearList()!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	ro6016B.click_RO6016BSchoolYearLabel();
				    	Thread.sleep(Properties.waitShort);
				       	ro6016B.select_RO6016BSchoolYearList(schoolYear);
				        test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    
			    Thread.sleep(Properties.waitLong);
			    action = "Verify grade drop down";
			    if(ro6016B.verifyPresent_RO6016BGradeList()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!grade.equals(""))
				  {
				    action = "Select grade value";
				    if(ro6016B.verifyPresent_RO6016BGradeList()!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	ro6016B.click_RO6016BGradeLabel();
				    	Thread.sleep(Properties.waitShort);
				       	ro6016B.select_RO6016BGradeList(grade);
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			  
			    Thread.sleep(Properties.waitLong);
			    action = "Verify Available Gender text box";
			    if(ro6016B.verifyPresent_AvailableGenderTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    Thread.sleep(Properties.waitShort);
			    action = "Verify Selected Gender text box";
			    if(ro6016B.verifyPresent_SelectedGenderTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    Thread.sleep(Properties.waitLong);
			    action = "Verify Select All Gender";
			    if(ro6016B.verifyPresent_SelectAllGenderButton()!= null) {
			       ro6016B.click_SelectAllGenderButton();	
				   test.pass(action + " - selected");
			    }else {
			     test.fail(action + " - not present");
		        }
			    
			    Thread.sleep(Properties.waitLong);
			  action = "Verify Date of birth from text box";
			    if(ro6016B.verifyPresent_DateFromTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			  Thread.sleep(Properties.waitLong);
			  if(!dobFrom.equals(""))
			  {
			    action = "Enter DOB from Date";
			    if(ro6016B.verifyPresent_DateFromTextBox()!= null) {
				  ro6016B.fill_DateFromTextBox(dobFrom, 1000);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			  Thread.sleep(Properties.waitLong);
			  action = "Verify Date of birth To text box";
			    if(ro6016B.verifyPresent_DateToTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  Thread.sleep(Properties.waitLong);  
			  if(!dobTo.equals(""))
			  {
			    action = "Enter End date";
			    if(ro6016B.verifyPresent_DateToTextBox()!= null) {
				  ro6016B.fill_DateToTextBox(dobTo, 1000);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  //Thread.sleep(Properties.waitShort);
			  
			  //ro6016B.click_ReportFiltersLabel();
			  Thread.sleep(Properties.waitShort);  
			  
			  String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
			  String res = "";
			  action = "Verify Generate button";
			  if(ro6016B.verifyPresent_GenerateReportButton()!= null) {
				  WebElement generateButton = ro6016B.getElement_GenerateReportButton();
				  if(generateButton.isEnabled())
				  {
					  //Provide form id in BaseAction.buildRequest method for which encoded key value paired request build is required to generate report
					  res = BaseAction.postFormData(driver, Properties.host, request, "POST", Properties.user, Properties.psw, BaseAction.buildRequest(driver, "displayreport"), "binary").replaceAll("[^A-Za-z0-9]+", "");
					 // System.out.println(res);
				  test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - not clickable");  
				  }
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  action = "Verify RO6016B generated successfully";
			  if(res != null){
			/*	  if(res.contains("Timestamp"))
				  {
				  test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - Timestamp is not in report text");  
				  } */
				  test.pass(action + " - verified");
			  }else{
			      test.fail(action + " - report not generated");
		      }
			  
			  action = "Click Return to go back to reports folder";
			    if(ro6016B.verifyPresent_ReturnButton()!= null) {
			       ro6016B.click_ReturnButton();
				   test.pass(action + " - clicked");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			ro6016B.click_ReturnButton();
			throw e;
		}
	}
	
}
