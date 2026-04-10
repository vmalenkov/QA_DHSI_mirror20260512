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
				appModules.REACT.SpecifyAgentsActions.AddAgentAndAccept(driver, properties, test, "DTaP",
						"DTAP-001");//DTAP-001 - Exp. 2028 Jan 04
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Add Agent #2 And Accept";
				appModules.REACT.SpecifyAgentsActions.AddAgentAndAccept(driver, properties, test, "HB",
						"X022120");
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Save Changes";
				appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Check Pop Up";
				popup = appModules.REACT.DashboardActions.CheckPopUpMessage(driver, properties, test);
			}

			if (!popup.isBlank()) {
				test.fail(action + " - ERROR [" + popup + "]");
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Validate Record Consent Page";
				appModules.REACT.RecordConsentActions.ValidateRecordConsent(driver, test, properties);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Grant Consent For Service";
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
			
			if (test.getStatus() == Status.PASS) {
				action = "Save Changes";
				appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Check Pop Up";
				popup = appModules.REACT.DashboardActions.CheckPopUpMessage(driver, properties, test);
			}

			if (!popup.isBlank()) {
				test.fail(action + " - ERROR [" + popup + "]");
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Validate Record Dose Info Page";
				appModules.REACT.RecordDoseInfoActions.ValidateRecordDoseInfo(driver, test, properties);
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
