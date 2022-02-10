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
import appModules.CPP.CPPCancelAppointmentPageActions;
import appModules.CPP.CPPChooseServicePageActions;
import appModules.CPP.CPPHomePageActions;
import appModules.CPP.CPPSecondDosePageActions;
import testCases.BaseTestCase;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class CPPCancelAppointment extends BaseTestCase{
	public String cancelAppointment(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws IOException {
		String action = "Cancel appointment";
		try {
			result = "Pass";
			CPPCancelAppointmentPageActions.cancelAppointment(driver, properties, test);
			//CPPSecondDosePageActions.bookSecondDose(driver, properties, test);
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
