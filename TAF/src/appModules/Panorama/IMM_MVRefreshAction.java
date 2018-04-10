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

public class IMM_MVRefreshAction extends BaseAction{	

	public static void MVRefresh(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		
		try{
			  pageObjects.Panorama.IMM_RO7090B ro7090b=(pageObjects.Panorama.IMM_RO7090B)BasePage.getWebPage(pageObjects.Panorama.IMM_RO7090B.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
			  
			  action = "Navigate to Standard Reports Page";
			  //driver.findElement(By.xpath(".//*[@id='7']")).click();
			  //driver.findElement(By.xpath(".//*[@id='7_1']")).click();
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
			  
			  if(ro7090b.verifyPresent_StandardReportsLabel()!= null) {
				  if(ro7090b.verifyText_StandardReportsLabel(ro7090b.defaultvalue_StandardReportsLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + ro7090b.getText_StandardReportsLabel() 
					  				+ "] doesn't match expected [" + ro7090b.defaultvalue_StandardReportsLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Click Immunization Standard reports folder";
			  if(ro7090b.verifyPresent_ShowImmReportButton()!= null) {
				  ro7090b.click_ShowImmReportButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Click RO7090B";
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,400)");
			  if(ro7090b.verifyPresent_RO7090BLink()!= null) {
				  ro7090b.click_RO7090BLink();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  Date date = new Date();
			  DateFormat format = new SimpleDateFormat("yyyy/MM/dd");
			  String sDate = format.format(date).toString();
			  String[] temp = sDate.split("/");
			 
		/*	  action = "Enter date from";
			  if(ro7090b.verifyPresent_DateFromYearTextBox()!= null) {
				  ro7090b.fill_DateFromYearTextBox(temp[0], 100);
				  ro7090b.fill_DateFromMonthTextBox(temp[1], 100);
				  ro7090b.fill_DateFromDateTextBox(temp[2], 100);
				  ro7090b.click_DateFromYearTextBox();
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }  */
			  
			  action = "Select report output radio button";
			  if(ro7090b.verifyPresent_ReportOutputRadioButton()!= null) {
				  ro7090b.select_ReportOutputRadioButton();
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Enter date from";
			  if(ro7090b.verifyPresent_DateFromTextBox()!= null) {
				  ro7090b.fill_DateFromTextBox(sDate, 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  Thread.sleep(Properties.waitShort);
			  action = "Enter date to";
			  if(ro7090b.verifyPresent_DateToTextBox()!= null) {
				  ro7090b.fill_DateToTextBox(sDate, 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  String buildReuest = ((JavascriptExecutor)driver).executeScript("var kvpairs = [];" + 
			  		                                     "var form = document.getElementById('displayreport');" + 
			  		                                     "for ( var i = 0; i < form.elements.length; i++ ) {" + 
			  		                                     "var e = form.elements[i];" + 
			  		                                     "kvpairs.push(encodeURIComponent(e.name) + \"=\" + encodeURIComponent(e.value));" + 
			  		                                     "}" + 
			  		                                     "var queryString = kvpairs.join(\"&\");" +
			  		                                     "return queryString;").toString();
			  buildReuest = buildReuest.substring(0,buildReuest.indexOf("Generate%20Report"));
			  System.out.println("buildReuest:" + buildReuest);
			  String request = "/ReportingLaunch/prepareReportAction.do?" + buildReuest + "Generate%20Report";
			  // setup the request
		/*	  Set<org.openqa.selenium.Cookie> cookies = driver.manage().getCookies();
			  String cookieString = "";

			  for (org.openqa.selenium.Cookie cookie : cookies) {
			      cookieString += cookie.getName() + "=" + cookie.getValue() + ";";
			  }
			  javax.net.ssl.HttpsURLConnection.setDefaultHostnameVerifier(
					    new javax.net.ssl.HostnameVerifier(){
					 
					        public boolean verify(String hostname,
					                javax.net.ssl.SSLSession sslSession) {
					            //if (hostname.equals("10.69.18.20")) {
					            	 if (hostname.equals("10.69.10.58")) {
					                return true;
					            }
					            return false;
					        }
					    });
			  
			  //String request = "https://10.69.18.20/ReportingLaunch/prepareReportAction.do?popup=false&reportType=Excel&g1_from_Date+Administered+-+FromYear=2017&g1_from_Date+Administered+-+FromMonth=11&g1_from_Date+Administered+-+FromDay=7&g1_from_Date+Administered+-+From=" + temp[0] + "%2F" + temp[1] + "%2F" + temp[2] + "&End+Date+Administered+Year=2017&End+Date+Administered+Month=11&End+Date+Administered+Day=09&End+Date+Administered+="+ temp[0] + "%2F" + temp[1] + "%2F" + temp[2] + "&opt_efc_sdl=XXSupportSDL1&opt_efc_sdl_id=8600&reportID=85480&actionType=submit&cacheId=85480-cacheReport-1510238980615&actionButton=Generate+Report";
			  //String request = "https://10.69.10.58/ReportingLaunch/prepareReportAction.do?" + buildReuest + "Generate%20Report";
			  //System.out.println(request);
			  URL url = new URL(request);
			  HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			  String userPassword= "Amol.Kapadia@oneid.on.ca:training";
			  String encoding = new String(org.apache.commons.codec.binary.Base64.encodeBase64(org.apache.commons.codec.binary.StringUtils.getBytesUtf8(userPassword)));
			  //HttpURLConnection connection = (HttpURLConnection) driver.;
			  connection.addRequestProperty("Authorization","Basic "+encoding);
			  connection.addRequestProperty("Cookie", cookieString);
			  connection.setRequestMethod("POST");
			  
			  // get a response - maybe "success" or "true", XML or JSON etc.
			  InputStream inputStream = connection.getInputStream();
			  BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
			  String line;
			  StringBuffer response = new StringBuffer();
			  while ((line = bufferedReader.readLine()) != null) {
			      response.append(line);
			      response.append('\r');
			  }
			  bufferedReader.close();
			  String res = String.valueOf(response).replaceAll("[^A-Za-z0-9]+", "");
			  //System.out.println(response);
			  System.out.println(res);
			  */
			  String res = "";
			  action = "Verify Generate button";
			  if(ro7090b.verifyPresent_GenerateReportButton()!= null) {
				  //WebElement generateButton= driver.findElement(By.xpath(".//*[@id='prepareReportAction']/table[2]/tbody/tr[2]/td/table/tbody/tr/td[1]/input"));
				  WebElement generateButton = ro7090b.getElement_GenerateReportButton();
				  if(generateButton.isEnabled())
				  {
				  res = BaseAction.readReport(driver, Properties.host, request, "POST", Properties.user, Properties.psw, null, "binary").replaceAll("[^A-Za-z0-9]+", "");
				  System.out.println(res);
				  test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - not clickable");  
				  }
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  action = "Verify MV refreshed";
			  if(res != null){
				  if(res.contains(Client.LastName))
				  {
				  test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - not refreshed client name [" + Client.LastName +"] is not in report");  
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
