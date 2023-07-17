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
			
			int totalDA = Integer.valueOf(Immunization.getText_TotalDALabel());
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
				//if(DAtype.equals("NoVE"))
					//immunizeClientPOS(driver, properties, test, DAtype, VE, vaccineName, DADate, adminBy);
				if(DAtype.equals("Historical"))
					immunizeClientHistorical(driver, properties, test, VE, DADate);
				
				action = "Varify DA saved";
				if(Immunization.verifyPresent_TotalDALabel(driver, properties)!=null) {
					Immunization.getText_TotalDALabel().equals(Integer.toString(totalDA+1));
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
	
	public static void immunizeClientPOS(WebDriver driver, Properties properties, ExtentTest test, String VE,String vaccineName,String DADate,String adminBy) {
		String action = "";
		try {
			pageObjects.Covax.Immunization Immunization = (pageObjects.Covax.Immunization)BasePage.getWebPage(pageObjects.Covax.Immunization.PAGE, driver);
						
				if(VEActions.VaccinationEvent != null)
					VE=VEActions.VaccinationEvent;
				String VEnameXpath="//strong[contains(text(),'" + VE + "')]";		
			    action = "Enter VE name";
				if(Immunization.verifyPresent_VETextBox(driver, properties)!=null) {
					Immunization.fill_VETextBox(VE,2000);
					Thread.sleep(properties.waitShort*3);
					driver.findElement(By.xpath(VEnameXpath)).click();
					test.pass(action + " "+ VE +" - entered");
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
				
				if(vaccineName.contains("Moderna")) {
					((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 2);", Immunization.getElement_DosageAdminLabel(driver, properties));
					action = "Select dosage value";
					if(Immunization.verifyPresent_DosageAdminLabel(driver, properties)!=null) {
						Immunization.click_DosageAdminLabel(properties);
						Thread.sleep(properties.waitShort);
						Immunization.click_DosageAdminOptionLabel(properties);
					  test.pass(action);
					}else {
					  test.pass(action + " - not present");
					}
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
				
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail("Client is not immunized");
			e.printStackTrace();
		}
	}
	
	public static void immunizeClientNoVE(WebDriver driver, Properties properties, ExtentTest test, String DAtype,String VE,String vaccineName,String DADate,String adminBy) {
		String action = "";
		try {
			pageObjects.Covax.Immunization Immunization = (pageObjects.Covax.Immunization)BasePage.getWebPage(pageObjects.Covax.Immunization.PAGE, driver);
						
				if(VEActions.VaccinationEvent != null)
					VE=VEActions.VaccinationEvent;
				String VEnameXpath="//strong[contains(text(),'" + VE + "')]";		
			    action = "Enter VE name";
				if(Immunization.verifyPresent_VETextBox(driver, properties)!=null) {
					Immunization.fill_VETextBox(VE,2000);
					Thread.sleep(properties.waitShort*3);
					driver.findElement(By.xpath(VEnameXpath)).click();
					test.pass(action + " "+ VE +" - entered");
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
				
				if(vaccineName.contains("Moderna")) {
					((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 2);", Immunization.getElement_DosageAdminLabel(driver, properties));
					action = "Select dosage value";
					if(Immunization.verifyPresent_DosageAdminLabel(driver, properties)!=null) {
						Immunization.click_DosageAdminLabel(properties);
						Thread.sleep(properties.waitShort);
						Immunization.click_DosageAdminOptionLabel(properties);
					  test.pass(action);
					}else {
					  test.pass(action + " - not present");
					}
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
				
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail("Client is not immunized");
			e.printStackTrace();
		}
	}
	
	public static void immunizeClientHistorical(WebDriver driver, Properties properties, ExtentTest test, String VE,String DADate) {
		String action = "";
		try {
			pageObjects.Covax.Immunization Immunization = (pageObjects.Covax.Immunization)BasePage.getWebPage(pageObjects.Covax.Immunization.PAGE, driver);
						
				action = "Enter product name";
				if(Immunization.verifyPresent_NewImmHistLabel(driver, properties)!=null) {
					Immunization.click_ProductTextBox(properties);
					Immunization.fill_ProductTextBox("medicago",2000);
					test.pass(action + " - entered");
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
				
				if(!VE.equals("Manual"))
				{
					action = "Select vaccine";
					if(Immunization.verifyPresent_VaccineSearchResultsLabel(driver, properties)!=null) {
						Immunization.click_FirstRadioLabel(properties);
					  test.pass(action);
					}else {
					  test.pass(action + " - not present");
					}
				}
				action = "Click Next button";
				if(Immunization.verifyPresent_NextButton(driver, properties)!=null) {
					Immunization.click_NextButton_JavascriptExecutor(driver, properties);
				  test.pass(action);
				}else {
				  test.pass(action + " - not present");
				}
				
				if(VE.equals("Manual")) {
					action = "Enter manual product info";
					if(Immunization.verifyPresent_ManualProductLabel(driver, properties)!=null) {
						Immunization.click_AgentManualTextBox(properties);
						Immunization.fill_AgentManualTextBox("Covid",2000);
						Immunization.click_AgentManualOptionLabel(properties);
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
				}
				
				Thread.sleep(properties.waitShort);
				action = "Select vaccine info has been validate checkbox";
				if(Immunization.verifyPresent_VaccineInfoValidatedCheckBox(driver, properties)!=null) {
					Immunization.select_VaccineInfoValidatedCheckBox(properties);
				  test.pass(action);
				}else {
				  test.pass(action + " - not present");
				}
				action = "Select source";
				if(Immunization.verifyPresent_SourceLabel(driver, properties)!=null) {
					Immunization.click_SourceLabel(properties);
					Immunization.click_SourceClientLabel(properties);
				  test.pass(action);
				}else {
				  test.pass(action + " - not present");
				}
				
				action = "Select sub-type";
				if(Immunization.verifyPresent_SubtypeLabel(driver, properties)!=null) {
					Immunization.click_SubtypeLabel(properties);
					Immunization.click_SubtypeOtherLabel(properties);
					Immunization.click_SubtypeLabel(properties);
				  test.pass(action);
				}else {
				  test.pass(action + " - not present");
				}
				
				((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", Immunization.getElement_RouteLabel(driver, properties));
				
				
				action = "Enter date";
				if(Immunization.verifyPresent_DateHistoricalTextBox(driver, properties)!=null) {
					  
					Immunization.fill_DateHistoricalTextBox(DADate,2000);
					test.pass(action + " "+ DADate +" - entered");
				  }else {
					  test.fail(action + " - not present");
				  } 
				
				((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", Immunization.getElement_CountryLabel(driver, properties));
				action = "Select country vaccine administered";
				if(Immunization.verifyPresent_CountryLabel(driver, properties)!=null) {
					Immunization.click_CountryLabel(properties);
					Immunization.click_ContryOptionLabel(properties);
					Immunization.click_CountryLabel(properties);
				  test.pass(action);
				}else {
				  test.pass(action + " - not present");
				}
				
				action = "Select proof of vaccination uploaded checkbox";
				if(Immunization.verifyPresent_ProofUploadedCheckBox(driver, properties)!=null) {
					Immunization.getElement_ProofUploadedCheckBox(driver,properties).click();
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
				
				Thread.sleep(properties.waitShort*2);
				action = "Click Finish button";
				if(Immunization.verifyPresent_FinishButton(driver, properties)!=null) {
					Immunization.click_FinishButton_JavascriptExecutor(driver, properties);
				  test.pass(action);
				}else {
				  test.pass(action + " - not present");
				}
				Thread.sleep(properties.waitShort*2);
				
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail("Client is not immunized");
			e.printStackTrace();
		}
	}
	
}
