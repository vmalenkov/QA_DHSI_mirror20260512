package appModules.CCM;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
//import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;

import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import pageObjects.BasePage.IdentifierType;
import utility.Properties;
import utility.Util;

import java.text.SimpleDateFormat;
import java.util.Calendar;

//import utility.ExcelUtils;

public class LabResultAction extends BaseAction{
		
	public static void CreateLabResult(WebDriver driver,Properties properties, ExtentTest test, String reportingLabName, String testCode, String interpretationValue, String collectionDate, String reportedDate) throws Exception{
		String action = "";
		try{
			  Actions actions = new Actions(driver);
			  String clientTab = "//div[@aria-label='Subtabs for " + Client.FirstName + " " + Client.LastName + "']";
			  WebElement element = driver.findElement(By.xpath(clientTab + "//following::a[@title='Outreach Underway']"));
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", element);
			  Thread.sleep(properties.waitShort);
			  ((JavascriptExecutor)driver).executeScript("arguments[0].click();", element);
			  pageObjects.CCM.Investigations investigations1 = (pageObjects.CCM.Investigations)BasePage.getWebPage(pageObjects.CCM.Investigations.PAGE, driver);
			  pageObjects.CCM.LabResults labResult = (pageObjects.CCM.LabResults)BasePage.getWebPage(pageObjects.CCM.LabResults.PAGE, driver);
			  actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  Thread.sleep(properties.waitShort);
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations1.getElement_DetailsLabel(driver, properties));
			  Thread.sleep(properties.waitShort);
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations1.getElement_VirtualAssistantLabel(driver, properties));
			  //actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  Thread.sleep(properties.waitShort);
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations1.getElement_FollowUpLabel(driver, properties));
			  Thread.sleep(properties.waitShort);
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations1.getElement_PermanentAddressLabel(driver, properties));
			  //actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  Thread.sleep(properties.waitShort);
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations1.getElement_CurrentAddressLabel(driver, properties));
			  Thread.sleep(properties.waitShort);
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations1.getElement_EpidemiologicalInfoLabel(driver, properties));
			  //actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  Thread.sleep(properties.waitShort);
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations1.getElement_InvestigationClosureLabel(driver, properties));
			  //actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  Thread.sleep(properties.waitShort);
			  //actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  Thread.sleep(properties.waitShort);
			  //((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations1.getElement_SourceSystemTextBox(driver, properties));
			  //actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  Thread.sleep(properties.waitShort*3);
			  //actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations1.getElement_MonitoringEventsLabel(driver, properties));
			  //actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations1.getElement_VANotesLabel(driver, properties));
			  //actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  Thread.sleep(properties.waitShort*3);
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations1.getElement_ClinicalNotesLabel(driver, properties));
			  //actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  Thread.sleep(properties.waitShort*3);
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations1.getElement_LabResultsLabel(driver, properties));
			  WebElement newLabResultButton = driver.findElement(By.xpath(clientTab + "//following::span[text()='Lab Results']/following::a[1]"));
			  
			  action = "Click create New Lab Result";
			  if(labResult.verifyPresent_NewButton(driver, properties)!=null) {
				  //labResult.click_NewButton_JavascriptExecutor(driver, properties);
				  ((JavascriptExecutor)driver).executeScript("arguments[0].click();", newLabResultButton);
				  Thread.sleep(properties.waitShort*5);
				  if(labResult.getText_NewLabResultsLabel().equals("New Lab Results")) {
				  test.pass(action);
				  }else {
					  test.fail("Create New Lab Results window not present");
				  }
			     }else {
				  test.fail(action + " - not present");
			     }
			  Thread.sleep(properties.waitShort);
			  action = "Select Reporting Lab Name";
			  if(labResult.verifyPresent_ReportingLabNameLabel(driver, properties)!=null) {
				  if(!reportingLabName.equals("") && !reportingLabName.equals(null)) {
				     labResult.click_ReportingLabNameLabel_JavascriptExecutor(driver, properties);
				     Thread.sleep(properties.waitShort);
				     String reportingLabNameElement = ".//span[@title='" + reportingLabName + "']";
					  WebElement searchLabName = driver.findElement(By.xpath(reportingLabNameElement));
					  Thread.sleep(properties.waitShort*2);
					  ((JavascriptExecutor)driver).executeScript("arguments[0].click();", searchLabName);
					  test.pass(action);
				   }else {
					  test.fail(action + " - failed");
				     }
			     }else {
				  test.fail(action + " - not present");
			     }
			  Thread.sleep(properties.waitShort);
		/*	  action = "Enter Test Name";
			  if(labResult.verifyPresent_TestNameTextBox(driver, properties)!=null) {
				  labResult.click_TestNameTextBox(properties);
				  ((JavascriptExecutor)driver).executeScript("arguments[0].value='XXSupportTest';", labResult.getElement_TestNameTextBox(driver, properties));
				  //labResult.fill_TestNameTextBox("XXSupportTest", 2000); 
			     }else {
				  test.fail(action + " - not present");
			     } 
			  Thread.sleep(properties.waitShort);    */
			  action = "Select Test Code";
			  if(labResult.verifyPresent_TestCodeLabel(driver, properties)!=null) {
				  if(!testCode.equals("") && !testCode.equals(null)) {
				     labResult.click_TestCodeLabel_JavascriptExecutor(driver, properties);
				     Thread.sleep(properties.waitShort);
				     String testCodeElement = ".//span[@title='" + testCode + "']";
					  WebElement searchTestCode = driver.findElement(By.xpath(testCodeElement));
					  Thread.sleep(properties.waitShort*2);
					  ((JavascriptExecutor)driver).executeScript("arguments[0].click();", searchTestCode);
					  test.pass(action);
				   }else {
					  test.fail(action + " - failed");
				     }
			     }else {
				  test.fail(action + " - not present");
			     }
			  Thread.sleep(properties.waitShort);
			  action = "Select Interpretation Value";
			  if(labResult.verifyPresent_InterpretationValueLabel(driver, properties)!=null) {
				  if(!interpretationValue.equals("") && !interpretationValue.equals(null)) {
				     labResult.click_InterpretationValueLabel_JavascriptExecutor(driver, properties);
				     Thread.sleep(properties.waitShort);
				     String interpretationValueElement = ".//span[@title='" + interpretationValue + "']";
					  WebElement searchInterpretationValue = driver.findElement(By.xpath(interpretationValueElement));
					  Thread.sleep(properties.waitShort*2);
					  ((JavascriptExecutor)driver).executeScript("arguments[0].click();", searchInterpretationValue);
					  test.pass(action);
				   }else {
					  test.fail(action + " - failed");
				     }
			     }else {
				  test.fail(action + " - not present");
			     }
			  actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  Thread.sleep(properties.waitShort*2);
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", labResult.getElement_CollectionDateTextBox(driver, properties));
			  Thread.sleep(properties.waitShort*2);
			  if(!collectionDate.equals("") && !collectionDate.equals(null))
			  { 
				  Calendar calendar = Calendar.getInstance();
				  SimpleDateFormat format1 = new SimpleDateFormat("yyyy-MM-dd");
				  if(collectionDate.contains("!CURRENTDATE!")) {
					  if(collectionDate.contains("-")) {
						  String[] temp = collectionDate.split("-");
						  int lessDays = Integer.parseInt(temp[1]);
						  calendar.add(Calendar.DATE, -lessDays);
						  collectionDate = format1.format(calendar.getTime());
					  } else
					    {
						  collectionDate = format1.format(calendar.getTime());
					    }
					}
			    action = "Enter Collection Date";
			    if(labResult.verifyPresent_CollectionDateTextBox(driver, properties)!=null) {
			    	labResult.click_CollectionDateTextBox(properties);
			        //Thread.sleep(properties.waitShort);
				    //((JavascriptExecutor)driver).executeScript("arguments[0].value='" + collectionDate + "';", labResult.getElement_CollectionDateTextBox(driver, properties));
			        labResult.fill_CollectionDateTextBox("", 2000);
			        labResult.getElement_CollectionDateTextBox(driver, properties).sendKeys(collectionDate);
			        labResult.getElement_CollectionDateTextBox(driver, properties).sendKeys(Keys.ENTER);
			        Thread.sleep(properties.waitShort);
			        if(labResult.getText_CollectionDateTextBox().equals("") || labResult.getText_CollectionDateTextBox().equals(null)) {
			        	labResult.getElement_CollectionDateTextBox(driver, properties).sendKeys(collectionDate);
				        labResult.getElement_CollectionDateTextBox(driver, properties).sendKeys(Keys.ENTER);
			        }
			        labResult.fill_CollectionDateTimeTextBox("12:00 AM", 1000);
			        labResult.getElement_CollectionDateTimeTextBox(driver, properties).sendKeys(Keys.ENTER);
				    test.pass(action + "-" + collectionDate);
			     }else {
				  test.fail(action + " - not present");
			     }
			  }
			  actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  Thread.sleep(properties.waitShort*2);
	   /*		  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", labResult.getElement_ReportedDateTextBox(driver, properties));
			  //actions.sendKeys(Keys.ENTER).perform();
			  Thread.sleep(properties.waitShort);
			  if(!reportedDate.equals("") && !reportedDate.equals(null))
			  {
				  Calendar calendar = Calendar.getInstance();
				  SimpleDateFormat format1 = new SimpleDateFormat("yyyy-MM-dd");
				  if(reportedDate.contains("!CURRENTDATE!")) {
					  if(reportedDate.contains("-")) {
						  String[] temp = reportedDate.split("-");
						  int lessDays = Integer.parseInt(temp[1]);
						  calendar.add(Calendar.DATE, -lessDays);
						  reportedDate = format1.format(calendar.getTime());
					  } else
					    {
						  reportedDate = format1.format(calendar.getTime());
					    }
					}
			    action = "Enter Reported Date";
			    if(labResult.verifyPresent_ReportedDateTextBox(driver, properties)!=null) {
			    	labResult.click_ReportedDateTextBox(properties);
			    	Thread.sleep(properties.waitShort);
				    //((JavascriptExecutor)driver).executeScript("arguments[0].value='" + reportedDate + "';", labResult.getElement_ReportedDateTextBox(driver, properties));
				    //((JavascriptExecutor)driver).executeScript("arguments[0].sendKeys(Keys.ENTER);", labResult.getElement_ReportedDateTextBox(driver, properties));
			    	labResult.fill_ReportedDateTextBox(reportedDate, 2000);
			    	labResult.getElement_ReportedDateTextBox(driver, properties).sendKeys(reportedDate);
				    labResult.getElement_ReportedDateTextBox(driver, properties).sendKeys(Keys.ENTER);
			    	labResult.fill_ReportedDateTimeTextBox("12:00 AM", 1000);
			    	labResult.getElement_ReportedDateTimeTextBox(driver, properties).sendKeys(Keys.ENTER);
			    	test.pass(action + "-" + reportedDate);
			     }else {
				  test.fail(action + " - not present");
			     }
			  } */
			 
			  action = "Save Lab Result";
			    if(labResult.verifyPresent_SaveButton(driver, properties)!=null) {
			    	labResult.click_SaveButton(properties);
				  Thread.sleep(properties.waitShort*6);
				  //System.out.println("Lab result element:" + labResult.getXPATH(labResult.getElement_NewLabResultValueLabel(driver, properties)));
				  WebElement labResultTitle = driver.findElement(By.xpath(clientTab + "/following::section[@class='tabContent active oneConsoleTab']" + labResult.getXPATH(labResult.getElement_NewLabResultValueLabel(driver, properties))));
				  //((JavascriptExecutor)driver).executeScript("arguments[0].Click();", element);
				  
				  if(!labResultTitle.getText().equals(null) && !labResultTitle.getText().equals("")) {
				  test.pass(action + "-" + labResultTitle.getText());
				  Thread.sleep(properties.waitShort*2);
				  driver.findElement(By.xpath(".//button[@title='Close "+ labResultTitle.getText() +"']")).click();
				  } else {
					  test.fail(action + " - not saved");
				  }
			     }else {
				  test.fail(action + " - not present");
			     }
			    
			}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
}
