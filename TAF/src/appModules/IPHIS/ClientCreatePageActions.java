package appModules.IPHIS;

import java.time.LocalDate;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import appModules.BaseAction;
import io.netty.util.internal.ThreadLocalRandom;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class ClientCreatePageActions extends BaseAction{
		
	private static ca.moh.panorama.client.Client ClientAutoGen = null;
		
	public static void verify_ClientCreate_Page(WebDriver driver, Properties properties, ExtentTest test) {
		String action = "";
		try {
			pageObjects.IPHIS.ClientCreate AddClient = (pageObjects.IPHIS.ClientCreate)BasePage.getWebPage(pageObjects.IPHIS.ClientCreate.PAGE, driver);
		
//				driver.switchTo().frame("mainFrame"); 
			switchToFrame(driver,properties,false,"mainFrame");
			
			action = "HN Textbox in add client page";
			if(AddClient.verifyPresent_HNTextBox(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			
			action = "HU DrowDown in add client page";
			if(AddClient.verifyPresent_HUDropDown(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
				
			action = "Last Name Textbox in add client page";
			if(AddClient.verifyPresent_LNTextBox(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			
			action = "First Name Textbox in add client page";
			if(AddClient.verifyPresent_FNTextBox(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			
			action = "Birth Date Textbox in add client page";
			if(AddClient.verifyPresent_DoBTextBox(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			
			action = "Gender DropDown in add client page";
			if(AddClient.verifyPresent_GenderDropDown(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }

			action = "Immigration and Other Link in add client page";
			if(AddClient.verifyPresent_ImmAndOtherLink(driver, properties)!=null) {
				  test.pass(action + " - verified");
		  
				  AddClient.click_ImmAndOtherLink_JavascriptExecutor(driver, properties);
				  action = "Immigration File Number Textbox in add client page under section[Immigration and Other]";
					if(AddClient.verifyPresent_ImmFileNumTextBox(driver, properties)!=null) {
						  test.pass(action + " - verified");
					  }else {
						  test.fail(action + " - not present");
					  }	
			  }else {
				  test.fail(action + " - not present");
			  }
			
			action = "First Nations Link in add client page";
			if(AddClient.verifyPresent_FirstNationsLink(driver, properties)!=null) {
				  test.pass(action + " - verified");
				  
				  AddClient.click_FirstNationsLink_JavascriptExecutor(driver, properties);
				  action = "Immigration File Number Textbox in add client page under section[First Nations]";
				  if(AddClient.verifyPresent_DIANDnumTextBox(driver, properties)!=null) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - not present");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
		
			action = "Save button in add client page";
			if(AddClient.verifyPresent_SaveButton(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }

		} catch (Exception e) {
			test.fail(action + " - verified failed: " + e.getMessage());	
			e.printStackTrace();
		}
	}
	
	public static void fillInValue_In_Client_Create(WebDriver driver, Properties properties, ExtentTest test, 
			String HCN, String firstName, String lastName, String DOB, String gender) {
			
		ca.moh.panorama.client.ClientGenerator clientGen = new ca.moh.panorama.client.ClientGenerator();
		ClientAutoGen = clientGen.getClient();
		String action = ""; int iWaitingTime_millisSeconds = 0;
		String stClient_Info="";
		try {
			pageObjects.IPHIS.ClientCreate AddClient = (pageObjects.IPHIS.ClientCreate)BasePage.getWebPage(pageObjects.IPHIS.ClientCreate.PAGE, driver);
			
			action = "HCN TextBox input";
			if (HCN.equals("!RANDOM!")) {
				HCN = ClientAutoGen.getHealthCardNumber();
			}
			AddClient.fill_HNTextBox(HCN, iWaitingTime_millisSeconds);
			properties.iPHIS_PC.setHN(HCN);
			test.pass(action + " - with value("+HCN+")");
			stClient_Info = "HCN("+HCN+"),";			
			
			if(properties.reportingLevel == 10) 
			{//for demo purpose, to waiting 1 second
				Thread.sleep(properties.waitShort*1);
			}
			
			action = "Last Name TextBox input";
			if (lastName.equals("!RANDOM!")) {
				  lastName = "Auto-"+ClientAutoGen.getLastName();
			  }
			AddClient.fill_LNTextBox(lastName, iWaitingTime_millisSeconds);
			properties.iPHIS_PC.setLN(lastName);
			test.pass(action + " - with value("+lastName+")");
			stClient_Info = stClient_Info+"lastName("+lastName+"),";
			
			action = "First Name TextBox input";
			if (firstName.equals("!RANDOM!")) {
				firstName = "Auto-"+ClientAutoGen.getFirstName();
			  }
			AddClient.fill_FNTextBox(firstName, iWaitingTime_millisSeconds);
			properties.iPHIS_PC.setFN(firstName);
			test.pass(action + " - with value("+firstName+")");
			stClient_Info = stClient_Info+"firstName("+firstName+"),";

			if(properties.reportingLevel == 10) 
			{//for demo purpose, to waiting 1 second
				Thread.sleep(properties.waitShort*1);
			}
			
			action = "Gender DropDown input";
			if (gender.equals("!RANDOM!")) {
				String charGender_UpperCase = ClientAutoGen.getGender().toUpperCase();	    
				switch (charGender_UpperCase) {
		        case "M": 
		        	gender = "MALE"; break;
		        case "F": 
		        	gender = "FEMALE"; break;
		        case "O": 
		        	gender = "OTHER"; break;
			  }
			}
			AddClient.select_GenderDropDown(gender, properties);
			properties.iPHIS_PC.setGender(gender);
			test.pass(action + " - with value("+gender+")");
			stClient_Info = stClient_Info+"Gender("+gender+"),";			
		
			action = "Birth Date TextBox input";
			if (DOB.equals("!RANDOM!")) {
				LocalDate startDate = LocalDate.of(1920, 1, 1); 
			    LocalDate endDate   = LocalDate.of(2023, 9, 12);     
			    long start = startDate.toEpochDay(); long end = endDate.toEpochDay();		    
			    long randomEpochDay = ThreadLocalRandom.current().longs(start, end).findAny().getAsLong();    
			    DOB = String.valueOf(LocalDate.ofEpochDay(randomEpochDay));
			  }
			AddClient.fill_DoBTextBox(DOB, iWaitingTime_millisSeconds);
			properties.iPHIS_PC.setDoB(DOB);
			test.pass(action + " - with value("+DOB+")");
			stClient_Info = stClient_Info+"DOB("+DOB+")";
			Util.printLog(null, "Add new client with following information==> "+stClient_Info, 4, properties);

			if(properties.reportingLevel == 10) 
			{//for demo purpose, to waiting 1 second
				Thread.sleep(properties.waitShort*1);
			}
		} catch (Exception e) {
			test.fail(action + " - failed: " + e.getMessage());	
			e.printStackTrace();
		}
	}

	public static void addClient(WebDriver driver, Properties properties, ExtentTest test) {
		String action = "";
		try {
			pageObjects.IPHIS.ClientCreate AddClient = (pageObjects.IPHIS.ClientCreate)BasePage.getWebPage(pageObjects.IPHIS.ClientCreate.PAGE, driver);
			
			action = "Add new Client by click Save button";
			AddClient.click_SaveButton_JavascriptExecutor(driver, properties);
			test.pass(action + " - pass");

			action = "Retrieve New Client Information from IPHIS UI";
			getNewClient_Info( driver,  properties,  test) ;  // JZ issue to locate New client info element ????
			test.pass(action + " - pass");
		} catch (Exception e) {
			test.fail(action + " - failed: " + e.getMessage());	
			e.printStackTrace();
		}
	}

	public static String getNewClient_Info(WebDriver driver, Properties properties, ExtentTest test) {
		String action = ""; 
		String stNewClient_Info = "";
		try {
			pageObjects.IPHIS.ClientCreate AddClient = (pageObjects.IPHIS.ClientCreate)BasePage.getWebPage(pageObjects.IPHIS.ClientCreate.PAGE, driver);
	
//				driver.switchTo().defaultContent();
////		    driver.switchTo().parentFrame();   //swithch[parentFrame] is not working here
//				driver.switchTo().frame("bottom"); 
			switchToFrame(driver,properties,true,"bottom");	
//				driver.switchTo().frame("topFrame"); 
			switchToFrame(driver,properties,false,"topFrame");
			
			action = "Newly added client in [add client] page with following values:";
			stNewClient_Info = AddClient.getText_NewClient_InfoWebElement(); 

			Util.printLog(null, "New client information from IPHIS UI ==> "+stNewClient_Info, 4, properties);
			test.pass(action + " - displayed");

			return stNewClient_Info;
		} catch (Exception e) {
			test.fail(action + " - failed: " + e.getMessage());	
			e.printStackTrace();
			return "";
		}
	}

}
