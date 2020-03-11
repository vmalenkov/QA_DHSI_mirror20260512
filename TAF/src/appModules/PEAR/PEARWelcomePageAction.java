package appModules.PEAR;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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
			if (WelcomePage.verifyPresent_TeamcontentLink(driver, properties) != null) {
				WelcomePage.click_TeamcontentLink(properties);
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
			if (WelcomePage.verifyPresent_PEARLink(driver, properties) != null) {
				WelcomePage.click_PEARLink(properties);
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
			if (WelcomePage.verifyPresent_IMMUNIZATIONLink(driver, properties) != null) {
				WelcomePage.click_IMMUNIZATIONLink(properties);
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
			if (WelcomePage.verifyPresent_StandardReportsIMMLink(driver, properties) != null) {
				WelcomePage.click_StandardReportsIMMLink(properties);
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
			pageObjects.PEAR.WelcomePage WelcomePage = (pageObjects.PEAR.WelcomePage) BasePage
					.getWebPage(pageObjects.PEAR.WelcomePage.PAGE, driver);
			
			// TimeUnit.MILLISECONDS);
			if(WelcomePage.verifyPresent_TeamcontentSubMenuLink(driver, properties)==null) {
			action = "NavigateTeamContent";
			PEARWelcomePageAction.NavigateTeamContent(driver, properties, test);
			}
							
			if (test.getStatus() == Status.PASS) {
				action = "NavigatePEAR";
				PEARWelcomePageAction.NavigatePEAR(driver, properties, test);				
			}	
			Thread.sleep(properties.waitShort);	
			if (test.getStatus() == Status.PASS) {
				action = "NavigateIMMUNIZATION";
				PEARWelcomePageAction.NavigateIMMUNIZATION(driver, properties, test);		
			}	
			Thread.sleep(properties.waitShort);	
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
	
	public static void NavigateStandardReportsIMMToTeamContent(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.WelcomePage WelcomePage = (pageObjects.PEAR.WelcomePage) BasePage
					.getWebPage(pageObjects.PEAR.WelcomePage.PAGE, driver);

			// TimeUnit.MILLISECONDS);
			action = "NavigateTeamContent";
			PEARWelcomePageAction.NavigateTeamContent(driver, properties, test);

			if (test.getStatus() == Status.PASS) {
				if (WelcomePage.verifyPresent_StandardReportsIMMLabel(driver, properties) != null) {
					action = "Previous Button";
					WelcomePage.click_PreviousLink(properties);
					test.pass(action + " - clicked");
				}
			}
			
			if (test.getStatus() == Status.PASS) {
				if (WelcomePage.verifyPresent_IMMUNIZATIONLabel(driver, properties) != null) {
					action = "Previous Button";
					WelcomePage.click_PreviousLink(properties);
					test.pass(action + " - clicked");
				}
			}
			
			if (test.getStatus() == Status.PASS) {
				if (WelcomePage.verifyPresent_PEARLabel(driver, properties) != null) {
					action = "Teamcontent SubMenu Link";
					WelcomePage.click_TeamcontentSubMenuLink(properties);
					test.pass(action + " - clicked");
				}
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
			action = "PEAR Welcome Page [PR2005 Link]";
			if (WelcomePage.verifyPresent_PR2005Link(driver, properties) != null) {
				WelcomePage.click_PR2005Link(properties);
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
	
	public static void NavigatePR2001(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.WelcomePage WelcomePage = (pageObjects.PEAR.WelcomePage) BasePage
					.getWebPage(pageObjects.PEAR.WelcomePage.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(properties.waitImplicit.waitShort, TimeUnit.MILLISECONDS);
			action = "PEAR Welcome Page [PR2001 Link]";
			int retry = 0;
			while (WelcomePage.verifyPresent_PR2001Link(driver, properties) == null || ++retry <= properties.numberOfRetries) {
				Thread.sleep(properties.waitShort);
			}
			if (WelcomePage.verifyPresent_PR2001Link(driver, properties) != null) {
				WelcomePage.click_PR2001Link(properties);
				test.pass(action + " - clicked");
			}else {
				test.fail(action + " - missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			 //driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,	 TimeUnit.MILLISECONDS);
		}
	}	
	
	public static void ModalWait(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.WelcomePage WelcomePage = (pageObjects.PEAR.WelcomePage) BasePage
					.getWebPage(pageObjects.PEAR.WelcomePage.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(Properties.waitShort,
			// TimeUnit.MILLISECONDS);
			action = "PEAR Welcome Page [ModalWait]";
			//WelcomePage.verifyPresent_modalWaitPageWebElement(driver, properties) ;
			int cnt = 0;
			while(WelcomePage.verifyPresent_modalWaitPageWebElement(driver, properties)!=null && ++cnt<=properties.numberOfRetries) {
				Thread.sleep(properties.waitShort);
				System.out.println("wait....");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			// driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,
			// TimeUnit.MILLISECONDS);
		}
	}
	
	public static void NavigatePreviousReport(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.WelcomePage WelcomePage = (pageObjects.PEAR.WelcomePage) BasePage
					.getWebPage(pageObjects.PEAR.WelcomePage.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(properties.waitImplicit.waitShort, TimeUnit.MILLISECONDS);
			action = "PEAR Welcome Page [PreviousReport Button]";
			if (WelcomePage.verifyPresent_PreviousReportButton(driver, properties) != null) {
				WelcomePage.click_PreviousReportButton(properties);
				test.pass(action + " - clicked");
			}else {
				test.fail(action + " - missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			 //driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,	 TimeUnit.MILLISECONDS);
		}
	}
	
	public static void NavigateReportFrame(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.WelcomePage WelcomePage = (pageObjects.PEAR.WelcomePage) BasePage
					.getWebPage(pageObjects.PEAR.WelcomePage.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(properties.waitImplicit.waitShort, TimeUnit.MILLISECONDS);
			action = "PEAR Welcome Page [Report Frame]";
			WebElement reportFrame = WelcomePage.verifyPresent_ReportFrameWebElement(driver, properties);
			if (reportFrame != null) {
				driver.switchTo().frame(reportFrame);
				test.pass(action + " - switched");
			}else {
				test.fail(action + " - missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			 //driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,	 TimeUnit.MILLISECONDS);
		}
	}
	
	public static void NavigateRunAs(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.WelcomePage WelcomePage = (pageObjects.PEAR.WelcomePage) BasePage
					.getWebPage(pageObjects.PEAR.WelcomePage.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(properties.waitImplicit.waitShort, TimeUnit.MILLISECONDS);
			action = "PEAR Welcome Page [RunAs Button]";
			WebElement we = WelcomePage.verifyPresent_RunAsButton(driver, properties);
			if (we != null) {
				we.click();
				test.pass(action + " - clicked");
			}else {
				test.fail(action + " - missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			 //driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,	 TimeUnit.MILLISECONDS);
		}
	}
	
	public static void NavigateResetPrompt(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.PEAR.WelcomePage WelcomePage = (pageObjects.PEAR.WelcomePage) BasePage
					.getWebPage(pageObjects.PEAR.WelcomePage.PAGE, driver);

			// driver.manage().timeouts().implicitlyWait(properties.waitImplicit.waitShort, TimeUnit.MILLISECONDS);
			action = "PEAR Welcome Page [ResetPrompt Button]";
			WebElement we = WelcomePage.verifyPresent_ResetPromptButton(driver, properties);
			if (we != null) {
				we.click();
				test.pass(action + " - clicked");
			}else {
				test.fail(action + " - missing");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			 //driver.manage().timeouts().implicitlyWait(Properties.waitImplicit,	 TimeUnit.MILLISECONDS);
		}
	}

}
