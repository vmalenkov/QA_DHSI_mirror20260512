package appModules.ICON;

import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;

import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

public class VerifyPatientPageAction extends BaseAction {
	
	public static void validateVerifyPatientPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		// System.out.println("action: browseFile");
		// System.out.println(" fileName: " + fileName);
		try {
			pageObjects.ICON.VerifyPatientPage VerifyPatientPage=(pageObjects.ICON.VerifyPatientPage)BasePage.getWebPage(pageObjects.ICON.VerifyPatientPage.PAGE, driver);
			action = "ICON [VerifyPatientPage - PatientHCN]";
			if (VerifyPatientPage.verifyPresent_PatientHCNTextBox(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "ICON [VerifyPatientPage - PatientHCNCode]";
			if (VerifyPatientPage.verifyPresent_PatientHCNCodeTextBox(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "ICON [VerifyPatientPage - PatientOIIDTextBox]";
			if (VerifyPatientPage.verifyPresent_PatientOIIDTextBox(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "ICON [VerifyPatientPage - SubmitPatientOIID]";
			if (VerifyPatientPage.verifyPresent_SubmitPatientOIIDButton(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "ICON [VerifyPatientPage - BelongsToMe]";
			if (VerifyPatientPage.verifyPresent_BelongsToMeButton(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "ICON [VerifyPatientPage - BelongsToDependant]";
			if (VerifyPatientPage.verifyPresent_BelongsToDependantButton(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "ICON [VerifyPatientPage - PatientFirstNameTextBox]";
			if (VerifyPatientPage.verifyPresent_PatientFirstNameTextBox(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}

			action = "ICON [VerifyPatientPage - PatientLastNameTextBox]";
			if (VerifyPatientPage.verifyPresent_PatientLastNameTextBox(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}

			action = "ICON [VerifyPatientPage - PatientSexMaleButton]";
			if (VerifyPatientPage.verifyPresent_PatientSexMaleButton(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "ICON [VerifyPatientPage - PatientSexFemaleButton]";
			if (VerifyPatientPage.verifyPresent_PatientSexFemaleButton(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "ICON [VerifyPatientPage - PatientSexOtherButton]";
			if (VerifyPatientPage.verifyPresent_PatientSexOtherButton(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "ICON [VerifyPatientPage - PatientDOBTextBox]";
			if (VerifyPatientPage.verifyPresent_PatientDOBTextBox(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "ICON [VerifyPatientPage - SubmitPatientHCNButton]";
			if (VerifyPatientPage.verifyPresent_SubmitPatientHCNButton(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}

			action = "ICON [VerifyPatientPage - VersionCode ViewExample]";
			if (VerifyPatientPage.verifyPresent_ViewHCNCodeExampleButton(driver, properties) != null) {
				VerifyPatientPage.click_ViewHCNCodeExampleButton(properties);
				if (//VerifyPatientPage.verifyPresent_NotificationBodyWebElement() != null &&
					VerifyPatientPage.verifyAttribute_NotificationImgWebElement("src", "https://" + driver.getCurrentUrl().split("/")[2] + "/img/hcn-version-code.png")) {
					test.pass(action + " - present");
				} else {
					test.fail(action + " - incorrect notification.  Img source was: " + VerifyPatientPage.getElement_NotificationImgWebElement(driver, properties).getAttribute("src") + ". Need to be: " + "https://" + driver.getCurrentUrl().split("/")[2] + "/img/hcn-version-code.png");
					
				}
				VerifyPatientPage.click_NotificationOKButton(properties);
			} else {
				test.fail(action + " - missing");
			}
			
			action = "ICON [VerifyPatientPage - SCN ViewExample]";
			if (VerifyPatientPage.verifyPresent_ViewSCNExampleButton(driver, properties) != null) {
				VerifyPatientPage.click_ViewSCNExampleButton(properties);
				if (//VerifyPatientPage.verifyPresent_NotificationBodyWebElement() != null &&
					
					VerifyPatientPage.verifyAttribute_NotificationImgWebElement("src", "https://" + driver.getCurrentUrl().split("/")[2] + "/img/scn.png")) {
					test.pass(action + " - present");
				} else {
					test.fail(action + " - incorrect notification.  Img source was: " + VerifyPatientPage.getElement_NotificationImgWebElement(driver, properties).getAttribute("src") + ". Need to be: " + "https://" + driver.getCurrentUrl().split("/")[2] + "/img/scn.png");

				}
				VerifyPatientPage.click_NotificationOKButton(properties);
			} else {
				test.fail(action + " - missing");
			}
			
			action = "ICON [VerifyPatientPage - OIID Learn More]";
			if (VerifyPatientPage.verifyPresent_LearnMoreButton(driver, properties) != null) {
				VerifyPatientPage.click_LearnMoreButton(properties);
				if (VerifyPatientPage.verifyPresent_NotificationHeaderLabel(driver, properties) != null &&
					VerifyPatientPage.getText_NotificationHeaderLabel().equals("What are the Ontario Immunization ID and PIN?")){
					test.pass(action + " - present");
				} else {
					test.fail(action + " - incorrect notification");
				}
				VerifyPatientPage.click_NotificationOKButton(properties);
			} else {
				test.fail(action + " - missing");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void enterPatientOIIDInfo(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.ICON.VerifyPatientPage VerifyPatientPage=(pageObjects.ICON.VerifyPatientPage)BasePage.getWebPage(pageObjects.ICON.VerifyPatientPage.PAGE, driver);
		
			action = "ICON [VerifyPatientPage OIID]";
			if (!Client.OIID.equalsIgnoreCase("NA")) {
				VerifyPatientPage.fill_PatientOIIDTextBox(Client.OIID, 0);
				Client.HCN = "";
				test.pass(action + " - entered");
			}
			
			action = "ICON [VerifyPatientPage SubmitPatientOIID]";
			VerifyPatientPage.click_SubmitPatientOIIDButton_JavascriptExecutor(driver, properties);
			test.pass(action + " - clicked");
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	
	public static void enterPatientHCNInfo(WebDriver driver, Properties properties, ExtentTest test, String belongsTo) throws Exception {
		String action = "";
		try {
			pageObjects.ICON.VerifyPatientPage VerifyPatientPage=(pageObjects.ICON.VerifyPatientPage)BasePage.getWebPage(pageObjects.ICON.VerifyPatientPage.PAGE, driver);

			action = "ICON [VerifyPatientPage HCN]";
			if (!Client.HCN.equalsIgnoreCase("NA")) {
				VerifyPatientPage.fill_PatientHCNTextBox(Client.HCN, 0);
				test.pass(action + " - entered");
			}
			
			action = "ICON [VerifyPatientPage VersionCode]";
			if (!Client.HCNCode.equalsIgnoreCase("NA")) {
				VerifyPatientPage.fill_PatientHCNCodeTextBox(Client.HCNCode, 0);
				test.pass(action + " - entered");
			}
			
			action = "ICON [VerifyPatientPage SCN]";
			if (!Client.SCN.equalsIgnoreCase("NA")) {
				VerifyPatientPage.fill_PatientSCNTextBox(Client.SCN, 0);
				test.pass(action + " - entered");
			}
			
			action = "ICON [VerifyPatientPage HCN Belongs To]";
			if (!Client.SCN.equalsIgnoreCase("NA")) {
				switch (belongsTo) {
				case "Me":
					VerifyPatientPage.click_BelongsToMeButton(properties);
					break;
				case "Dependant":
					VerifyPatientPage.click_BelongsToDependantButton(properties);
					break;
				default:
					VerifyPatientPage.click_BelongsToMeButton(properties);
					break;
				}
				test.pass(action + " - selected");
			}
			
			action = "ICON [VerifyPatientPage FirstName]";
			if (!Client.FirstName.equalsIgnoreCase("NA")) {
				VerifyPatientPage.fill_PatientFirstNameTextBox(Client.FirstName, 0);
				test.pass(action + " - entered");
			}

			action = "ICON [VerifyPatientPage LastName]";
			if (!Client.LastName.equalsIgnoreCase("NA")) {
				VerifyPatientPage.fill_PatientLastNameTextBox(Client.LastName, 0);
				test.pass(action + " - entered");
			}
			
			//if (!Client.DOB_YYYYMMDD.equalsIgnoreCase("NA")) {
				//VerifyPatientPage.fill_PatientDOBTextBox(driver, propertiesClient.DOB_YYYYMMDD, 0);
				//VerifyPatientPage.click_DatePickerButton_JavascriptExecutor(driver);
				// VerifyPatientPage.click_DatePicker2001Button_JavascriptExecutor(driver);
				// VerifyPatientPage.click_DatePickerMayButton_JavascriptExecutor(driver);
				// VerifyPatientPage.click_DatePicker22Button_JavascriptExecutor(driver);

				//WebElement dataPicker = VerifyPatientPage.verifyPresent_DatePickerWebElement();

				/*JavascriptExecutor executor = (JavascriptExecutor) driver;
				executor.executeScript("arguments[0].click();",
						dataPicker.findElement(By.xpath(".//button[.='" + Client.DOB_YYYYMMDD.substring(0, 4) + "']")));
				executor.executeScript("arguments[0].click();",
						dataPicker
								.findElement(
										By.xpath(
												".//button[.='"
														+ (new DateFormatSymbols().getMonths()[Integer
																.parseInt(Client.DOB_YYYYMMDD.substring(4, 6)) - 1])
												+ "']")));
				executor.executeScript("arguments[0].click();",
						dataPicker.findElement(By.xpath(".//button[.='" + Client.DOB_YYYYMMDD.substring(6, 8) + "']")));

			if (VerifyPatientPage.verifyPresent_PatientDOBInputErrorLabel() != null) {
				throw new Exception(action + " Error: PatientDOB Input");
			}
			test.pass(action + " - filled");
			*/
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);

			action = "ICON [VerifyPatientPage Sex]";
			if (!Client.Sex_MFO.equalsIgnoreCase("NA")) {
				switch (Client.Sex_MFO) {
				case "M":
					VerifyPatientPage.click_PatientSexMaleButton_JavascriptExecutor(driver, properties);
					break;
				case "F":
					VerifyPatientPage.click_PatientSexFemaleButton_JavascriptExecutor(driver, properties);
					break;
				default:
					VerifyPatientPage.click_PatientSexOtherButton_JavascriptExecutor(driver, properties);
					break;
				}
				test.pass(action + " - clicked");
			}
			
			action = "ICON [VerifyPatientPage DOB]";
			if(!Client.DOB_YYYYMMDD.equalsIgnoreCase("NA")) {
				
				VerifyPatientPage.fill_PatientDOBTextBox(Client.DOB_YYYYMMDD, 0);
				test.pass(action + " - entered");
			}
			
			action = "ICON [VerifyPatientPage PostalCode]";
			if(!Client.PostalCode.equalsIgnoreCase("NA")) {
				VerifyPatientPage.fill_PatientPostalCodeTextBox(Client.PostalCode,0);
				test.pass(action + " - entered");
			}

			action = "ICON [VerifyPatientPage SubmitPatientHCN]";
			VerifyPatientPage.click_SubmitPatientHCNButton(properties);
			test.pass(action + " - clicked");
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void validatePatientPage_ErrorLabels(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		// System.out.println("action: browseFile");
		// System.out.println(" fileName: " + fileName);
		try {
			pageObjects.ICON.VerifyPatientPage VerifyPatientPage=(pageObjects.ICON.VerifyPatientPage)BasePage.getWebPage(pageObjects.ICON.VerifyPatientPage.PAGE, driver);

			action = "ICON [VerifyPatientPage SubmitPatientHCN]";
			VerifyPatientPage.click_SubmitPatientHCNButton(properties);
			test.pass(action + " - clicked");
			
			action = "ICON [VerifyPatientPage - PatientHCNInputErrorLabel]";
			if (VerifyPatientPage.verifyPresent_PatientHCNInputErrorLabel(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "ICON [VerifyPatientPage - PatientHCNCodeInputErrorLabel]";
			if (VerifyPatientPage.verifyPresent_PatientHCNCodeInputErrorLabel(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "ICON [VerifyPatientPage - PatientSCNInputErrorLabel]";
			if (VerifyPatientPage.verifyPresent_PatientSCNInputErrorLabel(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "ICON [VerifyPatientPage - PatientBelongsToInputErrorLabel]";
			if (VerifyPatientPage.verifyPresent_PatientBelongsToInputErrorLabel(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "ICON [VerifyPatientPage - PatientFirstNameInputErrorLabel]";
			if (VerifyPatientPage.verifyPresent_PatientFirstNameInputErrorLabel(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}

			action = "ICON [VerifyPatientPage - PatientLastNameInputErrorLabel]";
			if (VerifyPatientPage.verifyPresent_PatientLastNameInputErrorLabel(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}

			action = "ICON [VerifyPatientPage - PatientDOBInputErrorLabel]";
			if (VerifyPatientPage.verifyPresent_PatientDOBInputErrorLabel(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}

			action = "ICON [VerifyPatientPage - PatientSexInputErrorLabel]";
			if (VerifyPatientPage.verifyPresent_PatientSexInputErrorLabel(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}

			action = "ICON [VerifyPatientPage - PatientPostalCodeInputErrorLabel]";
			if (VerifyPatientPage.verifyPresent_PatientPostalCodeInputErrorLabel(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}

			action = "ICON [VerifyPatientPage SubmitPatientOIID]";
			VerifyPatientPage.click_PatientOIIDTextBox(properties);
			VerifyPatientPage.click_SubmitPatientOIIDButton(properties);
			test.pass(action + " - clicked");
			
			action = "ICON [VerifyPatientPage - PatientOIIDInputErrorLabel]";
			if (VerifyPatientPage.verifyPresent_PatientOIIDInputErrorLabel(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	
}
