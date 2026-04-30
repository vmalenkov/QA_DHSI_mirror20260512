package appModules.REACT;

import java.time.LocalDate;
import java.util.List;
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

public class SelectMIEInvSummaryActions extends REACTBaseActions {
	public static void ValidateSelectMIEInvSummary(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.REACT.SelectMIEInvSummary SelectMIEInvSummary = (pageObjects.REACT.SelectMIEInvSummary) BasePage
					.getWebPage(pageObjects.REACT.SelectMIEInvSummary.PAGE, driver);

			action = "SelectMIEInvSummary [EventNameLabel]";
			if (SelectMIEInvSummary.verifyPresent_EventNameLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMIEInvSummary [SDLLabel]";
			if (SelectMIEInvSummary.verifyPresent_SDLLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMIEInvSummary [AgentHeaderLabel]";
			if (SelectMIEInvSummary.verifyPresent_AgentHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMIEInvSummary [LotNumberHeaderLabel]";
			if (SelectMIEInvSummary.verifyPresent_LotNumberHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMIEInvSummary [AvailableDosesHeaderLabel]";
			if (SelectMIEInvSummary.verifyPresent_AvailableDosesHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMIEInvSummary [DosesAdministeredKnownClientHeaderLabel]";
			if (SelectMIEInvSummary.verifyPresent_DosesAdministeredKnownClientHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMIEInvSummary [DosesWastedHeaderLabel]";
			if (SelectMIEInvSummary.verifyPresent_DosesWastedHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMIEInvSummary [DosesAdministeredOtherDosesHeaderLabel]";
			if (SelectMIEInvSummary.verifyPresent_DosesAdministeredOtherDosesHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMIEInvSummary [ExtraDosesFromVialHeaderLabel]";
			if (SelectMIEInvSummary.verifyPresent_ExtraDosesFromVialHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMIEInvSummary [AgentParameterLabel]";
			if (SelectMIEInvSummary.verifyPresent_AgentParameterLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMIEInvSummary [AgentRowWebElement]";
			if (SelectMIEInvSummary.verifyPresent_AgentRowWebElement(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMIEInvSummary [AgentInfoHeaderLabel]";
			if (SelectMIEInvSummary.verifyPresent_AgentInfoHeaderLabel(driver, properties) != null) {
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

	public static void ReadAgentParameters(WebDriver driver, Properties properties, ExtentTest test, String Agent)
			throws Exception {
		String action = "";

		try {

			pageObjects.REACT.SelectMIEInvSummary SelectMIEInvSummary = (pageObjects.REACT.SelectMIEInvSummary) BasePage
					.getWebPage(pageObjects.REACT.SelectMIEInvSummary.PAGE, driver);
			
			REACTBaseActions.ReadWebTable(driver, properties, test
					,SelectMIEInvSummary.verifyPresent_AgentInfoHeaderLabel(driver, properties)
					,SelectMIEInvSummary.verifyPresent_AgentRowWebElement(driver, properties)
					,SelectMIEInvSummary.verifyPresent_AgentParameterLabel(driver, properties)
					,-1,"NA","Select MIE Inv Summary");

//			action = "Select MIE Inv Summary [Agents Info Headers]";
//			List<WebElement> headerl = null;
//			if (SelectMIEInvSummary.verifyPresent_AgentInfoHeaderLabel(driver, properties) == null) {
//				action = "Select MIE Inv Summary [Agents Info Headers]";
//				test.fail(action + " - not found");
//			} else {
//				headerl = driver.findElements(By.xpath(SelectMIEInvSummary
//						.getXPATH(SelectMIEInvSummary.verifyPresent_AgentInfoHeaderLabel(driver, properties))));
//				System.out.println(action + " - found count [" + headerl.size() + "]");
//				test.info(action + " - found count [" + headerl.size() + "]");
//			}
//
//			if (SelectMIEInvSummary.verifyPresent_AgentParameterLabel(driver, properties) == null) {
//				action = "Select MIE Inv Summary [Agents Info Labels]";
//				test.fail(action + " - not found");
//			} else {
//				// get rows
//				action = "Select MIE Inv Summary [Agents Info Rows]";
//				List<WebElement> rowl = driver.findElements(By.xpath(SelectMIEInvSummary
//						.getXPATH(SelectMIEInvSummary.verifyPresent_AgentRowWebElement(driver, properties))));
//
//				System.out.println(action + " - found count [" + rowl.size() + "]");
//				test.info(action + " - found count [" + rowl.size() + "]");
//
//				for (int i = 0; i < rowl.size(); i++) {
//
//					List<WebElement> wel = rowl.get(i).findElements(By.xpath(SelectMIEInvSummary
//							.getXPATH(SelectMIEInvSummary.verifyPresent_AgentParameterLabel(driver, properties))));
//
//					action = "Select MIE Inv Summary [Agents Info Fields] row [" + i + "]";
//					System.out.println(action + " - found count [" + wel.size() + "]");
//					test.info(action + " - found count [" + wel.size() + "]");
//
//					if (headerl.size() != wel.size()) {
//						test.fail(action + " - headers count [" + headerl.size() + "] doesn't match fiels count ["
//								+ wel.size() + "]");
//					} else {
//						for (int j = 0; j < wel.size(); j++) {
//							System.out.println("row [" + i + "] field [" + j + "-" + headerl.get(j).getText() + "] ["
//									+ wel.get(j).getText() + "]");
//							test.info(action + " - row [" + i + "] field [" + j + "-" + headerl.get(j).getText() + "] ["
//									+ wel.get(j).getText() + "]");
//
//							if (!Agent.equalsIgnoreCase("NA") && wel.get(j).getText().equalsIgnoreCase(Agent)) {
//								test.pass(action + " - found in row [" + i + "] field [" + j + "-"
//										+ headerl.get(j).getText() + "] [" + wel.get(j).getText() + "]");
//								break;
//							}
//						}
//						test.pass(action + " - are read");
//					}
//				}
//
//			}

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}
}
