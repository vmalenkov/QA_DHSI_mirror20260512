package appModules.CCM;

import java.time.LocalDate;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
//import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;

import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import pageObjects.BasePage.IdentifierType;
import utility.Properties;

//import utility.ExcelUtils;

public class ClientsActions extends BaseAction{
	
	private static ca.moh.panorama.client.Client ClientAutoGen = null;
	public static void createNewClient(WebDriver driver, Properties properties, ExtentTest test, String dataRowNumber, String gender,String lastName,String firstName,String DOB,
            String streetNb,String streetName,String city,String postalCode,String PHU) {
		ca.moh.panorama.client.ClientGenerator clientGen = new ca.moh.panorama.client.ClientGenerator();
		ClientAutoGen = clientGen.getClient();
		String action = "";
		try {
			pageObjects.CCM.Clients Clients = (pageObjects.CCM.Clients)BasePage.getWebPage(pageObjects.CCM.Clients.PAGE, driver);
			action = "Click create new client button";
			if(Clients.verifyPresent_NewButton(driver, properties)!=null) {
				  Clients.click_NewButton_JavascriptExecutor(driver, properties);
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			   Thread.sleep(properties.waitShort*2);
				action = "Select client option";
				if(Clients.verifyPresent_NewClientLabel(driver, properties)!=null) {
				  Clients.click_NewClientLabel_JavascriptExecutor(driver, properties);
				  test.pass(action);
				}else {
				  test.fail(action + " - not present");
				}
				Thread.sleep(properties.waitShort);
				action = "Click Next button";
				if(Clients.verifyPresent_NextButton(driver, properties)!=null) {
				  Clients.click_NextButton_JavascriptExecutor(driver, properties);
				  test.pass(action);
				}else {
				  test.pass(action + " - not present");
				}
				Thread.sleep(properties.waitShort*2);
						
			if (gender.equals("!RANDOM!")) {
				gender = (!ClientAutoGen.getGender().equalsIgnoreCase("M")
							&& !ClientAutoGen.getGender().equalsIgnoreCase("F") ? "O" : ClientAutoGen.getGender());
				Client.Sex_MFO = gender;
				//ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "One", gender);
			  }
			  
			  if (lastName.equals("!RANDOM!")) {
				  lastName = ClientAutoGen.getLastName().replaceAll("ON", "XXSupport");
				  Client.LastName = lastName;
				  //ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "Two", lastName);
			  }
			  
			  if (firstName.equals("!RANDOM!")) {
				  firstName = "XXSupport" + ClientAutoGen.getFirstName();
				  Client.FirstName = firstName;
				 // ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "Three", firstName);
			  }
			  
			  if (DOB.equals("!RANDOM!")) {
				  //DOB = simpleDateFormat.format(simpleDateFormat.parse(ClientAutoGen.getDateOfBirth()));
				  LocalDate startDate = LocalDate.of(1990, 1, 1); //start date
				    long start = startDate.toEpochDay();
				    //System.out.println(start);
				    LocalDate endDate = LocalDate.of(2005, 1, 1); //end date
				    //LocalDate endDate = LocalDate.now(); //end date
				    long end = endDate.toEpochDay();
				    //System.out.println(start);

				    long randomEpochDay = ThreadLocalRandom.current().longs(start, end).findAny().getAsLong();
				    //System.out.println(LocalDate.ofEpochDay(randomEpochDay)); 
				    DOB = String.valueOf(LocalDate.ofEpochDay(randomEpochDay));
				    Client.DOB_YYYYMMDD = DOB;
				  //ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "Four", DOB);
			  }
			  
			  if (streetNb.equals("!RANDOM!")) {
				  streetNb = ClientAutoGen.getAddressStreetNum().replace('"', ' ').trim();
				 // ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "Five", streetNb);
			  }
			  
			  if (streetName.equals("!RANDOM!")) {
				  streetName = ClientAutoGen.getAddressStreetName().replace('"', ' ').trim();
				 // ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "Six", streetName);
			  }
			  
			  if (city.equals("!RANDOM!")) {
				  city = ClientAutoGen.getAddressCity().replace('"', ' ').trim();
				 // ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "Seven", city);
			  }
			  
			  if (postalCode.equals("!RANDOM!")) {
				  postalCode = ClientAutoGen.getAddressPostalCode().replace('"', ' ').trim();
				 // ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "Eight", postalCode);
			  }
			  
			  action = "Enter first name";
				if(Clients.verifyPresent_FirstNameTextBox(driver, properties)!=null) {
					  //Clients.click_FirstNameTextBox(properties);
					  Clients.fill_FirstNameTextBox("",2000);
					  //Clients.getElement_FirstNameTextBox(driver, properties).sendKeys(firstName);
					  ((JavascriptExecutor)driver).executeScript("arguments[0].value='" + firstName + "';", Clients.getElement_FirstNameTextBox(driver, properties));
					  Thread.sleep(properties.waitShort*2);
					  Clients.getElement_FirstNameTextBox(driver, properties).sendKeys(Keys.ENTER);
					  test.pass(action + " "+ firstName +" - entered");
				  }else {
					  test.fail(action + " - not present");
				  } 
			  Thread.sleep(properties.waitShort*2);
			  action = "Enter last name";
				if(Clients.verifyPresent_LastNameTextBox(driver, properties)!=null) {
					  Clients.fill_LastNameTextBox(lastName,2000);
					  test.pass(action + " "+ lastName +" - entered");
				  }else {
					  test.fail(action + " - not present");
				  } 
			  action = "Enter DOB";
				if(Clients.verifyPresent_DOBTextBox(driver, properties)!=null) {
					  Clients.fill_DOBTextBox(DOB,100);
					  test.pass(action + " "+ DOB +" - entered");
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
				  if(Clients.verifyPresent_GenderList(driver, properties)!= null) {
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
					  Clients.click_DuplicateKeyTextBox(properties);
					  Thread.sleep(properties.waitShort);
					  test.pass(action + " "+ gender + " - selected");
				  }else {
					  test.fail(action + " - not present");
				  }
			      if(!PHU.equals("") && !PHU.equals(null))
			      {
				  action = "Enter PHU";
					if(Clients.verifyPresent_PHUTextBox(driver, properties)!=null) {
						  Clients.fill_PHUTextBox(PHU,100);
						  Thread.sleep(properties.waitShort);
						  String searchResult = ".//strong[contains(text(),'" + PHU + "')]";
						  WebElement searchList = driver.findElement(By.xpath(searchResult));
						  Thread.sleep(properties.waitShort);
						  searchList.click();
						  test.pass(action + " "+ PHU +" - entered");
					  }else {
						  test.fail(action + " - not present");
					  }
			      }
			  Thread.sleep(properties.waitShort);
			  action = "Click Save button";
				if(Clients.verifyPresent_SaveButton(driver, properties)!=null) {
					  Clients.click_SaveButton_JavascriptExecutor(driver, properties);
					  test.pass(action);
				  }else {
					  test.fail(action + " - not present");
				  }
			  
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail("New client not created");
			e.printStackTrace();
		}
		
	}
	
	public static void SearchClient(WebDriver driver,Properties properties, ExtentTest test, String searchString) throws Exception{
		String action = "";
		String linkText="";
		try{
			pageObjects.CCM.Modules modules = (pageObjects.CCM.Modules)BasePage.getWebPage(pageObjects.CCM.Modules.PAGE, driver);
			//((JavascriptExecutor)driver).executeScript("arguments[0].blur();", modules.getElement_SearchButton(driver, properties));
			action = "Search Client";
			appModules.CCM.ModulesAction.GlobalSearch(driver, properties, test, searchString);
			Thread.sleep(properties.waitShort);
			String clientLinkXPATH = ".//a[@title='" + searchString + "']";
			  WebElement clientTab = driver.findElement(By.xpath(clientLinkXPATH));
			  Thread.sleep(properties.waitShort);
			  clientTab.click();
			linkText = clientTab.getText();
			if(linkText.contains(searchString))
			test.pass(action + " "+searchString+" - searched");
			else {
				  test.fail(action + " - not present");
			 }
			}catch (Exception e){
			test.fail(action + linkText + "is not equal to "+ searchString +" - failed");
			throw e;
		}
	}
}
