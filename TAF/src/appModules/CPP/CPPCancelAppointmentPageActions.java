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

public class CPPCancelAppointmentPageActions extends BaseAction{
	public static void cancelAppointment(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "Cancel appointment";
		pageObjects.CPP.Rebooking rebooking = (pageObjects.CPP.Rebooking)BasePage.getWebPage(pageObjects.CPP.Rebooking.PAGE, driver);
		try {
			if(rebooking.verifyPresent_TitleLabel(driver, properties)!=null) {
				rebooking.click_CancelAppointmentLink(properties);
				Thread.sleep(properties.waitLong);
				rebooking.click_CancelButton(properties);
				clickCancelNo(driver, properties, test);
				rebooking.click_CancelButton(properties);
				clickCancelYes(driver, properties, test);
				verifyAppointmnetCancelled(driver, properties, test);
				test.pass(action);
			} else {
				test.fail(action);
			}
		} catch (Exception e) {
			test.fail(action);
			e.printStackTrace();
		}
		
	}

	public static void clickCancelYes(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.CPP.Rebooking rebooking = (pageObjects.CPP.Rebooking)BasePage.getWebPage(pageObjects.CPP.Rebooking.PAGE, driver);
		
		try {
			action = "Select Yes to cancel appointment";
			if(rebooking.verifyPresent_CancelYesButton(driver, properties)!=null) {
				rebooking.click_CancelYesButton(properties);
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
	
	public static void clickCancelNo(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.CPP.Rebooking rebooking = (pageObjects.CPP.Rebooking)BasePage.getWebPage(pageObjects.CPP.Rebooking.PAGE, driver);
		
		try {
			action = "Select No to cancel appointment";
			if(rebooking.verifyPresent_CancelNoButton(driver, properties)!=null) {
				rebooking.click_CancelNoButton(properties);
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
	
	public static void verifyAppointmnetCancelled(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.CPP.Rebooking rebooking = (pageObjects.CPP.Rebooking)BasePage.getWebPage(pageObjects.CPP.Rebooking.PAGE, driver);
		
		try {
			action = "Verify Appointmnet Cancelled";
			if(rebooking.verifyPresent_CancelConfirmationLabel(driver, properties)!=null) {
				if(rebooking.getText_CancelConfirmationLabel().contains(rebooking.defaultvalue_CancelConfirmationLabel()));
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
		
}
