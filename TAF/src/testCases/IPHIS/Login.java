package testCases.IPHIS;

import java.io.IOException;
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
	
	
	private String LoginAny(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			action = "Open System User Agreement window";
			driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));
			test.pass(action + " - verified");

			String winHandle_IPHIS_Start = BaseAction.getCurrentWindow(properties.driver, properties);
			BaseAction.switchToNewWindow(properties.driver, properties, winHandle_IPHIS_Start);		
		
			action = "System User Agreement page";
			appModules.IPHIS.SysUseAgreePageActions.verify_SysUseAgree_Page(driver, properties, test);
			test.pass(action + " - verified");
			
			action = "System User Agreement";
			appModules.IPHIS.SysUseAgreePageActions.Accept_SystemUserAgreement(driver, properties, test);
			test.pass(action + " - accepted");
			
			BaseAction.switchToNewWindow(properties.driver, properties, winHandle_IPHIS_Start);				
			action = "Logon User Credentials Page";
			appModules.IPHIS.LogonUserPageActions.verify_LogonUser_Page(driver, properties, test);
			test.pass(action + " - verified");
			
			action = "Logon User Credentials";
			String user = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2);
			String psw = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3);
			appModules.IPHIS.LogonUserPageActions.EnterCredentialsAndLogin(driver, properties, test, user, psw);
			test.pass(action + " - entered and logon");
			
			action = "Logon Health Unit Page";
			appModules.IPHIS.LogonHUPageActions.verify_LogonHU_Page(driver, properties, test);
			test.pass(action + " - verified");
			
			action = "Health Unit";
			String phu = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4);
			appModules.IPHIS.LogonHUPageActions.SelectPHUandNext(driver, properties, test, phu);
			test.pass(action + " - selected and logon");
			
			BaseAction.getCurrentWindow(properties.driver, properties);	
			Util.printLog(null, "Logon IPHIS home page successfully by account("+user+") and HU("+phu+")", 4, properties);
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