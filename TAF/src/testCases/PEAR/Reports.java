package testCases.PEAR;

//import java.awt.AWTException;
import java.io.IOException;
//import java.util.concurrent.TimeUnit;
import java.net.URL;
import java.util.HashMap;

//import org.openqa.selenium.NoAlertPresentException;
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import appModules.BaseAction.PDFValidations;
import pageObjects.BasePage;
import testCases.BaseTestCase;
//import appModules.EnterPINAction;
//import pageObjects.EnterPINPage;
//import pageObjects.UserPolicyPage;
import utility.ExcelUtils;
//import utility.ObjectRepository;
import utility.Properties;
import utility.ScreenShot;
import utility.Util;

public class Reports extends BaseTestCase {

	public static String parentWindow = null;
	
	public String PR2005_PR2006Test(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,

			ExtentTest test, String result, String reportFolder) throws IOException {
		
		String action = "PEAR.Reports.PR2005Test";
		try {
			result = "Pass";

			action = "NavigateTeamContentToStandardReportsIMM";
			appModules.PEAR.PEARWelcomePageAction.NavigateTeamContentToStandardReportsIMM(driver, properties, test);
			
			if (test.getStatus() == Status.PASS) {
				action = "NavigatePR2005";
				appModules.PEAR.PEARWelcomePageAction.NavigatePR2005(driver, properties, test);
				appModules.PEAR.PEARWelcomePageAction.NavigateReportFrame(driver, properties, test); 
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Validate PR2005PromptsPage";
				appModules.PEAR.PEARPR2005Action.ValidatePR2005PromptsPage(driver, test, properties);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Select ImmunizingAgent";
				appModules.PEAR.PEARPR2005Action.SelectImmunizingAgent(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1,1));
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Click Next";
				appModules.PEAR.PEARPR2005Action.ClickNext(driver, properties, test);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Fill AdministeredDateFrom";
				appModules.PEAR.PEARPR2005Action.FillAdministeredDateFrom(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1,2));
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Fill AdministeredDateTo";
				appModules.PEAR.PEARPR2005Action.FillAdministeredDateTo(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1,3));
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Run Report";
				appModules.PEAR.PEARPR2005Action.RunReport(driver, properties, test);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Validate PR2005ReportOutputPage";
				appModules.PEAR.PEARPR2005Action.ValidatePR2005ReportOutputPage(driver, test, properties);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Navigate Bottom Optional";
				appModules.PEAR.PEARPR2005Action.NavigateBottomOptional(driver, properties, test);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Navigate PR2006Report";
				appModules.PEAR.PEARPR2005Action.NavigatePR2006(driver, properties, test);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Validate PR2006ReportOutputPage";
				appModules.PEAR.PEARPR2006Action.ValidatePR2006ReportOutputPage(driver, test, properties);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Navigate PreviousReport";
				driver.switchTo().defaultContent();//parentFrame();
				appModules.PEAR.PEARWelcomePageAction.NavigatePreviousReport(driver, properties, test);
//				appModules.PEAR.PEARWelcomePageAction.NavigateReportFrame(driver, properties, test);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Navigate RunAs";
				appModules.PEAR.PEARWelcomePageAction.NavigateRunAs(driver, properties, test);
			}
			if (test.getStatus() == Status.PASS) {
				action = "Navigate ResetPrompt";
				appModules.PEAR.PEARWelcomePageAction.NavigateResetPrompt(driver, properties, test);
			}
			
			action = "Navigate from StandardReportsIMM to TeamContent";
