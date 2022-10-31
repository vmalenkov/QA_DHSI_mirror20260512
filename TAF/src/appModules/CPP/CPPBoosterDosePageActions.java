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
			switch(expectedResult) {
			    case "booster dose":
			    		 action = "Verify Booster Dose page and continue booking";
						 if(boosterDose.verifyText_TitleLabel(boosterDose.defaultvalue_TitleLabel())) {
							nthDoseBooking(driver, properties, test, group, immunocompromisedGroup);
						    test.pass(action);
						 } else {
							 test.fail(action);
						 }
						 break;
			    case "not eligible to receive a booster":
				    	action = "Verify client is not eligible to receive a booster";
						 if(boosterDose.verifyText_TitleLabel(boosterDose.defaultvalue_TitleLabel())) {
						  try {
								 boosterDose.click_BookingBoosterYesLabel_JavascriptExecutor(driver, properties);
							 } catch(Exception e) {}
						 selectBoosterDoseGroup(driver, properties, test, group, immunocompromisedGroup);
						 Thread.sleep(properties.waitShort);
						 if(boosterDose.getText_NotEligibleForBoosterLabel().contains(boosterDose.defaultvalue_NotEligibleForBoosterLabel())) {
						    test.pass(action + " - verified");
						 } else {
							 test.fail(action);
						 }
						 } else {
							 test.fail(action);
						 }
						 break;
			    case "4th dose":
			    		action = "4th dose booking";
			    		if(rebooking.getText_FourthDoseLabel().contains(rebooking.defaultvalue_FourthDoseLabel())) {
							nthDoseBooking(driver, properties, test, group, immunocompromisedGroup);
						    test.pass(action);
						 } else {
							 test.fail(action);
						 }
						 break;
			    case "5th dose":
		    		action = "5th dose booking";
		    		if(rebooking.getText_FifthDoseLabel().contains(rebooking.defaultvalue_FifthDoseLabel())) {
						nthDoseBooking(driver, properties, test, group, immunocompromisedGroup);
					    test.pass(action);
					 } else {
						 test.fail(action);
					 }
					 break;
			    case "received all the necessary doses":
			    	action = "Verify client is fully vaccinated";
			    	if(rebooking.getText_FullyVaccinatedLabel().contains(rebooking.defaultvalue_FullyVaccinatedLabel())) {
						 test.pass(action + "-verified");
						 }
						 else {
							 test.fail(action);
						 }
			    	break;
			    case "completed all doses in your primary series":
			    	action = "Verify infant is fully vaccinated";
			    	if(rebooking.getText_FullyVaccinatedLabel().contains(expectedResult)) {
						 test.pass(action + "-verified");
						 }
						 else {
							 test.fail(action);
						 }
			    	break;
			    default:
					throw new RuntimeException("Case is not implemented [" + expectedResult + "]");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action + " - failed");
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
			test.fail(action + " - failed");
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
			test.fail(action + " - failed");
		}		
	}
	
	public static void nthDoseBooking(WebDriver driver, Properties properties, ExtentTest test, String group, String immunocompromisedGroup) throws Exception {
		pageObjects.CPP.Booster boosterDose = (pageObjects.CPP.Booster)BasePage.getWebPage(pageObjects.CPP.Booster.PAGE, driver);
		pageObjects.CPP.Rebooking rebooking = (pageObjects.CPP.Rebooking)BasePage.getWebPage(pageObjects.CPP.Rebooking.PAGE, driver);
		try {
			try {
				 boosterDose.click_BookingBoosterYesLabel_JavascriptExecutor(driver, properties);
			 } catch(Exception e) {}
		 selectBoosterDoseGroup(driver, properties, test, group, immunocompromisedGroup);
		 //Thread.sleep(properties.waitShort);
		 if(rebooking.verifyPresent_TitleLabel(driver, properties)!=null) {
				CPPRebookingPageActions.rebooking(driver, properties, test);
				CPPRebookingPageActions.changeAppointment(driver, properties, test);
			} 
		 else {
				clickBookBoosterDose(driver, properties, test);
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail("failed");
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
				if(boosterDose.verifyPresent_EighteenPlusLabel(driver, properties)!=null && group.toUpperCase().equals("18+")) {
					boosterDose.click_EighteenPlusLabel(properties);
					  test.pass(action);
				  }
				if(boosterDose.verifyPresent_FivePlusLabel(driver, properties)!=null && group.toUpperCase().equals("FIVEPLUS")) {
					boosterDose.click_FivePlusLabel(properties);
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
				if(boosterDose.verifyPresent_SixtyPlusLabel(driver, properties)!=null && group.toUpperCase().equals("60+")) {
					boosterDose.click_SixtyPlusLabel_JavascriptExecutor(driver, properties);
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
			test.fail(action + " - failed");
		}		
	}
	
}
