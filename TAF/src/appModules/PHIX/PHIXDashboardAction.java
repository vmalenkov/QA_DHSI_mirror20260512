package appModules.PHIX;


import java.time.Duration;
import org.junit.Assert;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;

import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;


public class PHIXDashboardAction extends BaseAction{	

	public static void verifyPageLoaded(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{

			  pageObjects.PHIX.PHIXDashboardPage PHIXDashboardPage=(pageObjects.PHIX.PHIXDashboardPage)BasePage.getWebPage(pageObjects.PHIX.PHIXDashboardPage.PAGE, driver);
			  
			  action = "PHIX [Dashboard]";			  
			  Assert.assertTrue(PHIXDashboardPage.getText_HeaderTitleLabel().equalsIgnoreCase(PHIXDashboardPage.defaultvalue_HeaderTitleLabel()));				
			  test.pass(action + " - loaded");			  

		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void filterClientsGrid(WebDriver driver, Properties properties, ExtentTest test, String ICONReferenceNumber) throws Exception{
		String action = "";
		try{
			  pageObjects.PHIX.PHIXDashboardPage PHIXDashboardPage=(pageObjects.PHIX.PHIXDashboardPage)BasePage.getWebPage(pageObjects.PHIX.PHIXDashboardPage.PAGE, driver);

			  action = "PHIX [Dashboard - FilterSource]";	
			  //((JavascriptExecutor)driver).executeScript("arguments[0].setAttribute('value', '"+ICONReferenceNumber+"')",PHIXDashboardPage.getElement_GridFilterSourceTextBox(driver, properties));
			 // driver.findElement(By.xpath("//label[contains(text(),'ID')]")).
			  ((JavascriptExecutor)driver).executeScript("document.querySelector(\".ui-datatable-scrollable-header-box\").style.marginLeft = \"-96px\";");
			  Thread.sleep(properties.waitShort);
			  PHIXDashboardPage.clear_GridFilterSourceTextBox(properties);
			  PHIXDashboardPage.fill_GridFilterSourceTextBox(ICONReferenceNumber + Keys.RETURN, 0);
			  test.pass(action + " - filter entrered [" + ICONReferenceNumber + "]");
			  
			  WebElement clientGrid = PHIXDashboardPage.verifyPresent_ClientGridWebElement(driver, properties);
			  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
			  String clientRowsXPATH = PHIXDashboardPage.getXPATH(clientGrid) + "/tr";
			  //if(!(properties.environment).contains("QA")) {
				  Client.ICONReferenceNumber = Client.ICONReferenceNumber.substring(0, Math.min(Client.ICONReferenceNumber.length(), 17));
			  //}
			  
			  try {
				  wait.until(ExpectedConditions.numberOfElementsToBe(By.xpath(clientRowsXPATH + "/td/span/span[contains(text(), '" + Client.ICONReferenceNumber + "')]"),1));
				  test.pass(action + " - filtered");
				  driver.findElement(By.xpath(clientRowsXPATH + "/td/span/span[contains(text(), '" + Client.ICONReferenceNumber + "')]")).click();
				  test.pass(action + " - clicked");	
				  Thread.sleep(properties.waitLong);
			  } catch (Exception e) {
				  throw new RuntimeException("PHIX is unable to filter the grid data using the ICON Reference Number: [" + Client.ICONReferenceNumber + "]");
			  }

		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateFileUpload(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{

			  pageObjects.PHIX.PHIXDashboardPage PHIXDashboardPage=(pageObjects.PHIX.PHIXDashboardPage)BasePage.getWebPage(pageObjects.PHIX.PHIXDashboardPage.PAGE, driver);
			  
			  action = "PHIX [File Upload tab]";			  
			  PHIXDashboardPage.click_FileUploadButton_JavascriptExecutor(driver, properties);//.click_FileUploadButton();	
			  test.pass(action + " - navigated");			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
}
