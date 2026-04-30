package appModules.REACT;

import java.time.LocalDate;
import java.util.ArrayList;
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

public class REACTBaseActions extends BaseAction {	
	
	public static int ReadWebTable(WebDriver driver, Properties properties, ExtentTest test
			, WebElement headerInfoLabel, WebElement rowWebElement, WebElement paramInfoLabel
			, int rowIndex, String fieldFilter, String pageName)
			throws Exception {
		String action = "";
		List<WebElement> rowl = new ArrayList <WebElement> ();

		try {

			pageObjects.BasePage BasePage = new BasePage();

			action = pageName + " [Info Headers]";
			List<WebElement> headerl = null;
			if (headerInfoLabel == null) {
				test.fail(action + " - not found");
			} else {
				headerl = driver.findElements(By.xpath(new BasePage().getXPATH(headerInfoLabel)));
				System.out.println(action + " - found count [" + headerl.size() + "]");
				test.info(action + " - found count [" + headerl.size() + "]");
			}

			if (paramInfoLabel == null) {
				action = pageName + " [Info Labels]";
				test.fail(action + " - not found");
			} else {
				// get rows
				action = pageName + " [Info Rows]";
				rowl = driver.findElements(By.xpath(BasePage.getXPATH(rowWebElement)));

				System.out.println(action + " - found count [" + rowl.size() + "]");
				test.info(action + " - found count [" + rowl.size() + "]");

				for (int i = 0; i < rowl.size(); i++) {
					if (rowIndex == -1 || rowIndex == i) {
						List<WebElement> wel = rowl.get(i).findElements(By.xpath(BasePage.getXPATH(paramInfoLabel)));

						action = pageName + " [Info Fields] row [" + i + "]";
						System.out.println(action + " - found count [" + wel.size() + "]");
						test.info(action + " - found count [" + wel.size() + "]");

						if (headerl.size() != wel.size()) {
							test.fail(action + " - headers count [" + headerl.size() + "] doesn't match fiels count ["
									+ wel.size() + "]");
						} else {
							for (int j = 0; j < wel.size(); j++) {
								System.out.println("row [" + i + "] field [" + j + "-" + headerl.get(j).getText()
										+ "] [" + wel.get(j).getText() + "]");
								test.info(action + " - row [" + i + "] field [" + j + "-" + headerl.get(j).getText()
										+ "] [" + wel.get(j).getText() + "]");
								
								if (!fieldFilter.equalsIgnoreCase("NA") && wel.get(j).getText().equalsIgnoreCase(fieldFilter)) {
									test.pass(action + " - found in row [" + i + "] field [" + j + "-"
											+ headerl.get(j).getText() + "] [" + wel.get(j).getText() + "]");
									break;
								}
							}
							test.info(action + " - are read");
						}
					}
				}
				test.pass(action + " - are read; total rows CNT [" + rowl.size() + "]");
			}
			
			return rowl.size();

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}
}
