package appModules.ICON;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;

import ae.common.data.Client;
import ae.common.data.Immunization;
import appModules.BaseAction;
import utility.Properties;

public class DocumentsPageAction extends BaseAction{	
	
	public static void saveAndProceedToReview(WebDriver driver,Properties properties,ExtentTest test) throws Exception{
		String action = "";
		try{
			  pageObjects.ICON.DocumentsPage DocumentsPage=PageFactory.initElements(driver, pageObjects.ICON.DocumentsPage.class);
			  
			  action = "ICON [DocumentsPage SaveAndProceedToReview Button]";			  
			  pageObjects.BasePage.clickButton(DocumentsPage.verifyPresent_SaveAndProceedToReviewButton(driver, properties), driver, test, properties.numberOfRetries, action, properties);
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void saveAndProceedToSubmitter(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			  pageObjects.ICON.DocumentsPage DocumentsPage=PageFactory.initElements(driver, pageObjects.ICON.DocumentsPage.class);
			  
			  action = "ICON [DocumentsPage SaveAndProceedToReview Button]";			  
			  pageObjects.BasePage.clickButton(DocumentsPage.verifyPresent_SaveAndProceedToSubmitterButton(driver, properties), driver, test, properties.numberOfRetries, action, properties);
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void clickUploadFile(WebDriver driver,Properties properties, ExtentTest test, String filePathName) throws Exception{
		String action = "";
		try{
			  pageObjects.ICON.DocumentsPage DocumentsPage=PageFactory.initElements(driver, pageObjects.ICON.DocumentsPage.class);
			  
			  action = "ICON [DocumentsPage ChooseFile Button]";
			  DocumentsPage.verifyPresent_ChooseFileButton(driver, properties).sendKeys("");
			  DocumentsPage.click_ChooseFileButton_Actions(driver, properties);
			  test.pass(action + " - clicked");
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void verifyUploadFile(WebDriver driver,Properties properties, ExtentTest test, String fileName) throws Exception{
		String action = "";
		try{
			  pageObjects.ICON.DocumentsPage DocumentsPage=PageFactory.initElements(driver, pageObjects.ICON.DocumentsPage.class);
			  
			  action = "ICON [DocumentsPage ChooseFile Button]";
			  WebElement uploadedFilesTable = DocumentsPage.verifyPresent_UploadedFilesTableWebElement(driver, properties);
			  if(uploadedFilesTable == null){
				  throw new Exception (action + " Error: cannot find uploadedFilesTable");
			  }
			  
			  List<WebElement> uploadedFiles = uploadedFilesTable.findElements(By.xpath(".//tr/td/span[2]"));
			  boolean isFound = false;
			  for(WebElement file : uploadedFiles){
				  if(file.getText().equalsIgnoreCase(fileName)){
					  test.pass(action + " - verified [" + fileName + "]");
					  isFound = true;
					  break;
				  }
			  }
			  
			  if (!isFound){
				  test.fail(action + " - not verified [" + fileName + "]");
			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
}
