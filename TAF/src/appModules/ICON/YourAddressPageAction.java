package appModules.ICON;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import com.aventstack.extentreports.ExtentTest;

import ae.common.data.Address;
import ae.common.data.Client;
import appModules.BaseAction;
import utility.Properties;

public class YourAddressPageAction extends BaseAction{	
	
	public static void enterYourInfo(WebDriver driver,Properties properties, ExtentTest test, Address address) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			pageObjects.ICON.YourAddressPage YourAddressPage=PageFactory.initElements(driver, pageObjects.ICON.YourAddressPage.class);
			  
			action = "ICON [YourAddressPage DoNotSeeAddressCheckBox]";	
			YourAddressPage.select_DoNotSeeAddressCheckBox(properties);
			test.pass(action + " - checked");
			  
			action = "ICON [YourAddressPage StreetNb]";	
			if(!address.StreetNb.equalsIgnoreCase("NA")) {
				YourAddressPage.fill_StreetNbTextBox(address.StreetNb,0);
				test.pass(action + " - entered");
			}
			  
			action = "ICON [YourAddressPage Unit]";	
			if(!address.Unit.equalsIgnoreCase("NA")) {
				YourAddressPage.fill_UnitTextBox(address.Unit,0);
				test.pass(action + " - entered");
			}
			  
			action = "ICON [YourAddressPage Street]";	
			if(!address.Street.equalsIgnoreCase("NA")) {
				YourAddressPage.fill_StreetTextBox(address.Street,0);
				test.pass(action + " - entered");
			}
						  
			action = "ICON [YourAddressPage StreetType]";	
			if(!address.StreetType.equalsIgnoreCase("NA")) {
				YourAddressPage.fill_StreetTypeTextBox(address.StreetType,0);
				test.pass(action + " - entered");
			}
			  
			action = "ICON [YourAddressPage StreetDirection]";	
			if(!address.StreetDirection.equalsIgnoreCase("NA")) {
				YourAddressPage.fill_StreetDirectionTextBox(address.StreetDirection,0);
				test.pass(action + " - entered");
			}
			
			action = "ICON [YourAddressPage City]";	
			if(!address.City.equalsIgnoreCase("NA")) {
				YourAddressPage.fill_CityTextBox(address.City,0);
				test.pass(action + " - entered");
			}
			
			action = "ICON [YourAddressPage Province]";	
			if(!address.Province.equalsIgnoreCase("NA")) {
				YourAddressPage.select_ProvinceDropDown(address.Province, properties);
				test.pass(action + " - selected");
			}
			
			action = "ICON [YourAddressPage ZIP]";	
			if(!address.ZIP.equalsIgnoreCase("NA")) {
				YourAddressPage.fill_ZIPTextBox(address.ZIP,0);
				test.pass(action + " - entered");
			}
			
			action = "ICON [YourAddressPage SaveAndProceedToImmunizations Button]";	
			YourAddressPage.click_SaveAndProceedToImmunizationsButton_JavascriptExecutor(driver, properties);
			test.pass(action + " - clicked");
				  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void verifyAddressTypes(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			pageObjects.ICON.YourAddressPage YourAddressPage=PageFactory.initElements(driver, pageObjects.ICON.YourAddressPage.class);
			  
			action = "ICON [YourAddressPage AddressTypeStreetButton]";	
			if(YourAddressPage.verifyPresent_AddressTypeStreetButton(driver, properties)!= null){	
				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");
			  }
			
			action = "ICON [YourAddressPage AddressTypeRuralButton]";	
			if(YourAddressPage.verifyPresent_AddressTypeRuralButton(driver, properties)!= null){	
				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");
			  }
			action = "ICON [YourAddressPage AddressTypePoBoxButton]";	
			if(YourAddressPage.verifyPresent_AddressTypePoBoxButton(driver, properties)!= null){	
				  test.pass(action + " - present");
			  }else{
				  test.fail(action + " - missing");
			  }
				  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void navigateBackToPatientInfoPage(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		//System.out.println("action: browseFile");
		//System.out.println("	fileName: " + fileName);
		try{
			pageObjects.ICON.YourAddressPage YourAddressPage=PageFactory.initElements(driver, pageObjects.ICON.YourAddressPage.class);
				
			action = "ICON [YourAddressPage SaveAndProceedToImmunizations Button]";	
			YourAddressPage.click_BackToPatientButton_JavascriptExecutor(driver, properties);
			test.pass(action + " - clicked");
				  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
}
