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
			  ro6016.click_ShowImmReportButton();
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
				  ro6016.click_RO6016Link_JavascriptExecutor(driver);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Verify report filter page displays";
			  if(ro6016.verifyPresent_ReportFiltersLabel()!= null) {
				 test.pass(action + " - verified");
			 }else {
			     test.fail(action + " - not present");
		     }
			  
			  //Thread.sleep(Properties.waitShort);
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
			  
		/*	  action = "Verify Exceldata report output radio button";
			  if(ro6016.verifyPresent_DataRadioButton()!= null) {
				 test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }        */
			  
			  //Thread.sleep(Properties.waitShort);
			    action = "Verify Jurisdictional Organization drop down";
			    if(ro6016.verifyPresent_RO6016BabyBirthEventList()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!babbyBirthDetails.equals(""))
				  {
				    action = "Select Jurisdictional Organization value";
				    if(ro6016.verifyPresent_RO6016BabyBirthEventList()!= null) {
				    	ro6016.click_RO6016BabyBirthEventLabel();
				    	
				    	//Thread.sleep(Properties.waitShort);
				       	ro6016.waitForDisabledElement(driver, ro6016.getElement_RO6016BabyBirthEventList());
				       	//Thread.sleep(Properties.waitShort);
				    	//ro6016.select_RO6016BabyBirthEventList(babbyBirthDetails);
				    	WebElement orglList = ro6016.getElement_RO6016BabyBirthEventList();
				    	List<WebElement> options = orglList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(babbyBirthDetails)) {
				    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    	break;}
				    	}
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    
			    //Thread.sleep(Properties.waitLong);
			    action = "Verify SDL drop down";
			    if(ro6016.verifyPresent_RO6016SDLList()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        }
			    
			    //Thread.sleep(Properties.waitLong);
			    if(!SDL.equals(""))
				  {
				    action = "Select SDL value";
				    if(ro6016.verifyPresent_RO6016SDLList()!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(Properties.waitShort);
				    	ro6016.click_RO6016SDLLabel();
				    	
				    	//Thread.sleep(Properties.waitShort);
				       	ro6016.waitForDisabledElement(driver, ro6016.getElement_RO6016SDLList());
				    	
				    	ro6016.select_RO6016SDLList(SDL);
				    	test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    
			    //Thread.sleep(Properties.waitLong);
			    action = "Verify school drop down";
			    if(ro6016.verifyPresent_RO6016SchoolList()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!school.equals(""))
				  {
				    action = "Select school value";
				    if(ro6016.verifyPresent_RO6016SchoolList()!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(Properties.waitShort);
				    	ro6016.click_RO6016SchoolLabel();
				    	
				    	//Thread.sleep(Properties.waitShort);				    	
				       	ro6016.waitForDisabledElement(driver, ro6016.getElement_RO6016SchoolList());

				    	ro6016.select_RO6016SchoolList(school);
				    	test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    
			    //Thread.sleep(Properties.waitLong);
			    action = "Verify school year drop down";
			    if(ro6016.verifyPresent_RO6016SchoolYearList()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!schoolYear.equals(""))
				  {
				    action = "Select school year value";
				    if(ro6016.verifyPresent_RO6016SchoolYearList()!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(Properties.waitShort);
				    	ro6016.click_RO6016SchoolYearLabel();
				    	
				    	//Thread.sleep(Properties.waitShort);
				       	ro6016.waitForDisabledElement(driver, ro6016.getElement_RO6016SchoolYearList());

				       	ro6016.select_RO6016SchoolYearList(schoolYear);
				        test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			    
			    //Thread.sleep(Properties.waitLong);
			    action = "Verify grade drop down";
			    if(ro6016.verifyPresent_RO6016GradeList()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    if(!grade.equals(""))
				  {
				    action = "Select grade value";
				    if(ro6016.verifyPresent_RO6016GradeList()!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
				    	Thread.sleep(Properties.waitShort);
				    	ro6016.click_RO6016GradeLabel();
				    	
				    	//Thread.sleep(Properties.waitShort);
				       	ro6016.waitForDisabledElement(driver, ro6016.getElement_RO6016GradeList());
				    	
				       	ro6016.select_RO6016GradeList(grade);
					    test.pass(action + " - selected");
				    }else {
				     test.fail(action + " - not present");
			        } 
				  }
			  
			    //Thread.sleep(Properties.waitLong);
			    action = "Verify Available Gender text box";
			    if(ro6016.verifyPresent_AvailableGenderTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Selected Gender text box";
			    if(ro6016.verifyPresent_SelectedGenderTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    Thread.sleep(Properties.waitShort);
			    action = "Verify Select All Gender";
			    if(ro6016.verifyPresent_SelectAllGenderButton()!= null) {
			       ro6016.waitForDisabledElement(driver, ro6016.getElement_SelectAllGenderButton());
			       ro6016.click_SelectAllGenderButton();	
				   test.pass(action + " - selected");
			    }else {
			     test.fail(action + " - not present");
		        }
			    
			    //Thread.sleep(Properties.waitLong);
			    action = "Verify Date of birth from text box";
			    if(ro6016.verifyPresent_DateFromTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    //Thread.sleep(Properties.waitLong);
				if(!dobFrom.equals("")) {
					action = "Enter DOB from Date";
					if(ro6016.verifyPresent_DateFromTextBox()!= null) {
						
				       	ro6016.waitForDisabledElement(driver, ro6016.getElement_DateFromTextBox());
						ro6016.fill_DateFromTextBox(dobFrom, 1000);
						test.pass(action + " - entered");
					}else {
					 test.fail(action + " - not present");
					}
				}
			  
			  //Thread.sleep(Properties.waitLong);
			  action = "Verify Date of birth To text box";
			  if(ro6016.verifyPresent_DateToTextBox()!= null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
		      } 
			  
			  //Thread.sleep(Properties.waitLong);  
			  if(!dobTo.equals(""))
			  {
				  action = "Enter End date";
				  if(ro6016.verifyPresent_DateToTextBox()!= null) {
				      ro6016.waitForDisabledElement(driver, ro6016.getElement_DateToTextBox());
					  ro6016.fill_DateToTextBox(dobTo, 1000);
					  test.pass(action + " - entered");
				  }else {
			     test.fail(action + " - not present");
				  } 
			  }
			  //Thread.sleep(Properties.waitShort);
			  
			  //ro6016.click_ReportFiltersLabel();
			  
			   
			//Thread.sleep(Properties.waitShort);
			  
		    action = "Verify HCN drop down";
		    if(ro6016.verifyPresent_RO6016HCNList()!= null) {
			   test.pass(action + " - verified");
		    }else {
		     test.fail(action + " - not present");
	        }
		    
		    if(!HCN.equals(""))
			  {
			    action = "Select HCN value";
			    if(ro6016.verifyPresent_RO6016HCNList()!= null) {
			    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,500)");
			    	Thread.sleep(Properties.waitShort);
			    	ro6016.waitForDisabledElement(driver, ro6016.getElement_RO6016HCNLabel());
			    	ro6016.click_RO6016HCNLabel();
			    	//Thread.sleep(Properties.waitShort);
			    	ro6016.waitForDisabledElement(driver, ro6016.getElement_RO6016HCNList());
			    	ro6016.select_RO6016HCNList(HCN);
				    test.pass(action + " - selected");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
		    
		    //Thread.sleep(Properties.waitLong);
		    action = "Verify Student ID drop down";
		    if(ro6016.verifyPresent_RO6016StudentIDList()!= null) {
			   test.pass(action + " - verified");
		    }else {
		     test.fail(action + " - not present");
	        } 
		    
		    if(!studentID.equals(""))
			  {
			    action = "Select Student ID value";
			    if(ro6016.verifyPresent_RO6016StudentIDList()!= null) {
			    	ro6016.click_RO6016StudentIDLabel();
			    	
			    	//Thread.sleep(Properties.waitShort);
			    	ro6016.waitForDisabledElement(driver, ro6016.getElement_RO6016StudentIDList());
			       	ro6016.select_RO6016StudentIDList(studentID);
				    test.pass(action + " - selected");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  //Thread.sleep(Properties.waitLong);
		      Thread.sleep(Properties.waitShort);
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  Thread.sleep(Properties.waitShort);
			  ro6016.click_ReportFiltersLabel();
			  Thread.sleep(Properties.waitShort);  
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
				  if(res.contains("Gender"))
				  {
				  test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - Gender is not in report text");  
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
