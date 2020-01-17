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

public class PEARPR2005Action extends PEARPRBaseAction{	
	
	
	public static void ValidatePR2005Page(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			
			String PageSource = driver.findElement(By.tagName("body")).getAttribute("innerHTML");
			//System.out.println("PR2005Page PageSource:" + PageSource);
			try (PrintWriter out = new PrintWriter("PageSource.txt")) {
			    out.println(PageSource);
			}
			test.info("PR2005Page PageSource:" + PageSource);
			
			pageObjects.PEAR.PR2005Page PR2005Page = (pageObjects.PEAR.PR2005Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2005Page.PAGE, driver);

			action = "PR2005Page [TitleLabel]";
			if (PR2005Page.verifyPresent_TitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "PR2005Page [ImmunizingAgentList]";
			if (PR2005Page.verifyPresent_ImmunizingAgentList(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "PR2005Page [ImmunizingAgentSelectAllLink]";
			if (PR2005Page.verifyPresent_ImmunizingAgentSelectAllLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "PR2005Page [NextButton]";
			if (PR2005Page.verifyPresent_NextButton(driver, properties) != null) {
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
	
	public static void SelectImmunizingAgent(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.PR2005Page PR2005Page = (pageObjects.PEAR.PR2005Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2005Page.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);
		
			action = "PR2005 [ImmunizingAgent List]";
			if (PR2005Page.verifyPresent_ImmunizingAgentList(driver, properties) != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					PR2005Page.selectbyind_ImmunizingAgentList(DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					PR2005Page.select_ImmunizingAgentList(inputdata, properties);
					//if (PR2005Page.verifyText_ImmunizingAgentList(inputdata)) {
						test.pass(action + " - selected [" + inputdata + "]");
					//}else {
					//	test.fail(action + " - not selected [" + inputdata + "]");
					//}
				}	
				
				//test.pass(action + " - selected [" + (inputdata.equalsIgnoreCase("NA")?"" + DefaultListElementIndex + "":inputdata) + "]");
			}else {
				test.fail(action + " - missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
		}
	}
	
	
}
