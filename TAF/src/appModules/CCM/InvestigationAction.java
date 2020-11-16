package appModules.CCM;

import org.openqa.selenium.Keys;
//import org.junit.Assert;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;

import appModules.BaseAction;
import pageObjects.BasePage;
import pageObjects.BasePage.IdentifierType;
import utility.Properties;

//import utility.ExcelUtils;

public class InvestigationAction extends BaseAction{
		
	public static void SearchInvestigation(WebDriver driver,Properties properties, ExtentTest test, String searchString) throws Exception{
		String action = "";
		String linkText="";
		try{
			pageObjects.CCM.Investigations investigations = (pageObjects.CCM.Investigations)BasePage.getWebPage(pageObjects.CCM.Investigations.PAGE, driver);
			action = "Search Investigation";
			appModules.CCM.ModulesAction.GlobalSearch(driver, properties, test, searchString);
			Thread.sleep(properties.waitShort);
			linkText = investigations.getText_InvestigationTitleLink();
			if(linkText.equals(searchString))
			test.pass(action + " "+searchString+" - searched");
			else {
				  test.fail(action + " - not present");
			 }
			}catch (Exception e){
			test.fail(action + linkText + "is not equal to "+ searchString +" - failed");
			throw e;
		}
	}
	
}
