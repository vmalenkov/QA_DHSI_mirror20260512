package appModules.Panorama;

//import java.util.List;
//import java.util.concurrent.TimeUnit;

//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;
//import com.aventstack.extentreports.Status;

//import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
//import utility.Util;

public class INV_RO9200AAction extends INV_ROBaseAction {

	public static void NavigateFilterPage(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "Reports [RO9200A Navigate]";
			INV_ReportsPg.click_RO9200ALink_JavascriptExecutor(driver);
			test.pass(action + " - clicked");
						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void ValidateINV_ReportFilterPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			INV_ROBaseAction.ValidateINV_ReportFilterPg(driver, test);
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			action = "INV_ReportFilterPg [RO9200AReportLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO9200AReportLabel() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO9200AReportOutputPDFRadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO9200AReportOutputPDFRadioButton() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO9200ACountNumberTextBox]";
			if (INV_ReportFilterPg.verifyPresent_RO9200ACountNumberTextBox() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO9200APageBreakLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO9200APageBreakLabel() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO9200APageBreakList]";
			if (INV_ReportFilterPg.verifyPresent_RO9200APageBreakList() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			
			action = "INV_ReportFilterPg [RO9200AHPLTypeLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO9200AHPLTypeLabel() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO9200AHPLTypeList]";
			if (INV_ReportFilterPg.verifyPresent_RO9200AHPLTypeList() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO9200AAvailableHPLCodeList]";
			if (INV_ReportFilterPg.verifyPresent_RO9200AAvailableHPLCodeList() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO9200ASelectedHPLCodeList]";
			if (INV_ReportFilterPg.verifyPresent_RO9200ASelectedHPLCodeList() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO9200ASelecteAllHPLCodeButton]";
			if (INV_ReportFilterPg.verifyPresent_RO9200ASelecteAllHPLCodeButton() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void Enter_CountNumber(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			action = "RO9200A Filters [CountNumber TextBox]";
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO9200ACountNumberTextBox());
			if (INV_ReportFilterPg.verifyPresent_RO9200ACountNumberTextBox() != null) {
				INV_ReportFilterPg.fill_RO9200ACountNumberTextBox(inputdata, 0);

				//Remove focus from the text box to update 
				//Thread.sleep(Properties.waitImplicit);
				
				if (INV_ReportFilterPg.verifyAttribute_RO9200ACountNumberTextBox("value", inputdata)) {
					test.pass(action + " - filled [" + inputdata + "]");
				}else {
					test.fail(action + " - not filled [" + inputdata + "]");
				}
				//test.pass(action + " - selected [" + (inputdata.equalsIgnoreCase("NA")?"" + DefaultListElementIndex + "":inputdata) + "]");
			}
						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void Select_PageBreak(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO9200APageBreakLabel());
			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO9200A Filters [Page Break Label]";
			INV_ReportFilterPg.click_RO9200APageBreakLabel();
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO9200APageBreakList());
			
			action = "RO9200A Filters [Page Break List]";
			if (INV_ReportFilterPg.verifyPresent_RO9200APageBreakList() != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO9200APageBreakList(DefaultListElementIndex);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO9200APageBreakList(inputdata);
					if (INV_ReportFilterPg.verifyText_RO9200APageBreakLabel(inputdata)) {
						test.pass(action + " - selected [" + inputdata + "]");
					}else {
						test.fail(action + " - not selected [" + inputdata + "]");
					}
				}	
				
				//test.pass(action + " - selected [" + (inputdata.equalsIgnoreCase("NA")?"" + DefaultListElementIndex + "":inputdata) + "]");
			}
						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
}
