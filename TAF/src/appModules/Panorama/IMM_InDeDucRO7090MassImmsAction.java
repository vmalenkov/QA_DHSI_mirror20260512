package appModules.Panorama;

import org.openqa.selenium.ElementNotVisibleException;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class IMM_InDeDucRO7090MassImmsAction extends BaseAction{	

	public static void InDeDucRO7090Action(WebDriver driver,Properties properties, ExtentTest test, ExcelUtils ExcelUtils, String dataRowNumber) throws Exception{
		String action = "";
		boolean isPass = true;
		String massImmsID = ExcelUtils.getCellData(Integer.parseInt("43") - 1, 1);
		pageObjects.Panorama.IMM_MassImms massImms=(pageObjects.Panorama.IMM_MassImms)BasePage.getWebPage(pageObjects.Panorama.IMM_MassImms.PAGE, driver);
		pageObjects.Panorama.IMM_Reports reports=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
		try{
			  //pageObjects.Panorama.IMM_Immunizations immunizations=(pageObjects.Panorama.IMM_Immunizations)BasePage.getWebPage(pageObjects.Panorama.IMM_Immunizations.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
			  			  
			  if(massImms.verifyPresent_WorkSheetLabel(driver, properties) == null)
			  {
				  action = "Navigate to Mass Immunization event Page";
				  //For new UI use below code
				  try {
					  iMMPage.click_MassImmunizationEventsLink(properties);
				  } catch (ElementNotVisibleException e1)
				  {
					  iMMPage.click_ImmunizationsLink(properties);
					  Thread.sleep(properties.waitShort);
					  iMMPage.click_MassImmunizationEventsLink(properties);
				  }
				  
				  
				  action = "Enter Event ID and search";
				  if(massImms.verifyPresent_EventIDTextBox(driver, properties)!= null) {
					  massImms.fill_EventIDTextBox(massImmsID, 100);
					  Thread.sleep(properties.waitShort);
					  massImms.click_SearchEventButton_JavascriptExecutor(driver, properties);
					  test.pass(action + " - Search clicked");
				 }else {
				  test.fail(action + " - not present");
			     }
				  
				  Thread.sleep(properties.waitShort);
				  action = "Select Event and click Worksheet button";
				  if(massImms.verifyPresent_SelectEventRadioButton(driver, properties)!= null) {
					  massImms.getElement_SelectEventRadioButton(driver, properties).click();
					  Thread.sleep(properties.waitLong);
					  massImms.click_WorkSheetButton_JavascriptExecutor(driver, properties);
					  test.pass(action + " - Worksheet button clicked");
				 }else {
				  test.fail(action + " - not present");
			     }
				  
				  Thread.sleep(properties.waitShort); 
			  }
			  String request = "/phsdsm/ImmsWeb/pages/massimms/worksheet/worksheet.xhtml";
			  //Thread.sleep(properties.waitShort);
			  appModules.Panorama.IMM_InDeDucRO7090Action.InDeDucRO7090Action(driver, properties, test, ExcelUtils, massImmsID, request, 
					                                                                                 (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
                                                                                                     (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
                                                                                                     (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)),
                                                                                                     (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)),
                                                                                                     (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5)));
			  
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			try
			{
			if(massImms.verifyPresent_CloseRecordImmButton(driver, properties)!= null)
				massImms.click_CloseRecordImmButton(properties);
			}
			catch(ElementNotVisibleException e1) {}
			try
			{
			if(massImms.verifyPresent_CloseRecordConsentButton(driver, properties)!= null)
				massImms.click_CloseRecordConsentButton(properties);
			}
			catch(ElementNotVisibleException e2) {}
			throw e;
		}
	}
	
}
