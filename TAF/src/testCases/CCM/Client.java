package testCases.CCM;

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

public class Client extends BaseTestCase{
	
	public String CreateNewClient(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";
			action = "Create New Client";
			appModules.CCM.ClientsActions.createNewClient(driver, properties, test, dataRowNumber, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
                     (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
                     (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)),
                     (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)),
                     (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5)),
                     (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6)),
                     (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 7)),
                     (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 8)),
                     (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 9)));
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;

	}
	public String SearchClient(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			
			result = "Pass";
			action = "Search Client";
			appModules.CCM.ClientsActions.SearchClient(driver, properties, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)));
			
			action = "Validate Client Details Page";
			appModules.CCM.ClientDetailsActions.ValidateClientDetails(driver, test, properties);
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;
	}
}
