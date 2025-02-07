package appModules.ICON;

import java.text.DateFormat;
import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;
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
import ae.common.data.Immunization;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class YourImmunizationsPageAction extends BaseAction{	
	
	public static void validateImmunizationsPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.ICON.VerifyImmunizationsPage ImmunizationsPage=(pageObjects.ICON.VerifyImmunizationsPage)BasePage.getWebPage(pageObjects.ICON.VerifyImmunizationsPage.PAGE, driver);
			String firstName = "";
			String lastName = "";
			action = "Your Immunizations Page - [FirstName]";
			if (ImmunizationsPage.verifyPresent_FirstNameLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
				firstName = ImmunizationsPage.getText_FirstNameLabel();
			}
			
			action = "Your Immunizations Page - [MiddleName]";
			if (ImmunizationsPage.verifyPresent_MiddleNameLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "Your Immunizations Page - [LastName]";
			if (ImmunizationsPage.verifyPresent_LastNameLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
				lastName = ImmunizationsPage.getText_LastNameLabel();
			}
			
			action = "Your Immunizations Page - [Sex]";
			if (ImmunizationsPage.verifyPresent_SexLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "Your Immunizations Page - [Date of Birth]";
			if (ImmunizationsPage.verifyPresent_DOBLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "Your Immunizations Page - [OIID]";
			if (ImmunizationsPage.verifyPresent_OIIDLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			if (!(Client.HCN.equals(""))) {
				action = "Your Immunizations Page - [HCN]";
				if (ImmunizationsPage.verifyPresent_HCNLabel(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					test.pass(action + " - verified");
				}
			}

			action = "Your Immunizations Page [Click All Show Info Links]";
			String showInfoButtonsXPATH = ImmunizationsPage.getXPATH(ImmunizationsPage.getElement_ShowInfoButton(driver, properties));
			List<WebElement> showInfoButtons = driver.findElements(By.xpath(showInfoButtonsXPATH));
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
			
			for (int i = 0; i < showInfoButtons.size(); i++) {
				
				wait.until(ExpectedConditions.elementToBeClickable(showInfoButtons.get(i)));
				showInfoButtons.get(i).click();
				String agentXPATH = ImmunizationsPage.getXPATH(ImmunizationsPage.getElement_AgentNameLabel(driver, properties));
				agentXPATH = agentXPATH + "[" + Integer.toString(i + 1) + "]";
				
				if ((driver.findElements(By.xpath(agentXPATH))).size() < 1) {
					test.fail(action + " - unable to show additional info from 'Show Info'");
					break;
				} else {
					test.pass(action + " - additional info showed for " + Integer.toString(i+1) + "th row");
				}
				
			}
			
			action = "Your Immunizations Page - [Overdue List]";
			if (ImmunizationsPage.verifyPresent_OverdueList(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "Your Immunizations Page - [MOHLTC Imms Link]";
			if (ImmunizationsPage.verifyPresent_MOHLTCImmsLink(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "Your Immunizations Page - [Printable PDF Version]";
			if (ImmunizationsPage.verifyPresent_PrintPDFVersionButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
				
				action = "Your Immunizations Page - [Printable PDF Version Warning]";
				ImmunizationsPage.click_PrintPDFVersionButton(properties);
				//Thread.sleep(Properties.waitShort);
				//ImmunizationsPage.waitForDisabledElement(driver, ImmunizationsPage.getElement_ClosePDFModalButton());

				action = "Printable PDF Version Modal - [Download File Button]";
				if (ImmunizationsPage.verifyPresent_DownloadFileButton(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					test.pass(action + " - verified");
				}
				
				action = "Printable PDF Version Modal - [Close Button]";
				if (ImmunizationsPage.verifyPresent_ClosePDFModalButton(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					test.pass(action + " - verified");
					ImmunizationsPage.click_ClosePDFModalButton(properties);
				}
				String request="";
			/*	action = "Verify YC PDF donwload";
				if (ImmunizationsPage.verifyPresent_DownloadFileButton(driver, properties) != null) {
					//ImmunizationsPage.click_DownloadFileButton(properties);
					String res = BaseAction.postFormData(driver, properties, properties.host, request, "POST", properties.user, properties.psw, BaseAction.buildRequest(driver, "displayreport"), "pdf").replaceAll("[^A-Za-z0-9]+", "");
					test.pass(action);
				} else {
					test.fail(action);
				} */
				
				action = "Your Immunizations Page - [Printable PDF Version Warning]";
				ImmunizationsPage.click_PrintPDFVersionButton(properties);
				Thread.sleep(properties.waitShort);
				//ImmunizationsPage.waitForDisabledElement(driver, ImmunizationsPage.getElement_ClosePDFModalButton());

				action = "Printable PDF Version Modal - [Click Download File Button]";
				if (ImmunizationsPage.verifyPresent_DownloadFileButton(driver, properties) != null) {
					ImmunizationsPage.click_DownloadFileButton(properties);
					test.pass(action);
				} else {
					test.fail(action);
				}
				
				action = "Verify YC PDF contains client name";
				try {
				Util.getTabFocus(driver, "Yellow Card PDF");
				} catch(Exception e) {
					test.fail("PDF window is not open");
				}
				action = "YC PDF - [Verify Client name on PDF]";
				String clientNameXpath = ".//span[contains(text(),'" + firstName +" " + lastName +"')]";
				if (driver.findElement(By.xpath(clientNameXpath)) != null) {
					driver.close();
					test.pass(action + " - verified");
				} else {
					driver.close();
					test.fail(action + " - not present");
				} 
				
				try {
					switchToWindow(driver, "Immunization Connect", properties);
					} catch(Exception e) {
						test.fail("ICON window is not open");
					}
				
			}
			
			action = "Your Immunizations Page - [Submit Immunizations]";
			if (ImmunizationsPage.verifyPresent_SubmitImmunizationsButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			//AK 22, Jun 2022
//			action = "Your Immunizations Page - [Quick Survey]";
//			if (ImmunizationsPage.verifyPresent_QuickSurveyButton(driver, properties) == null) {
//				test.fail(action + " - not present");
//			} else {
//				test.pass(action + " - verified");
//			}
//			
//			action = "Your Immunizations Page - [Return Home]";
//			if (ImmunizationsPage.verifyPresent_ReturnHomeButton(driver, properties) == null) {
//				test.fail(action + " - not present");
//			} else {
//				test.pass(action + " - verified");
//				
//				action = "Your Immunizations Page - [Return Home Modal]";
//				ImmunizationsPage.click_ReturnHomeButton(properties);
//				//Thread.sleep(Properties.waitShort);
//				//ImmunizationsPage.waitForDisabledElement(driver, ImmunizationsPage.getElement_ReturnHomeQuickSurveyButton());
//				
//				action = "Return Home Modal - [Quick Survey Button]";
//				if (ImmunizationsPage.verifyPresent_ReturnHomeQuickSurveyButton(driver, properties) == null) {
//					test.fail(action + " - not present");
//				} else {
//					test.pass(action + " - verified");
//				}
//				
//				action = "Return Home Modal - [Continue To Home Button]";
//				if (ImmunizationsPage.verifyPresent_ReturnHomeContinueButton(driver, properties) == null) {
//					test.fail(action + " - not present");
//				} else {
//					test.pass(action + " - verified");
//				}
//				
//				action = "Return Home Modal - [Close Button]";
//				if (ImmunizationsPage.verifyPresent_ReturnHomeCloseButton(driver, properties) == null) {
//					test.fail(action + " - not present");
//				} else {
//					test.pass(action + " - verified");
//					ImmunizationsPage.click_ReturnHomeCloseButton(properties);
//				}
//			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
		
	}
	
	public static void validateQuickSurveyLinks(WebDriver driver, Properties properties, ExtentTest test, String surveyLink) throws Exception {
		// TODO Auto-generated method stub
		String action = "";
		try {
			pageObjects.ICON.VerifyImmunizationsPage ImmunizationsPage=(pageObjects.ICON.VerifyImmunizationsPage)BasePage.getWebPage(pageObjects.ICON.VerifyImmunizationsPage.PAGE, driver);
			
			action = "Your Immunizations Page - [Return Home Button]";
			ImmunizationsPage.click_ReturnHomeButton(properties);
			test.pass(action + " - clicked");
			
			//ImmunizationsPage.waitForDisabledElement(driver, ImmunizationsPage.getElement_ReturnHomeQuickSurveyButton());
			action = "Your Immunizations Page - [Return Home Modal - Quick Survey Button]";
			ImmunizationsPage.click_ReturnHomeQuickSurveyButton(properties);
			test.pass(action + " - clicked");

			action = "Your Immunizations Page - [Quick Survey Webpage]";
			String currentUrl = driver.getCurrentUrl();
			if (appModules.BaseAction.waitForWindow(driver, surveyLink, properties)) {
				test.pass(action + " - switched");
			} else {
				test.fail(action + " - not switched");
			}
			
			appModules.BaseAction.closeSubWindow(driver);
			action = "ICON [Your Immunizations Page]";
			if (!appModules.BaseAction.waitForWindow(driver, currentUrl, properties)) {
				throw new Exception(action + "Error: cannot switch to URL [" + currentUrl + "]");
			}
			
			action = "Your Immunizations Page - [Return Home Modal - Close Button]";
			
			ImmunizationsPage.click_ReturnHomeCloseButton(properties);
			
			/*action = "Your Immunizations Page - [Quick Survey Button]";
			ImmunizationsPage.click_QuickSurveyButton();
			test.pass(action + " - clicked");
			
			action = "Your Immunizations Page - [Quick Survey Webpage]";
			if (appModules.BaseAction.waitForWindow(driver,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1))) {
				test.pass(action + " - switched");
			} else {
				test.fail(action + " - not switched");
			}
			
			appModules.BaseAction.closeSubWindow(driver);
			action = "ICON [Your Immunizations Page]";
			if (!appModules.BaseAction.waitForWindow(driver, currentUrl)) {
				throw new Exception(action + "Error: cannot switch to URL [" + currentUrl + "]");
			}*/
			
			//Escape Button instead?
			
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
		
	}
	
	public static void validateMOHLTCImmsLink(WebDriver driver, Properties properties, ExtentTest test, String dataRowNumber) throws Exception {
		
		String action = "";
		try {
			pageObjects.ICON.VerifyImmunizationsPage ImmunizationsPage=(pageObjects.ICON.VerifyImmunizationsPage)BasePage.getWebPage(pageObjects.ICON.VerifyImmunizationsPage.PAGE, driver);
			
			action = "Your Immunizations Page - [MOHLTC Imms Link]";
			ImmunizationsPage.click_MOHLTCImmsLink(properties);
			test.pass(action + " - clicked");

			action = "Your Immunizations Page - [MOHLTC Imms Webpage]";
			String currentUrl = driver.getCurrentUrl();
			
			// TODO Auto-generated method stub
			/*if (appModules.BaseAction.waitForWindow(driver,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2), properties)) {
				test.pass(action + " - switched");
			} else {
				test.fail(action + " - not switched");
			}*/
			
			appModules.BaseAction.closeSubWindow(driver);
			action = "ICON [Your Immunizations Page]";
			if (!appModules.BaseAction.waitForWindow(driver, currentUrl, properties)) {
				throw new Exception(action + "Error: cannot switch to URL [" + currentUrl + "]");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void verifyICONPatientInfo(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		
		String action = "";
		try {

			pageObjects.ICON.VerifyImmunizationsPage ImmunizationsPage=(pageObjects.ICON.VerifyImmunizationsPage)BasePage.getWebPage(pageObjects.ICON.VerifyImmunizationsPage.PAGE, driver);

			action = "Your Immunization Page - [First Name]";
			if (Client.FirstName.equalsIgnoreCase(ImmunizationsPage.getText_FirstNameLabel())) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - First Name [" + Client.FirstName + "] does not match with ICON");
			}
			
			action = "Your Immunization Page - [Last Name]";
			if (Client.LastName.equalsIgnoreCase(ImmunizationsPage.getText_LastNameLabel())) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - Last Name [" + Client.LastName + "] does not match with ICON");
			}

			if (!(Client.MiddleName == null)) {
				action = "Your Immunization Page - [Last Name]";
				if (Client.MiddleName.equalsIgnoreCase(ImmunizationsPage.getText_MiddleNameLabel())) {
					test.pass(action + " - verified");
				} else {
					test.fail(action + " - Middle Name [" + Client.MiddleName + "] does not match with ICON");
				}
			}
			
			action = "Your Immunization Page - [Sex]";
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

			if (gender.equals(ImmunizationsPage.getText_SexLabel())) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - Sex [" + Client.Sex_MFO + "] does not match with ICON: ");
			}
			
			action = "Your Immunization Page - [DOB]";
			Date excelDate = new SimpleDateFormat("yyyy-MM-dd").parse(Client.DOB_YYYYMMDD);
			DateFormat iconDateFormat = new SimpleDateFormat("yyyy-MMM-dd", Locale.ENGLISH);
			
			if (iconDateFormat.format(excelDate).equalsIgnoreCase(ImmunizationsPage.getText_DOBLabel())) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - DoB [" + Client.DOB_YYYYMMDD + "] does not match with ICON");
			}
			
			action = "Your Immunization Page - [HCN]";
			if (!(Client.HCN.equals(""))) {
				if (Client.HCN.equals(ImmunizationsPage.getText_HCNLabel().replaceAll("-", ""))) {
					test.pass(action + "- verified");
				} else {
					test.fail(action + " - HCN [" + Client.HCN + "] does not match with ICON");
				}
			}
			
			action = "Your Immunization Page - [OIID]";
			if (!(Client.OIID.equals(""))) {
				if (Client.OIID.equals(ImmunizationsPage.getText_OIIDLabel().replaceAll("-", ""))) {
					test.pass(action + " - verified");
				} else {
					test.fail(action + " - OIID [" + Client.OIID + "] does not match with ICON");
				}
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void mapICONImmsRecords(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		
		String action = "";
		try {

			pageObjects.ICON.VerifyImmunizationsPage ImmunizationsPage=(pageObjects.ICON.VerifyImmunizationsPage)BasePage.getWebPage(pageObjects.ICON.VerifyImmunizationsPage.PAGE, driver);
			
			action = "Your Immunizations Page [Map Immunizations]";
			String agentsListXPATH = ImmunizationsPage.getXPATH(ImmunizationsPage.getElement_AgentNameLabel(driver, properties));
			List<WebElement> immunizations = driver.findElements(By.xpath(agentsListXPATH));
			String date = "";
			String agent = "";
			
			for (int i = 0; i < immunizations.size(); i++) {

				String immsDateXPATH = ImmunizationsPage.getXPATH(ImmunizationsPage.getElement_ImmsDateLabel(driver, properties));
				immsDateXPATH = immsDateXPATH + "[" + Integer.toString(i + 1) + "]/div";
				
				if (driver.findElements(By.xpath(immsDateXPATH)).size() != 0) {
					 date = driver.findElement(By.xpath(immsDateXPATH)).getText();
				}
				
				String agentXPATH = ImmunizationsPage.getXPATH(ImmunizationsPage.getElement_AgentNameLabel(driver, properties));
				agentXPATH = agentXPATH + "[" + Integer.toString(i + 1) + "]";
				agent = driver.findElement(By.xpath(agentXPATH)).getText();
				
				if (agent != "" && date != "") {
					Immunization imm = new Immunization();
					imm.Date_YYYYMMDD = date;
					imm.ImmunizationBrand = agent;
					Client.Immunizations.add(imm);
					test.pass(action + " - added " + imm.ImmunizationBrand + " to Client class");
				} else {
					test.fail(action + " - Unable to retrieve agents administered from ICON");
					throw new Exception("Agent or Date has not been mapped");
				}
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void mapICONOverdueList(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		
		String action = "";
		try {

			pageObjects.ICON.VerifyImmunizationsPage ImmunizationsPage=(pageObjects.ICON.VerifyImmunizationsPage)BasePage.getWebPage(pageObjects.ICON.VerifyImmunizationsPage.PAGE, driver);
			
			action = "Your Immunization Page [Map Overdue List]";
			List<WebElement> overdueList = driver.findElements(
					By.xpath(ImmunizationsPage.getXPATH(ImmunizationsPage.getElement_OverdueList(driver, properties)) + "/li/strong"));
			
			for (WebElement disease : overdueList) {
				if (!disease.getText().equals("")) {
					Client.OverdueList.add(disease.getText().toLowerCase());
				} else {
					test.fail(action + " - Unable to get text for this agent");
				}
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void submitNewImmunizations(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try{
			pageObjects.ICON.VerifyImmunizationsPage ImmunizationsPage=(pageObjects.ICON.VerifyImmunizationsPage)BasePage.getWebPage(pageObjects.ICON.VerifyImmunizationsPage.PAGE, driver);
			pageObjects.ICON.PatientPage PatientPage=(pageObjects.ICON.PatientPage)BasePage.getWebPage(pageObjects.ICON.PatientPage.PAGE, driver);
			

			if (driver.getCurrentUrl().contains("/submission/patient")) {
				action = "New Patient Page - [Save and Proceed To Immunizations]";
				PatientPage.click_SaveAndProceedToImmunizationButton(properties);
				
			} else {
				action = "Your Immunizations Page - [Submit New Immunization]";
				ImmunizationsPage.click_SubmitImmunizationsButton(properties);
				
			}
			
			test.pass(action + " - clicked");
			
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void returnHome(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.ICON.VerifyImmunizationsPage ImmunizationsPage=(pageObjects.ICON.VerifyImmunizationsPage)BasePage.getWebPage(pageObjects.ICON.VerifyImmunizationsPage.PAGE, driver);
			pageObjects.ICON.WelcomePage WelcomePage=(pageObjects.ICON.WelcomePage)BasePage.getWebPage(pageObjects.ICON.WelcomePage.PAGE, driver);

			action = "Your Immunizations Page - [Return Home Button]";
			ImmunizationsPage.click_ReturnHomeButton(properties);
			test.pass(action + " - clicked");
			
			//ImmunizationsPage.waitForDisabledElement(driver, ImmunizationsPage.getElement_ReturnHomeQuickSurveyButton());
			if(ImmunizationsPage.verifyPresent_ReturnHomeContinueButton(driver, properties) != null){
			action = "Your Immunizations Page - [Return Home Modal - Return Home Continue Button]";
			ImmunizationsPage.click_ReturnHomeContinueButton(properties);
			test.pass(action + " - clicked");
			}
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			
			action = "WelcomePage - [GetStarted Button]";
			wait.until(ExpectedConditions.numberOfElementsToBe(By.xpath(".//*[@uib-modal-window='modal-window']"), 0));
			if(WelcomePage.verifyPresent_ViewOrSubmitImmsButton(driver, properties)==null){
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	
}
