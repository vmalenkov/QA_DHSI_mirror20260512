package testCases.ICON;

import java.io.IOException;
//import java.util.concurrent.TimeUnit;
import java.net.URL;
import java.util.HashMap;

//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WindowType;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import appModules.BaseAction.PDFValidations;
//import appModules.ICON.commented;
import testCases.BaseTestCase;
//import appModules.EnterPINAction;
//import pageObjects.EnterPINPage;
//import pageObjects.UserPolicyPage;
import utility.ExcelUtils;
import utility.Properties;
import utility.ScreenShot;
import utility.Util;

public class WelcomePage extends BaseTestCase {

	public static String parentWindow = null;
	public String NavigateWelcomePageTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		
		String action = "";
		try {
			// Thread.sleep(60000);
			// Boolean testPass = true;
			result = "Pass";
			
			//driver.switchTo().newWindow(WindowType.TAB);
			action = "ICON [Navigate To Welcome Page]";
			appModules.ICON.WelcomePageAction.navigateWelcomePage(driver, properties, test,

					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));
			properties.host = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1).split("/")[0];
					// driver.navigate().to(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,
					// 1));

			// test.pass(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,
			// 3) + " - navigated");

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			parentWindow = driver.getWindowHandle();
			
			//Util.closeTabsExceptCurrent(driver);
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;

	}

	public String VerifyWelcomePagePHUTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,

			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "ICON.VerifyWelcomePagePHUTest";
		try {
			result = "Pass";

			action = "Welcome Page - [Verify PHU Logo]";
			appModules.ICON.WelcomePageAction.verifyWelcomePage_PHULogo(driver, properties, test);

			action = "Welcome Page - [Verify PHU Name]";
			appModules.ICON.WelcomePageAction.verifyWelcomePage_PHUName(driver, properties, test,

					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));

			action = "Welcome Page - [Verify PHU Home Page]";
			appModules.ICON.WelcomePageAction.verifyPHUHomePageNavigate(driver, properties, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), reportFolder);
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;

	}

	public String VerifyWelcomePageStructureTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "ICON.VerifyWelcomePageStructureTest";
		try {
			result = "Pass";

			action = "Welcome Page - [Verify Page Sections]";
			appModules.ICON.WelcomePageAction.verifyWelcomePage_Sections(driver, properties, test);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;

	}

	public String VerifyWelcomePageHyperlinksTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "ICON.VerifyWelcomePageHyperlinksTest";
		try {
			result = "Pass";

			action = "Welcome Page - [Validate Hyperlinks]";
			appModules.ICON.WelcomePageAction.validateWelcomePage_Hyperlinks(driver, properties, test);
			
			
			action = "Welcome Page - [Immunization of School Pupils Act, R.S.O. 1990, c. I.1]";

			String currentUrl = driver.getCurrentUrl();
			appModules.ICON.WelcomePageAction.navigateImmunizationSchoolsPupilActLink(driver, properties, test);
			
			if (appModules.BaseAction.waitForWindow(driver,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), properties)) {
				test.pass(action + " - switched");
			} else {
				test.fail(action + " - not switched");
			}
			
			appModules.BaseAction.closeSubWindow(driver);
			action = "ICON [WelcomePage]";
			if (!appModules.BaseAction.waitForWindow(driver, currentUrl, properties)) {
				throw new Exception(action + "Error: cannot switch to URL [" + currentUrl + "]");
			}
			
			action = "Welcome Page - [Child Care and Early Years Act, 2014, S.O. 2014, c. 11, Sched. 1]";
			appModules.ICON.WelcomePageAction.navigateChildCareActLink(driver, properties, test);
			if (appModules.BaseAction.waitForWindow(driver,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2), properties)) {

				test.pass(action + " - switched");
			} else {
				test.fail(action + " - not switched");
			}
			
			appModules.BaseAction.closeSubWindow(driver);
			action = "ICON [WelcomePage]";
			if (!appModules.BaseAction.waitForWindow(driver, currentUrl, properties)) {
				throw new Exception(action + "Error: cannot switch to URL [" + currentUrl + "]");
			}

			
			
			action = "Welcome Page - [Download Printable Schedule]";
			appModules.ICON.WelcomePageAction.navigateDownloadPrintableScheduleLink(driver, properties, test);

			if (appModules.BaseAction.waitForWindow(driver,
				ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3), properties)) {

				test.pass(action + " - switched");
				HashMap<String,PDFValidations> validations = new HashMap<String,PDFValidations>();
				validations.put(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4),PDFValidations.REGEX_EXISTS);
				BaseAction.verifyPDF(BaseAction.takePDF(new URL(driver.getCurrentUrl()), action, test, reportFolder),
						action, test, validations, properties);

				appModules.BaseAction.closeSubWindow(driver);
				action = "ICON [WelcomePage - return]";
				if (!appModules.BaseAction.waitForWindow(driver, currentUrl, properties)) {
					throw new Exception(action + "Error: cannot switch to URL [" + currentUrl + "]");
				}
				
			} else {
				test.fail(action + " - not switched");
			}

			action = "Welcome Page - [Verify Scroll To Top Button]";
			appModules.ICON.WelcomePageAction.navigateScrollToTopButton(driver, properties, test, reportFolder);
			
			action = "Welcome Page - [Verify PHU Phone Link]";
			appModules.ICON.WelcomePageAction.validatePHUPhoneLink(driver, properties, test, reportFolder);
			// appModules.ICON.WelcomePageAction.navigatePHUPhoneLink(driver,
			// test, reportFolder);

			// Thread.sleep(Properties.waitShort);
			// try{
			// driver.switchTo().alert().accept();
			// test.pass("ICON [WelcomePage - PHUPhone Link] - Popup found");
			// }catch (NoAlertPresentException ex) {
			// test.warning("ICON [WelcomePage - PHUPhone Link] - Popup not
			// found");
			// }
			// if(appModules.BaseAction.closeAlert(driver)){
			// test.pass("ICON [WelcomePage - PHUPhone Link] - Popup found");
			// }else{
			// test.warning("ICON [WelcomePage - PHUPhone Link] - Popup not
			// found");
			// }
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;

	}

	public String VerifyLanguageSelectLinkTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "ICON.VerifyLanguageSelectLinkTest";
		try {
			result = "Pass";
			appModules.ICON.WelcomePageAction.verifyLanguageSelectLink(driver, properties, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2), reportFolder);
			appModules.ICON.WelcomePageAction.verifyLanguageSelectLink(driver, properties, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), reportFolder);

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

	public String VerifyNavigateGetStartedModalTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "ICON.VerifyNavigateGetStartedModalTest";
		try {
			result = "Pass";

			appModules.ICON.WelcomePageAction.navigateGetStartedModal(driver, properties, test);
			appModules.ICON.WelcomePageAction.navigatePersonalDevice(driver, properties, test);
			driver.navigate().back();
			appModules.ICON.WelcomePageAction.navigateGetStartedModal(driver, properties, test);
			appModules.ICON.WelcomePageAction.navigatePublicDevice(driver, properties, test);
			driver.navigate().back();
			
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;
	}
	
	public String VerifyNavigateCheckUpcomingImmLinkTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "ICON.VerifyNavigateCheckUpcomingImmLinkTest";
		try {
			result = "Pass";

			/*appModules.ICON.WelcomePageAction.navigateCheckUpcomingImmButton(driver, test);
			appModules.ICON.WelcomePageAction.verifyModalPopup(driver, test, reportFolder);
			appModules.ICON.WelcomePageAction.closeModalPopup(driver, test);
*/
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;
	}

	public String VerifyNavigateLearnMoreLinkTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "ICON.VerifyNavigateLearnMoreLinkTest";
		try {
			result = "Pass";

			/*appModules.ICON.WelcomePageAction.navigateLearnMoreLink(driver, test, reportFolder);
			appModules.ICON.WelcomePageAction.closeModalLearnMore(driver, test);
*/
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

	public String VerifyNavigateOntarioImmunizationIDandPINLinkTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,
			ExtentReports report, ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "ICON.VerifyNavigateOntarioImmunizationIDandPINLinkTest";
		try {
			result = "Pass";

			/*appModules.ICON.WelcomePageAction.navigateOntarioImmunizationIDandPINLink(driver, test, reportFolder);
			appModules.ICON.WelcomePageAction.closeModalLearnMore(driver, test);
*/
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
	
	public String VerifyNavigateAuthSubmitImmLinkTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,

			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "ICON.VerifyNavigateCheckUpcomingImmLinkTest";
		try {
			result = "Pass";

			/*appModules.ICON.WelcomePageAction.navigateAuthSubmitImmButton(driver, test);
			appModules.ICON.WelcomePageAction.verifyModalPopup(driver, test, reportFolder);
			appModules.ICON.WelcomePageAction.closeModalPopup(driver, test);
*/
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

	public String NavigateAnonSubmitMySelfTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "ICON.NavigateAnonSubmitMySelfTest";
		try {

			result = "Pass";
			/*appModules.ICON.WelcomePageAction.navigateImmSubmit(driver, test);
			//appModules.ICON.WelcomePageAction.navigateModalMySelfButton(driver, test);
			appModules.ICON.WelcomePageAction.acceptModalUsePolicy(driver, test);
			appModules.ICON.TwoOptionsPageAction.navigateSubmitForMyself(driver, test);
*/
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;

	}
	
	public String NavigateTermsOfUseTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "ICON.VerifyNavigateReadTermsOfUseTest";
		try {
			Util.initResultSwitch(true);
			result = "Pass";

			action = "Welcome Page - [Navigate Get Started Modal]";
			appModules.ICON.WelcomePageAction.navigateGetStartedModal(driver, properties, test);
			
			action = "Get Started Modal - [Select Public Device]";
			appModules.ICON.WelcomePageAction.navigatePublicDevice(driver, properties, test);
			
			action = "AUP Page - [Validate AUP Page]";
			appModules.ICON.TermsOfUsePageAction.validateAUPPage(driver, properties, test);
//			commented for TPH Jun 22, 2022
//			String currentUrl = driver.getCurrentUrl();
//			action = "AUP Page - [Read Terms of Use Link]";
//			appModules.ICON.TermsOfUsePageAction.navigateReadTermsOfUse(driver, properties, test);
//
//			action = "ICON [Read Terms Of Use]";
//			if (appModules.BaseAction.waitForWindow(driver,
//					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), properties)) {
//				test.pass(action + " - switched");
//			} else {
//				test.fail(action + " - not switched");
//			}
//			
//			appModules.BaseAction.closeSubWindow(driver);
//			action = "ICON [WelcomePage]";
//			if (!appModules.BaseAction.waitForWindow(driver, currentUrl.replace("?", "\\?"  ), properties)) {
//				throw new Exception(action + "Error: cannot switch to URL [" + currentUrl + "]");
//			}

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;

	}
	
	public String DeclineUsePolicyTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "ICON.DeclineUsePolicyTest";
		try {

			result = "Pass";

			action = "Welcome Page - [Decline Use Policy]";
			appModules.ICON.TermsOfUsePageAction.declineUsePolicy(driver, properties, test);
			
			action = "Welcome Page - [Verify Welcome Page Sections]";
			appModules.ICON.WelcomePageAction.verifyWelcomePage_Sections(driver, properties, test);

			driver.navigate().back();
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5, properties);
		return result;
	}

	public String NavigateVerifyPatientTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "ICON.NavigateVerifyPatientTest";
		try {

			result = "Pass";
			
			action = "[Welcome Page - Accept Use Policy]";
			appModules.ICON.TermsOfUsePageAction.acceptUsePolicy(driver, properties, test);
			
			/*appModules.ICON.WelcomePageAction.navigateImmSubmit(driver, test);
			//appModules.ICON.WelcomePageAction.navigateModalDependentButton(driver, test);
			appModules.ICON.WelcomePageAction.acceptModalUsePolicy(driver, test);
			appModules.ICON.TwoOptionsPageAction.navigateSubmitForDependent(driver, test);
			 */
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
