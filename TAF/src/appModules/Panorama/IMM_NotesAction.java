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

public class IMM_NotesAction extends BaseAction{	

	public static void AddNote(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			  pageObjects.Panorama.IMM_Notes notes=(pageObjects.Panorama.IMM_Notes)BasePage.getWebPage(pageObjects.Panorama.IMM_Notes.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  Util.initResultSwitch(true);
			  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
			  action = "Navigate to Clinical Notes Page";
			  iMMPage.click_NotesLink(properties);
			  if(notes.verifyPresent_NotesLabel(driver, properties)!= null) {
				  if(notes.verifyText_NotesLabel(notes.defaultvalue_NotesLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + notes.getText_NotesLabel() 
					  				+ "] doesn't match expected [" + notes.defaultvalue_NotesLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  if(Util.isAlertPresent(driver)){
		            System.out.println(Util.isAlertPresent(driver));
		            properties.driver.switchTo().alert().accept();
		            Thread.sleep(properties.waitLong * 2);
		        }
			  
			  action = "Click Author Note";
			  if(notes.verifyPresent_AuthorNoteButton(driver, properties)!= null) {
				  notes.click_AuthorNoteButton(properties);
					  test.pass(action + " - Clicked");
				}else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Verify Author notes page title";
			  if(notes.verifyPresent_AuthorNoteLabel(driver, properties)!= null) {
				  if(notes.verifyText_AuthorNoteLabel(notes.defaultvalue_AuthorNoteLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + notes.getText_AuthorNoteLabel() 
					  				+ "] doesn't match expected [" + notes.defaultvalue_AuthorNoteLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Enter subject";
			  if(notes.verifyPresent_SubjectTextBox(driver, properties)!= null) {
				  notes.fill_SubjectTextBox("Test", 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  Thread.sleep(properties.waitShort);
		  	  
		  action = "Enter note";
			  if(notes.verifyPresent_NoteTextBox(driver, properties)!= null) {
				  //WebElement element1 = driver.findElement(By.xpath(".//*[@id='pageForm_richTextEditor']"));
				  wait.until(ExpectedConditions.elementToBeClickable(notes.getElement_NoteTextBox(driver, properties)));
				  //Thread.sleep(Properties.waitLong);
				  notes.getElement_NoteTextBox(driver, properties).click();
				  notes.getElement_NoteTextBox(driver, properties).sendKeys("Privacy Disclaimer: Access to the System is governed and restricted by organizational privacy and protection policies. Privacy Legislation applies to all use and/or disclosure of health information.");
				  //Thread.sleep(Properties.waitLong);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }  
			 
			  action = "Click Note Complete button";
			  if(notes.verifyPresent_NoteCompleteButton(driver, properties)!= null) {
				  notes.click_NoteCompleteButton(properties);
				  test.pass(action + " - clicked");
			 } else {
			   test.fail(action + " - not present");
			 }
			  
			//WebDriverWait wait = new WebDriverWait(driver, 10); 
			//WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(".//*[@id='pageForm:validateButton']")));
			  Thread.sleep(properties.waitShort);  
			  
			  action = "Verify note saved successfully";
			  if(notes.verifyPresent_NoteSavedLabel(driver, properties)!= null) {
				  if(notes.verifyText_NoteSavedLabel(notes.defaultvalue_NoteSavedLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + notes.getText_NoteSavedLabel() 
					  				+ "] doesn't match expected [" + notes.defaultvalue_NoteSavedLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - verified");
			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
}
