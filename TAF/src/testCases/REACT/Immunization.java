package testCases.REACT;

import java.io.IOException;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.REACT.REACTBaseActions;
import testCases.BaseTestCase;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class Immunization extends BaseTestCase {

	private String idMIE = "NA";
	private String agentMIE = "NA";
	private Map<String, String> rowMIEAgent = null;

	public String ImmunizeClientE2ETest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils,
			String dataRowNumber, ExtentReports report, ExtentTest test, String result, String reportFolder)
			throws IOException {
		String action = "";
		Hashtable<String, String> popups = new Hashtable<String, String>();
		int agentCount = -1;
		try {
			result = "Pass";
			agentCount = Integer.parseInt(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 14));

			// Pre-Requisit: Client is fount by HCN
			action = "Navigate Client Ditails";
			test.info(action);
			appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Validate Client Details Page";
				appModules.REACT.ClientDetailsActions.ValidateClientDetails(driver, test, properties);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Navigate Imm Profile";
				test.info(action);
				appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
			}

			// if the Client is in a valid MEI, extra page will be present
			if (test.getStatus() == Status.PASS) {
				action = "Navigate Select ImmEvent or Specify Agents Default";
				test.info(action);
				appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
			}

			String MIEventID = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 13);

			if (test.getStatus() == Status.PASS) {
				action = "Validate Select ImmEvent";
				if (appModules.REACT.IPSelectImmEventActions.IsIPSelectImmEventNavigated(driver, test, properties)) {

					if (MIEventID.equalsIgnoreCase("NA")) {
						action = "Select Immunize Client";
						test.info(action);
					} else {
						action = "Select Immunize Client as part of a Mass Immunization Event";
						test.info(action);
						appModules.REACT.IPSelectImmEventActions.SelectImmClientByMIE(driver, properties, test);

						if (test.getStatus() == Status.PASS) {
							action = "Validate Select Mass Immunization Event SubSection";
							test.info(action);
							appModules.REACT.IPSelectImmEventActions
									.ValidateSelectMassImmunizationEventSubSection(driver, test, properties);
						}

						if (test.getStatus() == Status.PASS) {
							action = "Select Event [" + MIEventID + "]";
							test.info(action);
							appModules.REACT.IPSelectImmEventActions.SelectMIEvent(driver, properties, test, MIEventID);
						}
					}

					action = "Navigate Specify Agents Default";
					test.info(action);
					appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
				}
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate Specify Agents Default";
				test.info(action);
				appModules.REACT.SpecifyAgentsActions.ValidateSpecifyAgentsDefault(driver, test, properties);
			}

			if (MIEventID.equalsIgnoreCase("NA")) {
				if (test.getStatus() == Status.PASS) {
					action = "Add Agent #1 And Accept";
					test.info(action);
					appModules.REACT.SpecifyAgentsActions.AddAgentAndAccept(driver, properties, test,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)// "DTaP"
							, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)// "DTAP-001"
					);
				}

				if (test.getStatus() == Status.PASS) {
					action = "Add Agent #2 And Accept";
					appModules.REACT.SpecifyAgentsActions.AddAgentAndAccept(driver, properties, test,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)// "HB"
							, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)// "X022120"
					);
				}
			} else {
				if (test.getStatus() == Status.PASS) {
					action = "Validate Specify Agents By MEI";
					test.info(action);
					appModules.REACT.SpecifyAgentsActions.ValidateSpecifyAgentsByMEI(driver, test, properties);
				}
			}

			if (test.getStatus() == Status.PASS) {
				action = "Save Changes";
				test.info(action);
				appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Check Pop Up";
				popups = appModules.REACT.DashboardActions.CheckPopUpMessages(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				for (int j = 0; j < popups.size(); j++) {
					if (!popups.get(String.valueOf(j)).toLowerCase().contains("successfully")) {
						test.fail(action + " - ERROR [" + popups.get(String.valueOf(j)) + "]");
					}
				}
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
				test.info(action);
				appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Check Pop Up";
				popups = appModules.REACT.DashboardActions.CheckPopUpMessages(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				for (int j = 0; j < popups.size(); j++) {
					if (!popups.get(String.valueOf(j)).toLowerCase().contains("successfully")) {
						test.fail(action + " - ERROR [" + popups.get(String.valueOf(j)) + "]");
					}
				}
			}

			agentCount++;

			for (int i = 1; i < agentCount; i++) {

				test.info("Record Dose Info Page [ Agent #" + i + "]");

				if (MIEventID.equalsIgnoreCase("NA")) {
					if (test.getStatus() == Status.PASS) {
						action = "Validate Record Dose Info Page [ Agent #" + i + "]";
						test.info(action);
						appModules.REACT.RecordDoseInfoActions.ValidateRecordDoseInfo(driver, test, properties);
					}

					if (test.getStatus() == Status.PASS) {
						action = "Select Route [ Agent #" + i + "]";
						appModules.REACT.RecordDoseInfoActions.SelectRoute(driver, properties, test,
								ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5)// "Infiltrate"
						);
						// appModules.REACT.RecordDoseInfoActions.FillRoute(driver, properties, test,
						// "Infiltrate");
					}

					if (test.getStatus() == Status.PASS) {
						action = "Select Site [ Agent #" + i + "]";
						appModules.REACT.RecordDoseInfoActions.SelectSite(driver, properties, test,
								ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6)// "Arm Lt"
						);
					}

					if (test.getStatus() == Status.PASS) {
						action = "Select ReasonForImmunization [ Agent #" + i + "]";
						appModules.REACT.RecordDoseInfoActions.SelectReasonForImmunization(driver, properties, test,
								ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 7)// "Routine"
						);
					}

					if (test.getStatus() == Status.PASS) {
						action = "Save Changes [ Agent #" + i + "]";
						test.info(action);
						appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
					}

					if (test.getStatus() == Status.PASS) {
						action = "Check Pop Up [ Agent #" + i + "]";
						popups = appModules.REACT.DashboardActions.CheckPopUpMessages(driver, properties, test);
					}

					if (test.getStatus() == Status.PASS) {
						boolean isPopuupToGetFound = false;
						String popuupToGet = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 8);
						for (int j = 0; j < popups.size(); j++) {
							if (!popups.get(String.valueOf(j)).toLowerCase().contains("successfully")) {
								test.fail(action + " - ERROR [" + popups.get(String.valueOf(j)) + "]");
							}

							if (!popuupToGet.equalsIgnoreCase("NA")
									&& popups.get(String.valueOf(j)).indexOf(popuupToGet) > 0) {
								isPopuupToGetFound = true;
							}
						}
						if (!popuupToGet.equalsIgnoreCase("NA") && !isPopuupToGetFound) {
							for (int j = 0; j < popups.size(); j++) {
								test.info(action + " [" + popups.get(String.valueOf(j)) + "]");
							}
							test.fail(action + " - missing expected [" + popuupToGet + "]");
						}
					}
				} else {
					if (test.getStatus() == Status.PASS) {
						action = "Validate Record Dose Info By Event Page [ Agent #" + i + "]";
						test.info(action);
						appModules.REACT.RecordDoseInfoActions.ValidateRecordDoseInfoViaEvent(driver, test, properties);
					}

					if (test.getStatus() == Status.PASS) {
						action = "Skip Record Dose Info By Event Page [ Agent #" + i + "]";
						test.info(action);
						appModules.REACT.RecordDoseInfoActions.Skip(driver, properties, test);
					}

					if (test.getStatus() == Status.PASS) {
						action = "Continue Skip Record Dose Info By Event Page [ Agent #" + i + "]";
						test.info(action);
						appModules.REACT.RecordDoseInfoActions.SkipImmContinue(driver, properties, test);
					}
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

	public String ImmHistoryValidateAndDeleteTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils,
			String dataRowNumber, ExtentReports report, ExtentTest test, String result, String reportFolder)
			throws IOException {
		String action = "";
		Hashtable<String, String> popups = new Hashtable<String, String>();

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
				action = "Validate Imm Summary";
				appModules.REACT.IPSummaryActions.ValidateIPSummary(driver, test, properties);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Expand All Imm Summary Row";
				if (appModules.REACT.IPSummaryActions.ExpandRowAll(driver, properties, test) == 0) {
					test.fail(action + " - nothing to expand");
				}
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate Imm Summary Value [Agent #1]";
				appModules.REACT.IPSummaryActions.ValidateTableCellValue(driver, properties, test, "Agent #1",
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));

				action = "Validate Imm Summary Value [Trade Name #1]";
				appModules.REACT.IPSummaryActions.ValidateTableCellValue(driver, properties, test, "Trade Name #1",
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 9));

				action = "Validate Imm Summary Value [Dosage #1]";
				appModules.REACT.IPSummaryActions.ValidateTableCellValue(driver, properties, test, "Dosage #1",
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 10));

				action = "Validate Imm Summary Value [Agent #2]";
				appModules.REACT.IPSummaryActions.ValidateTableCellValue(driver, properties, test, "Agent #2",
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));

				action = "Validate Imm Summary Value [Trade Name #2]";
				appModules.REACT.IPSummaryActions.ValidateTableCellValue(driver, properties, test, "Trade Name #2",
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 11));

				action = "Validate Imm Summary Value [Dosage #2]";
				appModules.REACT.IPSummaryActions.ValidateTableCellValue(driver, properties, test, "Dosage #2",
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 12));

				action = "Validate Imm Summary Value [Site]";
				appModules.REACT.IPSummaryActions.ValidateTableCellValue(driver, properties, test, "Site",
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6));
			}

			if (test.getStatus() == Status.PASS) {
				action = "Delete Imm Summary Row";
				appModules.REACT.IPSummaryActions.Delete(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Confirm Delete Imm Summary Row";
				appModules.REACT.IPSummaryActions.ConfirmDelete(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Check Pop Up";
				popups = appModules.REACT.DashboardActions.CheckPopUpMessages(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				if (popups.size() == 0) {
					test.fail(action + " - no Imm Delete Confirmation PopuUp");
				} else {
					for (int j = 0; j < popups.size(); j++) {
						if (popups.get(String.valueOf(j)).toLowerCase().contains("successfully deleted")) {
							test.pass(action + " - Imm Delete Confirmation PopuUp [" + popups.get(String.valueOf(j))
									+ "]");
							break;
						}
					}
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

	public String MassImmsEventInventorySummaryTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils,
			String dataRowNumber, ExtentReports report, ExtentTest test, String result, String reportFolder)
			throws IOException {
		String action = "";
		String page = "";

		try {
			result = "Pass";
			// agentCount =
			// Integer.parseInt(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1,
			// 14));

			// Pre-Requisit: MIE exists for the ORG
			action = "Navigate MassImmsInvSummary";
			test.info(action);
			appModules.REACT.DashboardActions.NavigateToMassImmsInvSummaryMenu(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Validate Select Mass Imm Event Page";
				appModules.REACT.SelectMassImmEventActions.ValidateSelectMassImmEvent(driver, test, properties);
			}

			int eventCnt = 0;
			if (test.getStatus() == Status.PASS) {
				action = "Read Mass Immunization Event Info";
				test.info(action);
				List<Map<String, String>> eventsTable = appModules.REACT.SelectMassImmEventActions
						.ParseDoseParametersWebTable(driver, properties, test, false);
				eventCnt = eventsTable.size();

				action += " - rows CNT [" + eventCnt + "]";
				if (eventCnt == 0) {
					test.fail(action);
				} else {
					test.pass(action);

					Map<String, String> eventRow = null;
					if (this.idMIE.equalsIgnoreCase("NA")) {
						// Get the first [0] row for Event Id
						eventRow = REACTBaseActions.GetWebTableField(driver, properties, test, eventsTable, 0, "NA",
								"NA", "Select a Mass Immunization Event", false);
					} else {
						// Get the first [0] row for Event Id
						eventRow = REACTBaseActions.GetWebTableField(driver, properties, test, eventsTable, -1,
								"Event Id", idMIE, "Select a Mass Immunization Event", false);
					}

					if (eventRow == null) {
						test.fail(action + " Event Row is not found");
					} else {
						idMIE = eventRow.get("Event Id");
						test.pass(action + " Event #1 [" + idMIE + "]");
					}
				}
			}

			if (test.getStatus() == Status.PASS) {
				action = "Select Event [" + idMIE + "]";
				test.info(action);
				appModules.REACT.SelectMassImmEventActions.SelectEvent(driver, properties, test, idMIE);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Navigate Event [" + idMIE + "]";
				test.info(action);
				appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate Mass Immunization Event - Inventory Summary Page";
				test.info(action);
				appModules.REACT.SelectMIEInvSummaryActions.ValidateSelectMIEInvSummary(driver, test, properties);
			}

			// read Agents Info and extract data
//			if (test.getStatus() == Status.PASS) {
//				action = "Read Agents Info";
//				test.info(action);
//				appModules.REACT.SelectMIEInvSummaryActions.FilterDoseParameters(driver, properties, test, -1, "NA",
//						"NA", false);
//			}

			int agentsCnt = 0;
			// String eventID = "NA";
			if (test.getStatus() == Status.PASS) {
				page = "Mass Immunization Event - Inventory Summary";
				action = page + " [Read]";
				test.info(action);
				List<Map<String, String>> agentssTable = appModules.REACT.SelectMIEInvSummaryActions
						.ParseAgentParametersWebTable(driver, properties, test, false);
				agentsCnt = agentssTable.size();

				action += " - rows CNT [" + agentsCnt + "]";
				if (eventCnt == 0) {
					test.fail(action);
				} else {
					test.pass(action);

					if (agentMIE.equalsIgnoreCase("NA")) {
						action = page + " Parse row [0]";
						rowMIEAgent = REACTBaseActions.GetWebTableField(driver, properties, test, agentssTable, 0, "NA",
								"NA", page, false);
					} else {
						action = page + " Parse row [" + agentMIE + "]";
						rowMIEAgent = REACTBaseActions.GetWebTableField(driver, properties, test, agentssTable, -1,
								"Agent", agentMIE, page, false);
					}

					if (rowMIEAgent == null) {
						test.fail(action + " - not found");
					} else {
						for (Map.Entry<String, String> entry : rowMIEAgent.entrySet()) {
							String key = entry.getKey();
							String value = entry.getValue();
							System.out.println(key + " = " + value);
							test.info(action + " " + key + " [" + value + "]");
						}

						agentMIE = rowMIEAgent.get("Agent");
						test.info(page + " Agent extracted [" + agentMIE + "]");
					}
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

	// Pre-Requisit: MIE exists for the ORG
	public String OtherDosesTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,
			ExtentReports report, ExtentTest test, String result, String reportFolder) throws IOException {

		idMIE = "NA";
		agentMIE = "NA";
		rowMIEAgent = null;

		String action = "";
		Hashtable<String, String> popups = new Hashtable<String, String>();
		double dblAvailableDoses = -1;
		double dblDosesAdministeredOtherDoses = -1;

		boolean doAddOtherDose = true;
		double dose = 0;

		try {
			result = "Pass";

			action = "OtherDosesTest - Read Test Data Parameters";
			if (dataRowNumber.equalsIgnoreCase("NA")) {
				test.fail(action + " - Test Data Parameters are required");
			} else if (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1).equalsIgnoreCase("!ADD!")) {
				doAddOtherDose = true;
				dose = 1;
				test.pass(action + " - ADD");
			} else if (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1).equalsIgnoreCase("!EDIT!")) {
				doAddOtherDose = false;
				test.pass(action + " - EDIT");
			} else {
				test.fail(action + " - doAddOtherDose is missing");
			}

			if (test.getStatus() == Status.PASS) {
				action = "Extract MassImmsInvSummary Event Agent Info";
				this.MassImmsEventInventorySummaryTest(driver, properties, ExcelUtils, dataRowNumber, report, test,
						result, reportFolder);

				if (this.idMIE.equalsIgnoreCase("NA") || this.rowMIEAgent == null) {
					test.fail(action + " - not extracted");
				} else {
					String AvailableDoses = this.rowMIEAgent.get("Available Doses");
					dblAvailableDoses = (AvailableDoses != null && AvailableDoses.matches("-?\\d+")
							? Double.parseDouble(AvailableDoses)
							: 0);
					String DosesAdministeredOtherDoses = this.rowMIEAgent.get("Doses Administered (Other Doses)");
					dblDosesAdministeredOtherDoses = (DosesAdministeredOtherDoses != null
							&& DosesAdministeredOtherDoses.matches("-?\\d+")
									? Double.parseDouble(DosesAdministeredOtherDoses)
									: 0);
				}
			}

			if (test.getStatus() == Status.PASS) {
				action = "Navigate OtherDoses SubMenu";
				test.info(action);
				appModules.REACT.DashboardActions.NavigateToOtherDosesSubMenu(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate Select Mass Imm Event Page";
				appModules.REACT.SelectMassImmEventActions.ValidateSelectMassImmEvent(driver, test, properties);
			}

			int eventCnt = 0;
			String eventID = "NA";
			if (test.getStatus() == Status.PASS) {
				action = "Read Mass Immunization Event Info";
				test.info(action);
				List<Map<String, String>> eventsTable = appModules.REACT.SelectMassImmEventActions
						.ParseDoseParametersWebTable(driver, properties, test, false);
				eventCnt = eventsTable.size();

				action += " - rows CNT [" + eventCnt + "]";
				if (eventCnt == 0) {
					test.fail(action);
				} else {
					test.pass(action);
					// Event Id
					Map<String, String> eventRow = REACTBaseActions.GetWebTableField(driver, properties, test,
							eventsTable, -1, "Event Id", this.idMIE, "Select a Mass Immunization Event", false);

					if (eventRow == null) {
						test.fail(action + " Event not found [" + eventID + "]");
					} else {
						eventID = eventRow.get("Event Id");
						test.pass(action + " Event #1 [" + eventID + "]");
					}
				}
			}

			if (test.getStatus() == Status.PASS) {
				action = "Select Event [" + eventID + "]";
				test.info(action);
				appModules.REACT.SelectMassImmEventActions.SelectEvent(driver, properties, test, eventID);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Navigate Event [" + eventID + "]";
				test.info(action);
				appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate Other Dose Page";
				test.info(action);
				appModules.REACT.OtherDoseActions.ValidateOtherDose(driver, test, properties);
			}

			int doseCnt = 0;
			if (test.getStatus() == Status.PASS) {
				action = "Read Agents Info";
				test.info(action);
				doseCnt = appModules.REACT.OtherDoseActions.FilterDoseParameters(driver, properties, test, -1, "NA",
						"NA", false);
				test.info(action + " - rows CNT [" + doseCnt + "]");
			}

			if (test.getStatus() == Status.PASS) {
				if (doAddOtherDose) {
					action = "Add Other Dose";
					test.info(action);
					appModules.REACT.OtherDoseActions.AddOtherDose(driver, properties, test);
				} else {
					action = "Edit Other Dose";
					test.info(action);
					appModules.REACT.OtherDoseActions.EditOtherDose(driver, properties, test);
				}
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate Other Dose New Row";
				test.info(action);
				appModules.REACT.OtherDoseActions.ValidateOtherDoseNewRow(driver, test, properties);
			}

			if (test.getStatus() == Status.PASS && doAddOtherDose) {
				if (this.agentMIE.equalsIgnoreCase("NA")) {
					test.fail("Select AddOtherDose Agent [" + agentMIE + "]");
				} else {
					action = "Select AddOtherDose Agent [" + agentMIE + "]";
					test.info(action);
					appModules.REACT.OtherDoseActions.SelectAddOtherDoseAgent(driver, properties, test, agentMIE);
				}
			}

			if (test.getStatus() == Status.PASS) {
				if (!doAddOtherDose) {
					action = "Get current  OtherDose Dose";
					String sDose = appModules.REACT.OtherDoseActions.ExtractOtherDoseDose(driver, properties, test,
							eventID);
					dose = (sDose != null && sDose.matches("-?\\d+(\\.\\d+)?") ? Double.parseDouble(sDose) : 0) + 1;

				}
				action = "Fill AddOtherDose Dose [" + dose + "]";
				test.info(action);
				appModules.REACT.OtherDoseActions.FillAddOtherDoseDose(driver, properties, test, String.valueOf(dose));
			}

			if (test.getStatus() == Status.PASS) {
				action = "Accept AddOtherDose";
				test.info(action);
				appModules.REACT.OtherDoseActions.AcceptAddOtherDose(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Save Other Dose";
				test.info(action);
				appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Check Pop Up";
				popups = appModules.REACT.DashboardActions.CheckPopUpMessages(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				if (popups.size() == 0) {
					test.fail(action + " - No AddOtherDose PopuUps");
				} else {
					for (int j = 0; j < popups.size(); j++) {
						if (popups.get(String.valueOf(j)).toLowerCase().contains("Successfully decremented")) {
							test.pass(action + " - AddOtherDose PopuUp [" + popups.get(String.valueOf(j)) + "]");
							break;
						}
					}
				}
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate Select Mass Imm Event Page";
				appModules.REACT.SelectMassImmEventActions.ValidateSelectMassImmEvent(driver, test, properties);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Select Event [" + this.idMIE + "]";
				test.info(action);
				appModules.REACT.SelectMassImmEventActions.SelectEvent(driver, properties, test, idMIE);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Navigate Event [" + this.idMIE + "]";
				test.info(action);
				appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate Other Dose Page";
				test.info(action);
				appModules.REACT.OtherDoseActions.ValidateOtherDose(driver, test, properties);
			}

			int doseCntNew = 0;
			if (test.getStatus() == Status.PASS) {
				action = "Read Agents Info";
				test.info(action);
				doseCntNew = appModules.REACT.OtherDoseActions.FilterDoseParameters(driver, properties, test, -1, "NA",
						"NA", false);
				test.info(action + " - rows CNT [" + doseCntNew + "]");
			}

			if (test.getStatus() == Status.PASS && doAddOtherDose) {
				action = "Compare Dose Count After Save - rows CNT before [" + doseCnt + "]; after [" + doseCntNew
						+ "]";
				if (doseCntNew - doseCnt == 1) {
					test.pass(action);
				} else {
					test.fail(action);
				}
			}

			if (test.getStatus() == Status.PASS) {
				action = "Extract MassImmsInvSummary Event Agent Info After Change";
				this.MassImmsEventInventorySummaryTest(driver, properties, ExcelUtils, dataRowNumber, report, test,
						result, reportFolder);

				if (test.getStatus() == Status.PASS) {
					action = "Validate MassImmsInvSummary Event Agent Info After Change";
					if (this.idMIE.equalsIgnoreCase("NA") || this.rowMIEAgent == null) {
						test.fail(action + " - new data not extracted");
					} else {
						String AvailableDoses = this.rowMIEAgent.get("Available Doses");
						double dblAvailableDosesNew = (AvailableDoses != null && AvailableDoses.matches("-?\\d+")
								? Double.parseDouble(AvailableDoses)
								: 0);
						String DosesAdministeredOtherDoses = this.rowMIEAgent.get("Doses Administered (Other Doses)");
						double dblDosesAdministeredOtherDosesNew = (DosesAdministeredOtherDoses != null
								&& DosesAdministeredOtherDoses.matches("-?\\d+")
										? Double.parseDouble(DosesAdministeredOtherDoses)
										: 0);

						action += " - AvailableDoses [" + dblAvailableDoses + "]; AvailableDoses New ["
								+ dblAvailableDosesNew + "]";
						action += "; DosesAdministeredOtherDoses [" + dblDosesAdministeredOtherDoses
								+ "]; DosesAdministeredOtherDoses New [" + dblDosesAdministeredOtherDosesNew + "]";
						if (dblAvailableDoses - dblAvailableDosesNew == 1
								&& dblDosesAdministeredOtherDosesNew - dblDosesAdministeredOtherDoses == 1) {
							test.pass(action);
						} else {
							test.fail(action);
						}
					}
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

	// Pre-Requisit: MIE exists for the ORG
	public String ExtraDosesTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,
			ExtentReports report, ExtentTest test, String result, String reportFolder) throws IOException {

		idMIE = "NA";
		agentMIE = "NA";
		rowMIEAgent = null;

		result = "Pass";
		String action = "";
		Hashtable<String, String> popups = new Hashtable<String, String>();
		double dblAvailableDoses = -1;
		double dblExtraDoses = -1;

		boolean doAddDose = true;
		double dose = 0;

		try {

			action = "ExtraDosesTest - Read Test Data Parameters";
			if (dataRowNumber.equalsIgnoreCase("NA")) {
				test.fail(action + " - Test Data Parameters are required");
			} else if (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1).equalsIgnoreCase("!ADD!")) {
				doAddDose = true;
				dose = 1;
				test.pass(action + " - ADD");
			} else if (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1).equalsIgnoreCase("!EDIT!")) {
				doAddDose = false;
				test.pass(action + " - EDIT");
			} else {
				test.fail(action + " - doAddExtraDose is missing");
			}

			if (test.getStatus() == Status.PASS) {
				action = "Extract MassImmsInvSummary Event Agent Info";
				this.MassImmsEventInventorySummaryTest(driver, properties, ExcelUtils, dataRowNumber, report, test,
						result, reportFolder);

				if (this.idMIE.equalsIgnoreCase("NA") || this.rowMIEAgent == null) {
					test.fail(action + " - not extracted");
				} else {
					String AvailableDoses = this.rowMIEAgent.get("Available Doses");
					dblAvailableDoses = (AvailableDoses != null && AvailableDoses.matches("-?\\d+")
							? Double.parseDouble(AvailableDoses)
							: 0);
					String ExtraDoses = this.rowMIEAgent.get("Extra Doses from Vial");
					dblExtraDoses = (ExtraDoses != null && ExtraDoses.matches("-?\\d+") ? Double.parseDouble(ExtraDoses)
							: 0);
				}
			}

			if (test.getStatus() == Status.PASS) {
				action = "Navigate ExtraDoses SubMenu";
				test.info(action);
				appModules.REACT.DashboardActions.NavigateToExtraDosesSubMenu(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate Select Mass Imm Event Page";
				appModules.REACT.SelectMassImmEventActions.ValidateSelectMassImmEvent(driver, test, properties);
			}

			int eventCnt = 0;
			String eventID = "NA";
			if (test.getStatus() == Status.PASS) {
				action = "Read Mass Immunization Event Info";
				test.info(action);
				List<Map<String, String>> eventsTable = appModules.REACT.SelectMassImmEventActions
						.ParseDoseParametersWebTable(driver, properties, test, false);
				eventCnt = eventsTable.size();

				action += " - rows CNT [" + eventCnt + "]";
				if (eventCnt == 0) {
					test.fail(action);
				} else {
					test.pass(action);
					// Event Id
					Map<String, String> eventRow = REACTBaseActions.GetWebTableField(driver, properties, test,
							eventsTable, -1, "Event Id", this.idMIE, "Select a Mass Immunization Event", false);

					if (eventRow == null) {
						test.fail(action + " Event not found [" + eventID + "]");
					} else {
						eventID = eventRow.get("Event Id");
						test.pass(action + " Event #1 [" + eventID + "]");
					}
				}
			}

			if (test.getStatus() == Status.PASS) {
				action = "Select Event [" + eventID + "]";
				test.info(action);
				appModules.REACT.SelectMassImmEventActions.SelectEvent(driver, properties, test, eventID);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Navigate Event [" + eventID + "]";
				test.info(action);
				appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate Extra Dose Page";
				test.info(action);
				appModules.REACT.ExtraDoseActions.ValidateExtraDose(driver, test, properties);
			}

			int doseCnt = 0;
			if (test.getStatus() == Status.PASS) {
				action = "Read Agents Info";
				test.info(action);
				doseCnt = appModules.REACT.ExtraDoseActions.FilterDoseParameters(driver, properties, test, -1, "NA",
						"NA", false);
				test.info(action + " - rows CNT [" + doseCnt + "]");
			}

			if (test.getStatus() == Status.PASS) {
				if (doAddDose) {
					action = "Add Extra Dose";
					test.info(action);
					appModules.REACT.ExtraDoseActions.AddDose(driver, properties, test);
				} else {
					action = "Edit Extra Dose";
					test.info(action);
					appModules.REACT.ExtraDoseActions.EditDose(driver, properties, test);
				}
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate Extra Dose New Row";
				test.info(action);
				appModules.REACT.ExtraDoseActions.ValidateExtraDoseNewRow(driver, test, properties);
			}

			if (test.getStatus() == Status.PASS && doAddDose) {
				if (this.agentMIE.equalsIgnoreCase("NA")) {
					test.fail("Select AddDose Agent [" + agentMIE + "]");
				} else {
					action = "Select AddDose Agent [" + agentMIE + "]";
					test.info(action);
					appModules.REACT.ExtraDoseActions.SelectAddDoseAgent(driver, properties, test, agentMIE);
				}
			}

			if (test.getStatus() == Status.PASS) {
				if (!doAddDose) {
					action = "Get current  ExtraDose Dose";
					String sDose = appModules.REACT.ExtraDoseActions.ExtractDoseDose(driver, properties, test, eventID);
					dose = (sDose != null && sDose.matches("-?\\d+(\\.\\d+)?") ? Double.parseDouble(sDose) : 0) + 1;

				}
				action = "Fill AddExtraDose Dose [" + dose + "]";
				test.info(action);
				appModules.REACT.ExtraDoseActions.FillAddDoseDose(driver, properties, test, String.valueOf(dose));
			}

			if (test.getStatus() == Status.PASS) {
				action = "Accept AddExtraDose";
				test.info(action);
				appModules.REACT.ExtraDoseActions.AcceptAddDose(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Save Extra Dose";
				test.info(action);
				appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Check Pop Up";
				popups = appModules.REACT.DashboardActions.CheckPopUpMessages(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				if (popups.size() == 0) {
					test.fail(action + " - No AddExtraDose PopuUps");
				} else {
					for (int j = 0; j < popups.size(); j++) {
						if (popups.get(String.valueOf(j)).toLowerCase().contains("Successfully decremented")) {
							test.pass(action + " - AddExtraDose PopuUp [" + popups.get(String.valueOf(j)) + "]");
							break;
						}
					}
				}
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate Select Mass Imm Event Page";
				appModules.REACT.SelectMassImmEventActions.ValidateSelectMassImmEvent(driver, test, properties);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Select Event [" + this.idMIE + "]";
				test.info(action);
				appModules.REACT.SelectMassImmEventActions.SelectEvent(driver, properties, test, idMIE);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Navigate Event [" + this.idMIE + "]";
				test.info(action);
				appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate Extra Dose Page";
				test.info(action);
				appModules.REACT.ExtraDoseActions.ValidateExtraDose(driver, test, properties);
			}

			int doseCntNew = 0;
			if (test.getStatus() == Status.PASS) {
				action = "Read Agents Info";
				test.info(action);
				doseCntNew = appModules.REACT.ExtraDoseActions.FilterDoseParameters(driver, properties, test, -1, "NA",
						"NA", false);
				test.info(action + " - rows CNT [" + doseCntNew + "]");
			}

			if (test.getStatus() == Status.PASS && doAddDose) {
				action = "Compare Dose Count After Save - rows CNT before [" + doseCnt + "]; after [" + doseCntNew
						+ "]";
				if (doseCntNew - doseCnt == 1) {
					test.pass(action);
				} else {
					test.fail(action);
				}
			}

			if (test.getStatus() == Status.PASS) {
				action = "Extract MassImmsInvSummary Event Agent Info After Change";
				this.MassImmsEventInventorySummaryTest(driver, properties, ExcelUtils, dataRowNumber, report, test,
						result, reportFolder);

				if (test.getStatus() == Status.PASS) {
					action = "Validate MassImmsInvSummary Event Agent Info After Change";
					if (this.idMIE.equalsIgnoreCase("NA") || this.rowMIEAgent == null) {
						test.fail(action + " - new data not extracted");
					} else {
						String AvailableDoses = this.rowMIEAgent.get("Available Doses");
						double dblAvailableDosesNew = (AvailableDoses != null && AvailableDoses.matches("-?\\d+")
								? Double.parseDouble(AvailableDoses)
								: 0);
						String ExtraDoses = this.rowMIEAgent.get("Extra Doses from Vial");
						double dblExtraDosesNew = (ExtraDoses != null && ExtraDoses.matches("-?\\d+")
								? Double.parseDouble(ExtraDoses)
								: 0);

						action += " - AvailableDoses [" + dblAvailableDoses + "]; AvailableDoses New ["
								+ dblAvailableDosesNew + "]";
						action += "; ExtraDoses [" + dblExtraDoses + "]; ExtraDoses New [" + dblExtraDosesNew + "]";
						if (dblAvailableDosesNew - dblAvailableDoses == 1 && dblExtraDosesNew - dblExtraDoses == 1) {
							test.pass(action);
						} else {
							test.fail(action);
						}
					}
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

	// Pre-Requisit: MIE exists for the ORG
	public String VaccineWastageTestREFACTOR(WebDriver driver, Properties properties, ExcelUtils ExcelUtils,
			String dataRowNumber, ExtentReports report, ExtentTest test, String result, String reportFolder)
			throws IOException {

		idMIE = "NA";
		agentMIE = "NA";
		rowMIEAgent = null;

		result = "Pass";
		String action = "";
		Hashtable<String, String> popups = new Hashtable<String, String>();
		double dblAvailableDoses = -1;
		double dblDosesWasted = -1;

		boolean doAddRecord = true;
		double dose = 0;

		try {

			action = "VaccineWastageTest - Read Test Data Parameters";
			if (dataRowNumber.equalsIgnoreCase("NA")) {
				test.fail(action + " - Test Data Parameters are required");
			} else if (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1).equalsIgnoreCase("!ADD!")) {
				doAddRecord = true;
				dose = 1;
				test.pass(action + " - ADD");
			} else if (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1).equalsIgnoreCase("!EDIT!")) {
				doAddRecord = false;
				test.pass(action + " - EDIT");
			} else {
				test.fail(action + " - doAddRecord is missing");
			}

			if (test.getStatus() == Status.PASS) {
				action = "Extract MassImmsInvSummary Event Agent Info";
				this.MassImmsEventInventorySummaryTest(driver, properties, ExcelUtils, dataRowNumber, report, test,
						result, reportFolder);

				if (this.idMIE.equalsIgnoreCase("NA") || this.rowMIEAgent == null) {
					test.fail(action + " - not extracted");
				} else {
					String AvailableDoses = this.rowMIEAgent.get("Available Doses");
					dblAvailableDoses = (AvailableDoses != null && AvailableDoses.matches("-?\\d+")
							? Double.parseDouble(AvailableDoses)
							: 0);
					String DosesWasted = this.rowMIEAgent.get("Doses Wasted");
					dblDosesWasted = (DosesWasted != null && DosesWasted.matches("-?\\d+")
							? Double.parseDouble(DosesWasted)
							: 0);
				}
			}

			if (test.getStatus() == Status.PASS) {
				action = "Navigate VaccineWastage SubMenu";
				test.info(action);
				appModules.REACT.DashboardActions.NavigateToVaccineWastageSubMenu(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate Select Mass Imm Event Page";
				appModules.REACT.SelectMassImmEventActions.ValidateSelectMassImmEvent(driver, test, properties);
			}

			int eventCnt = 0;
			String eventID = "NA";
			if (test.getStatus() == Status.PASS) {
				action = "Read Mass Immunization Event Info";
				test.info(action);
				List<Map<String, String>> eventsTable = appModules.REACT.SelectMassImmEventActions
						.ParseDoseParametersWebTable(driver, properties, test, false);
				eventCnt = eventsTable.size();

				action += " - rows CNT [" + eventCnt + "]";
				if (eventCnt == 0) {
					test.fail(action);
				} else {
					test.pass(action);
					// Event Id
					Map<String, String> eventRow = REACTBaseActions.GetWebTableField(driver, properties, test,
							eventsTable, -1, "Event Id", this.idMIE, "Select a Mass Immunization Event", false);

					if (eventRow == null) {
						test.fail(action + " Event not found [" + eventID + "]");
					} else {
						eventID = eventRow.get("Event Id");
						test.pass(action + " Event #1 [" + eventID + "]");
					}
				}
			}

			if (test.getStatus() == Status.PASS) {
				action = "Select Event [" + eventID + "]";
				test.info(action);
				appModules.REACT.SelectMassImmEventActions.SelectEvent(driver, properties, test, eventID);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Navigate Event [" + eventID + "]";
				test.info(action);
				appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate Vaccine Wastage Page";
				test.info(action);
				appModules.REACT.VaccineWastageActions.ValidateVaccineWastage(driver, test, properties);
			}

			int wastageRowsCnt = 0;
			if (test.getStatus() == Status.PASS) {
				action = "Read Wastage Info";
				test.info(action);
				wastageRowsCnt = appModules.REACT.VaccineWastageActions.FilterVaccineWastageParameters(driver,
						properties, test, -1, "NA", "NA", false);
				test.info(action + " - rows CNT [" + wastageRowsCnt + "]");
			}

			if (test.getStatus() == Status.PASS) {
				if (doAddRecord) {
					action = "Add Dose";
					test.info(action);
					appModules.REACT.VaccineWastageActions.AddVaccineWastage(driver, properties, test);
				} else {
					action = "Edit Dose";
					test.info(action);
					appModules.REACT.VaccineWastageActions.EditVaccineWastage(driver, properties, test);
				}
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate New Row";
				test.info(action);
				appModules.REACT.VaccineWastageActions.ValidateVaccineWastageNewRow(driver, test, properties);
			}

			if (test.getStatus() == Status.PASS && doAddRecord) {
				if (this.agentMIE.equalsIgnoreCase("NA")) {
					test.fail("Select Agent [" + agentMIE + "]");
				} else {
					action = "Select Agent [" + agentMIE + "]";
					test.info(action);
					appModules.REACT.VaccineWastageActions.SelectAgent(driver, properties, test, agentMIE);
				}
			}
			// TODO: select date
			if (test.getStatus() == Status.PASS && doAddRecord) {
				action = "Select Date [SelectFirst]";
				test.info(action);
				appModules.REACT.VaccineWastageActions.SelectDate(driver, properties, test, "SelectFirst", true);
			}

			// TODO: select reason
			if (test.getStatus() == Status.PASS && doAddRecord) {
				action = "Select Reason [SelectFirst]";
				test.info(action);
				appModules.REACT.VaccineWastageActions.SelectReason(driver, properties, test, "SelectFirst", true);
			}

			// TODO: fill comments
			if (test.getStatus() == Status.PASS && doAddRecord) {
				action = "Select Reason [SelectFirst]";
				test.info(action);
				appModules.REACT.VaccineWastageActions.FillComment(driver, properties, test, "Smoke Test Comments");
			}

			if (test.getStatus() == Status.PASS) {
				if (!doAddRecord) {
					action = "Get current Dose";
					String sDose = appModules.REACT.VaccineWastageActions.ExtractDose(driver, properties, test,
							eventID);
					dose = (sDose != null && sDose.matches("-?\\d+(\\.\\d+)?") ? Double.parseDouble(sDose) : 0) + 1;

				}
				action = "Fill Dose [" + dose + "]";
				test.info(action);
				appModules.REACT.VaccineWastageActions.FillDose(driver, properties, test, String.valueOf(dose));
			}

			if (test.getStatus() == Status.PASS) {
				action = "Accept New Record";
				test.info(action);
				appModules.REACT.VaccineWastageActions.Accept(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Save New Record";
				test.info(action);
				appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Check Pop Ups";
				popups = appModules.REACT.DashboardActions.CheckPopUpMessages(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				if (popups.size() == 0) {
					test.fail(action + " - No VaccineWastage PopuUps");
				} else {
					for (int j = 0; j < popups.size(); j++) {
						if (popups.get(String.valueOf(j)).toLowerCase().contains("Successfully decremented")) {
							test.pass(action + " - VaccineWastage PopuUp [" + popups.get(String.valueOf(j)) + "]");
							break;
						}
					}
				}
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate Select Mass Imm Event Page";
				appModules.REACT.SelectMassImmEventActions.ValidateSelectMassImmEvent(driver, test, properties);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Select Event [" + this.idMIE + "]";
				test.info(action);
				appModules.REACT.SelectMassImmEventActions.SelectEvent(driver, properties, test, idMIE);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Navigate Event [" + this.idMIE + "]";
				test.info(action);
				appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate Vaccine Wastage Page";
				test.info(action);
				appModules.REACT.VaccineWastageActions.ValidateVaccineWastage(driver, test, properties);
			}

			int wastageRowsCntNew = 0;
			if (test.getStatus() == Status.PASS) {
				action = "Read Vaccine Wastage Info";
				test.info(action);
				wastageRowsCntNew = appModules.REACT.VaccineWastageActions.FilterVaccineWastageParameters(driver,
						properties, test, -1, "NA", "NA", false);
				test.info(action + " - rows CNT [" + wastageRowsCntNew + "]");
			}

			if (test.getStatus() == Status.PASS && doAddRecord) {
				action = "Compare Vaccine Wastage Count After Save - rows CNT before [" + wastageRowsCnt + "]; after ["
						+ wastageRowsCntNew + "]";
				if (wastageRowsCntNew - wastageRowsCnt == 1) {
					test.pass(action);
				} else {
					test.fail(action);
				}
			}

			if (test.getStatus() == Status.PASS) {
				action = "Extract MassImmsInvSummary Event Agent Info After Change";
				this.MassImmsEventInventorySummaryTest(driver, properties, ExcelUtils, dataRowNumber, report, test,
						result, reportFolder);

				if (test.getStatus() == Status.PASS) {
					action = "Validate MassImmsInvSummary Event Agent Info After Change";
					if (this.idMIE.equalsIgnoreCase("NA") || this.rowMIEAgent == null) {
						test.fail(action + " - new data not extracted");
					} else {
						String AvailableDoses = this.rowMIEAgent.get("Available Doses");
						double dblAvailableDosesNew = (AvailableDoses != null && AvailableDoses.matches("-?\\d+")
								? Double.parseDouble(AvailableDoses)
								: 0);
						String DosesWasted = this.rowMIEAgent.get("Doses Wasted");
						double dblDosesWastedNew = (DosesWasted != null && DosesWasted.matches("-?\\d+")
								? Double.parseDouble(DosesWasted)
								: 0);

						action += " - AvailableDoses [" + dblAvailableDoses + "]; AvailableDoses New ["
								+ dblAvailableDosesNew + "]";
						action += "; ExtraDoses [" + dblDosesWasted + "]; ExtraDoses New [" + dblDosesWastedNew + "]";
						if (dblAvailableDoses - dblAvailableDosesNew == 1 && dblDosesWastedNew - dblDosesWasted == 1) {
							test.pass(action);
						} else {
							test.fail(action);
						}
					}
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
//TODO: REFACTOR *********************************************************
	private void resetState() {
		this.idMIE = "NA";
		this.agentMIE = "NA";
		this.rowMIEAgent = null;
	}

	enum TestMode {
		ADD, EDIT, INVALID
	}

	private TestMode readMode(ExcelUtils excel, String row, ExtentTest test, String val) {
		if ("!ADD!".equalsIgnoreCase(val)) {
			test.pass("Mode: ADD");
			return TestMode.ADD;
		}
		if ("!EDIT!".equalsIgnoreCase(val)) {
			test.pass("Mode: EDIT");
			return TestMode.EDIT;
		}

		test.fail("Invalid mode");
		return TestMode.INVALID;
	}

	private String fail(ExtentTest test, String message) {
		test.fail(message);
		return "Fail";
	}

	class MIEContext {
		String eventId;
		String agent;
		Map<String, String> row;
	}

	private MIEContext extractMIEContext(WebDriver driver, Properties properties, ExcelUtils excel,
			String dataRowNumber, ExtentReports report, ExtentTest test, String reportFolder) throws IOException {

		MIEContext ctx = new MIEContext();

		// Run existing flow that populates class-level fields
		this.MassImmsEventInventorySummaryTest(driver, properties, excel, dataRowNumber, report, test, "Pass",
				reportFolder);

		// Validate extraction
		if (this.idMIE.equalsIgnoreCase("NA") || this.rowMIEAgent == null) {
			test.fail("MIE context not extracted");
			return null;
		}

		// Copy into local context (important refactor step)
		ctx.eventId = this.idMIE;
		ctx.row = this.rowMIEAgent;
		ctx.agent = this.rowMIEAgent.get("Agent");

		return ctx;
	}

	private double parseDouble(String value) {
		if (value == null)
			return 0;
		try {
			return Double.parseDouble(value.trim());
		} catch (NumberFormatException e) {
			return 0;
		}
	}

	@FunctionalInterface
	public interface StepAction {
		void run() throws Exception;
	}

	private boolean step(ExtentTest test, String action, StepAction task) {
		if (test.getStatus() != Status.PASS) {
			return false;
		}

		try {
			test.info(action);
			task.run();
			return true;
		} catch (Exception e) {
			test.fail(action + " - " + e.getMessage());
			return false;
		}
	}

	private void navigateToWastagePage(WebDriver d, Properties p, ExtentTest t, String eventId) {

		step(t, "Navigate Vaccine Wastage",
				() -> appModules.REACT.DashboardActions.NavigateToVaccineWastageSubMenu(d, p, t));

		step(t, "Validate Event Page",
				() -> appModules.REACT.SelectMassImmEventActions.ValidateSelectMassImmEvent(d, t, p));

		step(t, "Select Event", () -> appModules.REACT.SelectMassImmEventActions.SelectEvent(d, p, t, eventId));

		step(t, "Navigate Next", () -> appModules.REACT.SearchCreateClientActions.NavigateNext(d, p, t));

		step(t, "Validate Wastage Page", () -> appModules.REACT.VaccineWastageActions.ValidateVaccineWastage(d, t, p));
	}

	private void performAddOrEdit(WebDriver d, Properties p, ExtentTest t, TestMode mode, MIEContext ctx) {

		if (mode == TestMode.ADD) {
			step(t, "Add Wastage", () -> appModules.REACT.VaccineWastageActions.AddVaccineWastage(d, p, t));

			step(t, "Select Agent", () -> appModules.REACT.VaccineWastageActions.SelectAgent(d, p, t, ctx.agent));

			step(t, "Select Date",
					() -> appModules.REACT.VaccineWastageActions.SelectDate(d, p, t, "SelectFirst", true));

			step(t, "Select Reason",
					() -> appModules.REACT.VaccineWastageActions.SelectReason(d, p, t, "SelectFirst", true));

			step(t, "Fill Comment",
					() -> appModules.REACT.VaccineWastageActions.FillComment(d, p, t, "Smoke Test Comments"));

		} else {
			step(t, "Edit Wastage", () -> appModules.REACT.VaccineWastageActions.EditVaccineWastage(d, p, t));
		}
	}

	private int readWastageCount(WebDriver driver, Properties properties, ExtentTest test) {
		try {
			test.info("Read Vaccine Wastage Count");

			int count = appModules.REACT.VaccineWastageActions.FilterVaccineWastageParameters(driver, properties, test,
					-1, "NA", "NA", false);

			test.info("Wastage rows count [" + count + "]");
			return count;

		} catch (Exception e) {
			test.fail("Read Wastage Count failed - " + e.getMessage());
			return -1;
		}
	}

	private double resolveDose(WebDriver d, Properties p, ExtentTest t, TestMode mode, String eventId) {

		if (mode == TestMode.ADD)
			return 1;

		try {
			String sDose = appModules.REACT.VaccineWastageActions.ExtractDose(d, p, t, eventId);

			return parseDouble(sDose) + 1;

		} catch (Exception e) {
			t.fail("Failed to resolve dose - " + e.getMessage());
			return 0;
		}
	}

	private void fillAndSave(WebDriver d, Properties p, ExtentTest t, double dose) {

		step(t, "Fill Dose", () -> appModules.REACT.VaccineWastageActions.FillDose(d, p, t, String.valueOf(dose)));

		step(t, "Accept", () -> appModules.REACT.VaccineWastageActions.Accept(d, p, t));

		step(t, "Save", () -> appModules.REACT.SearchCreateClientActions.NavigateNext(d, p, t));
	}

	private Hashtable<String, String> getPopups(WebDriver driver, Properties properties, ExtentTest test) {
		try {
			test.info("Checking popup messages");

			Hashtable<String, String> popups = appModules.REACT.DashboardActions.CheckPopUpMessages(driver, properties,
					test);

			if (popups == null) {
				test.info("No popups returned (null)");
				return new Hashtable<>();
			}

			test.info("Popup count [" + popups.size() + "]");
			return popups;

		} catch (Exception e) {
			test.fail("Failed to read popups - " + e.getMessage());
			return new Hashtable<>();
		}
	}

	private boolean validatePopup(ExtentTest test, Hashtable<String, String> popups, String expectedText) {

		try {
			test.info("Validating popup messages");

			if (popups == null || popups.isEmpty()) {
				test.fail("No popups found");
				return false;
			}

			boolean found = false;

			for (String msg : popups.values()) {
				test.info("Popup: [" + msg + "]");

				if (expectedText == null || expectedText.equalsIgnoreCase("NA")) {
					if (msg.toLowerCase().contains("successfully")) {
						found = true;
					}
				} else {
					if (msg.toLowerCase().contains(expectedText.toLowerCase())) {
						found = true;
					}
				}
			}

			if (found) {
				test.pass("Expected popup found: [" + expectedText + "]");
				return true;
			} else {
				test.fail("Expected popup NOT found: [" + expectedText + "]");
				return false;
			}

		} catch (Exception e) {
			test.fail("Popup validation failed - " + e.getMessage());
			return false;
		}
	}

	private void validateRowCount(ExtentTest t, int before, int after, TestMode mode) {
		if (mode == TestMode.ADD && after - before != 1) {
			t.fail("Row count mismatch");
		} else {
			t.pass("Row count OK");
		}
	}

	private void validateInventoryChange(ExtentTest t, MIEContext ctx, double beforeAvailable, double beforeWasted) {

		double afterAvailable = parseDouble(ctx.row.get("Available Doses"));
		double afterWasted = parseDouble(ctx.row.get("Doses Wasted"));

		boolean ok = Math.abs((beforeAvailable - afterAvailable) - 1) < 1e-9
				&& Math.abs((afterWasted - beforeWasted) - 1) < 1e-9;

		if (ok)
			t.pass("Inventory updated correctly");
		else
			t.fail("Inventory mismatch");
	}

	public String VaccineWastageTest(WebDriver driver, Properties properties, ExcelUtils excel, String dataRowNumber,
			ExtentReports report, ExtentTest test, String result, String reportFolder) throws IOException {

		resetState();

		try {
			result = "Pass";

			TestMode mode = readMode(excel, dataRowNumber, test,
					excel.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));
			if (mode == TestMode.INVALID)
				return fail(test, "Invalid test mode");

			MIEContext ctx = extractMIEContext(driver, properties, excel, dataRowNumber, report, test, reportFolder);
			if (ctx == null)
				return fail(test, "MIE context not found");

			double beforeAvailable = parseDouble(ctx.row.get("Available Doses"));
			double beforeWasted = parseDouble(ctx.row.get("Doses Wasted"));

			navigateToWastagePage(driver, properties, test, ctx.eventId);

			int beforeCount = readWastageCount(driver, properties, test);

			performAddOrEdit(driver, properties, test, mode, ctx);

			double dose = resolveDose(driver, properties, test, mode, ctx.eventId);

			fillAndSave(driver, properties, test, dose);

			validatePopup(test, getPopups(driver, properties, test), "Successfully decremented");

			int afterCount = readWastageCount(driver, properties, test);
			validateRowCount(test, beforeCount, afterCount, mode);

			MIEContext ctxAfter = extractMIEContext(driver, properties, excel, dataRowNumber, report, test,
					reportFolder);

			validateInventoryChange(test, ctxAfter, beforeAvailable, beforeWasted);

			if (test.getStatus() != Status.PASS)
				result = "Fail";

		} catch (Exception e) {
			result = reportException("VaccineWastageTest", test, e, driver, properties, reportFolder);
		}

		Util.printLog(test, "VaccineWastageTest - " + result, 5, properties);
		return result;
	}
}
