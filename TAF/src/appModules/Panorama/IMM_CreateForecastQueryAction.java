package appModules.Panorama;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Random;
import java.util.Set;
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
import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class IMM_CreateForecastQueryAction extends BaseAction{	
	
	public static String forecastQueryId = "";

	public static void CreateForecastQuery(WebDriver driver,ExtentTest test,String healthRegion) throws Exception{
		String action = "";
		boolean isPass = true;
		
		try{
			  pageObjects.Panorama.IMM_ForecastQuery createForecastQuery=(pageObjects.Panorama.IMM_ForecastQuery)BasePage.getWebPage(pageObjects.Panorama.IMM_ForecastQuery.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
			  
			  action = "Navigate to Create Forecast Query Page";
			  try {
				  iMMPage258.click_CreateReminderRecallLink();
			  } catch (ElementNotVisibleException e1)
			  {
				  iMMPage258.click_ReportingAnalysisLink();
				  Thread.sleep(Properties.waitShort);
				  iMMPage258.click_CreateReminderRecallLink();
			  } catch (NoSuchElementException e1)
			  { 
				  try {
				  iMMPage.click_CreateForecastQueryLink();
				  } catch (ElementNotVisibleException e2)
				  {
					  iMMPage.click_ReportingAnalysisLink();
					  Thread.sleep(Properties.waitShort);
					  iMMPage.click_CreateForecastQueryLink();
				  }
			  }
			  
			  if(Util.isAlertPresent()){
		            System.out.println(Util.isAlertPresent());
		            Properties.driver.switchTo().alert().accept();
		            Thread.sleep(Properties.waitLong * 2);
		        }
			  
			  if(createForecastQuery.verifyPresent_ForecastQueryLabel()!= null) {
				  if(createForecastQuery.verifyText_ForecastQueryLabel(createForecastQuery.defaultvalue_ForecastQueryLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + createForecastQuery.getText_ForecastQueryLabel() 
					  				+ "] doesn't match expected [" + createForecastQuery.defaultvalue_ForecastQueryLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  Date date = new Date();
			  DateFormat format = new SimpleDateFormat("yyyy/MM/dd");
			  String sDate = format.format(date).toString();
			  String[] temp = sDate.split("/");
			 
			  action = "Enter forecast status date";
			  if(createForecastQuery.verifyPresent_DateTextBox()!= null) {
				  createForecastQuery.fill_DateTextBox(sDate, 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  action = "Enter Health Region";
			  if(createForecastQuery.verifyPresent_HealthRegionTextBox()!= null) {
				  createForecastQuery.fill_HealthRegionTextBox(healthRegion, 1000);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  //Thread.sleep(Properties.waitLong);
			  action = "Select Health Region";
			  if(createForecastQuery.verifyPresent_HealthRegionLabel()!= null) {
				  createForecastQuery.waitForDisabledElement(driver, createForecastQuery.getElement_HealthRegionLabel());
				  createForecastQuery.click_HealthRegionLabel();
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			 action = "Enter DOB From";
			 if(createForecastQuery.verifyPresent_DOBFromTextBox()!= null) {
				  createForecastQuery.fill_DOBFromTextBox(Client.DOB_YYYYMMDD, 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			 
			 action = "Enter DOB To";
			 if(createForecastQuery.verifyPresent_DOBToTextBox()!= null) {
				  createForecastQuery.fill_DOBToTextBox(Client.DOB_YYYYMMDD, 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			 ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			 Thread.sleep(Properties.waitShort);
			 action = "Select By Disease radio button";
			 if(createForecastQuery.verifyPresent_ByDiseaseRadioButton()!= null) {
				  createForecastQuery.select_ByDiseaseRadioButton();
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			 
			 //Thread.sleep(Properties.waitShort);
			 action = "Select ISPA";
			 if(createForecastQuery.verifyPresent_ISPALabel()!= null) {
				  createForecastQuery.click_ISPALabel_JavascriptExecutor(driver);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			 
			 //Thread.sleep(Properties.waitShort);
			 action = "Click Add All button";
			 if(createForecastQuery.verifyPresent_AddAllButton()!= null) {
				 createForecastQuery.waitForDisabledElement(driver, createForecastQuery.getElement_AddAllButton());
				  createForecastQuery.click_AddAllButton_JavascriptExecutor(driver);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			 
			 //Thread.sleep(Properties.waitShort);
			 
			 action = "Click Generate Client List button";
			 if(createForecastQuery.verifyPresent_GenerateClientListButton()!= null) {
				 createForecastQuery.waitForDisabledElement(driver, createForecastQuery.getElement_GenerateClientListButton());
				  createForecastQuery.click_GenerateClientListButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			 
			 Thread.sleep(Properties.waitShort);
			 
			 action = "Verify Client List generated";
			 if(createForecastQuery.verifyPresent_TotalLabel()!= null) {
				  createForecastQuery.click_GenerateClientListButton();
				  test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			 
			 Thread.sleep(Properties.waitShort);
			 
			 action = "Click Save Query and Client List button";
			 if(createForecastQuery.verifyPresent_SaveQueryClientListButton()!= null) {
				  createForecastQuery.click_SaveQueryClientListButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			 
		/*	 action = "Verify Save Query and Client List window opened";
			 if(createForecastQuery.verifyPresent_SaveQueryClientListLabel()!= null) {
				 if(createForecastQuery.verifyText_SaveQueryClientListLabel(createForecastQuery.defaultvalue_SaveQueryClientListLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + createForecastQuery.getText_SaveQueryClientListLabel() 
					  				+ "] doesn't match expected [" + createForecastQuery.defaultvalue_SaveQueryClientListLabel() + "]");
				  }
			 }else {
			  test.fail(action + " - not present");
		     }     */
			 
			 Random rand = new Random(); 
			 int value = rand.nextInt(50000);
			 
			 action = "Enter query name";
			 if(createForecastQuery.verifyPresent_QueryNameTextBox()!= null) {
				  createForecastQuery.fill_QueryNameTextBox("XXSupport" + value, 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			 
			 action = "Select query type";
			 if(createForecastQuery.verifyPresent_QueryTypeButton()!= null) {
				  createForecastQuery.click_QueryTypeButton();
				  createForecastQuery.click_QueryTypeLabel();
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			 
			 action = "Enter client list name";
			 if(createForecastQuery.verifyPresent_ClientListNameTextBox()!= null) {
				  createForecastQuery.fill_ClientListNameTextBox("Test" + value, 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			 
			 //Thread.sleep(Properties.waitShort);
			 createForecastQuery.waitForDisabledElement(driver, createForecastQuery.getElement_QueryNameTextBox());
			 createForecastQuery.click_QueryNameTextBox();
			 Thread.sleep(Properties.waitShort);
			 
			 action = "Click Save button";
			 if(createForecastQuery.verifyPresent_SaveButton()!= null) {
				  createForecastQuery.click_SaveButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			 
			 WebDriverWait wait = new WebDriverWait(driver, 60); 
			 WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//*[@id='infoMessage_container']/div[2]/div/div[2]/span")));
			 
			 action = "Verify Query and Client List saved";
			 if(createForecastQuery.verifyPresent_ListSavedLabel()!= null) {
				 if(createForecastQuery.verifyText_ListSavedLabel(createForecastQuery.defaultvalue_ListSavedLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + createForecastQuery.getText_ListSavedLabel() 
					  				+ "] doesn't match expected [" + createForecastQuery.defaultvalue_ListSavedLabel() + "]");
				  }
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			 action = "Get forecast query ID: ";
			 if(createForecastQuery.verifyPresent_QueryIDLabel()!= null) {
				  forecastQueryId = createForecastQuery.getText_QueryIDLabel();
				  test.pass(action + forecastQueryId + " - copied");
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
