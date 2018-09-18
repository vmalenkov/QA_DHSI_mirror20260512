package testCases.Panorama;

import java.awt.event.KeyEvent;
import java.io.IOException;
//import java.util.concurrent.TimeUnit;
import java.util.Date;

//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import testCases.BaseTestCase;
//import appModules.EnterPINAction;
//import pageObjects.EnterPINPage;
//import pageObjects.UserPolicyPage;
import utility.ExcelUtils;
import utility.Properties;
import utility.ScreenShot;
import utility.Util;

public class Inventory extends BaseTestCase {

	public String WorkgroupsTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Workgroups [Navigate]";
			appModules.Panorama.INVManageWorkgroupAction.NavigateWorkgroups(driver, test);

			// Verify Page
			action = "Manage Workgroup [Verify Page]";
			appModules.Panorama.INVManageWorkgroupAction.ValidateManageWorkgroupPage(driver, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;

	}

	public String SearchViewCatalogueItemTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Catalogue Item - Navigate]";
			appModules.Panorama.INV_CatalogueItemAction.NavigateCISearch(driver, test);

			action = "Catalogue Item Search [Verify Page]";
			appModules.Panorama.INV_CatalogueItemAction.ValidateCISearchPage(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "Catalogue Item Search [Search CI]";
				appModules.Panorama.INV_CatalogueItemAction.SearchAllCI(driver, test);

				action = "Catalogue Item Search [Navigate First CI Found]";
				appModules.Panorama.INV_CatalogueItemAction.NavigateFirstCIFound(driver, test);

				if (test.getStatus() == Status.PASS) {
					action = "Catalogue Item Information [Verify Page]";
					appModules.Panorama.INV_CatalogueItemAction.ValidateINV_CIDetailsPage(driver, test);
				}
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;

	}

	public String SearchViewHPPTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Holding Point Profile - Navigate]";
			appModules.Panorama.INVHPPAction.NavigateHPPSearch(driver, test);

			action = "Holding Point Profile Search [Verify Page]";
			appModules.Panorama.INVHPPAction.ValidateINV_HPPSearchPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "Holding Point Profile Search [Search HP]";
				appModules.Panorama.INVHPPAction.SearchHoldingPoint(driver, test, "Public Health Unit", "");

				action = "Holding Point Profile Search [Select HP]";
				appModules.Panorama.INVHPPAction.SelectResultsFistRow(driver, test);
				// Thread.sleep(Properties.waitLong);

				action = "Holding Point Profile Search [Navigate HoldingPointProfile]";
				appModules.Panorama.INVHPPAction.NavigateHoldingPointProfile(driver, test);

				if (test.getStatus() == Status.PASS) {
					action = "Holding Point Profile Search [HP Profile - Verify Page]";
					appModules.Panorama.INVHPPAction.ValidateINV_HPPPage(driver, test);
				}
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;

	}

	public String ChangeParametersForMultipleHoldingPointsTest(WebDriver driver, String dataRowNumber,
			ExtentReports report, ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Holding Point Profile - Navigate]";
			appModules.Panorama.INVHPPAction.NavigateHPPSearch(driver, test);

			action = "Holding Point Profile Search [Verify Page]";
			appModules.Panorama.INVHPPAction.ValidateINV_HPPSearchPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "Holding Point Profile Search [Search HP]";
				appModules.Panorama.INVHPPAction.SearchHoldingPoint(driver, test, "Public Health Unit", "");

				action = "Holding Point Profile Search [Select All HPs]";
				appModules.Panorama.INVHPPAction.SelectResultsAll(driver, test);

				// Thread.sleep(Properties.waitImplicit);

				action = "Holding Point Profile Search [Navigate ChangeParametersForMultipleHoldingPoints]";
				appModules.Panorama.INVHPPAction.NavigateChangeParamForMultHPs(driver, test);

				if (test.getStatus() == Status.PASS) {
					action = "ChangeParametersForMultipleHoldingPoints [Select All HPPs]";
					appModules.Panorama.INVHPPAction.NavigateChangeParamForMultHPsSelectAll(driver, test);

					Thread.sleep(Properties.waitImplicit);

					action = "ChangeParametersForMultipleHoldingPoints [Verify Page]";
					appModules.Panorama.INVHPPAction.ValidateINV_ChngParamMltHPPg(driver, test);

					action = "ChangeParametersForMultipleHoldingPoints [Verify Page]";
					appModules.Panorama.INVHPPAction.NavigateChangeParamForMultHPsCancel(driver, test);
				}
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			appModules.Panorama.INVHPPAction.acceptAlert(driver);
		}

		Util.printLog(test, action + " - " + result, 5);
		return result;

	}

	public String SearchViewHPLTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Holding Point Location - Navigate]";
			appModules.Panorama.INVHPLAction.NavigateHoldingPointLocation(driver, test);

			action = "Holding Point Location Search [Verify Page]";
			appModules.Panorama.INVHPLAction.ValidateINV_HPLSearchPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "Holding Point Location Search [Search HP]";
				appModules.Panorama.INVHPLAction.NavigateHPSearch(driver, test);

				action = "Holding Point Search [Add HP]";
				appModules.Panorama.INVHPPAction.AddHoldingPoint(driver, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1),
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));

				action = "Holding Point Loacation Search [Navigate Search HPL]";
				appModules.Panorama.INVHPLAction.NavigateHPLSearch(driver, test);

				action = "Holding Point Loacation Search [Select First HPL]";
				appModules.Panorama.INVHPLAction.SelectResultsFistRow(driver, test);

				if (test.getStatus() == Status.PASS) {
					action = "Holding Point Loacion Search [Navigate Update HPL]";

					appModules.Panorama.INVHPLAction.NavigateUpdateHPL(driver, test);

					if (test.getStatus() == Status.PASS) {
						action = "Maintain Holding Point Location Information [Verify Page]";
						appModules.Panorama.INVHPLAction.ValidateINV_MaintainHPLInfoPg(driver, test);

					}
				}
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;

	}

	public String SearchViewProductLotTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = SearchProductLotTest(driver, dataRowNumber, report, test, result, reportFolder);
			// Thread.sleep(60000);

			if (test.getStatus() == Status.PASS) {
				action = "Product Lot Search [Select First Lot]";
				appModules.Panorama.INVProductLotAction.SelectResultsFistRow(driver, test);

				if (test.getStatus() == Status.PASS) {
					action = "Product Lot Search [Navigate Update Product Lot]";
					appModules.Panorama.INVProductLotAction.NavigateUpdateProductLot(driver, test);

					if (test.getStatus() == Status.PASS) {
						action = "Create/Edit Product Lot [Verify Page]";
						appModules.Panorama.INVProductLotAction.ValidateINV_ProductLotCrtEdtPg(driver, test);

					}
				}
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;

	}

	public String CreateColdChainSublottTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = SearchProductLotTest(driver, dataRowNumber, report, test, result, reportFolder);
			// Thread.sleep(60000);

			if (test.getStatus() == Status.PASS) {
				action = "Product Lot Search [Select First Lot]";
				appModules.Panorama.INVProductLotAction.SelectResultsFistRow(driver, test);

				if (test.getStatus() == Status.PASS) {
					action = "Product Lot Search [Navigate Update Product Lot]";
					appModules.Panorama.INVProductLotAction.NavigateCreateColdChainSublot(driver, test);

					if (test.getStatus() == Status.PASS) {
						action = "Create/Edit Product Lot [Verify Page]";
						appModules.Panorama.INVProductLotAction.ValidateINV_ProductLotCrtEdtPg(driver, test);

						action = "Create/Edit Product Lot [Verify Page]";
						appModules.Panorama.INVProductLotAction.ValidateINV_ProductLotCrtEdtPg_LotType(driver, test,
								"Cold-Chain");

					}
				}
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;

	}

	public String SearchProductLotTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Product Lot - Navigate]";
			appModules.Panorama.INVProductLotAction.NavigateProductLot(driver, test);

			action = "Product Lot Search [Verify Page]";
			appModules.Panorama.INVProductLotAction.ValidateINV_ProductLotSearchPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "Product Lot Search [Search Catalogue]";
				appModules.Panorama.INVProductLotAction.NavigateCatalogueSearch(driver, test);

				action = "Catalogue Item Search [Add CI]";
				appModules.Panorama.INV_CatalogueItemAction.AddCI(driver, test, "", "");

				action = "Product Lot Search [Search]";
				appModules.Panorama.INVProductLotAction.NavigateSearch(driver, test);

			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;

	}

	public String SearchViewSupplierTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Supplier - Navigate]";
			appModules.Panorama.INVSupplierAction.NavigateSuppliert(driver, test);

			action = "Search / Add Supplier [Verify Page]";
			appModules.Panorama.INVSupplierAction.ValidateINV_SupplierSrchAddPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "Search / Add Supplier [Search]";
				appModules.Panorama.INVSupplierAction.NavigateSearch(driver, test);

				action = "Search / Add Supplier [Select Supplier]";
				appModules.Panorama.INVSupplierAction.SelectResultsFistRow(driver, test);

				if (test.getStatus() == Status.PASS) {
					action = "Search / Add Supplier [Update Supplier]";
					appModules.Panorama.INVSupplierAction.NavigateUpdateSupplier(driver, test);

					action = "Maintain Supplier Information [Verify Page]";
					appModules.Panorama.INVSupplierAction.ValidateINV_SupplierMntnInfoPg(driver, test);

					if (test.getStatus() == Status.PASS) {
						action = "Maintain Supplier Information [Cancell]";
						appModules.Panorama.INVSupplierAction.NavigateMaintainSupplierInformationCancell(driver, test);

						action = "Search / Add Supplier [Create New Supplier]";
						appModules.Panorama.INVSupplierAction.NavigateCreateNewSupplier(driver, test);

						action = "Maintain Supplier Information [Verify Page]";
						appModules.Panorama.INVSupplierAction.ValidateINV_SupplierMntnInfoPg(driver, test);
					}
				}

			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;

	}

	public String SearchAddUpdateContractTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Contract - Navigate]";
			appModules.Panorama.INVContractAction.NavigateContract(driver, test);

			action = "Search or Add Contract [Verify Page]";
			appModules.Panorama.INVContractAction.ValidateINV_ContractSrchAddPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "Search or Add Contract [Search]";
				appModules.Panorama.INVContractAction.NavigateSearch(driver, test);

				action = "Search or Add Contract [Select Contract]";
				appModules.Panorama.INVContractAction.SelectResultsFistRow(driver, test);

				if (test.getStatus() == Status.PASS) {
					action = "Search or Add Contract [Update]";
					appModules.Panorama.INVContractAction.NavigateUpdate(driver, test);

					action = "Contract Details [Verify Page]";
					appModules.Panorama.INVContractAction.ValidateINV_ContractDetailsPG(driver, test);

					action = "Contract Details [Cancell]";
					appModules.Panorama.INVContractAction.NavigateContractDetailsCancell(driver, test);
				}
				appModules.Panorama.INVContractAction.acceptAlert(driver);

				action = "Search or Add Contract [Add Contract]";
				appModules.Panorama.INVContractAction.NavigateAddContract(driver, test);

				action = "Contract Details [Verify Page]";
				appModules.Panorama.INVContractAction.ValidateINV_ContractDetailsPG(driver, test);

			}

			//if (test.getStatus() != Status.PASS) {
				result = test.getStatus().toString(); //"Fail";
			//}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			appModules.Panorama.INVContractAction.acceptAlert(driver);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;

	}

	public String SearchViewCreateProgramTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Program - Navigate]";
			appModules.Panorama.INVProgramAction.NavigateProgram(driver, test);

			action = "Program Search [Verify Page]";
			appModules.Panorama.INVProgramAction.ValidateINV_ProgramSearchPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "Program Search [Search]";
				appModules.Panorama.INVProgramAction.NavigateSearch(driver, test);

				action = "Program Search [Select Program]";
				appModules.Panorama.INVProgramAction.SelectResultsFistRow(driver, test);

				if (test.getStatus() == Status.PASS) {
					action = "Program Search [Update Program]";
					appModules.Panorama.INVProgramAction.NavigateUpdateProgram(driver, test);

					action = "Maintain Program [Verify Page]";
					appModules.Panorama.INVProgramAction.ValidateINV_ProgramMaintainPg(driver, test);

					if (test.getStatus() == Status.PASS) {
						action = "Maintain Program [Cancell]";
						appModules.Panorama.INVProgramAction.NavigateMaintainProgramCancell(driver, test);

						appModules.Panorama.INVProgramAction.acceptAlert(driver);

						action = "Program Search [Create Program]";
						appModules.Panorama.INVProgramAction.NavigateCreateProgram(driver, test);

						action = "Maintain Program [Verify Page]";
						appModules.Panorama.INVProgramAction.ValidateINV_ProgramMaintainPg(driver, test);
					}
				}

			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			appModules.Panorama.INVContractAction.acceptAlert(driver);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;

	}

	public String SearchViewCreateOrderSetsTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Order Set - Navigate]";
			appModules.Panorama.INVOrderSetAction.NavigateOrderSet(driver, test);

			action = "Order Set Search [Verify Page]";
			appModules.Panorama.INVOrderSetAction.ValidateINV_OrderSetSearchPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "Order Set Search [Search]";
				appModules.Panorama.INVOrderSetAction.NavigateSearch(driver, test);

				// Thread.sleep(Properties.waitLong);

				action = "Order Set Search [Select Order Set]";
				appModules.Panorama.INVOrderSetAction.SelectResultsFistRow(driver, test);

				// Thread.sleep(Properties.waitLong);

				if (test.getStatus() == Status.PASS) {
					action = "Order Set Search [Update Order Set]";
					appModules.Panorama.INVOrderSetAction.NavigateUpdateOrderSet(driver, test);

					action = "Order Set Details [Verify Page]";
					appModules.Panorama.INVOrderSetAction.ValidateINV_OrderSetDetailsPg(driver, test);

					if (test.getStatus() == Status.PASS) {
						action = "Order Set Details [Cancell]";
						appModules.Panorama.INVOrderSetAction.NavigateOrderSetDetailsCancell(driver, test);

						appModules.Panorama.INVOrderSetAction.acceptAlert(driver);

						action = "Order Set Search [Create Order Set]";
						appModules.Panorama.INVOrderSetAction.NavigateCreateOrderSet(driver, test);

						action = "Order Set Details [Verify Page]";
						appModules.Panorama.INVOrderSetAction.ValidateINV_OrderSetDetailsPg(driver, test);
					}
				}

			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			appModules.Panorama.INVOrderSetAction.acceptAlert(driver);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;

	}

	public String SearchViewCreateSPRTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Supplier Purchase Requisitions - Navigate]";
			appModules.Panorama.INVSPRAction.NavigateSupplierPurchaseRequisitions(driver, test);

			action = "Search or Add Supplier Purchase Requisition [Verify Page]";
			appModules.Panorama.INVSPRAction.ValidateINV_SPRSearchPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "Search or Add Supplier Purchase Requisition [Search]";
				appModules.Panorama.INVSPRAction.NavigateSearch(driver, test);

				action = "Search or Add Supplier Purchase Requisition [Select SPR]";
				appModules.Panorama.INVSPRAction.SelectResultsFistRow(driver, test);

				if (test.getStatus() == Status.PASS) {
					action = "Search or Add Supplier Purchase Requisition [Update SPR]";
					appModules.Panorama.INVSPRAction.NavigateUpdateSPR(driver, test);

					action = "Supplier Purchase Requisition [Verify Page]";
					appModules.Panorama.INVSPRAction.ValidateINV_SPRDetailsPg(driver, test);

					if (test.getStatus() == Status.PASS) {
						action = "Supplier Purchase Requisition [Cancell]";
						appModules.Panorama.INVSPRAction.NavigateSPRCancell(driver, test);

						appModules.Panorama.INVSPRAction.acceptAlert(driver);

						action = "Search or Add Supplier Purchase Requisition [Create New SPR]";
						appModules.Panorama.INVSPRAction.NavigateCreateNewSPR(driver, test);

						action = "Supplier Purchase Requisition [Verify Page]";
						appModules.Panorama.INVSPRAction.ValidateINV_SPRDetailsPg(driver, test);

						action = "Supplier Purchase Requisition [Cancell]";
						appModules.Panorama.INVSPRAction.NavigateSPRCancell(driver, test);
					}
				}

			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			appModules.Panorama.INVSPRAction.acceptAlert(driver);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;

	}

	public String SearchViewCreatePDRTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Manage PDRs - Navigate]";
			appModules.Panorama.INVPDRAction.NavigateManagePDRs(driver, test);

			action = "Product Delivery Request (PDR) Search [Verify Page]";
			appModules.Panorama.INVPDRAction.ValidateINV_PDRSearchPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "Product Delivery Request (PDR) Search [Search]";
				appModules.Panorama.INVPDRAction.NavigateSearch(driver, test);

				if (!appModules.Panorama.INVPDRAction.VerifyPDRFound(driver, test)) {
					appModules.Panorama.INVPDRAction.SelectStatus(driver, test, "Cancelled");
					appModules.Panorama.INVPDRAction.NavigateSearch(driver, test);
				}

				if (appModules.Panorama.INVPDRAction.VerifyPDRFound(driver, test)) {
					action = "Product Delivery Request (PDR) Search [Select PDR]";
					appModules.Panorama.INVPDRAction.SelectResultsFistRow(driver, test);

					if (test.getStatus() == Status.PASS) {
						action = "Edit PDR [Verify Page]";
						appModules.Panorama.INVPDRAction.ValidateINV_PDRCreateNewPg(driver, test);

						action = "Edit PDR [Cancell]";
						appModules.Panorama.INVPDRAction.NavigateNewEditPDRCancell(driver, test);

						appModules.Panorama.INVPDRAction.acceptAlert(driver);
					}
				} else {
					test.warning(action + " - No Results or too many results");
				}

				action = "Product Delivery Request (PDR) Search [Create New PDR]";
				appModules.Panorama.INVPDRAction.NavigateCreateNewPDR(driver, test);

				action = "Create New PDR [Verify Page]";
				appModules.Panorama.INVPDRAction.ValidateINV_PDRCreateNewPg(driver, test);

				action = "Create New PDR [Cancell]";
				appModules.Panorama.INVPDRAction.NavigateNewEditPDRCancell(driver, test);

			}

			// if (test.getStatus() != Status.PASS) {
			// result = "Fail";
			// }
			result = test.getStatus().toString();

		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			appModules.Panorama.INVPDRAction.acceptAlert(driver);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;

	}

	public String SearchReceivePDRTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Receive PDRs - Navigate]";
			appModules.Panorama.INVPDRAction.NavigateReceiveProduct(driver, test);

			action = "Product Delivery Request (PDR) Search [Verify Page]";
			appModules.Panorama.INVPDRAction.ValidateINV_PDRSearchReceivePg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "Product Delivery Request (PDR) Search [Select OverrideHPSecurity]";
				appModules.Panorama.INVPDRAction.SelectOverrideHPSecurity(driver, test, true);

				action = "Product Delivery Request (PDR) Search [Search - Pending Receipt]";
				appModules.Panorama.INVPDRAction.SelectStatus(driver, test, "Pending Receipt");

				action = "Product Delivery Request (PDR) Search [Search]";
				appModules.Panorama.INVPDRAction.NavigateSearchForReceive(driver, test);

				if (!appModules.Panorama.INVPDRAction.VerifyPDRFound(driver, test)) {
					action = "Product Delivery Request (PDR) Search [Deselect OverrideHPSecurity]";
					appModules.Panorama.INVPDRAction.SelectOverrideHPSecurity(driver, test, false);

					action = "Product Delivery Request (PDR) Search [Search - Pending Receipt]";
					appModules.Panorama.INVPDRAction.SelectStatus(driver, test, "Received");

					action = "Product Delivery Request (PDR) Search [Search]";
					appModules.Panorama.INVPDRAction.NavigateSearchForReceive(driver, test);
				}

				action = "Product Delivery Request (PDR) Search [Select PDR]";
				appModules.Panorama.INVPDRAction.SelectResultsFistRow(driver, test);

				if (test.getStatus() == Status.PASS) {
					action = "Receive Product [Verify Page]";
					appModules.Panorama.INVPDRAction.ValidateINV_PDRReceiveProdPg(driver, test);

				}

			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			appModules.Panorama.INVPDRAction.acceptAlert(driver);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;

	}

	public String MoveInvTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Move Inventory - Navigate]";
			appModules.Panorama.INVMoveInventoryAction.NavigateMoveInventory(driver, test);

			action = "Move Inventory Items within a Holding Point [Verify Page]";
			appModules.Panorama.INVMoveInventoryAction.ValidateINV_MoveInventoryPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "Move Inventory Items within a Holding Point [Search]";
				appModules.Panorama.INVMoveInventoryAction.NavigateSearch(driver, test);

				if (!appModules.Panorama.INVMoveInventoryAction.ValidatePresentResultsFistRow(driver, test)) {
					Thread.sleep(Properties.waitLong);
					action = "Move Inventory Items within a Holding Point [HPSearch - Navigate]";
					appModules.Panorama.INVMoveInventoryAction.NavigateHPSearch(driver, test);
					appModules.Panorama.INVHPPAction.AddHoldingPoint(driver, test,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "");
					// action = "Inventory Adjustments and Reconciliation [ HP - Verify]";
					// appModules.Panorama.INVMoveInventoryAction.VerifyHPTextBox(driver, test, "");

					action = "Move Inventory Items within a Holding Point [Search]";
					appModules.Panorama.INVMoveInventoryAction.NavigateSearch(driver, test);
				}

				if (!appModules.Panorama.INVMoveInventoryAction.ValidatePresentResultsFistRow(driver, test)) {
					action = "Move Inventory Items within a Holding Point [HPSearch - Navigate]";
					appModules.Panorama.INVMoveInventoryAction.FillHPLTextBox(driver, test,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));

					action = "Move Inventory Items within a Holding Point [Search]";
					appModules.Panorama.INVMoveInventoryAction.NavigateSearch(driver, test);
				}

				if (!appModules.Panorama.INVMoveInventoryAction.ValidatePresentResultsFistRow(driver, test)) {
					action = "Move Inventory Items within a Holding Point [Search Catalogue]";
					appModules.Panorama.INVMoveInventoryAction.NavigateCatalogueSearch(driver, test);

					action = "Catalogue Item Search [Add CI]";
					appModules.Panorama.INV_CatalogueItemAction.AddCI(driver, test, "", "");

					action = "Move Inventory Items within a Holding Point [Search]";
					appModules.Panorama.INVMoveInventoryAction.NavigateSearch(driver, test);
				}

				if (appModules.Panorama.INVMoveInventoryAction.ValidatePresentResultsFistRow(driver, test)) {

					action = "Move Inventory Items within a Holding Point [Navigate Transaction ID]";
					appModules.Panorama.INVMoveInventoryAction.NavigateResultsFistRow(driver, test);

					if (test.getStatus() == Status.PASS) {
						action = "Product Inventory and Original Location [Verify Page]";
						appModules.Panorama.INVMoveInventoryAction.ValidateINV_MoveInvExistMovePg(driver, test);
					}
				} else {
					test.warning(action + " - No results or too many results");
				}
			}

			// if (test.getStatus() != Status.PASS) {
			// result = "Fail";
			// }
			result = test.getStatus().toString();
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			appModules.Panorama.INVPDRAction.acceptAlert(driver);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;
	}
}
