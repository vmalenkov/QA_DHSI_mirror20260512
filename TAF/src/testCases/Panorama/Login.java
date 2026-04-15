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
import appModules.eHealthPortal.eHealthPortalAction;
import testCases.BaseTestCase;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class Login extends BaseTestCase{
	public String Login_Any(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "Login Any";
		try {
			// Thread.sleep(60000);
			result = "Pass";
			
			switch (properties.environment) {
			case "PROD":
			//case "TRAIN":
				result  = Login_PROD(driver, properties, ExcelUtils, dataRowNumber, report, test, result, reportFolder);
				break;
			case "PPE":
				result  = Login_PPE(driver, properties, ExcelUtils, dataRowNumber, report, test, result, reportFolder);
				break;	
			case "PPECl":
				result  = Login_PPECl(driver, properties, ExcelUtils, dataRowNumber, report, test, result, reportFolder);
				break;
			case "PRODCl":
			//case "TRAIN":
				result  = Login_PRODCl(driver, properties, ExcelUtils, dataRowNumber, report, test, result, reportFolder);
				break;
			case "PPE-MNL":
			case "PROD-MNL":
			case "TRAIN":
				result  = Login_PRODMNL(driver, properties, ExcelUtils, dataRowNumber, report, test, result, reportFolder);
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
	
	public String Login_PRODMNL(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "LoginPage [eHealth Portal URL]";
			// driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1,
			// 3));
			driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));//.navigate().to

			BaseAction.closeAlert(driver, properties);
			BaseAction.closeAlert(driver, properties);
			BaseAction.closeAlert(driver, properties);
			
//			try {
//				appModules.BaseAction.clickOverridelink(driver);
//			} catch (UnhandledAlertException f) {
//			    try {
//			        Alert alert = driver.switchTo().alert();
//			        String alertText = alert.getText();
//			        System.out.println("Alert data: " + alertText);
//			        alert.accept();
//			    } catch (NoAlertPresentException e) {
//			        e.printStackTrace();
//			    }
//			}
//
//			appModules.eHealthPortal.eHealthPortalAction.LoginPROD(driver, properties,test,
//					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2),
//					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
//
//			appModules.BaseAction.clickOverridelink(driver);

			// TODO: TERMS OF ACCESS AND USE
		//	appModules.Panorama.TermsOfAccessAction.agreeToTermsOfAccess(driver, test);
		//	Thread.sleep(Properties.waitShort);
			
			//TODO: manually enter token and confirm
			JFrame frame = new JFrame();
            frame.setVisible(true);
            frame.toFront();
            frame.setAlwaysOnTop(true);
			JOptionPane.showMessageDialog(frame, "Enter Credentials, PIN/Token, and confirm", "Authentication", JOptionPane.INFORMATION_MESSAGE);
			frame.setVisible(false);
            frame.dispose();
            
          //AK 07 June 2018 for new eHO portal
			//for(String winHandle : driver.getWindowHandles()){
			//    driver.switchTo().window(winHandle);
			//}
			// Switch window: Panorama-IMMU-AUP
			action = "LoginPage [eHealth Portal - Panorama Window]";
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
	
	public String Login_PRODCl(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "LoginPage_PRODCl [eHealth Portal URL]";
			
			driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));//.navigate().to

		/*	appModules.eHealthPortal.eHealthPortalAction.LoginPPECl(driver, properties,test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3)); */
            //Manually enter security questions
			eHealthPortalAction.flowPauseForManualEntry();
			
            action = "LoginPage_PRODCl [eHealth Portal - Panorama Window]";
			if (appModules.BaseAction.waitForWindow(driver,"panorama|trpanoramadhir.prod",properties)) {    //for PROD
			//	if (appModules.BaseAction.waitForWindow(driver,"trpanoramadhir.prod",properties)) {  //for TRAIN
				test.pass(action + " - switch");
			} else {
				throw new Exception(action);
			};            
			// SecurityWeb/Portal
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
	
	public String Login_PPECl(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "";
		try {
			// Thread.sleep(60000);
			result = "Pass";

			action = "LoginPage_PPECl [eHealth Portal URL]";
			
			driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));//.navigate().to

			appModules.eHealthPortal.eHealthPortalAction.LoginPPECl(driver, properties,test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 7),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 8));
            
            action = "LoginPage_PPECl [eHealth Portal - Panorama Window]";
			if (appModules.BaseAction.waitForWindow(driver,"panorama|trpanoramadhir.prod",properties)) {    //for PROD
			//	if (appModules.BaseAction.waitForWindow(driver,"trpanoramadhir.prod",properties)) {  //for TRAIN
				test.pass(action + " - switch");
			} else {
				throw new Exception(action);
			};            
			// SecurityWeb/Portal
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
			driver.manage().deleteAllCookies();		
			driver.get("javascript:localStorage.clear();");
			driver.get(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1));//.navigate().to

			BaseAction.closeAlert(driver, properties);
			BaseAction.closeAlert(driver, properties);
			BaseAction.closeAlert(driver, properties);
			
			Thread.sleep(properties.waitShort);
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
			try {
			appModules.eHealthPortal.eHealthPortalAction.LoginPPE(driver, properties, test,
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2),
					ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3));
			} catch (UnhandledAlertException | NoAlertPresentException | InterruptedException f) {
				System.out.println("execption");
			}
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
			// Thread.sleep(60000);
			result = "Pass";
			properties.host = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1).split("/")[0];
			properties.user = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 2);
			properties.psw = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3);
			
			action = "LoginPage_DTE [Navigate to " + ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1) + " with User Name and Password]";
			
			String URL = "https://" + properties.user 
									+ ":"
									+ properties.psw
									+ "@" 
									+ ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 1);
			
			try {
			driver.get(URL);
			if (Util.isAlertPresent(driver)) {
				System.out.println(Util.isAlertPresent(driver));
				driver.switchTo().alert().accept();
				Thread.sleep(properties.waitLong);
			}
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
}
