package appModules.CPP;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import appModules.BaseAction;
import pageObjects.BasePage;
import utility.Properties;

//import utility.ExcelUtils;

public class ScreeningPageActions extends BaseAction{
	
	public static void fillScreeningPage(WebDriver driver, Properties properties, ExtentTest test, String HCN, String date, String vaccineFor, String PIC, String eventId) throws Exception {
		String action = "";
		pageObjects.CPP.VABScreening vabScreening = (pageObjects.CPP.VABScreening)BasePage.getWebPage(pageObjects.CPP.VABScreening.PAGE, driver);
		try {
			vabScreening.select_YesRadioButton(properties);
			action = "Enter HCN";
			if(vabScreening.verifyPresent_HCNTextBox(driver, properties)!=null) {
				  vabScreening.fill_HCNTextBox(HCN, 500);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action + " - failed");
		}
		//Dose questions removed from screening page
/*		try {
			action = "Select dose-" + dose ;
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
		} */
		try {
			action = "Enter first dose date";
			if(!date.equals("")) {
				String[] temp = date.split("-");
				vabScreening.fill_YearTextBox(temp[0], 500);
				vabScreening.fill_MonthTextBox(temp[1], 500);
				vabScreening.fill_DayTextBox(temp[2], 500);
				test.pass(action);
			}
			else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action + " - failed");
		}
		try {
			action = "Select vaccine brand-" + vaccineFor ;
			if(vaccineFor.toUpperCase().equals("ADULTS")) {
				  vabScreening.select_mRNAAdultsRadioButton(properties);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }
			else if(vaccineFor.toUpperCase().equals("CHILDREN")) {
				  vabScreening.select_mRNAChildrenRadioButton(properties);
				  test.pass(action);
			  }
			else if(vaccineFor.equals("12-29")) {
				  vabScreening.select_mRNAPfizerRadioButton(properties);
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
			action = "Enter PIC";
			if(vabScreening.verifyPresent_PICTextBox(driver, properties)!=null) {
				  vabScreening.fill_PICTextBox(PIC, 500);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action + " - failed");
		}
		try {
			action = "Enter Event ID";
			if(vabScreening.verifyPresent_EventIDTextBox(driver, properties)!=null) {
				  vabScreening.fill_EventIDTextBox(eventId, 500);
				  test.pass(action);
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			test.fail(action + " - failed");
		}
		try {
			action = "Click continue button";
			if(vabScreening.verifyPresent_ContinueButton(driver, properties)!=null) {
				  vabScreening.click_ContinueButton(properties);
				  test.pass(action);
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
