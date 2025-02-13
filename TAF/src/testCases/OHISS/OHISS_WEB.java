package testCases.OHISS;

import java.io.IOException;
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
import utility.Util;

public class OHISS_WEB extends BaseTestCase {

	public String SearchFacilityTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			
			action = "OHISS [Navigate Search Facility]";
			appModules.OHISS.SharedPgAction.NavigateSearchFacility(driver, properties, test);			
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not navigated");
				return "Fail";
			}else {
				test.pass(action + " - navigated");
			}
			
			action = "Search Facility [Validate Page]";
			appModules.OHISS.SearchFacilityPgAction.ValidateSearchFacilityPg(driver, test, properties);	
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not valid");
				return "Fail";
			}else {
				test.pass(action + " - valid");
			}
			action = "Search Facility [Set Status]";
			appModules.OHISS.SearchFacilityPgAction.SetStatus(driver, properties, test, "Active");
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not set");
				return "Fail";
			}else {
				test.pass(action + " - set");
			}
			action = "Search Facility [Search]";
			appModules.OHISS.SearchFacilityPgAction.Search(driver, properties, test);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not done");
				return "Fail";
			}else {
				test.pass(action + " - done");
			}
			action = "Search Facility [Get First Result Facility Nunmber]";
			String FacilityNumber = appModules.OHISS.SearchFacilityPgAction.GetFirstResultFacilityNunmber(driver, properties, test);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not done");
				return "Fail";
			}else {
				test.pass(action + " - done");
			}
			action = "Search Facility [Fill Facility Number]";
			appModules.OHISS.SearchFacilityPgAction.FillFacilityNumber(driver, properties, test, FacilityNumber);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not filled");
				return "Fail";
			}else {
				test.pass(action + " - filled");
			}		
			action = "Search Facility [Get First Result Facility Name]";
			String FacilityName = appModules.OHISS.SearchFacilityPgAction.GetFirstResultFacilityName(driver, properties, test);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not done");
				return "Fail";
			}else {
				test.pass(action + " - done");
			}
			action = "Search Facility [Fill Facility Name]";
			appModules.OHISS.SearchFacilityPgAction.FillFacilityName(driver, properties, test, FacilityName);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not filled");
				return "Fail";
			}else {
				test.pass(action + " - filled");
			}
			action = "Search Facility [Search]";
			appModules.OHISS.SearchFacilityPgAction.Search(driver, properties, test);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not done");
				return "Fail";
			}else {
				test.pass(action + " - done");
			}
			action = "Search Facility [Navigate First Result Facility Detials]";
			appModules.OHISS.SearchFacilityPgAction.NavigateFirstResultFacilityDetials(driver, properties, test);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not navigated");
				return "Fail";
			}else {
				test.pass(action + " - navigated");
			}
			action = "Edit Facility  [Validate Page]";
			appModules.OHISS.EditFacilityPgAction.ValidateEditFacilityPg(driver, test, properties);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not valid");
				return "Fail";
			}else {
				test.pass(action + " - valid");
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.BaseAction.acceptAlert(driver,properties);
		}
		
		Util.printLog(test, action + " - " + result, 5,properties);
		return result;
	}
	
	public String UploadStudentListForCUCClientScreeningTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			
			action = "OHISS [Navigate Manage Class Lists]";
			appModules.OHISS.SharedPgAction.NavigateManageClassLists(driver, properties, test);			
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not navigated");
				return "Fail";
			}else {
				test.pass(action + " - navigated");
			}	
			action = "Search Facility [Validate Page]";
			appModules.OHISS.SearchFacilityPgAction.ValidateSearchFacilityManageClassListsPg(driver, test, properties);	
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not valid");
				return "Fail";
			}else {
				test.pass(action + " - valid");
			}
			action = "ClassList Import [Navigate]";
			appModules.OHISS.SearchFacilityPgAction.NavigateClassListImport(driver, properties, test);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not navifated");
				return "Fail";
			}else {
				test.pass(action + " - navigated");
			}
			action = "ClassList Import [Validate Page]";
			appModules.OHISS.ClassListImportPgAction.ValidateClassListImportPg(driver, test, properties);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not valid");
				return "Fail";
			}else {
				test.pass(action + " - valid");
			}
			action = "ClassList Import [Fill Choose File TextBox]";
			//"C:\\Users\\MalenkovVa\\git\\QA_DHSI\\TAF\\common\\testdata\\MobileUpgrade testingStudent List-Vandana-222001.csv"
			// C:\\Users\\MalenkovVa\\git\\QA_DHSI\\TAF
			String uploadFilePath = System.getProperty("user.dir") + ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1);
			System.out.println("uploadFilePath = " + uploadFilePath);
			
			appModules.OHISS.ClassListImportPgAction.FillChooseFileTextBox(driver, properties, test,uploadFilePath );

			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not filled");
				return "Fail";
			}else {
				test.pass(action + " - filled");
			}
			action = "ClassList Import [Import]";
			appModules.OHISS.ClassListImportPgAction.Import(driver, properties, test);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not done");
				return "Fail";
			}else {
				test.pass(action + " - done");
			}
			action = "ClassList Import Add/Reject [Validate Page]";
			appModules.OHISS.ClassListImportAddRejecPgAction.ValidateClassListImportAddRejecPg(driver, test, properties);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not valid");
				return "Fail";
			}else {
				test.pass(action + " - valid");
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.BaseAction.acceptAlert(driver,properties);
		}
		
		Util.printLog(test, action + " - " + result, 5,properties);
		return result;
	}
	
	public String CreateScreeningSessionTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			
			action = "OHISS [Navigate Manage Class Lists]";
			appModules.OHISS.SharedPgAction.NavigateScreeningSessions(driver, properties, test);			
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not navigated");
				return "Fail";
			}else {
				test.pass(action + " - navigated");
			}	
			action = "Screening Session Search [Validate Page]";
			appModules.OHISS.ScreeningSessionSearchPgAction.ValidateScreeningSessionSearchPg(driver, test, properties);	
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not valid");
				return "Fail";
			}else {
				test.pass(action + " - valid");
			}
			action = "New Session [Navigate]";
			appModules.OHISS.ScreeningSessionSearchPgAction.NewSession(driver, properties, test);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not navifated");
				return "Fail";
			}else {
				test.pass(action + " - navigated");
			}
			action = "Add Screening Session [Validate Page]";
			appModules.OHISS.AddScreeningSessionPgAction.ValidateAddScreeningSessionPg(driver, test, properties);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not valid");
				return "Fail";
			}else {
				test.pass(action + " - valid");
			}
			
			action = "Add Screening Session [Fill Screening Date]";
			appModules.OHISS.AddScreeningSessionPgAction.FillScreeningDate(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));
			if (test.getStatus() != Status.PASS && test.getStatus() != Status.SKIP) {
				test.fail(action + " - fail");
				return "Fail";
			}
			
			action = "Add Screening Session [Fill Screening Description]";
			appModules.OHISS.AddScreeningSessionPgAction.FillSessionDescription(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
			if (test.getStatus() != Status.PASS && test.getStatus() != Status.SKIP) {
				test.fail(action + " - fail");
				return "Fail";
			}
			
			action = "Add Screening Session [Select Screening Type]";
			appModules.OHISS.AddScreeningSessionPgAction.SelectScreeningType(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
			if (test.getStatus() != Status.PASS && test.getStatus() != Status.SKIP) {
				test.fail(action + " - fail");
				return "Fail";
			}
			
			action = "Add Screening Session [Select Facility Type]";
			appModules.OHISS.AddScreeningSessionPgAction.SelectFacilityType(driver, properties, test,  ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4));
			if (test.getStatus() != Status.PASS && test.getStatus() != Status.SKIP) {
				test.fail(action + " - fail");
				return "Fail";
			}
			
			action = "Add Screening Session [Select Facility Board]";
			appModules.OHISS.AddScreeningSessionPgAction.SelectFacilityBoard(driver, properties, test,  ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5));
			if (test.getStatus() != Status.PASS && test.getStatus() != Status.SKIP) {
				test.fail(action + " - fail");
				return "Fail";
			}
			
			action = "Add Screening Session [Select Facility Board]";
			appModules.OHISS.AddScreeningSessionPgAction.SelectFacility(driver, properties, test,  ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6));
			if (test.getStatus() != Status.PASS && test.getStatus() != Status.SKIP) {
				test.fail(action + " - fail");
				return "Fail";
			}
			
			action = "Add Screening Session [Save]";
			appModules.OHISS.AddScreeningSessionPgAction.Save(driver, properties, test);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - fail");
				return "Fail";
			}
			
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.BaseAction.acceptAlert(driver,properties);
		}
		
		Util.printLog(test, action + " - " + result, 5,properties);
		return result;
	}
}
