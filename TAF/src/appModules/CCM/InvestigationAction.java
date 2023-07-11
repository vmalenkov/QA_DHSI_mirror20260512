package appModules.CCM;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotVisibleException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
//import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;

import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import pageObjects.BasePage.IdentifierType;
import utility.Properties;
import utility.Util;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;

//import utility.ExcelUtils;

public class InvestigationAction extends BaseAction{
	public static String investigationNumber="";	
	public static void SearchInvestigation(WebDriver driver,Properties properties, ExtentTest test, String searchString) throws Exception{
		String action = "";
		String linkText="";
		try{
			pageObjects.CCM.Investigations investigations = (pageObjects.CCM.Investigations)BasePage.getWebPage(pageObjects.CCM.Investigations.PAGE, driver);
			action = "Search Investigation";
			appModules.CCM.ModulesAction.GlobalSearch(driver, properties, test, searchString);
			Thread.sleep(properties.waitShort*2);
			String investigationLinkXPATH = ".//a[@title='" + searchString + "']";
			  WebElement investigationTab = driver.findElement(By.xpath(investigationLinkXPATH));
			  Thread.sleep(properties.waitShort*2);
			  investigationTab.click();
			linkText = investigationTab.getText();
			if(linkText.contains(searchString)) {
			test.pass(action + " "+searchString+" - searched");
			investigationNumber=searchString;
			}
			else {
				  test.fail(action + " - not present");
			 }
			}catch (Exception e){
			test.fail(action + linkText + "is not equal to "+ searchString +" - failed");
			throw e;
		}
	}
	
