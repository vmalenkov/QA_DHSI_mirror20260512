package appModules.ICON;

import java.text.DateFormatSymbols;
import java.time.Duration;
import java.util.List;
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

public class SubmitImmunizationPageAction extends BaseAction{	

	public static void validateSubmitImmunization(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try {
			pageObjects.ICON.SubmitImmunizationsPage SubmitImmunizationsPage=(pageObjects.ICON.SubmitImmunizationsPage)BasePage.getWebPage(pageObjects.ICON.SubmitImmunizationsPage.PAGE, driver);
	
			action = "Submit Immunization - [ReceivedLetterNoRadioButton]";
			if (SubmitImmunizationsPage.verifyPresent_ReceivedLetterNoRadioButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "Submit Immunization - [ReceivedLetterYesRadioButton]";
			if (SubmitImmunizationsPage.verifyPresent_ReceivedLetterYesRadioButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "Submit Immunization - [SaveAndProceedToDocumentsButton]";
			if (SubmitImmunizationsPage.verifyPresent_SaveAndProceedToDocumentsButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void enterImmEntryQuestions(WebDriver driver, Properties properties, ExtentTest test/*, Client client*/) throws Exception{
		String action = "";
		try{
			  pageObjects.ICON.ImmunizationsPage ImmunizationsPage=(pageObjects.ICON.ImmunizationsPage)BasePage.getWebPage(pageObjects.ICON.ImmunizationsPage.PAGE, driver);
			  
			  action = "ICON [ImmunizationsPage ReceivedLetter]";	
			  if(!Client.ReceivedLetter.equalsIgnoreCase("NA")) {
				  switch(Client.ReceivedLetter){
				  case "Yes":
					  ImmunizationsPage.select_ReceivedLetterYesRadioButton(properties);
					  break;
				  case "No":
					  ImmunizationsPage.select_ReceivedLetterNoRadioButton(properties);
					  break;
				  default:
					  throw new Exception("ReceivedLetter value is not implemented[" + Client.ReceivedLetter + "]");
					  					  
				  }
				  
				  test.pass(action + " - selected");
			  }
			  
			  action = "ICON [ImmunizationsPage IsOntario]";	
			  if(!Client.IsOntario.equalsIgnoreCase("NA")) {
				  switch(Client.IsOntario){
				  case "Yes":
					  if(ImmunizationsPage.verifyPresent_OntarioImmsYesRadioButton(driver, properties)!=null){
						  ImmunizationsPage.select_OntarioImmsYesRadioButton(properties);
					  }
					  break;
				  case "No":
					  if(ImmunizationsPage.verifyPresent_OntarioImmsNoRadioButton(driver, properties)!=null){
						  ImmunizationsPage.select_OntarioImmsNoRadioButton(properties);
					  }
					  break;
				  case "Unsure":
					  if(ImmunizationsPage.verifyPresent_OntarioImmsUnsureRadioButton(driver, properties)!=null){
						  ImmunizationsPage.select_OntarioImmsUnsureRadioButton(properties);
					  }
					  break;
				  default:
					  throw new Exception("IsOntario value is not implemented[" + Client.ReceivedLetter + "]");
					  					  
				  }
				  
				  test.pass(action + " - selected");
			  }
			  
			  action = "ICON [ImmunizationsPage IsOntario]";	
			  if(!Client.Format.equalsIgnoreCase("NA")) {
				  switch(Client.Format){
				  case "by Date / Yellow Card":
					  if(ImmunizationsPage.verifyPresent_GroupedByDateYellowCardRadioButton(driver, properties)!=null){
						  ImmunizationsPage.select_GroupedByDateYellowCardRadioButton(properties);
					  }
					  break;
				  case "by Immunization":
					  if(ImmunizationsPage.verifyPresent_GroupedByImmunizationRadioButton(driver, properties)!=null){
						  ImmunizationsPage.select_GroupedByImmunizationRadioButton(properties);
					  }
					  break;
				  default:
					  throw new Exception("Format value is not implemented[" + Client.Format + "]");
					  					  
				  }
				  
				  test.pass(action + " - selected");
			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void openImmEntryModal(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			  pageObjects.ICON.ImmunizationsPage ImmunizationsPage=(pageObjects.ICON.ImmunizationsPage)BasePage.getWebPage(pageObjects.ICON.ImmunizationsPage.PAGE, driver);
			  
			  action = "ICON [ImmunizationsPage AddDateImm Button]";	
			  ImmunizationsPage.click_AddDateImmButton_JavascriptExecutor(driver, properties);		  
			  test.pass(action + " - clicked");
		
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void enterImmunization(WebDriver driver, Properties properties, ExtentTest test, Immunization immunization) throws Exception{
		String action = "";
		try{
			
			  pageObjects.ICON.SubmitImmunizationsPage ImmunizationsPage=(pageObjects.ICON.SubmitImmunizationsPage)BasePage.getWebPage(pageObjects.ICON.SubmitImmunizationsPage.PAGE, driver);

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
				  executor.executeScript("arguments[0].click();", dataPicker.findElement(By.xpath(".//button[.='" + immunization.Date_YYYYMMDD.replaceAll("-", "").substring(0, 4) + "']")));
				  executor.executeScript("arguments[0].click();", dataPicker.findElement(By.xpath(".//button[.='" + (new DateFormatSymbols().getMonths()[Integer.parseInt(immunization.Date_YYYYMMDD.replaceAll("-", "").substring(4, 6))-1]) + "']")));
				  executor.executeScript("arguments[0].click();", dataPicker.findElement(By.xpath(".//button[.='" + immunization.Date_YYYYMMDD.replaceAll("-", "").substring(6, 8) + "']")));
				  
				  
				  if(ImmunizationsPage.verifyPresent_ImmunizationDateInputErrorLabel(driver, properties)!= null){
					throw new Exception(action + " Error: ImmunizationDate Input");  
				  }
				  test.pass(action + " - filled");				  
			  }
			  
			  action = "ICON [ImmunizationsPage IsDateApproximate]";	
			  if(!immunization.DateIsEstimated_YesNo.equalsIgnoreCase("NA")) {
				  switch(immunization.DateIsEstimated_YesNo){
				  case "Yes":
					  //ImmunizationsPage.select_IsDateApproximateCheckBox();
					  ImmunizationsPage.click_IsDateApproximateButton_JavascriptExecutor(driver, properties);
					  test.pass(action + " - selected");
					  break;
				  case "No":
					  //ImmunizationsPage.deSelect_IsDateApproximateCheckBox();
					  //test.pass(action + " - deselected");
					  break;
				  default:
					  throw new Exception("DateIsEstimated_YesNo value is not implemented[" + immunization.DateIsEstimated_YesNo + "]");
					  					  
				  }
				  
				  
			  }
			  
			  action = "ICON [ImmunizationsPage Immunization]";	
			  if(!immunization.ImmunizationBrand.equalsIgnoreCase("NA")) {
				  ImmunizationsPage.fill_ImmunizationTextBox(immunization.ImmunizationBrand, 0);
				  
				  //Need a wait for possible load time for Immunization dropdown.
				  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(properties.waitLong * 2));
				  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//*[@role='listbox']")));
				  
				  if(ImmunizationsPage.verifyPresent_ImmunizationInputErrorLabel(driver, properties)!= null){
					  test.error(action + " Error: ImmunizationInputError");
					  throw new Exception(action + " Error: ImmunizationInputError");
				  }
				  
				  WebElement dd = ImmunizationsPage.verifyPresent_ImmunizationsDropDown(driver, properties);
				  if(dd==null){
					  throw new Exception(action + " Error: Immunizations DropDown not found");
				  }
				  
				  List<WebElement> dd_ells = dd.findElements(By.xpath(".//li/a[.//div = '"+immunization.ImmunizationBrand+"']"));
				  if(dd_ells.size() == 0){
					  throw new Exception(action + " Error: Immunizations DropDown element not found");
				  }
				  
				  //dd_ells.get(0).click();
				  JavascriptExecutor executor = (JavascriptExecutor) driver;
				  executor.executeScript("arguments[0].click();window.focus();", dd_ells.get(0));
				  
				  test.pass(action + " - filled");
			  }
			  
			  action = "ICON [ImmunizationsPage ImmunizationSave Button]";	
			  ImmunizationsPage.click_ImmunizationSaveButton_JavascriptExecutor(driver, properties);
			  test.pass(action + " - clicked");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}finally{
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void saveAndProceedToDocuments(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			  pageObjects.ICON.ImmunizationsPage ImmunizationsPage=(pageObjects.ICON.ImmunizationsPage)BasePage.getWebPage(pageObjects.ICON.ImmunizationsPage.PAGE, driver);
			  
			  action = "ICON [DocumentsPage SaveAndProceedToDocuments Button]";
			  ImmunizationsPage.click_SaveAndProceedToDocumentsButton(properties);
//			  for(int i = 0; i<= numberOfRetries; i++){
//				  ImmunizationsPage.click_SaveAndProceedToDocumentsButton_JavascriptExecutor(driver);
//				  System.out.println(action + " - click_SaveAndProceedToDocumentsButton_JavascriptExecutor [#" + Integer.toString(i) + "]");
//				  if(ImmunizationsPage.verifyPresent_SaveAndProceedToDocumentsButton(driver, properties) == null) {
//					  test.pass(action + " - clicked");
//					  break;
//				  }
//			  }
			  //pageObjects.BasePage.clickButton(driver, propertiesImmunizationsPage.verifyPresent_SaveAndProceedToDocumentsButton(driver, properties), driver, test, numberOfRetries, action);
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}


}
