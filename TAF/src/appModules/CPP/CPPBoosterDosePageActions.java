package appModules.CPP;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;


public class CPPBoosterDosePageActions extends BaseAction{
	static boolean isBoosterDose = false;
	public static void bookBoosterDose(WebDriver driver, Properties properties, ExtentTest test, String immunocompromised, String interval, String expectedResult) throws Exception {
		String action = "";
		pageObjects.CPP.Booster boosterDose = (pageObjects.CPP.Booster)BasePage.getWebPage(pageObjects.CPP.Booster.PAGE, driver);
		pageObjects.CPP.Rebooking rebooking = (pageObjects.CPP.Rebooking)BasePage.getWebPage(pageObjects.CPP.Rebooking.PAGE, driver);
		try {
			switch(expectedResult) {
			    case "booster-primary dose":
			    		 action = "Verify Booster or Primary Dose page and continue booking";
			    		 isBoosterDose = false;
						 if(boosterDose.verifyText_TitleLabel(boosterDose.defaultvalue_TitleLabel()) && boosterDose.verifyPresent_ImmunocompromisedLabel(driver, properties)!=null) {
							nthDoseBooking(driver, properties, test, immunocompromised, interval);
						    test.pass(action);
						 } else {
							 test.fail(action);
						 }
						 break;
			    case "next dose":
		    		 action = "Verify next Dose page and continue booking";
		    		 if(boosterDose.verifyPresent_ImmunocompromisedLabel(driver, properties) != null) 
		    		 isBoosterDose = true;
		    		 //if(boosterDose.verifyText_TitleLabel(boosterDose.defaultvalue_TitleLabel()) && boosterDose.verifyText_EligibleForBoosterLabel(boosterDose.defaultvalue_EligibleForBoosterLabel())) {
					 //if(boosterDose.verifyText_TitleLabel(boosterDose.defaultvalue_TitleLabel()) && boosterDose.verifyPresent_ImmunocompromisedLabel(driver, properties) == null) {
					if(boosterDose.verifyText_TitleLabel(boosterDose.defaultvalue_TitleLabel())) {
						nthDoseBooking(driver, properties, test, immunocompromised, interval);
					    test.pass(action);
					 } else {
						 test.fail(action);
					 }
					 break;
			    case "next dose infant":
		    		 action = "Verify next Dose page and continue booking";
		    		 if(boosterDose.verifyPresent_BookingNextDoseLabel(driver, properties) != null)
		    			boosterDose.click_NextDoseYesLabel(properties); 
		    		 if(boosterDose.verifyPresent_InfantEligibilityGroupLabel(driver, properties) != null) 
		    		 isBoosterDose = true;
		    		 //if(boosterDose.verifyText_TitleLabel(boosterDose.defaultvalue_TitleLabel()) && boosterDose.verifyText_EligibleForBoosterLabel(boosterDose.defaultvalue_EligibleForBoosterLabel())) {
					 //if(boosterDose.verifyText_TitleLabel(boosterDose.defaultvalue_TitleLabel()) && boosterDose.verifyPresent_ImmunocompromisedLabel(driver, properties) == null) {
					if(boosterDose.verifyText_TitleLabel(boosterDose.defaultvalue_TitleLabel())) {
						nthDoseBooking(driver, properties, test, immunocompromised, interval);
					    test.pass(action);
					 } else {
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
			    case "contact the Provincial Vaccine Contact Centre":
			    	action = "Verify client informed to contact the Provincial Vaccine Contact Centre";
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
			action = "Click book appointment button";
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
	
	public static void nthDoseBooking(WebDriver driver, Properties properties, ExtentTest test, String immunocompromised, String interval) throws Exception {
		pageObjects.CPP.Booster boosterDose = (pageObjects.CPP.Booster)BasePage.getWebPage(pageObjects.CPP.Booster.PAGE, driver);
		pageObjects.CPP.Rebooking rebooking = (pageObjects.CPP.Rebooking)BasePage.getWebPage(pageObjects.CPP.Rebooking.PAGE, driver);
		try {
		 if(isBoosterDose)	
		 selectBoosterDoseimmunocompromised(driver, properties, test, immunocompromised);
		 //if(immunocompromised.toUpperCase().equals("NO") || isBoosterDose)
		 //selectInterval(driver, properties, test, interval);
		 isBoosterDose = false;
		 //Thread.sleep(properties.waitShort);
		 if(rebooking.verifyPresent_TitleLabel(driver, properties)!=null) {
				CPPRebookingPageActions.rebooking(driver, properties, test);
				//if(immunocompromised.toUpperCase().equals("NO") || isBoosterDose)
				//selectInterval(driver, properties, test, interval);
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
	
	public static void selectBoosterDoseimmunocompromised(WebDriver driver, Properties properties, ExtentTest test, String immunocompromised) throws Exception {
		String action = "";
		pageObjects.CPP.Booster boosterDose = (pageObjects.CPP.Booster)BasePage.getWebPage(pageObjects.CPP.Booster.PAGE, driver);
		try {
			action = "Select next Dose immunocompromised";
			if(!immunocompromised.equals("") && !immunocompromised.equals(null)) {
				if(boosterDose.verifyPresent_ImmunocompromisedLabel(driver, properties)!=null) {
				
						if(boosterDose.verifyPresent_ImmunocompromisedYesLabel(driver, properties)!=null && immunocompromised.toUpperCase().equals("YES")) {
						   boosterDose.click_ImmunocompromisedYesLabel(properties);
						}
						if(boosterDose.verifyPresent_ImmunocompromisedNoLabel(driver, properties)!=null && immunocompromised.toUpperCase().equals("NO")) {
						   boosterDose.click_ImmunocompromisedNoLabel(properties);
						}
				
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
	
	public static void selectInterval(WebDriver driver, Properties properties, ExtentTest test, String interval) throws Exception {
		pageObjects.CPP.Booster boosterDose = (pageObjects.CPP.Booster)BasePage.getWebPage(pageObjects.CPP.Booster.PAGE, driver);
		try {
		 if(interval.toUpperCase().equals("3MONTHS")) {
		      if(boosterDose.verifyPresent_ThreeMonthsLabel(driver, properties)!=null) {
		    	  boosterDose.click_ThreeMonthsLabel(properties);
			  }
			}
		 else {
			 if(boosterDose.verifyPresent_SixMonthsLabel(driver, properties)!=null) {
			 boosterDose.click_SixMonthsLabel(properties);
	    	}
		 }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail("failed");
		}		
	}
	
}
