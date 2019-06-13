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

	public String RO0010_ProductLotExpiryReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver, properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver, properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver, properties, test);

			action = "RO0010 [Navigate]";
			appModules.Panorama.INV_RO0010Action.NavigateFilterPage(driver, properties, test);

			action = "RO0010 [Validate Filter Page]";
			appModules.Panorama.INV_RO0010Action.ValidateINV_ReportFilterPg(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "RO0010 [Select HPC By Ind]";
				appModules.Panorama.INV_RO0010Action.Select_HPC(driver, properties, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));

				action = "RO0010 [Select HPLType]";
				appModules.Panorama.INV_RO0010Action.Select_HPLType(driver, properties, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));

				action = "RO0010 [Select All AvailableLotStatuses]";
				appModules.Panorama.INV_RO0010Action.SelectAll_AvailableLotStatus(driver, properties, test);
				//Thread.sleep(properties.waitLong);
				
				action = "RO0010 [Select Months To Expiry]";
				appModules.Panorama.INV_RO0010Action.Select_MonthstoExpiry(driver, properties, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4));

				if (test.getStatus() == Status.PASS) {
					action = "RO0010 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "excel"; // , pdf
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver, properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0010");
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
	
	public String RO0020_OGPMSSOrderStatusReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver, properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver, properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver, properties, test);

			action = "RO0020 [Navigate]";
			appModules.Panorama.INV_RO0020Action.NavigateFilterPage(driver, properties, test);

			action = "RO0020 [Validate Filter Page]";
			appModules.Panorama.INV_RO0020Action.ValidateINV_ReportFilterPg(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "RO0020 [Select Drill Down Order Details]";
				appModules.Panorama.INV_RO0020Action.Select_DrillDownOrderDetailsList(driver, properties, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));

				if (test.getStatus() == Status.PASS) {
					action = "RO0020 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver, properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0020");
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
	
	public String RO0030_CommodityMovementReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver, properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver, properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver, properties, test);

			action = "RO0030 [Navigate]";
			appModules.Panorama.INV_RO0030Action.NavigateFilterPage(driver, properties, test);

			action = "RO0030 [Validate Filter Page]";
			appModules.Panorama.INV_RO0030Action.ValidateINV_ReportFilterPg(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "RO0030 [Enter Start Date]";
				appModules.Panorama.INV_RO0030Action.Enter_StartDate(driver, properties, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5));
				
				action = "RO0030 [Enter End Date]";
				appModules.Panorama.INV_RO0030Action.Enter_EndDate(driver, properties, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3),ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6));
				
				action = "RO0030 [Select HP]";
				appModules.Panorama.INV_RO0030Action.Select_HP(driver, properties, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4));
				
				action = "RO0030 [Select All Available CI Category]";
				appModules.Panorama.INV_RO0030Action.SelectAll_AvailableCICategory(driver, properties, test);
				//Thread.sleep(properties.waitLong);
				action = "RO0030 [Select All Available Prod Alt ID]";
				appModules.Panorama.INV_RO0030Action.SelectAll_AvailableProdAltID(driver, properties, test);

				if (test.getStatus() == Status.PASS) {
					action = "RO0030 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "excel"; // , pdf, binary
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver, properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0030");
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
	
	public String RO0040_BackorderedReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver, properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver, properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver, properties, test);

			action = "RO0040 [Navigate]";
			appModules.Panorama.INV_RO0040Action.NavigateFilterPage(driver, properties, test);

			action = "RO0040 [Validate Filter Page]";
			appModules.Panorama.INV_RO0040Action.ValidateINV_ReportFilterPg(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "RO0040 [Select All Available CI]";
				appModules.Panorama.INV_RO0040Action.SelectAll_AvailableCI(driver, properties, test);			
				
				Thread.sleep(properties.waitLong);
				
				action = "RO0040 [Select DrillDownOrderDetails]";
				appModules.Panorama.INV_RO0040Action.Select_DrillDownOrderDetails(driver, properties, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				Thread.sleep(properties.waitLong);
				
				action = "RO0040 [Select HP Type]";
				appModules.Panorama.INV_RO0040Action.Select_HPType(driver, properties, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
				
				Thread.sleep(properties.waitLong);
				
				action = "RO0040 [Select ReplenishmentSource]";
				appModules.Panorama.INV_RO0040Action.Select_ReplenishmentSource(driver, properties, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4));

				if (test.getStatus() == Status.PASS) {
					Thread.sleep(properties.waitLong);
					action = "RO0040 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver, properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0040");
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
	
	public String RO0050_InventoryStatusReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver, properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver, properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver, properties, test);

			action = "RO0050 [Navigate]";
			appModules.Panorama.INV_RO0050Action.NavigateFilterPage(driver, properties, test);

			action = "RO0050 [Validate Filter Page]";
			appModules.Panorama.INV_RO0050Action.ValidateINV_ReportFilterPg(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "RO0050 [Select All Available CI]";
				appModules.Panorama.INV_RO0050Action.SelectAll_AvailableCI(driver, properties, test);			
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0050 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver, properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0050");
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
	
	public String RO0060_InventoryLocationReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver, properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);

			action = "RO0060 [Navigate]";
			appModules.Panorama.INV_RO0060Action.NavigateFilterPage(driver,  properties, test);

			action = "RO0060 [Validate Filter Page]";
			appModules.Panorama.INV_RO0060Action.ValidateINV_ReportFilterPg(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "RO0060 [Select All Available SDL]";
				appModules.Panorama.INV_RO0060Action.SelectAll_AvailableSDL(driver,  properties, test);			
				//Thread.sleep(properties.waitLong);
				action = "RO0060 [Select All Available HP]";
				appModules.Panorama.INV_RO0060Action.SelectAll_AvailableHP(driver,  properties, test);
				//Thread.sleep(properties.waitLong);
				action = "RO0060 [Select Run By]";
				appModules.Panorama.INV_RO0060Action.Select_RunBy(driver,  properties, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0060 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0060");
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
	
	public String RO0070_ReturnsManifestReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver, properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver, properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver, properties, test);

			action = "RO0070 [Navigate]";
			appModules.Panorama.INV_RO0070Action.NavigateFilterPage(driver, properties, test);

			action = "RO0070 [Validate Filter Page]";
			appModules.Panorama.INV_RO0070Action.ValidateINV_ReportFilterPg(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "RO0070 [Select All Available SDL]";
				appModules.Panorama.INV_RO0070Action.Select_ReturnToHP(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));			
				//Thread.sleep(properties.waitLong);
				action = "RO0070 [Select All Available HP]";
				appModules.Panorama.INV_RO0070Action.Select_AllDeliveryZones(driver, properties, test);
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0070 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver, properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0070");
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
	
	public String RO0090_NewOrdersbyHoldingPointCodeReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver, properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver, properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver, properties, test);
			Thread.sleep(properties.waitLong);
			
			action = "RO0090 [Navigate]";
			appModules.Panorama.INV_RO0090Action.NavigateFilterPage(driver, properties, test);
						
			action = "RO0090 [Validate Filter Page]";
			appModules.Panorama.INV_RO0090Action.ValidateINV_ReportFilterPg(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "RO0090 [Select GroupBy]";
				appModules.Panorama.INV_RO0090Action.Select_GroupBy(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));			
				//Thread.sleep(properties.waitLong);
				action = "RO0090 [Select All Available HP]";
				appModules.Panorama.INV_RO0090Action.Select_ReplenishmentSource(driver, properties, test,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0090 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "excel"; // , pdf, binary, 
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver, properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0090");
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
	
	public String RO0100_CataloguePriceListReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			Thread.sleep(properties.waitLong);
			
			action = "RO0100 [Navigate]";
			appModules.Panorama.INV_RO0100Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0100 [Validate Filter Page]";
			appModules.Panorama.INV_RO0100Action.ValidateINV_ReportFilterPg(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "RO0100 [Select GroupBy]";
				appModules.Panorama.INV_RO0100Action.SelectAll_AvailableCI(driver,  properties, test);			
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0100 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "excel"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0100");
				}
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;

	}
	
	public String RO0120_LowStockReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			Thread.sleep(properties.waitLong);
			
			action = "RO0120 [Navigate]";
			appModules.Panorama.INV_RO0120Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0120 [Validate Filter Page]";
			appModules.Panorama.INV_RO0120Action.ValidateINV_ReportFilterPg(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {
				//action = "RO0120 [Select All Catalogue Category]";
				//appModules.Panorama.INV_RO0120Action.SelectAll_AvailableCatalogueCategory(driver,  properties, test);
				action = "RO0120 [Select Catalogue Category]";
				appModules.Panorama.INV_RO0120Action.Select_AvailableCatalogueCategory(driver,  properties, test,"NA");
				
				//Thread.sleep(properties.waitLong);
				action = "RO0120 [Select HPCode]";
				appModules.Panorama.INV_RO0120Action.Select_HPCode(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				//Thread.sleep(properties.waitLong);
				if (test.getStatus() == Status.PASS) {
					action = "RO0120 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "excel"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0120");
				}
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;

	}
	
	public String RO0150_ContainerPackingSlipReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0150 [Navigate]";
			appModules.Panorama.INV_RO0150Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0150 [Validate Filter Page]";
			appModules.Panorama.INV_RO0150Action.ValidateINV_ReportFilterPg(driver,  properties, test);
			
			action = "RO0150 [Select ReqType]";
			appModules.Panorama.INV_RO0150Action.Select_ReqType(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
			
			Thread.sleep(properties.waitImplicit);
			
			//action = "RO0150 [Select All Available DeliveryZone]";
			//appModules.Panorama.INV_RO0150Action.SelectAll_AvailableDeliveryZone(driver,  properties, test);
			action = "RO0150 [Select Available DeliveryZone]";
			appModules.Panorama.INV_RO0150Action.Select_AvailableDeliveryZone(driver,  properties, test,"NA");
			
			Thread.sleep(properties.waitImplicit);
			
			//action = "RO0150 [Select All Available Req ID]";
			//appModules.Panorama.INV_RO0150Action.SelectAll_AvailableReqID(driver, properties, test);
			action = "RO0150 [Select Available Req ID]";
			appModules.Panorama.INV_RO0150Action.Select_AvailableReqID(driver, properties, test,"NA");
			
			Thread.sleep(properties.waitImplicit);
			
			if (test.getStatus() == Status.PASS) {
				if (test.getStatus() == Status.PASS) {
					action = "RO0150 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0150");
				}
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;

	}
	
	public String RO0155_ProductsWithZeroWeightReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0155 [Navigate]";
			appModules.Panorama.INV_RO0155Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0155 [Validate Filter Page]";
			appModules.Panorama.INV_RO0155Action.ValidateINV_ReportFilterPg(driver,  properties, test);
			
			if (test.getStatus() == Status.PASS) {
				if (test.getStatus() == Status.PASS) {
					action = "RO0155 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0155");
				}
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;

	}
	
	public String RO0158_ReturnMonitoringReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0158 [Navigate]";
			appModules.Panorama.INV_RO0158Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0158 [Validate Filter Page]";
			appModules.Panorama.INV_RO0158Action.ValidateINV_ReportFilterPg(driver,  properties, test);
			
			action = "RO0158 [Select DrilldownLevel]";
			appModules.Panorama.INV_RO0158Action.Select_DrilldownLevel(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
			
			action = "RO0158 [Select DrilldownLevel]";
			appModules.Panorama.INV_RO0158Action.Select_ReturnToHP(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
			
			action = "RO0158 [Enter Start Date]";
			appModules.Panorama.INV_RO0158Action.Enter_StartDateTextBox(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4));
			//Thread.sleep(properties.waitLong);
			action = "RO0158 [Enter End Date]";
			appModules.Panorama.INV_RO0158Action.Enter_EndDateTextBox(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5));
			
			if (test.getStatus() == Status.PASS) {
				if (test.getStatus() == Status.PASS) {
					action = "RO0158 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "excel"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0158");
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
	
	public String RO0160_ShippingLabelsReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0160 [Navigate]";
			appModules.Panorama.INV_RO0160Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0160 [Validate Filter Page]";
			appModules.Panorama.INV_RO0160Action.ValidateINV_ReportFilterPg(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {
				
				action = "RO0160 [Select ReqType]";

				appModules.Panorama.INV_RO0160Action.Select_ReqType(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				Thread.sleep(properties.waitImplicit);
				action = "RO0160 [Select ReqStatus]";
				appModules.Panorama.INV_RO0160Action.Select_ReqStatus(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
				Thread.sleep(properties.waitImplicit);

				//action = "RO0160 [Select All Requisition IDs]";
				//appModules.Panorama.INV_RO0160Action.SelectAll_AvailableReqID(driver,  properties, test);
				action = "RO0160 [Select Requisition IDs]";
				appModules.Panorama.INV_RO0160Action.Select_AvailableReqID(driver,  properties, test,"NA");
				
				Thread.sleep(properties.waitImplicit);
				//Thread.sleep(properties.waitLong);
				action = "RO0160 [Enter Number of Labels]";
				appModules.Panorama.INV_RO0160Action.Enter_NumberOfLabels(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4));
				
				//Troubleshooting NumberOfLabelsToPrint TextBox deleting the entered input
				
				
				if (test.getStatus() == Status.PASS) {
					Thread.sleep(properties.waitImplicit);
					action = "RO0160 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0160");
				}
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}

		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;

	}
	
	public String RO0180_NetConsumptionAndForecastReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0180 [Navigate]";
			appModules.Panorama.INV_RO0180Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0180 [Validate Filter Page]";
			appModules.Panorama.INV_RO0180Action.ValidateINV_ReportFilterPg(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "RO0180 [Select Start]";
				appModules.Panorama.INV_RO0180Action.Select_Start(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				//Thread.sleep(properties.waitLong);
				
				action = "RO0180 [Select End]";
				appModules.Panorama.INV_RO0180Action.Select_End(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
				
				Thread.sleep(properties.waitShort);
				
				action = "RO0180 [Select Report UOM]";
				appModules.Panorama.INV_RO0180Action.Select_ReportUOM(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4));

				action = "RO0180 [Select Catalogue Category]";
				appModules.Panorama.INV_RO0180Action.Select_CatalogueCategory(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5));

				//Thread.sleep(properties.waitLong);
				
				action = "RO0180 [Select Agent]";
				appModules.Panorama.INV_RO0180Action.Select_Agent(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6));
				
				//Thread.sleep(properties.waitImplicit);
				
				//action = "RO0180 [Select All Available Prod Alt ID]";
				//appModules.Panorama.INV_RO0180Action.SelectAll_AvailableProdAltID(driver,  properties, test);
				action = "RO0180 [Select Available Prod Alt ID]";
				appModules.Panorama.INV_RO0180Action.Select_AvailableProdAltID(driver,  properties, test,"NA");
				Thread.sleep(properties.waitShort);
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0180 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "excel"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0180");
				}
			}
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;

	}
	
	public String RO0190_QuantityOnHandReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0190 [Navigate]";
			appModules.Panorama.INV_RO0190Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0190 [Validate Filter Page]";
			appModules.Panorama.INV_RO0190Action.ValidateINV_ReportFilterPg(driver,  properties, test);
			
			if (test.getStatus() == Status.PASS) {
				
				action = "RO0190 [Select Holding Point Type]";
				appModules.Panorama.INV_RO0190Action.Select_HPType(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				//Thread.sleep(properties.waitImplicit);
				
				action = "RO0190 [Select Holding Point Code & Name]";
				appModules.Panorama.INV_RO0190Action.Select_HPCodeName(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0190 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0190");
				}
			}
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5, properties );
		return result;

	}
	
	public String RO0200_OrderSetsDetailReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0200 [Navigate]";
			appModules.Panorama.INV_RO0200Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0200 [Validate Filter Page]";
			appModules.Panorama.INV_RO0200Action.ValidateINV_ReportFilterPg(driver,  properties, test);
			
			if (test.getStatus() == Status.PASS) {
				
				action = "RO0200 [Select Replenishment Source]";
				appModules.Panorama.INV_RO0200Action.Select_ReplenishmentSource(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				//Thread.sleep(properties.waitImplicit);
				
				action = "RO0200 [Select OSStatus]";
				appModules.Panorama.INV_RO0200Action.Select_OSStatus(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
				
				//Thread.sleep(properties.waitImplicit);
				
				action = "RO0200 [Select All Available OS]";
				appModules.Panorama.INV_RO0200Action.SelectAll_AvailableOS(driver,  properties, test);
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0200 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "excel"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0200");
				}
			}
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;
	}
	
	public String RO0210_RecallReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0210 [Navigate]";
			appModules.Panorama.INV_RO0210Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0210 [Validate Filter Page]";
			appModules.Panorama.INV_RO0210Action.ValidateINV_ReportFilterPg(driver,  properties, test);
			
			if (test.getStatus() == Status.PASS) {
				
				action = "RO0210 [Select Catalogue Category]";
				appModules.Panorama.INV_RO0210Action.Select_CatalogueCategory(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				//Thread.sleep(properties.waitLong);
				
				action = "RO0210 [Select Prod Alt ID]";
				appModules.Panorama.INV_RO0210Action.Select_ProdAltID(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
				
				//Thread.sleep(properties.waitImplicit);
				
				action = "RO0210 [Select Recall Lot Number]";
				appModules.Panorama.INV_RO0210Action.Select_RecallLotNum(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4));
				
				action = "RO0210 [Select HP]";
				appModules.Panorama.INV_RO0210Action.Select_HP(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5));

				if (test.getStatus() == Status.PASS) {
					action = "RO0210 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0210");
				}
			}
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;
	}
	
	public String RO0219_PHUForDisposalProductWastageReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0219 [Navigate]";
			appModules.Panorama.INV_RO0219Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0219 [Validate Filter Page]";
			appModules.Panorama.INV_RO0219Action.ValidateINV_ReportFilterPg(driver,  properties, test);
			
			if (test.getStatus() == Status.PASS) {
				
				action = "RO0219 [Enter Start Date]";
				appModules.Panorama.INV_RO0219Action.Enter_StartDate(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				action = "RO0219 [Enter End Date]";
				appModules.Panorama.INV_RO0219Action.Enter_EndDate(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
				
				Thread.sleep(properties.waitShort);
				
				action = "RO0219 [Select HP CodeName]";
				appModules.Panorama.INV_RO0219Action.Select_HPCodeName(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4));
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0219 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0219");
				}
			}
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;
	}
	
	public String RO0230_StockAdjustmentReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0230 [Navigate]";
			appModules.Panorama.INV_RO0230Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0230 [Validate Filter Page]";
			appModules.Panorama.INV_RO0230Action.ValidateINV_ReportFilterPg(driver,  properties, test);
			
			if (test.getStatus() == Status.PASS) {
				
				action = "RO0230 [Select HP Name]";
				appModules.Panorama.INV_RO0230Action.Select_HP(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				action = "RO0230 [Enter Start Date]";
				appModules.Panorama.INV_RO0230Action.Enter_StartDate(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
				
				action = "RO0230 [Enter End Date]";
				appModules.Panorama.INV_RO0230Action.Enter_EndDate(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4));
				
				action = "RO0230 [Select All Available Catalogue Category]";
				appModules.Panorama.INV_RO0230Action.SelectAll_AvailableCatalogueCategory(driver,  properties, test);
				
				//Thread.sleep(properties.waitImplicit);
				
				action = "RO0230 [Select All Available Alt Prod ID]";
				appModules.Panorama.INV_RO0230Action.SelectAll_AvailableProdAltID(driver,  properties, test);
				
				//Thread.sleep(properties.waitImplicit);
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0230 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0230");
				}
			}
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;
	}
	
	public String RO0260_PickSlipReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0260 [Navigate]";
			appModules.Panorama.INV_RO0260Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0260 [Validate Filter Page]";
			appModules.Panorama.INV_RO0260Action.ValidateINV_ReportFilterPg(driver,  properties, test);
			
			if (test.getStatus() == Status.PASS) {
				
				action = "RO0260 [Select Req Type]";
				appModules.Panorama.INV_RO0260Action.Select_ReqType(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0260 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0260");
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
	
	public String RO0290_AllVaccinesInventoryReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0290 [Navigate]";
			appModules.Panorama.INV_RO0290Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0290 [Validate Filter Page]";
			appModules.Panorama.INV_RO0290Action.ValidateINV_ReportFilterPg(driver,  properties, test);
			
			if (test.getStatus() == Status.PASS) {
				
				//action = "RO0290 [Select All Available HP Types]";
				//appModules.Panorama.INV_RO0290Action.SelectAll_AvailableHPTypes(driver,  properties, test);
				action = "RO0290 [Select Available HP Type]";
				appModules.Panorama.INV_RO0290Action.Select_AvailableHPType(driver, properties, test, "NA");
				
				action = "RO0290 [Select Available ProductAlternateID]";
				appModules.Panorama.INV_RO0290Action.Select_AvailableSelectProductAlternateID(driver, properties, test, "NA");
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0290 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0290");
				}
			}
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;
	}
	
	public String RO0295_RequisitionStatusReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0295 [Navigate]";
			appModules.Panorama.INV_RO0295Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0295 [Validate Filter Page]";
			appModules.Panorama.INV_RO0295Action.ValidateINV_ReportFilterPg(driver,  properties, test);
			
			if (test.getStatus() == Status.PASS) {
				
				action = "RO0295 [Select All Available HP Types]";
				appModules.Panorama.INV_RO0295Action.SelectAll_AvailableReqStatus(driver,  properties, test);
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0295 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0295");
				}
			}
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;
	}
	
	public String RO0300_MassRequisitionReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0300 [Navigate]";
			appModules.Panorama.INV_RO0300Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0300 [Validate Filter Page]";
			appModules.Panorama.INV_RO0300Action.ValidateINV_ReportFilterPg(driver,  properties, test);
			
			if (test.getStatus() == Status.PASS) {
				
				action = "RO0300 [Enter Mass Req ID]";
				try {
				appModules.Panorama.INV_RO0300Action.Enter_MassReqID(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				}catch(org.openqa.selenium.WebDriverException e) {
					Thread.sleep(properties.waitLong);
					appModules.Panorama.INV_RO0300Action.Enter_MassReqID(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				}
					
				//Thread.sleep(properties.waitShort);
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0300 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "excel"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0300");
				}
			}
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;
	}
	
	public String RO0315_DetailedInformationOnCommittedQuantityReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0315 [Navigate]";
			appModules.Panorama.INV_RO0315Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0315 [Validate Filter Page]";
			appModules.Panorama.INV_RO0315Action.ValidateINV_ReportFilterPg(driver,  properties, test);
			
			if (test.getStatus() == Status.PASS) {
				Thread.sleep(properties.waitLong);
				action = "RO0315 [Select Drilldown Level]";
				appModules.Panorama.INV_RO0315Action.Select_DrilldownLevel(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				//Thread.sleep(properties.waitLong);
				action = "RO0315 [Select HP Type]";
				appModules.Panorama.INV_RO0315Action.Select_HPType(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
				
				//Thread.sleep(properties.waitImplicit);
				
				appModules.Panorama.INV_RO0315Action.Select_ReplenishmentSource(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4));

				if (test.getStatus() == Status.PASS) {
					Thread.sleep(properties.waitLong);
					action = "RO0315 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "excel"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0315");
				}
			}
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;
	}
	
	public String RO0350_iPHISVaccineLotNumberReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0350 [Navigate]";
			appModules.Panorama.INV_RO0350Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0350 [Validate Filter Page]";
			appModules.Panorama.INV_RO0350Action.ValidateINV_ReportFilterPg(driver,  properties, test);
			
			if (test.getStatus() == Status.PASS) {
				
				action = "RO0350 [Enter Start Date]";
				appModules.Panorama.INV_RO0350Action.Enter_StartDate(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				action = "RO0350 [Enter End Date]";
				appModules.Panorama.INV_RO0350Action.Enter_EndDate(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0350 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "excel"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0350");
				}
			}
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;
	}
	
	public String RO0365_UserStatisticsReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0365 [Navigate]";
			appModules.Panorama.INV_RO0365Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0365 [Validate Filter Page]";
			appModules.Panorama.INV_RO0365Action.ValidateINV_ReportFilterPg(driver,  properties, test);
			
			if (test.getStatus() == Status.PASS) {
				
				action = "RO0365 [Enter Start Date]";
				appModules.Panorama.INV_RO0365Action.Enter_StartDate(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				action = "RO0365 [Enter End Date]";
				appModules.Panorama.INV_RO0365Action.Enter_EndDate(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
				
				//Thread.sleep(properties.waitLong);
				
				action = "RO0365 [Select Panorama User]";
				appModules.Panorama.INV_RO0365Action.Select_PanoramaUser(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4));
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0365 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "excel"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0365");
				}
			}
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;
	}
	
	public String RO0370_POExpiryReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);

			action = "RO0370 [Navigate]";
			appModules.Panorama.INV_RO0370Action.NavigateFilterPage(driver,  properties, test);

			action = "RO0370 [Validate Filter Page]";
			appModules.Panorama.INV_RO0370Action.ValidateINV_ReportFilterPg(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {

				action = "RO0370 [Select All Available Catalogue Category]";
				appModules.Panorama.INV_RO0370Action.SelectAll_AvailableCatalogueCategory(driver,  properties, test);
				
				action = "RO0370 [Select All Available Contract Status]";
				appModules.Panorama.INV_RO0370Action.SelectAll_AvailableContractStatus(driver,  properties, test);

				if (test.getStatus() == Status.PASS) {
					action = "RO0370 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0370");
				}

			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;
		
	}
	
	public String RO0374_ASCDetailReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0374 [Navigate]";
			appModules.Panorama.INV_RO0374Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0374 [Validate Filter Page]";
			appModules.Panorama.INV_RO0374Action.ValidateINV_ReportFilterPg(driver,  properties, test);
			
			if (test.getStatus() == Status.PASS) {
				
				action = "RO0374 [Enter ASC ID]";
				appModules.Panorama.INV_RO0374Action.Enter_ASCID(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				//Thread.sleep(properties.waitShort);
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0374 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0374");
				}
			}
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;
	}
	
	public String RO0380_InventoryReplenishmentByProductReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0380 [Navigate]";
			appModules.Panorama.INV_RO0380Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0380 [Validate Filter Page]";
			appModules.Panorama.INV_RO0380Action.ValidateINV_ReportFilterPg(driver,  properties, test);
			
			if (test.getStatus() == Status.PASS) {
				
				action = "RO0380 [Select Include HPLs]";
				appModules.Panorama.INV_RO0380Action.Select_IncludeHPL(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0380 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0380");
				}
			}
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;
	}
	
	public String RO0385_SupplierReturnFormReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0385 [Navigate]";
			appModules.Panorama.INV_RO0385Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0385 [Validate Filter Page]";
			appModules.Panorama.INV_RO0385Action.ValidateINV_ReportFilterPg(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {
				
				action = "RO0385 [Select Manufacturer]";
				appModules.Panorama.INV_RO0385Action.Select_Manufacturer(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				Thread.sleep(properties.waitImplicit);
				
				action = "RO0385 [Select HPL Type]";
				appModules.Panorama.INV_RO0385Action.Select_HPLType(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
				
				Thread.sleep(properties.waitImplicit);
				
				action = "RO0385 [Select All Trade Names]";

				appModules.Panorama.INV_RO0385Action.SelectAll_AvailableTradeName(driver, properties, test);
				Thread.sleep(properties.waitImplicit);
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0385 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0385");
				}
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}

		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;
	}
	
	public String RO0387_PanoramaPBillingValidationReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0387 [Navigate]";
			appModules.Panorama.INV_RO0387Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0387 [Validate Filter Page]";
			appModules.Panorama.INV_RO0387Action.ValidateINV_ReportFilterPg(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {
				
				action = "RO0387 [Enter Start Date]";
				appModules.Panorama.INV_RO0387Action.Enter_StartDate(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				action = "RO0387 [Enter End Date]";
				appModules.Panorama.INV_RO0387Action.Enter_EndDate(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0387 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0387");
				}
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}

		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;

	}
	
	public String RO0390_PanoramaInvoiceStatusReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0390 [Navigate]";
			appModules.Panorama.INV_RO0390Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0390 [Validate Filter Page]";
			appModules.Panorama.INV_RO0390Action.ValidateINV_ReportFilterPg(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {
				
				action = "RO0390 [Enter Start Date]";
				appModules.Panorama.INV_RO0390Action.Enter_StartDate(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				action = "RO0390 [Enter End Date]";
				appModules.Panorama.INV_RO0390Action.Enter_EndDate(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
				
				Thread.sleep(properties.waitShort);
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0390 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "excel"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0390");
				}
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}

		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;

	}
	
	public String RO0400_SupplierPurchaseRequisitionReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0400 [Navigate]";
			appModules.Panorama.INV_RO0400Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0400 [Validate Filter Page]";
			appModules.Panorama.INV_RO0400Action.ValidateINV_ReportFilterPg(driver,  properties, test);
			
			if (test.getStatus() == Status.PASS) {
				
				action = "RO0400 [Enter SPR Number]";
				appModules.Panorama.INV_RO0400Action.Enter_SPRNumber(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				//Thread.sleep(properties.waitShort);
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0400 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0400");
				}
			}
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;
	}

	public String RO0410_PurchaseOrderReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0410 [Navigate]";
			appModules.Panorama.INV_RO0410Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0410 [Validate Filter Page]";
			appModules.Panorama.INV_RO0410Action.ValidateINV_ReportFilterPg(driver,  properties, test);
			
			if (test.getStatus() == Status.PASS) {
				
				action = "RO0410 [Enter PO Number]";
				appModules.Panorama.INV_RO0410Action.Enter_PONumber(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				//Thread.sleep(properties.waitShort);
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0410 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0410");
				}
			}
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;
	}
	
	public String RO0420_ReceivingSummaryReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0420 [Navigate]";
			appModules.Panorama.INV_RO0420Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0420 [Validate Filter Page]";
			appModules.Panorama.INV_RO0420Action.ValidateINV_ReportFilterPg(driver,  properties, test);
			
			if (test.getStatus() == Status.PASS) {
				
				action = "RO0420 [Enter Prod Delivery Request Number]";
				appModules.Panorama.INV_RO0420Action.Enter_ProdDeliveryRequestNumber(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				//Thread.sleep(properties.waitShort);
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0420 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0420");
				}
			}
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;
	}
	
	public String RO0430_ReceivingRegisterReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);

			action = "RO0430 [Navigate]";
			appModules.Panorama.INV_RO0430Action.NavigateFilterPage(driver,  properties, test);

			action = "RO0430 [Validate Filter Page]";
			appModules.Panorama.INV_RO0430Action.ValidateINV_ReportFilterPg(driver,  properties, test);

			if (test.getStatus() == Status.PASS) {
				action = "RO0430 [Enter Start Date]";

				appModules.Panorama.INV_RO0430Action.Enter_StartDate(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				Thread.sleep(properties.waitImplicit);
				action = "RO0430 [Enter End Date]";
				appModules.Panorama.INV_RO0430Action.Enter_EndDate(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
				Thread.sleep(properties.waitImplicit);

				if (test.getStatus() == Status.PASS) {
					action = "RO0430 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0430");
				}
				
			} else {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;
	}
	
	public String RO0440_ProductDeliveryRequestReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO0440 [Navigate]";
			appModules.Panorama.INV_RO0440Action.NavigateFilterPage(driver,  properties, test);
						
			action = "RO0440 [Validate Filter Page]";
			appModules.Panorama.INV_RO0440Action.ValidateINV_ReportFilterPg(driver,  properties, test);
			
			if (test.getStatus() == Status.PASS) {
				
				action = "RO0440 [Enter PDR Number]";
				appModules.Panorama.INV_RO0440Action.Enter_PDRNumber(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				if (test.getStatus() == Status.PASS) {
					action = "RO0440 [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO0440");
				}
			}
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;
	}
	
	public String RO9200A_PhysicalCountSheetReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO9200A [Navigate]";
			appModules.Panorama.INV_RO9200AAction.NavigateFilterPage(driver,  properties, test);
						
			action = "RO9200A [Validate Filter Page]";
			appModules.Panorama.INV_RO9200AAction.ValidateINV_ReportFilterPg(driver,  properties, test);
			
			if (test.getStatus() == Status.PASS) {
				
				action = "RO9200A [Enter Count Number]";
				appModules.Panorama.INV_RO9200AAction.Enter_CountNumber(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				action = "RO9200A [Select Page Break]";
				appModules.Panorama.INV_RO9200AAction.Select_PageBreak(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
				
				if (test.getStatus() == Status.PASS) {
					action = "RO9200A [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO9200A");
				}
			}
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;
	}
	
	public String RO9200B_VarianceReportTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateReports(driver,  properties, test);

			// Verify Page
			action = "Reports [Verify Page]";
			appModules.Panorama.INV_ReportAction.ValidateINV_ReportsPg(driver,  properties, test);

			action = "Inventory Reports [Navigate]";
			appModules.Panorama.INV_ReportAction.NavigateInventoryReports(driver,  properties, test);
			//Thread.sleep(properties.waitLong);
			
			action = "RO9200B [Navigate]";
			appModules.Panorama.INV_RO9200BAction.NavigateFilterPage(driver,  properties, test);
						
			action = "RO9200B [Validate Filter Page]";
			appModules.Panorama.INV_RO9200BAction.ValidateINV_ReportFilterPg(driver,  properties, test);
			
			if (test.getStatus() == Status.PASS) {
				
				action = "RO9200B [Select Variance Based On]";
				appModules.Panorama.INV_RO9200BAction.Select_VarianceBasedOn(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				action = "RO9200B [Enter Count Number]";
				appModules.Panorama.INV_RO9200BAction.Enter_CountNumber(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
				
				action = "RO9200B [Select Sort Sequence]";
				appModules.Panorama.INV_RO9200BAction.Select_SortSequence(driver,  properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4));
				
				if (test.getStatus() == Status.PASS) {
					action = "RO9200B [Generate Report Now and Verify]";
					String request = "/phsdsm/SharedServiceWeb/pages/reporting/sections/promptPage.xhtml";
					String formId = "pdf"; // , pdf, binary, excel
					appModules.Panorama.INV_ROBaseAction.GenerateReportNowAndVerify(driver,  properties, test, request, formId,
							ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), "RO9200B");
				}
			}
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;
	}
}
