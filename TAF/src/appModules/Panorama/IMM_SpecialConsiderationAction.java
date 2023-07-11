package appModules.Panorama;

import java.time.Duration;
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
import utility.Properties;
import utility.Util;

public class IMM_SpecialConsiderationAction extends BaseAction{	

	public static void AddSpecialConsideration(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			  pageObjects.Panorama.IMM_SpConsideration spConsideration=(pageObjects.Panorama.IMM_SpConsideration)BasePage.getWebPage(pageObjects.Panorama.IMM_SpConsideration.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,300)");
			  action = "Navigate to Special Consideration Page";
			  try {
			       iMMPage.click_SpecialConsiderationsLink(properties);
			  } catch (ElementNotVisibleException e1)
			  {
				  iMMPage.click_ImmunizationsLink(properties);
				  Thread.sleep(properties.waitShort);
				  iMMPage.click_SpecialConsiderationsLink(properties);
			  } catch (NoSuchElementException e1)
			  { 
				  try {
				  iMMPage258.click_SpecialConsiderationsLink(properties);
				  } catch (ElementNotVisibleException e2)
				  {
					  iMMPage258.click_ImmunizationsLink(properties);
					  Thread.sleep(properties.waitShort);
					  iMMPage258.click_SpecialConsiderationsLink(properties);
				  }
			  }
			  
			  if(Util.isAlertPresent(driver)){
		            System.out.println(Util.isAlertPresent(driver));
		            properties.driver.switchTo().alert().accept();
		            Thread.sleep(properties.waitLong * 2);
		        }
			  
			  if(spConsideration.verifyPresent_SpConsiderationsLabel(driver, properties)!= null) {
				  if(spConsideration.verifyText_SpConsiderationsLabel(spConsideration.defaultvalue_SpConsiderationsLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + spConsideration.getText_SpConsiderationsLabel() 
					  				+ "] doesn't match expected [" + spConsideration.defaultvalue_SpConsiderationsLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Click Add Special Consideration";
			  if(spConsideration.verifyPresent_AddButton(driver, properties)!= null) {
				  	  spConsideration.click_AddButton(properties);
					  test.pass(action + " - Clicked");
				}else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Verify Special Consideration window";
			  if(spConsideration.verifyPresent_AddSpConsWindowLabel(driver, properties)!= null) {
				  if(spConsideration.verifyText_AddSpConsWindowLabel(spConsideration.defaultvalue_AddSpConsWindowLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + spConsideration.getText_AddSpConsWindowLabel() 
					  				+ "] doesn't match expected [" + spConsideration.defaultvalue_AddSpConsWindowLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Click Reason";
			  if(spConsideration.verifyPresent_ReasonButton(driver, properties)!= null) {
				  spConsideration.click_ReasonButton(properties);
				  test.pass(action + " - Clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  //Thread.sleep(Properties.waitShort);
			  
			  action = "Select Reason";
			  if(spConsideration.verifyPresent_ReasonLabel(driver, properties)!= null) {
				  spConsideration.waitForDisabledElement(driver, spConsideration.getElement_ReasonLabel(driver, properties), properties);
				  spConsideration.click_ReasonLabel(properties);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  //Thread.sleep(Properties.waitShort);
			  action = "Click Antigen";
			  if(spConsideration.verifyPresent_AntigenButton(driver, properties)!= null) {
				  spConsideration.waitForDisabledElement(driver, spConsideration.getElement_AntigenButton(driver, properties), properties);
				  spConsideration.click_AntigenButton(properties);
				  test.pass(action + " - Clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Select Antigen";
			  if(spConsideration.verifyPresent_AntigenLabel(driver, properties)!= null) {
				  spConsideration.waitForDisabledElement(driver, spConsideration.getElement_AntigenLabel(driver, properties), properties);
				  spConsideration.click_AntigenLabel(properties);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Enter Comment";
			  if(spConsideration.verifyPresent_CommentTextBox(driver, properties)!= null) {
				  spConsideration.fill_CommentTextBox("Privacy Disclaimer: Access to the System is governed and restricted by organizational privacy and protection policies. Privacy Legislation applies to all use and/or disclosure of health information.",100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Click Apply Special Consideration";
			  if(spConsideration.verifyPresent_ApplyButton(driver, properties)!= null) {
				  spConsideration.click_ApplyButton(properties);
				  test.pass(action + " - Clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  Thread.sleep(properties.waitShort);
			  
			  action = "Verify Special Consideration added";
			  if(spConsideration.verifyPresent_SelectRadioButton(driver, properties)!= null) {
				  test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Click Save Special Consideration";
			  if(spConsideration.verifyPresent_SaveButton(driver, properties)!= null) {
				  spConsideration.click_SaveButton(properties);
				  test.pass(action + " - Clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  Thread.sleep(properties.waitShort);
			  
			  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60)); 
			  WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//*[@id='infoMessage_container']/div/div/div[2]/span")));
			  
			  action = "Verify Special Consideration saved successfully";
			  if(spConsideration.verifyPresent_SpConsiderationsSavedLabel(driver, properties)!= null) {
				  if(spConsideration.verifyText_SpConsiderationsSavedLabel(spConsideration.defaultvalue_SpConsiderationsSavedLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + spConsideration.getText_SpConsiderationsSavedLabel() 
					  				+ "] doesn't match expected [" + spConsideration.defaultvalue_SpConsiderationsSavedLabel() + "]");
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
