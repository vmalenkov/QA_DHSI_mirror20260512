package appModules.Panorama;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.ElementNotVisibleException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import ae.common.data.Client;
import ae.common.data.DiseaseMap;
import ae.common.data.Immunization;
import appModules.BaseAction;
import pageObjects.BasePage;
import pageObjects.ICON.WelcomePage;
import pageObjects.Panorama.IMMPage;
import utility.Properties;
import utility.Util;

public class IMM_ImmunizationsAction extends BaseAction{	

	public static void AddImmunizations(WebDriver driver,Properties properties, ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		pageObjects.Panorama.IMM_Immunizations immunizations=(pageObjects.Panorama.IMM_Immunizations)BasePage.getWebPage(pageObjects.Panorama.IMM_Immunizations.PAGE, driver);
		pageObjects.Panorama.IMM_Reports reports=(pageObjects.Panorama.IMM_Reports)BasePage.getWebPage(pageObjects.Panorama.IMM_Reports.PAGE, driver);
		try{
			  //pageObjects.Panorama.IMM_Immunizations immunizations=(pageObjects.Panorama.IMM_Immunizations)BasePage.getWebPage(pageObjects.Panorama.IMM_Immunizations.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage258 iMMPage258=(pageObjects.Panorama.IMMPage258)BasePage.getWebPage(pageObjects.Panorama.IMMPage258.PAGE, driver);
			  Util.initResultSwitch(true);
			  			  
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
			  action = "Navigate to Immunization Profile Page";
			  try {
				  iMMPage258.click_ImmunizationProfileLink(properties);
			  } catch (ElementNotVisibleException e1)
			  {
				  iMMPage258.click_ImmunizationsLink(properties);
				  Thread.sleep(properties.waitShort);
				  iMMPage258.click_ImmunizationProfileLink(properties);
			  } catch (NoSuchElementException e1)
			  { 
				  try {
				  iMMPage.click_ImmunizationProfileLink(properties);
				  } catch (ElementNotVisibleException e2)
				  {
					  iMMPage.click_ImmunizationsLink(properties);
					  Thread.sleep(properties.waitShort);
					  iMMPage.click_ImmunizationProfileLink(properties);
				  }
				  catch (ElementNotInteractableException e2)
				  {
					  iMMPage.click_ImmunizationsLink(properties);
					  Thread.sleep(properties.waitShort);
					  iMMPage.click_ImmunizationProfileLink(properties);
				  }
			  }
			  
			  if(Util.isAlertPresent(driver)){
		            System.out.println(Util.isAlertPresent(driver));
		            properties.driver.switchTo().alert().accept();
		            Thread.sleep(properties.waitLong * 2);
		        }
			  Thread.sleep(properties.waitLong);
			  if(immunizations.verifyPresent_ImmunizationsLabel(driver, properties)!= null) {
				  if(immunizations.verifyText_ImmunizationsLabel(immunizations.defaultvalue_ImmunizationsLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + immunizations.getText_ImmunizationsLabel() 
					  				+ "] doesn't match expected [" + immunizations.defaultvalue_ImmunizationsLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Click Add One Immunization";
			  if(immunizations.verifyPresent_AddOneImmunizationButton(driver, properties)!= null) {
				  immunizations.click_AddOneImmunizationButton(properties);
					  test.pass(action + " - Clicked");
				}else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Click Add non-provider";
			  if(immunizations.verifyPresent_AddNonProviderButton(driver, properties)!= null) {
				  immunizations.click_AddNonProviderButton(properties);
					  test.pass(action + " - Clicked");
				}else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Verify Add Immunizations window";
			  if(immunizations.verifyPresent_AddImmunizationsLabel(driver, properties)!= null) {
				  if(immunizations.verifyText_AddImmunizationsLabel(immunizations.defaultvalue_AddImmunizationsLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + immunizations.getText_AddImmunizationsLabel() 
					  				+ "] doesn't match expected [" + immunizations.defaultvalue_AddImmunizationsLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Select agent";
			  if(immunizations.verifyPresent_AgentButton(driver, properties)!= null) {
				  immunizations.click_AgentButton(properties);
				  if(immunizations.verifyPresent_AgentList(driver, properties)!= null)
				  {
					  WebElement agentsList = immunizations.getElement_AgentList(driver, properties);
				    	List<WebElement> options = agentsList.findElements(By.xpath("//following::li"));
				    	for (WebElement option : options) 
				    	{
				    		if (option.getText().equalsIgnoreCase("HB")) {
				    			option.click();
				    	        break;}
				    	}
				  test.pass(action + " - selected");
				  } else {
					  test.fail(action + " - agent not present");
				  }
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  Date date = new Date();
			  DateFormat format = new SimpleDateFormat("yyyy/MM/dd");
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  Thread.sleep(properties.waitLong);
			  action = "Enter Date Administered";
			  if(immunizations.verifyPresent_DateAdministeredTextBox(driver, properties)!= null) {
				  immunizations.waitForDisabledElement(driver, immunizations.getElement_DateAdministeredTextBox(driver, properties), properties);
				  immunizations.fill_DateAdministeredTextBox(format.format(date), 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  Thread.sleep(properties.waitLong);
			  format = new SimpleDateFormat("HH:mm");
			 // ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  action = "Enter Time Administered";
			  if(immunizations.verifyPresent_TimeAdministeredTextBox(driver, properties)!= null) {
				  immunizations.waitForDisabledElement(driver, immunizations.getElement_TimeAdministeredTextBox(driver, properties), properties);
				  immunizations.fill_TimeAdministeredTextBox(format.format(date).toString(), 100);
				  test.pass(action + " - entered");
			 }else {
			  test.fail(action + " - not present");
		     }
			  Thread.sleep(properties.waitLong);
			  //immunizations.waitForDisabledElement(driver, immunizations.getElement_AddImmunizationsLabel());
			  immunizations.click_AddImmunizationsLabel(properties);
			  //Thread.sleep(Properties.waitLong*2);
			  //((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)"); 
			  action = "Select Consent obtained";
			  
			  immunizations.waitForDisabledElement(driver, immunizations.getElement_ConsentButton(driver, properties), properties);
			  if(immunizations.verifyPresent_ConsentButton(driver, properties)!= null) {
				  immunizations.click_ConsentButton(properties);
				  //Thread.sleep(Properties.waitShort);
				  
				  immunizations.waitForDisabledElement(driver, immunizations.getElement_ConsentObtainedLabel(driver, properties), properties);

				  if(immunizations.verifyPresent_ConsentObtainedLabel(driver, properties)!= null)
				  {
				  immunizations.click_ConsentObtainedLabel(properties);
				  test.pass(action + " - selected");
				  } else {
					  test.fail(action + " - not present");
				  }
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Reason for Immunization";
			  
			  immunizations.waitForDisabledElement(driver, immunizations.getElement_ReasonForImmsLabel(driver, properties), properties);
			  if(immunizations.verifyPresent_ReasonForImmsLabel(driver, properties)!= null) {
				  immunizations.click_ReasonForImmsLabel(properties);
				  //Thread.sleep(Properties.waitShort);
				  
				  //immunizations.waitForDisabledElement(driver, immunizations.getElement_ReasonForImmsOptLabel(driver, properties), properties);

				  if(immunizations.verifyPresent_ReasonForImmsOptLabel(driver, properties)!= null)
				  {
				  immunizations.click_ReasonForImmsOptLabel(properties);
				  test.pass(action + " - selected");
				  } else {
					  test.fail(action + " - not present");
				  }
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Select provider";
			  if(immunizations.verifyPresent_ProviderTextBox(driver, properties)!= null) {
				  immunizations.fill_ProviderTextBox("xxSupport", 100);
				  Thread.sleep(properties.waitLong);
				  immunizations.waitForDisabledElement(driver, immunizations.getElement_ProviderLabel(driver, properties), properties);
				  if(immunizations.verifyPresent_ProviderLabel(driver, properties)!= null)
				  {
				  immunizations.click_ProviderLabel(properties);
				  //Thread.sleep(Properties.waitLong);
				  test.pass(action + " - selected");
				  } else {
					  test.fail(action + " - provider not present");
				  }
			 }else {
			  test.fail(action + " - not present");
		     }
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,400)");
			  Thread.sleep(properties.waitShort);
			  action = "Select LotNumber";
			  if(immunizations.verifyPresent_LotNumberButton(driver, properties)!= null) {
				  immunizations.click_LotNumberButton(properties);
				  //Thread.sleep(Properties.waitShort);
				  immunizations.waitForDisabledElement(driver, immunizations.getElement_LotNumberLabel(driver, properties), properties);
				  if(immunizations.verifyPresent_LotNumberLabel(driver, properties)!= null)
				  {
				  immunizations.click_LotNumberLabel(properties);
				  test.pass(action + " - selected");
				  } else {
					  test.fail(action + " - lot number not present");
				  }
			 }else {
			  test.fail(action + " - not present");
		     }
			  //Thread.sleep(Properties.waitShort);
			  action = "Select Site";
			  if(immunizations.verifyPresent_SiteButton(driver, properties)!= null) {
				  immunizations.click_SiteButton_JavascriptExecutor(driver, properties);
				  Thread.sleep(properties.waitShort);
				  if(immunizations.verifyPresent_SiteLabel(driver, properties)!= null)
				  {
				  immunizations.click_SiteLabel_JavascriptExecutor(driver, properties);
				  test.pass(action + " - selected");
				  } else {
					  test.fail(action + " - site not present");
				  }
			 }else {
			  test.fail(action + " - not present");
		     }
			  //Thread.sleep(Properties.waitShort);
			  immunizations.waitForDisabledElement(driver, immunizations.getElement_RouteButton(driver, properties), properties);
			  action = "Select Route";
			  if(immunizations.verifyPresent_RouteButton(driver, properties)!= null) {
				  immunizations.click_RouteButton(properties);
				  //Thread.sleep(Properties.waitShort);
				  if(immunizations.verifyPresent_RouteLabel(driver, properties)!= null)
				  {
				  immunizations.click_RouteLabel(properties);
				  test.pass(action + " - selected");
				  } else {
					  test.fail(action + " - Route not present");
				  }
			 }else {
			  test.fail(action + " - not present");
		     }
			 // ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,100)");
			  //Thread.sleep(Properties.waitShort);
			  immunizations.waitForDisabledElement(driver, immunizations.getElement_ApplyButton(driver, properties), properties);
			  action = "Click Apply immunization";
			  if(immunizations.verifyPresent_ApplyButton(driver, properties)!= null) {
				  immunizations.click_ApplyButton_JavascriptExecutor(driver, properties);
				  test.pass(action + " - Clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Verify immunization added";
			  if(immunizations.verifyPresent_SelectRadioButton(driver, properties)!= null) {
				  test.pass(action + " - verified");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  action = "Click Save immunization";
			  if(immunizations.verifyPresent_SaveButton(driver, properties)!= null) {
				  immunizations.click_SaveButton(properties);
				  test.pass(action + " - Clicked");
			 }else {
			  test.fail(action + " - not present");
		     }
			  
			  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60)); 
			  WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//*[@id='infoMessage_container']/div/div/div[2]/span")));
			  
			  action = "Verify immunization saved successfully";
			  if(immunizations.verifyPresent_ImmunizationsSavedLabel(driver, properties)!= null) {
				  if(immunizations.verifyText_ImmunizationsSavedLabel(immunizations.defaultvalue_ImmunizationsSavedLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + immunizations.getText_ImmunizationsSavedLabel() 
					  				+ "] doesn't match expected [" + immunizations.defaultvalue_ImmunizationsSavedLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
		  
		}catch (Exception e){
			test.fail(action + " - failed");
			//try
			//{
			//if(immunizations.verifyPresent_CloseAddImmButton()!= null)
			//	immunizations.click_CloseAddImmButton_JavascriptExecutor(driver);

			//}

		}
	}

	public static void VerifyPatientInfoICON(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		
		String action = "";
		boolean isPass = true;
		try{
			
			pageObjects.Panorama.IMM_Immunizations immunizations=(pageObjects.Panorama.IMM_Immunizations)BasePage.getWebPage(pageObjects.Panorama.IMM_Immunizations.PAGE, driver);

			String nameAndGender = immunizations.getText_NameAndGenderLabel();
			String gender = nameAndGender.split("\\/")[1].trim().substring(0, 1);
			String fname = nameAndGender.split(",")[1].trim().split(" ")[0];
			String lname = nameAndGender.split(",")[0];
			
			action = "Verify Demographics [First Name]";
			if (fname.equalsIgnoreCase(Client.FirstName)) {
				test.pass(action + " - First Name matches with ICON demographics");
			} else {
				test.fail(action + " - First Name " + fname + "does not match with ICON: [" + Client.FirstName + "]");
			}
			
			action = "Verify Demographics [Last Name]";
			if (lname.equalsIgnoreCase(Client.LastName)) {
				test.pass(action + " - Last Name matches with ICON demographics");
			} else {
				test.fail(action + " - Last Name [" + lname + "does not match with ICON: [" + Client.LastName + "]");
			}
			
			action = "Verify Demographics [Middle Name]";
			if (Client.MiddleName != null) {
				  String mname = nameAndGender.split(" ")[2];
				  if (mname.equalsIgnoreCase(Client.MiddleName)) {
					  test.pass(action + " - Middle Name matches with ICON demographics");
				  } else {
					  test.fail(action + " - Middle Name" + mname + "does not match with ICON: [" + Client.MiddleName + "]");
				  }
			}
			
			action = "Verify Demographics [Sex]";
			if (gender.equalsIgnoreCase(Client.Sex_MFO)) {
				test.pass(action + " - Sex matches with ICON demographics");
			} else {
				test.fail(action + " - Sex does not match with ICON: [" + Client.Sex_MFO + "]");
			}
			
			action = "Verify Demographics [DOB]";
			
			Date panDate = new SimpleDateFormat("yyyy MMM dd", Locale.ENGLISH).parse(immunizations.getText_DOBLabel().split("\\/")[0].trim());
			DateFormat iconDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
			
			
			if (iconDateFormat.format(panDate).equals(Client.DOB_YYYYMMDD)) {
				test.pass(action + " - DoB matches with ICON demographics");
			} else {
				test.fail(action + " - DoB does not match with ICON: [" + Client.DOB_YYYYMMDD + "]");
			}
			
			immunizations.click_DisplayClientInfoButton(properties);
			Thread.sleep(properties.waitLong);
			immunizations.waitForDisabledElement(driver, immunizations.getElement_OIIDLabel(driver, properties), properties);
			
			action = "Verify Demographics [OIID]";
			if (!(Client.OIID.equals(""))) {
				if (Client.OIID.equalsIgnoreCase(immunizations.getText_OIIDLabel())) {
					test.pass(action + " - OIID matches with ICON demographics");
				} else {
					test.fail(action + " - OIID does not match with ICON: [" + Client.OIID + "]");
				}
			}
			
			/*
			action = "Verify Demographics [HCN]";
			if (!(Client.HCN.equals(""))) {
				if (Client.HCN.equals(immunizations.getText_HCNLabel())) {
					test.pass(action + "- HCN matches with ICON demographics");
				} else {
					test.fail(action + " - HCN does not match with ICON: [" + Client.HCN + "]");
				}
			}
			*/
			immunizations.click_CloseClientInfoWindowButton(properties);
			
		} catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
			
		  
	}
	
	public static void VerifyOverdueListICON(WebDriver driver, Properties properties, ExtentTest test, DiseaseMap diseaseMap) throws Exception {
		String action = "";
		boolean isPass = true;
		try{
			
			 pageObjects.Panorama.IMM_Immunizations immunizations=(pageObjects.Panorama.IMM_Immunizations)BasePage.getWebPage(pageObjects.Panorama.IMM_Immunizations.PAGE, driver);
		
			 List<WebElement> diseaseNames = driver.findElements(By.xpath(immunizations.getXPATH(immunizations.getElement_ForecastDiseaseNameLabel(driver, properties))));
			 List<WebElement> diseaseStatuses = driver.findElements(By.xpath(immunizations.getXPATH(immunizations.getElement_ForecastDiseaseStatusLabel(driver, properties))));
			 
			 action = "Verify Overdue List";
			 for (int i = 0; i < diseaseNames.size(); i++) {
				 String diseaseStatus = diseaseStatuses.get(i).getText();
				 
				 if ("Overdue".equals(diseaseStatus)) {
					 String diseaseName = diseaseNames.get(i).getText();
					 
					 if (Client.OverdueList.contains(diseaseMap.mapDisease("PAN", "ICON", diseaseName))) {
						 test.pass(action + " - verified [" + diseaseName + "] in Client's Panorama Imms Profile");
					 } else {
						 test.fail(action + " - unable to find forecasted disease [" + diseaseName + "] from ICON records");
					 }
					 
				 }
			 }
		//	 driver.close();
		//	 driver.getCurrentUrl().contains("auth/self/patient");
		/*	 Thread.sleep(properties.waitShort);
			   for(String winHandle : driver.getWindowHandles()){
				   if (driver.switchTo().window(winHandle).getTitle().contains("Panorama Immunization")) {
				       driver.close();
				       break;
				   } 
				} */
			
		//	   driver.switchTo().window(testCases.ICON.WelcomePage.parentWindow); 
		//	   driver.getCurrentUrl().contains("auth/self/patient");  
			   
		} catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
		
	}
	
	public static void VerifyImmsRecordsICON(WebDriver driver, Properties properties, ExtentTest test) throws Exception {
		String action = "";
		boolean isPass = true;
		try{
			  pageObjects.Panorama.IMM_Immunizations immunizations=(pageObjects.Panorama.IMM_Immunizations)BasePage.getWebPage(pageObjects.Panorama.IMM_Immunizations.PAGE, driver);
			  
			  action = "Client Immunization Profile [Verify Imms Records with ICON Records]";
			  
			  String immsDatesXPATH = immunizations.getXPATH(immunizations.getElement_ImmunizationDateLabel(driver, properties));
			  String immsAgentsXPATH = immunizations.getXPATH(immunizations.getElement_ImmunizationAgentLabel(driver, properties));
			  
			  List<WebElement> immsDates = driver.findElements(By.xpath(immsDatesXPATH));
			  List<WebElement> immsAgents = driver.findElements(By.xpath(immsAgentsXPATH));
			  
			  Boolean isFound = false;
			  DateFormat iconDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
	
			  for (Immunization imm : Client.Immunizations) {
	
				  action = "Client Immunization Profile [Verify ICON Agent and Brand]";
				  for (int i = 0; i < immsDates.size(); i++) {
					  Date panDate = new SimpleDateFormat("yyyy MMM dd", Locale.ENGLISH).parse(immsDates.get(i).getText());
					  
					  //Replacing '-' with null since dashes aren't consistent between ICON and Panorama ex. Men-C-ACYW-135 vs Men-C-ACYW135
					  if ((imm.Date_YYYYMMDD.equals(iconDateFormat.format(panDate))) && 
							  (immsAgents.get(i).getText().replaceAll("-", "").equals(imm.ImmunizationBrand.replaceAll("-", "")))) {
						  isFound = true;
						  test.pass(action + " - " + imm.ImmunizationBrand + " verified");
						  break;
					  }
				  }
				  
				  if (isFound == false) {
					  test.fail(action + " - ICON Agent [" + imm.ImmunizationBrand +
							  "] with Administered Date [" + imm.Date_YYYYMMDD + "]" + " could not be found in Panorama");
				  } else {
					  isFound = false;
				  }
			  }
			  
		} catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}

	
}
