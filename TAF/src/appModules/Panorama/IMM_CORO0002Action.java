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

public class IMM_CORO0002Action extends BaseAction{	
	
	public static void CORO0002(WebDriver driver,Properties properties, ExtentTest test,String school,String clientList,String headerFooter,String address,String invalidStatus,String suspDate,String returnDate,String consentBox,String OIID) throws Exception{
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
			  action = "Click CORO0002";
			  //((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  if(reports.verifyPresent_CORO0002Link(driver, properties)!= null) {
				  reports.click_CORO0002Link_JavascriptExecutor(driver, properties);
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
			    if(reports.verifyPresent_CORO0002AvailableSchoolTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    action = "Verify Selected Select Forecast Queries text box";
			    if(reports.verifyPresent_CORO0002SelectedSchoolTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    action = "Verify Forecast Queries list";
			    if(reports.verifyPresent_CORO0002SelectSchoolList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!school.equals(""))
				  {
				    action = "Select Forecast Querie value";
				    if(reports.verifyPresent_CORO0002SelectSchoolList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_CORO0002AvailableClientListTextBox(driver, properties), properties);
				    	reports.fill_CORO0002AvailableSchoolTextBox(school, 1000);
				        WebElement schoolList = reports.getElement_CORO0002SelectSchoolList(driver, properties);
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
				    	reports.click_CORO0002SelectSchoolButton(properties);
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			       
			    //Thread.sleep(Properties.waitLong);
			      reports.getElement_CORO0002AvailableClientListTextBox(driver, properties);
				  action = "Verify Available Client Lists text box";
				    if(reports.verifyPresent_CORO0002AvailableClientListTextBox(driver, properties)!= null) {
					   test.pass(action + " - verified");
				    }else {
				     test.fail(action + " - not present");
			        } 
				    
				    reports.getElement_CORO0002SelectedClientListTextBox(driver, properties);
				    action = "Verify Selected Client List text box";
				    if(reports.verifyPresent_CORO0002SelectedClientListTextBox(driver, properties)!= null) {
					   test.pass(action + " - verified");
				    }else {
				     test.fail(action + " - not present");
			        } 
				    
				    reports.getElement_CORO0002SelectClientListList(driver, properties);
				    action = "Verify Client list";
				    if(reports.verifyPresent_CORO0002SelectClientListList(driver, properties)!= null) {
					   test.pass(action + " - verified");
				    }else {
				     test.fail(action + " - not present");
			        } 
				    reports.getElement_CORO0002AvailableClientListTextBox(driver, properties);
				    if(!clientList.equals(""))
					  {
					    action = "Select Client list value";
					    if(reports.verifyPresent_CORO0002SelectClientListList(driver, properties)!= null) {
					    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,100)");
					    	Thread.sleep(properties.waitShort);
					    	reports.fill_CORO0002AvailableClientListTextBox(clientList, 1000);
					        WebElement ClientList = reports.getElement_CORO0002SelectClientListList(driver, properties);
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
					    	reports.click_CORO0002SelectClientListButton(properties);
						    test.pass(action + " - selected");
					    }else {
					     test.fail(action + " - not present");
				        } 
					  }
			   
			   //Thread.sleep(Properties.waitShort);
				  reports.getElement_CORO0002DisplayHeaderFooterList(driver, properties);
				  action = "Verify Display Header and Footer dropdown";
				    if(reports.verifyPresent_CORO0002DisplayHeaderFooterList(driver, properties)!= null) {
					   test.pass(action + " - verified");
				    }else {
				     test.fail(action + " - not present");
			        } 
				    
				   if(!headerFooter.equals(""))
					  {
					    action = "Select Header Footer value";
					    if(reports.verifyPresent_CORO0002DisplayHeaderFooterList(driver, properties)!= null) {
					    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
					    	Thread.sleep(properties.waitShort);
					    	reports.click_CORO0002DisplayHeaderFooterLabel(properties);
					    	//Thread.sleep(Properties.waitShort);
					    	reports.waitForDisabledElement(driver, reports.getElement_CORO0002DisplayHeaderFooterList(driver, properties), properties);
					    	//reports.fill_CORO0002AvailableSchoolTextBox(school, 1000);
					        WebElement headerFooterList = reports.getElement_CORO0002DisplayHeaderFooterList(driver, properties);
					    	List<WebElement> options = headerFooterList.findElements(By.xpath("//following::li"));
					    	for (WebElement option : options) 
					    	{
					    	if (option.getText().equalsIgnoreCase(headerFooter)) {
					    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
					    		//option.click();
					    	break;}
					    	}
					    	Thread.sleep(properties.waitShort);
					    	//reports.click_CORO0002SelectSchoolButton();
						    test.pass(action + " - selected");
					    }else {
					     test.fail(action + " - not present");
				        } 
					  }
			    
			    //Thread.sleep(Properties.waitShort);
				reports.getElement_CORO0002StudentAddressList(driver, properties);
			    action = "Verify Student address drop down";
			    if(reports.verifyPresent_CORO0002StudentAddressList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!address.equals(""))
				  {
				    action = "Select address value";
				    if(reports.verifyPresent_CORO0002StudentAddressList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(properties.waitShort);
				    	reports.click_CORO0002StudentAddressLabel(properties);
				    	//Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_CORO0002StudentAddressList(driver, properties), properties);
				       	//reports.select_CORO0002GradeList(grade);S
				    	WebElement addressList = reports.getElement_CORO0002StudentAddressList(driver, properties);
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
			    reports.getElement_CORO0002InvalidStatusList(driver, properties);
			    action = "Verify Include Invalid Status down";
			    if(reports.verifyPresent_CORO0002InvalidStatusList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!invalidStatus.equals(""))
				  {
				    action = "Select Include Invalid Status value";
				    if(reports.verifyPresent_CORO0002InvalidStatusList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,400)");
				    	Thread.sleep(properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_CORO0002InvalidStatusLabel(driver, properties), properties);
				    	reports.click_CORO0002InvalidStatusLabel(properties);
				    	reports.waitForDisabledElement(driver, reports.getElement_CORO0002InvalidStatusList(driver, properties), properties);
				    	WebElement ageList = reports.getElement_CORO0002InvalidStatusList(driver, properties);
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
			      reports.getElement_CORO0002DateFromTextBox(driver, properties);
				  action = "Verify Suspension Date text box";
				    if(reports.verifyPresent_CORO0002DateFromTextBox(driver, properties)!= null) {
					   test.pass(action + " - verified");
				    }else {
				     test.fail(action + " - not present");
			        } 
				    
				  //Thread.sleep(Properties.waitShort);
				  if(!suspDate.equals(""))
				  {
				    action = "Enter Suspension Date";
				    if(reports.verifyPresent_CORO0002DateFromTextBox(driver, properties)!= null) {
				    	reports.waitForDisabledElement(driver, reports.getElement_CORO0002DateFromTextBox(driver, properties), properties);
				    	reports.fill_CORO0002DateFromTextBox(suspDate, 1000);
				    	test.pass(action + " - entered");
				    }else {
				    	test.fail(action + " - not present");
			        } 
				  }
				  
				  //Thread.sleep(Properties.waitShort);
				  reports.getElement_CORO0002DateToTextBox(driver, properties);
				  action = "Verify Return Deadline text box";
				    if(reports.verifyPresent_CORO0002DateToTextBox(driver, properties)!= null) {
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
					        if(reports.verifyPresent_CORO0002DateToTextBox(driver, properties)!= null) {
						    	reports.waitForDisabledElement(driver, reports.getElement_CORO0002DateToTextBox(driver, properties), properties);

						    	reports.fill_CORO0002DateToTextBox(Util.getTimeStamp("yyyy/MM/dd"), 1000);
						    	test.pass(action + " - entered");
					           }else {
					            test.fail(action + " - not present");
				                     } 
					  }
					  else
					  {
				        action = "Enter return Date";
				        if(reports.verifyPresent_CORO0002DateToTextBox(driver, properties)!= null) {
					    	reports.waitForDisabledElement(driver, reports.getElement_CORO0002DateToTextBox(driver, properties), properties);
				    	   reports.fill_CORO0002DateToTextBox(returnDate, 1000);
					       test.pass(action + " - entered");
				           }else {
				                  test.fail(action + " - not present");
			                     } 
					   }
				  }
			    
			    //((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,300)");
			    //Thread.sleep(Properties.waitShort);
				reports.getElement_CORO0002ConsentBoxList(driver, properties);
			    action = "Verify Consent Box drop down";
			    if(reports.verifyPresent_CORO0002ConsentBoxList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!consentBox.equals(""))
				  {
				    action = "Select Consent Box value";
				    if(reports.verifyPresent_CORO0002ConsentBoxList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_CORO0002ConsentBoxLabel(driver, properties), properties);
				    	reports.click_CORO0002ConsentBoxLabel_Actions(driver, properties);
				    	reports.waitForDisabledElement(driver, reports.getElement_CORO0002ConsentBoxList(driver, properties), properties);
				    	WebElement consentBoxList = reports.getElement_CORO0002ConsentBoxList(driver, properties);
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
			      reports.getElement_CORO0002IncludeOIIDList(driver, properties);
				  action = "Verify Include OIID drop down";
				    if(reports.verifyPresent_CORO0002IncludeOIIDList(driver, properties)!= null) {
					   test.pass(action + " - verified");
				    }else {
				     test.fail(action + " - not present");
			        } 
				   //Thread.sleep(Properties.waitShort); 
				    if(!OIID.equals(""))
					  {
					    action = "Select Include OIID value";
					    if(reports.verifyPresent_CORO0002IncludeOIIDList(driver, properties)!= null) {
					    	//((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
					    	reports.click_CORO0002IncludeOIIDLabel(properties);
					    	//Thread.sleep(Properties.waitShort);
					    	reports.waitForDisabledElement(driver, reports.getElement_CORO0002IncludeOIIDLabel(driver, properties), properties);
					    	WebElement OIIDList = reports.getElement_CORO0002IncludeOIIDList(driver, properties);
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
			  reports.getElement_GenerateReportButton(driver, properties);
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
			  
			  action = "Verify CORO0002 generated successfully";
			  if(res != null)
			  {
				   if(res.contains("Oreillons"))
				      {
				       test.pass(action + " - verified");
				      } else {
					          test.fail(action + " Oreillons - is not in report text");  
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
