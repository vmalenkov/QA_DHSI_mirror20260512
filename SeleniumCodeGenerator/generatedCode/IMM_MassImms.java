package pageObjects.Panorama;
import java.util.List;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.By;
import selenium_custom.support.pagefactory.FileBasedElementLocatorFactory;
import selenium_custom.support.pagefactory.SearchWith;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.PageFactory;
import utility.Properties;
import utility.ObjectRepository;

public class IMM_MassImms extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.IMM_MassImms";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MassImmsLabel")
private WebElement MassImmsLabel;
private String defaultvalue_MassImmsLabel = "Search Mass Imms Event";
public String defaultvalue_MassImmsLabel (){
return defaultvalue_MassImmsLabel;
}


@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EventIDTextBox")
private WebElement EventIDTextBox;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchEventButton")
private WebElement SearchEventButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectEventRadioButton")
private WebElement SelectEventRadioButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateButton")
private WebElement CreateButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateLabel")
private WebElement CreateLabel;
private String defaultvalue_CreateLabel = "Create Mass Imms Event";
public String defaultvalue_CreateLabel (){
return defaultvalue_CreateLabel;
}


@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EventTitleTextBox")
private WebElement EventTitleTextBox;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddDateButton")
private WebElement AddDateButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddDateLabel")
private WebElement AddDateLabel;
private String defaultvalue_AddDateLabel = "Add Event Date";
public String defaultvalue_AddDateLabel (){
return defaultvalue_AddDateLabel;
}


@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EventDateTextBox")
private WebElement EventDateTextBox;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ApplyDateButton")
private WebElement ApplyDateButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectDateRadioButton")
private WebElement SelectDateRadioButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CalendarButton")
private WebElement CalendarButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateWidgetWebElement")
private WebElement DateWidgetWebElement;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EventTypeButton")
private WebElement EventTypeButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EventTypeLabel")
private WebElement EventTypeLabel;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddAgentButton")
private WebElement AddAgentButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddAgentLabel")
private WebElement AddAgentLabel;
private String defaultvalue_AddAgentLabel = "Add Immunizing Agents";
public String defaultvalue_AddAgentLabel (){
return defaultvalue_AddAgentLabel;
}


@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AgentButton")
private WebElement AgentButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AgentLabel")
private WebElement AgentLabel;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RouteButton")
private WebElement RouteButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RouteLabel")
private WebElement RouteLabel;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LotNumberButton")
private WebElement LotNumberButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LotNumberLabel")
private WebElement LotNumberLabel;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReasonButton")
private WebElement ReasonButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReasonLabel")
private WebElement ReasonLabel;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ApplyAgentButton")
private WebElement ApplyAgentButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectAgentRadioButton")
private WebElement SelectAgentRadioButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddProviderButton")
private WebElement AddProviderButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddProviderLabel")
private WebElement AddProviderLabel;
private String defaultvalue_AddProviderLabel = "Add Event Providers";
public String defaultvalue_AddProviderLabel (){
return defaultvalue_AddProviderLabel;
}


@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProviderTextBox")
private WebElement ProviderTextBox;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProviderLabel")
private WebElement ProviderLabel;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ApplyProviderButton")
private WebElement ApplyProviderButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectProviderRadioButton")
private WebElement SelectProviderRadioButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EventSavedLabel")
private WebElement EventSavedLabel;
private String defaultvalue_EventSavedLabel = "Mass Immunization Event was successfully created.";
public String defaultvalue_EventSavedLabel (){
return defaultvalue_EventSavedLabel;
}


@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchClientButton")
private WebElement SearchClientButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastNameTextBox")
private WebElement LastNameTextBox;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstNameTextBox")
private WebElement FirstNameTextBox;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DOBRadioButton")
private WebElement DOBRadioButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DOBTextBox")
private WebElement DOBTextBox;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TotalLabel")
private WebElement TotalLabel;
private String defaultvalue_TotalLabel = "Total";
public String defaultvalue_TotalLabel (){
return defaultvalue_TotalLabel;
}


@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectClientCheckBox")
private WebElement SelectClientCheckBox;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectReturnButton")
private WebElement SelectReturnButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EventUpdatedLabel")
private WebElement EventUpdatedLabel;
private String defaultvalue_EventUpdatedLabel = "Mass Immunization Event was successfully updated.";
public String defaultvalue_EventUpdatedLabel (){
return defaultvalue_EventUpdatedLabel;
}


@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EventIDLabel")
private WebElement EventIDLabel;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "WorkSheetButton")
private WebElement WorkSheetButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "WorkSheetLabel")
private WebElement WorkSheetLabel;
private String defaultvalue_WorkSheetLabel = "Event Worksheet";
public String defaultvalue_WorkSheetLabel (){
return defaultvalue_WorkSheetLabel;
}


@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectClientWorksheetCheckBox")
private WebElement SelectClientWorksheetCheckBox;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AssessImmunizeButton")
private WebElement AssessImmunizeButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AssessImmunizeLabel")
private WebElement AssessImmunizeLabel;
private String defaultvalue_AssessImmunizeLabel = "Assess and Immunize";
public String defaultvalue_AssessImmunizeLabel (){
return defaultvalue_AssessImmunizeLabel;
}


@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RecordConsentButton")
private WebElement RecordConsentButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RecordConsentLabel")
private WebElement RecordConsentLabel;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectAgentForConsentCheckBox")
private WebElement SelectAgentForConsentCheckBox;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveConsentButton")
private WebElement SaveConsentButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ConsentSavedLabel")
private WebElement ConsentSavedLabel;
private String defaultvalue_ConsentSavedLabel = "Consent records for the selected client/agent combinations that are applicable to the event have been updated successfully.";
public String defaultvalue_ConsentSavedLabel (){
return defaultvalue_ConsentSavedLabel;
}


@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RecordImmsButton")
private WebElement RecordImmsButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RecordImmsLabel")
private WebElement RecordImmsLabel;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectAgentForImmCheckBox")
private WebElement SelectAgentForImmCheckBox;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SiteButton")
private WebElement SiteButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SiteLabel")
private WebElement SiteLabel;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveImmsButton")
private WebElement SaveImmsButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ConfirmationLabel")
private WebElement ConfirmationLabel;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ConfirmButton")
private WebElement ConfirmButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmsSavedLabel")
private WebElement ImmsSavedLabel;
private String defaultvalue_ImmsSavedLabel = "The immunization(s) have been saved successfully. The selected client forecast information will be refreshed by the next appropriate forecaster batch job.";
public String defaultvalue_ImmsSavedLabel (){
return defaultvalue_ImmsSavedLabel;
}


@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnButton")
private WebElement ReturnButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CohortIDLabel")
private WebElement CohortIDLabel;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CloseRecordImmButton")
private WebElement CloseRecordImmButton;

