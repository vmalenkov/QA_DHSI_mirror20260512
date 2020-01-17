package testCases.PEAR;

//import java.awt.AWTException;
import java.io.IOException;
//import java.util.concurrent.TimeUnit;
import java.net.URL;
import java.util.HashMap;

import javax.swing.JOptionPane;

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

public class Login extends BaseTestCase {

	public static String parentWindow = null;
	
	public String LoginTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "PEAR [Navigate Login]";
			appModules.PEAR.PEARLoginPageAction.navigateLoginPage(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1,1));
			
			if (test.getStatus() == Status.PASS) {
				// Verify Page
				action = "PEAR Login [Verify Page]";
				appModules.PEAR.PEARLoginPageAction.ValidateLoginPage(driver, test, properties);			
			}
			if (test.getStatus() == Status.PASS) {
				action = "PEAR Login [Enter UserID]";
				appModules.PEAR.PEARLoginPageAction.Enter_UserID(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1,2));			
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "PEAR Login [Enter UserID]";
				appModules.PEAR.PEARLoginPageAction.Enter_Password(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1,3));			
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "PEAR Login [Sign In]";
				appModules.PEAR.PEARLoginPageAction.SignIn(driver, properties, test);			
			}
						
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;
	}
	
	
}
