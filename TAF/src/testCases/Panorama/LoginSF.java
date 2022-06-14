package testCases.Panorama;

import java.io.IOException;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.UnhandledAlertException;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import pageObjects.Panorama.PanoramaSF;
import pageObjects.Panorama.PanoramaSFAPPs;
import pageObjects.Panorama.SecurityWebPortalPage;
import testCases.BaseTestCase;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class LoginSF extends BaseTestCase{
	public static boolean isLoggedIn = false;
	public String Login_Any(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "Login Any";
		try {
			// Thread.sleep(60000);
			result = "Pass";
			
			switch (properties.environment) {
			case "PROD":
			case "TRAIN":
				result  = Login_PROD(driver, properties, ExcelUtils, dataRowNumber, report, test, result, reportFolder);
				break;
			case "PPE":
				result  = Login_PPE(driver, properties, ExcelUtils, dataRowNumber, report, test, result, reportFolder);
				break;	
			case "DTE":
				result  = Login_DTE(driver, properties, ExcelUtils, dataRowNumber, report, test, result, reportFolder);
				break;
			default:
				if(properties.environment.toUpperCase().indexOf("QA")>-1) {
					result  = Login_DTE(driver, properties, ExcelUtils, dataRowNumber, report, test, result, reportFolder);
				}else {
					test.fail(action + " - ENV is not implemented [" + properties.environment +"]");
					result = "Fail";
				}
			}
			
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;

	}
	public String Login_PROD(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "LoginPage_PROD [eHealth Portal URL]";
			// driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,
			// 3));
			driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));//.navigate().to

			BaseAction.closeAlert(driver, properties);
			BaseAction.closeAlert(driver, properties);
			BaseAction.closeAlert(driver, properties);
			
			try {
				appModules.BaseAction.clickOverridelink(driver);
			} catch (UnhandledAlertException f) {
			    try {
			        Alert alert = driver.switchTo().alert();
			        String alertText = alert.getText();
			        System.out.println("Alert data: " + alertText);
			        alert.accept();
			    } catch (NoAlertPresentException e) {
			        e.printStackTrace();
			    }
			}

			appModules.eHealthPortal.eHealthPortalAction.LoginPROD(driver, properties,test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));

			appModules.BaseAction.clickOverridelink(driver);

			// TODO: TERMS OF ACCESS AND USE
		//	appModules.Panorama.TermsOfAccessAction.agreeToTermsOfAccess(driver, test);
		//	Thread.sleep(Properties.waitShort);
			
			//TODO: manually enter token and confirm
			JFrame frame = new JFrame();
            frame.setVisible(true);
            frame.toFront();
            frame.setAlwaysOnTop(true);
			JOptionPane.showMessageDialog(frame, "Enter PIN/Token and confirm", "Authentication", JOptionPane.INFORMATION_MESSAGE);
			frame.setVisible(false);
            frame.dispose();
            
          //AK 07 June 2018 for new eHO portal
			//for(String winHandle : driver.getWindowHandles()){
			//    driver.switchTo().window(winHandle);
			//}
			// Switch window: Panorama-IMMU-AUP
			action = "LoginPage_PROD [eHealth Portal - Panorama Window]";
			if (appModules.BaseAction.waitForWindow(driver,"panorama|trpanoramadhir.prod",properties)) {    //for PROD
			//	if (appModules.BaseAction.waitForWindow(driver,"trpanoramadhir.prod",properties)) {  //for TRAIN
				test.pass(action + " - switch");
			} else {
				throw new Exception(action);
			};            
			// TODO: SecurityWeb/Portal
			appModules.Panorama.SecurityWebPortalAction.SubmitOrgAndRole(driver, properties ,test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5));
			//uncommented AK 20June2020 for GDC
			//properties.host = "www.panorama.prod.ehealthontario.ca:8005";
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;

	}
	
	public String Login_PPE(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "LoginPage_PPE [eHealth Portal URL]";
			// driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,
			// 3));
			driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));//.navigate().to

			BaseAction.closeAlert(driver, properties);
			BaseAction.closeAlert(driver, properties);
			BaseAction.closeAlert(driver, properties);
			
			try {
				appModules.BaseAction.clickOverridelink(driver);
			} catch (UnhandledAlertException f) {
			    try {
			        Alert alert = driver.switchTo().alert();
			        String alertText = alert.getText();
			        System.out.println("Alert data: " + alertText);
			        alert.accept();
			    } catch (NoAlertPresentException e) {
			        e.printStackTrace();
			    }
			}

			appModules.eHealthPortal.eHealthPortalAction.LoginPPE(driver, properties, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));

			// Switch window: Panorama-IMMU-AUP
			action = "LoginPage_PPE [eHealth Portal - Panorama Window]";
			if (appModules.BaseAction.switchToWindow(driver, "panorama.*\\.ppe\\.ehealthontario\\.ca",properties)) {
				test.pass(action + " - switch");
			} else {
				throw new Exception(action);
			}; 
			//AK 07 June 2018 for new eHO portal
			//for(String winHandle : driver.getWindowHandles()){
			//    driver.switchTo().window(winHandle);
			//}

			appModules.BaseAction.clickOverridelink(driver);

			// TODO: TERMS OF ACCESS AND USE
			//appModules.Panorama.TermsOfAccessAction.agreeToTermsOfAccess(driver, test);
			//Thread.sleep(Properties.waitLong*2);
			// TODO: SecurityWeb/Portal
			appModules.Panorama.SecurityWebPortalAction.SubmitOrgAndRole(driver, properties, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5));
           // Properties.host = "www.panoramadhir.ppe.ehealthontario.ca:8005";
            properties.user = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4);
            properties.psw = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5);
            
			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;

	}
	
	public String Login_DTE(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		
		try {
			pageObjects.Panorama.PanoramaSF panoramaSF = (PanoramaSF)BasePage.getWebPage(pageObjects.Panorama.PanoramaSF.PAGE,driver );
			// Thread.sleep(60000);
			result = "Pass";
//			properties.host = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1).split("/")[0];
            String user = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2);
            String psw = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3);
			
			action = "LoginPage_DTE [Navigate to " + ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1) + " with User Name and Password]";
			
			String URL = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1);
			
			try {
			driver.get(URL);
			verifyPanoramaSFPage(driver, properties, test);
			selectTermsOfUse(driver, properties, test);
			//login using Covax UAT credentials
			covaxLogin(driver,properties, test, user, psw);
			verifyPanoramaSFAPPsPage(driver, properties, test);
			Thread.sleep(properties.waitShort);
			}catch(Exception ex) {
				if( JOptionPane.showConfirmDialog(null, "Something wrong with login. Try manually!", "InfoBox: ", JOptionPane.YES_OPTION) != 0) {
					throw ex;
				}
			}
			
			action = "Security Web Portal [Verify Page]";
			appModules.Panorama.SecurityWebPortalAction.ValidateSecurityWebPortalPage(driver, properties, test);
			
			// TODO: SecurityWeb/Portal
			appModules.Panorama.SecurityWebPortalAction.SubmitOrgAndRole(driver, properties, test,
								ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4),
								ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5));				


			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
			
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;

	}
	
