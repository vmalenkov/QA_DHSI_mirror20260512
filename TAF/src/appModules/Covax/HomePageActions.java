package appModules.Covax;

import java.util.List;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
//import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;

import appModules.BaseAction;
import appModules.CPP.ProxyInfoPageActions;
import pageObjects.BasePage;
import pageObjects.BasePage.IdentifierType;
import utility.Properties;
import utility.Util;
import org.openqa.selenium.Keys;

//import utility.ExcelUtils;

public class HomePageActions extends BaseAction{
		
	public static void searchClient(WebDriver driver,Properties properties, ExtentTest test, String HCN, String name) throws Exception{
		String action = "";
		
		try{
			pageObjects.Covax.Home home = (pageObjects.Covax.Home)BasePage.getWebPage(pageObjects.Covax.Home.PAGE, driver);
			String nameXpath = "//a[@title='" + name + "']";
			boolean clientDisplayed = false;
			int count = 0;
			action = "Search client in Covax";
			if(home.verifyPresent_ClientSearchTitleLabel(driver, properties)!=null) {
				do {
					try{
						clientDisplayed = driver.findElement(By.xpath(nameXpath)).isDisplayed();
						  } catch (NoSuchElementException e){
						        home.click_SearchButton(properties); 
								Thread.sleep(properties.waitShort);
								Actions actions = new Actions(driver);
							/*	actions.sendKeys(Keys.chord(Keys.CONTROL,"a",Keys.DELETE));
								actions.sendKeys(HCN);
								actions.sendKeys(Keys.RETURN);
								actions.build().perform(); */
								home.getElement_SearchTextBox(driver, properties).clear();
						    	Thread.sleep(properties.waitShort);
						    	home.getElement_SearchTextBox(driver, properties).sendKeys(HCN);
								actions.sendKeys(Keys.RETURN);
								actions.build().perform();
								Thread.sleep(properties.waitLong);
								count++;
								if(count > 25) break;
						  }
				}while(!clientDisplayed);
				if(clientDisplayed)
				test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Set client in context";
			if(driver.findElement(By.xpath(nameXpath))!=null) {
				driver.findElement(By.xpath(nameXpath)).click();
				test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void verifyJobCreated(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean jobDisplayed = false;
		int count = 0;
		try{
			pageObjects.Covax.Home home = (pageObjects.Covax.Home)BasePage.getWebPage(pageObjects.Covax.Home.PAGE, driver);
			navigateToJob(driver, properties, test);
			action = "Verify appointment job created in Covax";
			String confirmationCodeXpath = "//tbody[contains(@style,'counter-reset:row-number 0')]//tr[contains(@class,'slds-hint-parent')]//td[contains(@role,'gridcell')]//lightning-primitive-cell-factory[contains(@data-label,'Confirmation Number')]//span[contains(@class,'slds-grid slds-grid_align-spread')]//div[contains(@class,'slds-truncate')]//lightning-primitive-custom-cell//lst-formatted-text[contains(text(),'" + ProxyInfoPageActions.confirmationCode + ".2')]";
			do {
				try{
					jobDisplayed = driver.findElement(By.xpath(confirmationCodeXpath)).isDisplayed();
					if(!jobDisplayed) throw new NoSuchElementException(confirmationCodeXpath, null);
					  } catch (NoSuchElementException e){
					        home.click_RefreshButton(properties);
							Thread.sleep(properties.waitLong);
							count++;
							if(count > 25) break;
					  }
			}while(!jobDisplayed);
			if(jobDisplayed) {
			if(driver.findElement(By.xpath(confirmationCodeXpath))!=null) {
				count = 0;
				List<WebElement> listOfElements = null;
				do {
					try{
						listOfElements = driver.findElements(By.xpath("//lst-formatted-text[contains(text(),'Pending Allocation')]"));
						home.click_RefreshButton(properties);
						Thread.sleep(properties.waitLong);
						count++;
						if(count > 25) break;
					} catch (NoSuchElementException e){}
				}while(!(listOfElements.size() == 1));
				if((home.verifyPresent_JobStatusLabel(driver, properties)!=null) && (listOfElements.size() == 1))
				test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			}else {
				  test.fail(action + " - not present");
			  }
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void verifyJobCancelled(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		int count = 0;
		try{
			pageObjects.Covax.Home home = (pageObjects.Covax.Home)BasePage.getWebPage(pageObjects.Covax.Home.PAGE, driver);
			navigateToJob(driver, properties, test);
			action = "Verify appointment job cancelled in Covax";
			count = 0;
			List<WebElement> listOfElements = null;
				do {
					try{
						listOfElements = driver.findElements(By.xpath("//span[contains(text(),'Pending Allocation')]"));
						home.click_RefreshButton(properties);
						Thread.sleep(properties.waitLong);
						count++;
						if(count > 25) break;
					} catch (NoSuchElementException e){}
				}while(!(listOfElements.size() == 0));
				if((home.verifyPresent_JobStatusLabel(driver, properties)!=null) && (listOfElements.size() == 0))
				test.pass(action);		
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void navigateToJob(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			pageObjects.Covax.Home home = (pageObjects.Covax.Home)BasePage.getWebPage(pageObjects.Covax.Home.PAGE, driver);
			action = "Navigate to related tab";
			if(home.verifyPresent_RelatedLabel(driver, properties)!=null) {
				home.click_RelatedLabel(properties);
				Thread.sleep(properties.waitShort);
				
				test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", home.getElement_SociodemographicDataLabel(driver, properties));
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", home.getElement_FilesLabel(driver, properties));
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", home.getElement_PersonHistoryLabel(driver, properties));
			action = "Load Jobs";
			if(home.verifyPresent_JobsLabel(driver, properties)!=null) {
				home.click_JobsLabel(properties);
				Thread.sleep(properties.waitShort);
				
				test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
}
