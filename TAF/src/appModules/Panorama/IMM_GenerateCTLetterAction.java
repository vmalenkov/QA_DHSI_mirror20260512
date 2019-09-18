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
import java.util.Random;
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

public class IMM_GenerateCTLetterAction extends BaseAction{	
	
	public static void GenerateCTLetter(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		String clientListID = "";
		String queryID = IMM_CreateForecastQueryAction.forecastQueryId;
		pageObjects.Panorama.IMM_ForecastQuery createForecastQuery=(pageObjects.Panorama.IMM_ForecastQuery)BasePage.getWebPage(pageObjects.Panorama.IMM_ForecastQuery.PAGE, driver);
		try{
			  //pageObjects.Panorama.IMM_ForecastQuery createForecastQuery=(pageObjects.Panorama.IMM_ForecastQuery)BasePage.getWebPage(pageObjects.Panorama.IMM_ForecastQuery.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
			  
			  action = "Expand Query row";
			  if(createForecastQuery.verifyPresent_ExpandButton(driver, properties)!= null) {
				  createForecastQuery.click_ExpandButton(properties);
				  test.pass(action + " - expanded");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			 Thread.sleep(properties.waitShort);
			  
			 action = "Select query result";
			 if(createForecastQuery.verifyPresent_SelectListRadioButton(driver, properties)!= null) {
				  createForecastQuery.select_SelectListRadioButton(properties);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			 
			// Thread.sleep(Properties.waitShort);
			 
			 //Start - QA5 get client list id
			 action = "Click Update Client List button";
			  if(createForecastQuery.verifyPresent_UpdateClientListButton(driver, properties)!= null) {
				  createForecastQuery.waitForDisabledElement(driver, createForecastQuery.getElement_UpdateClientListButton(driver, properties), properties);
				  createForecastQuery.click_UpdateClientListButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			 
			 //Thread.sleep(Properties.waitShort);
			 
			 action = "Get Client List ID";
			  if(createForecastQuery.verifyPresent_ClientListIDLink(driver, properties)!= null) {
				  clientListID = createForecastQuery.getText_ClientListIDLink();
				  String[] temp = clientListID.split("/");
				  clientListID = temp[1].trim();
				  test.pass(action + " " + clientListID + " - copied");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			 //Thread.sleep(Properties.waitShort);
			 
			 action = "Click Return from Client List update";
			  if(createForecastQuery.verifyPresent_ReturnFromClientListButton(driver, properties)!= null) {
				  createForecastQuery.waitForDisabledElement(driver, createForecastQuery.getElement_ReturnFromClientListButton(driver, properties), properties);
				  createForecastQuery.click_ReturnFromClientListButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			//Finish - QA5 get client list id
			 
			// Thread.sleep(Properties.waitShort);
			  
			 //Start - QA5 Repeat search query after getting client list id
			 action = "Enter Query ID";
			  if(createForecastQuery.verifyPresent_QueryIDTextBox(driver, properties)!= null) {
				  createForecastQuery.waitForDisabledElement(driver, createForecastQuery.getElement_QueryIDTextBox(driver, properties), properties);
				  createForecastQuery.fill_QueryIDTextBox(IMM_CreateForecastQueryAction.forecastQueryId, 100);
				  //createForecastQuery.fill_QueryIDTextBox("238821", 1000);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			 action = "Click Search button";
			 if(createForecastQuery.verifyPresent_SearchButton(driver, properties)!= null) {
				  createForecastQuery.waitForDisabledElement(driver, createForecastQuery.getElement_SearchButton(driver, properties), properties);
				  createForecastQuery.click_SearchButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			 
			 Thread.sleep(properties.waitShort);
			 
			 action = "Verify search result display";
			  if(createForecastQuery.verifyPresent_Total1Label(driver, properties)!= null) {
				  if(createForecastQuery.verifyText_Total1Label(createForecastQuery.defaultvalue_Total1Label())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + createForecastQuery.getText_Total1Label() 
					  				+ "] doesn't match expected [" + createForecastQuery.defaultvalue_Total1Label() + "]");
				  }
			  }else {
				  test.fail(action + " - not verified");
			  }
			  
			  action = "Expand Query row";
			  if(createForecastQuery.verifyPresent_ExpandButton(driver, properties)!= null) {
				  createForecastQuery.click_ExpandButton(properties);
				  test.pass(action + " - expanded");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			 Thread.sleep(properties.waitShort);
			  
			 action = "Select query result";
			 if(createForecastQuery.verifyPresent_SelectListRadioButton(driver, properties)!= null) {
				  createForecastQuery.select_SelectListRadioButton(properties);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			 //QA5 Repeat search query after getting client list id 
			 
			 action = "Click Generate Document button";
			  if(createForecastQuery.verifyPresent_GenerateDocumentButton(driver, properties)!= null) {
				  createForecastQuery.click_GenerateDocumentButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			 Thread.sleep(properties.waitLong);
			 
			  action = "Verify communication templates window display";
			  if(createForecastQuery.verifyPresent_CommTemplatesLabel(driver, properties)!= null) {
				  if(createForecastQuery.verifyText_CommTemplatesLabel(createForecastQuery.defaultvalue_CommTemplatesLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + createForecastQuery.getText_CommTemplatesLabel() 
					  				+ "] doesn't match expected [" + createForecastQuery.defaultvalue_CommTemplatesLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not verified");
			  }
			  
			  action = "Click Encounter group button";
			  if(createForecastQuery.verifyPresent_EncounterGroupButton(driver, properties)!= null) {
				  createForecastQuery.click_EncounterGroupButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Select Immunization for Encounter group";
			  if(createForecastQuery.verifyPresent_ImmunizationLabel(driver, properties)!= null) {
				  createForecastQuery.click_ImmunizationLabel(properties);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Click Category button";
			  if(createForecastQuery.verifyPresent_CategoryButton(driver, properties)!= null) {
				  createForecastQuery.click_CategoryButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Select Category";
			  if(createForecastQuery.verifyPresent_CategoryLabel(driver, properties)!= null) {
				  createForecastQuery.click_CategoryLabel(properties);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  //Thread.sleep(Properties.waitLong*2);
			  
			  action = "Click Templates button";
			  createForecastQuery.waitForDisabledElement(driver, createForecastQuery.getElement_TemplatesButton(driver, properties), properties);
			  if(createForecastQuery.verifyPresent_TemplatesButton(driver, properties)!= null) {
				  createForecastQuery.click_TemplatesButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Select Template";
			  createForecastQuery.waitForDisabledElement(driver, createForecastQuery.getElement_TemplatesLabel(driver, properties), properties);
			  if(createForecastQuery.verifyPresent_TemplatesLabel(driver, properties)!= null) {
				  createForecastQuery.click_TemplatesLabel(properties);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  //For Client List ID //For PROD uncomment below
		/*	  action = "Enter Client List ID";
			  if(createForecastQuery.verifyPresent_ClientListIDTextBox()!= null) {
				  createForecastQuery.fill_ClientListIDTextBox(clientListID, 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }  */
			  //New Sep 18 2018 Dropdown for Header footer
		/*	  action = "Enter Header Footer Y/N";
			  createForecastQuery.waitForDisabledElement(driver,  createForecastQuery.getElement_HeaderFooterTextBox());
			  if(createForecastQuery.verifyPresent_HeaderFooterTextBox()!= null) {
				  createForecastQuery.fill_HeaderFooterTextBox("y", 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     } */
			  //QA5 has drop down
			//New Sep 18 2018 Dropdown for address
		/*	  action = "Display address Y/N";
			  if(createForecastQuery.verifyPresent_AddressTextBox()!= null) {
				  createForecastQuery.fill_AddressTextBox("a", 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }  */
			//New Sep 18 2018 Dropdown
		/*	  action = "Display Invalid Status Y/N";
			  if(createForecastQuery.verifyPresent_InvalidStatusTextBox()!= null) {
				  createForecastQuery.fill_InvalidStatusTextBox("n", 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     } */
			  
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollTop = arguments[1];",driver.findElement(By.id("form:genLetterDialogPanel")), 200);
			  Thread.sleep(properties.waitShort);
			//New Sep 18 2018 Dropdown
		/*	  action = "Display Consent Box Y/N";
			  if(createForecastQuery.verifyPresent_ConsentBoxTextBox()!= null) {
				  //createForecastQuery.waitForDisabledElement(driver, createForecastQuery.getElement_ConsentBoxTextBox());
				  createForecastQuery.fill_ConsentBoxTextBox("y", 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     } */
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Display Suspension Date Y/N";
			  if(createForecastQuery.verifyPresent_SuspensionDateTextBox(driver, properties)!= null) {
				  createForecastQuery.waitForDisabledElement(driver, createForecastQuery.getElement_SuspensionDateTextBox(driver, properties), properties);
				  createForecastQuery.fill_SuspensionDateTextBox("n", 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  //Thread.sleep(Properties.waitShort);
			//New Sep 18 2018 Dropdown
		/*	  action = "Display Include OIID Y/N";
			  if(createForecastQuery.verifyPresent_IncludeOIIDTextBox()!= null) {
				  createForecastQuery.waitForDisabledElement(driver, createForecastQuery.getElement_IncludeOIIDTextBox());
				  createForecastQuery.fill_IncludeOIIDTextBox("n", 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }   */
			  
			  Date date = new Date();
			  DateFormat format = new SimpleDateFormat("yyyy/MM/dd");
			  String sDate = format.format(date).toString();
			  
			  action = "Enter return date";
			  if(createForecastQuery.verifyPresent_ReturnDateTextBox(driver, properties)!= null) {
				  createForecastQuery.fill_ReturnDateTextBox(sDate, 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  //((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollTop = arguments[1];",driver.findElement(By.id("form:genLetterDialogPanel")), 400);
			  Thread.sleep(properties.waitShort);
			  action = "Verify Save/Send Report button";
			  if(createForecastQuery.verifyPresent_SaveSendReportButton(driver, properties)!= null) {
				  WebElement saveSendButton= driver.findElement(By.xpath(".//*[@id='form:comm11:generateCommunicationBtn:commandButtonId']"));
				  if(saveSendButton.isEnabled())
				  {
				    test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - not clickable");  
				  }
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  String buildReuest = ((JavascriptExecutor)driver).executeScript("var kvpairs = [];" + 
                      "var form = document.getElementById('form');" + 
                      "for ( var i = 0; i < form.elements.length; i++ ) {" + 
                      "var e = form.elements[i];" + 
                      "kvpairs.push(encodeURIComponent(e.name) + \"=\" + encodeURIComponent(e.value));" + 
                      "}" + 
                      "var queryString = kvpairs.join(\"&\");" +
                      "return queryString;").toString();
			  
			  String viewSate = buildReuest.substring(buildReuest.indexOf("ViewState=")+10,buildReuest.length());
			  String request = "/phsdsm/ImmsWeb/pages/reminderRecall/querySearch/querySearch.xhtml";
			  String param1 = BaseAction.buildRequest(driver, "form");
			  String param2 = param1;
			  param1 = param1.substring(param1.indexOf("RTF&"));
			  param1 = param1.substring(4);
			  if(!(properties.environment).equals("QA5"))
			  {
			  param1 = "javax.faces.partial.ajax=true&javax.faces.source=form%3Acomm11%3ApreviewCommunicationBtn%3AcommandButtonId&javax.faces.partial.execute=form%3Acomm11%3AemailPanelGroup+form%3Acomm11%3AtemplateParametersGroup&form%3Acomm11%3ApreviewCommunicationBtn%3AcommandButtonId=form%3Acomm11%3ApreviewCommunicationBtn%3AcommandButtonId&" + param1.substring(0, param1.lastIndexOf("input=No")) + "input=No&javax.faces.ViewState=" + viewSate;
			  } else
			  {
			  //Changed for QA5 30Aug2019
			  param1 = "javax.faces.partial.ajax=true&javax.faces.source=form%3Acomm11%3ApreviewCommunicationBtn%3AcommandButtonId&javax.faces.partial.execute=form%3Acomm11%3AemailPanelGroup+form%3Acomm11%3AtemplateParametersGroup&form%3Acomm11%3ApreviewCommunicationBtn%3AcommandButtonId=form%3Acomm11%3ApreviewCommunicationBtn%3AcommandButtonId&" + param1.substring(0, param1.lastIndexOf("input=Last")) + "input=Last+Name&javax.faces.ViewState=" + viewSate;
			  }
			  //param1 = ((JavascriptExecutor)driver).executeScript("PrimeFaces.ajax.Request.addParam(g, PrimeFaces.PARTIAL_REQUEST_PARAM, true, l);").toString();
			  System.out.println("param1:" + param1);
			  String res = "";
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
			  action = "Verify Preview report button";
			  if(createForecastQuery.verifyPresent_PreviewReportButton(driver, properties)!= null) {
				  WebElement previewButton= driver.findElement(By.xpath(".//*[@id='form:comm11:previewCommunicationBtn:commandButtonId']"));
				  if(previewButton.isEnabled())
				  {
					  BaseAction.postFormData(driver, properties, properties.host, request, "POST", properties.user, properties.psw, param1, "binary").replaceAll("[^A-Za-z0-9]+", "");
					  res = BaseAction.postFormData(driver, properties, properties.host, request, "POST", properties.user, properties.psw, param2, "pdf").replaceAll("[^A-Za-z0-9]+", "");
					  //System.out.println(res);
				  test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - not clickable");  
				  }
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  createForecastQuery.click_CloseCTWindowButton(properties);
			  
			  Thread.sleep(properties.waitShort);
			  
			  action = "Verify generated letter";
			  if(res != null){
				  if(Pattern.compile(Pattern.quote(Client.LastName), Pattern.CASE_INSENSITIVE).matcher(res).find())
				  {
				  test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - client name [" + Client.LastName +"] is not in report");  
				  }
			  }else{
			      test.fail(action + " - report not generated");
		      } 
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			if(createForecastQuery.verifyPresent_CloseCTWindowButton(driver, properties)!= null)
			createForecastQuery.click_CloseCTWindowButton(properties);
			//Util.isUIblocked();
			throw e;
		}
	}
	
}
