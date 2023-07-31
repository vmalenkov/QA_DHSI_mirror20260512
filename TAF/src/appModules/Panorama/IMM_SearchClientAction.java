package appModules.Panorama;

import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import pageObjects.Panorama.IMMPage;
import utility.Properties;
import utility.Util;

public class IMM_SearchClientAction extends BaseAction{	


	public static void VerifyClientSearchPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception{

		String action = "";
		boolean isPass = true;
		
		try{
			  pageObjects.Panorama.IMM_ClientSearchPage clientSearchPage=(pageObjects.Panorama.IMM_ClientSearchPage)BasePage.getWebPage(pageObjects.Panorama.IMM_ClientSearchPage.PAGE, driver);
			  
			  Util.initResultSwitch(true);
			  
			  action = "Search Client Page [PageTitle]";
			  if(clientSearchPage.verifyPresent_SearchClientLabel(driver, properties)!= null) {
				  if(clientSearchPage.verifyText_SearchClientLabel(clientSearchPage.defaultvalue_SearchClientLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + clientSearchPage.getText_SearchClientLabel() 
					  				+ "] doesn't match expected [" + clientSearchPage.defaultvalue_SearchClientLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  	
			  action = "Search Client Page [Search button]";
			  if(clientSearchPage.verifyPresent_SearchButton(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Search Client Page [Reset button]";
			  if(clientSearchPage.verifyPresent_ResetButton(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Search Client Page [Client Number text box]";
			  if(clientSearchPage.verifyPresent_ClientNumberTextBox(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Search Client Page [Client Number Type DropDown]";

			  if(clientSearchPage.verifyPresent_ClientNumberTypeLabel(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Search Client Page [Gender Drop Down]";
			  if(clientSearchPage.verifyPresent_GenderDropDown(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Search Client Page [Last Name Text Box]";
			  if(clientSearchPage.verifyPresent_LastNameTextBox(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Search Client Page [First Name Text Box]";
			  if(clientSearchPage.verifyPresent_FirstNameTextBox(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Search Client Page [Middle Name Text Box]";
			  if(clientSearchPage.verifyPresent_MiddleNameTextBox(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SearchSetInContext(WebDriver driver,Properties properties, ExtentTest test,String gender,String lastName,String DOBFrom,String DOBTo,String org) throws Exception{
		String action = "";
		boolean isPass = true;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		try{
			  pageObjects.Panorama.IMM_ClientSearchPage clientSearchPage1=(pageObjects.Panorama.IMM_ClientSearchPage)BasePage.getWebPage(pageObjects.Panorama.IMM_ClientSearchPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  
			  Util.initResultSwitch(true);
			  
			  action = "Navigate to Search Client Page";
			  if(iMMPage.verifyPresent_SearchClientLink(driver, properties)!= null) {
				  iMMPage.click_SearchClientLink_JavascriptExecutor(driver, properties);
				  test.pass(action + " - clicked");
				  }else {
					  test.fail(action + " - not present");
				  }
			  
			  action = "Search Client Page [PageTitle]";
			  if(clientSearchPage1.verifyPresent_SearchClientLabel(driver, properties)!= null) {
				  if(clientSearchPage1.verifyText_SearchClientLabel(clientSearchPage1.defaultvalue_SearchClientLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + clientSearchPage1.getText_SearchClientLabel() 
					  				+ "] doesn't match expected [" + clientSearchPage1.defaultvalue_SearchClientLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Search Client Page [Select Gender]";
			  if(clientSearchPage1.verifyPresent_GenderDropDown(driver, properties)!= null && clientSearchPage1.verifyPresent_GenderSelectButton(driver, properties)!= null) {
				  clientSearchPage1.click_GenderSelectButton(properties);
				  Thread.sleep(properties.waitShort);
				  //clientSearchPage.select_GenderDropDown(gender);
				  if(gender.equalsIgnoreCase("Female"))
					  clientSearchPage1.click_FemaleLabel(properties);
				  if(gender.equalsIgnoreCase("Male"))
					  clientSearchPage1.click_MaleLabel(properties);
				  if(gender.equalsIgnoreCase("Other"))
					  clientSearchPage1.click_OtherLabel(properties);
				  if(gender.equalsIgnoreCase("Undifferentiated"))
					  clientSearchPage1.click_UndifferentiatedLabel(properties);
				  if(gender.equalsIgnoreCase("Unknown"))
					  clientSearchPage1.click_UnknownLabel(properties);
				  test.pass(action + " - selected");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Search Client Page [Enter Lastname]";
			  if(clientSearchPage1.verifyPresent_LastNameTextBox(driver, properties)!= null) {
				  clientSearchPage1.waitForDisabledElement(driver, clientSearchPage1.getElement_LastNameTextBox(driver, properties), properties);
				  clientSearchPage1.fill_LastNameTextBox(lastName,100);
				  test.pass(action + " - entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			  	
			  //Thread.sleep(Properties.waitShort);
			  action = "Search Client Page [Select Date of Birth range radio button]";
			  if(clientSearchPage1.verifyPresent_DateofBirthRangeRadioButton(driver, properties)!=null) {
				  //Thread.sleep(properties.waitLong);
				  clientSearchPage1.getElement_DateofBirthRangeRadioButton(driver, properties).click();
				  Thread.sleep(properties.waitShort);
				  test.pass(action + " - Date of Birth range radio button selected");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Search Client Page [Enter Date of Birth range From]";
			  if(clientSearchPage1.verifyPresent_DOBRangeFromTextBox(driver, properties)!=null) {
				  //wait.until(ExpectedConditions.presenceOfElementLocated(By.linkText(linkText)));
				  clientSearchPage1.waitForDisabledElement(driver, clientSearchPage1.getElement_DOBRangeFromTextBox(driver, properties), properties);
				  //clientSearchPage1.fill_DOBRangeFromTextBox(DOBFrom,100);
				  clientSearchPage1.getElement_DOBRangeFromTextBox(driver, properties).sendKeys(DOBFrom);
				  test.pass(action + " - Date of Birth range From entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Search Client Page [Enter Date of Birth range To]";
			  if(clientSearchPage1.verifyPresent_DOBRangeToTextBox(driver, properties)!=null) {
				  clientSearchPage1.waitForDisabledElement(driver, clientSearchPage1.getElement_DOBRangeToTextBox(driver, properties), properties);
				  //clientSearchPage1.fill_DOBRangeToTextBox(DOBTo,100);
				  clientSearchPage1.getElement_DOBRangeToTextBox(driver, properties).sendKeys(DOBTo);
				  test.pass(action + " - Date of Birth range To entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Search Client Page [Enter Health Region organization]";
			  if(clientSearchPage1.verifyPresent_OrgTextBox(driver, properties)!=null) {
				  clientSearchPage1.waitForDisabledElement(driver, clientSearchPage1.getElement_OrgTextBox(driver, properties), properties);
				  clientSearchPage1.fill_OrgTextBox(org,1000);
				  test.pass(action + " - Health Region organization entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  //Thread.sleep(Properties.waitLong);
			  action = "Search Client Page [Select Health Region organization]";
			  if(clientSearchPage1.verifyPresent_OrgLabel(driver, properties)!=null) {
				  clientSearchPage1.waitForDisabledElement(driver, clientSearchPage1.getElement_OrgLabel(driver, properties), properties);
				  clientSearchPage1.click_OrgLabel(properties);
				  test.pass(action + " - Health Region organization selected");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  Thread.sleep(properties.waitShort);
			  action = "Search Client Page [Click Seach button]";
			  if(clientSearchPage1.verifyPresent_SearchButton(driver, properties)!=null) {
				  clientSearchPage1.click_SearchButton(properties);
				  test.pass(action + " - clicked");
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
			  Thread.sleep(properties.waitLong);
			  //WebDriverWait wait = new WebDriverWait(driver, 60); 
			  WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(".//*[@id='actionMenuSearch:commandButtonId']")));
			  
			  action = "Search Client Page [Search client result]";
			  if(clientSearchPage1.verifyPresent_TotalLabel(driver, properties)!=null) {
				  test.pass(action + " - returned matching client");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Search Client Page [Select first client from result]";
			  if(clientSearchPage1.verifyPresent_SelectClientCheckBox(driver, properties)!=null) {
				  clientSearchPage1.select_SelectClientCheckBox(properties);
				  test.pass(action + " - selected");
				  //Thread.sleep(properties.waitLong);
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  Thread.sleep(properties.waitShort);
			  action = "Search Client Page [Click Set in context]";
			  if(clientSearchPage1.verifyPresent_SetInContextButton(driver, properties)!=null) {
				  clientSearchPage1.click_SetInContextButton(properties);
				  test.pass(action + " - Clicked");
			  }else {
				  test.fail(action + " - not present");
			  }
			  Thread.sleep(properties.waitShort);
			  
			  //WebDriverWait wait = new WebDriverWait(driver, 60); 
			  WebElement element2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//*[@id='infoMessage_container']/div/div/div[2]/span")));
			     
			  action = "Search Client Page [Verify client set in context]";
			  if(clientSearchPage1.verifyPresent_SetInContextMessageWebElement(driver, properties)!=null) {
				  String clientSetinContextMessage = clientSearchPage1.getText_SetInContextMessageWebElement();
				  if(clientSetinContextMessage.contains(clientSearchPage1.defaultvalue_SetInContextMessageWebElement())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + clientSearchPage1.getText_SetInContextMessageWebElement() 
					  				+ "] doesn't match expected [" + clientSearchPage1.defaultvalue_SetInContextMessageWebElement() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SearchClientICON(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		try{
			  pageObjects.Panorama.IMM_ClientSearchPage clientSearchPage1=(pageObjects.Panorama.IMM_ClientSearchPage)BasePage.getWebPage(pageObjects.Panorama.IMM_ClientSearchPage.PAGE, driver);
			  
			  Util.initResultSwitch(true);
			  
			  action = "Search Client Page [Enter Client Number]";
			  if(clientSearchPage1.verifyPresent_ClientNumberTextBox(driver, properties)!=null) {
				  clientSearchPage1.waitForDisabledElement(driver, clientSearchPage1.getElement_ClientNumberTextBox(driver, properties), properties);
				  clientSearchPage1.fill_ClientNumberTextBox(Client.OIID, properties.waitShort);
				  test.pass(action + " - entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Search Client Page [Select Client Number Type]";
			  if(clientSearchPage1.verifyPresent_ClientNumberTypeLabel(driver, properties)!=null) {
				  
				  clientSearchPage1.click_ClientNumberTypeLabel(properties);
				  clientSearchPage1.waitForDisabledElement(driver, clientSearchPage1.getElement_ClientNumberTypeList(driver, properties), properties);
				  clientSearchPage1.select_ClientNumberTypeList("Additional ID", properties);
				  test.pass(action + " - selected");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  clientSearchPage1.waitForDisabledElement(driver, clientSearchPage1.getElement_SearchButton(driver, properties), properties);
			  action = "Search Client Page [Click Search button]";
			  if(clientSearchPage1.verifyPresent_SearchButton(driver, properties)!=null) {
				  clientSearchPage1.click_SearchButton(properties);
				  test.pass(action + " - clicked");
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  wait.until(ExpectedConditions.attributeContains(By.xpath(".//*[@id='blockUI']"), "style", "display: none"));
			  
			  action = "Search Client Page [Select first client from result]";
			  if(clientSearchPage1.verifyPresent_SelectClientCheckBox(driver, properties)!=null) {
				  clientSearchPage1.select_SelectClientCheckBox(properties);
				  //wait.until(ExpectedConditions.attributeContains(clientSearchPage1.getElement_SelectClientCheckBox(), "class", "ui-icon-check"));
				  test.pass(action + " - selected");
			  }else {
				  test.fail(action + " - not present");
			  }

			  action = "Search Client Page [Click Client Imms Profile]";
			  clientSearchPage1.waitForDisabledElement(driver, clientSearchPage1.getElement_ClientImmsProfileButton(driver, properties), properties);
			  if(clientSearchPage1.verifyPresent_ClientImmsProfileButton(driver, properties)!=null) {
				  clientSearchPage1.click_ClientImmsProfileButton(properties);
				  test.pass(action + " - Clicked");
			  }else {
				  test.fail(action + " - not present");
			  }
			  Thread.sleep(properties.waitShort);
			  
	  }catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
}
