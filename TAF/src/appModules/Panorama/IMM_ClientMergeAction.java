package appModules.Panorama;

import java.awt.RenderingHints.Key;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotVisibleException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import pageObjects.Panorama.IMMPage;
import utility.Properties;
import utility.Util;

public class IMM_ClientMergeAction extends BaseAction{	

	public static void ClientMerge(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		String destClientID = "";
		String mergeClientID = "";
		String reportID = "";
		try{
			  pageObjects.Panorama.IMM_ClientMerge clientMerge=(pageObjects.Panorama.IMM_ClientMerge)BasePage.getWebPage(pageObjects.Panorama.IMM_ClientMerge.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
			  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60)); 
			  action = "Navigate to clientMerge Page";
			  //iMMPage.click_ClientclientMergeLink();
			  try {
			       iMMPage.click_ClientMergeLink(properties);
			  } catch (ElementNotVisibleException e1)
			  {
				  iMMPage.click_ClientLink(properties);
				  Thread.sleep(properties.waitShort);
				  iMMPage.click_ClientMergeLink(properties);
			  } catch (NoSuchElementException e1)
			  { 
				  try {
				  iMMPage258.click_ClientMergeLink(properties);
				  } catch (ElementNotVisibleException e2)
				  {
					  iMMPage258.click_ClientLink(properties);
					  Thread.sleep(properties.waitShort);
					  iMMPage258.click_ClientMergeLink(properties);
				  }
			  }
			  
			  if(Util.isAlertPresent(driver)){
		            System.out.println(Util.isAlertPresent(driver));
		            driver.switchTo().alert().accept();
		            Thread.sleep(properties.waitLong * 2);
		        }
			  
			  if(clientMerge.verifyPresent_ClientMergeLabel(driver, properties)!= null) {
				  if(clientMerge.getText_ClientMergeLabel().contains(clientMerge.defaultvalue_ClientMergeLabel()));
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Select potential match";
			  if(clientMerge.verifyPresent_PotentialMatchLabel(driver, properties)!= null) {
				  String potentialMatches = clientMerge.getText_PotentialMatchLabel().toString();
				  if(!potentialMatches.equals('0'))
				  clientMerge.select_SelectMatchRadioButton(properties);
					  test.pass(action + " - Selected");
				}else {
				  test.fail(action + " - not present");
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Click Compare Demographics button";
			  if(clientMerge.verifyPresent_CompareDemoButton(driver, properties)!= null) {
				  //clientMerge.waitForDisabledElement(driver, clientMerge.getElement_CompareDemoButton(driver, properties), properties);
				 clientMerge.click_CompareDemoButton(properties);
					  test.pass(action + " - clicked");
				}else {
				  test.fail(action + " - not present");
			  }
			  
			  //Thread.sleep(Properties.waitLong * 2);
			  wait.until(ExpectedConditions.elementToBeClickable(clientMerge.getElement_CompareDemoLabel(driver, properties)));
			  
			  action = "Verify Compare Demographics page loaded";
			  if(clientMerge.verifyPresent_CompareDemoLabel(driver, properties)!= null) {
				  if(clientMerge.getText_CompareDemoLabel().contains(clientMerge.defaultvalue_CompareDemoLabel()));
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Copy destination client ID";
			  if(clientMerge.verifyPresent_DestClientIDLabel(driver, properties)!= null) {
				  destClientID = clientMerge.getText_DestClientIDLabel();
				  test.pass(action + " - copied " + destClientID);
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Copy merging client ID";
			  if(clientMerge.verifyPresent_MergeClientIDLabel(driver, properties)!= null) {
				  mergeClientID = clientMerge.getText_MergeClientIDLabel();
				  test.pass(action + " - copied " + mergeClientID);
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Select Pre-Merge report to view for destination client";
			  if(clientMerge.verifyPresent_PreMergeReportDesDropDown(driver, properties)!= null) {
				  clientMerge.select_PreMergeReportDesDropDown("RO7200-Pre-Merge Report", properties);
				  reportID = clientMerge.getElement_PreMergeReportDesLabel(driver, properties).getAttribute("value");
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  //System.out.println(reportID);
			  //String request = "/ClientIndicesWeb/BinaryOutputServlet?PRE_MERGE_REPORT_ID=59546&CLIENT_ID=" + destClientID;
			  String request = "/ClientIndicesWeb/BinaryOutputServlet?PRE_MERGE_REPORT_ID=" + reportID + "&CLIENT_ID=" + destClientID;
			  String res = "";
			  
			  action = "Verify View Pre-Merge report button destination client";
			  if(clientMerge.verifyPresent_ViewPreMergeReportDesButton(driver, properties)!= null) {
				  wait.until(ExpectedConditions.elementToBeClickable(clientMerge.getElement_ViewPreMergeReportDesButton(driver, properties)));
				  res = BaseAction.readReport(driver, properties.host, request, "GET", properties.user, properties.psw, null, "pdf").replaceAll("[^A-Za-z0-9]+", "");
				  //System.out.println(res);
				  
				  test.pass(action + " - Verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify Pre-Merge report for destination client generated successfully";
			  if(res != null){
				  if(res.contains(destClientID))
				  {
				  test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - destination client id [" + destClientID +"] is not in the report");  
				  }
			  }else{
			      test.fail(action + " - report not generated");
		      }
			  
			  action = "Select Pre-Merge report to view for merging client";
			  if(clientMerge.verifyPresent_PreMergeReportMergDropDown(driver, properties)!= null) {
				  clientMerge.select_PreMergeReportMergDropDown("RO7200-Pre-Merge Report", properties);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  //request = "/ClientIndicesWeb/BinaryOutputServlet?PRE_MERGE_REPORT_ID=59546&CLIENT_ID=" + mergeClientID;
			  request = "/ClientIndicesWeb/BinaryOutputServlet?PRE_MERGE_REPORT_ID=" + reportID + "&CLIENT_ID=" + mergeClientID;
			  action = "Verify View Pre-Merge report button merging client";
			  if(clientMerge.verifyPresent_ViewPreMergeReportMergButton(driver, properties)!= null) {
				  wait.until(ExpectedConditions.elementToBeClickable(clientMerge.getElement_ViewPreMergeReportMergButton(driver, properties)));
				  res = BaseAction.readReport(driver, properties.host, request, "GET", properties.user, properties.psw, null, "pdf").replaceAll("[^A-Za-z0-9]+", "");
				  test.pass(action + " - Verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify Pre-Merge report for merging client generated successfully";
			  if(res != null){
				  if(res.contains(mergeClientID))
				  {
				  test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - destination client id [" + mergeClientID +"] is not in the report");  
				  }
			  }else{
			      test.fail(action + " - report not generated");
		      }
			  
			  action = "Enter comment";
			  if(clientMerge.verifyPresent_CommentTextBox(driver, properties)!= null) {
				  //WebElement element1 = driver.findElement(By.xpath(".//*[@id='pageForm_richTextEditor']"));
				  //wait.until(ExpectedConditions.elementToBeClickable(clientMerge.getElement_CommentTextBox(driver, properties)));
				  //Thread.sleep(properties.waitShort);
				  clientMerge.getElement_CommentTextBox(driver, properties).sendKeys("Test");
				  Thread.sleep(properties.waitShort);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  Thread.sleep(properties.waitLong);
			  
			  action = "Click Start Merge button";
			  if(clientMerge.verifyPresent_StartMergeButton(driver, properties)!= null) {
				 clientMerge.click_StartMergeButton(properties);
					  test.pass(action + " - clicked");
				}else {
				  test.fail(action + " - not present");
			  }
			  
			  Thread.sleep(properties.waitLong);
			  
			  action = "Verify merge started";
			  if(clientMerge.verifyPresent_MergeStartedLabel(driver, properties)!= null) {
				  if(clientMerge.getText_MergeStartedLabel().contains(clientMerge.defaultvalue_MergeStartedLabel()));
				  test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Select Pre-Merge report to attach for destination client";
			  if(clientMerge.verifyPresent_AttachPreMergeReportDesDropDown(driver, properties)!= null) {
				  clientMerge.select_AttachPreMergeReportDesDropDown("RO7200-Pre-Merge Report", properties);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  
			  action = "Click Attach Pre-Merge report button destination client and verify report attached";
			  if(clientMerge.verifyPresent_AttachPreMergeReportDesButton(driver, properties)!= null) {
				  clientMerge.click_AttachPreMergeReportDesButton(properties);
				  wait.until(ExpectedConditions.elementToBeClickable(clientMerge.getElement_PreMergeReportAttachedDesLabel(driver, properties)));
				  if(clientMerge.getText_PreMergeReportAttachedDesLabel().contains("successfully"))
				  test.pass(action + " - Verified");
				  else
				  {
					  test.fail(action + " - failed");  
				  }
			 }else {
			  test.fail(action + " - not present");
			 }
			  
			   action = "Select Pre-Merge report to attach for merging client";
			  if(clientMerge.verifyPresent_AttachPreMergeReportMergDropDown(driver, properties)!= null) {
				  clientMerge.select_AttachPreMergeReportMergDropDown("RO7200-Pre-Merge Report", properties);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			 // Thread.sleep(Properties.waitShort);
			  action = "Click Attach Pre-Merge report button merging client and verify report attached";
			  if(clientMerge.verifyPresent_AttachPreMergeReportMergButton(driver, properties)!= null) {
				  clientMerge.click_AttachPreMergeReportMergButton(properties);
				  wait.until(ExpectedConditions.elementToBeClickable(clientMerge.getElement_PreMergeReportAttachedMergLabel(driver, properties)));
				  if(clientMerge.getText_PreMergeReportAttachedMergLabel().contains("successfully"))
				  test.pass(action + " - Verified");
				  else
				  {
					  test.fail(action + " - failed");  
				  }
			 }else {
			  test.fail(action + " - not present");
		     }
			 
			  Thread.sleep(properties.waitLong);
			  
		  	  action = "Click Preview Merge button";
			  if(clientMerge.verifyPresent_PreviewMergeButton(driver, properties)!= null) {
				  clientMerge.click_PreviewMergeButton(properties);
				  test.pass(action + " - clicked");
			 } else {
			   test.fail(action + " - not present");
			 }
			  
			  Thread.sleep(properties.waitLong * 2);
			  
			  action = "Verify preview merge destination page loaded";
			  if(clientMerge.verifyPresent_PreviewDestinationClientLabel(driver, properties)!= null) {
				  if(clientMerge.getText_PreviewDestinationClientLabel().contains(clientMerge.defaultvalue_PreviewDestinationClientLabel()));
				  test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  Thread.sleep(properties.waitLong * 2);
			  
			  action = "Click Submit Merge button";
			  if(clientMerge.verifyPresent_SubmitMergeButton(driver, properties)!= null) {
				  clientMerge.click_SubmitMergeButton(properties);
				  if(Util.isAlertPresent(driver)){
			            driver.switchTo().alert().accept();
			      }
				  test.pass(action + " - clicked");
			 } else {
			   test.fail(action + " - not present");
			 }
			  
			  Thread.sleep(properties.waitLong);
			  action = "Verify merge submitted";
			  if(clientMerge.verifyPresent_MergeSubmittedLabel(driver, properties)!= null) {
				  if(clientMerge.getText_MergeSubmittedLabel().contains(clientMerge.defaultvalue_MergeSubmittedLabel()));
				  test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Click Complete Merge button";
			  if(clientMerge.verifyPresent_CompleteMergeButton(driver, properties)!= null) {
				  clientMerge.click_CompleteMergeButton(properties);
				  test.pass(action + " - clicked");
			 } else {
			   test.fail(action + " - not present");
			 }
			  
			  Thread.sleep(properties.waitLong*2);
			  
			  action = "Verify merge completed";
			  if(clientMerge.verifyPresent_MergeCompletedLabel(driver, properties)!= null) {
				  if(clientMerge.getText_MergeCompletedLabel().contains(clientMerge.defaultvalue_MergeCompletedLabel()));
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }  
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			//Util.isUIblocked();
			throw e;
		}
	}
	
}
