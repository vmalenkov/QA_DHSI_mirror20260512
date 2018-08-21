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

public class INV_RO0040Action extends INV_ROBaseAction {

	public static void NavigateFilterPage(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "Reports [RO0040 Navigate]";
			INV_ReportsPg.click_RO0040Link();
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


			action = "INV_ReportFilterPg [RO0040ReportLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0040ReportLabel() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0040ReportOutputPDFRadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0040ReportOutputPDFRadioButton() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0040AvailableCIList]";
			if (INV_ReportFilterPg.verifyPresent_RO0040AvailableCIList() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0040SelectedCIList]";
			if (INV_ReportFilterPg.verifyPresent_RO0040SelectedCIList() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0040SelecteAllCIButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0040SelecteAllCIButton() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0040DrillDownOrderDetailsLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0040DrillDownOrderDetailsLabel() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0040DrillDownOrderDetailsList]";
			if (INV_ReportFilterPg.verifyPresent_RO0040DrillDownOrderDetailsList() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0040HPLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0040HPLabel() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0040HPList]";
			if (INV_ReportFilterPg.verifyPresent_RO0040HPList() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0040ReplenishmentSourceLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0040ReplenishmentSourceLabel() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			action = "INV_ReportFilterPg [RO0040ReplenishmentSourceList]";
			if (INV_ReportFilterPg.verifyPresent_RO0040ReplenishmentSourceList() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}	
		
	public static void Select_DrillDownOrderDetails(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0040 Filters [DrillDownOrderDetails Label]";
			INV_ReportFilterPg.click_RO0040DrillDownOrderDetailsLabel();
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0040DrillDownOrderDetailsList());

			action = "RO0040 Filters [DownOrderDetails List]";
			if (INV_ReportFilterPg.verifyPresent_RO0040DrillDownOrderDetailsList() != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					//INV_ReportFilterPg.selectbyind_RO0040DrillDownOrderDetailsList(DefaultListElementIndex);
					//test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0040DrillDownOrderDetailsList(inputdata);
					if (INV_ReportFilterPg.verifyText_RO0040DrillDownOrderDetailsLabel(inputdata)) {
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
	
	public static void SelectAll_AvailableCI(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0030 Filters [Selecte All CI Button]";
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0040SelecteAllCIButton());
			INV_ReportFilterPg.click_RO0040SelecteAllCIButton();
			test.pass(action + " - clicked");
									
		} catch (Exception e) {
			test.fail(action + " - not clicked");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}	
	
	public static void Select_HPType(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0040 Filters [HP Label]";
			INV_ReportFilterPg.click_RO0040HPLabel();
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0040HPList());

			action = "RO0040 Filters [HP List]";
			if (INV_ReportFilterPg.verifyPresent_RO0040HPList() != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0040HPList(DefaultListElementIndex);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0040HPList(inputdata);
					//Thread.sleep(Properties.waitShort);
					if (INV_ReportFilterPg.verifyText_RO0040HPLabel(inputdata)) {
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
	
	public static void Select_ReplenishmentSource(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0040 Filters [ReplenishmentSource Label]";
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0040ReplenishmentSourceLabel());

			INV_ReportFilterPg.click_RO0040ReplenishmentSourceLabel();
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0040ReplenishmentSourceList());
			
			action = "RO0040 Filters [ReplenishmentSource List]";
			if (INV_ReportFilterPg.verifyPresent_RO0040ReplenishmentSourceList() != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0040ReplenishmentSourceList(DefaultListElementIndex);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0040ReplenishmentSourceList(inputdata);
					if (INV_ReportFilterPg.verifyText_RO0040ReplenishmentSourceLabel(inputdata)) {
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
