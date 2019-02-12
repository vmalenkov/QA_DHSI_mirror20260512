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

public class IMM_RO7030BAction extends BaseAction{	
	
	public static void RO7030B(WebDriver driver,Properties properties, ExtentTest test,String school,String grade,String dobFrom,String dobTo,String groupBy,String notCompliant,String showClientList) throws Exception{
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
			  action = "Click RO7030B";
			  //((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  if(reports.verifyPresent_RO7030BLink(driver, properties)!= null) {
				  reports.click_RO7030BLink_JavascriptExecutor(driver, properties);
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
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Verify Available School text box";
			    if(reports.verifyPresent_RO7030BAvailableSchoolTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    action = "Verify Selected School text box";
			    if(reports.verifyPresent_RO7030BSelectedSchoolTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			    action = "Verify School list";
			    if(reports.verifyPresent_RO7030BSelectSchoolList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!school.equals(""))
				  {
				    action = "Select School value";
				    if(reports.verifyPresent_RO7030BSelectSchoolList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	//reports.click_RO7030BSchoolLabel();
				    	Thread.sleep(properties.waitShort);
				    	//reports.waitForDisabledElement(driver, reports.getElement_RO7030BSelectSchoolList());
				    	reports.fill_RO7030BAvailableSchoolTextBox(school, 1000);
				        WebElement schoolList = reports.getElement_RO7030BSelectSchoolList(driver, properties);
				    	List<WebElement> options = schoolList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(school)) {
				    		//((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    		option.click();
				    		//((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    	break;}
				    	}
				    	//Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7030BSelectSchoolButton(driver, properties), properties);
				    	reports.click_RO7030BSelectSchoolButton(properties);
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    
			    Thread.sleep(properties.waitLong);
			    action = "Verify Grade drop down";
			    if(reports.verifyPresent_RO7030BGradeList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!grade.equals(""))
				  {
				    action = "Select Grade value";
				    if(reports.verifyPresent_RO7030BGradeList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(properties.waitShort);
				    	reports.click_RO7030BGradeLabel(properties);
				    	//Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7030BGradeList(driver, properties), properties);
				       	reports.select_RO7030BGradeList(grade, properties);
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Available Gender text box";
			    if(reports.verifyPresent_AvailableGenderTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Selected Gender text box";
			    if(reports.verifyPresent_SelectedGenderTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Select All Gender";
			    if(reports.verifyPresent_SelectAllGenderButton(driver, properties)!= null) {
			    	reports.waitForDisabledElement(driver, reports.getElement_SelectAllGenderButton(driver, properties), properties);
			    	reports.click_SelectAllGenderButton_JavascriptExecutor(driver, properties);	
				   test.pass(action + " - selected");
			    }else {
			     test.fail(action + " - not present");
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
			    	reports.waitForDisabledElement(driver, reports.getElement_DateFromTextBox(driver, properties), properties);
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
			    action = "Verify Available Disease text box";
			    if(reports.verifyPresent_RO7030BAvailableDiseaseTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Selected Disease text box";
			    if(reports.verifyPresent_RO7030BSelectedDiseaseTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Select All Disease";
			    if(reports.verifyPresent_RO7030BSelectAllDiseaseButton(driver, properties)!= null) {
			    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,400)");
			    	Thread.sleep(properties.waitShort);
			    	reports.waitForDisabledElement(driver, reports.getElement_RO7030BSelectAllDiseaseButton(driver, properties), properties);
			    	reports.click_RO7030BSelectAllDiseaseButton(properties);	
				   test.pass(action + " - selected");
			    }else {
			     test.fail(action + " - not present");
		        }
			  			  		    
			      //Thread.sleep(Properties.waitShort);
				  action = "Verify Group by drop down";
				    if(reports.verifyPresent_RO7030BGroupbyList(driver, properties)!= null) {
					   test.pass(action + " - verified");
				    }else {
				     test.fail(action + " - not present");
			        } 
				    //Thread.sleep(Properties.waitShort); 
				    if(!groupBy.equals(""))
					  {
					    action = "Select Group by value";
					    if(reports.verifyPresent_RO7030BGroupbyList(driver, properties)!= null) {
					    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
					    	Thread.sleep(properties.waitShort);
					    	reports.click_GroupbyLabel(properties);
					    	//Thread.sleep(Properties.waitShort);
					    	reports.waitForDisabledElement(driver, reports.getElement_RO7030GroupbyList(driver, properties), properties);
					       	reports.select_RO7030BGroupbyList(groupBy, properties);
					    	test.pass(action + " - selected");
					    }else {
					     test.fail(action + " - not present");
				        } 
					  }
				    
				    //Thread.sleep(Properties.waitShort);
					  action = "Verify Not Compliant when forecast status is drop down";
					    if(reports.verifyPresent_RO7030BNotCompliantList(driver, properties)!= null) {
						   test.pass(action + " - verified");
					    }else {
					     test.fail(action + " - not present");
				        } 
					    
					    if(!notCompliant.equals(""))
						  {
						    action = "Select Not Compliant when forecast status is value";
						    if(reports.verifyPresent_RO7030BNotCompliantList(driver, properties)!= null) {
						    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,500)");
						    	Thread.sleep(properties.waitShort);
						    	reports.click_RO7030BNotCompliantLabel(properties);
						    	//Thread.sleep(Properties.waitShort);
						    	reports.waitForDisabledElement(driver, reports.getElement_RO7030NotCompliantList(driver, properties), properties);

						       	//reports.select_RO7030BNotCompliantList(notCompliant);
						    	WebElement notCompliantList = reports.getElement_RO7030BNotCompliantList(driver, properties);
						    	List<WebElement> options = notCompliantList.findElements(By.xpath("//following::li"));
						    	for (WebElement option : options) 
						    	{
						    	if (option.getText().equalsIgnoreCase(notCompliant)) {
						    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
						    	break;}
						    	}  
							    test.pass(action + " - selected");
						    }else {
						     test.fail(action + " - not present");
					        } 
						  }
					    
					    //Thread.sleep(Properties.waitShort);
						  action = "Verify Show Client List drop down";
						    if(reports.verifyPresent_RO7030BShowClientListList(driver, properties)!= null) {
							   test.pass(action + " - verified");
						    }else {
						     test.fail(action + " - not present");
					        } 
						    //Thread.sleep(Properties.waitShort); 
						    if(!showClientList.equals(""))
							  {
							    action = "Select Show Client List value";
							    if(reports.verifyPresent_RO7030BShowClientListList(driver, properties)!= null) {
							    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
							    	Thread.sleep(properties.waitShort);
							    	reports.click_RO7030BShowClientListLabel(properties);
							    	//Thread.sleep(Properties.waitShort);
							    	reports.waitForDisabledElement(driver, reports.getElement_RO7030BShowClientListList(driver, properties), properties);
							       	reports.select_RO7030BShowClientListList(showClientList, properties);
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
			  
			  action = "Verify RO7030B generated successfully";
			  if(res != null)
			  {
				   if(res.contains("100"))
				      {
				       test.pass(action + " - verified");
				      } else {
					          test.fail(action + " 100 - is not in report text");  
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