//			driver.switchTo().defaultContent();//parentFrame();
			appModules.PEAR.PEARWelcomePageAction.NavigateStandardReportsIMMToTeamContent(driver, properties, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;

	}
	
	public String PR2001_PR2003_PR2004Test(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,

			ExtentTest test, String result, String reportFolder) throws IOException {
		
		String action = "PEAR.Reports.PR2001Test";
		try {
			result = "Pass";

			action = "NavigateTeamContentToStandardReportsIMM";
			appModules.PEAR.PEARWelcomePageAction.NavigateTeamContentToStandardReportsIMM(driver, properties, test);
			
			if (test.getStatus() == Status.PASS) {
				action = "NavigatePR2001";
				appModules.PEAR.PEARWelcomePageAction.NavigatePR2001(driver, properties, test);
				appModules.PEAR.PEARWelcomePageAction.NavigateReportFrame(driver, properties, test);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Validate PR2001PromptsPage";
				appModules.PEAR.PEARPR2001Action.ValidatePR2001Page(driver, test, properties);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Select SchoolBoard";
				appModules.PEAR.PEARPR2001Action.SelectSchoolBoard(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1,1));
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Select Gender";
				appModules.PEAR.PEARPR2001Action.SelectGender(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1,2));
			}			
		
			if (test.getStatus() == Status.PASS) {
				action = "Fill DateofBirthFrom";
				appModules.PEAR.PEARPR2001Action.FillDateofBirthFrom(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1,3));
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Fill DateofBirthFrom";
				appModules.PEAR.PEARPR2001Action.FillDateofBirthTo(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1,4));
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Select Disease";
				appModules.PEAR.PEARPR2001Action.SelectDisease(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1,5));
			}	
			
			if (test.getStatus() == Status.PASS) {
				action = "Select ForecastStatus";
				appModules.PEAR.PEARPR2001Action.SelectForecastStatus(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1,6));
			}
			String SelectGroupBy = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1,7);
			if (test.getStatus() == Status.PASS) {
				action = "Select GroupBy";
				appModules.PEAR.PEARPR2001Action.SelectGroupBy(driver, properties, test, SelectGroupBy);
			}			
			
			if (test.getStatus() == Status.PASS) {
				action = "Run Report";
				appModules.PEAR.PEARPR2001Action.RunReport(driver, properties, test);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Modal Wait";
				appModules.PEAR.PEARWelcomePageAction.ModalWait(driver, properties, test);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Validate PR2001ReportOutputPage";
				appModules.PEAR.PEARPR2001Action.ValidatePR2001ReportOutputPage(driver, test, properties);
			}
			
			boolean doContinue = (test.getStatus() == Status.PASS);
			
			if (doContinue) {
				action = "Navigate PR2003Report";
				if(SelectGroupBy.equalsIgnoreCase("School")) {
					appModules.PEAR.PEARPR2001Action.NavigatePR2003BySchool(driver, properties, test);
				}else if (SelectGroupBy.equalsIgnoreCase("BirthYear")) {
					appModules.PEAR.PEARPR2001Action.NavigatePR2003ByBirthYear(driver, properties, test);
				}else {
					test.fail("SelectGroupBy value is not implemented [" + SelectGroupBy + "]");
				}
				
				if (test.getStatus() == Status.PASS) {
					action = "Modal Wait";
					appModules.PEAR.PEARWelcomePageAction.ModalWait(driver, properties, test);
				}
				
				if (test.getStatus() == Status.PASS) {
					action = "Validate PR2003ReportOutputPage";
					appModules.PEAR.PEARPR2003Action.ValidatePR2003ReportOutputPage(driver, test, properties);
				}
				
				if (test.getStatus() == Status.PASS) {
					action = "Navigate PreviousReport";
					driver.switchTo().defaultContent();//parentFrame();
					appModules.PEAR.PEARWelcomePageAction.NavigatePreviousReport(driver, properties, test);
					appModules.PEAR.PEARWelcomePageAction.ModalWait(driver, properties, test);
					
				}
			}
			

			if (doContinue) {
				action = "Navigate PR2004Report";
				appModules.PEAR.PEARWelcomePageAction.NavigateReportFrame(driver, properties, test);
				appModules.PEAR.PEARPR2001Action.NavigateReport_PR2004_PR2002(driver, properties, test);
				
				if (test.getStatus() == Status.PASS) {
					action = "Modal Wait";
					appModules.PEAR.PEARWelcomePageAction.ModalWait(driver, properties, test);
				}
				if (test.getStatus() == Status.PASS) {
					action = "Validate PR2004ReportOutputPage";
					appModules.PEAR.PEARPR2004Action.ValidatePR2004ReportOutputPage(driver, test, properties);
				}
				
				if (test.getStatus() == Status.PASS) {
					action = "Navigate PreviousReport";
					driver.switchTo().defaultContent();//parentFrame();
					appModules.PEAR.PEARWelcomePageAction.NavigatePreviousReport(driver, properties, test);
					appModules.PEAR.PEARWelcomePageAction.ModalWait(driver, properties, test);
//					appModules.PEAR.PEARWelcomePageAction.NavigateReportFrame(driver, properties, test);
				}
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Navigate RunAs";
				driver.switchTo().defaultContent();
				appModules.PEAR.PEARWelcomePageAction.NavigateRunAs(driver, properties, test);
				Thread.sleep(properties.waitLong);
			}
			if (test.getStatus() == Status.PASS) {
				action = "Navigate ResetPrompt";
				appModules.PEAR.PEARWelcomePageAction.NavigateResetPrompt(driver, properties, test);
				Thread.sleep(properties.waitLong);
			}
			
			if (test.getStatus() == Status.PASS) {
				action = "Validate PR2001PromptsPage";
				appModules.PEAR.PEARWelcomePageAction.ModalWait(driver, properties, test);
				appModules.PEAR.PEARWelcomePageAction.NavigateReportFrame(driver, properties, test);
				appModules.PEAR.PEARPR2001Action.ValidatePR2001Page(driver, test, properties);
			}
			
			action = "Navigate from StandardReportsIMM to TeamContent";
			driver.switchTo().defaultContent();//parentFrame();
			appModules.PEAR.PEARWelcomePageAction.NavigateStandardReportsIMMToTeamContent(driver, properties, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;

	}

	
}
