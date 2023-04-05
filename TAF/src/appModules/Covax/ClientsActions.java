package appModules.Covax;

import java.time.LocalDate;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;
import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import pageObjects.BasePage.IdentifierType;
import utility.Properties;


public class ClientsActions extends BaseAction{
	
	private static ca.moh.panorama.client.Client ClientAutoGen = null;
	public static void createNewClient(WebDriver driver, Properties properties, ExtentTest test, String firstName,String lastName,String DOB,String gender) {
		ca.moh.panorama.client.ClientGenerator clientGen = new ca.moh.panorama.client.ClientGenerator();
		ClientAutoGen = clientGen.getClient();
		String action = "";
		try {
			pageObjects.Covax.Client Clients = (pageObjects.Covax.Client)BasePage.getWebPage(pageObjects.Covax.Client.PAGE, driver);
			//From Clients tab				
		/*	action = "Click create new client button";
			if(Clients.verifyPresent_NewButton(driver, properties)!=null) {
				  Clients.click_NewButton_JavascriptExecutor(driver, properties);
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			   Thread.sleep(properties.waitShort);
			 //For Sys Admin
				if(Clients.verifyPresent_NewClientLabel(driver, properties)!=null) {
					action = "Select client option";
					if(Clients.verifyPresent_ClientLabel(driver, properties)!=null) {
					  Clients.click_ClientLabel_JavascriptExecutor(driver, properties);
					  test.pass(action);
					}else {
					  test.fail(action + " - not present");
					}
					//Thread.sleep(properties.waitShort*2);
					action = "Click Next button";
					if(Clients.verifyPresent_NextButton(driver, properties)!=null) {
					  Clients.click_NextButton_JavascriptExecutor(driver, properties);
					  test.pass(action);
					}else {
					  test.pass(action + " - not present");
					}
				}
				
				Thread.sleep(properties.waitShort*2); */
						
			if (gender.equals("!RANDOM!")) {
				gender = (!ClientAutoGen.getGender().equalsIgnoreCase("M")
							&& !ClientAutoGen.getGender().equalsIgnoreCase("F") ? "O" : ClientAutoGen.getGender());
				Client.Sex_MFO = gender;
			  }
			  
			if(!Client.LastName.equals("!RANDOM!")) {
				lastName = Client.LastName;
			}
			else {
			  lastName = ClientAutoGen.getLastName().replaceAll("ON", "XXSupport");
			  Client.LastName = lastName;
		    }
			  
			  if (firstName.equals("!RANDOM!")) {
				  firstName = "XXSupport" + ClientAutoGen.getFirstName();
				  Client.FirstName = firstName;
			  }
			  
			  if (DOB.equals("!RANDOM!")) {
				  
				  LocalDate startDate = LocalDate.of(1990, 1, 1); //start date
				    long start = startDate.toEpochDay();
				    
				    LocalDate endDate = LocalDate.of(2020, 1, 1); //end date
				    
				    long end = endDate.toEpochDay();
				    
				    long randomEpochDay = ThreadLocalRandom.current().longs(start, end).findAny().getAsLong();
				    
				    DOB = String.valueOf(LocalDate.ofEpochDay(randomEpochDay));
				    Client.DOB_YYYYMMDD = DOB;
				  
			  }
			  
			    action = "Enter first name";
				if(Clients.verifyPresent_FirstNameTextBox(driver, properties)!=null) {
					  
					  Clients.fill_FirstNameTextBox(firstName,2000);
					  test.pass(action + " "+ firstName +" - entered");
				  }else {
					  test.fail(action + " - not present");
				  } 
			  Thread.sleep(properties.waitShort);
			  action = "Enter last name";
				if(Clients.verifyPresent_LastNameTextBox(driver, properties)!=null) {
					  Clients.fill_LastNameTextBox(lastName,2000);
					  test.pass(action + " "+ lastName +" - entered");
				  }else {
					  test.fail(action + " - not present");
				  } 
			  action = "Enter HCN";
			     if(Clients.verifyPresent_HCNTextBox(driver, properties)!=null) {
				       Clients.fill_HCNTextBox(Client.HCN,2000);
				       test.pass(action + " "+ Client.HCN +" - entered");
			      }else {
				       test.fail(action + " - not present");
			  } 
			  action = "Enter DOB";
			  //((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 2);", Clients.getElement_DOBTextBox(driver, properties));
				if(Clients.verifyPresent_DOBTextBox(driver, properties)!=null) {
					   Clients.fill_DOBTextBox(DOB,2000);
//					   test.pass(action + " "+ DOB +" - entered");
				  }else {
					  test.fail(action + " - not present");
				  }
			
			 long value = (long) Math.floor(Math.random() * 9_000_000_000L) + 1_000_000_000L;
		/*	 action = "Enter home phone";
				if(Clients.verifyPresent_HomePhoneTextBox(driver, properties)!=null) {
					  Clients.fill_HomePhoneTextBox(String.valueOf(value),100);
					  test.pass(action + " "+ value +" - entered");
				  }else {
					  test.fail(action + " - not present");
				  } */
			 action = "Select Gender";
				  if(Clients.verifyPresent_GenderLabel(driver, properties)!= null) {
					  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 2);", Clients.getElement_GenderLabel(driver, properties));
					  Clients.click_GenderLabel(properties);
					  Thread.sleep(properties.waitShort);
					  //clientSearchPage.select_GenderDropDown(gender);
					  if(gender.equalsIgnoreCase("F"))
						  Clients.click_FemaleLabel(properties);
					  if(gender.equalsIgnoreCase("M"))
						  Clients.click_MaleLabel(properties);
					  if(gender.equalsIgnoreCase("O"))
						  Clients.click_OtherLabel(properties);
					  if(gender.equalsIgnoreCase("Unknown"))
						  Clients.click_UnknownLabel(properties);
					  //Clients.click_DuplicateKeyTextBox(properties);
					  Thread.sleep(properties.waitShort);
					  test.pass(action + " "+ gender + " - selected");
				  }else {
					  test.fail(action + " - not present");
				  }
				  
			action = "Select consent checkbox";
				  if(Clients.verifyPresent_ConsentLabel(driver, properties)!= null) {
					  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 2);", Clients.getElement_ConsentLabel(driver, properties));
					  Clients.click_ConsentLabel(properties);
					  //Thread.sleep(properties.waitShort);
					  test.pass(action + " - selected");
				  }else {
					  test.fail(action + " - not present");
				  }
			      
