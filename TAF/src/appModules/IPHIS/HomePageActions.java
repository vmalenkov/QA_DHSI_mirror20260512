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
			pageObjects.IPHIS.TopNav topNav = (pageObjects.IPHIS.TopNav)BasePage.getWebPage(pageObjects.IPHIS.TopNav.PAGE, driver);
			pageObjects.IPHIS.LeftNav leftNav = (pageObjects.IPHIS.LeftNav)BasePage.getWebPage(pageObjects.IPHIS.LeftNav.PAGE, driver);
			pageObjects.IPHIS.Home homePage = (pageObjects.IPHIS.Home)BasePage.getWebPage(pageObjects.IPHIS.Home.PAGE, driver);


//			driver.switchTo().defaultContent(); driver.switchTo().frame("topframe"); 
			switchToFrame(driver,properties,true,"topframe");
			
			action = "Open IPHIS home page";
			topNav.click_HomeLink_JavascriptExecutor(driver, properties);
			test.pass(action + " - pass");
			
			action = "IPHIS Header Label in IPHIS home page";
			if(homePage.verifyPresent_iPHISHeaderLabel(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
	
//			driver.switchTo().parentFrame();  //both swithch[parentFrame & defaultContent] are fine here
//			driver.switchTo().defaultContent(); //both swithch[parentFrame & defaultContent] are fine here
//			driver.switchTo().frame("bottom"); 
			switchToFrame(driver,properties,true,"bottom");
			
			action = "IPHIS Welcome Title in IPHIS home page";
			if(homePage.verifyPresent_iPHISWelcomeTitleLabel(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }			
			
//			driver.switchTo().defaultContent(); driver.switchTo().frame("left");
			switchToFrame(driver,properties,true,"left");
			
			action = "Demographics Link in IPHIS home page";
			if(leftNav.verifyPresent_DemographicsLink(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Outbreak Link in IPHIS home page";
			if(leftNav.verifyPresent_OutbreakLink(driver, properties)!=null) {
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
			pageObjects.IPHIS.LeftNav leftNav = (pageObjects.IPHIS.LeftNav)BasePage.getWebPage(pageObjects.IPHIS.LeftNav.PAGE, driver);
		
//			driver.switchTo().defaultContent();driver.switchTo().frame("left");
			switchToFrame(driver,properties,true,"left");
			
			action = "Demographics Link in IPHIS home page";
			leftNav.click_DemographicsLink(properties);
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
			
//			driver.switchTo().defaultContent();driver.switchTo().frame("bottom"); 
			switchToFrame(driver,properties,true,"bottom");

			pageObjects.IPHIS.LeftNav leftNav = (pageObjects.IPHIS.LeftNav)BasePage.getWebPage(pageObjects.IPHIS.LeftNav.PAGE, driver);
			
			action = "ClientSearch link in Left Navigation";
			if(leftNav.verifyPresent_Demographics_ClientSearchLink(driver, properties)!=null) {
				  test.pass(action + " - verified");
				  
				  action = "ClientSearch link in Left Navigation";
				  leftNav.click_Demographics_ClientSearchLink(properties);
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
			pageObjects.IPHIS.LeftNav leftNav = (pageObjects.IPHIS.LeftNav)BasePage.getWebPage(pageObjects.IPHIS.LeftNav.PAGE, driver);
			
			action = "Outbreak Link in IPHIS home page";
//			driver.switchTo().defaultContent();driver.switchTo().frame("left");
			switchToFrame(driver,properties,true,"left");
			 
			leftNav.click_OutbreakLink(properties);
			test.pass(action + " - clicked");		
			
			}catch (Exception e){
				test.fail(action + " - clicked failed: " + e.getMessage());	
			throw e;
		}
	}
	
	public static void navigateToOB_Desc_SearchPage(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";	
		try{
			action = "Navigate to Outbreak in Left Navigation";
			navigateToOutbreak(driver, properties, test);
			test.pass(action + " - pass");

			switchToFrame(driver,properties,true,"bottom");
			
			pageObjects.IPHIS.LeftNav leftNav = (pageObjects.IPHIS.LeftNav)BasePage.getWebPage(pageObjects.IPHIS.LeftNav.PAGE, driver);
			
			action = "Outbreak==>Description Search link in Left Navigation";
			if(leftNav.verifyPresent_Outbreak_DescriptionLink(driver, properties)!=null) {
				  test.pass(action + " - verified");
				  
				  action = "Outbreak==>Description Search link in Left Navigation";
				  leftNav.click_Outbreak_DescriptionLink(properties);
				  test.pass(action + " - clicked");
			  }else {
				  test.fail(action + " - not present");
			  }
			}catch (Exception e){
				test.fail(action + " - verified/clicked failed: " + e.getMessage());	
			throw e;
		}
	}
	
	public static void navigateToOB_Management_SearchPage(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";	
		try{
			action = "Navigate to Outbreak in Left Navigation";
			navigateToOutbreak(driver, properties, test);
			test.pass(action + " - pass");

			switchToFrame(driver,properties,true,"bottom");
			
			pageObjects.IPHIS.LeftNav leftNav = (pageObjects.IPHIS.LeftNav)BasePage.getWebPage(pageObjects.IPHIS.LeftNav.PAGE, driver);
			
			action = "Outbreak==>Management Search link in Left Navigation";
			if(leftNav.verifyPresent_Outbreak_ManagementLink(driver, properties)!=null) {
				  test.pass(action + " - verified");
				  
				  action = "Outbreak==>Management Search link in Left Navigation";
				  leftNav.click_Outbreak_ManagementLink(properties);
				  test.pass(action + " - clicked");
			  }else {
				  test.fail(action + " - not present");
			  }
			}catch (Exception e){
				test.fail(action + " - verified/clicked failed: " + e.getMessage());	
			throw e;
		}
	}
	
	public static void navigateToCaseSearchPage(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";	
		try{
			action = "Navigate to Outbreak in Left Navigation";
			navigateToOutbreak(driver, properties, test);
			test.pass(action + " - pass");
			
//			driver.switchTo().defaultContent();driver.switchTo().frame("bottom"); 
			switchToFrame(driver,properties,true,"bottom");
			
			pageObjects.IPHIS.LeftNav leftNav = (pageObjects.IPHIS.LeftNav)BasePage.getWebPage(pageObjects.IPHIS.LeftNav.PAGE, driver);
			
			action = "Outbreak==>Case Search link in Left Navigation";
			if(leftNav.verifyPresent_Outbreak_CaseSearchLink(driver, properties)!=null) {
				  test.pass(action + " - verified");
				  
				  action = "Outbreak==>Case Search link in Left Navigation";
				  leftNav.click_Outbreak_CaseSearchLink(properties);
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
