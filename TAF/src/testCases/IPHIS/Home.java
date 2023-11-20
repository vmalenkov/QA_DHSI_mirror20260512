package testCases.IPHIS;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import testCases.BaseTestCase;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;


public class Home extends BaseTestCase{

	public String verify_Home_Page(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass"; 
			
			action = "IPHIS Home Page";						
			appModules.IPHIS.HomePageActions.verify_Home_Page(driver, properties, test);
			test.pass(action + " - verified");

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;
	}
	
	public String verify_Left_Navigation(WebDriver driver,Properties properties,ExcelUtils ExcelUtils,String dataRowNumber,ExtentReports report,ExtentTest test,String result,String reportFolder) throws IOException {
		String action = "";
		try {result = "Pass"; 
			action = "Left Navigation in IPHIS Home Page";						
			appModules.IPHIS.LeftNavigationActions.verify_Left_Navigation(driver, properties, test);
			test.pass(action + " - verified");
			if (test.getStatus() != Status.PASS) {result = "Fail";}
		} catch (Exception e) {result = this.reportException(action, test, e, driver, properties, reportFolder);
		}Util.printLog(test,action + " - " + result,5,properties);return result;
	}

	public String verify_Module_from_LeftNavigation(WebDriver driver,Properties properties,ExcelUtils ExcelUtils,String dataRowNumber,ExtentReports report,ExtentTest test,String result,String reportFolder) throws IOException {
		String action = "";
		try {result = "Pass"; 
			action = "All Modules from Left Navigation in IPHIS Home Page";						
			appModules.IPHIS.LeftNavigationActions.verify_Module_from_LeftNavigation(driver, properties, test);
			test.pass(action + " - verified");
			if (test.getStatus() != Status.PASS) {result = "Fail";}
		} catch (Exception e) {result = this.reportException(action, test, e, driver, properties, reportFolder);
		}Util.printLog(test,action + " - " + result,5,properties);return result;
	}
	public String verify_Module_from_LeftNav_Demographics(WebDriver driver,Properties properties,ExcelUtils ExcelUtils,String dataRowNumber,ExtentReports report,ExtentTest test,String result,String reportFolder) throws IOException {
		String action = "";
		try {result = "Pass"; 
			action = "In Left Navigation[Demographics], START verification for all 7 Modules";						
			appModules.IPHIS.LeftNavigationActions.verify_Module_from_LeftNav_Demographics(driver, properties, test);
			test.pass(action + " - verified");
			if (test.getStatus() != Status.PASS) {result = "Fail";}
		} catch (Exception e) {result = this.reportException(action, test, e, driver, properties, reportFolder);
		}Util.printLog(test,action + " - " + result,5,properties);return result;
	}
	
	public String verify_Module_from_LeftNav_Outbreak(WebDriver driver,Properties properties,ExcelUtils ExcelUtils,String dataRowNumber,ExtentReports report,ExtentTest test,String result,String reportFolder) throws IOException {
		String action = "";
		try {result = "Pass"; 
			action = "In Left Navigation[Outbreak], START verification for all 11 Modules";						
			appModules.IPHIS.LeftNavigationActions.verify_Module_from_LeftNav_Outbreak(driver, properties, test);
			test.pass(action + " - verified");
			if (test.getStatus() != Status.PASS) {result = "Fail";}
		} catch (Exception e) {result = this.reportException(action, test, e, driver, properties, reportFolder);
		}Util.printLog(test,action + " - " + result,5,properties);return result;
	}
	
}
