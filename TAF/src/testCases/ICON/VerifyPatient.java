package testCases.ICON;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import ae.common.data.Address;
import ae.common.data.Client;
import ae.common.data.DiseaseMap;
import ae.common.data.ImmMap;
import ae.common.data.Immunization;
import appModules.BaseAction;
import appModules.BaseAction.PDFValidations;
import testCases.BaseTestCase;
import utility.ExcelUtils;
import utility.Properties;
import utility.ScreenShot;
import utility.Util;

public class VerifyPatient extends BaseTestCase {
	//private static Client client;
	private DiseaseMap diseaseMap = null;
	
	public String SubmitPatientOIIDTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.SubmitPatientOIIDTest";
		try {			
			result = "Pass";

			if (!dataRowNumber.matches("[0-9]+")) {
				throw new Exception("Action require test data [" + action + "]");
			}
			
			Util.mapClient(dataRowNumber, properties, ExcelUtils);
			
			action = "[Verify Patient Page - Validate Verify Patient Page]";
			appModules.ICON.VerifyPatientPageAction.validateVerifyPatientPage(driver, properties, test);
			
			action = "[Verify Patient Page - Enter Patient OIID Info]";
			appModules.ICON.VerifyPatientPageAction.enterPatientOIIDInfo(driver, properties, test);
			
			action = "[OIID Enter PIN Page - Validate Enter PIN Page]";
			appModules.ICON.EnterPINPageAction.validateEnterPINPage(driver, properties, test, "OIID");
			
			action = "[OIID Enter PIN Page - Select Belongs To]";
			appModules.ICON.EnterPINPageAction.selectOIIDBelongsTo(driver, properties, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));

			action = "[OIID Enter PIN Page - Enter PIN]";
			appModules.ICON.EnterPINPageAction.enterPIN(driver, properties, test);
			
			action = "[OIID Enter PIN Page - Click Submit]";
			appModules.ICON.EnterPINPageAction.clickSubmit(driver, properties, test);
			
