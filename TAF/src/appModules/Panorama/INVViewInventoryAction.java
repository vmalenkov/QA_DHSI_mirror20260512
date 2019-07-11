package appModules.Panorama;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;
import utility.Util;

public class INVViewInventoryAction extends BaseAction {

	
	
	public static void NavigateViewInventory(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		try {
			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);
			
			driver.manage().timeouts().implicitlyWait(properties.waitShort, TimeUnit.MILLISECONDS);

			if (INVPage.verifyPresent_InventoryMaintenanceButton(driver,properties) != null) {
				action = "Inventory [Inventory Maintenance]";
				INVPage.click_InventoryMaintenanceButton(properties);
				test.pass(action + " - clicked");
			}

			action = "Inventory [View Inventory]";
			INVPage.click_ViewInventoryButton(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}

	public static void ValidateINV_HPInventorySrchPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
	//	pageObjects.Panorama.INV_HPInventorySrchPg INV_HPInventorySrchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_HPInventorySrchPg.class);
		pageObjects.Panorama.INV_HPInventorySrchPg INV_HPInventorySrchPg=(pageObjects.Panorama.INV_HPInventorySrchPg)BasePage.getWebPage(pageObjects.Panorama.INV_HPInventorySrchPg.PAGE, driver);
		action = "INV_HPInventorySrchPg [PageTitleLabel]";
		if(INV_HPInventorySrchPg.verifyPresent_PageTitleLabel(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "INV_HPInventorySrchPg [ProdAltIDTextBox]";
		if(INV_HPInventorySrchPg.verifyPresent_ProdAltIDTextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "INV_HPInventorySrchPg [SearchCIButton]";
		if(INV_HPInventorySrchPg.verifyPresent_SearchCIButton(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "INV_HPInventorySrchPg [HPTextBox]";
		if(INV_HPInventorySrchPg.verifyPresent_HPTextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "INV_HPInventorySrchPg [HPSearchLink]";
		if(INV_HPInventorySrchPg.verifyPresent_HPSearchLink(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "INV_HPInventorySrchPg [OverrideHPSecurityCheckBox]";
		if(INV_HPInventorySrchPg.verifyPresent_OverrideHPSecurityCheckBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "INV_HPInventorySrchPg [SearchButton]";
		if(INV_HPInventorySrchPg.verifyPresent_SearchButton(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "INV_HPInventorySrchPg [ShowHPLDetailsButton]";
		if(INV_HPInventorySrchPg.verifyPresent_ShowHPLDetailsButton(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "INV_HPInventorySrchPg [ShowProductDetailsButton]";
		if(INV_HPInventorySrchPg.verifyPresent_ShowProductDetailsButton(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "INV_HPInventorySrchPg [ShowQTYInDosesButton]";
		if(INV_HPInventorySrchPg.verifyPresent_ShowQTYInDosesButton(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "INV_HPInventorySrchPg [ExpiryFromYTextBox]";
		if(INV_HPInventorySrchPg.verifyPresent_ExpiryFromYTextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "INV_HPInventorySrchPg [ExpiryFromMTextBox]";
		if(INV_HPInventorySrchPg.verifyPresent_ExpiryFromMTextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}

		action = "INV_HPInventorySrchPg [ExpiryFromDTextBox]";
		if(INV_HPInventorySrchPg.verifyPresent_ExpiryFromDTextBox(driver,properties)!=null) {
		test.pass(action + " - verified");
		}else {
		test.fail(action + " - not present");
		}


		if (test.getStatus() != Status.PASS) {
		BaseAction.takeScreenShot(action, test, driver, reportFolder);
		}
		}catch (Exception e){
		test.fail(action + " - failed");
		throw e;
		}
		}

	public static void ValidateINV_ProdInvHPLDetPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ProdInvHPLDetPg INV_ProdInvHPLDetPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_ProdInvHPLDetPg.class);
			pageObjects.Panorama.INV_ProdInvHPLDetPg INV_ProdInvHPLDetPg=(pageObjects.Panorama.INV_ProdInvHPLDetPg)BasePage.getWebPage(pageObjects.Panorama.INV_ProdInvHPLDetPg.PAGE, driver);
			action = "INV_ProdInvHPLDetPg [PageTitleLabel]";
			if (INV_ProdInvHPLDetPg.verifyPresent_PageTitleLabel(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProdInvHPLDetPg [ProdAltIDLabel]";
			if (INV_ProdInvHPLDetPg.verifyPresent_ProdAltIDLabel(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProdInvHPLDetPg [CICodeLabel]";
			if (INV_ProdInvHPLDetPg.verifyPresent_CICodeLabel(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProdInvHPLDetPg [SearchResultRow1Button]";
			if (INV_ProdInvHPLDetPg.verifyPresent_SearchResultRow1Button(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProdInvHPLDetPg [CloseButton]";
			if (INV_ProdInvHPLDetPg.verifyPresent_CloseButton(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_ProdInvProdDetPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ProdInvProdDetPg INV_ProdInvProdDetPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_ProdInvProdDetPg.class);
			pageObjects.Panorama.INV_ProdInvProdDetPg INV_ProdInvProdDetPg=(pageObjects.Panorama.INV_ProdInvProdDetPg)BasePage.getWebPage(pageObjects.Panorama.INV_ProdInvProdDetPg.PAGE, driver);
			action = "INV_ProdInvProdDetPg [PageTitleLabel]";
			if (INV_ProdInvProdDetPg.verifyPresent_PageTitleLabel(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProdInvProdDetPg [ProdAltIDLabel]";
			if (INV_ProdInvProdDetPg.verifyPresent_ProdAltIDLabel(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProdInvProdDetPg [CICodeLabel]";
			if (INV_ProdInvProdDetPg.verifyPresent_CICodeLabel(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProdInvProdDetPg [SearchResultRow1Button]";
			if (INV_ProdInvProdDetPg.verifyPresent_SearchResultRow1Button(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProdInvProdDetPg [CloseButton]";
			if (INV_ProdInvProdDetPg.verifyPresent_CloseButton(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void ValidateINV_ProdInvQTYInDssPg(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ProdInvQTYInDssPg INV_ProdInvQTYInDssPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_ProdInvQTYInDssPg.class);
			pageObjects.Panorama.INV_ProdInvQTYInDssPg INV_ProdInvQTYInDssPg=(pageObjects.Panorama.INV_ProdInvQTYInDssPg)BasePage.getWebPage(pageObjects.Panorama.INV_ProdInvQTYInDssPg.PAGE, driver);
			action = "INV_ProdInvQTYInDssPg [PageTitleLabel]";
			if (INV_ProdInvQTYInDssPg.verifyPresent_PageTitleLabel(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProdInvQTYInDssPg [ProdAltIDLabel]";
			if (INV_ProdInvQTYInDssPg.verifyPresent_ProdAltIDLabel(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProdInvQTYInDssPg [CICodeLabel]";
			if (INV_ProdInvQTYInDssPg.verifyPresent_CICodeLabel(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProdInvQTYInDssPg [SearchResultRow1Button]";
			if (INV_ProdInvQTYInDssPg.verifyPresent_SearchResultRow1Button(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ProdInvQTYInDssPg [CloseButton]";
			if (INV_ProdInvQTYInDssPg.verifyPresent_CloseButton(driver,properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SetExpieryFromDate(WebDriver driver, Properties properties, ExtentTest test, String y, String m, String d) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_HPInventorySrchPg INV_HPInventorySrchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_HPInventorySrchPg.class);
			pageObjects.Panorama.INV_HPInventorySrchPg INV_HPInventorySrchPg=(pageObjects.Panorama.INV_HPInventorySrchPg)BasePage.getWebPage(pageObjects.Panorama.INV_HPInventorySrchPg.PAGE, driver);
			action = "Search Holding Point Inventory [ExpiryFrom Year]";
			INV_HPInventorySrchPg.fill_ExpiryFromYTextBox(y, 0);
			test.pass(action + " - filled");
			
			action = "Search Holding Point Inventory [ExpiryFrom Month]";
			INV_HPInventorySrchPg.fill_ExpiryFromMTextBox(m, 0);
			test.pass(action + " - filled");
			
			action = "Search Holding Point Inventory [ExpiryFrom Day]";
			INV_HPInventorySrchPg.fill_ExpiryFromDTextBox(d, 0);
			test.pass(action + " - filled");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void SetProdAltID(WebDriver driver, Properties properties, ExtentTest test, String expectedValue) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_HPInventorySrchPg INV_HPInventorySrchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_HPInventorySrchPg.class);
			pageObjects.Panorama.INV_HPInventorySrchPg INV_HPInventorySrchPg=(pageObjects.Panorama.INV_HPInventorySrchPg)BasePage.getWebPage(pageObjects.Panorama.INV_HPInventorySrchPg.PAGE, driver);
			action = "Search Holding Point Inventory [ProdAltID]";
			INV_HPInventorySrchPg.fill_ProdAltIDTextBox(expectedValue, 0);
			test.pass(action + " - filled");
			

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void NavigateSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_HPInventorySrchPg INV_HPInventorySrchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_HPInventorySrchPg.class);
			pageObjects.Panorama.INV_HPInventorySrchPg INV_HPInventorySrchPg=(pageObjects.Panorama.INV_HPInventorySrchPg)BasePage.getWebPage(pageObjects.Panorama.INV_HPInventorySrchPg.PAGE, driver);
			action = "Search Holding Point Inventory [Search Button]";
			INV_HPInventorySrchPg.click_SearchButton(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void NavigateHPSearch(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		try {

		//	pageObjects.Panorama.INV_HPInventorySrchPg INV_HPInventorySrchPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_HPInventorySrchPg.class);
			pageObjects.Panorama.INV_HPInventorySrchPg INV_HPInventorySrchPg=(pageObjects.Panorama.INV_HPInventorySrchPg)BasePage.getWebPage(pageObjects.Panorama.INV_HPInventorySrchPg.PAGE, driver);
			action = "Search Holding Point Inventory [HPSearch Button]";
			INV_HPInventorySrchPg.click_HPSearchLink(properties);
			// Thread.sleep(Properties.waitShort);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}
	public static boolean VerifyFistRowFound(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		boolean isFound = false;
		String action = "";
		try {

		//	pageObjects.Panorama.INV_HPInventorySrchPg INV_HPInventorySrchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_HPInventorySrchPg.class);
			pageObjects.Panorama.INV_HPInventorySrchPg INV_HPInventorySrchPg=(pageObjects.Panorama.INV_HPInventorySrchPg)BasePage.getWebPage(pageObjects.Panorama.INV_HPInventorySrchPg.PAGE, driver);
			action = "Search Holding Point Inventory [Results First Row RadioButton]";
			if (INV_HPInventorySrchPg.verifyEnabled_SearchResultRow1RadioButton(properties) != null) {
				isFound = true;
				test.info(action + " - search returns results");
			} else {
				test.info(action + " - search doesn't return results");
			}
			// Thread.sleep(Properties.waitShort);

			return isFound;
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void SelectResultsFistRow(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_HPInventorySrchPg INV_HPInventorySrchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_HPInventorySrchPg.class);
			pageObjects.Panorama.INV_HPInventorySrchPg INV_HPInventorySrchPg=(pageObjects.Panorama.INV_HPInventorySrchPg)BasePage.getWebPage(pageObjects.Panorama.INV_HPInventorySrchPg.PAGE, driver);
			action = "Search Holding Point Inventory [Results First Row RadioButton]";
			INV_HPInventorySrchPg.select_SearchResultRow1RadioButton(properties);
			test.pass(action + " - selected");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateShowHPLDetails(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_HPInventorySrchPg INV_HPInventorySrchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_HPInventorySrchPg.class);
			pageObjects.Panorama.INV_HPInventorySrchPg INV_HPInventorySrchPg=(pageObjects.Panorama.INV_HPInventorySrchPg)BasePage.getWebPage(pageObjects.Panorama.INV_HPInventorySrchPg.PAGE, driver);
			action = "Search Holding Point Inventory [Show HPL Details  Button]";
			INV_HPInventorySrchPg.waitForDisabledElement(driver, INV_HPInventorySrchPg.getElement_ShowHPLDetailsButton(driver, properties),properties);
			INV_HPInventorySrchPg.click_ShowHPLDetailsButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateShowProductDetails(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_HPInventorySrchPg INV_HPInventorySrchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_HPInventorySrchPg.class);
			pageObjects.Panorama.INV_HPInventorySrchPg INV_HPInventorySrchPg=(pageObjects.Panorama.INV_HPInventorySrchPg)BasePage.getWebPage(pageObjects.Panorama.INV_HPInventorySrchPg.PAGE, driver);
			action = "Search Holding Point Inventory [ShowProductDetails Button]";
			INV_HPInventorySrchPg.click_ShowProductDetailsButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
	
	public static void NavigateShowQTYInDoses(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_HPInventorySrchPg INV_HPInventorySrchPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_HPInventorySrchPg.class);
			pageObjects.Panorama.INV_HPInventorySrchPg INV_HPInventorySrchPg=(pageObjects.Panorama.INV_HPInventorySrchPg)BasePage.getWebPage(pageObjects.Panorama.INV_HPInventorySrchPg.PAGE, driver);
			action = "Search Holding Point Inventoryy [ShowQTYInDoses Button]";
			INV_HPInventorySrchPg.click_ShowQTYInDosesButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateShowHPLDetailsClose(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ProdInvHPLDetPg INV_ProdInvHPLDetPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_ProdInvHPLDetPg.class);
			pageObjects.Panorama.INV_ProdInvHPLDetPg INV_ProdInvHPLDetPg=(pageObjects.Panorama.INV_ProdInvHPLDetPg)BasePage.getWebPage(pageObjects.Panorama.INV_ProdInvHPLDetPg.PAGE, driver);
			action = "Holding Point Location Details [Close Button]";
			INV_ProdInvHPLDetPg.click_CloseButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
	
	public static void NavigateShowProductDetailsClose(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ProdInvProdDetPg INV_ProdInvProdDetPg = PageFactory.initElements(driver, pageObjects.Panorama.INV_ProdInvProdDetPg.class);
			pageObjects.Panorama.INV_ProdInvProdDetPg INV_ProdInvProdDetPg=(pageObjects.Panorama.INV_ProdInvProdDetPg)BasePage.getWebPage(pageObjects.Panorama.INV_ProdInvProdDetPg.PAGE, driver);
			action = "Product Details [Close Button]";
			INV_ProdInvProdDetPg.click_CloseButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
	
	public static void NavigateShowQTYInDosesClose(WebDriver driver, Properties properties, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
		//	pageObjects.Panorama.INV_ProdInvQTYInDssPg INV_ProdInvQTYInDssPg = PageFactory.initElements(driver,	pageObjects.Panorama.INV_ProdInvQTYInDssPg.class);
			pageObjects.Panorama.INV_ProdInvQTYInDssPg INV_ProdInvQTYInDssPg=(pageObjects.Panorama.INV_ProdInvQTYInDssPg)BasePage.getWebPage(pageObjects.Panorama.INV_ProdInvQTYInDssPg.PAGE, driver);
			action = "Quantity In Doses [Close Button]";
			INV_ProdInvQTYInDssPg.click_CloseButton(properties);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
}
