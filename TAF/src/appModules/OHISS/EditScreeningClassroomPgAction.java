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

public class EditScreeningClassroomPgAction extends BaseAction {

	public static void ValidateEditScreeningClassroomPg(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.OHISS.EditScreeningClassroomPg EditScreeningClassroomPg = (pageObjects.OHISS.EditScreeningClassroomPg) BasePage
					.getWebPage(pageObjects.OHISS.EditScreeningClassroomPg.PAGE, driver);

			action = "EditScreeningClassroomPg [GradeLabel]";
			if (EditScreeningClassroomPg.verifyPresent_GradeLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningClassroomPg [ClassGroupLabel]";
			if (EditScreeningClassroomPg.verifyPresent_ClassGroupLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningClassroomPg [TeacherInstructorNameLabel]";
			if (EditScreeningClassroomPg.verifyPresent_TeacherInstructorNameLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningClassroomPg [EffectiveStartYearLabel]";
			if (EditScreeningClassroomPg.verifyPresent_EffectiveStartYearLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningClassroomPg [ScreeningTypeDropDown]";
			if (EditScreeningClassroomPg.verifyPresent_ScreeningTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningClassroomPg [StudentsListStudentNameLink]";
			if (EditScreeningClassroomPg.verifyPresent_StudentsListStudentNameLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningClassroomPg [DeleteStudentButton]";
			if (EditScreeningClassroomPg.verifyPresent_DeleteStudentButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningClassroomPg [NewStudentButton]";
			if (EditScreeningClassroomPg.verifyPresent_NewStudentButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningClassroomPg [GoBackButton]";
			if (EditScreeningClassroomPg.verifyPresent_GoBackButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "EditScreeningClassroomPg [CancelButton]";
			if (EditScreeningClassroomPg.verifyPresent_CancelButton(driver, properties) != null) {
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