public static void verifyPanoramaSFPage(WebDriver driver, Properties properties, ExtentTest test) {
		
		String action = "";
		try {
			action = "Verrify Panorama SF home page loaded";
			pageObjects.Panorama.PanoramaSF panoramaSF = (PanoramaSF)BasePage.getWebPage(pageObjects.Panorama.PanoramaSF.PAGE,driver );
			if(panoramaSF.verifyPresent_TitleLabel(driver, properties)!=null) {
				if(panoramaSF.verifyText_TitleLabel(panoramaSF.defaultvalue_TitleLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + panoramaSF.getText_TitleLabel() 
					  				+ "] doesn't match expected [" + panoramaSF.defaultvalue_TitleLabel() + "]");
				  }
				 
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static void selectTermsOfUse(WebDriver driver, Properties properties, ExtentTest test) {
		String action = "";
		try {
			pageObjects.Panorama.PanoramaSF panoramaSF = (PanoramaSF)BasePage.getWebPage(pageObjects.Panorama.PanoramaSF.PAGE,driver );
			action = "Select Terms of Use and clikc continue";
			if(panoramaSF.verifyPresent_TermsOfUseLabel(driver, properties)!=null) {
				panoramaSF.click_TermsOfUseLabel(properties);
				panoramaSF.click_GlobalLoginButton(properties);
				//Thread.sleep(properties.waitLong * 10);
				  test.pass(action);
				  
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
public static void verifyPanoramaSFAPPsPage(WebDriver driver, Properties properties, ExtentTest test) {
		
		String action = "";
		try {
			action = "Verrify Panorama SF APPs page loaded";
			pageObjects.Panorama.PanoramaSFAPPs panoramaSFAPPs = (PanoramaSFAPPs)BasePage.getWebPage(pageObjects.Panorama.PanoramaSFAPPs.PAGE,driver);
			if(panoramaSFAPPs.verifyPresent_TitleLabel(driver, properties)!=null) {
				if(panoramaSFAPPs.verifyText_TitleLabel(panoramaSFAPPs.defaultvalue_TitleLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + panoramaSFAPPs.getText_TitleLabel() 
					  				+ "] doesn't match expected [" + panoramaSFAPPs.defaultvalue_TitleLabel() + "]");
				  }
				 
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Click Panorama link";
			if(panoramaSFAPPs.verifyPresent_PanoramaLink(driver, properties)!=null) {
				panoramaSFAPPs.click_PanoramaLink(properties);
				test.pass(action);  
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

public static void covaxLogin(WebDriver driver,Properties properties, ExtentTest test, String user, String psw) throws Exception{
	String action = "";
	
	try{
		pageObjects.Panorama.PanoramaSFCovax panoramaSFCovax = (pageObjects.Panorama.PanoramaSFCovax)BasePage.getWebPage(pageObjects.Panorama.PanoramaSFCovax.PAGE, driver);
		pageObjects.Panorama.PanoramaSFAPPs panoramaSFAPPs = (PanoramaSFAPPs)BasePage.getWebPage(pageObjects.Panorama.PanoramaSFAPPs.PAGE,driver);
		action = "Login";
		if(!isLoggedIn) {
			EnterCredentialsAndLogin(panoramaSFCovax,new String[]{ user, psw},properties);
			if(properties.environment.equals("PROD")) {
				Util.fluentWait(driver, 60000, 2000, "//button[@class='slds-button slds-button_brand flow-button__FINISH']");
			}
			if(panoramaSFCovax.verifyPresent_AcceptPolicyButton(driver, properties)!=null)
				panoramaSFCovax.click_AcceptPolicyButton_JavascriptExecutor(driver, properties);
			Util.fluentWait(driver, 60000, 2000, "//h1[@id='support-choice_page_title']");
		}
		
		action = "Verify login is successfull";
		if(panoramaSFAPPs.verifyPresent_TitleLabel(driver, properties)!=null) {
			  test.pass(action);
			  isLoggedIn = true;
		  }else {
			  test.fail(action + " - not present");
		  }
	}catch (Exception e){
		test.fail(action + " - failed");
		throw e;
	}
}

public static void EnterCredentialsAndLogin(pageObjects.Panorama.PanoramaSFCovax panoramaSFCovax,String [] credentials, Properties properties) throws Exception{
	panoramaSFCovax.fill_UserNameTextBox(credentials[0],0);
	panoramaSFCovax.fill_PasswordTextBox(credentials[1],0);
	panoramaSFCovax.click_LogInButton(properties);
}

}
