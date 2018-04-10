package appModules.Panorama;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
import utility.Properties;
import utility.Util;

public class IMM_MVRefreshAction2 extends BaseAction{	

	public static void MVRefresh(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		
		try{
			  pageObjects.Panorama.IMM_RO7090B ro7090b=PageFactory.initElements(driver, pageObjects.Panorama.IMM_RO7090B.class);
			  pageObjects.Panorama.IMMPage iMMPage=PageFactory.initElements(driver, pageObjects.Panorama.IMMPage.class);
			  pageObjects.Panorama.IMMPage258 iMMPage258=PageFactory.initElements(driver, pageObjects.Panorama.IMMPage258.class);
			  Util.initResultSwitch(true);
			  
			  action = "Navigate to Standard Reports Page";
			  driver.findElement(By.xpath(".//*[@id='searchForm:lastNameInput']")).sendKeys("xxSupportONBaravik");
			  driver.findElement(By.xpath(".//*[@id='searchForm:firstNameInput']")).sendKeys("xxSupportDenny");
			  
		/*	  try {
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
			  } */
			  
			 
			  
			  action = "Click Search";
			  driver.findElement(By.xpath(".//*[@id='searchForm:searchButton']")).click();
			  Thread.sleep(Properties.waitLong);
			  driver.findElement(By.xpath(".//*[@id='searchForm:clientResults:clientBasicSearchResultTable:0:selection']")).click();
			  Thread.sleep(Properties.waitLong);
			  driver.findElement(By.xpath(".//*[@id='searchForm:clientResults:setInContext']")).click();
			  Thread.sleep(Properties.waitLong);
			  driver.findElement(By.xpath(".//*[@id='1_8']")).click();
			  Thread.sleep(Properties.waitShort);
			  driver.findElement(By.xpath(".//*[@id='potentialMatchesForClientForm:potentialMatchesTable:0:selection:0']")).click();
			  Thread.sleep(Properties.waitShort);
			  driver.findElement(By.xpath(".//*[@id='potentialMatchesForClientForm:compareDemographicsButton']")).click();
			  driver.findElement(By.xpath(".//*[@id='compareMatchingClientDemographicsForm:selectedPreMergeReport1']")).click();
			  Thread.sleep(Properties.waitShort);
			  driver.findElement(By.xpath(".//*[@id='compareMatchingClientDemographicsForm:selectedPreMergeReport1']/option[2]")).click();
			  Thread.sleep(Properties.waitShort);
			  driver.findElement(By.xpath(".//*[@id='compareMatchingClientDemographicsForm:offLineCommentPanel']/table/tbody/tr[1]/td[2]")).click();
		/*	  if(ro7090b.verifyPresent_RO7090BLink()!= null) {
				  ro7090b.click_RO7090BLink();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     } */
			  
			  Date date = new Date();
			  DateFormat format = new SimpleDateFormat("yyyy/MM/dd");
			  String sDate = format.format(date).toString();
			  String[] temp = sDate.split("/");
			 
			  
			  
			String buildRequest = ((JavascriptExecutor)driver).executeScript("var kvpairs = [];" + 
			  		                                     "var form = document.getElementById('compareMatchingClientDemographicsForm');" + 
			  		                                     "for ( var i = 0; i < form.elements.length; i++ ) {" + 
			  		                                     "var e = form.elements[i];" + 
			  		                                     "if(e.type == 'hidden' || e.type !== 'submit') {" +
			  		                                     "kvpairs.push(encodeURIComponent(e.name) + \"=\" + encodeURIComponent(e.value));" + 
			  		                                     "} }" + 
			  		                                     "var queryString = kvpairs.join(\"&\");" +
			  		                                     "return queryString;").toString();
			 // String buildReuest = ((JavascriptExecutor)driver).executeScript("https://10.69.10.58/ClientIndicesWeb/global/js/globalJavaScript.js/pts_populateNamesAndValues();").toString();
			//  buildReuest = buildReuest.substring(0,buildReuest.indexOf("View%20Report"));
			  System.out.println("buildReuest=" + buildRequest);
			  buildRequest = "compareMatchingClientDemographicsForm=compareMatchingClientDemographicsForm&compareMatchingClientDemographicsForm%3Apts_formDirty=1&compareMatchingClientDemographicsForm%3AcmcdbConsentOverrideReason=1327365&compareMatchingClientDemographicsForm%3AcmcdbConsentComment=&compareMatchingClientDemographicsForm%3AselectedPreMergeReport1=3373&compareMatchingClientDemographicsForm%3AselectedPreMergeReport2=0&compareMatchingClientDemographicsForm%3AonlineCommentTextArea=&javax.faces.ViewState=j_id10%3Aj_id13" + "&compareMatchingClientDemographicsForm%3AdestinationClientReportButton=View%20Report";
			  byte[] postDataBytes = buildRequest.toString().getBytes("UTF-8");
			String request = "https://10.69.10.58/ClientIndicesWeb/pages/client/merge/compareDemographics.faces";
			//String request = "https://10.69.10.58/ClientIndicesWeb/BinaryOutputServlet?PRE_MERGE_REPORT_ID=3373&CLIENT_ID=1000113091";
			Set<org.openqa.selenium.Cookie> cookies = driver.manage().getCookies();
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
			  connection.addRequestProperty("Referer", "https://10.69.10.58/ClientIndicesWeb/pages/client/merge/clientMerge.faces");
			  connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
			  connection.setRequestMethod("POST");
			  connection.setDoOutput(true);
			  //connection.getOutputStream().write(postDataBytes);
			  OutputStreamWriter writer = new OutputStreamWriter(connection.getOutputStream());
			  writer.write(buildRequest);
			  writer.flush();
			  // get a response - maybe "success" or "true", XML or JSON etc.
			  Map<String, List<String>> headers = new HashMap<String, List<String>>();
			  headers = connection.getHeaderFields();
			  System.out.println(headers.get("Location"));
		/*	  BufferedReader bufferedReader = new BufferedReader(new InputStreamReader((InputStream) headers));
			  String line;
			  StringBuffer response = new StringBuffer();
			  while ((line = bufferedReader.readLine()) != null) {
			      response.append(line);
			      response.append('\r');
			  } 
			  bufferedReader.close(); */
			  //String res = String.valueOf(response).replaceAll("[^A-Za-z0-9]+", "");
			 //System.out.println(response);
			 // System.out.println("res=" + res); 
			 // String res = "";
			//  res = BaseAction.readReport(driver, Properties.host, request, "POST", Properties.user, Properties.psw, null, "binary").replaceAll("[^A-Za-z0-9]+", "");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
}
