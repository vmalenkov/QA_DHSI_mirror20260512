package testCases.Panorama;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.IOException;
//import java.util.concurrent.TimeUnit;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.UnhandledAlertException;
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.security.Credentials;
import org.openqa.selenium.security.UserAndPassword;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import testCases.BaseTestCase;
//import appModules.EnterPINAction;
//import pageObjects.EnterPINPage;
//import pageObjects.UserPolicyPage;
import utility.ExcelUtils;
import utility.Properties;
import utility.ScreenShot;
import utility.Util;

public class Login extends BaseTestCase{
	public String Login_PROD(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "LoginPage_PPE [eHealth Portal URL]";
			// driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,
			// 3));
			driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));//.navigate().to

			BaseAction.closeAlert(driver);
			BaseAction.closeAlert(driver);
			BaseAction.closeAlert(driver);
			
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

			appModules.eHealthPortal.eHealthPortalAction.LoginPROD(driver, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));

			// Switch window: Panorama-IMMU-AUP
<<<<<<< HEAD
			action = "LoginPage_PPE [eHealth Portal - Panorama Window]";
		
=======
		//	action = "LoginPage_PPE [eHealth Portal - Panorama Window]";
		//	if (appModules.BaseAction.waitForWindow(driver, "Panorama")) {
		//		test.pass(action + " - switch");
		//	} else {
		//		throw new Exception(action);
		//	};
			//AK 07 June 2018 for new eHO portal
			//for(String winHandle : driver.getWindowHandles()){
			//    driver.switchTo().window(winHandle);
			//}

			appModules.BaseAction.clickOverridelink(driver);
>>>>>>> branch 'master' of https://github.com/MOHLTC11/QA_DHSI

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
            
<<<<<<< HEAD
            	if (appModules.BaseAction.waitForWindow(driver, "panoramadhir.prod.ehealthontario.ca")) { //eas.ehealthontario.ca PanoramaIMMU-3.1-AUP
			test.pass(action + " - switch");
			} else {
				throw new Exception(action);
			};  
			//AK 07 June 2018 for new eHO portal
			//for(String winHandle : driver.getWindowHandles()){
			//    driver.switchTo().window(winHandle);
			//}
	
			appModules.BaseAction.clickOverridelink(driver);
=======
          //AK 07 June 2018 for new eHO portal
			for(String winHandle : driver.getWindowHandles()){
			    driver.switchTo().window(winHandle);
			}
>>>>>>> branch 'master' of https://github.com/MOHLTC11/QA_DHSI
            
			// TODO: SecurityWeb/Portal
			appModules.Panorama.SecurityWebPortalAction.SubmitOrgAndRole(driver, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5));

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5);
		return result;

	}
	public String Login_PPE(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "LoginPage_PPE [eHealth Portal URL]";
			// driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,
			// 3));
			driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));//.navigate().to

			BaseAction.closeAlert(driver);
			BaseAction.closeAlert(driver);
			BaseAction.closeAlert(driver);
			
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

			appModules.eHealthPortal.eHealthPortalAction.LoginPPE(driver, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));

			// Switch window: Panorama-IMMU-AUP
			action = "LoginPage_PPE [eHealth Portal - Panorama Window]";
		/*	if (appModules.BaseAction.switchToWindow(driver, "Panorama")) {
				test.pass(action + " - switch");
			} else {
				throw new Exception(action);
			}; */
			//AK 07 June 2018 for new eHO portal
			for(String winHandle : driver.getWindowHandles()){
			    driver.switchTo().window(winHandle);
			}

			appModules.BaseAction.clickOverridelink(driver);

			// TODO: TERMS OF ACCESS AND USE
			//appModules.Panorama.TermsOfAccessAction.agreeToTermsOfAccess(driver, test);
			//Thread.sleep(Properties.waitLong*2);
			// TODO: SecurityWeb/Portal
			appModules.Panorama.SecurityWebPortalAction.SubmitOrgAndRole(driver, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5));

			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5);
		return result;

	}
	
	public String Login_DTE(WebDriver driver, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";
			Properties.host = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1).split("/")[0];
			Properties.user = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2);
			Properties.psw = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3);
			
			action = "LoginPage_DTE [Navigate to " + ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1) + " with User Name and Password]";
			
			String URL = "https://" + Properties.user 
									+ ":"
									+ Properties.psw
									+ "@" 
									+ ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1);
					
			driver.get(URL);
			
			action = "Security Web Portal [Verify Page]";
			appModules.Panorama.SecurityWebPortalAction.ValidateSecurityWebPortalPage(driver, test);
			
			// TODO: SecurityWeb/Portal
			appModules.Panorama.SecurityWebPortalAction.SubmitOrgAndRole(driver, test,
								ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4),
								ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 5));				


			if (test.getStatus() != Status.PASS) {
				result = "Fail";
			}
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5);
		return result;

	}
}
