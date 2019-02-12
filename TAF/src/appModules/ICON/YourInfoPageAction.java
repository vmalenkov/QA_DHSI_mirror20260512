package appModules.ICON;

import java.text.DateFormatSymbols;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;

import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

public class YourInfoPageAction extends BaseAction {

	public static void enterYourInfo(WebDriver driver, Properties properties, ExtentTest test,boolean isPatient) throws Exception {
		String action = "";
		try {
			pageObjects.ICON.YourInfoPage YourInfoPage = PageFactory.initElements(driver,
					pageObjects.ICON.YourInfoPage.class);

			action = "ICON [YourInfoPage FirstName]";
			if (!Client.FirstName.equalsIgnoreCase("NA")) {
				if(isPatient){
					YourInfoPage.fill_PatientFistNameTextBox(Client.FirstName, 0);
				}else{
					YourInfoPage.fill_SubmitterFistNameTextBox(Client.FirstName, 0);
				}
				test.pass(action + " - entered");
			}

			action = "ICON [YourInfoPage LastName]";
			if (!Client.LastName.equalsIgnoreCase("NA")) {
				if(isPatient){
					YourInfoPage.fill_PatientLastNameTextBox(Client.LastName, 0);
				}else{
					YourInfoPage.fill_SubmitterLastNameTextBox(Client.LastName, 0);
				}
				test.pass(action + " - entered");
			}

			action = "ICON [YourInfoPage DOB]";
			// if(!Client.DOB_YYYYMMDD.equalsIgnoreCase("NA")) {
			// YourInfoPage.fill_PatientDOBTextBox(Client.DOB_YYYYMMDD,0);
			// test.pass(action + " - entered");
			// }
			driver.manage().timeouts().implicitlyWait(properties.waitLong, TimeUnit.MILLISECONDS);
			if (!Client.DOB_YYYYMMDD.equalsIgnoreCase("NA")) {

				YourInfoPage.click_DatePickerButton_JavascriptExecutor(driver, properties);
				// YourInfoPage.click_DatePicker2001Button_JavascriptExecutor(driver);
				// YourInfoPage.click_DatePickerMayButton_JavascriptExecutor(driver);
				// YourInfoPage.click_DatePicker22Button_JavascriptExecutor(driver);

				WebElement dataPicker = YourInfoPage.verifyPresent_DatePickerWebElement(driver, properties);

				JavascriptExecutor executor = (JavascriptExecutor) driver;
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

				if (YourInfoPage.verifyPresent_PatientDOBInputErrorLabel(driver, properties) != null) {
					throw new Exception(action + " Error: PatientDOB Input");
				}
				test.pass(action + " - filled");
			}
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);

			action = "ICON [YourInfoPage Sex]";
			if (!Client.Sex_MFO.equalsIgnoreCase("NA")) {
				switch (Client.Sex_MFO) {
				case "M":
					YourInfoPage.click_PatientSexMaleButton_JavascriptExecutor(driver, properties);
					break;
				case "F":
					YourInfoPage.click_PatientSexFemaleButton_JavascriptExecutor(driver, properties);
					break;
				default:
					YourInfoPage.click_PatientSexOtherButton_JavascriptExecutor(driver, properties);
					break;
				// default:
				// throw new Exception("Sex not implemented[" + Client.Sex_MFO +
				// "]");

				}

				test.pass(action + " - entered");
			}

			action = "ICON [YourInfoPage Phone]";
			if (!Client.Phone.equalsIgnoreCase("NA")) {
				YourInfoPage.fill_PhoneTextBox(Client.Phone, 0);
				test.pass(action + " - entered");
			}

			action = "ICON [YourInfoPage OIID]";
			if (!Client.OIID.equalsIgnoreCase("NA")) {
				YourInfoPage.fill_PatientOIIDTextBox(Client.OIID, 0);
				test.pass(action + " - entered");
			}

			action = "ICON [YourInfoPage Email]";
			if (!Client.Email.equalsIgnoreCase("NA")) {
				YourInfoPage.fill_SubmitterEmailTextBox(Client.Email, 0);
				test.pass(action + " - entered");
			}

			action = "ICON [YourInfoPage Email Confirm]";
			if (!Client.Email.equalsIgnoreCase("NA")) {
				YourInfoPage.fill_SubmitterEmailConfirmTextBox(Client.Email, 0);
				test.pass(action + " - entered");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void verifyYourInfoPage_ErrorLebels(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		// System.out.println("action: browseFile");
		// System.out.println(" fileName: " + fileName);
		try {
			pageObjects.ICON.YourInfoPage YourInfoPage = PageFactory.initElements(driver,
					pageObjects.ICON.YourInfoPage.class);

			action = "ICON [YourInfoPage - PatientLastNameInputErrorLabel]";
			if (YourInfoPage.verifyPresent_PatientLastNameInputErrorLabel(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}

			action = "ICON [YourInfoPage - PatientLastNameInputErrorLabel]";
			if (YourInfoPage.verifyPresent_PatientLastNameInputErrorLabel(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}

			action = "ICON [YourInfoPage - PatientDOBInputErrorLabel]";
			if (YourInfoPage.verifyPresent_PatientDOBInputErrorLabel(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}

			action = "ICON [YourInfoPage - PatientSexInputErrorLabel]";
			if (YourInfoPage.verifyPresent_PatientSexInputErrorLabel(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}

			action = "ICON [YourInfoPage - PatientPhoneInputErrorLabel]";
			if (YourInfoPage.verifyPresent_PatientPhoneInputErrorLabel(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void saveYourInfo(WebDriver driver, Properties properties, ExtentTest test, int nbOfReTries) throws Exception {
		String action = "";
		// System.out.println("action: browseFile");
		// System.out.println(" fileName: " + fileName);
		try {
			pageObjects.ICON.YourInfoPage YourInfoPage = PageFactory.initElements(driver,
					pageObjects.ICON.YourInfoPage.class);

			action = "ICON [YourInfoPage SaveYourInfo Button]";
//
//			for (int i = 0; i <= nbOfReTries; i++) {
//				// YourInfoPage.click_SaveYourInfoButton_Actions(driver);
//				YourInfoPage.click_SaveYourInfoButton_JavascriptExecutor(driver);
//				System.out.println(action + " - click_SaveYourInfoButton [# " + Integer.toString(i) + "]");
//				Thread.sleep(Properties.waitLong);
//				if (YourInfoPage.verifyPresent_SubmitterEmailTextBox() == null) {
//					System.out.println(action + " NULL");
//					test.pass(action + " - entered");
//					break;
//				}
//			}			
			pageObjects.BasePage.clickButton(YourInfoPage.verifyPresent_SaveYourInfoButton(driver, properties), driver, test, nbOfReTries, action, properties);
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void verifyYourInfoPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		// System.out.println("action: browseFile");
		// System.out.println(" fileName: " + fileName);
		try {
			pageObjects.ICON.YourInfoPage YourInfoPage = PageFactory.initElements(driver,
					pageObjects.ICON.YourInfoPage.class);

			action = "ICON [YourInfoPage - PatientFistNameTextBox]";
			if (YourInfoPage.verifyPresent_PatientFistNameTextBox(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}

			action = "ICON [YourInfoPage - PatientLastNameTextBox]";
			if (YourInfoPage.verifyPresent_PatientLastNameTextBox(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}

			action = "ICON [YourInfoPage - PatientDOBTextBox]";
			if (YourInfoPage.verifyPresent_PatientDOBTextBox(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}

			action = "ICON [YourInfoPage - PatientSexFemaleButton]";
			if (YourInfoPage.verifyPresent_PatientSexFemaleButton(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}

			action = "ICON [YourInfoPage - PhoneTextBox]";
			if (YourInfoPage.verifyPresent_PhoneTextBox(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "ICON [YourInfoPage - SaveYourInfoButton]";
			if (YourInfoPage.verifyPresent_SaveYourInfoButton(driver, properties) != null) {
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
