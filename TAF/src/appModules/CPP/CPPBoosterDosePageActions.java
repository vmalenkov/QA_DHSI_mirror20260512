package appModules.CPP;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

public class CPPBoosterDosePageActions extends BaseAction{
	
	public static void bookBoosterDose(WebDriver driver, Properties properties, ExtentTest test, String group, String immunocompromisedGroup, String expectedResult) throws Exception {
		String action = "";
		pageObjects.CPP.Booster boosterDose = (pageObjects.CPP.Booster)BasePage.getWebPage(pageObjects.CPP.Booster.PAGE, driver);
		pageObjects.CPP.Rebooking rebooking = (pageObjects.CPP.Rebooking)BasePage.getWebPage(pageObjects.CPP.Rebooking.PAGE, driver);
		try {
			if(boosterDose.verifyPresent_TitleLabel(driver, properties)!=null) {
			     
				 if(boosterDose.verifyText_TitleLabel(boosterDose.defaultvalue_TitleLabel())) {
					 action = "Verify Booster Dose page loaded";
					  try {
							 boosterDose.click_BookingBoosterYesLabel_JavascriptExecutor(driver, properties);
						 } catch(Exception e) {}
					 test.pass(action + " - verified");
					 selectBoosterDoseGroup(driver, properties, test, group, immunocompromisedGroup);
					 Thread.sleep(properties.waitShort);
					 if(boosterDose.getText_NotEligibleForBoosterLabel().contains(boosterDose.defaultvalue_NotEligibleForBoosterLabel())) {
						 action = "Client is not eligible for booster";
						 if(expectedResult.equals("not eligible to receive a booster")) {
						 test.pass(action);
						 }
						 else {
							 test.fail(action);
						 }
					 } else {
					 if(rebooking.verifyPresent_TitleLabel(driver, properties)!=null) {
							CPPRebookingPageActions.rebooking(driver, properties, test);
							CPPRebookingPageActions.changeAppointment(driver, properties, test);
						} 
					 else {
							clickBookBoosterDose(driver, properties, test);
						}
				  }
				 }
				 else if(rebooking.getText_FourthDoseLabel().contains(rebooking.defaultvalue_FourthDoseLabel())) {
							action = "4th dose booking";
							try {
								 boosterDose.click_BookingBoosterYesLabel_JavascriptExecutor(driver, properties);
							 } catch(Exception e) {}
							selectBoosterDoseGroup(driver, properties, test, group, immunocompromisedGroup);
							if(rebooking.verifyPresent_TitleLabel(driver, properties)!=null) {
								CPPRebookingPageActions.rebooking(driver, properties, test);
								CPPRebookingPageActions.changeAppointment(driver, properties, test);
							} 
						 else {
								clickBookBoosterDose(driver, properties, test);
							}
							
					}
				 else {
					  test.fail(action + " - Title [" + boosterDose.getText_TitleLabel() 
					  				+ "] doesn't match expected [" + boosterDose.defaultvalue_TitleLabel() + "]");
				  }
				
			  }
			 else if(rebooking.verifyPresent_FullyVaccinatedLabel(driver, properties)!=null) {
				if(rebooking.getText_FullyVaccinatedLabel().contains(rebooking.defaultvalue_FullyVaccinatedLabel()))
					action = "Client is fully vaccinated";
					if(expectedResult.equals("received all the necessary doses")) {
						 test.pass(action);
						 }
						 else {
							 test.fail(action);
						 }
			}
			 
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}		
	
	public static void backToMenu(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.CPP.SecondDose secondDose = (pageObjects.CPP.SecondDose)BasePage.getWebPage(pageObjects.CPP.SecondDose.PAGE, driver);
		try {
			action = "Click back to menu button";
			if(secondDose.verifyPresent_BackToMenuButton(driver, properties)!=null) {
				secondDose.click_BackToMenuButton_JavascriptExecutor(driver, properties);
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static void clickBookBoosterDose(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.CPP.Booster boosterDose = (pageObjects.CPP.Booster)BasePage.getWebPage(pageObjects.CPP.Booster.PAGE, driver);
		try {
			action = "Click book booster dose button";
			if(boosterDose.verifyPresent_BookAppointmentButton(driver, properties)!=null) {
				boosterDose.click_BookAppointmentButton_JavascriptExecutor(driver, properties);
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
	}
	
	public static void selectBoosterDoseGroup(WebDriver driver, Properties properties, ExtentTest test, String group, String immunocompromisedGroup) throws Exception {
		String action = "";
		pageObjects.CPP.Booster boosterDose = (pageObjects.CPP.Booster)BasePage.getWebPage(pageObjects.CPP.Booster.PAGE, driver);
		try {
			action = "Select Booster Dose Group";
			if(!group.equals("") && !group.equals(null)) {
				if(boosterDose.verifyPresent_HealthCareLabel(driver, properties)!=null && group.toUpperCase().equals("HEALTHCARE")) {
					boosterDose.click_HealthCareLabel(properties);
					  test.pass(action);
				  }
				if(boosterDose.verifyPresent_SevereIllnessLabel(driver, properties)!=null && group.toUpperCase().equals("SEVEREILLNESS")) {
					boosterDose.click_SevereIllnessLabel(properties);
					  test.pass(action);
				  }
				if(boosterDose.verifyPresent_FirstNationsLabel(driver, properties)!=null && group.toUpperCase().equals("FIRSTNATIONS")) {
					boosterDose.click_FirstNationsLabel(properties);
					  test.pass(action);
				  }
				if(boosterDose.verifyPresent_ImmunocompromisedLabel(driver, properties)!=null && group.toUpperCase().equals("IMMUNOCOMPROMISED")) {
					boosterDose.click_ImmunocompromisedLabel(properties);
					if(!immunocompromisedGroup.equals("") && !immunocompromisedGroup.equals(null)) {
						if(boosterDose.verifyPresent_ImmunocompromisedYesLabel(driver, properties)!=null && immunocompromisedGroup.toUpperCase().equals("YES")) {
						   boosterDose.click_ImmunocompromisedYesLabel(properties);
						}
						if(boosterDose.verifyPresent_ImmunocompromisedNoLabel(driver, properties)!=null && immunocompromisedGroup.toUpperCase().equals("NO")) {
						   boosterDose.click_ImmunocompromisedNoLabel(properties);
						}
					}
					 test.pass(action);
				  }
				if(boosterDose.verifyPresent_AnotherGroupLabel(driver, properties)!=null && group.toUpperCase().equals("ANOTHERGROUP")) {
					boosterDose.click_AnotherGroupLabel_JavascriptExecutor(driver, properties);
					  test.pass(action);
				  }
			}
				else {
					  test.fail(action + " - not present");
				  }
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
	}
	
}
