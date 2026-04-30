package appModules.REACT;

import java.time.LocalDate;
import java.util.concurrent.ThreadLocalRandom;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebElement;

public class RecordDoseInfoActions extends BaseAction {
	public static void ValidateRecordDoseInfo(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.REACT.RecordDoseInfo RecordDoseInfo = (pageObjects.REACT.RecordDoseInfo) BasePage
					.getWebPage(pageObjects.REACT.RecordDoseInfo.PAGE, driver);

			action = "RecordDoseInfo [AgentLabel]";
			if (RecordDoseInfo.verifyPresent_AgentLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfo [TradeNameLabel]";
			if (RecordDoseInfo.verifyPresent_TradeNameLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfo [LotNumberLabel]";
			if (RecordDoseInfo.verifyPresent_LotNumberLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfo [DateOfAdministrationLabel]";
			if (RecordDoseInfo.verifyPresent_DateOfAdministrationLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfo [DateOfAdministrationTimeLabel]";
			if (RecordDoseInfo.verifyPresent_DateOfAdministrationTimeLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfo [RouteTextBox]";
			if (RecordDoseInfo.verifyPresent_RouteTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfo [RouteButton]";
			if (RecordDoseInfo.verifyPresent_RouteButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfo [SiteTextBox]";
			if (RecordDoseInfo.verifyPresent_SiteTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfo [SiteButton]";
			if (RecordDoseInfo.verifyPresent_SiteButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfo [ReasonForImmunizationTextBox]";
			if (RecordDoseInfo.verifyPresent_ReasonForImmunizationTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfo [ReasonForImmunizationButton]";
			if (RecordDoseInfo.verifyPresent_ReasonForImmunizationButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfo [ProviderTextBox]";
			if (RecordDoseInfo.verifyPresent_ProviderTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfo [ProviderButton]";
			if (RecordDoseInfo.verifyPresent_ProviderButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfo [SDLTextBox]";
			if (RecordDoseInfo.verifyPresent_SDLTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfo [SDLButton]";
			if (RecordDoseInfo.verifyPresent_SDLButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfo [SkipButton]";
			if (RecordDoseInfo.verifyPresent_SkipButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			if (test.getStatus() != Status.PASS) {
				BaseAction.takeScreenShot(action, test, driver, reportFolder);
			}
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void ValidateRecordDoseInfoViaEvent(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.REACT.RecordDoseInfoViaEvent RecordDoseInfoViaEvent = (pageObjects.REACT.RecordDoseInfoViaEvent) BasePage
					.getWebPage(pageObjects.REACT.RecordDoseInfoViaEvent.PAGE, driver);

			action = "RecordDoseInfoViaEvent [AgentLabel]";
			if (RecordDoseInfoViaEvent.verifyPresent_AgentLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfoViaEvent [TradeNameLabel]";
			if (RecordDoseInfoViaEvent.verifyPresent_TradeNameLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfoViaEvent [LotNumberLabel]";
			if (RecordDoseInfoViaEvent.verifyPresent_LotNumberLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfoViaEvent [RouteTextBox]";
			if (RecordDoseInfoViaEvent.verifyPresent_RouteTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfoViaEvent [RouteButton]";
			if (RecordDoseInfoViaEvent.verifyPresent_RouteButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfoViaEvent [SiteTextBox]";
			if (RecordDoseInfoViaEvent.verifyPresent_SiteTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfoViaEvent [SiteButton]";
			if (RecordDoseInfoViaEvent.verifyPresent_SiteButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfoViaEvent [ReasonForImmunizationTextBox]";
			if (RecordDoseInfoViaEvent.verifyPresent_ReasonForImmunizationTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfoViaEvent [ReasonForImmunizationButton]";
			if (RecordDoseInfoViaEvent.verifyPresent_ReasonForImmunizationButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfoViaEvent [ProviderTextBox]";
			if (RecordDoseInfoViaEvent.verifyPresent_ProviderTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfoViaEvent [ProviderButton]";
			if (RecordDoseInfoViaEvent.verifyPresent_ProviderButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "RecordDoseInfoViaEvent [SkipButton]";
			if (RecordDoseInfoViaEvent.verifyPresent_SkipButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			if (test.getStatus() != Status.PASS) {
				BaseAction.takeScreenShot(action, test, driver, reportFolder);
			}
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void FillRoute(WebDriver driver, Properties properties, ExtentTest test, String Route)
			throws Exception {
		String action = "";
		try {

			pageObjects.REACT.RecordDoseInfo RecordDoseInfo = (pageObjects.REACT.RecordDoseInfo) BasePage
					.getWebPage(pageObjects.REACT.RecordDoseInfo.PAGE, driver);

			action = "Record Dose Info [Route]";
			if (Route.equalsIgnoreCase("NA")) {
				test.pass(action + " - skipped");
			} else {

				if (RecordDoseInfo.verifyPresent_RouteTextBox(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					RecordDoseInfo.fill_RouteTextBox(Route, 0);
					test.pass(action + " - filled ["
							+ RecordDoseInfo.getElement_RouteTextBox(driver, properties).getAttribute("value") + "]");
				}

			}
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void SelectRoute(WebDriver driver, Properties properties, ExtentTest test, String Route)
			throws Exception {
		String action = "";
		try {

			pageObjects.REACT.RecordDoseInfo RecordDoseInfo = (pageObjects.REACT.RecordDoseInfo) BasePage
					.getWebPage(pageObjects.REACT.RecordDoseInfo.PAGE, driver);

			action = "Record Dose Info [Route]";
			if (Route.equalsIgnoreCase("NA")) {
				test.pass(action + " - skipped");
			} else {
				RecordDoseInfo.click_RouteButton(properties);
				if (RecordDoseInfo.verifyPresent_RouteList(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					RecordDoseInfo.select_ListByRegex(Route, properties,
							RecordDoseInfo.verifyPresent_RouteList(driver, properties));
					test.pass(action + " - filled ["
							+ RecordDoseInfo.getElement_RouteTextBox(driver, properties).getAttribute("value") + "]");
				}

			}
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void SelectSite(WebDriver driver, Properties properties, ExtentTest test, String Site)
			throws Exception {
		String action = "";
		try {

			pageObjects.REACT.RecordDoseInfo RecordDoseInfo = (pageObjects.REACT.RecordDoseInfo) BasePage
					.getWebPage(pageObjects.REACT.RecordDoseInfo.PAGE, driver);

			action = "Record Dose Info [Site]";
			if (Site.equalsIgnoreCase("NA")) {
				test.pass(action + " - skipped");
			} else {
				RecordDoseInfo.click_SiteButton(properties);
				if (RecordDoseInfo.verifyPresent_SiteList(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					RecordDoseInfo.select_ListByRegex(Site, properties,
							RecordDoseInfo.verifyPresent_SiteList(driver, properties));
					test.pass(action + " - filled ["
							+ RecordDoseInfo.getElement_SiteTextBox(driver, properties).getAttribute("value") + "]");
				}

			}
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void SelectReasonForImmunization(WebDriver driver, Properties properties, ExtentTest test,
			String ReasonForImmunization) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.RecordDoseInfo RecordDoseInfo = (pageObjects.REACT.RecordDoseInfo) BasePage
					.getWebPage(pageObjects.REACT.RecordDoseInfo.PAGE, driver);

			action = "Record Dose Info [ReasonForImmunization]";
			if (ReasonForImmunization.equalsIgnoreCase("NA")) {
				test.pass(action + " - skipped");
			} else {
				RecordDoseInfo.click_ReasonForImmunizationButton(properties);
				if (RecordDoseInfo.verifyPresent_ReasonForImmunizationList(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					RecordDoseInfo.select_ListByRegex(ReasonForImmunization, properties,
							RecordDoseInfo.verifyPresent_ReasonForImmunizationList(driver, properties));
					test.pass(action + " - filled [" + RecordDoseInfo
							.getElement_ReasonForImmunizationTextBox(driver, properties).getAttribute("value") + "]");
				}

			}
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void SelectProvider(WebDriver driver, Properties properties, ExtentTest test, String Provider)
			throws Exception {
		String action = "";
		try {

			pageObjects.REACT.RecordDoseInfo RecordDoseInfo = (pageObjects.REACT.RecordDoseInfo) BasePage
					.getWebPage(pageObjects.REACT.RecordDoseInfo.PAGE, driver);

			action = "Record Dose Info [Provider]";
			if (Provider.equalsIgnoreCase("NA")) {
				test.pass(action + " - skipped");
			} else {
				RecordDoseInfo.click_ProviderButton(properties);
				if (RecordDoseInfo.verifyPresent_ProviderList(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					RecordDoseInfo.select_ListByRegex(Provider, properties,
							RecordDoseInfo.verifyPresent_ProviderList(driver, properties));
					test.pass(action + " - filled ["
							+ RecordDoseInfo.getElement_ProviderTextBox(driver, properties).getAttribute("value")
							+ "]");
				}

			}
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}
	
	public static void Skip(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.RecordDoseInfoViaEvent RecordDoseInfoViaEvent = (pageObjects.REACT.RecordDoseInfoViaEvent) BasePage
					.getWebPage(pageObjects.REACT.RecordDoseInfoViaEvent.PAGE, driver);

			action = "Record Dose Info [Skip]";
			RecordDoseInfoViaEvent.click_SkipButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}
	
	public static void SkipImmCancel(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.RecordDoseInfoViaEvent RecordDoseInfoViaEvent = (pageObjects.REACT.RecordDoseInfoViaEvent) BasePage
					.getWebPage(pageObjects.REACT.RecordDoseInfoViaEvent.PAGE, driver);

			action = "Record Dose Info [SkipImmCancel Button]";
			RecordDoseInfoViaEvent.click_SkipImmCancelButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}
	
	public static void SkipImmContinue(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.RecordDoseInfoViaEvent RecordDoseInfoViaEvent = (pageObjects.REACT.RecordDoseInfoViaEvent) BasePage
					.getWebPage(pageObjects.REACT.RecordDoseInfoViaEvent.PAGE, driver);

			action = "Record Dose Info [SkipImmContinue Button]";
			RecordDoseInfoViaEvent.click_SkipImmContinueButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}
}