	public static void VerifyInvestigationPageFields(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		try{
			String investigationTab = "//a[@title='" + investigationNumber + "']";
			WebElement element = driver.findElement(By.xpath(investigationTab + "//following::section[@class='tabContent active']//following::a[@title='Outreach Underway']"));
			Thread.sleep(properties.waitShort*3);
			((JavascriptExecutor)driver).executeScript("arguments[0].click();", element);
			//element.click();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
			Actions actions = new Actions(driver);
			Thread.sleep(properties.waitShort*2);
			pageObjects.CCM.Investigations investigations = (pageObjects.CCM.Investigations)BasePage.getWebPage(pageObjects.CCM.Investigations.PAGE, driver);
			action = "Verify Status label";
			if(investigations.verifyPresent_StatusLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Record Type label";
			if(investigations.verifyPresent_RecordTypeLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  Thread.sleep(properties.waitShort*5);
			  //WebElement statusLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//p[@title='Status']")));
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_StatusLabel(driver, properties));
			//((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_DetailsLabel(driver, properties));
			//((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_InvestigationOriginTextBox(driver, properties));
			action = "Verify Details label";
			if(investigations.verifyPresent_DetailsLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Investigation Origin field";
			if(investigations.verifyPresent_InvestigationOriginTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Classification field";
			if(investigations.verifyPresent_ClassificationTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Reported Date field";
			if(investigations.verifyPresent_ReportedDateTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Start Date field";
			if(investigations.verifyPresent_StartDateTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Date Time Open field";
			if(investigations.verifyPresent_DateTimeOpenTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify RiskCategory field";
			if(investigations.verifyPresent_RiskCategoryTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Episode Date Type field";
			if(investigations.verifyPresent_EpisodeDateTypeTextBox(driver, properties)!=null) {
				try {
				if(!investigations.getText_EpisodeDateTypeTextBox().equals(""))
				   test.pass(action + " Episode Date Type="+investigations.getText_EpisodeDateTypeTextBox());
				}catch(Exception e1) {
					test.fail(action + " - no value present");
				}
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Episode Date field";
			if(investigations.verifyPresent_EpisodeDateTextBox(driver, properties)!=null) {
				try {
				if(!investigations.getText_EpisodeDateTextBox().equals(""))
				   test.pass(action + " Episode Date="+investigations.getText_EpisodeDateTextBox());
				}catch(Exception e1) {
					test.fail(action + " - no value present");
				}
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify New Lab Result Review field";
			if(investigations.verifyPresent_NewLabResultReviewCheckBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify End Isolation field";
			if(investigations.verifyPresent_EndIsolationTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Disease Group field";
			if(investigations.verifyPresent_DiseaseGroupTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Disease field";
			if(investigations.verifyPresent_DiseaseTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Aetiologic Agent field";
			if(investigations.verifyPresent_AetiologicAgentTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			/*
			action = "Verify Subtype field";
			if(investigations.verifyPresent_SubtypeTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  } */
			action = "Verify Group field";
			if(investigations.verifyPresent_GroupTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Teams field";
			if(investigations.verifyPresent_TeamTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_VirtualAssistantLabel(driver, properties));
			action = "Verify Virtual Assistant field";
			if(investigations.verifyPresent_VirtualAssistantLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify VA Seurvey Sent field";
			if(investigations.verifyPresent_VASurveySentCheckBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify VA Seurvey Sent Date field";
			if(investigations.verifyPresent_VASurveySentDateTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify VA Seurvey Completed Date field";
			if(investigations.verifyPresent_VASurveyCompletedDateTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify VA Terms Accepted field";
			if(investigations.verifyPresent_VATermsAcceptedCheckBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify VA Survey Partially Completed field";
			if(investigations.verifyPresent_VASurveyPartiallyCompletedCheckBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify VA Survey Partially Completed Date field";
			if(investigations.verifyPresent_VASurveyPartiallyCompletedDateTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Able To Self Isolate field";
			if(investigations.verifyPresent_AbleToSelfIsolateTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify VA Monitoring Enrollment field";
			if(investigations.verifyPresent_VAMonitoringEnrollmentTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Monitoring Frequency field";
			if(investigations.verifyPresent_MonitoringFrequencyTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Last VA Monitoring form Sent field";
			if(investigations.verifyPresent_VAMonitoringFormSentDateTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_FollowUpLabel(driver, properties));
			action = "Verify Follow-Up Outcome field";
			if(investigations.verifyPresent_FollowUpOutcomeTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Interview Completed Date field";
			if(investigations.verifyPresent_InterviewCompletedDateTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Consent to Email field";
			if(investigations.verifyPresent_ConsentToEmailTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Consent To SMS field";
			if(investigations.verifyPresent_ConsentToSMSTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Consent to Email Date field";
			if(investigations.verifyPresent_ConsentToEmailDateTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Consent To SMS Date field";
			if(investigations.verifyPresent_ConsentToSMSDateTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Consent to Email Origin field";
			if(investigations.verifyPresent_ConsentToEmailOriginTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Consent to SMS Origin field";
			if(investigations.verifyPresent_ConsentToSMSOriginTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Provided Isolation Instructions field";
			if(investigations.verifyPresent_ProvidedIsolationInstructionsCheckBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify No Contacts field";
			if(investigations.verifyPresent_NoContactsCheckBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Client Consents field";
			if(investigations.verifyPresent_ClientConsentsCheckBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Client Refused field";
			if(investigations.verifyPresent_ClientRefusedCheckBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Disposition field";
			if(investigations.verifyPresent_DispositionTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Disposition Date field";
			if(investigations.verifyPresent_DispositionDateTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_RelatedObjectsLabel(driver, properties));
			action = "Verify Investigation Outbreak field";
			if(investigations.verifyPresent_InvestigationOutbreakTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Location field";
			if(investigations.verifyPresent_LocationTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_PermanentAddressLabel(driver, properties));
			action = "Verify Permanent Address field";
			if(investigations.verifyPresent_PermanentAddressLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify DHU field";
			if(investigations.verifyPresent_DHUTextBox(driver, properties)!=null) {
				try {
					if(!investigations.getElement_DHUTextBox(driver, properties).getText().equals(""))
					   test.pass(action + " DHU="+investigations.getElement_DHUTextBox(driver, properties).getText());
					}catch(Exception e1) {
						test.fail(action + " - no value present");
					}
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Permanent Additional Address field";
			if(investigations.verifyPresent_PermanentAdditionalAddressTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Permanent Street field";
			if(investigations.verifyPresent_PermanentStreetTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Permanent Province field";
			if(investigations.verifyPresent_PermanentProvinceTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Permanent City field";
			if(investigations.verifyPresent_PermanentCityTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Permanent Postal Code field";
			if(investigations.verifyPresent_PermanentPostalCodeTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Permanent Country field";
			if(investigations.verifyPresent_PermanentCountryTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_CurrentAddressLabel(driver, properties));
			action = "Verify Current Address field";
			if(investigations.verifyPresent_CurrentAddressLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify RHU field";
			if(investigations.verifyPresent_RHUTextBox(driver, properties)!=null) {
				try {
					if(!investigations.getElement_RHUTextBox(driver, properties).getText().equals(""))
						test.pass(action + " RHU="+investigations.getElement_RHUTextBox(driver, properties).getText());
					}catch(Exception e1) {
						test.fail(action + " - no value present");
					}
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Current Additional Address field";
			if(investigations.verifyPresent_CurrentAdditionalAddressTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Current Street field";
			if(investigations.verifyPresent_CurrentStreetTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Current Province field";
			if(investigations.verifyPresent_CurrentProvinceTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Current City field";
			if(investigations.verifyPresent_CurrentCityTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Current Postal Code field";
			if(investigations.verifyPresent_CurrentPostalCodeTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Current Country field";
			if(investigations.verifyPresent_CurrentCountryTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_EpidemiologicalInfoLabel(driver, properties));
			action = "Verify Had Confirmed Exposure field";
			if(investigations.verifyPresent_HadConfirmedExposureCheckBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Type Of Exposure field";
			if(investigations.verifyPresent_TypeOfExposureTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Epidemiologic linkage field";
			if(investigations.verifyPresent_EpidemiologiclinkageTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Epidemiologic link Status field";
			if(investigations.verifyPresent_EpidemiologiclinkStatusTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Re-Positive field";
			if(investigations.verifyPresent_RePositiveTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Remote Positive field";
			if(investigations.verifyPresent_RemotePositiveTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_InvestigationClosureLabel(driver, properties));
			action = "Verify Investigation Closure field";
			if(investigations.verifyPresent_InvestigationClosureLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Closed Reason field";
			if(investigations.verifyPresent_ClosedReasonTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Closed Reason Other field";
			if(investigations.verifyPresent_ClosedReasonOtherTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Date Time Closed field";
			if(investigations.verifyPresent_DateTimeClosedTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Investigation Closure Status field";
			if(investigations.verifyPresent_InvestigationClosureStatusTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Outcome field";
			if(investigations.verifyPresent_OutcomeTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Outcome Date field";
			if(investigations.verifyPresent_OutcomeDateTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Type Of Death Date field";
			if(investigations.verifyPresent_TypeOfDeathTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Date Of Death Date field";
			if(investigations.verifyPresent_DateOfDeathTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_SystemInfoLabel(driver, properties));
			action = "Verify System Info field";
			if(investigations.verifyPresent_SystemInfoLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Investigation Owner field";
			if(investigations.verifyPresent_InvestigationOwnerTextBox(driver, properties)!=null) {
				try {
					if(!investigations.getElement_RHUTextBox(driver, properties).getText().equals("") && !investigations.getElement_InvestigationOwnerTextBox(driver, properties).getText().equals(""))
					{
					   if(investigations.getElement_InvestigationOwnerTextBox(driver, properties).getText().contains(investigations.getElement_RHUTextBox(driver, properties).getText()))
					   test.pass(action + " RHU="+investigations.getElement_RHUTextBox(driver, properties).getText()+" is same as Investigation Owner="+investigations.getElement_InvestigationOwnerTextBox(driver, properties).getText());
					}
					}catch(Exception e1) {
						test.fail(action + " - no value present");
					}
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Contact Name field";
			if(investigations.verifyPresent_ContactNameTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Created By field";
			if(investigations.verifyPresent_CreatedByTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Priority field";
			if(investigations.verifyPresent_PriorityTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Last Modified By field";
			if(investigations.verifyPresent_LastModifiedByTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify IPHIS Case ID field";
			if(investigations.verifyPresent_IPHISCaseIDTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify ClientName field";
			if(investigations.verifyPresent_ClientNameTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			//Only for SA profile
		/*	action = "Verify WebEmail field";
			if(investigations.verifyPresent_WebEmailTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Subject field";
			if(investigations.verifyPresent_SubjectTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Description field";
			if(investigations.verifyPresent_DescriptionTextBox(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  } */
			action = "Verify SourceSystem field";
			if(investigations.verifyPresent_SourceSystemTextBox(driver, properties)!=null) {
				try {
					if(!investigations.getText_SourceSystemTextBox().equals(""))
					   test.pass(action + " Source System="+investigations.getText_SourceSystemTextBox());
					}catch(Exception e1) {
						test.fail(action + " - no value present");
					}
			  }else {
				  test.fail(action + " - not present");
			  }
			//((JavascriptExecutor)driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_SourceSystemTextBox(driver, properties));
			Thread.sleep(properties.waitShort);
			action = "Verify VA Notes field";
			if(investigations.verifyPresent_VANotesLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_ClinicalNotesLabel(driver, properties));
			action = "Verify Clinical Notes field";
			if(investigations.verifyPresent_ClinicalNotesLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_LabResultsLabel(driver, properties));
			action = "Verify Lab Results field";
			if(investigations.verifyPresent_LabResultsLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_SymptomsLabel(driver, properties));
			action = "Verify Symptoms field";
			if(investigations.verifyPresent_SymptomsLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_InterventionsLabel(driver, properties));
			action = "Verify Interventions field";
			if(investigations.verifyPresent_InterventionsLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_RiskFactorsLabel(driver, properties));
			action = "Verify Risk Factors field";
			if(investigations.verifyPresent_RiskFactorsLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_ComplicationsLabel(driver, properties));
			action = "Verify Complications field";
			if(investigations.verifyPresent_ComplicationsLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			//((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_OpenActivitiesLabel(driver, properties));
			actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			Thread.sleep(properties.waitShort*2);
			action = "Verify Open Activities field";
			if(investigations.verifyPresent_OpenActivitiesLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			Thread.sleep(properties.waitShort*2);
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_ActivityHistoryLabel(driver, properties));
			action = "Verify Activity History field";
			if(investigations.verifyPresent_ActivityHistoryLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			Thread.sleep(properties.waitShort*2);
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_AttachmentsLabel(driver, properties));
			action = "Verify Attachments field";
			if(investigations.verifyPresent_AttachmentsLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
		/*	actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			Thread.sleep(properties.waitShort*6);
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_RelatedInvestigationsLabel(driver, properties));
			action = "Verify Related Investigations field";
			if(investigations.verifyPresent_RelatedInvestigationsLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  } */
			actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			Thread.sleep(properties.waitShort*2);
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_InvestigationHistoryLabel(driver, properties));
			action = "Verify Investigation History field";
			if(investigations.verifyPresent_InvestigationHistoryLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
		}
		catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void VerifyClientDetailsFields(WebDriver driver,Properties properties, ExtentTest test, String clientName) throws Exception{
		String action = "";
		try{
			String investigationTab = "//a[@title='" + investigationNumber + "']";
			WebElement element = driver.findElement(By.xpath(investigationTab + "//following::a[@title='Outreach Underway']"));
			Thread.sleep(properties.waitShort*3);
			((JavascriptExecutor)driver).executeScript("arguments[0].click();", element);
			pageObjects.CCM.Investigations investigations = (pageObjects.CCM.Investigations)BasePage.getWebPage(pageObjects.CCM.Investigations.PAGE, driver);
			action = "Verify Client Details title";
			if(investigations.verifyPresent_ClientDetailsLink(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Client Name filed";
			if(investigations.verifyPresent_NameLabel(driver, properties)!=null) {
				  if(clientName.equals(investigations.getText_NameLabel().trim()))
				  {
				  test.pass(action + "Client Name: " + investigations.getText_NameLabel());
				  }
				  else {
					  test.fail(action + " - Client name does not match actual:" + investigations.getText_NameLabel());
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify New Info Available checkbox";
			if(investigations.verifyPresent_NewInfoAvailableWebElement(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Alias filed";
			if(investigations.verifyPresent_AliasLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Email filed";
			if(investigations.verifyPresent_EmailLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Home Phone filed";
			if(investigations.verifyPresent_HomePhoneLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify DOB filed";
			if(investigations.verifyPresent_DOBLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Mobile filed";
			if(investigations.verifyPresent_MobileLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Age filed";
			if(investigations.verifyPresent_AgeLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Phone filed";
			if(investigations.verifyPresent_PhoneLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Work Phone filed";
			if(investigations.verifyPresent_WorkPhoneLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			Thread.sleep(properties.waitShort*2);
			action = "Verify Is High Risk? checkbox";
			if(investigations.verifyPresent_IsHighRiskWebElement(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Preferred Language filed";
			if(investigations.verifyPresent_PreferredLanguageLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Is Health Care Worker? checkbox";
			if(investigations.verifyPresent_IsHealthCareWorkerWebElement(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify Is in Congregate Setting? checkbox";
			if(investigations.verifyPresent_IsinCongregateSettingWebElement(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			action = "Verify HCN filed";
			if(investigations.verifyPresent_HCNLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
		/*	action = "Verify VA Reported Result filed";
			if(investigations.verifyPresent_VAReportedResultLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  } */
			action = "Verify Address filed";
			if(investigations.verifyPresent_AddressLabel(driver, properties)!=null) {
				  test.pass(action);
			  }else {
				  test.fail(action + " - not present");
			  }
			}
		    catch (Exception e){
			test.fail(action +" - failed");
			throw e;
		}
	}
	
	public static void CreateCaseInvestigation(WebDriver driver,Properties properties, ExtentTest test, String reportedDate, String startDate, String DHU, String RHU) throws Exception{
		String action = "";
		String linkText="";
		
		try{
			  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60)); 
			  Actions actions = new Actions(driver);
			  pageObjects.CCM.Investigations investigations = (pageObjects.CCM.Investigations)BasePage.getWebPage(pageObjects.CCM.Investigations.PAGE, driver);
			  actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  Thread.sleep(properties.waitShort);
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_CreateNewInvestigationsLink(driver, properties));
			  Thread.sleep(properties.waitShort*5);
			  action = "Click create New Investigation";
			  if(investigations.verifyPresent_CreateNewInvestigationsLink(driver, properties)!=null) {
				  investigations.click_CreateNewInvestigationsLink_JavascriptExecutor(driver, properties);
				  Thread.sleep(properties.waitShort*3);
				  if(investigations.getText_NewInvestigationLabel().equals("New Investigation")) {
				  test.pass(action);
				  }else {
					  test.fail("Create New case window not present");
				  }
			     }else {
				  test.fail(action + " - not present");
			     }
			  Thread.sleep(properties.waitShort*6);
			  //investigations.click_NewInvestigationLabel(properties);
			  //WebElement caseInvestigationLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//span[contains(text(),'Case Investigation')]")));
			  try {
			  action = "Select Case Investigation and click Next";
			  if(investigations.verifyPresent_CaseInvestigationLabel(driver, properties)!=null) {
				  //Thread.sleep(properties.waitShort*5);
				  investigations.click_CaseInvestigationLabel_JavascriptExecutor(driver, properties);
				  //Thread.sleep(properties.waitShort*5);
				  investigations.click_NextButton(properties);
				  test.pass(action);
			     }else {
				  test.fail(action + " - not present");
			     }
			  }catch(ElementNotVisibleException env1){
				  //investigations.click_CaseInvestigationLabel_JavascriptExecutor(driver, properties);
				  //investigations.click_NextButton_JavascriptExecutor(driver, properties);
			  }
			  Thread.sleep(properties.waitShort*6);
			  //((JavascriptExecutor)driver).executeScript("arguments[0].blur();", investigations.getElement_NewCaseInvestigationOriginLink(driver, properties));
			  //Thread.sleep(properties.waitShort*2);
			  //investigations.click_NewCaseDetailsLabel_JavascriptExecutor(driver, properties);
			  action = "Select Classification";
			  if(investigations.verifyPresent_NewCaseClassificationLink(driver, properties)!=null) {
				  //investigations.click_NewCaseDetailsLabel(properties);
				  //Thread.sleep(properties.waitShort);
				  investigations.click_NewCaseClassificationLink(properties);
				  Thread.sleep(properties.waitShort*2);
				  investigations.click_NewCaseConfirmedLink(properties);
				  test.pass(action);
			     }else {
				  test.fail(action + " - not present");
			     }
			  Thread.sleep(properties.waitShort*3);
			  if(!reportedDate.equals("") && !reportedDate.equals(null))
			  { 
				  Calendar calendar = Calendar.getInstance();
				  SimpleDateFormat format1 = new SimpleDateFormat("yyyy-MM-dd");
				  if(reportedDate.contains("!CURRENTDATE!")) {
					  if(reportedDate.contains("-")) {
						  String[] temp = reportedDate.split("-");
						  int lessDays = Integer.parseInt(temp[1]);
						  calendar.add(Calendar.DATE, -lessDays);
						  reportedDate = format1.format(calendar.getTime());
					  } else
					    {
						  reportedDate = format1.format(calendar.getTime());
					    }
					}
			    action = "Enter Reported Date";
			    if(investigations.verifyPresent_NewCaseReportedDateTextBox(driver, properties)!=null) {
			      //investigations.click_NewCaseReportedDateTextBox(properties);
			      Thread.sleep(properties.waitShort*2);
				  ((JavascriptExecutor)driver).executeScript("arguments[0].value='" + reportedDate + "';", investigations.getElement_NewCaseReportedDateTextBox(driver, properties));
			      //investigations.fill_NewCaseReportedDateTextBox("", 2000);
			      //investigations.getElement_NewCaseReportedDateTextBox(driver, properties).sendKeys(reportedDate);
			      Thread.sleep(properties.waitShort*2);
				  //investigations.getElement_NewCaseReportedDateTextBox(driver, properties).sendKeys(Keys.ENTER);
				  test.pass(action + "-" + reportedDate);
			     }else {
				  test.fail(action + " - not present");
			     }
			  }
			  Thread.sleep(properties.waitShort);
			  if(!startDate.equals("") && !startDate.equals(null))
			  {
				  Calendar calendar = Calendar.getInstance();
				  SimpleDateFormat format1 = new SimpleDateFormat("yyyy-MM-dd");
				  if(startDate.contains("!CURRENTDATE!")) {
					  if(startDate.contains("-")) {
						  String[] temp = startDate.split("-");
						  int lessDays = Integer.parseInt(temp[1]);
						  calendar.add(Calendar.DATE, -lessDays);
						  startDate = format1.format(calendar.getTime());
					  } else
					    {
						  startDate = format1.format(calendar.getTime());
					    }
					}
			    action = "Enter Investigation Start Date";
			    if(investigations.verifyPresent_NewCaseInvestigationStartDateTextBox(driver, properties)!=null) {
				  //investigations.click_NewCaseInvestigationStartDateTextBox(properties);
			      //investigations.getElement_NewCaseInvestigationStartDateTextBox(driver, properties).sendKeys(Keys.ENTER);
			      Thread.sleep(properties.waitShort*2);
				  ((JavascriptExecutor)driver).executeScript("arguments[0].value='" + startDate + "';", investigations.getElement_NewCaseInvestigationStartDateTextBox(driver, properties));
				  Thread.sleep(properties.waitShort*2);
				  investigations.getElement_NewCaseInvestigationStartDateTextBox(driver, properties).sendKeys(Keys.ENTER);
				  test.pass(action + "-" + startDate);
			     }else {
				  test.fail(action + " - not present");
			     }
			  }
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_NewCaseDHUTextBox(driver, properties));
			  if(!DHU.equals("") && !DHU.equals(null))
		      {
			  action = "Enter DHU";
				if(investigations.verifyPresent_NewCaseDHUTextBox(driver, properties)!=null) {
					  Thread.sleep(properties.waitShort);
					  investigations.click_NewCaseDHUTextBox(properties);
					  Thread.sleep(properties.waitShort);
					  ((JavascriptExecutor)driver).executeScript("arguments[0].value='" + DHU + "';", investigations.getElement_NewCaseDHUTextBox(driver, properties));
					  Thread.sleep(properties.waitShort*3);
					  String searchResultDHU = ".//div[contains(@title, '" + DHU + "')]";
					  WebElement searchListDHU = driver.findElement(By.xpath(searchResultDHU));
					  Thread.sleep(properties.waitShort*2);
					  ((JavascriptExecutor)driver).executeScript("arguments[0].click();", searchListDHU);
					  //searchList.click();
					  test.pass(action + " "+ DHU +" - entered");
				  }else {
					  test.fail(action + " - not present");
				  }
		      }
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_NewCaseRHUTextBox(driver, properties));
			  if(!RHU.equals("") && !RHU.equals(null))
		      {
			  action = "Enter RHU";
				if(investigations.verifyPresent_NewCaseRHUTextBox(driver, properties)!=null) {
					  Thread.sleep(properties.waitShort);
					  investigations.click_NewCaseRHUTextBox(properties);
					  Thread.sleep(properties.waitShort);
					  ((JavascriptExecutor)driver).executeScript("arguments[0].value='" + RHU + "';", investigations.getElement_NewCaseRHUTextBox(driver, properties));
					  Thread.sleep(properties.waitShort*3);
					  String searchResultRHU = ".//span[text()='Investigation Health Unit (RHU)']/following::li[not(contains(@class,'lookup__item  default invisible'))]//div[contains(@title,'" + RHU + "')]";
					  WebElement searchListRHU = driver.findElement(By.xpath(searchResultRHU));
					  Thread.sleep(properties.waitShort*4);
					  searchListRHU.click();
					  test.pass(action + " "+ RHU +" - entered");
				  }else {
					  test.fail(action + " - not present");
				  }
		      }
			  action = "Save Case Investigation";
			    if(investigations.verifyPresent_NewCaseSaveButton(driver, properties)!=null) {
				  investigations.click_NewCaseSaveButton(properties);
				  Thread.sleep(properties.waitShort*6);
				  String investigationTab = "//div[@aria-label='Subtabs for " + Client.FirstName + " " + Client.LastName + "']//li[3]/a/span[2]";
				  investigationNumber = driver.findElement(By.xpath(investigationTab)).getText();
				  //driver.findElement(By.xpath(investigationTab)).click();
				  if(!investigationNumber.equals(null) && !investigationNumber.equals("")) {
				  test.pass(action + "-" + investigationNumber);
				  
				  } else {
					  test.fail(action + " - not saved");
				  }
			     }else {
				  test.fail(action + " - not present");
			     }
			}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void ValidateEpisodeDateLogic(WebDriver driver,Properties properties, ExtentTest test, String episodeDateType, String episodeDate) throws Exception{
		String action = "";
		
		try{
			pageObjects.CCM.Investigations investigations = (pageObjects.CCM.Investigations)BasePage.getWebPage(pageObjects.CCM.Investigations.PAGE, driver);
			String investigationTab = "//div[@aria-label='Subtabs for " + Client.FirstName + " " + Client.LastName + "']";
			  WebElement element = driver.findElement(By.xpath(investigationTab + "//following::a[@title='Outreach Underway']"));
			 // WebElement element = driver.findElement(By.xpath(investigationTab + "//following::p/span[contains(text(),'Status')]"));
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", element);
			Thread.sleep(properties.waitShort);
			((JavascriptExecutor)driver).executeScript("arguments[0].click();", element);
			WebElement episodDateTypeElement = driver.findElement(By.xpath(investigationTab + "//following::span[text()='Episode Date Type']/following::lightning-formatted-text[1]")); 
			System.out.println(episodDateTypeElement.getText());
			action = "Validate Episode Date Type";
			if(episodDateTypeElement.getText()!=null) {
				  if(episodDateTypeElement.getText().equals(episodeDateType))
				  test.pass(action + "-" + episodeDateType);
				  else
					  test.fail("Episode Date Type does not match expected value: actual="+ episodDateTypeElement.getText() + " expected=" + episodeDateType);
			  }else {
				  test.fail(action + " - not present");
			  }
			  Calendar calendar = Calendar.getInstance();
			  SimpleDateFormat format1 = new SimpleDateFormat("yyyy-MM-dd");
			  if(episodeDate.contains("!CURRENTDATE!")) {
				  if(episodeDate.contains("-")) {
					  String[] temp = episodeDate.split("-");
					  int lessDays = Integer.parseInt(temp[1]);
					  calendar.add(Calendar.DATE, -lessDays);
					  episodeDate = format1.format(calendar.getTime());
				  } else
				    {
					  episodeDate = format1.format(calendar.getTime());
				    }
				}
			  WebElement episodDateElement = driver.findElement(By.xpath(investigationTab + "//following::span[text()='Episode Date']/following::lightning-formatted-text[1]"));
			  System.out.println(episodDateElement.getText());
			  action = "Validate Episode Date";
			  if(episodDateElement.getText()!=null) {
				  if(episodDateElement.getText().contains(episodeDate))
				  test.pass(action + "-" + episodeDate);
				  else
					  test.fail("Episode Date does not match expected value: actual="+ episodDateElement.getText() + " expected=" + episodeDate);
			  }else {
				  test.fail(action + " - not present");
			  }
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
}
