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

	public String ShowDemandForecastTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			// Thread.sleep(60000);
			action = "Inventory Setup [Forecast Product Demand- Navigate]";
			appModules.Panorama.INVForecastProductDemandAction.NavigateForecastProductDemand(driver, properties, test);

			action = "Demand Forecasting Search [Verify Page]";
			appModules.Panorama.INVForecastProductDemandAction.ValidateINVSrchFrcstPrdDmndPg(driver,  properties, test);
			
			Calendar cal = Calendar.getInstance();
		    cal.add(Calendar.MONTH, -1);
		    Date date = cal.getTime();
			LocalDate localDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
			int year = localDate.getYear();
			int month = localDate.getMonthValue();
			
			if (test.getStatus() == Status.PASS) {
				action = "Demand Forecasting Search  [Select Start Year]";
				appModules.Panorama.INVForecastProductDemandAction.SelectStartYear(driver,  properties, test, Integer.toString(year-2));
				
				action = "Demand Forecasting Search  [Select Start Period]";
				appModules.Panorama.INVForecastProductDemandAction.SelectStartPeriod(driver,  properties, test, Integer.toString(month));
				
				action = "Demand Forecasting Search  [Select End Year]";
				appModules.Panorama.INVForecastProductDemandAction.SelectEndYear(driver,  properties, test, Integer.toString(year-1));
				
				action = "Demand Forecasting Search  [Select End Period]";
				appModules.Panorama.INVForecastProductDemandAction.SelectEndPeriod(driver,  properties, test, Integer.toString(month));

				action = "Demand Forecasting Search [Search Returns]";
				appModules.Panorama.INVForecastProductDemandAction.NavigateSearchHoldingPoint(driver,  properties, test);
				appModules.Panorama.INVHPPAction.AddHoldingPoint(driver,  properties, test,
						ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1),
						"");
				
				if (test.getStatus() == Status.PASS) {
					action = "Demand Forecasting Search [Search Catalogue]";
					appModules.Panorama.INVForecastProductDemandAction.NavigateSearchCatalogue(driver,  properties, test);
					appModules.Panorama.INV_CatalogueItemAction.AddCI(driver,  properties, test, "", "");
					
					if (test.getStatus() == Status.PASS) {
						action = "Demand Forecasting Search [Search Catalogue]";
						appModules.Panorama.INVForecastProductDemandAction.NavigateShowDemandForecast(driver,  properties, test);
						
						action = "Forecast Product Demand [Verify Page]";
						appModules.Panorama.INVForecastProductDemandAction.ValidateINVFrcstPrdDemandPg(driver,  properties, test);
					}					
				}
			}
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.BaseAction.acceptAlert(driver,  properties);
		}
		Util.printLog(test, action + " - " + result, 5,  properties);
		return result;
	}
}
