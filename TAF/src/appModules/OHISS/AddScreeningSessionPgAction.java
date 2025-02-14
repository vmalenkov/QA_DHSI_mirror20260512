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
import utility.Util;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

public class AddScreeningSessionPgAction extends BaseAction {

	public static void ValidateAddScreeningSessionPg(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		
		try {
			pageObjects.OHISS.AddScreeningSessionPg AddScreeningSessionPg = (pageObjects.OHISS.AddScreeningSessionPg) BasePage
					.getWebPage(pageObjects.OHISS.AddScreeningSessionPg.PAGE, driver);

			action = "AddScreeningSessionPg [ScreeningDateTextBox]";
			if (AddScreeningSessionPg.verifyPresent_ScreeningDateTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddScreeningSessionPg [SessionDescriptionTextBox]";
			if (AddScreeningSessionPg.verifyPresent_SessionDescriptionTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddScreeningSessionPg [StatusTextBox]";
			if (AddScreeningSessionPg.verifyPresent_StatusTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddScreeningSessionPg [ScreeningTypeDropDown]";
			if (AddScreeningSessionPg.verifyPresent_ScreeningTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddScreeningSessionPg [FacilityTypeDropDown]";
			if (AddScreeningSessionPg.verifyPresent_FacilityTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddScreeningSessionPg [FacilityBoardDropDown]";
			if (AddScreeningSessionPg.verifyPresent_FacilityBoardDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddScreeningSessionPg [FacilityDropDown]";
			if (AddScreeningSessionPg.verifyPresent_FacilityDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddScreeningSessionPg [SaveButton]";
			if (AddScreeningSessionPg.verifyPresent_SaveButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddScreeningSessionPg [GoBackButton]";
			if (AddScreeningSessionPg.verifyPresent_GoBackButton(driver, properties) != null) {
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
	
	public static void SelectScreeningType(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";

		try {
			if(inputdata.isEmpty() || inputdata.equalsIgnoreCase("NA")) {
				test.skip("Add Screening Session [Select Screening Type] - NO input");
			}else {
				pageObjects.OHISS.AddScreeningSessionPg AddScreeningSessionPg = (pageObjects.OHISS.AddScreeningSessionPg) BasePage
						.getWebPage(pageObjects.OHISS.AddScreeningSessionPg.PAGE, driver);
	
				action = "Add Screening Session [Select Screening Type] [" + inputdata + "]";
				AddScreeningSessionPg.select_ScreeningTypeDropDown(inputdata, properties);
				test.pass(action + " - pass");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SelectFacilityType(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";

		try {
			if(inputdata.isEmpty() || inputdata.equalsIgnoreCase("NA")) {
				test.skip("Add Screening Session [Select Facility Type] - NO input");
			}else {
				pageObjects.OHISS.AddScreeningSessionPg AddScreeningSessionPg = (pageObjects.OHISS.AddScreeningSessionPg) BasePage
						.getWebPage(pageObjects.OHISS.AddScreeningSessionPg.PAGE, driver);
	
				action = "Add Screening Session [Select Facility Type] [" + inputdata + "]";
				AddScreeningSessionPg.select_FacilityTypeDropDown(inputdata, properties);
				AddScreeningSessionPg.click_SessionDescriptionTextBox(properties);
				test.pass(action + " - pass");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SelectFacilityBoard(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";

		try {
			if(inputdata.isEmpty() || inputdata.equalsIgnoreCase("NA")) {
				test.skip("Add Screening Session [Select Facility Board] - NO input");
			}else {
				pageObjects.OHISS.AddScreeningSessionPg AddScreeningSessionPg = (pageObjects.OHISS.AddScreeningSessionPg) BasePage
						.getWebPage(pageObjects.OHISS.AddScreeningSessionPg.PAGE, driver);
	
				action = "Add Screening Session [Select Facility Board] [" + inputdata + "]";
				AddScreeningSessionPg.select_FacilityBoardDropDown(inputdata, properties);
				AddScreeningSessionPg.click_SessionDescriptionTextBox(properties);
				test.pass(action + " - pass");
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SelectFacility(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";

		try {
			if(inputdata.isEmpty() || inputdata.equalsIgnoreCase("NA")) {
				test.skip("Add Screening Session [Select Facility] - NO input");
			}else {
				pageObjects.OHISS.AddScreeningSessionPg AddScreeningSessionPg = (pageObjects.OHISS.AddScreeningSessionPg) BasePage
						.getWebPage(pageObjects.OHISS.AddScreeningSessionPg.PAGE, driver);
	
				action = "Add Screening Session [Select Facility] [" + inputdata + "]";
				AddScreeningSessionPg.select_FacilityDropDown(inputdata, properties);
				AddScreeningSessionPg.click_SessionDescriptionTextBox(properties);
				test.pass(action + " - pass");
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void FillScreeningDate(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";

		try {
			if(inputdata.isEmpty() || inputdata.equalsIgnoreCase("NA")) {
				test.skip("Add Screening Session [Fill Screening Date] - NO input");
			}else {
				pageObjects.OHISS.AddScreeningSessionPg AddScreeningSessionPg = (pageObjects.OHISS.AddScreeningSessionPg) BasePage
						.getWebPage(pageObjects.OHISS.AddScreeningSessionPg.PAGE, driver);
	
				action = "Add Screening Session [Fill Screening Date] [" + inputdata + "]";
				AddScreeningSessionPg.fill_ScreeningDateTextBox(Util.processDataKeyword(inputdata, properties), 0);
				test.pass(action + " - pass");
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void FillSessionDescription(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";

		try {
			if(inputdata.isEmpty() || inputdata.equalsIgnoreCase("NA")) {
				test.skip("Add Screening Session [Fill Session Description] - NO input");
			}else {
				pageObjects.OHISS.AddScreeningSessionPg AddScreeningSessionPg = (pageObjects.OHISS.AddScreeningSessionPg) BasePage
						.getWebPage(pageObjects.OHISS.AddScreeningSessionPg.PAGE, driver);
	
				action = "Add Screening Session [Fill Session Description] [" + inputdata + "]";
				AddScreeningSessionPg.fill_SessionDescriptionTextBox(Util.processDataKeyword(inputdata, properties), 0);
				test.pass(action + " - pass");
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void Save(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";

		try {
			pageObjects.OHISS.AddScreeningSessionPg AddScreeningSessionPg = (pageObjects.OHISS.AddScreeningSessionPg) BasePage
					.getWebPage(pageObjects.OHISS.AddScreeningSessionPg.PAGE, driver);

			action = "Add Screening Session [Save]";
			AddScreeningSessionPg.click_SaveButton(properties);
			
			List <WebElement> errs = pageObjects.OHISS.AddScreeningSessionPg.findElements(driver, pageObjects.OHISS.AddScreeningSessionPg.PAGE, "ValidationErrorWebElement");			
			
			if(errs.size() == 0) {
				test.pass(action + " - pass");
			}else {
				action += " Error(s): ";
				for(WebElement err : errs) {
					action += "\r" + err.getText() + "; ";
				}
				test.fail(action);
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}	
}
