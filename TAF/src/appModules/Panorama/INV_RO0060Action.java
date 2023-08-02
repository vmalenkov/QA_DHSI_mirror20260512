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

public class INV_RO0060Action extends INV_ROBaseAction {

	public static void NavigateFilterPage(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportsPg INV_ReportsPg=(pageObjects.Panorama.INV_ReportsPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportsPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "Reports [RO0060 Navigate]";
			INV_ReportsPg.click_RO0060Link(properties);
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


			action = "INV_ReportFilterPg [RO0060ReportOutputPDFRadioButton]";
			if(INV_ReportFilterPg.verifyPresent_RO0060ReportOutputPDFRadioButton(driver,properties)!=null) {
			test.pass(action + " - verified");
			}else {
			test.fail(action + " - not present");
			}

			action = "INV_ReportFilterPg [RO0060SelecteAllSDLButton]";
			if(INV_ReportFilterPg.verifyPresent_RO0060SelecteAllSDLButton(driver,properties)!=null) {
			test.pass(action + " - verified");
			}else {
			test.fail(action + " - not present");
			}

			action = "INV_ReportFilterPg [RO0060SelectSDLButton]";
			if(INV_ReportFilterPg.verifyPresent_RO0060SelectSDLButton(driver,properties)!=null) {
			test.pass(action + " - verified");
			}else {
			test.fail(action + " - not present");
			}

			action = "INV_ReportFilterPg [RO0060SelecteAllHPButton]";
			if(INV_ReportFilterPg.verifyPresent_RO0060SelecteAllHPButton(driver,properties)!=null) {
			test.pass(action + " - verified");
			}else {
			test.fail(action + " - not present");
			}

			action = "INV_ReportFilterPg [RO0060SelectHPButton]";
			if(INV_ReportFilterPg.verifyPresent_RO0060SelectHPButton(driver,properties)!=null) {
			test.pass(action + " - verified");
			}else {
			test.fail(action + " - not present");
			}

			action = "INV_ReportFilterPg [RO0060RunByLabel]";
			if(INV_ReportFilterPg.verifyPresent_RO0060RunByLabel(driver,properties)!=null) {
			test.pass(action + " - verified");
			}else {
			test.fail(action + " - not present");
			}

			action = "INV_ReportFilterPg [RO0060ProductAltIDTextBox]";
			if(INV_ReportFilterPg.verifyPresent_RO0060ProductAltIDTextBox(driver,properties)!=null) {
			test.pass(action + " - verified");
			}else {
			test.fail(action + " - not present");
			}

			action = "INV_ReportFilterPg [RO0060HPLLabel]";
			if(INV_ReportFilterPg.verifyPresent_RO0060HPLLabel(driver,properties)!=null) {
			test.pass(action + " - verified");
			}else {
			test.fail(action + " - not present");
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}	
	
	public static void SelectAll_AvailableSDL(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0060 Filters [Selecte All SDL Button]";
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0060SelecteAllSDLButton(driver, properties), properties);
			INV_ReportFilterPg.click_RO0060SelecteAllSDLButton(properties);
			test.pass(action + " - clicked");
									
		} catch (Exception e) {
			test.fail(action + " - not clicked");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void SelectAll_AvailableHP(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0060 Filters [Selecte All SDL Button]";
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0060SelecteAllHPButton(driver, properties), properties);
			INV_ReportFilterPg.click_RO0060SelecteAllHPButton(properties);
			test.pass(action + " - clicked");
									
		} catch (Exception e) {
			test.fail(action + " - not clicked");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}
	
	public static void Select_AvailableHP(WebDriver driver, Properties properties, ExtentTest test, String value) throws Exception {
		String action = "";
		try {
			
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0060 Filters [Selecte Catalogue Category]";
			
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0060AvailableHPList(driver, properties), properties);
			if (INV_ReportFilterPg.verifyPresent_RO0060AvailableHPList(driver, properties) != null) {
				if(value.equalsIgnoreCase("ALL")) {
					SelectAll_AvailableHP(driver, properties, test);
					return;
				}else if(value.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0060AvailableHPList(0, properties);
					value = "0";
				}else {
					INV_ReportFilterPg.select_RO0060AvailableHPList(value, properties);					
				}	
				
				if (INV_ReportFilterPg.verifyEnabled_RO0060SelectHPButton(properties) != null) {
					action = "RO0060 Filters [Add Catalogue Category to Selected]";
					INV_ReportFilterPg.click_RO0060SelectHPButton(properties);
					test.pass(action + " - selected [" + value + "]");
				}else {
					test.fail(action + " - not selected [" + value + "]");
				}
				
			}
									
		} catch (Exception e) {
			test.fail(action + " - not clicked");
			throw e;
		} finally {
			//driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}	
		
	public static void Select_RunBy(WebDriver driver, Properties properties, ExtentTest test, String inputdata) throws Exception {
		String action = "";
		try {
			pageObjects.Panorama.INV_ReportFilterPg INV_ReportFilterPg=(pageObjects.Panorama.INV_ReportFilterPg)BasePage.getWebPage(pageObjects.Panorama.INV_ReportFilterPg.PAGE, driver);

			//driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);
			action = "RO0060 Filters [RunBy Label]";
			INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0060RunByLabel(driver, properties), properties);

			INV_ReportFilterPg.click_RO0060RunByLabel(properties);
			test.pass(action + " - clicked");
			//Thread.sleep(Properties.waitLong);
			
			//INV_ReportFilterPg.waitForDisabledElement(driver, INV_ReportFilterPg.getElement_RO0060RunByList(driver, properties), properties);
			
			action = "RO0060 Filters [RunBy List]";
			WebDriverWait wait = new WebDriverWait(driver,java.time.Duration.ofSeconds(properties.waitLong/1000));
			wait.until(ExpectedConditions.visibilityOf(INV_ReportFilterPg.getElement_RO0060RunByList(driver, properties)));
			if (INV_ReportFilterPg.verifyPresent_RO0060RunByList(driver, properties) != null) {
				if(inputdata.equalsIgnoreCase("NA")) {
					INV_ReportFilterPg.selectbyind_RO0060RunByList(DefaultListElementIndex, properties);
					test.pass(action + " - selected [" + DefaultListElementIndex + "]");
				}else {
					INV_ReportFilterPg.select_RO0060RunByList(inputdata, properties);
					if (INV_ReportFilterPg.verifyText_RO0060RunByLabel(inputdata)) {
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
