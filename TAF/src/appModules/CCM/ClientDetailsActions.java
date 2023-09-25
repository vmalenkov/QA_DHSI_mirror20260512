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

public class ClientDetailsActions extends BaseAction {

	public static void ValidateClientDetails(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.CCM.ClientDetailsPg ClientDetails = (pageObjects.CCM.ClientDetailsPg) BasePage
					.getWebPage(pageObjects.CCM.ClientDetailsPg.PAGE, driver);

			action = "ClientDetails [ClientNameLabel]";
			if (ClientDetails.verifyPresent_ClientNameLabel(driver, properties) != null) {
				test.pass(action + " - verified - " + ClientDetails.getText_ClientNameLabel());
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientDetails [DateofBirthLabel]";
			if (ClientDetails.verifyPresent_DateofBirthLabel(driver, properties) != null) {
				test.pass(action + " - verified - " + ClientDetails.getText_DateofBirthLabel());
			} else {
				test.fail(action + " - not present");
			}

			action = "ClientDetails [SexLabel]";
			if (ClientDetails.verifyPresent_SexLabel(driver, properties) != null) {
				test.pass(action + " - verified - " + ClientDetails.getText_SexLabel());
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
