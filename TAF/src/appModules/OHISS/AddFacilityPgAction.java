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

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;

public class AddFacilityPgAction extends BaseAction {

	public static void ValidateAddFacilityPg(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		
		try {
			pageObjects.OHISS.AddFacilityPg AddFacilityPg = (pageObjects.OHISS.AddFacilityPg) BasePage
					.getWebPage(pageObjects.OHISS.AddFacilityPg.PAGE, driver);

			action = "AddFacilityPg [FacilityNumberTextBox]";
			if (AddFacilityPg.verifyPresent_FacilityNumberTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [FacilityTypeDropDown]";
			if (AddFacilityPg.verifyPresent_FacilityTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [FacilityNameTextBox]";
			if (AddFacilityPg.verifyPresent_FacilityNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [FacilityBoardDropDown]";
			if (AddFacilityPg.verifyPresent_FacilityBoardDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [SalutationDropDown]";
			if (AddFacilityPg.verifyPresent_SalutationDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [FirstNameTextBox]";
			if (AddFacilityPg.verifyPresent_FirstNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [LastNameTextBox]";
			if (AddFacilityPg.verifyPresent_LastNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [EmailTextBox]";
			if (AddFacilityPg.verifyPresent_EmailTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [UnitTextBox]";
			if (AddFacilityPg.verifyPresent_UnitTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [RuralRouteTextBox]";
			if (AddFacilityPg.verifyPresent_RuralRouteTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [StreetNumberTextBox]";
			if (AddFacilityPg.verifyPresent_StreetNumberTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [StreetNameTextBox]";
			if (AddFacilityPg.verifyPresent_StreetNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [StreetTypeDropDown]";
			if (AddFacilityPg.verifyPresent_StreetTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [StreetDirectionDropDown]";
			if (AddFacilityPg.verifyPresent_StreetDirectionDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [ProvinceDropDown]";
			if (AddFacilityPg.verifyPresent_ProvinceDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [AddressLine2TextBox]";
			if (AddFacilityPg.verifyPresent_AddressLine2TextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [CityTextBox]";
			if (AddFacilityPg.verifyPresent_CityTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [PostalCodeTextBox]";
			if (AddFacilityPg.verifyPresent_PostalCodeTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [PoboxTextBox]";
			if (AddFacilityPg.verifyPresent_PoboxTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [StationInformationTextBox]";
			if (AddFacilityPg.verifyPresent_StationInformationTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [PhoneTextBox]";
			if (AddFacilityPg.verifyPresent_PhoneTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [ExtTextBox]";
			if (AddFacilityPg.verifyPresent_ExtTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [FaxTextBox]";
			if (AddFacilityPg.verifyPresent_FaxTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [FaxTextBox]";
			if (AddFacilityPg.verifyPresent_FaxTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [AddressMemoTextBox]";
			if (AddFacilityPg.verifyPresent_AddressMemoTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "AddFacilityPg [AddButton]";
			if (AddFacilityPg.verifyPresent_AddButton(driver, properties) != null) {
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
		String action = "Add Screening Session [Fill Facility Number]";

		try {
			if(inputdata.isEmpty() || inputdata.equalsIgnoreCase("NA")) {
				test.skip(action+" - NO input");
			}else {
				pageObjects.OHISS.AddFacilityPg AddFacilityPg = (pageObjects.OHISS.AddFacilityPg) BasePage
						.getWebPage(pageObjects.OHISS.AddFacilityPg.PAGE, driver);
	
				AddFacilityPg.fill_FacilityNumberTextBox(inputdata, 0);
				String actual = AddFacilityPg.getText_FacilityNumberTextBox();
	
				if (!actual.equalsIgnoreCase(inputdata)) {
					test.fail(action + " - actual [" + actual + "] doesn't match expected [" + inputdata + "]");
				}
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void FillFacilityName(WebDriver driver, Properties properties, ExtentTest test, String inputdata)
			throws Exception {
		String action = "Add Screening Session [Fill Facility Name]";

		try {
			if(inputdata.isEmpty() || inputdata.equalsIgnoreCase("NA")) {
				test.skip(action+" - NO input");
			}else {
				pageObjects.OHISS.AddFacilityPg AddFacilityPg = (pageObjects.OHISS.AddFacilityPg) BasePage
						.getWebPage(pageObjects.OHISS.AddFacilityPg.PAGE, driver);
	
				AddFacilityPg.fill_FacilityNameTextBox(inputdata, 0);
				String actual = AddFacilityPg.getText_FacilityNameTextBox();
	
				if (!actual.equalsIgnoreCase(inputdata)) {
					test.fail(action + " - actual [" + actual + "] doesn't match expected [" + inputdata + "]");
				}
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void FillStreetNumber(WebDriver driver, Properties properties, ExtentTest test, String inputdata)
			throws Exception {
		String action = "Add Screening Session [Fill Street Number]";

		try {
			if(inputdata.isEmpty() || inputdata.equalsIgnoreCase("NA")) {
				test.skip(action+" - NO input");
			}else {
				pageObjects.OHISS.AddFacilityPg AddFacilityPg = (pageObjects.OHISS.AddFacilityPg) BasePage
						.getWebPage(pageObjects.OHISS.AddFacilityPg.PAGE, driver);
	
				AddFacilityPg.fill_StreetNumberTextBox(inputdata, 0);
				String actual = AddFacilityPg.getText_StreetNumberTextBox();
	
				if (!actual.equalsIgnoreCase(inputdata)) {
					test.fail(action + " - actual [" + actual + "] doesn't match expected [" + inputdata + "]");
				}
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void FillStreetName(WebDriver driver, Properties properties, ExtentTest test, String inputdata)
			throws Exception {
		String action = "Add Screening Session [Fill Street Name]";

		try {
			if(inputdata.isEmpty() || inputdata.equalsIgnoreCase("NA")) {
				test.skip(action+" - NO input");
			}else {
				pageObjects.OHISS.AddFacilityPg AddFacilityPg = (pageObjects.OHISS.AddFacilityPg) BasePage
						.getWebPage(pageObjects.OHISS.AddFacilityPg.PAGE, driver);
	
				AddFacilityPg.fill_StreetNameTextBox(inputdata, 0);
				String actual = AddFacilityPg.getText_StreetNameTextBox();
	
				if (!actual.equalsIgnoreCase(inputdata)) {
					test.fail(action + " - actual [" + actual + "] doesn't match expected [" + inputdata + "]");
				}
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void FillCity(WebDriver driver, Properties properties, ExtentTest test, String inputdata)
			throws Exception {
		String action = "Add Screening Session [Fill City]";

		try {
			if(inputdata.isEmpty() || inputdata.equalsIgnoreCase("NA")) {
				test.skip(action+" - NO input");
			}else {
				pageObjects.OHISS.AddFacilityPg AddFacilityPg = (pageObjects.OHISS.AddFacilityPg) BasePage
						.getWebPage(pageObjects.OHISS.AddFacilityPg.PAGE, driver);
	
				AddFacilityPg.fill_CityTextBox(inputdata, 0);
				String actual = AddFacilityPg.getText_CityTextBox();
	
				if (!actual.equalsIgnoreCase(inputdata)) {
					test.fail(action + " - actual [" + actual + "] doesn't match expected [" + inputdata + "]");
				}
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SelectFacilityType(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "Add Facility [Select Facility Type]";

		try {
			if(inputdata.isEmpty() || inputdata.equalsIgnoreCase("NA")) {
				test.skip(action + " - NO input");
			}else {
				pageObjects.OHISS.AddFacilityPg AddFacilityPg = (pageObjects.OHISS.AddFacilityPg) BasePage
						.getWebPage(pageObjects.OHISS.AddFacilityPg.PAGE, driver);
	
				action += " [" + inputdata + "]";
				AddFacilityPg.select_FacilityTypeDropDown(inputdata, properties);
				AddFacilityPg.click_FacilityNameTextBox(properties);
				test.pass(action + " - pass");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SelectFacilityBoard(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "Add Facility [Select Facility Board]";

		try {
			if(inputdata.isEmpty() || inputdata.equalsIgnoreCase("NA")) {
				test.skip(action + " - NO input");
			}else {
				pageObjects.OHISS.AddFacilityPg AddFacilityPg = (pageObjects.OHISS.AddFacilityPg) BasePage
						.getWebPage(pageObjects.OHISS.AddFacilityPg.PAGE, driver);
	
				action += " [" + inputdata + "]";
				AddFacilityPg.select_FacilityBoardDropDown(inputdata, properties);
				AddFacilityPg.click_FacilityNameTextBox(properties);
				test.pass(action + " - pass");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void Add(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";

		try {
			pageObjects.OHISS.AddFacilityPg AddFacilityPg = (pageObjects.OHISS.AddFacilityPg) BasePage
					.getWebPage(pageObjects.OHISS.AddFacilityPg.PAGE, driver);

			action = "Add Facility [Add]";
			AddFacilityPg.click_AddButton(properties);

			List<WebElement> errs = pageObjects.OHISS.AddFacilityPg.findElements(driver,
					pageObjects.OHISS.AddFacilityPg.PAGE, "ValidationErrorWebElement");

			if (errs.size() == 0) {
				test.pass(action + " - pass");
			} else {
				action += " Error(s): ";
				for (WebElement err : errs) {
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
