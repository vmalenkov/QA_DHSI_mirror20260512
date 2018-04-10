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

public class IMM_RO6016Action extends BaseAction{	
	
	public static void RO6016(WebDriver driver,ExtentTest test,String babbyBirthDetails,String SDL,String school,
			                  String schoolYear,String grade,String dobFrom,String dobTo,String HCN,String studentID) throws Exception{
		String action = "";
		boolean isPass = true;
		
		
			  pageObjects.Panorama.IMM_Reports ro6016=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
	    try{	  
			 try
			  {
			  action = "Click Immunization Standard reports folder";
			  if(ro6016.verifyPresent_ShowImmReportButton()!= null) {
				  ro6016.click_ShowImmReportButton();
				  test.pass(action + " - clicked");
			 }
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
			  
			      if(ro6016.verifyPresent_StandardReportsLabel()!= null) {
				  if(ro6016.verifyText_StandardReportsLabel(ro6016.defaultvalue_StandardReportsLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + ro6016.getText_StandardReportsLabel() 
					  				+ "] doesn't match expected [" + ro6016.defaultvalue_StandardReportsLabel() + "]");
				  }
			      }else {
				  test.fail(action + " - not present");
			      }
			  
			     action = "Click Immunization Standard reports folder";
			     if(ro6016.verifyPresent_ShowImmReportButton()!= null) {
				    ro6016.click_ShowImmReportButton();
				    test.pass(action + " - clicked");
			       }else {
			              test.fail(action + " - not present");
		           }
			  } 
			  
			  action = "Click ro6016";
			 // ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,400)");
			  if(ro6016.verifyPresent_RO6016Link()!= null) {
				  ro6016.click_RO6016Link();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  Thread.sleep(Properties.waitShort);
			  action = "Verify report filter page displays";
			  if(ro6016.verifyPresent_ReportFiltersLabel()!= null) {
				 test.pass(action + " - verified");
			 }else {
			     test.fail(action + " - not present");
		     }
			  
			  Thread.sleep(Properties.waitShort);
			  action = "Select PDF report output radio button";
			  if(ro6016.verifyPresent_PDFRadioButton()!= null) {
				  ro6016.select_PDFRadioButton();
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify Excel report output radio button";
			  if(ro6016.verifyPresent_ExcelRadioButton()!= null) {
				 test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify Exceldata report output radio button";
			  if(ro6016.verifyPresent_DataRadioButton()!= null) {
				 test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  Thread.sleep(Properties.waitShort);
			    action = "Verify Include Baby Birth Event Details drop down";
			    if(ro6016.verifyPresent_RO6016BabyBirthEventDropDown()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!babbyBirthDetails.equals(""))
				  {
				    action = "Select include baby birth event details value";
				    if(ro6016.verifyPresent_RO6016BabyBirthEventDropDown()!= null) {
				    	ro6016.click_RO6016BabyBirthEventLabel();
				    	Thread.sleep(Properties.waitShort);
				    	List<WebElement> options = ro6016.getElement_RO6016BabyBirthEventDropDown().findElements(By.tagName("li"));
				    	for (WebElement option : options)
				    	{
				    	    if (option.getText().equals(babbyBirthDetails))
				    	    {
				    	        option.click(); 
				    	        break;
				    	    }
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    
			    Thread.sleep(Properties.waitLong);
			    action = "Verify SDL drop down";
			    if(ro6016.verifyPresent_RO6016SDLDropDown()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    Thread.sleep(Properties.waitLong);
			    if(!SDL.equals(""))
				  {
				    action = "Select SDL value";
				    if(ro6016.verifyPresent_RO6016SDLDropDown()!= null) {
				    	ro6016.click_RO6016SDLLabel();
				    	Thread.sleep(Properties.waitShort);
				    	List<WebElement> options = ro6016.getElement_RO6016SDLDropDown().findElements(By.tagName("li"));
				    	for (WebElement option : options)
				    	{
				    	    if (option.getText().equals(SDL))
				    	    {
				    	        option.click(); 
				    	        break;
				    	    }
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    
			    Thread.sleep(Properties.waitLong);
			    action = "Verify school drop down";
			    if(ro6016.verifyPresent_RO6016SchoolDropDown()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!school.equals(""))
				  {
				    action = "Select school value";
				    if(ro6016.verifyPresent_RO6016SchoolDropDown()!= null) {
				    	ro6016.click_RO6016SchoolLabel();
				    	Thread.sleep(Properties.waitShort);
				    	List<WebElement> options = ro6016.getElement_RO6016SchoolDropDown().findElements(By.tagName("li"));
				    	for (WebElement option : options)
				    	{
				    	    if (option.getText().equals(school))
				    	    {
				    	        option.click(); 
				    	        break;
				    	    }
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    
			    Thread.sleep(Properties.waitLong);
			    action = "Verify school year drop down";
			    if(ro6016.verifyPresent_RO6016SchoolYearDropDown()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!schoolYear.equals(""))
				  {
				    action = "Select school year value";
				    if(ro6016.verifyPresent_RO6016SchoolYearDropDown()!= null) {
				    	ro6016.click_RO6016SchoolYearLabel();
				    	Thread.sleep(Properties.waitShort);
				    	List<WebElement> options = ro6016.getElement_RO6016SchoolYearDropDown().findElements(By.tagName("li"));
				    	for (WebElement option : options)
				    	{
				    	    if (option.getText().equals(schoolYear))
				    	    {
				    	        option.click(); 
				    	        break;
				    	    }
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    
			    Thread.sleep(Properties.waitLong);
			    action = "Verify grade drop down";
			    if(ro6016.verifyPresent_RO6016GradeDropDown()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!grade.equals(""))
				  {
				    action = "Select grade value";
				    if(ro6016.verifyPresent_RO6016GradeDropDown()!= null) {
				    	ro6016.click_RO6016GradeLabel();
				    	Thread.sleep(Properties.waitShort);
				    	List<WebElement> options = ro6016.getElement_RO6016GradeDropDown().findElements(By.tagName("li"));
				    	for (WebElement option : options)
				    	{
				    	    if (option.getText().equals(grade))
				    	    {
				    	        option.click(); 
				    	        break;
				    	    }
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			  
			    Thread.sleep(Properties.waitLong);
			    action = "Verify Available Gender text box";
			    if(ro6016.verifyPresent_RO6016AvailableGenderTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    Thread.sleep(Properties.waitShort);
			    action = "Verify Selected Gender text box";
			    if(ro6016.verifyPresent_RO6016SelectedGenderTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    Thread.sleep(Properties.waitLong);
			    action = "Verify Select All Gender";
			    if(ro6016.verifyPresent_RO6016SelectAllGenderButton()!= null) {
			       ro6016.click_RO6016SelectAllGenderButton();	
				   test.pass(action + " - selected");
			    }else {
			     test.fail(action + " - not present");
		        }
			    
			    Thread.sleep(Properties.waitLong);
			  action = "Verify Date of birth from text box";
			    if(ro6016.verifyPresent_RO6016DOBFromTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			  Thread.sleep(Properties.waitLong);
			  if(!dobFrom.equals(""))
			  {
			    action = "Enter DOB from Date";
			    if(ro6016.verifyPresent_RO6016DOBFromTextBox()!= null) {
				  ro6016.fill_RO6016DOBFromTextBox(dobFrom, 1000);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			  Thread.sleep(Properties.waitLong);
			  action = "Verify Date of birth To text box";
			    if(ro6016.verifyPresent_RO6016DOBToTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  Thread.sleep(Properties.waitLong);  
			  if(!dobTo.equals(""))
			  {
			    action = "Enter End date";
			    if(ro6016.verifyPresent_RO6016DOBToTextBox()!= null) {
				  ro6016.fill_RO6016DOBToTextBox(dobTo, 1000);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  //Thread.sleep(Properties.waitShort);
			  
			  //ro6016.click_ReportFiltersLabel();
			  
			   
			    
			    Thread.sleep(Properties.waitShort);
			    action = "Verify HCN drop down";
			    if(ro6016.verifyPresent_RO6016HCNDropDown()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!HCN.equals(""))
				  {
				    action = "Select HCN value";
				    if(ro6016.verifyPresent_RO6016HCNDropDown()!= null) {
				    	ro6016.click_RO6016HCNLabel();
				    	Thread.sleep(Properties.waitShort);
				    	List<WebElement> options = ro6016.getElement_RO6016HCNDropDown().findElements(By.tagName("li"));
				    	for (WebElement option : options)
				    	{
				    	    if (option.getText().equals(HCN))
				    	    {
				    	        option.click(); 
				    	        break;
				    	    }
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    
			    Thread.sleep(Properties.waitLong);
			    action = "Verify Student ID drop down";
			    if(ro6016.verifyPresent_RO6016StudentIDDropDown()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!studentID.equals(""))
				  {
				    action = "Select Student ID value";
				    if(ro6016.verifyPresent_RO6016StudentIDDropDown()!= null) {
				    	ro6016.click_RO6016StudentIDLabel();
				    	Thread.sleep(Properties.waitShort);
				    	List<WebElement> options = ro6016.getElement_RO6016StudentIDDropDown().findElements(By.tagName("li"));
				    	for (WebElement option : options)
				    	{
				    	    if (option.getText().equals(studentID))
				    	    {
				    	        option.click(); 
				    	        break;
				    	    }
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
				  Thread.sleep(Properties.waitLong);  
			  
			  String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
			  String res = "";
			  action = "Verify Generate button";
			  if(ro6016.verifyPresent_GenerateReportButton()!= null) {
				  WebElement generateButton = ro6016.getElement_GenerateReportButton();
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
			  
			  action = "Verify ro6016 generated successfully";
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
			    if(ro6016.verifyPresent_ReturnButton()!= null) {
			       ro6016.click_ReturnButton();
				   test.pass(action + " - clicked");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			ro6016.click_ReturnButton();
			throw e;
		}
	}
	
}
