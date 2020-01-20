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

public class Reports extends BaseTestCase {

	public static String parentWindow = null;
	
	public String PR2005Test(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,

			ExtentTest test, String result, String reportFolder) throws IOException {
		
		String action = "PEAR.Reports.PR2005Test";
		try {
			result = "Pass";

			action = "NavigateTeamContentToStandardReportsIMM";
			appModules.PEAR.PEARWelcomePageAction.NavigateTeamContentToStandardReportsIMM(driver, properties, test);
			
			if (test.getStatus() == Status.PASS) {
				action = "NavigatePR2005";
				appModules.PEAR.PEARWelcomePageAction.NavigatePR2005(driver, properties, test);
				driver.switchTo().frame(0);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Validate PR2005PromptsPage";
				appModules.PEAR.PEARPR2005Action.ValidatePR2005PromptsPage(driver, test, properties);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Select ImmunizingAgent";
				appModules.PEAR.PEARPR2005Action.SelectImmunizingAgent(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1,1));
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Click Next";
				appModules.PEAR.PEARPR2005Action.ClickNext(driver, properties, test);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Fill AdministeredDateFrom";
				appModules.PEAR.PEARPR2005Action.FillAdministeredDateFrom(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1,2));
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Fill AdministeredDateTo";
				appModules.PEAR.PEARPR2005Action.FillAdministeredDateTo(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1,3));
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Run Report";
				appModules.PEAR.PEARPR2005Action.RunReport(driver, properties, test);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Validate PR2005ReportOutputPage";
				appModules.PEAR.PEARPR2005Action.ValidatePR2005ReportOutputPage(driver, test, properties);
			}
			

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
