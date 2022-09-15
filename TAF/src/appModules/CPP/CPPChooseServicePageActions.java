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

public class CPPChooseServicePageActions extends BaseAction{
	
	public static void verifyChoseServicePage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.CPP.ChooseService chooseService = (pageObjects.CPP.ChooseService)BasePage.getWebPage(pageObjects.CPP.ChooseService.PAGE, driver);
		
		try {
			action = "Verify Choose a service page loaded";
			if(chooseService.verifyPresent_TitleLabel(driver, properties)!=null) {
				 if(chooseService.verifyText_TitleLabel(chooseService.defaultvalue_TitleLabel())) {
					 test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + chooseService.getText_TitleLabel() 
					  				+ "] doesn't match expected [" + chooseService.defaultvalue_TitleLabel() + "]");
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
		
		try {
			action = "Verify Proof of vaccination card";
			if(chooseService.verifyPresent_ProofLabel(driver, properties)!=null) {
				 if(chooseService.verifyText_ProofLabel(chooseService.defaultvalue_ProofLabel())) {
					 test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + chooseService.getText_ProofLabel() 
					  				+ "] doesn't match expected [" + chooseService.defaultvalue_ProofLabel() + "]");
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
		
		try {
			action = "Verify Vaccine appointment booking card";
			if(chooseService.verifyPresent_BookLabel(driver, properties)!=null) {
				 if(chooseService.verifyText_BookLabel(chooseService.defaultvalue_BookLabel())) {
					 test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + chooseService.getText_BookLabel() 
					  				+ "] doesn't match expected [" + chooseService.defaultvalue_BookLabel() + "]");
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

	public static void downloadProof(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.CPP.ChooseService chooseService = (pageObjects.CPP.ChooseService)BasePage.getWebPage(pageObjects.CPP.ChooseService.PAGE, driver);
		
		try {
			action = "Click Continue button to download proof of vaccination";
			if(chooseService.verifyPresent_ProofButton(driver, properties)!=null) {
				  chooseService.click_ProofButton_JavascriptExecutor(driver, properties);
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
	
	public static void bookAppointment(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.CPP.ChooseService chooseService = (pageObjects.CPP.ChooseService)BasePage.getWebPage(pageObjects.CPP.ChooseService.PAGE, driver);
		
		try {
			action = "Click Continue button to book appointment";
			if(chooseService.verifyPresent_BookButton(driver, properties)!=null) {
				  chooseService.click_BookButton_JavascriptExecutor(driver, properties);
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
