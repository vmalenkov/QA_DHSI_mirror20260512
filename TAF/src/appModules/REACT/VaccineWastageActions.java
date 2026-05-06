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

public class VaccineWastageActions extends REACTBaseActions {
	public static void ValidateVaccineWastage(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";

		try {
			pageObjects.REACT.VaccineWastage VaccineWastage = (pageObjects.REACT.VaccineWastage) BasePage
					.getWebPage(pageObjects.REACT.VaccineWastage.PAGE, driver);

			action = "VaccineWastage [WastageDateHeaderLabel]";
			if (VaccineWastage.verifyPresent_WastageDateHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [ImmunizingAgentHeaderLabel]";
			if (VaccineWastage.verifyPresent_ImmunizingAgentHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [LotNumberHeaderLabel]";
			if (VaccineWastage.verifyPresent_LotNumberHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [NumberOfDosesHeaderLabel]";
			if (VaccineWastage.verifyPresent_NumberOfDosesHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [ReasonHeaderLabel]";
			if (VaccineWastage.verifyPresent_ReasonHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [ProviderHeaderLabel]";
			if (VaccineWastage.verifyPresent_ProviderHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [CommentsHeaderLabel]";
			if (VaccineWastage.verifyPresent_CommentsHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [ActionHeaderLabel]";
			if (VaccineWastage.verifyPresent_ActionHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [AddVaccineWastageButton]";
			if (VaccineWastage.verifyPresent_AddVaccineWastageButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [WastageInfoHeaderLabel]";
			if (VaccineWastage.verifyPresent_WastageInfoHeaderLabel(driver, properties) != null) {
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

	public static void ValidateVaccineWastageNewRow(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {

		String action = "";

		try {
			pageObjects.REACT.VaccineWastage VaccineWastage = (pageObjects.REACT.VaccineWastage) BasePage
					.getWebPage(pageObjects.REACT.VaccineWastage.PAGE, driver);

			action = "VaccineWastage [WastageParameterLabel]";
			if (VaccineWastage.verifyPresent_WastageParameterLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [WastageRowWebElement]";
			if (VaccineWastage.verifyPresent_WastageRowWebElement(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [AddVaccineWastageDateTextBox]";
			if (VaccineWastage.verifyPresent_AddVaccineWastageDateTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [AddVaccineWastageDateButton]";
			if (VaccineWastage.verifyPresent_AddVaccineWastageDateButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [AddVaccineWastageAgentTextBox]";
			if (VaccineWastage.verifyPresent_AddVaccineWastageAgentTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [AddVaccineWastageAgentButton]";
			if (VaccineWastage.verifyPresent_AddVaccineWastageAgentButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [AddVaccineWastageLotTextBox]";
			if (VaccineWastage.verifyPresent_AddVaccineWastageLotTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [AddVaccineWastageLotButton]";
			if (VaccineWastage.verifyPresent_AddVaccineWastageLotButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [AddVaccineWastageDoseTextBox]";
			if (VaccineWastage.verifyPresent_AddVaccineWastageDoseTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [AddVaccineWastageReasonTextBox]";
			if (VaccineWastage.verifyPresent_AddVaccineWastageReasonTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [AddVaccineWastageReasonButton]";
			if (VaccineWastage.verifyPresent_AddVaccineWastageReasonButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [AddVaccineWastageProviderTextBox]";
			if (VaccineWastage.verifyPresent_AddVaccineWastageProviderTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [AddVaccineWastageProviderButton]";
			if (VaccineWastage.verifyPresent_AddVaccineWastageProviderButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [AddVaccineWastageCommentTextBox]";
			if (VaccineWastage.verifyPresent_AddVaccineWastageCommentTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [AddVaccineWastageCancelButton]";
			if (VaccineWastage.verifyPresent_AddVaccineWastageCancelButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "VaccineWastage [AddVaccineWastageAcceptButton]";
			if (VaccineWastage.verifyPresent_AddVaccineWastageAcceptButton(driver, properties) != null) {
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

	public static int FilterVaccineWastageParameters(WebDriver driver, Properties properties, ExtentTest test,
			int DoseIndex, String ColumnFilter, String FiledFilter, boolean doPutToReportFieldValue) throws Exception {
		String action = "VaccineWastage [FilterVaccineWastageParameters]";

		try {
			pageObjects.REACT.VaccineWastage VaccineWastage = (pageObjects.REACT.VaccineWastage) BasePage
					.getWebPage(pageObjects.REACT.VaccineWastage.PAGE, driver);

			List<Map<String, String>> webTableData = REACTBaseActions.ParseWebTable(driver, properties, test,
					VaccineWastage.verifyPresent_WastageInfoHeaderLabel(driver, properties),
					VaccineWastage.verifyPresent_WastageRowWebElement(driver, properties),
					VaccineWastage.verifyPresent_WastageParameterLabel(driver, properties), "Vaccine Wastage",
					doPutToReportFieldValue);

			if (webTableData == null) {
				test.info(action + " - Base Table cannot be found");
				return 0;
			} else {

				List<Map<String, String>> filteredTableData = REACTBaseActions.FilterWebTable(driver, properties, test,
						webTableData, DoseIndex, ColumnFilter, FiledFilter, "Vaccine Wastage", doPutToReportFieldValue);
				return filteredTableData.size();
			}
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void EditVaccineWastage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";

		try {
			pageObjects.REACT.VaccineWastage VaccineWastage = (pageObjects.REACT.VaccineWastage) BasePage
					.getWebPage(pageObjects.REACT.VaccineWastage.PAGE, driver);

			action = "Vaccine Wastage [Edit Entry Button]";

			if (VaccineWastage.verifyPresent_ActionButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				VaccineWastage.click_ActionButton(properties);
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void AddVaccineWastage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";

		try {
			pageObjects.REACT.VaccineWastage VaccineWastage = (pageObjects.REACT.VaccineWastage) BasePage
					.getWebPage(pageObjects.REACT.VaccineWastage.PAGE, driver);

			action = "Vaccine Wastage [Add Vaccine Wastage Button]";

			if (VaccineWastage.verifyPresent_AddVaccineWastageButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				VaccineWastage.click_AddVaccineWastageButton(properties);
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void Cancel(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";

		try {
			pageObjects.REACT.VaccineWastage VaccineWastage = (pageObjects.REACT.VaccineWastage) BasePage
					.getWebPage(pageObjects.REACT.VaccineWastage.PAGE, driver);

			action = "Extra Dose [Cancel Button]";

			if (VaccineWastage.verifyPresent_AddVaccineWastageCancelButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				VaccineWastage.click_AddVaccineWastageCancelButton(properties);
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void Accept(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";

		try {
			pageObjects.REACT.VaccineWastage VaccineWastage = (pageObjects.REACT.VaccineWastage) BasePage
					.getWebPage(pageObjects.REACT.VaccineWastage.PAGE, driver);

			action = "Extra Dose [Accept Button]";

			if (VaccineWastage.verifyPresent_AddVaccineWastageAcceptButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				VaccineWastage.click_AddVaccineWastageAcceptButton(properties);
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void SelectAgent(WebDriver driver, Properties properties, ExtentTest test, String Agent)
			throws Exception {
		String action = "";
		try {
			pageObjects.REACT.VaccineWastage VaccineWastage = (pageObjects.REACT.VaccineWastage) BasePage
					.getWebPage(pageObjects.REACT.VaccineWastage.PAGE, driver);

			action = "Vaccine Wastage [Agent]";
			if (Agent.equalsIgnoreCase("NA")) {
				test.pass(action + " - skipped");
			} else {
				VaccineWastage.click_AddVaccineWastageAgentButton(properties);
				if (VaccineWastage.verifyPresent_AddVaccineWastageAgentList(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					VaccineWastage.select_ListByRegex(Agent, properties,
							VaccineWastage.verifyPresent_AddVaccineWastageAgentList(driver, properties));
					test.pass(action
							+ " - selected [" + VaccineWastage
									.getElement_AddVaccineWastageAgentTextBox(driver, properties).getAttribute("value")
							+ "]");
				}

			}
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void SelectDate(WebDriver driver, Properties properties, ExtentTest test, String Date,
			boolean doSelectFirst) throws Exception {
		String action = "";
		try {
			pageObjects.REACT.VaccineWastage VaccineWastage = (pageObjects.REACT.VaccineWastage) BasePage
					.getWebPage(pageObjects.REACT.VaccineWastage.PAGE, driver);

			action = "Vaccine Wastage [Date]";
			if (Date.equalsIgnoreCase("NA")) {
				test.pass(action + " - skipped");
			} else {
				VaccineWastage.click_AddVaccineWastageDateButton(properties);
				if (VaccineWastage.verifyPresent_AddVaccineWastageDateList(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					if (doSelectFirst) {
						VaccineWastage.selectbyind_AddVaccineWastageDateList(0, properties);
					} else {
						VaccineWastage.select_ListByRegex(Date, properties,
								VaccineWastage.verifyPresent_AddVaccineWastageDateList(driver, properties));
					}

					test.pass(action
							+ " - selected [" + VaccineWastage
									.getElement_AddVaccineWastageDateTextBox(driver, properties).getAttribute("value")
							+ "]");
				}

			}
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void SelectReason(WebDriver driver, Properties properties, ExtentTest test, String Reason,
			boolean doSelectFirst) throws Exception {
		String action = "";
		try {
			pageObjects.REACT.VaccineWastage VaccineWastage = (pageObjects.REACT.VaccineWastage) BasePage
					.getWebPage(pageObjects.REACT.VaccineWastage.PAGE, driver);

			action = "Vaccine Wastage [Reason]";
			if (Reason.equalsIgnoreCase("NA")) {
				test.pass(action + " - skipped");
			} else {
				VaccineWastage.click_AddVaccineWastageReasonButton(properties);
				if (VaccineWastage.verifyPresent_AddVaccineWastageReasonList(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					if (doSelectFirst) {
						VaccineWastage.selectbyind_AddVaccineWastageReasonList(0, properties);
					} else {
						VaccineWastage.select_ListByRegex(Reason, properties,
								VaccineWastage.verifyPresent_AddVaccineWastageReasonList(driver, properties));
					}

					test.pass(action
							+ " - selected [" + VaccineWastage
									.getElement_AddVaccineWastageReasonTextBox(driver, properties).getAttribute("value")
							+ "]");
				}

			}
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void FillComment(WebDriver driver, Properties properties, ExtentTest test, String Comment)
			throws Exception {
		String action = "";
		try {
			pageObjects.REACT.VaccineWastage VaccineWastage = (pageObjects.REACT.VaccineWastage) BasePage
					.getWebPage(pageObjects.REACT.VaccineWastage.PAGE, driver);

			action = "Vaccine Wastage [Comment]";
			if (Comment.equalsIgnoreCase("NA")) {
				test.pass(action + " - skipped");
			} else {
				VaccineWastage.fill_AddVaccineWastageCommentTextBox(Comment, 0);
				test.pass(action + " - filled [" + VaccineWastage
						.getElement_AddVaccineWastageCommentTextBox(driver, properties).getAttribute("value") + "]");

			}
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void FillDose(WebDriver driver, Properties properties, ExtentTest test, String Dose)
			throws Exception {
		String action = "";

		try {
			pageObjects.REACT.VaccineWastage VaccineWastage = (pageObjects.REACT.VaccineWastage) BasePage
					.getWebPage(pageObjects.REACT.VaccineWastage.PAGE, driver);

			action = "Vaccine Wastage [Dose TextBox]";
			if (Dose.equalsIgnoreCase("NA")) {
				test.pass(action + " - skipped");
			} else {
				if (VaccineWastage.verifyPresent_AddVaccineWastageDoseTextBox(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					VaccineWastage.fill_AddVaccineWastageDoseTextBox(Dose, 0);
					test.pass(action + " - filled [" + VaccineWastage
							.getElement_AddVaccineWastageDoseTextBox(driver, properties).getAttribute("value") + "]");
				}
			}

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static String ExtractDose(WebDriver driver, Properties properties, ExtentTest test, String Dose)
			throws Exception {
		String action = "";
		String ret = "";

		try {
			pageObjects.REACT.VaccineWastage VaccineWastage = (pageObjects.REACT.VaccineWastage) BasePage
					.getWebPage(pageObjects.REACT.VaccineWastage.PAGE, driver);

			action = "Vaccine Wastage [Dose TextBox]";
			WebElement we = VaccineWastage.verifyPresent_AddVaccineWastageDoseTextBox(driver, properties);
			if (we == null) {
				test.fail(action + " - not present");
			} else {
				ret = we.getAttribute("value");
				test.pass(action + " - extracted [" + ret + "]");
			}
			return ret;

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}
}
