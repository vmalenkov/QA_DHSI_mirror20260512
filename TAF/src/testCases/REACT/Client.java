package testCases.REACT;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.REACT.DashboardActions;
//import ae.common.data.Client;
import testCases.BaseTestCase;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class Client extends BaseTestCase {

	private boolean isClientSet = false;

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
			String HCN = "";
			String ClientID = "";
			String ExpectedHCN = "";
			String LastName = "";
			String FirstName = "";
			String MiddleName = "";
			String Gender = "";
			String DOB = "";
			String PostalCode = "";
			String PhoneNumber = "";

			if (dataRowNumber.equalsIgnoreCase("NA")) {
				HCN = ae.common.data.Client.HCN;
				ClientID = ae.common.data.Client.ClientID;
				ExpectedHCN = "NA";
				LastName = ae.common.data.Client.LastName;
				FirstName = ae.common.data.Client.FirstName;
				MiddleName = ae.common.data.Client.MiddleName;
				Gender = ae.common.data.Client.Sex_MFO;

				DOB = LocalDate
						.parse(ae.common.data.Client.DOB_YYYYMMDD,
								DateTimeFormatter.ofPattern(ae.common.data.Client.DOB_YYYYMMDD_FORMAT))
						.format(DateTimeFormatter.ofPattern("yyyy MMM dd"));

				PostalCode = "NA";
				PhoneNumber = "NA";

			} else {
				HCN = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1);
				ClientID = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2);
				ExpectedHCN = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3);
				LastName = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4);
				FirstName = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5);
				MiddleName = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6);
				Gender = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 7);
				DOB = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 8);
				PostalCode = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 9);
				PhoneNumber = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 10);
			}

			action = "navigate To Dashboard";
			appModules.REACT.DashboardActions.navigateToDashboard(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "REACT Dashboard [navigate To ImmunizeClients]";
				new Dashboard().navigateToImmunizeClients(driver, properties, ExcelUtils, dataRowNumber, report, test,
						result, reportFolder);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Search/Create Client [validate Page]";
				this.validateSearchCreateClientPage(driver, properties, ExcelUtils, dataRowNumber, report, test, result,
						reportFolder);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Search/Create Client [fillHCN]";
				appModules.REACT.SearchCreateClientActions.fillHCN(driver, properties, test, HCN);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Search/Create Client [SearchByHCN]";
				appModules.REACT.SearchCreateClientActions.SearchByHCN(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Search/Create Client [ValidateSearchByHCNResults]";
				appModules.REACT.SearchCreateClientActions.ValidateSearchByHCNResults(driver, test, properties,
						ClientID, ExpectedHCN, LastName, FirstName, MiddleName, Gender, DOB, PostalCode, PhoneNumber);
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

	public String createClient(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,
			ExtentReports report, ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";

			action = "Set Client Object";
			if (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6).equalsIgnoreCase("!DUPLICATE!")) {
				test.pass(action + " - remove [Client.HCN]");
				ae.common.data.Client.HCN = null;
			} else {
				isClientSet = appModules.REACT.ClientsActions.initClientObject(driver, properties, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1),
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2),
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3),
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4),
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5));

				if (!isClientSet) {
					test.fail(action + " - ERROR");
				}
			}

			if (test.getStatus() == Status.PASS) {
				action = "Navigate Dashboard";
				appModules.REACT.DashboardActions.navigateToDashboard(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Navigate SearchCreateClient";
				appModules.REACT.DashboardActions.navigateToImmunizeClientsTile(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Navigate Advance Search";
				appModules.REACT.SearchCreateClientActions.NavigateAdvancedSearch(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Fill Last/First Name Search Filters";
				appModules.REACT.SearchCreateClientActions.FillLastName(driver, properties, test,
						ae.common.data.Client.LastName);
				appModules.REACT.SearchCreateClientActions.FillFirstName(driver, properties, test,
						ae.common.data.Client.FirstName);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Search Client";
				appModules.REACT.SearchCreateClientActions.AdvancedSearch(driver, properties, test);
				appModules.REACT.SearchCreateClientActions.AdvancedSearch(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Navigate Create Client";
				appModules.REACT.SearchCreateClientActions.NavigateCreateClient(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate Create Client Page";
				appModules.REACT.CreateClientActions.ValidateCreateClient(driver, test, properties);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Fill Client Info";
				appModules.REACT.CreateClientActions.FillClientDetails(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Save Client";
				appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
			}

			if (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6).equalsIgnoreCase("!DUPLICATE!")) {
				if (test.getStatus() == Status.PASS) {
					action = "Validate Duplicate Client Modal";
					appModules.REACT.DuplicateClientActions.ValidateDuplicateClient(driver, test, properties);
				}

				if (test.getStatus() == Status.PASS) {
					action = "Confirm Duplicate Client Modal";
					appModules.REACT.DuplicateClientActions.Confirm(driver, test, properties);
				}

				if (test.getStatus() == Status.PASS) {
					action = "Save Duplicated Client";
					appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
				}
			}

			action = "Client Details [Page]";
			appModules.REACT.ClientDetailsActions.ValidateClientDetails(driver, test, properties);
			action = "Client Details - Personal Info [Page]";
			appModules.REACT.CDPersonalInfoActions.ValidateCDPersonalInfo(driver, test, properties);

			if (test.getStatus() == Status.PASS) {
				action = "Client Details [Client ID]";
				ae.common.data.Client.ClientID = appModules.REACT.ClientDetailsActions.ExtractClientID(driver, test,
						properties);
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

	public String UpdateClientContactDetails(WebDriver driver, Properties properties, ExcelUtils ExcelUtils,
			String dataRowNumber, ExtentReports report, ExtentTest test, String result, String reportFolder)
			throws IOException {
		String action = "";
		try {
			result = "Pass";

			// Pre-requisit: Client is found

			action = "Navigate Client Ditails";
			appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Validate Client Details Page";
				appModules.REACT.ClientDetailsActions.ValidateClientDetails(driver, test, properties);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Navigate Contact Information";
				appModules.REACT.ClientDetailsActions.NavigateContactInformation(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate Client Contact Information Page";
				appModules.REACT.CDContactInfoActions.ValidateCDContactInformation(driver, test, properties);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Navigate Add Address";
				appModules.REACT.CDContactInfoActions.NavigateAddAddress(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate Add/Update Address";
				appModules.REACT.CDAddUpdateAddressActions.ValidateCDAddUpdateAddress(driver, test, properties);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Fill Address Info";
				ca.moh.panorama.client.Client client = new ca.moh.panorama.client.ClientGenerator().getClient();
				String AddressType = "Home/Residence";
				if (client.getAddressType().equalsIgnoreCase("PST")) {
					AddressType = "Postal Address";
				}
				String Province = "Ontario";
				if (client.getAddressProvince().equalsIgnoreCase("QC")) {
					// Province = "Quebec";
				}
				appModules.REACT.CDAddUpdateAddressActions.FillAddressDetails(driver, properties, test, AddressType,
						client.getAddressStreetNum(), client.getAddressStreetName().replace("\"", ""), "Street",
						Province, "Toronto" // client.getAddressCity().replace("\"","")
						, client.getAddressPostalCode());

			}

			if (test.getStatus() == Status.PASS) {
				action = "Add Address";
				appModules.REACT.CDAddUpdateAddressActions.AddEdit(driver, test, properties);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Navigate Next to Save Address";
				appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate ImmProfile Page";
				appModules.REACT.ImmProfileActions.ValidateImmProfile(driver, test, properties);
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
