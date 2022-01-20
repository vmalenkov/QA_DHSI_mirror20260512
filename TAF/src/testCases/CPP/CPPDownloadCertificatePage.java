package testCases.CPP;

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
import appModules.CPP.CPPChooseServicePageActions;
import appModules.CPP.CPPDownloadCertificatePageActions;
import appModules.CPP.CPPHomePageActions;
import testCases.BaseTestCase;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class CPPDownloadCertificatePage extends BaseTestCase{
	public String verifyDownloadCertificatePage(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "Verify download certificate page";
		try {
			result = "Pass";
			CPPChooseServicePageActions.downloadProof(driver, properties, test);
			CPPDownloadCertificatePageActions.verifyDownloadCertificatePage(driver, properties, test);
			CPPDownloadCertificatePageActions.getLastVaccineDate(driver, properties, test);
			CPPDownloadCertificatePageActions.backToMenu(driver, properties, test);
			if(test.getStatus() != Status.PASS){
				  result = "Fail";
			  }
		} catch (Exception e) {
			result = this.reportException(action, test, e, driver, properties, reportFolder);
		}
		Util.printLog(test,action + " - " + result,5,properties);
		return result;
	}
	
}
