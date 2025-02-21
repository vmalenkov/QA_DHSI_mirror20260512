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

public class ClassroomListPgAction extends BaseAction {

	public static void ValidateClassroomListPg(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		
		try {
			pageObjects.OHISS.ClassroomListPg ClassroomListPg = (pageObjects.OHISS.ClassroomListPg) BasePage
					.getWebPage(pageObjects.OHISS.ClassroomListPg.PAGE, driver);

			action = "ClassroomListPg [FacilityNumberLabel]";
			if (ClassroomListPg.verifyPresent_FacilityNumberLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClassroomListPg [FacilityNameLabel]";
			if (ClassroomListPg.verifyPresent_FacilityNameLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClassroomListPg [FacilityTypeLabel]";
			if (ClassroomListPg.verifyPresent_FacilityTypeLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClassroomListPg [FacilityBoardLabel]";
			if (ClassroomListPg.verifyPresent_FacilityBoardLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClassroomListPg [OfficeAddressLabel]";
			if (ClassroomListPg.verifyPresent_OfficeAddressLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClassroomListPg [ClassroomListClassLink]";
			if (ClassroomListPg.verifyPresent_ClassroomListClassLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClassroomListPg [DeleteClassroomButton]";
			if (ClassroomListPg.verifyPresent_DeleteClassroomButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClassroomListPg [NewClassroomButton]";
			if (ClassroomListPg.verifyPresent_NewClassroomButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClassroomListPg [GoBackButton]";
			if (ClassroomListPg.verifyPresent_GoBackButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectAll(WebDriver driver, Properties properties, ExtentTest test, String inputdata)
			throws Exception {
		String action = "";

		try {
			pageObjects.OHISS.ClassListImportAddRejecPg ClassListImportAddRejecPg = (pageObjects.OHISS.ClassListImportAddRejecPg) BasePage
					.getWebPage(pageObjects.OHISS.ClassListImportAddRejecPg.PAGE, driver);

			action = "Class List Import Add/Rejec [Select All]";
			ClassListImportAddRejecPg.select_SelectAllCheckBox(properties);

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void Add(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";

		try {
			pageObjects.OHISS.ClassListImportAddRejecPg ClassListImportAddRejecPg = (pageObjects.OHISS.ClassListImportAddRejecPg) BasePage
					.getWebPage(pageObjects.OHISS.ClassListImportAddRejecPg.PAGE, driver);

			action = "Class List Import Add/Rejec [Add]";
			ClassListImportAddRejecPg.click_AddButton(properties);

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

}
