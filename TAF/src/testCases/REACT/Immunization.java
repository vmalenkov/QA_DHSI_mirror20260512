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
				
		try {
			result = "Pass";
			//agentCount = Integer.parseInt(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 14));

			// Pre-Requisit: MIE exists for the ORG
			action = "Navigate MassImmsInvSummary";
			test.info(action);
			appModules.REACT.DashboardActions.NavigateToMassImmsInvSummaryMenu(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Validate Select Mass Imm Event Page";
				appModules.REACT.SelectMassImmEventActions.ValidateSelectMassImmEvent(driver, test, properties);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Select First Event";
				test.info(action);
				appModules.REACT.SelectMassImmEventActions.SelectFirstEvent(driver, properties, test);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Navigate First Event";
				test.info(action);
				appModules.REACT.SearchCreateClientActions.NavigateNext(driver, properties, test);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Validate Mass Immunization Event - Inventory Summary Page";
				test.info(action);
				appModules.REACT.SelectMIEInvSummaryActions.ValidateSelectMIEInvSummary(driver, test, properties);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Read Agents Info";
				test.info(action);
				appModules.REACT.SelectMIEInvSummaryActions.FilterDoseParameters(driver, properties, test,-1, "NA", "NA", false);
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
	
	public String OtherDosesTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils,
			String dataRowNumber, ExtentReports report, ExtentTest test, String result, String reportFolder)
			throws IOException {
		String action = "";
		Hashtable<String, String> popups = new Hashtable<String, String>();
		int agentCount = -1;
		try {
			result = "Pass";
			//agentCount = Integer.parseInt(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 14));

			// Pre-Requisit: Client is fount by HCN
			action = "Navigate MassImmsInvSummary";
			test.info(action);
			appModules.REACT.DashboardActions.NavigateToOtherDosesSubMenu(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Validate Select Mass Imm Event Page";
				appModules.REACT.SelectMassImmEventActions.ValidateSelectMassImmEvent(driver, test, properties);
			}
			
			int eventCnt = 0;
			String eventID = "NA";
			if (test.getStatus() == Status.PASS) {
				action = "Read Mass Immunization Event Info";
				test.info(action);
				List<Map<String, String>> eventsTable = appModules.REACT.SelectMassImmEventActions.ParseDoseParametersWebTable(driver, properties, test, false);
				eventCnt = eventsTable.size();
				
				action +=" - rows CNT [" + eventCnt + "]";
				if(eventCnt==0) {
					test.fail(action);
				}else {
					test.pass(action);
					//Event Id
					Map<String, String> eventRow = REACTBaseActions.GetWebTableField(driver, properties, test, eventsTable, 0, "NA", "NA", "Select a Mass Immunization Event", false);
					eventID = eventRow.get("Event Id");
					
					test.pass(action + " Event #1 [" + eventID + "]");
				}
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Select First Event";
				test.info(action);
				appModules.REACT.SelectMassImmEventActions.SelectEvent(driver, properties, test,eventID);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Navigate First Event";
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
				doseCnt = appModules.REACT.OtherDoseActions.FilterDoseParameters(driver, properties, test, -1, "NA","NA", false);
				test.info(action + " - rows CNT [" + doseCnt + "]");
			}	
			
			if (test.getStatus() == Status.PASS) {
				action = "Add Other Dose";
				test.info(action);
				appModules.REACT.OtherDoseActions.AddOtherDose(driver, properties, test);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Validate Other Dose New Row";
				test.info(action);
				appModules.REACT.OtherDoseActions.ValidateOtherDoseNewRow(driver, test, properties);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Select AddOtherDose Agent [" + "DTaP" + "]";
				test.info(action);
				appModules.REACT.OtherDoseActions.SelectAddOtherDoseAgent(driver, properties, test, "DTaP");
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Fill AddOtherDose Dose [" + "1" + "]";
				test.info(action);
				appModules.REACT.OtherDoseActions.FillAddOtherDoseDose(driver, properties, test, "1");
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
					test.fail(action + " - NO AddOtherDose PopuUps");
				} else {
					for (int j = 0; j < popups.size(); j++) {
						if (popups.get(String.valueOf(j)).toLowerCase().contains("Successfully decremented")) {
							test.pass(action + " - AddOtherDose PopuUp [" + popups.get(String.valueOf(j))
									+ "]");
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
				action = "Select First Event";
				test.info(action);
				appModules.REACT.SelectMassImmEventActions.SelectFirstEvent(driver, properties, test);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Navigate First Event";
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
				doseCntNew = appModules.REACT.OtherDoseActions.FilterDoseParameters(driver, properties, test, -1, "NA","NA",false);
				test.info(action + " - rows CNT [" + doseCntNew + "]");
			}	
			
			action = "Compare Dose Count After Save - rows CNT before [" + doseCnt + "]; after [" + doseCntNew + "]";
			if(doseCntNew - doseCnt == 1) {
				test.pass(action );
			}else {
				test.fail(action);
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
