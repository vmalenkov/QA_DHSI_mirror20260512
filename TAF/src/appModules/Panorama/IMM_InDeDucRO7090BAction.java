package appModules.Panorama;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotVisibleException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import pageObjects.Panorama.IMMPage;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class IMM_InDeDucRO7090BAction extends BaseAction{	

	public static void InDeDucRO7090BAction(WebDriver driver,Properties properties, ExtentTest test, ExcelUtils ExcelUtils, String dataRowNumber, String request, String dateFrom,String dateTo,String sdl) throws Exception{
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
			  
			  action = "Select RO7090B-Immunizations Administered By Health Unit In Detail";
			  if(immunizations.verifyPresent_ReportLabel(driver, properties)!= null) {
				 immunizations.click_ReportLabel_JavascriptExecutor(driver, properties);
				 Thread.sleep(properties.waitShort);
				 WebElement reportlList = immunizations.getElement_ReportList(driver, properties);
			    	List<WebElement> options = reportlList.findElements(By.xpath("//following::li"));
			    	for (WebElement option : options) 
			    	{
			    	if (option.getText().equalsIgnoreCase("RO7090B-Immunizations Administered By Health Unit In Detail")) {
			    		option.click();
			    	break;}
			    	}
				 immunizations.click_ConfirmButton_JavascriptExecutor(driver, properties);
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  //Thread.sleep(properties.waitShort);
			  action = "Verify Excel report output radio button";
			  if(reports.verifyPresent_InDeDucExcelRadioButton(driver, properties)!= null) {
				  //immunizations.select_PDFRadioButton(properties);
				  test.pass(action + " - present");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			/*  action = "Verify Excel data only report output radio button";
			  if(reports.verifyPresent_InDeDucExcelDataRadioButton(driver, properties)!= null) {
				  //immunizations.select_PDFRadioButton(properties);
				  test.pass(action + " - present");
			 }else {
			  test.fail(action + " - not present");
		     }
			  */
			  action = "Verify Date Administered - From text box";
			    if(reports.verifyPresent_RO7090BDateAdminFromTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			  //Thread.sleep(Properties.waitShort);
			  if(!dateFrom.equals(""))
			  {
			    action = "Enter from Date";
			    if(reports.verifyPresent_RO7090BDateAdminFromTextBox(driver, properties)!= null) {
			    	reports.waitForDisabledElement(driver, reports.getElement_RO7090BDateAdminFromTextBox(driver, properties), properties);
			    	reports.fill_RO7090BDateAdminFromTextBox(dateFrom, 1000);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Verify Date Administered - To text box";
			    if(reports.verifyPresent_RO7090BDateAdminToTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  //Thread.sleep(Properties.waitShort);  
			  if(!dateTo.equals(""))
			  {
			    action = "Enter To date";
			    if(reports.verifyPresent_RO7090BDateAdminToTextBox(driver, properties)!= null) {
			    	reports.waitForDisabledElement(driver, reports.getElement_RO7090BDateAdminToTextBox(driver, properties), properties);
			    	reports.fill_RO7090BDateAdminToTextBox(dateTo, 1000);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Verify Service Delivery Location text box";
			    if(reports.verifyPresent_RO7090BSDLTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  //Thread.sleep(Properties.waitShort);  
			  if(!sdl.equals(""))
			  {
			    action = "Enter Service Delivery Location";
			    if(reports.verifyPresent_RO7090BSDLTextBox(driver, properties)!= null) {
			    	reports.clear_RO7090BSDLTextBox(properties);
			    	Thread.sleep(properties.waitShort); 
			    	reports.waitForDisabledElement(driver, reports.getElement_RO7090BSDLTextBox(driver, properties), properties);
			    	reports.fill_RO7090BSDLTextBox(sdl, 1000);
			    	Thread.sleep(properties.waitLong); 
			    	reports.getElement_RO7090BSDLLabel(driver, properties);
			    	reports.click_RO7090BSDLLabel_JavascriptExecutor(driver, properties);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			    action = "Verify Available Immunizing Agent text box";
			    if(reports.verifyPresent_RO7090BAvailableAgentTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Selected Immunizing Agent text box";
			    if(reports.verifyPresent_RO7090BSelectedAgentTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    //Thread.sleep(Properties.waitShort);
			    action = "Verify Select All Agent";
			    if(reports.verifyPresent_RO7090BSelectAllAgentButton(driver, properties)!= null) {
			    	reports.waitForDisabledElement(driver, reports.getElement_RO7090BSelectAllAgentButton(driver, properties), properties);
			    	reports.click_RO7090BSelectAllAgentButton(properties);	
				   test.pass(action + " - selected");
			    }else {
			     test.fail(action + " - not present");
		        }
			    
			  immunizations.click_LaunchReportLabel(properties);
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
			  String res = "";
			  String param = BaseAction.buildRequest(driver, "reportLaunch:reportLaunchDialogId:dialogForm");
			  String viewState = param.substring(param.indexOf("ViewState=")+10,param.length());
			  String param1 = null;
			  //System.out.println("param: " + param);
			  //System.out.println(clientID);
			  if(properties.environment.contains("QA") || properties.environment.contains("DTE"))
			  {
			   param1 = "javax.faces.partial.ajax=true"
			  		+ "&javax.faces.source=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn%3AcommandButtonId"
			  		+ "&javax.faces.partial.execute=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn+reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AparametersGroup"
			  		+ "&javax.faces.partial.render=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn+reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AparametersGroup"
			  		+ "&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn%3AcommandButtonId=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn%3AcommandButtonId"
			  		+ param.substring(param.indexOf("EXCEL_DATA_ONLY")+15, param.indexOf("autoComplete_hinput=1")+21)
			  		+ param.substring(ordinalIndexOf(param, "cancelButtonId=", 1)+15, param.lastIndexOf("target_filter=")+14)
			  		+ buildReuest1
			  		+ "&javax.faces.ViewState=" + viewState;
			  } else
			    {
				  param1 = "javax.faces.partial.ajax=true"
					  		+ "&javax.faces.source=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn%3AcommandButtonId"
					  		+ "&javax.faces.partial.execute=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn+reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AparametersGroup"
					  		+ "&javax.faces.partial.render=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn+reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AparametersGroup"
					  		+ "&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn%3AcommandButtonId=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn%3AcommandButtonId"
					  		+ param.substring(param.indexOf("EXCEL_DATA_ONLY")+15, param.indexOf("autoComplete_hinput=8600")+25)
					  		+ param.substring(ordinalIndexOf(param, "cancelButtonId=", 1)+15, param.lastIndexOf("target_filter=")+14)
					  		+ buildReuest1
					  		+ "&javax.faces.ViewState=" + viewState;
			    }
			  param1 = param1.replaceAll("&=", "");
			 //System.out.println("param1: " + param1);
			
			  action = "Verify Generate Report Now button";
			  if(reports.verifyPresent_GenerateReportButton(driver, properties)!= null) {
				  WebElement generateButton = reports.getElement_GenerateReportButton(driver, properties);
				  if(generateButton.isEnabled())
				  {
					  //Provide form id in BaseAction.buildRequest method for which encoded key value paired request build is required to generate report
					  BaseAction.postFormData(driver, properties, properties.host, request, "POST", properties.user, properties.psw, param1, "binary").replaceAll("[^A-Za-z0-9]+", "");
					  res = BaseAction.postFormData(driver, properties, properties.host, request, "POST", properties.user, properties.psw, param, "excel").replaceAll("[^A-Za-z0-9]+", "");
					  //System.out.println(res);
				  test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - not clickable");  
				  }
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  action = "Verify RO7090B generated successfully";
			  if(res != null)
			  {
				   if(res.contains("Dose"))
				      {
				       test.pass(action + " - verified");
				      } else {
					          test.fail(action + " Dose - is not in report text");  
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
