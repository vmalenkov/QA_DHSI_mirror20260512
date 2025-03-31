package testCases.OHISS;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import appModules.OHISS.ClassListImportPgAction;
import testCases.BaseTestCase;
//import appModules.EnterPINAction;
//import pageObjects.EnterPINPage;
//import pageObjects.UserPolicyPage;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class OHISSWEB extends BaseTestCase {	

	public String CreateAndSearchFacilityTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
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
			
			String FacilityNumber = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1);
			String FacilityName = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2);
			action = "Search Facility [Search Facility]";
			this.SearchFacility(driver, properties, report, test, result, reportFolder, FacilityNumber,FacilityName);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not valid");
				return "Fail";
			}else {
				test.pass(action + " - valid");
			}	
			
			if(!appModules.OHISS.SearchFacilityPgAction.AreResultsFound(driver, properties, test)) {
				//create facility
				action = "OHISS [Navigate New Facility]";
				appModules.OHISS.SharedPgAction.NavigateNewFacility(driver, properties, test);			
				if (test.getStatus() != Status.PASS) {
					test.fail(action + " - not navigated");
					return "Fail";
				}else {
					test.pass(action + " - navigated");
				}
				
				action = "Add Facility  [Validate Page]";
				appModules.OHISS.AddFacilityPgAction.ValidateAddFacilityPg(driver, test, properties);
				if (test.getStatus() != Status.PASS) {
					test.fail(action + " - not valid");
					return "Fail";
				}else {
					test.pass(action + " - valid");
				}
				
				action = "Add Facility [Fill Facility Number]";
				appModules.OHISS.AddFacilityPgAction.FillFacilityNumber(driver, properties, test, FacilityNumber);
				if (test.getStatus() != Status.PASS && test.getStatus() != Status.SKIP) {
					test.fail(action + " - fail");
					return "Fail";
				}
				
				action = "Add Facility [Fill Facility Name]";
				appModules.OHISS.AddFacilityPgAction.FillFacilityName(driver, properties, test, FacilityName);
				if (test.getStatus() != Status.PASS && test.getStatus() != Status.SKIP) {
					test.fail(action + " - fail");
					return "Fail";
				}
				
				action = "Add Facility [Select Facility Type]";
				appModules.OHISS.AddFacilityPgAction.SelectFacilityType(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
				if (test.getStatus() != Status.PASS && test.getStatus() != Status.SKIP) {
					test.fail(action + " - fail");
					return "Fail";
				}
				
				action = "Add Facility [Select Facility Board]";
				appModules.OHISS.AddFacilityPgAction.SelectFacilityBoard(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4));
				if (test.getStatus() != Status.PASS && test.getStatus() != Status.SKIP) {
					test.fail(action + " - fail");
					return "Fail";
				}
				
				action = "Add Facility [Fill Street Number]";
				appModules.OHISS.AddFacilityPgAction.FillStreetNumber(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5));
				if (test.getStatus() != Status.PASS && test.getStatus() != Status.SKIP) {
					test.fail(action + " - fail");
					return "Fail";
				}
				
				action = "Add Facility [Fill Street Name]";
				appModules.OHISS.AddFacilityPgAction.FillStreetName(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6));
				if (test.getStatus() != Status.PASS && test.getStatus() != Status.SKIP) {
					test.fail(action + " - fail");
					return "Fail";
				}
				
				action = "Add Facility [Fill City]";
				appModules.OHISS.AddFacilityPgAction.FillCity(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 7));
				if (test.getStatus() != Status.PASS && test.getStatus() != Status.SKIP) {
					test.fail(action + " - fail");
					return "Fail";
				}
				
				action = "Add Facility [Add]";
				appModules.OHISS.AddFacilityPgAction.Add(driver, properties, test);
				if (test.getStatus() != Status.PASS && test.getStatus() != Status.SKIP) {
					test.fail(action + " - fail");
					return "Fail";
				}
				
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
				
				action = "Search Facility [Search Facility]";
				this.SearchFacility(driver, properties, report, test, result, reportFolder, FacilityNumber,FacilityName);
				if (test.getStatus() != Status.PASS) {
					test.fail(action + " - not valid");
					return "Fail";
				}else {
					test.pass(action + " - valid");
				}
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
	
	private String SearchFacility(WebDriver driver, Properties properties, ExtentReports report, ExtentTest test,
			String result, String reportFolder, String FacilityNumber, String FacilityName) throws IOException {
		String action = "";
		try {
			result = "Pass";
			
			action = "Search Facility [Set Status]";
			appModules.OHISS.SearchFacilityPgAction.SetStatus(driver, properties, test, "Active");
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not set");
				return "Fail";
			}else {
				test.pass(action + " - set");
			}			
			
			action = "Search Facility [Fill Facility Number] [" + FacilityNumber + "]";
			appModules.OHISS.SearchFacilityPgAction.FillFacilityNumber(driver, properties, test, FacilityNumber);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not filled");
				return "Fail";
			}else {
				test.pass(action + " - filled");
			}	
			
			action = "Search Facility [Fill Facility Name] [" + FacilityName + "]";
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
			
			ArrayList <String> paramMap = new ArrayList <String> (Arrays.asList(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2).split("\\|")));		
			String distPath = ClassListImportPgAction.PrepareClassListFile(System.getProperty("user.dir") + ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1),paramMap);
			
			action = "ClassList Import [Fill Choose File TextBox] [" + distPath + "]";
			System.out.println("uploadFilePath = " + distPath);
			
			appModules.OHISS.ClassListImportPgAction.FillChooseFileTextBox(driver, properties, test,distPath );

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
			
			BaseAction.closeAlert(driver, properties);

			action = "ClassList Import [SelecteSimilarFacilityAndContinue]";
			appModules.OHISS.ClassListImportPgAction.SelecteSimilarFacilityAndContinue(driver, properties, test,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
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
			
			action = "ClassList Import Add/Reject [Select All]";
			appModules.OHISS.ClassListImportAddRejecPgAction.SelectAll(driver, properties, test);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not selected");
				return "Fail";
			}else {
				test.pass(action + " - selected");
			}
			
			action = "ClassList Import Add/Reject [Add]";
			appModules.OHISS.ClassListImportAddRejecPgAction.Add(driver, properties, test);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not added");
				return "Fail";
			}else {
				test.pass(action + " - added");
			}
			
			action = "ClassList Import Add/Reject [Validate Import Successful]";
			appModules.OHISS.ClassListImportPgAction.ValidateImportSuccessful(driver, properties, test);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not added");
				return "Fail";
			}else {
				test.pass(action + " - added");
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
	
	public String VerifyScreeningResultsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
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
			
			action = "Search Facility [Fill Facility Number]";
			appModules.OHISS.SearchFacilityPgAction.FillFacilityNumber(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not done");
				return "Fail";
			}else {
				test.pass(action + " - done");
			}
			
			action = "Search Facility [Search]";
			appModules.OHISS.SearchFacilityPgAction.Search(driver, properties, test);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not done");
				return "Fail";
			}else {
				test.pass(action + " - done");
			}
			
			action = "Search Facility [Are Results Found]";
			if(!appModules.OHISS.SearchFacilityPgAction.AreResultsFound(driver, properties, test)) {
				test.fail(action + " - false");
				return "Fail";
			}
			test.pass(action + " - true");
			
			action = "Search Facility [Navigate First Result Facility Detials]";
			appModules.OHISS.SearchFacilityPgAction.NavigateFirstResultFacilityDetials(driver, properties, test);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not navigated");
				return "Fail";
			}else {
				test.pass(action + " - navigated");
			}
			
			action = "Classroom List [Validate Page]";
			appModules.OHISS.ClassroomListPgAction.ValidateClassroomListPg(driver, test, properties);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not valid");
				return "Fail";
			}else {
				test.pass(action + " - valid");
			}
			
			action = "Classroom List [Navigate Class Group Link]";
			appModules.OHISS.ClassroomListPgAction.NavigateClassGroup(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not navigated");
				return "Fail";
			}else {
				test.pass(action + " - navigated");
			}
			
			action = "Edit Screening Classroom [Validate Page]";
			appModules.OHISS.EditScreeningClassroomPgAction.ValidateEditScreeningClassroomPg(driver, test, properties);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not valid");
				return "Fail";
			}else {
				test.pass(action + " - valid");
			}
			
			action = "Edit Screening Classroom [Navigate Students List Student Name]";
			appModules.OHISS.EditScreeningClassroomPgAction.NavigateStudentsListStudentName(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not navigate");
				return "Fail";
			}else {
				test.pass(action + " - navigate");
			}
			
			action = "Edit Screening Student [Validate Page]";
			appModules.OHISS.EditScreeningStudentPgAction.ValidateEditScreeningStudentPg(driver, test, properties);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not valid");
				return "Fail";
			}else {
				test.pass(action + " - valid");
			}
			
			action = "Edit Screening Student [Navigate Screening Result by Screening Date]";
			appModules.OHISS.EditScreeningStudentPgAction.NavigateScreeningResultScreeningDate(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4));
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not valid");
				return "Fail";
			}else {
				test.pass(action + " - valid");
			}
			
			action = "Screening Result Details [Validate Page]";
			appModules.OHISS.ScreeningResultDetailsPgAction.ValidateScreeningResultDetailsPg(driver, test, properties);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not valid");
				return "Fail";
			}else {
				test.pass(action + " - valid");
			}
			
			action = "Screening Result Details [Validate Data]";
			/* 1- ValidateScreeningResultDetailsData(WebDriver driver, ExtentTest test, Properties properties,
			   2- String LastName, String FirstName, String Gender,String DOB,String OHCN,String OHCNVersion,String PanoramaId
			   3-,String FacilityBoard,String FacilityName,String Classroom,String ScreeningType
			   4-,String ScreenedBy,String ScreeningDate,String RecipientStatus,String ClinicalFindings
			   5-,String NCR,String CUC,String NonUrgent,String PATF,String PFS,String Scaling
			   6-,String DecayNumber,String MissingNumber,String FilledNumber,String GNG,String Fluorosis,String Note)
			 */
			appModules.OHISS.ScreeningResultDetailsPgAction.ValidateScreeningResultDetailsData(driver, test, properties,
					null, null, null, null, null, null, null,
					null, null, null, null,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5), null, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 7),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 8), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 9), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 10),ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 11),ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 12), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 13),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 14),ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 15), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 16), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 17), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 18), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 19));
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
	
	public String ScreeningResultsClientSearchTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		String results = "";
		
		try {
			result = "Pass";
			
			action = "Screening Result Details - Client Search [Validate Page]";
			results = appModules.OHISS.ScreeningResultDetailsPgAction.ValidateScreeningResultDetailsPgClientSearch(driver, test, properties);
			if (results.isEmpty()) {
				test.pass(action + " - valid");				
			}else {
				action = results + " -> Screening Result Details - Convert [Validate Page]";
				results = appModules.OHISS.ScreeningResultDetailsPgAction.ValidateScreeningResultDetailsPgConvert(driver, test, properties);
				if (results.isEmpty()) {
					test.fail(action + " - Student already converted");
					return "Fail";
				} else {
					test.fail(action + " - " + results);
				}
				return "Fail";
			}
			
			String lastName = appModules.OHISS.ScreeningResultDetailsPgAction.GetLastName(driver, properties, test);
			String firstName = appModules.OHISS.ScreeningResultDetailsPgAction.GetFirstName(driver, properties, test);
			String dob = appModules.OHISS.ScreeningResultDetailsPgAction.GetDOB(driver, properties, test);
			
			action = "Screening Result Details [Search Client]";
			appModules.OHISS.ScreeningResultDetailsPgAction.SearchClient(driver, properties, test);			
			if (test.getStatus() == Status.PASS) {
				test.pass(action + " - navigated");				
			}else {
				test.fail(action + " - not navigated");
				return "Fail";
			}	
			
			action = "Client Search [Validate Page]";
			appModules.OHISS.ClientSearchPgAction.ValidateClientSearchPg(driver, test, properties);	
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not valid");
				return "Fail";
			}else {
				test.pass(action + " - valid");
			}
			
			action = "Client Search [Last Name]";
			appModules.OHISS.ClientSearchPgAction.FillLastName(driver, properties, test, lastName);	
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not filled");
				return "Fail";
			}else {
				test.pass(action + " - filled");
			}
			
			action = "Client Search [First Name]";
			appModules.OHISS.ClientSearchPgAction.FillFirstName(driver, properties, test, firstName);	
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not filled");
				return "Fail";
			}else {
				test.pass(action + " - filled");
			}
			
			action = "Client Search [DOB]";
			appModules.OHISS.ClientSearchPgAction.FillDOB(driver, properties, test, dob);	
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not filled");
				return "Fail";
			}else {
				test.pass(action + " - filled");
			}
			
			action = "Client Search [Search]";
			appModules.OHISS.ClientSearchPgAction.Search(driver, properties, test);	
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not clicked");
				return "Fail";
			}else {
				test.pass(action + " - clicked");
			}
			
			action = "Client Search [DoNoClientFound Label]";
			if(appModules.OHISS.ClientSearchPgAction.DoNoClientFoundLabelPresent(driver, properties, test)) {
				test.pass(action + " - present");
			}else {
				test.fail(action + " - not present");
				return "Fail";
			}
			
			action = "Client Search [No Client Match]";
			appModules.OHISS.ClientSearchPgAction.ClickNoClientMatch(driver, properties, test);	
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not clicked");
				return "Fail";
			}else {
				test.pass(action + " - clicked");
			}
			
			action = "Screening Result Details - No Client Match [Validate Page]";
			appModules.OHISS.ScreeningResultDetailsPgAction.ValidateScreeningResultDetailsPgNoClientMatch(driver, test, properties);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not valid");
				return "Fail";
			}else {
				test.pass(action + " - valid");
			}
			
			action = "Screening Result Details [Convert]";
			appModules.OHISS.ScreeningResultDetailsPgAction.Convert(driver, properties, test);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not clicked");
				return "Fail";
			}else {
				test.pass(action + " - clicked");
			}
			
			action = "Screening Result Details - Convert [Validate Page]";
			appModules.OHISS.ScreeningResultDetailsPgAction.ValidateScreeningResultDetailsPgConvert(driver, test, properties);
			if (test.getStatus() != Status.PASS) {
				test.fail(action + " - not valid");
				return "Fail";
			}else {
				test.pass(action + " - valid");
			}
			
