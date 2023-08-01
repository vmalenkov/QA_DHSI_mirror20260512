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

public class IMM_ClientRelationshipsAction extends BaseAction{	

	public static void AddClientRelationship(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			  pageObjects.Panorama.IMM_ClientRelationship clientRelationship=(pageObjects.Panorama.IMM_ClientRelationship)BasePage.getWebPage(pageObjects.Panorama.IMM_ClientRelationship.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  action = "Navigate to Client Relationships Page";
			  
			  try {
				  iMMPage.click_ClientRelationshipsLink(properties);
			  } catch (ElementNotVisibleException e1)
			  {
				  iMMPage.click_ClientLink(properties);
				  Thread.sleep(properties.waitShort);
				  iMMPage.click_ClientRelationshipsLink(properties);
			  } catch (NoSuchElementException e1)
			  { 
				  try {
				  iMMPage258.click_ClientRelationshipsLink(properties);
				  } catch (ElementNotVisibleException e2)
				  {
					  iMMPage258.click_ClientLink(properties);
					  Thread.sleep(properties.waitShort);
					  iMMPage258.click_ClientRelationshipsLink(properties);
				  }
			  }
			  
			  if(Util.isAlertPresent(driver)){
		            System.out.println(Util.isAlertPresent(driver));
		            properties.driver.switchTo().alert().accept();
		            Thread.sleep(properties.waitLong * 2);
		        }
			  
			  //Thread.sleep(Properties.waitShort);
			  if(clientRelationship.verifyPresent_ClientRelationshipsLabel(driver, properties)!= null) {
				  if(clientRelationship.verifyText_ClientRelationshipsLabel(clientRelationship.defaultvalue_ClientRelationshipsLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + clientRelationship.getText_ClientRelationshipsLabel() 
					  				+ "] doesn't match expected [" + clientRelationship.defaultvalue_ClientRelationshipsLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Click Add Relationships";
			  if(clientRelationship.verifyPresent_AddButton(driver, properties)!= null) {
				  	  clientRelationship.click_AddButton(properties);
					  test.pass(action + " - Clicked");
				}else {
				  test.fail(action + " - not present");
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Verify Add Relationships window";
			  if(clientRelationship.verifyPresent_AddRelationshipsLabel(driver, properties)!= null) {
				  if(clientRelationship.verifyText_AddRelationshipsLabel(clientRelationship.defaultvalue_AddRelationshipsLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + clientRelationship.getText_AddRelationshipsLabel() 
					  				+ "] doesn't match expected [" + clientRelationship.defaultvalue_AddRelationshipsLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Click Relationships To";
			  if(clientRelationship.verifyPresent_RelationshipToButton(driver, properties)!= null) {
				  clientRelationship.click_RelationshipToButton(properties);
				  test.pass(action + " - Clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Select Relationships To";
			  if(clientRelationship.verifyPresent_FatherLabel(driver, properties)!= null) {
				  clientRelationship.click_FatherLabel(properties);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Click Relationships From";
			  if(clientRelationship.verifyPresent_RelationshipFromButton(driver, properties)!= null) {
				  clientRelationship.click_RelationshipFromButton(properties);
				  test.pass(action + " - Clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			 // Thread.sleep(Properties.waitShort);
			  action = "Select Relationships From";
			  if(clientRelationship.verifyPresent_ChildLabel(driver, properties)!= null) {
				  clientRelationship.click_ChildLabel(properties);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Enter Effective From date";
			  if(clientRelationship.verifyPresent_EffectiveFromTextBox(driver, properties)!= null) {
				  clientRelationship.fill_EffectiveFromTextBox(Client.DOB_YYYYMMDD, 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Select Add non index radio button";
			  if(clientRelationship.verifyPresent_AddNonIndexRadioButton(driver, properties)!= null) {
				  clientRelationship.select_AddNonIndexRadioButton(properties);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Enter last name";
			  if(clientRelationship.verifyPresent_LastNameTextBox(driver, properties)!= null) {
				  clientRelationship.fill_LastNameTextBox(Client.LastName + "Dad",100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Enter first name";
			  if(clientRelationship.verifyPresent_FirstNameTextBox(driver, properties)!= null) {
				  clientRelationship.fill_FirstNameTextBox(Client.FirstName + "Dad",100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  //clientRelationship.click_LastNameTextBox();
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
			 // Thread.sleep(properties.waitLong);
			  action = "Click Apply Relationships";
			  if(clientRelationship.verifyPresent_ApplyButton(driver, properties)!= null) {
				  clientRelationship.click_ApplyButton(properties);
				  test.pass(action + " - Clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  Thread.sleep(properties.waitShort);
			  action = "Verify Relationships added";
			  if(clientRelationship.verifyPresent_SelectRadioButton(driver, properties)!= null) {
				  test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			 //Thread.sleep(Properties.waitLong * 2);
			  
			  action = "Click Save Relationships";
			  clientRelationship.waitForDisabledElement(driver, clientRelationship.getElement_SaveButton(driver, properties), properties);
			  if(clientRelationship.verifyPresent_SaveButton(driver, properties)!= null) {
				  clientRelationship.click_SaveButton(properties);
				  test.pass(action + " - Clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60)); 
			  WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//*[@id='infoMessage_container']/div/div/div[2]/span")));
			  
			  action = "Verify Relationships saved successfully";
			  if(clientRelationship.verifyPresent_RelationshipSavedLabel(driver, properties)!= null) {
				  if(clientRelationship.verifyText_RelationshipSavedLabel(clientRelationship.defaultvalue_RelationshipSavedLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + clientRelationship.getText_RelationshipSavedLabel() 
					  				+ "] doesn't match expected [" + clientRelationship.defaultvalue_RelationshipSavedLabel() + "]");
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
