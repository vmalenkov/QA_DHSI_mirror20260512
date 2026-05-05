package appModules.REACT;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebElement;

public class SelectMIEInvSummaryActions extends REACTBaseActions {
	public static void ValidateSelectMIEInvSummary(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.REACT.SelectMIEInvSummary SelectMIEInvSummary = (pageObjects.REACT.SelectMIEInvSummary) BasePage
					.getWebPage(pageObjects.REACT.SelectMIEInvSummary.PAGE, driver);

			action = "SelectMIEInvSummary [EventNameLabel]";
			if (SelectMIEInvSummary.verifyPresent_EventNameLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMIEInvSummary [SDLLabel]";
			if (SelectMIEInvSummary.verifyPresent_SDLLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMIEInvSummary [AgentHeaderLabel]";
			if (SelectMIEInvSummary.verifyPresent_AgentHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMIEInvSummary [LotNumberHeaderLabel]";
			if (SelectMIEInvSummary.verifyPresent_LotNumberHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMIEInvSummary [AvailableDosesHeaderLabel]";
			if (SelectMIEInvSummary.verifyPresent_AvailableDosesHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMIEInvSummary [DosesAdministeredKnownClientHeaderLabel]";
			if (SelectMIEInvSummary.verifyPresent_DosesAdministeredKnownClientHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMIEInvSummary [DosesWastedHeaderLabel]";
			if (SelectMIEInvSummary.verifyPresent_DosesWastedHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMIEInvSummary [DosesAdministeredOtherDosesHeaderLabel]";
			if (SelectMIEInvSummary.verifyPresent_DosesAdministeredOtherDosesHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMIEInvSummary [ExtraDosesFromVialHeaderLabel]";
			if (SelectMIEInvSummary.verifyPresent_ExtraDosesFromVialHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMIEInvSummary [AgentParameterLabel]";
			if (SelectMIEInvSummary.verifyPresent_AgentParameterLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMIEInvSummary [AgentRowWebElement]";
			if (SelectMIEInvSummary.verifyPresent_AgentRowWebElement(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMIEInvSummary [AgentInfoHeaderLabel]";
			if (SelectMIEInvSummary.verifyPresent_AgentInfoHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			if (test.getStatus() != Status.PASS) {
				BaseAction.takeScreenShot(action, test, driver, reportFolder);
			}
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static int FilterDoseParameters(WebDriver driver, Properties properties, ExtentTest test, int AgentIndex,
			String ColumnFilter, String FiledFilter, boolean doPutToReportFieldValue) throws Exception {
		String action = "SelectMIEInvSummary [Filter Dose Parameters]";

		try {

			pageObjects.REACT.SelectMIEInvSummary SelectMIEInvSummary = (pageObjects.REACT.SelectMIEInvSummary) BasePage
					.getWebPage(pageObjects.REACT.SelectMIEInvSummary.PAGE, driver);

			List<Map<String, String>> webTableData = REACTBaseActions.ParseWebTable(driver, properties, test,
					SelectMIEInvSummary.verifyPresent_AgentInfoHeaderLabel(driver, properties),
					SelectMIEInvSummary.verifyPresent_AgentRowWebElement(driver, properties),
					SelectMIEInvSummary.verifyPresent_AgentParameterLabel(driver, properties), "Select MIE Inv Summary", doPutToReportFieldValue);
			
			List<Map<String, String>> filteredTableData = REACTBaseActions.FilterWebTable(driver, properties, test,
					webTableData, AgentIndex, ColumnFilter,
					FiledFilter, "Select MIE Inv Summary", doPutToReportFieldValue);
			return filteredTableData.size();
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}
	
	public static List<Map<String, String>> ParseAgentParametersWebTable(WebDriver driver, Properties properties,
			ExtentTest test, boolean doPutToReportFieldValue) throws Exception {
		
		String action = "SelectMIEInvSummary [Parse Agents WebTable]";
		try {

			pageObjects.REACT.SelectMIEInvSummary SelectMIEInvSummary = (pageObjects.REACT.SelectMIEInvSummary) BasePage
					.getWebPage(pageObjects.REACT.SelectMIEInvSummary.PAGE, driver);

			return REACTBaseActions.ParseWebTable(driver, properties, test,
					SelectMIEInvSummary.verifyPresent_AgentInfoHeaderLabel(driver, properties),
					SelectMIEInvSummary.verifyPresent_AgentRowWebElement(driver, properties),
					SelectMIEInvSummary.verifyPresent_AgentParameterLabel(driver, properties), "SelectMIEInvSummary",
					doPutToReportFieldValue);

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}
}
