package appModules.ICON;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;

import ae.common.data.Client;
import ae.common.data.Immunization;
import appModules.BaseAction;
import utility.Properties;

public class ReviewPageAction extends BaseAction{	
	
	public static void submitImmunizations(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			  pageObjects.ICON.ReviewPage ReviewPage=PageFactory.initElements(driver, pageObjects.ICON.ReviewPage.class);
			  
			  action = "ICON [ReviewPage SubmitImmunizations Button]";	
			  ReviewPage.click_SubmitImmunizationsButton_JavascriptExecutor(driver, properties)	 ; 
			  test.pass(action + " - clicked");
		
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
}
