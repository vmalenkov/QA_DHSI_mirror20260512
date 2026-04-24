package testCases.REACT;

import java.io.IOException;
import java.util.Hashtable;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import testCases.BaseTestCase;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class Dashboard extends BaseTestCase{
		
	public String verifyDashboard(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Validate Dashboard";
											
			appModules.REACT.DashboardActions.ValidateDashboard(driver, test, properties);//.verifyDashboard(driver, properties, test);

			            
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;

	}
	
	public String navigateToImmunizeClients(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Navigate To Immunize Clients";
											
			appModules.REACT.DashboardActions.navigateToImmunizeClientsTile(driver, properties, test);

			            
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;

	}
	
	public String TopMenusTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils,
			String dataRowNumber, ExtentReports report, ExtentTest test, String result, String reportFolder)
			throws IOException {
		String action = "";
		Hashtable<String, String> popups = new Hashtable<String, String>();

		try {
			result = "Pass";

			action = "Navigate Dashboard";
			appModules.REACT.DashboardActions.navigateToDashboard(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Validate Client Details Page";
				appModules.REACT.DashboardActions.ValidateDashboard(driver, test, properties);
			}	
			
			if (test.getStatus() == Status.PASS) {
				action = "Navigate Immunize Client Menu";
				appModules.REACT.DashboardActions.NavigateToImmunizeClientMenu(driver, properties, test);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Validate Search/Create Client";
				appModules.REACT.SearchCreateClientActions.ValidateSearchCreateClient(driver, test, properties);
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