//			action = "Search Facility [Fill Facility Number]";
//			appModules.OHISS.SearchFacilityPgAction.FillFacilityNumber(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));
//			if (test.getStatus() != Status.PASS) {
//				test.fail(action + " - not done");
//				return "Fail";
//			}else {
//				test.pass(action + " - done");
//			}
//			
//			action = "Search Facility [Search]";
//			appModules.OHISS.SearchFacilityPgAction.Search(driver, properties, test);
//			if (test.getStatus() != Status.PASS) {
//				test.fail(action + " - not done");
//				return "Fail";
//			}else {
//				test.pass(action + " - done");
//			}
//			
//			action = "Search Facility [Are Results Found]";
//			if(!appModules.OHISS.SearchFacilityPgAction.AreResultsFound(driver, properties, test)) {
//				test.fail(action + " - false");
//				return "Fail";
//			}
//			test.pass(action + " - true");
//			
//			action = "Search Facility [Navigate First Result Facility Detials]";
//			appModules.OHISS.SearchFacilityPgAction.NavigateFirstResultFacilityDetials(driver, properties, test);
//			if (test.getStatus() != Status.PASS) {
//				test.fail(action + " - not navigated");
//				return "Fail";
//			}else {
//				test.pass(action + " - navigated");
//			}
//			
//			action = "Classroom List [Validate Page]";
//			appModules.OHISS.ClassroomListPgAction.ValidateClassroomListPg(driver, test, properties);
//			if (test.getStatus() != Status.PASS) {
//				test.fail(action + " - not valid");
//				return "Fail";
//			}else {
//				test.pass(action + " - valid");
//			}
//			
//			action = "Classroom List [Navigate Class Group Link]";
//			appModules.OHISS.ClassroomListPgAction.NavigateClassGroup(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
//			if (test.getStatus() != Status.PASS) {
//				test.fail(action + " - not navigated");
//				return "Fail";
//			}else {
//				test.pass(action + " - navigated");
//			}
//			
//			action = "Edit Screening Classroom [Validate Page]";
//			appModules.OHISS.EditScreeningClassroomPgAction.ValidateEditScreeningClassroomPg(driver, test, properties);
//			if (test.getStatus() != Status.PASS) {
//				test.fail(action + " - not valid");
//				return "Fail";
//			}else {
//				test.pass(action + " - valid");
//			}
//			
//			action = "Edit Screening Classroom [Navigate Students List Student Name]";
//			appModules.OHISS.EditScreeningClassroomPgAction.NavigateStudentsListStudentName(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
//			if (test.getStatus() != Status.PASS) {
//				test.fail(action + " - not navigate");
//				return "Fail";
//			}else {
//				test.pass(action + " - navigate");
//			}
//			
//			action = "Edit Screening Student [Validate Page]";
//			appModules.OHISS.EditScreeningStudentPgAction.ValidateEditScreeningStudentPg(driver, test, properties);
//			if (test.getStatus() != Status.PASS) {
//				test.fail(action + " - not valid");
//				return "Fail";
//			}else {
//				test.pass(action + " - valid");
//			}
//			
//			action = "Edit Screening Student [Navigate Screening Result by Screening Date]";
//			appModules.OHISS.EditScreeningStudentPgAction.NavigateScreeningResultScreeningDate(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4));
//			if (test.getStatus() != Status.PASS) {
//				test.fail(action + " - not valid");
//				return "Fail";
//			}else {
//				test.pass(action + " - valid");
//			}
//			
//			action = "Screening Result Details [Validate Page]";
//			appModules.OHISS.ScreeningResultDetailsPgAction.ValidateScreeningResultDetailsPg(driver, test, properties);
//			if (test.getStatus() != Status.PASS) {
//				test.fail(action + " - not valid");
//				return "Fail";
//			}else {
//				test.pass(action + " - valid");
//			}
//			
//			action = "Screening Result Details [Validate Data]";
//			/* 1- ValidateScreeningResultDetailsData(WebDriver driver, ExtentTest test, Properties properties,
//			   2- String LastName, String FirstName, String Gender,String DOB,String OHCN,String OHCNVersion,String PanoramaId
//			   3-,String FacilityBoard,String FacilityName,String Classroom,String ScreeningType
//			   4-,String ScreenedBy,String ScreeningDate,String RecipientStatus,String ClinicalFindings
//			   5-,String NCR,String CUC,String NonUrgent,String PATF,String PFS,String Scaling
//			   6-,String DecayNumber,String MissingNumber,String FilledNumber,String GNG,String Fluorosis,String Note)
//			 */
//			appModules.OHISS.ScreeningResultDetailsPgAction.ValidateScreeningResultDetailsData(driver, test, properties,
//					null, null, null, null, null, null, null,
//					null, null, null, null,
//					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5), null, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 6), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 7),
//					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 8), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 9), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 10),ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 11),ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 12), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 13),
//					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 14),ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 15), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 16), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 17), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 18), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 19));
//			if (test.getStatus() != Status.PASS) {
//				test.fail(action + " - not valid");
//				return "Fail";
//			}else {
//				test.pass(action + " - valid");
//			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			appModules.BaseAction.acceptAlert(driver,properties);
		}
		
		Util.printLog(test, action + " - " + result, 5,properties);
		return result;
	}
}
