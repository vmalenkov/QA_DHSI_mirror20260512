package appModules.OHISS;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.ExcelUtils;
import utility.Properties;
import org.openqa.selenium.JavascriptExecutor;

public class SearchFacilityPgAction extends BaseAction {

	public static void ValidateSearchFacilityPg(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.OHISS.SearchFacilityPg SearchFacilityPg = (pageObjects.OHISS.SearchFacilityPg) BasePage
					.getWebPage(pageObjects.OHISS.SearchFacilityPg.PAGE, driver);

			action = "SearchFacilityPg [FacilityTypeDropDown]";
			if (SearchFacilityPg.verifyPresent_FacilityTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SearchFacilityPg [StatusDropDown]";
			if (SearchFacilityPg.verifyPresent_StatusDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SearchFacilityPg [FacilityNumberTextBox]";
			if (SearchFacilityPg.verifyPresent_FacilityNumberTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SearchFacilityPg [FacilityNameTextBox]";
			if (SearchFacilityPg.verifyPresent_FacilityNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SearchFacilityPg [IncludeNotSetupByThisPHUCheckBox]";
			if (SearchFacilityPg.verifyPresent_IncludeNotSetupByThisPHUCheckBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SearchFacilityPg [SearchButton]";
			if (SearchFacilityPg.verifyPresent_SearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SearchFacilityPg [ResetButton]";
			if (SearchFacilityPg.verifyPresent_ResetButton(driver, properties) != null) {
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
	
	public static void ValidateSearchFacilityManageClassListsPg(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		
		try {
			
			SearchFacilityPgAction.ValidateSearchFacilityPg(driver, test, properties);
			
			pageObjects.OHISS.SearchFacilityPg SearchFacilityPg = (pageObjects.OHISS.SearchFacilityPg) BasePage
					.getWebPage(pageObjects.OHISS.SearchFacilityPg.PAGE, driver);

			action = "SearchFacilityPg [ClassListImportButton]";
			if (SearchFacilityPg.verifyPresent_ClassListImportButton(driver, properties)!= null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SearchFacilityPg [NewStudentButton]";
			if (SearchFacilityPg.verifyPresent_NewStudentButton(driver, properties) != null) {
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

	public static void FillFacilityNumber(WebDriver driver, Properties properties, ExtentTest test, String inputdata)
			throws Exception {
		String action = "";

		try {
			pageObjects.OHISS.SearchFacilityPg SearchFacilityPg = (pageObjects.OHISS.SearchFacilityPg) BasePage
					.getWebPage(pageObjects.OHISS.SearchFacilityPg.PAGE, driver);

			action = "Search Facility [fill Facility Number]";
			SearchFacilityPg.fill_FacilityNumberTextBox(inputdata, 0);
			String actual = SearchFacilityPg.getText_FacilityNumberTextBox();

			if (!actual.equalsIgnoreCase(inputdata)) {
				test.fail(action + " - actual [" + actual + "] doesn't match expected [" + inputdata + "]");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void FillFacilityName(WebDriver driver, Properties properties, ExtentTest test, String inputdata)
			throws Exception {
		String action = "";

		try {
			pageObjects.OHISS.SearchFacilityPg SearchFacilityPg = (pageObjects.OHISS.SearchFacilityPg) BasePage
					.getWebPage(pageObjects.OHISS.SearchFacilityPg.PAGE, driver);

			action = "Search Facility [fill Facility Name]";
			SearchFacilityPg.fill_FacilityNameTextBox(inputdata, 0);
			String actual = SearchFacilityPg.getText_FacilityNameTextBox();

			if (!actual.equalsIgnoreCase(inputdata)) {
				test.fail(action + " - actual [" + actual + "] doesn't match expected [" + inputdata + "]");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void Search(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";

		try {
			pageObjects.OHISS.SearchFacilityPg SearchFacilityPg = (pageObjects.OHISS.SearchFacilityPg) BasePage
					.getWebPage(pageObjects.OHISS.SearchFacilityPg.PAGE, driver);

			action = "Search Facility [Search]";
			SearchFacilityPg.click_SearchButton(properties);

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static String GetFirstResultFacilityName(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";

		try {
			pageObjects.OHISS.SearchFacilityPg SearchFacilityPg = (pageObjects.OHISS.SearchFacilityPg) BasePage
					.getWebPage(pageObjects.OHISS.SearchFacilityPg.PAGE, driver);

			action = "Search Facility Results [Search]";
			return SearchFacilityPg.getText_FacilityNameLink();

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static String GetFirstResultFacilityNunmber(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";

		try {
			pageObjects.OHISS.SearchFacilityPg SearchFacilityPg = (pageObjects.OHISS.SearchFacilityPg) BasePage
					.getWebPage(pageObjects.OHISS.SearchFacilityPg.PAGE, driver);

			action = "Search Facility Results [Search]";
			return SearchFacilityPg.getText_FacilityNumberLabel();

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static boolean AreResultsFound(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";

		try {
			pageObjects.OHISS.SearchFacilityPg SearchFacilityPg = (pageObjects.OHISS.SearchFacilityPg) BasePage
					.getWebPage(pageObjects.OHISS.SearchFacilityPg.PAGE, driver);

			action = "Search Facility [Are Results Found]";
			return (SearchFacilityPg.verifyPresent_NoResultsToDisplayLabel(driver, properties) == null);
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateFirstResultFacilityDetials(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";

		try {
			pageObjects.OHISS.SearchFacilityPg SearchFacilityPg = (pageObjects.OHISS.SearchFacilityPg) BasePage
					.getWebPage(pageObjects.OHISS.SearchFacilityPg.PAGE, driver);

			action = "Search Facility [Search]";
			SearchFacilityPg.click_FacilityNameLink(properties);
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SetStatus(WebDriver driver, Properties properties, ExtentTest test, String inputdata)
			throws Exception {
		String action = "";

		try {
			pageObjects.OHISS.SearchFacilityPg SearchFacilityPg = (pageObjects.OHISS.SearchFacilityPg) BasePage
					.getWebPage(pageObjects.OHISS.SearchFacilityPg.PAGE, driver);

			action = "Search Facility [Set Status]";
			SearchFacilityPg.select_StatusDropDown(inputdata, properties);

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateClassListImport(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";

		try {
			pageObjects.OHISS.SearchFacilityPg SearchFacilityPg = (pageObjects.OHISS.SearchFacilityPg) BasePage
					.getWebPage(pageObjects.OHISS.SearchFacilityPg.PAGE, driver);

			action = "Search Facility [Navigate ClassListImport]";
			SearchFacilityPg.click_ClassListImportButton(properties);

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
}
