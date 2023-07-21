package appModules.Panorama;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class INVMassReqAction extends BaseAction{	

	public static void ValidatePage(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
		//	  pageObjects.Panorama.INV_CISearchPage INV_CISearchPage=PageFactory.initElements(driver, pageObjects.Panorama.INV_CISearchPage.class);
			  pageObjects.Panorama.INV_CISearchPage INV_CISearchPage=(pageObjects.Panorama.INV_CISearchPage)BasePage.getWebPage(pageObjects.Panorama.INV_CISearchPage.PAGE, driver);
			  Util.initResultSwitch(true);
			  
			  action = "INV_CISearchPage [PageTitle]";
			  if(INV_CISearchPage.verifyPresent_PageTitleLabel(driver, properties)!= null) {
				  if(INV_CISearchPage.verifyText_PageTitleLabel(INV_CISearchPage.defaultvalue_PageTitleLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + INV_CISearchPage.getText_PageTitleLabel() 
					  				+ "] doesn't match expected [" + INV_CISearchPage.defaultvalue_PageTitleLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  	
			  
			  action = "INV_CISearchPage [Level5RadioButton]";
			  if(INV_CISearchPage.verifyPresent_Level5RadioButton(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  
			  action = "INV_CISearchPage [Level6RadioButton]";
			  if(INV_CISearchPage.verifyPresent_Level6RadioButton(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_CISearchPage [CatalogueItemCodeTextBox]";
			  if(INV_CISearchPage.verifyPresent_CatalogueItemCodeTextBox(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_CISearchPage [CatalogueItemCodeTextBox]";
			  if(INV_CISearchPage.verifyPresent_ProductAlternateIdTextBox(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_CISearchPage [CatalogueItemCodeTextBox]";
			  if(INV_CISearchPage.verifyPresent_SubmitButton(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }

		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateMassReqSearch(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			  //pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
			  
			  
			  action = "Inventory [Mass Requisitions Search Navigate]";
			  INVPage.click_MassRequisitionsButton(properties);
			  //Thread.sleep(Properties.waitShort);			  

			  test.pass(action + " - clicked");			  
		  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static boolean SearchMassReqByID(WebDriver driver,Properties properties, ExtentTest test, String massreqid) throws Exception{
		String action = "";
		try{
		//	  pageObjects.Panorama.INV_MassReqSearchPage INV_MassReqSearchPage=PageFactory.initElements(driver, pageObjects.Panorama.INV_MassReqSearchPage.class);
			  pageObjects.Panorama.INV_MassReqSearchPage INV_MassReqSearchPage=(pageObjects.Panorama.INV_MassReqSearchPage)BasePage.getWebPage(pageObjects.Panorama.INV_MassReqSearchPage.PAGE, driver);
			  //TODO: Enter req id
			  if(!massreqid.isEmpty()) {
				  //TODO: Enter reqid
				  action = "Mass Requisitions Search [Enter Requisition ID]";
				  //INV_MassReqSearchPage.click_SearchButton();
				  INV_MassReqSearchPage.fill_RequisitionIdTextBox(massreqid, properties.waitShort);
				  Thread.sleep(properties.waitShort);
				  if(INV_MassReqSearchPage.getText_RequisitionIdTextBox().equalsIgnoreCase(massreqid)) {
					  test.info(action + " - entered requisition id [" + massreqid + "]");	
				  }
				  else {
					  test.info(action + " - expected [" +massreqid + "] doesn't match actual [" +INV_MassReqSearchPage.getText_RequisitionIdTextBox() + "]");
					  return false;
				  }
			  }
			  
			  return INVMassReqAction.SearchMassReq(driver, properties, test, massreqid);				 
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static boolean SearchMassReqByStatus(WebDriver driver,Properties properties, ExtentTest test, String status) throws Exception{
		String action = "";
		try{
			  pageObjects.Panorama.INV_MassReqSearchPage INV_MassReqSearchPage=(pageObjects.Panorama.INV_MassReqSearchPage)BasePage.getWebPage(pageObjects.Panorama.INV_MassReqSearchPage.PAGE, driver);
			  
			  if(!status.isEmpty()) {
				  //TODO: Enter reqid
				  action = "Mass Requisitions Search [Enter Requisition Status]";
				  //INV_MassReqSearchPage.click_SearchButton();
				  INV_MassReqSearchPage.select_MassRequisitionStatusDropDown(status, properties);
				  Thread.sleep(properties.waitShort);
				  if(INV_MassReqSearchPage.getSelectedText_MassRequisitionStatusDropDown().equalsIgnoreCase(status)) {
					  test.pass(action + " - selected requisition status [" + status + "]");	
				  }
				  else {
					  test.fail(action + " - expected [" +status + "] doesn't match actual [" +INV_MassReqSearchPage.getSelectedText_MassRequisitionStatusDropDown() + "]");
					  return false;
				  }
			  }
			  
			  return INVMassReqAction.SearchMassReq(driver, properties, test, "");			 
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}	

	public static boolean SearchMassReq(WebDriver driver,Properties properties, ExtentTest test, String value) throws Exception{
		String action = "";
		try{
			  pageObjects.Panorama.INV_MassReqSearchPage INV_MassReqSearchPage=(pageObjects.Panorama.INV_MassReqSearchPage)BasePage.getWebPage(pageObjects.Panorama.INV_MassReqSearchPage.PAGE, driver);
			  
			  action = "Mass Requisitions Search [Search]";
			  INV_MassReqSearchPage.click_SearchButton(properties);
			  //Thread.sleep(Properties.waitShort);
			  test.pass(action + " - clicked");	
			  
			  
			  action = "Mass Requisitions Search [Search Results]";
			  String pattern = "Your search criteria returned \\(1\\).*";
			  if(value.isEmpty()) {
				  pattern = "Your search criteria returned \\([1-9][0-9]*\\).*";				  
			  }
			  
			  if (INV_MassReqSearchPage.getText_errorMsgsLabel().matches(pattern)) {
				  test.info(action + " - verified");
			  }else {
				  test.info(action + " - expected message [" +pattern + "] doesn't match actual [" +INV_MassReqSearchPage.getText_errorMsgsLabel() + "]");
				  return false;
			  }
			 
			  return true;
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}		
	
	public static void NavigateMassReqMaintain(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
		//	  pageObjects.Panorama.INV_MassReqSearchPage INV_MassReqSearchPage=PageFactory.initElements(driver, pageObjects.Panorama.INV_MassReqSearchPage.class);
			  pageObjects.Panorama.INV_MassReqSearchPage INV_MassReqSearchPage=(pageObjects.Panorama.INV_MassReqSearchPage)BasePage.getWebPage(pageObjects.Panorama.INV_MassReqSearchPage.PAGE, driver);
			  action = "Inventory [Mass Requisitions Maintain Navigate]";
			  INV_MassReqSearchPage.click_MassReqCreateButton(properties);
			  //Thread.sleep(Properties.waitShort);			  

			  test.pass(action + " - clicked");			  
		  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void ValidateMaintainMassRequisitionPage(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
		//	  pageObjects.Panorama.INV_MaintainMassReqPg INV_MaintainMassReqPg=PageFactory.initElements(driver, pageObjects.Panorama.INV_MaintainMassReqPg.class);
			  pageObjects.Panorama.INV_MaintainMassReqPg INV_MaintainMassReqPg=(pageObjects.Panorama.INV_MaintainMassReqPg)BasePage.getWebPage(pageObjects.Panorama.INV_MaintainMassReqPg.PAGE, driver);
			  action = "INV_MaintainMassReqPg [MaintainMassRequisition Label]";
			  if(INV_MaintainMassReqPg.verifyPresent_MaintainMassRequisitionLabel(driver, properties)!= null) {
				  if(INV_MaintainMassReqPg.verifyText_MaintainMassRequisitionLabel(INV_MaintainMassReqPg.defaultvalue_MaintainMassRequisitionLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + INV_MaintainMassReqPg.getText_MaintainMassRequisitionLabel() 
					  				+ "] doesn't match expected [" + INV_MaintainMassReqPg.defaultvalue_MaintainMassRequisitionLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  	
			  
			  action = "INV_MaintainMassReqPg [ReplenishmentHP TextBox]";
			  if(INV_MaintainMassReqPg.verifyPresent_ReplenishmentHPTextBox(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  
			  action = "INV_MaintainMassReqPg [ReplenishmentHP SearchLink]";
			  if(INV_MaintainMassReqPg.verifyPresent_ReplenishmentHPSearchLink(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_MaintainMassReqPg [RequisitionUpdateTable Label]";
			  if(INV_MaintainMassReqPg.verifyPresent_RequisitionUpdateTableLabel(driver, properties)!= null) {
				  if(INV_MaintainMassReqPg.verifyText_RequisitionUpdateTableLabel(INV_MaintainMassReqPg.defaultvalue_RequisitionUpdateTableLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Tytle [" + INV_MaintainMassReqPg.getText_RequisitionUpdateTableLabel() 
					  				+ "] doesn't match expected [" + INV_MaintainMassReqPg.defaultvalue_RequisitionUpdateTableLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_MaintainMassReqPg [AddCatalogueItem Button]";
			  if(INV_MaintainMassReqPg.verifyPresent_AddCatalogueItemButton(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_MaintainMassReqPg [RequisitionSummaryTable Label]";
			  if(INV_MaintainMassReqPg.verifyPresent_RequisitionSummaryTableLabel(driver, properties)!= null) {
				  if(INV_MaintainMassReqPg.verifyText_RequisitionSummaryTableLabel(INV_MaintainMassReqPg.defaultvalue_RequisitionSummaryTableLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Tytle [" + INV_MaintainMassReqPg.getText_RequisitionSummaryTableLabel()
					  				+ "] doesn't match expected [" + INV_MaintainMassReqPg.defaultvalue_RequisitionSummaryTableLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_MaintainMassReqPg [AddHP Button]";
			  if(INV_MaintainMassReqPg.verifyPresent_AddHPButton(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_MaintainMassReqPg [ReqSave Button]";
			  if(INV_MaintainMassReqPg.verifyPresent_ReqSaveButton(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "INV_MaintainMassReqPg [ReqCancel Button]";
			  if(INV_MaintainMassReqPg.verifyPresent_ReqCancelButton(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }

		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
}
