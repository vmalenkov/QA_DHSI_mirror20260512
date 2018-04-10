package testCases.Legacy;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import pageObjects.Legacy.DemographicsPage;
import utility.ScreenShot;

public class VerifyDemographicsPage {
	public static String VerifyDemographicsPageTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		 
		try {
 		    Boolean testPass = true;
 		    result = "Pass";
 		   if(DemographicsPage.DemographicsPageTitle(driver).getText().contains("Demographics") &&
 		      DemographicsPage.DemographicsPageClientID(driver).getText().contains("Client ID") &&
 		      DemographicsPage.DemographicsPageDOB(driver).getText().contains("Date of Birth") && 
 		      DemographicsPage.DemographicsPageName(driver).getText().contains("Name") &&
 		      DemographicsPage.DemographicsPageGender(driver).getText().contains("Gender") &&
 		      DemographicsPage.DemographicsPageHCN(driver).getText().contains("Health Card No.") &&
 		      DemographicsPage.DemographicsPageAddress(driver).getText().contains("Address"))
			    {
			       test.pass("Demographics page displays correctly");
			    }
			    else
			    {
		           test.fail("Demographics page not displays correctly");
		           testPass = false;
		           ScreenShot.TakeScreenShot(driver, reportFolder + "/" + "DemographicsPage1.png");
		           test.addScreenCaptureFromPath("DemographicsPage1.png");
			    } 
			    if(!testPass)
			    {
			    	result = "Fail";
			    }
		     }catch (Exception e) {
   			        test.log(Status.ERROR, "Error to navigate to Demographics page");
   			        result = "Fail";
   			        ScreenShot.TakeScreenShot(driver, reportFolder + "/" + "DemographicsPage.png");
		            test.addScreenCaptureFromPath("DemographicsPage.png");
   		}
		return result; 
	
	}
}
