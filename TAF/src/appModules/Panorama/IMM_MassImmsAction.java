package appModules.Panorama;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.Set;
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
import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class IMM_MassImmsAction extends BaseAction{	
    
	public static String eventId = "";
	public static String cohortId = "";
	
	public static void MassImms(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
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
				  iMMPage258.click_ImmunizationProfileLink(properties);
			  } catch (ElementNotVisibleException e1)
			  {
				  iMMPage258.click_ImmunizationsLink(properties);
				  Thread.sleep(properties.waitShort);
				  iMMPage258.click_ImmunizationProfileLink(properties);
			  } catch (NoSuchElementException e1)
			  { 
				  try {
				  iMMPage.click_ImmunizationProfileLink(properties);
				  } catch (ElementNotVisibleException e2)
				  {
					  iMMPage.click_ImmunizationsLink(properties);
					  Thread.sleep(properties.waitShort);
					  iMMPage.click_ImmunizationProfileLink(properties);
				  }
				  catch (ElementNotInteractableException e2)
				  {
					  iMMPage.click_ImmunizationsLink(properties);
					  Thread.sleep(properties.waitShort);
					  iMMPage.click_ImmunizationProfileLink(properties);
				  }
			  }
			  
			  if(Util.isAlertPresent(driver)){
		            System.out.println(Util.isAlertPresent(driver));
		            properties.driver.switchTo().alert().accept();
		            Thread.sleep(properties.waitLong * 2);
		        }
			  
			  if(imms.verifyPresent_ImmunizationsLabel(driver, properties)!= null) {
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
			  if(imms.verifyPresent_ForecastByAgentButton(driver, properties)!= null) {
				  imms.click_ForecastByAgentButton_JavascriptExecutor(driver, properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Click Refresh Forecast button";
			  if(imms.verifyPresent_RefreshForecastButton(driver, properties)!= null) {
				  imms.click_RefreshForecastButton_JavascriptExecutor(driver, properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }   
			  
			  action = "Navigate to Mass Immunization event Page";
			  //For new UI use below code
			  try {
				  iMMPage.click_MassImmunizationEventsLink(properties);
			  } catch (ElementNotVisibleException e1)
			  {
				  iMMPage.click_ImmunizationsLink(properties);
				  Thread.sleep(properties.waitShort);
				  iMMPage.click_MassImmunizationEventsLink(properties);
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
			  if(massImms.verifyPresent_CreateButton(driver, properties)!= null) {
				  massImms.click_CreateButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  //Thread.sleep(Properties.waitShort);
			  
			  action = "Verify Mass Imms Create page displays";
			  if(massImms.verifyPresent_CreateLabel(driver, properties)!= null) {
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
			  if(massImms.verifyPresent_EventTitleTextBox(driver, properties)!= null) {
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
			  if(massImms.verifyPresent_CalendarButton(driver, properties)!= null) {
				  massImms.click_CalendarButton(properties);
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
			  
			  if(massImms.verifyPresent_EventTypeButton(driver, properties)!= null) {
				  massImms.click_EventTypeButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  //Thread.sleep(Properties.waitLong);
			  
			  massImms.waitForDisabledElement(driver, massImms.getElement_EventTypeLabel(driver, properties), properties);
			  action = "Select Event type";
			  if(massImms.verifyPresent_EventTypeLabel(driver, properties)!= null) {
				  massImms.click_EventTypeLabel(properties);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  //Thread.sleep(Properties.waitLong);
			  action = "Click Add agent button";
			  massImms.waitForDisabledElement(driver, massImms.getElement_AddAgentButton(driver, properties), properties);
			  if(massImms.verifyPresent_AddAgentButton(driver, properties)!= null) {
				  massImms.click_AddAgentButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  //Thread.sleep(Properties.waitShort);
			  
			  action = "Verify Add agent window displays";
			  if(massImms.verifyPresent_AddAgentLabel(driver, properties)!= null) {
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
			  if(massImms.verifyPresent_AgentButton(driver, properties)!= null) {
				  massImms.click_AgentButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Select agent";
			  massImms.waitForDisabledElement(driver, massImms.getElement_AgentList(driver, properties), properties);
			  if(massImms.verifyPresent_AgentList(driver, properties)!= null) {
				  //massImms.click_AgentLabel(properties);
				    WebElement agentsList = massImms.getElement_AgentList(driver, properties);
			    	List<WebElement> options = agentsList.findElements(By.xpath("//following::li"));
			    	for (WebElement option : options) 
			    	{
			    		if (option.getText().equalsIgnoreCase("Tdap-IPV")) {
			    			option.click();
			    	        break;}
			    	}
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Click select Lot Number button";
			  
			  if(massImms.verifyPresent_LotNumberButton(driver, properties)!= null) {
				  massImms.waitForDisabledElement(driver, massImms.getElement_LotNumberButton(driver, properties), properties);
				  massImms.click_LotNumberButton_JavascriptExecutor(driver, properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Select Lot Number";
			  massImms.waitForDisabledElement(driver, massImms.getElement_LotNumberLabel(driver, properties), properties);

			  if(massImms.verifyPresent_LotNumberLabel(driver, properties)!= null) {
				  massImms.click_LotNumberLabel_JavascriptExecutor(driver, properties);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Click select route button";
			  massImms.waitForDisabledElement(driver, massImms.getElement_RouteButton(driver, properties), properties);
			  if(massImms.verifyPresent_RouteButton(driver, properties)!= null) {
				  massImms.click_RouteButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Select route";
			  massImms.waitForDisabledElement(driver, massImms.getElement_RouteLabel(driver, properties), properties);
			  if(massImms.verifyPresent_RouteLabel(driver, properties)!= null) {
				  massImms.click_RouteLabel(properties);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  
			  //Thread.sleep(Properties.waitLong);
			  massImms.waitForDisabledElement(driver, massImms.getElement_ReasonButton(driver, properties), properties);
			  action = "Click select Reason button";
			  if(massImms.verifyPresent_ReasonButton(driver, properties)!= null) {
				  massImms.click_ReasonButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Select Reason";
			  massImms.waitForDisabledElement(driver, massImms.getElement_ReasonLabel(driver, properties), properties);
			  if(massImms.verifyPresent_ReasonLabel(driver, properties)!= null) {
				  massImms.getElement_ReasonLabel(driver, properties).click();
				 // massImms.getElement_ReasonLabel().sendKeys(Keys.ENTER);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Click Apply agent button";
			  massImms.waitForDisabledElement(driver, massImms.getElement_ApplyAgentButton(driver, properties), properties);
			  if(massImms.verifyPresent_ApplyAgentButton(driver, properties)!= null) {
				  massImms.click_ApplyAgentButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify agent selected for event";
			  if(massImms.verifyPresent_SelectAgentRadioButton(driver, properties)!= null) {
				 test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  action = "Click Add provider button";
			  if(massImms.verifyPresent_AddProviderButton(driver, properties)!= null) {
				  massImms.click_AddProviderButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify Add Provider window displays";
			  if(massImms.verifyPresent_AddProviderLabel(driver, properties)!= null) {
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
			  if(massImms.verifyPresent_ProviderTextBox(driver, properties)!= null) {
				  massImms.fill_ProviderTextBox("xxSupport", 100);
				  //Thread.sleep(Properties.waitLong*2);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Select Provider";
			  if(massImms.verifyPresent_ProviderLabel(driver, properties)!= null) {
				  massImms.waitForDisabledElement(driver, massImms.getElement_ProviderLabel(driver, properties), properties);
				  massImms.click_ProviderLabel(properties);
				  //Thread.sleep(Properties.waitLong);
				  test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Click Apply provider button";
			  if(massImms.verifyPresent_ApplyProviderButton(driver, properties)!= null) {
				  massImms.click_ApplyProviderButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify provider selected for event";
			  if(massImms.verifyPresent_SelectProviderRadioButton(driver, properties)!= null) {
				 test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - selected");
		     } 
			  
			  action = "Click save button";
			  if(massImms.verifyPresent_SaveButton(driver, properties)!= null) {
				  massImms.click_SaveButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  Thread.sleep(properties.waitShort);
			  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60)); 
			  WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//*[@id='infoMessage_container']/div/div/div[2]/span")));
			  
			  action = "Verify event saved successfully";
			  if(massImms.verifyPresent_EventSavedLabel(driver, properties)!= null) {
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
			  if(massImms.verifyPresent_SearchClientButton(driver, properties)!= null) {
				  massImms.click_SearchClientButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Search Client Page [Enter Lastname]";
			  if(massImms.verifyPresent_LastNameTextBox(driver, properties)!= null) {
				  massImms.waitForDisabledElement(driver, massImms.getElement_LastNameTextBox(driver, properties), properties);
				  massImms.fill_LastNameTextBox(Client.LastName,100);
				  test.pass(action + " "+ Client.LastName + " - entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Search Client Page [Enter Firstname]";
			  if(massImms.verifyPresent_FirstNameTextBox(driver, properties)!= null) {
				  massImms.fill_FirstNameTextBox(Client.FirstName,100);
				  test.pass(action + " "+ Client.FirstName +" - entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Select DOB radio button";
			  if(massImms.verifyPresent_DOBRadioButton(driver, properties)!= null) {
				/* massImms.select_DOBRadioButton(); 
				 if(!massImms.isChecked_DOBRadioButton())
				     massImms.getElement_DOBRadioButton().click();
				 if(!massImms.isChecked_DOBRadioButton()) */
				   ((JavascriptExecutor) driver).executeScript("arguments[0].click();", massImms.getElement_DOBRadioButton(driver, properties));
				// if(!massImms.isChecked_DOBRadioButton())
				//	 massImms.getElement_DOBRadioButton().sendKeys(Keys.ENTER);
				 Thread.sleep(properties.waitShort);
				 //massImms.select_DOBRadioButton();
				 test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not selected");
		     } 
			  
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Enter DOB";
			  massImms.waitForDisabledElement(driver, massImms.getElement_DOBTextBox(driver, properties), properties);
			  if(massImms.verifyPresent_DOBTextBox(driver, properties)!= null) {
				  massImms.fill_DOBTextBox(Client.DOB_YYYYMMDD,100);
				  test.pass(action + " "+ Client.DOB_YYYYMMDD + " - entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Click search button";
			  if(massImms.verifyPresent_SearchButton(driver, properties)!= null) {
				  massImms.click_SearchButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  Thread.sleep(properties.waitLong);
			  
			  action = "Verify search client displays result";
			  if(massImms.verifyPresent_TotalLabel(driver, properties)!= null) {
				   test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Select client";
			  if(massImms.verifyPresent_SelectClientCheckBox(driver, properties)!= null) {
				 massImms.select_SelectClientCheckBox(properties); 
				 test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not selected");
		     } 
			  
			  action = "Click select and return button";
			  if(massImms.verifyPresent_SelectReturnButton(driver, properties)!= null) {
				  massImms.click_SelectReturnButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Click save button";
			  if(massImms.verifyPresent_SaveButton(driver, properties)!= null) {
				  massImms.waitForDisabledElement(driver, massImms.getElement_SaveButton(driver, properties), properties);
				  massImms.click_SaveButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  Thread.sleep(properties.waitLong);
			  //WebDriverWait wait = new WebDriverWait(driver, 30); 
			  element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//*[@id='infoMessage_container']/div/div/div[2]/span")));
			  
			  action = "Verify event updated successfully";
			  if(massImms.verifyPresent_EventUpdatedLabel(driver, properties)!= null) {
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
			  if(massImms.verifyPresent_EventIDLabel(driver, properties)!= null) {
				  eventId = massImms.getText_EventIDLabel();
				  test.pass(action + " " + eventId + " - copied");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Click worksheet button";
			  if(massImms.verifyPresent_WorkSheetButton(driver, properties)!= null) {
				  massImms.click_WorkSheetButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  Thread.sleep(properties.waitLong);
			  
			  action = "Verify event worksheet displays";
			  if(massImms.verifyPresent_WorkSheetLabel(driver, properties)!= null) {
				  if(massImms.verifyText_WorkSheetLabel(massImms.defaultvalue_WorkSheetLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + massImms.getText_WorkSheetLabel() 
					  				+ "] doesn't match expected [" + massImms.defaultvalue_WorkSheetLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  Thread.sleep(properties.waitLong);
			  action = "Select client on worksheet";
			  if(massImms.verifyPresent_SelectClientWorksheetCheckBox(driver, properties)!= null) {
				 massImms.select_SelectClientWorksheetCheckBox(properties); 
				 test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not selected");
		     } 
			  
			  Thread.sleep(properties.waitLong);
			  
			  action = "Click Assess and Immunize button";
			  if(massImms.verifyPresent_AssessImmunizeButton(driver, properties)!= null) {
				  massImms.click_AssessImmunizeButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  action = "Verify Assess and Immunize page displays";
			  if(massImms.verifyPresent_AssessImmunizeLabel(driver, properties)!= null) {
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
			  if(massImms.verifyPresent_RecordConsentButton(driver, properties)!= null) {
				  massImms.click_RecordConsentButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  Thread.sleep(properties.waitLong);
			  
			  action = "Verify record consent window displays";
			  if(massImms.verifyPresent_RecordConsentLabel(driver, properties)!= null) {
				   test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  Thread.sleep(properties.waitLong);
			  
			  action = "Select agent for consent";
			  if(massImms.verifyPresent_SelectAgentForConsentCheckBox(driver, properties)!= null) {
				 massImms.select_SelectAgentForConsentCheckBox(properties); 
				 test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not selected");
		     } 
			  
			  Thread.sleep(properties.waitShort);
			  action = "Click save consent button";
			  if(massImms.verifyPresent_SaveConsentButton(driver, properties)!= null) {
				  massImms.click_SaveConsentButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  Thread.sleep(properties.waitShort);
			  
			  element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//*[@id='infoMessage_container']/div/div/div[2]/span")));
			  
			  action = "Verify consent saved successfully";
			  if(massImms.verifyPresent_ConsentSavedLabel(driver, properties)!= null) {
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
			  if(massImms.verifyPresent_RecordImmsButton(driver, properties)!= null) {
				  massImms.click_RecordImmsButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     } 
			  
			  Thread.sleep(properties.waitLong);
			  
			  action = "Verify record imms window displays";
			  if(massImms.verifyPresent_RecordImmsLabel(driver, properties)!= null) {
				   test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  //((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
			  
			  Thread.sleep(properties.waitLong);
			  
			  action = "Select agent for imms";
			  if(massImms.verifyPresent_SelectAgentForImmCheckBox(driver, properties)!= null) {
				 massImms.select_SelectAgentForImmCheckBox(properties); 
				 test.pass(action + " - selected");
			 }else {
			  test.fail(action + " - not selected");
		     } 
			  
			  Thread.sleep(properties.waitLong);
			  
			  action = "Click site button";
			  if(massImms.verifyPresent_SiteButton(driver, properties)!= null) {
				  wait.until(ExpectedConditions.elementToBeClickable(massImms.getElement_SiteButton(driver, properties)));
				  massImms.click_SiteButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  Thread.sleep(properties.waitShort);
			  
			  action = "Click site label";
			  if(massImms.verifyPresent_SiteLabel(driver, properties)!= null) {
				  massImms.click_SiteLabel(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  Thread.sleep(properties.waitShort);
			  
			  action = "Click save imms button";
			  if(massImms.verifyPresent_SaveImmsButton(driver, properties)!= null) {
				  massImms.click_SaveImmsButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  Thread.sleep(properties.waitShort);
			  if(massImms.getElement_ConfirmButton(driver, properties) != null)
			    {
				  massImms.click_ConfirmButton(properties);
			     }
			   
			  
			  //Thread.sleep(properties.waitShort);
			  
			  //element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//*[@id='infoMessage_container']/div/div/div[2]/span")));
			  element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//*[@id='infoMessage_container']")));
			  action = "Verify immunizations saved successfully";
			  if(massImms.verifyPresent_ImmsSavedLabel(driver, properties)!= null) {
				  if(massImms.verifyText_ImmsSavedLabel(massImms.defaultvalue_ImmsSavedLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + massImms.getText_ImmsSavedLabel() 
					  				+ "] doesn't match expected [" + massImms.defaultvalue_ImmsSavedLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  Thread.sleep(properties.waitShort);
			  action = "Click return button";
			  if(massImms.verifyPresent_ReturnButton(driver, properties)!= null) {
				  massImms.click_ReturnButton(properties);
				  test.pass(action + " - clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  Thread.sleep(properties.waitShort);
			  
			  action = "Copy Cohort ID";
			  if(massImms.verifyPresent_CohortIDLabel(driver, properties)!= null) {
				  cohortId = massImms.getText_CohortIDLabel();
				  test.pass(action + " " + cohortId + " - copied");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			try
			{
			if(massImms.verifyPresent_CloseRecordImmButton(driver, properties)!= null)
				massImms.click_CloseRecordImmButton(properties);
			 }
			catch(ElementNotVisibleException e1) {}
			try
			{
			if(massImms.verifyPresent_CloseRecordConsentButton(driver, properties)!= null)
				massImms.click_CloseRecordConsentButton(properties);
			 }
			catch(ElementNotVisibleException e2){}
			massImms.click_ReturnButton(properties);
			throw e;
		}
	}
	
}
