package testCases.Covax;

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
import testCases.BaseTestCase;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class Shipment extends BaseTestCase{
		
	public String createShipment(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Create Shipment";
			// driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,
			// 3));
								
			appModules.Covax.ShipmentActions.createNewShipment(driver, properties, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));

			            
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;

	}
	
	public String linkShipmentLineItem(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Link Shipment line item";
			// driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,
			// 3));
								
			appModules.Covax.ShipmentActions.linkShipmentLineItem(driver, properties, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));
      
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;

	}
	
	public String linkInvVE(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Link inventory with VE";
			// driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,
			// 3));
								
			appModules.Covax.ShipmentActions.linkInvVE(driver, properties, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));
      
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
