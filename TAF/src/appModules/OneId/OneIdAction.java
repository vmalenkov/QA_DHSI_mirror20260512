package appModules.OneId;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import appModules.BaseAction;
import pageObjects.BasePage;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class OneIdAction extends BaseAction {

	public static void Login(WebDriver driver, Properties properties, ExcelUtils ExcelUtils, String dataRowNumber, ExtentReports report, ExtentTest test,
			String result, String reportFolder) throws Exception {
		String action = "";
		
		try{
			pageObjects.OneId.Login LoginPage = (pageObjects.OneId.Login)BasePage.getWebPage(pageObjects.OneId.Login.PAGE, driver);
			
			action = "OneId Portal [Click Header SignIn Button]";
			LoginPage.click_HeaderSignInButton(properties);
		    
		    action = "OneId Portal [Click OneID Button]";
		    LoginPage.click_OneIDButton(properties);
			
			action = "OneId Portal [Set Login Id]";
			LoginPage.fill_LoginIDTextBox(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 3), 0);
			action = "OneId Portal [Set Login Id]";
			LoginPage.fill_PasswordTextBox(ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 4), 0);
			
			action = "OneId Portal [Click Login Button]";
		    LoginPage.click_LoginButton(properties);
		    
		    Thread.sleep(properties.waitShort);
			
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
}
