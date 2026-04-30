package appModules.REACT;

import java.time.LocalDate;
import java.util.List;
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

public class OtherDoseActions extends REACTBaseActions {
	public static void ValidateOtherDose(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.REACT.OtherDose OtherDose = (pageObjects.REACT.OtherDose) BasePage
					.getWebPage(pageObjects.REACT.OtherDose.PAGE, driver);

			action = "OtherDose [DateHeaderLabel]";
			if (OtherDose.verifyPresent_DateHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [LotNumberHeaderLabel]";
			if (OtherDose.verifyPresent_LotNumberHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [ImmunizingAgentHeaderLabel]";
			if (OtherDose.verifyPresent_ImmunizingAgentHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [ProviderHeaderLabel]";
			if (OtherDose.verifyPresent_ProviderHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [CommentHeaderLabel]";
			if (OtherDose.verifyPresent_CommentHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [NumberOfDosesHeaderLabel]";
			if (OtherDose.verifyPresent_NumberOfDosesHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [ActionHeaderLabel]";
			if (OtherDose.verifyPresent_ActionHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [DoseRowWebElement]";
			if (OtherDose.verifyPresent_DoseRowWebElement(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [DoseInfoHeaderLabel]";
			if (OtherDose.verifyPresent_DoseInfoHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [ActionButton]";
			if (OtherDose.verifyPresent_ActionButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [AddOtherDoseButton]";
			if (OtherDose.verifyPresent_AddOtherDoseButton(driver, properties) != null) {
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

	public static void ReadDoseParameters(WebDriver driver, Properties properties, ExtentTest test, int DoseIndex)
			throws Exception {
		String action = "";

		try {

			pageObjects.REACT.OtherDose OtherDose = (pageObjects.REACT.OtherDose) BasePage
					.getWebPage(pageObjects.REACT.OtherDose.PAGE, driver);
			
			REACTBaseActions.ReadWebTable(driver, properties, test
					,OtherDose.verifyPresent_DoseInfoHeaderLabel(driver, properties)
					,OtherDose.verifyPresent_DoseRowWebElement(driver, properties)
					,OtherDose.verifyPresent_DoseParameterLabel(driver, properties)
					,-1,"NA","Other Dose");

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}	
}
