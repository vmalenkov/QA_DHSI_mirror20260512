package testCases.CPP;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.CPP.CPPEnterYourInfoPageActions;
import appModules.CPP.FindLocationPageActions;
import appModules.CPP.PersonalDetailsPageActions;
import appModules.CPP.SelectLocationAndTimePageActions;
import testCases.BaseTestCase;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class CPPEnterYourInfo extends BaseTestCase{
	public String enterHCNinfo(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "Enter HCN info";
		try {
			result = "Pass";
			//driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));
			CPPEnterYourInfoPageActions.enterYourInfoPage(driver, properties, test, (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
					                                                                 (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
					                                                                 (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)),
					                                                                 (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)),
					                                                                 (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5)),
					                                                                 (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6)));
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
