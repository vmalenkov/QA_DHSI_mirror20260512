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
	public String SubmitYourInfoTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.SubmitYourInfoTest";
		try {			
			result = "Pass";

			if (!dataRowNumber.matches("[0-9]+")) {
				throw new Exception("Action require test data [" + action + "]");
			}
			
			Util.generateClient(properties);
			Util.mapClient(dataRowNumber, properties, ExcelUtils);

			appModules.ICON.YourInfoPageAction.enterYourInfo(driver, properties, test,true);
			appModules.ICON.YourInfoPageAction.saveYourInfo(driver,  properties, test, properties.numberOfRetries);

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
	
	public String SubmitYourInfoSubmitterTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.SubmitYourInfoSubmitterTest";
		try {			
			result = "Pass";

			if (!dataRowNumber.matches("[0-9]+")) {
				throw new Exception("Action require test data [" + action + "]");
			}
			
			Util.generateClient(properties);
			Util.mapClient(dataRowNumber, properties, ExcelUtils);

			appModules.ICON.YourInfoPageAction.enterYourInfo(driver,  properties, test,false);
			appModules.ICON.DocumentsPageAction.saveAndProceedToReview(driver,  properties, test);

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
	
	public String VerifyYourInfoPageMandatoryFieldsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.VerifyYourInfoPageMandatoryFieldsTest";
		try {

			result = "Pass";

			appModules.ICON.YourInfoPageAction.saveYourInfo(driver,  properties, test, 1);
			appModules.ICON.YourInfoPageAction.verifyYourInfoPage_ErrorLebels(driver,  properties, test);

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
		Util.printLog(test,action + " - " + result,5,  properties);
		return result;

	}

	public String SubmitYourAddressTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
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

			Address address = Util.mapAddresses(dataRowNumber, properties, ExcelUtils);

			appModules.ICON.YourAddressPageAction.enterYourInfo(driver,  properties, test, address);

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

	public String SubmitImmEntryQuestionsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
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
			Util.mapClient(dataRowNumber, properties, ExcelUtils);
			// }

			appModules.ICON.ImmunizationsPageAction.enterImmEntryQuestions(driver,  properties, test);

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

	public String AddImmunizationsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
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

			if (Util.mapImmunizations(dataRowNumber, properties, ExcelUtils) < 1) {
				throw new Exception("Immunizations are not mapped");
			}

			for (Immunization immunization : Client.Immunizations) {
				appModules.ICON.ImmunizationsPageAction.openImmEntryModal(driver,  properties, test);

				appModules.ICON.ImmunizationsPageAction.enterImmunization(driver,  properties, test, immunization);
			}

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
		Util.printLog(test,action + " - " + result,5,  properties);
		return result;

	}

	public String SaveAndProceedToReviewTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws Exception {
		String action = "ICON.SaveAndProceedToReviewTest";
		try {
			result = "Pass";

			appModules.ICON.DocumentsPageAction.saveAndProceedToReview(driver,  properties, test);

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
		Util.printLog(test,action + " - " + result,5,  properties);
		return result;

	}
	
	public String SaveAndProceedToSubmitterTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws Exception {
		String action = "ICON.SaveAndProceedToSubmitterTest";
		try {
			result = "Pass";

			appModules.ICON.DocumentsPageAction.saveAndProceedToSubmitter(driver,  properties, test);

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
		Util.printLog(test,action + " - " + result,5,  properties);
		return result;

	}
	
	public String SaveAndProceedToDocumentsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws Exception {
		String action = "ICON.SaveAndProceedToDocumentsTest";
		try {
			result = "Pass";

			appModules.ICON.ImmunizationsPageAction.saveAndProceedToDocuments(driver,  properties, test,properties.numberOfRetries); //Properties.numberOfRetries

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

	public String SubmitImmunizationsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.SubmitImmunizationsTest";
		try {
			// Thread.sleep(60000);
			Boolean testPass = true;
			result = "Pass";

			appModules.ICON.ReviewPageAction.submitImmunizations(driver,  properties, test);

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
	
	public String UploadFile_DocumentPageTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "ICON.UploadFileDocumentPageTest";
		try {
			// Thread.sleep(60000);
			// Boolean testPass = true;
			result = "Pass";

			appModules.ICON.DocumentsPageAction.clickUploadFile(driver,  properties, test, "filePathName");
			appModules.BaseAction.selectFileToUpload(driver, test,ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,1), ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,2), "ICON", properties);
			appModules.ICON.DocumentsPageAction.verifyUploadFile(driver,  properties, test, "ICONDownloadPrintableSchedule.pdf");
			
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
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;

	}
}
