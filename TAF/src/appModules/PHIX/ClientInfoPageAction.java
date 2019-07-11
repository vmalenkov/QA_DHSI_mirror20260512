package appModules.PHIX;

//import java.awt.Robot;
//import java.awt.event.KeyEvent;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
//import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;
//import java.util.Iterator;
import java.util.List;
//import java.util.Set;
import java.util.Locale;

//import org.junit.Assert;
//import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
//import com.jacob.com.LibraryLoader;

import ae.common.data.Client;
import ae.common.data.ImmMap;
import ae.common.data.Immunization;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;
//import utility.Util;

public class ClientInfoPageAction extends BaseAction {

	public static boolean verifyClientInfoPageLoaded(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isLoaded = false;
		try {
			pageObjects.PHIX.ClientInfoPage ClientInfoPage=(pageObjects.PHIX.ClientInfoPage)BasePage.getWebPage(pageObjects.PHIX.ClientInfoPage.PAGE, driver);

			action = "PHIX [ClientInfo]";
			
			for(int i=0;i<properties.numberOfRetries;i++){
				Util.printLog(test,action + " - #" + i,6, properties);
				
				if(ClientInfoPage.verifyPresent_FirstNameLabel(driver, properties) != null){
					isLoaded = true;
					break;
				}
				Thread.sleep(properties.waitLong);
			}
			if(!isLoaded){
				test.fail(action + " - not loaded");
			}
			
			
			if (test.getStatus() != Status.FAIL) {
				test.pass(action + " - pass");
				return true;
			}else{
				return false;
			}

		} catch (Exception e) {
			//test.error(action + " - Error: " + e.getMessage());
			Util.printLog(test,action + " - Error: " + e.getMessage(),4, properties);
			e.printStackTrace();
			throw e;
		}
	}
	
