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

	public String WorkgroupsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Workgroups [Navigate]";
			appModules.Panorama.INVManageWorkgroupAction.NavigateWorkgroups(driver, properties, test);

			// Verify Page
			action = "Manage Workgroup [Verify Page]";
			appModules.Panorama.INVManageWorkgroupAction.ValidateManageWorkgroupPage(driver,  properties, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;

	}

	public String SearchViewCatalogueItemTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Catalogue Item - Navigate]";
			appModules.Panorama.INV_CatalogueItemAction.NavigateCISearch(driver,  properties, test);

			action = "Catalogue Item Search [Verify Page]";
			appModules.Panorama.INV_CatalogueItemAction.ValidateCISearchPage(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Catalogue Item Search [Search CI]";
				appModules.Panorama.INV_CatalogueItemAction.SearchAllCI(driver,  properties, test);

				action = "Catalogue Item Search [Navigate First CI Found]";
				appModules.Panorama.INV_CatalogueItemAction.NavigateFirstCIFound(driver,  properties, test);

				if (test.getStatus() == Status.PASS) {
					action = "Catalogue Item Information [Verify Page]";
					appModules.Panorama.INV_CatalogueItemAction.ValidateINV_CIDetailsPage(driver,  properties, test);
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

	public String SearchViewHPPTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Holding Point Profile - Navigate]";
			appModules.Panorama.INVHPPAction.NavigateHPPSearch(driver,  properties, test);

			action = "Holding Point Profile Search [Verify Page]";
			appModules.Panorama.INVHPPAction.ValidateINV_HPPSearchPg(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Holding Point Profile Search [Search HP]";
				appModules.Panorama.INVHPPAction.SearchHoldingPoint(driver,  properties, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), 
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));

				action = "Holding Point Profile Search [Select HP]";
				appModules.Panorama.INVHPPAction.SelectResultsFistRow(driver,  properties, test);
				// Thread.sleep(Properties.waitLong);

				action = "Holding Point Profile Search [Navigate HoldingPointProfile]";
				appModules.Panorama.INVHPPAction.NavigateHoldingPointProfile(driver,  properties, test);

				if (test.getStatus() == Status.PASS) {
					action = "Holding Point Profile Search [HP Profile - Verify Page]";
					appModules.Panorama.INVHPPAction.ValidateINV_HPPPage(driver,  properties, test);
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

	public String ChangeParametersForMultipleHoldingPointsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,
			ExtentReports report, ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Holding Point Profile - Navigate]";
			appModules.Panorama.INVHPPAction.NavigateHPPSearch(driver,  properties, test);

			action = "Holding Point Profile Search [Verify Page]";
			appModules.Panorama.INVHPPAction.ValidateINV_HPPSearchPg(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Holding Point Profile Search [Search HP]";
				appModules.Panorama.INVHPPAction.SearchHoldingPoint(driver,  properties, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), 
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));

				//Thread.sleep(properties.waitLong);
				int waitLong = properties.waitLong;
				properties.waitLong = properties.waitImplicit*2;
				
				action = "Holding Point Profile Search [Select All HPs]";
				appModules.Panorama.INVHPPAction.SelectResultsAll(driver,  properties, test);

				//Thread.sleep(properties.waitLong);

				action = "Holding Point Profile Search [Navigate ChangeParametersForMultipleHoldingPoints]";
				
				appModules.Panorama.INVHPPAction.NavigateChangeParamForMultHPs(driver,  properties, test);
				properties.waitLong = waitLong;
				
				if (test.getStatus() == Status.PASS) {
					action = "ChangeParametersForMultipleHoldingPoints [Select All HPPs]";
					appModules.Panorama.INVHPPAction.NavigateChangeParamForMultHPsSelectAll(driver,  properties, test);

					Thread.sleep(properties.waitLong);

					action = "ChangeParametersForMultipleHoldingPoints [Verify Page]";
					appModules.Panorama.INVHPPAction.ValidateINV_ChngParamMltHPPg(driver,  properties, test);
					
					Thread.sleep(properties.waitLong);
					
					action = "ChangeParametersForMultipleHoldingPoints [Verify Page]";
					appModules.Panorama.INVHPPAction.NavigateChangeParamForMultHPsCancel(driver,  properties, test);
				}
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.Panorama.INVHPPAction.acceptAlert(driver, properties);
		}

		Util.printLog(test, action + " - " + result, 5, properties);
		return result;

	}

	public String SearchViewHPLTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Holding Point Location - Navigate]";
			appModules.Panorama.INVHPLAction.NavigateHoldingPointLocation(driver,  properties, test);

			action = "Holding Point Location Search [Verify Page]";
			appModules.Panorama.INVHPLAction.ValidateINV_HPLSearchPg(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Holding Point Location Search [Search HP]";
				appModules.Panorama.INVHPLAction.NavigateHPSearch(driver,  properties, test);

				action = "Holding Point Search [Add HP]";
				appModules.Panorama.INVHPPAction.AddHoldingPoint(driver,  properties, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1),
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));

				action = "Holding Point Loacation Search [Navigate Search HPL]";
				appModules.Panorama.INVHPLAction.NavigateHPLSearch(driver,  properties, test);

				action = "Holding Point Loacation Search [Select First HPL]";
				appModules.Panorama.INVHPLAction.SelectResultsFistRow(driver,  properties, test);

				if (test.getStatus() == Status.PASS) {
					action = "Holding Point Loacion Search [Navigate Update HPL]";

					appModules.Panorama.INVHPLAction.NavigateUpdateHPL(driver,  properties, test);

					if (test.getStatus() == Status.PASS) {
						action = "Maintain Holding Point Location Information [Verify Page]";
						appModules.Panorama.INVHPLAction.ValidateINV_MaintainHPLInfoPg(driver,  properties, test);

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

	public String SearchViewProductLotTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = SearchProductLotTest(driver,  properties, ExcelUtils, dataRowNumber, report, test, result, reportFolder);
			// Thread.sleep(60000);

			if (test.getStatus() == Status.PASS) {
				action = "Product Lot Search [Select First Lot]";
				appModules.Panorama.INVProductLotAction.SelectResultsFistRow(driver,  properties, test);

				if (test.getStatus() == Status.PASS) {
					action = "Product Lot Search [Navigate Update Product Lot]";
					appModules.Panorama.INVProductLotAction.NavigateUpdateProductLot(driver,  properties, test);

					if (test.getStatus() == Status.PASS) {
						action = "Create/Edit Product Lot [Verify Page]";
						appModules.Panorama.INVProductLotAction.ValidateINV_ProductLotCrtEdtPg(driver,  properties, test);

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

	public String CreateColdChainSublottTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = SearchProductLotTest(driver,  properties, ExcelUtils,dataRowNumber, report, test, result, reportFolder);
			// Thread.sleep(60000);

			if (test.getStatus() == Status.PASS) {
				action = "Product Lot Search [Select First Lot]";
				appModules.Panorama.INVProductLotAction.SelectResultsFistRow(driver,  properties, test);

				if (test.getStatus() == Status.PASS) {
					action = "Product Lot Search [Navigate Update Product Lot]";
					appModules.Panorama.INVProductLotAction.NavigateCreateColdChainSublot(driver,  properties, test);

					if (test.getStatus() == Status.PASS) {
						action = "Create/Edit Product Lot [Verify Page]";
						appModules.Panorama.INVProductLotAction.ValidateINV_ProductLotCrtEdtPg(driver,  properties, test);

						action = "Create/Edit Product Lot [Verify Page]";
						appModules.Panorama.INVProductLotAction.ValidateINV_ProductLotCrtEdtPg_LotType(driver,  properties, test,
								"Cold-Chain");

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

	public String SearchProductLotTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Product Lot - Navigate]";
			appModules.Panorama.INVProductLotAction.NavigateProductLot(driver,  properties, test);

			action = "Product Lot Search [Verify Page]";
			appModules.Panorama.INVProductLotAction.ValidateINV_ProductLotSearchPg(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Product Lot Search [Search Catalogue]";
				appModules.Panorama.INVProductLotAction.NavigateCatalogueSearch(driver,  properties, test);

				action = "Catalogue Item Search [Add CI]";
				appModules.Panorama.INV_CatalogueItemAction.AddCI(driver,  properties, test, "", "");

				action = "Product Lot Search [Search]";
				appModules.Panorama.INVProductLotAction.NavigateSearch(driver,  properties, test);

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

	public String SearchViewSupplierTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Supplier - Navigate]";
			appModules.Panorama.INVSupplierAction.NavigateSuppliert(driver,  properties, test);

			action = "Search / Add Supplier [Verify Page]";
			appModules.Panorama.INVSupplierAction.ValidateINV_SupplierSrchAddPg(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Search / Add Supplier [Search]";
				appModules.Panorama.INVSupplierAction.NavigateSearch(driver,  properties, test);

				action = "Search / Add Supplier [Select Supplier]";
				appModules.Panorama.INVSupplierAction.SelectResultsFistRow(driver,  properties, test);

				if (test.getStatus() == Status.PASS) {
					action = "Search / Add Supplier [Update Supplier]";
					appModules.Panorama.INVSupplierAction.NavigateUpdateSupplier(driver,  properties, test);

					action = "Maintain Supplier Information [Verify Page]";
					appModules.Panorama.INVSupplierAction.ValidateINV_SupplierMntnInfoPg(driver,  properties, test);

					if (test.getStatus() == Status.PASS) {
						action = "Maintain Supplier Information [Cancell]";
						appModules.Panorama.INVSupplierAction.NavigateMaintainSupplierInformationCancell(driver,  properties, test);

						action = "Search / Add Supplier [Create New Supplier]";
						appModules.Panorama.INVSupplierAction.NavigateCreateNewSupplier(driver,  properties, test);

						action = "Maintain Supplier Information [Verify Page]";
						appModules.Panorama.INVSupplierAction.ValidateINV_SupplierMntnInfoPg(driver,  properties, test);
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

	public String SearchAddUpdateContractTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Contract - Navigate]";
			appModules.Panorama.INVContractAction.NavigateContract(driver,  properties, test);

			action = "Search or Add Contract [Verify Page]";
			appModules.Panorama.INVContractAction.ValidateINV_ContractSrchAddPg(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Search or Add Contract [Search]";
				appModules.Panorama.INVContractAction.NavigateSearch(driver,  properties, test);

				action = "Search or Add Contract [Select Contract]";
				appModules.Panorama.INVContractAction.SelectResultsFistRow(driver,  properties, test);

				if (test.getStatus() == Status.PASS) {
					action = "Search or Add Contract [Update]";
					appModules.Panorama.INVContractAction.NavigateUpdate(driver,  properties, test);

					action = "Contract Details [Verify Page]";
					appModules.Panorama.INVContractAction.ValidateINV_ContractDetailsPG(driver,  properties, test);

					action = "Contract Details [Cancell]";
					appModules.Panorama.INVContractAction.NavigateContractDetailsCancell(driver,  properties, test);
				}
				appModules.Panorama.INVContractAction.acceptAlert(driver,  properties);

				action = "Search or Add Contract [Add Contract]";
				appModules.Panorama.INVContractAction.NavigateAddContract(driver,  properties, test);

				action = "Contract Details [Verify Page]";
				appModules.Panorama.INVContractAction.ValidateINV_ContractDetailsPG(driver,  properties, test);

			}

			//if (test.getStatus() != Status.PASS) {
				result = test.getStatus().toString(); //"Fail";
			//}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.Panorama.INVContractAction.acceptAlert(driver, properties);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;

	}

	public String SearchViewCreateProgramTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Program - Navigate]";
			appModules.Panorama.INVProgramAction.NavigateProgram(driver,  properties, test);

			action = "Program Search [Verify Page]";
			appModules.Panorama.INVProgramAction.ValidateINV_ProgramSearchPg(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Program Search [Search]";
				appModules.Panorama.INVProgramAction.NavigateSearch(driver,  properties, test);

				action = "Program Search [Select Program]";
				appModules.Panorama.INVProgramAction.SelectResultsFistRow(driver,  properties, test);

				if (test.getStatus() == Status.PASS) {
					action = "Program Search [Update Program]";
					appModules.Panorama.INVProgramAction.NavigateUpdateProgram(driver,  properties, test);

					action = "Maintain Program [Verify Page]";
					appModules.Panorama.INVProgramAction.ValidateINV_ProgramMaintainPg(driver,  properties, test);

					if (test.getStatus() == Status.PASS) {
						action = "Maintain Program [Cancell]";
						appModules.Panorama.INVProgramAction.NavigateMaintainProgramCancell(driver,  properties, test);

						appModules.Panorama.INVProgramAction.acceptAlert(driver, properties);

						action = "Program Search [Create Program]";
						appModules.Panorama.INVProgramAction.NavigateCreateProgram(driver,  properties, test);

						action = "Maintain Program [Verify Page]";
						appModules.Panorama.INVProgramAction.ValidateINV_ProgramMaintainPg(driver,  properties, test);
					}
				}

			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.Panorama.INVContractAction.acceptAlert(driver, properties);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;

	}

	public String SearchViewCreateOrderSetsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Order Set - Navigate]";
			appModules.Panorama.INVOrderSetAction.NavigateOrderSet(driver,  properties, test);

			action = "Order Set Search [Verify Page]";
			appModules.Panorama.INVOrderSetAction.ValidateINV_OrderSetSearchPg(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Order Set Search [Search]";
				appModules.Panorama.INVOrderSetAction.NavigateSearch(driver,  properties, test);

				// Thread.sleep(Properties.waitLong);

				action = "Order Set Search [Select Order Set]";
				appModules.Panorama.INVOrderSetAction.SelectResultsFistRow(driver,  properties, test);

				Thread.sleep(properties.waitLong);

				if (test.getStatus() == Status.PASS) {
					action = "Order Set Search [Update Order Set]";
					appModules.Panorama.INVOrderSetAction.NavigateUpdateOrderSet(driver,  properties, test);

					action = "Order Set Details [Verify Page]";
					appModules.Panorama.INVOrderSetAction.ValidateINV_OrderSetDetailsPg(driver,  properties, test);

					if (test.getStatus() == Status.PASS) {
						action = "Order Set Details [Cancell]";
						appModules.Panorama.INVOrderSetAction.NavigateOrderSetDetailsCancell(driver,  properties, test);

						appModules.Panorama.INVOrderSetAction.acceptAlert(driver, properties);

						action = "Order Set Search [Create Order Set]";
						appModules.Panorama.INVOrderSetAction.NavigateCreateOrderSet(driver,  properties, test);

						action = "Order Set Details [Verify Page]";
						appModules.Panorama.INVOrderSetAction.ValidateINV_OrderSetDetailsPg(driver,  properties, test);
					}
				}

			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.Panorama.INVOrderSetAction.acceptAlert(driver, properties);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;

	}

	public String SearchViewCreateSPRTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Supplier Purchase Requisitions - Navigate]";
			appModules.Panorama.INVSPRAction.NavigateSupplierPurchaseRequisitions(driver,  properties, test);

			action = "Search or Add Supplier Purchase Requisition [Verify Page]";
			appModules.Panorama.INVSPRAction.ValidateINV_SPRSearchPg(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Search or Add Supplier Purchase Requisition [Search]";
				appModules.Panorama.INVSPRAction.NavigateSearch(driver,  properties, test);

				action = "Search or Add Supplier Purchase Requisition [Select SPR]";
				appModules.Panorama.INVSPRAction.SelectResultsFistRow(driver,  properties, test);

				if (test.getStatus() == Status.PASS) {
					action = "Search or Add Supplier Purchase Requisition [Update SPR]";
					appModules.Panorama.INVSPRAction.NavigateUpdateSPR(driver,  properties, test);

					action = "Supplier Purchase Requisition [Verify Page]";
					appModules.Panorama.INVSPRAction.ValidateINV_SPRDetailsPg(driver,  properties, test);

					if (test.getStatus() == Status.PASS) {
						action = "Supplier Purchase Requisition [Cancell]";
						appModules.Panorama.INVSPRAction.NavigateSPRCancell(driver,  properties, test);

						appModules.Panorama.INVSPRAction.acceptAlert(driver, properties);

						action = "Search or Add Supplier Purchase Requisition [Create New SPR]";
						appModules.Panorama.INVSPRAction.NavigateCreateNewSPR(driver,  properties, test);

						action = "Supplier Purchase Requisition [Verify Page]";
						appModules.Panorama.INVSPRAction.ValidateINV_SPRDetailsPg(driver,  properties, test);

						action = "Supplier Purchase Requisition [Cancell]";
						appModules.Panorama.INVSPRAction.NavigateSPRCancell(driver,  properties, test);
					}
				}

			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.Panorama.INVSPRAction.acceptAlert(driver, properties);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;

	}

	public String SearchViewCreatePDRTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Manage PDRs - Navigate]";
			appModules.Panorama.INVPDRAction.NavigateManagePDRs(driver,  properties, test);

			action = "Product Delivery Request (PDR) Search [Verify Page]";
			appModules.Panorama.INVPDRAction.ValidateINV_PDRSearchPg(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Product Delivery Request (PDR) Search [Search]";
				appModules.Panorama.INVPDRAction.NavigateSearch(driver,  properties, test);

				if (!appModules.Panorama.INVPDRAction.VerifyPDRFound(driver,  properties, test)) {
					appModules.Panorama.INVPDRAction.SelectStatus(driver,  properties, test, "Cancelled");
					appModules.Panorama.INVPDRAction.NavigateSearch(driver,  properties, test);
				}

				if (appModules.Panorama.INVPDRAction.VerifyPDRFound(driver,  properties, test)) {
					action = "Product Delivery Request (PDR) Search [Select PDR]";
					appModules.Panorama.INVPDRAction.SelectResultsFistRow(driver,  properties, test);

					if (test.getStatus() == Status.PASS) {
						action = "Edit PDR [Verify Page]";
						appModules.Panorama.INVPDRAction.ValidateINV_PDRCreateNewPg(driver,  properties, test);

						action = "Edit PDR [Cancell]";
						appModules.Panorama.INVPDRAction.NavigateNewEditPDRCancell(driver,  properties, test);

						appModules.Panorama.INVPDRAction.acceptAlert(driver,  properties);
					}
				} else {
					test.warning(action + " - No Results or too many results");
				}

				action = "Product Delivery Request (PDR) Search [Create New PDR]";
				appModules.Panorama.INVPDRAction.NavigateCreateNewPDR(driver,  properties, test);

				action = "Create New PDR [Verify Page]";
				appModules.Panorama.INVPDRAction.ValidateINV_PDRCreateNewPg(driver,  properties, test);

				action = "Create New PDR [Cancell]";
				appModules.Panorama.INVPDRAction.NavigateNewEditPDRCancell(driver,  properties, test);

			}

			// if (test.getStatus() != Status.PASS) {
			// result = "Fail";
			// }
			result = test.getStatus().toString();

		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.Panorama.INVPDRAction.acceptAlert(driver, properties);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;

	}

	public String SearchReceivePDRTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Receive PDRs - Navigate]";
			appModules.Panorama.INVPDRAction.NavigateReceiveProduct(driver,  properties, test);

			action = "Product Delivery Request (PDR) Search [Verify Page]";
			appModules.Panorama.INVPDRAction.ValidateINV_PDRSearchReceivePg(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Product Delivery Request (PDR) Search [Select OverrideHPSecurity]";
				appModules.Panorama.INVPDRAction.SelectOverrideHPSecurity(driver,  properties, test, true);

				action = "Product Delivery Request (PDR) Search [Search - Pending Receipt]";
				appModules.Panorama.INVPDRAction.SelectStatus(driver,  properties, test, "Pending Receipt");

				action = "Product Delivery Request (PDR) Search [Search]";
				appModules.Panorama.INVPDRAction.NavigateSearchForReceive(driver,  properties, test);

				if (!appModules.Panorama.INVPDRAction.VerifyPDRFound(driver,  properties, test)) {
					action = "Product Delivery Request (PDR) Search [Deselect OverrideHPSecurity]";
					appModules.Panorama.INVPDRAction.SelectOverrideHPSecurity(driver,  properties, test, false);

					action = "Product Delivery Request (PDR) Search [Search - Pending Receipt]";
					appModules.Panorama.INVPDRAction.SelectStatus(driver,  properties, test, "Received");

					action = "Product Delivery Request (PDR) Search [Search]";
					appModules.Panorama.INVPDRAction.NavigateSearchForReceive(driver,  properties, test);
				}

				action = "Product Delivery Request (PDR) Search [Select PDR]";
				appModules.Panorama.INVPDRAction.SelectResultsFistRow(driver,  properties, test);

				if (test.getStatus() == Status.PASS) {
					action = "Receive Product [Verify Page]";
					appModules.Panorama.INVPDRAction.ValidateINV_PDRReceiveProdPg(driver,  properties, test);

				}

			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.Panorama.INVPDRAction.acceptAlert(driver, properties);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;

	}

	public String MoveInvTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Move Inventory - Navigate]";
			appModules.Panorama.INVMoveInventoryAction.NavigateMoveInventory(driver,  properties, test);

			action = "Move Inventory Items within a Holding Point [Verify Page]";
			appModules.Panorama.INVMoveInventoryAction.ValidateINV_MoveInventoryPg(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "Move Inventory Items within a Holding Point [Search]";
				appModules.Panorama.INVMoveInventoryAction.NavigateSearch(driver,  properties, test);

				if (!appModules.Panorama.INVMoveInventoryAction.ValidatePresentResultsFistRow(driver,  properties, test)) {
					Thread.sleep(properties.waitLong);
					action = "Move Inventory Items within a Holding Point [HPSearch - Navigate]";
					appModules.Panorama.INVMoveInventoryAction.NavigateHPSearch(driver,  properties, test);
					appModules.Panorama.INVHPPAction.AddHoldingPoint(driver,  properties, test,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "");
					// action = "Inventory Adjustments and Reconciliation [ HP - Verify]";
					// appModules.Panorama.INVMoveInventoryAction.VerifyHPTextBox(driver, test, "");

					action = "Move Inventory Items within a Holding Point [Search]";
					appModules.Panorama.INVMoveInventoryAction.NavigateSearch(driver,  properties, test);
				}

				if (!appModules.Panorama.INVMoveInventoryAction.ValidatePresentResultsFistRow(driver,  properties, test)) {
					action = "Move Inventory Items within a Holding Point [HPSearch - Navigate]";
					appModules.Panorama.INVMoveInventoryAction.FillHPLTextBox(driver,  properties, test,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));

					action = "Move Inventory Items within a Holding Point [Search]";
					appModules.Panorama.INVMoveInventoryAction.NavigateSearch(driver,  properties, test);
				}

				if (!appModules.Panorama.INVMoveInventoryAction.ValidatePresentResultsFistRow(driver,  properties, test)) {
					action = "Move Inventory Items within a Holding Point [Search Catalogue]";
					appModules.Panorama.INVMoveInventoryAction.NavigateCatalogueSearch(driver,  properties, test);

					action = "Catalogue Item Search [Add CI]";
					appModules.Panorama.INV_CatalogueItemAction.AddCI(driver,  properties, test, "", "");

					action = "Move Inventory Items within a Holding Point [Search]";
					appModules.Panorama.INVMoveInventoryAction.NavigateSearch(driver,  properties, test);
				}

				if (appModules.Panorama.INVMoveInventoryAction.ValidatePresentResultsFistRow(driver,  properties, test)) {

					action = "Move Inventory Items within a Holding Point [Navigate Transaction ID]";
					appModules.Panorama.INVMoveInventoryAction.NavigateResultsFistRow(driver,  properties, test);

					if (test.getStatus() == Status.PASS) {
						action = "Product Inventory and Original Location [Verify Page]";
						appModules.Panorama.INVMoveInventoryAction.ValidateINV_MoveInvExistMovePg(driver,  properties, test);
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
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.Panorama.INVPDRAction.acceptAlert(driver, properties);
		}
		Util.printLog(test, action + " - " + result, 5, properties);
		return result;
	}
}
