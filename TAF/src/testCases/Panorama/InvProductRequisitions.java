package testCases.Panorama;

import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import testCases.BaseTestCase;
import utility.ExcelUtils;
import utility.Properties;
import utility.ScreenShot;
import utility.Util;

public class InvProductRequisitions extends BaseTestCase {

	public String SearchViewCreateRequisitionsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Manage Requisitions - Navigate]";
			appModules.Panorama.INVManageRequisitionsAction.NavigateManageRequisitions(driver, properties, test);

			action = "Search / Add Requisition Product [Verify Page]";
			appModules.Panorama.INVManageRequisitionsAction.ValidateINV_SrchAddReqProdPg(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Search / Add Requisition Produc [Add Ship To HP]";
				appModules.Panorama.INVManageRequisitionsAction.NavigateShipToHPSearch(driver, properties, test);
				appModules.Panorama.INVHPPAction.AddHoldingPoint(driver, properties, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1),
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));

				action = "Search / Add Requisition Produc [Select Requisition Status]";
				appModules.Panorama.INVManageRequisitionsAction.SelectStatus(driver, properties, test, "Pending Approval");

				action = "Search / Add Requisition Produc [Search Requisitions]";
				appModules.Panorama.INVManageRequisitionsAction.NavigateSearch(driver, properties, test);

				if (!appModules.Panorama.INVManageRequisitionsAction.VerifyRequisitionFound(driver, properties, test)) {
					action = "Search / Add Requisition Produc [Select Requisition Status]";
					appModules.Panorama.INVManageRequisitionsAction.SelectStatus(driver, properties, test, "Pending Pick");

					action = "Search / Add Requisition Produc [Search Requisitions]";
					appModules.Panorama.INVManageRequisitionsAction.NavigateSearch(driver, properties, test);
				}

				if (appModules.Panorama.INVManageRequisitionsAction.VerifyRequisitionFound(driver, properties, test)) {
					action = "Search / Add Requisition Produc [Navigate Requisition ID]";
					appModules.Panorama.INVManageRequisitionsAction.NavigateRequisitionIDLink(driver, properties, test);

					if (test.getStatus() == Status.PASS) {
						action = "View/Edit Requisition [Verify Page]";
						appModules.Panorama.INVManageRequisitionsAction.ValidateINV_ViewEditReqPg(driver, properties, test);

						action = "View/Edit Requisition [Cancel Edit Requisition]";
						appModules.Panorama.INVManageRequisitionsAction.NavigateViewEditReqPgCancell(driver, properties, test);
					}
				}

				action = "Search / Add Requisition Produc [Create New Requisitions]";
				appModules.Panorama.INVManageRequisitionsAction.NavigateCreateRequisition(driver, properties, test);

				action = "Create New Requisition [Verify Page]";
				appModules.Panorama.INVManageRequisitionsAction.ValidateINV_CreateNewReqPg(driver, properties, test);

				action = "Create New Requisition [Cancel Create Requisition]";
				appModules.Panorama.INVManageRequisitionsAction.NavigateCreateNewReqPgCancell(driver, properties, test);
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.Panorama.INVProductRequisitionsAction.acceptAlert(driver, properties);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;
	}

	public String ApproveRequisitionsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Authorize / Approve - Navigate]";
			appModules.Panorama.INVAuthorizeApproveRequisitionsAction.NavigateAuthorizeApprove(driver, properties, test);

			action = "Approve / Authorize - Search Requisitions [Verify Page]";
			appModules.Panorama.INVAuthorizeApproveRequisitionsAction.ValidateINV_AuthAppReqSearchPg(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				// action = "Approve / Authorize - Search Requisitions [Add Ship To HP]";
				// appModules.Panorama.INVAuthorizeApproveRequisitionsAction.NavigateShipToHPSearch(driver,
				// test);
				// appModules.Panorama.INVHPPAction.AddHoldingPoint(driver, test, "", "");

				action = "Approve / Authorize - Search Requisitions [Search Requisitions]";
				appModules.Panorama.INVAuthorizeApproveRequisitionsAction.NavigateSearch(driver, properties, test);

				if (!appModules.Panorama.INVAuthorizeApproveRequisitionsAction.VerifyRequisitionFound(driver, properties, test)) {
					action = "Approve / Authorize - Search Requisitions [Select Requisition Status]";
					appModules.Panorama.INVAuthorizeApproveRequisitionsAction.SelectStatus(driver, properties, test,
							"Pending Approval");

					action = "Approve / Authorize - Search Requisitions [Search Requisitions]";
					appModules.Panorama.INVAuthorizeApproveRequisitionsAction.NavigateSearch(driver, properties, test);
				}

				if (!appModules.Panorama.INVAuthorizeApproveRequisitionsAction.VerifyRequisitionFound(driver, properties, test)) {
					action = "Approve / Authorize - Search Requisitions [Select Requisition Status]";
					appModules.Panorama.INVAuthorizeApproveRequisitionsAction.SelectStatus(driver, properties, test,
							"Pending Pick");

					action = "Approve / Authorize - Search Requisitions [Search Requisitions]";
					appModules.Panorama.INVAuthorizeApproveRequisitionsAction.NavigateSearch(driver, properties, test);
				}

				if (appModules.Panorama.INVAuthorizeApproveRequisitionsAction.VerifyRequisitionFound(driver, properties, test)) {
					action = "Approve / Authorize - Search Requisitions [Select Requisition]";
					appModules.Panorama.INVAuthorizeApproveRequisitionsAction.SelectRequisition(driver, properties, test);

					if (test.getStatus() == Status.PASS) {
						action = "Approve / Authorize - Search Requisitions [Navigate Approve]";
						appModules.Panorama.INVAuthorizeApproveRequisitionsAction.NavigateApprove(driver, properties, test);

						action = "Approve / Authorize - Approve Requisition [Verify Page]";
						appModules.Panorama.INVAuthorizeApproveRequisitionsAction.ValidateINV_ApproveReqPg(driver, properties, 
								test);

						action = "Approve / Authorize - Approve Requisition [Cancel Approve Requisition]";
						appModules.Panorama.INVAuthorizeApproveRequisitionsAction
								.NavigateApproveRequisitionPgCancell(driver, properties, test);
					}
				}

			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.Panorama.INVAuthorizeApproveRequisitionsAction.acceptAlert(driver, properties);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;
	}

	public String PickRequisitionsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Pick/pack/Ship Product - Navigate]";
			appModules.Panorama.INVPickPackShipRequisitionsAction.NavigatePickPackShipProduct(driver, properties, test);

			action = "Search Pick / Ship Requisitions [Verify Page]";
			appModules.Panorama.INVPickPackShipRequisitionsAction.ValidateINV_SrchPickShipReqPg(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Search Pick / Ship Requisitions [Select Requisition Status]";
				appModules.Panorama.INVPickPackShipRequisitionsAction.SelectStatus(driver, properties, test, "Pending Pick");

				action = "Search Pick / Ship Requisitions [Search Requisitions]";
				appModules.Panorama.INVPickPackShipRequisitionsAction.NavigateSearch(driver, properties, test);

				if (!appModules.Panorama.INVPickPackShipRequisitionsAction.VerifyRequisitionFound(driver, properties, test)) {
					action = "Search Pick / Ship Requisitions [Add Ship To HP]";
					appModules.Panorama.INVPickPackShipRequisitionsAction.NavigateShipToHPSearch(driver, properties, test);
					appModules.Panorama.INVHPPAction.AddHoldingPoint(driver, properties, test,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1),
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));

					action = "Search Pick / Ship Requisitions [Search Requisitions]";
					appModules.Panorama.INVPickPackShipRequisitionsAction.NavigateSearch(driver, properties, test);
				}

				if (appModules.Panorama.INVPickPackShipRequisitionsAction.VerifyRequisitionFound(driver, properties, test)) {
					action = "Search Pick / Ship Requisitions [Select Requisition]";
					appModules.Panorama.INVPickPackShipRequisitionsAction.SelectRequisition(driver, properties, test);

					if (test.getStatus() == Status.PASS) {
						action = "Search Pick / Ship Requisitions [Pick List]";
						appModules.Panorama.INVPickPackShipRequisitionsAction.NavigatePickList(driver, properties, test);

						action = "Pick / Ship Requisition [Verify Page]";
						appModules.Panorama.INVPickPackShipRequisitionsAction.ValidateINV_PickShipReqPg(driver, properties, test);

						action = "Pick / Ship Requisition  [Cancel Pick Requisition]";
						appModules.Panorama.INVPickPackShipRequisitionsAction.NavigatePickShipRequisitionCancell(driver, properties, 
								test);
					}
				}

			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.Panorama.INVPickPackShipRequisitionsAction.acceptAlert(driver, properties);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;
	}

	public String PackRequisitionsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Pick/pack/Ship Product - Navigate]";
			appModules.Panorama.INVPickPackShipRequisitionsAction.NavigatePickPackShipProduct(driver, properties, test);

			action = "Search Pick / Ship Requisitions [Verify Page]";
			appModules.Panorama.INVPickPackShipRequisitionsAction.ValidateINV_SrchPickShipReqPg(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Search Pick / Ship Requisitions [Select Requisition Status]";
				appModules.Panorama.INVPickPackShipRequisitionsAction.SelectStatus(driver, properties, test, "Picked");

				action = "Search Pick / Ship Requisitions [Search Requisitions]";
				appModules.Panorama.INVPickPackShipRequisitionsAction.NavigateSearch(driver, properties, test);

				if (!appModules.Panorama.INVPickPackShipRequisitionsAction.VerifyRequisitionFound(driver, properties, test)) {
					action = "Search Pick / Ship Requisitions [Add Ship To HP]";
					appModules.Panorama.INVPickPackShipRequisitionsAction.NavigateShipToHPSearch(driver, properties, test);
					appModules.Panorama.INVHPPAction.AddHoldingPoint(driver, properties, test, "", "");

					action = "Search Pick / Ship Requisitions [Search Requisitions]";
					appModules.Panorama.INVPickPackShipRequisitionsAction.NavigateSearch(driver, properties, test);
				}

				if (appModules.Panorama.INVPickPackShipRequisitionsAction.VerifyRequisitionFound(driver, properties, test)) {
					action = "Search Pick / Ship Requisitions [Select Requisition]";
					appModules.Panorama.INVPickPackShipRequisitionsAction.SelectRequisition(driver, properties, test);

					if (test.getStatus() == Status.PASS) {
						action = "Search Pick / Ship Requisitions [Pack / Ship]";
						appModules.Panorama.INVPickPackShipRequisitionsAction.NavigatePackShip(driver, properties, test);

						action = "Pack Requisition [Verify Page]";
						appModules.Panorama.INVPickPackShipRequisitionsAction.ValidateINV_PackReqPg(driver, properties, test);

						action = "Pick / Ship Requisition  [Cancel Pick Requisition]";
						appModules.Panorama.INVPickPackShipRequisitionsAction.NavigatePackRequisitionCancell(driver, properties, 
								test);
					}
				}

			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.Panorama.INVPickPackShipRequisitionsAction.acceptAlert(driver, properties);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;
	}

	public String ShipRequisitionsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Pick/pack/Ship Product - Navigate]";

			appModules.Panorama.INVPickPackShipRequisitionsAction.NavigatePickPackShipProduct(driver, properties, test);

			action = "Search Pick / Ship Requisitions [Verify Page]";
			appModules.Panorama.INVPickPackShipRequisitionsAction.ValidateINV_SrchPickShipReqPg(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Search Pick / Ship Requisitions [Select Ship from HP]";
				appModules.Panorama.INVPickPackShipRequisitionsAction.SelectShipFrom(driver, properties, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6));

				action = "Search Pick / Ship Requisitions [Select Requisition Status]";
				appModules.Panorama.INVPickPackShipRequisitionsAction.SelectStatus(driver, properties, test, "Shipped");

				action = "Search Pick / Ship Requisitions [Search Requisitions]";
				appModules.Panorama.INVPickPackShipRequisitionsAction.NavigateSearch(driver, properties, test);

				if (!appModules.Panorama.INVPickPackShipRequisitionsAction.VerifyRequisitionFound(driver, properties, test)) {
					action = "Search Pick / Ship Requisitions [Add Ship To HP]";
					appModules.Panorama.INVPickPackShipRequisitionsAction.NavigateShipToHPSearch(driver, properties, test);
					appModules.Panorama.INVHPPAction.AddHoldingPoint(driver, properties, test, "", "");

					action = "Search Pick / Ship Requisitions [Search Requisitions]";
					appModules.Panorama.INVPickPackShipRequisitionsAction.NavigateSearch(driver, properties, test);
				}

				if (appModules.Panorama.INVPickPackShipRequisitionsAction.VerifyRequisitionFound(driver, properties, test)) {
					action = "Search Pick / Ship Requisitions [Select Requisition]";
					appModules.Panorama.INVPickPackShipRequisitionsAction.SelectRequisition(driver, properties, test);

					// Thread.sleep(Properties.waitLong);

					if (test.getStatus() == Status.PASS) {
						action = "Search Pick / Ship Requisitions [Pack / Ship]";
						appModules.Panorama.INVPickPackShipRequisitionsAction.NavigatePackShip(driver, properties, test);

						action = "Pack Requisition [Verify Page]";
						appModules.Panorama.INVPickPackShipRequisitionsAction.ValidateINV_PackReqPg(driver, properties, test);

						if (test.getStatus() == Status.PASS) {
							action = "Pack Requisition [Extract Requisition ID]";
							String reqID = appModules.Panorama.INVPickPackShipRequisitionsAction
									.ExtractPackRequisitionRequisitionID(driver, properties, test);
							System.out.println("reqID: " + reqID);

							// TODO extract report id
							// System.out.println("getPageSource: " + driver.getPageSource());
//							Pattern MY_PATTERN = Pattern
//									.compile("(?<=option selected=\"selected\" value=\")\\d+(?=\" title=\"RO0160)");
//							Matcher m = MY_PATTERN.matcher(driver.getPageSource());
//							String labelRepID = null;
//							if (m.find()) {
//								labelRepID = m.group();
//							}
//							if (labelRepID == null) {
//								MY_PATTERN = Pattern
//										.compile("(?<=option value=\")\\d+(?=\" selected=\"selected\" title=\"RO0160)");
//								m = MY_PATTERN.matcher(driver.getPageSource());
//								if (m.find()) {
//									labelRepID = m.group();
//								}
//							}
							action = "Pack Requisition [Extract RO0160 Shipping Label ID]";
							String labelRepID = appModules.Panorama.INVPickPackShipRequisitionsAction.ExtractRO0160ShippingLabelID(driver, properties, test);
							System.out.println("labelRepID: " + labelRepID);

//							MY_PATTERN = Pattern
//									.compile("(?<=option selected=\"selected\" value=\")\\d+(?=\" title=\"RO0150B)");
//							m = MY_PATTERN.matcher(driver.getPageSource());
//							String reportRepID = null;
//							if (m.find()) {
//								reportRepID = m.group();
//							}
//
//							if (reportRepID == null) {
//								MY_PATTERN = Pattern.compile(
//										"(?<=<option value=\")\\d+(?=\" selected=\"selected\" title=\"RO0150B)");
//								m = MY_PATTERN.matcher(driver.getPageSource());
//								if (m.find()) {
//									reportRepID = m.group();
//								}
//							}
							action = "Pack Requisition [Extract RO0150B Packing Slip ID]";
							String reportRepID = appModules.Panorama.INVPickPackShipRequisitionsAction.ExtractRO0150BPackingSlipID(driver, properties, test);
							System.out.println("reportRepID: " + reportRepID);

							// Shipping Label
							action = "Pack Requisition [Select ShippingLabel]";
							appModules.Panorama.INVPickPackShipRequisitionsAction
									.SelectPackRequisitionPrintShippingLabel(driver, properties, test,
											ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));

							if (labelRepID == null) {
								test.warning("Shipping Label id is required");
							} else {
								try {
									action = "Pack Requisition [Validate ShippingLabel]";
									LinkedHashMap<String, String> urlparamsvalues = new LinkedHashMap<String, String>();
									urlparamsvalues.put(
											appModules.Panorama.INVPickPackShipRequisitionsAction.RequisitionID, reqID);

									urlparamsvalues.put(appModules.Panorama.INVPickPackShipRequisitionsAction.ReportId,
											labelRepID);
									Thread.sleep(properties.waitShort);
									appModules.Panorama.INVPickPackShipRequisitionsAction
											.ValidatePackRequisitionPrintLabels(driver, properties, test,
													ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3),
													ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5)
															.replace("%20", " "),
													urlparamsvalues, new String[] { reqID });
								} catch (Exception e) {
									result = this.reportException(action, test, e, driver, properties, reportFolder);
								} finally {
									appModules.Panorama.INVPickPackShipRequisitionsAction.acceptAlert(driver, properties);
								}
							}

							// Thread.sleep(Properties.waitLong);
							// // PackingReport
							action = "Pack Requisition [Select PackingReport]";
							appModules.Panorama.INVPickPackShipRequisitionsAction.SelectPackRequisitionPackingReport(
									driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));

							if (labelRepID == null) {
								test.warning("Packing Report id is required");
							} else {
								try {
									action = "Pack Requisition [Validate PackingReport]";
									LinkedHashMap<String, String> urlparamsvalues = new LinkedHashMap<String, String>();
									urlparamsvalues.put(
											appModules.Panorama.INVPickPackShipRequisitionsAction.RequisitionID, reqID);
									urlparamsvalues.put(appModules.Panorama.INVPickPackShipRequisitionsAction.ReportId,
											reportRepID);
									Thread.sleep(properties.waitShort);
									appModules.Panorama.INVPickPackShipRequisitionsAction
											.ValidatePackRequisitionPrintReport(driver, properties, test,
													ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2),
													ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)
															.replace("%20", " "),
													urlparamsvalues, new String[] { reqID });
								} catch (Exception e) {
									result = this.reportException(action, test, e, driver, properties, reportFolder);
								} finally {
									appModules.Panorama.INVPickPackShipRequisitionsAction.acceptAlert(driver, properties);
								}
							}
							// Thread.sleep(Properties.waitLong);
							//action = "Pick / Ship Requisition  [Cancel Pick Requisition]";
							//appModules.Panorama.INVPickPackShipRequisitionsAction.NavigatePackRequisitionCancell(driver,
							//		test);

						}
					}
				}

			}

			// if (test.getStatus() != Status.PASS) {
			result = test.getStatus().toString();// "Fail";
			// }
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.Panorama.INVPickPackShipRequisitionsAction.acceptAlert(driver, properties);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;
	}

	public String FastTrackPackRequisitionsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Pick/pack/Ship Product - Navigate]";

			appModules.Panorama.INVPickPackShipRequisitionsAction.NavigatePickPackShipProduct(driver, properties, test);

			action = "Search Pick / Ship Requisitions [Verify Page]";
			appModules.Panorama.INVPickPackShipRequisitionsAction.ValidateINV_SrchPickShipReqPg(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Search Pick / Ship Requisitions [Select Requisition Status]";
				appModules.Panorama.INVPickPackShipRequisitionsAction.SelectStatus(driver, properties, test, "Picked");

				action = "Search Pick / Ship Requisitions [Search Requisitions]";
				appModules.Panorama.INVPickPackShipRequisitionsAction.NavigateSearch(driver, properties, test);

				if (!appModules.Panorama.INVPickPackShipRequisitionsAction.VerifyRequisitionFound(driver, properties, test)) {
					action = "Search Pick / Ship Requisitions [Add Ship To HP]";
					appModules.Panorama.INVPickPackShipRequisitionsAction.NavigateShipToHPSearch(driver, properties, test);
					appModules.Panorama.INVHPPAction.AddHoldingPoint(driver, properties, test,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "");

					action = "Search Pick / Ship Requisitions [Search Requisitions]";
					appModules.Panorama.INVPickPackShipRequisitionsAction.NavigateSearch(driver, properties, test);
				}

				if (appModules.Panorama.INVPickPackShipRequisitionsAction.VerifyRequisitionFound(driver, properties, test)) {
					action = "Search Pick / Ship Requisitions [Select Requisition]";
					appModules.Panorama.INVPickPackShipRequisitionsAction.SelectRequisition(driver, properties, test);

					/*
					 * if (test.getStatus() == Status.PASS) { action =
					 * "Search Pick / Ship Requisitions [FastTrackPack]";
					 * appModules.Panorama.INVPickPackShipRequisitionsAction.NavigateFastTrackPack(
					 * driver, test); if
					 * (appModules.Panorama.INVPickPackShipRequisitionsAction.VerifyinfoMessage(
					 * driver, test, "again")) {
					 * appModules.Panorama.INVPickPackShipRequisitionsAction.NavigateFastTrackPack(
					 * driver, test); } if
					 * (appModules.Panorama.INVPickPackShipRequisitionsAction.VerifyinfoMessage(
					 * driver, test, "again")) {
					 * appModules.Panorama.INVPickPackShipRequisitionsAction.NavigateFastTrackPack(
					 * driver, test); }
					 * 
					 * if (appModules.Panorama.INVPickPackShipRequisitionsAction.VerifyinfoMessage(
					 * driver, test, "Requisitions has been packed and saved successfully")) {
					 * test.pass("Search Pick / Ship Requisitions [FastTrackPack] - completed"); }
					 * else { test.fail("Search Pick / Ship Requisitions [FastTrackPack] - failed");
					 * } }
					 */ }

			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (

		Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.Panorama.INVPickPackShipRequisitionsAction.acceptAlert(driver, properties);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;
	}

	public String ReceiveRequisitionTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [ReceiveProduct - Navigate]";
			appModules.Panorama.INVReceiveProductAction.NavigateReqReceiveProduct(driver, properties, test);

			action = "Search Receive Requisition / Return [Verify Page]";
			appModules.Panorama.INVReceiveProductAction.ValidateINV_SrchReceiveReqPg(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Search Receive Requisition / Return [Select Requisition Status]";
				appModules.Panorama.INVReceiveProductAction.SelectStatus(driver, properties, test, "Shipped");

				action = "Search Receive Requisition / Return [Select Requisition Status]";
				appModules.Panorama.INVReceiveProductAction.SelectRequisitionType(driver, properties, test, "Regular");

				action = "Search Receive Requisition / Return [Search Requisitions]";
				appModules.Panorama.INVReceiveProductAction.NavigateSearch(driver, properties, test);

				// test.fail("debug");

				if (!appModules.Panorama.INVReceiveProductAction.VerifyRequisitionFound(driver, properties, test)) {
					action = "Search Receive Requisition / Return [Add Ship To HP]";
					appModules.Panorama.INVReceiveProductAction.NavigateShipToHPSearch(driver, properties, test);
					appModules.Panorama.INVHPPAction.AddHoldingPoint(driver, properties, test, "", "");

					action = "Search Receive Requisition / Return [Search Requisitions]";
					appModules.Panorama.INVReceiveProductAction.NavigateSearch(driver, properties, test);
				}

				if (appModules.Panorama.INVReceiveProductAction.VerifyRequisitionFound(driver, properties, test)) {
					action = "Search Receive Requisition / Return [Select Requisition]";
					appModules.Panorama.INVReceiveProductAction.SelectRequisition(driver, properties, test);

					if (test.getStatus() == Status.PASS) {
						action = "Search Receive Requisition / Return [FastTrackPack]";
						// Thread.sleep(Properties.waitLong);
						appModules.Panorama.INVReceiveProductAction.NavigateReceiveRequisition(driver, properties, test);

						action = "Receive Shipment [Verify Page]";
						appModules.Panorama.INVReceiveProductAction.ValidateINV_ReceiveShipmentPg(driver, properties, test);

					}
				}

			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.Panorama.INVPickPackShipRequisitionsAction.acceptAlert(driver, properties);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;
	}
}
