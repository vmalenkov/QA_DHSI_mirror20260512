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

public class ClassListImportAddRejecPgAction extends BaseAction {

	public static void ValidateClassListImportAddRejecPg(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.OHISS.ClassListImportAddRejecPg ClassListImportAddRejecPg = (pageObjects.OHISS.ClassListImportAddRejecPg) BasePage
					.getWebPage(pageObjects.OHISS.ClassListImportAddRejecPg.PAGE, driver);

			action = "ClassListImportAddRejecPg [AddButton]";
			if (ClassListImportAddRejecPg.verifyPresent_AddButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClassListImportAddRejecPg [RejectButton]";
			if (ClassListImportAddRejecPg.verifyPresent_RejectButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClassListImportAddRejecPg [UpdateButton]";
			if (ClassListImportAddRejecPg.verifyPresent_UpdateButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClassListImportAddRejecPg [SelectAllCheckBox]";
			if (ClassListImportAddRejecPg.verifyPresent_SelectAllCheckBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClassListImportAddRejecPg [PanoramaIdLabel]";
			if (ClassListImportAddRejecPg.verifyPresent_PanoramaIdLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void FillChooseFileTextBox(WebDriver driver, Properties properties, ExtentTest test, String inputdata)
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

	public static void Import(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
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

}
