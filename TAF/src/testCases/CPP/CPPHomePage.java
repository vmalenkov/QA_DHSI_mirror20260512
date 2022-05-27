package testCases.CPP;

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
import appModules.CPP.CPPHomePageActions;
import testCases.BaseTestCase;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class CPPHomePage extends BaseTestCase{
	public String verifyCPPHomePage(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "Verify CPP home page loaded";
		try {
			result = "Pass";
			driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));
			properties.host = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1).split("/")[2];
			CPPHomePageActions.verifyCPPHomePage(driver, properties, test);
			if(test.getStatus() != Status.PASS){
				  result = "Fail";
			  }
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;
	}
	
	public String cppClickBookButton(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "CPP home page - Select terms of use and click continue";
		try {
			result = "Pass";
			//driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));
			CPPHomePageActions.selectTermsOfUse(driver, properties, test);
			if(test.getStatus() != Status.PASS){
				  result = "Fail";
			  }
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;
	}
	
}
