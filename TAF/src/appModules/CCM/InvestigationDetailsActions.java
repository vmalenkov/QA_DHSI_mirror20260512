package appModules.CCM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
//import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.Status;

import com.aventstack.extentreports.ExtentTest;

import appModules.BaseAction;
import pageObjects.BasePage;
import pageObjects.BasePage.IdentifierType;
import utility.Properties;

//import utility.ExcelUtils;

public class InvestigationDetailsActions extends BaseAction {

	public static void ValidateInvestigationDetailsPg(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.CCM.InvestigationDetailsPg InvestigationDetailsPg = (pageObjects.CCM.InvestigationDetailsPg) BasePage
					.getWebPage(pageObjects.CCM.InvestigationDetailsPg.PAGE, driver);

			action = "InvestigationDetailsPg [InvestigationNumberLabel]";
			if (InvestigationDetailsPg.verifyPresent_InvestigationNumberLabel(driver, properties) != null) {
				test.pass(action + " - verified - "+ InvestigationDetailsPg.getText_InvestigationNumberLabel());
			} else {
				test.fail(action + " - not present");
			}

			action = "InvestigationDetailsPg [InvestigationRecorTypeLabel]";
			if (InvestigationDetailsPg.verifyPresent_InvestigationRecorTypeLabel(driver, properties) != null) {
				test.pass(action + " - verified - "+InvestigationDetailsPg.getText_InvestigationRecorTypeLabel());
			} else {
				test.fail(action + " - not present");
			}

			action = "InvestigationDetailsPg [ReportedDateLabel]";
			if (InvestigationDetailsPg.verifyPresent_ReportedDateLabel(driver, properties) != null) {
				test.pass(action + " - verified - "+InvestigationDetailsPg.getText_ReportedDateLabel());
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
