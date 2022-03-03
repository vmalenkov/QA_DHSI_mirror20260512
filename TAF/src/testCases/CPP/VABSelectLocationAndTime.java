package testCases.CPP;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.CPP.FindLocationPageActions;
import appModules.CPP.SelectLocationAndTimePageActions;
import testCases.BaseTestCase;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class VABSelectLocationAndTime extends BaseTestCase{
	public String selectLocationAndTime(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "Select location and time";
		try {
			result = "Pass";
			//driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));
			SelectLocationAndTimePageActions.selctLocationAndTime(driver, properties, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)));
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
