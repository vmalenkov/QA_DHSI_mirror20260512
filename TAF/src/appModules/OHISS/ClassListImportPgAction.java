package appModules.OHISS;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.ExcelUtils;
import utility.Properties;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.JavascriptExecutor;

public class ClassListImportPgAction extends BaseAction {

	public static void ValidateClassListImportPg(WebDriver driver, ExtentTest test, Properties properties)
			throws Exception {
		String action = "";
		
		try {
			pageObjects.OHISS.ClassListImportPg ClassListImportPg = (pageObjects.OHISS.ClassListImportPg) BasePage
					.getWebPage(pageObjects.OHISS.ClassListImportPg.PAGE, driver);

			action = "ClassListImportPg [ChooseFileButton]";
			if (ClassListImportPg.verifyPresent_ChooseFileButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClassListImportPg [ChooseFileTextBox]";
			if (ClassListImportPg.verifyPresent_ChooseFileTextBox(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "ClassListImportPg [ImportButton]";
			if (ClassListImportPg.verifyPresent_ImportButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void FillChooseFileTextBox(WebDriver driver, Properties properties, ExtentTest test,String inputdata)
			throws Exception {
		String action = "";

		try {
			pageObjects.OHISS.ClassListImportPg ClassListImportPg = (pageObjects.OHISS.ClassListImportPg) BasePage
					.getWebPage(pageObjects.OHISS.ClassListImportPg.PAGE, driver);

			action = "Class List Import [Fill Choose File TextBox]";
			ClassListImportPg.fill_ChooseFileTextBox(inputdata, 0);

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void Import(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";

		try {
			pageObjects.OHISS.ClassListImportPg ClassListImportPg = (pageObjects.OHISS.ClassListImportPg) BasePage
					.getWebPage(pageObjects.OHISS.ClassListImportPg.PAGE, driver);

			action = "Class List Import [Import File]";
			ClassListImportPg.click_ImportButton(properties);

		} catch (Exception e) {
			test.fail(action + " - Exception");
			throw e;
		}
	}
	
	public static void SelecteSimilarFacilityAndContinue(WebDriver driver, Properties properties, ExtentTest test,String inputdata)
			throws Exception {
		String action = "";

		try {
			pageObjects.OHISS.ClassListImportPg ClassListImportPg = (pageObjects.OHISS.ClassListImportPg) BasePage
					.getWebPage(pageObjects.OHISS.ClassListImportPg.PAGE, driver);

			action = "Class List Import [Validate similar existing Facilities]";
			if(ClassListImportPg.getElement_ExistingFacilitiesInfoLabel(driver, properties)==null) {
				test.pass(action + " - not found");
			}else {
				if(inputdata.isEmpty()||inputdata.equalsIgnoreCase("NA")) {
					test.fail(action + " - inputdata is required");
					return;
				}
				action = "Class List Import [Extract similar existing Facilities by Facility Number]";
				List <WebElement> weLabels = pageObjects.OHISS.ClassListImportPg.findElements(driver, pageObjects.OHISS.ClassListImportPg.PAGE, "ImportRadioButtonLabel");	
				List <WebElement> weRadioButtons = pageObjects.OHISS.ClassListImportPg.findElements(driver, pageObjects.OHISS.ClassListImportPg.PAGE, "ImportRadioButton");
				
				if(weLabels.size() == 0) {
					test.fail(action + " - cannot extract");
					return;
				}else if(weLabels.size()!=weRadioButtons.size()) {
					test.fail(action + " - labels count [" + weLabels.size() + "] mismatch radio buttons count [" + weRadioButtons.size() + "]");
					return;
				}else {	
					WebElement weRadioButton = null;
					action = "Class List Import [Find similar existing Facilities by Facility Number and Select] [" + inputdata + "]";
					for(int i=0; i< weLabels.size(); i++) {
						String label = weLabels.get(i).getText();
						if(label.contains(inputdata)) {
							weRadioButton = weRadioButtons.get(i);
							break;
						}
					}
					
					if (weRadioButton==null) {
						test.fail(action + " - not found");
					}else {
						weRadioButton.click();
						test.pass(action + " - selected");
					}
				}				
			}
			action = "Class List Import [Continue]";
			ClassListImportPg.click_ContinueButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - Exception");
			throw e;
		}
	}

	public static void ValidateImportSuccessful(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";

		try {
			pageObjects.OHISS.ClassListImportPg ClassListImportPg = (pageObjects.OHISS.ClassListImportPg) BasePage
					.getWebPage(pageObjects.OHISS.ClassListImportPg.PAGE, driver);

			action = "Class List Import [Validate Import Successful]";
			if(ClassListImportPg.getElement_SuccessfulInfoLabel(driver, properties)==null) {
				test.fail(action + " - failed");
			}

		} catch (Exception e) {
			test.fail(action + " - Exception");
			throw e;
		}
	}
	
	public static String PrepareClassListFile(String templatePath,ArrayList <String> paramMap) throws Exception {
		File source = new File(templatePath);
		String sourceFileName = source.getName();
		String destPath = BaseAction.reportFolder + "/" + sourceFileName.replace(".csv", new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + ".csv");
		
		BufferedReader br = null;
	    PrintWriter pw = null; 
	    try {
	         br = new BufferedReader(new FileReader(templatePath));
	         pw =  new PrintWriter(new FileWriter(destPath));
	         String line;
	         while ((line = br.readLine()) != null) {
	        	 for(String mapEntry : paramMap) {
	        		 String[] param = mapEntry.split("=");
	        		 line = line.replace(param[0], param[1]);
	        	 }
	             pw.println(line);
	         }	         
	    }catch (Exception e) {
	         e.printStackTrace();
	         throw e;
	    } finally {			
	    	pw.flush();
	    	pw.close();
	    	br.close();
		}
	    
		return new File(destPath).getAbsolutePath();
	}
}
