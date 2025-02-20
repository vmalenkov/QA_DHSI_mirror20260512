package testCases.OHISS;

import java.io.IOException;
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import testCases.BaseTestCase;
//import appModules.EnterPINAction;
//import pageObjects.EnterPINPage;
//import pageObjects.UserPolicyPage;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class Shared extends BaseTestCase {

	public String LoginTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			
			action = "OHISS App [Login]";
			testCases.OneId oneId = new testCases.OneId();
			oneId.Login(driver, properties, ExcelUtils, dataRowNumber, report, test, result, reportFolder);
			
			if (test.getStatus() != Status.PASS) {
				return "Fail";
			}			
			
			action = "Select PHU Office [Validate Page]";
			appModules.OHISS.SelectPHUOfficePgAction.ValidateSelectPHUOfficePg(driver, test, properties);
				
			if (test.getStatus() != Status.PASS) {
				return "Fail";
			}
			
			String phu = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6);
			action = "Select PHU Office [" + phu +"]";
			appModules.OHISS.SelectPHUOfficePgAction.Select_PHUOffice(driver, properties, test,phu );
					
			if (test.getStatus() != Status.PASS) {
				return "Fail";
			}
			
			action = "Acceptable Use Policy [Validate Page]";
			appModules.OHISS.AcceptableUsePolicyPgAction.ValidateAcceptableUsePolicyPg(driver, test, properties);
						
			if (test.getStatus() != Status.PASS) {
				return "Fail";
			}
			
			action = "Acceptable Use Policy [Accept]";
			appModules.OHISS.AcceptableUsePolicyPgAction.Accept(driver, properties, test);
							
			if (test.getStatus() != Status.PASS) {
				return "Fail";
			}
			
			action = "Acceptable Use Policy [Validate Page]";
			appModules.OHISS.SharedPgAction.ValidateSharedPg(driver, test, properties);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.BaseAction.acceptAlert(driver,properties);
		}
		
		Util.printLog(test, action + " - " + result, 5,properties);
		return result;
	}
}
