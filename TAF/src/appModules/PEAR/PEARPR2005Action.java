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
	
	
	public static void ValidatePR2005PromptsPage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			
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
			WebElement ImmunizingAgentList = PR2005Page.verifyPresent_ImmunizingAgentList(driver, properties);
			if (ImmunizingAgentList != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					//PR2005Page.selectbyind_ImmunizingAgentList(DefaultListElementIndex, properties);
					selectbyind_List (ImmunizingAgentList,DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else if(inputdata.equalsIgnoreCase("!ALL!")) {
						PEARPR2005Action.SelectAllImmunizingAgents(driver, properties, test);
						test.pass(action + " - selected [" + inputdata + "]");
					
				}else {
					select_List(ImmunizingAgentList,inputdata, properties);
					//if (PR2005Page.ve.verifyText_ImmunizingAgentList(inputdata)) {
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
	
	public static void SelectAllImmunizingAgents(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.PR2005Page PR2005Page = (pageObjects.PEAR.PR2005Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2005Page.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);
		
			action = "PR2005 [All ImmunizingAgents Link]";
			
			if (PR2005Page.verifyPresent_ImmunizingAgentSelectAllLink(driver, properties)!= null) {
				PR2005Page.click_ImmunizingAgentSelectAllLink(properties);
				test.pass(action + " - clicked");				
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
	
	public static void ClickNext(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.PR2005Page PR2005Page = (pageObjects.PEAR.PR2005Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2005Page.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);
		
			action = "PR2005 [Next Button]";
			
			if (PR2005Page.verifyPresent_NextButton(driver, properties) != null) {
				PR2005Page.click_NextButton(properties);
				test.pass(action + " - clicked");				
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
	
	public static void FillAdministeredDateFrom(WebDriver driver, Properties properties, ExtentTest test, String expectedValue) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.PR2005Page PR2005Page = (pageObjects.PEAR.PR2005Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2005Page.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);
		
			action = "PR2005 [AdministeredDateFrom TextBox]";
			if (PR2005Page.verifyPresent_AdministeredDateFromTextBox(driver, properties) != null) {
				if(!expectedValue.equalsIgnoreCase("NA")) {
					PR2005Page.fill_AdministeredDateFromTextBox(expectedValue, properties.waitShort);
					
					if(PR2005Page.verifyAttribute_AdministeredDateFromHidenTextBox("value", expectedValue)) {
						test.pass(action + " - filled [" + expectedValue + "]");
					}else {
						test.fail(action + " - not filled [" + expectedValue + "]");
					}
				}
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
	
	public static void FillAdministeredDateTo(WebDriver driver, Properties properties, ExtentTest test, String expectedValue) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.PR2005Page PR2005Page = (pageObjects.PEAR.PR2005Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2005Page.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);
		
			action = "PR2005 [AdministeredDateTo TextBox]";
			if (PR2005Page.verifyPresent_AdministeredDateToTextBox(driver, properties) != null) {
				if(!expectedValue.equalsIgnoreCase("NA")) {
					PR2005Page.fill_AdministeredDateToTextBox(expectedValue, properties.waitShort);
					
					if(PR2005Page.verifyAttribute_AdministeredDateToHidenTextBox("value", expectedValue)) {
						test.pass(action + " - filled [" + expectedValue + "]");
					}else {
						test.fail(action + " - not filled [" + expectedValue + "]");
					}
				}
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
	
	public static void RunReport(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.PR2005Page PR2005Page = (pageObjects.PEAR.PR2005Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2005Page.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);
		
			action = "PR2005 [OK Button]";
			
			if (PR2005Page.verifyPresent_OKButton(driver, properties)!= null) {
				PR2005Page.click_OKButton(properties);
				test.pass(action + " - clicked");				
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
	
	public static void ValidatePR2005ReportOutputPage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
		String action = "";
		boolean isPass = true;
		try {			
			
			pageObjects.PEAR.PR2005Page PR2005Page = (pageObjects.PEAR.PR2005Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2005Page.PAGE, driver);

			action = "PR2005Page [LegalFooter Label]";
			if (PR2005Page.verifyPresent_Report_LegalFooterLabel(driver, properties) != null) {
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
	
	public static void NavigatePR2006(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.PR2005Page PR2005Page = (pageObjects.PEAR.PR2005Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2005Page.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);
		
			action = "PR2005 [PR2006 Link]";
			
			if (PR2005Page.verifyPresent_Report_PR2006Link(driver, properties) != null) {
				PR2005Page.click_Report_PR2006Link(properties);
				test.pass(action + " - clicked");				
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
	
	public static void NavigateBottomOptional(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.PR2005Page PR2005Page = (pageObjects.PEAR.PR2005Page) BasePage
					.getWebPage(pageObjects.PEAR.PR2005Page.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);
		
			action = "PR2005 [Bottom Link]";
			
			if (PR2005Page.verifyPresent_BottomLink(driver, properties) != null) {
				PR2005Page.click_BottomLink(properties);
				test.pass(action + " - clicked");				
			}else {
				test.pass(action + " - missing; single page");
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
