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

public class IPSummaryActions extends BaseAction {
	public static void ValidateIPSummary(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.REACT.IPSummary IPSummary = (pageObjects.REACT.IPSummary) BasePage
					.getWebPage(pageObjects.REACT.IPSummary.PAGE, driver);

			action = "IPSummary [ImmSummaryPanelWebElement]";
			if (IPSummary.verifyPresent_ImmSummaryPanelWebElement(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "IPSummary [ImmSummaryPanelCellLabel]";
			if (IPSummary.verifyPresent_ImmSummaryPanelCellLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "IPSummary [ExpandImmRowButton]";
			if (IPSummary.verifyPresent_ExpandImmRowButton(driver, properties) != null) {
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

	public static void ExpandRow(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.IPSummary IPSummary = (pageObjects.REACT.IPSummary) BasePage
					.getWebPage(pageObjects.REACT.IPSummary.PAGE, driver);

			action = "Imm Profile Summary [Expand Row]";
			IPSummary.click_ExpandImmRowButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static int ExpandRowAll(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		int fountCount = 0;
		try {

			pageObjects.REACT.IPSummary IPSummary = (pageObjects.REACT.IPSummary) BasePage
					.getWebPage(pageObjects.REACT.IPSummary.PAGE, driver);

			action = "Imm Profile Summary [Expand Row]";
			while (IPSummary.verifyPresent_ExpandImmRowButton(driver, properties) != null) {
				fountCount++;
				IPSummary.click_ExpandImmRowButton(properties);
				test.pass(action + " - clicked [" + fountCount + "]");
			}

			if (fountCount == 0) {
				test.info(action + " - not found");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
		return fountCount;
	}

	public static int ValidateTableCellValue(WebDriver driver, Properties properties, ExtentTest test,String fieldName,
			String expectedVal) throws Exception {
		String action = "";
		//boolean isFound = false;
		int foundCount = 0;
		try {
			action = "Imm Profile Summary [Imm Details] [" + fieldName + "]";
			if (expectedVal.equalsIgnoreCase("NA")) {
				test.info(action + " - skip");
			} else {
				pageObjects.REACT.IPSummary IPSummary = (pageObjects.REACT.IPSummary) BasePage
						.getWebPage(pageObjects.REACT.IPSummary.PAGE, driver);
				
				if (IPSummary.verifyPresent_ImmSummaryPanelCellLabel(driver, properties) == null) {
					test.info(action + " - not found");
				} else {
					List<WebElement> wel = driver.findElements(By.xpath(
							IPSummary.getXPATH(IPSummary.verifyPresent_ImmSummaryPanelCellLabel(driver, properties))));

					System.out.println(action + " - Cells found count [" + wel.size() + "]");
					
					String actualVal = "";
					for (int j = 0; j < wel.size(); j++) {
						actualVal = wel.get(j).getText();
						System.out.println("[" + j + "] [" + actualVal + "]");
						
						if (actualVal.equalsIgnoreCase(expectedVal)) {
							foundCount++;
							test.pass(action + " - found [" + actualVal + "]; Count [" + foundCount +"]");
						}
					}

					if (foundCount == 0) {
						test.fail(action + " - not found [" + expectedVal + "]");
					}
				}
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
		return foundCount;
	}

	public static void CollapseRow(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.IPSummary IPSummary = (pageObjects.REACT.IPSummary) BasePage
					.getWebPage(pageObjects.REACT.IPSummary.PAGE, driver);

			action = "Imm Profile Summary [Collapse Row]";
			IPSummary.click_CollapseImmRowButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void Delete(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.IPSummary IPSummary = (pageObjects.REACT.IPSummary) BasePage
					.getWebPage(pageObjects.REACT.IPSummary.PAGE, driver);

			action = "Imm Profile Summary [Delete]";
			WebElement we = IPSummary.verifyPresent_DeleteImmEnabledButton(driver, properties);
			if (we == null) {
				test.fail(action + " - not present or disabled");
			} else {
				IPSummary.click_DeleteImmEnabledButton_JavascriptExecutor(driver, properties);// .click_DeleteImmEnabledButton(properties);
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void CancelDelete(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.IPSummary IPSummary = (pageObjects.REACT.IPSummary) BasePage
					.getWebPage(pageObjects.REACT.IPSummary.PAGE, driver);

			action = "Imm Profile Summary [Dialog Cancel Button]";
			IPSummary.click_DialogCancelButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ConfirmDelete(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.IPSummary IPSummary = (pageObjects.REACT.IPSummary) BasePage
					.getWebPage(pageObjects.REACT.IPSummary.PAGE, driver);

			action = "Imm Profile Summary [Dialog Delete Button]";
			if (IPSummary.verifyPresent_DialogDeleteButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				IPSummary.click_DialogDeleteButton(properties);
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

}
