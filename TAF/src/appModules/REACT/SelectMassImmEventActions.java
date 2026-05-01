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

public class SelectMassImmEventActions extends BaseAction {
	public static void ValidateSelectMassImmEvent(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.REACT.SelectMassImmEvent SelectMassImmEvent = (pageObjects.REACT.SelectMassImmEvent) BasePage
					.getWebPage(pageObjects.REACT.SelectMassImmEvent.PAGE, driver);

			action = "SelectMassImmEvent [SearchByColumnSetailsTextBox]";
			if (SelectMassImmEvent.verifyPresent_SearchByColumnSetailsTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMassImmEvent [EventIDHeaderLabel]";
			if (SelectMassImmEvent.verifyPresent_EventIDHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMassImmEvent [EventTitleHeaderLabel]";
			if (SelectMassImmEvent.verifyPresent_EventTitleHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMassImmEvent [SDLHeaderLabel]";
			if (SelectMassImmEvent.verifyPresent_SDLHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMassImmEvent [EventDateHeaderLabel]";
			if (SelectMassImmEvent.verifyPresent_EventDateHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMassImmEvent [NoOfClientsHeaderLabel]";
			if (SelectMassImmEvent.verifyPresent_NoOfClientsHeaderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMassImmEvent [SelectEventRadioButton]";
			if (SelectMassImmEvent.verifyPresent_SelectEventRadioButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMassImmEvent [EventParameterLabel]";
			if (SelectMassImmEvent.verifyPresent_EventParameterLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMassImmEvent [EventRowWebElement]";
			if (SelectMassImmEvent.verifyPresent_EventRowWebElement(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "SelectMassImmEvent [EventInfoHeaderLabel]";
			if (SelectMassImmEvent.verifyPresent_EventInfoHeaderLabel(driver, properties) != null) {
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

	public static void SelectFirstEvent(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";

		try {
			pageObjects.REACT.SelectMassImmEvent SelectMassImmEvent = (pageObjects.REACT.SelectMassImmEvent) BasePage
					.getWebPage(pageObjects.REACT.SelectMassImmEvent.PAGE, driver);

			action = "SelectMassImmEvent [Select Event RadioButton]";
			if (SelectMassImmEvent.verifyPresent_SelectEventRadioButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				SelectMassImmEvent.select_SelectEventRadioButton(properties);
				test.pass(action + " - selected");
			}

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void SelectEvent(WebDriver driver, Properties properties, ExtentTest test, String EventID)
			throws Exception {
		String action = "";

		try {
			if (EventID.equalsIgnoreCase("NA")) {
				SelectFirstEvent(driver, properties, test);
			} else {
				pageObjects.REACT.SelectMassImmEvent SelectMassImmEvent = (pageObjects.REACT.SelectMassImmEvent) BasePage
						.getWebPage(pageObjects.REACT.SelectMassImmEvent.PAGE, driver);
				
				action = "SelectMassImmEvent [Event Row]";
				WebElement rowBaseElement = SelectMassImmEvent.verifyPresent_EventRowWebElement(driver, properties);				
				if(rowBaseElement == null) {
					test.fail(action + " - not present");
				}else {
					List<WebElement> rows = driver.findElements(By.xpath(SelectMassImmEvent.getXPATH(rowBaseElement)));
					
					for (WebElement row : rows){
						String html = row.getAttribute("outerHTML");
						System.out.println(html);
						
						if(html.indexOf(EventID)>=0) {
							action = "SelectMassImmEvent [Event RadioButton]";
							WebElement rbBase = SelectMassImmEvent.verifyPresent_SelectEventRadioButton(driver, properties);
							
							if(rbBase == null) {
								test.fail(action + " - Base Element - not present");
							}else {
								WebElement rb = row.findElement(By.xpath(SelectMassImmEvent.getXPATH(SelectMassImmEvent.verifyPresent_SelectEventRadioButton(driver, properties))));
								if(rb==null) {
									test.fail(action + " - not present");
								}else {
									rb.click();
									test.pass(action + " - clicked Event [" + EventID + "]");
									break;
								}
							}
						}
					}
				}
			}

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static int FilterDoseParameters(WebDriver driver, Properties properties, ExtentTest test, int EventIndex,
			String ColumnFilter, String FiledFilter, boolean doPutToReportFieldValue) throws Exception {
		String action = "SelectMassImmEvent [FilterDoseParameters]";

		try {
			List<Map<String, String>> webTableData = ParseDoseParametersWebTable(driver, properties, test,
					doPutToReportFieldValue);

			List<Map<String, String>> filteredTableData = REACTBaseActions.FilterWebTable(driver, properties, test,
					webTableData, EventIndex, ColumnFilter, FiledFilter, "SelectMassImmEvent", doPutToReportFieldValue);
			return filteredTableData.size();
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static List<Map<String, String>> ParseDoseParametersWebTable(WebDriver driver, Properties properties,
			ExtentTest test, boolean doPutToReportFieldValue) throws Exception {
		String action = "SelectMassImmEvent [ParseDoseParametersWebTable]";

		try {

			pageObjects.REACT.SelectMassImmEvent SelectMassImmEvent = (pageObjects.REACT.SelectMassImmEvent) BasePage
					.getWebPage(pageObjects.REACT.SelectMassImmEvent.PAGE, driver);

			return REACTBaseActions.ParseWebTable(driver, properties, test,
					SelectMassImmEvent.verifyPresent_EventInfoHeaderLabel(driver, properties),
					SelectMassImmEvent.verifyPresent_EventRowWebElement(driver, properties),
					SelectMassImmEvent.verifyPresent_EventParameterLabel(driver, properties), "SelectMassImmEvent",
					doPutToReportFieldValue);

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}
}
