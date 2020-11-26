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

public class Login extends BaseTestCase{
	public String Login_Any(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "Login";
		try {
			// Thread.sleep(60000);
			result = "Pass";
			result  = LoginAny(driver, properties, ExcelUtils, dataRowNumber, report, test, result, reportFolder);
		/*	switch (properties.environment) {
			case "PROD":
			case "TRAIN":
				//result  = Login_PROD(driver, properties, ExcelUtils, dataRowNumber, report, test, result, reportFolder);
				break;
			case "UAT":
				result  = Login_UAT(driver, properties, ExcelUtils, dataRowNumber, report, test, result, reportFolder);
				break;	
			default:
				if(properties.environment.toUpperCase().indexOf("QA")>-1) {
				//	result  = Login_DTE(driver, properties, ExcelUtils, dataRowNumber, report, test, result, reportFolder);
				}else {
					test.fail(action + " - ENV is not implemented [" + properties.environment +"]");
					result = "Fail";
				}
			} */
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;

	}
	
	
	public String LoginAny(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "LoginPage";
			// driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,
			// 3));
			driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));//.navigate().to
						
			appModules.CCM.LoginAction.Login(driver, properties, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));

			            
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
