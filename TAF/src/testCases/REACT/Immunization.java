package testCases.REACT;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import testCases.BaseTestCase;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class Immunization extends BaseTestCase {

	public String immunizeClientE2EFlow2(WebDriver driver, Properties properties, ExcelUtils ExcelUtils,
			String dataRowNumber, ExtentReports report, ExtentTest test, String result, String reportFolder)
			throws IOException {
		String action = "";
		String popup = "";
		try {
			result = "Pass";

			// Pre-Requisit: Client is fount by HCN
			action = "Navigate Client Ditails";
			appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Validate Client Details Page";
				appModules.REACT.ClientDetailsActions.ValidateClientDetails(driver, test, properties);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Navigate Imm Profile";
				appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate Imm Profile";
				appModules.REACT.ImmProfileActions.ValidateImmProfile(driver, test, properties);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Navigate  Specify Agents Default";
				appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate Specify Agents Default";
				appModules.REACT.SpecifyAgentsActions.ValidateSpecifyAgentsDefault(driver, test, properties);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Add Agent #1 And Accept";
				appModules.REACT.SpecifyAgentsActions.AddAgentAndAccept(driver, properties, test
						,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)// "DTaP"
						,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)// "DTAP-001"
						);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Add Agent #2 And Accept";
				appModules.REACT.SpecifyAgentsActions.AddAgentAndAccept(driver, properties, test
						,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)// "HB"
						,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)// "X022120"
						);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Save Changes";
				appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Check Pop Up";
				popup = appModules.REACT.DashboardActions.CheckPopUpMessage(driver, properties, test);
			}

			if (popup != null && !popup.isBlank() && !popup.toLowerCase().contains("successfully")) {
				test.fail(action + " - ERROR [" + popup + "]");
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate Record Consent Page";
				appModules.REACT.RecordConsentActions.ValidateRecordConsent(driver, test, properties);
			}

			boolean IsAnyConsentToGrant = false;
			if (test.getStatus() == Status.PASS) {
				action = "Is Any Consent To Grant";
				IsAnyConsentToGrant = appModules.REACT.RecordConsentActions.IsAnyConsentToGrant(driver, properties,
						test);
			}

			action = "Grant Consent For Service";
			if (!IsAnyConsentToGrant) {
				test.info(action + " - skip");
			} else {
				if (test.getStatus() == Status.PASS) {
					appModules.REACT.RecordConsentActions.SelectGrantConsentForService(driver, properties, test);
				}

				if (test.getStatus() == Status.PASS) {
					action = "Select Given By Client";
					appModules.REACT.RecordConsentActions.SelectGivenByClient(driver, properties, test);
				}

				if (test.getStatus() == Status.PASS) {
					action = "Grant Consent To All Agents";
					appModules.REACT.RecordConsentActions.GrantConsentToAllAgents(driver, properties, test, true);
				}
			}

			if (test.getStatus() == Status.PASS) {
				action = "Save Changes";
				appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Check Pop Up";
				popup = appModules.REACT.DashboardActions.CheckPopUpMessage(driver, properties, test);
			}

			if (popup != null && !popup.isBlank() && !popup.toLowerCase().contains("successfully")) {
				test.fail(action + " - ERROR [" + popup + "]");
			}

			for (int i = 1; i < 3; i++) {
				
				test.info("Record Dose Info Page [ Agent #" + i + "]");

				if (test.getStatus() == Status.PASS) {
					action = "Validate Record Dose Info Page [ Agent #" + i + "]";
					appModules.REACT.RecordDoseInfoActions.ValidateRecordDoseInfo(driver, test, properties);
				}
				
				if (test.getStatus() == Status.PASS) {
					action = "Select Route [ Agent #" + i + "]";
					appModules.REACT.RecordDoseInfoActions.SelectRoute(driver, properties, test
							,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5)// "Infiltrate"
							);
					//appModules.REACT.RecordDoseInfoActions.FillRoute(driver, properties, test, "Infiltrate");
				}

				if (test.getStatus() == Status.PASS) {
					action = "Select Site [ Agent #" + i + "]";
					appModules.REACT.RecordDoseInfoActions.SelectSite(driver, properties, test
							,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6)// "Arm Lt"
							);
				}
				
				if (test.getStatus() == Status.PASS) {
					action = "Select ReasonForImmunization [ Agent #" + i + "]";
					appModules.REACT.RecordDoseInfoActions.SelectReasonForImmunization(driver, properties, test
							,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 7)// "Routine"
							);
				}

				if (test.getStatus() == Status.PASS) {
					action = "Save Changes [ Agent #" + i + "]";
					appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
				}

				if (test.getStatus() == Status.PASS) {
					action = "Check Pop Up [ Agent #" + i + "]";
					popup = appModules.REACT.DashboardActions.CheckPopUpMessage(driver, properties, test);
				}

				if (popup != null && !popup.isBlank() && !popup.toLowerCase().contains("successfully")) {
					test.fail(action + " - ERROR  [ Agent #" + i + "] [" + popup + "]");
				}
				Thread.sleep(properties.waitImplicit);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Search/Create Client [validate Page]";
				appModules.REACT.SearchCreateClientActions.ValidateSearchCreateClient(driver, test, properties);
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
