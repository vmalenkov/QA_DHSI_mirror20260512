package appModules.REACT;

import java.util.Hashtable;
import java.util.List;

import org.openqa.selenium.By;

//import java.util.List;

//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.NoSuchElementException;
//import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.Actions;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
//import appModules.CPP.ProxyInfoPageActions;
import pageObjects.BasePage;
import utility.Properties;

//import utility.ExcelUtils;

public class DashboardActions extends BaseAction {

	public static void verifyDashboard(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.REACT.Dashboard dashboard = (pageObjects.REACT.Dashboard) BasePage
				.getWebPage(pageObjects.REACT.Dashboard.PAGE, driver);
		Thread.sleep(4000);
		try {
			action = "Verify Dashboard link in top menu";
			if (dashboard.verifyPresent_DashboardMenuLink(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");

		}

		try {
			action = "Verify Immunization link in top menu";
			if (dashboard.verifyPresent_ImmunizationMenuLink(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Inventory link in top menu";
			if (dashboard.verifyPresent_InventoryMenuLink(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Immunize Client link in top menu";
			if (dashboard.verifyPresent_ImmunizeClientSubMenuLink(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Vaccine Wastage link in top menu";
			if (dashboard.verifyPresent_VaccineWastageSubMenuLink(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Extra Doses link in top menu";
			if (dashboard.verifyPresent_ExtraDosesSubMenuLink(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Other Doses link in top menu";
			if (dashboard.verifyPresent_OtherDosesSubMenuLink(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Mass Imms Event Inv Summary link in top menu";
			if (dashboard.verifyPresent_MassImmsInvSummarySubMenuLink(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Maintain HP and View Inv link in top menu";
			if (dashboard.verifyPresent_MaintHPViewInvSubMenuLink(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Receive View Req link in top menu";
			if (dashboard.verifyPresent_RecViewReqSubMenuLink(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Return Wastage link in top menu";
			if (dashboard.verifyPresent_ReturnWastageSubMenuLink(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Move Product link in top menu";
			if (dashboard.verifyPresent_MoveProductSubMenuLink(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Adjust Product Quantity link in top menu";
			if (dashboard.verifyPresent_AdjProductQuantitySubMenuLink(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Dashboard label";
			if (dashboard.verifyPresent_DashboardLabel(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Immunization label";
			if (dashboard.verifyPresent_ImmunizationLabel(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Inventory label";
			if (dashboard.verifyPresent_InventoryLabel(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Immunize Client Tile";
			if (dashboard.verifyPresent_ImmunizeClientTileLink(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Vaccine Wastage Tile";
			if (dashboard.verifyPresent_VaccineWastageTileLink(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Extra Doses Tile";
			if (dashboard.verifyPresent_ExtraDosesTileLink(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Other Doses Tile";
			if (dashboard.verifyPresent_OtherDosesTileLink(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail("Something went wrong while looking for Other Doses Tile");
			e.printStackTrace();
		}

		try {
			action = "Verify Mass Imms Event Inv Summary Tile";
			if (dashboard.verifyPresent_MassImmsInvSummaryTileLink(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Maintain HP Location / View Inv Tile";
			if (dashboard.verifyPresent_MaintHPViewInvTileLink(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Receive and View Req Tile";
			if (dashboard.verifyPresent_RecViewReqTileLink(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Return Wastage Tile";
			if (dashboard.verifyPresent_ReturnWastageTileLink(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Move Product Tile";
			if (dashboard.verifyPresent_MoveProductTileLink(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Adjust Product Quantity Tile";
			if (dashboard.verifyPresent_AdjProductQuantityTileLink(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

		try {
			action = "Verify Sign Out button";
			if (dashboard.verifyPresent_SignOutButton(driver, properties) != null) {
				test.pass(action);
			} else {
				test.fail(action + " - not present");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			e.printStackTrace();
		}

	}

	public static void navigateToImmunizeClientsTile(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";
		pageObjects.REACT.Dashboard dashboard = (pageObjects.REACT.Dashboard) BasePage
				.getWebPage(pageObjects.REACT.Dashboard.PAGE, driver);

		try {
			// ((JavascriptExecutor)driver).executeScript("arguments[0].blur();",
			// modules.getElement_SearchButton(driver, properties));
			action = "Navigate [ImmunizeClientSubMenuLink]";

			dashboard.click_ImmunizeClientTileLink(properties);
			// if (dashboard.verifyPresent_GuidedWorkflowLabel(driver, properties) != null)
			test.pass(action + " - clicked");
			// else
			// test.fail(action + " - Guided Work Flow label not found");

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void navigateToDashboard(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.REACT.Dashboard dashboard = (pageObjects.REACT.Dashboard) BasePage
				.getWebPage(pageObjects.REACT.Dashboard.PAGE, driver);

		try {
			// ((JavascriptExecutor)driver).executeScript("arguments[0].blur();",
			// modules.getElement_SearchButton(driver, properties));
			action = "Navigate [Dashboard]";

			dashboard.click_DashboardMenuLink(properties);
			test.pass(action + " - clicked");

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static void ValidateDashboard(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
		String action = "";
		boolean isPass = true;
		try {
			pageObjects.REACT.Dashboard Dashboard = (pageObjects.REACT.Dashboard) BasePage
					.getWebPage(pageObjects.REACT.Dashboard.PAGE, driver);

			action = "Dashboard [DashboardMenuLink]";
			if (Dashboard.verifyPresent_DashboardMenuLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [ImmunizationMenuLink]";
			if (Dashboard.verifyPresent_ImmunizationMenuLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [InventoryMenuLink]";
			if (Dashboard.verifyPresent_InventoryMenuLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [ImmunizeClientSubMenuLink]";
			if (Dashboard.verifyPresent_ImmunizeClientSubMenuLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [ImmunizeClientTileLink]";
			if (Dashboard.verifyPresent_ImmunizeClientTileLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [VaccineWastageSubMenuLink]";
			if (Dashboard.verifyPresent_VaccineWastageSubMenuLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [ExtraDosesSubMenuLink]";
			if (Dashboard.verifyPresent_ExtraDosesSubMenuLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [OtherDosesSubMenuLink]";
			if (Dashboard.verifyPresent_OtherDosesSubMenuLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [MassImmsInvSummarySubMenuLink]";
			if (Dashboard.verifyPresent_MassImmsInvSummarySubMenuLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [MaintHPViewInvSubMenuLink]";
			if (Dashboard.verifyPresent_MaintHPViewInvSubMenuLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [RecViewReqSubMenuLink]";
			if (Dashboard.verifyPresent_RecViewReqSubMenuLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [ReturnWastageSubMenuLink]";
			if (Dashboard.verifyPresent_ReturnWastageSubMenuLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [MoveProductSubMenuLink]";
			if (Dashboard.verifyPresent_MoveProductSubMenuLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [AdjProductQuantitySubMenuLink]";
			if (Dashboard.verifyPresent_AdjProductQuantitySubMenuLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [DashboardLabel]";
			if (Dashboard.verifyPresent_DashboardLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [ImmunizationLabel]";
			if (Dashboard.verifyPresent_ImmunizationLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [InventoryLabel]";
			if (Dashboard.verifyPresent_InventoryLabel(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [ImmunizeClientTileLink]";
			if (Dashboard.verifyPresent_ImmunizeClientTileLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [VaccineWastageTileLink]";
			if (Dashboard.verifyPresent_VaccineWastageTileLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [ExtraDosesTileLink]";
			if (Dashboard.verifyPresent_ExtraDosesTileLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [OtherDosesTileLink]";
			if (Dashboard.verifyPresent_OtherDosesTileLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [MassImmsInvSummaryTileLink]";
			if (Dashboard.verifyPresent_MassImmsInvSummaryTileLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [MaintHPViewInvTileLink]";
			if (Dashboard.verifyPresent_MaintHPViewInvTileLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [RecViewReqTileLink]";
			if (Dashboard.verifyPresent_RecViewReqTileLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [ReturnWastageTileLink]";
			if (Dashboard.verifyPresent_ReturnWastageTileLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [MoveProductTileLink]";
			if (Dashboard.verifyPresent_MoveProductTileLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [AdjProductQuantityTileLink]";
			if (Dashboard.verifyPresent_AdjProductQuantityTileLink(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			action = "Dashboard [SignOutButton]";
			if (Dashboard.verifyPresent_SignOutButton(driver, properties) != null) {
				test.pass(action + " - verified");
			} else {
				test.fail(action + " - not present");
			}

			if (test.getStatus() != Status.PASS) {
				BaseAction.takeScreenShot(action, test, driver, reportFolder);
			}
		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}

	public static Hashtable<String, String> CheckPopUpMessages(WebDriver driver, Properties properties, ExtentTest test)
			throws Exception {
		String action = "";
		Hashtable<String, String> ret = new Hashtable<String, String>();

		pageObjects.REACT.Dashboard dashboard = (pageObjects.REACT.Dashboard) BasePage
				.getWebPage(pageObjects.REACT.Dashboard.PAGE, driver);

		try {
			action = "Pop Up Modals [Message]";

			if (dashboard.verifyPresent_PopupMessageLabel(driver, properties) == null) {
				test.info(action + " - not found");
			} else {
				List<WebElement> wel = driver.findElements(
						By.xpath(dashboard.getXPATH(dashboard.verifyPresent_PopupMessageLabel(driver, properties))));

				System.out.println(action + " - found count [" + wel.size() + "]");
				test.info(action + " - found count [" + wel.size() + "]");
				for (int j = 0; j < wel.size(); j++) {
					System.out.println("[" + j + "] [" + wel.get(j).getText() + "]");
					test.info(action + " - [" + j + "] [" + wel.get(j).getText() + "]");
					ret.put(String.valueOf(j), wel.get(j).getText());
				}
			}	

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}

		return ret;
	}
	
	public static void NavigateToImmunizeClientMenu(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.REACT.Dashboard dashboard = (pageObjects.REACT.Dashboard) BasePage
				.getWebPage(pageObjects.REACT.Dashboard.PAGE, driver);

		try {			
			action = "Dashboard [Immunization Menu]";
			
			if(dashboard.verifyPresent_ImmunizationMenuLink(driver, properties)==null) {
				test.fail(action + " - not present");
			}else {
				dashboard.click_ImmunizationMenuLink(properties);
				test.pass(action + " - clicked");
				
				action = "Dashboard [Immunize Client Sub-Menu]";
				if(dashboard.verifyPresent_ImmunizeClientSubMenuLink(driver, properties)==null) {
					test.fail(action + " - not present");
				}else {
					dashboard.click_ImmunizeClientSubMenuLink(properties);
					test.pass(action + " - clicked");
				}
			}			

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}
	
	public static void NavigateToMassImmsInvSummaryMenu(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.REACT.Dashboard dashboard = (pageObjects.REACT.Dashboard) BasePage
				.getWebPage(pageObjects.REACT.Dashboard.PAGE, driver);

		try {			
			action = "Dashboard [Immunization Menu]";
			
			if(dashboard.verifyPresent_ImmunizationMenuLink(driver, properties)==null) {
				test.fail(action + " - not present");
			}else {
				dashboard.click_ImmunizationMenuLink(properties);
				test.pass(action + " - clicked");
				
				action = "Dashboard [Mass Imms Event Inventory Summary Sub-Menu]";
				if(dashboard.verifyPresent_MassImmsInvSummarySubMenuLink(driver, properties)==null) {
					test.fail(action + " - not present");
				}else {
					dashboard.click_MassImmsInvSummarySubMenuLink(properties);
					test.pass(action + " - clicked");
				}
			}			

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}
	
	public static void NavigateToOtherDosesSubMenu(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.REACT.Dashboard dashboard = (pageObjects.REACT.Dashboard) BasePage
				.getWebPage(pageObjects.REACT.Dashboard.PAGE, driver);

		try {			
			action = "Dashboard [Immunization Menu]";
			
			if(dashboard.verifyPresent_ImmunizationMenuLink(driver, properties)==null) {
				test.fail(action + " - not present");
			}else {
				dashboard.click_ImmunizationMenuLink(properties);
				test.pass(action + " - clicked");
				
				action = "Dashboard [Other Doses Sub-Menu]";
				if(dashboard.verifyPresent_OtherDosesSubMenuLink(driver, properties) ==null) {
					test.fail(action + " - not present");
				}else {
					dashboard.click_OtherDosesSubMenuLink(properties);
					test.pass(action + " - clicked");
				}
			}			

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}
	
	public static void NavigateToExtraDosesSubMenu(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.REACT.Dashboard dashboard = (pageObjects.REACT.Dashboard) BasePage
				.getWebPage(pageObjects.REACT.Dashboard.PAGE, driver);

		try {			
			action = "Dashboard [Immunization Menu]";
			
			if(dashboard.verifyPresent_ImmunizationMenuLink(driver, properties)==null) {
				test.fail(action + " - not present");
			}else {
				dashboard.click_ImmunizationMenuLink(properties);
				test.pass(action + " - clicked");
				
				action = "Dashboard [Extra Doses Sub-Menu]";
				if(dashboard.verifyPresent_ExtraDosesSubMenuLink(driver, properties) ==null) {
					test.fail(action + " - not present");
				}else {
					dashboard.click_ExtraDosesSubMenuLink(properties);
					test.pass(action + " - clicked");
				}
			}			

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}
	
	public static void NavigateToVaccineWastageSubMenu(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		pageObjects.REACT.Dashboard dashboard = (pageObjects.REACT.Dashboard) BasePage
				.getWebPage(pageObjects.REACT.Dashboard.PAGE, driver);

		try {			
			action = "Dashboard [Immunization Menu]";
			
			if(dashboard.verifyPresent_ImmunizationMenuLink(driver, properties) == null) {
				test.fail(action + " - not present");
			}else {
				dashboard.click_ImmunizationMenuLink(properties);
				test.pass(action + " - clicked");
				
				action = "Dashboard [Vaccine Wastage Sub-Menu]";
				if(dashboard.verifyPresent_VaccineWastageSubMenuLink(driver, properties) ==null) {
					test.fail(action + " - not present");
				}else {
					dashboard.click_VaccineWastageSubMenuLink(properties);
					test.pass(action + " - clicked");
				}
			}			

		} catch (Exception e) {
			test.fail(action + " - ERROR [" + e.getMessage() + "]");
			throw e;
		}
	}
}
