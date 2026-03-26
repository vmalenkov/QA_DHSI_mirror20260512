package appModules.Panorama;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotVisibleException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class IMM_InDeDucRO7090Action extends BaseAction {

	public static void InDeDucRO7090Action(WebDriver driver, Properties properties, ExtentTest test,
			ExcelUtils ExcelUtils, String dataRowNumber, String request, String dateFrom, String dateTo,
			String locationType, String dobFrom, String dobTo) throws Exception {
		String action = "";
		//boolean isPass = true;
		pageObjects.Panorama.IMM_Immunizations immunizations = (pageObjects.Panorama.IMM_Immunizations) BasePage
				.getWebPage(pageObjects.Panorama.IMM_Immunizations.PAGE, driver);
		pageObjects.Panorama.IMM_Reports reports = (pageObjects.Panorama.IMM_Reports) BasePage
				.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
		try {

			pageObjects.Panorama.IMMPage iMMPage = (pageObjects.Panorama.IMMPage) BasePage
					.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			pageObjects.Panorama.IMMPage258 iMMPage258 = (pageObjects.Panorama.IMMPage258) BasePage
					.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			Util.initResultSwitch(true);
			// Thread.sleep(properties.waitShort);

			action = "Click More button to Launch Report";
			if (immunizations.verifyPresent_MoreButton(driver, properties) != null) {
				immunizations.click_MoreButton_JavascriptExecutor(driver, properties);
				immunizations.click_LaunchReportButton_JavascriptExecutor(driver, properties);
				test.pass(action + " - clicked");
			} else {
				test.fail(action + " - not present");
			}

			// Thread.sleep(properties.waitLong);
			action = "Verify Launch Report dialog opened";
			if (immunizations.verifyPresent_LaunchReportLabel(driver, properties) != null) {
				if (immunizations.verifyText_LaunchReportLabel(immunizations.defaultvalue_LaunchReportLabel())) {
					test.pass(action + " - verified");
				} else {
					test.fail(action + " - Title [" + immunizations.getText_LaunchReportLabel()
							+ "] doesn't match expected [" + immunizations.defaultvalue_LaunchReportLabel() + "]");
				}
			} else {
				test.fail(action + " - not present");
			}

			action = "Select RO7090-Immunizations Administered or Wasted at Health Unit";
			if (immunizations.verifyPresent_ReportLabel(driver, properties) != null) {
				immunizations.click_ReportLabel_JavascriptExecutor(driver, properties);
				Thread.sleep(properties.waitShort);
				WebElement reportlList = immunizations.getElement_ReportList(driver, properties);
				List<WebElement> options = reportlList.findElements(By.xpath("//following::li"));
				for (WebElement option : options) {
					if (option.getText()
							.equalsIgnoreCase("RO7090-Immunizations Administered or Wasted at Health Unit")) {
						option.click();
						break;
					}
				}
				immunizations.click_ConfirmButton_JavascriptExecutor(driver, properties);
			} else {
				test.fail(action + " - not present");
			}

			// Thread.sleep(properties.waitShort);
			action = "Verify PDF report output radio button";
			if (immunizations.verifyPresent_PDFRadioButton(driver, properties) != null) {
				// immunizations.select_PDFRadioButton(properties);
				test.pass(action + " - present");
			} else {
				test.fail(action + " - not present");
			}

			/*
			 * action = "Verify Excel data only report output radio button";
			 * if(immunizations.verifyPresent_ExcelDataOnlyRadioButton(driver, properties)!=
			 * null) { //immunizations.select_PDFRadioButton(properties); test.pass(action +
			 * " - present"); }else { test.fail(action + " - not present"); }
			 */

			action = "Verify Date Immunization Administered or Wasted - From text box";
			if (reports.verifyPresent_RO7090DateAdminFromTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			// Thread.sleep(Properties.waitShort);
			if (!dateFrom.equals("")) {
				action = "Enter from Date";
				if (reports.verifyPresent_RO7090DateAdminFromTextBox(driver, properties) != null) {
					reports.waitForDisabledElement(driver,
							reports.getElement_RO7090DateAdminFromTextBox(driver, properties), properties);
					reports.fill_RO7090DateAdminFromTextBox(dateFrom, 1000);
					test.pass(action + " - entered");
				} else {
					test.fail(action + " - not present");
				}
			}

			Thread.sleep(properties.waitShort);
			action = "Verify Date Immunization Administered or Wasted - To text box";
			if (reports.verifyPresent_RO7090DateAdminToTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			// Thread.sleep(Properties.waitShort);
			if (!dateTo.equals("")) {
				action = "Enter To date";
				if (reports.verifyPresent_RO7090DateAdminToTextBox(driver, properties) != null) {
					reports.waitForDisabledElement(driver,
							reports.getElement_RO7090DateAdminToTextBox(driver, properties), properties);
					reports.fill_RO7090DateAdminToTextBox(dateTo, 1000);
					test.pass(action + " - entered");
				} else {
					test.fail(action + " - not present");
				}
			}

			// Thread.sleep(Properties.waitShort);
			action = "Verify Available Immunizing Agent text box";
			if (reports.verifyPresent_RO7090AvailableAgentTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			// Thread.sleep(Properties.waitShort);
			action = "Verify Selected Immunizing Agent text box";
			if (reports.verifyPresent_RO7090SelectedAgentTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			// Thread.sleep(Properties.waitShort);
			action = "Verify Select All Agent";
			if (reports.verifyPresent_RO7090SelectAllAgentButton(driver, properties) != null) {
				reports.waitForDisabledElement(driver,
						reports.getElement_RO7090SelectAllAgentButton(driver, properties), properties);
				reports.click_RO7090SelectAllAgentButton(properties);
				test.pass(action + " - selected");
			} else {
				test.fail(action + " - not present");
			}

			// Thread.sleep(Properties.waitShort);

			action = "Verify Location Type drop down";
			if (reports.verifyPresent_RO7090LocationTypeList(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			if (!locationType.equals("")) {
				action = "Select Location Type value";
				if (reports.verifyPresent_RO7090LocationTypeList(driver, properties) != null) {
					((JavascriptExecutor) driver).executeScript("window.scrollTo(document.body.scrollHeight,300)");
					Thread.sleep(properties.waitShort);
					reports.waitForDisabledElement(driver,
							reports.getElement_RO7090LocationTypeLabel(driver, properties), properties);
					reports.click_RO7090LocationTypeLabel(properties);
					reports.waitForDisabledElement(driver,
							reports.getElement_RO7090LocationTypeList(driver, properties), properties);
					// Thread.sleep(Properties.waitShort);
					WebElement locationTypeList = reports.getElement_RO7090LocationTypeList(driver, properties);
					List<WebElement> options = locationTypeList.findElements(By.xpath("//following::li"));
					for (WebElement option : options) {
						if (option.getText().equalsIgnoreCase(locationType)) {
							((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);
							break;
						}
					}
					test.pass(action + " - selected");
				} else {
					test.fail(action + " - not present");
				}
			}

			// Thread.sleep(Properties.waitShort);
			action = "Verify Available Gender text box";
			if (reports.verifyPresent_AvailableGenderTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			// Thread.sleep(Properties.waitShort);
			action = "Verify Selected Gender text box";
			if (reports.verifyPresent_SelectedGenderTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			// Thread.sleep(Properties.waitShort);
			action = "Verify Select All Gender";
			if (reports.verifyPresent_SelectAllGenderButton(driver, properties) != null) {
				reports.waitForDisabledElement(driver, reports.getElement_SelectAllGenderButton(driver, properties),
						properties);
				reports.click_SelectAllGenderButton_JavascriptExecutor(driver, properties);
				test.pass(action + " - selected");
			} else {
				test.fail(action + " - not present");
			}

			action = "Verify Date of birth from text box";
			if (reports.verifyPresent_RO7090DOBFromTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			// Thread.sleep(Properties.waitShort);
			if (!dobFrom.equals("")) {
				action = "Enter DOB from Date";
				if (reports.verifyPresent_RO7090DOBFromTextBox(driver, properties) != null) {
					reports.waitForDisabledElement(driver, reports.getElement_RO7090DOBFromTextBox(driver, properties),
							properties);
					reports.fill_RO7090DOBFromTextBox(dobFrom, 1000);
					test.pass(action + " - entered");
				} else {
					test.fail(action + " - not present");
				}
			}

			// Thread.sleep(Properties.waitShort);
			action = "Verify Date of birth To text box";
			if (reports.verifyPresent_RO7090DOBToTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			// Thread.sleep(Properties.waitShort);
			if (!dobTo.equals("")) {
				action = "Enter DOB to date";
				if (reports.verifyPresent_RO7090DOBToTextBox(driver, properties) != null) {
					reports.waitForDisabledElement(driver, reports.getElement_RO7090DOBToTextBox(driver, properties),
							properties);
					reports.fill_RO7090DOBToTextBox(dobTo, 1000);
					test.pass(action + " - entered");
				} else {
					test.fail(action + " - not present");
				}
			}
			
			Thread.sleep(properties.waitShort);

			action = "Verify Generate Report Now button";
			if (reports.verifyPresent_GenerateReportButton(driver, properties) != null) {
				WebElement generateButton = reports.getElement_GenerateReportButton(driver, properties);
				if (generateButton.isEnabled()) {
					test.pass(action + " - verified");

					reports.click_GenerateReportButton(properties);

					test.pass(action + " - clicked");

				} else {
					test.fail(action + " - not clickable");
				}
			} else {
				test.fail(action + " - not present");
			}

			if (test.getStatus() == Status.PASS) {
				action = "Switch [RO7090-Immunizations Administered or Wasted Summary Window]";
				if (appModules.BaseAction.waitForWindow(driver, "RO7090-Immunizations Administered or Wasted Summary",
						properties)) { 
					test.pass(action + " - switch");
				} else {
					test.fail(action + " - cannot find report window");
				}

			}

			if (test.getStatus() == Status.PASS) {

				action = "Verify RO7090 generated successfully";
				List<WebElement> elements = driver.findElements(
						By.xpath("//span[normalize-space()='RO7090-Immunizations Administered or Wasted Summary']"));
				if (elements.size() > 0) {
					test.pass(action + " - verified");
				} else {
					test.fail(action + " - report not generated correctly");
				}				
			}
			
			action = "Switch [Panorama]";
			if (appModules.BaseAction.waitForWindow(driver, "Panorama", properties)) { // for PROD
				test.pass(action + " - switch");
			} else {
				throw new Exception(action + " - cannot find window");
			}

			action = "Close Launch Report dialog box";
			if (immunizations.verifyPresent_CancelButton(driver, properties) != null) {
				immunizations.click_CancelButton_JavascriptExecutor(driver, properties);
				test.pass(action + " - closed");
			} else {
				test.fail(action + " - not present");
			}
			
			//appModules.BaseAction.closeWindow(driver, "RO7090-Immunizations Administered or Wasted Summary", properties);

		} catch (Exception e) {
			test.fail(action + " - failed");
			try {
				if (immunizations.verifyPresent_LaunchReportLabel(driver, properties) != null)
					immunizations.click_CancelButton_JavascriptExecutor(driver, properties);
			} catch (ElementNotVisibleException e1) {
			}
			throw e;
		}
	}
	
	//Original method coded by Amol K.
	public static void InDeDucRO7090ActionDeprecated(WebDriver driver,Properties properties, ExtentTest test, ExcelUtils ExcelUtils, String dataRowNumber, String request, String dateFrom,String dateTo,String locationType,String dobFrom,String dobTo) throws Exception{
		String action = "";
		boolean isPass = true;
		pageObjects.Panorama.IMM_Immunizations immunizations=(pageObjects.Panorama.IMM_Immunizations)BasePage.getWebPage(pageObjects.Panorama.IMM_Immunizations.PAGE, driver);
		pageObjects.Panorama.IMM_Reports reports=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
		try{
			  //pageObjects.Panorama.IMM_Immunizations immunizations=(pageObjects.Panorama.IMM_Immunizations)BasePage.getWebPage(pageObjects.Panorama.IMM_Immunizations.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
			  //Thread.sleep(properties.waitShort);
			  
			  action = "Click More button to Launch Report";
			  if(immunizations.verifyPresent_MoreButton(driver, properties)!= null) {
				 immunizations.click_MoreButton_JavascriptExecutor(driver, properties);
				 immunizations.click_LaunchReportButton_JavascriptExecutor(driver, properties);
				 test.pass(action + " - clicked");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  //Thread.sleep(properties.waitLong);
			  action = "Verify Launch Report dialog opened";
			  if(immunizations.verifyPresent_LaunchReportLabel(driver, properties)!= null) {
				  if(immunizations.verifyText_LaunchReportLabel(immunizations.defaultvalue_LaunchReportLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + immunizations.getText_LaunchReportLabel() 
					  				+ "] doesn't match expected [" + immunizations.defaultvalue_LaunchReportLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Select RO7090-Immunizations Administered or Wasted at Health Unit";
			  if(immunizations.verifyPresent_ReportLabel(driver, properties)!= null) {
				 immunizations.click_ReportLabel_JavascriptExecutor(driver, properties);
				 Thread.sleep(properties.waitShort);
				 WebElement reportlList = immunizations.getElement_ReportList(driver, properties);
			    	List<WebElement> options = reportlList.findElements(By.xpath("//following::li"));
			    	for (WebElement option : options) 
			    	{
			    	if (option.getText().equalsIgnoreCase("RO7090-Immunizations Administered or Wasted at Health Unit")) {
			    		option.click();
			    	break;}
			    	}
				 immunizations.click_ConfirmButton_JavascriptExecutor(driver, properties);
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  //Thread.sleep(properties.waitShort);
			  action = "Verify PDF report output radio button";
			  if(immunizations.verifyPresent_PDFRadioButton(driver, properties)!= null) {
				  //immunizations.select_PDFRadioButton(properties);
				  test.pass(action + " - present");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			/*  action = "Verify Excel data only report output radio button";
			  if(immunizations.verifyPresent_ExcelDataOnlyRadioButton(driver, properties)!= null) {
				  //immunizations.select_PDFRadioButton(properties);
				  test.pass(action + " - present");
			 }else {
			  test.fail(action + " - not present");
		     } */
			  
			  action = "Verify Date Immunization Administered or Wasted - From text box";
			    if(reports.verifyPresent_RO7090DateAdminFromTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			  //Thread.sleep(Properties.waitShort);
			  if(!dateFrom.equals(""))
			  {
			    action = "Enter from Date";
			    if(reports.verifyPresent_RO7090DateAdminFromTextBox(driver, properties)!= null) {
			    	reports.waitForDisabledElement(driver, reports.getElement_RO7090DateAdminFromTextBox(driver, properties), properties);
			    	reports.fill_RO7090DateAdminFromTextBox(dateFrom, 1000);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			  Thread.sleep(properties.waitShort);
			  action = "Verify Date Immunization Administered or Wasted - To text box";
			    if(reports.verifyPresent_RO7090DateAdminToTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  //Thread.sleep(Properties.waitShort);  
			  if(!dateTo.equals(""))
			  {
			    action = "Enter To date";
			    if(reports.verifyPresent_RO7090DateAdminToTextBox(driver, properties)!= null) {
			    	reports.waitForDisabledElement(driver, reports.getElement_RO7090DateAdminToTextBox(driver, properties), properties);
			    	reports.fill_RO7090DateAdminToTextBox(dateTo, 1000);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			    action = "Verify Available Immunizing Agent text box";
			    if(reports.verifyPresent_RO7090AvailableAgentTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Selected Immunizing Agent text box";
			    if(reports.verifyPresent_RO7090SelectedAgentTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Select All Agent";
			    if(reports.verifyPresent_RO7090SelectAllAgentButton(driver, properties)!= null) {
			    	reports.waitForDisabledElement(driver, reports.getElement_RO7090SelectAllAgentButton(driver, properties), properties);
			    	reports.click_RO7090SelectAllAgentButton(properties);	
				   test.pass(action + " - selected");
			    }else {
			     test.fail(action + " - not present");
		        }
			  
			  //Thread.sleep(Properties.waitShort);
			  
			    action = "Verify Location Type drop down";
			    if(reports.verifyPresent_RO7090LocationTypeList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			   if(!locationType.equals(""))
				  {
				    action = "Select Location Type value";
				    if(reports.verifyPresent_RO7090LocationTypeList(driver, properties)!= null) {
				    	((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,300)");
				    	Thread.sleep(properties.waitShort);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7090LocationTypeLabel(driver, properties), properties);
				    	reports.click_RO7090LocationTypeLabel(properties);
				    	reports.waitForDisabledElement(driver, reports.getElement_RO7090LocationTypeList(driver, properties), properties);
				    	//Thread.sleep(Properties.waitShort);
				        WebElement locationTypeList = reports.getElement_RO7090LocationTypeList(driver, properties);
				    	List<WebElement> options = locationTypeList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    	if (option.getText().equalsIgnoreCase(locationType)) {
				    		((JavascriptExecutor)driver).executeScript("arguments[0].click();", option);
				    	break;}
				    	}  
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
			    if(reports.verifyPresent_RO7090DOBFromTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			  //Thread.sleep(Properties.waitShort);
			  if(!dobFrom.equals(""))
			  {
			    action = "Enter DOB from Date";
			    if(reports.verifyPresent_RO7090DOBFromTextBox(driver, properties)!= null) {
			    	reports.waitForDisabledElement(driver, reports.getElement_RO7090DOBFromTextBox(driver, properties), properties);
			    	reports.fill_RO7090DOBFromTextBox(dobFrom, 1000);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Verify Date of birth To text box";
			    if(reports.verifyPresent_RO7090DOBToTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  //Thread.sleep(Properties.waitShort);  
			  if(!dobTo.equals(""))
			  {
			    action = "Enter DOB to date";
			    if(reports.verifyPresent_RO7090DOBToTextBox(driver, properties)!= null) {
			    	reports.waitForDisabledElement(driver, reports.getElement_RO7090DOBToTextBox(driver, properties), properties);
			    	reports.fill_RO7090DOBToTextBox(dobTo, 1000);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  //immunizations.click_LaunchReportLabel(properties);
			  Thread.sleep(properties.waitShort);
			  String buildReuest1 = ((JavascriptExecutor)driver).executeScript(
					    "var id = document.getElementById('reportLaunch:reportLaunchDialogId:dialogForm:promptPanel').getElementsByTagName('select')[1].id;" +
					    "var option = document.getElementById('reportLaunch:reportLaunchDialogId:dialogForm:promptPanel').getElementsByTagName('select')[1];" +
					    "var queryString = getSelectValues(option);" +
					    "return queryString;" +
					    "function getElementByXpath(path) {" +
				        "return document.evaluate(path, document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue;}" + 
				        "function getSelectValues(select) {" +
		                	  "var result = [];" +
		                	  "var kvpairs = [];" +
		                	  "var options = select && select.options;" +
		                	  "var opt;" +
		                	  "for (var i=0, iLen=options.length; i<iLen; i++) {" +
		                	    "opt = options[i];" +
		                	    "if (opt.selected) {" +
		                	      "result.push(opt.value || opt.text);" +
		                	      "kvpairs.push(encodeURIComponent(id) + \"=\" + encodeURIComponent(opt.value));}" + 
		                	      "}" +
		                	  "var requestString = kvpairs.join(\"&\");" +
		                	  "return requestString;}"
					     ).toString();
			  //System.out.println("buildReuest1 :" + buildReuest1);
			  String buildReuest2 = ((JavascriptExecutor)driver).executeScript(
					    "var id = document.getElementById('reportLaunch:reportLaunchDialogId:dialogForm:promptPanel').getElementsByTagName('select')[4].id;" +
					    "var option = document.getElementById('reportLaunch:reportLaunchDialogId:dialogForm:promptPanel').getElementsByTagName('select')[4];" +
					    "var queryString = getSelectValues(option);" +
					    "return queryString;" +
					    "function getElementByXpath(path) {" +
				        "return document.evaluate(path, document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue;}" + 
				        "function getSelectValues(select) {" +
		                	  "var result = [];" +
		                	  "var kvpairs = [];" +
		                	  "var options = select && select.options;" +
		                	  "var opt;" +
		                	  "for (var i=0, iLen=options.length; i<iLen; i++) {" +
		                	    "opt = options[i];" +
		                	    "if (opt.selected) {" +
		                	      "result.push(opt.value || opt.text);" +
		                	      "kvpairs.push(encodeURIComponent(id) + \"=\" + encodeURIComponent(opt.value));}" + 
		                	      "}" +
		                	  "var requestString = kvpairs.join(\"&\");" +
		                	  "return requestString;}"
					     ).toString();
			  //System.out.println("buildReuest2 :" + buildReuest2);
			  String res = "";
			  String param = BaseAction.buildRequest(driver, "reportLaunch:reportLaunchDialogId:dialogForm");
			  String viewState = param.substring(param.indexOf("ViewState=")+10,param.length());
			  param = param.replaceAll("&=", "");
			  String param1 = null;
			  //param = "reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AreportMenu%3AselectOneMenu_focus=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AreportMenu%3AselectOneMenu_input=RO7090&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3ApromptPageSection_ReportOutput%3AselectOneRadio=PDF&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A0%3Aj_id_3_qv%3Afrompicker%3AdateInput_input=2018%2F03%2F20&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A0%3Aj_id_3_qv%3Atopicker%3AdateInput_input=2018%2F03%2F22&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_source_filter=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target_filter=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=f9d76d8e-1f2c-4df2-979c-52dbc3b12616&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=3e6de465-9e61-44cd-9b5d-4ad2b56cf4c2&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=ce34827e-534b-4127-8f49-de4fe001afca&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=4b1aface-2717-49af-960a-42a9f3553339&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=08c5d739-c652-48d6-8bc3-95bdae765567&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=ef696dd3-2851-4146-897e-9b31b5ad27cb&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=90cb61f4-be56-4e23-8c1a-91354260a517&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=56582f7e-9f41-4a51-84a6-0b0452848dea&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=58bd6256-dc24-4f8c-803e-25af90b48f1e&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=6bf4c986-67b5-498d-958f-54460e6a556b&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=a2ca578a-dcb9-44c3-b723-5ccc7ad90819&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=0b198ea2-825b-41c4-9ca4-17ad2c8bc90c&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=6b613d27-ce53-4b63-b716-7003d33d3dab&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=69cd8664-c0c1-4591-92d4-afb30681e3e7&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=7473a0f2-8d85-445f-a701-c3c38205b943&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=2ce97e02-6737-4007-8792-a3ada67859b1&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=3c4811b9-5caf-4ca2-baf5-d7f12f35b615&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=25b2d6cc-ec17-4c41-8b58-b4a47c538913&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=4bb6a370-4fec-41db-bae1-3111339193fa&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=9b7bc7c8-44bd-4b46-ac8a-8bffa2815cf0&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=96ee72c8-b9ea-4d73-b1fa-204c676d4fca&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=b1cef66f-51d6-47eb-ac48-1bedb88ddb26&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=63d3bc73-4ca7-4a0e-bd97-82e5181327eb&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=ef46b614-3f0e-459c-a1ec-e95a6d65c20a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=f0f74c50-a42e-4cf7-a433-0c63d369f0ff&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=0b4bee56-693d-4fc0-9d27-5f96276d2195&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=f905291c-f2e7-4b82-8b7c-38770e5e9984&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=a9afef62-7e4e-4281-83e6-18a797a4d74e&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=87168ae0-5596-4424-aebd-93ff042c2f48&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=a4757b72-f711-4409-8f40-4237858e345d&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=7ef8ca3a-bfba-4156-99e8-3820f4575d84&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=ef8e9fb6-fb7c-4bbc-8f49-4f04576f2dc0&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=440970bb-8c34-4afa-b59c-9c3b816bab6b&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=42749426-953b-425a-96aa-a79ec8aefbc0&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=c1fba73f-b066-4597-bbe0-23123b150ded&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=65aba9da-2f76-4ba8-84bb-384516bdac60&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=8c259bbf-c1ec-4310-baf3-1e14c8d8676b&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=052be29c-2b12-44bc-bdc5-99e798ad7181&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=6cc98480-b510-4dc4-baa9-e9f4d21e0c12&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=d3e5daf8-67bc-4f92-9801-4e3723e69d0d&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=f4d08437-e57c-4151-8b0a-57c33709a421&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=08136ec9-fb64-4748-bf9d-786b0f1facc2&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=a874a45c-0c22-4e94-8e1c-de201ed71064&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=02f3da19-2a6b-471c-9f0e-50a23a271d01&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=660148e4-f351-44ae-931b-5d3766bbae41&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=0d8935fa-44a6-43f7-a4f2-67df6c7a3b96&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=4c9fba08-0d8f-4b6a-88ce-15c6d210fa52&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=beaaa527-67d8-4e7a-aae0-2d01b968db8a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=d0b59686-82fb-477a-afc4-eef92ad199ca&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=ef9ce57c-a4fb-43a7-8bcd-af0fe1db242c&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=459eebd1-4dcf-4e6a-a0e3-cce187fc82b8&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=92943dff-df4c-43f8-a004-bf08a40c97ff&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=f6c54e27-5bde-4624-bdc8-791c5296ceab&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=a5b330d7-0f51-404c-87cd-54fffddd3e25&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=af931b2c-26b3-4ccc-93fd-da1e4ea437f4&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=ee029cc7-0492-4023-81c9-5a434c060247&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=98576402-6a9c-4ff9-ab62-7928e48b2b51&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=fd941951-ac3e-4c29-91e3-36c658376453&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=08f59a19-78f8-4865-9a0a-d69ea915e17d&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=1ef89197-10c7-44a1-8c2b-91c62e2a5430&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=cee490b0-8a60-42f2-b38b-0b9821f1cd1a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=f6907194-7045-4e3d-a307-616e85cbb996&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=c4589a98-7adc-4c3d-a5ca-8922572a57ce&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=8b6a6c77-23a5-4297-a125-f6c21145487d&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=a04eb6ca-54cc-4fa2-9c11-b9abe460998e&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=a96d3056-247d-4704-8ec4-0fe976c9e75d&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=53c9cd34-7e00-470b-82d4-90cc3ae1738e&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=08fcd359-5952-4b43-83b5-ce0d3d070526&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=0b79dc08-f651-42ec-b40c-c28947cdd760&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=1945a1b6-fb29-416a-996e-dc940dccee73&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=95298667-70a4-4b39-acba-116a38c1516f&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=0a6dac42-6087-4abb-95b7-7ce63e95d290&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=0a691bee-4ffd-4c99-a35c-7144d6ab2dd5&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=bc204df7-f270-405f-9070-f26aba3e0ebd&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=bab1a954-6125-4215-8342-a0c9362859bf&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=c8b867bd-e97c-498d-bef6-d230b3b836f6&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=ea53e686-db58-4df7-b74e-67da0e3d980f&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=237235a6-60a8-4c18-a813-e69665aabeaa&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=690c6591-63ea-4998-af32-641059cc8883&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=1f2eabcb-b448-4b62-a7e5-be2d1f7d32b3&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=49328cd8-ef9a-466b-b1c4-56e5def55b9a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=ea26818a-0ba1-4aeb-923c-1f48f6ed88c3&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=d6a35f38-0dac-447d-b428-02c6d3e0f8fa&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=712119f1-5291-42f5-9aff-dedbc4679b16&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=b2d49236-397c-4283-b724-caa9a5b3af09&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=1dc8ad26-8582-4a48-b601-30510f29dc29&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=78c8ca31-8944-4756-b6d3-b391f061e48b&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=101398cd-a2d3-44ab-8dd0-7695fd672b18&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=34692611-6505-473d-a1cf-d3ab018047a9&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=94a26d66-ee82-4cb2-8af4-c5da546b4da6&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=3812effb-f52f-4b99-b07c-2921783e8743&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=ff0ef195-fbd0-448a-9e25-9e5ba074a929&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=e723a42b-0b90-4543-b08d-d4651dd67d9b&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=91cb7660-0d4d-4e23-99cc-35d76e2c95cc&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=465427ee-817b-4543-87a9-59f58d3a86bb&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=263c64d7-8861-49c5-a49d-bded952bd14a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=1ffd620f-233d-4e98-a631-9bd69242eff7&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=f2bdf1f3-c1d7-4119-ba8b-0c723b2c8a4a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=5fd7c21c-fdda-4721-93a2-b94c2bf7f231&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=4ae50998-778b-4c9a-8c78-7d667401bc29&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3ApromptPageSection_locationFinder%3AlocationNameAutoComplete%3AautoComplete_input=Grey+Bruce+Main+Office&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3ApromptPageSection_locationFinder%3AlocationNameAutoComplete%3AautoComplete_hinput=1&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A4%3Aj_id_3_4p%3AselectOneMenu_focus=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A4%3Aj_id_3_4p%3AselectOneMenu_input=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A5%3Aj_id_3_d5%3AproviderAutoComplete%3AautoComplete_input=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A5%3Aj_id_3_d5%3AproviderAutoComplete%3AautoComplete_hinput=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A7%3Aj_id_3_4f%3ApickList_source_filter=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A7%3Aj_id_3_4f%3ApickList_target_filter=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A7%3Aj_id_3_4f%3ApickList_target=dd5fd0a0-8df8-4104-bd84-30ee5dd04aa3&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A7%3Aj_id_3_4f%3ApickList_target=787c06d4-5c4d-4329-8415-990a2d8795c7&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A7%3Aj_id_3_4f%3ApickList_target=1b025dcd-731c-4a1d-9fb7-7d81403ef16a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A7%3Aj_id_3_4f%3ApickList_target=745688c3-853c-4ba2-a9d7-59c79b4b3b1d&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A7%3Aj_id_3_4f%3ApickList_target=fa1d308d-9a0a-4781-89ed-3d645f65b2d1&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A8%3Aj_id_3_qv%3Afrompicker%3AdateInput_input=2018%2F03%2F20&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A8%3Aj_id_3_qv%3Atopicker%3AdateInput_input=2018%2F06%2F20&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Apromptlistfilterpanel_collapsed=false&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AgenerateHiddenBtn=&reportLaunch%3AreportLaunchDialogId%3AdialogForm_SUBMIT=1&javax.faces.ViewState=" + viewState;
			  //System.out.println("param: " + param);
			  //System.out.println(clientID);
			  if(properties.environment.contains("QA") || properties.environment.contains("DTE"))
			  {
			   param1 = "javax.faces.partial.ajax=true"
			  		+ "&javax.faces.source=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn%3AcommandButtonId"
			  		+ "&javax.faces.partial.execute=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn+reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AparametersGroup"
			  		+ "&javax.faces.partial.render=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn+reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AparametersGroup"
			  		+ "&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn%3AcommandButtonId=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn%3AcommandButtonId"
			  		+ param.substring(param.indexOf("EXCEL_DATA_ONLY")+15, param.indexOf("pickList_target_filter")+24)
			  		+ buildReuest1
			  		+ param.substring(param.indexOf("pickList_target=")+52, param.indexOf("autoComplete_hinput=1")+21)
			  		+ param.substring(ordinalIndexOf(param, "cancelButtonId=", 1)+15, param.lastIndexOf("autoComplete_hinput=")+20)
			  		+ param.substring(param.lastIndexOf("cancelButtonId=")+15, param.lastIndexOf("target_filter=")+15)
			  		+ buildReuest2
			  		+ param.substring(param.lastIndexOf("pickList_target=")+52, param.lastIndexOf("input=")+20)
			  		+ "&javax.faces.ViewState=" + viewState;
			  } else
			    {
				     param1 = "javax.faces.partial.ajax=true"
					  		+ "&javax.faces.source=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn%3AcommandButtonId"
					  		+ "&javax.faces.partial.execute=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn+reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AparametersGroup"
					  		+ "&javax.faces.partial.render=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn+reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AparametersGroup"
					  		+ "&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn%3AcommandButtonId=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn%3AcommandButtonId"
					  		+ param.substring(param.indexOf("EXCEL_DATA_ONLY")+15, param.indexOf("pickList_target_filter")+24)
					  		+ buildReuest1
					  		+ param.substring(param.indexOf("pickList_target=")+52, param.indexOf("autoComplete_hinput=8600")+25)
					  		+ param.substring(ordinalIndexOf(param, "cancelButtonId=", 1)+15, param.lastIndexOf("autoComplete_hinput=")+20)
					  		+ param.substring(param.lastIndexOf("cancelButtonId=")+15, param.lastIndexOf("target_filter=")+15)
					  		+ buildReuest2
					  		+ param.substring(param.lastIndexOf("pickList_target=")+52, param.lastIndexOf("input=")+20)
					  		+ "&javax.faces.ViewState=" + viewState;
			    }
			 param1 = param1.replaceAll("&=", "");
			  //param1 = "javax.faces.partial.ajax=true&javax.faces.source=reportLaunch%3AreportLaunchDialogId%3AdialogId&javax.faces.partial.execute=reportLaunch%3AreportLaunchDialogId%3AdialogId&javax.faces.partial.render=reportLaunch%3AreportLaunchDialogId%3AdialogForm&javax.faces.behavior.event=close&javax.faces.partial.event=close&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AreportMenu%3AselectOneMenu_focus=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AreportMenu%3AselectOneMenu_input=RO7090&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3ApromptPageSection_ReportOutput%3AselectOneRadio=PDF&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A0%3Aj_id_3_qv%3Afrompicker%3AdateInput_input=2018%2F03%2F20&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A0%3Aj_id_3_qv%3Atopicker%3AdateInput_input=2018%2F03%2F22&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_source_filter=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target_filter=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=f9d76d8e-1f2c-4df2-979c-52dbc3b12616&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=3e6de465-9e61-44cd-9b5d-4ad2b56cf4c2&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=ce34827e-534b-4127-8f49-de4fe001afca&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=4b1aface-2717-49af-960a-42a9f3553339&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=08c5d739-c652-48d6-8bc3-95bdae765567&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=ef696dd3-2851-4146-897e-9b31b5ad27cb&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=90cb61f4-be56-4e23-8c1a-91354260a517&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=56582f7e-9f41-4a51-84a6-0b0452848dea&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=58bd6256-dc24-4f8c-803e-25af90b48f1e&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=6bf4c986-67b5-498d-958f-54460e6a556b&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=a2ca578a-dcb9-44c3-b723-5ccc7ad90819&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=0b198ea2-825b-41c4-9ca4-17ad2c8bc90c&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=6b613d27-ce53-4b63-b716-7003d33d3dab&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=69cd8664-c0c1-4591-92d4-afb30681e3e7&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=7473a0f2-8d85-445f-a701-c3c38205b943&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=2ce97e02-6737-4007-8792-a3ada67859b1&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=3c4811b9-5caf-4ca2-baf5-d7f12f35b615&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=25b2d6cc-ec17-4c41-8b58-b4a47c538913&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=4bb6a370-4fec-41db-bae1-3111339193fa&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=9b7bc7c8-44bd-4b46-ac8a-8bffa2815cf0&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=96ee72c8-b9ea-4d73-b1fa-204c676d4fca&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=b1cef66f-51d6-47eb-ac48-1bedb88ddb26&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=63d3bc73-4ca7-4a0e-bd97-82e5181327eb&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=ef46b614-3f0e-459c-a1ec-e95a6d65c20a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=f0f74c50-a42e-4cf7-a433-0c63d369f0ff&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=0b4bee56-693d-4fc0-9d27-5f96276d2195&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=f905291c-f2e7-4b82-8b7c-38770e5e9984&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=a9afef62-7e4e-4281-83e6-18a797a4d74e&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=87168ae0-5596-4424-aebd-93ff042c2f48&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=a4757b72-f711-4409-8f40-4237858e345d&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=7ef8ca3a-bfba-4156-99e8-3820f4575d84&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=ef8e9fb6-fb7c-4bbc-8f49-4f04576f2dc0&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=440970bb-8c34-4afa-b59c-9c3b816bab6b&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=42749426-953b-425a-96aa-a79ec8aefbc0&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=c1fba73f-b066-4597-bbe0-23123b150ded&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=65aba9da-2f76-4ba8-84bb-384516bdac60&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=8c259bbf-c1ec-4310-baf3-1e14c8d8676b&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=052be29c-2b12-44bc-bdc5-99e798ad7181&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=6cc98480-b510-4dc4-baa9-e9f4d21e0c12&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=d3e5daf8-67bc-4f92-9801-4e3723e69d0d&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=f4d08437-e57c-4151-8b0a-57c33709a421&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=08136ec9-fb64-4748-bf9d-786b0f1facc2&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=a874a45c-0c22-4e94-8e1c-de201ed71064&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=02f3da19-2a6b-471c-9f0e-50a23a271d01&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=660148e4-f351-44ae-931b-5d3766bbae41&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=0d8935fa-44a6-43f7-a4f2-67df6c7a3b96&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=4c9fba08-0d8f-4b6a-88ce-15c6d210fa52&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=beaaa527-67d8-4e7a-aae0-2d01b968db8a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=d0b59686-82fb-477a-afc4-eef92ad199ca&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=ef9ce57c-a4fb-43a7-8bcd-af0fe1db242c&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=459eebd1-4dcf-4e6a-a0e3-cce187fc82b8&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=92943dff-df4c-43f8-a004-bf08a40c97ff&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=f6c54e27-5bde-4624-bdc8-791c5296ceab&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=a5b330d7-0f51-404c-87cd-54fffddd3e25&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=af931b2c-26b3-4ccc-93fd-da1e4ea437f4&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=ee029cc7-0492-4023-81c9-5a434c060247&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=98576402-6a9c-4ff9-ab62-7928e48b2b51&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=fd941951-ac3e-4c29-91e3-36c658376453&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=08f59a19-78f8-4865-9a0a-d69ea915e17d&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=1ef89197-10c7-44a1-8c2b-91c62e2a5430&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=cee490b0-8a60-42f2-b38b-0b9821f1cd1a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=f6907194-7045-4e3d-a307-616e85cbb996&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=c4589a98-7adc-4c3d-a5ca-8922572a57ce&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=8b6a6c77-23a5-4297-a125-f6c21145487d&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=a04eb6ca-54cc-4fa2-9c11-b9abe460998e&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=a96d3056-247d-4704-8ec4-0fe976c9e75d&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=53c9cd34-7e00-470b-82d4-90cc3ae1738e&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=08fcd359-5952-4b43-83b5-ce0d3d070526&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=0b79dc08-f651-42ec-b40c-c28947cdd760&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=1945a1b6-fb29-416a-996e-dc940dccee73&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=95298667-70a4-4b39-acba-116a38c1516f&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=0a6dac42-6087-4abb-95b7-7ce63e95d290&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=0a691bee-4ffd-4c99-a35c-7144d6ab2dd5&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=bc204df7-f270-405f-9070-f26aba3e0ebd&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=bab1a954-6125-4215-8342-a0c9362859bf&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=c8b867bd-e97c-498d-bef6-d230b3b836f6&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=ea53e686-db58-4df7-b74e-67da0e3d980f&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=237235a6-60a8-4c18-a813-e69665aabeaa&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=690c6591-63ea-4998-af32-641059cc8883&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=1f2eabcb-b448-4b62-a7e5-be2d1f7d32b3&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=49328cd8-ef9a-466b-b1c4-56e5def55b9a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=ea26818a-0ba1-4aeb-923c-1f48f6ed88c3&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=d6a35f38-0dac-447d-b428-02c6d3e0f8fa&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=712119f1-5291-42f5-9aff-dedbc4679b16&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=b2d49236-397c-4283-b724-caa9a5b3af09&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=1dc8ad26-8582-4a48-b601-30510f29dc29&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=78c8ca31-8944-4756-b6d3-b391f061e48b&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=101398cd-a2d3-44ab-8dd0-7695fd672b18&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=34692611-6505-473d-a1cf-d3ab018047a9&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=94a26d66-ee82-4cb2-8af4-c5da546b4da6&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=3812effb-f52f-4b99-b07c-2921783e8743&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=ff0ef195-fbd0-448a-9e25-9e5ba074a929&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=e723a42b-0b90-4543-b08d-d4651dd67d9b&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=91cb7660-0d4d-4e23-99cc-35d76e2c95cc&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=465427ee-817b-4543-87a9-59f58d3a86bb&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=263c64d7-8861-49c5-a49d-bded952bd14a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=1ffd620f-233d-4e98-a631-9bd69242eff7&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=f2bdf1f3-c1d7-4119-ba8b-0c723b2c8a4a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=5fd7c21c-fdda-4721-93a2-b94c2bf7f231&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_45%3ApickList_target=4ae50998-778b-4c9a-8c78-7d667401bc29&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3ApromptPageSection_locationFinder%3AlocationNameAutoComplete%3AautoComplete_input=Grey+Bruce+Main+Office&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3ApromptPageSection_locationFinder%3AlocationNameAutoComplete%3AautoComplete_hinput=1&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A4%3Aj_id_3_4p%3AselectOneMenu_focus=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A4%3Aj_id_3_4p%3AselectOneMenu_input=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A5%3Aj_id_3_d5%3AproviderAutoComplete%3AautoComplete_input=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A5%3Aj_id_3_d5%3AproviderAutoComplete%3AautoComplete_hinput=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A7%3Aj_id_3_4f%3ApickList_source_filter=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A7%3Aj_id_3_4f%3ApickList_target_filter=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A7%3Aj_id_3_4f%3ApickList_target=dd5fd0a0-8df8-4104-bd84-30ee5dd04aa3&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A7%3Aj_id_3_4f%3ApickList_target=787c06d4-5c4d-4329-8415-990a2d8795c7&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A7%3Aj_id_3_4f%3ApickList_target=1b025dcd-731c-4a1d-9fb7-7d81403ef16a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A7%3Aj_id_3_4f%3ApickList_target=745688c3-853c-4ba2-a9d7-59c79b4b3b1d&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A7%3Aj_id_3_4f%3ApickList_target=fa1d308d-9a0a-4781-89ed-3d645f65b2d1&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A8%3Aj_id_3_qv%3Afrompicker%3AdateInput_input=2018%2F03%2F20&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A8%3Aj_id_3_qv%3Atopicker%3AdateInput_input=2018%2F06%2F20&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Apromptlistfilterpanel_collapsed=false&reportLaunch%3AreportLaunchDialogId%3AdialogForm_SUBMIT=1&javax.faces.ViewState=" + viewState + "&reportLaunch%3AreportLaunchDialogId%3Acrform_SUBMIT=1&javax.faces.ViewState=" + viewState + "&javax.faces.ViewState=" + viewState;
			 //System.out.println("param1: " + param1);
			 if(properties.environment.contains("QA") || properties.environment.contains("DTE"))
			  {
			    param = param.substring(0, param.indexOf("PDF") + 3) 
					  + param.substring(param.indexOf("EXCEL_DATA_ONLY")+15, param.indexOf("pickList_target_filter=")+23)
					  + buildReuest1
					  + param.substring(param.indexOf("pickList_target=")+52, param.indexOf("autoComplete_hinput=1")+21)
				  	  + param.substring(ordinalIndexOf(param, "cancelButtonId=", 1)+15, param.lastIndexOf("autoComplete_hinput=")+20)
				  	  + param.substring(param.lastIndexOf("cancelButtonId=")+15, param.lastIndexOf("target_filter=")+15)
				  	  + buildReuest2
				  	  + param.substring(param.lastIndexOf("pickList_target=")+52, param.lastIndexOf("SUBMIT=1")+8)
				  	  + "&javax.faces.ViewState=" + viewState;
			  } else
			    {
				  param = param.substring(0, param.indexOf("PDF") + 3) 
						  + param.substring(param.indexOf("EXCEL_DATA_ONLY")+15, param.indexOf("pickList_target_filter=")+23)
						  + buildReuest1
						  + param.substring(param.indexOf("pickList_target=")+52, param.indexOf("autoComplete_hinput=8600")+25)
					  	  + param.substring(ordinalIndexOf(param, "cancelButtonId=", 1)+15, param.lastIndexOf("autoComplete_hinput=")+20)
					  	  + param.substring(param.lastIndexOf("cancelButtonId=")+15, param.lastIndexOf("target_filter=")+15)
					  	  + buildReuest2
					  	  + param.substring(param.lastIndexOf("pickList_target=")+52, param.lastIndexOf("SUBMIT=1")+8)
					  	  + "&javax.faces.ViewState=" + viewState;
			    }
			 param = param.replaceAll("&=", "");
			
			  action = "Verify Generate Report Now button";
			  if(reports.verifyPresent_GenerateReportButton(driver, properties)!= null) {
				  WebElement generateButton = reports.getElement_GenerateReportButton(driver, properties);
				  if(generateButton.isEnabled())
				  {
					  //Provide form id in BaseAction.buildRequest method for which encoded key value paired request build is required to generate report
					  BaseAction.postFormData(driver, properties, properties.host, request, "POST", properties.user, properties.psw, param1, "binary").replaceAll("[^A-Za-z0-9]+", "");
					  //Thread.sleep(properties.waitShort);
					  res = BaseAction.postFormData(driver, properties, properties.host, request, "POST", properties.user, properties.psw, param, "pdf").replaceAll("[^A-Za-z0-9]+", "");
					  //System.out.println(res);
				  test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - not clickable");  
				  }
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  action = "Verify RO7090 generated successfully";
			  if(res != null)
			  {
				   if(res.contains("Catalogue"))
				      {
				       test.pass(action + " - verified");
				      } else {
					          test.fail(action + " Catalogue - is not in report text");  
				             }
			  }
			  else {
			         test.fail(action + " - report not generated");
		           }
			  
			  action = "Close Launch Report dialog box";
			  if(immunizations.verifyPresent_CancelButton(driver, properties) != null) {
				 immunizations.click_CancelButton_JavascriptExecutor(driver, properties); 
				   test.pass(action + " - closed");
			  }else {
			       test.fail(action + " - not present");
		      }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			try
			{
			if(immunizations.verifyPresent_LaunchReportLabel(driver, properties)!= null)
				immunizations.click_CancelButton_JavascriptExecutor(driver, properties);
			}
			catch(ElementNotVisibleException e1) {}
			throw e;
		}
	}

}
