package appModules.REACT;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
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

public class OtherDoseActions extends REACTBaseActions {
	public static void ValidateOtherDose(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
		String action = "";

		try {
			pageObjects.REACT.OtherDose OtherDose = (pageObjects.REACT.OtherDose) BasePage
					.getWebPage(pageObjects.REACT.OtherDose.PAGE, driver);

			action = "OtherDose [DateHeaderLabel]";
			if (OtherDose.verifyPresent_DateHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [LotNumberHeaderLabel]";
			if (OtherDose.verifyPresent_LotNumberHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [ImmunizingAgentHeaderLabel]";
			if (OtherDose.verifyPresent_ImmunizingAgentHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [ProviderHeaderLabel]";
			if (OtherDose.verifyPresent_ProviderHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [CommentHeaderLabel]";
			if (OtherDose.verifyPresent_CommentHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [NumberOfDosesHeaderLabel]";
			if (OtherDose.verifyPresent_NumberOfDosesHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [ActionHeaderLabel]";
			if (OtherDose.verifyPresent_ActionHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [DoseRowWebElement]";
			if (OtherDose.verifyPresent_DoseRowWebElement(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [DoseInfoHeaderLabel]";
			if (OtherDose.verifyPresent_DoseInfoHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [ActionButton]";
			if (OtherDose.verifyPresent_ActionButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [AddOtherDoseButton]";
			if (OtherDose.verifyPresent_AddOtherDoseButton(driver, properties) != null) {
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

	public static void ValidateOtherDoseNewRow(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.REACT.OtherDose OtherDose = (pageObjects.REACT.OtherDose) BasePage
					.getWebPage(pageObjects.REACT.OtherDose.PAGE, driver);

			action = "OtherDose [AddOtherDoseDateTextBox]";
			if (OtherDose.verifyPresent_AddOtherDoseDateTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [AddOtherDoseAgentTextBox]";
			if (OtherDose.verifyPresent_AddOtherDoseAgentTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [AddOtherDoseAgentButton]";
			if (OtherDose.verifyPresent_AddOtherDoseAgentButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [AddOtherDoseLotTextBox]";
			if (OtherDose.verifyPresent_AddOtherDoseLotTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [AddOtherDoseLotButton]";
			if (OtherDose.verifyPresent_AddOtherDoseLotButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [AddOtherDoseProviderTextBox]";
			if (OtherDose.verifyPresent_AddOtherDoseProviderTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [AddOtherDoseProviderButton]";
			if (OtherDose.verifyPresent_AddOtherDoseProviderButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [AddOtherDoseCommentTextBox]";
			if (OtherDose.verifyPresent_AddOtherDoseCommentTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [AddOtherDoseDoseTextBox]";
			if (OtherDose.verifyPresent_AddOtherDoseDoseTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [AddOtherDoseCancelButton]";
			if (OtherDose.verifyPresent_AddOtherDoseCancelButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "OtherDose [AddOtherDoseAcceptButton]";
			if (OtherDose.verifyPresent_AddOtherDoseAcceptButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			if (test.getStatus() != Status.PASS) {
				BaseAction.takeScreenShot(action, test, driver, reportFolder);
			}
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static int FilterDoseParameters(WebDriver driver, Properties properties, ExtentTest test, int DoseIndex,
			String ColumnFilter, String FiledFilter, boolean doPutToReportFieldValue) throws Exception {
		String action = "OtherDose [FilterDoseParameters]";

		try {

			pageObjects.REACT.OtherDose OtherDose = (pageObjects.REACT.OtherDose) BasePage
					.getWebPage(pageObjects.REACT.OtherDose.PAGE, driver);

			List<Map<String, String>> webTableData = REACTBaseActions.ParseWebTable(driver, properties, test,
					OtherDose.verifyPresent_DoseInfoHeaderLabel(driver, properties),
					OtherDose.verifyPresent_DoseRowWebElement(driver, properties),
					OtherDose.verifyPresent_DoseParameterLabel(driver, properties), "Other Dose",
					doPutToReportFieldValue);

			if (webTableData == null) {
				test.info(action + " - Base Table cannot be found");
				return 0;
			} else {

				List<Map<String, String>> filteredTableData = REACTBaseActions.FilterWebTable(driver, properties, test,
						webTableData, DoseIndex, ColumnFilter, FiledFilter, "Other Dose", doPutToReportFieldValue);
				return filteredTableData.size();
			}
			
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void EditOtherDose(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";

		try {
			pageObjects.REACT.OtherDose OtherDose = (pageObjects.REACT.OtherDose) BasePage
					.getWebPage(pageObjects.REACT.OtherDose.PAGE, driver);

			action = "Other Dose [Edit Other Dose Button]";

			if (OtherDose.verifyPresent_ActionButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				OtherDose.click_ActionButton(properties);
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void AddOtherDose(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";

		try {
			pageObjects.REACT.OtherDose OtherDose = (pageObjects.REACT.OtherDose) BasePage
					.getWebPage(pageObjects.REACT.OtherDose.PAGE, driver);

			action = "Other Dose [Add Other Dose Button]";

			if (OtherDose.verifyPresent_AddOtherDoseButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				OtherDose.click_AddOtherDoseButton(properties);
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void CancelAddOtherDose(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";

		try {
			pageObjects.REACT.OtherDose OtherDose = (pageObjects.REACT.OtherDose) BasePage
					.getWebPage(pageObjects.REACT.OtherDose.PAGE, driver);

			action = "Other Dose [AddOtherDose Cancel Button]";

			if (OtherDose.verifyPresent_AddOtherDoseCancelButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				OtherDose.click_AddOtherDoseCancelButton(properties);
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void AcceptAddOtherDose(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";

		try {
			pageObjects.REACT.OtherDose OtherDose = (pageObjects.REACT.OtherDose) BasePage
					.getWebPage(pageObjects.REACT.OtherDose.PAGE, driver);

			action = "Other Dose [AddOtherDose Accept Button]";

			if (OtherDose.verifyPresent_AddOtherDoseAcceptButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				OtherDose.click_AddOtherDoseAcceptButton(properties);
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void SelectAddOtherDoseAgent(WebDriver driver, Properties properties, ExtentTest test, String Agent)
			throws Exception {
		String action = "";
		try {

			pageObjects.REACT.OtherDose OtherDose = (pageObjects.REACT.OtherDose) BasePage
					.getWebPage(pageObjects.REACT.OtherDose.PAGE, driver);

			action = "Other Dose [Route]";
			if (Agent.equalsIgnoreCase("NA")) {
				test.pass(action + " - skipped");
			} else {
				OtherDose.click_AddOtherDoseAgentButton(properties);
				if (OtherDose.verifyPresent_AddOtherDoseAgentList(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					OtherDose.select_ListByRegex(Agent, properties,
							OtherDose.verifyPresent_AddOtherDoseAgentList(driver, properties));
					test.pass(action + " - filled ["
							+ OtherDose.getElement_AddOtherDoseAgentTextBox(driver, properties).getAttribute("value")
							+ "]");
				}

			}
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void FillAddOtherDoseDose(WebDriver driver, Properties properties, ExtentTest test, String Dose)
			throws Exception {
		String action = "";

		try {
			pageObjects.REACT.OtherDose OtherDose = (pageObjects.REACT.OtherDose) BasePage
					.getWebPage(pageObjects.REACT.OtherDose.PAGE, driver);

			action = "Other Dose [AddOtherDose Dose TextBox]";
			if (Dose.equalsIgnoreCase("NA")) {
				test.pass(action + " - skipped");
			} else {
				if (OtherDose.verifyPresent_AddOtherDoseDoseTextBox(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					OtherDose.fill_AddOtherDoseDoseTextBox(Dose, 0);
					test.pass(action + " - filled ["
							+ OtherDose.getElement_AddOtherDoseDoseTextBox(driver, properties).getAttribute("value")
							+ "]");
				}
			}

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static String ExtractOtherDoseDose(WebDriver driver, Properties properties, ExtentTest test, String Dose)
			throws Exception {
		String action = "";
		String ret = "";

		try {
			pageObjects.REACT.OtherDose OtherDose = (pageObjects.REACT.OtherDose) BasePage
					.getWebPage(pageObjects.REACT.OtherDose.PAGE, driver);

			action = "Other Dose [AddOtherDose Dose TextBox]";
			WebElement we = OtherDose.verifyPresent_AddOtherDoseDoseTextBox(driver, properties);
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
