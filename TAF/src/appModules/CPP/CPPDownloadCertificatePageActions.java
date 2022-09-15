package appModules.CPP;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

//import utility.ExcelUtils;

public class CPPDownloadCertificatePageActions extends BaseAction{
	public static String lastVaccineDate = "";
	public static void verifyDownloadCertificatePage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.CPP.DownloadCertificate downloadCertificate = (pageObjects.CPP.DownloadCertificate)BasePage.getWebPage(pageObjects.CPP.DownloadCertificate.PAGE, driver);
		
		try {
			action = "Verify Download Certificate page loaded";
			if(downloadCertificate.verifyPresent_TitleLabel(driver, properties)!=null) {
				 if(downloadCertificate.verifyText_TitleLabel(downloadCertificate.defaultvalue_TitleLabel())) {
					 test.pass(action + " - verified");
					 verifySmartHealthCardPDF(driver, properties, test);
					 
				  }else {
					  test.fail(action + " - Title [" + downloadCertificate.getText_TitleLabel() 
					  				+ "] doesn't match expected [" + downloadCertificate.defaultvalue_TitleLabel() + "]");
				  }
				  //test.pass(action);
				  //Thread.sleep(properties.waitShort);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action);
		}

	}
	
	public static void verifySmartHealthCardPDF(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		String res = "";
		String SHCURL = driver.getCurrentUrl();
		String request = "/vaccine-credential?viewId=" + SHCURL.split("=")[1] + "&format=shc";
		System.out.println(request);
		pageObjects.CPP.DownloadCertificate downloadCertificate = (pageObjects.CPP.DownloadCertificate)BasePage.getWebPage(pageObjects.CPP.DownloadCertificate.PAGE, driver);
		
		try {
			action = "Verify smart health card PDF";
			if(downloadCertificate.verifyPresent_DownloadCertificateButton(driver, properties)!= null) {
				  WebElement downloadCertificateButton = downloadCertificate.getElement_DownloadCertificateButton(driver, properties);
				  if(downloadCertificateButton.isEnabled())
				  {
					  res = BaseAction.postFormData(driver, properties, properties.host, request, "GET", "", "", "", "pdf").replaceAll("[^A-Za-z0-9]+", "");
					  System.out.println(res);
					  if(res.contains("COVID19ProofofvaccinationPreuvedevaccinationcontrelaCOVID19"))
					  {  
				        test.pass(action + " - verified");
					  } else {
						  test.fail(action + " - PDF is not generated");  
					  }
				  } else {
					  test.fail(action + " - download certificate button not enabled");  
				  }
			 }else {
			  test.fail(action + " - download certificate button not present");
		     } 
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action + " - PDF is not generated");
		}

	}

	public static void getLastVaccineDate(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		lastVaccineDate = "";
		pageObjects.CPP.DownloadCertificate downloadCertificate = (pageObjects.CPP.DownloadCertificate)BasePage.getWebPage(pageObjects.CPP.DownloadCertificate.PAGE, driver);
		
		try {
			action = "Get last vaccine date";
			if(downloadCertificate.verifyPresent_LastVaccineDateLabel(driver, properties)!=null) {
				((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", downloadCertificate.getElement_LastVaccineDateLabel(driver, properties));
				  lastVaccineDate = downloadCertificate.getText_LastVaccineDateLabel();
				  Thread.sleep(properties.waitShort);
				  test.pass(action);
				  //Thread.sleep(properties.waitShort);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action);
		}
	}
	
	public static void backToMenu(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.CPP.DownloadCertificate downloadCertificate = (pageObjects.CPP.DownloadCertificate)BasePage.getWebPage(pageObjects.CPP.DownloadCertificate.PAGE, driver);
		
		try {
			action = "Click back to menu button";
			if(downloadCertificate.verifyPresent_BackToMenuButton(driver, properties)!=null) {
				downloadCertificate.click_BackToMenuButton_JavascriptExecutor(driver, properties);
				  test.pass(action);
				  //Thread.sleep(properties.waitShort);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action);
		}
	}
		
}
