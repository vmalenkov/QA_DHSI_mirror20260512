package testCases.Legacy;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import pageObjects.Legacy.ClinicListPage;
import utility.ScreenShot;


public class VerifyClinicListPage {
	public static String VerifyClinicListPageTest(WebDriver driver,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		 
		try {
			//driver.findElement(By.xpath("//XCUIElementTypeTable/XCUIElementTypeCell/XCUIElementTypeButton[2]")).click();
 		   //Thread.sleep(5000);
 		    Boolean testPass = true;
 		    result = "Pass";
 		    if(ClinicListPage.SharingButton(driver).getText().contains("Sharing OFF") &&
 		       ClinicListPage.titleClinics(driver).getText().contains("Clinics"))
			    {
			       test.pass("Clinic list page is loaded correctly");
			    }
			    else
			    {
		           test.fail("Clinic list page is not loaded correctly");
		           testPass = false;
		           ScreenShot.TakeScreenShot(driver, reportFolder + "/" + "ClinciListPage1.png");
		           test.addScreenCaptureFromPath("ClinciListPage1.png");
			    }
 		   if(ClinicListPage.IDButton(driver).getText().contains("ID") &&
 			  ClinicListPage.TitleButton(driver).getText().contains("TITLE") &&
 			  ClinicListPage.ShareableButton(driver).getText().contains("SHAREABLE") && 
 			  ClinicListPage.DatesButton(driver).getText().contains("DATE(S)") &&
 			  ClinicListPage.ClientsButton(driver).getText().contains("CLIENTS") &&
 			  ClinicListPage.DownloadedButton(driver).getText().contains("DOWNLOADED") &&
 			  ClinicListPage.StatusButton(driver).getText().contains("STATUS"))
			    {
			       test.pass("Clinic list table header is correct");
			    }
			    else
			    {
		           test.fail("Clinic list table header is not correct");
		           testPass = false;
		           ScreenShot.TakeScreenShot(driver, reportFolder + "/" + "ClinciListPage2.png");
		           test.addScreenCaptureFromPath("ClinciListPage2.png");
			    } 
 		        
			    //Thread.sleep(30000);
			
			    if(!testPass)
			    {
			    	result = "Fail";
			    }
		     }catch (Exception e) {
   			        test.log(Status.ERROR, "Error to navigate to Clinics list page");
   			        result = "Fail";
   			        ScreenShot.TakeScreenShot(driver, reportFolder + "/" + "ClinciListPage.png");
		            test.addScreenCaptureFromPath("ClinciListPage.png");
   		}
		return result; 
	
	}

}
