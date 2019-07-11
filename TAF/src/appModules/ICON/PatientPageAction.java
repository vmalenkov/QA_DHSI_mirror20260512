package appModules.ICON;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

public class PatientPageAction extends BaseAction{

	public static void validatePatientPage(WebDriver driver, Properties properties, ExtentTest test, String belongsTo) throws Exception {
		String action = "";
		try {

			pageObjects.ICON.PatientPage PatientPage=(pageObjects.ICON.PatientPage)BasePage.getWebPage(pageObjects.ICON.PatientPage.PAGE, driver);
			action = "Patient Page - [First Name]";
			if (PatientPage.verifyPresent_FirstNameLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "Patient Page - [Middle Name]";
			if (PatientPage.verifyPresent_MiddleNameLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "Patient Page - [Last Name]";
			if (PatientPage.verifyPresent_LastNameLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "Patient Page - [Sex]";
			if (PatientPage.verifyPresent_SexLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "Patient Page - [DOB]";
			if (PatientPage.verifyPresent_DOBLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			if (!belongsTo.equalsIgnoreCase("Dependant")) {
				action = "Patient Page - [PatientHCN Textbox]";
				if (PatientPage.verifyPresent_PatientHCNTextBox(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					test.pass(action + " - verified");
				}
				
				action = "Patient Page - [Phone Number Textbox]";
				if (PatientPage.verifyPresent_PhoneNumTextBox(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					test.pass(action + " - verified");
				}
				
				action = "Patient Page - [Phone Ext Textbox]";
				if (PatientPage.verifyPresent_PhoneExtTextBox(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					test.pass(action + " - verified");
				}
				
				action = "Patient Page - [Email Textbox]";
				if (PatientPage.verifyPresent_EmailTextBox(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					test.pass(action + " - verified");
				}
				
				action = "Patient Page - [Confirm Email Textbox]";
				if (PatientPage.verifyPresent_ConfirmEmailTextBox(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					test.pass(action + " - verified");
				}
			}
			
			action = "Patient Page - [BackToDocuments Button]";
			if (PatientPage.verifyPresent_BackToDocumentsButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			if (belongsTo.equalsIgnoreCase("Dependant")) {
				action = "Patient Page - [SaveAndProceedToSubmitterButton]";
				
				if (PatientPage.verifyPresent_SaveAndProceedToSubmitterButton(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					test.pass(action + " - verified");
				}
			} else {
				action = "Patient Page - [SaveAndProceedToReviewButton]";
				
				if (PatientPage.verifyPresent_SaveAndProceedToReviewButton(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					test.pass(action + " - verified");
				}
			}
			
			
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void validateNewPatientPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try {
			pageObjects.ICON.PatientPage PatientPage=(pageObjects.ICON.PatientPage)BasePage.getWebPage(pageObjects.ICON.PatientPage.PAGE, driver);
			
			action = "New Patient Page - [First Name]";
			
			if (PatientPage.verifyPresent_NewPatientFirstNameLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "New Patient Page - [Last Name]";
			if (PatientPage.verifyPresent_NewPatientLastNameLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "New Patient Page - [Sex]";
			if (PatientPage.verifyPresent_NewPatientSexLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "New Patient Page - [DoB]";
			if (PatientPage.verifyPresent_NewPatientDOBLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "New Patient Page - [Address Type - Street]";
			if (PatientPage.verifyPresent_StreetAddressTypeButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "New Patient Page - [Address Type - Rural]";
			if (PatientPage.verifyPresent_RuralAddressTypeButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "New Patient Page - [Address Type - PO Box]";
			if (PatientPage.verifyPresent_POBoxAddressTypeButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "New Patient Page - [Postal Code]";
			if (PatientPage.verifyPresent_PostalCodeTextBox(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "New Patient Page - [Street Num]";
			if (PatientPage.verifyPresent_StreetNumTextBox(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "New Patient Page - [Unit #]";
			if (PatientPage.verifyPresent_UnitNumTextBox(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "New Patient Page - [Street Name]";
			if (PatientPage.verifyPresent_StreetNameTextBox(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "New Patient Page - [Street Type TextBox]";
			if (PatientPage.verifyPresent_StreetTypeTextBox(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "New Patient Page - [Street Direction]";
			if (PatientPage.verifyPresent_StreetDirectionTextBox(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "New Patient Page - [City]";
			if (PatientPage.verifyPresent_CityTextBox(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "New Patient Page - [Province]";
			if (PatientPage.verifyPresent_ProvinceDropDown(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "New Patient Page - [Address Postal]";
			if (PatientPage.verifyPresent_AddressPostalTextBox(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "New Patient Page - [Save and Proceed to Immunizations]";
			if (PatientPage.verifyPresent_SaveAndProceedToImmunizationButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
		
	}
	
	public static void verifyPatientInfo(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.ICON.PatientPage PatientPage=(pageObjects.ICON.PatientPage)BasePage.getWebPage(pageObjects.ICON.PatientPage.PAGE, driver);
			
			action = "Patient Page - [Verify First Name]";
			if (Client.FirstName.equalsIgnoreCase(PatientPage.getText_FirstNameLabel())) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - First Name [" + Client.FirstName + "] does not match with ICON");
			}
			
			action = "Patient Page - [Verify Last Name]";
			if (Client.LastName.equalsIgnoreCase(PatientPage.getText_LastNameLabel())) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - Last Name [" + Client.LastName + "] does not match with ICON");
			}

			if (!(Client.MiddleName == null)) {
				action = "Patient Page - [Verify Middle Name]";
				if (Client.MiddleName.equalsIgnoreCase(PatientPage.getText_MiddleNameLabel())) {
					test.pass(action + " - verified");
				} else {
					test.fail(action + " - Middle Name [" + Client.MiddleName + "] does not match with ICON");
				}
			}
			
			action = "Patient Page - [Verify Sex]";
			String gender = "";
			switch(Client.Sex_MFO) {
				case "M":
					gender = "Male";
					break;
				case "F":
					gender = "Female";
					break;
				case "O":
					gender = "Other";
					break;
				default:
					test.fail(action + " - Unable to associate Client's gender [" + Client.Sex_MFO + "] to ICON's gender");
			}

			if (gender.equals(PatientPage.getText_SexLabel())) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - Sex [" + Client.Sex_MFO + "] does not match with ICON: ");
			}
			
			action = "Patient Page - [Verify DOB]";
			Date excelDate = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH).parse(Client.DOB_YYYYMMDD);
			DateFormat iconDateFormat = new SimpleDateFormat("yyyy-MMM-dd", Locale.ENGLISH);
			
			if (iconDateFormat.format(excelDate).equals(PatientPage.getText_DOBLabel())) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - DoB [" + Client.DOB_YYYYMMDD + "] does not match with ICON");
			}
			
			
			action = "Patient Page - [Verify HCN]";
			if (Client.HCN.equals(PatientPage.getText_PatientHCNTextBox().replaceAll("-", ""))) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - HCN [" + Client.HCN + "] does not match with ICON");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
		
	}
	
	public static void enterPhoneNumber(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.ICON.PatientPage PatientPage=(pageObjects.ICON.PatientPage)BasePage.getWebPage(pageObjects.ICON.PatientPage.PAGE, driver);
			
			action = "Patient Page - [Enter Phone Number]";
			
			PatientPage.getElement_PhoneNumTextBox(driver, properties).sendKeys(Client.Phone);
			String phoneNum = PatientPage.getElement_PhoneNumTextBox(driver, properties).getAttribute("value").replaceAll("[()-]", "").replaceAll(" ", "");
			if (phoneNum.equals(Client.Phone)) {
				test.pass(action + " - filled [" + Client.Phone + "]");
			}else {
				test.fail(action + " - not filled [" + Client.Phone + "] is" + 
						  " [" + PatientPage.getElement_PhoneNumTextBox(driver, properties).getAttribute("value") + "]");
			}	
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void saveAndProceedToReview(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.ICON.PatientPage PatientPage=(pageObjects.ICON.PatientPage)BasePage.getWebPage(pageObjects.ICON.PatientPage.PAGE, driver);
		
			action = "Patient Page - [Save and Proceed to Review Button]";
			PatientPage.click_SaveAndProceedToReviewButton(properties);
			test.pass(action + " - clicked");
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void saveAndProceedToSubmitter(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.ICON.PatientPage PatientPage=(pageObjects.ICON.PatientPage)BasePage.getWebPage(pageObjects.ICON.PatientPage.PAGE, driver);
		
			action = "Patient Page - [Save and Proceed to Review Button]";
			PatientPage.click_SaveAndProceedToSubmitterButton(properties);
			test.pass(action + " - clicked");
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
		
	}

	public static void closeNewNotificationModal(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.ICON.PatientPage PatientPage=(pageObjects.ICON.PatientPage)BasePage.getWebPage(pageObjects.ICON.PatientPage.PAGE, driver);
		
			action = "Patient Page - [Verify No Record Found Header]";
			if (PatientPage.verifyPresent_ModalHeaderWebElement(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "Patient Page - [Close No Record Found Modal]";
			if (PatientPage.verifyPresent_ModalOKButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			PatientPage.click_ModalOKButton(properties);
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
		
	}

	public static void verifyNewPatientInfo(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.ICON.PatientPage PatientPage=(pageObjects.ICON.PatientPage)BasePage.getWebPage(pageObjects.ICON.PatientPage.PAGE, driver);
		
			action = "New Patient Page - [First Name]";
			if (Client.FirstName.equalsIgnoreCase(PatientPage.getText_NewPatientFirstNameLabel().split("\n")[1])) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - First Name [" + Client.FirstName + "] does not match with ICON");
			}
			
			action = "New Patient Page - [Last Name]";
			if (Client.LastName.equalsIgnoreCase(PatientPage.getText_NewPatientLastNameLabel().split("\n")[1])) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - Last Name [" + Client.LastName + "] does not match with ICON");
			}
			
			action = "New Patient Page - [Sex]";
			String gender = "";
			switch(Client.Sex_MFO) {
				case "M":
					gender = "Male";
					break;
				case "F":
					gender = "Female";
					break;
				case "O":
					gender = "Other";
					break;
			}
			
			if (gender.equals(PatientPage.getText_NewPatientSexLabel().split("\n")[1])) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - Sex [" + Client.Sex_MFO + "] does not match with ICON: ");
			}
			
			action = "New Patient Page - [DOB]";
			Date excelDate = new SimpleDateFormat("yyyy-MM-dd").parse(Client.DOB_YYYYMMDD);
			DateFormat iconDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
			
			if (iconDateFormat.format(excelDate).equalsIgnoreCase(PatientPage.getText_NewPatientDOBLabel().split("\n")[1])) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - DoB [" + Client.DOB_YYYYMMDD + "] does not match with ICON");
			}
			
			action = "New Patient Page - [Postal Code]";
			if (Client.PostalCode.replaceAll(" ", "").equalsIgnoreCase(PatientPage.getText_PostalCodeTextBox().replaceAll(" ", ""))) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - Postal Code [" + Client.PostalCode + "] does not match with ICON");
			}
			
			
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
		
	}

	public static void enterStreetNum(WebDriver driver, Properties properties, ExtentTest test, String streetNum) throws Exception{ 
		String action = "";
		try {
			pageObjects.ICON.PatientPage PatientPage=(pageObjects.ICON.PatientPage)BasePage.getWebPage(pageObjects.ICON.PatientPage.PAGE, driver);
		
			action = "New Patient Page - [Enter Street Number]";
			
			PatientPage.getElement_StreetNumTextBox(driver, properties).sendKeys(streetNum);
			if (PatientPage.getText_StreetNumTextBox().equals(streetNum)) {
				test.pass(action + " - filled [" + streetNum + "]");
			}else {
				test.fail(action + " - not filled [" + streetNum + "] is" + 
						  " [" + PatientPage.getElement_PhoneNumTextBox(driver, properties).getAttribute("value") + "]");
			}	
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
		
	}

	public static void saveAndProceedToImmunizations(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.ICON.PatientPage PatientPage=(pageObjects.ICON.PatientPage)BasePage.getWebPage(pageObjects.ICON.PatientPage.PAGE, driver);
		
			action = "Patient Page - [Save and Proceed to Immunizations Button]";
			PatientPage.click_SaveAndProceedToReviewButton(properties);
			test.pass(action + " - clicked");
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
		
	}

}