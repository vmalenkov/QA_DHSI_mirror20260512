
package appModules.IPHIS;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class LeftNavigationActions extends BaseAction{

	public static void verify_Left_Navigation(WebDriver driver,Properties properties,ExtentTest test) throws Exception{
		String action = "";	
		try{
			pageObjects.IPHIS.LeftNav leftNav = (pageObjects.IPHIS.LeftNav)BasePage.getWebPage(pageObjects.IPHIS.LeftNav.PAGE, driver);
			
			switchToFrame(driver,properties,true,"left");	//toDefaultContent, stFrameName
			
			action = "Demographics Link in Left Navigation";
			if(leftNav.verifyPresent_DemographicsLink(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "General Link in Left Navigation";
			
			
			if(leftNav.verifyPresent_OutbreakLink(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Reports Link in Left Navigation";
			
			if(leftNav.verifyPresent_LogoffLink(driver, properties)!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			
			}catch (Exception e){
				test.fail(action + " - verified failed: " + e.getMessage());	
			throw e;
		}
	}
	public static void verify_Module_from_LeftNav_Demographics(WebDriver driver,Properties properties,ExtentTest test) throws Exception{
		String action = "";	
		try{Util.printLog(test, "==In Left Navigation[Demographics], START verification for all 7 Modules", 5, properties);
			action = "Open Module[Demographics==>ClientSearch] from Left Navigation";
			Module_Demographics_ClientSearch(driver,properties,test);test.pass(action + " - pass");
			action = "Open Module[Demographics==>ClientDemographics] from Left Navigation";
			
			Util.printLog(test, "==In Left Navigation[Demographics], FINISH verification for all 7 Modules", 5, properties);
		}catch (Exception e){test.fail(action + " - verified failed: " + e.getMessage()); throw e;}
	}
	
	public static void verify_Module_from_LeftNav_Outbreak(WebDriver driver,Properties properties,ExtentTest test) throws Exception{
		String action = "";	
		try{Util.printLog(test, "==In Left Navigation[Outbreak], START verification for all 11 Modules", 5, properties);
			action = "Open Module[Outbreak==>Description] from Left Navigation";
			Module_Outbreak_Description(driver,properties,test); test.pass(action + " - pass");
			action = "Open Module[Outbreak==>Management] from Left Navigation";
			Module_Outbreak_Management(driver,properties,test); test.pass(action + " - pass");
			
			Util.printLog(test, "==In Left Navigation[Outbreak], FINISH verification for all 11 Modules", 5, properties);	
		}catch (Exception e){test.fail(action + " - verified failed: " + e.getMessage()); throw e;}
	}
	

	public static void verify_Module_from_LeftNavigation(WebDriver driver,Properties properties,ExtentTest test) throws Exception{
		String action = "";	
		try{
			verify_Module_from_LeftNav_Demographics(driver,properties,test);
			
			verify_Module_from_LeftNav_Outbreak(driver,properties,test);

		}catch (Exception e){test.fail(action + " - verified failed: " + e.getMessage());	throw e;}
	}
	
	
	public static void LeftNav_Demographics(WebDriver driver,Properties properties,ExtentTest test) throws Exception{
		String action = "";	
		try{pageObjects.IPHIS.LeftNav leftNav = (pageObjects.IPHIS.LeftNav)BasePage.getWebPage(pageObjects.IPHIS.LeftNav.PAGE, driver);	
			switchToFrame(driver,properties,true,"left");	//toDefaultContent, stFrameName
			action = "Navigate to Demographics in Left Navigation";
			leftNav.click_DemographicsLink(properties); test.pass(action + " - pass");
		}catch (Exception e){test.fail(action + " - navigate failed: " + e.getMessage());	throw e; }
	}	
	public static void Module_Demographics_ClientSearch(WebDriver driver,Properties properties,ExtentTest test) throws Exception{
		String action = "";	
		try{LeftNav_Demographics(driver,properties,test); 

			pageObjects.IPHIS.LeftNav leftNav = (pageObjects.IPHIS.LeftNav)BasePage.getWebPage(pageObjects.IPHIS.LeftNav.PAGE, driver);
			switchToFrame(driver,properties,true,"bottom");	//toDefaultContent, stFrameName
			action = "Open Module[Demographics==>ClientSearch] from Left Navigation";
			leftNav.click_Demographics_ClientSearchLink(properties);test.pass(action + " - clicked");
		}catch (Exception e){test.fail(action + " - navigate failed: " + e.getMessage());	throw e; }
	}	
	

	public static void LeftNav_Outbreak(WebDriver driver,Properties properties,ExtentTest test) throws Exception{
		String action = "";
		try{pageObjects.IPHIS.LeftNav leftNav = (pageObjects.IPHIS.LeftNav)BasePage.getWebPage(pageObjects.IPHIS.LeftNav.PAGE, driver);
			switchToFrame(driver,properties,true,"left");	//toDefaultContent, stFrameName
			action = "Navigate to Outbreak in Left Navigation";
			leftNav.click_OutbreakLink(properties);   test.pass(action + " - pass");		
		}catch (Exception e){test.fail(action + " - navigate failed: " + e.getMessage());	throw e;}
	}
	public static void Module_Outbreak_Description(WebDriver driver,Properties properties,ExtentTest test) throws Exception{
		String action = "";	
		try{LeftNav_Outbreak(driver,properties,test);

			pageObjects.IPHIS.LeftNav leftNav = (pageObjects.IPHIS.LeftNav)BasePage.getWebPage(pageObjects.IPHIS.LeftNav.PAGE, driver);
			switchToFrame(driver,properties,true,"bottom");	//toDefaultContent, stFrameName	
			action = "Open Module[Outbreak==>Description] from Left Navigation";
			leftNav.click_Outbreak_DescriptionLink(properties);test.pass(action + " - clicked");
		}catch (Exception e){test.fail(action + " - navigate failed: " + e.getMessage());	throw e;}
	}
	public static void Module_Outbreak_Management(WebDriver driver,Properties properties,ExtentTest test) throws Exception{
		String action = "";	
		try{LeftNav_Outbreak(driver,properties,test);

			pageObjects.IPHIS.LeftNav leftNav = (pageObjects.IPHIS.LeftNav)BasePage.getWebPage(pageObjects.IPHIS.LeftNav.PAGE, driver);
			switchToFrame(driver,properties,true,"bottom");	//toDefaultContent, stFrameName
			action = "Open Module[Outbreak==>Management] from Left Navigation";
			leftNav.click_Outbreak_ManagementLink(properties);test.pass(action + " - clicked");
		}catch (Exception e){test.fail(action + " - navigate failed: " + e.getMessage());	throw e;}
	}

	public static void Module_Outbreak_CaseSearch(WebDriver driver,Properties properties,ExtentTest test) throws Exception{
		String action = "";	
		try{LeftNav_Outbreak(driver,properties,test);

			pageObjects.IPHIS.LeftNav leftNav = (pageObjects.IPHIS.LeftNav)BasePage.getWebPage(pageObjects.IPHIS.LeftNav.PAGE, driver);
			switchToFrame(driver,properties,true,"bottom");	//toDefaultContent, stFrameName
			action = "Open Module[Outbreak==>Case Search] from Left Navigation";
			leftNav.click_Outbreak_CaseSearchLink(properties); test.pass(action + " - clicked");
		}catch (Exception e){test.fail(action + " - navigate failed: " + e.getMessage());	throw e;}
	}
	

	public static void LeftNav_Logoff(WebDriver driver,Properties properties,ExtentTest test) throws Exception{
		String action = "";
		try{pageObjects.IPHIS.LeftNav leftNav = (pageObjects.IPHIS.LeftNav)BasePage.getWebPage(pageObjects.IPHIS.LeftNav.PAGE, driver);
			switchToFrame(driver,properties,true,"left");	//toDefaultContent, stFrameName
			
			action = "Navigate to Logoff in Left Navigation";
			leftNav.click_LogoffLink(properties);   test.pass(action + " - pass");		
		}catch (Exception e){test.fail(action + " - navigate failed: " + e.getMessage());	throw e;}
	}
	
	public static void Module_Logoff_Logoff(WebDriver driver,Properties properties,ExtentTest test) throws Exception{
		String action = "";	
		try{LeftNav_Logoff(driver,properties,test);

			pageObjects.IPHIS.LeftNav leftNav = (pageObjects.IPHIS.LeftNav)BasePage.getWebPage(pageObjects.IPHIS.LeftNav.PAGE, driver);
			switchToFrame(driver,properties,true,"bottom");	//toDefaultContent, stFrameName
			action = "Open Module[Logoff==>Logoff] from Left Navigation";
			leftNav.click_Logoff_LogoffLink(properties);test.pass(action + " - clicked");
		}catch (Exception e){test.fail(action + " - navigate failed: " + e.getMessage());	throw e;}
	}
	public static void Module_Logoff_LogoffClose(WebDriver driver,Properties properties,ExtentTest test) throws Exception{
		String action = "";	
		try{LeftNav_Logoff(driver,properties,test);

			pageObjects.IPHIS.LeftNav leftNav = (pageObjects.IPHIS.LeftNav)BasePage.getWebPage(pageObjects.IPHIS.LeftNav.PAGE, driver);
			switchToFrame(driver,properties,true,"bottom");	//toDefaultContent, stFrameName
			action = "Open Module[Logoff==>Logoff and Close] from Left Navigation";
			leftNav.click_Logoff_LogoffAndCloseLink(properties);test.pass(action + " - clicked");
		}catch (Exception e){test.fail(action + " - navigate failed: " + e.getMessage());	throw e;}
	}
	
	
}
