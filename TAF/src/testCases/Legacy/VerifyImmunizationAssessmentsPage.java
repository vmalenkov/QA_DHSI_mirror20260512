package testCases.Legacy;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.Legacy.ImmunizationAssessmentsPageAction;
import pageObjects.Legacy.ImmunizationAssessmentsPage;
import utility.ScreenShot;

public class VerifyImmunizationAssessmentsPage {
	
	public static String VerifyImmunizationAssessmentsPageTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		 
		try {
 		    Boolean testPass = true;
 		    result = "Pass";
 		   ImmunizationAssessmentsPageAction.ClickImmunizationAssessmentsButtonn(driver);
 		   if(ImmunizationAssessmentsPage.ImmunizationHistoryText(driver).getText().contains("Immunization History") &&
 			  ImmunizationAssessmentsPage.ForecastByAgentText(driver).getText().contains("Forecast by Agent") &&
 			  ImmunizationAssessmentsPage.ForecastByDisease(driver).getText().contains("Forecast by Disease"))
			    {
			       test.pass("Immunization Assessments Page displays correctly");
			    }
			    else
			    {
		           test.fail("Immunization Assessments page is not displays correctly");
		           testPass = false;
		           ScreenShot.TakeScreenShot(driver, reportFolder + "/" + "ImmunizationAssessmentsPage1.png");
		           test.addScreenCaptureFromPath("ImmunizationAssessmentsPage1.png");
			    } 
 		  
			    if(!testPass)
			    {
			    	result = "Fail";
			    }
		     }catch (Exception e) {
   			        test.log(Status.ERROR, "Error to navigate to Alerts page");
   			        result = "Fail";
   			        ScreenShot.TakeScreenShot(driver, reportFolder + "/" + "ImmunizationAssessmentsPage.png");
		            test.addScreenCaptureFromPath("ImmunizationAssessmentsPage.png");
   		}
		return result; 
	
	}

}
