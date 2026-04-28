package appModules.Panorama;

import java.time.Duration;

import org.openqa.selenium.ElementNotVisibleException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

//import org.sikuli.script.FindFailed;
//import org.sikuli.script.Screen;
//import org.sikuli.script.Pattern;

public class IMMAction extends BaseAction {

	public static void ValidatePage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.IMMPage IMM_Page = (pageObjects.Panorama.IMMPage) BasePage
					.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			Util.initResultSwitch(true);

			action = "IMMPage [PageTitle]";
			if (IMM_Page.verifyPresent_ImmunizationLabel(driver, properties) != null) {
				if (IMM_Page.verifyText_ImmunizationLabel(IMM_Page.defaultvalue_ImmunizationLabel())) {
					test.pass(action + " - verified");
				} else {
					test.fail(action + " - Title [" + IMM_Page.getText_ImmunizationLabel()
							+ "] doesn't match expected [" + IMM_Page.defaultvalue_ImmunizationLabel() + "]");
				}
			} else {
				test.fail(action + " - not present");
			}
			// try
			// {
			action = "IMMPage [ClientLink]";
			if (IMM_Page.verifyPresent_ClientLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			/*
			 * }catch(NoSuchElementException e1) { driver.manage().window().maximize();
			 * Screen screen = new Screen(); // Pattern clientLink = new
			 * Pattern("C:\\Users\\kapadiaam\\Documents\\Lightshot\\SearchClient.png",10);
			 * screen.wait("C:\\Users\\kapadiaam\\Documents\\Lightshot\\SearchClient.png",
			 * 10); }
			 */
			action = "IMMPage [CohortLink]";
			if (IMM_Page.verifyPresent_CohortLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "IMMPage [ImmunizationsLink]";
			if (IMM_Page.verifyPresent_ImmunizationsLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "IMMPage [ReportingAnalysisLink]";
			if (IMM_Page.verifyPresent_ReportingAnalysisLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateReports(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(properties.waitShort));
		try {
			pageObjects.Panorama.IMMPage iMMPage = (pageObjects.Panorama.IMMPage) BasePage
					.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);

			if (iMMPage.verifyPresent_StandardReportsLink(driver, properties) != null) {
				action = "Left Navigation Menu [Standard Reports Link]";
				iMMPage.click_StandardReportsLink(properties);
				test.pass(action + " - clicked");
			} else {
				action = "Left Navigation Menu [Reporting & Analysis Link]";
				if (iMMPage.verifyPresent_ReportingAnalysisLink(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					iMMPage.click_ReportingAnalysisLink(properties);
					test.pass(action + " - clicked");

					action = "Left Navigation Menu [Standard Reports Link]";
					if (iMMPage.verifyPresent_StandardReportsLink(driver, properties) == null) {
						test.fail(action + " - not present");
					} else {
						iMMPage.click_StandardReportsLink(properties);
						test.pass(action + " - clicked");
					}
				}
			}
			
			action = "Left Navigation Menu [isAlertPresent]";
			if (Util.isAlertPresent(driver)) {
				System.out.println(Util.isAlertPresent(driver));
				properties.driver.switchTo().alert().accept();
				Thread.sleep(properties.waitLong * 2);
			}else {
				test.info(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
			driver.manage().timeouts().implicitlyWait(Duration.ofMillis(properties.waitImplicit));
		}
	}

	public static void NavigateReportsDepr(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.IMMPage iMMPage = (pageObjects.Panorama.IMMPage) BasePage
					.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			pageObjects.Panorama.IMMPage258 iMMPage258 = (pageObjects.Panorama.IMMPage258) BasePage
					.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);

			try {
				try {
					action = "Left Navigation Menu [Standard Reports Link]";
					iMMPage.click_StandardReportsLink_JavascriptExecutor(driver, properties);
					test.pass(action + " - clicked");
				} catch (ElementNotVisibleException e1) {
					test.info(action + " - not visible");

					action = "Left Navigation Menu [Reporting & Analysis Link]";
					iMMPage.click_ReportingAnalysisLink_JavascriptExecutor(driver, properties);
					test.pass(action + " - clicked");
					Thread.sleep(properties.waitShort);
					action = "Left Navigation Menu [Standard Reports Link]";
					iMMPage.click_StandardReportsLink_JavascriptExecutor(driver, properties);
					test.pass(action + " - clicked");
				}
			} catch (NoSuchElementException e1) {
				test.info(action + " - not found");
				try {
					action = "iMMPage258 Left Navigation Menu [Standard Reports Link]";
					iMMPage258.click_StandardReportsLink_JavascriptExecutor(driver, properties);
					test.pass(action + " - clicked");
				} catch (ElementNotVisibleException e2) {
					test.info(action + " - not visible");

					action = "iMMPage258 Left Navigation Menu [Reporting & Analysis Link]";
					iMMPage258.click_ReportingAnalysisLink_JavascriptExecutor(driver, properties);
					test.pass(action + " - clicked");
					Thread.sleep(properties.waitShort);
					action = "iMMPage258 Left Navigation Menu [Standard Reports Link]";
					iMMPage258.click_StandardReportsLink_JavascriptExecutor(driver, properties);
					test.pass(action + " - clicked");
				}
			}

			if (Util.isAlertPresent(driver)) {
				System.out.println(Util.isAlertPresent(driver));
				properties.driver.switchTo().alert().accept();
				Thread.sleep(properties.waitLong * 2);
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
			driver.manage().timeouts().implicitlyWait(Duration.ofMillis(properties.waitImplicit));
		}
	}
}
