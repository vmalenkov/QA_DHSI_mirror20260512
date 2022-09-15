package appModules.CPP;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

//import utility.ExcelUtils;

public class CPPSecondDosePageActions extends BaseAction{
	
	public static void verifySecondDosePage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.CPP.SecondDose secondDose = (pageObjects.CPP.SecondDose)BasePage.getWebPage(pageObjects.CPP.SecondDose.PAGE, driver);
		pageObjects.CPP.Rebooking rebooking = (pageObjects.CPP.Rebooking)BasePage.getWebPage(pageObjects.CPP.Rebooking.PAGE, driver);
		try {
			if(secondDose.verifyPresent_TitleLabel(driver, properties)!=null) {
			     action = "Verify Second Dose page loaded";
				 if(secondDose.verifyText_TitleLabel(secondDose.defaultvalue_TitleLabel())) {
					 bookSecondDose(driver, properties, test);
					 test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + secondDose.getText_TitleLabel() 
					  				+ "] doesn't match expected [" + secondDose.defaultvalue_TitleLabel() + "]");
				  }
				  //test.pass(action);
				  //Thread.sleep(properties.waitShort);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else if(rebooking.verifyPresent_TitleLabel(driver, properties)!=null) {
					//reBook = true;
					CPPRebookingPageActions.rebooking(driver, properties, test);
					CPPRebookingPageActions.changeAppointment(driver, properties, test);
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
				  //Thread.sleep(properties.waitLong);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action + " - failed");
		}
		
	}
	
	public static void bookSecondDose(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.CPP.SecondDose secondDose = (pageObjects.CPP.SecondDose)BasePage.getWebPage(pageObjects.CPP.SecondDose.PAGE, driver);
		try {
			action = "Click book second dose button";
			if(secondDose.verifyPresent_SecondDoseAppointmentButton(driver, properties)!=null) {
				secondDose.click_SecondDoseAppointmentButton_JavascriptExecutor(driver, properties);
				  test.pass(action);
				  //Thread.sleep(properties.waitLong);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action + " - failed");
		}
		
	}
	
}
