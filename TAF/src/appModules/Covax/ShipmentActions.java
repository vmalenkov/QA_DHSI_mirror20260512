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
import utility.Util;


public class ShipmentActions extends BaseAction{
	
	public static void navigateToShipmentTab(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		
		try{
			pageObjects.Covax.Shipment shipment = (pageObjects.Covax.Shipment)BasePage.getWebPage(pageObjects.Covax.Shipment.PAGE, driver);
			//((JavascriptExecutor)driver).executeScript("arguments[0].blur();", modules.getElement_SearchButton(driver, properties));
			action = "Navigate to Product Lots tab";
			shipment.click_ShipmentTabLabel_JavascriptExecutor(driver, properties);
			test.pass(action + " - pass");
			} catch (Exception e){
				test.fail(action + " - failed");
				throw e;
		}
	}
	
	public static void navigateToInvTab(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		
		try{
			pageObjects.Covax.Shipment shipment = (pageObjects.Covax.Shipment)BasePage.getWebPage(pageObjects.Covax.Shipment.PAGE, driver);
			//((JavascriptExecutor)driver).executeScript("arguments[0].blur();", modules.getElement_SearchButton(driver, properties));
			action = "Navigate to Inventory tab";
			shipment.click_InvTabLabel_JavascriptExecutor(driver, properties);
			test.pass(action + " - pass");
			} catch (Exception e){
				test.fail(action + " - failed");
				throw e;
		}
	}
	
