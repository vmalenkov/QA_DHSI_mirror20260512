package appModules.CCM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
//import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;

import appModules.BaseAction;
import pageObjects.BasePage;
import pageObjects.BasePage.IdentifierType;
import utility.Properties;

//import utility.ExcelUtils;

public class ModulesAction extends BaseAction{
	
	public static void verifyHomeScreenDisplay(WebDriver driver, Properties properties, ExtentTest test) {
		String action = "";
		try {
			action = "Verrify home page loaded";
			pageObjects.CCM.Modules modules = (pageObjects.CCM.Modules)BasePage.getWebPage(pageObjects.CCM.Modules.PAGE, driver);
			if(modules.verifyPresent_ContactTracingLabel(driver, properties)!=null) {
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static void clickModulesButton(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		
		try{
			pageObjects.CCM.Modules modules = (pageObjects.CCM.Modules)BasePage.getWebPage(pageObjects.CCM.Modules.PAGE, driver);
			verifyHomeScreenDisplay(driver, properties, test);
			action = "Click Navigation Menu";
			if(modules.verifyPresent_ModulesButton(driver, properties)!=null) {
				modules.click_ModulesButton_JavascriptExecutor(driver, properties);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
			
		
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void LoadInvestigationsModule(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		
		try{
			pageObjects.CCM.Modules modules = (pageObjects.CCM.Modules)BasePage.getWebPage(pageObjects.CCM.Modules.PAGE, driver);
			verifyHomeScreenDisplay(driver, properties, test);
			clickModulesButton(driver, properties, test);
			action = "Click on Investigations";
			if(modules.verifyPresent_InvestigationsLabel(driver, properties)!=null) {
				  modules.click_InvestigationsLabel(properties);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void LoadClientsModule(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		
		try{
			pageObjects.CCM.Modules modules = (pageObjects.CCM.Modules)BasePage.getWebPage(pageObjects.CCM.Modules.PAGE, driver);
			verifyHomeScreenDisplay(driver, properties, test);
			clickModulesButton(driver, properties, test);
			action = "Click on Clients";
			if(modules.verifyPresent_ClientsLabel(driver, properties)!=null) {
				  //modules.click_ClientsLabel(properties);
				  modules.click_ClientsLabel_JavascriptExecutor(driver, properties);
				  Thread.sleep(properties.waitShort*2);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void LoadTasksModule(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		
		try{
			pageObjects.CCM.Modules modules = (pageObjects.CCM.Modules)BasePage.getWebPage(pageObjects.CCM.Modules.PAGE, driver);
			verifyHomeScreenDisplay(driver, properties, test);
			clickModulesButton(driver, properties, test);
			action = "Click on Tasks";
			if(modules.verifyPresent_TasksLabel(driver, properties)!=null) {
				  modules.click_TasksLabel(properties);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void LoadOutbreaksModule(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		
		try{
			pageObjects.CCM.Modules modules = (pageObjects.CCM.Modules)BasePage.getWebPage(pageObjects.CCM.Modules.PAGE, driver);
			verifyHomeScreenDisplay(driver, properties, test);
			clickModulesButton(driver, properties, test);
			action = "Click on Outbreaks";
			if(modules.verifyPresent_OutbreaksLabel(driver, properties)!=null) {
				  modules.click_OutbreaksLabel(properties);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void LoadExposuresModule(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		
		try{
			pageObjects.CCM.Modules modules = (pageObjects.CCM.Modules)BasePage.getWebPage(pageObjects.CCM.Modules.PAGE, driver);
			verifyHomeScreenDisplay(driver, properties, test);
			clickModulesButton(driver, properties, test);
			action = "Click on Exposures";
			if(modules.verifyPresent_ExposuresLabel(driver, properties)!=null) {
				  modules.click_ExposuresLabel(properties);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void LoadLocationsModule(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		
		try{
			pageObjects.CCM.Modules modules = (pageObjects.CCM.Modules)BasePage.getWebPage(pageObjects.CCM.Modules.PAGE, driver);
			verifyHomeScreenDisplay(driver, properties, test);
			clickModulesButton(driver, properties, test);
			action = "Click on Locations";
			if(modules.verifyPresent_LocationsLabel(driver, properties)!=null) {
				  modules.click_LocationsLabel(properties);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void LoadPHUStageTablesModule(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		
		try{
			pageObjects.CCM.Modules modules = (pageObjects.CCM.Modules)BasePage.getWebPage(pageObjects.CCM.Modules.PAGE, driver);
			verifyHomeScreenDisplay(driver, properties, test);
			clickModulesButton(driver, properties, test);
			action = "Click on Locations";
			if(modules.verifyPresent_PHUStageTablesLabel(driver, properties)!=null) {
				  modules.click_PHUStageTablesLabel(properties);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void LoadReportsModule(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		
		try{
			pageObjects.CCM.Modules modules = (pageObjects.CCM.Modules)BasePage.getWebPage(pageObjects.CCM.Modules.PAGE, driver);
			verifyHomeScreenDisplay(driver, properties, test);
			clickModulesButton(driver, properties, test);
			action = "Click on Reports";
			if(modules.verifyPresent_ReportsLabel(driver, properties)!=null) {
				  modules.click_ReportsLabel(properties);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void GlobalSearch(WebDriver driver,Properties properties, ExtentTest test, String searchString) throws Exception{
		String action = "";
		
		try{
			pageObjects.CCM.Modules modules = (pageObjects.CCM.Modules)BasePage.getWebPage(pageObjects.CCM.Modules.PAGE, driver);
			verifyHomeScreenDisplay(driver, properties, test);
			modules.click_SearchButton(properties);
			Thread.sleep(properties.waitShort);
			action = "Enter search text";
			if(modules.verifyPresent_GlobalSearchTextBox(driver, properties)!=null) {
				  modules.fill_GlobalSearchTextBox(searchString, 100);
				  Thread.sleep(properties.waitShort);
				  String searchResult = ".//span[@title='" + searchString + "']";
				  WebElement searchList = driver.findElement(By.xpath(searchResult));
				  Thread.sleep(properties.waitShort);
				  searchList.click();
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void closeAllTabs(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			pageObjects.CCM.Modules modules = (pageObjects.CCM.Modules)BasePage.getWebPage(pageObjects.CCM.Modules.PAGE, driver);
			action = "Close all tabs";
			String closeButton = ".//div[@data-aura-class='oneConsoleTabContainer']//button[contains(@title,'Close')]";
			List<WebElement> closeButtons = driver.findElements(By.xpath(closeButton));
			for(int i=0; i<closeButtons.size()-1; i++) {
				modules.click_CloseButton(properties);
				Thread.sleep(properties.waitShort*2);
			}
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
}
