package appModules.REACT;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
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

public class REACTBaseActions extends BaseAction {

	public static Map<String, String> GetWebTableField(WebDriver driver, Properties properties, ExtentTest test,
			List<Map<String, String>> tableData, int rowIndex, String ColumnFilter, String fieldFilter, String pageName,
			boolean doPutToReportFieldValue) throws Exception {
		String action = pageName + " [GetWebTableField]";

		try {
			for (int i = 0; i < tableData.size(); i++) {
				if (rowIndex == -1 || rowIndex == i) {
					Map<String, String> rowMap = tableData.get(i);

					for (Map.Entry<String, String> field : rowMap.entrySet()) {
						String key = field.getKey();
						String value = field.getValue();

						if (fieldFilter.equalsIgnoreCase("NA")
								|| (!fieldFilter.equalsIgnoreCase("NA") && fieldFilter.equalsIgnoreCase(value))) {
							if (ColumnFilter.equalsIgnoreCase("NA")
									|| (!ColumnFilter.equalsIgnoreCase("NA") && ColumnFilter.equalsIgnoreCase(key))) {
								return rowMap;
							}
						}
					}
				}
			}

			return null;

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static List<Map<String, String>> FilterWebTable(WebDriver driver, Properties properties, ExtentTest test,
			List<Map<String, String>> tableData, int rowIndex, String ColumnFilter, String fieldFilter, String pageName,
			boolean doPutToReportFieldValue) throws Exception {
		String action = "";
		boolean isFound = false;
		List<Map<String, String>> filteredTableData = new ArrayList<>();

		try {

			for (int i = 0; i < tableData.size(); i++) {
				if (rowIndex == -1 || rowIndex == i) {
					Map<String, String> rowMap = tableData.get(i);

					for (Map.Entry<String, String> field : rowMap.entrySet()) {
						String key = field.getKey();
						String value = field.getValue();

						if (fieldFilter.equalsIgnoreCase("NA")
								|| (!fieldFilter.equalsIgnoreCase("NA") && fieldFilter.equalsIgnoreCase(value))) {
							if (ColumnFilter.equalsIgnoreCase("NA")
									|| (!ColumnFilter.equalsIgnoreCase("NA") && ColumnFilter.equalsIgnoreCase(key))) {
								isFound = true;
								break;
							}
						}
					}

					if (isFound) {
						filteredTableData.add(rowMap);
					}
				}
			}

			return filteredTableData;

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static List<Map<String, String>> ParseWebTable(WebDriver driver, Properties properties, ExtentTest test,
			WebElement headerInfoLabel, WebElement rowWebElement, WebElement paramInfoLabel, String pageName,
			boolean doPutToReportFieldValue) throws Exception {
		String action = "";

		List<Map<String, String>> tableData = new ArrayList<>();

		List<WebElement> rowl = new ArrayList<WebElement>();

		try {
			pageObjects.BasePage BasePage = new BasePage();

			action = pageName + " [Info Headers]";
			List<WebElement> headerl = null;
			if (headerInfoLabel == null) {
				test.fail(action + " - not found");
			} else {
				headerl = driver.findElements(By.xpath(new BasePage().getXPATH(headerInfoLabel)));
				if (properties.reportingLevel <= 1)
					System.out.println(action + " - found count [" + headerl.size() + "]");
				if (doPutToReportFieldValue)
					test.info(action + " - found count [" + headerl.size() + "]");
			}

			if (paramInfoLabel == null || rowWebElement == null) {
				action = pageName + " [Info Labels]";
				test.info(action + " - not found");
				return null;
			} else {
				// get rows
				action = pageName + " [Info Rows]";
				rowl = driver.findElements(By.xpath(BasePage.getXPATH(rowWebElement)));

				if (properties.reportingLevel <= 1)
					System.out.println(action + " - found count [" + rowl.size() + "]");
				if (doPutToReportFieldValue)
					test.info(action + " - found count [" + rowl.size() + "]");

				for (int i = 0; i < rowl.size(); i++) {
					Map<String, String> rowMap = new LinkedHashMap<>();
					List<WebElement> wel = rowl.get(i).findElements(By.xpath(BasePage.getXPATH(paramInfoLabel)));

					action = pageName + " [Info Fields] row [" + i + "]";
					if (properties.reportingLevel <= 1)
						System.out.println(action + " - found count [" + wel.size() + "]");
					if (doPutToReportFieldValue)
						test.info(action + " - found count [" + wel.size() + "]");

					if (headerl.size() != wel.size()) {
						throw new Exception(action + " - headers count [" + headerl.size()
								+ "] doesn't match fiels count [" + wel.size() + "]");

					} else {
						for (int j = 0; j < wel.size(); j++) {
							if (properties.reportingLevel <= 1)
								System.out.println("row [" + i + "] field [" + j + "-" + headerl.get(j).getText()
										+ "] [" + wel.get(j).getText() + "]");

							if (doPutToReportFieldValue) {
								test.info(action + " - row [" + i + "] field [" + j + "-" + headerl.get(j).getText()
										+ "] [" + wel.get(j).getText() + "]");
							}

							rowMap.put(headerl.get(j).getText(), wel.get(j).getText());

						}
						if (doPutToReportFieldValue)
							test.info(action + " - are read");
					}
					tableData.add(rowMap);

				}
				if (doPutToReportFieldValue)
					test.info(action + " - are read; total rows CNT [" + rowl.size() + "]");
			}

			return tableData; // rowl.size();

		} catch (Exception e) {
			if (doPutToReportFieldValue)
				test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}
}
