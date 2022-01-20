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

public class CPPEnterYourInfoPageActions extends BaseAction{
	public static String DoseInterval = null;
	public static void enterYourInfoPage(WebDriver driver, Properties properties, ExtentTest test, String HCN, String VC, String DNI, String DOB, String PC, String doseInterval) throws Exception {
		DoseInterval = doseInterval;
		String action = "";
		pageObjects.CPP.EnterInfo enterInfo = (pageObjects.CPP.EnterInfo)BasePage.getWebPage(pageObjects.CPP.EnterInfo.PAGE, driver);
		
		try {
			//Declare and initialise a fluent wait
			FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
			//Specify the timout of the wait
			wait.withTimeout(60000, TimeUnit.MILLISECONDS);
			//Sepcify polling time
			wait.pollingEvery(2000, TimeUnit.MILLISECONDS);
			//Specify what exceptions to ignore
			wait.ignoring(NoSuchElementException.class);
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[@id='identity_page_title']")));
			action = "Verify Enter your information page loaded";
			if(enterInfo.verifyPresent_TitleLabel(driver, properties)!=null) {
				 if(enterInfo.verifyText_TitleLabel(enterInfo.defaultvalue_TitleLabel())) {
					 test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + enterInfo.getText_TitleLabel() 
					  				+ "] doesn't match expected [" + enterInfo.defaultvalue_TitleLabel() + "]");
				  }
				  //test.pass(action);
				  Thread.sleep(properties.waitShort);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			action = "Enter HCN";
			if(enterInfo.verifyPresent_HCNTextBox(driver, properties)!=null) {
				enterInfo.fill_HCNTextBox(HCN, 1000);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			action = "Enter Version Code";
			if(enterInfo.verifyPresent_VCTextBox(driver, properties)!=null) {
				enterInfo.fill_VCTextBox(VC, 500);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			action = "Enter DNI";
			if(enterInfo.verifyPresent_DNITextBox(driver, properties)!=null) {
				enterInfo.fill_DNITextBox(DNI, 500);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			action = "Enter DOB";
			if(enterInfo.verifyPresent_DOBTextBox(driver, properties)!=null) {
				enterInfo.fill_DOBTextBox(DOB, 500);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			action = "Enter Postal Code";
			if(enterInfo.verifyPresent_PCTextBox(driver, properties)!=null) {
				enterInfo.fill_PCTextBox(PC, 500);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		Thread.sleep(properties.waitShort);
		try {
			action = "Click continue button";
			if(enterInfo.verifyPresent_ContinueButton(driver, properties)!=null) {
				enterInfo.click_ContinueButton_JavascriptExecutor(driver, properties);
				  test.pass(action);
				  Thread.sleep(properties.waitShort);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
		
}
