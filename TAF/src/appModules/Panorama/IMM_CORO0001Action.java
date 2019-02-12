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

public class IMM_CORO0001Action extends BaseAction{	
	
	public static void CORO0001(WebDriver driver,Properties properties, ExtentTest test,String school,String clientList,String headerFooter,String address,String invalidStatus,String suspDate,String returnDate,String consentBox,String OIID) throws Exception{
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
			  action = "Click CORO0001";
			  //((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  if(reports.verifyPresent_CORO0001Link(driver, properties)!= null) {
				  reports.click_CORO0001Link_JavascriptExecutor(driver, properties);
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
			  
			  //Thread.sleep(Properties.waitLong);
			  action = "Verify Available Select Forecast Queries text box";
			    if(reports.verifyPresent_CORO0001AvailableSchoolTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    action = "Verify Selected Select Forecast Queries text box";
			    if(reports.verifyPresent_CORO0001SelectedSchoolTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    action = "Verify Forecast Queries list";
			    if(reports.verifyPresent_CORO0001SelectSchoolList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!school.equals(""))
				  {
				    action = "Select Forecast Querie value";
				    if(reports.verifyPresent_CORO0001SelectSchoolList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(properties.waitShort);
				    	//reports.click_RO7030BSchoolLabel();
				    	//Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_CORO0001AvailableClientListTextBox(driver, properties), properties);
				    	reports.fill_CORO0001AvailableSchoolTextBox(school, 1000);
				        WebElement schoolList = reports.getElement_CORO0001SelectSchoolList(driver, properties);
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
				    	reports.click_CORO0001SelectSchoolButton(properties);
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    
			    //Thread.sleep(Properties.waitLong);
				  action = "Verify Available Client Lists text box";
				    if(reports.verifyPresent_CORO0001AvailableClientListTextBox(driver, properties)!= null) {
					   test.pass(action + " - verified");
				    }else {
				     test.fail(action + " - not present");
			        } 
				    
				    action = "Verify Selected Client List text box";
				    if(reports.verifyPresent_CORO0001SelectedClientListTextBox(driver, properties)!= null) {
					   test.pass(action + " - verified");
				    }else {
				     test.fail(action + " - not present");
			        } 
				    
				    action = "Verify Client list";
				    if(reports.verifyPresent_CORO0001SelectClientListList(driver, properties)!= null) {
					   test.pass(action + " - verified");
				    }else {
				     test.fail(action + " - not present");
			        } 
				    
				    if(!clientList.equals(""))
					  {
					    action = "Select Client list value";
					    if(reports.verifyPresent_CORO0001SelectClientListList(driver, properties)!= null) {
					    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,100)");
					    	Thread.sleep(properties.waitShort);
					    	//reports.click_RO7030BSchoolLabel();
					    	//Thread.sleep(Properties.waitShort);
					    	reports.fill_CORO0001AvailableClientListTextBox(clientList, 1000);
					        WebElement ClientList = reports.getElement_CORO0001SelectClientListList(driver, properties);
					    	List<WebElement> options = ClientList.findElements(By.xpath("//following::li"));
					    	for (WebElement option : options) 
					    	{
					    	if (option.getText().equalsIgnoreCase(clientList)) {
					    		//((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
					    		option.click();
					    		//((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
					    	break;}
					    	}
					    	Thread.sleep(properties.waitShort);
					    	reports.click_CORO0001SelectClientListButton(properties);
						    test.pass(action + " - selected");
					    }else {
					     test.fail(action + " - not present");
				        } 
					  }
			   
			   //Thread.sleep(Properties.waitShort);
				  action = "Verify Display Header and Footer dropdown";
				    if(reports.verifyPresent_CORO0001DisplayHeaderFooterList(driver, properties)!= null) {
					   test.pass(action + " - verified");
				    }else {
				     test.fail(action + " - not present");
			        } 
				    
				   if(!headerFooter.equals(""))
					  {
					    action = "Select Header Footer value";
					    if(reports.verifyPresent_CORO0001DisplayHeaderFooterList(driver, properties)!= null) {
					    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
					    	Thread.sleep(properties.waitShort);
					    	reports.click_CORO0001DisplayHeaderFooterLabel(properties);
					    	//Thread.sleep(Properties.waitShort);
					    	reports.waitForDisabledElement(driver, reports.getElement_CORO0001DisplayHeaderFooterList(driver, properties), properties);
					    	//reports.fill_CORO0001AvailableSchoolTextBox(school, 1000);
					        WebElement headerFooterList = reports.getElement_CORO0001DisplayHeaderFooterList(driver, properties);
					    	List<WebElement> options = headerFooterList.findElements(By.xpath("//following::li"));
					    	for (WebElement option : options) 
					    	{
					    	if (option.getText().equalsIgnoreCase(headerFooter)) {
					    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
					    		//option.click();
					    	break;}
					    	}
					    	Thread.sleep(properties.waitShort);
					    	//reports.click_CORO0001SelectSchoolButton();
						    test.pass(action + " - selected");
					    }else {
					     test.fail(action + " - not present");
				        } 
					  }
			    
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Student address drop down";
			    if(reports.verifyPresent_CORO0001StudentAddressList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!address.equals(""))
				  {
				    action = "Select address value";
				    if(reports.verifyPresent_CORO0001StudentAddressList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(properties.waitShort);
				    	reports.click_CORO0001StudentAddressLabel(properties);
				    	//Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_CORO0001StudentAddressList(driver, properties), properties);
				       	//reports.select_CORO0001GradeList(grade);S
				    	WebElement addressList = reports.getElement_CORO0001StudentAddressList(driver, properties);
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
			    
			    Thread.sleep(properties.waitShort);
			    action = "Verify Include Invalid Status down";
			    if(reports.verifyPresent_CORO0001InvalidStatusList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!invalidStatus.equals(""))
				  {
				    action = "Select Include Invalid Status value";
				    if(reports.verifyPresent_CORO0001InvalidStatusList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,400)");
				    	Thread.sleep(properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_CORO0001InvalidStatusLabel(driver, properties), properties);
				    	reports.click_CORO0001InvalidStatusLabel(properties);
				    	//Thread.sleep(Properties.waitShort);
				       	//reports.select_CORO0001GradeList(grade);
				    	reports.waitForDisabledElement(driver, reports.getElement_CORO0001InvalidStatusList(driver, properties), properties);
				    	WebElement ageList = reports.getElement_CORO0001InvalidStatusList(driver, properties);
				    	List<WebElement> options = ageList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(invalidStatus)) {
				    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    	break;}
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    
			    //Thread.sleep(Properties.waitShort);
				  action = "Verify Suspension Date text box";
				    if(reports.verifyPresent_CORO0001DateFromTextBox(driver, properties)!= null) {
					   test.pass(action + " - verified");
				    }else {
				     test.fail(action + " - not present");
			        } 
				    
				  //Thread.sleep(Properties.waitShort);
				  if(!suspDate.equals(""))
				  {
				    action = "Enter Suspension Date";
				    if(reports.verifyPresent_CORO0001DateFromTextBox(driver, properties)!= null) {
				    	reports.waitForDisabledElement(driver, reports.getElement_CORO0001DateFromTextBox(driver, properties), properties);
				    	reports.fill_CORO0001DateFromTextBox(suspDate, 1000);
				    	test.pass(action + " - entered");
				    }else {
				    	test.fail(action + " - not present");
			        } 
				  }
				  
				  //Thread.sleep(Properties.waitShort);
				  action = "Verify Return Deadline text box";
				    if(reports.verifyPresent_CORO0001DateToTextBox(driver, properties)!= null) {
					   test.pass(action + " - verified");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  
				  //Thread.sleep(Properties.waitShort);  
				  if(!returnDate.equals(""))
				  {
					  if(returnDate.equals("!CURRENTDATE!"))
					  {
						  action = "Enter return Date";
					        if(reports.verifyPresent_CORO0001DateToTextBox(driver, properties)!= null) {
						    	reports.waitForDisabledElement(driver, reports.getElement_CORO0001DateToTextBox(driver, properties), properties);

						    	reports.fill_CORO0001DateToTextBox(Util.getTimeStamp("yyyy/MM/dd"), 1000);
						    	test.pass(action + " - entered");
					           }else {
					            test.fail(action + " - not present");
				                     } 
					  }
					  else
					  {
				        action = "Enter return Date";
				        if(reports.verifyPresent_CORO0001DateToTextBox(driver, properties)!= null) {
					    	reports.waitForDisabledElement(driver, reports.getElement_CORO0001DateToTextBox(driver, properties), properties);
				    	   reports.fill_CORO0001DateToTextBox(returnDate, 1000);
					       test.pass(action + " - entered");
				           }else {
				                  test.fail(action + " - not present");
			                     } 
					   }
				  }
			    
			    //((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,300)");
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Consent Box drop down";
			    if(reports.verifyPresent_CORO0001ConsentBoxList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!consentBox.equals(""))
				  {
				    action = "Select Consent Box value";
				    if(reports.verifyPresent_CORO0001ConsentBoxList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_CORO0001ConsentBoxLabel(driver, properties), properties);
				    	reports.click_CORO0001ConsentBoxLabel_Actions(driver, properties);
				    	reports.waitForDisabledElement(driver, reports.getElement_CORO0001ConsentBoxList(driver, properties), properties);
				    	//reports.click_CORO0001DiseaseLabel();
				    	//Thread.sleep(Properties.waitShort);
				       	//reports.select_CORO0001DiseaseList(disease);
				    	WebElement consentBoxList = reports.getElement_CORO0001ConsentBoxList(driver, properties);
				    	List<WebElement> options = consentBoxList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(consentBox)) {
				    	    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    	break;}
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    
			      //Thread.sleep(Properties.waitShort);
				  action = "Verify Include OIID drop down";
				    if(reports.verifyPresent_CORO0001IncludeOIIDList(driver, properties)!= null) {
					   test.pass(action + " - verified");
				    }else {
				     test.fail(action + " - not present");
			        } 
				   //Thread.sleep(Properties.waitShort); 
				    if(!OIID.equals(""))
					  {
					    action = "Select Include OIID value";
					    if(reports.verifyPresent_CORO0001IncludeOIIDList(driver, properties)!= null) {
					    	//((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
					    	reports.click_CORO0001IncludeOIIDLabel(properties);
					    	//Thread.sleep(Properties.waitShort);
					    	reports.waitForDisabledElement(driver, reports.getElement_CORO0001IncludeOIIDLabel(driver, properties), properties);
					    	WebElement OIIDList = reports.getElement_CORO0001IncludeOIIDList(driver, properties);
					    	List<WebElement> options = OIIDList.findElements(By.xpath("//following::li"));
					    	for (WebElement option : options) 
					    	{
					    	if (option.getText().equalsIgnoreCase(OIID)) {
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
			  String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml?REPID=98352";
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
			  
			  action = "Verify CORO0001 generated successfully";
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
