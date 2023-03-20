package testCases.Covax;

import java.io.IOException;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.UnhandledAlertException;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import testCases.BaseTestCase;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class HomePage extends BaseTestCase{
		
	public String SearchAndSetInContext(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Search client and set in context";
			// driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,
			// 3));
								
			appModules.Covax.HomePageActions.searchClient(driver, properties, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));

			            
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;

	}
	
	public String verifyJobCreated(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Verify job created in Covax";
			// driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,
			// 3));
								
			appModules.Covax.HomePageActions.verifyJobCreated(driver, properties, test);

			            
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;

	}
	
	public String verifyJobCancelled(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Verify job cancelled in Covax";
			// driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,
			// 3));
								
			appModules.Covax.HomePageActions.verifyJobCancelled(driver, properties, test);

			            
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;

	}
	
	public String navigateToClientsTab(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Navigate to clients tab";
			// driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,
			// 3));
								
			appModules.Covax.ClientsActions.navigateToClientsTab(driver, properties, test);

			            
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;

	}
}
