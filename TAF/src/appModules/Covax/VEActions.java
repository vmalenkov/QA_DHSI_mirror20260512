package appModules.Covax;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;
import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import pageObjects.BasePage.IdentifierType;
import utility.Properties;


public class VEActions extends BaseAction{
	
	public static String VaccinationEvent=null;
	
	public static void navigateToVETab(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		
		try{
			pageObjects.Covax.VE VE = (pageObjects.Covax.VE)BasePage.getWebPage(pageObjects.Covax.VE.PAGE, driver);
			//((JavascriptExecutor)driver).executeScript("arguments[0].blur();", modules.getElement_SearchButton(driver, properties));
			action = "Navigate to VE tab";
			VE.click_VETabLabel_JavascriptExecutor(driver, properties);
			test.pass(action + " - pass");
			} catch (Exception e){
				test.fail(action + " - failed");
				throw e;
		}
	}
	
	public static void createNewVE(WebDriver driver,Properties properties, ExtentTest test, String AO, String PHU) throws Exception{
		String action = "";
		
		try{
			    navigateToVETab(driver, properties, test);
				pageObjects.Covax.VE VE = (pageObjects.Covax.VE)BasePage.getWebPage(pageObjects.Covax.VE.PAGE, driver);
				String VEName="";
				//((JavascriptExecutor)driver).executeScript("arguments[0].blur();", modules.getElement_SearchButton(driver, properties));
				action = "Click create new VE button";
				if(VE.verifyPresent_NewButton(driver, properties)!=null) {
					  VE.click_NewButton_JavascriptExecutor(driver, properties);
					  test.pass(action);
				  }else {
					  test.fail(action + " - not present");
				  }
				//Thread.sleep(properties.waitShort);
				
				Random rand = new Random(); 
				int value = rand.nextInt(50000);
				
				action = "Enter VE name";
				VEName = "AutoVE" + value;
				if(VE.verifyPresent_VENameTextBox(driver, properties)!=null) {
					  
					  VE.fill_VENameTextBox(VEName,2000);
					  test.pass(action + " "+ VEName +" - entered");
				  }else {
					  test.fail(action + " - not present");
				  } 
				
				action = "Select VE Status";
				  if(VE.verifyPresent_StatusLabel(driver, properties)!= null) {
					  //((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 2);", Clients.getElement_GenderLabel(driver, properties));
					  VE.click_StatusLabel(properties);
					  //Thread.sleep(properties.waitShort);
					  //clientSearchPage.select_GenderDropDown(gender);
					  VE.click_StatusActiveLabel(properties);
					  test.pass(action + " - selected");
				  }else {
					  test.fail(action + " - not present");
				  }
				  
				  action = "Select VE type as LTHC";
				  if(VE.verifyPresent_VETypeLabel(driver, properties)!= null) {
					  //((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 2);", Clients.getElement_GenderLabel(driver, properties));
					  VE.click_VETypeLabel(properties);
					  //Thread.sleep(properties.waitShort);
					  //clientSearchPage.select_GenderDropDown(gender);
					  VE.click_VETypeLTHCLabel(properties);
					  test.pass(action + " - selected");
				  }else {
					  test.fail(action + " - not present");
				  }
				  
				  String AOXpath="//div[@title='" + AO +"']";		
				    action = "Enter AO name";
					if(VE.verifyPresent_AOTextBox(driver, properties)!=null) {
						VE.fill_AOTextBox(AO,2000);
						Thread.sleep(properties.waitShort*3);
						driver.findElement(By.xpath(AOXpath)).click();
						test.pass(action + " "+ AO +" - selected");
					  }else {
						  test.fail(action + " - not present");
					  } 
				
				Date date = new Date();
				DateFormat format = new SimpleDateFormat("yyyy-MM-dd");
				String sDate = format.format(date).toString();	
				
				action = "Enter Start date";
				if(VE.verifyPresent_StartDateTextBox(driver, properties)!=null) {
					  VE.fill_StartDateTextBox(sDate,2000);
     				   test.pass(action + " "+ sDate +" - entered");
					  }else {
						  test.fail(action + " - not present");
					  }
				
				String PHUXpath="//div[@title='" + PHU +"']";		
			    action = "Enter PHU name";
				if(VE.verifyPresent_PHUTextBox(driver, properties)!=null) {
					VE.fill_PHUTextBox(PHU,2000);
					Thread.sleep(properties.waitShort*3);
					driver.findElement(By.xpath(PHUXpath)).click();
					test.pass(action + " "+ PHU +" - selected");
				  }else {
					  test.fail(action + " - not present");
				  }
				
				Thread.sleep(properties.waitShort);
				action = "Click Save button";
				if(VE.verifyPresent_SaveButton(driver, properties)!=null) {
					  VE.click_SaveButton(properties);
					  Thread.sleep(properties.waitShort);
					  if(VE.getText_VETitleLabel().contains(VEName)) {
						     VaccinationEvent=VE.getText_VETitleLabel();
							 test.pass(action + "-verified");
							 }
							 else {
								 test.fail(action);
							 }
				  }else {
					  test.fail(action + " - not present");
				  }
				  
			} catch (Exception e) {
				// TODO Auto-generated catch block
				test.fail("New VE not created");
				e.printStackTrace();
			}
			
			
		}

}
