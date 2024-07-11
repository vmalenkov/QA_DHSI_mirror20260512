package testCases.Covax;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import testCases.BaseTestCase;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class ProductLot extends BaseTestCase{
		
	public String createProductLot(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Create Product Lot";
			// driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,
			// 3));
								
			appModules.Covax.ProductLotActions.createNewProductLot(driver, properties, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));

			            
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
