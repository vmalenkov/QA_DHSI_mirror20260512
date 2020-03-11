package appModules.PEAR;

import java.io.PrintWriter;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class PEARPR2004Action extends PEARPRBaseAction{	
	
	
	public static void ValidatePR2004ReportOutputPage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
		String action = "";
		boolean isPass = true;
		try {			
			
			pageObjects.PEAR.PR2004Page PR2004Page = (pageObjects.PEAR.PR2004Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2004Page.PAGE, driver);

			action = "PR2004Page [LegalFooter Label]";
			if (PR2004Page.verifyPresent_Report_LegalFooterLabel(driver, properties) != null) {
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
}
