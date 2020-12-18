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
			  pageObjects.CCM.Investigations investigations = (pageObjects.CCM.Investigations)BasePage.getWebPage(pageObjects.CCM.Investigations.PAGE, driver);
			  pageObjects.CCM.LabResults labResult = (pageObjects.CCM.LabResults)BasePage.getWebPage(pageObjects.CCM.LabResults.PAGE, driver);
			  try {
				    long lastHeight = (long) ((JavascriptExecutor)driver).executeScript("return document.body.scrollHeight");

				    while (true) {
				        //((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
				    	actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
				    	Thread.sleep(2000);

				        long newHeight = (long) ((JavascriptExecutor) driver).executeScript("return document.body.scrollHeight");
				        if (newHeight == lastHeight) {
				            break;
				        }
				        lastHeight = newHeight;
				    }
				} catch (InterruptedException e) {
				    e.printStackTrace();
				}
			  actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  Thread.sleep(properties.waitShort);
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_DetailsLabel(driver, properties));
			  Thread.sleep(properties.waitShort);
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_VirtualAssistantLabel(driver, properties));
			  actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  Thread.sleep(properties.waitShort);
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_FollowUpLabel(driver, properties));
			  Thread.sleep(properties.waitShort);
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_PermanentAddressLabel(driver, properties));
			  actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  Thread.sleep(properties.waitShort);
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_CurrentAddressLabel(driver, properties));
			  Thread.sleep(properties.waitShort);
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_EpidemiologicalInfoLabel(driver, properties));
			  actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  Thread.sleep(properties.waitShort);
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_InvestigationClosureLabel(driver, properties));
			  actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  Thread.sleep(properties.waitShort);
			  actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  Thread.sleep(properties.waitShort);
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_SourceSystemTextBox(driver, properties));
			  actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  Thread.sleep(properties.waitShort*3);
			  actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_MonitoringEventsLabel(driver, properties));
			  actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_VANotesLabel(driver, properties));
			  actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  Thread.sleep(properties.waitShort*3);
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_ClinicalNotesLabel(driver, properties));
			  actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  Thread.sleep(properties.waitShort*3);
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", investigations.getElement_LabResultsLabel(driver, properties));
			  action = "Click create New Lab Result";
			  if(investigations.verifyPresent_LabResultsLabel(driver, properties)!=null) {
				  labResult.click_NewButton_JavascriptExecutor(driver, properties);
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
					  //searchList.click();
				     test.pass(action);
				   }else {
					  test.fail(action + " - failed");
				     }
			     }else {
				  test.fail(action + " - not present");
			     }
			  Thread.sleep(properties.waitShort);
			  action = "Select Test Code";
			  if(labResult.verifyPresent_TestCodeLabel(driver, properties)!=null) {
				  if(!testCode.equals("") && !testCode.equals(null)) {
				     labResult.click_TestCodeLabel_JavascriptExecutor(driver, properties);
				     Thread.sleep(properties.waitShort);
				     String testCodeElement = ".//span[@title='" + testCode + "']";
					  WebElement searchTestCode = driver.findElement(By.xpath(testCodeElement));
					  Thread.sleep(properties.waitShort*2);
					  ((JavascriptExecutor)driver).executeScript("arguments[0].click();", searchTestCode);
					  //searchList.click();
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
					  //searchList.click();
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
			        Thread.sleep(properties.waitShort);
				    ((JavascriptExecutor)driver).executeScript("arguments[0].value='" + collectionDate + "';", labResult.getElement_CollectionDateTextBox(driver, properties));
				    test.pass(action + "-" + collectionDate);
			     }else {
				  test.fail(action + " - not present");
			     }
			  }
			  actions.keyDown(Keys.CONTROL).sendKeys(Keys.END).perform();
			  Thread.sleep(properties.waitShort*2);
			  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();window.scrollBy(0, -window.innerHeight / 4);", labResult.getElement_ReportedDateTextBox(driver, properties));
			  Thread.sleep(properties.waitShort*2);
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
				    ((JavascriptExecutor)driver).executeScript("arguments[0].value='" + reportedDate + "';", labResult.getElement_ReportedDateTextBox(driver, properties));
				    test.pass(action + "-" + reportedDate);
			     }else {
				  test.fail(action + " - not present");
			     }
			  }
			 
			  action = "Save Lab Result";
			    if(labResult.verifyPresent_SaveButton(driver, properties)!=null) {
			    	labResult.click_SaveButton(properties);
				  Thread.sleep(properties.waitShort*6);
				  if(!labResult.getText_NewLabResultValueLabel().equals(null) && !labResult.getText_NewLabResultValueLabel().equals("")) {
				  test.pass(action + "-" + labResult.getText_NewLabResultValueLabel());
				  Thread.sleep(properties.waitShort*6);
				  driver.findElement(By.xpath(".//button[@title='Close "+ labResult.getText_NewLabResultValueLabel() +"']")).click();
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
