package appModules.ICON;

import java.text.DateFormatSymbols;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;

import ae.common.data.Client;
import ae.common.data.DiseaseMap;
import ae.common.data.Immunization;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class ImmunizationsPageAction extends BaseAction{	
	

	public static void validateImmunizationsPage(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, ExtentTest test) throws Exception {
		String action = "";
		try {

			pageObjects.ICON.VerifyImmunizationsPage ImmunizationsPage=(pageObjects.ICON.VerifyImmunizationsPage)BasePage.getWebPage(pageObjects.ICON.VerifyImmunizationsPage.PAGE, driver);

			action = "Your Immunizations Page - [FirstName]";
			if (ImmunizationsPage.verifyPresent_FirstNameLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "Your Immunizations Page - [MiddleName]";
			if (ImmunizationsPage.verifyPresent_MiddleNameLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "Your Immunizations Page - [LastName]";
			if (ImmunizationsPage.verifyPresent_FirstNameLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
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
			
			for (int i = 0; i < showInfoButtons.size(); i++) {
				showInfoButtons.get(i).click();
				String agentXPATH = ImmunizationsPage.getXPATH(ImmunizationsPage.getElement_AgentNameLabel(driver, properties));
				agentXPATH = agentXPATH + "[" + Integer.toString(i + 1) + "]";
				if ((driver.findElements(By.xpath(agentXPATH))).size() < 1) {
					test.fail(action + " - unable to show additional info from 'Show Info'");
					break;
				} else {
					test.pass(action + " - additional info showed for " + Integer.toString(i) + "th row");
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
				ImmunizationsPage.waitForDisabledElement(driver, ImmunizationsPage.getElement_ClosePDFModalButton(driver, properties), properties);
				
				action = "Printable PDF Version Modal - [Close Button]";
				if (ImmunizationsPage.verifyPresent_ClosePDFModalButton(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					test.pass(action + " - verified");
				}
				
				action = "Printable PDF Version Modal - [Download File Button]";
				if (ImmunizationsPage.verifyPresent_DownloadFileButton(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					test.pass(action + " - verified");
				}
				
			}
			
			action = "Your Immunizations Page - [Submit Immunizations]";
			if (ImmunizationsPage.verifyPresent_SubmitImmunizationsButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "Your Immunizations Page - [Quick Survey]";
			if (ImmunizationsPage.verifyPresent_QuickSurveyButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "Your Immunizations Page - [Return Home]";
			if (ImmunizationsPage.verifyPresent_ReturnHomeButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
				
				action = "Your Immunizations Page - [Return Home Modal]";
				ImmunizationsPage.click_PrintPDFVersionButton(properties);
				ImmunizationsPage.waitForDisabledElement(driver, ImmunizationsPage.getElement_ClosePDFModalButton(driver, properties), properties);
				
				action = "Return Home Modal - [Quick Survey Button]";
				if (ImmunizationsPage.verifyPresent_ReturnHomeQuickSurveyButton(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					test.pass(action + " - verified");
				}
				
				action = "Return Home Modal - [Continue To Home Button]";
				if (ImmunizationsPage.verifyPresent_ReturnHomeContinueButton(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					test.pass(action + " - verified");
				}
				
				action = "Return Home Modal - [Close Button]";
				if (ImmunizationsPage.verifyPresent_ReturnHomeCloseButton(driver, properties) == null) {
					test.fail(action + " - not present");
				} else {
					test.pass(action + " - verified");
					ImmunizationsPage.click_ReturnHomeCloseButton(properties);
				}
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
		
	}
	
	public static void validateQuickSurveyLinks(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, ExtentTest test, String surveyURL) throws Exception {
		// TODO Auto-generated method stub
		String action = "";
		try {
			pageObjects.ICON.VerifyImmunizationsPage ImmunizationsPage=(pageObjects.ICON.VerifyImmunizationsPage)BasePage.getWebPage(pageObjects.ICON.VerifyImmunizationsPage.PAGE, driver);
			
			action = "Your Immunizations Page - [Return Home Button]";
			ImmunizationsPage.click_ReturnHomeButton(properties);
			test.pass(action + " - clicked");
			
			//ImmunizationsPage.waitForDisabledElement(driver, ImmunizationsPage.getElement_ReturnHomeQuickSurveyButton(driver, properties));
			action = "Your Immunizations Page - [Return Home Modal - Quick Survey Button]";
			ImmunizationsPage.click_ReturnHomeQuickSurveyButton(properties);
			test.pass(action + " - clicked");

			action = "Your Immunizations Page - [Quick Survey Webpage]";
			String currentUrl = driver.getCurrentUrl();
			if (appModules.BaseAction.waitForWindow(driver, surveyURL, properties)) {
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
			test.pass(action + " - clicked");
			
			
			//Possibly need to wait for modal-body to close?
			action = "Your Immunizations Page - [Quick Survey Button]";
			ImmunizationsPage.click_QuickSurveyButton(properties);
			test.pass(action + " - clicked");
			
			action = "Return Home [Quick Survey Webpage]";
			if (appModules.BaseAction.waitForWindow(driver, surveyURL, properties)) {
				test.pass(action + " - switched");
			} else {
				test.fail(action + " - not switched");
			}
			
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
	
	public static void validateMOHLTCImmsLink(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, ExtentTest test, String dataRowNumber) throws Exception {
		// TODO Auto-generated method stub
		String action = "";
		try {
			pageObjects.ICON.VerifyImmunizationsPage ImmunizationsPage=(pageObjects.ICON.VerifyImmunizationsPage)BasePage.getWebPage(pageObjects.ICON.VerifyImmunizationsPage.PAGE, driver);
			
			action = "Your Immunizations Page - [MOHLTC Imms Link]";
			ImmunizationsPage.click_MOHLTCImmsLink(properties);
			test.pass(action + " - clicked");

			action = "Your Immunizations Page - [MOHLTC Imms Webpage]";
			String currentUrl = driver.getCurrentUrl();
			if (appModules.BaseAction.waitForWindow(driver,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2), properties)) {
				test.pass(action + " - switched");
			} else {
				test.fail(action + " - not switched");
			}
			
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
	
	public static void mapICONPatientInfo(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, ExtentTest test) throws Exception {
		
		String action = "";
		try {

			pageObjects.ICON.VerifyImmunizationsPage ImmunizationsPage=(pageObjects.ICON.VerifyImmunizationsPage)BasePage.getWebPage(pageObjects.ICON.VerifyImmunizationsPage.PAGE, driver);

			action = "Your Immunization Page [Map Client Demographics]";
			if (!ImmunizationsPage.getText_FirstNameLabel().equals("")) {
				Client.FirstName = ImmunizationsPage.getText_FirstNameLabel();
				test.pass(action + " - Mapped First Name to Client class");
			} else {
				test.fail(action + " - No First Name found on ICON Webpage");
			}
			
			if (!ImmunizationsPage.getText_MiddleNameLabel().equals("")) {
				Client.MiddleName = ImmunizationsPage.getText_MiddleNameLabel();
				test.pass(action + " - Mapped Middle Name to Client class");
			} else {
				test.fail(action + " - No Middle Name found on ICON Webpage");
			}
			
			if (!ImmunizationsPage.getText_LastNameLabel().equals("")) {
				Client.LastName = ImmunizationsPage.getText_LastNameLabel();
				test.pass(action + " - Mapped Last Name to Client class");
			} else {
				test.fail(action + " - No Last Name found on ICON Webpage");
			}
			
			if (!ImmunizationsPage.getText_DOBLabel().equals("")) {
				Client.DOB_YYYYMMDD = ImmunizationsPage.getText_DOBLabel();
				test.pass(action + " - Mapped DoB to Client class");
			} else {
				test.fail(action + " - No DoB found on ICON Webpage");
			}
			
			//Only for OIID as HCN Workflow already provides the following demographics
			if (!Client.OIID.equals(null)) {
				
				if (!ImmunizationsPage.getText_SexLabel().equals("")) {
					switch (ImmunizationsPage.getText_SexLabel()) {
						case "Male":
							Client.Sex_MFO = "M";
							break;
						case "Female":
							Client.Sex_MFO = "F";
							break;
						case "Other":
							Client.Sex_MFO = "O";
							break;
					}
					test.pass(action + " - Mapped Sex to Client class");
				} else {
					test.fail(action + " - No Sex found on ICON webpage");
				}

				if (!ImmunizationsPage.getText_OIIDLabel().equals("")) {
					Client.OIID = ImmunizationsPage.getText_OIIDLabel().replaceAll("-", "");
					test.pass(action + " - Mapped OIID to Client class");
				} else {
					test.fail(action + " - No OIID found on ICON Webpage");
				}

			} else {
				if (!ImmunizationsPage.getText_OIIDLabel().equals("")) {
					Client.OIID = ImmunizationsPage.getText_OIIDLabel().replaceAll("-", "");
					test.pass(action + " - Mapped OIID to Client class");
				} else {
					test.fail(action + " - No OIID found on ICON webpage");
				}
			}


		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void mapICONImmsRecords(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, ExtentTest test) throws Exception {
		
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
					test.pass(action + " - added " + imm.ImmunizationBrand + "to Client class");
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
	
	public static void mapICONOverdueList(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, ExtentTest test) throws Exception {
		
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
	
	//public static void enterImmEntryQuestions(WebDriver driver,ExtentTest test/*, Client client*/) throws Exception{


	
	public static void enterImmunization(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, ExtentTest test, Immunization immunization) throws Exception{

		String action = "";
		try{
			
			  pageObjects.ICON.ImmunizationsPage ImmunizationsPage=PageFactory.initElements(driver, pageObjects.ICON.ImmunizationsPage.class);
			  
			  driver.manage().timeouts().implicitlyWait(properties.waitShort, TimeUnit.MILLISECONDS);
			  action = "ICON [ImmunizationsPage ImmunizationDate]";	
			  if(!immunization.Date_YYYYMMDD.equalsIgnoreCase("NA")) {
				  //ImmunizationsPage.fill_ImmunizationDateTextBox(immunization.Date_YYYYMMDD,10000);
				  if(ImmunizationsPage.verifyPresent_DatePickerButton(driver, properties)==null){
					  throw new Exception(action + " Error: DatePicker Button not found"); 
				  }
				  ImmunizationsPage.click_DatePickerButton_JavascriptExecutor(driver, properties);
				  
				  //ImmunizationsPage.click_DatePickerTodayButton_JavascriptExecutor(driver);				  
				  WebElement dataPicker = ImmunizationsPage.verifyPresent_DatePickerWebElement(driver, properties);
				  
				  JavascriptExecutor executor = (JavascriptExecutor) driver;
				  executor.executeScript("arguments[0].click(driver, properties);", dataPicker.findElement(By.xpath(".//button[.='" + immunization.Date_YYYYMMDD.substring(0, 4) + "']")));
				  executor.executeScript("arguments[0].click(driver, properties);", dataPicker.findElement(By.xpath(".//button[.='" + (new DateFormatSymbols().getMonths()[Integer.parseInt(immunization.Date_YYYYMMDD.substring(4, 6))-1]) + "']")));
				  executor.executeScript("arguments[0].click(driver, properties);", dataPicker.findElement(By.xpath(".//button[.='" + immunization.Date_YYYYMMDD.substring(6, 8) + "']")));
				  
				  
				  if(ImmunizationsPage.verifyPresent_ImmunizationDateInputErrorLabel(driver, properties)!= null){
					throw new Exception(action + " Error: ImmunizationDate Input");  
				  }
				  test.pass(action + " - filled");				  
			  }
			  
			  action = "ICON [ImmunizationsPage IsDateApproximate]";	
			  if(!immunization.DateIsEstimated_YesNo.equalsIgnoreCase("NA")) {
				  switch(immunization.DateIsEstimated_YesNo){
				  case "Yes":
					  //ImmunizationsPage.select_IsDateApproximateCheckBox(driver, properties);
					  ImmunizationsPage.click_IsDateApproximateButton_JavascriptExecutor(driver, properties);
					  test.pass(action + " - selected");
					  break;
				  case "No":
					  //ImmunizationsPage.deSelect_IsDateApproximateCheckBox(driver, properties);
					  //test.pass(action + " - deselected");
					  break;
				  default:
					  throw new Exception("DateIsEstimated_YesNo value is not implemented[" + immunization.DateIsEstimated_YesNo + "]");
					  					  
				  }
				  
				  
			  }
			  
			  action = "ICON [ImmunizationsPage Immunization]";	
			  if(!immunization.ImmunizationBrand.equalsIgnoreCase("NA")) {
				  ImmunizationsPage.fill_ImmunizationTextBox(immunization.ImmunizationBrand,3000);
				  
				  if(ImmunizationsPage.verifyPresent_ImmunizationInputErrorLabel(driver, properties)!= null){
					  test.error(action + " Error: ImmunizationInputError");
					  throw new Exception(action + " Error: ImmunizationInputError");
				  }
				  driver.manage().timeouts().implicitlyWait(properties.waitImplicit*10, TimeUnit.MILLISECONDS);
				  WebElement dd = ImmunizationsPage.verifyPresent_ImmunizationsDropDown(driver, properties);
				  
				  if(dd==null){
					  throw new Exception(action + " Error: Immunizations DropDown not found");
				  }
				  
				  List<WebElement> dd_ells = dd.findElements(By.xpath(".//li/a[.//div = '"+immunization.ImmunizationBrand+"']"));
				  if(dd_ells.size() == 0){
					  throw new Exception(action + " Error: Immunizations DropDown element not found");
				  }
				  
				  //dd_ells.get(0).click(driver, properties);
				  JavascriptExecutor executor = (JavascriptExecutor) driver;
				  executor.executeScript("arguments[0].click(driver, properties);window.focus(driver, properties);", dd_ells.get(0));
				  
				  test.pass(action + " - filled");
			  }
			  
			  action = "ICON [ImmunizationsPage ImmunizationSave Button]";	
			  ImmunizationsPage.click_ImmunizationSaveButton_JavascriptExecutor(driver, properties);
			  test.pass(action + " - clicked");
			  driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
			  
			  action = "ICON [ImmunizationsPage Immunization Entry]";
			  if (ImmunizationsPage.verifyPresent_ImmunizationInputModalDialogWebElement(driver, properties)!=null){
				  Thread.sleep(1000);
			  }
			  if (ImmunizationsPage.verifyPresent_ImmunizationInputModalDialogWebElement(driver, properties)==null){
				  test.pass(action + " - added");
			  }else{
				  throw new Exception(action + " - Error");
			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}finally{
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void saveAndProceedToDocuments(WebDriver driver,Properties properties, ExtentTest test, int numberOfRetries) throws Exception{
		String action = "";
		try{
			  pageObjects.ICON.ImmunizationsPage ImmunizationsPage=PageFactory.initElements(driver, pageObjects.ICON.ImmunizationsPage.class);
			  
			  action = "ICON [DocumentsPage SaveAndProceedToDocuments Button]";			  
//			  for(int i = 0; i<= numberOfRetries; i++){
//				  ImmunizationsPage.click_SaveAndProceedToDocumentsButton_JavascriptExecutor(driver);
//				  System.out.println(action + " - click_SaveAndProceedToDocumentsButton_JavascriptExecutor [#" + Integer.toString(i) + "]");
//				  if(ImmunizationsPage.verifyPresent_SaveAndProceedToDocumentsButton(driver, properties) == null) {
//					  test.pass(action + " - clicked");
//					  break;
//				  }
//			  }
			  pageObjects.BasePage.clickButton(ImmunizationsPage.verifyPresent_SaveAndProceedToDocumentsButton(driver, properties), driver, test, numberOfRetries, action, properties);
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
}
