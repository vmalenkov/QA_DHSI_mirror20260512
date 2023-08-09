package testCases.IPHIS;

import java.io.IOException;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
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

public class Login extends BaseTestCase {
	public String Login_Any(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,
			ExtentReports report, ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "Login Any";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			switch (properties.environment) {
			case "DTE":
				result = Login_DTE(driver, properties, ExcelUtils, dataRowNumber, report, test, result, reportFolder);
				break;
			default:
				test.fail(action + " - ENV is not implemented [" + properties.environment + "]");
				result = "Fail";
			}

		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;

	}

	public String Login_DTE(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,
			ExtentReports report, ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "LoginPage_DTE [Navigate DTE]";
			driver.manage().deleteAllCookies();
			driver.get("javascript:localStorage.clear();");
			driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));// .navigate().to

			BaseAction.closeAlert(driver, properties);
			BaseAction.closeAlert(driver, properties);
			BaseAction.closeAlert(driver, properties);

			Thread.sleep(properties.waitShort);
			try {
				appModules.BaseAction.clickOverridelink(driver);
			} catch (UnhandledAlertException f) {
				try {
					Alert alert = driver.switchTo().alert();
					String alertText = alert.getText();
					System.out.println("Alert data: " + alertText);
					alert.accept();
				} catch (NoAlertPresentException e) {
					e.printStackTrace();
				}
			}
			
			action = "LoginPage_DTE [User Acceptence Window]";
			if (appModules.BaseAction.switchToWindow(driver, "iPHIS Application", properties)) {
				test.pass(action + " - switched");
			} else {
				throw new Exception(action);
			}

			action = "LoginPage_DTE [User Acceptence - Click I Accept]";
			appModules.IPHIS.SecurityWebPortalAction.ClickIAcept(driver, properties, test);
			
			if (test.getStatus() == Status.PASS) {
				
				action = "LoginPage_DTE [Logon Window]";
				if (appModules.BaseAction.switchToWindow(driver, "10.69.11.182:10000/iPHIS65188UAT/logon.jsp", properties)) {
					test.pass(action + " - switched");
				} else {
					throw new Exception(action);
				}
				
				action = "LoginPage_DTE [Logon]";
				try {
					appModules.IPHIS.SecurityWebPortalAction.Login(driver, properties, test,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2),
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
				} catch (UnhandledAlertException | NoAlertPresentException | InterruptedException f) {
					throw f;
				}
				
				action = "LoginPage_DTE [Health Unit Window]";
				if (appModules.BaseAction.switchToWindow(driver, "http://10.69.11.182:10000/iPHIS65188UAT/logon.do",
						properties)) {
					test.pass(action + " - switched");
				} else {
					throw new Exception(action);
				}
				
				action = "LoginPage_DTE [Health Unit]";
				appModules.IPHIS.SecurityWebPortalAction.SelectHealthUnit(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4));
				action = "LoginPage_DTE [Health Unit - Next]";
				appModules.IPHIS.SecurityWebPortalAction.NavigateHealthUnitNext(driver, properties, test);
				
				//
				action = "LoginPage_DTE [IPHIS Main Window]";
				if (appModules.BaseAction.switchToWindow(driver, "http://10.69.11.182:10000/iPHIS65188UAT/healthUnitSelect.do",
						properties)) {
					test.pass(action + " - switched");
				} else {
					throw new Exception(action);
				}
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
