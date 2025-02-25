package appModules.OHISS;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.ExcelUtils;
import utility.Properties;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;

public class EditScreeningStudentPgAction extends BaseAction {

	public static void ValidateEditScreeningStudentPg(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		
		try {
			pageObjects.OHISS.EditScreeningStudentPg EditScreeningStudentPg = (pageObjects.OHISS.EditScreeningStudentPg) BasePage
					.getWebPage(pageObjects.OHISS.EditScreeningStudentPg.PAGE, driver);

			action = "EditScreeningStudentPg [LastNameTextBox]";
			if (EditScreeningStudentPg.verifyPresent_LastNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [FirstNameTextBox]";
			if (EditScreeningStudentPg.verifyPresent_FirstNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [GenderDropDown]";
			if (EditScreeningStudentPg.verifyPresent_GenderDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [DOBTextBox]";
			if (EditScreeningStudentPg.verifyPresent_DOBTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [OHCNTextBox]";
			if (EditScreeningStudentPg.verifyPresent_OHCNTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [OHCNVersionTextBox]";
			if (EditScreeningStudentPg.verifyPresent_OHCNVersionTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [LanguageDropDown]";
			if (EditScreeningStudentPg.verifyPresent_LanguageDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [OriginDropDown]";
			if (EditScreeningStudentPg.verifyPresent_OriginDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [ScreeningTypeDropDown]";
			if (EditScreeningStudentPg.verifyPresent_ScreeningTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [NoteTextBox]";
			if (EditScreeningStudentPg.verifyPresent_NoteTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [UnitTextBox]";
			if (EditScreeningStudentPg.verifyPresent_UnitTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [StreetNumberTextBox]";
			if (EditScreeningStudentPg.verifyPresent_StreetNumberTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [StreetNameTextBox]";
			if (EditScreeningStudentPg.verifyPresent_StreetNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [StreetTypeDropDown]";
			if (EditScreeningStudentPg.verifyPresent_StreetTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [StreetDirectionDropDown]";
			if (EditScreeningStudentPg.verifyPresent_StreetDirectionDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [CityTextBox]";
			if (EditScreeningStudentPg.verifyPresent_CityTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [PostalCodeTextBox]";
			if (EditScreeningStudentPg.verifyPresent_PostalCodeTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [HomePhoneTextBox]";
			if (EditScreeningStudentPg.verifyPresent_HomePhoneTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [WorkPhoneTextBox]";
			if (EditScreeningStudentPg.verifyPresent_WorkPhoneTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [GuardianRelationshipDropDown]";
			if (EditScreeningStudentPg.verifyPresent_GuardianRelationshipDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [SalutationDropDown]";
			if (EditScreeningStudentPg.verifyPresent_SalutationDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [GuardianLastNameTextBox]";
			if (EditScreeningStudentPg.verifyPresent_GuardianLastNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [GuardianFirstNameTextBox]";
			if (EditScreeningStudentPg.verifyPresent_GuardianFirstNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [SaveButton]";
			if (EditScreeningStudentPg.verifyPresent_SaveButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [FacilityAttendanceHistoryRowWebElement]";
			if (EditScreeningStudentPg.verifyPresent_FacilityAttendanceHistoryRowWebElement(driver,
					properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [TransferSchoolButton]";
			if (EditScreeningStudentPg.verifyPresent_TransferSchoolButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [AddDentalScreeningResultButton]";
			if (EditScreeningStudentPg.verifyPresent_AddDentalScreeningResultButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningStudentPg [CancelButton]";
			if (EditScreeningStudentPg.verifyPresent_CancelButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateStudentsListStudentName(WebDriver driver, Properties properties, ExtentTest test, String inputdata)
			throws Exception {
		String action = "";

		try {
			action = "Edit Screening Classroom [Navigate Students List Student Name] [" + ((inputdata.isEmpty()||inputdata.equalsIgnoreCase("NA"))?"FIRST":inputdata) + "]";
			List <WebElement> wes = pageObjects.OHISS.EditScreeningClassroomPg.findElements(driver, pageObjects.OHISS.EditScreeningClassroomPg.PAGE, "StudentsListStudentNameLink");			
			
			if(wes.size() == 0) {
				test.fail(action + " - Student Name web elements are missing");
			}else {				
				for(WebElement we : wes) {
					if(inputdata.isEmpty()||inputdata.equalsIgnoreCase("NA")||we.getText().equalsIgnoreCase(inputdata)) {
						we.click();
						test.pass(action + " - clicked");
						return;
					}
				}
				test.fail(action + " - Student Name is missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

}
