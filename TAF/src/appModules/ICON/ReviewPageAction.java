package appModules.ICON;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;

import ae.common.data.Client;
import ae.common.data.Immunization;
import appModules.BaseAction;
import pageObjects.BasePage;
import pageObjects.ICON.SubmissionCompletePage;
import utility.Properties;


public class ReviewPageAction extends BaseAction{	
	
	public static void submitImmunizations(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			  pageObjects.ICON.ReviewPage ReviewPage=(pageObjects.ICON.ReviewPage)BasePage.getWebPage(pageObjects.ICON.ReviewPage.PAGE, driver);
			  
			  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(180));
			  wait.until(ExpectedConditions.elementToBeClickable(ReviewPage.getElement_SubmitImmunizationsButton(driver, properties)));
			  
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
