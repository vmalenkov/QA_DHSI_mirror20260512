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

public class INV_RO0180Action extends INV_ROBaseAction{

	public static void NavigateFilterPage(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "Reports [RO0180 Navigate]";
			INV_ReportsPg.click_RO0180Link_JavascriptExecutor(driver);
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

			action = "INV_ReportFilterPg [RO0180ReportLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0180ReportLabel() == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180ReportOutputExcelRadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0180ReportOutputExcelRadioButton() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180ReportOutputExcelDataOnlyRadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0180ReportOutputExcelDataOnlyRadioButton() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180StartLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0180StartLabel() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180StartList]";
			if (INV_ReportFilterPg.verifyPresent_RO0180StartList() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180EndLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0180EndLabel() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180EndList]";
			if (INV_ReportFilterPg.verifyPresent_RO0180EndList() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180ReportUOMLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0180ReportUOMLabel() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180ReportUOMList]";
			if (INV_ReportFilterPg.verifyPresent_RO0180ReportUOMList() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180CatalogueCategoryLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0180CatalogueCategoryLabel() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180CatalogueCategoryList]";
			if (INV_ReportFilterPg.verifyPresent_RO0180CatalogueCategoryList() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180AgentLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0180AgentLabel() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180AgentList]";
			if (INV_ReportFilterPg.verifyPresent_RO0180ReportUOMList() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180AvailableProductAlternateIDList]";
			if (INV_ReportFilterPg.verifyPresent_RO0180AvailableProductAlternateIDList() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180SelectedProductAlternateIDList]";
			if (INV_ReportFilterPg.verifyPresent_RO0180SelectedProductAlternateIDList() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180SelecteAllProductAlternateIDButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0180SelecteAllProductAlternateIDButton() == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}	
	
	public static void Select_Start(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0180 Filters [Start Label]";
			INV_ReportFilterPg.click_RO0180StartLabel();
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0180StartList());
			
			action = "RO0180 Filters [Start List]";
			if (INV_ReportFilterPg.verifyPresent_RO0180StartList() != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0180StartList(DefaultListElementIndex);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0180StartList(inputdata);
					if (INV_ReportFilterPg.verifyText_RO0180StartLabel(inputdata)) {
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
	
	public static void Select_End(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0180EndLabel());
			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0180 Filters [End Label]";
			INV_ReportFilterPg.click_RO0180EndLabel();
			test.pass(action + " - clicked");
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0180EndList());
			//Thread.sleep(Properties.waitLong);
			
			action = "RO0180 Filters [End List]";
			if (INV_ReportFilterPg.verifyPresent_RO0180EndList() != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0180EndList(DefaultListElementIndex);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0180EndList(inputdata);
					if (INV_ReportFilterPg.verifyText_RO0180EndLabel(inputdata)) {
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
	
	public static void Select_ReportUOM(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0180 Filters [Report UOM Label]";
			INV_ReportFilterPg.click_RO0180ReportUOMLabel();
			test.pass(action + " - clicked");
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0180ReportUOMList());
			
			action = "RO0180 Filters [Report UOM List]";
			if (INV_ReportFilterPg.verifyPresent_RO0180ReportUOMList() != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0180ReportUOMList(DefaultListElementIndex);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0180ReportUOMList(inputdata);
					if (INV_ReportFilterPg.verifyText_RO0180ReportUOMLabel(inputdata)) {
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
	
	public static void Select_CatalogueCategory(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0180 Filters [Catalogue Category Label]";
			INV_ReportFilterPg.click_RO0180CatalogueCategoryLabel();
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0180CatalogueCategoryList());
			
			action = "RO0180 Filters [Catalogue Category List]";
			if (INV_ReportFilterPg.verifyPresent_RO0180CatalogueCategoryList() != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0180CatalogueCategoryList(DefaultListElementIndex);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0180CatalogueCategoryList(inputdata);
					if (INV_ReportFilterPg.verifyText_RO0180CatalogueCategoryLabel(inputdata)) {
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
	
	public static void Select_Agent(WebDriver driver, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0180AgentLabel());
			
			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0180 Filters [Agent Label]";
			INV_ReportFilterPg.click_RO0180AgentLabel();
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0180AgentList());
			
			action = "RO0180 Filters [Agent List]";
			if (INV_ReportFilterPg.verifyPresent_RO0180AgentList() != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0180AgentList(DefaultListElementIndex);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0180AgentList(inputdata);
					if (INV_ReportFilterPg.verifyText_RO0180AgentLabel(inputdata)) {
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
	
	public static void SelectAll_AvailableProdAltID(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0180 Filters [Available Prod Alt ID All]";
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0180SelecteAllProductAlternateIDButton());
			INV_ReportFilterPg.click_RO0180SelecteAllProductAlternateIDButton();
			test.pass(action + " - clicked");
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0180SelectedProductAlternateIDList());
		} catch (Exception e) {
			test.fail(action + " - not clicked");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
}
