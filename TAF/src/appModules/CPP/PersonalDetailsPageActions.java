package appModules.CPP;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

//import utility.ExcelUtils;

public class PersonalDetailsPageActions extends BaseAction{
	
	public static void personalDetailsPage(WebDriver driver, Properties properties, ExtentTest test, String firstName, String LastName, String email, String mobile) throws Exception {
		String action = "";
		pageObjects.CPP.VABPersonalDetails personalDetails = (pageObjects.CPP.VABPersonalDetails)BasePage.getWebPage(pageObjects.CPP.VABPersonalDetails.PAGE, driver);
		try {
			action = "Enter first name";
			if(personalDetails.verifyPresent_FirstNameTextBox(driver, properties)!=null) {
				if(personalDetails.getElement_FirstNameTextBox(driver, properties).isEnabled())
				personalDetails.fill_FirstNameTextBox(firstName, 500);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.warning(action + " - not editable");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.warning(action + " - not editable");
			e.printStackTrace();
		}
		
		try {
			action = "Enter last name";
			if(personalDetails.verifyPresent_LastNameTextBox(driver, properties)!=null) {
				if(personalDetails.getElement_LastNameTextBox(driver, properties).isEnabled())
				personalDetails.fill_LastNameTextBox(LastName, 500);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.warning(action + " - not editable");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.warning(action + " - not editable");
			e.printStackTrace();
		}
		
		try {
			action = "Enter email";
			if(personalDetails.verifyPresent_EmailTextBox(driver, properties)!=null) {
				personalDetails.fill_EmailTextBox(email, 500);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.warning(action + " - not available");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.warning(action + " - not available");
			e.printStackTrace();
		}
		
		try {
			action = "Enter phone number";
			if(personalDetails.verifyPresent_MobileTextBox(driver, properties)!=null) {
				personalDetails.fill_MobileTextBox(mobile, 500);
				  //test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.warning(action + " - not available");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.warning(action + " - not available");
			e.printStackTrace();
		}
		
		Thread.sleep(properties.waitShort);
		try {
			action = "Click continue button";
			if(personalDetails.verifyPresent_ContinueButton(driver, properties)!=null) {
				personalDetails.click_ContinueButton_JavascriptExecutor(driver, properties);
				  test.pass(action);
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
	
		
}
