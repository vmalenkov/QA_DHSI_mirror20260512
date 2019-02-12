package testCases.Legacy;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.Legacy.ClinicDetailsPageAction;
import appModules.Legacy.ClinicListPageAction;
import pageObjects.Legacy.ClinicDetailsPage;
import pageObjects.Legacy.ClinicListPage;
import pageObjects.Legacy.DemographicsPage;
import utility.ExcelUtils;
import utility.ScreenShot;

public class NavigateToClient {
	
	public static String NavigateToClientTest(WebDriver driver,ExcelUtils ExcelUtils,String dataRowNumber,ExtentReports report,ExtentTest test,String result, String reportFolder) throws IOException{
		try {
	    	   Boolean testPass = true;
		       result = "Pass";
		       String clinicID = null;
			   try {
				    clinicID = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber)-1, 2);
			       } catch (NumberFormatException e) {
				      // TODO Auto-generated catch block
				      e.printStackTrace();
			       } catch (Exception e) {
				     // TODO Auto-generated catch block
				      e.printStackTrace();
			       }
			   if(ClinicListPage.ClinicIDinList(driver, clinicID).getText().contains(clinicID))
			   {
				   test.pass("Clinic is in the list");
			   }
			   else
			    {
		           test.fail("Clinic is not in the list");
		           testPass = false;
		           ScreenShot.TakeScreenShot(driver, reportFolder + "/" + "NavigateToClient1.png");
		           test.addScreenCaptureFromPath("NavigateToClient1.png");
			    }
			   ClinicListPageAction.clickClinicIDinList(driver, clinicID);
			   Thread.sleep(6000);
			   if(!ClinicDetailsPage.FirstCellClinicDeatilsPage(driver).getText().equals(null))
		         {     
		    	    test.pass("Clinic list contains clients");
		         }
		       else
			     {
		    	    testPass = false;
		    	    test.log(Status.ERROR, "Clinic is not downloaded completely");
			        result = "Fail";
			        ScreenShot.TakeScreenShot(driver, reportFolder + "/" + "NavigateToClient2.png");
	                test.addScreenCaptureFromPath("NavigateToClient2.png");
			     }
			   ClinicDetailsPageAction.clickFirstNeededClient(driver);
			   if(DemographicsPage.DemographicsPageTitle(driver).getText().contains("Demographics"))
		         {     
		    	    test.pass("Client's demographics page loaded successfully");
		         }
		       else
			     {
		    	    testPass = false;
		    	    test.log(Status.ERROR, "Client's demographics page not loaded successfully");
			        result = "Fail";
			        ScreenShot.TakeScreenShot(driver, reportFolder + "/" + "NavigateToClient3.png");
	                test.addScreenCaptureFromPath("NavigateToClient3.png");
			     }
			   if(!testPass)
			     {
			    	result = "Fail";
			     } 
		     }catch (Exception e) {
		        test.log(Status.ERROR, "Error to navigate to Clients demographics page");
		        result = "Fail";
		        ScreenShot.TakeScreenShot(driver, reportFolder + "/" + "NavigateToClient.png");
                test.addScreenCaptureFromPath("NavigateToClient.png");
	         }
		return result;
		
	}

}
