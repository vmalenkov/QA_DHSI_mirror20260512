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
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;
import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class IMM_RO7300BAction extends BaseAction{	
	
	public static void RO7300B(WebDriver driver,ExtentTest test,String queryID,String HCN,String clientID,String grade,String phone,String address,String parent,String disease,String history) throws Exception{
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
			  action = "Click RO7300B";
			 // ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,400)");
			  if(reports.verifyPresent_RO7300BLink()!= null) {
				  reports.click_RO7300BLink_JavascriptExecutor(driver);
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
			    action = "Verify Query ID text box";
			    if(reports.verifyPresent_RO7300BQueryIDTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  if(!queryID.equals(""))
			  {
			    action = "Enter Query ID";
			    if(reports.verifyPresent_RO7300BQueryIDTextBox()!= null) {
			    	reports.waitForDisabledElement(driver, reports.getElement_RO7300BQueryIDTextBox());
			    	reports.fill_RO7300BQueryIDTextBox(queryID, 1000);
			    	test.pass(action + " - entered");
			    }else {
			    	test.fail(action + " - not present");
		        } 
			  }
			  
			  //Thread.sleep(Properties.waitLong);
			  action = "Select results set value";
			    if(reports.verifyPresent_RO7300BForecastQueryClientList()!= null) {
			    	//Thread.sleep(Properties.waitShort);
			    	reports.waitForDisabledElement(driver, reports.getElement_RO7300BForecastQueryClientLabel());
			    	reports.click_RO7300BForecastQueryClientLabel();
			    	//Thread.sleep(Properties.waitShort);
			    	reports.waitForDisabledElement(driver, reports.getElement_RO7300BForecastQueryClientList());
			    	reports.getElement_RO7300BForecastQueryClientList().click();
				    test.pass(action + " - selected");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Include HCN drop down";
			    if(reports.verifyPresent_RO7300BHCNList()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!HCN.equals(""))
				  {
				    action = "Select Grade value";
				    if(reports.verifyPresent_RO7300BHCNList()!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	//Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7300BHCNLabel());
				    	reports.click_RO7300BHCNLabel();
				    	//Thread.sleep(Properties.waitShort);
				       	//reports.select_RO7040GradeList(grade);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7300BHCNList());
				    	WebElement hcnList = reports.getElement_RO7300BHCNList();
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
			    
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Include Client ID/OIID drop down";
			    if(reports.verifyPresent_RO7300BClientIDOIIDList()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!clientID.equals(""))
				  {
				    action = "Select Client ID/OIID value";
				    if(reports.verifyPresent_RO7300BClientIDOIIDList()!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	//Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7300BClientIDOIIDLabel());

				    	reports.click_RO7300BClientIDOIIDLabel();
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7300BClientIDOIIDList());
				    	//Thread.sleep(Properties.waitShort);
				       	//reports.select_RO7040GradeList(grade);
				    	WebElement clientIdList = reports.getElement_RO7300BClientIDOIIDList();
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
			  
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Include Grade and Class drop down";
			    if(reports.verifyPresent_RO7300BGradeClassList()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!grade.equals(""))
				  {
				    action = "Select Grade and Class value";
				    if(reports.verifyPresent_RO7300BGradeClassList()!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	//Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7300BGradeClassLabel());

				    	reports.click_RO7300BGradeClassLabel();
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7300BGradeClassList());

				    	//Thread.sleep(Properties.waitShort);
				       	//reports.select_RO7040GradeList(grade);
				    	WebElement gradeClassList = reports.getElement_RO7300BGradeClassList();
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
			    
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Include phone number drop down";
			    if(reports.verifyPresent_RO7300BPhoneList()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!phone.equals(""))
				  {
				    action = "Select phone number value";
				    if(reports.verifyPresent_RO7300BPhoneList()!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	//Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7300BPhoneLabel());
				    	reports.click_RO7300BPhoneLabel();
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7300BPhoneList());

				    	//Thread.sleep(Properties.waitShort);
				       	//reports.select_RO7040GradeList(grade);
				    	WebElement phoneList = reports.getElement_RO7300BPhoneList();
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
			    action = "Verify Include address drop down";
			    if(reports.verifyPresent_RO7300BAddressList()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!address.equals(""))
				  {
				    action = "Select address value";
				    if(reports.verifyPresent_RO7300BAddressList()!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
				    	//Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7300BAddressLabel());
				    	reports.click_RO7300BAddressLabel();
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7300BAddressList());
				    	//Thread.sleep(Properties.waitShort);
				       	//reports.select_RO7040GradeList(grade);
				    	WebElement addressList = reports.getElement_RO7300BAddressList();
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
			    
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Include Parent/Guardian info drop down";
			    if(reports.verifyPresent_RO7300BParentInfoList()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!parent.equals(""))
				  {
				    action = "Select Parent/Guardian info value";
				    if(reports.verifyPresent_RO7300BParentInfoList()!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
				    	//Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7300BParentInfoLabel());
				    	reports.click_RO7300BParentInfoLabel();
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7300BParentInfoList());

				    	//Thread.sleep(Properties.waitShort);
				       	//reports.select_RO7040GradeList(grade);
				    	WebElement parentInfoList = reports.getElement_RO7300BParentInfoList();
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
			    
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Include  Disease(s) / Agent(s) drop down";
			    if(reports.verifyPresent_RO7300BDiseaseList()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!disease.equals(""))
				  {
				    action = "Select  Disease(s) / Agent(s) value";
				    if(reports.verifyPresent_RO7300BDiseaseList()!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
				    	//Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7300BDiseaseLabel());
				    	reports.click_RO7300BDiseaseLabel();
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7300BDiseaseList());
				    	//Thread.sleep(Properties.waitShort);
				       	//reports.select_RO7040GradeList(grade);
				    	WebElement diseaseList = reports.getElement_RO7300BDiseaseList();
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
			    
			    //Thread.sleep(Properties.waitLong);
			    action = "Verify Include  Imms History and Meningococcal flag for ISPA drop down";
			    if(reports.verifyPresent_RO7300BHistoryList()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!history.equals(""))
				  {
				    action = "Select  Imms History and Meningococcal flag for ISPA value";
				    if(reports.verifyPresent_RO7300BHistoryList()!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,100)");
				    	//Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7300BHistoryLabel());
				    	reports.click_RO7300BHistoryLabel();
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7300BHistoryList());
				    	//Thread.sleep(Properties.waitShort);
				       	//reports.select_RO7040GradeList(grade);
				    	WebElement historyList = reports.getElement_RO7300BHistoryList();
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
					  res = BaseAction.postFormData(driver, Properties.host, request, "POST", Properties.user, Properties.psw, BaseAction.buildRequest(driver, "displayreport"), "excel").replaceAll("[^A-Za-z0-9]+", "");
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
