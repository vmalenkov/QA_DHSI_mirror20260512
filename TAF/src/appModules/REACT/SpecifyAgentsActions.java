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

public class SpecifyAgentsActions extends BaseAction {
	public static void ValidateSpecifyAgentsDefault(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.REACT.SpecifyAgents SpecifyAgents = (pageObjects.REACT.SpecifyAgents) BasePage
					.getWebPage(pageObjects.REACT.SpecifyAgents.PAGE, driver);

//			action = "SpecifyAgents [DateAdministeredTextBox]";
//			if (SpecifyAgents.verifyPresent_DateAdministeredTextBox(driver, properties) != null) {
//				test.pass(action + " - verified");
//			} else {
//				test.fail(action + " - not present");
//			}
			action = "SpecifyAgents [TradeNameHeaderLabel]";
			if (SpecifyAgents.verifyPresent_TradeNameHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SpecifyAgents [LotNumberHeaderLabel]";
			if (SpecifyAgents.verifyPresent_LotNumberHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SpecifyAgents [ImmunizingAgentHeaderLabel]";
			if (SpecifyAgents.verifyPresent_ImmunizingAgentHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SpecifyAgents [HoldingPointHeaderLabel]";
			if (SpecifyAgents.verifyPresent_HoldingPointHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SpecifyAgents [HoldingPointLocationHeaderLabel]";
			if (SpecifyAgents.verifyPresent_HoldingPointLocationHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SpecifyAgents [ActionHeaderLabel]";
			if (SpecifyAgents.verifyPresent_ActionHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SpecifyAgents [AddAgentButton]";
			if (SpecifyAgents.verifyPresent_AddAgentButton(driver, properties) != null) {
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

	public static void ValidateSpecifyAgents(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.REACT.SpecifyAgents SpecifyAgents = (pageObjects.REACT.SpecifyAgents) BasePage
					.getWebPage(pageObjects.REACT.SpecifyAgents.PAGE, driver);

			action = "SpecifyAgents [DateAdministeredTextBox]";
			if (SpecifyAgents.verifyPresent_DateAdministeredTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SpecifyAgents [AddAgentButton]";
			if (SpecifyAgents.verifyPresent_AddAgentButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SpecifyAgents [ImmunizingAgentTextBox]";
			if (SpecifyAgents.verifyPresent_ImmunizingAgentTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SpecifyAgents [TradeNameTextBox]";
			if (SpecifyAgents.verifyPresent_TradeNameTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SpecifyAgents [LotNumberTextBox]";
			if (SpecifyAgents.verifyPresent_LotNumberTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SpecifyAgents [HoldingPointTextBox]";
			if (SpecifyAgents.verifyPresent_HoldingPointTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SpecifyAgents [holdingPointLocationTextBox]";
			if (SpecifyAgents.verifyPresent_holdingPointLocationTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SpecifyAgents [CancelButton]";
			if (SpecifyAgents.verifyPresent_CancelButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SpecifyAgents [AcceptButton]";
			if (SpecifyAgents.verifyPresent_AcceptButton(driver, properties) != null) {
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

	public static void ValidateSpecifyAgentsByMEI(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		
		try {
			pageObjects.REACT.SpecifyAgents SpecifyAgents = (pageObjects.REACT.SpecifyAgents) BasePage
					.getWebPage(pageObjects.REACT.SpecifyAgents.PAGE, driver);

			action = "SpecifyAgents [AddAgentButton]";
			if (SpecifyAgents.verifyPresent_AddAgentButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}			

//			action = "SpecifyAgents [TradeNameHeaderLabel]";
//			if (SpecifyAgents.verifyPresent_TradeNameHeaderLabel(driver, properties) != null) {
//				test.pass(action + " - verified");
//			} else {
//				test.fail(action + " - not present");
//			}
//
//			action = "SpecifyAgents [LotNumberHeaderLabel]";
//			if (SpecifyAgents.verifyPresent_LotNumberHeaderLabel(driver, properties) != null) {
//				test.pass(action + " - verified");
//			} else {
//				test.fail(action + " - not present");
//			}
//
//			action = "SpecifyAgents [ImmunizingAgentHeaderLabel]";
//			if (SpecifyAgents.verifyPresent_ImmunizingAgentHeaderLabel(driver, properties) != null) {
//				test.pass(action + " - verified");
//			} else {
//				test.fail(action + " - not present");
//			}
//
//			action = "SpecifyAgents [HoldingPointHeaderLabel]";
//			if (SpecifyAgents.verifyPresent_HoldingPointHeaderLabel(driver, properties) != null) {
//				test.pass(action + " - verified");
//			} else {
//				test.fail(action + " - not present");
//			}
//
//			action = "SpecifyAgents [HoldingPointLocationHeaderLabel]";
//			if (SpecifyAgents.verifyPresent_HoldingPointLocationHeaderLabel(driver, properties) != null) {
//				test.pass(action + " - verified");
//			} else {
//				test.fail(action + " - not present");
//			}
//
//			action = "SpecifyAgents [ActionHeaderLabel]";
//			if (SpecifyAgents.verifyPresent_ActionHeaderLabel(driver, properties) != null) {
//				test.pass(action + " - verified");
//			} else {
//				test.fail(action + " - not present");
//			}

			action = "SpecifyAgents [AgentParameterLabel]";
			if (SpecifyAgents.verifyPresent_AgentParameterLabel(driver, properties) != null) {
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

	public static void AddAgent(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.SpecifyAgents SpecifyAgents = (pageObjects.REACT.SpecifyAgents) BasePage
					.getWebPage(pageObjects.REACT.SpecifyAgents.PAGE, driver);

			action = "Specify Agents [Add Agent Button]";
			SpecifyAgents.click_AddAgentButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void Accept(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.SpecifyAgents SpecifyAgents = (pageObjects.REACT.SpecifyAgents) BasePage
					.getWebPage(pageObjects.REACT.SpecifyAgents.PAGE, driver);

			action = "Specify Agents [Accept Button]";
			SpecifyAgents.click_AcceptButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void Cancel(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.SpecifyAgents SpecifyAgents = (pageObjects.REACT.SpecifyAgents) BasePage
					.getWebPage(pageObjects.REACT.SpecifyAgents.PAGE, driver);

			action = "Specify Agents [Cancel Button]";
			SpecifyAgents.click_CancelButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void FillImmDetails(WebDriver driver, Properties properties, ExtentTest test, String Agent,
			String LotNumber) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.SpecifyAgents SpecifyAgents = (pageObjects.REACT.SpecifyAgents) BasePage
					.getWebPage(pageObjects.REACT.SpecifyAgents.PAGE, driver);

			action = "Specify Agents [Agent]";
			if (Agent.equalsIgnoreCase("NA")) {
				test.info(action + " - skipped");
			} else {
				SpecifyAgents.click_ImmunizingAgentButton(properties);
				if (SpecifyAgents.verifyPresent_ImmunizingAgentList(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					SpecifyAgents.select_ImmunizingAgentList(Agent, properties);
					test.pass(action + " - filled ["
							+ SpecifyAgents.getElement_ImmunizingAgentTextBox(driver, properties).getAttribute("value")
							+ "]");
				}

			}
			Thread.sleep(properties.waitLong);
			action = "Specify Agents [LotNumber]";
			if (LotNumber.equalsIgnoreCase("NA")) {
				test.info(action + " - skipped");
			} else {
				SpecifyAgents.click_LotNumberButton(properties);
				if (SpecifyAgents.verifyPresent_LotNumberList(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					// SpecifyAgents.select_LotNumberList(LotNumber, properties);
					SpecifyAgents.select_ListByRegex(LotNumber, properties,
							SpecifyAgents.verifyPresent_LotNumberList(driver, properties));
					test.pass(action + " - filled ["
							+ SpecifyAgents.getElement_LotNumberTextBox(driver, properties).getAttribute("value")
							+ "]");
				}

			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void AddAgentAndAccept(WebDriver driver, Properties properties, ExtentTest test, String Agent,
			String LotNumber) throws Exception {
		String action = "";
		try {

			action = "Add Agent";
			if (Agent.equalsIgnoreCase("NA")) {
				test.info(action + " - skipped");
			} else {
				appModules.REACT.SpecifyAgentsActions.AddAgent(driver, properties, test);

				if (test.getStatus() == Status.PASS) {
					action = "Validate Specify Agents";
					appModules.REACT.SpecifyAgentsActions.ValidateSpecifyAgents(driver, test, properties);
				}

				if (test.getStatus() == Status.PASS) {
					action = "Fill Imm Details";
					appModules.REACT.SpecifyAgentsActions.FillImmDetails(driver, properties, test, Agent, LotNumber);
				}

				if (test.getStatus() == Status.PASS) {
					action = "Accept Changes";
					appModules.REACT.SpecifyAgentsActions.Accept(driver, properties, test);
				}
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

}
