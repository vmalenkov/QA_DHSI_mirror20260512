package appModules.OHISS;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.ExcelUtils;
import utility.Properties;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;

public class ScreeningResultDetailsPgAction extends BaseAction {

	public static void ValidateScreeningResultDetailsPg(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.OHISS.ScreeningResultDetailsPg ScreeningResultDetailsPg = (pageObjects.OHISS.ScreeningResultDetailsPg) BasePage
					.getWebPage(pageObjects.OHISS.ScreeningResultDetailsPg.PAGE, driver);

			action = "ScreeningResultDetailsPg [LastNameLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_LastNameLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [FirstNameLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_FirstNameLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [GenderLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_GenderLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [DOBLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_DOBLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [OHCNLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_OHCNLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [OHCNVersionLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_OHCNVersionLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [PanoramaIdLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_PanoramaIdLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [FacilityBoardLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_FacilityBoardLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [FacilityNameLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_FacilityNameLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [ClassroomLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_ClassroomLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [ScreeningTypeDropDown]";
			if (ScreeningResultDetailsPg.verifyPresent_ScreeningTypeDropDown(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [ScreenedByLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_ScreenedByLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [ScreeningDateLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_ScreeningDateLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [RecipientStatusLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_RecipientStatusLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [ClinicalFindingsLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_ClinicalFindingsLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [NCRLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_NCRLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [CUCLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_CUCLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [NonUrgentLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_NonUrgentLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [PATFLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_PATFLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [PFSLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_PFSLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [ScalingLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_ScalingLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [DecayNumberLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_DecayNumberLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [MissingNumberLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_MissingNumberLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [FilledNumberLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_FilledNumberLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [GNGLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_GNGLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [FluorosisLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_FluorosisLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ScreeningResultDetailsPg [NoteLabel]";
			if (ScreeningResultDetailsPg.verifyPresent_NoteLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

//			action = "ScreeningResultDetailsPg [ClientSearchButton]";
//			if (ScreeningResultDetailsPg.verifyPresent_ClientSearchButton(driver, properties) != null) {
//				test.pass(action + " - verified");
//			} else {
//				test.fail(action + " - not present");
//			}

			action = "ScreeningResultDetailsPg [EditLink]";
			if (ScreeningResultDetailsPg.verifyPresent_EditLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	private static void ValidateActualVSExpected(String action, ExtentTest test, String expeceted, String actual) {
		if (expeceted != null && !expeceted.equalsIgnoreCase("NA")) {
			if (expeceted.equalsIgnoreCase("!BLANK!")) {
				expeceted = "";
			}
			if (actual.equalsIgnoreCase(expeceted)) {
				test.pass(action + " - text verified");
			} else {
				test.fail(action + " - actual [" + actual + "] doesn't match expected [" + expeceted + "]");
			}
		}
	}

	public static void ValidateScreeningResultDetailsData(WebDriver driver, ExtentTest test, Properties properties,
			String LastName, String FirstName, String Gender,String DOB,String OHCN,String OHCNVersion,String PanoramaId
			,String FacilityBoard,String FacilityName,String Classroom,String ScreeningType
			,String ScreenedBy,String ScreeningDate,String RecipientStatus,String ClinicalFindings
			,String NCR,String CUC,String NonUrgent,String PATF,String PFS,String Scaling
			,String DecayNumber,String MissingNumber,String FilledNumber,String GNG,String Fluorosis,String Note)
			throws Exception {
		String action = "";		
		
		try {
			pageObjects.OHISS.ScreeningResultDetailsPg ScreeningResultDetailsPg = (pageObjects.OHISS.ScreeningResultDetailsPg) BasePage
					.getWebPage(pageObjects.OHISS.ScreeningResultDetailsPg.PAGE, driver);
			
			action = "ScreeningResultDetailsPg [LastName]";
			ValidateActualVSExpected(action,test,LastName,ScreeningResultDetailsPg.getElement_LastNameLabel(driver, properties).getAttribute("value"));
						
			action = "ScreeningResultDetailsPg [FirstName]";
			ValidateActualVSExpected(action,test,FirstName,ScreeningResultDetailsPg.getElement_FirstNameLabel(driver, properties).getAttribute("value"));		
			
			action = "ScreeningResultDetailsPg [Gender]";
			ValidateActualVSExpected(action,test,Gender,ScreeningResultDetailsPg.getElement_GenderLabel(driver, properties).getAttribute("value"));
			
			action = "ScreeningResultDetailsPg [DOB]";
			ValidateActualVSExpected(action,test,DOB,ScreeningResultDetailsPg.getElement_DOBLabel(driver, properties).getAttribute("value"));
			
			action = "ScreeningResultDetailsPg [OHCN]";
			ValidateActualVSExpected(action,test,OHCN,ScreeningResultDetailsPg.getElement_OHCNLabel(driver, properties).getAttribute("value"));
			
			action = "ScreeningResultDetailsPg [OHCNVersion]";
			ValidateActualVSExpected(action,test,OHCNVersion,ScreeningResultDetailsPg.getElement_OHCNVersionLabel(driver, properties).getAttribute("value"));
			
			action = "ScreeningResultDetailsPg [PanoramaId]";
			ValidateActualVSExpected(action,test,PanoramaId,ScreeningResultDetailsPg.getElement_PanoramaIdLabel(driver, properties).getAttribute("value"));
			
			action = "ScreeningResultDetailsPg [FacilityBoard]";
			ValidateActualVSExpected(action,test,FacilityBoard,ScreeningResultDetailsPg.getElement_FacilityBoardLabel(driver, properties).getAttribute("value"));
			
			action = "ScreeningResultDetailsPg [FacilityName]";
			ValidateActualVSExpected(action,test,FacilityName,ScreeningResultDetailsPg.getElement_FacilityNameLabel(driver, properties).getAttribute("value"));
			
			action = "ScreeningResultDetailsPg [Classroom]";
			ValidateActualVSExpected(action,test,Classroom,ScreeningResultDetailsPg.getElement_ClassroomLabel(driver, properties).getAttribute("value"));
			
			action = "ScreeningResultDetailsPg [ScreeningType]";
			ValidateActualVSExpected(action,test,ScreeningType,ScreeningResultDetailsPg.getSelectedText_ScreeningTypeDropDown());			

			action = "ScreeningResultDetailsPg [ScreenedBy]";
			ValidateActualVSExpected(action,test,ScreenedBy,ScreeningResultDetailsPg.getElement_ScreenedByLabel(driver, properties).getAttribute("value"));
			
			action = "ScreeningResultDetailsPg [ScreeningDate]";
			ValidateActualVSExpected(action,test,ScreeningDate,ScreeningResultDetailsPg.getElement_ScreeningDateLabel(driver, properties).getAttribute("value"));
			
			action = "ScreeningResultDetailsPg [RecipientStatus]";
			ValidateActualVSExpected(action,test,RecipientStatus,ScreeningResultDetailsPg.getElement_RecipientStatusLabel(driver, properties).getAttribute("value"));
			
			action = "ScreeningResultDetailsPg [ClinicalFindings]";
			ValidateActualVSExpected(action,test,ClinicalFindings,ScreeningResultDetailsPg.getElement_ClinicalFindingsLabel(driver, properties).getAttribute("value"));
			
			action = "ScreeningResultDetailsPg [NCR]";
			ValidateActualVSExpected(action,test,NCR,ScreeningResultDetailsPg.getElement_NCRLabel(driver, properties).getAttribute("value"));
			
			action = "ScreeningResultDetailsPg [CUC]";
			ValidateActualVSExpected(action,test,CUC,ScreeningResultDetailsPg.getElement_CUCLabel(driver, properties).getAttribute("value"));
			
			action = "ScreeningResultDetailsPg [NonUrgent]";
			ValidateActualVSExpected(action,test,NonUrgent,ScreeningResultDetailsPg.getElement_NonUrgentLabel(driver, properties).getAttribute("value"));
			
			action = "ScreeningResultDetailsPg [PATF]";
			ValidateActualVSExpected(action,test,PATF,ScreeningResultDetailsPg.getElement_PATFLabel(driver, properties).getAttribute("value"));
			
			action = "ScreeningResultDetailsPg [PFS]";
			ValidateActualVSExpected(action,test,PFS,ScreeningResultDetailsPg.getElement_PFSLabel(driver, properties).getAttribute("value"));
			
			action = "ScreeningResultDetailsPg [Scaling]";
			ValidateActualVSExpected(action,test,Scaling,ScreeningResultDetailsPg.getElement_ScalingLabel(driver, properties).getAttribute("value"));

			action = "ScreeningResultDetailsPg [DecayNumber]";
			ValidateActualVSExpected(action,test,DecayNumber,ScreeningResultDetailsPg.getElement_DecayNumberLabel(driver, properties).getAttribute("value"));
			
			action = "ScreeningResultDetailsPg [MissingNumber]";
			ValidateActualVSExpected(action,test,MissingNumber,ScreeningResultDetailsPg.getElement_MissingNumberLabel(driver, properties).getAttribute("value"));

			action = "ScreeningResultDetailsPg [FilledNumber]";
			ValidateActualVSExpected(action,test,FilledNumber,ScreeningResultDetailsPg.getElement_FilledNumberLabel(driver, properties).getAttribute("value"));

			action = "ScreeningResultDetailsPg [GNG]";
			ValidateActualVSExpected(action,test,GNG,ScreeningResultDetailsPg.getElement_GNGLabel(driver, properties).getAttribute("value"));

			action = "ScreeningResultDetailsPg [Fluorosis]";
			ValidateActualVSExpected(action,test,Fluorosis,ScreeningResultDetailsPg.getElement_FluorosisLabel(driver, properties).getAttribute("value"));

			action = "ScreeningResultDetailsPg [Note]";
			ValidateActualVSExpected(action,test,Note,ScreeningResultDetailsPg.getElement_NoteLabel(driver, properties).getAttribute("value"));
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SearchClient(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		
		try{
			pageObjects.OHISS.ScreeningResultDetailsPg ScreeningResultDetailsPg = (pageObjects.OHISS.ScreeningResultDetailsPg) BasePage
					.getWebPage(pageObjects.OHISS.ScreeningResultDetailsPg.PAGE, driver);
			
			action = "Screening Result Details  [Search Client]";
			ScreeningResultDetailsPg.click_ClientSearchButton(properties);
		    
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static String GetLastName(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		
		try{
			pageObjects.OHISS.ScreeningResultDetailsPg ScreeningResultDetailsPg = (pageObjects.OHISS.ScreeningResultDetailsPg) BasePage
					.getWebPage(pageObjects.OHISS.ScreeningResultDetailsPg.PAGE, driver);
			
			action = "Screening Result Details  [Get Last Name]";
			return ScreeningResultDetailsPg.getElement_LastNameLabel(driver, properties).getAttribute("value");
		    
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static String GetFirstName(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		
		try{
			pageObjects.OHISS.ScreeningResultDetailsPg ScreeningResultDetailsPg = (pageObjects.OHISS.ScreeningResultDetailsPg) BasePage
					.getWebPage(pageObjects.OHISS.ScreeningResultDetailsPg.PAGE, driver);
			
			action = "Screening Result Details  [Get First Name]";
			return ScreeningResultDetailsPg.getElement_FirstNameLabel(driver, properties).getAttribute("value");
		    
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	public static String GetDOB(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		
		try{
			pageObjects.OHISS.ScreeningResultDetailsPg ScreeningResultDetailsPg = (pageObjects.OHISS.ScreeningResultDetailsPg) BasePage
					.getWebPage(pageObjects.OHISS.ScreeningResultDetailsPg.PAGE, driver);
			
			action = "Screening Result Details  [Get DOB]";
			return ScreeningResultDetailsPg.getElement_DOBLabel(driver, properties).getAttribute("value");
		    
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
}
