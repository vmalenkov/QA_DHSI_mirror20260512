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

public class SearchCreateClientActions extends BaseAction {
	public static void ValidateSearchCreateClient(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.REACT.SearchCreateClient SearchCreateClient = (pageObjects.REACT.SearchCreateClient) BasePage
					.getWebPage(pageObjects.REACT.SearchCreateClient.PAGE, driver);

			action = "SearchCreateClient [GuidedWorkflowLabel]";
			if (SearchCreateClient.verifyPresent_GuidedWorkflowLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SearchCreateClient [SearchCreateClientLabel]";
			if (SearchCreateClient.verifyPresent_SearchCreateClientLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SearchCreateClient [ClientDetailsLabel]";
			if (SearchCreateClient.verifyPresent_ClientDetailsLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SearchCreateClient [ImmunizationProfileLabel]";
			if (SearchCreateClient.verifyPresent_ImmunizationProfileLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SearchCreateClient [SelectImmunizationEventLabel]";
			if (SearchCreateClient.verifyPresent_SelectImmunizationEventLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SearchCreateClient [SpecifyAgentsLabel]";
			if (SearchCreateClient.verifyPresent_SpecifyAgentsLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SearchCreateClient [RecordConsentLabel]";
			if (SearchCreateClient.verifyPresent_RecordConsentLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SearchCreateClient [DoseInformationLabel]";
			if (SearchCreateClient.verifyPresent_DoseInformationLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SearchCreateClient [NextButton]";
			if (SearchCreateClient.verifyPresent_NextButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SearchCreateClient [HCNLabel]";
			if (SearchCreateClient.verifyPresent_HCNLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SearchCreateClient [HCNTextBox]";
			if (SearchCreateClient.verifyPresent_HCNTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SearchCreateClient [SearchButton]";
			if (SearchCreateClient.verifyPresent_SearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SearchCreateClient [AdvancedSearchButton]";
			if (SearchCreateClient.verifyPresent_AdvancedSearchButton(driver, properties) != null) {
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

	public static void fillHCN(WebDriver driver, Properties properties, ExtentTest test, String HCN) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.SearchCreateClient SearchCreateClient = (pageObjects.REACT.SearchCreateClient) BasePage
					.getWebPage(pageObjects.REACT.SearchCreateClient.PAGE, driver);

			action = "Search/Create Client [HCN]";
			if (HCN.equalsIgnoreCase("NA")) {
				test.pass(action + " - skipped");
			} else {
				SearchCreateClient.fill_HCNTextBox(HCN, 1000);
				// Thread.sleep(Properties.waitShort);
				String act = SearchCreateClient.getText_HCNTextBox();
				if (act.equalsIgnoreCase(HCN)) {
					test.pass(action + " - filled [" + act + "]");
				} else {
					test.fail(action + " - actual value [" + act + "] doesn't match expected [" + HCN + "]");
				}
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SearchByHCN(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.SearchCreateClient SearchCreateClient = (pageObjects.REACT.SearchCreateClient) BasePage
					.getWebPage(pageObjects.REACT.SearchCreateClient.PAGE, driver);

			action = "Search/Create Client [Search by HCN]";
			SearchCreateClient.click_SearchButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateSearchByHCNResults(WebDriver driver, ExtentTest test, Properties properties,
			String ClientID, String ExpectedHCN, String LastName, String FirstName, String MiddleName, String Gender, String DOB, String PostalCode, String PhoneNumber)
			throws Exception {
		String action = "";
		
		try {
			pageObjects.REACT.SearchCreateClient SearchCreateClient = (pageObjects.REACT.SearchCreateClient) BasePage
					.getWebPage(pageObjects.REACT.SearchCreateClient.PAGE, driver);

			action = "SearchCreateClient [SearchResultsLabel]";
			if (SearchCreateClient.verifyPresent_SearchResultsLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SearchCreateClient - Search Results [ClientID]";
			verifyElement(action,test,ClientID,SearchCreateClient.verifyPresent_SearchTableClientID_row1Label(driver, properties));
			
			action = "SearchCreateClient - Search Results [HCN]";
			verifyElement(action,test,ExpectedHCN,SearchCreateClient.verifyPresent_SearchTableHCN_row1Label(driver, properties));
			
			action = "SearchCreateClient - Search Results [LastName]";
			verifyElement(action,test,LastName,SearchCreateClient.verifyPresent_SearchTableLastName_row1Label(driver, properties));
						
			action = "SearchCreateClient - Search Results [FirstName]";
			verifyElement(action,test,FirstName,SearchCreateClient.verifyPresent_SearchTableFirstName_row1Label(driver, properties));
			
			action = "SearchCreateClient - Search Results [MiddleName]";
			verifyElement(action,test,MiddleName,SearchCreateClient.verifyPresent_SearchTableMiddleName_row1Label(driver, properties));
			
			action = "SearchCreateClient - Search Results [Gender]";
			verifyElement(action,test,Gender,SearchCreateClient.verifyPresent_SearchTableGender_row1Label(driver, properties));
			
			action = "SearchCreateClient - Search Results [DOB]";
			verifyElement(action,test,DOB,SearchCreateClient.verifyPresent_SearchTableDOB_row1Label(driver, properties));
			
			action = "SearchCreateClient - Search Results [PostalCode]";
			verifyElement(action,test,PostalCode,SearchCreateClient.verifyPresent_SearchTablePostalCode_row1Label(driver, properties));
			
			action = "SearchCreateClient - Search Results [PhoneNumber]";
			verifyElement(action,test,PhoneNumber,SearchCreateClient.verifyPresent_SearchTablePhoneNumber_row1Label(driver, properties));			

			if (test.getStatus() != Status.PASS) {
				BaseAction.takeScreenShot(action, test, driver, reportFolder);
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateAdvancedSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.SearchCreateClient SearchCreateClient = (pageObjects.REACT.SearchCreateClient) BasePage
					.getWebPage(pageObjects.REACT.SearchCreateClient.PAGE, driver);

			action = "Search/Create Client [Advanced Search Navigate]";
			SearchCreateClient.click_AdvancedSearchLink(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void FillLastName(WebDriver driver, Properties properties, ExtentTest test, String LastName) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.SearchCreateClient SearchCreateClient = (pageObjects.REACT.SearchCreateClient) BasePage
					.getWebPage(pageObjects.REACT.SearchCreateClient.PAGE, driver);

			action = "Search/Create Client [Last Name]";
			SearchCreateClient.fill_LastNameTextBox(LastName, 0);
			test.pass(action + " - filled");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void FillFirstName(WebDriver driver, Properties properties, ExtentTest test, String FirstName) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.SearchCreateClient SearchCreateClient = (pageObjects.REACT.SearchCreateClient) BasePage
					.getWebPage(pageObjects.REACT.SearchCreateClient.PAGE, driver);

			action = "Search/Create Client [First Name]";
			SearchCreateClient.fill_FirstNameTextBox(FirstName, 0);
			test.pass(action + " - filled");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void AdvancedSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.SearchCreateClient SearchCreateClient = (pageObjects.REACT.SearchCreateClient) BasePage
					.getWebPage(pageObjects.REACT.SearchCreateClient.PAGE, driver);

			action = "Search/Create Client [AdvancedSearch]";
			SearchCreateClient.click_AdvancedSearchButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateCreateClient(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.SearchCreateClient SearchCreateClient = (pageObjects.REACT.SearchCreateClient) BasePage
					.getWebPage(pageObjects.REACT.SearchCreateClient.PAGE, driver);

			action = "Search/Create Client [Create Client]";
			SearchCreateClient.click_CreateClientButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateNext(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.SearchCreateClient SearchCreateClient = (pageObjects.REACT.SearchCreateClient) BasePage
					.getWebPage(pageObjects.REACT.SearchCreateClient.PAGE, driver);

			action = "Search/Create Client [Next Button]";
			SearchCreateClient.click_NextButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
}
