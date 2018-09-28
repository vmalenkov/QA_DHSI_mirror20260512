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

public class IMM_RO7040BAction extends BaseAction{	
	
	public static void RO7040B(WebDriver driver,ExtentTest test,String school,String schoolYear,String grade,String dobFrom,String dobTo,String disease,String invalidDose,String groupBy,String showClientList) throws Exception{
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
			  action = "Click RO7040B";
			  //((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  if(reports.verifyPresent_RO7040BLink()!= null) {
				  reports.click_RO7040BLink_JavascriptExecutor(driver);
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
			  action = "Select Excel report output radio button";
			  if(reports.verifyPresent_BExcelRadioButton()!= null) {
				  reports.select_BExcelRadioButton();
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Verify School drop down";
			    if(reports.verifyPresent_RO7040BAvailableSchoolTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    action = "Verify Selected School text box";
			    if(reports.verifyPresent_RO7040BSelectedSchoolTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    action = "Verify School list";
			    if(reports.verifyPresent_RO7040BSelectSchoolList()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!school.equals(""))
				  {
				    action = "Select School value";
				    if(reports.verifyPresent_RO7040BSelectSchoolList()!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(Properties.waitShort);
				    	//reports.click_RO7030BSchoolLabel();
				    	//Thread.sleep(Properties.waitShort);
				    	reports.fill_RO7040BAvailableSchoolTextBox(school, 1000);
				        WebElement schoolList = reports.getElement_RO7040BSelectSchoolList();
				    	List<WebElement> options = schoolList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(school)) {
				    		//((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    		option.click();
				    		//((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    	break;}
				    	}
				    	Thread.sleep(Properties.waitShort);
				    	reports.click_RO7040BSelectSchoolButton();
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			   
			   //Thread.sleep(Properties.waitShort);
				  action = "Verify School Year drop down";
				    if(reports.verifyPresent_RO7040BSchoolYearList()!= null) {
					   test.pass(action + " - verified");
				    }else {
				     test.fail(action + " - not present");
			        } 
				    
				   if(!schoolYear.equals(""))
					  {
					    action = "Select School Year value";
					    if(reports.verifyPresent_RO7040BSchoolYearList()!= null) {
					    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
					    	Thread.sleep(Properties.waitShort);
					    	reports.waitForDisabledElement(driver, reports.getElement_RO7040BSchoolYearLabel());
					    	reports.click_RO7040BSchoolYearLabel();
					    	//Thread.sleep(Properties.waitShort);
					    	//reports.fill_RO7040BAvailableSchoolTextBox(school, 1000);
					    	reports.waitForDisabledElement(driver, reports.getElement_RO7040BSchoolYearList());
					        WebElement schoolList = reports.getElement_RO7040BSchoolYearList();
					    	List<WebElement> options = schoolList.findElements(By.xpath("//following::li"));
					    	for (WebElement option : options) 
					    	{
					    	if (option.getText().equalsIgnoreCase(schoolYear)) {
					    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
					    		//option.click();
					    	break;}
					    	}
					    	Thread.sleep(Properties.waitShort);
					    	//reports.click_RO7040BSelectSchoolButton();
						    test.pass(action + " - selected");
					    }else {
					     test.fail(action + " - not present");
				        } 
					  }
			    
			    Thread.sleep(Properties.waitLong);
			    action = "Verify Grade drop down";
			    if(reports.verifyPresent_RO7040BGradeList()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!grade.equals(""))
				  {
				    action = "Select Grade value";
				    if(reports.verifyPresent_RO7040BGradeList()!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7040BGradeLabel());
				    	reports.click_RO7040BGradeLabel();
				    	//Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7040BGradeList());
				       	//reports.select_RO7040BGradeList(grade);
				    	WebElement gradeList = reports.getElement_RO7040BGradeList();
				    	List<WebElement> options = gradeList.findElements(By.xpath("//following::li"));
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
			    
			    action = "Verify Date of birth from text box";
			    if(reports.verifyPresent_DateFromTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			  //Thread.sleep(Properties.waitShort);
			  if(!dobFrom.equals(""))
			  {
			    action = "Enter DOB from Date";
			    if(reports.verifyPresent_DateFromTextBox()!= null) {
			    	reports.waitForDisabledElement(driver, reports.getElement_DateFromTextBox());
			    	reports.fill_DateFromTextBox(dobFrom, 1000);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Verify Date of birth To text box";
			    if(reports.verifyPresent_DateToTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  //Thread.sleep(Properties.waitShort);  
			  if(!dobTo.equals(""))
			  {
			    action = "Enter DOB to date";
			    if(reports.verifyPresent_DateToTextBox()!= null) {
			    	reports.waitForDisabledElement(driver, reports.getElement_DateToTextBox());
			    	reports.fill_DateToTextBox(dobTo, 1000);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			    
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Available Gender text box";
			    if(reports.verifyPresent_AvailableGenderTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Selected Gender text box";
			    if(reports.verifyPresent_SelectedGenderTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    Thread.sleep(Properties.waitShort);
			    action = "Verify Select All Gender";
			    if(reports.verifyPresent_SelectAllGenderButton()!= null) {
			    	reports.waitForDisabledElement(driver,  reports.getElement_SelectAllGenderButton());
			    	reports.click_SelectAllGenderButton_JavascriptExecutor(driver);	
				   test.pass(action + " - selected");
			    }else {
			     test.fail(action + " - not present");
		        }
			    
			    //((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,300)");
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Disease drop down";
			    if(reports.verifyPresent_RO7040BDiseaseList()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!disease.equals(""))
				  {
				    action = "Select Disease value";
				    if(reports.verifyPresent_RO7040BDiseaseList()!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,600)");
				    	Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7040BDiseaseLabel());
				    	reports.click_RO7040BDiseaseLabel_Actions(driver);
				    	//reports.click_RO7040BDiseaseLabel();
				    	//Thread.sleep(Properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7040BDiseaseList());
				       	//reports.select_RO7040BDiseaseList(disease);
				    	WebElement diseaseList = reports.getElement_RO7040BDiseaseList();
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
			    action = "Verify Available Antigen text box";
			    if(reports.verifyPresent_RO7040BAvailableAntigenTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Selected Antigen text box";
			    if(reports.verifyPresent_RO7040BSelectedAntigenTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    //Thread.sleep(Properties.waitLong);
			    action = "Verify Select All Antigen";
			    if(reports.verifyPresent_RO7040BSelectAllAntigenButton()!= null) {
			    	reports.waitForDisabledElement(driver, reports.getElement_RO7040BSelectAllAntigenButton());
			    	reports.click_RO7040BSelectAllAntigenButton_JavascriptExecutor(driver);	
				   test.pass(action + " - selected");
			    }else {
			     test.fail(action + " - not present");
		        }
			    
			    //Thread.sleep(Properties.waitShort);
				  action = "Verify Include Invalid Doses drop down";
				    if(reports.verifyPresent_RO7040BIncludeInvalidList()!= null) {
					   test.pass(action + " - verified");
				    }else {
				     test.fail(action + " - not present");
			        } 
				    //Thread.sleep(Properties.waitShort); 
				    if(!invalidDose.equals(""))
					  {
					    action = "Select Include Invalid Doses value";
					    if(reports.verifyPresent_RO7040BIncludeInvalidList()!= null) {
					    	//((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
					    	reports.waitForDisabledElement(driver, reports.getElement_RO7040BIncludeInvalidLabel());
					    	reports.click_RO7040BIncludeInvalidLabel();
					    	//Thread.sleep(Properties.waitShort);
					    	reports.waitForDisabledElement(driver, reports.getElement_RO7040BIncludeInvalidList());
					       	reports.select_RO7040BIncludeInvalidList(invalidDose);
					    	test.pass(action + " - selected");
					    }else {
					     test.fail(action + " - not present");
				        } 
					  }
			  			  		    
			      //Thread.sleep(Properties.waitShort);
				  action = "Verify Group by drop down";
				    if(reports.verifyPresent_RO7040BGroupbyList()!= null) {
					   test.pass(action + " - verified");
				    }else {
				     test.fail(action + " - not present");
			        } 
				    Thread.sleep(Properties.waitShort); 
				    if(!groupBy.equals(""))
					  {
					    action = "Select Group by value";
					    if(reports.verifyPresent_RO7040BGroupbyList()!= null) {
					    	//((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
					    	reports.waitForDisabledElement(driver, reports.getElement_GroupbyLabel());
					    	reports.click_GroupbyLabel();
					    	//Thread.sleep(Properties.waitShort);
					    	reports.waitForDisabledElement(driver, reports.getElement_GroupbyList());
					       	reports.select_RO7040BGroupbyList(groupBy);
					    	test.pass(action + " - selected");
					    }else {
					     test.fail(action + " - not present");
				        } 
					  }
				    
				    //Thread.sleep(Properties.waitShort);
					  action = "Verify Show Client List drop down";
					    if(reports.verifyPresent_RO7040BShowClientListList()!= null) {
						   test.pass(action + " - verified");
					    }else {
					     test.fail(action + " - not present");
				        } 
					    //Thread.sleep(Properties.waitShort); 
					    if(!showClientList.equals(""))
						  {
						    action = "Select Show Client List value";
						    if(reports.verifyPresent_RO7040BShowClientListList()!= null) {
						    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
						    	Thread.sleep(Properties.waitShort);
						    	reports.click_RO7040BShowClientListLabel();
						    	//Thread.sleep(Properties.waitShort);
						    	reports.waitForDisabledElement(driver, reports.getElement_RO7040BShowClientListList());
						       	reports.select_RO7040BShowClientListList(showClientList);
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
			  
			  action = "Verify RO7040B generated successfully";
			  if(res != null)
			  {
				   if(res.contains("Total"))
				      {
				       test.pass(action + " - verified");
				      } else {
					          test.fail(action + " Total - is not in report text");  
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