@SearchWith (inPage = IMM_MassImms.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CloseRecordConsentButton")
private WebElement CloseRecordConsentButton;

public void click_MassImmsLabel(Properties properties){
MassImmsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MassImmsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MassImmsLabel).click(MassImmsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MassImmsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MassImmsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_MassImmsLabel(){
return MassImmsLabel.getText();
}

public void assertText_MassImmsLabel(String expectedValue){
Assert.assertEquals(expectedValue, MassImmsLabel.getText());
}

public boolean verifyText_MassImmsLabel(String expectedValue){
if(MassImmsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MassImmsLabel(String attributeName, String expectedValue){
if(MassImmsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MassImmsLabel(WebDriver driver, Properties properties){
if (getElement_MassImmsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "MassImmsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MassImmsLabel(driver, properties)==null) return null;
}
MassImmsLabel.isDisplayed();
return MassImmsLabel;
}

public WebElement verifyEnabled_MassImmsLabel(Properties properties) throws Exception {
try{
MassImmsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MassImmsLabel.isEnabled()) {
throw new Exception("MassImmsLabel is not Enabled");
}
return MassImmsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MassImmsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "MassImmsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MassImmsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MassImmsLabel).perform();
MassImmsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_EventIDTextBox(String expectedValue, long millis) throws Exception {
EventIDTextBox.clear();
if(expectedValue.trim().length()>0){
EventIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EventIDTextBox(Properties properties){
EventIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventIDTextBox(Properties properties){
EventIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EventIDTextBox(){
return EventIDTextBox.getAttribute("value");
}

public void assertText_EventIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EventIDTextBox.getText());
}

public boolean verifyText_EventIDTextBox(String expectedValue){
if(EventIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EventIDTextBox(String attributeName, String expectedValue){
if(EventIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EventIDTextBox(WebDriver driver, Properties properties){
if (getElement_EventIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "EventIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EventIDTextBox(driver, properties)==null) return null;
}
EventIDTextBox.isDisplayed();
return EventIDTextBox;
}

public WebElement verifyEnabled_EventIDTextBox(Properties properties) throws Exception {
try{
EventIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EventIDTextBox.isEnabled()) {
throw new Exception("EventIDTextBox is not Enabled");
}
return EventIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "EventIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EventIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventIDTextBox).perform();
EventIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchEventButton(Properties properties){
SearchEventButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchEventButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchEventButton).click(SearchEventButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchEventButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchEventButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchEventButton(String attributeName, String expectedValue){
if(SearchEventButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchEventButton(WebDriver driver, Properties properties){
if (getElement_SearchEventButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "SearchEventButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchEventButton(driver, properties)==null) return null;
}
SearchEventButton.isDisplayed();
return SearchEventButton;
}

public WebElement verifyEnabled_SearchEventButton(Properties properties) throws Exception {
try{
SearchEventButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchEventButton.isEnabled()) {
throw new Exception("SearchEventButton is not Enabled");
}
return SearchEventButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchEventButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "SearchEventButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SelectEventRadioButton(String attributeName, String expectedValue){
if(SelectEventRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectEventRadioButton(WebDriver driver, Properties properties){
if (getElement_SelectEventRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "SelectEventRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectEventRadioButton(driver, properties)==null) return null;
}
SelectEventRadioButton.isDisplayed();
return SelectEventRadioButton;
}

public WebElement verifyEnabled_SelectEventRadioButton(Properties properties) throws Exception {
try{
SelectEventRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectEventRadioButton.isEnabled()) {
throw new Exception("SelectEventRadioButton is not Enabled");
}
return SelectEventRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectEventRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "SelectEventRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectEventRadioButton(Properties properties){
if(!SelectEventRadioButton.isSelected()){
SelectEventRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectEventRadioButton(){
return SelectEventRadioButton.isSelected();
}

public void click_CreateButton(Properties properties){
CreateButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreateButton).click(CreateButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateButton(String attributeName, String expectedValue){
if(CreateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateButton(WebDriver driver, Properties properties){
if (getElement_CreateButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "CreateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CreateButton(driver, properties)==null) return null;
}
CreateButton.isDisplayed();
return CreateButton;
}

public WebElement verifyEnabled_CreateButton(Properties properties) throws Exception {
try{
CreateButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CreateButton.isEnabled()) {
throw new Exception("CreateButton is not Enabled");
}
return CreateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "CreateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateLabel(Properties properties){
CreateLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreateLabel).click(CreateLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CreateLabel(){
return CreateLabel.getText();
}

public void assertText_CreateLabel(String expectedValue){
Assert.assertEquals(expectedValue, CreateLabel.getText());
}

public boolean verifyText_CreateLabel(String expectedValue){
if(CreateLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CreateLabel(String attributeName, String expectedValue){
if(CreateLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateLabel(WebDriver driver, Properties properties){
if (getElement_CreateLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "CreateLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CreateLabel(driver, properties)==null) return null;
}
CreateLabel.isDisplayed();
return CreateLabel;
}

public WebElement verifyEnabled_CreateLabel(Properties properties) throws Exception {
try{
CreateLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CreateLabel.isEnabled()) {
throw new Exception("CreateLabel is not Enabled");
}
return CreateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "CreateLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CreateLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreateLabel).perform();
CreateLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_EventTitleTextBox(String expectedValue, long millis) throws Exception {
EventTitleTextBox.clear();
if(expectedValue.trim().length()>0){
EventTitleTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EventTitleTextBox(Properties properties){
EventTitleTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventTitleTextBox(Properties properties){
EventTitleTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EventTitleTextBox(){
return EventTitleTextBox.getAttribute("value");
}

public void assertText_EventTitleTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EventTitleTextBox.getText());
}

public boolean verifyText_EventTitleTextBox(String expectedValue){
if(EventTitleTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EventTitleTextBox(String attributeName, String expectedValue){
if(EventTitleTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EventTitleTextBox(WebDriver driver, Properties properties){
if (getElement_EventTitleTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "EventTitleTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EventTitleTextBox(driver, properties)==null) return null;
}
EventTitleTextBox.isDisplayed();
return EventTitleTextBox;
}

public WebElement verifyEnabled_EventTitleTextBox(Properties properties) throws Exception {
try{
EventTitleTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EventTitleTextBox.isEnabled()) {
throw new Exception("EventTitleTextBox is not Enabled");
}
return EventTitleTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventTitleTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "EventTitleTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EventTitleTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventTitleTextBox).perform();
EventTitleTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDateButton(Properties properties){
AddDateButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDateButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddDateButton).click(AddDateButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDateButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddDateButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddDateButton(String attributeName, String expectedValue){
if(AddDateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddDateButton(WebDriver driver, Properties properties){
if (getElement_AddDateButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "AddDateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddDateButton(driver, properties)==null) return null;
}
AddDateButton.isDisplayed();
return AddDateButton;
}

public WebElement verifyEnabled_AddDateButton(Properties properties) throws Exception {
try{
AddDateButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddDateButton.isEnabled()) {
throw new Exception("AddDateButton is not Enabled");
}
return AddDateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddDateButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "AddDateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddDateLabel(Properties properties){
AddDateLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDateLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddDateLabel).click(AddDateLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddDateLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddDateLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddDateLabel(){
return AddDateLabel.getText();
}

public void assertText_AddDateLabel(String expectedValue){
Assert.assertEquals(expectedValue, AddDateLabel.getText());
}

public boolean verifyText_AddDateLabel(String expectedValue){
if(AddDateLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddDateLabel(String attributeName, String expectedValue){
if(AddDateLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddDateLabel(WebDriver driver, Properties properties){
if (getElement_AddDateLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "AddDateLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddDateLabel(driver, properties)==null) return null;
}
AddDateLabel.isDisplayed();
return AddDateLabel;
}

public WebElement verifyEnabled_AddDateLabel(Properties properties) throws Exception {
try{
AddDateLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddDateLabel.isEnabled()) {
throw new Exception("AddDateLabel is not Enabled");
}
return AddDateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddDateLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "AddDateLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddDateLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddDateLabel).perform();
AddDateLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_EventDateTextBox(String expectedValue, long millis) throws Exception {
EventDateTextBox.clear();
if(expectedValue.trim().length()>0){
EventDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EventDateTextBox(Properties properties){
EventDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventDateTextBox(Properties properties){
EventDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EventDateTextBox(){
return EventDateTextBox.getAttribute("value");
}

public void assertText_EventDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EventDateTextBox.getText());
}

public boolean verifyText_EventDateTextBox(String expectedValue){
if(EventDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EventDateTextBox(String attributeName, String expectedValue){
if(EventDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EventDateTextBox(WebDriver driver, Properties properties){
if (getElement_EventDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "EventDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EventDateTextBox(driver, properties)==null) return null;
}
EventDateTextBox.isDisplayed();
return EventDateTextBox;
}

public WebElement verifyEnabled_EventDateTextBox(Properties properties) throws Exception {
try{
EventDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EventDateTextBox.isEnabled()) {
throw new Exception("EventDateTextBox is not Enabled");
}
return EventDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "EventDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EventDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventDateTextBox).perform();
EventDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyDateButton(Properties properties){
ApplyDateButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyDateButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ApplyDateButton).click(ApplyDateButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyDateButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApplyDateButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApplyDateButton(String attributeName, String expectedValue){
if(ApplyDateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApplyDateButton(WebDriver driver, Properties properties){
if (getElement_ApplyDateButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "ApplyDateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ApplyDateButton(driver, properties)==null) return null;
}
ApplyDateButton.isDisplayed();
return ApplyDateButton;
}

public WebElement verifyEnabled_ApplyDateButton(Properties properties) throws Exception {
try{
ApplyDateButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ApplyDateButton.isEnabled()) {
throw new Exception("ApplyDateButton is not Enabled");
}
return ApplyDateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ApplyDateButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "ApplyDateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SelectDateRadioButton(String attributeName, String expectedValue){
if(SelectDateRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectDateRadioButton(WebDriver driver, Properties properties){
if (getElement_SelectDateRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "SelectDateRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectDateRadioButton(driver, properties)==null) return null;
}
SelectDateRadioButton.isDisplayed();
return SelectDateRadioButton;
}

public WebElement verifyEnabled_SelectDateRadioButton(Properties properties) throws Exception {
try{
SelectDateRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectDateRadioButton.isEnabled()) {
throw new Exception("SelectDateRadioButton is not Enabled");
}
return SelectDateRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectDateRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "SelectDateRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectDateRadioButton(Properties properties){
if(!SelectDateRadioButton.isSelected()){
SelectDateRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectDateRadioButton(){
return SelectDateRadioButton.isSelected();
}

public void click_CalendarButton(Properties properties){
CalendarButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CalendarButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CalendarButton).click(CalendarButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CalendarButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CalendarButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CalendarButton(String attributeName, String expectedValue){
if(CalendarButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CalendarButton(WebDriver driver, Properties properties){
if (getElement_CalendarButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "CalendarButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CalendarButton(driver, properties)==null) return null;
}
CalendarButton.isDisplayed();
return CalendarButton;
}

public WebElement verifyEnabled_CalendarButton(Properties properties) throws Exception {
try{
CalendarButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CalendarButton.isEnabled()) {
throw new Exception("CalendarButton is not Enabled");
}
return CalendarButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CalendarButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "CalendarButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DateWidgetWebElement(Properties properties){
DateWidgetWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateWidgetWebElement(){
return DateWidgetWebElement.getText();
}

public void assertText_DateWidgetWebElement(String expectedValue){
Assert.assertEquals(expectedValue, DateWidgetWebElement.getText());
}

public boolean verifyText_DateWidgetWebElement(String expectedValue){
if(DateWidgetWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateWidgetWebElement(String attributeName, String expectedValue){
if(DateWidgetWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateWidgetWebElement(WebDriver driver, Properties properties){
if (getElement_DateWidgetWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "DateWidgetWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateWidgetWebElement(driver, properties)==null) return null;
}
DateWidgetWebElement.isDisplayed();
return DateWidgetWebElement;
}

public WebElement verifyEnabled_DateWidgetWebElement(Properties properties) throws Exception {
try{
DateWidgetWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateWidgetWebElement.isEnabled()) {
throw new Exception("DateWidgetWebElement is not Enabled");
}
return DateWidgetWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateWidgetWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "DateWidgetWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_EventTypeButton(Properties properties){
EventTypeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventTypeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventTypeButton).click(EventTypeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventTypeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EventTypeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EventTypeButton(String attributeName, String expectedValue){
if(EventTypeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EventTypeButton(WebDriver driver, Properties properties){
if (getElement_EventTypeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "EventTypeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EventTypeButton(driver, properties)==null) return null;
}
EventTypeButton.isDisplayed();
return EventTypeButton;
}

public WebElement verifyEnabled_EventTypeButton(Properties properties) throws Exception {
try{
EventTypeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EventTypeButton.isEnabled()) {
throw new Exception("EventTypeButton is not Enabled");
}
return EventTypeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventTypeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "EventTypeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_EventTypeLabel(Properties properties){
EventTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventTypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventTypeLabel).click(EventTypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventTypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EventTypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EventTypeLabel(){
return EventTypeLabel.getText();
}

public void assertText_EventTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, EventTypeLabel.getText());
}

public boolean verifyText_EventTypeLabel(String expectedValue){
if(EventTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EventTypeLabel(String attributeName, String expectedValue){
if(EventTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EventTypeLabel(WebDriver driver, Properties properties){
if (getElement_EventTypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "EventTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EventTypeLabel(driver, properties)==null) return null;
}
EventTypeLabel.isDisplayed();
return EventTypeLabel;
}

public WebElement verifyEnabled_EventTypeLabel(Properties properties) throws Exception {
try{
EventTypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EventTypeLabel.isEnabled()) {
throw new Exception("EventTypeLabel is not Enabled");
}
return EventTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventTypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "EventTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EventTypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventTypeLabel).perform();
EventTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAgentButton(Properties properties){
AddAgentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAgentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddAgentButton).click(AddAgentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAgentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddAgentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddAgentButton(String attributeName, String expectedValue){
if(AddAgentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddAgentButton(WebDriver driver, Properties properties){
if (getElement_AddAgentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "AddAgentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddAgentButton(driver, properties)==null) return null;
}
AddAgentButton.isDisplayed();
return AddAgentButton;
}

public WebElement verifyEnabled_AddAgentButton(Properties properties) throws Exception {
try{
AddAgentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddAgentButton.isEnabled()) {
throw new Exception("AddAgentButton is not Enabled");
}
return AddAgentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddAgentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "AddAgentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddAgentLabel(Properties properties){
AddAgentLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAgentLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddAgentLabel).click(AddAgentLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAgentLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddAgentLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddAgentLabel(){
return AddAgentLabel.getText();
}

public void assertText_AddAgentLabel(String expectedValue){
Assert.assertEquals(expectedValue, AddAgentLabel.getText());
}

public boolean verifyText_AddAgentLabel(String expectedValue){
if(AddAgentLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddAgentLabel(String attributeName, String expectedValue){
if(AddAgentLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddAgentLabel(WebDriver driver, Properties properties){
if (getElement_AddAgentLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "AddAgentLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddAgentLabel(driver, properties)==null) return null;
}
AddAgentLabel.isDisplayed();
return AddAgentLabel;
}

public WebElement verifyEnabled_AddAgentLabel(Properties properties) throws Exception {
try{
AddAgentLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddAgentLabel.isEnabled()) {
throw new Exception("AddAgentLabel is not Enabled");
}
return AddAgentLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddAgentLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "AddAgentLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddAgentLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddAgentLabel).perform();
AddAgentLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentButton(Properties properties){
AgentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgentButton).click(AgentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AgentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AgentButton(String attributeName, String expectedValue){
if(AgentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AgentButton(WebDriver driver, Properties properties){
if (getElement_AgentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "AgentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AgentButton(driver, properties)==null) return null;
}
AgentButton.isDisplayed();
return AgentButton;
}

public WebElement verifyEnabled_AgentButton(Properties properties) throws Exception {
try{
AgentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AgentButton.isEnabled()) {
throw new Exception("AgentButton is not Enabled");
}
return AgentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AgentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "AgentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AgentLabel(Properties properties){
AgentLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgentLabel).click(AgentLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgentLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AgentLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AgentLabel(){
return AgentLabel.getText();
}

public void assertText_AgentLabel(String expectedValue){
Assert.assertEquals(expectedValue, AgentLabel.getText());
}

public boolean verifyText_AgentLabel(String expectedValue){
if(AgentLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AgentLabel(String attributeName, String expectedValue){
if(AgentLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AgentLabel(WebDriver driver, Properties properties){
if (getElement_AgentLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "AgentLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AgentLabel(driver, properties)==null) return null;
}
AgentLabel.isDisplayed();
return AgentLabel;
}

public WebElement verifyEnabled_AgentLabel(Properties properties) throws Exception {
try{
AgentLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AgentLabel.isEnabled()) {
throw new Exception("AgentLabel is not Enabled");
}
return AgentLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AgentLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "AgentLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AgentLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgentLabel).perform();
AgentLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RouteButton(Properties properties){
RouteButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RouteButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RouteButton).click(RouteButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RouteButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RouteButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RouteButton(String attributeName, String expectedValue){
if(RouteButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RouteButton(WebDriver driver, Properties properties){
if (getElement_RouteButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "RouteButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RouteButton(driver, properties)==null) return null;
}
RouteButton.isDisplayed();
return RouteButton;
}

public WebElement verifyEnabled_RouteButton(Properties properties) throws Exception {
try{
RouteButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RouteButton.isEnabled()) {
throw new Exception("RouteButton is not Enabled");
}
return RouteButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RouteButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "RouteButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RouteLabel(Properties properties){
RouteLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RouteLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RouteLabel).click(RouteLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RouteLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RouteLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RouteLabel(){
return RouteLabel.getText();
}

public void assertText_RouteLabel(String expectedValue){
Assert.assertEquals(expectedValue, RouteLabel.getText());
}

public boolean verifyText_RouteLabel(String expectedValue){
if(RouteLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RouteLabel(String attributeName, String expectedValue){
if(RouteLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RouteLabel(WebDriver driver, Properties properties){
if (getElement_RouteLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "RouteLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RouteLabel(driver, properties)==null) return null;
}
RouteLabel.isDisplayed();
return RouteLabel;
}

public WebElement verifyEnabled_RouteLabel(Properties properties) throws Exception {
try{
RouteLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RouteLabel.isEnabled()) {
throw new Exception("RouteLabel is not Enabled");
}
return RouteLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RouteLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "RouteLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RouteLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RouteLabel).perform();
RouteLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberButton(Properties properties){
LotNumberButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LotNumberButton).click(LotNumberButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LotNumberButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LotNumberButton(String attributeName, String expectedValue){
if(LotNumberButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotNumberButton(WebDriver driver, Properties properties){
if (getElement_LotNumberButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "LotNumberButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LotNumberButton(driver, properties)==null) return null;
}
LotNumberButton.isDisplayed();
return LotNumberButton;
}

public WebElement verifyEnabled_LotNumberButton(Properties properties) throws Exception {
try{
LotNumberButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LotNumberButton.isEnabled()) {
throw new Exception("LotNumberButton is not Enabled");
}
return LotNumberButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LotNumberButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "LotNumberButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_LotNumberLabel(Properties properties){
LotNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LotNumberLabel).click(LotNumberLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LotNumberLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LotNumberLabel(){
return LotNumberLabel.getText();
}

public void assertText_LotNumberLabel(String expectedValue){
Assert.assertEquals(expectedValue, LotNumberLabel.getText());
}

public boolean verifyText_LotNumberLabel(String expectedValue){
if(LotNumberLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LotNumberLabel(String attributeName, String expectedValue){
if(LotNumberLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotNumberLabel(WebDriver driver, Properties properties){
if (getElement_LotNumberLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "LotNumberLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LotNumberLabel(driver, properties)==null) return null;
}
LotNumberLabel.isDisplayed();
return LotNumberLabel;
}

public WebElement verifyEnabled_LotNumberLabel(Properties properties) throws Exception {
try{
LotNumberLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LotNumberLabel.isEnabled()) {
throw new Exception("LotNumberLabel is not Enabled");
}
return LotNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LotNumberLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "LotNumberLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LotNumberLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LotNumberLabel).perform();
LotNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReasonButton(Properties properties){
ReasonButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReasonButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReasonButton).click(ReasonButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReasonButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReasonButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReasonButton(String attributeName, String expectedValue){
if(ReasonButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReasonButton(WebDriver driver, Properties properties){
if (getElement_ReasonButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "ReasonButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReasonButton(driver, properties)==null) return null;
}
ReasonButton.isDisplayed();
return ReasonButton;
}

public WebElement verifyEnabled_ReasonButton(Properties properties) throws Exception {
try{
ReasonButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReasonButton.isEnabled()) {
throw new Exception("ReasonButton is not Enabled");
}
return ReasonButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReasonButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "ReasonButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReasonLabel(Properties properties){
ReasonLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReasonLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReasonLabel).click(ReasonLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReasonLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReasonLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReasonLabel(){
return ReasonLabel.getText();
}

public void assertText_ReasonLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReasonLabel.getText());
}

public boolean verifyText_ReasonLabel(String expectedValue){
if(ReasonLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReasonLabel(String attributeName, String expectedValue){
if(ReasonLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReasonLabel(WebDriver driver, Properties properties){
if (getElement_ReasonLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "ReasonLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReasonLabel(driver, properties)==null) return null;
}
ReasonLabel.isDisplayed();
return ReasonLabel;
}

public WebElement verifyEnabled_ReasonLabel(Properties properties) throws Exception {
try{
ReasonLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReasonLabel.isEnabled()) {
throw new Exception("ReasonLabel is not Enabled");
}
return ReasonLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReasonLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "ReasonLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReasonLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReasonLabel).perform();
ReasonLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyAgentButton(Properties properties){
ApplyAgentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyAgentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ApplyAgentButton).click(ApplyAgentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyAgentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApplyAgentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApplyAgentButton(String attributeName, String expectedValue){
if(ApplyAgentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApplyAgentButton(WebDriver driver, Properties properties){
if (getElement_ApplyAgentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "ApplyAgentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ApplyAgentButton(driver, properties)==null) return null;
}
ApplyAgentButton.isDisplayed();
return ApplyAgentButton;
}

public WebElement verifyEnabled_ApplyAgentButton(Properties properties) throws Exception {
try{
ApplyAgentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ApplyAgentButton.isEnabled()) {
throw new Exception("ApplyAgentButton is not Enabled");
}
return ApplyAgentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ApplyAgentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "ApplyAgentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SelectAgentRadioButton(String attributeName, String expectedValue){
if(SelectAgentRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectAgentRadioButton(WebDriver driver, Properties properties){
if (getElement_SelectAgentRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "SelectAgentRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectAgentRadioButton(driver, properties)==null) return null;
}
SelectAgentRadioButton.isDisplayed();
return SelectAgentRadioButton;
}

public WebElement verifyEnabled_SelectAgentRadioButton(Properties properties) throws Exception {
try{
SelectAgentRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectAgentRadioButton.isEnabled()) {
throw new Exception("SelectAgentRadioButton is not Enabled");
}
return SelectAgentRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectAgentRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "SelectAgentRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectAgentRadioButton(Properties properties){
if(!SelectAgentRadioButton.isSelected()){
SelectAgentRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectAgentRadioButton(){
return SelectAgentRadioButton.isSelected();
}

public void click_AddProviderButton(Properties properties){
AddProviderButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddProviderButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddProviderButton).click(AddProviderButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddProviderButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddProviderButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddProviderButton(String attributeName, String expectedValue){
if(AddProviderButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddProviderButton(WebDriver driver, Properties properties){
if (getElement_AddProviderButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "AddProviderButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddProviderButton(driver, properties)==null) return null;
}
AddProviderButton.isDisplayed();
return AddProviderButton;
}

public WebElement verifyEnabled_AddProviderButton(Properties properties) throws Exception {
try{
AddProviderButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddProviderButton.isEnabled()) {
throw new Exception("AddProviderButton is not Enabled");
}
return AddProviderButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddProviderButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "AddProviderButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddProviderLabel(Properties properties){
AddProviderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddProviderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddProviderLabel).click(AddProviderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddProviderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddProviderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddProviderLabel(){
return AddProviderLabel.getText();
}

public void assertText_AddProviderLabel(String expectedValue){
Assert.assertEquals(expectedValue, AddProviderLabel.getText());
}

public boolean verifyText_AddProviderLabel(String expectedValue){
if(AddProviderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddProviderLabel(String attributeName, String expectedValue){
if(AddProviderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddProviderLabel(WebDriver driver, Properties properties){
if (getElement_AddProviderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "AddProviderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddProviderLabel(driver, properties)==null) return null;
}
AddProviderLabel.isDisplayed();
return AddProviderLabel;
}

public WebElement verifyEnabled_AddProviderLabel(Properties properties) throws Exception {
try{
AddProviderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddProviderLabel.isEnabled()) {
throw new Exception("AddProviderLabel is not Enabled");
}
return AddProviderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddProviderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "AddProviderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddProviderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddProviderLabel).perform();
AddProviderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ProviderTextBox(String expectedValue, long millis) throws Exception {
ProviderTextBox.clear();
if(expectedValue.trim().length()>0){
ProviderTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProviderTextBox(Properties properties){
ProviderTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProviderTextBox(Properties properties){
ProviderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProviderTextBox(){
return ProviderTextBox.getAttribute("value");
}

public void assertText_ProviderTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProviderTextBox.getText());
}

public boolean verifyText_ProviderTextBox(String expectedValue){
if(ProviderTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProviderTextBox(String attributeName, String expectedValue){
if(ProviderTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProviderTextBox(WebDriver driver, Properties properties){
if (getElement_ProviderTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "ProviderTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProviderTextBox(driver, properties)==null) return null;
}
ProviderTextBox.isDisplayed();
return ProviderTextBox;
}

public WebElement verifyEnabled_ProviderTextBox(Properties properties) throws Exception {
try{
ProviderTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProviderTextBox.isEnabled()) {
throw new Exception("ProviderTextBox is not Enabled");
}
return ProviderTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProviderTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "ProviderTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProviderTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProviderTextBox).perform();
ProviderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProviderLabel(Properties properties){
ProviderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProviderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProviderLabel).click(ProviderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProviderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProviderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProviderLabel(){
return ProviderLabel.getText();
}

public void assertText_ProviderLabel(String expectedValue){
Assert.assertEquals(expectedValue, ProviderLabel.getText());
}

public boolean verifyText_ProviderLabel(String expectedValue){
if(ProviderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProviderLabel(String attributeName, String expectedValue){
if(ProviderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProviderLabel(WebDriver driver, Properties properties){
if (getElement_ProviderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "ProviderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProviderLabel(driver, properties)==null) return null;
}
ProviderLabel.isDisplayed();
return ProviderLabel;
}

public WebElement verifyEnabled_ProviderLabel(Properties properties) throws Exception {
try{
ProviderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProviderLabel.isEnabled()) {
throw new Exception("ProviderLabel is not Enabled");
}
return ProviderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProviderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "ProviderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProviderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProviderLabel).perform();
ProviderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyProviderButton(Properties properties){
ApplyProviderButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyProviderButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ApplyProviderButton).click(ApplyProviderButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyProviderButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApplyProviderButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApplyProviderButton(String attributeName, String expectedValue){
if(ApplyProviderButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApplyProviderButton(WebDriver driver, Properties properties){
if (getElement_ApplyProviderButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "ApplyProviderButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ApplyProviderButton(driver, properties)==null) return null;
}
ApplyProviderButton.isDisplayed();
return ApplyProviderButton;
}

public WebElement verifyEnabled_ApplyProviderButton(Properties properties) throws Exception {
try{
ApplyProviderButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ApplyProviderButton.isEnabled()) {
throw new Exception("ApplyProviderButton is not Enabled");
}
return ApplyProviderButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ApplyProviderButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "ApplyProviderButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SelectProviderRadioButton(String attributeName, String expectedValue){
if(SelectProviderRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectProviderRadioButton(WebDriver driver, Properties properties){
if (getElement_SelectProviderRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "SelectProviderRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectProviderRadioButton(driver, properties)==null) return null;
}
SelectProviderRadioButton.isDisplayed();
return SelectProviderRadioButton;
}

public WebElement verifyEnabled_SelectProviderRadioButton(Properties properties) throws Exception {
try{
SelectProviderRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectProviderRadioButton.isEnabled()) {
throw new Exception("SelectProviderRadioButton is not Enabled");
}
return SelectProviderRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectProviderRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "SelectProviderRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectProviderRadioButton(Properties properties){
if(!SelectProviderRadioButton.isSelected()){
SelectProviderRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectProviderRadioButton(){
return SelectProviderRadioButton.isSelected();
}

public void click_SaveButton(Properties properties){
SaveButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveButton).click(SaveButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveButton(String attributeName, String expectedValue){
if(SaveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveButton(WebDriver driver, Properties properties){
if (getElement_SaveButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "SaveButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveButton(driver, properties)==null) return null;
}
SaveButton.isDisplayed();
return SaveButton;
}

public WebElement verifyEnabled_SaveButton(Properties properties) throws Exception {
try{
SaveButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveButton.isEnabled()) {
throw new Exception("SaveButton is not Enabled");
}
return SaveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "SaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_EventSavedLabel(Properties properties){
EventSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventSavedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventSavedLabel).click(EventSavedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventSavedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EventSavedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EventSavedLabel(){
return EventSavedLabel.getText();
}

public void assertText_EventSavedLabel(String expectedValue){
Assert.assertEquals(expectedValue, EventSavedLabel.getText());
}

public boolean verifyText_EventSavedLabel(String expectedValue){
if(EventSavedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EventSavedLabel(String attributeName, String expectedValue){
if(EventSavedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EventSavedLabel(WebDriver driver, Properties properties){
if (getElement_EventSavedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "EventSavedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EventSavedLabel(driver, properties)==null) return null;
}
EventSavedLabel.isDisplayed();
return EventSavedLabel;
}

public WebElement verifyEnabled_EventSavedLabel(Properties properties) throws Exception {
try{
EventSavedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EventSavedLabel.isEnabled()) {
throw new Exception("EventSavedLabel is not Enabled");
}
return EventSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventSavedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "EventSavedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EventSavedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventSavedLabel).perform();
EventSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchClientButton(Properties properties){
SearchClientButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchClientButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchClientButton).click(SearchClientButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchClientButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchClientButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchClientButton(String attributeName, String expectedValue){
if(SearchClientButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchClientButton(WebDriver driver, Properties properties){
if (getElement_SearchClientButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "SearchClientButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchClientButton(driver, properties)==null) return null;
}
SearchClientButton.isDisplayed();
return SearchClientButton;
}

public WebElement verifyEnabled_SearchClientButton(Properties properties) throws Exception {
try{
SearchClientButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchClientButton.isEnabled()) {
throw new Exception("SearchClientButton is not Enabled");
}
return SearchClientButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchClientButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "SearchClientButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_LastNameTextBox(String expectedValue, long millis) throws Exception {
LastNameTextBox.clear();
if(expectedValue.trim().length()>0){
LastNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_LastNameTextBox(Properties properties){
LastNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastNameTextBox(Properties properties){
LastNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LastNameTextBox(){
return LastNameTextBox.getAttribute("value");
}

public void assertText_LastNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, LastNameTextBox.getText());
}

public boolean verifyText_LastNameTextBox(String expectedValue){
if(LastNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LastNameTextBox(String attributeName, String expectedValue){
if(LastNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LastNameTextBox(WebDriver driver, Properties properties){
if (getElement_LastNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "LastNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LastNameTextBox(driver, properties)==null) return null;
}
LastNameTextBox.isDisplayed();
return LastNameTextBox;
}

public WebElement verifyEnabled_LastNameTextBox(Properties properties) throws Exception {
try{
LastNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LastNameTextBox.isEnabled()) {
throw new Exception("LastNameTextBox is not Enabled");
}
return LastNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "LastNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastNameTextBox).perform();
LastNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_FirstNameTextBox(String expectedValue, long millis) throws Exception {
FirstNameTextBox.clear();
if(expectedValue.trim().length()>0){
FirstNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_FirstNameTextBox(Properties properties){
FirstNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstNameTextBox(Properties properties){
FirstNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FirstNameTextBox(){
return FirstNameTextBox.getAttribute("value");
}

public void assertText_FirstNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, FirstNameTextBox.getText());
}

public boolean verifyText_FirstNameTextBox(String expectedValue){
if(FirstNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FirstNameTextBox(String attributeName, String expectedValue){
if(FirstNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstNameTextBox(WebDriver driver, Properties properties){
if (getElement_FirstNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "FirstNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FirstNameTextBox(driver, properties)==null) return null;
}
FirstNameTextBox.isDisplayed();
return FirstNameTextBox;
}

public WebElement verifyEnabled_FirstNameTextBox(Properties properties) throws Exception {
try{
FirstNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FirstNameTextBox.isEnabled()) {
throw new Exception("FirstNameTextBox is not Enabled");
}
return FirstNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "FirstNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FirstNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FirstNameTextBox).perform();
FirstNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DOBRadioButton(String attributeName, String expectedValue){
if(DOBRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DOBRadioButton(WebDriver driver, Properties properties){
if (getElement_DOBRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "DOBRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DOBRadioButton(driver, properties)==null) return null;
}
DOBRadioButton.isDisplayed();
return DOBRadioButton;
}

public WebElement verifyEnabled_DOBRadioButton(Properties properties) throws Exception {
try{
DOBRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DOBRadioButton.isEnabled()) {
throw new Exception("DOBRadioButton is not Enabled");
}
return DOBRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DOBRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "DOBRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DOBRadioButton(Properties properties){
if(!DOBRadioButton.isSelected()){
DOBRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_DOBRadioButton(){
return DOBRadioButton.isSelected();
}

public void fill_DOBTextBox(String expectedValue, long millis) throws Exception {
DOBTextBox.clear();
if(expectedValue.trim().length()>0){
DOBTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DOBTextBox(Properties properties){
DOBTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DOBTextBox(Properties properties){
DOBTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DOBTextBox(){
return DOBTextBox.getAttribute("value");
}

public void assertText_DOBTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DOBTextBox.getText());
}

public boolean verifyText_DOBTextBox(String expectedValue){
if(DOBTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DOBTextBox(String attributeName, String expectedValue){
if(DOBTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DOBTextBox(WebDriver driver, Properties properties){
if (getElement_DOBTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "DOBTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DOBTextBox(driver, properties)==null) return null;
}
DOBTextBox.isDisplayed();
return DOBTextBox;
}

public WebElement verifyEnabled_DOBTextBox(Properties properties) throws Exception {
try{
DOBTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DOBTextBox.isEnabled()) {
throw new Exception("DOBTextBox is not Enabled");
}
return DOBTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DOBTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "DOBTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DOBTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DOBTextBox).perform();
DOBTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton(Properties properties){
SearchButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchButton).click(SearchButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchButton(String attributeName, String expectedValue){
if(SearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchButton(WebDriver driver, Properties properties){
if (getElement_SearchButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "SearchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchButton(driver, properties)==null) return null;
}
SearchButton.isDisplayed();
return SearchButton;
}

public WebElement verifyEnabled_SearchButton(Properties properties) throws Exception {
try{
SearchButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchButton.isEnabled()) {
throw new Exception("SearchButton is not Enabled");
}
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_TotalLabel(Properties properties){
TotalLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TotalLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TotalLabel).click(TotalLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TotalLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TotalLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TotalLabel(){
return TotalLabel.getText();
}

public void assertText_TotalLabel(String expectedValue){
Assert.assertEquals(expectedValue, TotalLabel.getText());
}

public boolean verifyText_TotalLabel(String expectedValue){
if(TotalLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TotalLabel(String attributeName, String expectedValue){
if(TotalLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TotalLabel(WebDriver driver, Properties properties){
if (getElement_TotalLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "TotalLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TotalLabel(driver, properties)==null) return null;
}
TotalLabel.isDisplayed();
return TotalLabel;
}

public WebElement verifyEnabled_TotalLabel(Properties properties) throws Exception {
try{
TotalLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TotalLabel.isEnabled()) {
throw new Exception("TotalLabel is not Enabled");
}
return TotalLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TotalLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "TotalLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TotalLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TotalLabel).perform();
TotalLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SelectClientCheckBox(String attributeName, String expectedValue){
if(SelectClientCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectClientCheckBox(WebDriver driver, Properties properties){
if (getElement_SelectClientCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "SelectClientCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectClientCheckBox(driver, properties)==null) return null;
}
SelectClientCheckBox.isDisplayed();
return SelectClientCheckBox;
}

public WebElement verifyEnabled_SelectClientCheckBox(Properties properties) throws Exception {
try{
SelectClientCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectClientCheckBox.isEnabled()) {
throw new Exception("SelectClientCheckBox is not Enabled");
}
return SelectClientCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectClientCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "SelectClientCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectClientCheckBox(Properties properties){
if(!SelectClientCheckBox.isSelected()){
SelectClientCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_SelectClientCheckBox(Properties properties){
if(SelectClientCheckBox.isSelected()){
SelectClientCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectClientCheckBox(){
return SelectClientCheckBox.isSelected();
}

public void click_SelectReturnButton(Properties properties){
SelectReturnButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectReturnButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SelectReturnButton).click(SelectReturnButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectReturnButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SelectReturnButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SelectReturnButton(String attributeName, String expectedValue){
if(SelectReturnButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectReturnButton(WebDriver driver, Properties properties){
if (getElement_SelectReturnButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "SelectReturnButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectReturnButton(driver, properties)==null) return null;
}
SelectReturnButton.isDisplayed();
return SelectReturnButton;
}

public WebElement verifyEnabled_SelectReturnButton(Properties properties) throws Exception {
try{
SelectReturnButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectReturnButton.isEnabled()) {
throw new Exception("SelectReturnButton is not Enabled");
}
return SelectReturnButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectReturnButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "SelectReturnButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_EventUpdatedLabel(Properties properties){
EventUpdatedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventUpdatedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventUpdatedLabel).click(EventUpdatedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventUpdatedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EventUpdatedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EventUpdatedLabel(){
return EventUpdatedLabel.getText();
}

public void assertText_EventUpdatedLabel(String expectedValue){
Assert.assertEquals(expectedValue, EventUpdatedLabel.getText());
}

public boolean verifyText_EventUpdatedLabel(String expectedValue){
if(EventUpdatedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EventUpdatedLabel(String attributeName, String expectedValue){
if(EventUpdatedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EventUpdatedLabel(WebDriver driver, Properties properties){
if (getElement_EventUpdatedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "EventUpdatedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EventUpdatedLabel(driver, properties)==null) return null;
}
EventUpdatedLabel.isDisplayed();
return EventUpdatedLabel;
}

public WebElement verifyEnabled_EventUpdatedLabel(Properties properties) throws Exception {
try{
EventUpdatedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EventUpdatedLabel.isEnabled()) {
throw new Exception("EventUpdatedLabel is not Enabled");
}
return EventUpdatedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventUpdatedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "EventUpdatedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EventUpdatedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventUpdatedLabel).perform();
EventUpdatedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventIDLabel(Properties properties){
EventIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventIDLabel).click(EventIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EventIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EventIDLabel(){
return EventIDLabel.getText();
}

public void assertText_EventIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, EventIDLabel.getText());
}

public boolean verifyText_EventIDLabel(String expectedValue){
if(EventIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EventIDLabel(String attributeName, String expectedValue){
if(EventIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EventIDLabel(WebDriver driver, Properties properties){
if (getElement_EventIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "EventIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EventIDLabel(driver, properties)==null) return null;
}
EventIDLabel.isDisplayed();
return EventIDLabel;
}

public WebElement verifyEnabled_EventIDLabel(Properties properties) throws Exception {
try{
EventIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EventIDLabel.isEnabled()) {
throw new Exception("EventIDLabel is not Enabled");
}
return EventIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "EventIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EventIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventIDLabel).perform();
EventIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WorkSheetButton(Properties properties){
WorkSheetButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WorkSheetButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WorkSheetButton).click(WorkSheetButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WorkSheetButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", WorkSheetButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_WorkSheetButton(String attributeName, String expectedValue){
if(WorkSheetButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_WorkSheetButton(WebDriver driver, Properties properties){
if (getElement_WorkSheetButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "WorkSheetButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_WorkSheetButton(driver, properties)==null) return null;
}
WorkSheetButton.isDisplayed();
return WorkSheetButton;
}

public WebElement verifyEnabled_WorkSheetButton(Properties properties) throws Exception {
try{
WorkSheetButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!WorkSheetButton.isEnabled()) {
throw new Exception("WorkSheetButton is not Enabled");
}
return WorkSheetButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_WorkSheetButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "WorkSheetButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_WorkSheetLabel(Properties properties){
WorkSheetLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WorkSheetLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WorkSheetLabel).click(WorkSheetLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WorkSheetLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", WorkSheetLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_WorkSheetLabel(){
return WorkSheetLabel.getText();
}

public void assertText_WorkSheetLabel(String expectedValue){
Assert.assertEquals(expectedValue, WorkSheetLabel.getText());
}

public boolean verifyText_WorkSheetLabel(String expectedValue){
if(WorkSheetLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_WorkSheetLabel(String attributeName, String expectedValue){
if(WorkSheetLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_WorkSheetLabel(WebDriver driver, Properties properties){
if (getElement_WorkSheetLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "WorkSheetLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_WorkSheetLabel(driver, properties)==null) return null;
}
WorkSheetLabel.isDisplayed();
return WorkSheetLabel;
}

public WebElement verifyEnabled_WorkSheetLabel(Properties properties) throws Exception {
try{
WorkSheetLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!WorkSheetLabel.isEnabled()) {
throw new Exception("WorkSheetLabel is not Enabled");
}
return WorkSheetLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_WorkSheetLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "WorkSheetLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_WorkSheetLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WorkSheetLabel).perform();
WorkSheetLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SelectClientWorksheetCheckBox(String attributeName, String expectedValue){
if(SelectClientWorksheetCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectClientWorksheetCheckBox(WebDriver driver, Properties properties){
if (getElement_SelectClientWorksheetCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "SelectClientWorksheetCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectClientWorksheetCheckBox(driver, properties)==null) return null;
}
SelectClientWorksheetCheckBox.isDisplayed();
return SelectClientWorksheetCheckBox;
}

public WebElement verifyEnabled_SelectClientWorksheetCheckBox(Properties properties) throws Exception {
try{
SelectClientWorksheetCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectClientWorksheetCheckBox.isEnabled()) {
throw new Exception("SelectClientWorksheetCheckBox is not Enabled");
}
return SelectClientWorksheetCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectClientWorksheetCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "SelectClientWorksheetCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectClientWorksheetCheckBox(Properties properties){
if(!SelectClientWorksheetCheckBox.isSelected()){
SelectClientWorksheetCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_SelectClientWorksheetCheckBox(Properties properties){
if(SelectClientWorksheetCheckBox.isSelected()){
SelectClientWorksheetCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectClientWorksheetCheckBox(){
return SelectClientWorksheetCheckBox.isSelected();
}

public void click_AssessImmunizeButton(Properties properties){
AssessImmunizeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AssessImmunizeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AssessImmunizeButton).click(AssessImmunizeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AssessImmunizeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AssessImmunizeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AssessImmunizeButton(String attributeName, String expectedValue){
if(AssessImmunizeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AssessImmunizeButton(WebDriver driver, Properties properties){
if (getElement_AssessImmunizeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "AssessImmunizeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AssessImmunizeButton(driver, properties)==null) return null;
}
AssessImmunizeButton.isDisplayed();
return AssessImmunizeButton;
}

public WebElement verifyEnabled_AssessImmunizeButton(Properties properties) throws Exception {
try{
AssessImmunizeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AssessImmunizeButton.isEnabled()) {
throw new Exception("AssessImmunizeButton is not Enabled");
}
return AssessImmunizeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AssessImmunizeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "AssessImmunizeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AssessImmunizeLabel(Properties properties){
AssessImmunizeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AssessImmunizeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AssessImmunizeLabel).click(AssessImmunizeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AssessImmunizeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AssessImmunizeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AssessImmunizeLabel(){
return AssessImmunizeLabel.getText();
}

public void assertText_AssessImmunizeLabel(String expectedValue){
Assert.assertEquals(expectedValue, AssessImmunizeLabel.getText());
}

public boolean verifyText_AssessImmunizeLabel(String expectedValue){
if(AssessImmunizeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AssessImmunizeLabel(String attributeName, String expectedValue){
if(AssessImmunizeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AssessImmunizeLabel(WebDriver driver, Properties properties){
if (getElement_AssessImmunizeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "AssessImmunizeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AssessImmunizeLabel(driver, properties)==null) return null;
}
AssessImmunizeLabel.isDisplayed();
return AssessImmunizeLabel;
}

public WebElement verifyEnabled_AssessImmunizeLabel(Properties properties) throws Exception {
try{
AssessImmunizeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AssessImmunizeLabel.isEnabled()) {
throw new Exception("AssessImmunizeLabel is not Enabled");
}
return AssessImmunizeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AssessImmunizeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "AssessImmunizeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AssessImmunizeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AssessImmunizeLabel).perform();
AssessImmunizeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecordConsentButton(Properties properties){
RecordConsentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecordConsentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RecordConsentButton).click(RecordConsentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecordConsentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RecordConsentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RecordConsentButton(String attributeName, String expectedValue){
if(RecordConsentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RecordConsentButton(WebDriver driver, Properties properties){
if (getElement_RecordConsentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "RecordConsentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RecordConsentButton(driver, properties)==null) return null;
}
RecordConsentButton.isDisplayed();
return RecordConsentButton;
}

public WebElement verifyEnabled_RecordConsentButton(Properties properties) throws Exception {
try{
RecordConsentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RecordConsentButton.isEnabled()) {
throw new Exception("RecordConsentButton is not Enabled");
}
return RecordConsentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RecordConsentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "RecordConsentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RecordConsentLabel(Properties properties){
RecordConsentLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecordConsentLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RecordConsentLabel).click(RecordConsentLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecordConsentLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RecordConsentLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RecordConsentLabel(){
return RecordConsentLabel.getText();
}

public void assertText_RecordConsentLabel(String expectedValue){
Assert.assertEquals(expectedValue, RecordConsentLabel.getText());
}

public boolean verifyText_RecordConsentLabel(String expectedValue){
if(RecordConsentLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RecordConsentLabel(String attributeName, String expectedValue){
if(RecordConsentLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RecordConsentLabel(WebDriver driver, Properties properties){
if (getElement_RecordConsentLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "RecordConsentLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RecordConsentLabel(driver, properties)==null) return null;
}
RecordConsentLabel.isDisplayed();
return RecordConsentLabel;
}

public WebElement verifyEnabled_RecordConsentLabel(Properties properties) throws Exception {
try{
RecordConsentLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RecordConsentLabel.isEnabled()) {
throw new Exception("RecordConsentLabel is not Enabled");
}
return RecordConsentLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RecordConsentLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "RecordConsentLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RecordConsentLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RecordConsentLabel).perform();
RecordConsentLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SelectAgentForConsentCheckBox(String attributeName, String expectedValue){
if(SelectAgentForConsentCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectAgentForConsentCheckBox(WebDriver driver, Properties properties){
if (getElement_SelectAgentForConsentCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "SelectAgentForConsentCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectAgentForConsentCheckBox(driver, properties)==null) return null;
}
SelectAgentForConsentCheckBox.isDisplayed();
return SelectAgentForConsentCheckBox;
}

public WebElement verifyEnabled_SelectAgentForConsentCheckBox(Properties properties) throws Exception {
try{
SelectAgentForConsentCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectAgentForConsentCheckBox.isEnabled()) {
throw new Exception("SelectAgentForConsentCheckBox is not Enabled");
}
return SelectAgentForConsentCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectAgentForConsentCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "SelectAgentForConsentCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectAgentForConsentCheckBox(Properties properties){
if(!SelectAgentForConsentCheckBox.isSelected()){
SelectAgentForConsentCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_SelectAgentForConsentCheckBox(Properties properties){
if(SelectAgentForConsentCheckBox.isSelected()){
SelectAgentForConsentCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectAgentForConsentCheckBox(){
return SelectAgentForConsentCheckBox.isSelected();
}

public void click_SaveConsentButton(Properties properties){
SaveConsentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveConsentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveConsentButton).click(SaveConsentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveConsentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveConsentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveConsentButton(String attributeName, String expectedValue){
if(SaveConsentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveConsentButton(WebDriver driver, Properties properties){
if (getElement_SaveConsentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "SaveConsentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveConsentButton(driver, properties)==null) return null;
}
SaveConsentButton.isDisplayed();
return SaveConsentButton;
}

public WebElement verifyEnabled_SaveConsentButton(Properties properties) throws Exception {
try{
SaveConsentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveConsentButton.isEnabled()) {
throw new Exception("SaveConsentButton is not Enabled");
}
return SaveConsentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveConsentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "SaveConsentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ConsentSavedLabel(Properties properties){
ConsentSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConsentSavedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConsentSavedLabel).click(ConsentSavedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConsentSavedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ConsentSavedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ConsentSavedLabel(){
return ConsentSavedLabel.getText();
}

public void assertText_ConsentSavedLabel(String expectedValue){
Assert.assertEquals(expectedValue, ConsentSavedLabel.getText());
}

public boolean verifyText_ConsentSavedLabel(String expectedValue){
if(ConsentSavedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ConsentSavedLabel(String attributeName, String expectedValue){
if(ConsentSavedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConsentSavedLabel(WebDriver driver, Properties properties){
if (getElement_ConsentSavedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "ConsentSavedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ConsentSavedLabel(driver, properties)==null) return null;
}
ConsentSavedLabel.isDisplayed();
return ConsentSavedLabel;
}

public WebElement verifyEnabled_ConsentSavedLabel(Properties properties) throws Exception {
try{
ConsentSavedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ConsentSavedLabel.isEnabled()) {
throw new Exception("ConsentSavedLabel is not Enabled");
}
return ConsentSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConsentSavedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "ConsentSavedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ConsentSavedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConsentSavedLabel).perform();
ConsentSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecordImmsButton(Properties properties){
RecordImmsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecordImmsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RecordImmsButton).click(RecordImmsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecordImmsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RecordImmsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RecordImmsButton(String attributeName, String expectedValue){
if(RecordImmsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RecordImmsButton(WebDriver driver, Properties properties){
if (getElement_RecordImmsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "RecordImmsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RecordImmsButton(driver, properties)==null) return null;
}
RecordImmsButton.isDisplayed();
return RecordImmsButton;
}

public WebElement verifyEnabled_RecordImmsButton(Properties properties) throws Exception {
try{
RecordImmsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RecordImmsButton.isEnabled()) {
throw new Exception("RecordImmsButton is not Enabled");
}
return RecordImmsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RecordImmsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "RecordImmsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RecordImmsLabel(Properties properties){
RecordImmsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecordImmsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RecordImmsLabel).click(RecordImmsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecordImmsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RecordImmsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RecordImmsLabel(){
return RecordImmsLabel.getText();
}

public void assertText_RecordImmsLabel(String expectedValue){
Assert.assertEquals(expectedValue, RecordImmsLabel.getText());
}

public boolean verifyText_RecordImmsLabel(String expectedValue){
if(RecordImmsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RecordImmsLabel(String attributeName, String expectedValue){
if(RecordImmsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RecordImmsLabel(WebDriver driver, Properties properties){
if (getElement_RecordImmsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "RecordImmsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RecordImmsLabel(driver, properties)==null) return null;
}
RecordImmsLabel.isDisplayed();
return RecordImmsLabel;
}

public WebElement verifyEnabled_RecordImmsLabel(Properties properties) throws Exception {
try{
RecordImmsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RecordImmsLabel.isEnabled()) {
throw new Exception("RecordImmsLabel is not Enabled");
}
return RecordImmsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RecordImmsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "RecordImmsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RecordImmsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RecordImmsLabel).perform();
RecordImmsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SelectAgentForImmCheckBox(String attributeName, String expectedValue){
if(SelectAgentForImmCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectAgentForImmCheckBox(WebDriver driver, Properties properties){
if (getElement_SelectAgentForImmCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "SelectAgentForImmCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectAgentForImmCheckBox(driver, properties)==null) return null;
}
SelectAgentForImmCheckBox.isDisplayed();
return SelectAgentForImmCheckBox;
}

public WebElement verifyEnabled_SelectAgentForImmCheckBox(Properties properties) throws Exception {
try{
SelectAgentForImmCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectAgentForImmCheckBox.isEnabled()) {
throw new Exception("SelectAgentForImmCheckBox is not Enabled");
}
return SelectAgentForImmCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectAgentForImmCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "SelectAgentForImmCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectAgentForImmCheckBox(Properties properties){
if(!SelectAgentForImmCheckBox.isSelected()){
SelectAgentForImmCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_SelectAgentForImmCheckBox(Properties properties){
if(SelectAgentForImmCheckBox.isSelected()){
SelectAgentForImmCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectAgentForImmCheckBox(){
return SelectAgentForImmCheckBox.isSelected();
}

public void click_SiteButton(Properties properties){
SiteButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SiteButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SiteButton).click(SiteButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SiteButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SiteButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SiteButton(String attributeName, String expectedValue){
if(SiteButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SiteButton(WebDriver driver, Properties properties){
if (getElement_SiteButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "SiteButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SiteButton(driver, properties)==null) return null;
}
SiteButton.isDisplayed();
return SiteButton;
}

public WebElement verifyEnabled_SiteButton(Properties properties) throws Exception {
try{
SiteButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SiteButton.isEnabled()) {
throw new Exception("SiteButton is not Enabled");
}
return SiteButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SiteButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "SiteButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SiteLabel(Properties properties){
SiteLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SiteLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SiteLabel).click(SiteLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SiteLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SiteLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SiteLabel(){
return SiteLabel.getText();
}

public void assertText_SiteLabel(String expectedValue){
Assert.assertEquals(expectedValue, SiteLabel.getText());
}

public boolean verifyText_SiteLabel(String expectedValue){
if(SiteLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SiteLabel(String attributeName, String expectedValue){
if(SiteLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SiteLabel(WebDriver driver, Properties properties){
if (getElement_SiteLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "SiteLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SiteLabel(driver, properties)==null) return null;
}
SiteLabel.isDisplayed();
return SiteLabel;
}

public WebElement verifyEnabled_SiteLabel(Properties properties) throws Exception {
try{
SiteLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SiteLabel.isEnabled()) {
throw new Exception("SiteLabel is not Enabled");
}
return SiteLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SiteLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "SiteLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SiteLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SiteLabel).perform();
SiteLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveImmsButton(Properties properties){
SaveImmsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveImmsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveImmsButton).click(SaveImmsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveImmsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveImmsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveImmsButton(String attributeName, String expectedValue){
if(SaveImmsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveImmsButton(WebDriver driver, Properties properties){
if (getElement_SaveImmsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "SaveImmsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveImmsButton(driver, properties)==null) return null;
}
SaveImmsButton.isDisplayed();
return SaveImmsButton;
}

public WebElement verifyEnabled_SaveImmsButton(Properties properties) throws Exception {
try{
SaveImmsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveImmsButton.isEnabled()) {
throw new Exception("SaveImmsButton is not Enabled");
}
return SaveImmsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveImmsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "SaveImmsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ConfirmationLabel(Properties properties){
ConfirmationLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmationLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConfirmationLabel).click(ConfirmationLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmationLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ConfirmationLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ConfirmationLabel(){
return ConfirmationLabel.getText();
}

public void assertText_ConfirmationLabel(String expectedValue){
Assert.assertEquals(expectedValue, ConfirmationLabel.getText());
}

public boolean verifyText_ConfirmationLabel(String expectedValue){
if(ConfirmationLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ConfirmationLabel(String attributeName, String expectedValue){
if(ConfirmationLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConfirmationLabel(WebDriver driver, Properties properties){
if (getElement_ConfirmationLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "ConfirmationLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ConfirmationLabel(driver, properties)==null) return null;
}
ConfirmationLabel.isDisplayed();
return ConfirmationLabel;
}

public WebElement verifyEnabled_ConfirmationLabel(Properties properties) throws Exception {
try{
ConfirmationLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ConfirmationLabel.isEnabled()) {
throw new Exception("ConfirmationLabel is not Enabled");
}
return ConfirmationLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConfirmationLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "ConfirmationLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ConfirmationLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConfirmationLabel).perform();
ConfirmationLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmButton(Properties properties){
ConfirmButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConfirmButton).click(ConfirmButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ConfirmButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ConfirmButton(String attributeName, String expectedValue){
if(ConfirmButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConfirmButton(WebDriver driver, Properties properties){
if (getElement_ConfirmButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "ConfirmButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ConfirmButton(driver, properties)==null) return null;
}
ConfirmButton.isDisplayed();
return ConfirmButton;
}

public WebElement verifyEnabled_ConfirmButton(Properties properties) throws Exception {
try{
ConfirmButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ConfirmButton.isEnabled()) {
throw new Exception("ConfirmButton is not Enabled");
}
return ConfirmButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConfirmButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "ConfirmButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ImmsSavedLabel(Properties properties){
ImmsSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmsSavedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmsSavedLabel).click(ImmsSavedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmsSavedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmsSavedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmsSavedLabel(){
return ImmsSavedLabel.getText();
}

public void assertText_ImmsSavedLabel(String expectedValue){
Assert.assertEquals(expectedValue, ImmsSavedLabel.getText());
}

public boolean verifyText_ImmsSavedLabel(String expectedValue){
if(ImmsSavedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmsSavedLabel(String attributeName, String expectedValue){
if(ImmsSavedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmsSavedLabel(WebDriver driver, Properties properties){
if (getElement_ImmsSavedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "ImmsSavedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmsSavedLabel(driver, properties)==null) return null;
}
ImmsSavedLabel.isDisplayed();
return ImmsSavedLabel;
}

public WebElement verifyEnabled_ImmsSavedLabel(Properties properties) throws Exception {
try{
ImmsSavedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmsSavedLabel.isEnabled()) {
throw new Exception("ImmsSavedLabel is not Enabled");
}
return ImmsSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmsSavedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "ImmsSavedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmsSavedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmsSavedLabel).perform();
ImmsSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnButton(Properties properties){
ReturnButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnButton).click(ReturnButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReturnButton(String attributeName, String expectedValue){
if(ReturnButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnButton(WebDriver driver, Properties properties){
if (getElement_ReturnButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "ReturnButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReturnButton(driver, properties)==null) return null;
}
ReturnButton.isDisplayed();
return ReturnButton;
}

public WebElement verifyEnabled_ReturnButton(Properties properties) throws Exception {
try{
ReturnButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReturnButton.isEnabled()) {
throw new Exception("ReturnButton is not Enabled");
}
return ReturnButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "ReturnButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CohortIDLabel(Properties properties){
CohortIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CohortIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CohortIDLabel).click(CohortIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CohortIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CohortIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CohortIDLabel(){
return CohortIDLabel.getText();
}

public void assertText_CohortIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, CohortIDLabel.getText());
}

public boolean verifyText_CohortIDLabel(String expectedValue){
if(CohortIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CohortIDLabel(String attributeName, String expectedValue){
if(CohortIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CohortIDLabel(WebDriver driver, Properties properties){
if (getElement_CohortIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "CohortIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CohortIDLabel(driver, properties)==null) return null;
}
CohortIDLabel.isDisplayed();
return CohortIDLabel;
}

public WebElement verifyEnabled_CohortIDLabel(Properties properties) throws Exception {
try{
CohortIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CohortIDLabel.isEnabled()) {
throw new Exception("CohortIDLabel is not Enabled");
}
return CohortIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CohortIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "CohortIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CohortIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CohortIDLabel).perform();
CohortIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CloseRecordImmButton(Properties properties){
CloseRecordImmButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CloseRecordImmButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CloseRecordImmButton).click(CloseRecordImmButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CloseRecordImmButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CloseRecordImmButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CloseRecordImmButton(String attributeName, String expectedValue){
if(CloseRecordImmButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CloseRecordImmButton(WebDriver driver, Properties properties){
if (getElement_CloseRecordImmButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "CloseRecordImmButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CloseRecordImmButton(driver, properties)==null) return null;
}
CloseRecordImmButton.isDisplayed();
return CloseRecordImmButton;
}

public WebElement verifyEnabled_CloseRecordImmButton(Properties properties) throws Exception {
try{
CloseRecordImmButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CloseRecordImmButton.isEnabled()) {
throw new Exception("CloseRecordImmButton is not Enabled");
}
return CloseRecordImmButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CloseRecordImmButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "CloseRecordImmButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CloseRecordConsentButton(Properties properties){
CloseRecordConsentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CloseRecordConsentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CloseRecordConsentButton).click(CloseRecordConsentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CloseRecordConsentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CloseRecordConsentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CloseRecordConsentButton(String attributeName, String expectedValue){
if(CloseRecordConsentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CloseRecordConsentButton(WebDriver driver, Properties properties){
if (getElement_CloseRecordConsentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_MassImms.PAGE, "CloseRecordConsentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CloseRecordConsentButton(driver, properties)==null) return null;
}
CloseRecordConsentButton.isDisplayed();
return CloseRecordConsentButton;
}

public WebElement verifyEnabled_CloseRecordConsentButton(Properties properties) throws Exception {
try{
CloseRecordConsentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CloseRecordConsentButton.isEnabled()) {
throw new Exception("CloseRecordConsentButton is not Enabled");
}
return CloseRecordConsentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CloseRecordConsentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_MassImms.PAGE, "CloseRecordConsentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "IMM_MassImms [MassImmsLabel]";
if (verifyPresent_MassImmsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [EventIDTextBox]";
if (verifyPresent_EventIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SearchEventButton]";
if (verifyPresent_SearchEventButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SelectEventRadioButton]";
if (verifyPresent_SelectEventRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [CreateButton]";
if (verifyPresent_CreateButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [CreateLabel]";
if (verifyPresent_CreateLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [EventTitleTextBox]";
if (verifyPresent_EventTitleTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [AddDateButton]";
if (verifyPresent_AddDateButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [AddDateLabel]";
if (verifyPresent_AddDateLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [EventDateTextBox]";
if (verifyPresent_EventDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [ApplyDateButton]";
if (verifyPresent_ApplyDateButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SelectDateRadioButton]";
if (verifyPresent_SelectDateRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [CalendarButton]";
if (verifyPresent_CalendarButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [DateWidgetWebElement]";
if (verifyPresent_DateWidgetWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [EventTypeButton]";
if (verifyPresent_EventTypeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [EventTypeLabel]";
if (verifyPresent_EventTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [AddAgentButton]";
if (verifyPresent_AddAgentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [AddAgentLabel]";
if (verifyPresent_AddAgentLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [AgentButton]";
if (verifyPresent_AgentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [AgentLabel]";
if (verifyPresent_AgentLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [RouteButton]";
if (verifyPresent_RouteButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [RouteLabel]";
if (verifyPresent_RouteLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [LotNumberButton]";
if (verifyPresent_LotNumberButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [LotNumberLabel]";
if (verifyPresent_LotNumberLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [ReasonButton]";
if (verifyPresent_ReasonButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [ReasonLabel]";
if (verifyPresent_ReasonLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [ApplyAgentButton]";
if (verifyPresent_ApplyAgentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SelectAgentRadioButton]";
if (verifyPresent_SelectAgentRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [AddProviderButton]";
if (verifyPresent_AddProviderButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [AddProviderLabel]";
if (verifyPresent_AddProviderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [ProviderTextBox]";
if (verifyPresent_ProviderTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [ProviderLabel]";
if (verifyPresent_ProviderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [ApplyProviderButton]";
if (verifyPresent_ApplyProviderButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SelectProviderRadioButton]";
if (verifyPresent_SelectProviderRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [EventSavedLabel]";
if (verifyPresent_EventSavedLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SearchClientButton]";
if (verifyPresent_SearchClientButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [LastNameTextBox]";
if (verifyPresent_LastNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [FirstNameTextBox]";
if (verifyPresent_FirstNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [DOBRadioButton]";
if (verifyPresent_DOBRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [DOBTextBox]";
if (verifyPresent_DOBTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [TotalLabel]";
if (verifyPresent_TotalLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SelectClientCheckBox]";
if (verifyPresent_SelectClientCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SelectReturnButton]";
if (verifyPresent_SelectReturnButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [EventUpdatedLabel]";
if (verifyPresent_EventUpdatedLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [EventIDLabel]";
if (verifyPresent_EventIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [WorkSheetButton]";
if (verifyPresent_WorkSheetButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [WorkSheetLabel]";
if (verifyPresent_WorkSheetLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SelectClientWorksheetCheckBox]";
if (verifyPresent_SelectClientWorksheetCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [AssessImmunizeButton]";
if (verifyPresent_AssessImmunizeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [AssessImmunizeLabel]";
if (verifyPresent_AssessImmunizeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [RecordConsentButton]";
if (verifyPresent_RecordConsentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [RecordConsentLabel]";
if (verifyPresent_RecordConsentLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SelectAgentForConsentCheckBox]";
if (verifyPresent_SelectAgentForConsentCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SaveConsentButton]";
if (verifyPresent_SaveConsentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [ConsentSavedLabel]";
if (verifyPresent_ConsentSavedLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [RecordImmsButton]";
if (verifyPresent_RecordImmsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [RecordImmsLabel]";
if (verifyPresent_RecordImmsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SelectAgentForImmCheckBox]";
if (verifyPresent_SelectAgentForImmCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SiteButton]";
if (verifyPresent_SiteButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SiteLabel]";
if (verifyPresent_SiteLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SaveImmsButton]";
if (verifyPresent_SaveImmsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [ConfirmationLabel]";
if (verifyPresent_ConfirmationLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [ConfirmButton]";
if (verifyPresent_ConfirmButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [ImmsSavedLabel]";
if (verifyPresent_ImmsSavedLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [ReturnButton]";
if (verifyPresent_ReturnButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [CohortIDLabel]";
if (verifyPresent_CohortIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [CloseRecordImmButton]";
if (verifyPresent_CloseRecordImmButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [CloseRecordConsentButton]";
if (verifyPresent_CloseRecordConsentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
