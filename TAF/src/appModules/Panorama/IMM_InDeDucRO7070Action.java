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

public class IMM_InDeDucRO7070Action extends BaseAction{	

	public static void InDeDucRO7070Action(WebDriver driver,Properties properties, ExtentTest test, ExcelUtils ExcelUtils, String dataRowNumber) throws Exception{
		String action = "";
		boolean isPass = true;
		pageObjects.Panorama.IMM_Immunizations immunizations=(pageObjects.Panorama.IMM_Immunizations)BasePage.getWebPage(pageObjects.Panorama.IMM_Immunizations.PAGE, driver);
		pageObjects.Panorama.IMM_Reports reports=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
		try{
			  //pageObjects.Panorama.IMM_Immunizations immunizations=(pageObjects.Panorama.IMM_Immunizations)BasePage.getWebPage(pageObjects.Panorama.IMM_Immunizations.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
			  if(immunizations.getElement_MoreButton(driver, properties) == null)
			  {
				   action = "Search Client [Search and set in context]";
				   appModules.Panorama.IMM_SearchClientAction.SearchSetInContext(driver,  properties, test,(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
						                                                                    (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
						                                                                    (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)),
						                                                                    (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)),
						                                                                    (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5))); 
			     ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
			     action = "Navigate to Immunization Profile Page";
			     try {
				      iMMPage258.click_ImmunizationProfileLink(properties);
			     } catch (ElementNotVisibleException e1)
			       {
				     iMMPage258.click_ImmunizationsLink(properties);
				     Thread.sleep(properties.waitShort);
				     iMMPage258.click_ImmunizationProfileLink(properties);
			    } catch (NoSuchElementException e1)
			    { 
				  try {
				  iMMPage.click_ImmunizationProfileLink(properties);
				  } catch (ElementNotVisibleException e2)
				  {
					  iMMPage.click_ImmunizationsLink(properties);
					  Thread.sleep(properties.waitShort);
					  iMMPage.click_ImmunizationProfileLink(properties);
				  }
			    }
			  
			    if(Util.isAlertPresent(driver)){
		            System.out.println(Util.isAlertPresent(driver));
		            properties.driver.switchTo().alert().accept();
		            Thread.sleep(properties.waitLong * 2);
		         }
			  
			    if(immunizations.verifyPresent_ImmunizationsLabel(driver, properties)!= null) {
				  if(immunizations.verifyText_ImmunizationsLabel(immunizations.defaultvalue_ImmunizationsLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + immunizations.getText_ImmunizationsLabel() 
					  				+ "] doesn't match expected [" + immunizations.defaultvalue_ImmunizationsLabel() + "]");
				  }
			     }else {
				  test.fail(action + " - not present");
			     }
			  }
			  //Thread.sleep(properties.waitShort);
			  
			  action = "Click More button to Launch Report";
			  if(immunizations.verifyPresent_MoreButton(driver, properties)!= null) {
				 immunizations.click_MoreButton_JavascriptExecutor(driver, properties);
				 immunizations.click_LaunchReportButton_JavascriptExecutor(driver, properties);
				 test.pass(action + " - clicked");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  Thread.sleep(properties.waitLong);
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
			  
			  action = "Select RO7070-Immunization Record Yellow Card";
			  if(immunizations.verifyPresent_ReportLabel(driver, properties)!= null) {
				 immunizations.click_ReportLabel_JavascriptExecutor(driver, properties);
				 Thread.sleep(properties.waitShort);
				 WebElement reportlList = immunizations.getElement_ReportList(driver, properties);
			    	List<WebElement> options = reportlList.findElements(By.xpath("//following::li"));
			    	for (WebElement option : options) 
			    	{
			    	if (option.getText().equalsIgnoreCase("RO7070-Immunization Record Yellow Card")) {
			    		option.click();
			    	break;}
			    	}
				 immunizations.click_ConfirmButton_JavascriptExecutor(driver, properties);
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  Thread.sleep(properties.waitShort);
			  action = "Verify PDF report output radio button";
			  if(immunizations.verifyPresent_PDFRadioButton(driver, properties)!= null) {
				  //immunizations.select_PDFRadioButton(properties);
				  test.pass(action + " - present");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify Excel data only report output radio button";
			  if(immunizations.verifyPresent_ExcelDataOnlyRadioButton(driver, properties)!= null) {
				  //immunizations.select_PDFRadioButton(properties);
				  test.pass(action + " - present");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  String clientID = null;
			  action = "Verify Client ID text box";
			  if(reports.verifyPresent_RO7070ClientIDTextBox(driver, properties)!= null) {
				  clientID = reports.getText_RO7070ClientIDTextBox();
				 test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify Cohort Result Set ID text box";
			    if(reports.verifyPresent_RO7070ResultSetIDTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    action = "Verify MIE ID text box";
			    if(reports.verifyPresent_RO7070MIEIDTextBox(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    action = "Verify display HCN or OIID drop down";
			    if(reports.verifyPresent_RO7070HCNOrOIIDList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    action = "Verify include contra drop down";
			    if(reports.verifyPresent_RO7070IncludeContraList(driver, properties)!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        }  
			  
			  String request = "/phsdsm/ImmsWeb/pages/recordImms/recordImms.xhtml";
			  String res = "";
			  String param1 = BaseAction.buildRequest(driver, "reportLaunch:reportLaunchDialogId:dialogForm");
			  String viewState = param1.substring(param1.indexOf("ViewState=")+10,param1.length());
			  //System.out.println(param1);
			  //System.out.println(clientID);
			  param1 = "javax.faces.partial.ajax=true"
			  		+ "&javax.faces.source=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn%3AcommandButtonId"
			  		+ "&javax.faces.partial.execute=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn+reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AparametersGroup"
			  		+ "&javax.faces.partial.render=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn+reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AparametersGroup"
			  		+ "&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn%3AcommandButtonId=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn%3AcommandButtonId"
			  		+ param1.substring(param1.indexOf("EXCEL_DATA_ONLY")+15, param1.lastIndexOf("_input=")+10) + "&javax.faces.ViewState=" + viewState; 
			  //param1 = param1.substring(0, param1.indexOf("inputText=")+10) + clientID + param1.substring(param1.indexOf("inputText=")+20, param1.indexOf("ViewState=")+10) + viewState;
			  //System.out.println(param1);
			  action = "Verify Generate Report Now button";
			  if(reports.verifyPresent_GenerateReportButton(driver, properties)!= null) {
				  WebElement generateButton = reports.getElement_GenerateReportButton(driver, properties);
				  if(generateButton.isEnabled())
				  {
					  //Provide form id in BaseAction.buildRequest method for which encoded key value paired request build is required to generate report
					  BaseAction.postFormData(driver, properties, properties.host, request, "POST", properties.user, properties.psw, param1, "binary").replaceAll("[^A-Za-z0-9]+", "");
					  res = BaseAction.postFormData(driver, properties, properties.host, request, "POST", properties.user, properties.psw, BaseAction.buildRequest(driver, "reportLaunch:reportLaunchDialogId:dialogForm"), "pdf").replaceAll("[^A-Za-z0-9]+", "");
					  System.out.println(res);
				  test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - not clickable");  
				  }
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  action = "Verify RO7070 generated successfully";
			  if(res != null)
			  {
				  if(!clientID.equals(""))
				    {
				      if(res.contains("Mumps"))
				    {
				       test.pass(action + " - verified");
				     } else {
					          test.fail(action + " " + "Mumps" + " - is not in report text");  
				             }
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
