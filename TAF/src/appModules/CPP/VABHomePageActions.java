package appModules.CPP;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

//import utility.ExcelUtils;

public class VABHomePageActions extends BaseAction{
	
	public static void verifyVABHomeScreenDisplay(WebDriver driver, Properties properties, ExtentTest test) {
		String action = "";
		try {
			action = "Verrify VAB home page loaded";
			pageObjects.CPP.VABHome vabHome = (pageObjects.CPP.VABHome)BasePage.getWebPage(pageObjects.CPP.VABHome.PAGE, driver);
			Thread.sleep(properties.waitShort);
			if(vabHome.verifyPresent_VABTitleLabel(driver, properties)!=null) {
				 test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action + " - failed");
		}
		
	}
	
	public static void selectLanguage(WebDriver driver, Properties properties, ExtentTest test, String language) {
		String action = "";
		try {
			action = "Select language";
			pageObjects.CPP.VABHome vabHome = (pageObjects.CPP.VABHome)BasePage.getWebPage(pageObjects.CPP.VABHome.PAGE, driver);
			if(vabHome.verifyPresent_SelectLanguageButton(driver, properties)!=null) {
				  vabHome.click_SelectLanguageButton(properties);
				  if(language.toUpperCase().equals("ENGLISH"))
					  vabHome.click_EnglishLabel(properties);
				  else
					  vabHome.click_FrenchLabel(properties);
				  vabHome.click_AgreeAndBookButton(properties);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action + " - failed");
		}
		
	}
	
	
}
