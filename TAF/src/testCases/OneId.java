package testCases;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import appModules.eHealthPortal.eHealthPortalAction;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class OneId extends BaseTestCase{
	
	public String Login(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			
			String url = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1);
			action = "eHealth Portal - Navigate URL [" + url + "]";			
			driver.get(url);
			
			action = "eHealth Portal [Enter Credentials]";
			appModules.OneId.OneIdAction.Login(driver, properties, ExcelUtils, dataRowNumber, report, test, result, reportFolder);
			action = "eHealth Portal [Answer Security Questions]";
			appModules.OneId.OneIdAction.AnswerSecurityQuestions(driver, properties, ExcelUtils, dataRowNumber, report, test, result, reportFolder);
			
//			action = "eHealth Portal [Pause For Manual Entry]";
//			eHealthPortalAction.flowPauseForManualEntry();
			
			action = "eHealth Portal [Navigate OHISS UAT]";
			appModules.OneId.MyWorkspaceAction.NavigateOHISSUAT(driver, properties, ExcelUtils, dataRowNumber, report, test, result, reportFolder);			
			
			String appWindTab = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2);
            action = "eHealth Portal - Switch to App Window/Tab [" + appWindTab + "]";
			if (appModules.BaseAction.waitForWindow(driver,appWindTab,properties)) { 
				test.pass(action + " - PASS");
			} else {
				throw new Exception(action);
			}       
						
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
