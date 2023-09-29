package appModules.IPHIS;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

public class HomePageActions extends BaseAction{

	public static void verify_Home_Page(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";	
		try{
			pageObjects.IPHIS.Home homePage = (pageObjects.IPHIS.Home)BasePage.getWebPage(pageObjects.IPHIS.Home.PAGE, driver);
			
			driver.switchTo().frame("topframe"); 
			action = "IPHIS Header Label in IPHIS home page";
			if(homePage.verifyPresent_iPHISHeaderLabel(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
	
			driver.switchTo().parentFrame();
			driver.switchTo().frame("bottom"); 
			action = "IPHIS Welcome Title in IPHIS home page";
			if(homePage.verifyPresent_iPHISWelcomeTitleLabel(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }			
			
			driver.switchTo().defaultContent();
			driver.switchTo().frame("left");
			action = "Demographics Link in IPHIS home page";
			if(homePage.verifyPresent_DemographicsLink(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Outbreak Link in IPHIS home page";
			if(homePage.verifyPresent_OutbreakLink(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			
			}catch (Exception e){
				test.fail(action + " - verified failed: " + e.getMessage());	
			throw e;
		}
	}
	
	public static void navigateToDemographics(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";	
		try{
			pageObjects.IPHIS.Home homePage = (pageObjects.IPHIS.Home)BasePage.getWebPage(pageObjects.IPHIS.Home.PAGE, driver);
		
			driver.switchTo().defaultContent();
			driver.switchTo().frame("left");
			action = "Demographics Link in IPHIS home page";
			homePage.click_DemographicsLink(properties);
			test.pass(action + " - clicked");
			
			}catch (Exception e){
				test.fail(action + " - clicked failed: " + e.getMessage());			
			throw e;
		}
	}
	
	public static void navigateToClientSearchPage(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";	
		try{
			action = "Navigate to Demographics in Left Navigation";
			navigateToDemographics(driver, properties, test);
			test.pass(action + " - pass");
			
			driver.switchTo().defaultContent();
			driver.switchTo().frame("bottom"); 
			
			pageObjects.IPHIS.Home homePage = (pageObjects.IPHIS.Home)BasePage.getWebPage(pageObjects.IPHIS.Home.PAGE, driver);
			
			action = "ClientSearch link in Left Navigation";
			if(homePage.verifyPresent_Demographics_ClientSearchLink(driver, properties)!=null) {
				  test.pass(action + " - verified");
				  
				  action = "ClientSearch link in Left Navigation";
				  homePage.click_Demographics_ClientSearchLink(properties);
				  test.pass(action + " - clicked");
			  }else {
				  test.fail(action + " - not present");
			  }
			}catch (Exception e){
				test.fail(action + " - verified/clicked failed: " + e.getMessage());	
			throw e;
		}
	}

	public static void navigateToOutbreak(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			pageObjects.IPHIS.Home homePage = (pageObjects.IPHIS.Home)BasePage.getWebPage(pageObjects.IPHIS.Home.PAGE, driver);
			
			action = "Outbreak Link in IPHIS home page";
			driver.switchTo().defaultContent();
			driver.switchTo().frame("left");
			 
			homePage.click_OutbreakLink(properties);
			test.pass(action + " - clicked");		
			
			}catch (Exception e){
				test.fail(action + " - clicked failed: " + e.getMessage());	
			throw e;
		}
	}
	
	public static void navigateToCaseSearchPage(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";	
		try{
			action = "Navigate to Outbreak in Left Navigation";
			navigateToOutbreak(driver, properties, test);
			test.pass(action + " - pass");
			
			driver.switchTo().defaultContent();
			driver.switchTo().frame("bottom"); 
			
			pageObjects.IPHIS.Home homePage = (pageObjects.IPHIS.Home)BasePage.getWebPage(pageObjects.IPHIS.Home.PAGE, driver);
			
			action = "CaseSearch link in Left Navigation";
			if(homePage.verifyPresent_Outbreak_CaseSearchLink(driver, properties)!=null) {
				  test.pass(action + " - verified");
				  
				  action = "CaseSearch link in Left Navigation";
				  homePage.click_Outbreak_CaseSearchLink(properties);
				  test.pass(action + " - clicked");
			  }else {
				  test.fail(action + " - not present");
			  }
			}catch (Exception e){
				test.fail(action + " - verified/clicked failed: " + e.getMessage());	
			throw e;
		}
	}

}