			//appModules.ICON.VerifyPatientPageAction.saveYourInfo(driver, properties, test, Properties.numberOfRetries);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;

	}
	

	public String SubmitPatientHCNTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.SubmitPatientHCNTest";
		try {			
			result = "Pass";

			if (!dataRowNumber.matches("[0-9]+")) {
				throw new Exception("Action require test data [" + action + "]");
			}
			
			Util.mapClient(dataRowNumber, properties, ExcelUtils);
			action = "[Verify Patient Page - Validate Verify Patient Page]";
			appModules.ICON.VerifyPatientPageAction.validateVerifyPatientPage(driver, properties, test);
			
			//Check for if Client.PIN is empty.
			//If it is empty, then do nothing
			//If not, try to enter PIN in the PIN screen
			action = "[Verify Patient Page - Enter Patient HCN Info]";
			appModules.ICON.VerifyPatientPageAction.enterPatientHCNInfo(driver, properties, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
			if (!(Client.PIN.equals(null) || Client.PIN.equals("NA")) ) {
				
				action = "[HCN Enter PIN Page - Validate Enter PIN Page]";
				appModules.ICON.EnterPINPageAction.validateEnterPINPage(driver, properties, test, "HCN");
				
				action = "[HCN Enter PIN Page - Enter Patient Info]";
				appModules.ICON.EnterPINPageAction.enterPIN(driver, properties, test);
				//appModules.ICON.VerifyPatientPageAction.saveYourInfo(driver, properties, test, Properties.numberOfRetries);
				
				action = "[HCN Enter PIN Page - Click Submit]";
				appModules.ICON.EnterPINPageAction.clickSubmit(driver, properties, test);

			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;

	}
	
	public String VerifyMandatoryFieldsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.VerifyMandatoryFieldsTest";
		try {

			result = "Pass";
			
			action = "[Verify Patient Page - Validate Error Labels]";
			appModules.ICON.VerifyPatientPageAction.validatePatientPage_ErrorLabels(driver, properties, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5,  properties);
		return result;

	}

	public String VerifyPatientInfoAndMapImmsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.MapICONRecordsTest";
		try {

			result = "Pass";

			action = "[Verify Your Immunizations Page - Validate Immunizations Page]";
			appModules.ICON.YourImmunizationsPageAction.validateImmunizationsPage(driver, properties, test);
			
			action = "[Verify Your Immunizations - Map ICON Patient Demographics]";
			appModules.ICON.YourImmunizationsPageAction.verifyICONPatientInfo(driver, properties, test);
			
			action = "[Verify Your Immunizations - Map ICON Patient Immunizations]";
			appModules.ICON.YourImmunizationsPageAction.mapICONImmsRecords(driver, properties, test);

			action = "[Verify Your Immunizations - Map ICON Patient's Overdue List]";
			diseaseMap = new DiseaseMap();
			String currentSheetName = ExcelUtils.getCurrentSheetName();
			try {
				
				ExcelUtils.setExcelSheet("DiseaseMap");
				int mapCount = ExcelUtils.getRowCount("DiseaseMap");
				Set<String> mapList = ExcelUtils.getColumnList();
				
				for(int i= 0;i<mapCount;i++ ){
					for(String mapListNm:mapList){
						diseaseMap.addMap(mapListNm, i, ExcelUtils.getCellData(i, mapListNm).toLowerCase());
					}
				}
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}finally{
				try {
					ExcelUtils.setExcelSheet(currentSheetName);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			
			appModules.ICON.YourImmunizationsPageAction.mapICONOverdueList(driver, properties, test);
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;

	}
	
	public String VerifyYourImmunizationPageLinksTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "VerifyYourImmunizationPageLinksTest";
		try {

			result = "Pass";

			action = "[Verify Patient Page - Validate Quick Survey Button]";
			appModules.ICON.ImmunizationsPageAction.validateQuickSurveyLinks(driver, properties, ExcelUtils, test, 
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));
			
			action = "[Verify Patient Page - Validate MOHLTC Imms Link]";
			appModules.ICON.ImmunizationsPageAction.validateMOHLTCImmsLink(driver, properties, ExcelUtils, test, dataRowNumber);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;

	}
	
	public String ReturnHome_YourImmsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.ReturnHome_SubmissionCompletePageTest";
		try {
			result = "Pass";
			
			appModules.ICON.YourImmunizationsPageAction.returnHome(driver, properties, test);
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;

	}
	
	public String VerifyAndEnterNewPatientInfoTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.VerifyAndEnterNewPatientInfoTest";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "[New Patient Page - Close No Record Found Modal]";
			appModules.ICON.PatientPageAction.closeNewNotificationModal(driver, properties, test);
			
			action = "[New Patient Page - Validate New Patient Page]";
			appModules.ICON.PatientPageAction.validateNewPatientPage(driver, properties, test);
			
			action = "[New Patient Page - Verify New Patient's Current Info]";
			appModules.ICON.PatientPageAction.verifyNewPatientInfo(driver, properties, test);
			
			action = "[New Patient Page - Enter Street Number]";
			appModules.ICON.PatientPageAction.enterStreetNum(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;
	}
	
	public String AddImmunizationsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.AddImmunizationsTest";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			//Also includes clicking on Submit New Immunizations for New Patient
			action = "Submit Immunization - [Submit New Immunization]";
			appModules.ICON.YourImmunizationsPageAction.submitNewImmunizations(driver, properties, test);
			
			action = "Submit Immunization - [Validate Submit Immunization Page]";
			appModules.ICON.SubmitImmunizationPageAction.validateSubmitImmunization(driver, properties, test);
			
			action = "Submit Immunization - [Enter Imm Entry Questions]";
			appModules.ICON.SubmitImmunizationPageAction.enterImmEntryQuestions(driver, properties, test);
			
			// if(client == null){client = new Client();}

			action = "Submit New Immunization - [Map Immunizations from Excel]";
			int immsListSize = Util.mapImmunizations(dataRowNumber, properties, ExcelUtils);
			if (immsListSize < 1) {
				throw new Exception("Immunizations are not mapped");
			} else {
				action = "Submit New Immunization - [Add New Immunizations]";
				for (Immunization immunization : Client.Immunizations.subList((Client.Immunizations.size() - immsListSize), (Client.Immunizations.size()))) {
					appModules.ICON.SubmitImmunizationPageAction.openImmEntryModal(driver, properties, test);
					appModules.ICON.SubmitImmunizationPageAction.enterImmunization(driver, properties, test, immunization);
				}
			}

			action = "Submit New Immunization - [Save and Proceed to Documents]";
			appModules.ICON.SubmitImmunizationPageAction.saveAndProceedToDocuments(driver, properties, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5,  properties);
		return result;

	}
	
	public String UploadFile_DocumentPageTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "";

		try {
			// Thread.sleep(60000);
			// Boolean testPass = true;
			result = "Pass";

			action = "Documents Page - [Upload ICONDownloadPrintableSchedule.pdf]";
			appModules.ICON.DocumentsPageAction.enterUploadFile(driver, properties, test, (System.getProperty("user.dir") + "\\common\\testdata\\"), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1, 1));
			//appModules.BaseAction.selectFileToUpload(driver, properties, test,(System.getProperty("user.dir") + "\\common\\testdata\\"), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1, 1), "ICON");
			
			action = "Documents Page - [Verify Upload ICONDownloadPrintableSchedule.pdf]";
			appModules.ICON.DocumentsPageAction.verifyUploadFile(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1, 1));

			action = "Documents Page - [Upload icon.png]";
			appModules.ICON.DocumentsPageAction.enterUploadFile(driver, properties, test, (System.getProperty("user.dir") + "\\common\\testdata\\"), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1, 2));
			//appModules.BaseAction.selectFileToUpload(driver, properties, test,(System.getProperty("user.dir") + "\\common\\testdata\\"), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1, 2), "ICON");
			
			action = "Documents Page - [Verify Upload ICONDownloadPrintableSchedule.pdf]";
			appModules.ICON.DocumentsPageAction.verifyUploadFile(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1, 2));
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5,  properties);
		return result;

	}
	
	public String ProceedToPatientAndVerifyTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,

			ExtentTest test, String result, String reportFolder) throws Exception {
		String action = "";
		try {
			result = "Pass";
			
			action = "Documents Page - [Save and Proceed to Patient]";
			appModules.ICON.DocumentsPageAction.saveAndProceedToPatient(driver, properties, test);

			String belongsTo = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1, 2);
			action = "Patient Page - [Validate Patient Page]";
			appModules.ICON.PatientPageAction.validatePatientPage(driver, properties, test, belongsTo);
			
			action = "Patient Page - [Verify Patient Demographics]";
			appModules.ICON.PatientPageAction.verifyPatientInfo(driver, properties, test);
			
			if (!belongsTo.equalsIgnoreCase("Dependant")) {
				action = "Patient Page - [Enter Phone Number]";
				appModules.ICON.PatientPageAction.enterPhoneNumber(driver, properties, test);
				
				action = "Patient Page - [Save and Proceed to Review]";
				appModules.ICON.PatientPageAction.saveAndProceedToReview(driver, properties, test);
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5,  properties);
		return result;

	}
	
	public String ProceedToSubmitterAndEnterInfoTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,

			ExtentTest test, String result, String reportFolder) throws Exception {
		String action = "";
		try {
			result = "Pass";
			
			action = "Patient Page - [Save and Proceed to Submitter]";
			appModules.ICON.PatientPageAction.saveAndProceedToSubmitter(driver, properties, test);
			
			action = "Submitter Page - [Validate Submitter Page]";
			appModules.ICON.SubmitterPageAction.validateSubmitterPage(driver, properties, test);
			
			action = "Submitter Page - [Enter Submitter Info]";
			appModules.ICON.SubmitterPageAction.enterSubmitterInfo(driver, properties, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1, 1),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1, 2),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1, 3));
			
			action = "Submitter Page - [Save and Proceed to Review]";
			appModules.ICON.SubmitterPageAction.saveAndProceedToReview(driver, properties, test);
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}

		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;

	}
	
	public String SubmitImmunizationsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws Exception {
		String action = "";

		try {
			result = "Pass";

			action = "Review Page - [Submit Immunizations]";
			appModules.ICON.ReviewPageAction.submitImmunizations(driver, properties, test);
			Thread.sleep(properties.waitLong*2);
			action = "Submission Complete Page - [Map Reference Number]";
			appModules.ICON.SubmissionCompletePageAction.extractReferenceNumber(driver, properties, test, ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1, 1));

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + Client.ICONReferenceNumber + " - " + result,5, properties);
		return result;

	}
	
	public String Continue_SubmissionCompletePageTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws Exception {
		String action = "";
		try {
			result = "Pass";
			
			action = "Submission Complete Page - [Continue]";
			appModules.ICON.SubmissionCompletePageAction.navigateContinueButton(driver, properties, test);
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
						
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} 
		Util.printLog(test,action + " - " + result,5, properties);
		return result;

	}
	
	/*
	public String ExtractReferenceNumberTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,

			ExtentTest test, String result, String reportFolder) throws Exception {
		String action = "ICON.ExtractReferenceNumberTest";
		try {
			// Thread.sleep(60000);
			Boolean testPass = true;
			result = "Pass";			
			
			if (!dataRowNumber.matches("[0-9]+")) {
				throw new Exception("Action require test data [" + action + "]");
			}

			if (!ExcelUtils.getCurrentSheetName().equalsIgnoreCase(properties.environment)) {
				ExcelUtils.setExcelFile(properties.environment);
			}
			String clientInfoDataPath = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1);
			if (clientInfoDataPath.equalsIgnoreCase("NA")) {
				throw new Exception("Client Path is not provided");
			}

			String clientInfoTab = clientInfoDataPath.split(properties.paramsDelimiter)[0];
			int clientInfoRow = Integer.parseInt(clientInfoDataPath.split(properties.paramsDelimiter)[1]) - 1;
			ExcelUtils.setExcelFile(clientInfoTab);

			appModules.ICON.SubmissionCompletePageAction.extractReferenceNumber(driver,  properties, test);

			Util.printLog(test,action + " ICONReferenceNumber [" + Client.ICONReferenceNumber + "/" + ExcelUtils
					.setCellData(properties.testSuite, clientInfoRow, "ICONReferenceNumber", Client.ICONReferenceNumber)
					+ "]",6, properties);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;
	}
	
	public String VerifyAddressTypesTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.VerifyAddressTypesTest";
		try {
			// Thread.sleep(60000);
			// Boolean testPass = true;
			result = "Pass";

			appModules.ICON.YourAddressPageAction.verifyAddressTypes(driver,  properties, test);
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;

	}
	
	public String VerifyNavigateBackToPatientInfoPageTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.VerifyNavigateBackToPatientInfoPageTest";
		try {
			// Thread.sleep(60000);
			// Boolean testPass = true;
			result = "Pass";

			appModules.ICON.YourAddressPageAction.navigateBackToPatientInfoPage(driver,  properties, test);
			appModules.ICON.YourInfoPageAction.verifyYourInfoPage(driver,  properties, test);
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;

	}
	
	public String DownloadFile_SubmissionCompletePageTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.DownloadFile_SubmissionCompletePageTest";
		try {
			result = "Pass";

			appModules.ICON.SubmissionCompletePageAction.navigateDownloadPrintableFileButton(driver,  properties, test);
			appModules.BaseAction.clickAndSaveFileIE();
			
			File source = new File("C:/Users/malenkovva/Downloads/ICON_Confirmation_2017-06-23.pdf");
			File dest = new File(reportFolder + "/ICON_Confirmation_2017-06-23.pdf");
			Files.copy(source.toPath(), dest.toPath());
			Files.delete(source.toPath());
			
			if (!dataRowNumber.matches("[0-9]+")) {
				throw new Exception("Action require test data [" + action + "]");
			}

			Util.mapClientComplete(dataRowNumber, properties, ExcelUtils);
			
			HashMap<String,PDFValidations> validations = new HashMap<String,PDFValidations>();
			validations.put( Client.FirstName,appModules.BaseAction.PDFValidations.STRING_EXISTS);
			validations.put(Client.LastName,appModules.BaseAction.PDFValidations.STRING_EXISTS);
			validations.put( Client.Immunizations.get(0).ImmunizationBrand,appModules.BaseAction.PDFValidations.STRING_EXISTS);
			
			appModules.BaseAction.verifyPDF(dest.getCanonicalPath(), "ICON [SubmissionCompletePage - DownloadFile]", test, validations, properties);
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;

	}
	
	public String TakeQuickSurvey_SubmissionCompletePageTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.TakeQuickSurvey_SubmissionCompletePageTest";
		try {
			result = "Pass";

			appModules.ICON.SubmissionCompletePageAction.navigateTakeQuickSurveyButton(driver,  properties, test);

			action = "ICON [TakeQuickSurvey]";			
//			appModules.BaseAction.clickAllowOnesIE();
//			appModules.BaseAction.closeAlert(driver);
//			appModules.BaseAction.closeAlert(driver);
//			appModules.BaseAction.closeAlert(driver);			
			
			String currentUrl = driver.getCurrentUrl();
			if (appModules.BaseAction.waitForWindow(driver,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), properties)) {
				test.pass(action + " - switched");
			} else {
				test.fail(action + " - not switched");
			}
			BaseAction.takeScreenShot(action, test, driver, reportFolder);
			appModules.BaseAction.closeSubWindow(driver);			
			
			
			action = "ICON [SubmissionCompletePage]";
			if (!appModules.BaseAction.waitForWindow(driver, currentUrl, properties)) {
				throw new Exception(action + "Error: cannot switch to URL [" + currentUrl + "]");
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;

	}
	*/
	
	public String ReturnHome_SubmissionCompletePageTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.ReturnHome_SubmissionCompletePageTest";
		try {
			result = "Pass";
			
			appModules.ICON.SubmissionCompletePageAction.navigateReturnHomeButton(driver, properties, test);
			
			appModules.ICON.SubmissionCompletePageAction.navigateModalPersonalHealthInformationCloseButton(driver, properties, test);
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}finally {
			try {
				Thread.sleep(properties.waitShort);
				   for(String winHandle : driver.getWindowHandles()){
					   if (driver.switchTo().window(winHandle).getTitle().contains("Panorama Immunization")) {
					       driver.close();
					       break;
					   } 
					}
				   Thread.sleep(properties.waitShort);
				   for(String winHandle : driver.getWindowHandles()){
					   if (driver.switchTo().window(winHandle).getTitle().contains("Panorama")) {
					       driver.close();
					       break;
					   } 
					}
				   Thread.sleep(properties.waitShort);
				  for(String winHandle : driver.getWindowHandles()){
					   if (driver.switchTo().window(winHandle).getTitle().contains("Immunization Connect")) {
					       break;
					   } 
					}
			}catch(Exception e1) {}
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;

	}
}
