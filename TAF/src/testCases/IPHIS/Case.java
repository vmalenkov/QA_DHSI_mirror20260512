package testCases.IPHIS;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import testCases.BaseTestCase;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class Case extends BaseTestCase{
	

	public String verify_Search_Page(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";	
		try{
			action = "Navigate To Case Search Page";							
			appModules.IPHIS.HomePageActions.navigateToCaseSearchPage(driver, properties, test);
			test.pass(action + " - pass");
			
			action = "Search Case page";
			appModules.IPHIS.CaseSrhPageActions.verify_searchCase_Page(driver, properties, test);
			test.pass(action + " - verified");
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;
	}
	
	public String search_Case(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass"; 

			action = "Search Case filter value";
			appModules.IPHIS.CaseSrhPageActions.fillInValueInSearchFilter(driver, properties, test,
					                    ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));
			test.pass(action + " - input");

			action = "Start to Case Search function";
			appModules.IPHIS.CaseSrhPageActions.searchCase(driver, properties, test);
			test.pass(action + " - pass");

			action = "Search Case results";			
			appModules.IPHIS.CaseSrhResultPageActions.verify_CaseSearchResult_Page(driver, properties, test);
			test.pass(action + " - validated");			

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
