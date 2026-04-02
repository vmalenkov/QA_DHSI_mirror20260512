package testCases.REACT;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

//import ae.common.data.Client;
import testCases.BaseTestCase;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class Client extends BaseTestCase {

	public String validateSearchCreateClientPage(WebDriver driver, Properties properties, ExcelUtils ExcelUtils,
			String dataRowNumber, ExtentReports report, ExtentTest test, String result, String reportFolder)
			throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Verify Immunize Client Page";

			appModules.REACT.SearchCreateClientActions.ValidateSearchCreateClient(driver, test, properties);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;

	}

	// replaced
	public String verifyImmunizeClientPage(WebDriver driver, Properties properties, ExcelUtils ExcelUtils,
			String dataRowNumber, ExtentReports report, ExtentTest test, String result, String reportFolder)
			throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Verify Immunize Client Page";

			appModules.REACT.ClientsActions.ValidateImmunizeClient(driver, test, properties);// .verifyImmunizeClientPage(driver,
																								// properties, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;

	}

//	public String searchClientByHCNDepricated(WebDriver driver, Properties properties, ExcelUtils ExcelUtils,
//			String dataRowNumber, ExtentReports report, ExtentTest test, String result, String reportFolder)
//			throws IOException {
//		String action = "";
//		try {
//			// Thread.sleep(60000);
//			result = "Pass";
//
//			action = "Search client by HCN";
//			// driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,
//			// 3));
//
//			appModules.REACT.ClientsActions.searchClientByHCN(driver, properties, test,
//					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1),
//					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2),
//					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3),
//					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4),
//					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5),
//					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6),
//					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 7),
//					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 8),
//					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 9),
//					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 10));
//
//			if (test.getStatus() != Status.PASS) {
//				result = "Fail";
//			}
//		} catch (Exception e) {
//			result = this.reportException(action, test, e, driver, properties, reportFolder);
//		}
//		Util.printLog(test, action + " - " + result, 5, properties);
//		return result;
//
//	}

	public String searchClientByHCN(WebDriver driver, Properties properties, ExcelUtils ExcelUtils,
			String dataRowNumber, ExtentReports report, ExtentTest test, String result, String reportFolder)
			throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Search/Create Client [HCN]";

			if (!ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1).equalsIgnoreCase("NA")) {
				appModules.REACT.SearchCreateClientActions.fillHCN(driver, properties, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));

				if (test.getStatus() == Status.PASS) {
					appModules.REACT.SearchCreateClientActions.SearchByHCN(driver, properties, test);
				}
				
				if (test.getStatus() == Status.PASS) {
					appModules.REACT.SearchCreateClientActions.ValidateSearchByHCNResults(driver, test, properties,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)
							,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)
							,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)
							,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5)
							,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6)
							,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 7)
							,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 8)
							,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 9)
							,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 10));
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

	public String searchClientByName(WebDriver driver, Properties properties, ExcelUtils ExcelUtils,
			String dataRowNumber, ExtentReports report, ExtentTest test, String result, String reportFolder)
			throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Search client by Name";
			// driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,
			// 3));

			appModules.REACT.ClientsActions.searchClientByName(driver, properties, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 7),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 8),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 9),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 10));

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;

	}

	public String createNewClient(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,
			ExtentReports report, ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Create new client";
			// driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,
			// 3));

			appModules.REACT.ClientsActions.createNewClient(driver, properties, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4));

			
			action = "Client Details [Page]";
			appModules.REACT.ClientDetailsActions.ValidateClientDetails(driver, test, properties);	
			action = "Client Details - Personal Info [Page]";
			appModules.REACT.CDPersonalInfoActions.ValidateCDPersonalInfo(driver, test, properties);
			
			if (test.getStatus() == Status.PASS) {
				action = "Client Details [Client ID]";
				ae.common.data.Client.ClientID = appModules.REACT.ClientDetailsActions.ExtractClientID(driver, test, properties);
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
