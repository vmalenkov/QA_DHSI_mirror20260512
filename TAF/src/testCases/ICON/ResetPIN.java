package testCases.ICON;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import pageObjects.BasePage;
import testCases.BaseTestCase;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class ResetPIN extends BaseTestCase {

	public String NavigateToResetPINTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "ICON.ResetPINTest";
		try {

			result = "Pass";

			action = "Welcome Page - [Navigate Get Started Modal]";
			appModules.ICON.WelcomePageAction.navigateGetStartedModal(driver, properties, test);
			
			action = "Get Started Modal - [Select Public Device]";
			appModules.ICON.WelcomePageAction.navigatePublicDevice(driver, properties, test);
			
			action = "AUP Page - [Validate AUP Page]";
			appModules.ICON.TermsOfUsePageAction.validateAUPPage(driver, properties, test);
			
			action = "[Welcome Page - Accept Use Policy]";
			appModules.ICON.TermsOfUsePageAction.acceptUsePolicy(driver, properties, test);
			
			Util.mapClient(dataRowNumber, properties, ExcelUtils);
			
			action = "[Verify Patient Page - Validate Verify Patient Page]";
			appModules.ICON.VerifyPatientPageAction.validateVerifyPatientPage(driver, properties, test);
			
			action = "[Verify Patient Page - Enter Patient OIID Info]";
			appModules.ICON.VerifyPatientPageAction.enterPatientOIIDInfo(driver, properties, test);
			
			action = "[OIID Enter PIN Page - Validate Enter PIN Page]";
			appModules.ICON.EnterPINPageAction.validateEnterPINPage(driver, properties, test, "OIID");
			
			action = "[OIID Enter PIN Page - Click Forget PIN]";
			appModules.ICON.EnterPINPageAction.clickForgetPIN(driver, properties, test);
			
			//action = "[OIID Forgot PIN Page - Validate Forgot PIN Page"";
			//appModules.ICON.EnterPINPageAction.validateForgotPINPage(driver, test);
			
			action = "[OIID Enter PIN Page - Enter Reset PIN Email]";
			appModules.ICON.EnterPINPageAction.enterResetPINEmail(driver, properties, test);
			
			action = "[OIID Enter PIN Page - Click Send Email to Reset PIN Button]";
			appModules.ICON.EnterPINPageAction.clickSendEmailToResetPIN(driver, properties, test);
			
			action = "[OIID Enter PIN Page - Click Send Email to Reset PIN Button]";
			appModules.ICON.EnterPINPageAction.returnHomeFromResetPIN(driver, properties, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
			
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;
	}
	
	public String NavigateToWebMail(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "ICON.NavigateToWebmailTest";
		try {

			result = "Pass";

			action = "ICON [Navigate To Reset PIN Webmail]";
			appModules.ICON.ResetPINAction.navigateToWebmail(driver, properties, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));
			
			action = "ICON [Validate Webmail Login Page]";
			appModules.ICON.ResetPINAction.validateLoginPage(driver, properties, test);
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
			
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;
	}
	
	/*public String VerifyWebmailPage(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "ICON.VerifyWebmailPageTest";
		try {

			result = "Pass";

			action = "ICON [Validate Webmail Login Page]";
			appModules.ICON.ResetPINAction.validateLoginPage(driver, test);
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5);
		return result;
	}*/
	
	public String LoginToWebmailTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "ICON.LoginToWebmailTest";
		try {

			result = "Pass";

			action = "ICON [Navigate To Emails]";
			appModules.ICON.ResetPINAction.navigateToEmails(driver, properties, test, 
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), 
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2));
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;
	}
	
	public String ResetPINTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "ICON.NavigateToResetPINTest";
		try {

			result = "Pass";

			action = "ICON [Navigate To Reset PIN Email]";
			appModules.ICON.ResetPINAction.navigateToResetPINEmail(driver, properties, test);
			
			action = "ICON [Click Reset PIN Button]";
			appModules.ICON.ResetPINAction.clickResetPIN(driver, properties, test);
			
			action = "ICON [Navigate to Reset PIN URL]";
			appModules.ICON.ResetPINAction.NavogateToSetNewPINURL(driver, properties, ExcelUtils, dataRowNumber, test);

			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;
	}
	
	public String VerifyNewPINTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "ICON.ResetNewPINTest";
		try {

			result = "Pass";

			action = "ICON [Validate Reset PIN Page]";
			appModules.ICON.SetNewPINPageAction.validateSetNewPINPage(driver, properties, test);
			
			action = "ICON [Reset PIN Page - set new PIN]";
			appModules.ICON.SetNewPINPageAction.SetNewPIN(driver, properties, test);
			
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
