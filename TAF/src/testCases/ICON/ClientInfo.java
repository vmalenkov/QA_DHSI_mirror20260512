package testCases.ICON;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import ae.common.data.Address;
import ae.common.data.Client;
import ae.common.data.Immunization;
import appModules.BaseAction;
import appModules.BaseAction.PDFValidations;
import testCases.BaseTestCase;
import utility.ExcelUtils;
import utility.Properties;
import utility.ScreenShot;
import utility.Util;

public class ClientInfo extends BaseTestCase {
	// private static Client client;
	public String SubmitYourInfoTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.SubmitYourInfoTest";
		try {			
			result = "Pass";

			if (!dataRowNumber.matches("[0-9]+")) {
				throw new Exception("Action require test data [" + action + "]");
			}
			
			Util.generateClient();
			Util.mapClient(dataRowNumber);

			appModules.ICON.YourInfoPageAction.enterYourInfo(driver, test,true);
			appModules.ICON.YourInfoPageAction.saveYourInfo(driver, test, Properties.numberOfRetries);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5);
		return result;

	}
	
	public String SubmitYourInfoSubmitterTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.SubmitYourInfoSubmitterTest";
		try {			
			result = "Pass";

			if (!dataRowNumber.matches("[0-9]+")) {
				throw new Exception("Action require test data [" + action + "]");
			}
			
			Util.generateClient();
			Util.mapClient(dataRowNumber);

			appModules.ICON.YourInfoPageAction.enterYourInfo(driver, test,false);
			appModules.ICON.DocumentsPageAction.saveAndProceedToReview(driver, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5);
		return result;

	}
	
	public String VerifyYourInfoPageMandatoryFieldsTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.VerifyYourInfoPageMandatoryFieldsTest";
		try {

			result = "Pass";

			appModules.ICON.YourInfoPageAction.saveYourInfo(driver, test, 1);
			appModules.ICON.YourInfoPageAction.verifyYourInfoPage_ErrorLebels(driver, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5);
		return result;

	}

	public String SubmitYourAddressTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.SubmitYourAddressTest";
		try {
			// Thread.sleep(60000);
			Boolean testPass = true;
			result = "Pass";

			if (!dataRowNumber.matches("[0-9]+")) {
				throw new Exception("Action require test data [" + action + "]");
			}

			// if(client == null){client = new Client();}

			Address address = Util.mapAddresses(dataRowNumber);

			appModules.ICON.YourAddressPageAction.enterYourInfo(driver, test, address);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5);
		return result;

	}

	public String SubmitImmEntryQuestionsTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws Exception {
		String action = "ICON.SubmitImmEntryQuestionsTest";
		try {
			// Thread.sleep(60000);
			Boolean testPass = true;
			result = "Pass";

			if (!dataRowNumber.matches("[0-9]+")) {
				throw new Exception("Action require test data [" + action + "]");
			}

			// if (client == null) {
			if (!dataRowNumber.matches("[0-9]+")) {
				throw new Exception("Action require test data [" + action + "]");
			}
			Util.mapClient(dataRowNumber);
			// }

			appModules.ICON.ImmunizationsPageAction.enterImmEntryQuestions(driver, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5);
		return result;

	}

	public String AddImmunizationsTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.AddImmunizationsTest";
		try {
			// Thread.sleep(60000);
			Boolean testPass = true;
			result = "Pass";

			if (!dataRowNumber.matches("[0-9]+")) {
				throw new Exception("Action require test data [" + action + "]");
			}

			// if(client == null){client = new Client();}

			if (Util.mapImmunizations(dataRowNumber) < 1) {
				throw new Exception("Immunizations are not mapped");
			}

			for (Immunization immunization : Client.Immunizations) {
				appModules.ICON.ImmunizationsPageAction.openImmEntryModal(driver, test);

				appModules.ICON.ImmunizationsPageAction.enterImmunization(driver, test, immunization);
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5);
		return result;

	}

	public String SaveAndProceedToReviewTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws Exception {
		String action = "ICON.SaveAndProceedToReviewTest";
		try {
			result = "Pass";

			appModules.ICON.DocumentsPageAction.saveAndProceedToReview(driver, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5);
		return result;

	}
	
	public String SaveAndProceedToSubmitterTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws Exception {
		String action = "ICON.SaveAndProceedToSubmitterTest";
		try {
			result = "Pass";

			appModules.ICON.DocumentsPageAction.saveAndProceedToSubmitter(driver, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5);
		return result;

	}
	
	public String SaveAndProceedToDocumentsTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws Exception {
		String action = "ICON.SaveAndProceedToDocumentsTest";
		try {
			result = "Pass";

			appModules.ICON.ImmunizationsPageAction.saveAndProceedToDocuments(driver, test,Properties.numberOfRetries); //Properties.numberOfRetries

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5);
		return result;

	}

	public String SubmitImmunizationsTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.SubmitImmunizationsTest";
		try {
			// Thread.sleep(60000);
			Boolean testPass = true;
			result = "Pass";

			appModules.ICON.ReviewPageAction.submitImmunizations(driver, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5);
		return result;

	}

	public String ExtractReferenceNumberTest(WebDriver driver, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws Exception {
		String action = "ICON.ExtractReferenceNumberTest";
		try {
			// Thread.sleep(60000);
			Boolean testPass = true;
			result = "Pass";			
			
			if (!dataRowNumber.matches("[0-9]+")) {
				throw new Exception("Action require test data [" + action + "]");
			}

			if (!ExcelUtils.getCurrentSheetName().equalsIgnoreCase(Properties.environment)) {
				ExcelUtils.setExcelFile(Properties.environment);
			}
			String clientInfoDataPath = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1);
			if (clientInfoDataPath.equalsIgnoreCase("NA")) {
				throw new Exception("Client Path is not provided");
			}

			String clientInfoTab = clientInfoDataPath.split(Properties.paramsDelimiter)[0];
			int clientInfoRow = Integer.parseInt(clientInfoDataPath.split(Properties.paramsDelimiter)[1]) - 1;
			ExcelUtils.setExcelFile(clientInfoTab);

			appModules.ICON.SubmissionCompletePageAction.extractReferenceNumber(driver, test);

			Util.printLog(test,action + " ICONReferenceNumber [" + Client.ICONReferenceNumber + "/" + ExcelUtils
					.setCellData(Properties.testSuite, clientInfoRow, "ICONReferenceNumber", Client.ICONReferenceNumber)
					+ "]",6);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5);
		return result;
	}
	
	public String VerifyAddressTypesTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.VerifyAddressTypesTest";
		try {
			// Thread.sleep(60000);
			// Boolean testPass = true;
			result = "Pass";

			appModules.ICON.YourAddressPageAction.verifyAddressTypes(driver, test);
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5);
		return result;

	}
	
	public String VerifyNavigateBackToPatientInfoPageTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.VerifyNavigateBackToPatientInfoPageTest";
		try {
			// Thread.sleep(60000);
			// Boolean testPass = true;
			result = "Pass";

			appModules.ICON.YourAddressPageAction.navigateBackToPatientInfoPage(driver, test);
			appModules.ICON.YourInfoPageAction.verifyYourInfoPage(driver, test);
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5);
		return result;

	}
	
	public String UploadFile_DocumentPageTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.UploadFileDocumentPageTest";
		try {
			// Thread.sleep(60000);
			// Boolean testPass = true;
			result = "Pass";

			appModules.ICON.DocumentsPageAction.clickUploadFile(driver, test, "filePathName");
			appModules.BaseAction.selectFileToUpload(driver, test,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,1), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,2), "ICON");
			appModules.ICON.DocumentsPageAction.verifyUploadFile(driver, test, "ICONDownloadPrintableSchedule.pdf");
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5);
		return result;

	}
	
	public String DownloadFile_SubmissionCompletePageTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.DownloadFile_SubmissionCompletePageTest";
		try {
			result = "Pass";

			appModules.ICON.SubmissionCompletePageAction.navigateDownloadPrintableFileButton(driver, test);
			appModules.BaseAction.clickAndSaveFileIE();
			
			File source = new File("C:/Users/malenkovva/Downloads/ICON_Confirmation_2017-06-23.pdf");
			File dest = new File(reportFolder + "/ICON_Confirmation_2017-06-23.pdf");
			Files.copy(source.toPath(), dest.toPath());
			Files.delete(source.toPath());
			
			if (!dataRowNumber.matches("[0-9]+")) {
				throw new Exception("Action require test data [" + action + "]");
			}

			Util.mapClientComplete(dataRowNumber);
			
			HashMap<String,PDFValidations> validations = new HashMap<String,PDFValidations>();
			validations.put( Client.FirstName,appModules.BaseAction.PDFValidations.STRING_EXISTS);
			validations.put(Client.LastName,appModules.BaseAction.PDFValidations.STRING_EXISTS);
			validations.put( Client.Immunizations.get(0).ImmunizationBrand,appModules.BaseAction.PDFValidations.STRING_EXISTS);
			
			appModules.BaseAction.verifyPDF(dest.getCanonicalPath(), "ICON [SubmissionCompletePage - DownloadFile]", test, validations);
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		} finally {
			// ExcelUtils.setExcelFile(Properties.testSuite, "TestCases");
		}
		Util.printLog(test,action + " - " + result,5);
		return result;

	}
	
	public String TakeQuickSurvey_SubmissionCompletePageTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.TakeQuickSurvey_SubmissionCompletePageTest";
		try {
			result = "Pass";

			appModules.ICON.SubmissionCompletePageAction.navigateTakeQuickSurveyButton(driver, test);

			action = "ICON [TakeQuickSurvey]";			
//			appModules.BaseAction.clickAllowOnesIE();
//			appModules.BaseAction.closeAlert(driver);
//			appModules.BaseAction.closeAlert(driver);
//			appModules.BaseAction.closeAlert(driver);			
			
			String currentUrl = driver.getCurrentUrl();
			if (appModules.BaseAction.waitForWindow(driver,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1))) {
				test.pass(action + " - switched");
			} else {
				test.fail(action + " - not switched");
			}
			BaseAction.takeScreenShot(action, test, driver, reportFolder);
			appModules.BaseAction.closeSubWindow(driver);			
			
			
			action = "ICON [SubmissionCompletePage]";
			if (!appModules.BaseAction.waitForWindow(driver, currentUrl)) {
				throw new Exception(action + "Error: cannot switch to URL [" + currentUrl + "]");
			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5);
		return result;

	}
	
	public String ReturnHome_SubmissionCompletePageTest(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.ReturnHome_SubmissionCompletePageTest";
		try {
			result = "Pass";
			
			appModules.ICON.SubmissionCompletePageAction.navigateReturnHomeButton(driver, test);
			
			appModules.ICON.SubmissionCompletePageAction.navigateModalPersonalHealthInformationCloseButton(driver, test);
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5);
		return result;

	}
}
