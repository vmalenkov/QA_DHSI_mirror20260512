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

public class IMM_SubjectSummaryAction extends BaseAction{	

	public static void SubjectSummary(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			  pageObjects.Panorama.IMM_SubjectSummary subjectSummary=(pageObjects.Panorama.IMM_SubjectSummary)BasePage.getWebPage(pageObjects.Panorama.IMM_SubjectSummary.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
			  
			  action = "Navigate to Subject Summary Page";
			  try {
				  iMMPage.click_SubjectSummaryLink(properties);
			  } catch (ElementNotVisibleException e1)
			  {
				  iMMPage.click_ImmunizationsLink(properties);
				  Thread.sleep(properties.waitShort);
				  iMMPage.click_SubjectSummaryLink(properties);
			  } catch (NoSuchElementException e1)
			  { 
				  try {
				  iMMPage258.click_SubjectSummaryLink(properties);
				  } catch (ElementNotVisibleException e2)
				  {
					  iMMPage258.click_ImmunizationsLink(properties);
					  Thread.sleep(properties.waitShort);
					  iMMPage258.click_SubjectSummaryLink(properties);
				  }catch (ElementNotInteractableException e2)
				  {
					  iMMPage258.click_ImmunizationsLink(properties);
					  Thread.sleep(properties.waitShort);
					  iMMPage258.click_SubjectSummaryLink(properties);
				  }
			  }catch (ElementNotInteractableException e2)
			  {
				  iMMPage.click_ImmunizationsLink(properties);
				  Thread.sleep(properties.waitShort);
				  iMMPage.click_SubjectSummaryLink(properties);
			  }
			  
			  if(Util.isAlertPresent(driver)){
		            System.out.println(Util.isAlertPresent(driver));
		            properties.driver.switchTo().alert().accept();
		            Thread.sleep(properties.waitLong * 2);
		        }
			  			  
			  if(subjectSummary.verifyPresent_SubjectSummaryLabel(driver, properties)!= null) {
				  if(subjectSummary.verifyText_SubjectSummaryLabel(subjectSummary.defaultvalue_SubjectSummaryLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + subjectSummary.getText_SubjectSummaryLabel() 
					  				+ "] doesn't match expected [" + subjectSummary.defaultvalue_SubjectSummaryLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Verify immunization encounter presence";
			  if(subjectSummary.verifyPresent_EncounterTotalLabel(driver, properties)!= null) {
				  test.pass(action + " - verified");
				}else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Click encounter date";
			  if(subjectSummary.verifyPresent_DateLink(driver, properties)!= null) {
				  subjectSummary.click_DateLink(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify encounter details page displays";
			  if(subjectSummary.verifyPresent_EncounterDetailsLabel(driver, properties)!= null) {
				  if(subjectSummary.verifyText_EncounterDetailsLabel(subjectSummary.defaultvalue_EncounterDetailsLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + subjectSummary.getText_EncounterDetailsLabel() 
					  				+ "] doesn't match expected [" + subjectSummary.defaultvalue_EncounterDetailsLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			   action = "Verify immunization link presence";
			   if(subjectSummary.verifyPresent_ImmunizationLink(driver, properties)!= null) {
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
