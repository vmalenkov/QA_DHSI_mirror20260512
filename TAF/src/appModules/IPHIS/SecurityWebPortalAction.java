package appModules.IPHIS;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import pageObjects.Panorama.SecurityWebPortalPage;
import pageObjects.IPHIS.IAcceptPg;
import utility.Properties;

import com.aventstack.extentreports.Status;

public class SecurityWebPortalAction extends BaseAction {
	public static void ClickIAcept(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.IPHIS.IAcceptPg IAcceptPg = (IAcceptPg) BasePage.getWebPage(pageObjects.IPHIS.IAcceptPg.PAGE,
					driver);

			action = "LoginPage [User Acceptance - I Accept Button]";
			IAcceptPg.click_IAcceptButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void Login(WebDriver driver, Properties properties, ExtentTest test, String user, String psw)
			throws Exception {
		String action = "";

		try {
			pageObjects.IPHIS.LogonPg LogonPg = (pageObjects.IPHIS.LogonPg) BasePage
					.getWebPage(pageObjects.IPHIS.LogonPg.PAGE, driver);

			action = "LoginPage_DTE [Login Credentials - User Name]";
			if (LogonPg.verifyPresent_UsernameTextBox(driver, properties) != null) {
				LogonPg.fill_UsernameTextBox(user, 0);
				String user_act = LogonPg.getText_UsernameTextBox(); 
				if (user_act.equalsIgnoreCase(user)) {
					test.pass(action + " - filled");
				} else {
					test.fail(action + " - not filled, expected [" + user + "] - actual ["
							+ LogonPg.getText_UsernameTextBox() + "]");
				}
			} else {
				test.fail(action + " - object is not available");
			}

			action = "LoginPage_DTE [Login Credentials - Password]";
			if (LogonPg.verifyPresent_PasswordTextBox(driver, properties) != null) {
				LogonPg.fill_PasswordTextBox(psw, 0);
				String psw_act = LogonPg.getText_PasswordTextBox(); 
				if (psw_act.equalsIgnoreCase(psw)) {
					test.pass(action + " - filled");
				} else {
					test.fail(action + " - not filled, expected [" + psw + "] - actual ["
							+ LogonPg.getText_PasswordTextBox() + "]");
				}
			} else {
				test.fail(action + " - object is not available");
			}

			if (test.getStatus() == Status.PASS) {
				action = "LoginPage_DTE [Login Credentials - Logon Button]";
				if (LogonPg.verifyPresent_LogonButton(driver, properties) != null) {
					LogonPg.click_LogonButton(properties);
					test.pass(action + " - clicked");
				} else {
					test.fail(action + " - object is not available");
				}
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectHealthUnit(WebDriver driver, Properties properties, ExtentTest test, String hu)
			throws Exception {
		String action = "";

		try {
			if (!hu.equalsIgnoreCase("NA")) {
				pageObjects.IPHIS.LogonPg LogonPg = (pageObjects.IPHIS.LogonPg) BasePage
						.getWebPage(pageObjects.IPHIS.LogonPg.PAGE, driver);

				action = "LoginPage_DTE [Health Unit]";
				if (LogonPg.verifyPresent_HealthUnitDropDown(driver, properties) != null) {
					LogonPg.select_HealthUnitDropDown(hu, properties);
					test.pass(action + " - selected");

				} else {
					test.fail(action + " - object is not available");
				}
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	public static void NavigateHealthUnitNext(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";

		try {
			
				pageObjects.IPHIS.LogonPg LogonPg = (pageObjects.IPHIS.LogonPg) BasePage
						.getWebPage(pageObjects.IPHIS.LogonPg.PAGE, driver);

				action = "LoginPage_DTE [Health Unit Next Button]";
				if (LogonPg.verifyPresent_NextButton(driver, properties) != null) {
					LogonPg.click_NextButton(properties);
					test.pass(action + " - clicked");

				} else {
					test.fail(action + " - object is not available");
				}
			

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateLogonPg(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.IPHIS.LogonPg LogonPg = (pageObjects.IPHIS.LogonPg) BasePage
					.getWebPage(pageObjects.IPHIS.LogonPg.PAGE, driver);

			action = "LogonPg [UsernameTextBox]";
			if (LogonPg.verifyPresent_UsernameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "LogonPg [PasswordTextBox]";
			if (LogonPg.verifyPresent_PasswordTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "LogonPg [LogonButton]";
			if (LogonPg.verifyPresent_LogonButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			if (test.getStatus() != Status.PASS) {
				BaseAction.takeScreenShot(action, test, driver, reportFolder);
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
}
