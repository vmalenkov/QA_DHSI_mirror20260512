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

public class CPPEligibilityPageActions extends BaseAction{
	static boolean reBook = false;
	public static void verifyEligibilityPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.CPP.Eligibility eligibility = (pageObjects.CPP.Eligibility)BasePage.getWebPage(pageObjects.CPP.Eligibility.PAGE, driver);
		pageObjects.CPP.Rebooking rebooking = (pageObjects.CPP.Rebooking)BasePage.getWebPage(pageObjects.CPP.Rebooking.PAGE, driver);
		try {
			if(eligibility.verifyPresent_TitleLabel(driver, properties)!=null) {
			action = "Verify Eligibility confirmation page loaded";
			if(eligibility.verifyText_TitleLabel(eligibility.defaultvalue_TitleLabel())) {
					 test.pass(action + " - verified");
					 clickOOPYes(driver, properties, test);
					 clickOOPNo(driver, properties, test);
				  }else {
					  test.fail(action + " - Title [" + eligibility.getText_TitleLabel() 
					  				+ "] doesn't match expected [" + eligibility.defaultvalue_TitleLabel() + "]");
				  }
				  //test.pass(action);
				  //Thread.sleep(properties.waitShort);
				  //Thread.sleep(Properties.waitLong * 4);
			} else if(rebooking.verifyPresent_TitleLabel(driver, properties)!=null) {
				reBook = true;
				CPPRebookingPageActions.rebooking(driver, properties, test);
			} else if(eligibility.verifyPresent_NotEligibleLabel(driver, properties)!=null) {
				action = "Client is not eligible to book";
				test.pass(action);
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action + " - failed");
		}
		
	}

	public static void clickOOPYes(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.CPP.Eligibility eligibility = (pageObjects.CPP.Eligibility)BasePage.getWebPage(pageObjects.CPP.Eligibility.PAGE, driver);
		
		try {
			action = "Select Yes to OOP question";
			if(eligibility.verifyPresent_YesLabel(driver, properties)!=null) {
				  eligibility.click_YesLabel(properties);
				  if(eligibility.verifyPresent_LocalPHULink(driver, properties)!=null)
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
	
	public static void clickOOPNo(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.CPP.Eligibility eligibility = (pageObjects.CPP.Eligibility)BasePage.getWebPage(pageObjects.CPP.Eligibility.PAGE, driver);
		
		try {
			action = "Select No to OOP question";
			if(eligibility.verifyPresent_NoLabel(driver, properties)!=null) {
				  eligibility.click_NoLabel(properties);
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
		try {
			action = "Click continue button";
			if(eligibility.verifyPresent_ContinueButton(driver, properties)!=null) {
				  eligibility.click_ContinueButton_JavascriptExecutor(driver, properties);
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
