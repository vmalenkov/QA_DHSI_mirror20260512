package appModules.OHISS;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.ExcelUtils;
import utility.Properties;
import org.openqa.selenium.JavascriptExecutor;

public class ClassListImportPgAction extends BaseAction {

	public static void ValidateClassListImportPg(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		
		try {
			pageObjects.OHISS.ClassListImportPg ClassListImportPg = (pageObjects.OHISS.ClassListImportPg) BasePage
					.getWebPage(pageObjects.OHISS.ClassListImportPg.PAGE, driver);

			action = "ClassListImportPg [ChooseFileButton]";
			if (ClassListImportPg.verifyPresent_ChooseFileButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClassListImportPg [ChooseFileTextBox]";
			if (ClassListImportPg.verifyPresent_ChooseFileTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClassListImportPg [ImportButton]";
			if (ClassListImportPg.verifyPresent_ImportButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void FillChooseFileTextBox(WebDriver driver, Properties properties, ExtentTest test,String inputdata)
			throws Exception {
		String action = "";

		try {
			pageObjects.OHISS.ClassListImportPg ClassListImportPg = (pageObjects.OHISS.ClassListImportPg) BasePage
					.getWebPage(pageObjects.OHISS.ClassListImportPg.PAGE, driver);

			action = "Class List Import [Fill Choose File TextBox]";
			ClassListImportPg.fill_ChooseFileTextBox(inputdata, 0);

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void Import(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";

		try {
			pageObjects.OHISS.ClassListImportPg ClassListImportPg = (pageObjects.OHISS.ClassListImportPg) BasePage
					.getWebPage(pageObjects.OHISS.ClassListImportPg.PAGE, driver);

			action = "Class List Import [Import File]";
			ClassListImportPg.click_ImportButton(properties);

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SelecteSimilarFacilityAndContinue(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";

		try {
			pageObjects.OHISS.ClassListImportPg ClassListImportPg = (pageObjects.OHISS.ClassListImportPg) BasePage
					.getWebPage(pageObjects.OHISS.ClassListImportPg.PAGE, driver);

			action = "Class List Import [Validate similar existing Facilities]";
			if(ClassListImportPg.getElement_ExistingFacilitiesInfoLabel(driver, properties)!=null) {
				action = "Class List Import [Select Test Automation Facility]";
				ClassListImportPg.select_Import_TA123456789RadioButton(properties);
				
				action = "Class List Import [Continue]";
				ClassListImportPg.click_ContinueButton(properties);
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateImportSuccessful(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";

		try {
			pageObjects.OHISS.ClassListImportPg ClassListImportPg = (pageObjects.OHISS.ClassListImportPg) BasePage
					.getWebPage(pageObjects.OHISS.ClassListImportPg.PAGE, driver);

			action = "Class List Import [Validate Import Successful]";
			if(ClassListImportPg.getElement_SuccessfulInfoLabel(driver, properties)==null) {
				test.fail(action + " - failed");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
}