	public static void verifyClientInfo(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.PHIX.ClientInfoPage ClientInfoPage=(pageObjects.PHIX.ClientInfoPage)BasePage.getWebPage(pageObjects.PHIX.ClientInfoPage.PAGE, driver);


			action = "PHIX [ClientInfo - Demographics]";
			
			if(ClientInfoPage.verifyPresent_FirstNameLabel(driver, properties) == null){
				throw new Exception(action + " - not loaded");
			}
			
			if(ClientInfoPage.verifyText_FirstNameLabel(Client.FirstName)){
				test.pass(action + " - FirstName");
			}else{
				test.fail(action + " - FirstName: actial value [" + ClientInfoPage.getText_FirstNameLabel() 
								+ "] doesn't match expected [" + Client.FirstName + "]");
			}
			
			ClientInfoPage.verifyText_LastNameLabel(Client.LastName);
			if(ClientInfoPage.verifyText_LastNameLabel(Client.LastName)){
				test.pass(action + " - LastName");
			}else{
				test.fail(action + " - LastName: actial value [" + ClientInfoPage.getText_LastNameLabel()
								+ "] doesn't match expected [" + Client.LastName + "]");
			}
			
			String expectedGender;
//			switch (Client.Sex_MFO) {
//			case "M":
//				expectedGender = "Male";
//				break;
//			case "F":
//				expectedGender = "Femail";
//				break;
//			case "O":
//				expectedGender = "Other";
//				break;
//			default:
//				if(Client.Sex_MFO.equalsIgnoreCase("M")||Client.Sex_MFO.equalsIgnoreCase("F")||Client.Sex_MFO.equalsIgnoreCase("O")){
//					expectedGender = Client.Sex_MFO;
//				}else{
//					throw new Exception(action + " Error: Gender is not implemented [" + Client.Sex_MFO + "]");
//				}
//			}
			expectedGender = Client.Sex_MFO;
			if(!ClientInfoPage.verifyText_GenderLabel(expectedGender)){
				test.fail(action + " - Gender: actial value [" + ClientInfoPage.getText_GenderLabel()
								+ "] doesn't match expected [" + expectedGender + "]");
			}else{test.pass(action + " - Gender");}
//			if(!ClientInfoPage.verifyText_GenderLabel(Client.Sex_MFO)){
//				test.fail(action + " - Gender: actial value [" + ClientInfoPage.getText_GenderLabel()
//								+ "] doesn't match expected [" + Client.Sex_MFO + "]");
//			}else{test.pass(action + " - Gender");}
			
			// DOB '20110505 vs 2016 Jan 01
			action = "PHIX [ClientInfo - Date Of Birth]";

			Date phixDate = new SimpleDateFormat("yyyy MMM dd", Locale.ENGLISH).parse(ClientInfoPage.getText_DateOfBirthLabel());
			DateFormat iconDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
			
			if (iconDateFormat.format(phixDate).equals(Client.DOB_YYYYMMDD)) {
				test.pass(action + " - DoB matches with ICON demographics");
			} else {
				test.fail(action + " - DoB does not match with ICON: [" + Client.DOB_YYYYMMDD + "]");
			}

			/*// address
			action = "PHIX [ClientInfo - Address/";
			String actualAddress = ClientInfoPage.getText_AddressLabel().toLowerCase();
			Util.printLog(test,"actualAddress: " + actualAddress,6, properties);
			if (actualAddress.indexOf(Client.Addresses.get("Default").City.toLowerCase()) < 0) {
				test.fail(action + "City]: expected [" + Client.Addresses.get("Default").City + "] actual ["
						+ actualAddress + "]");
			}else{test.pass(action + " - City");}
			
			if (actualAddress.indexOf(Client.Addresses.get("Default").Province.toLowerCase()) < 0) {
				test.fail(action + "Province]: expected [" + Client.Addresses.get("Default").Province + "] actual ["
						+ actualAddress + "]");
			}else{test.pass(action + " - Province");}
			if (actualAddress.indexOf(Client.Addresses.get("Default").Street.toLowerCase()) < 0) {
				test.fail(action + "Street]: expected [" + Client.Addresses.get("Default").Street + "] actual ["
						+ actualAddress + "]");
			}else{test.pass(action + " - Street");}
			if (actualAddress.indexOf(Client.Addresses.get("Default").StreetNb.toLowerCase()) < 0) {
				test.fail(action + "StreetNb]: expected [" + Client.Addresses.get("Default").StreetNb + "] actual ["
						+ actualAddress + "]");
			}else{test.pass(action + " - StreetNb");}
			if (actualAddress.indexOf(Client.Addresses.get("Default").ZIP.toLowerCase()) < 0) {
				test.fail(action + "ZIP]: expected [" + Client.Addresses.get("Default").ZIP + "] actual ["
						+ actualAddress + "]");
			}else{test.pass(action + " - ZIP");}
			*/
			
			if (test.getStatus() != Status.FAIL) {
				test.pass(action + " - pass");
			}

		} catch (Exception e) {
			//test.error(action + " - Error: " + e.getMessage());
			Util.printLog(test,action + " - Error: " + e.getMessage(),4, properties);
			e.printStackTrace();
			throw e;
		}
	}

	public static void verifyImmInfo(WebDriver driver, Properties properties, ExtentTest test,ImmMap immMap) throws Exception {
		String action = "";
		try {
			pageObjects.PHIX.ClientInfoPage ClientInfoPage=(pageObjects.PHIX.ClientInfoPage)BasePage.getWebPage(pageObjects.PHIX.ClientInfoPage.PAGE, driver);
			
			action = "PHIX [ClientInfo - Immunizations]";
			WebElement immsGrid = ClientInfoPage.verifyPresent_SibmuttedImmsWebElement(driver, properties);

			if (immsGrid == null) {
				test.fail(action + " Error: Cannot find SubmittedImmsGrid");
			} else {
				
				List<WebElement> immsGridRows = immsGrid.findElements(By.xpath(".//table[contains(@class, 'tableDragable')]"));
				if (immsGridRows.size() > Client.Immunizations.size()) {
					test.fail(action + ": Submitted Immunizations number is greater than Client's accumulated immunizations (including submitted)");
				} else {

					String ImmunizingAgent = null;
					String PHIXExpImmunizingAgent = null;
					String DateAdministered = null;
					Date expectedDate = null;
					Immunization expectedImm = null;
					boolean isExpectedImmFound = false;
						
					for (int i = Client.Immunizations.size() - 1; i >= (Client.Immunizations.size() - immsGridRows.size()); i--) {
						isExpectedImmFound = false;
						expectedImm = Client.Immunizations.get(i);
						
						System.out.println(Client.Immunizations.size());
						System.out.println(i);
						System.out.println(expectedImm.ImmunizationBrand);
						PHIXExpImmunizingAgent = immMap.mapImmunization("ICON", "PHIX", expectedImm.ImmunizationBrand);
						
						if(PHIXExpImmunizingAgent.equals(null)){
							test.warning(action + ": Immunization Map does not exist [" + expectedImm.ImmunizationBrand +"]");
							break;
						}
						for (WebElement immRecord : immsGridRows) {
							List<WebElement> imms = immRecord.findElements(By.xpath(".//td[@class='ui-panelgrid-cell expand'][@role='gridcell']"));
							ImmunizingAgent = imms.get(0).getText();
							
							System.out.println("Imms Agent:" + ImmunizingAgent);
							DateAdministered = imms.get(1).getText();
							System.out.println("PHIXExpImmunizingAgent:" + PHIXExpImmunizingAgent);
							if (PHIXExpImmunizingAgent.equalsIgnoreCase(ImmunizingAgent)) {
								isExpectedImmFound = true;
								Util.printLog(test,"Expected Immunization is found in Submitted list ["+ImmunizingAgent+"/" + PHIXExpImmunizingAgent+ "]",6,properties);
								break;
							}
						}
						
						if (isExpectedImmFound) {
							if(expectedImm.DateIsEstimated_YesNo.equalsIgnoreCase("Yes")){
								
								
								if(DateAdministered.indexOf("E ")!=0){
									test.fail(action + ": DateIsEstimated [Yes]");
								}else{
									
									//Remove E to compare ICON's and PHIX's administered date
									DateAdministered = DateAdministered.replace("E ", "");
								}
							}else{
								if(DateAdministered.indexOf("E ")>-1){
									test.fail(action + ": DateIsEstimated [No]");
								}
							}
							
							SimpleDateFormat iconFormat = new SimpleDateFormat("yyyy-mm-dd");
							expectedDate = iconFormat.parse(expectedImm.Date_YYYYMMDD);
							SimpleDateFormat phixFormat = new SimpleDateFormat("yyyy MMM dd");
							
							if (phixFormat.format(expectedDate).equals(DateAdministered)) {
								test.fail(action + ": expected [" + expectedDate + "] actual [" + DateAdministered + "]");
							}
							
						} else {
							test.fail(action + ": Expected Immunization is not found [" + expectedImm.ImmunizationBrand + "]");
						}			
					}
				}
			}

			if (test.getStatus() != Status.FAIL) {
				test.pass(action + " - pass");
			}

		} catch (Exception e) {
			test.error(action + " - Error: " + e.getClass().getName() +" - " + e.getMessage());
			throw e;
		}
	}
}
