package testCases.REACT;

import java.io.IOException;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;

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
		String ClientID = "";
		try {
			result = "Pass";
			agentCount = Integer.parseInt(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 14));

			// Pre-Requisit: Client is fount by HCN
			action = "Navigate Client Ditails";
			test.info(action);
			appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Client Details [Extract Client ID]";
				ClientID = appModules.REACT.ClientDetailsActions.ExtractClientID(driver, test, properties);
				test.info(action + " - [" + ClientID + "]");
			}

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
				} else {
					if (!MIEventID.equalsIgnoreCase("NA")) {
						test.fail(action + " - MIE [" + MIEventID + "] not available for Client [" + ClientID + "]");
					}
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

	private boolean EvaluateAddDoseTestParam(ExcelUtils ExcelUtils, String dataRowNumber, int dataColNumber,
			ExtentTest test, String action) throws Exception {
		boolean doAddDose = false;

		try {
			action += " - Read Test Data Parameters";

			if (dataRowNumber.equalsIgnoreCase("NA")) {
				test.fail(action + " - Test Data Parameters are required");
			} else if (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, dataColNumber)
					.equalsIgnoreCase("!ADD!")) {
				doAddDose = true;
				test.pass(action + " - ADD");
			} else if (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, dataColNumber)
					.equalsIgnoreCase("!EDIT!")) {
				doAddDose = false;
				test.pass(action + " - EDIT");
			} else {
				test.fail(action + " - doAddDose is missing");
			}
			return doAddDose;
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}

	}

	private double dblAvailableDoses = -1;
	private double dblActionDoses = -1;

	private Immunization ExtractMIEAgentInfo(WebDriver driver, Properties properties, ExcelUtils ExcelUtils,
			String dataRowNumber, ExtentReports report, ExtentTest test, String result, String reportFolder,
			String action, String ActionDosesColumnName, Immunization immBefore) throws Exception {
		Immunization imm = new Immunization();
		try {
			if (immBefore != null) {
				action = "Preset MIE ID";
				imm.idMIE = immBefore.idMIE;
				imm.agentMIE = immBefore.agentMIE;
			}
			action = "Extract MassImmsInvSummary Event Agent Info";
			imm.MassImmsEventInventorySummaryTest(driver, properties, ExcelUtils, dataRowNumber, report, test, result,
					reportFolder);

			if (imm.idMIE.equalsIgnoreCase("NA") || imm.rowMIEAgent == null) {
				test.fail(action + " - not extracted");
			} else {
				String AvailableDoses = imm.rowMIEAgent.get("Available Doses");
				imm.dblAvailableDoses = (AvailableDoses != null && AvailableDoses.matches("-?\\d+")
						? Double.parseDouble(AvailableDoses)
						: 0);
				String ActionDoses = imm.rowMIEAgent.get(ActionDosesColumnName);
				imm.dblActionDoses = (ActionDoses != null && ActionDoses.matches("-?\\d+")
						? Double.parseDouble(ActionDoses)
						: 0);
			}

			return imm;
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	// Pre-Requisit: MIE exists for the ORG
	public String OtherDosesTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,
			ExtentReports report, ExtentTest test, String result, String reportFolder) throws IOException {

		result = "Pass";

		Immunization immBefore = null;
		Immunization immAfter = null;
		String actionColumnName = "Doses Administered (Other Doses)";

		String action = "";
		Hashtable<String, String> popups = new Hashtable<String, String>();

		double dose = 1;

		try {

			boolean doAddOtherDose = this.EvaluateAddDoseTestParam(ExcelUtils, dataRowNumber, 1, test,
					"OtherDosesTest");

			if (test.getStatus() == Status.PASS) {
				action = "Extract MassImmsInvSummary Event Agent Info";
				immBefore = this.ExtractMIEAgentInfo(driver, properties, ExcelUtils, dataRowNumber, report, test,
						result, reportFolder, action, actionColumnName, null);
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
							eventsTable, -1, "Event Id", immBefore.idMIE, "Select a Mass Immunization Event", false);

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
				if (immBefore.agentMIE.equalsIgnoreCase("NA")) {
					test.fail("Select AddOtherDose Agent [" + immBefore.agentMIE + "]");
				} else {
					action = "Select AddOtherDose Agent [" + immBefore.agentMIE + "]";
					test.info(action);
					appModules.REACT.OtherDoseActions.SelectAddOtherDoseAgent(driver, properties, test,
							immBefore.agentMIE);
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
				action = "Select Event [" + immBefore.idMIE + "]";
				test.info(action);
				appModules.REACT.SelectMassImmEventActions.SelectEvent(driver, properties, test, immBefore.idMIE);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Navigate Event [" + immBefore.idMIE + "]";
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
				immAfter = this.ExtractMIEAgentInfo(driver, properties, ExcelUtils, dataRowNumber, report, test, result,
						reportFolder, action, actionColumnName, immBefore);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate MassImmsInvSummary Event Agent Info After Change";
				action += " - AvailableDoses [" + immBefore.dblAvailableDoses + "]; AvailableDoses New ["
						+ immAfter.dblAvailableDoses + "]";
				action += "; DosesAdministeredOtherDoses [" + immBefore.dblActionDoses
						+ "]; DosesAdministeredOtherDoses New [" + immAfter.dblActionDoses + "]";
				if (immBefore.dblAvailableDoses - immAfter.dblAvailableDoses == 1
						&& immAfter.dblActionDoses - immBefore.dblActionDoses == 1) {
					test.pass(action);
				} else {
					test.fail(action);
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

		Immunization immBefore = null;
		Immunization immAfter = null;
		String actionColumnName = "Extra Doses from Vial";

		result = "Pass";
		String action = "";
		Hashtable<String, String> popups = new Hashtable<String, String>();
		double dose = 1;

		try {

			boolean doAddDose = this.EvaluateAddDoseTestParam(ExcelUtils, dataRowNumber, 1, test, "ExtraDosesTest");

			if (test.getStatus() == Status.PASS) {
				action = "Extract MassImmsInvSummary Event Agent Info";
				immBefore = this.ExtractMIEAgentInfo(driver, properties, ExcelUtils, dataRowNumber, report, test,
						result, reportFolder, action, actionColumnName, null);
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
							eventsTable, -1, "Event Id", immBefore.idMIE, "Select a Mass Immunization Event", false);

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
				if (immBefore.agentMIE.equalsIgnoreCase("NA")) {
					test.fail("Select AddDose Agent [" + immBefore.agentMIE + "]");
				} else {
					action = "Select AddDose Agent [" + immBefore.agentMIE + "]";
					test.info(action);
					appModules.REACT.ExtraDoseActions.SelectAddDoseAgent(driver, properties, test, immBefore.agentMIE);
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
				action = "Select Event [" + immBefore.idMIE + "]";
				test.info(action);
				appModules.REACT.SelectMassImmEventActions.SelectEvent(driver, properties, test, immBefore.idMIE);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Navigate Event [" + immBefore.idMIE + "]";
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
				immAfter = this.ExtractMIEAgentInfo(driver, properties, ExcelUtils, dataRowNumber, report, test, result,
						reportFolder, action, actionColumnName, immBefore);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate MassImmsInvSummary Event Agent Info After Change";
				action += " - AvailableDoses [" + immBefore.dblAvailableDoses + "]; AvailableDoses New ["
						+ immAfter.dblAvailableDoses + "]";
				action += "; ExtraDoses [" + immBefore.dblActionDoses + "]; ExtraDoses New [" + immAfter.dblActionDoses
						+ "]";
				if (immAfter.dblAvailableDoses - immBefore.dblAvailableDoses == 1
						&& immAfter.dblActionDoses - immBefore.dblActionDoses == 1) {
					test.pass(action);
				} else {
					test.fail(action);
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
	public String VaccineWastageTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils,
			String dataRowNumber, ExtentReports report, ExtentTest test, String result, String reportFolder)
			throws IOException {

		Immunization immBefore = null;
		Immunization immAfter = null;
		String actionColumnName = "Doses Wasted";

		result = "Pass";
		String action = "";
		Hashtable<String, String> popups = new Hashtable<String, String>();

		double dose = 1;

		try {
			boolean doAddRecord = this.EvaluateAddDoseTestParam(ExcelUtils, dataRowNumber, 1, test,
					"VaccineWastageTest");

			if (test.getStatus() == Status.PASS) {
				action = "Extract MassImmsInvSummary Event Agent Info";
				immBefore = this.ExtractMIEAgentInfo(driver, properties, ExcelUtils, dataRowNumber, report, test,
						result, reportFolder, action, actionColumnName, null);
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
							eventsTable, -1, "Event Id", immBefore.idMIE, "Select a Mass Immunization Event", false);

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

			if (doAddRecord) {
				if (test.getStatus() == Status.PASS) {
					if (immBefore.agentMIE.equalsIgnoreCase("NA")) {
						test.fail("Select Agent [" + immBefore.agentMIE + "]");
					} else {
						action = "Select Agent [" + immBefore.agentMIE + "]";
						test.info(action);
						appModules.REACT.VaccineWastageActions.SelectAgent(driver, properties, test,
								immBefore.agentMIE);
					}
				}

				if (test.getStatus() == Status.PASS) {
					action = "Select Date [SelectFirst]";
					test.info(action);
					appModules.REACT.VaccineWastageActions.SelectDate(driver, properties, test, "SelectFirst", true);
				}

				if (test.getStatus() == Status.PASS) {
					action = "Select Reason [SelectFirst]";
					test.info(action);
					appModules.REACT.VaccineWastageActions.SelectReason(driver, properties, test, "SelectFirst", true);
				}

				if (test.getStatus() == Status.PASS) {
					action = "Select Reason [SelectFirst]";
					test.info(action);
					appModules.REACT.VaccineWastageActions.FillComment(driver, properties, test, "Smoke Test Comments");
				}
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
				action = "Select Event [" + immBefore.idMIE + "]";
				test.info(action);
				appModules.REACT.SelectMassImmEventActions.SelectEvent(driver, properties, test, immBefore.idMIE);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Navigate Event [" + immBefore.idMIE + "]";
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
				immAfter = this.ExtractMIEAgentInfo(driver, properties, ExcelUtils, dataRowNumber, report, test, result,
						reportFolder, action, actionColumnName, immBefore);
			}

			if (test.getStatus() == Status.PASS) {
				action = "Validate MassImmsInvSummary Event Agent Info After Change";
				action += " - AvailableDoses [" + immBefore.dblAvailableDoses + "]; AvailableDoses New ["
						+ immAfter.dblAvailableDoses + "]";
				action += "; ExtraDoses [" + immBefore.dblActionDoses + "]; ExtraDoses New [" + immAfter.dblActionDoses
						+ "]";
				if (immBefore.dblAvailableDoses - immAfter.dblAvailableDoses == 1
						&& immAfter.dblActionDoses - immBefore.dblActionDoses == 1) {
					test.pass(action);
				} else {
					test.fail(action);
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
}
