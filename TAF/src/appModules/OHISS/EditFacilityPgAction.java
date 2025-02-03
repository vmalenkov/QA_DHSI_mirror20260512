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

public class EditFacilityPgAction extends BaseAction {

	public static void ValidateEditFacilityPg(WebDriver driver,ExtentTest test,Properties properties) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
		pageObjects.OHISS.EditFacilityPg EditFacilityPg=(pageObjects.OHISS.EditFacilityPg)BasePage.getWebPage(pageObjects.OHISS.EditFacilityPg.PAGE, driver);

		action = "EditFacilityPg [facilityNumberLabel]";
		if(EditFacilityPg.verifyPresent_facilityNumberLabel(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [facilityNameTextBox]";
		if(EditFacilityPg.verifyPresent_facilityNameTextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [facilityTypeDropDown]";
		if(EditFacilityPg.verifyPresent_facilityTypeDropDown(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [facilityBoardDropDown]";
		if(EditFacilityPg.verifyPresent_facilityBoardDropDown(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [SalutationDropDown]";
		if(EditFacilityPg.verifyPresent_SalutationDropDown(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [LastNameTextBox]";
		if(EditFacilityPg.verifyPresent_LastNameTextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [FirstNameTextBox]";
		if(EditFacilityPg.verifyPresent_FirstNameTextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [EmailTextBox]";
		if(EditFacilityPg.verifyPresent_EmailTextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [UnitTextBox]";
		if(EditFacilityPg.verifyPresent_UnitTextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [RuralRouteTextBox]";
		if(EditFacilityPg.verifyPresent_RuralRouteTextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [StreetNumberTextBox]";
		if(EditFacilityPg.verifyPresent_StreetNumberTextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [StreetNameTextBox]";
		if(EditFacilityPg.verifyPresent_StreetNameTextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [StreetTypeDropDown]";
		if(EditFacilityPg.verifyPresent_StreetTypeDropDown(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [StreetDirectionDropDown]";
		if(EditFacilityPg.verifyPresent_StreetDirectionDropDown(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [AddressLine2TextBox]";
		if(EditFacilityPg.verifyPresent_AddressLine2TextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [CityTextBox]";
		if(EditFacilityPg.verifyPresent_CityTextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [ProvinceDropDown]";
		if(EditFacilityPg.verifyPresent_ProvinceDropDown(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [PostalCodeTextBox]";
		if(EditFacilityPg.verifyPresent_PostalCodeTextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [PoboxTextBox]";
		if(EditFacilityPg.verifyPresent_PoboxTextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [StationInformationTextBox]";
		if(EditFacilityPg.verifyPresent_StationInformationTextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [PhoneTextBox]";
		if(EditFacilityPg.verifyPresent_PhoneTextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [ExtTextBox]";
		if(EditFacilityPg.verifyPresent_ExtTextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [FaxTextBox]";
		if(EditFacilityPg.verifyPresent_FaxTextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [AddressMemoTextBox]";
		if(EditFacilityPg.verifyPresent_AddressMemoTextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [AssociateToThisPhuCheckBox]";
		if(EditFacilityPg.verifyPresent_AssociateToThisPhuCheckBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [DeactivateButton]";
		if(EditFacilityPg.verifyPresent_DeactivateButton(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [SaveButton]";
		if(EditFacilityPg.verifyPresent_SaveButton(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "EditFacilityPg [GoBackButton]";
		if(EditFacilityPg.verifyPresent_GoBackButton(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}


		if (test.getStatus() != Status.PASS) {
		BaseAction.takeScreenShot(action, test, driver, reportFolder);
		}
		}catch (Exception e){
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
}
