package appModules.PEAR;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class PEARWelcomePageAction extends BaseAction{	
	public static void navigateWelcomePage(WebDriver driver,Properties properties, ExtentTest test, String URL) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			pageObjects.PEAR.WelcomePage WelcomePage = (pageObjects.PEAR.WelcomePage) BasePage
					.getWebPage(pageObjects.PEAR.WelcomePage.PAGE, driver);
			  
			  action = "PEAR [WelcomePage - Header]";
			  driver.navigate().to(URL);

	 		  if(WelcomePage.verifyPresent_TitleLabel(driver, properties)!= null){	
				  test.pass(action + " - navigated [" + URL + "]");
			  }else{
				  test.fail(action + " - cannot navigate [" + URL + "]");
			  }
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void ValidateWelcomePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			//String PageSource = driver.getPageSource();
			////System.out.println("PR2005Page PageSource:" + PageSource);
			//test.info("WelcomePage PageSource:" + PageSource);
			
			pageObjects.PEAR.WelcomePage WelcomePage = (pageObjects.PEAR.WelcomePage) BasePage
					.getWebPage(pageObjects.PEAR.WelcomePage.PAGE, driver);

			action = "WelcomePage [TitleLabel]";
			if (WelcomePage.verifyPresent_TitleLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "WelcomePage [HomeButton]";
			if (WelcomePage.verifyPresent_HomeButton(driver, properties) != null) {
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
	
	public static void NavigateTeamContent(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.WelcomePage WelcomePage = (pageObjects.PEAR.WelcomePage) BasePage
					.getWebPage(pageObjects.PEAR.WelcomePage.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);
			action = "PEAR Welcome Page [Teamcontent Button]";
			if (WelcomePage.verifyPresent_TeamcontentButton(driver, properties) != null) {
				WelcomePage.click_TeamcontentButton(properties);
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
	
	public static void NavigatePEAR(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.WelcomePage WelcomePage = (pageObjects.PEAR.WelcomePage) BasePage
					.getWebPage(pageObjects.PEAR.WelcomePage.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);
			action = "PEAR Welcome Page [PEAR Button]";
			if (WelcomePage.verifyPresent_PEARButton(driver, properties) != null) {
				WelcomePage.click_PEARButton(properties);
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
	
	public static void NavigateIMMUNIZATION(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.WelcomePage WelcomePage = (pageObjects.PEAR.WelcomePage) BasePage
					.getWebPage(pageObjects.PEAR.WelcomePage.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);
			action = "PEAR Welcome Page [IMMUNIZATION Button]";
			if (WelcomePage.verifyPresent_IMMUNIZATIONButton(driver, properties) != null) {
				WelcomePage.click_IMMUNIZATIONButton(properties);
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
	
	public static void NavigateStandardReportsIMM(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.WelcomePage WelcomePage = (pageObjects.PEAR.WelcomePage) BasePage
					.getWebPage(pageObjects.PEAR.WelcomePage.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);
			action = "PEAR Welcome Page [StandardReportsIMM Button]";
			if (WelcomePage.verifyPresent_StandardReportsIMMButton(driver, properties) != null) {
				WelcomePage.click_StandardReportsIMMButton(properties);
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
	
	public static void NavigateTeamContentToStandardReportsIMM(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			
			// TimeUnit.MILLISECONDS);
			action = "NavigateTeamContent";
			PEARWelcomePageAction.NavigateTeamContent(driver, properties, test);
			
			if (test.getStatus() == Status.PASS) {
				action = "NavigatePEAR";
				PEARWelcomePageAction.NavigatePEAR(driver, properties, test);				
			}	

			if (test.getStatus() == Status.PASS) {
				action = "NavigateIMMUNIZATION";
				PEARWelcomePageAction.NavigateIMMUNIZATION(driver, properties, test);		
			}	
			
			if (test.getStatus() == Status.PASS) {
				action = "NavigateStandardReportsIMM";
				PEARWelcomePageAction.NavigateStandardReportsIMM(driver, properties, test);				
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
		}
	}
	
	public static void NavigatePR2005(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.WelcomePage WelcomePage = (pageObjects.PEAR.WelcomePage) BasePage
					.getWebPage(pageObjects.PEAR.WelcomePage.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);
			action = "PEAR Welcome Page [PR2005 Button]";
			if (WelcomePage.verifyPresent_PR2005Button(driver, properties) != null) {
				WelcomePage.click_PR2005Button(properties);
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

}
