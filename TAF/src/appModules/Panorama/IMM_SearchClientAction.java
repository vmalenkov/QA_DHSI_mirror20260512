package appModules.Panorama;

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

import appModules.BaseAction;
import pageObjects.BasePage;
import pageObjects.Panorama.IMMPage;
import utility.Properties;
import utility.Util;

public class IMM_SearchClientAction extends BaseAction{	

	
	public static void VerifyClientSearchPage(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		
		try{
			  pageObjects.Panorama.IMM_ClientSearchPage clientSearchPage=(pageObjects.Panorama.IMM_ClientSearchPage)BasePage.getWebPage(pageObjects.Panorama.IMM_ClientSearchPage.PAGE, driver);
			  
			  Util.initResultSwitch(true);
			  
			  action = "Search Client Page [PageTitle]";
			  if(clientSearchPage.verifyPresent_SearchClientLabel()!= null) {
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
			  if(clientSearchPage.verifyPresent_SearchButton()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Search Client Page [Reset button]";
			  if(clientSearchPage.verifyPresent_ResetButton()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Search Client Page [Client Number text box]";
			  if(clientSearchPage.verifyPresent_ClientNumberTextBox()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Search Client Page [Client Number Type DropDown]";
			  if(clientSearchPage.verifyPresent_ClientNumberTypeDropDown()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Search Client Page [Gender Drop Down]";
			  if(clientSearchPage.verifyPresent_GenderDropDown()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Search Client Page [Last Name Text Box]";
			  if(clientSearchPage.verifyPresent_LastNameTextBox()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Search Client Page [First Name Text Box]";
			  if(clientSearchPage.verifyPresent_FirstNameTextBox()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Search Client Page [Middle Name Text Box]";
			  if(clientSearchPage.verifyPresent_MiddleNameTextBox()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SearchSetInContext(WebDriver driver,ExtentTest test,String gender,String lastName,String DOBFrom,String DOBTo,String org) throws Exception{
		String action = "";
		boolean isPass = true;
		WebDriverWait wait = new WebDriverWait(driver, 60);
		try{
			  pageObjects.Panorama.IMM_ClientSearchPage clientSearchPage1=(pageObjects.Panorama.IMM_ClientSearchPage)BasePage.getWebPage(pageObjects.Panorama.IMM_ClientSearchPage.PAGE, driver);
			  
			  Util.initResultSwitch(true);
			  
			  action = "Search Client Page [Select Gender]";
			  if(clientSearchPage1.verifyPresent_GenderDropDown()!= null && clientSearchPage1.verifyPresent_GenderSelectButton()!= null) {
				  clientSearchPage1.click_GenderSelectButton();
				  Thread.sleep(Properties.waitShort);
				  //clientSearchPage.select_GenderDropDown(gender);
				  if(gender.equalsIgnoreCase("Female"))
					  clientSearchPage1.click_FemaleLabel();
				  if(gender.equalsIgnoreCase("Male"))
					  clientSearchPage1.click_MaleLabel();
				  if(gender.equalsIgnoreCase("Other"))
					  clientSearchPage1.click_OtherLabel();
				  if(gender.equalsIgnoreCase("Undifferentiated"))
					  clientSearchPage1.click_UndifferentiatedLabel();
				  if(gender.equalsIgnoreCase("Unknown"))
					  clientSearchPage1.click_UnknownLabel();
				  test.pass(action + " - selected");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Search Client Page [Enter Lastname]";
			  if(clientSearchPage1.verifyPresent_LastNameTextBox()!= null) {
				  clientSearchPage1.waitForDisabledElement(driver, clientSearchPage1.getElement_LastNameTextBox());
				  clientSearchPage1.fill_LastNameTextBox(lastName,100);
				  test.pass(action + " - entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			  	
			  //Thread.sleep(Properties.waitShort);
			  action = "Search Client Page [Select Date of Birth range radio button]";
			  if(clientSearchPage1.verifyPresent_DateofBirthRangeRadioButton()!=null) {
				  Thread.sleep(Properties.waitLong);
				  clientSearchPage1.getElement_DateofBirthRangeRadioButton().click();
				  Thread.sleep(Properties.waitShort);
				  test.pass(action + " - Date of Birth range radio button selected");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Search Client Page [Enter Date of Birth range From]";
			  if(clientSearchPage1.verifyPresent_DOBRangeFromTextBox()!=null) {
				  //wait.until(ExpectedConditions.presenceOfElementLocated(By.linkText(linkText)));
				  clientSearchPage1.waitForDisabledElement(driver, clientSearchPage1.getElement_DOBRangeFromTextBox());
				  clientSearchPage1.fill_DOBRangeFromTextBox(DOBFrom,100);
				  test.pass(action + " - Date of Birth range From entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Search Client Page [Enter Date of Birth range To]";
			  if(clientSearchPage1.verifyPresent_DOBRangeToTextBox()!=null) {
				  clientSearchPage1.waitForDisabledElement(driver, clientSearchPage1.getElement_DOBRangeToTextBox());
				  clientSearchPage1.fill_DOBRangeToTextBox(DOBTo,100);
				  test.pass(action + " - Date of Birth range To entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Search Client Page [Enter Health Region organization]";
			  if(clientSearchPage1.verifyPresent_OrgTextBox()!=null) {
				  clientSearchPage1.waitForDisabledElement(driver, clientSearchPage1.getElement_OrgTextBox());
				  clientSearchPage1.fill_OrgTextBox(org,1000);
				  test.pass(action + " - Health Region organization entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  //Thread.sleep(Properties.waitLong);
			  action = "Search Client Page [Select Health Region organization]";
			  if(clientSearchPage1.verifyPresent_OrgLabel()!=null) {
				  clientSearchPage1.waitForDisabledElement(driver, clientSearchPage1.getElement_OrgLabel());
				  clientSearchPage1.click_OrgLabel();
				  test.pass(action + " - Health Region organization selected");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  Thread.sleep(Properties.waitShort);
			  action = "Search Client Page [Click Seach button]";
			  if(clientSearchPage1.verifyPresent_SearchButton()!=null) {
				  clientSearchPage1.click_SearchButton();
				  test.pass(action + " - clicked");
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
			  Thread.sleep(Properties.waitLong * 2);
			  //WebDriverWait wait = new WebDriverWait(driver, 60); 
			  WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(".//*[@id='actionMenuSearch:commandButtonId']")));
			  
			  action = "Search Client Page [Search client result]";
			  if(clientSearchPage1.verifyPresent_TotalLabel()!=null) {
				  test.pass(action + " - returned matching client");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Search Client Page [Select first client from result]";
			  if(clientSearchPage1.verifyPresent_SelectClientCheckBox()!=null) {
				  clientSearchPage1.select_SelectClientCheckBox();
				  test.pass(action + " - selected");
				  Thread.sleep(Properties.waitLong);
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  Thread.sleep(Properties.waitShort);
			  action = "Search Client Page [Click Set in context]";
			  if(clientSearchPage1.verifyPresent_SetInContextButton()!=null) {
				  clientSearchPage1.click_SetInContextButton();
				  test.pass(action + " - Clicked");
			  }else {
				  test.fail(action + " - not present");
			  }
			  Thread.sleep(Properties.waitShort);
			  
			  //WebDriverWait wait = new WebDriverWait(driver, 60); 
			  WebElement element2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//*[@id='infoMessage_container']/div/div/div[2]/span")));
			     
			  action = "Search Client Page [Verify client set in context]";
			  if(clientSearchPage1.verifyPresent_SetInContextMessageWebElement()!=null) {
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
	
}
