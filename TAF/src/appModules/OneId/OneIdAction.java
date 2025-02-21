package appModules.OneId;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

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
		Util.printLog(test,action + " - " + result,5,properties);
	}
	
	public static void AnswerSecurityQuestions(WebDriver driver, Properties properties, ExcelUtils ExcelUtils,
			String dataRowNumber, ExtentReports report, ExtentTest test, String result, String reportFolder)
			throws Exception {
		String action = "";

		try {
			pageObjects.OneId.SecurityQuestionsPg SecurityQuestionsPg = (pageObjects.OneId.SecurityQuestionsPg) BasePage
					.getWebPage(pageObjects.OneId.SecurityQuestionsPg.PAGE, driver);

//			if (ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 7).equalsIgnoreCase("NA")) {
//				return;
//			}
						
			String[] SequreQuestionAnswers = ExcelUtils.getCellData(Integer.parseInt(dataRowNumber) - 1, 7).split("\\|");
			
			for (String QuestionAnswer : SequreQuestionAnswers) {
				action = "Answer security questions [wait For Page Loaded]";
				pageObjects.OneId.SecurityQuestionsPg.waitForPageLoaded(new WebDriverWait(driver, Duration.ofSeconds(properties.waitLong/1000)));
				
				action = "Answer security questions [Verify Present]";
				if (SecurityQuestionsPg.verifyPresent_QuestionLabel(driver, properties) != null
						&& SecurityQuestionsPg.verifyPresent_AnswerTextBox(driver, properties) != null
						&& SecurityQuestionsPg.verifyPresent_ContinueButton(driver, properties) != null) {
					Util.printLog(test,action + " - Present",5,properties);
					Thread.sleep(properties.waitLong);
					action = "Answer security questions [Get Question]";
					//doesn't help SecurityQuestionsPg.waitForElement(driver, SecurityQuestionsPg.getElement_QuestionLabel(driver, properties), properties);
					String question = SecurityQuestionsPg.getText_QuestionLabel();
					Util.printLog(test,action + " - " + question,5,properties);
					
					String[] lQuestionAnswer = QuestionAnswer.split("=");

					if (question.contains(lQuestionAnswer[0])) {
						action = "Answer security questions - question [" + question + "] answer [" + lQuestionAnswer[1] + "]";
						Util.printLog(test,action,5,properties);
						Thread.sleep(properties.waitLong);
						//doesn't help SecurityQuestionsPg.waitForElement(driver, SecurityQuestionsPg.getElement_AnswerTextBox(driver, properties), properties);
						SecurityQuestionsPg.fill_AnswerTextBox(lQuestionAnswer[1], 0);
						Thread.sleep(properties.waitLong);
						SecurityQuestionsPg.waitForElement(driver, SecurityQuestionsPg.getElement_ContinueButton(driver, properties), properties);
						SecurityQuestionsPg.click_ContinueButton(properties);						
					}
				}else {
					Util.printLog(test,action + " - Not Present",5,properties);
				}
				Thread.sleep(properties.waitLong);
			}
			
		} catch (Exception e) {
			test.fail(action + " - failed");
			throw e;
		}
		
		Util.printLog(test,action + " - " + result,5,properties);
	}
}
