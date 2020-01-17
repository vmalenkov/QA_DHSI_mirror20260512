package testCases.PEAR;

//import java.awt.AWTException;
import java.io.IOException;
//import java.util.concurrent.TimeUnit;
import java.net.URL;
import java.util.HashMap;

//import org.openqa.selenium.NoAlertPresentException;
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import appModules.BaseAction.PDFValidations;
import pageObjects.BasePage;
import testCases.BaseTestCase;
//import appModules.EnterPINAction;
//import pageObjects.EnterPINPage;
//import pageObjects.UserPolicyPage;
import utility.ExcelUtils;
//import utility.ObjectRepository;
import utility.Properties;
import utility.ScreenShot;
import utility.Util;

public class WelcomePage extends BaseTestCase {

	public static String parentWindow = null;
	
	public String VerifyWelcomePageTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,

			ExtentTest test, String result, String reportFolder) throws IOException {
		
		String action = "PEAR.VerifyWelcomePageTest";
		try {
			result = "Pass";

			action = "Welcome Page - [Verify Page]";
			appModules.PEAR.PEARWelcomePageAction.ValidateWelcomePage(driver, test, properties);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;

	}	
}
