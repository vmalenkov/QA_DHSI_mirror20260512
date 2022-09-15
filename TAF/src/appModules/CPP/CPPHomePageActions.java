package appModules.CPP;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

//import utility.ExcelUtils;

public class CPPHomePageActions extends BaseAction{
	public static boolean CPP = false;
	public static void verifyCPPHomePage(WebDriver driver, Properties properties, ExtentTest test) {
		
		String action = "";
		try {
			action = "Verrify CPP home page loaded";
			pageObjects.CPP.Homepage cppHome = (pageObjects.CPP.Homepage)BasePage.getWebPage(pageObjects.CPP.Homepage.PAGE, driver);
			if(cppHome.verifyPresent_TitleLabel(driver, properties)!=null) {
				if(cppHome.verifyText_TitleLabel(cppHome.defaultvalue_TitleLabel())) {
					  CPP = true;
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + cppHome.getText_TitleLabel() 
					  				+ "] doesn't match expected [" + cppHome.defaultvalue_TitleLabel() + "]");
				  }
				 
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
	
	public static void selectTermsOfUse(WebDriver driver, Properties properties, ExtentTest test) {
		String action = "";
		try {
			action = "Select Terms of Use";
			pageObjects.CPP.Homepage cppHome2 = (pageObjects.CPP.Homepage)BasePage.getWebPage(pageObjects.CPP.Homepage.PAGE, driver);
			if(cppHome2.verifyPresent_TermsOfUseLabel(driver, properties)!=null) {
				cppHome2.click_TermsOfUseLabel(properties);
				cppHome2.click_BookButton(properties);
				//Thread.sleep(properties.waitLong * 10);
				  test.pass(action);
				  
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
