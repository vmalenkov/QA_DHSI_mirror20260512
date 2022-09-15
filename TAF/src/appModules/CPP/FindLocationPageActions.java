package appModules.CPP;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

//import utility.ExcelUtils;

public class FindLocationPageActions extends BaseAction{
	
	public static void findLocationPage(WebDriver driver, Properties properties, ExtentTest test, String address) throws Exception {
		String action = "";
		pageObjects.CPP.VABFindLocation findLocation = (pageObjects.CPP.VABFindLocation)BasePage.getWebPage(pageObjects.CPP.VABFindLocation.PAGE, driver);
		try {
			action = "Enter Address";
			if(findLocation.verifyPresent_EnterAddressTextBox(driver, properties)!=null) {
				findLocation.fill_EnterAddressTextBox(address, 500);
				  test.pass(action);
				  Thread.sleep(properties.waitShort);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action + " - failed");
		}
		Thread.sleep(properties.waitShort);
		try {
			action = "Click continue button";
			if(findLocation.verifyPresent_ContinueButton(driver, properties)!=null) {
				findLocation.click_ContinueButton_JavascriptExecutor(driver, properties);
				  test.pass(action);
				  Thread.sleep(properties.waitLong);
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
