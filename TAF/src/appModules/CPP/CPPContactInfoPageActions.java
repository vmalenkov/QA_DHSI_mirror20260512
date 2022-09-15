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

public class CPPContactInfoPageActions extends BaseAction{
	
	public static void enterContactInfo(WebDriver driver, Properties properties, ExtentTest test, String email, String mobile) throws Exception {
		String action = "";
		//boolean reBook = false;
		pageObjects.CPP.ContactInfo contactInfo = (pageObjects.CPP.ContactInfo)BasePage.getWebPage(pageObjects.CPP.ContactInfo.PAGE, driver);
		//pageObjects.CPP.Rebooking rebooking = (pageObjects.CPP.Rebooking)BasePage.getWebPage(pageObjects.CPP.Rebooking.PAGE, driver);
	if(!CPPEligibilityPageActions.reBook) {
		try {
			action = "Verify contact information page loaded";
			if(contactInfo.verifyText_TitleLabel(contactInfo.defaultvalue_TitleLabel())) {
					 test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + contactInfo.getText_TitleLabel() 
					  				+ "] doesn't match expected [" + contactInfo.defaultvalue_TitleLabel() + "]");
				  }
				  //test.pass(action);
				  Thread.sleep(properties.waitShort);
				  //Thread.sleep(Properties.waitLong * 4);
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action + " - failed");
		}
		try {
			action = "Enter Email";
			if(contactInfo.verifyPresent_EmailTextBox(driver, properties)!=null) {
				contactInfo.fill_EmailTextBox(email, 1000);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action + " - failed");
		}
		
		try {
			action = "Enter confirm email";
			if(contactInfo.verifyPresent_ConfirmEmailTextBox(driver, properties)!=null) {
				contactInfo.fill_ConfirmEmailTextBox(email, 500);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action + " - failed");
		}
		
		try {
			action = "Enter mobile phone";
			if(contactInfo.verifyPresent_MobileTextBox(driver, properties)!=null) {
				contactInfo.fill_MobileTextBox(mobile, 500);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action + " - failed");
		}
		
		Thread.sleep(properties.waitShort);
		try {
			action = "Click continue button";
			if(contactInfo.verifyPresent_BookAppointmentButton(driver, properties)!=null) {
				contactInfo.click_BookAppointmentButton_JavascriptExecutor(driver, properties);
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
	} else {
		//action = "Rebooking flow executed";
		CPPRebookingPageActions.changeAppointment(driver, properties, test);
		//test.pass(action);
	}
}
		
}
