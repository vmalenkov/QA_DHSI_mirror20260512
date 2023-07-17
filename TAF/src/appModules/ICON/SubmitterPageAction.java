package appModules.ICON;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;

import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

public class SubmitterPageAction extends BaseAction{

	public static void validateSubmitterPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";

		try {
			pageObjects.ICON.SubmitterPage SubmitterPage=(pageObjects.ICON.SubmitterPage)BasePage.getWebPage(pageObjects.ICON.SubmitterPage.PAGE, driver);

			action = "Submitter Page - [First Name]";
			if (SubmitterPage.verifyPresent_PhoneNumTextBox(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "Submitter Page - [Last Name]";
			if (SubmitterPage.verifyPresent_LastNameTextBox(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "Submitter Page - [PhoneNum]";
			if (SubmitterPage.verifyPresent_PhoneNumTextBox(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			/*action = "Submitter Page - [PhoneExt]";
			if (SubmitterPage.verifyPresent_PhoneExtTextBox(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}*/
			
			action = "Submitter Page - [Email]";
			if (SubmitterPage.verifyPresent_EmailTextBox(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "Submitter Page - [ConfirmEmail]";
			if (SubmitterPage.verifyPresent_ConfirmEmailTextBox(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			if (!(Client.PIN.equals(null) || Client.PIN.equals("NA")) ) {
			
				action = "Submitter Page - [BackToPatient]";
				if (SubmitterPage.verifyPresent_BackToPatientButton(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					test.pass(action + " - verified");
				}
			} else {
				action = "Submitter Page - [BackToDocuments]";
				if (SubmitterPage.verifyPresent_BackToDocumentsButton(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					test.pass(action + " - verified");
				}
			}
			
			action = "Submitter Page - [SaveAndProceedToReview]";
			if (SubmitterPage.verifyPresent_SaveAndProceedToReviewButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void enterSubmitterInfo(WebDriver driver, Properties properties, ExtentTest test, String submitterFirstName, 
			String submitterLastName, String submitterPhoneNum) throws Exception {
		String action = "";

		try {
			pageObjects.ICON.SubmitterPage SubmitterPage=(pageObjects.ICON.SubmitterPage)BasePage.getWebPage(pageObjects.ICON.SubmitterPage.PAGE, driver);

			action = "Submitter Page - [Enter First Name]";
			SubmitterPage.fill_FirstNameTextBox(submitterFirstName, properties.waitShort);
			if (SubmitterPage.verifyAttribute_FirstNameTextBox("value", submitterFirstName)) {
				test.pass(action + " - filled [" + submitterFirstName + "]");
			}else {
				test.fail(action + " - not filled [" + submitterFirstName + "]");
			}
			
			action = "Submitter Page - [Enter Last Name]";
			SubmitterPage.fill_LastNameTextBox(submitterLastName, properties.waitShort);
			if (SubmitterPage.verifyAttribute_LastNameTextBox("value", submitterLastName)) {
				test.pass(action + " - filled [" + submitterLastName + "]");
			}else {
				test.fail(action + " - not filled [" + submitterLastName + "] is" + 
						  " [" + SubmitterPage.getElement_LastNameTextBox(driver, properties).getAttribute("value") + "]");
			}
			
			action = "Submitter Page - [Phone Num]";
			//SubmitterPage.getElement_PhoneNumTextBox(driver, properties).sendKeys(Keys.chord(Keys.CONTROL, "a"), submitterPhoneNum);
			SubmitterPage.getElement_PhoneNumTextBox(driver, properties).sendKeys(submitterPhoneNum);
			String phoneNum = SubmitterPage.getElement_PhoneNumTextBox(driver, properties).getAttribute("value").replaceAll("[()-]", "").replaceAll(" ", "");
			if (phoneNum.equals(submitterPhoneNum)) {
				test.pass(action + " - filled [" + submitterPhoneNum + "]");
			}else {
				test.fail(action + " - not filled [" + submitterPhoneNum + "] is" + 
						  " [" + SubmitterPage.getElement_PhoneNumTextBox(driver, properties).getAttribute("value") + "]");
			}	
			//test.pass(action + " - selected [" + (inputdata.equalsIgnoreCase("NA")?"" + DefaultListElementIndex + "":inputdata) + "]");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void saveAndProceedToReview(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.ICON.SubmitterPage SubmitterPage=(pageObjects.ICON.SubmitterPage)BasePage.getWebPage(pageObjects.ICON.SubmitterPage.PAGE, driver);
		
			action = "Submitter Page - [Save and Proceed to Review Button]";
			SubmitterPage.click_SaveAndProceedToReviewButton(properties);
			test.pass(action + " - clicked");
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
}