			  Thread.sleep(properties.waitShort);
			  action = "Click Save button";
				if(Clients.verifyPresent_SaveButton(driver, properties)!=null) {
					  Clients.click_SaveButton(properties);
					  Thread.sleep(properties.waitShort);
					  if(Clients.getText_PersonAccountLabel().contains(lastName)) {
							 test.pass(action + "-verified");
							 }
							 else {
								 test.fail(action);
							 }
				  }else {
					  test.fail(action + " - not present");
				  }
			  
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail("New client not created");
			e.printStackTrace();
		}
		
	}
	
	public static void navigateToClientsTab(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		
		try{
			pageObjects.Covax.Client Client = (pageObjects.Covax.Client)BasePage.getWebPage(pageObjects.Covax.Client.PAGE, driver);
			//((JavascriptExecutor)driver).executeScript("arguments[0].blur();", modules.getElement_SearchButton(driver, properties));
			action = "Navigate to clients tab";
			
			Client.click_ClientsTabLabel_JavascriptExecutor(driver, properties);
			test.pass(action + " - pass");
			
			}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateToClientSearchTab(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		
		try{
			pageObjects.Covax.ClientSearch clientSearch = (pageObjects.Covax.ClientSearch)BasePage.getWebPage(pageObjects.Covax.ClientSearch.PAGE, driver);
			//((JavascriptExecutor)driver).executeScript("arguments[0].blur();", modules.getElement_SearchButton(driver, properties));
			action = "Navigate to clients tab";
			
			clientSearch.click_ClientSearchTabLabel_JavascriptExecutor(driver, properties);
			test.pass(action + " - pass");
			
			}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void searchClient(WebDriver driver, Properties properties, ExtentTest test, String lastName) {
		ca.moh.panorama.client.ClientGenerator clientGen = new ca.moh.panorama.client.ClientGenerator();
		ClientAutoGen = clientGen.getClient();
		
		String action = "";
		try {
			navigateToClientSearchTab(driver, properties, test);
			pageObjects.Covax.ClientSearch clientSearch = (pageObjects.Covax.ClientSearch)BasePage.getWebPage(pageObjects.Covax.ClientSearch.PAGE, driver);
			pageObjects.Covax.Client Clients = (pageObjects.Covax.Client)BasePage.getWebPage(pageObjects.Covax.Client.PAGE, driver);
			
			action = "Verify client search page HCN Textbox";
			if(clientSearch.verifyPresent_HCNTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
				
			action = "Verify client search page HCN Unavailable Checkbox";
			if(clientSearch.verifyPresent_HCNUnavailableCheckBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify client search page Search client button";
			if(clientSearch.verifyPresent_SearchClientButton(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			Thread.sleep(properties.waitShort);
			action = "Verify client search page Create New client button";
			if(clientSearch.verifyPresent_CreateNewClientButton(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify client search page Clear button";
			if(clientSearch.verifyPresent_ClearButton(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			if(Client.HCN == null)
			Client.HCN = ClientAutoGen.getHealthCardNumber();
			action = "Enter HCN";
			if(clientSearch.verifyPresent_HCNTextBox(driver, properties)!=null) {
				  clientSearch.fill_HCNTextBox(Client.HCN,2000);
				  test.pass(action + " " + Client.HCN + " entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Click Search client button";
			if(clientSearch.verifyPresent_SearchClientButton(driver, properties)!=null) {
				  clientSearch.click_SearchClientButton_JavascriptExecutor(driver, properties);
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			 Thread.sleep(properties.waitShort);
			 
			 if(clientSearch.verifyPresent_ClientSearchResultsLabel(driver, properties) !=null) {
				 action = "Select existing client";
				 //String clientNameLinkXpath = "//lightning-formatted-url[@data-navigation='enable']/a[contains(text(),'" + Client.FirstName + " " + Client.LastName +"')]";
				 //String clientNameLinkXpath = "//lightning-formatted-url[@data-navigation='enable']";
				 try {
				 clientSearch.click_ClientNameLink_JavascriptExecutor(driver, properties);
				 for(String winHandle : driver.getWindowHandles()){
					    driver.switchTo().window(winHandle);
				}
				 test.pass(action);
				 } catch(Exception e) {
					 test.fail(action + " - not present"); 
				 }
			 }
			 else 
			 {
			 action = "Verify search client form display";
				if(clientSearch.verifyPresent_SearchClientLabel(driver, properties)!=null) {
					  test.pass(action);
				  }else {
					  test.fail(action + " - not present");
				  }			
			
				
			  
			  if (lastName.equals("!RANDOM!")) {
				  lastName = ClientAutoGen.getLastName().replaceAll("ON", "XXSupport");
				  Client.LastName = lastName;
			  }
			  
			  
			  action = "Enter last name";
				if(clientSearch.verifyPresent_LastNameTextBox(driver, properties)!=null) {
					clientSearch.fill_LastNameTextBox(lastName,2000);
					  test.pass(action + " "+ lastName +" - entered");
				  }else {
					  test.fail(action + " - not present");
				  } 
			  		      
				action = "Click Next button";
				if(clientSearch.verifyPresent_NextButton(driver, properties)!=null) {
					  clientSearch.click_NextButton_JavascriptExecutor(driver, properties);
					  test.pass(action);
				  }else {
					  test.fail(action + " - not present");
				  }
				 Thread.sleep(properties.waitShort);
				 
				 action = "Verify search client in Provincial Registry message display";
					if(clientSearch.verifyPresent_ProvincialRegistryLabel(driver, properties)!=null) {
						  test.pass(action);
					  }else {
						  test.fail(action + " - not present");
					  }	
					
					action = "Click Next button";
					if(clientSearch.verifyPresent_NextButton(driver, properties)!=null) {
						  clientSearch.click_NextButton_JavascriptExecutor(driver, properties);
						  test.pass(action);
					  }else {
						  test.fail(action + " - not present");
					  }
					 Thread.sleep(properties.waitShort);
					 
				 action = "Verify search client in No Record Found message display";
					if(clientSearch.verifyPresent_NoRecordFoundLabel(driver, properties)!=null) {
						  test.pass(action);
					  }else {
						  test.fail(action + " - not present");
					  }	
					
				action = "Click Next button";
				if(clientSearch.verifyPresent_NextButton(driver, properties)!=null) {
					  clientSearch.click_NextButton_JavascriptExecutor(driver, properties);
					  test.pass(action);
				  }else {
					  test.fail(action + " - not present");
				  }
				
				 Thread.sleep(properties.waitShort);
				 
				 action = "Verify New Client form display";
					if(Clients.verifyPresent_NewClientLabel(driver, properties)!=null) {
						  test.pass(action);
					  }else {
						  test.fail(action + " - not present");
					  }	
			 	}
			  
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail("New client not created");
			e.printStackTrace();
		}
		
	}
}
