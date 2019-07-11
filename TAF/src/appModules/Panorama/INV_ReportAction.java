package appModules.Panorama;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class INV_ReportAction extends BaseAction {

	public static void NavigateReports(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
			
			driver.manage().timeouts().implicitlyWait(properties.waitShort, TimeUnit.MILLISECONDS);
			
			WebElement Reports31Button = INVPage.verifyPresent_Reports31Button(driver, properties);			
			if (Reports31Button != null) {				
				if (!Reports31Button.isDisplayed() ||!Reports31Button.isEnabled()) {
					action = "Inventory [Reports 3.1 Button]";
					INVPage.click_ReportingAndAnalysis31Button_JavascriptExecutor(driver, properties);//.click_ReportingAndAnalysis31Button();
					test.pass(action + " - clicked");
				}
				action = "Inventory [Reports 3.1 Button]";
				INVPage.click_Reports31Button_JavascriptExecutor(driver, properties);//.click_Reports31Button();
				test.pass(action + " - clicked");
				return;
			}
			
			if (INVPage.verifyPresent_ReportingAndAnalysisButton(driver, properties) != null) {		
				action = "Inventory [Reporting & Analysis]";
				INVPage.click_ReportingAndAnalysisButton_JavascriptExecutor(driver, properties);//.click_ReportingAndAnalysisButton();
				test.pass(action + " - clicked");
			}		
			
			if (INVPage.verifyPresent_ReportsButton(driver, properties) != null) {
				action = "Inventory [Reports Button]";
				INVPage.click_ReportsButton_JavascriptExecutor(driver, properties);//.click_ReportsButton();
				test.pass(action + " - clicked");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void ValidateINV_ReportsPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		//boolean isPass = true;
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			action = "Reports [Validate Page]";
			INV_ReportsPg.ValidatePage(driver, test, properties);
			test.pass(action + " - selected");
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateInventoryReports(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "Reports [Inventory Reports Navigate]";
			INV_ReportsPg.click_InventoryReportsButton(properties);
			test.pass(action + " - clicked");
						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
}
