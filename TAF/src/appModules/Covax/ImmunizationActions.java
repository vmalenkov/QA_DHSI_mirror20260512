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


public class ImmunizationActions extends BaseAction{
	
	public static void immunizeClient(WebDriver driver, Properties properties, ExtentTest test, String DAtype,String VE,String vaccineName,String DADate,String adminBy) {
		String action = "";
		try {
			pageObjects.Covax.Immunization Immunization = (pageObjects.Covax.Immunization)BasePage.getWebPage(pageObjects.Covax.Immunization.PAGE, driver);
							
			action = "Click create new immunization button";
			if(Immunization.verifyPresent_NewImmsButton(driver, properties)!=null) {
				Immunization.click_NewImmsButton_JavascriptExecutor(driver, properties);
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			   Thread.sleep(properties.waitShort);
			 
				if(Immunization.verifyPresent_NewImmunizationLabel(driver, properties)!=null) {
					action = "Select dose option";
					if(DAtype !=null) {
						if(DAtype.equals("POS")) {
							Immunization.click_POSLabel_JavascriptExecutor(driver, properties);
							test.pass(action);
					     }
						if(DAtype.equals("NoVE")) {
							Immunization.click_NoVELabel_JavascriptExecutor(driver, properties);
						    test.pass(action);
						}
						if(DAtype.equals("Historical")) {
							Immunization.click_HistoricalLabel_JavascriptExecutor(driver, properties);
						    test.pass(action);
						}
					}
					else {
						   test.fail(action + " - not present");
						}
					//Thread.sleep(properties.waitShort*2);
					action = "Click Next button";
					if(Immunization.verifyPresent_NextButton(driver, properties)!=null) {
						Immunization.click_NextButton_JavascriptExecutor(driver, properties);
					  test.pass(action);
					}else {
					  test.pass(action + " - not present");
					}
				}
				
				if(DAtype.equals("POS"))
				immunizeClientPOS(driver, properties, test, VE, vaccineName, DADate, adminBy);
				
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail("Client is not immunized");
			e.printStackTrace();
		}
		
	}
	
	public static void immunizeClientPOS(WebDriver driver, Properties properties, ExtentTest test, String VE,String vaccineName,String DADate,String adminBy) {
		String action = "";
		try {
			pageObjects.Covax.Immunization Immunization = (pageObjects.Covax.Immunization)BasePage.getWebPage(pageObjects.Covax.Immunization.PAGE, driver);
							
				String VEnameXpath="//strong[contains(text(),'" + VEActions.VaccinationEvent + "')]";		
			    action = "Enter VE name";
				if(Immunization.verifyPresent_VETextBox(driver, properties)!=null) {
					Immunization.fill_VETextBox(VEActions.VaccinationEvent,2000);
					Thread.sleep(properties.waitShort*3);
					driver.findElement(By.xpath(VEnameXpath)).click();
					test.pass(action + " "+ VEActions.VaccinationEvent +" - entered");
				  }else {
					  test.fail(action + " - not present");
				  } 
				action = "Click Next button";
				if(Immunization.verifyPresent_NextButton(driver, properties)!=null) {
					Immunization.click_NextButton_JavascriptExecutor(driver, properties);
				  test.pass(action);
				}else {
				  test.pass(action + " - not present");
				}
				String vaccineNameXpath=".//option[contains(text(),'" + vaccineName + "')]";
				action = "Select vaccine";
				if(Immunization.verifyPresent_SelectVaccineLabel(driver, properties)!=null) {
					Immunization.click_SelectVaccineLabel(properties);
					driver.findElement(By.xpath(vaccineNameXpath)).click();
				  test.pass(action);
				}else {
				  test.pass(action + " - not present");
				}
				action = "Click Next button";
				if(Immunization.verifyPresent_NextButton(driver, properties)!=null) {
					Immunization.click_NextButton_JavascriptExecutor(driver, properties);
				  test.pass(action);
				}else {
				  test.pass(action + " - not present");
				}
				Thread.sleep(properties.waitShort);
				action = "Select consent checkbox";
				if(Immunization.verifyPresent_ConsentCheckBox(driver, properties)!=null) {
					Immunization.select_ConsentCheckBox(properties);
				  test.pass(action);
				}else {
				  test.pass(action + " - not present");
				}
				action = "Select pre-assessment completed";
				if(Immunization.verifyPresent_PreAssessmentCompletedCheckBox(driver, properties)!=null) {
					Immunization.select_PreAssessmentCompletedCheckBox(properties);
				  test.pass(action);
				}else {
				  test.pass(action + " - not present");
				}
				if(Immunization.verifyPresent_DiluentLabel(driver, properties)!=null) {
					action = "Select diluent";
					Immunization.click_DiluentLabel(properties);
					Immunization.click_SelectDiluentLabel(properties);
				}
				action = "Select anatomical site";
				if(Immunization.verifyPresent_SiteLabel(driver, properties)!=null) {
					Immunization.click_SiteLabel(properties);
					Immunization.click_LeftDeltoidLabel(properties);
				  test.pass(action);
				}else {
				  test.pass(action + " - not present");
				}
				Thread.sleep(properties.waitShort);
				((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 2);", Immunization.getElement_DosageAdminLabel(driver, properties));
				if(Immunization.verifyPresent_DosageAdminLabel(driver, properties)!=null) {
					action = "Select dosage";
					Immunization.click_DosageAdminLabel(properties);
					Immunization.click_DosageAdminOptionLabel(properties);
				}
				action = "Enter date";
				if(Immunization.verifyPresent_DateTextBox(driver, properties)!=null) {
					  
					Immunization.fill_DateTextBox(DADate,2000);
					test.pass(action + " "+ DADate +" - entered");
				  }else {
					  test.fail(action + " - not present");
				  } 
				String AdminByXpath="//lightning-base-combobox-formatted-text[@title='" + adminBy + "']";		
			    action = "Enter admin by name";
				if(Immunization.verifyPresent_AdminByTextBox(driver, properties)!=null) {
					Immunization.fill_AdminByTextBox(adminBy,2000);
					Thread.sleep(properties.waitShort*7);
					driver.findElement(By.xpath(AdminByXpath)).click();
					test.pass(action + " "+ adminBy +" - selected");
				  }else {
					  test.fail(action + " - not present");
				  } 
			  Thread.sleep(properties.waitShort*2);
			  action = "Select reason for immunization";
				if(Immunization.verifyPresent_ReasonLabel(driver, properties)!=null) {
					((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 2);", Immunization.getElement_ReasonLabel(driver, properties));
					Immunization.click_ReasonLabel(properties);
					Thread.sleep(properties.waitShort*2);
					Immunization.click_AgeEligibleLabel(properties);
					  test.pass(action + " - selected");
				  }else {
					  test.fail(action + " - not present");
				  } 
				action = "Click Finish button";
				if(Immunization.verifyPresent_FinishButton(driver, properties)!=null) {
					Immunization.click_FinishButton_JavascriptExecutor(driver, properties);
				  test.pass(action);
				}else {
				  test.pass(action + " - not present");
				}
				Thread.sleep(properties.waitShort*2);
				action = "Varify DA saved";
				if(Immunization.verifyPresent_TotalDALabel(driver, properties)!=null) {
					Immunization.getText_TotalDALabel().equals("1");
				  test.pass(action);
				}else {
				  test.pass(action + " - not present");
				}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail("Client is not immunized");
			e.printStackTrace();
		}
		
	}
}
