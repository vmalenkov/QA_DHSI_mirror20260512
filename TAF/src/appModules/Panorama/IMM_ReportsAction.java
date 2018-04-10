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

public class IMM_ReportsAction extends BaseAction{	
	
	public static void RO10229(WebDriver driver,ExtentTest test,String accName,String userID,String clientID,String startDate,String endDate) throws Exception{
		String action = "";
		boolean isPass = true;
		
		try{
			  pageObjects.Panorama.IMM_Reports ro10229=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
			  
			  try
			  {
			  accName = accName.substring(accName.lastIndexOf("=") + 1);
			  } catch(IndexOutOfBoundsException e)
			  {
				  accName = null;
			  }
			  try
			  {
			  userID = userID.substring(userID.lastIndexOf("=") + 1);
			  }catch(IndexOutOfBoundsException e)
			  {
				  userID = null;
			  }
			  try
			  {
			  clientID = clientID.substring(clientID.lastIndexOf("=") + 1);
			  }catch(IndexOutOfBoundsException e)
			  {
				  clientID = null;
			  }
			  try
			  {
			  startDate = startDate.substring(startDate.lastIndexOf("=") + 1);
			  }catch(IndexOutOfBoundsException e)
			  {
				  startDate = null;
			  }
			  try
			  {
			  endDate = endDate.substring(endDate.lastIndexOf("=") + 1);
			  }catch(IndexOutOfBoundsException e)
			  {
				  endDate = null;
			  }
			  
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
			  
			  if(ro10229.verifyPresent_StandardReportsLabel()!= null) {
				  if(ro10229.verifyText_StandardReportsLabel(ro10229.defaultvalue_StandardReportsLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + ro10229.getText_StandardReportsLabel() 
					  				+ "] doesn't match expected [" + ro10229.defaultvalue_StandardReportsLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Click Immunization Standard reports folder";
			  if(ro10229.verifyPresent_ShowImmReportButton()!= null) {
				  ro10229.click_ShowImmReportButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Click ro10229";
			 // ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,400)");
			  if(ro10229.verifyPresent_RO10229Link()!= null) {
				  ro10229.click_RO10229Link();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  Date date = new Date();
			  DateFormat format = new SimpleDateFormat("yyyy/MM/dd");
			  String sDate = format.format(date).toString();
			  String[] temp = sDate.split("/");
			 
		/*	  action = "Enter date from";
			  if(ro10229.verifyPresent_DateFromYearTextBox()!= null) {
				  ro10229.fill_DateFromYearTextBox(temp[0], 100);
				  ro10229.fill_DateFromMonthTextBox(temp[1], 100);
				  ro10229.fill_DateFromDateTextBox(temp[2], 100);
				  ro10229.click_DateFromYearTextBox();
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }  */
			  
			  action = "Select PDF report output radio button";
			  if(ro10229.verifyPresent_PDFRadioButton()!= null) {
				  ro10229.select_PDFRadioButton();
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify Excel report output radio button";
			  if(ro10229.verifyPresent_ExcelRadioButton()!= null) {
				 test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify Exceldata report output radio button";
			  if(ro10229.verifyPresent_DataRadioButton()!= null) {
				 test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify Organization text box";
			  if(ro10229.verifyPresent_RO10229OrgTextBox()!= null) {
				 test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify Account Name text box";
			    if(ro10229.verifyPresent_RO10229AccNameTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  if(!accName.equals(null))
			  {
			    action = "Enter Account Name";
			    if(ro10229.verifyPresent_RO10229AccNameTextBox()!= null) {
				  ro10229.fill_RO10229AccNameTextBox(accName, 100);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			    action = "Verify User ID text box";
			    if(ro10229.verifyPresent_RO10229UserIDTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  if(!userID.equals(null))
			  {
			    action = "Enter User ID";
			    if(ro10229.verifyPresent_RO10229UserIDTextBox()!= null) {
				  ro10229.fill_RO10229UserIDTextBox(userID, 100);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			  action = "Verify Client ID text box";
			    if(ro10229.verifyPresent_RO10229ClientIDTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  if(!clientID.equals(null))
			  {
			    action = "Enter Client ID";
			    if(ro10229.verifyPresent_RO10229ClientIDTextBox()!= null) {
				  ro10229.fill_RO10229ClientIDTextBox(clientID, 100);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			  action = "Verify Start Date text box";
			    if(ro10229.verifyPresent_RO10229StartDateTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  if(!startDate.equals(null))
			  {
			    action = "Enter Start Date";
			    if(ro10229.verifyPresent_RO10229StartDateTextBox()!= null) {
				  ro10229.fill_RO10229StartDateTextBox(startDate, 100);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			  action = "Verify End Date text box";
			    if(ro10229.verifyPresent_RO10229EndDateTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  
			  if(!endDate.equals(null))
			  {
			    action = "Enter End date";
			    if(ro10229.verifyPresent_RO10229EndDateTextBox()!= null) {
				  ro10229.fill_RO10229EndDateTextBox(endDate, 100);
				  test.pass(action + " - entered");
			    }else {
			     test.fail(action + " - not present");
		        } 
			  }
			  
			    action = "Verify Available business context text box";
			    if(ro10229.verifyPresent_RO10229AvailableBussTextBox()!= null) {
				   test.pass(action + " - verified");
			    }else {
			     test.fail(action + " - not present");
		        } 
			    
			    action = "Verify Selected business context text box";
			    if(ro10229.verifyPresent_RO10229selectedBussTextBox()!= null) {
				   test.pass(action + " - verified");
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
			  /*	  String buildReuest = ((JavascriptExecutor)driver).executeScript("var kvpairs = [];" + 
                "var form = document.getElementById('form:promptlistfilterpanel_content');" + 
                "for ( var i = 0; i < form.querySelectorAll('input[id^=\"form\"]').length; i++ ) {" + 
                "var e = form.querySelectorAll('input[id^=\"form\"]')[i];" + 
                "kvpairs.push(encodeURIComponent(e.name) + \"=\" + encodeURIComponent(e.value));" + 
                "}" + 
                "var queryString = kvpairs.join(\"&\");" +
                "return queryString;").toString();
System.out.println("buildReuest1:" + buildReuest);
String viewState = buildReuest.substring(buildReuest.indexOf("ViewState=")+10,buildReuest.length());
System.out.println("viewState:" + viewState); */
//String request = "/ReportingLaunch/prepareReportAction.do?" + buildReuest + "Generate%20Report";

/*	  String buildReuest = ((JavascriptExecutor)driver).executeScript("var kvpairs = [];" + 
"var form = document.getElementById('displayreport');" + 
"for ( var i = 0; i < form.elements.length; i++ ) {" + 
"var e = form.elements[i];" + 
"kvpairs.push(encodeURIComponent(e.name) + \"=\" + encodeURIComponent(e.value));" + 
"}" + 
"var queryString = kvpairs.join(\"&\");" +
"return queryString;").toString(); */
//System.out.println("buildReuest2:" + buildReuest);
//String param = buildReuest;
			  String res = "";
			  action = "Verify Generate button";
			  if(ro10229.verifyPresent_GenerateReportButton()!= null) {
				  //WebElement generateButton= driver.findElement(By.xpath(".//*[@id='prepareReportAction']/table[2]/tbody/tr[2]/td/table/tbody/tr/td[1]/input"));
				  WebElement generateButton = ro10229.getElement_GenerateReportButton();
				  if(generateButton.isEnabled())
				  {
				  res = BaseAction.readReport(driver, Properties.host, request, "POST", Properties.user, Properties.psw, null, "pdf").replaceAll("[^A-Za-z0-9]+", "");
				  System.out.println(res);
				  test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - not clickable");  
				  }
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  action = "Verify RO10229 generated successfully";
			  if(res != null){
				  if(res.contains("Timestamp"))
				  {
				  test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - Timestamp is not in report text");  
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
