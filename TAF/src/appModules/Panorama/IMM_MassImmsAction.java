package appModules.Panorama;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.Set;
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
import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class IMM_MassImmsAction extends BaseAction{	
    
	public static String eventId = "";
	public static String cohortId = "";
	
	public static void MassImms(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		pageObjects.Panorama.IMM_MassImms massImms=(pageObjects.Panorama.IMM_MassImms)BasePage.getWebPage(pageObjects.Panorama.IMM_MassImms.PAGE, driver);
		try{
			  pageObjects.Panorama.IMM_Immunizations imms=(pageObjects.Panorama.IMM_Immunizations)BasePage.getWebPage(pageObjects.Panorama.IMM_Immunizations.PAGE, driver);
			  //pageObjects.Panorama.IMM_MassImms massImms=(pageObjects.Panorama.IMM_MassImms)BasePage.getWebPage(pageObjects.Panorama.IMM_MassImms.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,300)");
			  action = "Navigate to Immunization profile Page";
		/*	  try {
				  //iMMPage258.click_ImmunizationProfileLink();
				  driver.findElement(By.xpath(".//*[@id='3_1']")).click();
			  } catch (ElementNotVisibleException e1)
			  {
				  iMMPage258.click_ImmunizationsLink();
				  Thread.sleep(Properties.waitShort);
				  //iMMPage258.click_ImmunizationProfileLink();
				  driver.findElement(By.xpath(".//*[@id='3_1']")).click();
			  } */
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
			  
			  if(imms.verifyPresent_ImmunizationsLabel()!= null) {
				  if(imms.verifyText_ImmunizationsLabel(imms.defaultvalue_ImmunizationsLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + imms.getText_ImmunizationsLabel() 
					  				+ "] doesn't match expected [" + imms.defaultvalue_ImmunizationsLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,300)");
			  action = "Click Immunization forecast by Agent folder";
			  if(imms.verifyPresent_ForecastByAgentButton()!= null) {
				  imms.click_ForecastByAgentButton_JavascriptExecutor(driver);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Click Refresh Forecast button";
			  if(imms.verifyPresent_RefreshForecastButton()!= null) {
				  imms.click_RefreshForecastButton_JavascriptExecutor(driver);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }   
			  
			  action = "Navigate to Mass Immunization event Page";
			  //For new UI use below code
			  try {
				  iMMPage.click_MassImmunizationEventsLink();
			  } catch (ElementNotVisibleException e1)
			  {
				  iMMPage.click_ImmunizationsLink();
				  Thread.sleep(Properties.waitShort);
				  iMMPage.click_MassImmunizationEventsLink();
			  } 
		/*	  try {
				  iMMPage258.click_MassImmunizationEventsLink();
			  } catch (ElementNotVisibleException e1)
			  {
				  iMMPage258.click_ImmunizationsLink();
				  Thread.sleep(Properties.waitShort);
				  iMMPage258.click_MassImmunizationEventsLink();
			  } */
			 
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  
			  action = "Click Create Event button";
			  if(massImms.verifyPresent_CreateButton()!= null) {
				  massImms.click_CreateButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  //Thread.sleep(Properties.waitShort);
			  
			  action = "Verify Mass Imms Create page displays";
			  if(massImms.verifyPresent_CreateLabel()!= null) {
				  if(massImms.verifyText_CreateLabel(massImms.defaultvalue_CreateLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + massImms.getText_CreateLabel() 
					  				+ "] doesn't match expected [" + massImms.defaultvalue_CreateLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  Date date = new Date();
			  DateFormat format = new SimpleDateFormat("yyyy/MM/dd");
			  String sDate = format.format(date).toString();
			  String[] temp = sDate.split("/");
			  String day = temp[2].replaceFirst("^0+(?!$)", "");
			  
			  Random rand = new Random(); 
			  int value = rand.nextInt(50000);
			 
			  action = "Enter Event Title";
			  if(massImms.verifyPresent_EventTitleTextBox()!= null) {
				  massImms.fill_EventTitleTextBox("XXSupport" + value, 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     } 
			 // Thread.sleep(Properties.waitShort);
			  
		/*	  action = "Click Add date button";
			  if(massImms.verifyPresent_AddDateButton()!= null) {
				  massImms.click_AddDateButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  action = "Verify Add date window displays";
			  if(massImms.verifyPresent_AddDateLabel()!= null) {
				  if(massImms.verifyText_AddDateLabel(massImms.defaultvalue_AddDateLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + massImms.getText_AddDateLabel() 
					  				+ "] doesn't match expected [" + massImms.defaultvalue_AddDateLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  Thread.sleep(Properties.waitShort);
			  
			  action = "Enter Event Date";
			  if(massImms.verifyPresent_EventDateTextBox()!= null) {
				  massImms.fill_EventDateTextBox(sDate, 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  action = "Click Apply date button";
			  if(massImms.verifyPresent_ApplyDateButton()!= null) {
				  massImms.click_ApplyDateButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify date selected for event";
			  if(massImms.verifyPresent_SelectDateRadioButton()!= null) {
				 test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }        */
			  
			  action = "Select Event Date";
			  if(massImms.verifyPresent_CalendarButton()!= null) {
				  massImms.click_CalendarButton();
				  //QA5
				  WebElement dateWidget = driver.findElement(By.xpath(".//div[@class='calendars-month-header']/following::tbody")); 
				  //QA6
				  //WebElement dateWidget = massImms.getElement_DateWidgetWebElement();
		          List<WebElement> columns=dateWidget.findElements(By.tagName("td"));  
		            for (WebElement cell : columns)
		            {
		               if (cell.getText().equals(day))
		               {
		                  cell.click();
		                  break;
		               }
		            }
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  action = "Click Event type button";
			  
			  if(massImms.verifyPresent_EventTypeButton()!= null) {
				  massImms.click_EventTypeButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  //Thread.sleep(Properties.waitLong);
			  
			  massImms.waitForDisabledElement(driver, massImms.getElement_EventTypeLabel());
			  action = "Select Event type";
			  if(massImms.verifyPresent_EventTypeLabel()!= null) {
				  massImms.click_EventTypeLabel();
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  //Thread.sleep(Properties.waitLong);
			  action = "Click Add agent button";
			  massImms.waitForDisabledElement(driver, massImms.getElement_AddAgentButton());
			  if(massImms.verifyPresent_AddAgentButton()!= null) {
				  massImms.click_AddAgentButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  //Thread.sleep(Properties.waitShort);
			  
			  action = "Verify Add agent window displays";
			  if(massImms.verifyPresent_AddAgentLabel()!= null) {
				  if(massImms.verifyText_AddAgentLabel(massImms.defaultvalue_AddAgentLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + massImms.getText_AddAgentLabel() 
					  				+ "] doesn't match expected [" + massImms.defaultvalue_AddAgentLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Click select agent button";
			  if(massImms.verifyPresent_AgentButton()!= null) {
				  massImms.click_AgentButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Select agent";
			  massImms.waitForDisabledElement(driver, massImms.getElement_AgentLabel());
			  if(massImms.verifyPresent_AgentLabel()!= null) {
				  massImms.click_AgentLabel();
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Click select Lot Number button";
			  
			  if(massImms.verifyPresent_LotNumberButton()!= null) {
				  massImms.waitForDisabledElement(driver, massImms.getElement_LotNumberButton());
				  massImms.click_LotNumberButton_JavascriptExecutor(driver);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Select Lot Number";
			  massImms.waitForDisabledElement(driver, massImms.getElement_LotNumberLabel());

			  if(massImms.verifyPresent_LotNumberLabel()!= null) {
				  massImms.click_LotNumberLabel_JavascriptExecutor(driver);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Click select route button";
			  massImms.waitForDisabledElement(driver, massImms.getElement_RouteButton());
			  if(massImms.verifyPresent_RouteButton()!= null) {
				  massImms.click_RouteButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Select route";
			  massImms.waitForDisabledElement(driver, massImms.getElement_RouteLabel());
			  if(massImms.verifyPresent_RouteLabel()!= null) {
				  massImms.click_RouteLabel();
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  
			  //Thread.sleep(Properties.waitLong);
			  massImms.waitForDisabledElement(driver, massImms.getElement_ReasonButton());
			  action = "Click select Reason button";
			  if(massImms.verifyPresent_ReasonButton()!= null) {
				  massImms.click_ReasonButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Select Reason";
			  massImms.waitForDisabledElement(driver, massImms.getElement_ReasonLabel());
			  if(massImms.verifyPresent_ReasonLabel()!= null) {
				  massImms.getElement_ReasonLabel().click();
				 // massImms.getElement_ReasonLabel().sendKeys(Keys.ENTER);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Click Apply agent button";
			  massImms.waitForDisabledElement(driver, massImms.getElement_ApplyAgentButton());
			  if(massImms.verifyPresent_ApplyAgentButton()!= null) {
				  massImms.click_ApplyAgentButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify agent selected for event";
			  if(massImms.verifyPresent_SelectAgentRadioButton()!= null) {
				 test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  action = "Click Add provider button";
			  if(massImms.verifyPresent_AddProviderButton()!= null) {
				  massImms.click_AddProviderButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify Add Provider window displays";
			  if(massImms.verifyPresent_AddProviderLabel()!= null) {
				  if(massImms.verifyText_AddProviderLabel(massImms.defaultvalue_AddProviderLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + massImms.getText_AddProviderLabel() 
					  				+ "] doesn't match expected [" + massImms.defaultvalue_AddProviderLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Enter provider name";
			  if(massImms.verifyPresent_ProviderTextBox()!= null) {
				  massImms.fill_ProviderTextBox("xxSupport", 100);
				  //Thread.sleep(Properties.waitLong*2);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Select Provider";
			  if(massImms.verifyPresent_ProviderLabel()!= null) {
				  massImms.waitForDisabledElement(driver, massImms.getElement_ProviderLabel());
				  massImms.click_ProviderLabel();
				  //Thread.sleep(Properties.waitLong);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Click Apply provider button";
			  if(massImms.verifyPresent_ApplyProviderButton()!= null) {
				  massImms.click_ApplyProviderButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify provider selected for event";
			  if(massImms.verifyPresent_SelectProviderRadioButton()!= null) {
				 test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - selected");
		     } 
			  
			  action = "Click save button";
			  if(massImms.verifyPresent_SaveButton()!= null) {
				  massImms.click_SaveButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  Thread.sleep(Properties.waitShort);
			  WebDriverWait wait = new WebDriverWait(driver, 60); 
			  WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//*[@id='infoMessage_container']/div/div/div[2]/span")));
			  
			  action = "Verify event saved successfully";
			  if(massImms.verifyPresent_EventSavedLabel()!= null) {
				  if(massImms.verifyText_EventSavedLabel(massImms.defaultvalue_EventSavedLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + massImms.getText_EventSavedLabel() 
					  				+ "] doesn't match expected [" + massImms.defaultvalue_EventSavedLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Click search client button";
			  if(massImms.verifyPresent_SearchClientButton()!= null) {
				  massImms.click_SearchClientButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Search Client Page [Enter Lastname]";
			  if(massImms.verifyPresent_LastNameTextBox()!= null) {
				  massImms.waitForDisabledElement(driver, massImms.getElement_LastNameTextBox());
				  massImms.fill_LastNameTextBox(Client.LastName,100);
				  test.pass(action + " "+ Client.LastName + " - entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Search Client Page [Enter Firstname]";
			  if(massImms.verifyPresent_FirstNameTextBox()!= null) {
				  massImms.fill_FirstNameTextBox(Client.FirstName,100);
				  test.pass(action + " "+ Client.FirstName +" - entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Select DOB radio button";
			  if(massImms.verifyPresent_DOBRadioButton()!= null) {
				/* massImms.select_DOBRadioButton(); 
				 if(!massImms.isChecked_DOBRadioButton())
				     massImms.getElement_DOBRadioButton().click();
				 if(!massImms.isChecked_DOBRadioButton()) */
				   ((JavascriptExecutor) driver).executeScript("arguments[0].click();", massImms.getElement_DOBRadioButton());
				// if(!massImms.isChecked_DOBRadioButton())
				//	 massImms.getElement_DOBRadioButton().sendKeys(Keys.ENTER);
				 Thread.sleep(Properties.waitShort);
				 //massImms.select_DOBRadioButton();
				 test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not selected");
		     } 
			  
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Enter DOB";
			  massImms.waitForDisabledElement(driver, massImms.getElement_DOBTextBox());
			  if(massImms.verifyPresent_DOBTextBox()!= null) {
				  massImms.fill_DOBTextBox(Client.DOB_YYYYMMDD,100);
				  test.pass(action + " "+ Client.DOB_YYYYMMDD + " - entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Click search button";
			  if(massImms.verifyPresent_SearchButton()!= null) {
				  massImms.click_SearchButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  Thread.sleep(Properties.waitLong);
			  
			  action = "Verify search client displays result";
			  if(massImms.verifyPresent_TotalLabel()!= null) {
				   test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Select client";
			  if(massImms.verifyPresent_SelectClientCheckBox()!= null) {
				 massImms.select_SelectClientCheckBox(); 
				 test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not selected");
		     } 
			  
			  action = "Click select and return button";
			  if(massImms.verifyPresent_SelectReturnButton()!= null) {
				  massImms.click_SelectReturnButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Click save button";
			  if(massImms.verifyPresent_SaveButton()!= null) {
				  massImms.waitForDisabledElement(driver, massImms.getElement_SaveButton());
				  massImms.click_SaveButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  Thread.sleep(Properties.waitLong);
			  //WebDriverWait wait = new WebDriverWait(driver, 30); 
			  element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//*[@id='infoMessage_container']/div/div/div[2]/span")));
			  
			  action = "Verify event updated successfully";
			  if(massImms.verifyPresent_EventUpdatedLabel()!= null) {
				  if(massImms.verifyText_EventUpdatedLabel(massImms.defaultvalue_EventUpdatedLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + massImms.getText_EventUpdatedLabel() 
					  				+ "] doesn't match expected [" + massImms.defaultvalue_EventUpdatedLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Copy Event ID";
			  if(massImms.verifyPresent_EventIDLabel()!= null) {
				  eventId = massImms.getText_EventIDLabel();
				  test.pass(action + " " + eventId + " - copied");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Click worksheet button";
			  if(massImms.verifyPresent_WorkSheetButton()!= null) {
				  massImms.click_WorkSheetButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  Thread.sleep(Properties.waitLong);
			  
			  action = "Verify event worksheet displays";
			  if(massImms.verifyPresent_WorkSheetLabel()!= null) {
				  if(massImms.verifyText_WorkSheetLabel(massImms.defaultvalue_WorkSheetLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + massImms.getText_WorkSheetLabel() 
					  				+ "] doesn't match expected [" + massImms.defaultvalue_WorkSheetLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  Thread.sleep(Properties.waitLong);
			  action = "Select client on worksheet";
			  if(massImms.verifyPresent_SelectClientWorksheetCheckBox()!= null) {
				 massImms.select_SelectClientWorksheetCheckBox(); 
				 test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not selected");
		     } 
			  
			  Thread.sleep(Properties.waitLong);
			  
			  action = "Click Assess and Immunize button";
			  if(massImms.verifyPresent_AssessImmunizeButton()!= null) {
				  massImms.click_AssessImmunizeButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  action = "Verify Assess and Immunize page displays";
			  if(massImms.verifyPresent_AssessImmunizeLabel()!= null) {
				  if(massImms.verifyText_AssessImmunizeLabel(massImms.defaultvalue_AssessImmunizeLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + massImms.getText_AssessImmunizeLabel() 
					  				+ "] doesn't match expected [" + massImms.defaultvalue_AssessImmunizeLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Click record consent button";
			  if(massImms.verifyPresent_RecordConsentButton()!= null) {
				  massImms.click_RecordConsentButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  Thread.sleep(Properties.waitLong);
			  
			  action = "Verify record consent window displays";
			  if(massImms.verifyPresent_RecordConsentLabel()!= null) {
				   test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  Thread.sleep(Properties.waitLong);
			  
			  action = "Select agent for consent";
			  if(massImms.verifyPresent_SelectAgentForConsentCheckBox()!= null) {
				 massImms.select_SelectAgentForConsentCheckBox(); 
				 test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not selected");
		     } 
			  
			  Thread.sleep(Properties.waitShort);
			  action = "Click save consent button";
			  if(massImms.verifyPresent_SaveConsentButton()!= null) {
				  massImms.click_SaveConsentButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  Thread.sleep(Properties.waitShort);
			  
			  element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//*[@id='infoMessage_container']/div/div/div[2]/span")));
			  
			  action = "Verify consent saved successfully";
			  if(massImms.verifyPresent_ConsentSavedLabel()!= null) {
				  if(massImms.verifyText_ConsentSavedLabel(massImms.defaultvalue_ConsentSavedLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + massImms.getText_ConsentSavedLabel() 
					  				+ "] doesn't match expected [" + massImms.defaultvalue_ConsentSavedLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Click record imms button";
			  if(massImms.verifyPresent_RecordImmsButton()!= null) {
				  massImms.click_RecordImmsButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  Thread.sleep(Properties.waitLong);
			  
			  action = "Verify record imms window displays";
			  if(massImms.verifyPresent_RecordImmsLabel()!= null) {
				   test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  //((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
			  
			  Thread.sleep(Properties.waitLong);
			  
			  action = "Select agent for imms";
			  if(massImms.verifyPresent_SelectAgentForImmCheckBox()!= null) {
				 massImms.select_SelectAgentForImmCheckBox(); 
				 test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not selected");
		     } 
			  
			  Thread.sleep(Properties.waitLong);
			  
			  action = "Click site button";
			  if(massImms.verifyPresent_SiteButton()!= null) {
				  wait.until(ExpectedConditions.elementToBeClickable(massImms.getElement_SiteButton()));
				  massImms.click_SiteButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  Thread.sleep(Properties.waitShort);
			  
			  action = "Click site label";
			  if(massImms.verifyPresent_SiteLabel()!= null) {
				  massImms.click_SiteLabel();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  Thread.sleep(Properties.waitShort);
			  
			  action = "Click save imms button";
			  if(massImms.verifyPresent_SaveImmsButton()!= null) {
				  massImms.click_SaveImmsButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  Thread.sleep(Properties.waitShort);
			  
			  element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//*[@id='infoMessage_container']/div/div/div[2]/span")));
			  
			  action = "Verify immunizations saved successfully";
			  if(massImms.verifyPresent_ImmsSavedLabel()!= null) {
				  if(massImms.verifyText_ImmsSavedLabel(massImms.defaultvalue_ImmsSavedLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + massImms.getText_ConsentSavedLabel() 
					  				+ "] doesn't match expected [" + massImms.defaultvalue_ConsentSavedLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  Thread.sleep(Properties.waitShort);
			  action = "Click return button";
			  if(massImms.verifyPresent_ReturnButton()!= null) {
				  massImms.click_ReturnButton();
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  Thread.sleep(Properties.waitShort);
			  
			  action = "Copy Cohort ID";
			  if(massImms.verifyPresent_CohortIDLabel()!= null) {
				  cohortId = massImms.getText_CohortIDLabel();
				  test.pass(action + " " + cohortId + " - copied");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			try
			{
			if(massImms.verifyPresent_CloseRecordImmButton()!= null)
				massImms.click_CloseRecordImmButton();
			}
			catch(ElementNotVisibleException e1) {}
			try
			{
			if(massImms.verifyPresent_CloseRecordConsentButton()!= null)
				massImms.click_CloseRecordConsentButton();
			}
			catch(ElementNotVisibleException e2) {}
			throw e;
		}
	}
	
}
