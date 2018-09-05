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

public class INV_RO0158Action extends INV_ROBaseAction {

	public static void NavigateFilterPage(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "Reports [RO0158 Navigate]";
			INV_ReportsPg.click_RO0158Link_JavascriptExecutor(driver);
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

			action = "INV_ReportFilterPg [RO0158ReportLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0158ReportLabel() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158ReportOutputExcelRadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0158ReportOutputExcelRadioButton() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158ReportOutputExcelDataOnlyRadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0158ReportOutputExcelDataOnlyRadioButton() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158DrilldownLevelLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0158DrilldownLevelLabel() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158DrilldownLevelList]";
			if (INV_ReportFilterPg.verifyPresent_RO0158DrilldownLevelList() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158ReturnToHPLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0158ReturnToHPLabel() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158ReturnToHPList]";
			if (INV_ReportFilterPg.verifyPresent_RO0158ReturnToHPList() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158StartDateTextBox]";
			if (INV_ReportFilterPg.verifyPresent_RO0158StartDateTextBox() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158EndDateTextBox]";
			if (INV_ReportFilterPg.verifyPresent_RO0158EndDateTextBox() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158ReturnTypeLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0158ReturnTypeLabel() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158ReturnTypeList]";
			if (INV_ReportFilterPg.verifyPresent_RO0158ReturnTypeList() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158AvailableReturnStatusList]";
			if (INV_ReportFilterPg.verifyPresent_RO0158AvailableReturnStatusList() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158SelectedReturnStatusList]";
			if (INV_ReportFilterPg.verifyPresent_RO0158SelectedReturnStatusList() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158SelecteAllReturnStatusButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0158SelecteAllReturnStatusButton() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158AvailableCatalogueCategoryList]";
			if (INV_ReportFilterPg.verifyPresent_RO0158AvailableCatalogueCategoryList() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158SelectedCatalogueCategoryList]";
			if (INV_ReportFilterPg.verifyPresent_RO0158SelectedCatalogueCategoryList() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158SelecteAllCatalogueCategoryButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0158SelecteAllCatalogueCategoryButton() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158AvailableAlternateIDList]";
			if (INV_ReportFilterPg.verifyPresent_RO0158AvailableAlternateIDList() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158SelectedAlternateIDList]";
			if (INV_ReportFilterPg.verifyPresent_RO0158SelectedAlternateIDList() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0158SelecteAllAlternateIDButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0158SelecteAllAlternateIDButton() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}	
	
	public static void Select_DrilldownLevel(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0158 Filters [DrilldownLevel Label]";
			INV_ReportFilterPg.click_RO0158DrilldownLevelLabel();
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0158DrilldownLevelList());
			
			action = "RO0158 Filters [DrilldownLevel List]";
			if (INV_ReportFilterPg.verifyPresent_RO0158DrilldownLevelList() != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0158DrilldownLevelList(DefaultListElementIndex);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0158DrilldownLevelList(inputdata);
					if (INV_ReportFilterPg.verifyText_RO0158DrilldownLevelLabel(inputdata)) {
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

	public static void Select_ReturnToHP(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0158 Filters [DrilldownLevel Label]";
			INV_ReportFilterPg.click_RO0158ReturnToHPLabel();
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0158ReturnToHPList());

			action = "RO0158 Filters [ReturnToHP List]";
			if (INV_ReportFilterPg.verifyPresent_RO0158ReturnToHPList() != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0158ReturnToHPList(DefaultListElementIndex);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0158ReturnToHPList(inputdata);
					if (INV_ReportFilterPg.verifyText_RO0158ReturnToHPLabel(inputdata)) {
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
	
	public static void Enter_StartDateTextBox(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			action = "RO0158 Filters [StartDate Box]";
						
			if (INV_ReportFilterPg.verifyEnabled_RO0158StartDateTextBox() != null) {
				INV_ReportFilterPg.fill_RO0158StartDateTextBox(inputdata, Properties.waitShort);
				if (INV_ReportFilterPg.verifyAttribute_RO0158StartDateTextBox("value", inputdata)) {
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
	
	public static void Enter_EndDateTextBox(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			action = "RO0158 Filters [EndDate Box]";
			/*if (INV_ReportFilterPg.verifyEnabled_RO0158EndDateTextBox() == null) {
				Thread.sleep(Properties.waitImplicit);
			}*/
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0158EndDateTextBox());
			
			if (INV_ReportFilterPg.verifyEnabled_RO0158EndDateTextBox() != null) {
				INV_ReportFilterPg.fill_RO0158EndDateTextBox(inputdata, Properties.waitShort);
				if (INV_ReportFilterPg.verifyAttribute_RO0158EndDateTextBox("value", inputdata)) {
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
}