	public static void createNewShipment(WebDriver driver,Properties properties, ExtentTest test, String AO, String shippedDate, String receivedDate) throws Exception{
		String action = "";
		
		try{
			navigateToShipmentTab(driver, properties, test);
			Thread.sleep(properties.waitShort);
			pageObjects.Covax.Shipment shipment = (pageObjects.Covax.Shipment)BasePage.getWebPage(pageObjects.Covax.Shipment.PAGE, driver);
				
				//((JavascriptExecutor)driver).executeScript("arguments[0].blur();", modules.getElement_SearchButton(driver, properties));
				action = "Click create new Shipment button";
				if(shipment.verifyPresent_NewButton(driver, properties)!=null) {
					shipment.click_NewButton_JavascriptExecutor(driver, properties);
					  test.pass(action);
				  }else {
					  test.fail(action + " - not present");
				  }
				//Thread.sleep(properties.waitShort);
								
				action = "Verify shipment Status";
				  if(shipment.verifyPresent_StatusLabel(driver, properties)!= null) {
					  test.pass(action + " - selected");
				  }else {
					  test.fail(action + " - not present");
				  }
				  
				    String AOXpath="//lightning-base-combobox-formatted-text[@title='" + AO +"']";		
				    action = "Enter AO name";
					if(shipment.verifyPresent_AOTextBox(driver, properties)!=null) {
						shipment.fill_AOTextBox(AO,2000);
						Thread.sleep(properties.waitShort*2);
						driver.findElement(By.xpath(AOXpath)).click();
						test.pass(action + " "+ AO +" - selected");
					  }else {
						  test.fail(action + " - not present");
					  } 
					
				action = "Enter shipped date";
				if(!shippedDate.equals(""))
				  {
					  if(shippedDate.equals("!CURRENTDATE!"))
					  {
						  if(shipment.verifyPresent_ShippedDateTextBox(driver, properties)!=null) {
							  LocalDate localDate = LocalDate.now();
							  LocalDate yesterdayDate = localDate.minusDays(1);
							  shipment.fill_ShippedDateTextBox(yesterdayDate.toString(), 2000);
							  test.pass(action + " - entered");
					           }else {
					                  test.fail(action + " - not present");
				                     } 
					  }
					  else
					  {
						  if(shipment.verifyPresent_ShippedDateTextBox(driver, properties)!=null) {
								shipment.fill_ShippedDateTextBox(shippedDate,2000);
			     				   test.pass(action + " "+ shippedDate +" - entered");
								  }else {
									  test.fail(action + " - not present");
								  }
					   }
				   }
				
				
				action = "Enter received date";
				if(!receivedDate.equals(""))
				  {
					  if(receivedDate.equals("!CURRENTDATE!"))
					  {
						  if(shipment.verifyPresent_ReceivedDateTextBox(driver, properties)!=null) {
							  shipment.fill_ReceivedDateTextBox(Util.getTimeStamp("yyyy-MM-dd"), 2000);
						       test.pass(action + " - entered");
					           }else {
					                  test.fail(action + " - not present");
				                     } 
					  }
					  else
					  {
						  if(shipment.verifyPresent_ReceivedDateTextBox(driver, properties)!=null) {
								shipment.fill_ReceivedDateTextBox(receivedDate,2000);
			     				   test.pass(action + " "+ receivedDate +" - entered");
								  }else {
									  test.fail(action + " - not present");
								  }
					   }
				   }
				
							
				Thread.sleep(properties.waitShort);
				action = "Click Save button";
				if(shipment.verifyPresent_SaveButton(driver, properties)!=null) {
					shipment.click_SaveButton(properties);
					  Thread.sleep(properties.waitShort*2);
					  if(shipment.getText_ShipmentTitleLabel().contains("SHIP-")) {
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
	
	public static void linkInvVE(WebDriver driver,Properties properties, ExtentTest test, String allocatedDoses) throws Exception{
		String action = "";
		
		try{
			navigateToInvTab(driver, properties, test);
			pageObjects.Covax.Shipment shipment = (pageObjects.Covax.Shipment)BasePage.getWebPage(pageObjects.Covax.Shipment.PAGE, driver);
			
			String temp1[] = ProductLotActions.ProductLot.split(",");
			String temp2[] = temp1[1].split("/");
			String date = temp2[0] + "-" + temp2[1] + "-" + temp2[2];
			
			String invLink="//a[contains(text(),'" + temp1[0].split(" - ")[1] + "," + date + "')]";
			action = "Click Inv link";
			if(shipment.verifyPresent_RecentlyViewedLabel(driver, properties)!=null) {
				driver.findElement(By.xpath(invLink)).click();
			test.pass(action + " - pass");
			}else {
				  test.fail(action + " - not present");
			} 
			
			action = "Click Related Events tab";
			if(shipment.verifyPresent_RelatedEventsTabLabel(driver, properties)!=null) {
				shipment.click_RelatedEventsTabLabel_JavascriptExecutor(driver, properties);
			test.pass(action + " - pass");
			}else {
				  test.fail(action + " - not present");
			}
			
			action = "Click New Event button";
			if(shipment.verifyPresent_NewEventInvButton(driver, properties)!=null) {
				shipment.click_NewEventInvButton_JavascriptExecutor(driver, properties);
			test.pass(action + " - pass");
			}else {
				  test.fail(action + " - not present");
			}
			
			String VENameXpath="//strong[contains(text(),'" + VEActions.VaccinationEvent +"')]";		
		    action = "Enter VE name";
			if(shipment.verifyPresent_VENameTextBox(driver, properties)!=null) {
				shipment.fill_VENameTextBox(VEActions.VaccinationEvent,2000);
				Thread.sleep(properties.waitShort*3);
				driver.findElement(By.xpath(VENameXpath)).click();
				test.pass(action + " "+ ProductLotActions.ProductLot +" - selected");
			  }else {
				  test.fail(action + " - not present");
			  }
			//for Sys Admin
		/*	action = "Enter allocated doses";
			if(shipment.verifyPresent_AllocatedDosesTextBox(driver, properties)!=null) {
				shipment.fill_AllocatedDosesTextBox(allocatedDoses,2000);
				test.pass(action + " "+ allocatedDoses +" - entered");
			  }else {
				  test.fail(action + " - not present");
			  } */
			
			action = "Select VE Status";
			  if(shipment.verifyPresent_StatusLabel(driver, properties)!= null) {
				  shipment.click_VEIStatusLabel(properties);
				  shipment.click_VEIStatusActiveLabel(properties);
				  test.pass(action + " - selected");
			  }else {
				  test.fail(action + " - not present");
			  }
			
			String eventInvXpath="//span[contains(text(),'" + VEActions.VaccinationEvent +"')]";
			action = "Click Save button";
			if(shipment.verifyPresent_SaveButton(driver, properties)!=null) {
				shipment.click_SaveButton(properties);
				  Thread.sleep(properties.waitShort);
				  if(driver.findElement(By.xpath(eventInvXpath)) != null) {
					     test.pass(action + "-verified");
						 }
						 else {
							 test.fail(action);
						 }
			  }else {
				  test.fail(action + " - not present");
			  }
						
			} catch (Exception e){
				test.fail(action + " - failed");
				throw e;
		}
	}
	
	public static void linkShipmentLineItem(WebDriver driver,Properties properties, ExtentTest test, String shippedDoses) throws Exception{
		String action = "";
		
		try{
			pageObjects.Covax.Shipment shipment = (pageObjects.Covax.Shipment)BasePage.getWebPage(pageObjects.Covax.Shipment.PAGE, driver);
			Thread.sleep(properties.waitShort);
			//((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", shipment.getElement_ReportLinksLabel(driver, properties));
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", shipment.getElement_ShipmentTotalsLabel(driver, properties));
			//((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", shipment.getElement_HistoricalTotalsLabel(driver, properties));
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", shipment.getElement_SystemInfoLabel(driver, properties));
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", shipment.getElement_ReportLinksLabel(driver, properties));
			Thread.sleep(properties.waitShort);
			action = "Click New shippment line item button";
			if(shipment.verifyPresent_NewShipmentLineItemsButton(driver, properties)!=null) {
				shipment.click_NewShipmentLineItemsButton_JavascriptExecutor(driver, properties);
			test.pass(action + " - pass");
			}else {
				  test.fail(action + " - not present");
			} 
			
			String productLotXpath="//lightning-base-combobox-formatted-text[@title='" + ProductLotActions.ProductLot +"']";		
		    action = "Enter product lot";
			if(shipment.verifyPresent_ProductLotTextBox(driver, properties)!=null) {
				shipment.fill_ProductLotTextBox(ProductLotActions.ProductLot,2000);
				Thread.sleep(properties.waitShort*3);
				driver.findElement(By.xpath(productLotXpath)).click();
				test.pass(action + " "+ ProductLotActions.ProductLot +" - selected");
			  }else {
				  test.fail(action + " - not present");
			  }
			
			action = "Enter shipped doses";
			if(shipment.verifyPresent_ShippedDosesTextBox(driver, properties)!=null) {
				shipment.fill_ShippedDosesTextBox(shippedDoses,2000);
				test.pass(action + " "+ shippedDoses +" - entered");
			  }else {
				  test.fail(action + " - not present");
			  } 
			
			action = "Click Save button";
			if(shipment.verifyPresent_SaveButton(driver, properties)!=null) {
				shipment.click_SaveButton(properties);
				  Thread.sleep(properties.waitShort);
				  if(shipment.getText_LineItemSavedLabel().contains("1")) {
					     test.pass(action + "-verified");
						 }
						 else {
							 test.fail(action);
						 }
			  }else {
				  test.fail(action + " - not present");
			  }
			
			action = "Click shipment line item";
			if(shipment.verifyPresent_LineItemLabel(driver, properties)!=null) {
				shipment.click_LineItemLabel_JavascriptExecutor(driver, properties);
			test.pass(action + " - pass");
			}else {
				  test.fail(action + " - not present");
			} 
			
			action = "Click Receive Inventory button";
			if(shipment.verifyPresent_ReceiveInventoryButton(driver, properties)!=null) {
				shipment.click_ReceiveInventoryButton_JavascriptExecutor(driver, properties);
			test.pass(action + " - pass");
			}else {
				  test.fail(action + " - not present");
			} 
			
			action = "Verify damaged doses message and click Next button";
			if(shipment.verifyPresent_ReceiveInventoryLabel(driver, properties)!=null) {
				shipment.getText_ReceiveInventoryLabel().contains("Check that the Damage doses have been entered with reasons if applicable");
				shipment.click_NextButton_JavascriptExecutor(driver, properties);
			test.pass(action + " - pass");
			}else {
				  test.fail(action + " - not present");
			} 
			
			action = "Verify new inventory created message and click Next button";
			if(shipment.verifyPresent_NewInvCreatedMessageLabel(driver, properties)!=null) {
				shipment.click_NextButton_JavascriptExecutor(driver, properties);
			test.pass(action + " - pass");
			}else {
				  test.fail(action + " - not present");
			} 
			
			action = "Verify inventory received message and click Finish button";
			if(shipment.verifyPresent_InvReceivedMessageLabel(driver, properties)!=null) {
				shipment.click_FinishButton_JavascriptExecutor(driver, properties);
			test.pass(action + " - pass");
			}else {
				  test.fail(action + " - not present");
			} 
			
			action = "Verify line item status is Processed - In Full";
			if(shipment.verifyPresent_LineItemStatusLabel(driver, properties)!=null) {
				  test.pass(action + " - pass");
			}else {
				  test.fail(action + " - not present");
			} 
			
			action = "Click shipment ID link";
			if(shipment.verifyPresent_ShipmentIDLabel(driver, properties)!=null) {
				shipment.click_ShipmentIDLabel_JavascriptExecutor(driver, properties);
			test.pass(action + " - pass");
			}else {
				  test.fail(action + " - not present");
			} 
			
			} catch (Exception e){
				test.fail(action + " - failed");
				throw e;
		}
	}

}
