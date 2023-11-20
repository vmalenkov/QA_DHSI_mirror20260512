package testCases.IPHIS;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import testCases.BaseTestCase;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class Client extends BaseTestCase{
	
	public String verify_Search_Page(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";	
		try{
			action = "Navigate To Client Search Page";							
			appModules.IPHIS.HomePageActions.navigateToClientSearchPage(driver, properties, test);
			test.pass(action + " - pass");
			
			action = "Search client page";
			appModules.IPHIS.ClientSrhPageActions.verify_searchClient_Page(driver, properties, test);
			test.pass(action + " - verified");
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;
	}
	
	public String search_Client(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass"; 

			action = "Search client by filling filter value: Last Name";	
			String searchedField = "Last Name";
			String searchVal = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1);
			searchClient_by_OneField(driver, properties, test, result, reportFolder, searchedField, searchVal);
			test.pass(action + " - input");

			action = "Search client results(found cient(s)";			
			appModules.IPHIS.ClientSrhResultPageActions.verify_ClientSearchResult_FoundClient(driver, properties, test);
			test.pass(action + " - validated");		
			Util.printLog(null, "Search client found record(s) by searching Last Name("+searchVal+")", 4, properties);

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;
	}
		
	public String create_Client(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			result = "Pass";
			
			action = "Navigate To Client Search Page";							
			appModules.IPHIS.HomePageActions.navigateToClientSearchPage(driver, properties, test);
			test.pass(action + " - pass");

			action = "Search client by filling filter value: Last Name";	
			String searchedField = "Last Name";
			String searchVal = "Fake client Name";
			searchClient_by_OneField(driver, properties, test, result, reportFolder, searchedField, searchVal);
			test.pass(action + " - input");

			action = "Search client results(NOT found cient)";			
			appModules.IPHIS.ClientSrhResultPageActions.verify_ClientSearchResult_NoClient(driver, properties, test);
			test.pass(action + " - verified");
			Util.printLog(null, "NO Client record found by searching Last Name("+searchVal+")", 4, properties);

			action = "Click Add Client button";			
			appModules.IPHIS.ClientSrhResultPageActions.addNewClient(driver, properties, test);
			test.pass(action + " - pass");

			action = "Add New client page";
			appModules.IPHIS.ClientCreatePageActions.verify_ClientCreate_Page(driver, properties, test);
			test.pass(action + " - verified");
			
			action = "Values of required fields in add New client page";
			appModules.IPHIS.ClientCreatePageActions.fillInValue_In_Client_Create(driver, properties, test,
															  ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1), //HCN
															  ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2), //FN
															  ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3), //LN
															  ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4), //DoB
															  ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5));//Gender
			test.pass(action + " - input");
			
			action = "Click Save button in add New client page";
			appModules.IPHIS.ClientCreatePageActions.addClient(driver, properties, test);
			test.pass(action + " - pass");
	
			action = "Navigate To Client Search Page";							
			appModules.IPHIS.HomePageActions.navigateToClientSearchPage(driver, properties, test);
			test.pass(action + " - pass");

			action = "Search client by filling filter value: HCN";	
			searchedField = "HCN";
			String HCN_val = properties.iPHIS_PC.getHN();
			searchVal = HCN_val;
			searchClient_by_OneField(driver, properties, test, result, reportFolder, searchedField, searchVal);
			test.pass(action + " - input");

			action = "Search client results(new cient was generated successfully)";			
			appModules.IPHIS.ClientSrhResultPageActions.verify_ClientSearchResult_FoundClient(driver, properties, test);
			test.pass(action + " - pass");		
			Util.printLog(null, "Client record found by searching HCN("+HCN_val+")", 4, properties);
				
			action = "Select 1st searched client ID";			
			appModules.IPHIS.ClientSrhResultPageActions.getClientID(driver, properties, test);
			test.pass(action + " - pass");
			
			action = "Select 1st searched client record";			
			appModules.IPHIS.ClientSrhResultPageActions.clickClient_Select(driver, properties, test);
			test.pass(action + " - pass");	
			
//			action = "Open client Detail page for 1st searched client record";			
//			appModules.IPHIS.ClientSrhResultPageActions.clickClient_Details(driver, properties, test);
//			test.pass(action + " - pass");		

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;
	}
	
	public String update_Client(WebDriver driver, Properties properties, ExtentTest test, String result, String reportFolder, String searchedField, String searchVal) throws IOException {
		String action = "";
		try {
			result = "Pass"; 
//			
//			action = "Search client by filter value: " + searchedField;
//			if(searchedField.equalsIgnoreCase("Last Name") )
//				appModules.IPHIS.ClientSrhPageActions.fillInValueInSearchFilter_LN(driver, properties, test, searchVal);
//			else if(searchedField.equalsIgnoreCase("HCN") )
//				appModules.IPHIS.ClientSrhPageActions.fillInValueInSearchFilter_HCN(driver, properties, test, searchVal);
//			test.pass(action + " - input");
//
//			if(properties.reportingLevel == 10) 
//			{//for demo purpose, to waiting 2 seconds
//				Thread.sleep(properties.waitShort*2);
//			}
//
//			action = "Start to client Search function";
//			appModules.IPHIS.ClientSrhPageActions.searchClient(driver, properties, test);
//			test.pass(action + " - pass");
//
//			if (test.getStatus() != Status.PASS) {
//				result = "Fail";
//			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;
	}

	private String searchClient_by_OneField(WebDriver driver, Properties properties, ExtentTest test, String result, String reportFolder, String searchedField, String searchVal) throws IOException {
		String action = "";
		try {
			result = "Pass"; 
			
			action = "Search client by filter value: " + searchedField;
			if(searchedField.equalsIgnoreCase("Last Name") )
				appModules.IPHIS.ClientSrhPageActions.fillInValueInSearchFilter_LN(driver, properties, test, searchVal);
			else if(searchedField.equalsIgnoreCase("HCN") )
				appModules.IPHIS.ClientSrhPageActions.fillInValueInSearchFilter_HCN(driver, properties, test, searchVal);
			test.pass(action + " - input");

			if(properties.reportingLevel == 10) 
			{//for demo purpose, to waiting 2 seconds
				Thread.sleep(properties.waitShort*2);
			}

			action = "Start to client Search function";
			appModules.IPHIS.ClientSrhPageActions.searchClient(driver, properties, test);
			test.pass(action + " - pass");

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;
	}
		
}
