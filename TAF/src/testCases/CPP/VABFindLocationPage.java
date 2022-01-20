package testCases.CPP;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.CPP.FindLocationPageActions;
import testCases.BaseTestCase;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class VABFindLocationPage extends BaseTestCase{
	public String findLocation(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "Find location";
		try {
			result = "Pass";
			//driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));
			FindLocationPageActions.findLocationPage(driver, properties, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)));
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
