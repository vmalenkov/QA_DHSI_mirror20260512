package appModules.Panorama;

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

public class IMM_OccupationEducationAction extends BaseAction{	

	public static void AddClientOccuEdu(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			  pageObjects.Panorama.IMM_OccupationEdu occupationEducation=(pageObjects.Panorama.IMM_OccupationEdu)BasePage.getWebPage(pageObjects.Panorama.IMM_OccupationEdu.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  action = "Navigate to Occupation/Education Page";
			  
			  try {
				  iMMPage.click_OccupationEducationLink();
			  } catch (ElementNotVisibleException e1)
			  {
				  iMMPage.click_ClientLink();
				  Thread.sleep(Properties.waitShort);
				  iMMPage.click_OccupationEducationLink();
			  } catch (NoSuchElementException e1)
			  { 
				  try {
				  iMMPage258.click_OccupationEducationLink();
				  } catch (ElementNotVisibleException e2)
				  {
					  iMMPage258.click_ClientLink();
					  Thread.sleep(Properties.waitShort);
					  iMMPage258.click_OccupationEducationLink();
				  }
			  }
			  
			  if(Util.isAlertPresent()){
		            System.out.println(Util.isAlertPresent());
		            Properties.driver.switchTo().alert().accept();
		            Thread.sleep(Properties.waitLong * 2);
		        }
			  //Thread.sleep(Properties.waitShort);
			  if(occupationEducation.verifyPresent_OccupationEduLabel()!= null) {
				  if(occupationEducation.verifyText_OccupationEduLabel(occupationEducation.defaultvalue_OccupationEduLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + occupationEducation.getText_OccupationEduLabel() 
					  				+ "] doesn't match expected [" + occupationEducation.defaultvalue_OccupationEduLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Click Add Education";
			  if(occupationEducation.verifyPresent_AddEducationButton()!= null) {
				  occupationEducation.click_AddEducationButton();
					  test.pass(action + " - Clicked");
				}else {
				  test.fail(action + " - not present");
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Verify Add Education window";
			  if(occupationEducation.verifyPresent_AddEducationInfoLabel()!= null) {
				  if(occupationEducation.verifyText_AddEducationInfoLabel(occupationEducation.defaultvalue_AddEducationInfoLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + occupationEducation.getText_AddEducationInfoLabel() 
					  				+ "] doesn't match expected [" + occupationEducation.defaultvalue_AddEducationInfoLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Select school";
			  if(occupationEducation.verifyPresent_SchoolTextBox()!= null) {
				  occupationEducation.fill_SchoolTextBox("XXSupportSecondary2 UPD - XX123456", 100);
				  //Thread.sleep(Properties.waitShort);
				  occupationEducation.waitForDisabledElement(driver, occupationEducation.getElement_SchoolLabel());
				  occupationEducation.click_SchoolLabel();
				  //Thread.sleep(Properties.waitShort);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Select school year";
			  if(occupationEducation.verifyPresent_SchoolYearButton()!= null) {
				  occupationEducation.click_SchoolYearButton();
				  //Thread.sleep(Properties.waitShort);
				  occupationEducation.waitForDisabledElement(driver, occupationEducation.getElement_SchoolYearLabel());
				  occupationEducation.click_SchoolYearLabel();
				  //Thread.sleep(Properties.waitShort);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Select grade";
			  if(occupationEducation.verifyPresent_GradeButton()!= null) {
				  occupationEducation.click_GradeButton();
				  //Thread.sleep(Properties.waitShort);
				  occupationEducation.waitForDisabledElement(driver, occupationEducation.getElement_GradeLabel());
				  occupationEducation.click_GradeLabel();
				 // Thread.sleep(Properties.waitShort);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Select Effective From";
			  if(occupationEducation.verifyPresent_EffectiveFromEduTextBox()!= null) {
				  occupationEducation.fill_EffectiveFromEduTextBox(Client.DOB_YYYYMMDD, 100);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Click Apply education";
			  if(occupationEducation.verifyPresent_ApplyEduButton()!= null) {
				  occupationEducation.waitForDisabledElement(driver, occupationEducation.getElement_ApplyEduButton());
				  occupationEducation.click_ApplyEduButton();
				  test.pass(action + " - Clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  Thread.sleep(Properties.waitShort);
			  action = "Verify education added";
			  if(occupationEducation.verifyPresent_SelectEducationRadioButton()!= null) {
				  test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Click Save Relationships";
			  if(occupationEducation.verifyPresent_SaveButton()!= null) {
				  occupationEducation.click_SaveButton();
				  test.pass(action + " - Clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  WebDriverWait wait = new WebDriverWait(driver, 60); 
			  WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//*[@id='infoMessage_container']/div/div/div[2]/span")));
			  
			  action = "Verify education saved successfully";
			  if(occupationEducation.verifyPresent_OccuEduSavedLabel()!= null) {
				  if(occupationEducation.verifyText_OccuEduSavedLabel(occupationEducation.defaultvalue_OccuEduSavedLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + occupationEducation.getText_OccuEduSavedLabel() 
					  				+ "] doesn't match expected [" + occupationEducation.defaultvalue_OccuEduSavedLabel() + "]");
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
