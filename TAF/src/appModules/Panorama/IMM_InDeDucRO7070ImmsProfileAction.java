package appModules.Panorama;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.ElementNotVisibleException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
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
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class IMM_InDeDucRO7070ImmsProfileAction extends BaseAction{	

	public static void InDeDucRO7070Action(WebDriver driver,Properties properties, ExtentTest test, ExcelUtils ExcelUtils, String dataRowNumber) throws Exception{
		String action = "";
		boolean isPass = true;
		pageObjects.Panorama.IMM_Immunizations immunizations=(pageObjects.Panorama.IMM_Immunizations)BasePage.getWebPage(pageObjects.Panorama.IMM_Immunizations.PAGE, driver);
		pageObjects.Panorama.IMM_Reports reports=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
		try{
			  //pageObjects.Panorama.IMM_Immunizations immunizations=(pageObjects.Panorama.IMM_Immunizations)BasePage.getWebPage(pageObjects.Panorama.IMM_Immunizations.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
			  //Thread.sleep(properties.waitShort);
			  if(immunizations.getElement_MoreButton(driver, properties) == null)
			  {
				   action = "Search Client [Search and set in context]";
				   appModules.Panorama.IMM_SearchClientAction.SearchSetInContext(driver,  properties, test,(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1)),
						                                                                    (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2)),
						                                                                    (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)),
						                                                                    (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4)),
						                                                                    (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5))); 
			     ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
			     action = "Navigate to Immunization Profile Page";
			     try {
				      iMMPage258.click_ImmunizationProfileLink(properties);
			     } catch (ElementNotVisibleException e1)
			       {
				     iMMPage258.click_ImmunizationsLink(properties);
				     Thread.sleep(properties.waitShort);
				     iMMPage258.click_ImmunizationProfileLink(properties);
			    } catch (NoSuchElementException e1)
			    { 
				  try {
				  iMMPage.click_ImmunizationProfileLink(properties);
				  } catch (ElementNotVisibleException e2)
				  {
					  iMMPage.click_ImmunizationsLink(properties);
					  Thread.sleep(properties.waitShort);
					  iMMPage.click_ImmunizationProfileLink(properties);
				  }
				  catch (ElementNotInteractableException e2)
				  {
					  iMMPage.click_ImmunizationsLink(properties);
					  Thread.sleep(properties.waitShort);
					  iMMPage.click_ImmunizationProfileLink(properties);
				  }
			    }
			  
			    if(Util.isAlertPresent(driver)){
		            System.out.println(Util.isAlertPresent(driver));
		            properties.driver.switchTo().alert().accept();
		            Thread.sleep(properties.waitLong * 2);
		         }
			  
			    if(immunizations.verifyPresent_ImmunizationsLabel(driver, properties)!= null) {
				  if(immunizations.verifyText_ImmunizationsLabel(immunizations.defaultvalue_ImmunizationsLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + immunizations.getText_ImmunizationsLabel() 
					  				+ "] doesn't match expected [" + immunizations.defaultvalue_ImmunizationsLabel() + "]");
				  }
			     }else {
				  test.fail(action + " - not present");
			     }
			  }
			  //Thread.sleep(properties.waitShort);
			  String request = "/phsdsm/ImmsWeb/pages/recordImms/recordImms.xhtml";
			  appModules.Panorama.IMM_InDeDucRO7070Action.InDeDucRO7070Action(driver, properties, test, ExcelUtils, dataRowNumber, request);
			  
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			try
			{
			if(immunizations.verifyPresent_LaunchReportLabel(driver, properties)!= null)
				immunizations.click_CancelButton_JavascriptExecutor(driver, properties);
			}
			catch(ElementNotVisibleException e1) {}
			throw e;
		}
	}
	
}
