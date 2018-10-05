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

public class INVHPPAction extends BaseAction {

	public static void NavigateHPPSearch(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		try {
			//pageObjects.Panorama.INVPage INVPage=PageFactory.initElements(driver, pageObjects.Panorama.INVPage.class);
			  pageObjects.Panorama.INVPage INVPage=(pageObjects.Panorama.INVPage)BasePage.getWebPage(pageObjects.Panorama.INVPage.PAGE, driver);

			driver.manage().timeouts().implicitlyWait(Properties.waitShort, TimeUnit.MILLISECONDS);

			if (INVPage.verifyPresent_InventorySetupButton() != null) {
				action = "Inventory [Inventory Setup]";
				INVPage.click_InventorySetupButton();
				test.pass(action + " - clicked");
			}

			action = "Inventory [Holding Point Profile]";
			INVPage.click_HoldingPointProfileButton();
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		} finally {
			driver.manage().timeouts().implicitlyWait(Properties.waitImplicit, TimeUnit.MILLISECONDS);
		}
	}

	public static void ValidateINV_HPPSearchPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			//pageObjects.Panorama.INV_HPPSearchPg INV_HPPSearchPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_HPPSearchPg.class);
			 pageObjects.Panorama.INV_HPPSearchPg INV_HPPSearchPg=(pageObjects.Panorama.INV_HPPSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_HPPSearchPg.PAGE, driver);
			 
