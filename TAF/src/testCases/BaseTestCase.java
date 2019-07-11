package testCases;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import utility.Properties;
import utility.ScreenShot;
import utility.SqLiteUtil;
import utility.Util;

public class BaseTestCase {
	public String reportException(String action, ExtentTest test, Exception exc, WebDriver driver, Properties properties, String reportFolder) {
		String msg = action + " Error: " + exc.getClass().getName() + " - " +  exc.getMessage();
		Util.printLog(test,msg,4, properties);
		takeScreenShot(action, test, driver, reportFolder);		
		return "Fail";
	}
	
	public void takeScreenShot(String action, ExtentTest test,  WebDriver driver, String reportFolder) {
		BaseAction.takeScreenShot(action, test, driver, reportFolder);	
	}
}
