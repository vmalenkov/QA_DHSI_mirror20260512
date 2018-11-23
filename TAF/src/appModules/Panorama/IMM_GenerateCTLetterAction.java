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
	
	public static void GenerateCTLetter(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		String clientListID = "";
		String queryID = IMM_CreateForecastQueryAction.forecastQueryId;
		
		try{
			  pageObjects.Panorama.IMM_ForecastQuery createForecastQuery=(pageObjects.Panorama.IMM_ForecastQuery)BasePage.getWebPage(pageObjects.Panorama.IMM_ForecastQuery.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
			  
			  action = "Expand Query row";
			  if(createForecastQuery.verifyPresent_ExpandButton()!= null) {
				  createForecastQuery.click_ExpandButton();
				  test.pass(action + " - expanded");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			 Thread.sleep(Properties.waitShort);
			  
			 action = "Select query result";
			 if(createForecastQuery.verifyPresent_SelectListRadioButton()!= null) {
				  createForecastQuery.select_SelectListRadioButton();
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			 
			// Thread.sleep(Properties.waitShort);
			 
			 //Start - QA5 get client list id
			 action = "Click Update Client List button";
			  if(createForecastQuery.verifyPresent_UpdateClientListButton()!= null) {
				  createForecastQuery.waitForDisabledElement(driver, createForecastQuery.getElement_UpdateClientListButton());
				  createForecastQuery.click_UpdateClientListButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			 
			 //Thread.sleep(Properties.waitShort);
			 
			 action = "Get Client List ID";
			  if(createForecastQuery.verifyPresent_ClientListIDLink()!= null) {
				  clientListID = createForecastQuery.getText_ClientListIDLink();
				  String[] temp = clientListID.split("/");
				  clientListID = temp[1].trim();
				  test.pass(action + " " + clientListID + " - copied");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			 //Thread.sleep(Properties.waitShort);
			 
			 action = "Click Return from Client List update";
			  if(createForecastQuery.verifyPresent_ReturnFromClientListButton()!= null) {
				  createForecastQuery.waitForDisabledElement(driver, createForecastQuery.getElement_ReturnFromClientListButton());
				  createForecastQuery.click_ReturnFromClientListButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			//Finish - QA5 get client list id
			 
			// Thread.sleep(Properties.waitShort);
			  
			 //Start - QA5 Repeat search query after getting client list id
			 action = "Enter Query ID";
			  if(createForecastQuery.verifyPresent_QueryIDTextBox()!= null) {
				  createForecastQuery.waitForDisabledElement(driver, createForecastQuery.getElement_QueryIDTextBox());
				  createForecastQuery.fill_QueryIDTextBox(IMM_CreateForecastQueryAction.forecastQueryId, 100);
				  //createForecastQuery.fill_QueryIDTextBox("238821", 1000);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			 action = "Click Search button";
			 if(createForecastQuery.verifyPresent_SearchButton()!= null) {
				  createForecastQuery.waitForDisabledElement(driver, createForecastQuery.getElement_SearchButton());
				  createForecastQuery.click_SearchButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			 
			 Thread.sleep(Properties.waitShort);
			 
			 action = "Verify search result display";
			  if(createForecastQuery.verifyPresent_Total1Label()!= null) {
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
			  if(createForecastQuery.verifyPresent_ExpandButton()!= null) {
				  createForecastQuery.click_ExpandButton();
				  test.pass(action + " - expanded");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			 Thread.sleep(Properties.waitShort);
			  
			 action = "Select query result";
			 if(createForecastQuery.verifyPresent_SelectListRadioButton()!= null) {
				  createForecastQuery.select_SelectListRadioButton();
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			 //QA5 Repeat search query after getting client list id 
			 
			 action = "Click Generate Document button";
			  if(createForecastQuery.verifyPresent_GenerateDocumentButton()!= null) {
				  createForecastQuery.click_GenerateDocumentButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			 Thread.sleep(Properties.waitLong);
			 
			  action = "Verify communication templates window display";
			  if(createForecastQuery.verifyPresent_CommTemplatesLabel()!= null) {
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
			  if(createForecastQuery.verifyPresent_EncounterGroupButton()!= null) {
				  createForecastQuery.click_EncounterGroupButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Select Immunization for Encounter group";
			  if(createForecastQuery.verifyPresent_ImmunizationLabel()!= null) {
				  createForecastQuery.click_ImmunizationLabel();
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Click Category button";
			  if(createForecastQuery.verifyPresent_CategoryButton()!= null) {
				  createForecastQuery.click_CategoryButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Select Category";
			  if(createForecastQuery.verifyPresent_CategoryLabel()!= null) {
				  createForecastQuery.click_CategoryLabel();
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  //Thread.sleep(Properties.waitLong*2);
			  
			  action = "Click Templates button";
			  createForecastQuery.waitForDisabledElement(driver, createForecastQuery.getElement_TemplatesButton());
			  if(createForecastQuery.verifyPresent_TemplatesButton()!= null) {
				  createForecastQuery.click_TemplatesButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Select Template";
			  createForecastQuery.waitForDisabledElement(driver, createForecastQuery.getElement_TemplatesLabel());
			  if(createForecastQuery.verifyPresent_TemplatesLabel()!= null) {
				  createForecastQuery.click_TemplatesLabel();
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
			  Thread.sleep(Properties.waitShort);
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
			  if(createForecastQuery.verifyPresent_SuspensionDateTextBox()!= null) {
				  createForecastQuery.waitForDisabledElement(driver, createForecastQuery.getElement_SuspensionDateTextBox());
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
			  if(createForecastQuery.verifyPresent_ReturnDateTextBox()!= null) {
				  createForecastQuery.fill_ReturnDateTextBox(sDate, 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  //((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollTop = arguments[1];",driver.findElement(By.id("form:genLetterDialogPanel")), 400);
			  Thread.sleep(Properties.waitShort);
			  action = "Verify Save/Send Report button";
			  if(createForecastQuery.verifyPresent_SaveSendReportButton()!= null) {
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
			  
			 // ((JavascriptExecutor)driver).executeScript("window.PrimeFaces.ab({4,p:\"form:comm11:emailPanelGroup form:comm11:templateParametersGroup\",ps:true,onco:function(xhr,status,args){;}})");
			 // ((JavascriptExecutor)driver).executeScript("window.PrimeFaces.ajax.Request.handle({s:\"form:comm11:previewCommunicationBtn:commandButtonId\",ps:true},4)");
			  String viewSate = buildReuest.substring(buildReuest.indexOf("ViewState=")+10,buildReuest.length());
			  //System.out.println("buildReuest="+ viewSate);
			  String[] temp = sDate.split("/");
			  sDate = temp[0] + "%2f" + temp[1] + "%2f" + temp[2];
			  String request = "/phsdsm/ImmsWeb/pages/reminderRecall/querySearch/querySearch.xhtml";
			  //String param1 = "javax.faces.partial.ajax=true&javax.faces.source=form%3Acomm11%3ApreviewCommunicationBtn%3AcommandButtonId&javax.faces.partial.execute=form%3Acomm11%3AemailPanelGroup+form%3Acomm11%3AtemplateParametersGroup&form%3Acomm11%3ApreviewCommunicationBtn%3AcommandButtonId=form%3Acomm11%3ApreviewCommunicationBtn%3AcommandButtonId&form%3Acomm11%3Aj_id_3_38v%3A0%3A_dd_%3AselectOneMenu_focus=&form%3Acomm11%3Aj_id_3_38v%3A0%3A_dd_%3AselectOneMenu_input=Yes&form%3Acomm11%3Aj_id_3_38v%3A1%3A_dd_%3AselectOneMenu_focus=&form%3Acomm11%3Aj_id_3_38v%3A1%3A_dd_%3AselectOneMenu_input=All&form%3Acomm11%3Aj_id_3_38v%3A2%3AparamDate_%3AdateInput_input=" + sDate + "&form%3Acomm11%3Aj_id_3_38v%3A3%3A_dd_%3AselectOneMenu_focus=&form%3Acomm11%3Aj_id_3_38v%3A3%3A_dd_%3AselectOneMenu_input=Yes&form%3Acomm11%3Aj_id_3_38v%3A4%3A_dd_%3AselectOneMenu_focus=&form%3Acomm11%3Aj_id_3_38v%3A4%3A_dd_%3AselectOneMenu_input=No&form%3Acomm11%3Aj_id_3_38v%3A5%3A_inpuText%3AinputText=n&form%3Acomm11%3Aj_id_3_38v%3A6%3A_dd_%3AselectOneMenu_focus=&form%3Acomm11%3Aj_id_3_38v%3A6%3A_dd_%3AselectOneMenu_input=No&javax.faces.ViewState=" + viewSate;
			  //QA7
			  String param1 = "javax.faces.partial.ajax=true&javax.faces.source=form%3Acomm11%3ApreviewCommunicationBtn%3AcommandButtonId&javax.faces.partial.execute=form%3Acomm11%3AemailPanelGroup+form%3Acomm11%3AtemplateParametersGroup&form%3Acomm11%3ApreviewCommunicationBtn%3AcommandButtonId=form%3Acomm11%3ApreviewCommunicationBtn%3AcommandButtonId&form%3Acomm11%3Aj_id_3_34c%3A0%3A_dd_%3AselectOneMenu_focus=&form%3Acomm11%3Aj_id_3_34c%3A0%3A_dd_%3AselectOneMenu_input=Yes&form%3Acomm11%3Aj_id_3_34c%3A1%3A_dd_%3AselectOneMenu_focus=&form%3Acomm11%3Aj_id_3_34c%3A1%3A_dd_%3AselectOneMenu_input=All&form%3Acomm11%3Aj_id_3_34c%3A2%3AparamDate_%3AdateInput_input=" + sDate + "&form%3Acomm11%3Aj_id_3_34c%3A3%3A_dd_%3AselectOneMenu_focus=&form%3Acomm11%3Aj_id_3_34c%3A3%3A_dd_%3AselectOneMenu_input=Yes&form%3Acomm11%3Aj_id_3_34c%3A4%3A_dd_%3AselectOneMenu_focus=&form%3Acomm11%3Aj_id_3_34c%3A4%3A_dd_%3AselectOneMenu_input=No&form%3Acomm11%3Aj_id_3_34c%3A5%3A_inpuText%3AinputText=n&form%3Acomm11%3Aj_id_3_34c%3A6%3A_dd_%3AselectOneMenu_focus=&form%3Acomm11%3Aj_id_3_34c%3A6%3A_dd_%3AselectOneMenu_input=No&javax.faces.ViewState=" + viewSate;
			  //String param1 = BaseAction.buildRequest(driver, "form");
			  //System.out.println(param1);
			  String param2 = BaseAction.buildRequest(driver, "form");
		      //System.out.println(param2);
			  String res = "";
			  
			  action = "Verify Preview report button";
			  if(createForecastQuery.verifyPresent_PreviewReportButton()!= null) {
				  WebElement previewButton= driver.findElement(By.xpath(".//*[@id='form:comm11:previewCommunicationBtn:commandButtonId']"));
				  if(previewButton.isEnabled())
				  {
					  BaseAction.postFormData(driver, Properties.host, request, "POST", Properties.user, Properties.psw, param1, "binary").replaceAll("[^A-Za-z0-9]+", "");
					  res = BaseAction.postFormData(driver, Properties.host, request, "POST", Properties.user, Properties.psw, param2, "pdf").replaceAll("[^A-Za-z0-9]+", "");
					  //System.out.println(res);
				  test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - not clickable");  
				  }
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  createForecastQuery.click_CloseCTWindowButton();
			  
			  Thread.sleep(Properties.waitShort);
			  
			  action = "Verify generated letter";
			  if(res != null){
				  if(res.contains(Client.LastName))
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
			//Util.isUIblocked();
			throw e;
		}
	}
	
}