			 action = "INV_HPPSearchPg [Validate Page]";
			 INV_HPPSearchPg.ValidatePage(driver, test);
//			action = "INV_HPPSearchPg [PageTitleLabel]";
//			if (INV_HPPSearchPg.verifyPresent_PageTitleLabel() != null) {
//				test.pass(action + " - verified");
//			} else {
//				test.fail(action + " - not present");
//			}
//
//			action = "INV_HPPSearchPg [HPTypeDropDown]";
//			if (INV_HPPSearchPg.verifyPresent_HPTypeDropDown() != null) {
//				test.pass(action + " - verified");
//			} else {
//				test.fail(action + " - not present");
//			}
//
//			action = "INV_HPPSearchPg [HPDescriptionTextBox]";
//			if (INV_HPPSearchPg.verifyPresent_HPDescriptionTextBox() != null) {
//				test.pass(action + " - verified");
//			} else {
//				test.fail(action + " - not present");
//			}
//
//			action = "INV_HPPSearchPg [OverrideHPSecurityCheckBox]";
//			if (INV_HPPSearchPg.verifyPresent_OverrideHPSecurityCheckBox() != null) {
//				test.pass(action + " - verified");
//			} else {
//				test.fail(action + " - not present");
//			}
//
//			action = "INV_HPPSearchPg [SearchButton]";
//			if (INV_HPPSearchPg.verifyPresent_SearchButton() != null) {
//				test.pass(action + " - verified");
//			} else {
//				test.fail(action + " - not present");
//			}
//
//			action = "INV_HPPSearchPg [ClearButton]";
//			if (INV_HPPSearchPg.verifyPresent_ClearButton() != null) {
//				test.pass(action + " - verified");
//			} else {
//				test.fail(action + " - not present");
//			}
//
//			action = "INV_HPPSearchPg [SelectAllButton]";
//			if (INV_HPPSearchPg.verifyPresent_SelectAllButton() != null) {
//				test.pass(action + " - verified");
//			} else {
//				test.fail(action + " - not present");
//			}
//
//			action = "INV_HPPSearchPg [ChangeParamForMultHPsButton]";
//			if (INV_HPPSearchPg.verifyPresent_ChangeParamForMultHPsButton() != null) {
//				test.pass(action + " - verified");
//			} else {
//				test.fail(action + " - not present");
//			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	public static void AddHoldingPoint(WebDriver driver, ExtentTest test, String HPType, String HPDesc)
			throws Exception {

		String action = "";
		boolean isPass = true;
		try {

			SearchHoldingPoint(driver, test, HPType, HPDesc, false);

			if (test.getStatus() == Status.PASS) {
				//pageObjects.Panorama.INV_HPPSearchPg INV_HPPSearchPg = PageFactory.initElements(driver,
				//		pageObjects.Panorama.INV_HPPSearchPg.class);
				 pageObjects.Panorama.INV_HPPSearchPg INV_HPPSearchPg=(pageObjects.Panorama.INV_HPPSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_HPPSearchPg.PAGE, driver);

				action = "HPP Search [AddHP Button]";
				List<WebElement> rows = INV_HPPSearchPg.verifyPresent_SearchResultsTableBodyWebElement()
						.findElements(By.xpath(".//tr"));
				if (rows.size() < 1) {
					SearchHoldingPoint(driver, test, HPType, HPDesc, true);
					rows = INV_HPPSearchPg.verifyPresent_SearchResultsTableBodyWebElement()
							.findElements(By.xpath(".//tr"));
				}
				
				if (rows.size() == 1) {
					INV_HPPSearchPg.waitForDisabledElement(driver, INV_HPPSearchPg.getElement_SelectAllButton());
					INV_HPPSearchPg.click_SelectAllButton();
				} else if (rows.size() > 1) {
					INV_HPPSearchPg.waitForDisabledElement(driver, INV_HPPSearchPg.getElement_FirstRowSelectCheckBox());
					INV_HPPSearchPg.select_FirstRowSelectCheckBox();
				} else {
					throw new Exception(action + "HP [" + HPType + "; " + HPDesc + "] - not found");
				}
				
				INV_HPPSearchPg.waitForDisabledElement(driver, INV_HPPSearchPg.getElement_AddHPButton());
				INV_HPPSearchPg.click_AddHPButton();
				test.pass(action + " - clicked");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
	
	public static void SearchHoldingPoint(WebDriver driver, ExtentTest test, String HPType, String HPDesc)
			throws Exception {
		
		SearchHoldingPoint(driver, test, HPType, HPDesc, true);
	
	}

	public static void SearchHoldingPoint(WebDriver driver, ExtentTest test, String HPType, String HPDesc, boolean OverrideHPSecurity)
			throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			//pageObjects.Panorama.INV_HPPSearchPg INV_HPPSearchPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_HPPSearchPg.class);
			 pageObjects.Panorama.INV_HPPSearchPg INV_HPPSearchPg=(pageObjects.Panorama.INV_HPPSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_HPPSearchPg.PAGE, driver);
			 
			if (OverrideHPSecurity) {
				action = "HPP Search [OverrideHPSecurity CheckBox]";
				INV_HPPSearchPg.select_OverrideHPSecurityCheckBox();
				test.pass(action + " - selected");
			}else {
				action = "HPP Search [OverrideHPSecurity CheckBox]";
				INV_HPPSearchPg.deSelect_OverrideHPSecurityCheckBox();
				test.pass(action + " - deselected");
			}

			Thread.sleep(Properties.waitShort);
			
			HPType = HPType.equals("NA")?"":HPType;
			
			if (!HPType.isEmpty()) {
				action = "HPP Search [HPType DropDown]";
				INV_HPPSearchPg.select_HPTypeDropDown(HPType);
				test.pass(action + " - selected");
			}
			
			HPDesc = HPDesc.equals("NA")?"":HPDesc;
			
			if (!HPDesc.isEmpty()) {
				action = "HPP Search [HPDescription TextBox]";
				INV_HPPSearchPg.fill_HPDescriptionTextBox(HPDesc, Properties.waitShort);
				
				INV_HPPSearchPg.click_HPDescriptionWebElement();
				test.pass(action + " - filled");
			}
			
			//TODO: Select HP Status
			action = "HPP Search [HPStatus List]";
			INV_HPPSearchPg.select_HPStatusDropDown("Active");

			action = "HPP Search [Search Button]";
			INV_HPPSearchPg.click_SearchButton();
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void SelectResultsFistRow(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			//pageObjects.Panorama.INV_HPPSearchPg INV_HPPSearchPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_HPPSearchPg.class);
			 pageObjects.Panorama.INV_HPPSearchPg INV_HPPSearchPg=(pageObjects.Panorama.INV_HPPSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_HPPSearchPg.PAGE, driver);

			action = "HPP Search [Results First Row CheckBox]";
			INV_HPPSearchPg.select_FirstRowSelectCheckBox();
			test.pass(action + " - selected");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
	
	public static void SelectResultsAll(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			//pageObjects.Panorama.INV_HPPSearchPg INV_HPPSearchPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_HPPSearchPg.class);
			 pageObjects.Panorama.INV_HPPSearchPg INV_HPPSearchPg=(pageObjects.Panorama.INV_HPPSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_HPPSearchPg.PAGE, driver);

			action = "HPP Search [Select All Button]";
			INV_HPPSearchPg.click_SelectAllButton();
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void NavigateHoldingPointProfile(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			//pageObjects.Panorama.INV_HPPSearchPg INV_HPPSearchPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_HPPSearchPg.class);
			 pageObjects.Panorama.INV_HPPSearchPg INV_HPPSearchPg=(pageObjects.Panorama.INV_HPPSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_HPPSearchPg.PAGE, driver);

			action = "HPP Search [Update Button]";
			INV_HPPSearchPg.waitForDisabledElement(driver, INV_HPPSearchPg.getElement_UpdateButton());
			INV_HPPSearchPg.click_UpdateButton();
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
	
	public static void NavigateChangeParamForMultHPs(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			//pageObjects.Panorama.INV_HPPSearchPg INV_HPPSearchPg = PageFactory.initElements(driver,
			//		pageObjects.Panorama.INV_HPPSearchPg.class);
			 pageObjects.Panorama.INV_HPPSearchPg INV_HPPSearchPg=(pageObjects.Panorama.INV_HPPSearchPg)BasePage.getWebPage(pageObjects.Panorama.INV_HPPSearchPg.PAGE, driver);

			action = "HPP Search [ChangeParamForMultHPs Button]";
			
			INV_HPPSearchPg.waitForDisabledElement(driver, INV_HPPSearchPg.getElement_ChangeParamForMultHPsButton());
			INV_HPPSearchPg.click_ChangeParamForMultHPsButton();
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void ValidateINV_HPPPage(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_HPPPage INV_HPPPage = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_HPPPage.class);

			action = "INV_HPPPage [PageTitleLabel]";
			if (INV_HPPPage.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPPPage [HPCodeTextBox]";
			if (INV_HPPPage.verifyPresent_HPCodeTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPPPage [HPNameTextBox]";
			if (INV_HPPPage.verifyPresent_HPNameTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPPPage [StatusDropDown]";
			if (INV_HPPPage.verifyPresent_StatusDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPPPage [EffectiveFromYTextBox]";
			if (INV_HPPPage.verifyPresent_EffectiveFromYTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPPPage [EffectiveFromMTextBox]";
			if (INV_HPPPage.verifyPresent_EffectiveFromMTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPPPage [EffectiveFromDTextBox]";
			if (INV_HPPPage.verifyPresent_EffectiveFromDTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPPPage [DefReplenishmentSourceDropDown]";
			if (INV_HPPPage.verifyPresent_DefReplenishmentSourceDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPPPage [DefaultIncomingDeliveryFrequencyDropDown]";
			if (INV_HPPPage.verifyPresent_DefaultIncomingDeliveryFrequencyDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPPPage [NextDefInDeliveryFrequencyDateYTextBox]";
			if (INV_HPPPage.verifyPresent_NextDefInDeliveryFrequencyDateYTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPPPage [NextDefInDeliveryFrequencyDateMTextBox]";
			if (INV_HPPPage.verifyPresent_NextDefInDeliveryFrequencyDateMTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPPPage [NextDefInDeliveryFrequencyDateDTextBox]";
			if (INV_HPPPage.verifyPresent_NextDefInDeliveryFrequencyDateDTextBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPPPage [SystemInventoryControlDropDown]";
			if (INV_HPPPage.verifyPresent_SystemInventoryControlDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPPPage [ProductDataTableWebElement]";
			if (INV_HPPPage.verifyPresent_ProductDataTableWebElement() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPPPage [AddCIButton]";
			if (INV_HPPPage.verifyPresent_AddCIButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPPPage [AddressDataTableWebElement]";
			if (INV_HPPPage.verifyPresent_AddressDataTableWebElement() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPPPage [AddNewAddressButton]";
			if (INV_HPPPage.verifyPresent_AddNewAddressButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPPPage [ContactDataTableWebElement]";
			if (INV_HPPPage.verifyPresent_ContactDataTableWebElement() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPPPage [AddNewContactButton]";
			if (INV_HPPPage.verifyPresent_AddNewContactButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPPPage [SaveButton]";
			if (INV_HPPPage.verifyPresent_SaveButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_HPPPage [CancelButton]";
			if (INV_HPPPage.verifyPresent_CancelButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

	
	
	public static void NavigateChangeParamForMultHPsSelectAll(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_ChngParamMltHPPg INV_ChngParamMltHPPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_ChngParamMltHPPg.class);

			action = "ChangeParametersForMultipleHoldingPoints [SelectAll Button]";
			INV_ChngParamMltHPPg.click_SelectAllButton();
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}
	
	public static void NavigateChangeParamForMultHPsCancel(WebDriver driver, ExtentTest test) throws Exception {

		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_ChngParamMltHPPg INV_ChngParamMltHPPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_ChngParamMltHPPg.class);

			action = "ChangeParametersForMultipleHoldingPoints [Cancel Button]";
			INV_ChngParamMltHPPg.click_CancelButton();
			//BaseAction.acceptAlert(driver);
			test.pass(action + " - clicked");
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}

	}

	public static void ValidateINV_ChngParamMltHPPg(WebDriver driver, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.Panorama.INV_ChngParamMltHPPg INV_ChngParamMltHPPg = PageFactory.initElements(driver,
					pageObjects.Panorama.INV_ChngParamMltHPPg.class);

			action = "INV_ChngParamMltHPPg [PageTitleLabel]";
			if (INV_ChngParamMltHPPg.verifyPresent_PageTitleLabel() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ChngParamMltHPPg [HPListTableWebElement]";
			if (INV_ChngParamMltHPPg.verifyPresent_HPListTableWebElement() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ChngParamMltHPPg [SelectAllButton]";
			if (INV_ChngParamMltHPPg.verifyPresent_SelectAllButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ChngParamMltHPPg [HPRow1CheckBox]";
			if (INV_ChngParamMltHPPg.verifyPresent_HPRow1CheckBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ChngParamMltHPPg [HPTypeDropDown]";
			if (INV_ChngParamMltHPPg.verifyPresent_HPTypeDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ChngParamMltHPPg [HPStatusDropDown]";
			if (INV_ChngParamMltHPPg.verifyPresent_HPStatusDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ChngParamMltHPPg [DefReplenishmentSourceDropDown]";
			if (INV_ChngParamMltHPPg.verifyPresent_DefReplenishmentSourceDropDown() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ChngParamMltHPPg [HPPProductRow1CheckBox]";
			if (INV_ChngParamMltHPPg.verifyPresent_HPPProductRow1CheckBox() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ChngParamMltHPPg [UpdateButton]";
			if (INV_ChngParamMltHPPg.verifyPresent_UpdateButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ChngParamMltHPPg [ViewChangesButton]";
			if (INV_ChngParamMltHPPg.verifyPresent_ViewChangesButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "INV_ChngParamMltHPPg [CancelButton]";
			if (INV_ChngParamMltHPPg.verifyPresent_CancelButton() != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
	}

}
