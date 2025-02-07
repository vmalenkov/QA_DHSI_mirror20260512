package appModules.ICON;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;


public class ReviewPageAction extends BaseAction{	
	
	public static void submitImmunizations(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			  pageObjects.ICON.ReviewPage ReviewPage=(pageObjects.ICON.ReviewPage)BasePage.getWebPage(pageObjects.ICON.ReviewPage.PAGE, driver);
			  
			  action = "Review Page - [Submit Immunizations Button]";
			  if (ReviewPage.verifyPresent_SubmitImmunizationsButton(driver, properties) == null) {
				  test.fail(action + " - not present");
			  } else {
				  test.pass(action + " - verified");
			  }

			  ReviewPage.click_SubmitImmunizationsButton_JavascriptExecutor(driver, properties)	 ; 
			  test.pass(action + " - clicked");
		
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
}
