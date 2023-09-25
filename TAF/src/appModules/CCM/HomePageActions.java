package appModules.CCM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
//import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.Status;

import com.aventstack.extentreports.ExtentTest;

import appModules.BaseAction;
import pageObjects.BasePage;
import pageObjects.BasePage.IdentifierType;
import utility.Properties;

//import utility.ExcelUtils;

public class HomePageActions extends BaseAction {

	public static void ValidateHomePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
		String action = "";

		try {
			pageObjects.CCM.HomePage HomePage = (pageObjects.CCM.HomePage) BasePage
					.getWebPage(pageObjects.CCM.HomePage.PAGE, driver);

			action = "HomePage [WelcomeLabel]";
			if (HomePage.verifyPresent_WelcomeLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "HomePage [NavigationStartButton]";
			if (HomePage.verifyPresent_NavigationStartButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			if (test.getStatus() != Status.PASS) {
				BaseAction.takeScreenShot(action, test, driver, reportFolder);
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void closeAllTabs(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			pageObjects.CCM.HomePage  HomePage = (pageObjects.CCM.HomePage) BasePage.getWebPage(pageObjects.CCM.HomePage.PAGE, driver);
			action = "Close all tabs";
			
			WebElement we = null;
			while((we = HomePage.getElement_CloseTabButton(driver, properties))!=null) {
				we.click();
			}

		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}

}
