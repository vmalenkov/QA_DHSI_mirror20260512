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

public class ScreeningResultDetailsPgAction extends BaseAction {

	public static void ValidateScreeningResultDetailsPg(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.OHISS.ScreeningResultDetailsPg ScreeningResultDetailsPg = (pageObjects.OHISS.ScreeningResultDetailsPg) BasePage
					.getWebPage(pageObjects.OHISS.ScreeningResultDetailsPg.PAGE, driver);

			action = "ScreeningResultDetailsPg [LastNameLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_LastNameLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [FirstNameLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_FirstNameLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [GenderLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_GenderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [DOBLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_DOBLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [OHCNLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_OHCNLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [OHCNVersionLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_OHCNVersionLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [PanoramaIdLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_PanoramaIdLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [FacilityBoardLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_FacilityBoardLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [FacilityNameLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_FacilityNameLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [ClassroomLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_ClassroomLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [ScreeningTypeDropDown]";
			if (ScreeningResultDetailsPg.verifyPresent_ScreeningTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [ScreenedByLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_ScreenedByLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [ScreeningDateLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_ScreeningDateLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [RecipientStatusLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_RecipientStatusLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [ClinicalFindingsLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_ClinicalFindingsLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [NCRLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_NCRLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [CUCLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_CUCLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [NonUrgentLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_NonUrgentLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [PATFLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_PATFLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [PFSLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_PFSLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [ScalingLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_ScalingLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [DecayNumberLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_DecayNumberLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [MissingNumberLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_MissingNumberLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [FilledNumberLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_FilledNumberLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [GNGLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_GNGLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [FluorosisLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_FluorosisLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [NoteLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_NoteLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [ClientSearchButton]";
			if (ScreeningResultDetailsPg.verifyPresent_ClientSearchButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [EditLink]";
			if (ScreeningResultDetailsPg.verifyPresent_EditLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateScreeningResultScreeningDate(WebDriver driver, Properties properties, ExtentTest test, String inputdata)
			throws Exception {
		String action = "";

		try {
			action = "Edit Screening Student [Navigate Screening Result] [" + ((inputdata.isEmpty()||inputdata.equalsIgnoreCase("NA"))?"FIRST":inputdata) + "]";
			List <WebElement> wes = pageObjects.OHISS.EditScreeningStudentPg.findElements(driver, pageObjects.OHISS.EditScreeningStudentPg.PAGE, "ScreeningResultScreeningDateLink");			
			
			if(wes.size() == 0) {
				test.fail(action + " - Screening Date web elements are missing");
			}else {				
				for(WebElement we : wes) {
					if(inputdata.isEmpty()||inputdata.equalsIgnoreCase("NA")||we.getText().equalsIgnoreCase(inputdata)) {
						we.click();
						test.pass(action + " - clicked");
						return;
					}
				}
				test.fail(action + " - Screening Date is missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

}
