package appModules.Panorama;

//import java.util.List;
//import java.util.concurrent.TimeUnit;

//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;
//import com.aventstack.extentreports.Status;

//import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
//import utility.Util;

public class INV_RO0180Action extends INV_ROBaseAction{

	public static void NavigateFilterPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "Reports [RO0180 Navigate]";
			INV_ReportsPg.click_RO0180Link_JavascriptExecutor(driver, properties);
			test.pass(action + " - clicked");
						
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void ValidateINV_ReportFilterPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			INV_ROBaseAction.ValidateINV_ReportFilterPg(driver, properties, test);
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			action = "INV_ReportFilterPg [RO0180ReportLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0180ReportLabel(driver, properties) == null) {
			test.fail(action + " - not present");
			} else {
			test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180ReportOutputExcelRadioButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0180ReportOutputExcelRadioButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			
			action = "INV_ReportFilterPg [RO0180StartLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0180StartLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180StartList]";
			if (INV_ReportFilterPg.verifyPresent_RO0180StartList(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180EndLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0180EndLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180EndList]";
			if (INV_ReportFilterPg.verifyPresent_RO0180EndList(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180ReportUOMLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0180ReportUOMLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180ReportUOMList]";
			if (INV_ReportFilterPg.verifyPresent_RO0180ReportUOMList(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180CatalogueCategoryLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0180CatalogueCategoryLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180CatalogueCategoryList]";
			if (INV_ReportFilterPg.verifyPresent_RO0180CatalogueCategoryList(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180AgentLabel]";
			if (INV_ReportFilterPg.verifyPresent_RO0180AgentLabel(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180AgentList]";
			if (INV_ReportFilterPg.verifyPresent_RO0180ReportUOMList(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180AvailableProductAlternateIDList]";
			if (INV_ReportFilterPg.verifyPresent_RO0180AvailableProductAlternateIDList(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180SelectedProductAlternateIDList]";
			if (INV_ReportFilterPg.verifyPresent_RO0180SelectedProductAlternateIDList(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
			action = "INV_ReportFilterPg [RO0180SelecteAllProductAlternateIDButton]";
			if (INV_ReportFilterPg.verifyPresent_RO0180SelecteAllProductAlternateIDButton(driver, properties) == null) {
				test.fail(action + " - not present");
			} else {
				test.pass(action + " - verified");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}	
	
	public static void Select_Start(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0180 Filters [Start Label]";
			INV_ReportFilterPg.click_RO0180StartLabel(properties);
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			//INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0180StartList(driver, properties), properties);
			
			action = "RO0180 Filters [Start List]";
			WebDriverWait wait = new WebDriverWait(driver,java.time.Duration.ofSeconds(properties.waitLong/1000));
			wait.until(ExpectedConditions.visibilityOf(INV_ReportFilterPg.getElement_RO0180StartList(driver, properties)));
			if (INV_ReportFilterPg.verifyPresent_RO0180StartList(driver, properties) != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0180StartList(DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0180StartList(inputdata, properties);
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
	
	public static void Select_End(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0180EndLabel(driver, properties), properties);
			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0180 Filters [End Label]";
			INV_ReportFilterPg.click_RO0180EndLabel(properties);
			test.pass(action + " - clicked");
			
			//INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0180EndList(driver, properties), properties);
			//Thread.sleep(Properties.waitLong);
			
			action = "RO0180 Filters [End List]";
			WebDriverWait wait = new WebDriverWait(driver,java.time.Duration.ofSeconds(properties.waitLong/1000));
			wait.until(ExpectedConditions.visibilityOf(INV_ReportFilterPg.getElement_RO0180EndList(driver, properties)));
			if (INV_ReportFilterPg.verifyPresent_RO0180EndList(driver, properties) != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0180EndList(DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0180EndList(inputdata, properties);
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
	
	public static void Select_ReportUOM(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0180 Filters [Report UOM Label]";
			INV_ReportFilterPg.click_RO0180ReportUOMLabel(properties);
			test.pass(action + " - clicked");
			
			//INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0180ReportUOMList(driver, properties), properties);
			
			action = "RO0180 Filters [Report UOM List]";
			WebDriverWait wait = new WebDriverWait(driver,java.time.Duration.ofSeconds(properties.waitLong/1000));
			wait.until(ExpectedConditions.visibilityOf(INV_ReportFilterPg.getElement_RO0180ReportUOMList(driver, properties)));
			if (INV_ReportFilterPg.verifyPresent_RO0180ReportUOMList(driver, properties) != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0180ReportUOMList(DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0180ReportUOMList(inputdata, properties);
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
	
	public static void Select_CatalogueCategory(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0180 Filters [Catalogue Category Label]";
			INV_ReportFilterPg.click_RO0180CatalogueCategoryLabel(properties);
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			//INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0180CatalogueCategoryList(driver, properties), properties);
			
			action = "RO0180 Filters [Catalogue Category List]";
			WebDriverWait wait = new WebDriverWait(driver,java.time.Duration.ofSeconds(properties.waitLong/1000));
			wait.until(ExpectedConditions.visibilityOf(INV_ReportFilterPg.getElement_RO0180CatalogueCategoryList(driver, properties)));
			if (INV_ReportFilterPg.verifyPresent_RO0180CatalogueCategoryList(driver, properties) != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0180CatalogueCategoryList(DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0180CatalogueCategoryList(inputdata, properties);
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
	
	public static void Select_Agent(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0180AgentLabel(driver, properties), properties);
			
			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0180 Filters [Agent Label]";
			INV_ReportFilterPg.click_RO0180AgentLabel(properties);
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			//INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0180AgentList(driver, properties), properties);
			
			action = "RO0180 Filters [Agent List]";
			WebDriverWait wait = new WebDriverWait(driver,java.time.Duration.ofSeconds(properties.waitLong/1000));
			wait.until(ExpectedConditions.visibilityOf(INV_ReportFilterPg.getElement_RO0180AgentList(driver, properties)));
			if (INV_ReportFilterPg.verifyPresent_RO0180AgentList(driver, properties) != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0180AgentList(DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0180AgentList(inputdata, properties);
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
	
	public static void SelectAll_AvailableProdAltID(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0180 Filters [Available Prod Alt ID All]";
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0180SelecteAllProductAlternateIDButton(driver, properties), properties);
			INV_ReportFilterPg.click_RO0180SelecteAllProductAlternateIDButton(properties);
			test.pass(action + " - clicked");
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0180SelectedProductAlternateIDList(driver, properties), properties);
		} catch (Exception e) {
			test.fail(action + " - not clicked");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void Select_AvailableProdAltID(WebDriver driver, Properties properties, ExtentTest test, String ProdAltID) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			action = "RO0180 Filters [Available Prod Alt ID]";
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0180AvailableProductAlternateIDList(driver, properties), properties);
			if (INV_ReportFilterPg.verifyPresent_RO0180AvailableProductAlternateIDList(driver, properties) != null) {
				if(ProdAltID.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0180AvailableProductAlternateIDList(0, properties);
					ProdAltID = "0";
				}else {
					INV_ReportFilterPg.select_RO0180AvailableProductAlternateIDList(ProdAltID, properties);
					
				}	
				
				if (INV_ReportFilterPg.verifyEnabled_RO0180SelectProductAlternateIDButton(properties) != null) {
					action = "RO0180 Filters [Add Prod Alt ID to Selected]";
					INV_ReportFilterPg.click_RO0180SelectProductAlternateIDButton(properties);
					test.pass(action + " - selected [" + ProdAltID + "]");
				}else {
					test.fail(action + " - not selected [" + ProdAltID + "]");
				}
				
			}
									
		} catch (Exception e) {
			test.fail(action + " - not clicked");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}	
}
