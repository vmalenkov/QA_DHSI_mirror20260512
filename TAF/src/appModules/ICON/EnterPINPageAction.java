package appModules.ICON;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;

import ae.common.data.Client;
import pageObjects.BasePage;
import testCases.ICON.WelcomePage;
import utility.Properties;

public class EnterPINPageAction {

	public static void validateEnterPINPage(WebDriver driver, Properties properties, ExtentTest test, String identifierType) throws Exception{
		String action = "";
		try {
				
			pageObjects.ICON.EnterPINPage EnterPINPage=(pageObjects.ICON.EnterPINPage)BasePage.getWebPage(pageObjects.ICON.EnterPINPage.PAGE, driver);
			
			if (identifierType == "OIID") {
				action = "ICON [EnterPINPage - OIID]";
				if (EnterPINPage.verifyPresent_PatientOIIDTextBox(driver, properties) != null) {
					test.pass(action + " - present");
				} else {
					test.fail(action + " - missing");
				}
				
				action = "ICON [EnterPINPage - BelongsToMe]";
				if (EnterPINPage.verifyPresent_BelongsToMeButton(driver, properties) != null) {
					test.pass(action + " - present");
				} else {
					test.fail(action + " - missing");
				}
				
				action = "ICON [EnterPINPage - BelongsToDependant]";
				if (EnterPINPage.verifyPresent_BelongsToDependantButton(driver, properties) != null) {
					test.pass(action + " - present");
				} else {
					test.fail(action + " - missing");
				}
				
				action = "ICON [EnterPINPage - Learn More]";
				if (EnterPINPage.verifyPresent_LearnMoreButton(driver, properties) != null) {
					EnterPINPage.click_LearnMoreButton(properties);
					if (EnterPINPage.verifyPresent_NotificationHeaderLabel(driver, properties) != null &&
						EnterPINPage.getText_NotificationHeaderLabel().equals("What are the Ontario Immunization ID and PIN?")){
						test.pass(action + " - present");
					} else {
						test.fail(action + " - incorrect notification");
					}
					EnterPINPage.click_NotificationOKButton(properties);
				} else {
					test.fail(action + " - missing");
				}
				
			} else {
				action = "ICON [EnterPINPage - HCNLabel]";
				if (EnterPINPage.verifyPresent_PatientHCNLabel(driver, properties) != null) {
					test.pass(action + " - present");
				} else {
					test.fail(action + " - missing");
				}
			}
			
			action = "ICON [EnterPINPage - PIN]";
			if (EnterPINPage.verifyPresent_PINTextBox(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "ICON [EnterPINPage - Forgot PIN]";
			if (EnterPINPage.verifyPresent_ForgotPINButton(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "ICON [EnterPINPage - Verify Patient Button]";
			if (EnterPINPage.verifyPresent_SubmitButton(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
		
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void selectOIIDBelongsTo(WebDriver driver, Properties properties, ExtentTest test, String belongsTo) throws Exception {
		String action ="";
	
		try {
			pageObjects.ICON.EnterPINPage EnterPINPage=(pageObjects.ICON.EnterPINPage)BasePage.getWebPage(pageObjects.ICON.EnterPINPage.PAGE, driver);

			action = "ICON [EnterPINPage - Belongs To]";
			if (!Client.SCN.equalsIgnoreCase("NA")) {
				switch (belongsTo) {
				case "Me":
					EnterPINPage.click_BelongsToMeButton(properties);
					break;
				case "Dependant":
					EnterPINPage.click_BelongsToDependantButton(properties);
					break;
				default:
					EnterPINPage.click_BelongsToMeButton(properties);
					break;
				}
				test.pass(action + " - selected");
			}
			
			action = "ICON [EnterPINPage - Submit]";
			EnterPINPage.click_SubmitButton(properties);
			test.pass(action + " - clicked");
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void clickSubmit(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action ="";
	
		try {
			pageObjects.ICON.EnterPINPage EnterPINPage=(pageObjects.ICON.EnterPINPage)BasePage.getWebPage(pageObjects.ICON.EnterPINPage.PAGE, driver);
			
			action = "ICON [EnterPINPage - Submit]";
			EnterPINPage.click_SubmitButton(properties);
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.numberOfElementsToBe(By.xpath(".//*[@uib-modal-window='modal-window']"), 0));
			test.pass(action + " - clicked");
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void enterPIN(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action ="";
	
		try {
			pageObjects.ICON.EnterPINPage EnterPINPage=(pageObjects.ICON.EnterPINPage)BasePage.getWebPage(pageObjects.ICON.EnterPINPage.PAGE, driver);
			
			action = "ICON [EnterPINPage - Enter PIN]";
			if (!Client.PIN.equalsIgnoreCase("NA")) {
				EnterPINPage.fill_PINTextBox(Client.PIN, 0);
				test.pass(action + " - entered");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void clickForgetPIN(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action ="";
		
		try {
			pageObjects.ICON.EnterPINPage EnterPINPage=(pageObjects.ICON.EnterPINPage)BasePage.getWebPage(pageObjects.ICON.EnterPINPage.PAGE, driver);
			
			action = "ICON [EnterPINPage - Click Forgot PIN]";
			EnterPINPage.click_ForgotPINButton(properties);
			test.pass(action + " - clicked");
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void enterResetPINEmail(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action ="";
		
		try {
			pageObjects.ICON.EnterPINPage EnterPINPage=(pageObjects.ICON.EnterPINPage)BasePage.getWebPage(pageObjects.ICON.EnterPINPage.PAGE, driver);
			
			action = "ICON [EnterPINPage - Enter Reset PIN Email]";
			EnterPINPage.fill_ResetPINEmailTextBox(Client.Email, properties.waitShort);
			if (EnterPINPage.verifyAttribute_ResetPINEmailTextBox("value", Client.Email)) {
				test.pass(action + " - filled [" + Client.Email + "]");
			}else {
				test.fail(action + " - not filled [" + Client.Email + "] is" + 
						  " [" + EnterPINPage.getElement_ResetPINEmailTextBox(driver, properties).getAttribute("value") + "]");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void clickSendEmailToResetPIN(WebDriver driver ,Properties properties, ExtentTest test) throws Exception{
		String action ="";
		
		try {
			pageObjects.ICON.EnterPINPage EnterPINPage=(pageObjects.ICON.EnterPINPage)BasePage.getWebPage(pageObjects.ICON.EnterPINPage.PAGE, driver);
			
			action = "ICON [EnterPINPage - Click Send Email To Reset PIN]";
			EnterPINPage.click_SendEmailToResetPINButton(properties);
			test.pass(action + " - clicked");
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void returnHomeFromResetPIN(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action ="";
		
		try {
			pageObjects.ICON.EnterPINPage EnterPINPage=(pageObjects.ICON.EnterPINPage)BasePage.getWebPage(pageObjects.ICON.EnterPINPage.PAGE, driver);
			pageObjects.ICON.WelcomePage WelcomePage=(pageObjects.ICON.WelcomePage)BasePage.getWebPage(pageObjects.ICON.WelcomePage.PAGE, driver);

			action = "ICON [EnterPINPage - Return Home Button]";
			if (EnterPINPage.verifyPresent_ResetPINReturnHomeButton(driver, properties) != null) {
				test.pass(action + " - present");
			} else {
				test.fail(action + " - missing");
			}
			
			action = "ICON [EnterPINPage - Click Return Home Button]";
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.numberOfElementsToBe(By.xpath(".//*[@uib-modal-window='modal-window']"), 0));
			EnterPINPage.click_ResetPINReturnHomeButton(properties);
			test.pass(action + " - clicked");
			
			action = "ICON [WelcomePage - Header]";	
			if(WelcomePage.verifyPresent_HeaderLabel(driver, properties)!= null){	
				test.pass(action + " - present");
			}else{
				test.fail(action + " - missing");
			}
			
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	

	

}
