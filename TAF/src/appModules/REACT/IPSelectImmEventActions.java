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

public class IPSelectImmEventActions extends BaseAction {
	public static void ValidateIPSelectImmEvent(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		
		try {
			pageObjects.REACT.IPSelectImmEvent IPSelectImmEvent = (pageObjects.REACT.IPSelectImmEvent) BasePage
					.getWebPage(pageObjects.REACT.IPSelectImmEvent.PAGE, driver);

			action = "IPSelectImmEvent [ImmunizeClientRadioButton]";
			if (IPSelectImmEvent.verifyPresent_ImmunizeClientRadioButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "IPSelectImmEvent [ImmClientMIERadioButton]";
			if (IPSelectImmEvent.verifyPresent_ImmClientMIERadioButton(driver, properties) != null) {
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
	
	public static void ValidateSelectMassImmunizationEventSubSection(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		
		try {
			pageObjects.REACT.IPSelectImmEvent IPSelectImmEvent = (pageObjects.REACT.IPSelectImmEvent) BasePage
					.getWebPage(pageObjects.REACT.IPSelectImmEvent.PAGE, driver);

			action = "IPSelectImmEvent - Select a Mass Immunization Event [SelectMIETitleLabel]";
			if (IPSelectImmEvent.verifyPresent_SelectMIETitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "IPSelectImmEvent - Select a Mass Immunization Event [ImmClientMIERadioButton]";
			if (IPSelectImmEvent.verifyPresent_ImmClientMIERadioButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			
			action = "IPSelectImmEvent - Select a Mass Immunization Event [EventParameterLabel]";
			if (IPSelectImmEvent.verifyPresent_EventParameterLabel(driver, properties) != null) {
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
	
	public static boolean IsIPSelectImmEventNavigated(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPageNavigated = true;
		
		try {
			pageObjects.REACT.IPSelectImmEvent IPSelectImmEvent = (pageObjects.REACT.IPSelectImmEvent) BasePage
					.getWebPage(pageObjects.REACT.IPSelectImmEvent.PAGE, driver);

			action = "IPSelectImmEvent [ImmunizeClientRadioButton]";
			if (IPSelectImmEvent.verifyPresent_ImmunizeClientRadioButton(driver, properties) == null) {
				isPageNavigated = false;
			} 

			action = "IPSelectImmEvent [ImmClientMIERadioButton]";
			if (IPSelectImmEvent.verifyPresent_ImmClientMIERadioButton(driver, properties) == null) {
				isPageNavigated = false;
			} 

			if (!isPageNavigated) {
				BaseAction.takeScreenShot(action, test, driver, reportFolder);
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
		
		return isPageNavigated;
	}

	public static void SelectImmunizeClient(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.IPSelectImmEvent IPSelectImmEvent = (pageObjects.REACT.IPSelectImmEvent) BasePage
					.getWebPage(pageObjects.REACT.IPSelectImmEvent.PAGE, driver);

			action = "IP Select Imm Event [ImmunizeClient RadioButton]";

			IPSelectImmEvent.select_ImmunizeClientRadioButton(properties);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SelectMIEvent (WebDriver driver, Properties properties, ExtentTest test, String MIEventID) throws Exception {
		String action = "";
		boolean isFound = false;
		try {

			pageObjects.REACT.IPSelectImmEvent IPSelectImmEvent = (pageObjects.REACT.IPSelectImmEvent) BasePage
					.getWebPage(pageObjects.REACT.IPSelectImmEvent.PAGE, driver);

			action = "IP Select Imm Event [MI Event Parameter Labels]";
			
			if (IPSelectImmEvent.verifyPresent_EventParameterLabel(driver, properties) == null) {
				test.info(action + " - not found");
			} else {
				List<WebElement> wel = driver.findElements(
						By.xpath(IPSelectImmEvent.getXPATH(IPSelectImmEvent.verifyPresent_EventParameterLabel(driver, properties))));

				System.out.println(action + " - found count [" + wel.size() + "]");
				test.info(action + " - found count [" + wel.size() + "]");
				for (int j = 0; j < wel.size(); j++) {
					System.out.println("[" + j + "] [" + wel.get(j).getText() + "]");
					test.info(action + " - [" + j + "] [" + wel.get(j).getText() + "]");
					
					if(wel.get(j).getText().equalsIgnoreCase(MIEventID)) {
						test.info(action + " - found [" + j + "] [" + wel.get(j).getText() + "]");
						//get row
						WebElement row = wel.get(j).findElement(By.xpath("./parent::tr"));
							
						
						//get radiobutton for the row
						WebElement paradiobutton = row.findElement(By.xpath(IPSelectImmEvent.getXPATH(IPSelectImmEvent.verifyPresent_EventSelectRadioButton(driver, properties))));
						
						if(paradiobutton != null) {
							paradiobutton.click();
							test.pass(action + " - clicked");
							isFound = true;
							break;
						}						
					}					
				}
				
				if(!isFound) {
					test.fail(action + " - row or radiobutton not found");
				}
			}	

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectImmClientByMIE(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.REACT.IPSelectImmEvent IPSelectImmEvent = (pageObjects.REACT.IPSelectImmEvent) BasePage
					.getWebPage(pageObjects.REACT.IPSelectImmEvent.PAGE, driver);

			action = "IP Select Imm Event [ImmunizeClientRadioButton]";

			action = "Record Consent [ImmClient by MIE RadioButton]";
			IPSelectImmEvent.select_ImmClientMIERadioButton(properties);
			test.pass(action + " - selected");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
}
