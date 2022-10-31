package appModules.CPP;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

//import utility.ExcelUtils;

public class ProxyInfoPageActions extends BaseAction{
	
	public static String confirmationCode = "";
	
	public static void proxyInfoPage(WebDriver driver, Properties properties, ExtentTest test, String yesNo, String proxyName, String proxyPhone, String relationship, String eligibilityGroup, String dose) throws Exception {
		String action = "";
		pageObjects.CPP.VABProxyInfo proxyInfo = (pageObjects.CPP.VABProxyInfo)BasePage.getWebPage(pageObjects.CPP.VABProxyInfo.PAGE, driver);
		pageObjects.CPP.VABConfirmation confirmation = (pageObjects.CPP.VABConfirmation)BasePage.getWebPage(pageObjects.CPP.VABConfirmation.PAGE, driver);
		pageObjects.CPP.VABScreening vabScreening = (pageObjects.CPP.VABScreening)BasePage.getWebPage(pageObjects.CPP.VABScreening.PAGE, driver);
		try {
			if(yesNo.toUpperCase().equals("NO")) {
			action = "Select No";
			if(proxyInfo.verifyPresent_NoRadioButton(driver, properties)!=null) {
				proxyInfo.select_NoRadioButton(properties);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
			} else {
				if(yesNo.toUpperCase().equals("YES")) {
					action = "Select Yes";
					if(proxyInfo.verifyPresent_YesRadioButton(driver, properties)!=null) {
						proxyInfo.select_YesRadioButton(properties);
						  test.pass(action);
						  //Thread.sleep(Properties.waitLong * 4);
					  }else {
						  test.fail(action + " - not present");
					  }
					action = "Proxy Name";
					if(proxyInfo.verifyPresent_ProxyNameTextBox(driver, properties)!=null) {
						proxyInfo.fill_ProxyNameTextBox(proxyName, 500);
						  test.pass(action);
						  //Thread.sleep(Properties.waitLong * 4);
					  }else {
						  test.fail(action + " - not present");
					  }
					action = "Proxy Phone";
					if(proxyInfo.verifyPresent_ProxyPhoneTextBox(driver, properties)!=null) {
						proxyInfo.fill_ProxyPhoneTextBox(proxyPhone, 500);
						  test.pass(action);
						  //Thread.sleep(Properties.waitLong * 4);
					  }else {
						  test.fail(action + " - not present");
					  }
					action = "Select relationship";
					if(proxyInfo.verifyPresent_RelationshipLabel(driver, properties)!=null) {
						proxyInfo.click_RelationshipLabel(properties);
						if(relationship.toUpperCase().equals("PARENT")) {
							proxyInfo.click_ParentLabel(properties);
							test.pass(action);
						}
						if(relationship.toUpperCase().equals("SPOUSE")) {
							proxyInfo.click_SpouseLabel(properties);
							test.pass(action);
						}
						if(relationship.toUpperCase().equals("CHILD")) {
							proxyInfo.click_ChildLabel(properties);
							test.pass(action);
						}
						if(relationship.toUpperCase().equals("FRIEND")) {
							proxyInfo.click_FriendLabel(properties);
							test.pass(action);
						}
						if(relationship.toUpperCase().equals("GRANDPARENT")) {
							proxyInfo.click_GrandparentLabel(properties);
							test.pass(action);
						}
						if(relationship.toUpperCase().equals("ROOMMATE")) {
							proxyInfo.click_RoommateLabel(properties);
							test.pass(action);
						}
						if(relationship.toUpperCase().equals("POA")) {
							proxyInfo.click_POALabel(properties);
							test.pass(action);
						}
						if(relationship.toUpperCase().equals("SDM")) {
							proxyInfo.click_SDMLabel(properties);
							test.pass(action);
						}
						if(relationship.toUpperCase().equals("OTHER")) {
							proxyInfo.click_OtherLabel(properties);
							test.pass(action);
						}
						  //Thread.sleep(Properties.waitLong * 4);
					  }else {
						  test.fail(action + " - not present");
					  }
			}
		}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action + " - failed");
		}
		Thread.sleep(properties.waitShort);
		
		if(!CPPHomePageActions.CPP) {
			try {
				action = "Select eligibility group -" + eligibilityGroup ;
				if(eligibilityGroup.toUpperCase().equals("FIRST")) {
					  proxyInfo.click_FirstLabel(properties);
					  test.pass(action);
					  //Thread.sleep(Properties.waitLong * 4);
				  }
				else if(eligibilityGroup.toUpperCase().equals("SECOND")) {
					  proxyInfo.click_SecondLabel(properties);
					  test.pass(action);
				  }
				else if(eligibilityGroup.toUpperCase().equals("SECONDNONHC")) {
					  proxyInfo.click_SecondNonHCLabel(properties);
					  test.pass(action);
				  }
				else if(eligibilityGroup.toUpperCase().equals("BOOSTER5PLUS")) {
					  proxyInfo.click_Booster5PlusLabel(properties);
					  test.pass(action);
				  }
				else if(eligibilityGroup.toUpperCase().equals("BOOSTER12PLUSHC")) {
					  proxyInfo.click_Booster12PlusHCLabel(properties);
					  test.pass(action);
				  }
				else if(eligibilityGroup.toUpperCase().equals("BOOSTERNONHC")) {
					  proxyInfo.click_BoosterNonHCLabel(properties);
					  test.pass(action);
				  }
				else if(eligibilityGroup.toUpperCase().equals("BOOSTERJANSSEN")) {
					  proxyInfo.click_BoosterJanssenLabel(properties);
					  test.pass(action);
				  }
				else if(eligibilityGroup.toUpperCase().equals("FOURTHIMMUNOCOMPROMISED")) {
					  proxyInfo.click_FourthImmunocompromisedLabel(properties);
					  test.pass(action);
				  }
				else if(eligibilityGroup.toUpperCase().equals("FOURTHNONHC")) {
					  proxyInfo.click_FourthNonHCLabel(properties);
					  test.pass(action);
				  }
				else
					test.fail(action + " - not present");
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				test.fail(action + " - failed");
			}
			try {
				action = "Select dose -" + dose ;
				if(dose.toUpperCase().equals("FIRST")) {
					  vabScreening.select_FirstDoseRadioButton(properties);
					  test.pass(action);
					  //Thread.sleep(Properties.waitLong * 4);
				  }
				else if(dose.toUpperCase().equals("SECOND")) {
					  vabScreening.select_SecondDoseRadioButton(properties);
					  test.pass(action);
				  }
				else if(dose.toUpperCase().equals("BOOSTER")) {
					  vabScreening.select_BoosterDoseRadioButton(properties);
					  test.pass(action);
				  }
				else if(dose.toUpperCase().equals("FOURTH")) {
					  vabScreening.select_FourthDoseRadioButton(properties);
					  test.pass(action);
				  }
				else
					test.fail(action + " - not present");
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				test.fail(action + " - failed");
			} 
		}
		Thread.sleep(properties.waitShort);
		try {
			action = "Click continue button";
			if(proxyInfo.verifyPresent_ContinueButton(driver, properties)!=null) {
				proxyInfo.click_ContinueButton_JavascriptExecutor(driver, properties);
				  test.pass(action);
				  Thread.sleep(properties.waitShort);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action + " - failed");
		}
		Thread.sleep(properties.waitShort);
		try {
			action = "Verify confirmation page";
			if(confirmation.verifyPresent_SuccessMessageLabel(driver, properties)!=null) {
				 if(confirmation.verifyText_SuccessMessageLabel(confirmation.defaultvalue_SuccessMessageLabel()) || confirmation.verifyText_SuccessMessageLabel("Votre rendez-vous a été pris avec succès.")) {
					  confirmationCode = confirmation.getText_ConfirmationCodeLabel();
					  test.pass(action + " - verified" + " Confirmation code:" + confirmationCode);
				  }else {
					  test.fail(action + " - Title [" + confirmation.getText_SuccessMessageLabel() 
					  				+ "] doesn't match expected [" + confirmation.defaultvalue_SuccessMessageLabel() + "]");
				  }
				  //test.pass(action);
				  //Thread.sleep(properties.waitShort);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action + " - failed");
		}
		
	}
	
		
}
