package testCases.Legacy;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.Legacy.AlertsPageAction;
import pageObjects.Legacy.AlertsPage;
import utility.ScreenShot;

public class VerifyAlertsPage {
	
	public static String VerifyAlertsPageTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		 
		try {
 		    Boolean testPass = true;
 		    result = "Pass";
 		    AlertsPageAction.ClickAlertButton(driver);
 		   if(AlertsPage.AlertButton(driver).getText().contains("2"))
			    {
			       test.pass("Alerts page displays correctly");
			    }
			    else
			    {
		           test.fail("Alerts page is not displays correctly");
		           testPass = false;
		           ScreenShot.TakeScreenShot(driver, reportFolder + "/" + "AlertsPage1.png");
		           test.addScreenCaptureFromPath("AlertsPage1.png");
			    } 
 		  
			    if(!testPass)
			    {
			    	result = "Fail";
			    }
		     }catch (Exception e) {
   			        test.log(Status.ERROR, "Error to navigate to Alerts page");
   			        result = "Fail";
   			        ScreenShot.TakeScreenShot(driver, reportFolder + "/" + "AlertsPage.png");
		            test.addScreenCaptureFromPath("AlertsPage.png");
   		}
		return result; 
	
	}

}
