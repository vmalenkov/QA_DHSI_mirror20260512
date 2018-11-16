package appModules.Panorama;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import ae.common.data.Client;
import appModules.BaseAction;
import pageObjects.BasePage;
import pageObjects.Panorama.IMMPage;
import utility.ExcelUtils;
import utility.Properties;
import utility.Util;

public class IMM_ClientQuickEntryAction extends BaseAction{	
	//public static String gender = "";
	//public static String lastName = "";
	//public static String firstName = "";
	//public static String DOB = "";
	//public static String streetNb = "";
	//public static String streetName = "";
	//public static String city = "";
	//public static String postalCode = "";
	private static ca.moh.panorama.client.Client ClientAutoGen = null;
	private static SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
	public static void ClientQuickEntry(WebDriver driver,ExtentTest test,String dataRowNumber, String gender,String lastName,String firstName,String DOB,
			                                                                                   String streetNb,String streetName,String city,String postalCode) throws Exception{
		String action = "";
		boolean isPass = true;
		
		try{
			  pageObjects.Panorama.IMM_ClientSearchPage clientSearchPage2 = (pageObjects.Panorama.IMM_ClientSearchPage)BasePage.getWebPage(pageObjects.Panorama.IMM_ClientSearchPage.PAGE, driver);
			  pageObjects.Panorama.IMM_QuickEntryPage quickEntryPage=(pageObjects.Panorama.IMM_QuickEntryPage)BasePage.getWebPage(pageObjects.Panorama.IMM_QuickEntryPage.PAGE, driver);
			  pageObjects.Panorama.IMMPage iMMPage = (pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE,driver );
			  Util.initResultSwitch(true);
			  
			  ca.moh.panorama.client.ClientGenerator clientGen = new ca.moh.panorama.client.ClientGenerator();
			  ClientAutoGen = clientGen.getClient();
			  
			  action = "Navigate to Search Client Page";
			  
			  //((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", driver.findElement(By.xpath(".//*[@id='menu:comibmpdcephsimmunization_SearchClients']/a")));
			  //((JavascriptExecutor)driver).executeScript("window.scrollTo(-10,document.body.scrollHeight)");
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
			  if(iMMPage.verifyPresent_SearchClientLink()!=null) {
				  iMMPage.click_SearchClientLink();
				  test.pass(action + " - performed");
				  Thread.sleep(Properties.waitLong * 2);
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  if(Util.isAlertPresent()){
		            System.out.println(Util.isAlertPresent());
		            Properties.driver.switchTo().alert().accept();
		            Thread.sleep(Properties.waitLong * 2);
		        }
			  
			  if (gender.equals("!RANDOM!")) {
				gender = (!ClientAutoGen.getGender().equalsIgnoreCase("M")
							&& !ClientAutoGen.getGender().equalsIgnoreCase("F") ? "O" : ClientAutoGen.getGender());
				Client.Sex_MFO = gender;
				//ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "One", gender);
			  }
			  
			  if (lastName.equals("!RANDOM!")) {
				  lastName = ClientAutoGen.getLastName().replaceAll("ON", "XXSupport");
				  Client.LastName = lastName;
				  //ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "Two", lastName);
			  }
			  
			  if (firstName.equals("!RANDOM!")) {
				  firstName = "XXSupport" + ClientAutoGen.getFirstName();
				  Client.FirstName = firstName;
				 // ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "Three", firstName);
			  }
			  
			  if (DOB.equals("!RANDOM!")) {
				  //DOB = simpleDateFormat.format(simpleDateFormat.parse(ClientAutoGen.getDateOfBirth()));
				  LocalDate startDate = LocalDate.of(1990, 1, 1); //start date
				    long start = startDate.toEpochDay();
				    //System.out.println(start);
				    LocalDate endDate = LocalDate.of(2017, 1, 1); //end date
				    //LocalDate endDate = LocalDate.now(); //end date
				    long end = endDate.toEpochDay();
				    //System.out.println(start);

				    long randomEpochDay = ThreadLocalRandom.current().longs(start, end).findAny().getAsLong();
				    //System.out.println(LocalDate.ofEpochDay(randomEpochDay)); 
				    DOB = String.valueOf(LocalDate.ofEpochDay(randomEpochDay));
				    Client.DOB_YYYYMMDD = DOB;
				  //ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "Four", DOB);
			  }
			  
			  if (streetNb.equals("!RANDOM!")) {
				  streetNb = ClientAutoGen.getAddressStreetNum().replace('"', ' ').trim();
				 // ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "Five", streetNb);
			  }
			  
			  if (streetName.equals("!RANDOM!")) {
				  streetName = ClientAutoGen.getAddressStreetName().replace('"', ' ').trim();
				 // ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "Six", streetName);
			  }
			  
			  if (city.equals("!RANDOM!")) {
				  city = ClientAutoGen.getAddressCity().replace('"', ' ').trim();
				 // ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "Seven", city);
			  }
			  
			  if (postalCode.equals("!RANDOM!")) {
				  postalCode = ClientAutoGen.getAddressPostalCode().replace('"', ' ').trim();
				 // ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "Eight", postalCode);
			  }
			  
			  action = "Search Client Page [Select Gender]";
			  if(clientSearchPage2.verifyPresent_GenderDropDown()!= null && clientSearchPage2.verifyPresent_GenderSelectButton()!= null) {
				  clientSearchPage2.click_GenderSelectButton();
				  Thread.sleep(Properties.waitShort);
				  //clientSearchPage.select_GenderDropDown(gender);
				  if(gender.equalsIgnoreCase("F"))
					  clientSearchPage2.click_FemaleLabel();
				  if(gender.equalsIgnoreCase("M"))
					  clientSearchPage2.click_MaleLabel();
				  if(gender.equalsIgnoreCase("O"))
					  clientSearchPage2.click_OtherLabel();
				  if(gender.equalsIgnoreCase("Undifferentiated"))
					  clientSearchPage2.click_UndifferentiatedLabel();
				  if(gender.equalsIgnoreCase("Unknown"))
					  clientSearchPage2.click_UnknownLabel();
				  test.pass(action + " "+ gender + " - selected");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Search Client Page [Enter Lastname]";
			  if(clientSearchPage2.verifyPresent_LastNameTextBox()!= null) {
				  clientSearchPage2.waitForDisabledElement(driver, clientSearchPage2.getElement_LastNameTextBox());
				  clientSearchPage2.fill_LastNameTextBox(lastName,100);
				  test.pass(action + " "+ lastName + " - entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			  action = "Search Client Page [Enter Firstname]";
			  if(clientSearchPage2.verifyPresent_FirstNameTextBox()!= null) {
				  clientSearchPage2.waitForDisabledElement(driver, clientSearchPage2.getElement_FirstNameTextBox());
				  clientSearchPage2.fill_FirstNameTextBox(firstName,100);
				  test.pass(action + " "+ firstName +" - entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  //Thread.sleep(Properties.waitShort);
			  clientSearchPage2.waitForDisabledElement(driver, clientSearchPage2.getElement_SearchButton());
			  action = "Search Client Page [Click Seach button]";
			  if(clientSearchPage2.verifyPresent_SearchButton()!=null) {
				  //clientSearchPage2.click_SearchButton();
				  clientSearchPage2.getElement_SearchButton().sendKeys(Keys.ENTER);
				  //Thread.sleep(Properties.waitShort);
				  //clientSearchPage2.click_SearchButton();
				  test.pass(action + " - clicked");
				  //Thread.sleep(Properties.waitLong * 4);
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  WebDriverWait wait = new WebDriverWait(driver, 30); 
			  WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(".//*[@id='actionMenuSearch:commandButtonId']")));
			     
			  action = "Search Client Page [Click Client Quick Entry button]";
			  if(clientSearchPage2.verifyPresent_ClientQuickEntryButton()!=null) {
				  clientSearchPage2.waitForDisabledElement(driver, clientSearchPage2.getElement_ClientQuickEntryButton());
				  clientSearchPage2.click_ClientQuickEntryButton();
				  test.pass(action + " - clicked");
				  Thread.sleep(Properties.waitLong);
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Client Quick Entry Page [PageTitle]";
			  if(quickEntryPage.verifyPresent_QuickEntryLabel()!= null) {
				  if(quickEntryPage.verifyText_QuickEntryLabel(quickEntryPage.defaultvalue_QuickEntryLabel())) {
					  test.pass(action + " - verified");
				  }else {
					  test.fail(action + " - Title [" + quickEntryPage.getText_QuickEntryLabel() 
					  				+ "] doesn't match expected [" + quickEntryPage.defaultvalue_QuickEntryLabel() + "]");
				  }
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Client Quick Entry Page [Enter DOB]";
			  if(quickEntryPage.verifyPresent_DOBTextBox()!= null) {
				  quickEntryPage.fill_DOBTextBox(DOB,1000);
				  test.pass(action + " "+ DOB +" - entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			  Thread.sleep(Properties.waitShort);
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
			  Thread.sleep(Properties.waitShort);
			  
			  action = "Client Quick Entry Page [Select Address Type]";
			  if(quickEntryPage.verifyPresent_AddressTypeDropDown()!= null) {
				  quickEntryPage.click_AddressTypeButton();
				  quickEntryPage.click_HomeLabel();
				  test.pass(action + " "+ "Home/Residence" +" - entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Client Quick Entry Page [Enter Street Number]";
			  if(quickEntryPage.verifyPresent_StreetNoTextBox()!= null) {
				  quickEntryPage.fill_StreetNoTextBox(streetNb,100);
				  test.pass(action + " "+ streetNb +" - entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Client Quick Entry Page [Enter Street Name]";
			  if(quickEntryPage.verifyPresent_StreetNameTextBox()!= null) {
				  quickEntryPage.fill_StreetNameTextBox(streetName,100);
				  test.pass(action + " "+ streetName +" - entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			 			  
			  action = "Client Quick Entry Page [Select Street Type]";
			  if(quickEntryPage.verifyPresent_StreetTypeDropDown()!= null) {
				  quickEntryPage.click_StreetTypeButton();
				  quickEntryPage.click_AvenueLabel();
				  test.pass(action + " "+ "Avenue" +" - entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,500)");
			  Thread.sleep(Properties.waitShort);
			  action = "Client Quick Entry Page [Select Province]";
			  if(quickEntryPage.verifyPresent_ProvinceButton()!= null) {
				  quickEntryPage.click_ProvinceButton();
				  //Thread.sleep(Properties.waitShort);
				  //((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,-500)");
				  //Thread.sleep(Properties.waitShort);
				  quickEntryPage.click_ProvinceLabel();
				  test.pass(action + " "+ "Province selected");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Client Quick Entry Page [Enter City Name]";
			  if(quickEntryPage.verifyPresent_CityTextBox()!= null) {
				  quickEntryPage.fill_CityTextBox(city,100);
				  test.pass(action + " "+ city +" - entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			  //Thread.sleep(Properties.waitLong*2);
			  wait.until(ExpectedConditions.elementToBeClickable(quickEntryPage.getElement_CityLabel()));

			  action = "Client Quick Entry Page [Click City Name]";
			  if(quickEntryPage.verifyPresent_CityLabel()!= null) {
				  quickEntryPage.click_CityLabel();
				  test.pass(action + " "+ city +" - selected");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  //Thread.sleep(Properties.waitLong);
			  
			  action = "Client Quick Entry Page [Enter Postal code]";
			  if(quickEntryPage.verifyPresent_PostalCodeTextBox()!= null) {
				  quickEntryPage.waitForDisabledElement(driver, quickEntryPage.getElement_PostalCodeTextBox());
				  quickEntryPage.fill_PostalCodeTextBox(postalCode,100);
				  test.pass(action + " "+ postalCode +" - entered");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  Thread.sleep(Properties.waitShort);
			  action = "Client Quick Entry Page [Click Save]";
			  if(quickEntryPage.verifyPresent_SaveButton()!= null) {
				  quickEntryPage.click_SaveButton();
				  test.pass(action + " - Clicked");
				  //Thread.sleep(Properties.waitLong * 3);
			  }else {
				  test.fail(action + " - not present");
			  }
			  //Thread.sleep(Properties.waitLong);
			  WebDriverWait wait1 = new WebDriverWait(driver, 60); 
			  WebElement element1 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(".//*[@id='actionMenuSave:commandButtonId']")));
			  
              String winHandleBefore = driver.getWindowHandle();
			  
			  for(String winHandle : driver.getWindowHandles()){
				    driver.switchTo().window(winHandle);
				}
			  if(quickEntryPage.verifyPresent_ConfirmDuplicateButton()!= null)
				  quickEntryPage.click_ConfirmDuplicateButton();
			  driver.switchTo().window(winHandleBefore);
			  //Thread.sleep(Properties.waitLong);
			  
			  wait.until(ExpectedConditions.visibilityOf(quickEntryPage.getElement_ClientSetInContextLabel()));
			 // wait.until(ExpectedConditions.visibilityOf(clientSearchPage2.getElement_SetInContextMessageWebElement()));
			  action = "Client Quick Entry Page [Verify Client Saved successfully]";
			  if(quickEntryPage.getText_ClientSetInContextLabel().contains(Client.LastName)) {
				  test.pass(action + " verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
		
	}
	
	public static void VarifyHelpButton(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			pageObjects.Panorama.IMM_QuickEntryPage quickEntryPage=(pageObjects.Panorama.IMM_QuickEntryPage)BasePage.getWebPage(pageObjects.Panorama.IMM_QuickEntryPage.PAGE, driver);
			pageObjects.Panorama.IMM_HelpWindow helpWindow=(pageObjects.Panorama.IMM_HelpWindow)BasePage.getWebPage(pageObjects.Panorama.IMM_HelpWindow.PAGE, driver);  
			  Util.initResultSwitch(true);
			  
			  action = "Help Button Available";
			  if(quickEntryPage.verifyPresent_HelpButton()!= null) {
				   test.pass(action + " - verified");
				  }
			  else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Click Help button";
			  try{
				  quickEntryPage.click_HelpButton();
				  test.pass(action + " - clicked");
			  }catch (Exception e){
					test.fail(action + " - failed");
					throw e;
				}
			  	
			  action = "Help Window [Panorama Logo]";
			  String winHandleBefore = driver.getWindowHandle();
			  
			  for(String winHandle : driver.getWindowHandles()){
				    driver.switchTo().window(winHandle);
				}
			  
			  if(helpWindow.verifyPresent_LogoWebElement()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [IMM Online Help Link]";
			  if(helpWindow.verifyPresent_IMMOnlineHelpLink()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [IMM Knowledge Base Link]";
			  if(helpWindow.verifyPresent_IMMKnowledgeBaseLink()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [INV Online Help Link]";
			  if(helpWindow.verifyPresent_INVOnlineHelpLink()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [INVKnowledgeBaseLink]";
			  if(helpWindow.verifyPresent_INVKnowledgeBaseLink()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Help Window [Contact Us Link]";
			  if(helpWindow.verifyPresent_ContactUsLink()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  driver.close();
			  driver.switchTo().window(winHandleBefore);
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void VarifyContactUsLink(WebDriver driver,ExtentTest test) throws Exception{
		String action = "";
		boolean isPass = true;
		try{
			pageObjects.Panorama.IMM_QuickEntryPage quickEntryPage=(pageObjects.Panorama.IMM_QuickEntryPage)BasePage.getWebPage(pageObjects.Panorama.IMM_QuickEntryPage.PAGE, driver);
			pageObjects.Panorama.IMM_ContactUsWindow contactUsWindow=(pageObjects.Panorama.IMM_ContactUsWindow)BasePage.getWebPage(pageObjects.Panorama.IMM_ContactUsWindow.PAGE, driver);  
			  Util.initResultSwitch(true);
			  
			  action = "Contact Us bottom Link Available";
			  if(quickEntryPage.verifyPresent_ContactUsLink()!= null) {
				  test.pass(action + " - verified");
				  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Click on Contact Us Link";
			  try{
				  quickEntryPage.click_ContactUsLink();
				  test.pass(action + " - clicked");
			  }catch (Exception e){
					test.fail(action + " - failed");
					throw e;
				}
			  	
			  action = "Contact Us Window [Title]";
			  String winHandleBefore = driver.getWindowHandle();
			  
			  for(String winHandle : driver.getWindowHandles()){
				    driver.switchTo().window(winHandle);
				}
			  
			  if(contactUsWindow.verifyPresent_ContactUsBannerLabel()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  action = "Contact Us Window [Close button]";
			  if(contactUsWindow.verifyPresent_CloseXButton()!=null) {
				  test.pass(action + " - verified");
			  }else {
				  test.fail(action + " - not present");
			  }
			  
			  driver.close();
			  driver.switchTo().window(winHandleBefore);
			  
		}catch (Exception e){
			test.fail(action + " - failed");
			throw e;
		}
	}
	
	public static void CreateDuplicate(WebDriver driver,ExtentTest test) throws Exception{
          String action = "";
          boolean isPass = true;

          try{
               pageObjects.Panorama.IMM_ClientSearchPage clientSearchPage=(pageObjects.Panorama.IMM_ClientSearchPage)BasePage.getWebPage(pageObjects.Panorama.IMM_ClientSearchPage.PAGE, driver);
               pageObjects.Panorama.IMM_QuickEntryPage quickEntryPage=(pageObjects.Panorama.IMM_QuickEntryPage)BasePage.getWebPage(pageObjects.Panorama.IMM_QuickEntryPage.PAGE, driver);
               pageObjects.Panorama.IMMPage iMMPage=(pageObjects.Panorama.IMMPage)BasePage.getWebPage(pageObjects.Panorama.IMMPage.PAGE, driver);
               Util.initResultSwitch(true);

               //ca.moh.panorama.client.ClientGenerator clientGen = new ca.moh.panorama.client.ClientGenerator();
               //ClientAutoGen = clientGen.getClient();

               action = "Navigate to Search Client Page";

                //((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", driver.findElement(By.xpath(".//*[@id='menu:comibmpdcephsimmunization_SearchClients']/a")));
                //((JavascriptExecutor)driver).executeScript("window.scrollTo(-10,document.body.scrollHeight)");
               ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,0)");
               if(iMMPage.verifyPresent_SearchClientLink()!=null) {
                           iMMPage.click_SearchClientLink();
                           test.pass(action + " - performed");
                           Thread.sleep(Properties.waitLong * 2);
               }else {
                       test.fail(action + " - not present");
                     }

         /*      if (gender.equals("!RANDOM!")) {
                          gender = (!ClientAutoGen.getGender().equalsIgnoreCase("M")
                                     && !ClientAutoGen.getGender().equalsIgnoreCase("F") ? "O" : ClientAutoGen.getGender());
                          ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "One", gender);
                }

               if (lastName.equals("!RANDOM!")) {
                         lastName = ClientAutoGen.getLastName().replaceAll("ON", "XXSupport");
                         ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "Two", lastName);
                }

               if (firstName.equals("!RANDOM!")) {
                         firstName = "XXSupport" + ClientAutoGen.getFirstName();
                         ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "Three", firstName);
                }

               if (DOB.equals("!RANDOM!")) {
                         //DOB = simpleDateFormat.format(simpleDateFormat.parse(ClientAutoGen.getDateOfBirth()));
                          LocalDate startDate = LocalDate.of(1990, 1, 1); //start date
                          long start = startDate.toEpochDay();
                            //System.out.println(start);

                          LocalDate endDate = LocalDate.now(); //end date
                          long end = endDate.toEpochDay();
                          //System.out.println(start);

                          long randomEpochDay = ThreadLocalRandom.current().longs(start, end).findAny().getAsLong();
                          //System.out.println(LocalDate.ofEpochDay(randomEpochDay)); 
                          DOB = String.valueOf(LocalDate.ofEpochDay(randomEpochDay));
                          ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "Four", DOB);
                }

                if (streetNb.equals("!RANDOM!")) {
                          streetNb = ClientAutoGen.getAddressStreetNum().replace('"', ' ').trim();
                          ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "Five", streetNb);
                 }

                 if (streetName.equals("!RANDOM!")) {
                         streetName = ClientAutoGen.getAddressStreetName().replace('"', ' ').trim();
                         ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "Six", streetName);
                 }

                  if (city.equals("!RANDOM!")) {
                          city = ClientAutoGen.getAddressCity().replace('"', ' ').trim();
                          ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "Seven", city);
                  }

                  if (postalCode.equals("!RANDOM!")) {
                          postalCode = ClientAutoGen.getAddressPostalCode().replace('"', ' ').trim();
                          ExcelUtils.setCellData(Properties.testSuite, Integer.parseInt(dataRowNumber), "Eight", postalCode);
                   }
                  */
                   action = "Search Client Page [Select Gender]";
                   if(clientSearchPage.verifyPresent_GenderDropDown()!= null && clientSearchPage.verifyPresent_GenderSelectButton()!= null) {
                      clientSearchPage.click_GenderSelectButton();
                      //clientSearchPage.select_GenderDropDown(gender);
                      if(Client.Sex_MFO.equalsIgnoreCase("F"))
                      clientSearchPage.click_FemaleLabel();
                      if(Client.Sex_MFO.equalsIgnoreCase("M"))
                      clientSearchPage.click_MaleLabel();
                      if(Client.Sex_MFO.equalsIgnoreCase("O"))
                      clientSearchPage.click_OtherLabel();
                      if(Client.Sex_MFO.equalsIgnoreCase("Undifferentiated"))
                      clientSearchPage.click_UndifferentiatedLabel();
                      if(Client.Sex_MFO.equalsIgnoreCase("Unknown"))
                      clientSearchPage.click_UnknownLabel();
                      test.pass(action + " "+ Client.Sex_MFO + " - selected");
                    }else {
                           test.fail(action + " - not present");
                           }

                     action = "Search Client Page [Enter Lastname]";
                     if(clientSearchPage.verifyPresent_LastNameTextBox()!= null) {
                    	 clientSearchPage.waitForDisabledElement(driver, clientSearchPage.getElement_LastNameTextBox());
                        clientSearchPage.fill_LastNameTextBox(Client.LastName,100);
                        test.pass(action + " "+ Client.LastName + " - entered");
                     }else {
                            test.fail(action + " - not present");
                           }

                     action = "Search Client Page [Enter Firstname]";
                     if(clientSearchPage.verifyPresent_FirstNameTextBox()!= null) {
                    	 clientSearchPage.waitForDisabledElement(driver, clientSearchPage.getElement_FirstNameTextBox());

                        clientSearchPage.fill_FirstNameTextBox(Client.FirstName,100);
                        test.pass(action + " "+ Client.FirstName +" - entered");
                     }else {
                             test.fail(action + " - not present");
                     }

                     action = "Search Client Page [Click Seach button]";
                     if(clientSearchPage.verifyPresent_SearchButton()!=null) {
                    	 clientSearchPage.waitForDisabledElement(driver, clientSearchPage.getElement_SearchButton());
                    	 Thread.sleep(Properties.waitLong);
                        clientSearchPage.click_SearchButton();
                        test.pass(action + " - clicked");
                        //Thread.sleep(Properties.waitLong * 4);
                      }else {
                             test.fail(action + " - not present");
                      }
                     
                     WebDriverWait wait = new WebDriverWait(driver, 60); 
       			     WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(".//*[@id='actionMenuSearch:commandButtonId']")));

                     action = "Search Client Page [Click Client Quick Entry button]";
                     if(clientSearchPage.verifyPresent_ClientQuickEntryButton()!=null) {
                        clientSearchPage.click_ClientQuickEntryButton();
                        test.pass(action + " - clicked");
                        Thread.sleep(Properties.waitLong * 2);
                     }else {
                            test.fail(action + " - not present");
                     }

                     action = "Client Quick Entry Page [PageTitle]";
                     if(quickEntryPage.verifyPresent_QuickEntryLabel()!= null) {
                     if(quickEntryPage.verifyText_QuickEntryLabel(quickEntryPage.defaultvalue_QuickEntryLabel())) {
                         test.pass(action + " - verified");
                     }else {
                      test.fail(action + " - Title [" + quickEntryPage.getText_QuickEntryLabel() 
                                + "] doesn't match expected [" + quickEntryPage.defaultvalue_QuickEntryLabel() + "]");
                     }
                     }else {
                            test.fail(action + " - not present");
                     }

                     action = "Client Quick Entry Page [Enter DOB]";
                     if(quickEntryPage.verifyPresent_DOBTextBox()!= null) {
                        quickEntryPage.fill_DOBTextBox(Client.DOB_YYYYMMDD,1000);
                        test.pass(action + " "+ Client.DOB_YYYYMMDD +" - entered");
                     }else {
                            test.fail(action + " - not present");
                           }
       			    Thread.sleep(Properties.waitShort);
                    ((JavascriptExecutor)driver).executeScript("window.scrollTo(document.body.scrollHeight,200)");
                    Thread.sleep(Properties.waitShort);
                    
                     action = "Client Quick Entry Page [Click Save]";
                     if(quickEntryPage.verifyPresent_SaveButton()!= null) {
                    	wait.until(ExpectedConditions.elementToBeClickable(quickEntryPage.getElement_SaveButton()));
                        quickEntryPage.click_SaveButton_JavascriptExecutor(driver);
                        test.pass(action + " - Clicked");
                        //Thread.sleep(Properties.waitLong * 3);
                     }else {
                            test.fail(action + " - not present");
                     }
                     Thread.sleep(Properties.waitShort);
                      //WebDriverWait wait1 = new WebDriverWait(driver, 60); 
                      //WebElement element1 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(".//*[@id='actionMenuSave:commandButtonId']")));

                      String winHandleBefore = driver.getWindowHandle();

                      if(quickEntryPage.verifyPresent_ConfirmDuplicateButton()!= null)
                      {
                    	  for(String winHandle : driver.getWindowHandles()){
                              driver.switchTo().window(winHandle);
                    	  }
                          quickEntryPage.click_ConfirmDuplicateButton();
                          driver.switchTo().window(winHandleBefore);
                      }
                      //Thread.sleep(Properties.waitLong);

                 /*     action = "Client Quick Entry Page [Verify Client Saved successfully]";
                      if(quickEntryPage.verifyPresent_ClientSavedLabel()!= null) {
                         test.pass(action + " verified");
                      }else {
                             test.fail(action + " - not present");
                      }       */
                      
                      //WebElement element2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//*[@id='uiContextHeaderCCId:uiContextHeaderList:0:uiContextHeaderPanelheaderGridId:1:j_id_3_2pr']/div[2]")));
                      wait.until(ExpectedConditions.visibilityOf(quickEntryPage.getElement_ClientSetInContextLabel()));
                      action = "Client Quick Entry Page [Verify Client Saved successfully]";
                      if(quickEntryPage.getText_ClientSetInContextLabel().contains(Client.LastName)) {
                    	 //quickEntryPage.getText_ClientSetInContextLabel().contains(Client.LastName);
                         test.pass(action + " verified");
                      }else {
                             test.fail(action + " - not present");
                      }

                }catch (Exception e){
                                      test.fail(action + " - failed");
                                      throw e;
                }

         }
}
