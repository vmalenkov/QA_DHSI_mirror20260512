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

public class IMM_CohortAction extends BaseAction{	

	public static void Cohort(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			  pageObjects.Panorama.IMM_Cohort cohort=(pageObjects.Panorama.IMM_Cohort)BasePage.getWebPage(pageObjects.Panorama.IMM_Cohort.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  Util.initResultSwitch(true);
			  
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
			  action = "Navigate to search cohort Page";
			  try {
				  iMMPage.click_SearchCohortsLink(properties);
			  } catch (ElementNotVisibleException e1)
			  {
				  iMMPage.click_CohortLink(properties);
				  Thread.sleep(properties.waitShort);
				  iMMPage.click_SearchCohortsLink(properties);
			  } catch (ElementNotInteractableException e1)
			  {
				  iMMPage.click_CohortLink(properties);
				  Thread.sleep(properties.waitShort);
				  iMMPage.click_SearchCohortsLink(properties);
			  }
			  
			  if(Util.isAlertPresent(driver)){
		            System.out.println(Util.isAlertPresent(driver));
		            properties.driver.switchTo().alert().accept();
		            Thread.sleep(properties.waitLong * 2);
		        }
			  
			  if(cohort.verifyPresent_CohortLabel(driver, properties)!= null) {
				  if(cohort.verifyText_CohortLabel(cohort.defaultvalue_CohortLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + cohort.getText_CohortLabel() 
					  				+ "] doesn't match expected [" + cohort.defaultvalue_CohortLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Enter cohort ID";
			  if(cohort.verifyPresent_CohortIdTextBox(driver, properties)!= null) {
				  cohort.fill_CohortIdTextBox(IMM_MassImmsAction.cohortId, 100);
				  test.pass(action + " " + IMM_MassImmsAction.cohortId +" - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			 
		  	  action = "Click search button";
			  if(cohort.verifyPresent_SearchButton(driver, properties)!= null) {
				  cohort.click_SearchButton(properties);
				  test.pass(action + " - clicked");
			 } else {
			   test.fail(action + " - not present");
			 }
			  
			//WebDriverWait wait = new WebDriverWait(driver, 10); 
			//WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(".//*[@id='pageForm:validateButton']")));
			  Thread.sleep(properties.waitShort);  
			  
			  action = "Verify search result display";
			  if(cohort.verifyPresent_TotalLabel(driver, properties)!= null) {
				  if(cohort.verifyText_TotalLabel(cohort.defaultvalue_TotalLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + cohort.getText_TotalLabel() 
					  				+ "] doesn't match expected [" + cohort.defaultvalue_TotalLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not verified");
			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			//Util.isUIblocked();
			throw e;
		}
	}
	
}
