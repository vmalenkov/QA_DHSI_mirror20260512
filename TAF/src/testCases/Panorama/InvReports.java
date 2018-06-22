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

public class InvReports extends BaseTestCase {

	public String RO0010_ProductLotExpiryReportTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver, test);

			action = "RO0010 [Navigate]";
			appModules.Panorama.INV_RO0010Action.NavigateFilterPage(driver, test);

			action = "RO0010 [Validate Filter Page]";
			appModules.Panorama.INV_RO0010Action.ValidateINV_ReportFilterPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "RO0010 [Select HPC By Ind]";
				appModules.Panorama.INV_RO0010Action.Select_HPC(driver, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));

				action = "RO0010 [Select HPLType]";
				appModules.Panorama.INV_RO0010Action.Select_HPLType(driver, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));

				action = "RO0010 [Select All AvailableLotStatuses]";
				appModules.Panorama.INV_RO0010Action.SelectAll_AvailableLotStatus(driver, test);
				Thread.sleep(Properties.waitLong);
				action = "RO0010 [Select HPLType]";
				appModules.Panorama.INV_RO0010Action.Select_MonthstoExpiry(driver, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4));

				if (test.getStatus() == Status.PASS) {
					action = "RO0010 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "binary"; // , pdf
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0010");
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
	
	public String RO0020_OGPMSSOrderStatusReportTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver, test);

			action = "RO0020 [Navigate]";
			appModules.Panorama.INV_RO0020Action.NavigateFilterPage(driver, test);

			action = "RO0020 [Validate Filter Page]";
			appModules.Panorama.INV_RO0020Action.ValidateINV_ReportFilterPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "RO0020 [Select Drill Down Order Details]";
				appModules.Panorama.INV_RO0020Action.Select_DrillDownOrderDetailsList(driver, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));

				if (test.getStatus() == Status.PASS) {
					action = "RO0020 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0020");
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
	
	public String RO0030_CommodityMovementReportTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver, test);

			action = "RO0030 [Navigate]";
			appModules.Panorama.INV_RO0030Action.NavigateFilterPage(driver, test);

			action = "RO0030 [Validate Filter Page]";
			appModules.Panorama.INV_RO0030Action.ValidateINV_ReportFilterPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "RO0030 [Enter Start Date]";
				appModules.Panorama.INV_RO0030Action.Enter_StartDate(driver, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5));
				
				action = "RO0030 [Enter End Date]";
				appModules.Panorama.INV_RO0030Action.Enter_EndDate(driver, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3),ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6));
				
				action = "RO0030 [Select HP]";
				appModules.Panorama.INV_RO0030Action.Select_HP(driver, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4));
				
				action = "RO0030 [Select All Available CI Category]";
				appModules.Panorama.INV_RO0030Action.SelectAll_AvailableCICategory(driver, test);
				Thread.sleep(Properties.waitLong);
				action = "RO0030 [Select All Available Prod Alt ID]";
				appModules.Panorama.INV_RO0030Action.SelectAll_AvailableProdAltID(driver, test);

				if (test.getStatus() == Status.PASS) {
					action = "RO0030 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "binary"; // , pdf, binary
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0030");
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
	
	public String RO0040_BackorderedReportTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver, test);

			action = "RO0040 [Navigate]";
			appModules.Panorama.INV_RO0040Action.NavigateFilterPage(driver, test);

			action = "RO0040 [Validate Filter Page]";
			appModules.Panorama.INV_RO0040Action.ValidateINV_ReportFilterPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "RO0040 [Select All Available CI]";
				appModules.Panorama.INV_RO0040Action.SelectAll_AvailableCI(driver, test);			
				
				action = "RO0040 [Select DrillDownOrderDetails]";
				appModules.Panorama.INV_RO0040Action.Select_DrillDownOrderDetails(driver, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				//Thread.sleep(Properties.waitLong);
				
				action = "RO0040 [Select HP Type]";
				appModules.Panorama.INV_RO0040Action.Select_HPType(driver, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
				
				Thread.sleep(Properties.waitLong);
				
				action = "RO0040 [Select ReplenishmentSource]";
				appModules.Panorama.INV_RO0040Action.Select_ReplenishmentSource(driver, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4));

				if (test.getStatus() == Status.PASS) {
					action = "RO0040 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0040");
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
	
	public String RO0050_InventoryStatusReportTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver, test);

			action = "RO0050 [Navigate]";
			appModules.Panorama.INV_RO0050Action.NavigateFilterPage(driver, test);

			action = "RO0050 [Validate Filter Page]";
			appModules.Panorama.INV_RO0050Action.ValidateINV_ReportFilterPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "RO0050 [Select All Available CI]";
				appModules.Panorama.INV_RO0050Action.SelectAll_AvailableCI(driver, test);			
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0050 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0050");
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
	
	public String RO0060_InventoryLocationReportTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver, test);

			action = "RO0060 [Navigate]";
			appModules.Panorama.INV_RO0060Action.NavigateFilterPage(driver, test);

			action = "RO0060 [Validate Filter Page]";
			appModules.Panorama.INV_RO0060Action.ValidateINV_ReportFilterPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "RO0060 [Select All Available SDL]";
				appModules.Panorama.INV_RO0060Action.SelectAll_AvailableSDL(driver, test);			
				Thread.sleep(Properties.waitLong);
				action = "RO0060 [Select All Available HP]";
				appModules.Panorama.INV_RO0060Action.SelectAll_AvailableHP(driver, test);
				Thread.sleep(Properties.waitLong);
				action = "RO0060 [Select Run By]";
				appModules.Panorama.INV_RO0060Action.Select_RunBy(driver, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0060 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0060");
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
	
	public String RO0070_ReturnsManifestReportTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver, test);

			action = "RO0070 [Navigate]";
			appModules.Panorama.INV_RO0070Action.NavigateFilterPage(driver, test);

			action = "RO0070 [Validate Filter Page]";
			appModules.Panorama.INV_RO0070Action.ValidateINV_ReportFilterPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "RO0070 [Select All Available SDL]";
				appModules.Panorama.INV_RO0070Action.Select_ReturnToHP(driver, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));			
				//Thread.sleep(Properties.waitLong);
				action = "RO0070 [Select All Available HP]";
				appModules.Panorama.INV_RO0070Action.Select_AllDeliveryZones(driver, test);
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0070 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0070");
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
	
	public String RO0090_NewOrdersbyHoldingPointCodeReportTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver, test);
			Thread.sleep(Properties.waitLong);
			
			action = "RO0090 [Navigate]";
			appModules.Panorama.INV_RO0090Action.NavigateFilterPage(driver, test);
						
			action = "RO0090 [Validate Filter Page]";
			appModules.Panorama.INV_RO0090Action.ValidateINV_ReportFilterPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "RO0090 [Select GroupBy]";
				appModules.Panorama.INV_RO0090Action.Select_GroupBy(driver, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));			
				//Thread.sleep(Properties.waitLong);
				action = "RO0090 [Select All Available HP]";
				appModules.Panorama.INV_RO0090Action.Select_ReplenishmentSource(driver, test,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0090 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "binary"; // , pdf, binary
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0090");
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
	
	public String RO0100_CataloguePriceListReportTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver, test);
			Thread.sleep(Properties.waitLong);
			
			action = "RO0100 [Navigate]";
			appModules.Panorama.INV_RO0100Action.NavigateFilterPage(driver, test);
						
			action = "RO0100 [Validate Filter Page]";
			appModules.Panorama.INV_RO0100Action.ValidateINV_ReportFilterPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "RO0100 [Select GroupBy]";
				appModules.Panorama.INV_RO0100Action.SelectAll_AvailableCI(driver, test);			
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0100 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "excel"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0100");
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
	
	public String RO0120_LowStockReportTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver, test);
			Thread.sleep(Properties.waitLong);
			
			action = "RO0120 [Navigate]";
			appModules.Panorama.INV_RO0120Action.NavigateFilterPage(driver, test);
						
			action = "RO0120 [Validate Filter Page]";
			appModules.Panorama.INV_RO0120Action.ValidateINV_ReportFilterPg(driver, test);

			if (test.getStatus() == Status.PASS) {
				action = "RO0120 [Select All Catalogue Category]";
				appModules.Panorama.INV_RO0120Action.SelectAll_AvailableCatalogueCategory(driver, test);			
				
				action = "RO0120 [Select HPCode]";
				appModules.Panorama.INV_RO0120Action.Select_HPCode(driver, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0120 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "excel"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0120");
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
	
	public String RO0150_ContainerPackingSlipReportTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver, test);
			Thread.sleep(Properties.waitLong);
			
			action = "RO0150 [Navigate]";
			appModules.Panorama.INV_RO0150Action.NavigateFilterPage(driver, test);
						
			action = "RO0150 [Validate Filter Page]";
			appModules.Panorama.INV_RO0150Action.ValidateINV_ReportFilterPg(driver, test);
			
			action = "RO0150 [Select ReqType]";
			appModules.Panorama.INV_RO0150Action.Select_ReqType(driver, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
			//Thread.sleep(Properties.waitLong);
			//action = "RO0150 [Select All Available DeliveryZone]";
			//appModules.Panorama.INV_RO0150Action.SelectAll_AvailableDeliveryZone(driver, test);
			//Thread.sleep(Properties.waitLong);
			//action = "RO0150 [Select All Available Req ID]";
			//appModules.Panorama.INV_RO0150Action.SelectAll_AvailableReqID(driver, test);

			if (test.getStatus() == Status.PASS) {
				if (test.getStatus() == Status.PASS) {
					action = "RO0150 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0150");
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
	
	public String RO0155_ProductsWithZeroWeightReportTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver, test);
			Thread.sleep(Properties.waitLong);
			
			action = "RO0155 [Navigate]";
			appModules.Panorama.INV_RO0155Action.NavigateFilterPage(driver, test);
						
			action = "RO0155 [Validate Filter Page]";
			appModules.Panorama.INV_RO0155Action.ValidateINV_ReportFilterPg(driver, test);
			
			if (test.getStatus() == Status.PASS) {
				if (test.getStatus() == Status.PASS) {
					action = "RO0155 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0155");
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
	
	public String RO0158_ReturnMonitoringReportTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver, test);
			Thread.sleep(Properties.waitLong);
			
			action = "RO0158 [Navigate]";
			appModules.Panorama.INV_RO0158Action.NavigateFilterPage(driver, test);
						
			action = "RO0158 [Validate Filter Page]";
			appModules.Panorama.INV_RO0158Action.ValidateINV_ReportFilterPg(driver, test);
			
			action = "RO0158 [Select DrilldownLevel]";
			appModules.Panorama.INV_RO0158Action.Select_DrilldownLevel(driver, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
			
			action = "RO0158 [Select DrilldownLevel]";
			appModules.Panorama.INV_RO0158Action.Select_ReturnToHP(driver, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
			
			action = "RO0158 [Enter Start Date]";
			appModules.Panorama.INV_RO0158Action.Enter_StartDateTextBox(driver, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4));
			Thread.sleep(Properties.waitImplicit);
			action = "RO0158 [Enter End Date]";
			appModules.Panorama.INV_RO0158Action.Enter_EndDateTextBox(driver, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5));
			
			if (test.getStatus() == Status.PASS) {
				if (test.getStatus() == Status.PASS) {
					action = "RO0158 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "excel"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0158");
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
}
