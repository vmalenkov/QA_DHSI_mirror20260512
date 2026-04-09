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

public class CDAddUpdateAddressActions extends BaseAction {

	public static void ValidateCDAddUpdateAddress(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.REACT.CDAddUpdateAddress CDAddUpdateAddress = (pageObjects.REACT.CDAddUpdateAddress) BasePage
					.getWebPage(pageObjects.REACT.CDAddUpdateAddress.PAGE, driver);

			action = "CDAddUpdateAddress [AddressTypeTextBox]";
			if (CDAddUpdateAddress.verifyPresent_AddressTypeTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CDAddUpdateAddress [AddressTypeButton]";
			if (CDAddUpdateAddress.verifyPresent_AddressTypeButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CDAddUpdateAddress [StreetNumberTextBox]";
			if (CDAddUpdateAddress.verifyPresent_StreetNumberTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CDAddUpdateAddress [StreetNameTextBox]";
			if (CDAddUpdateAddress.verifyPresent_StreetNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CDAddUpdateAddress [StreetTypeTextBox]";
			if (CDAddUpdateAddress.verifyPresent_StreetTypeTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CDAddUpdateAddress [StreetTypeButton]";
			if (CDAddUpdateAddress.verifyPresent_StreetTypeButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CDAddUpdateAddress [ProvinceTextBox]";
			if (CDAddUpdateAddress.verifyPresent_ProvinceTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CDAddUpdateAddress [CityTextBox]";
			if (CDAddUpdateAddress.verifyPresent_CityTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CDAddUpdateAddress [CityButton]";
			if (CDAddUpdateAddress.verifyPresent_CityButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CDAddUpdateAddress [PostalCodeTextBox]";
			if (CDAddUpdateAddress.verifyPresent_PostalCodeTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CDAddUpdateAddress [CancelButton]";
			if (CDAddUpdateAddress.verifyPresent_CancelButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CDAddUpdateAddress [AddEditButton]";
			if (CDAddUpdateAddress.verifyPresent_AddEditButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "CDAddUpdateAddress [CloseButton]";
			if (CDAddUpdateAddress.verifyPresent_CloseButton(driver, properties) != null) {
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

	public static void FillAddressDetails(WebDriver driver, Properties properties, ExtentTest test, String AddressType,
			String StreetNumber, String StreetName, String StreetType, String Province, String City, String PostalCode)
			throws Exception {
		String action = "";
		try {

			pageObjects.REACT.CDAddUpdateAddress CDAddUpdateAddress = (pageObjects.REACT.CDAddUpdateAddress) BasePage
					.getWebPage(pageObjects.REACT.CDAddUpdateAddress.PAGE, driver);

			action = "Add/Update Address [AddressType]";
			if (AddressType.equalsIgnoreCase("NA")) {
				test.pass(action + " - skipped");
			} else {
				CDAddUpdateAddress.click_AddressTypeButton(properties);

				if (CDAddUpdateAddress.verifyPresent_AddressTypeList(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					CDAddUpdateAddress.select_AddressTypeList(AddressType, properties);
					test.pass(action + " - filled ["
							+ CDAddUpdateAddress.getElement_AddressTypeTextBox(driver, properties).getAttribute("value")
							+ "]");
				}
			}

			action = "Add/Update Address [StreetNumber]";
			if (StreetNumber.equalsIgnoreCase("NA")) {
				test.pass(action + " - skipped");
			} else {
				CDAddUpdateAddress.fill_StreetNumberTextBox(StreetNumber, 0);
				test.pass(action + " - filled ["
						+ CDAddUpdateAddress.getElement_StreetNumberTextBox(driver, properties).getAttribute("value")
						+ "]");
			}

			action = "Add/Update Address [StreetName]";
			if (StreetName.equalsIgnoreCase("NA")) {
				test.pass(action + " - skipped");
			} else {
				CDAddUpdateAddress.fill_StreetNameTextBox(StreetName, 0);
				test.pass(action + " - filled ["
						+ CDAddUpdateAddress.getElement_StreetNameTextBox(driver, properties).getAttribute("value")
						+ "]");
			}

			action = "Add/Update Address [StreetType]";
			if (StreetType.equalsIgnoreCase("NA")) {
				test.pass(action + " - skipped");
			} else {
				CDAddUpdateAddress.click_StreetTypeButton(properties);
				if (CDAddUpdateAddress.verifyPresent_StreetTypeList(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					CDAddUpdateAddress.select_StreetTypeList(StreetType, properties);
					test.pass(action + " - filled ["
							+ CDAddUpdateAddress.getElement_StreetTypeTextBox(driver, properties).getAttribute("value")
							+ "]");
				}
			}

			/*
			 * action = "Add/Update Address [Province]"; if
			 * (Province.equalsIgnoreCase("NA")) { test.pass(action + " - skipped"); } else
			 * { CDAddUpdateAddress.fill_ProvinceTextBox(Province, 0); test.pass(action +
			 * " - filled [" + CDAddUpdateAddress.getElement_ProvinceTextBox(driver,
			 * properties).getAttribute("value") + "]"); }
			 */

			action = "Add/Update Address [PostalCode]";
			if (PostalCode.equalsIgnoreCase("NA")) {
				test.pass(action + " - skipped");
			} else {
				CDAddUpdateAddress.fill_PostalCodeTextBox(PostalCode, 0);
				test.pass(action + " - filled ["
						+ CDAddUpdateAddress.getElement_PostalCodeTextBox(driver, properties).getAttribute("value")
						+ "]");
			}

			action = "Add/Update Address [City]";
			if (City.equalsIgnoreCase("NA")) {
				test.pass(action + " - skipped");
			} else {
				CDAddUpdateAddress.click_CityButton(properties);
				if (CDAddUpdateAddress.verifyPresent_CityList(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					CDAddUpdateAddress.select_CityList(City, properties);
					test.pass(action + " - filled ["
							+ CDAddUpdateAddress.getElement_CityTextBox(driver, properties).getAttribute("value")
							+ "]");
				}
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void AddEdit(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
		String action = "";

		try {
			pageObjects.REACT.CDAddUpdateAddress CDAddUpdateAddress = (pageObjects.REACT.CDAddUpdateAddress) BasePage
					.getWebPage(pageObjects.REACT.CDAddUpdateAddress.PAGE, driver);

			action = "Add/Update Address [AddEdit Button]";
			if (CDAddUpdateAddress.verifyPresent_AddEditButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				CDAddUpdateAddress.click_AddEditButton(properties);
				test.pass(action + " - clicked");
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

}
