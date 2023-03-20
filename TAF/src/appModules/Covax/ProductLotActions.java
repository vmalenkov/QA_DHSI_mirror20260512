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


public class ProductLotActions extends BaseAction{
	
	public static String ProductLot=null;
	
	public static void navigateToProductLotsTab(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		
		try{
			pageObjects.Covax.ProductLots productLots = (pageObjects.Covax.ProductLots)BasePage.getWebPage(pageObjects.Covax.ProductLots.PAGE, driver);
			//((JavascriptExecutor)driver).executeScript("arguments[0].blur();", modules.getElement_SearchButton(driver, properties));
			action = "Navigate to Product Lots tab";
			productLots.click_ProductLotsTabLabel_JavascriptExecutor(driver, properties);
			test.pass(action + " - pass");
			} catch (Exception e){
				test.fail(action + " - failed");
				throw e;
		}
	}
	
	public static void createNewProductLot(WebDriver driver,Properties properties, ExtentTest test, String product, String expirationDate) throws Exception{
		String action = "";
		
		try{
			navigateToProductLotsTab(driver, properties, test);
			pageObjects.Covax.ProductLots productLots = (pageObjects.Covax.ProductLots)BasePage.getWebPage(pageObjects.Covax.ProductLots.PAGE, driver);
				String productLotName="";
				//((JavascriptExecutor)driver).executeScript("arguments[0].blur();", modules.getElement_SearchButton(driver, properties));
				action = "Click create new VE button";
				if(productLots.verifyPresent_NewButton(driver, properties)!=null) {
					productLots.click_NewButton_JavascriptExecutor(driver, properties);
					  test.pass(action);
				  }else {
					  test.fail(action + " - not present");
				  }
				//Thread.sleep(properties.waitShort);
				action = "Verify create new product form loaded";
					if(productLots.verifyPresent_NewProductLotLabel(driver, properties)!=null) {
						productLots.click_NewProductLotLabel_JavascriptExecutor(driver, properties);
					  test.pass(action);
					}else {
					  test.fail(action + " - not present");
					}
				
				Random rand = new Random(); 
				int value = rand.nextInt(50000);
				
				action = "Enter product lot name";
				productLotName = "TestAuto" + value;
				if(productLots.verifyPresent_LotNameTextBox(driver, properties)!=null) {
					  
					productLots.fill_LotNameTextBox(productLotName,2000);
					  test.pass(action + " "+ productLotName +" - entered");
				  }else {
					  test.fail(action + " - not present");
				  } 
				
				action = "Verify product lot Status";
				  if(productLots.verifyPresent_StatusLabel(driver, properties)!= null) {
					  test.pass(action + " - selected");
				  }else {
					  test.fail(action + " - not present");
				  }
				  
				    String productXpath="//lightning-base-combobox-formatted-text[@title='" + product +"']";		
				    action = "Enter product name";
					if(productLots.verifyPresent_ProductTextBox(driver, properties)!=null) {
						productLots.fill_ProductTextBox(product,2000);
						Thread.sleep(properties.waitShort*3);
						driver.findElement(By.xpath(productXpath)).click();
						test.pass(action + " "+ product +" - selected");
					  }else {
						  test.fail(action + " - not present");
					  } 
					
					action = "Enter lot number";
					if(productLots.verifyPresent_LotNumberTextBox(driver, properties)!=null) {
						productLots.fill_LotNumberTextBox("AUTO" + value,2000);
						test.pass(action + " "+ "AUTO" + value +" - entered");
					  }else {
						  test.fail(action + " - not present");
					  } 
				
								
				action = "Enter expiration date";
				if(productLots.verifyPresent_ExpirationDateTextBox(driver, properties)!=null) {
					productLots.fill_ExpirationDateTextBox(expirationDate,2000);
     				   test.pass(action + " "+ expirationDate +" - entered");
					  }else {
						  test.fail(action + " - not present");
					  }
				
							
				Thread.sleep(properties.waitShort);
				action = "Click Save button";
				if(productLots.verifyPresent_SaveButton(driver, properties)!=null) {
					productLots.click_SaveButton(properties);
					  Thread.sleep(properties.waitShort);
					  if(productLots.getText_LotTitleLabel().contains(product + " - " + "AUTO" + value)) {
						     ProductLot = productLots.getText_LotTitleLabel();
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
				test.fail("New Product Lot not created");
				e.printStackTrace();
			}
			
			
		}

}
