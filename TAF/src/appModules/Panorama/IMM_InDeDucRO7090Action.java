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

public class IMM_InDeDucRO7090Action extends BaseAction{	

	public static void InDeDucRO7090Action(WebDriver driver,Properties properties, ExtentTest test, ExcelUtils ExcelUtils, String dataRowNumber, String request, String dateFrom,String dateTo,String locationType,String dobFrom,String dobTo) throws Exception{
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
			  
			  action = "Verify Excel data only report output radio button";
			  if(immunizations.verifyPresent_ExcelDataOnlyRadioButton(driver, properties)!= null) {
				  //immunizations.select_PDFRadioButton(properties);
				  test.pass(action + " - present");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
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
			  
			  //Thread.sleep(Properties.waitShort);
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
			  immunizations.click_LaunchReportLabel(properties);
			  Thread.sleep(properties.waitShort);
			  String buildReuest = ((JavascriptExecutor)driver).executeScript(
					    "var id = getElementByXpath(\".//span[contains(text(), 'Selected Immunizing Agent:')]//following::select[1]\");" +
					    "var queryString = getSelectValues(id);" +
		                "return queryString;" +
		                "function getElementByXpath(path) {" +
				        "return document.evaluate(path, document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue;}" + 
				        "function getSelectValues(select) {" +
		                	  "var result = [];" +
		                	  "var options = select && select.options;" +
		                	  "var opt;" +
		                	  "for (var i=0, iLen=options.length; i<iLen; i++) {" +
		                	    "opt = options[i];" +
		                	    "if (opt.selected) {" +
		                	      "result.push(opt.value || opt.text);}}" +
		                	  "return result;}"
					     ).toString();
			  System.out.println("buildReuest" + buildReuest);
			  //String request = "/phsdsm/ImmsWeb/pages/recordImms/recordImms.xhtml";
			  String res = "";
			  String param1 = BaseAction.buildRequest(driver, "reportLaunch:reportLaunchDialogId:dialogForm");
			  String viewState = param1.substring(param1.indexOf("ViewState=")+10,param1.length());
			  System.out.println("param2: " + param1);
			  //System.out.println(clientID);
			  param1 = "javax.faces.partial.ajax=true"
			  		+ "&javax.faces.source=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn%3AcommandButtonId"
			  		+ "&javax.faces.partial.execute=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn+reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AparametersGroup"
			  		+ "&javax.faces.partial.render=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn+reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AparametersGroup"
			  		+ "&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn%3AcommandButtonId=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn%3AcommandButtonId"
			  		+ param1.substring(param1.indexOf("EXCEL_DATA_ONLY")+15, param1.lastIndexOf("input=")+20) + "&javax.faces.ViewState=" + viewState; 
			  System.out.println("param1: " + param1);
			  param1 = "javax.faces.partial.ajax=true&javax.faces.source=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn%3AcommandButtonId&javax.faces.partial.execute=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn+reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AparametersGroup&javax.faces.partial.render=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn+reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AparametersGroup&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn%3AcommandButtonId=reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AactionMenuGenerateBtn%3AcommandButtonId&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A0%3Aj_id_3_rk%3AdateInput_input=2018%2F01%2F01&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_rk%3AdateInput_input=2018%2F12%2F31&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_source_filter=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target_filter=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=c431fa18-7146-4f68-879a-0897d0702e3d&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=1f42f951-4d95-4c09-8662-3fb56e4d999c&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=0cba0091-ff0c-4573-ad31-7bbb1f13151c&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=f5a7b7b3-c28d-4614-8182-657c0a6d95a0&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=308cbdd2-4514-4c71-8e09-6e0b812633ba&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=d23ec6d8-dc69-43e5-8aa9-bd6578eb8c86&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=ef293df1-2dd4-4928-b9b1-2a7f8f63b310&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=74176257-1269-413a-bd5b-228676a4ff7b&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=9a20280d-8c26-4dce-a98c-807789a7ffe1&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=9ad6c504-828b-40a2-b591-f2b3764e5136&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=2da817da-2cee-4e2f-9ec5-a04960d6c1e9&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=5a75f689-efea-40fc-b88f-3d7409db1581&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=b47a0989-7016-414d-8b82-f5802087df4a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=f5150d37-a68e-4484-96cc-67324c58e409&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=3b1b8e89-5c75-4889-a57f-01efe534e093&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=9342d1dc-1cb2-4466-8901-da91d39b8871&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=ef0594bd-1bc7-4c77-9634-5e523e51f2f5&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=d04f6168-13ab-4ef1-9a32-d3c46c010d91&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=bf1e2780-31ce-4c96-976f-e7f3cdbd83b8&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=ac9b011d-5062-4e6f-b41a-1102bd6e8f0e&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=6bbca2e7-a4f0-400a-b44b-f4f1b8956c6f&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=055057b3-0aa8-4e0c-9af5-5fb524641277&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=3bf129fd-3985-43ff-8448-94d931c77a54&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=1e01a6e8-c237-4b2e-ab54-cc0f4f5cd2ac&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=73b7dc21-7c6e-49ad-85a3-349c20418759&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=a809561a-6c04-451a-b688-9cd1e6173e84&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=df5c89ff-9d41-416e-bb59-781c2019b265&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=5bd61ae6-2554-4a37-b530-0beaa96e3b13&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=715df61d-b234-416c-bc6f-7ef08911251c&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=e1825a2f-291c-4252-8ff5-d570fe74fed6&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=ef06ee07-8caf-4b19-884b-23def0c0eb61&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=52621bbc-00e9-42a0-913c-9a1d69ce531a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=8dd922b6-a4ae-48cb-8350-494877b565e7&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=d7be2d52-dabf-47f1-996d-6dd1674e5553&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=4235e0b2-3218-425c-8344-7eec11aafc65&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=59a3f415-1c62-49ec-ac75-0acdc1b3aedb&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=d4a5b588-beeb-42d4-91ce-055ccc1cada9&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=b1bc99f2-1d55-43cd-86d8-6690fdca124d&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=38b85dc8-c961-4d93-aaf9-51fbdcfe24b7&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=9b0808c2-bc69-4dc8-b98f-667fd0b8b62e&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=fbe9668e-a5ae-45b9-b7c6-68575860e7a9&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=0c37f684-9f49-425f-bfbf-64e43909850e&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=30e85eba-53b9-4df0-9f09-0d97ed17d7ff&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=4bd22621-97d9-4541-9ea7-51b0e73248a6&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=584aca52-f5f5-44cd-b5d9-814d258ba174&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=e4d636cf-4e1a-4038-aba9-e195eddd5f79&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=ceb6028d-e3b1-437f-bed7-46017be77ede&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=a19ca38e-1034-48f9-8494-9dca72def207&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=dd67097b-e109-4b87-b378-f970bae3e2a7&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=bc8144e7-8140-4e7a-b695-0abad43a1d54&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=a0b7fff7-ab36-46ee-b589-d3f48101c02e&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=04184110-8b5a-4b56-8a3c-239ac714506c&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=46c4433f-4cde-4c7b-8148-8df1af91b74c&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=f5774986-81c5-4075-91b0-e3b30aeb9646&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=2c0d6abd-3295-4244-8377-145e48313a20&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=7667e4e3-0dee-43ca-88bc-d4b89316d1ef&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=adb983e3-82dc-40bf-91ec-99f7193a4993&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=1a0a6c3a-4e58-41aa-bf28-8a37819fa20e&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=8c6edace-62c0-4036-a684-9bc3f2bfefc8&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=9cd0d3f8-c1d9-475a-b000-79fe8ca7f720&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=60f03aeb-879d-48b0-b9e0-80007c139366&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=7608c719-e6d6-40ab-bf72-203ce1a9b78f&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=e31971e8-caa6-47b8-af00-bf0acec4c96f&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=ebd6db9a-969a-43d1-8f24-42f25d8dae3b&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=e73ccf21-c328-40d4-8813-b15d00ed8a39&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=7a59099f-2874-4470-8ad2-f6f90c6217d2&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=17a40f7a-86be-4051-88d7-34e4ab08d284&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=b54c42cd-51c8-4e8c-adaf-0ae6732705c8&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=790ca4fb-31b6-4ada-8f8d-6eed0a86a223&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=484d10cc-980c-4b61-a52d-8230b82c6c27&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=f0d48a3b-1f16-45ad-852e-22cbe1e94137&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=e63036c5-681a-4d34-83d0-a9b3122bda83&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=0b4a7623-3560-4e3c-8d6e-5fd19adac084&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=e8c455df-a1d5-4ca8-be19-f5dde8785c85&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=52d245f6-4f74-4bea-92c1-cea3be7630cd&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=72e26671-6fed-4efd-8c99-73b0bb7e65cf&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=ea2d3e16-1f05-41a6-9145-28ffe7de81a8&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=076797e1-3afa-49a1-9258-d361ee31829d&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=7271d287-93e6-4e54-8b7c-46107131a255&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=0e4021e7-8d3a-4ea8-8edd-f046f20778da&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=241960b1-6bdf-4efd-b716-a7235608f21d&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=f7a67bdb-0c01-4fdf-af47-b2e02b94673f&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=9c3eaf08-68ed-46b3-802c-1c07b514e327&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=edd1880b-dd93-4e11-ab92-53f3529f5206&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=6179e010-8396-42da-b0d8-498d2967db5a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=a4610881-d680-4d23-89a0-af0bf85b4143&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=299ccf70-506b-4e5d-85c7-9399210ba297&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=8836d0ec-41b1-4b67-82e4-fe6fe128af56&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=16c60c5c-bc1c-4ee5-9655-f89c6c68afe2&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=787200fd-fe4d-41b9-a0d6-3a545a16df76&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=0e7a00a0-e665-4eb5-bea0-69a08bbab5d3&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=92e84441-9b48-41f2-82d0-ab0aa9770398&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=b996fe75-48a7-481a-b1e2-6668641367e1&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=e9290dd1-21eb-40c3-8fd0-c2a84ffb4cf7&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=abc9beb2-e4ab-4e6f-8ac1-37eaeb84c466&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=d0a8d455-bab7-4ce5-91e7-c094303f6166&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=c96dbc83-b0c2-43ff-ae72-e2b2333fe612&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=3e140d06-9c0b-4629-af61-44f72c8d1edf&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=eecff1be-6d53-4f7a-ad3f-36b19d75c610&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=8b163751-edf3-456a-b919-a225d476bfa2&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A3%3ApromptPageSection_locationFinder%3AlocationNameAutoComplete%3AautoComplete_input=Grey+Bruce+Main+Office&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A3%3ApromptPageSection_locationFinder%3AlocationNameAutoComplete%3AautoComplete_hinput=1&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A5%3Aj_id_3_4p%3AselectOneMenu_focus=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A5%3Aj_id_3_4p%3AselectOneMenu_input=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A6%3Aj_id_3_d5%3AproviderAutoComplete%3AautoComplete_input=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A6%3Aj_id_3_d5%3AproviderAutoComplete%3AautoComplete_hinput=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A8%3Aj_id_3_4f%3ApickList_source_filter=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A8%3Aj_id_3_4f%3ApickList_target_filter=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A8%3Aj_id_3_4f%3ApickList_target=a85fb2ad-b324-421f-9677-27bac6e8766f&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A8%3Aj_id_3_4f%3ApickList_target=e770f774-eb2f-4530-b4d5-bb0497ddb5ce&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A8%3Aj_id_3_4f%3ApickList_target=434b55b5-2589-4f49-853b-f0d0853ace51&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A8%3Aj_id_3_4f%3ApickList_target=3bc7a50f-d4b5-4696-b355-49fffae29d9a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A8%3Aj_id_3_4f%3ApickList_target=12abc151-3db8-44c0-ba77-06f920b39608&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A9%3Aj_id_3_qv%3Afrompicker%3AdateInput_input=2015%2F01%2F01&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A9%3Aj_id_3_qv%3Atopicker%3AdateInput_input=2019%2F02%2F28&javax.faces.ViewState="+ viewState;
			  String param2 = "reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AreportMenu%3AselectOneMenu_focus=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AreportMenu%3AselectOneMenu_input=RO7090&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3ApromptPageSection_ReportOutput%3AselectOneRadio=PDF&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A0%3Aj_id_3_rk%3AdateInput_input=2018%2F01%2F01&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A1%3Aj_id_3_rk%3AdateInput_input=2018%2F12%2F31&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_source_filter=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target_filter=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=f46fcd89-8aa3-434c-8629-c7493030748d&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=34c21a73-70bb-4bfc-95f5-499b947735c9&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=b59107fe-3be6-4276-a863-5f46e8d74d1c&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=9fa2a012-97a4-4345-ab91-06b96e600cc6&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=bb43dff1-e003-4eb6-a1ae-7b109332b392&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=0fb2bc30-9afd-48d2-a0f0-74cd174e9f1e&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=b7087a4d-1ec9-4251-9cb3-e1194cd447c6&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=eb7d34d3-bce4-4240-bcbf-6b206a2f7f4a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=735276fe-2d4e-4a4a-9e07-a9d03cb2b403&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=263dd42e-c024-4c80-9c64-9034d88e1398&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=5d6eab61-0a83-496f-bf8c-6c5829711429&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=3f63787b-4310-4847-8204-9df94f8138b6&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=b94acce2-9323-4d12-addc-157c8f54467c&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=9e4fa593-8e3e-4317-910b-a0628f80925c&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=98e59f24-3534-465d-88b2-7df7fee194c3&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=c17c30a2-c49f-411e-9d95-2962d4736363&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=171c21da-fd57-41a6-a3f6-e03b16190469&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=781fdc90-2551-42ae-bd72-58dbf83e3514&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=6a0e269e-7179-4b39-979d-ab303da67251&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=b149de02-814e-40e2-a8aa-2029f612061e&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=fcf87936-deb9-470c-9489-3036e5b1f2de&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=d05f7adc-6de7-4f71-bc81-85faeedd6053&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=04f27b59-b4c7-4ef6-b190-23d121a4050a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=6d9e4974-c68b-4683-adbd-7ec64c046afa&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=97fd8f36-e6ef-4b17-b6f1-12220d4811cc&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=0b3141e3-5d15-4212-beda-a9a9ea08b194&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=caeca284-0565-42a2-b145-b3733a71bf7c&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=f9fadd21-fc29-4432-9152-8c1a876f2955&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=3200a2d7-24e7-4c06-8059-906310a550f8&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=0b183226-a762-4401-b98a-f17d6d22c164&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=59b9f0e0-5cb4-4b34-9532-6bb1c2ba213f&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=ec507387-d7de-4b44-b0fa-4a3d5f22d08b&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=8ba52318-9c67-4d31-89c0-80be71ac1a23&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=59f5150d-1cef-4e4d-83e4-def0a885a776&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=95b679f5-3032-4c38-8138-1cb24a0a9c73&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=49c12564-36cb-4e0a-bf78-31946cea1de8&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=b09c8114-4082-498e-a0f2-0b2ebc4d23d0&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=7cb57601-9096-4bc3-8bd5-3c4d8e5892ea&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=4dd519a2-2530-4c0b-a1a0-9a701c4ec8dc&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=a30cc5af-96a6-4f39-8c9f-dcbbffa4ab4a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=3bc911c9-251c-4c7b-81f3-982e6c10ebcf&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=1fe99f96-4db5-4806-b94b-9873cd799df8&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=e5d9daab-9ba3-4708-bfbf-de82c4bef1fb&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=3cd6f393-dd28-4af3-bebb-ae7bc4fd2991&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=9ffab0db-6238-4d27-9000-5a7824564b81&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=ce4327cf-846f-4510-ad3c-4fda21b1b333&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=915f7057-1a80-47a6-8b75-92d5c150ac01&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=c7ce4cd7-8bff-4ba9-8e9b-43ccd09debf6&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=f3836830-4568-4468-86ce-4fdd428bdb63&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=5eec70dd-fa78-4a19-b101-d983b9a87abe&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=12d944cb-990a-4322-81ba-031bbf08af04&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=8edb7c14-5b1c-45d3-bc91-29044c28620e&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=e5992624-6ce5-4e32-8a73-18d759344fd5&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=566fb2fb-641b-4bba-a524-6bd67e521023&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=e677d74d-6f33-49ae-8c5a-19529c88973a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=c6fbe1b2-adf6-403b-8d0c-d7e67c11f1bb&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=b6002ab1-db04-4b57-a037-88a519f011a8&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=e780d5dd-bf99-4a2c-b207-993974494b40&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=d01146c9-8aed-44dd-ae75-549193634081&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=901990f1-fb28-47cd-888d-3d4ae34d1b83&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=a586d4ea-8b64-49e8-980d-3f304fde5aa0&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=03d6ce36-939b-4e90-975e-bbcf1a8121f0&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=24bf3b96-f9a3-4d15-bf49-d48d2a593135&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=335d6728-c5aa-49e9-ba47-9a2e88272f1d&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=504c4a07-0236-48ad-96ed-a77abd7dbd46&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=6d353594-4ae3-4a19-ac1a-1fdbb193655b&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=a5da0fdf-ee11-4ed1-bb5e-c28ee79175d0&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=f7e35084-28ba-4ccd-99e8-566f1d8daf8f&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=b6595c64-f069-464d-a83c-5644c174fa5f&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=9820124a-e220-4dbc-9116-8f6b9c04f5ea&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=f5942cb8-09a6-4c3d-a6f2-12c5afd0884c&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=5b8d05e0-34a2-470b-b1ac-a2c8dd1e44f6&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=cd9d7739-9066-49fe-8432-98ab28cd93e1&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=5816e40d-4f19-48f6-8104-10fa2278e3d2&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=75ba9619-49a1-488b-a17f-48f745eed77f&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=399de825-2cff-4adf-8b2e-eb13c79c8495&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=12697823-5cfa-492b-9fb5-313bace594f4&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=98d3201b-6ff1-4db8-880a-afe871d8efc1&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=a61f29b5-cce8-4d87-aa67-6e435d45541f&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=5aeed2aa-1874-4d54-b43a-4ceb5806bf98&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=34019363-e5c0-48be-8795-80a074fc6403&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=daec09f3-ceae-45ce-9109-2dac42ef3fa8&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=2c093131-7e47-44bc-b8c0-6de9289b4596&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=680b2c54-7acb-4693-889a-69bdeb3be3c8&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=3f3f9078-e34b-4e8b-8631-d891656f5329&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=700e822e-8f63-48d5-9f2e-41123850a907&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=d3f6d962-e4bc-4534-bfab-4b04b6a4732c&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=bc82d25b-8e37-47e8-bd47-af81227cd3f8&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=7f8e3ca1-117d-4c9f-b70a-61c2a57b9f40&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=7a99d107-0cb5-4ed2-a2d7-27284d23fd14&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=6083bd92-10fc-4e4c-9e93-14f526817472&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=693da75f-e531-4e47-8ee7-2ba7fb7d1386&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=493b20fe-3edf-4ec4-8602-4d0f4280cd9f&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=a9156dec-85ab-4375-9331-b8cdd59706a9&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=1b574777-5c58-40d8-af69-4c3681a6158c&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=309d5df0-a5fb-4658-a66e-c245669e8fa2&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=3033a092-f4b6-41f6-b199-a403281bf5f3&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=cf808c2e-4053-4f18-a17d-2a0cd1a3fd0d&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=a2286bbf-7850-436f-aa08-0db95a67cc9a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A2%3Aj_id_3_45%3ApickList_target=50f4b052-ba76-4e20-afdb-c309d249032b&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A3%3ApromptPageSection_locationFinder%3AlocationNameAutoComplete%3AautoComplete_input=Grey+Bruce+Main+Office&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A3%3ApromptPageSection_locationFinder%3AlocationNameAutoComplete%3AautoComplete_hinput=1&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A5%3Aj_id_3_4p%3AselectOneMenu_focus=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A5%3Aj_id_3_4p%3AselectOneMenu_input=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A6%3Aj_id_3_d5%3AproviderAutoComplete%3AautoComplete_input=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A6%3Aj_id_3_d5%3AproviderAutoComplete%3AautoComplete_hinput=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A8%3Aj_id_3_4f%3ApickList_source_filter=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A8%3Aj_id_3_4f%3ApickList_target_filter=&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A8%3Aj_id_3_4f%3ApickList_target=6d55fd33-f896-432e-a468-61d06ed267fc&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A8%3Aj_id_3_4f%3ApickList_target=e04dde7c-d292-4ced-aaf0-f02b10485135&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A8%3Aj_id_3_4f%3ApickList_target=25bcc29b-da6b-4c3d-aec1-e0078bd50dec&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A8%3Aj_id_3_4f%3ApickList_target=0a0cef20-44a7-4b3a-b7af-775006389ea0&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A8%3Aj_id_3_4f%3ApickList_target=ff81c7db-daff-4567-b349-d21fc341468a&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A9%3Aj_id_3_qv%3Afrompicker%3AdateInput_input=2016%2F01%2F01&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Aj_id_3_3q%3A9%3Aj_id_3_qv%3Atopicker%3AdateInput_input=2019%2F02%2F21&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3Apromptlistfilterpanel_collapsed=false&reportLaunch%3AreportLaunchDialogId%3AdialogForm%3AgenerateHiddenBtn=&reportLaunch%3AreportLaunchDialogId%3AdialogForm_SUBMIT=1&javax.faces.ViewState="+ viewState;
			  //System.out.println(param1);
			  action = "Verify Generate Report Now button";
			  if(reports.verifyPresent_GenerateReportButton(driver, properties)!= null) {
				  WebElement generateButton = reports.getElement_GenerateReportButton(driver, properties);
				  if(generateButton.isEnabled())
				  {
					  //Provide form id in BaseAction.buildRequest method for which encoded key value paired request build is required to generate report
					  BaseAction.postFormData(driver, properties, properties.host, request, "POST", properties.user, properties.psw, param1, "binary").replaceAll("[^A-Za-z0-9]+", "");
					  res = BaseAction.postFormData(driver, properties, properties.host, request, "POST", properties.user, properties.psw, param2, "pdf").replaceAll("[^A-Za-z0-9]+", "");
					  System.out.println(res);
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
