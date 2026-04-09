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

public class ImmProfileActions extends BaseAction {
	public static void ValidateImmProfile(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.REACT.ImmProfile ImmProfile = (pageObjects.REACT.ImmProfile) BasePage
					.getWebPage(pageObjects.REACT.ImmProfile.PAGE, driver);

			action = "ImmProfile [ImmunizationSummaryLink]";
			if (ImmProfile.verifyPresent_ImmunizationSummaryLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmProfile [ForecastByAgentAntigenLink]";
			if (ImmProfile.verifyPresent_ForecastByAgentAntigenLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmProfile [ForecastByDiseaseLink]";
			if (ImmProfile.verifyPresent_ForecastByDiseaseLink(driver, properties) != null) {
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

	public static void NavigateImmunizationSummary(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";
		try {

			pageObjects.REACT.ImmProfile ImmProfile = (pageObjects.REACT.ImmProfile) BasePage
					.getWebPage(pageObjects.REACT.ImmProfile.PAGE, driver);

			action = "Immunization Profile [ImmunizationSummary Link]";
			ImmProfile.click_ImmunizationSummaryLink(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateForecastByAgentAntigen(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";
		try {

			pageObjects.REACT.ImmProfile ImmProfile = (pageObjects.REACT.ImmProfile) BasePage
					.getWebPage(pageObjects.REACT.ImmProfile.PAGE, driver);

			action = "Immunization Profile [ForecastByAgentAntigen Link]";
			ImmProfile.click_ForecastByAgentAntigenLink(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateForecastByDisease(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";
		try {

			pageObjects.REACT.ImmProfile ImmProfile = (pageObjects.REACT.ImmProfile) BasePage
					.getWebPage(pageObjects.REACT.ImmProfile.PAGE, driver);

			action = "Immunization Profile [ForecastByDisease Link]";
			ImmProfile.click_ForecastByDiseaseLink(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

}
