package appModules.CPP;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

//import utility.ExcelUtils;

public class CPPRebookingPageActions extends BaseAction{
	
	public static void rebooking(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.CPP.Rebooking rebooking = (pageObjects.CPP.Rebooking)BasePage.getWebPage(pageObjects.CPP.Rebooking.PAGE, driver);
		
		try {
			action = "Verify rebooking page loaded";
			if(rebooking.verifyPresent_TitleLabel(driver, properties)!=null) {
				 if(rebooking.verifyText_TitleLabel(rebooking.defaultvalue_TitleLabel())) {
					 test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + rebooking.getText_TitleLabel() 
					  				+ "] doesn't match expected [" + rebooking.defaultvalue_TitleLabel() + "]");
				  }
				  //test.pass(action);
				  //Thread.sleep(properties.waitShort);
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
	
	public static void cancelAppointment(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.CPP.Rebooking rebooking = (pageObjects.CPP.Rebooking)BasePage.getWebPage(pageObjects.CPP.Rebooking.PAGE, driver);
		try {
			action = "Click cancel appointment";
			if(rebooking.verifyPresent_CancelAppointmentLink(driver, properties)!=null) {
				rebooking.click_CancelAppointmentLink_JavascriptExecutor(driver, properties);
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
	
	public static void changeAppointment(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.CPP.Rebooking rebooking = (pageObjects.CPP.Rebooking)BasePage.getWebPage(pageObjects.CPP.Rebooking.PAGE, driver);
		try {
			action = "Click change appointment button";
			if(rebooking.verifyPresent_ChangeAppointmentButton(driver, properties)!=null) {
				rebooking.click_ChangeAppointmentButton_JavascriptExecutor(driver, properties);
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
