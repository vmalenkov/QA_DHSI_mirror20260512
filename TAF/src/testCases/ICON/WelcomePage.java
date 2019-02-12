package testCases.ICON;

import java.awt.AWTException;
import java.io.IOException;
//import java.util.concurrent.TimeUnit;
import java.net.URL;
import java.util.HashMap;

import org.openqa.selenium.NoAlertPresentException;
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
import testCases.BaseTestCase;
//import appModules.EnterPINAction;
//import pageObjects.EnterPINPage;
//import pageObjects.UserPolicyPage;
import utility.ExcelUtils;
import utility.Properties;
import utility.ScreenShot;
import utility.Util;

public class WelcomePage extends BaseTestCase {

	public String NavigateWelcomePageTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "ICON.NavigateWelcomePageTest";
		try {
			// Thread.sleep(60000);
			// Boolean testPass = true;
			result = "Pass";

			appModules.ICON.WelcomePageAction.navigateWelcomePage(driver, properties, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));
					// driver.navigate().to(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,
					// 1));

			// test.pass(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,
			// 3) + " - navigated");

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

	public String VerifyWelcomePagePHUDetailsTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "ICON.VerifyWelcomePagePHUDetailsTest";
		try {
			result = "Pass";

			appModules.ICON.WelcomePageAction.verifyWellcomePage_PHULogo(driver, properties, test);

			appModules.ICON.WelcomePageAction.verifyWellcomePage_PHUName(driver, properties, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));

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

	public String VerifyWelcomePageStructureTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "ICON.VerifyWelcomePageStructureTest";
		try {
			result = "Pass";

			appModules.ICON.WelcomePageAction.verifyWellcomePage_Sections(driver, properties, test);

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

	public String VerifyWelcomePageHyperlinksTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "ICON.VerifyWelcomePageHyperlinksTest";
		try {
			result = "Pass";

			appModules.ICON.WelcomePageAction.verifyWellcomePage_Hyperlinks(driver, properties, test);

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

	public String VerifyPHUHomePageTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "ICON.VerifyPHUHomePageTest";
		try {
			result = "Pass";

			appModules.ICON.WelcomePageAction.verifyPHUHomePageNavigate(driver, properties, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), reportFolder);
			appModules.BaseAction.closeSubWindow(driver);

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

	public String VerifyNavigateImmunizationSchoolsPupilActLinkTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,
			ExtentReports report, ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "ICON.VerifyNavigateImmunizationSchoolsPupilActLinkTest";
		try {
			result = "Pass";

			appModules.ICON.WelcomePageAction.navigateImmunizationSchoolsPupilActLink(driver, properties, test);

			action = "ICON [Immunization of School Pupils Act, R.S.O. 1990, c. I.1]";
			String currentUrl = driver.getCurrentUrl();
			if (appModules.BaseAction.waitForWindow(driver,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), properties)) {
				test.pass(action + " - switched");
			} else {
				test.fail(action + " - not switched");
			}
			BaseAction.takeScreenShot(action, test, driver, reportFolder);
			appModules.BaseAction.closeSubWindow(driver);
			action = "ICON [WelcomePage]";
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

	public String VerifyNavigateChildCareActLinkTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "ICON.VerifyNavigateChildCareActLinkTest";
		try {
			result = "Pass";

			appModules.ICON.WelcomePageAction.navigateChildCareActLink(driver, properties, test);

			action = "ICON [Child Care and Early Years Act, 2014, S.O. 2014, c. 11, Sched. 1]";
			String currentUrl = driver.getCurrentUrl();
			if (appModules.BaseAction.waitForWindow(driver,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), properties)) {
				test.pass(action + " - switched");
			} else {
				test.fail(action + " - not switched");
			}
			BaseAction.takeScreenShot(action, test, driver, reportFolder);
			appModules.BaseAction.closeSubWindow(driver);
			action = "ICON [WelcomePage]";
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

	public String VerifyNavigateDownloadPrintableScheduleLinkTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber,
			ExtentReports report, ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "ICON.VerifyNavigateDownloadPrintableScheduleLinkTest";
		try {
			result = "Pass";

			appModules.ICON.WelcomePageAction.navigateDownloadPrintableScheduleLink(driver, properties, test);

			action = "ICON [Download Printable Schedule]";
			String currentUrl = driver.getCurrentUrl();
			if (appModules.BaseAction.waitForWindow(driver,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), properties)) {
				test.pass(action + " - switched");
				HashMap<String,PDFValidations> validations = new HashMap<String,PDFValidations>();
				validations.put(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2),PDFValidations.REGEX_EXISTS);
				BaseAction.verifyPDF(BaseAction.takePDF(new URL(driver.getCurrentUrl()), action, test, reportFolder),
						action, test, validations, properties);

			} else {
				test.fail(action + " - not switched");
			}

			appModules.BaseAction.closeSubWindow(driver);
			action = "ICON [WelcomePage - return]";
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

	public String VerifyNavigateViewYellowCardLinkTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "ICON.VerifyNavigateViewYellowCardLinkTest";
		try {
			result = "Pass";

			appModules.ICON.WelcomePageAction.navigateViewYellowCardLink(driver, properties, test, reportFolder);
			appModules.ICON.WelcomePageAction.verifyModalPopup(driver, properties, test, reportFolder);
			appModules.ICON.WelcomePageAction.closeModalPopup(driver, properties, test);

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

	public String VerifyNavigateScrollToTopLinkTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "ICON.VerifyNavigateScrollToTopLinkTest";
		try {
			result = "Pass";

			appModules.ICON.WelcomePageAction.navigateScrollToTopButton(driver, properties, test, reportFolder);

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

	public String VerifyNavigatePHUPhoneLinkTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "ICON.VerifyNavigatePHUPhoneLinkTest";
		try {
			result = "Pass";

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
				ScreenShot.TakeScreenShot(driver, reportFolder + "/" + action + ".png");
				test.addScreenCaptureFromPath(action + ".png");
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

			appModules.ICON.WelcomePageAction.navigateCheckUpcomingImmButton(driver, properties, test);
			appModules.ICON.WelcomePageAction.verifyModalPopup(driver, properties, test, reportFolder);
			appModules.ICON.WelcomePageAction.closeModalPopup(driver, properties, test);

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

	public String VerifyNavigateLearnMoreLinkTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report,
			ExtentTest test, String result, String reportFolder) throws IOException {
		String action = "ICON.VerifyNavigateLearnMoreLinkTest";
		try {
			result = "Pass";

			appModules.ICON.WelcomePageAction.navigateLearnMoreLink(driver, properties, test, reportFolder);
			appModules.ICON.WelcomePageAction.closeModalLearnMore(driver, properties, test);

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

			appModules.ICON.WelcomePageAction.navigateOntarioImmunizationIDandPINLink(driver, properties, test, reportFolder);
			appModules.ICON.WelcomePageAction.closeModalLearnMore(driver, properties, test);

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

			appModules.ICON.WelcomePageAction.navigateAuthSubmitImmButton(driver, properties, test);
			appModules.ICON.WelcomePageAction.verifyModalPopup(driver, properties, test, reportFolder);
			appModules.ICON.WelcomePageAction.closeModalPopup(driver, properties, test);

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

			appModules.ICON.WelcomePageAction.navigateImmSubmit(driver, properties, test);
			//appModules.ICON.WelcomePageAction.navigateModalMySelfButton(driver, test);
			appModules.ICON.WelcomePageAction.acceptModalUsePolicy(driver, properties, test);
			appModules.ICON.TwoOptionsPageAction.navigateSubmitForMyself(driver, properties, test);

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
	
	public String NavigateAnonSubmitDependentTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "ICON.NavigateAnonSubmitDependentTest";
		try {

			result = "Pass";

			appModules.ICON.WelcomePageAction.navigateImmSubmit(driver, properties, test);
			//appModules.ICON.WelcomePageAction.navigateModalDependentButton(driver, test);
			appModules.ICON.WelcomePageAction.acceptModalUsePolicy(driver, properties, test);
			appModules.ICON.TwoOptionsPageAction.navigateSubmitForDependent(driver, properties, test);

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
	
	public String DeclineUsePolicyTest(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "ICON.DeclineUsePolicyTest";
		try {

			result = "Pass";

			appModules.ICON.WelcomePageAction.navigateImmSubmit(driver, properties, test);
			//appModules.ICON.WelcomePageAction.navigateModalMySelfButton(driver, test);
			appModules.ICON.WelcomePageAction.declineModalUsePolicy(driver, properties, test);
			appModules.ICON.WelcomePageAction.verifyWellcomePage_Sections(driver, properties, test);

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
