package appModules.REACT;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebElement;

public class ExtraDoseActions extends REACTBaseActions {
	public static void ValidateExtraDose(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
		String action = "";

		try {
			pageObjects.REACT.ExtraDose ExtraDose = (pageObjects.REACT.ExtraDose) BasePage
					.getWebPage(pageObjects.REACT.ExtraDose.PAGE, driver);

			action = "ExtraDose [DateHeaderLabel]";
			if (ExtraDose.verifyPresent_DateHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ExtraDose [LotNumberHeaderLabel]";
			if (ExtraDose.verifyPresent_LotNumberHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ExtraDose [ImmunizingAgentHeaderLabel]";
			if (ExtraDose.verifyPresent_ImmunizingAgentHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ExtraDose [ProviderHeaderLabel]";
			if (ExtraDose.verifyPresent_ProviderHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ExtraDose [CommentHeaderLabel]";
			if (ExtraDose.verifyPresent_CommentHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ExtraDose [NumberOfDosesHeaderLabel]";
			if (ExtraDose.verifyPresent_NumberOfDosesHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ExtraDose [ActionHeaderLabel]";
			if (ExtraDose.verifyPresent_ActionHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ExtraDose [DoseInfoHeaderLabel]";
			if (ExtraDose.verifyPresent_DoseInfoHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ExtraDose [AddDoseButton]";
			if (ExtraDose.verifyPresent_AddDoseButton(driver, properties) != null) {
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

	public static void ValidateExtraDoseNewRow(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";

		try {
			pageObjects.REACT.ExtraDose ExtraDose = (pageObjects.REACT.ExtraDose) BasePage
					.getWebPage(pageObjects.REACT.ExtraDose.PAGE, driver);

			action = "ExtraDose [AddDoseDateTextBox]";
			if (ExtraDose.verifyPresent_AddDoseDateTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ExtraDose [AddDoseAgentTextBox]";
			if (ExtraDose.verifyPresent_AddDoseAgentTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ExtraDose [AddDoseAgentButton]";
			if (ExtraDose.verifyPresent_AddDoseAgentButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			
			action = "ExtraDose [AddDoseLotTextBox]";
			if (ExtraDose.verifyPresent_AddDoseLotTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ExtraDose [AddDoseLotButton]";
			if (ExtraDose.verifyPresent_AddDoseLotButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ExtraDose [AddDoseProviderTextBox]";
			if (ExtraDose.verifyPresent_AddDoseProviderTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ExtraDose [AddDoseProviderButton]";
			if (ExtraDose.verifyPresent_AddDoseProviderButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ExtraDose [AddDoseCommentTextBox]";
			if (ExtraDose.verifyPresent_AddDoseCommentTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ExtraDose [AddDoseDoseTextBox]";
			if (ExtraDose.verifyPresent_AddDoseDoseTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ExtraDose [AddDoseCancelButton]";
			if (ExtraDose.verifyPresent_AddDoseCancelButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ExtraDose [AddDoseAcceptButton]";
			if (ExtraDose.verifyPresent_AddDoseAcceptButton(driver, properties) != null) {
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

	public static int FilterDoseParameters(WebDriver driver, Properties properties, ExtentTest test, int DoseIndex,
			String ColumnFilter, String FiledFilter, boolean doPutToReportFieldValue) throws Exception {
		String action = "ExtraDose [FilterDoseParameters]";

		try {
			pageObjects.REACT.ExtraDose ExtraDose = (pageObjects.REACT.ExtraDose) BasePage
					.getWebPage(pageObjects.REACT.ExtraDose.PAGE, driver);

			List<Map<String, String>> webTableData = REACTBaseActions.ParseWebTable(driver, properties, test,
					ExtraDose.verifyPresent_DoseInfoHeaderLabel(driver, properties),
					ExtraDose.verifyPresent_DoseRowWebElement(driver, properties),
					ExtraDose.verifyPresent_DoseParameterLabel(driver, properties), "Extra Dose",
					doPutToReportFieldValue);

			if (webTableData == null) {
				test.info(action + " - Base Table cannot be found");
				return 0;
			} else {

				List<Map<String, String>> filteredTableData = REACTBaseActions.FilterWebTable(driver, properties, test,
						webTableData, DoseIndex, ColumnFilter, FiledFilter, "Extra Dose", doPutToReportFieldValue);
				return filteredTableData.size();
			}
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void EditDose(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";

		try {
			pageObjects.REACT.ExtraDose ExtraDose = (pageObjects.REACT.ExtraDose) BasePage
					.getWebPage(pageObjects.REACT.ExtraDose.PAGE, driver);

			action = "Extra Dose [Edit Dose Button]";

			if (ExtraDose.verifyPresent_ActionButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				ExtraDose.click_ActionButton(properties);
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void AddDose(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";

		try {
			pageObjects.REACT.ExtraDose ExtraDose = (pageObjects.REACT.ExtraDose) BasePage
					.getWebPage(pageObjects.REACT.ExtraDose.PAGE, driver);

			action = "Extra Dose [Add Dose Button]";

			if (ExtraDose.verifyPresent_AddDoseButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				ExtraDose.click_AddDoseButton(properties);
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void CancelAddDose(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";

		try {
			pageObjects.REACT.ExtraDose ExtraDose = (pageObjects.REACT.ExtraDose) BasePage
					.getWebPage(pageObjects.REACT.ExtraDose.PAGE, driver);

			action = "Extra Dose [AddDose Cancel Button]";

			if (ExtraDose.verifyPresent_AddDoseCancelButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				ExtraDose.click_AddDoseCancelButton(properties);
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void AcceptAddDose(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";

		try {
			pageObjects.REACT.ExtraDose ExtraDose = (pageObjects.REACT.ExtraDose) BasePage
					.getWebPage(pageObjects.REACT.ExtraDose.PAGE, driver);

			action = "Extra Dose [AddDose Accept Button]";

			if (ExtraDose.verifyPresent_AddDoseAcceptButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				ExtraDose.click_AddDoseAcceptButton(properties);
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void SelectAddDoseAgent(WebDriver driver, Properties properties, ExtentTest test, String Agent)
			throws Exception {
		String action = "";
		try {
			pageObjects.REACT.ExtraDose ExtraDose = (pageObjects.REACT.ExtraDose) BasePage
					.getWebPage(pageObjects.REACT.ExtraDose.PAGE, driver);

			action = "Extra Dose [Agent]";
			if (Agent.equalsIgnoreCase("NA")) {
				test.pass(action + " - skipped");
			} else {
				ExtraDose.click_AddDoseAgentButton(properties);
				if (ExtraDose.verifyPresent_AddDoseAgentList(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					ExtraDose.select_ListByRegex(Agent, properties,
							ExtraDose.verifyPresent_AddDoseAgentList(driver, properties));
					test.pass(action + " - filled ["
							+ ExtraDose.getElement_AddDoseAgentTextBox(driver, properties).getAttribute("value") + "]");
				}

			}
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void FillAddDoseDose(WebDriver driver, Properties properties, ExtentTest test, String Dose)
			throws Exception {
		String action = "";

		try {
			pageObjects.REACT.ExtraDose ExtraDose = (pageObjects.REACT.ExtraDose) BasePage
					.getWebPage(pageObjects.REACT.ExtraDose.PAGE, driver);

			action = "Extra Dose [AddDose Dose TextBox]";
			if (Dose.equalsIgnoreCase("NA")) {
				test.pass(action + " - skipped");
			} else {
				if (ExtraDose.verifyPresent_AddDoseDoseTextBox(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					ExtraDose.fill_AddDoseDoseTextBox(Dose, 0);
					test.pass(action + " - filled ["
							+ ExtraDose.getElement_AddDoseDoseTextBox(driver, properties).getAttribute("value") + "]");
				}
			}

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static String ExtractDoseDose(WebDriver driver, Properties properties, ExtentTest test, String Dose)
			throws Exception {
		String action = "";
		String ret = "";

		try {
			pageObjects.REACT.ExtraDose ExtraDose = (pageObjects.REACT.ExtraDose) BasePage
					.getWebPage(pageObjects.REACT.ExtraDose.PAGE, driver);

			action = "Extra Dose [AddDose Dose TextBox]";
			WebElement we = ExtraDose.verifyPresent_AddDoseDoseTextBox(driver, properties);
			if (we == null) {
				test.fail(action + " - not present");
			} else {
				ret = we.getAttribute("value");
				test.pass(action + " - Extracted [" + ret + "]");
			}
			return ret;

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}
}
