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

public class ClientsActions extends BaseAction {

	private static ca.moh.panorama.client.Client ClientAutoGen = null;

	public static void ValidateImmunizeClient(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.REACT.ImmunizeClient ImmunizeClient = (pageObjects.REACT.ImmunizeClient) BasePage
					.getWebPage(pageObjects.REACT.ImmunizeClient.PAGE, driver);

			action = "ImmunizeClient [DashboardLabel]";
			if (ImmunizeClient.verifyPresent_DashboardLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [GuidedWorkflowLabel]";
			if (ImmunizeClient.verifyPresent_GuidedWorkflowLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [SearchCreateClientLabel]";
			if (ImmunizeClient.verifyPresent_SearchCreateClientLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [ClientDetailsLabel]";
			if (ImmunizeClient.verifyPresent_ClientDetailsLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [ImmunizationProfileLabel]";
			if (ImmunizeClient.verifyPresent_ImmunizationProfileLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [SelectImmunizationEventLabel]";
			if (ImmunizeClient.verifyPresent_SelectImmunizationEventLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [SpecifyAgentsLabel]";
			if (ImmunizeClient.verifyPresent_SpecifyAgentsLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [RecordConsentLabel]";
			if (ImmunizeClient.verifyPresent_RecordConsentLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [DoseInformationLabel]";
			if (ImmunizeClient.verifyPresent_DoseInformationLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [NextButton]";
			if (ImmunizeClient.verifyPresent_NextButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [HCNLabel]";
			if (ImmunizeClient.verifyPresent_HCNLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [HCNTextBox]";
			if (ImmunizeClient.verifyPresent_HCNTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [SearchButton]";
			if (ImmunizeClient.verifyPresent_SearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [AdvancedSearchButton]";
			if (ImmunizeClient.verifyPresent_AdvancedSearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [SearchResultsLabel]";
			if (ImmunizeClient.verifyPresent_SearchResultsLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [SearchTableClientIDLabel]";
			if (ImmunizeClient.verifyPresent_SearchTableClientIDLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [SearchTableHCNLabel]";
			if (ImmunizeClient.verifyPresent_SearchTableHCNLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [SearchTableLastNameLabel]";
			if (ImmunizeClient.verifyPresent_SearchTableLastNameLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [SearchTableFirstNameLabel]";
			if (ImmunizeClient.verifyPresent_SearchTableFirstNameLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [SearchTableMiddleNameLabel]";
			if (ImmunizeClient.verifyPresent_SearchTableMiddleNameLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [SearchTableGenderLabel]";
			if (ImmunizeClient.verifyPresent_SearchTableGenderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [SearchTableDOBLabel]";
			if (ImmunizeClient.verifyPresent_SearchTableDOBLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [SearchTablePostalCodeLabel]";
			if (ImmunizeClient.verifyPresent_SearchTablePostalCodeLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [SearchTablePhoneNumberLabel]";
			if (ImmunizeClient.verifyPresent_SearchTablePhoneNumberLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [AdvancedSearchLabel]";
			if (ImmunizeClient.verifyPresent_AdvancedSearchLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [AdvSearchHCNTextBox]";
			if (ImmunizeClient.verifyPresent_AdvSearchHCNTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [AdvSearchLastNameTextBox]";
			if (ImmunizeClient.verifyPresent_AdvSearchLastNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [AdvSearchFirstNameTextBox]";
			if (ImmunizeClient.verifyPresent_AdvSearchFirstNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [AdvSearchMiddleNameTextBox]";
			if (ImmunizeClient.verifyPresent_AdvSearchMiddleNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [AdvSearchDOBTextBox]";
			if (ImmunizeClient.verifyPresent_AdvSearchDOBTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [AdvSearchGenderDropDown]";
			if (ImmunizeClient.verifyPresent_AdvSearchGenderDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [AdvSearchPhoneCountryNameDropDown]";
			if (ImmunizeClient.verifyPresent_AdvSearchPhoneCountryNameDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [AdvSearchPhoneCountryCodeTextBox]";
			if (ImmunizeClient.verifyPresent_AdvSearchPhoneCountryCodeTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [AdvSearchPhoneNumberTextBox]";
			if (ImmunizeClient.verifyPresent_AdvSearchPhoneNumberTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [AdvSearchPhoneExtTextBox]";
			if (ImmunizeClient.verifyPresent_AdvSearchPhoneExtTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [AdvSearchPostalCodeTextBox]";
			if (ImmunizeClient.verifyPresent_AdvSearchPostalCodeTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [AdvSearchClientIDDropDown]";
			if (ImmunizeClient.verifyPresent_AdvSearchClientIDDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [AdvSearchIdentifierTextBox]";
			if (ImmunizeClient.verifyPresent_AdvSearchIdentifierTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [AdvSearchSearchButton]";
			if (ImmunizeClient.verifyPresent_AdvSearchSearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [CreateClientButton]";
			if (ImmunizeClient.verifyPresent_CreateClientButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [CreateClientLabel]";
			if (ImmunizeClient.verifyPresent_CreateClientLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [GenderButton]";
			if (ImmunizeClient.verifyPresent_GenderButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [FemaleLabel]";
			if (ImmunizeClient.verifyPresent_FemaleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [MaleLabel]";
			if (ImmunizeClient.verifyPresent_MaleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [OtherLabel]";
			if (ImmunizeClient.verifyPresent_OtherLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [UndifferentiatedLabel]";
			if (ImmunizeClient.verifyPresent_UndifferentiatedLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [UnknownLabel]";
			if (ImmunizeClient.verifyPresent_UnknownLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [NoResultsFoundLabel]";
			if (ImmunizeClient.verifyPresent_NoResultsFoundLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ImmunizeClient [OIIDLabel]";
			if (ImmunizeClient.verifyPresent_OIIDLabel(driver, properties) != null) {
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

	public static void verifyImmunizeClientPage(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";
		pageObjects.REACT.ImmunizeClient immunizeClient = (pageObjects.REACT.ImmunizeClient) BasePage
				.getWebPage(pageObjects.REACT.ImmunizeClient.PAGE, driver);

		try {
			action = "Verify Search/Create Client at the top";
			if (immunizeClient.verifyPresent_SearchCreateClientLabel(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Search/Create Client - not present");
			}

			action = "Verify Client Details at the top";
			if (immunizeClient.verifyPresent_ClientDetailsLabel(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Client Details - not present");
			}

			action = "Verify Immunization Profile at the top";
			if (immunizeClient.verifyPresent_ImmunizationProfileLabel(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Immunization Profile - not present");
			}

			action = "Verify Select Immunization Event at the top";
			if (immunizeClient.verifyPresent_SelectImmunizationEventLabel(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Select Immunization Event - not present");
			}

			action = "Verify Specify Agents at the top";
			if (immunizeClient.verifyPresent_SpecifyAgentsLabel(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Specify Agents - not present");
			}

			action = "Verify Record Consent at the top";
			if (immunizeClient.verifyPresent_RecordConsentLabel(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Record Consent - not present");
			}

			action = "Verify Dose Information at the top";
			if (immunizeClient.verifyPresent_DoseInformationLabel(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Dose Information - not present");
			}

		} catch (Exception e) {
			test.fail("Something went wrong while looking for steps items at the top");
			throw e;
		}
	}

	public static void searchClientByHCN(WebDriver driver, Properties properties, ExtentTest test, String HCN,
			String ClientID, String expectedHCN, String LastName, String FirstName, String MiddleName, String Gender,
			String DOB, String PostalCode, String PhoneNumber) throws Exception {
		String action = "";
		pageObjects.REACT.ImmunizeClient immunizeClient = (pageObjects.REACT.ImmunizeClient) BasePage
				.getWebPage(pageObjects.REACT.ImmunizeClient.PAGE, driver);

		try {
			action = "Enter HCN";
			if (immunizeClient.verifyPresent_HCNTextBox(driver, properties) != null) {
				immunizeClient.fill_HCNTextBox(HCN, 2000);
				test.pass(action + " - " + HCN + " entered");
			} else {
				test.fail("HCN text box - not present");
			}

			action = "Click Search";
			if (immunizeClient.verifyPresent_SearchButton(driver, properties) != null) {
				immunizeClient.click_SearchButton_JavascriptExecutor(driver, properties);
				test.pass(action);
			} else {
				test.fail("Search button - not present");
			}

			action = "Verify Search results display";
			if (immunizeClient.verifyPresent_SearchResultsLabel(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Search results - not present");
			}

			action = "Verify Search Results ClientID display";
			if (immunizeClient.verifyPresent_SearchTableClientIDLabel(driver, properties) != null
					&& (!(driver.findElements(By.xpath("//td[contains(text(),'" + ClientID + "')]"))).isEmpty())) {
				test.pass(action);
			} else {
				test.fail("Search results ClientID - not present");
			}

			action = "Verify Search Results HCN display";
			if (immunizeClient.verifyPresent_SearchTableHCNLabel(driver, properties) != null
					&& !(driver.findElements(By.xpath("//td[contains(text(),'" + expectedHCN + "')]"))).isEmpty()) {
				test.pass(action);
			} else {
				test.fail("Search results HCN - not present");
			}

			action = "Verify Search Results Last Name display";
			if (immunizeClient.verifyPresent_SearchTableLastNameLabel(driver, properties) != null
					&& !(driver.findElements(By.xpath("//span[@title='" + LastName + "']"))).isEmpty()) {
				test.pass(action);
			} else {
				test.fail("Search results Last Name - not present");
			}

			action = "Verify Search Results First Name display";
			if (immunizeClient.verifyPresent_SearchTableLastNameLabel(driver, properties) != null
					&& !(driver.findElements(By.xpath("//span[@title='" + FirstName + "']"))).isEmpty()) {
				test.pass(action);
			} else {
				test.fail("Search results First Name - not present");
			}

			action = "Verify Search Results Middle Name display";
			if (immunizeClient.verifyPresent_SearchTableMiddleNameLabel(driver, properties) != null
					&& !(driver.findElements(By.xpath("//span[@title='" + MiddleName + "']"))).isEmpty()) {
				test.pass(action);
			} else {
				test.fail("Search results Middle Name - not present");
			}

			action = "Verify Search Results Gender display";
			if (immunizeClient.verifyPresent_SearchTableGenderLabel(driver, properties) != null
					&& !(driver.findElements(By.xpath("//td[contains(text(),'" + Gender + "')]"))).isEmpty()) {
				test.pass(action);
			} else {
				test.fail("Search results Gender - not present");
			}

			action = "Verify Search Results Date of Birth display";
			if (immunizeClient.verifyPresent_SearchTableDOBLabel(driver, properties) != null
					&& !(driver.findElements(By.xpath("//td[contains(text(),'" + DOB + "')]"))).isEmpty()) {
				test.pass(action);
			} else {
				test.fail("Search results Date of Birth - not present");
			}

			action = "Verify Search Results Postal Code display";
			if (immunizeClient.verifyPresent_SearchTablePostalCodeLabel(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Search results Postal Code - not present");
			}

			action = "Verify Search Results Phone Number display";
			if (immunizeClient.verifyPresent_SearchTablePhoneNumberLabel(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Search results Phone Number - not present");
			}

		} catch (Exception e) {
			test.fail("Something went wrong while searching for client using HCN");
			throw e;
		}
	}

	public static void searchClientByName(WebDriver driver, Properties properties, ExtentTest test, String HCN,
			String ClientID, String expectedHCN, String LastName, String FirstName, String MiddleName, String Gender,
			String DOB, String PostalCode, String PhoneNumber) throws Exception {

		String action = "";
		pageObjects.REACT.ImmunizeClient immunizeClient = (pageObjects.REACT.ImmunizeClient) BasePage
				.getWebPage(pageObjects.REACT.ImmunizeClient.PAGE, driver);

		try {
			try {
				action = "Click Advance Search button";
				if (immunizeClient.verifyPresent_AdvancedSearchButton(driver, properties) != null) {
					immunizeClient.click_AdvancedSearchButton_JavascriptExecutor(driver, properties);
					test.pass(action);
				} else {
					test.fail("Advance Search button - not present");
				}
			} catch (NoSuchElementException e) {
				pageObjects.REACT.Dashboard dashboard = (pageObjects.REACT.Dashboard) BasePage
						.getWebPage(pageObjects.REACT.Dashboard.PAGE, driver);
				action = "Click Dashboard link in top menu";
				if (dashboard.verifyPresent_DashboardMenuLink(driver, properties) != null) {
					dashboard.click_DashboardMenuLink_JavascriptExecutor(driver, properties);
					test.pass(action);
				} else {
					test.fail(action + " - not present");
				}
				DashboardActions.navigateToImmunizeClientsTile(driver, properties, test);
			}

			action = "Verify HCN text box present";
			if (immunizeClient.verifyPresent_AdvSearchHCNTextBox(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("HCN text box - not present");
			}

			action = "Verify Last Name text box present and enter Last Name";
			if (immunizeClient.verifyPresent_AdvSearchLastNameTextBox(driver, properties) != null) {
				immunizeClient.fill_AdvSearchLastNameTextBox(LastName, 2000);
				test.pass(action + " - " + LastName + " entered");
			} else {
				test.fail("Last Name text box - not present");
			}

			action = "Verify First Name text box present and enter First Name";
			if (immunizeClient.verifyPresent_AdvSearchFirstNameTextBox(driver, properties) != null) {
				immunizeClient.fill_AdvSearchFirstNameTextBox(FirstName, 2000);
				test.pass(action + " - " + FirstName + " entered");
			} else {
				test.fail("First Name text box - not present");
			}

			action = "Verify Middle Name text box present";
			if (immunizeClient.verifyPresent_AdvSearchMiddleNameTextBox(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Middle Nam text box - not present");
			}

			action = "Verify DOB text box present";
			if (immunizeClient.verifyPresent_AdvSearchDOBTextBox(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("DOB text box - not present");
			}

			action = "Verify Gender Drop Down present";
			if (immunizeClient.verifyPresent_AdvSearchGenderDropDown(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Gender Drop Down - not present");
			}

			action = "Verify Phone Country Name Drop Down present";
			if (immunizeClient.verifyPresent_AdvSearchPhoneCountryNameDropDown(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Phone Country Name Drop Down - not present");
			}

			action = "Verify Phone Country Code text box present";
			if (immunizeClient.verifyPresent_AdvSearchPhoneCountryCodeTextBox(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Phone Country Code text box - not present");
			}

			action = "Verify Phone Number text box present";
			if (immunizeClient.verifyPresent_AdvSearchPhoneNumberTextBox(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Phone Number text box - not present");
			}

			action = "Verify Phone Ext text box present";
			if (immunizeClient.verifyPresent_AdvSearchPhoneExtTextBox(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Phone Ext text box - not present");
			}

			action = "Verify Postal Code text box present";
			if (immunizeClient.verifyPresent_AdvSearchPostalCodeTextBox(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Postal Code text box - not present");
			}

			action = "Verify Client ID Drop Down present";
			if (immunizeClient.verifyPresent_AdvSearchClientIDDropDown(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Client ID Drop Down - not present");
			}

			action = "Verify Identifier text box present";
			if (immunizeClient.verifyPresent_AdvSearchIdentifierTextBox(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Identifier text box - not present");
			}

			action = "Click Search";
			if (immunizeClient.verifyPresent_AdvSearchSearchButton(driver, properties) != null) {
				immunizeClient.click_AdvSearchSearchButton_JavascriptExecutor(driver, properties);
				test.pass(action);
			} else {
				test.fail("Search button - not present");
			}

			action = "Verify Search results display";
			if (immunizeClient.verifyPresent_SearchResultsLabel(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Search results - not present");
			}

			action = "Verify Search Results ClientID display";
			if (immunizeClient.verifyPresent_SearchTableClientIDLabel(driver, properties) != null
					&& (!(driver.findElements(By.xpath("//td[contains(text(),'" + ClientID + "')]"))).isEmpty())) {
				test.pass(action);
			} else {
				test.fail("Search results ClientID - not present");
			}

			action = "Verify Search Results HCN display";
			if (immunizeClient.verifyPresent_SearchTableHCNLabel(driver, properties) != null
					&& !(driver.findElements(By.xpath("//td[contains(text(),'" + expectedHCN + "')]"))).isEmpty()) {
				test.pass(action);
			} else {
				test.fail("Search results HCN - not present");
			}

			action = "Verify Search Results Last Name display";
			if (immunizeClient.verifyPresent_SearchTableLastNameLabel(driver, properties) != null
					&& !(driver.findElements(By.xpath("//span[@title='" + LastName + "']"))).isEmpty()) {
				test.pass(action);
			} else {
				test.fail("Search results Last Name - not present");
			}

			action = "Verify Search Results First Name display";
			if (immunizeClient.verifyPresent_SearchTableLastNameLabel(driver, properties) != null
					&& !(driver.findElements(By.xpath("//span[@title='" + FirstName + "']"))).isEmpty()) {
				test.pass(action);
			} else {
				test.fail("Search results First Name - not present");
			}

			action = "Verify Search Results Middle Name display";
			if (immunizeClient.verifyPresent_SearchTableMiddleNameLabel(driver, properties) != null
					&& !(driver.findElements(By.xpath("//span[@title='" + MiddleName + "']"))).isEmpty()) {
				test.pass(action);
			} else {
				test.fail("Search results Middle Name - not present");
			}

			action = "Verify Search Results Gender display";
			if (immunizeClient.verifyPresent_SearchTableGenderLabel(driver, properties) != null
					&& !(driver.findElements(By.xpath("//td[contains(text(),'" + Gender + "')]"))).isEmpty()) {
				test.pass(action);
			} else {
				test.fail("Search results Gender - not present");
			}

			action = "Verify Search Results Date of Birth display";
			if (immunizeClient.verifyPresent_SearchTableDOBLabel(driver, properties) != null
					&& !(driver.findElements(By.xpath("//td[contains(text(),'" + DOB + "')]"))).isEmpty()) {
				test.pass(action);
			} else {
				test.fail("Search results Date of Birth - not present");
			}

			action = "Verify Search Results Postal Code display";
			if (immunizeClient.verifyPresent_SearchTablePostalCodeLabel(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Search results Postal Code - not present");
			}

			action = "Verify Search Results Phone Number display";
			if (immunizeClient.verifyPresent_SearchTablePhoneNumberLabel(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Search results Phone Number - not present");
			}
			// generateNewClient(driver, properties, test, FirstName,LastName,DOB,Gender);
		} catch (Exception e) {
			test.fail("Something went wrong while searching for client using Last and First Name");
			throw e;
		}
	}

	public static void createNewClient(WebDriver driver, Properties properties, ExtentTest test, String firstName,
			String lastName, String DOB, String gender) {
		ca.moh.panorama.client.ClientGenerator clientGen = new ca.moh.panorama.client.ClientGenerator();
		ClientAutoGen = clientGen.getClient();
		String action = "";

		try {
			pageObjects.REACT.ImmunizeClient immunizeClient = (pageObjects.REACT.ImmunizeClient) BasePage
					.getWebPage(pageObjects.REACT.ImmunizeClient.PAGE, driver);

			pageObjects.REACT.CreateClient CreateClient = (pageObjects.REACT.CreateClient) BasePage
					.getWebPage(pageObjects.REACT.CreateClient.PAGE, driver);

			if (gender.equals("!RANDOM!")) {
//				gender = (!ClientAutoGen.getGender().equalsIgnoreCase("M")
//						&& !ClientAutoGen.getGender().equalsIgnoreCase("F") ? "O" : ClientAutoGen.getGender());
//				Client.Sex_MFO = gender;
				switch (ClientAutoGen.getGender()) {
				case "M":
					Client.Sex_MFO = "Male";
					break;
				case "F":
					Client.Sex_MFO = "Female";
					break;
				default:
					Client.Sex_MFO = "Other";
				}
				
				gender = Client.Sex_MFO;
			}

			if (lastName.equals("!RANDOM!")) {
				lastName = ClientAutoGen.getLastName().replaceAll("ON", "XXSupport");
				Client.LastName = lastName;
			}

			if (firstName.equals("!RANDOM!")) {
				firstName = "XXSupport" + ClientAutoGen.getFirstName();
				Client.FirstName = firstName;
			}

			if (DOB.equals("!RANDOM!")) {

				LocalDate startDate = LocalDate.of(1960, 1, 1); // start date
				long start = startDate.toEpochDay();

				LocalDate endDate = LocalDate.of(2020, 1, 1); // end date

				long end = endDate.toEpochDay();

				long randomEpochDay = ThreadLocalRandom.current().longs(start, end).findAny().getAsLong();

				DOB = String.valueOf(LocalDate.ofEpochDay(randomEpochDay));
				Client.DOB_YYYYMMDD = DOB;

			}

			Client.HCN = ClientAutoGen.getHealthCardNumber();

			pageObjects.REACT.Dashboard dashboard = (pageObjects.REACT.Dashboard) BasePage
					.getWebPage(pageObjects.REACT.Dashboard.PAGE, driver);
			action = "Click Dashboard link in top menu";
			if (dashboard.verifyPresent_DashboardMenuLink(driver, properties) != null) {
				dashboard.click_DashboardMenuLink_JavascriptExecutor(driver, properties);
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
			DashboardActions.navigateToImmunizeClientsTile(driver, properties, test);
			action = "Click Advance Search button";
			if (immunizeClient.verifyPresent_AdvancedSearchButton(driver, properties) != null) {
				immunizeClient.click_AdvancedSearchButton_JavascriptExecutor(driver, properties);
				test.pass(action);
			} else {
				test.fail("Advance Search button - not present");
			}

			Thread.sleep(properties.waitShort);

			action = "Verify Last Name text box present and enter Last Name";
			if (immunizeClient.verifyPresent_AdvSearchLastNameTextBox(driver, properties) != null) {
				immunizeClient.fill_AdvSearchLastNameTextBox(lastName, 2000);
				test.pass(action);
			} else {
				test.fail("Last Name text box - not present");
			}

			action = "Verify First Name text box present and enter First Name";
			if (immunizeClient.verifyPresent_AdvSearchFirstNameTextBox(driver, properties) != null) {
				immunizeClient.fill_AdvSearchFirstNameTextBox(firstName, 2000);
				test.pass(action);
			} else {
				test.fail("First Name text box - not present");
			}

			action = "Click Search";
			if (immunizeClient.verifyPresent_AdvSearchSearchButton(driver, properties) != null) {
				immunizeClient.click_AdvSearchSearchButton_JavascriptExecutor(driver, properties);
				test.pass(action);
			} else {
				test.fail("Search button - not present");
			}

			Thread.sleep(properties.waitShort);

			action = "Click Search";
			if (immunizeClient.verifyPresent_AdvSearchSearchButton(driver, properties) != null) {
				immunizeClient.click_AdvSearchSearchButton_JavascriptExecutor(driver, properties);
				test.pass(action);
			} else {
				test.fail("Search button - not present");
			}

			Thread.sleep(properties.waitShort);

			action = "Click Create Client";
			if (immunizeClient.verifyPresent_CreateClientButton(driver, properties) != null) {
				immunizeClient.click_CreateClientButton_JavascriptExecutor(driver, properties);
				test.pass(action);
			} else {
				test.fail("Create Client button - not present");
			}

			Thread.sleep(properties.waitShort);

			action = "Verify Create Client display";
			if (immunizeClient.verifyPresent_CreateClientLabel(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Search Create Client - not present");
			}

			action = "Verify Last Name text box present and enter Last Name";
			if (immunizeClient.verifyPresent_AdvSearchLastNameTextBox(driver, properties) != null) {
				immunizeClient.fill_AdvSearchLastNameTextBox(lastName, 2000);
				test.pass(action + " " + lastName + " - entered");
			} else {
				test.fail("Last Name text box - not present");
			}

			action = "Verify First Name text box present and enter First Name";
			if (immunizeClient.verifyPresent_AdvSearchFirstNameTextBox(driver, properties) != null) {
				immunizeClient.fill_AdvSearchFirstNameTextBox(firstName, 2000);
				test.pass(action + " " + firstName + " - entered");
			} else {
				test.fail("First Name text box - not present");
			}

			Thread.sleep(properties.waitShort);

			action = "Create Client [Date of Birth]";
//			if (immunizeClient.verifyPresent_AdvSearchDOBTextBox(driver, properties) != null) {
//				DOB = DOB.replace('-', '/');
//				// Thread.sleep(properties.waitShort);
//				// immunizeClient.getElement_AdvSearchDOBTextBox(driver, properties).click();
//				// immunizeClient.fill_AdvSearchDOBTextBox(DOB,4000);
//				immunizeClient.getElement_AdvSearchDOBTextBox(driver, properties).click();
//				Thread.sleep(properties.waitShort);
//				immunizeClient.getElement_AdvSearchDOBTextBox(driver, properties).sendKeys(DOB);
//				Thread.sleep(properties.waitShort);
//				immunizeClient.getElement_AdvSearchDOBTextBox(driver, properties).click();
//				test.pass(action + " " + DOB + " - entered");
//			} else {
//				test.fail(action + " - not present");
//			}
			if (CreateClient.verifyPresent_DOBTextBox(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				CreateClient.fill_DOBTextBox(DOB.replace('-', '/'), 1000);
				test.pass(action + " - filled [" + DOB + "]");
			}

			Thread.sleep(properties.waitShort);

			action = "Create Client [Gender]";
//			if (immunizeClient.verifyPresent_GenderButton(driver, properties) != null) {
//				// ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0,
//				// -window.innerHeight / 2);", Clients.getElement_GenderLabel(driver,
//				// properties));
//				immunizeClient.click_GenderButton(properties);
//				Thread.sleep(properties.waitShort);
//				// clientSearchPage.select_GenderDropDown(gender);
//				if (gender.equalsIgnoreCase("F"))
//					immunizeClient.click_FemaleLabel(properties);
//				if (gender.equalsIgnoreCase("M"))
//					immunizeClient.click_MaleLabel(properties);
//				if (gender.equalsIgnoreCase("O"))
//					immunizeClient.click_OtherLabel(properties);
//				if (gender.equalsIgnoreCase("Unknown"))
//					immunizeClient.click_UnknownLabel(properties);
//				// Clients.click_DuplicateKeyTextBox(properties);
//				Thread.sleep(properties.waitShort);
//				test.pass(action + " " + gender + " - selected");
//			} else {
//				test.fail(action + " - not present");
//			}
			
			if(CreateClient.verifyPresent_GenderTextBox(driver, properties) == null) {
				test.fail(action + " - not present");
			}else {
				CreateClient.fill_GenderTextBox(gender, 1000);
				if (CreateClient.verifyAttribute_GenderTextBox("value", gender)) {
					test.pass(action + " - actual value verified [" + gender + "]");
				} else {
					test.fail(action + " - actual value doesn't match expected [" + gender + "]");
				}
			}

			action = "Create Client [HCN]";
			if (CreateClient.verifyPresent_HCNTextBox(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				CreateClient.fill_HCNTextBox(Client.HCN, 0);
				if (CreateClient.verifyAttribute_HCNTextBox("value", Client.HCN)) {
					test.pass(action + " - actual value verified [" + Client.HCN + "]");
				} else {
					test.fail(action + " - actual value doesn't match expected [" + Client.HCN + "]");
				}
			}

			Thread.sleep(properties.waitShort);

			action = "Click Next button";
			if (immunizeClient.verifyPresent_NextButton(driver, properties) != null) {
				immunizeClient.click_NextButton(properties);
				test.pass(action + " - verified and clicked");
			} else {
				test.fail(action + " - not present");
			}

			Thread.sleep(properties.waitShort);

			action = "Verify OIID text display";
			if (immunizeClient.verifyPresent_OIIDLabel(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail("Search OIID text - not present");
			}			

		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail("New client not created");
			e.printStackTrace();
		}

	}

}
