package appModules.Panorama;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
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

public class IMM_ImmunizationsAction extends BaseAction{	

	public static void AddImmunizations(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		pageObjects.Panorama.IMM_Immunizations immunizations=(pageObjects.Panorama.IMM_Immunizations)BasePage.getWebPage(pageObjects.Panorama.IMM_Immunizations.PAGE, driver);
		try{
			  //pageObjects.Panorama.IMM_Immunizations immunizations=(pageObjects.Panorama.IMM_Immunizations)BasePage.getWebPage(pageObjects.Panorama.IMM_Immunizations.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
			  			  
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
			  action = "Navigate to Immunization Profile Page";
			  try {
				  iMMPage258.click_ImmunizationProfileLink();
			  } catch (ElementNotVisibleException e1)
			  {
				  iMMPage258.click_ImmunizationsLink();
				  Thread.sleep(Properties.waitShort);
				  iMMPage258.click_ImmunizationProfileLink();
			  } catch (NoSuchElementException e1)
			  { 
				  try {
				  iMMPage.click_ImmunizationProfileLink();
				  } catch (ElementNotVisibleException e2)
				  {
					  iMMPage.click_ImmunizationsLink();
					  Thread.sleep(Properties.waitShort);
					  iMMPage.click_ImmunizationProfileLink();
				  }
			  }
			  
			  if(Util.isAlertPresent()){
		            System.out.println(Util.isAlertPresent());
		            Properties.driver.switchTo().alert().accept();
		            Thread.sleep(Properties.waitLong * 2);
		        }
			  
			  if(immunizations.verifyPresent_ImmunizationsLabel()!= null) {
				  if(immunizations.verifyText_ImmunizationsLabel(immunizations.defaultvalue_ImmunizationsLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + immunizations.getText_ImmunizationsLabel() 
					  				+ "] doesn't match expected [" + immunizations.defaultvalue_ImmunizationsLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Click Add One Immunization";
			  if(immunizations.verifyPresent_AddOneImmunizationButton()!= null) {
				  immunizations.click_AddOneImmunizationButton();
					  test.pass(action + " - Clicked");
				}else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Click Add non-provider";
			  if(immunizations.verifyPresent_AddNonProviderButton()!= null) {
				  immunizations.click_AddNonProviderButton();
					  test.pass(action + " - Clicked");
				}else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Verify Add Immunizations window";
			  if(immunizations.verifyPresent_AddImmunizationsLabel()!= null) {
				  if(immunizations.verifyText_AddImmunizationsLabel(immunizations.defaultvalue_AddImmunizationsLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + immunizations.getText_AddImmunizationsLabel() 
					  				+ "] doesn't match expected [" + immunizations.defaultvalue_AddImmunizationsLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Select agent";
			  if(immunizations.verifyPresent_AgentButton()!= null) {
				  immunizations.click_AgentButton();
				  if(immunizations.verifyPresent_AgentLabel()!= null)
				  {
				  immunizations.click_AgentLabel();
				  test.pass(action + " - selected");
				  } else {
					  test.fail(action + " - agent not present");
				  }
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  Date date = new Date();
			  DateFormat format = new SimpleDateFormat("yyyy/MM/dd");
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  //Thread.sleep(Properties.waitLong);
			  action = "Enter Date Administered";
			  if(immunizations.verifyPresent_DateAdministeredTextBox()!= null) {
				  immunizations.waitForDisabledElement(driver, immunizations.getElement_DateAdministeredTextBox());
				  immunizations.fill_DateAdministeredTextBox(format.format(date), 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  format = new SimpleDateFormat("HH:mm");
			 // ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  action = "Enter Time Administered";
			  if(immunizations.verifyPresent_TimeAdministeredTextBox()!= null) {
				  immunizations.waitForDisabledElement(driver, immunizations.getElement_TimeAdministeredTextBox());
				  immunizations.fill_TimeAdministeredTextBox(format.format(date).toString(), 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  Thread.sleep(Properties.waitLong);
			  //immunizations.waitForDisabledElement(driver, immunizations.getElement_AddImmunizationsLabel());
			  immunizations.click_AddImmunizationsLabel();
			  //Thread.sleep(Properties.waitLong*2);
			  //((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)"); 
			  action = "Select Consent obtained";
			  
			  immunizations.waitForDisabledElement(driver, immunizations.getElement_ConsentButton());
			  if(immunizations.verifyPresent_ConsentButton()!= null) {
				  immunizations.click_ConsentButton();
				  //Thread.sleep(Properties.waitShort);
				  
				  immunizations.waitForDisabledElement(driver, immunizations.getElement_ConsentObtainedLabel());

				  if(immunizations.verifyPresent_ConsentObtainedLabel()!= null)
				  {
				  immunizations.click_ConsentObtainedLabel();
				  test.pass(action + " - selected");
				  } else {
					  test.fail(action + " - not present");
				  }
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Select provider";
			  if(immunizations.verifyPresent_ProviderTextBox()!= null) {
				  immunizations.fill_ProviderTextBox("xxSupport", 100);
				  //Thread.sleep(Properties.waitLong*2);
				  immunizations.waitForDisabledElement(driver, immunizations.getElement_ProviderLabel());
				  if(immunizations.verifyPresent_ProviderLabel()!= null)
				  {
				  immunizations.click_ProviderLabel();
				  //Thread.sleep(Properties.waitLong);
				  test.pass(action + " - selected");
				  } else {
					  test.fail(action + " - provider not present");
				  }
			 }else {
			  test.fail(action + " - not present");
		     }
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,400)");
			  Thread.sleep(Properties.waitShort);
			  action = "Select LotNumber";
			  if(immunizations.verifyPresent_LotNumberButton()!= null) {
				  immunizations.click_LotNumberButton();
				  //Thread.sleep(Properties.waitShort);
				  immunizations.waitForDisabledElement(driver, immunizations.getElement_LotNumberLabel());
				  if(immunizations.verifyPresent_LotNumberLabel()!= null)
				  {
				  immunizations.click_LotNumberLabel();
				  test.pass(action + " - selected");
				  } else {
					  test.fail(action + " - lot number not present");
				  }
			 }else {
			  test.fail(action + " - not present");
		     }
			  //Thread.sleep(Properties.waitShort);
			  action = "Select Site";
			  if(immunizations.verifyPresent_SiteButton()!= null) {
				  immunizations.click_SiteButton_JavascriptExecutor(driver);
				  Thread.sleep(Properties.waitShort);
				  if(immunizations.verifyPresent_SiteLabel()!= null)
				  {
				  immunizations.click_SiteLabel_JavascriptExecutor(driver);
				  test.pass(action + " - selected");
				  } else {
					  test.fail(action + " - site not present");
				  }
			 }else {
			  test.fail(action + " - not present");
		     }
			  //Thread.sleep(Properties.waitShort);
			  immunizations.waitForDisabledElement(driver, immunizations.getElement_RouteButton());
			  action = "Select Route";
			  if(immunizations.verifyPresent_RouteButton()!= null) {
				  immunizations.click_RouteButton();
				  //Thread.sleep(Properties.waitShort);
				  if(immunizations.verifyPresent_RouteLabel()!= null)
				  {
				  immunizations.click_RouteLabel();
				  test.pass(action + " - selected");
				  } else {
					  test.fail(action + " - Route not present");
				  }
			 }else {
			  test.fail(action + " - not present");
		     }
			 // ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,100)");
			  //Thread.sleep(Properties.waitShort);
			  immunizations.waitForDisabledElement(driver, immunizations.getElement_ApplyButton());
			  action = "Click Apply immunization";
			  if(immunizations.verifyPresent_ApplyButton()!= null) {
				  immunizations.click_ApplyButton_JavascriptExecutor(driver);
				  test.pass(action + " - Clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify immunization added";
			  if(immunizations.verifyPresent_SelectRadioButton()!= null) {
				  test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Click Save immunization";
			  if(immunizations.verifyPresent_SaveButton()!= null) {
				  immunizations.click_SaveButton();
				  test.pass(action + " - Clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  WebDriverWait wait = new WebDriverWait(driver, 60); 
			  WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//*[@id='infoMessage_container']/div/div/div[2]/span")));
			  
			  action = "Verify immunization saved successfully";
			  if(immunizations.verifyPresent_ImmunizationsSavedLabel()!= null) {
				  if(immunizations.verifyText_ImmunizationsSavedLabel(immunizations.defaultvalue_ImmunizationsSavedLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + immunizations.getText_ImmunizationsSavedLabel() 
					  				+ "] doesn't match expected [" + immunizations.defaultvalue_ImmunizationsSavedLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			try
			{
			if(immunizations.verifyPresent_CloseAddImmButton()!= null)
				immunizations.click_CloseAddImmButton_JavascriptExecutor(driver);
			}
			catch(ElementNotVisibleException e1) {}
			throw e;
		}
	}
	
}
