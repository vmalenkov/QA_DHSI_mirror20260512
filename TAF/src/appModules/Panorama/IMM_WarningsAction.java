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

public class IMM_WarningsAction extends BaseAction{	

	public static void AddWarning(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			  pageObjects.Panorama.IMM_Warnings warnings=(pageObjects.Panorama.IMM_Warnings)BasePage.getWebPage(pageObjects.Panorama.IMM_Warnings.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  action = "Navigate to Warnings Page";
			  //iMMPage.click_ClientWarningsLink();
			  try {
			       iMMPage.click_ClientWarningsLink(properties);
			  } catch (ElementNotVisibleException e1)
			  {
				  iMMPage.click_ClientLink(properties);
				  Thread.sleep(properties.waitShort);
				  iMMPage.click_ClientWarningsLink(properties);
			  } catch (NoSuchElementException e1)
			  { 
				  try {
				  iMMPage258.click_ClientWarningsLink(properties);
				  } catch (ElementNotVisibleException e2)
				  {
					  iMMPage258.click_ClientLink(properties);
					  Thread.sleep(properties.waitShort);
					  iMMPage258.click_ClientWarningsLink(properties);
				  }
			  }
			  
			  if(Util.isAlertPresent(driver)){
		            System.out.println(Util.isAlertPresent(driver));
		            properties.driver.switchTo().alert().accept();
		            Thread.sleep(properties.waitLong * 2);
		        }
			  
			  if(warnings.verifyPresent_WarningsLabel(driver, properties)!= null) {
				  if(warnings.verifyText_WarningsLabel(warnings.defaultvalue_WarningsLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + warnings.getText_WarningsLabel() 
					  				+ "] doesn't match expected [" + warnings.defaultvalue_WarningsLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Click Add button";
			  if(warnings.verifyPresent_AddButton(driver, properties)!= null) {
				  warnings.click_AddButton(properties);
					  test.pass(action + " - Clicked");
				}else {
				  test.fail(action + " - not present");
			  }
			  
			  Thread.sleep(properties.waitShort);
			  action = "Verify Add warnings window title";
			  if(warnings.verifyPresent_AddWarningWindowLabel(driver, properties)!= null) {
				  if(warnings.verifyText_AddWarningWindowLabel(warnings.defaultvalue_AddWarningWindowLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + warnings.getText_AddWarningWindowLabel() 
					  				+ "] doesn't match expected [" + warnings.defaultvalue_AddWarningWindowLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  Thread.sleep(properties.waitShort);
			  action = "Enter Message";
			  if(warnings.verifyPresent_MessageTextBox(driver, properties)!= null) {
				  warnings.fill_MessageTextBox("Privacy Disclaimer: Access to the System is governed and restricted by organizational privacy and protection policies. Privacy Legislation applies to all use and/or disclosure of health information.", 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  Thread.sleep(properties.waitShort);
			  action = "Click Apply button";
			  if(warnings.verifyPresent_ApplyButton(driver, properties)!= null) {
				  warnings.click_ApplyButton(properties);
				  test.pass(action + " - Clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Verify Warning added";
			  if(warnings.verifyPresent_SelectRadioButton(driver, properties)!= null) {
				  test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			 
			  //Thread.sleep(Properties.waitShort);
		  	  action = "Click Save button";
			  if(warnings.verifyPresent_SaveButton(driver, properties)!= null) {
				  warnings.waitForDisabledElement(driver, warnings.getElement_SaveButton(driver, properties), properties);
				  warnings.click_SaveButton(properties);
				  test.pass(action + " - clicked");
			 } else {
			   test.fail(action + " - not present");
			 }
			  Thread.sleep(properties.waitShort);
			  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
			  WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//*[@id='infoMessage_container']/div/div/div[2]/span")));
			  
			  action = "Verify warning saved successfully";
			  if(warnings.verifyPresent_WarningSavedLabel(driver, properties)!= null) {
				  if(warnings.verifyText_WarningSavedLabel(warnings.defaultvalue_WarningSavedLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + warnings.getText_WarningSavedLabel() 
					  				+ "] doesn't match expected [" + warnings.defaultvalue_WarningSavedLabel() + "]");
				  }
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
