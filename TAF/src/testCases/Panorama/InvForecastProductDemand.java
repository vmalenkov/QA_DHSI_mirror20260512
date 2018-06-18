package testCases.Panorama;

import java.awt.event.KeyEvent;
import java.io.IOException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Calendar;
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

public class InvForecastProductDemand extends BaseTestCase {

	public String ShowDemandForecastTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Forecast Product Demand- Navigate]";
			appModules.Panorama.INVForecastProductDemandAction.NavigateForecastProductDemand(driver, test);

			action = "Demand Forecasting Search [Verify Page]";
			appModules.Panorama.INVForecastProductDemandAction.ValidateINVSrchFrcstPrdDmndPg(driver, test);
			
			Calendar cal = Calendar.getInstance();
		    cal.add(Calendar.MONTH, -1);
		    Date date = cal.getTime();
			LocalDate localDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
			int year = localDate.getYear();
			int month = localDate.getMonthValue();
			
			if (test.getStatus() == Status.PASS) {
				action = "Demand Forecasting Search  [Select Start Year]";
				appModules.Panorama.INVForecastProductDemandAction.SelectStartYear(driver, test, Integer.toString(year-2));
				
				action = "Demand Forecasting Search  [Select Start Period]";
				appModules.Panorama.INVForecastProductDemandAction.SelectStartPeriod(driver, test, Integer.toString(month));
				
				action = "Demand Forecasting Search  [Select End Year]";
				appModules.Panorama.INVForecastProductDemandAction.SelectEndYear(driver, test, Integer.toString(year-1));
				
				action = "Demand Forecasting Search  [Select End Period]";
				appModules.Panorama.INVForecastProductDemandAction.SelectEndPeriod(driver, test, Integer.toString(month));

				action = "Demand Forecasting Search [Search Returns]";
				appModules.Panorama.INVForecastProductDemandAction.NavigateSearchHoldingPoint(driver, test);
				appModules.Panorama.INVHPPAction.AddHoldingPoint(driver, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1),
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
				
				if (test.getStatus() == Status.PASS) {
					action = "Demand Forecasting Search [Search Catalogue]";
					appModules.Panorama.INVForecastProductDemandAction.NavigateSearchCatalogue(driver, test);
					appModules.Panorama.INV_CatalogueItemAction.AddCI(driver, test, "", "");
					
					if (test.getStatus() == Status.PASS) {
						action = "Demand Forecasting Search [Search Catalogue]";
						appModules.Panorama.INVForecastProductDemandAction.NavigateShowDemandForecast(driver, test);
						
						action = "Forecast Product Demand [Verify Page]";
						appModules.Panorama.INVForecastProductDemandAction.ValidateINVFrcstPrdDemandPg(driver, test);
					}					
				}
			}
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			appModules.BaseAction.acceptAlert(driver);
		}
		Util.printLog(test, action + " - " + result, 5);
		return result;
	}
}
