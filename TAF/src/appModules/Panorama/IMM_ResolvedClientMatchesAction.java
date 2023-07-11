package appModules.Panorama;

import java.awt.RenderingHints.Key;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.ElementNotVisibleException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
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
import utility.Properties;
import utility.Util;

public class IMM_ResolvedClientMatchesAction extends BaseAction{	

	public static void ResolvedClientMatches(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			  pageObjects.Panorama.IMM_ClientMerge resolvedClient=(pageObjects.Panorama.IMM_ClientMerge)BasePage.getWebPage(pageObjects.Panorama.IMM_ClientMerge.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  action = "Navigate to Resolved Client Matches Page";
			  //iMMPage.click_ClientWarningsLink();
			  try {
			       iMMPage.click_ResolvedClientMatchesLink(properties);
			  } catch (ElementNotVisibleException e1)
			  {
				  iMMPage.click_ClientLink(properties);
				  Thread.sleep(properties.waitShort);
				  iMMPage.click_ResolvedClientMatchesLink(properties);
			  } catch (NoSuchElementException e1)
			  { 
				  try {
				  iMMPage258.click_ResolvedClientMatchesLink(properties);
				  } catch (ElementNotVisibleException e2)
				  {
					  iMMPage258.click_ClientLink(properties);
					  Thread.sleep(properties.waitShort);
					  iMMPage258.click_ResolvedClientMatchesLink(properties);
				  }
				  catch (ElementNotInteractableException e2)
				  {
					  iMMPage258.click_ClientLink(properties);
					  Thread.sleep(properties.waitShort);
					  iMMPage258.click_ResolvedClientMatchesLink(properties);
				  }
			  }
			  
			  if(Util.isAlertPresent(driver)){
		            System.out.println(Util.isAlertPresent(driver));
		            properties.driver.switchTo().alert().accept();
		            Thread.sleep(properties.waitLong * 2);
		        }
			  
			  if(resolvedClient.verifyPresent_ResolvedClientLabel(driver, properties)!= null) {
				  if(resolvedClient.verifyText_ResolvedClientLabel(resolvedClient.defaultvalue_ResolvedClientLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + resolvedClient.getText_ResolvedClientLabel() 
					  				+ "] doesn't match expected [" + resolvedClient.defaultvalue_ResolvedClientLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Verify Resolved Client Matches displays merged client";
			  if(resolvedClient.verifyPresent_ResolvedClientNameLabel(driver, properties)!= null){
				  if(resolvedClient.getText_ResolvedClientNameLabel().contains(Client.LastName))
				  {
				  test.pass(action + " - verified");
				  } else {
					  test.fail(action + " - client name [" + Client.LastName +"] is not in report");  
				  }
			  }else{
			      test.fail(action);
		      } 
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			//Util.isUIblocked();
			throw e;
		}
	}
	
}
