package appModules.PHIX;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.Alert;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;

import appModules.BaseAction;
import utility.Properties;
import utility.Util;

public class PHIXFileUploadAction extends BaseAction{	
	public static void browseFile(WebDriver driver, Properties properties, ExtentTest test, String fileName) throws Exception{
		String action = "";
		Util.printLog(test,"action: browseFile",6, properties);
		Util.printLog(test,"	fileName: " + fileName,6, properties);
		try{
			  pageObjects.PHIX.PHIXFileUploadPage PHIXFileUploadPage=PageFactory.initElements(driver, pageObjects.PHIX.PHIXFileUploadPage.class);
			  
			  action = "PHIX [BrowseButton]";			  
			  PHIXFileUploadPage.click_BrowseButton_Actions(driver, properties);	
			  test.pass(action + " - clicked");
			  
			  action = "PHIX [Browse File]";	  			  
			  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			  wait.until(ExpectedConditions.alertIsPresent());
			  
			  Alert alert = driver.switchTo().alert();
			  
			  alert.sendKeys(fileName); //C:/01.MOH/02.Func/02.Automation/PHIX/PHIX_at.zip
			  
			  // hit enter
			  Robot r = new Robot();
			  r.keyPress(KeyEvent.VK_ENTER);
			  r.keyRelease(KeyEvent.VK_ENTER);
			  			  
			  // switch back
			  if(!ifAlertPresentSwitchToIt(driver, properties)){
				  driver.switchTo().activeElement();
				  test.pass(action + " - path set");
			  }else{
				  throw new Exception("Cannot close File Upload dialog");
			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void validateFileSelected(WebDriver driver, Properties properties, ExtentTest test, String fileName) throws Exception{
		String action = "";
		Util.printLog(test,"action: validateFileSelected",6, properties);
		Util.printLog(test,"	fileName: " + fileName,6, properties);
		try{
			  pageObjects.PHIX.PHIXFileUploadPage PHIXFileUploadPage=PageFactory.initElements(driver, pageObjects.PHIX.PHIXFileUploadPage.class);
			  
			  action = "PHIX [File Selected]";
			  if(PHIXFileUploadPage.getText_FileSelectedLabel().equalsIgnoreCase(fileName)){
				  test.pass(action + " - valid");
			  }else{
				  throw new Exception("Actual value [" + PHIXFileUploadPage.getText_FileSelectedLabel() + "] doesn't match expected [" + fileName + "]");
			  }			  
		  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void uploadFile(WebDriver driver, Properties properties, ExtentTest test,String psw, String sourceType) throws Exception{
		String action = "";
		Util.printLog(test,"action: uploadFile",6, properties);
		Util.printLog(test,"	psw: " + psw,6, properties);
		Util.printLog(test,"	sourceType: " + sourceType,6, properties);
		try{
			  pageObjects.PHIX.PHIXFileUploadPage PHIXFileUploadPage=PageFactory.initElements(driver, pageObjects.PHIX.PHIXFileUploadPage.class);

			  Robot r = new Robot();
			  action = "PHIX [Password]";
			  PHIXFileUploadPage.fill_PasswordTextBox(psw,0);
			  test.pass(action + " - filled");
			  
			  r.keyPress(KeyEvent.VK_TAB);
			  r.keyRelease(KeyEvent.VK_TAB);
			  Thread.sleep(properties.waitLong);
			  
			  action = "PHIX [Source Type]";
			  PHIXFileUploadPage.select_SourceTypeDropDown(sourceType, properties);
			  test.pass(action + " - selected");
			  Thread.sleep(properties.waitLong);
			 
			  action = "PHIX [Upload Button]";
			  PHIXFileUploadPage.click_UploadButton_Actions(driver, properties);
			  test.pass(action + " - clicked");	
			  Thread.sleep(properties.waitLong);
				 
			  action = "PHIX [UploadResults]";
			  if(PHIXFileUploadPage.getText_UploadResultsLabel().indexOf(PHIXFileUploadPage.defaultvalue_UploadResultsLabel())>-1){
				  test.pass(action + " - valid");
			  }else{
				  throw new Exception("Actual value [" + PHIXFileUploadPage.getText_UploadResultsLabel() + "] doesn't match expected [" + PHIXFileUploadPage.defaultvalue_UploadResultsLabel() + "]");
			  }			  
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
}
