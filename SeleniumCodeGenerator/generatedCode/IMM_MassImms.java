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

public void click_MassImmsLabel(){
MassImmsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MassImmsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MassImmsLabel).click(MassImmsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MassImmsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MassImmsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_MassImmsLabel(){
if (getElement_MassImmsLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "MassImmsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_MassImmsLabel()==null) return null;
}
MassImmsLabel.isDisplayed();
return MassImmsLabel;
}

public WebElement verifyEnabled_MassImmsLabel() throws Exception {
try{
MassImmsLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!MassImmsLabel.isEnabled()) {
throw new Exception("MassImmsLabel is not Enabled");
}
return MassImmsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MassImmsLabel(){
try{
return waitForObject(this.PAGE, "MassImmsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MassImmsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MassImmsLabel).perform();
MassImmsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_EventIDTextBox(String expectedValue, long millis) throws Exception {
EventIDTextBox.clear();
if(expectedValue.trim().length()>0){
EventIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EventIDTextBox(){
EventIDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EventIDTextBox(){
EventIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_EventIDTextBox(){
if (getElement_EventIDTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "EventIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_EventIDTextBox()==null) return null;
}
EventIDTextBox.isDisplayed();
return EventIDTextBox;
}

public WebElement verifyEnabled_EventIDTextBox() throws Exception {
try{
EventIDTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!EventIDTextBox.isEnabled()) {
throw new Exception("EventIDTextBox is not Enabled");
}
return EventIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventIDTextBox(){
try{
return waitForObject(this.PAGE, "EventIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EventIDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EventIDTextBox).perform();
EventIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchEventButton(){
SearchEventButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchEventButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchEventButton).click(SearchEventButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchEventButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchEventButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchEventButton(String attributeName, String expectedValue){
if(SearchEventButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchEventButton(){
if (getElement_SearchEventButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SearchEventButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SearchEventButton()==null) return null;
}
SearchEventButton.isDisplayed();
return SearchEventButton;
}

public WebElement verifyEnabled_SearchEventButton() throws Exception {
try{
SearchEventButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SearchEventButton.isEnabled()) {
throw new Exception("SearchEventButton is not Enabled");
}
return SearchEventButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchEventButton(){
try{
return waitForObject(this.PAGE, "SearchEventButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateButton(){
CreateButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CreateButton).click(CreateButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateButton(String attributeName, String expectedValue){
if(CreateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateButton(){
if (getElement_CreateButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CreateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CreateButton()==null) return null;
}
CreateButton.isDisplayed();
return CreateButton;
}

public WebElement verifyEnabled_CreateButton() throws Exception {
try{
CreateButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CreateButton.isEnabled()) {
throw new Exception("CreateButton is not Enabled");
}
return CreateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateButton(){
try{
return waitForObject(this.PAGE, "CreateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateLabel(){
CreateLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CreateLabel).click(CreateLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_CreateLabel(){
if (getElement_CreateLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CreateLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CreateLabel()==null) return null;
}
CreateLabel.isDisplayed();
return CreateLabel;
}

public WebElement verifyEnabled_CreateLabel() throws Exception {
try{
CreateLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CreateLabel.isEnabled()) {
throw new Exception("CreateLabel is not Enabled");
}
return CreateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateLabel(){
try{
return waitForObject(this.PAGE, "CreateLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CreateLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CreateLabel).perform();
CreateLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_EventTitleTextBox(String expectedValue, long millis) throws Exception {
EventTitleTextBox.clear();
if(expectedValue.trim().length()>0){
EventTitleTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EventTitleTextBox(){
EventTitleTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EventTitleTextBox(){
EventTitleTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_EventTitleTextBox(){
if (getElement_EventTitleTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "EventTitleTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_EventTitleTextBox()==null) return null;
}
EventTitleTextBox.isDisplayed();
return EventTitleTextBox;
}

public WebElement verifyEnabled_EventTitleTextBox() throws Exception {
try{
EventTitleTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!EventTitleTextBox.isEnabled()) {
throw new Exception("EventTitleTextBox is not Enabled");
}
return EventTitleTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventTitleTextBox(){
try{
return waitForObject(this.PAGE, "EventTitleTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EventTitleTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EventTitleTextBox).perform();
EventTitleTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddDateButton(){
AddDateButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddDateButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddDateButton).click(AddDateButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddDateButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddDateButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddDateButton(String attributeName, String expectedValue){
if(AddDateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddDateButton(){
if (getElement_AddDateButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AddDateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AddDateButton()==null) return null;
}
AddDateButton.isDisplayed();
return AddDateButton;
}

public WebElement verifyEnabled_AddDateButton() throws Exception {
try{
AddDateButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AddDateButton.isEnabled()) {
throw new Exception("AddDateButton is not Enabled");
}
return AddDateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddDateButton(){
try{
return waitForObject(this.PAGE, "AddDateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddDateLabel(){
AddDateLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddDateLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddDateLabel).click(AddDateLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddDateLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddDateLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_AddDateLabel(){
if (getElement_AddDateLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AddDateLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AddDateLabel()==null) return null;
}
AddDateLabel.isDisplayed();
return AddDateLabel;
}

public WebElement verifyEnabled_AddDateLabel() throws Exception {
try{
AddDateLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AddDateLabel.isEnabled()) {
throw new Exception("AddDateLabel is not Enabled");
}
return AddDateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddDateLabel(){
try{
return waitForObject(this.PAGE, "AddDateLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddDateLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddDateLabel).perform();
AddDateLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_EventDateTextBox(String expectedValue, long millis) throws Exception {
EventDateTextBox.clear();
if(expectedValue.trim().length()>0){
EventDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EventDateTextBox(){
EventDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EventDateTextBox(){
EventDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_EventDateTextBox(){
if (getElement_EventDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "EventDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_EventDateTextBox()==null) return null;
}
EventDateTextBox.isDisplayed();
return EventDateTextBox;
}

public WebElement verifyEnabled_EventDateTextBox() throws Exception {
try{
EventDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!EventDateTextBox.isEnabled()) {
throw new Exception("EventDateTextBox is not Enabled");
}
return EventDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventDateTextBox(){
try{
return waitForObject(this.PAGE, "EventDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EventDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EventDateTextBox).perform();
EventDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyDateButton(){
ApplyDateButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyDateButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ApplyDateButton).click(ApplyDateButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyDateButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApplyDateButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApplyDateButton(String attributeName, String expectedValue){
if(ApplyDateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApplyDateButton(){
if (getElement_ApplyDateButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ApplyDateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ApplyDateButton()==null) return null;
}
ApplyDateButton.isDisplayed();
return ApplyDateButton;
}

public WebElement verifyEnabled_ApplyDateButton() throws Exception {
try{
ApplyDateButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ApplyDateButton.isEnabled()) {
throw new Exception("ApplyDateButton is not Enabled");
}
return ApplyDateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ApplyDateButton(){
try{
return waitForObject(this.PAGE, "ApplyDateButton");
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

public WebElement verifyPresent_SelectDateRadioButton(){
if (getElement_SelectDateRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SelectDateRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SelectDateRadioButton()==null) return null;
}
SelectDateRadioButton.isDisplayed();
return SelectDateRadioButton;
}

public WebElement verifyEnabled_SelectDateRadioButton() throws Exception {
try{
SelectDateRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SelectDateRadioButton.isEnabled()) {
throw new Exception("SelectDateRadioButton is not Enabled");
}
return SelectDateRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectDateRadioButton(){
try{
return waitForObject(this.PAGE, "SelectDateRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectDateRadioButton(){
if(!SelectDateRadioButton.isSelected()){
SelectDateRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectDateRadioButton(){
return SelectDateRadioButton.isSelected();
}

public void click_CalendarButton(){
CalendarButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CalendarButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CalendarButton).click(CalendarButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CalendarButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CalendarButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CalendarButton(String attributeName, String expectedValue){
if(CalendarButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CalendarButton(){
if (getElement_CalendarButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CalendarButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CalendarButton()==null) return null;
}
CalendarButton.isDisplayed();
return CalendarButton;
}

public WebElement verifyEnabled_CalendarButton() throws Exception {
try{
CalendarButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CalendarButton.isEnabled()) {
throw new Exception("CalendarButton is not Enabled");
}
return CalendarButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CalendarButton(){
try{
return waitForObject(this.PAGE, "CalendarButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DateWidgetWebElement(){
DateWidgetWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_DateWidgetWebElement(){
if (getElement_DateWidgetWebElement() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "DateWidgetWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_DateWidgetWebElement()==null) return null;
}
DateWidgetWebElement.isDisplayed();
return DateWidgetWebElement;
}

public WebElement verifyEnabled_DateWidgetWebElement() throws Exception {
try{
DateWidgetWebElement.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!DateWidgetWebElement.isEnabled()) {
throw new Exception("DateWidgetWebElement is not Enabled");
}
return DateWidgetWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateWidgetWebElement(){
try{
return waitForObject(this.PAGE, "DateWidgetWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_EventTypeButton(){
EventTypeButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EventTypeButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EventTypeButton).click(EventTypeButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EventTypeButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EventTypeButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EventTypeButton(String attributeName, String expectedValue){
if(EventTypeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EventTypeButton(){
if (getElement_EventTypeButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "EventTypeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_EventTypeButton()==null) return null;
}
EventTypeButton.isDisplayed();
return EventTypeButton;
}

public WebElement verifyEnabled_EventTypeButton() throws Exception {
try{
EventTypeButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!EventTypeButton.isEnabled()) {
throw new Exception("EventTypeButton is not Enabled");
}
return EventTypeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventTypeButton(){
try{
return waitForObject(this.PAGE, "EventTypeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_EventTypeLabel(){
EventTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EventTypeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EventTypeLabel).click(EventTypeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EventTypeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EventTypeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_EventTypeLabel(){
if (getElement_EventTypeLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "EventTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_EventTypeLabel()==null) return null;
}
EventTypeLabel.isDisplayed();
return EventTypeLabel;
}

public WebElement verifyEnabled_EventTypeLabel() throws Exception {
try{
EventTypeLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!EventTypeLabel.isEnabled()) {
throw new Exception("EventTypeLabel is not Enabled");
}
return EventTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventTypeLabel(){
try{
return waitForObject(this.PAGE, "EventTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EventTypeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EventTypeLabel).perform();
EventTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddAgentButton(){
AddAgentButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddAgentButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddAgentButton).click(AddAgentButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddAgentButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddAgentButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddAgentButton(String attributeName, String expectedValue){
if(AddAgentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddAgentButton(){
if (getElement_AddAgentButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AddAgentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AddAgentButton()==null) return null;
}
AddAgentButton.isDisplayed();
return AddAgentButton;
}

public WebElement verifyEnabled_AddAgentButton() throws Exception {
try{
AddAgentButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AddAgentButton.isEnabled()) {
throw new Exception("AddAgentButton is not Enabled");
}
return AddAgentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddAgentButton(){
try{
return waitForObject(this.PAGE, "AddAgentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddAgentLabel(){
AddAgentLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddAgentLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddAgentLabel).click(AddAgentLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddAgentLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddAgentLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_AddAgentLabel(){
if (getElement_AddAgentLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AddAgentLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AddAgentLabel()==null) return null;
}
AddAgentLabel.isDisplayed();
return AddAgentLabel;
}

public WebElement verifyEnabled_AddAgentLabel() throws Exception {
try{
AddAgentLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AddAgentLabel.isEnabled()) {
throw new Exception("AddAgentLabel is not Enabled");
}
return AddAgentLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddAgentLabel(){
try{
return waitForObject(this.PAGE, "AddAgentLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddAgentLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddAgentLabel).perform();
AddAgentLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AgentButton(){
AgentButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AgentButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AgentButton).click(AgentButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AgentButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AgentButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AgentButton(String attributeName, String expectedValue){
if(AgentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AgentButton(){
if (getElement_AgentButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AgentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AgentButton()==null) return null;
}
AgentButton.isDisplayed();
return AgentButton;
}

public WebElement verifyEnabled_AgentButton() throws Exception {
try{
AgentButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AgentButton.isEnabled()) {
throw new Exception("AgentButton is not Enabled");
}
return AgentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AgentButton(){
try{
return waitForObject(this.PAGE, "AgentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AgentLabel(){
AgentLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AgentLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AgentLabel).click(AgentLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AgentLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AgentLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_AgentLabel(){
if (getElement_AgentLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AgentLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AgentLabel()==null) return null;
}
AgentLabel.isDisplayed();
return AgentLabel;
}

public WebElement verifyEnabled_AgentLabel() throws Exception {
try{
AgentLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AgentLabel.isEnabled()) {
throw new Exception("AgentLabel is not Enabled");
}
return AgentLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AgentLabel(){
try{
return waitForObject(this.PAGE, "AgentLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AgentLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AgentLabel).perform();
AgentLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RouteButton(){
RouteButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RouteButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RouteButton).click(RouteButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RouteButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RouteButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RouteButton(String attributeName, String expectedValue){
if(RouteButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RouteButton(){
if (getElement_RouteButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RouteButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RouteButton()==null) return null;
}
RouteButton.isDisplayed();
return RouteButton;
}

public WebElement verifyEnabled_RouteButton() throws Exception {
try{
RouteButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RouteButton.isEnabled()) {
throw new Exception("RouteButton is not Enabled");
}
return RouteButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RouteButton(){
try{
return waitForObject(this.PAGE, "RouteButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RouteLabel(){
RouteLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RouteLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RouteLabel).click(RouteLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RouteLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RouteLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RouteLabel(){
if (getElement_RouteLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RouteLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RouteLabel()==null) return null;
}
RouteLabel.isDisplayed();
return RouteLabel;
}

public WebElement verifyEnabled_RouteLabel() throws Exception {
try{
RouteLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RouteLabel.isEnabled()) {
throw new Exception("RouteLabel is not Enabled");
}
return RouteLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RouteLabel(){
try{
return waitForObject(this.PAGE, "RouteLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RouteLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RouteLabel).perform();
RouteLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberButton(){
LotNumberButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LotNumberButton).click(LotNumberButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LotNumberButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LotNumberButton(String attributeName, String expectedValue){
if(LotNumberButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotNumberButton(){
if (getElement_LotNumberButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "LotNumberButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_LotNumberButton()==null) return null;
}
LotNumberButton.isDisplayed();
return LotNumberButton;
}

public WebElement verifyEnabled_LotNumberButton() throws Exception {
try{
LotNumberButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!LotNumberButton.isEnabled()) {
throw new Exception("LotNumberButton is not Enabled");
}
return LotNumberButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LotNumberButton(){
try{
return waitForObject(this.PAGE, "LotNumberButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_LotNumberLabel(){
LotNumberLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LotNumberLabel).click(LotNumberLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LotNumberLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_LotNumberLabel(){
if (getElement_LotNumberLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "LotNumberLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_LotNumberLabel()==null) return null;
}
LotNumberLabel.isDisplayed();
return LotNumberLabel;
}

public WebElement verifyEnabled_LotNumberLabel() throws Exception {
try{
LotNumberLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!LotNumberLabel.isEnabled()) {
throw new Exception("LotNumberLabel is not Enabled");
}
return LotNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LotNumberLabel(){
try{
return waitForObject(this.PAGE, "LotNumberLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LotNumberLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LotNumberLabel).perform();
LotNumberLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReasonButton(){
ReasonButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReasonButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReasonButton).click(ReasonButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReasonButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReasonButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReasonButton(String attributeName, String expectedValue){
if(ReasonButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReasonButton(){
if (getElement_ReasonButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReasonButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReasonButton()==null) return null;
}
ReasonButton.isDisplayed();
return ReasonButton;
}

public WebElement verifyEnabled_ReasonButton() throws Exception {
try{
ReasonButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReasonButton.isEnabled()) {
throw new Exception("ReasonButton is not Enabled");
}
return ReasonButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReasonButton(){
try{
return waitForObject(this.PAGE, "ReasonButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReasonLabel(){
ReasonLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReasonLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReasonLabel).click(ReasonLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReasonLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReasonLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ReasonLabel(){
if (getElement_ReasonLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReasonLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReasonLabel()==null) return null;
}
ReasonLabel.isDisplayed();
return ReasonLabel;
}

public WebElement verifyEnabled_ReasonLabel() throws Exception {
try{
ReasonLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReasonLabel.isEnabled()) {
throw new Exception("ReasonLabel is not Enabled");
}
return ReasonLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReasonLabel(){
try{
return waitForObject(this.PAGE, "ReasonLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReasonLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReasonLabel).perform();
ReasonLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyAgentButton(){
ApplyAgentButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyAgentButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ApplyAgentButton).click(ApplyAgentButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyAgentButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApplyAgentButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApplyAgentButton(String attributeName, String expectedValue){
if(ApplyAgentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApplyAgentButton(){
if (getElement_ApplyAgentButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ApplyAgentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ApplyAgentButton()==null) return null;
}
ApplyAgentButton.isDisplayed();
return ApplyAgentButton;
}

public WebElement verifyEnabled_ApplyAgentButton() throws Exception {
try{
ApplyAgentButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ApplyAgentButton.isEnabled()) {
throw new Exception("ApplyAgentButton is not Enabled");
}
return ApplyAgentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ApplyAgentButton(){
try{
return waitForObject(this.PAGE, "ApplyAgentButton");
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

public WebElement verifyPresent_SelectAgentRadioButton(){
if (getElement_SelectAgentRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SelectAgentRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SelectAgentRadioButton()==null) return null;
}
SelectAgentRadioButton.isDisplayed();
return SelectAgentRadioButton;
}

public WebElement verifyEnabled_SelectAgentRadioButton() throws Exception {
try{
SelectAgentRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SelectAgentRadioButton.isEnabled()) {
throw new Exception("SelectAgentRadioButton is not Enabled");
}
return SelectAgentRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectAgentRadioButton(){
try{
return waitForObject(this.PAGE, "SelectAgentRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectAgentRadioButton(){
if(!SelectAgentRadioButton.isSelected()){
SelectAgentRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectAgentRadioButton(){
return SelectAgentRadioButton.isSelected();
}

public void click_AddProviderButton(){
AddProviderButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddProviderButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddProviderButton).click(AddProviderButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddProviderButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddProviderButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddProviderButton(String attributeName, String expectedValue){
if(AddProviderButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddProviderButton(){
if (getElement_AddProviderButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AddProviderButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AddProviderButton()==null) return null;
}
AddProviderButton.isDisplayed();
return AddProviderButton;
}

public WebElement verifyEnabled_AddProviderButton() throws Exception {
try{
AddProviderButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AddProviderButton.isEnabled()) {
throw new Exception("AddProviderButton is not Enabled");
}
return AddProviderButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddProviderButton(){
try{
return waitForObject(this.PAGE, "AddProviderButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddProviderLabel(){
AddProviderLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddProviderLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddProviderLabel).click(AddProviderLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddProviderLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddProviderLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_AddProviderLabel(){
if (getElement_AddProviderLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AddProviderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AddProviderLabel()==null) return null;
}
AddProviderLabel.isDisplayed();
return AddProviderLabel;
}

public WebElement verifyEnabled_AddProviderLabel() throws Exception {
try{
AddProviderLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AddProviderLabel.isEnabled()) {
throw new Exception("AddProviderLabel is not Enabled");
}
return AddProviderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddProviderLabel(){
try{
return waitForObject(this.PAGE, "AddProviderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddProviderLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddProviderLabel).perform();
AddProviderLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ProviderTextBox(String expectedValue, long millis) throws Exception {
ProviderTextBox.clear();
if(expectedValue.trim().length()>0){
ProviderTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProviderTextBox(){
ProviderTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProviderTextBox(){
ProviderTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ProviderTextBox(){
if (getElement_ProviderTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ProviderTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ProviderTextBox()==null) return null;
}
ProviderTextBox.isDisplayed();
return ProviderTextBox;
}

public WebElement verifyEnabled_ProviderTextBox() throws Exception {
try{
ProviderTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ProviderTextBox.isEnabled()) {
throw new Exception("ProviderTextBox is not Enabled");
}
return ProviderTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProviderTextBox(){
try{
return waitForObject(this.PAGE, "ProviderTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProviderTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProviderTextBox).perform();
ProviderTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProviderLabel(){
ProviderLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProviderLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProviderLabel).click(ProviderLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProviderLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProviderLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ProviderLabel(){
if (getElement_ProviderLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ProviderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ProviderLabel()==null) return null;
}
ProviderLabel.isDisplayed();
return ProviderLabel;
}

public WebElement verifyEnabled_ProviderLabel() throws Exception {
try{
ProviderLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ProviderLabel.isEnabled()) {
throw new Exception("ProviderLabel is not Enabled");
}
return ProviderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProviderLabel(){
try{
return waitForObject(this.PAGE, "ProviderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProviderLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProviderLabel).perform();
ProviderLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyProviderButton(){
ApplyProviderButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyProviderButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ApplyProviderButton).click(ApplyProviderButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyProviderButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApplyProviderButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApplyProviderButton(String attributeName, String expectedValue){
if(ApplyProviderButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApplyProviderButton(){
if (getElement_ApplyProviderButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ApplyProviderButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ApplyProviderButton()==null) return null;
}
ApplyProviderButton.isDisplayed();
return ApplyProviderButton;
}

public WebElement verifyEnabled_ApplyProviderButton() throws Exception {
try{
ApplyProviderButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ApplyProviderButton.isEnabled()) {
throw new Exception("ApplyProviderButton is not Enabled");
}
return ApplyProviderButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ApplyProviderButton(){
try{
return waitForObject(this.PAGE, "ApplyProviderButton");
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

public WebElement verifyPresent_SelectProviderRadioButton(){
if (getElement_SelectProviderRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SelectProviderRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SelectProviderRadioButton()==null) return null;
}
SelectProviderRadioButton.isDisplayed();
return SelectProviderRadioButton;
}

public WebElement verifyEnabled_SelectProviderRadioButton() throws Exception {
try{
SelectProviderRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SelectProviderRadioButton.isEnabled()) {
throw new Exception("SelectProviderRadioButton is not Enabled");
}
return SelectProviderRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectProviderRadioButton(){
try{
return waitForObject(this.PAGE, "SelectProviderRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectProviderRadioButton(){
if(!SelectProviderRadioButton.isSelected()){
SelectProviderRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectProviderRadioButton(){
return SelectProviderRadioButton.isSelected();
}

public void click_SaveButton(){
SaveButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveButton).click(SaveButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveButton(String attributeName, String expectedValue){
if(SaveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveButton(){
if (getElement_SaveButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SaveButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SaveButton()==null) return null;
}
SaveButton.isDisplayed();
return SaveButton;
}

public WebElement verifyEnabled_SaveButton() throws Exception {
try{
SaveButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SaveButton.isEnabled()) {
throw new Exception("SaveButton is not Enabled");
}
return SaveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveButton(){
try{
return waitForObject(this.PAGE, "SaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_EventSavedLabel(){
EventSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EventSavedLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EventSavedLabel).click(EventSavedLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EventSavedLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EventSavedLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_EventSavedLabel(){
if (getElement_EventSavedLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "EventSavedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_EventSavedLabel()==null) return null;
}
EventSavedLabel.isDisplayed();
return EventSavedLabel;
}

public WebElement verifyEnabled_EventSavedLabel() throws Exception {
try{
EventSavedLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!EventSavedLabel.isEnabled()) {
throw new Exception("EventSavedLabel is not Enabled");
}
return EventSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventSavedLabel(){
try{
return waitForObject(this.PAGE, "EventSavedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EventSavedLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EventSavedLabel).perform();
EventSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchClientButton(){
SearchClientButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchClientButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchClientButton).click(SearchClientButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchClientButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchClientButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchClientButton(String attributeName, String expectedValue){
if(SearchClientButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchClientButton(){
if (getElement_SearchClientButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SearchClientButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SearchClientButton()==null) return null;
}
SearchClientButton.isDisplayed();
return SearchClientButton;
}

public WebElement verifyEnabled_SearchClientButton() throws Exception {
try{
SearchClientButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SearchClientButton.isEnabled()) {
throw new Exception("SearchClientButton is not Enabled");
}
return SearchClientButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchClientButton(){
try{
return waitForObject(this.PAGE, "SearchClientButton");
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

public  void clear_LastNameTextBox(){
LastNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastNameTextBox(){
LastNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_LastNameTextBox(){
if (getElement_LastNameTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "LastNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_LastNameTextBox()==null) return null;
}
LastNameTextBox.isDisplayed();
return LastNameTextBox;
}

public WebElement verifyEnabled_LastNameTextBox() throws Exception {
try{
LastNameTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!LastNameTextBox.isEnabled()) {
throw new Exception("LastNameTextBox is not Enabled");
}
return LastNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastNameTextBox(){
try{
return waitForObject(this.PAGE, "LastNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LastNameTextBox).perform();
LastNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_FirstNameTextBox(String expectedValue, long millis) throws Exception {
FirstNameTextBox.clear();
if(expectedValue.trim().length()>0){
FirstNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_FirstNameTextBox(){
FirstNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FirstNameTextBox(){
FirstNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_FirstNameTextBox(){
if (getElement_FirstNameTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "FirstNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_FirstNameTextBox()==null) return null;
}
FirstNameTextBox.isDisplayed();
return FirstNameTextBox;
}

public WebElement verifyEnabled_FirstNameTextBox() throws Exception {
try{
FirstNameTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!FirstNameTextBox.isEnabled()) {
throw new Exception("FirstNameTextBox is not Enabled");
}
return FirstNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstNameTextBox(){
try{
return waitForObject(this.PAGE, "FirstNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FirstNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FirstNameTextBox).perform();
FirstNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DOBRadioButton(String attributeName, String expectedValue){
if(DOBRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DOBRadioButton(){
if (getElement_DOBRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "DOBRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_DOBRadioButton()==null) return null;
}
DOBRadioButton.isDisplayed();
return DOBRadioButton;
}

public WebElement verifyEnabled_DOBRadioButton() throws Exception {
try{
DOBRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!DOBRadioButton.isEnabled()) {
throw new Exception("DOBRadioButton is not Enabled");
}
return DOBRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DOBRadioButton(){
try{
return waitForObject(this.PAGE, "DOBRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DOBRadioButton(){
if(!DOBRadioButton.isSelected()){
DOBRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public  void clear_DOBTextBox(){
DOBTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DOBTextBox(){
DOBTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_DOBTextBox(){
if (getElement_DOBTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "DOBTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_DOBTextBox()==null) return null;
}
DOBTextBox.isDisplayed();
return DOBTextBox;
}

public WebElement verifyEnabled_DOBTextBox() throws Exception {
try{
DOBTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!DOBTextBox.isEnabled()) {
throw new Exception("DOBTextBox is not Enabled");
}
return DOBTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DOBTextBox(){
try{
return waitForObject(this.PAGE, "DOBTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DOBTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DOBTextBox).perform();
DOBTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton(){
SearchButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchButton).click(SearchButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchButton(String attributeName, String expectedValue){
if(SearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchButton(){
if (getElement_SearchButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SearchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SearchButton()==null) return null;
}
SearchButton.isDisplayed();
return SearchButton;
}

public WebElement verifyEnabled_SearchButton() throws Exception {
try{
SearchButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SearchButton.isEnabled()) {
throw new Exception("SearchButton is not Enabled");
}
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchButton(){
try{
return waitForObject(this.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_TotalLabel(){
TotalLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_TotalLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(TotalLabel).click(TotalLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_TotalLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TotalLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_TotalLabel(){
if (getElement_TotalLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "TotalLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_TotalLabel()==null) return null;
}
TotalLabel.isDisplayed();
return TotalLabel;
}

public WebElement verifyEnabled_TotalLabel() throws Exception {
try{
TotalLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!TotalLabel.isEnabled()) {
throw new Exception("TotalLabel is not Enabled");
}
return TotalLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TotalLabel(){
try{
return waitForObject(this.PAGE, "TotalLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TotalLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(TotalLabel).perform();
TotalLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SelectClientCheckBox(String attributeName, String expectedValue){
if(SelectClientCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectClientCheckBox(){
if (getElement_SelectClientCheckBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SelectClientCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SelectClientCheckBox()==null) return null;
}
SelectClientCheckBox.isDisplayed();
return SelectClientCheckBox;
}

public WebElement verifyEnabled_SelectClientCheckBox() throws Exception {
try{
SelectClientCheckBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SelectClientCheckBox.isEnabled()) {
throw new Exception("SelectClientCheckBox is not Enabled");
}
return SelectClientCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectClientCheckBox(){
try{
return waitForObject(this.PAGE, "SelectClientCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectClientCheckBox(){
if(!SelectClientCheckBox.isSelected()){
SelectClientCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_SelectClientCheckBox(){
if(SelectClientCheckBox.isSelected()){
SelectClientCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectClientCheckBox(){
return SelectClientCheckBox.isSelected();
}

public void click_SelectReturnButton(){
SelectReturnButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SelectReturnButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SelectReturnButton).click(SelectReturnButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SelectReturnButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SelectReturnButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SelectReturnButton(String attributeName, String expectedValue){
if(SelectReturnButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectReturnButton(){
if (getElement_SelectReturnButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SelectReturnButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SelectReturnButton()==null) return null;
}
SelectReturnButton.isDisplayed();
return SelectReturnButton;
}

public WebElement verifyEnabled_SelectReturnButton() throws Exception {
try{
SelectReturnButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SelectReturnButton.isEnabled()) {
throw new Exception("SelectReturnButton is not Enabled");
}
return SelectReturnButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectReturnButton(){
try{
return waitForObject(this.PAGE, "SelectReturnButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_EventUpdatedLabel(){
EventUpdatedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EventUpdatedLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EventUpdatedLabel).click(EventUpdatedLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EventUpdatedLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EventUpdatedLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_EventUpdatedLabel(){
if (getElement_EventUpdatedLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "EventUpdatedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_EventUpdatedLabel()==null) return null;
}
EventUpdatedLabel.isDisplayed();
return EventUpdatedLabel;
}

public WebElement verifyEnabled_EventUpdatedLabel() throws Exception {
try{
EventUpdatedLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!EventUpdatedLabel.isEnabled()) {
throw new Exception("EventUpdatedLabel is not Enabled");
}
return EventUpdatedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventUpdatedLabel(){
try{
return waitForObject(this.PAGE, "EventUpdatedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EventUpdatedLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EventUpdatedLabel).perform();
EventUpdatedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EventIDLabel(){
EventIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EventIDLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EventIDLabel).click(EventIDLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EventIDLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EventIDLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_EventIDLabel(){
if (getElement_EventIDLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "EventIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_EventIDLabel()==null) return null;
}
EventIDLabel.isDisplayed();
return EventIDLabel;
}

public WebElement verifyEnabled_EventIDLabel() throws Exception {
try{
EventIDLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!EventIDLabel.isEnabled()) {
throw new Exception("EventIDLabel is not Enabled");
}
return EventIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventIDLabel(){
try{
return waitForObject(this.PAGE, "EventIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EventIDLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EventIDLabel).perform();
EventIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_WorkSheetButton(){
WorkSheetButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_WorkSheetButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(WorkSheetButton).click(WorkSheetButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_WorkSheetButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", WorkSheetButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_WorkSheetButton(String attributeName, String expectedValue){
if(WorkSheetButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_WorkSheetButton(){
if (getElement_WorkSheetButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "WorkSheetButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_WorkSheetButton()==null) return null;
}
WorkSheetButton.isDisplayed();
return WorkSheetButton;
}

public WebElement verifyEnabled_WorkSheetButton() throws Exception {
try{
WorkSheetButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!WorkSheetButton.isEnabled()) {
throw new Exception("WorkSheetButton is not Enabled");
}
return WorkSheetButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_WorkSheetButton(){
try{
return waitForObject(this.PAGE, "WorkSheetButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_WorkSheetLabel(){
WorkSheetLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_WorkSheetLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(WorkSheetLabel).click(WorkSheetLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_WorkSheetLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", WorkSheetLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_WorkSheetLabel(){
if (getElement_WorkSheetLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "WorkSheetLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_WorkSheetLabel()==null) return null;
}
WorkSheetLabel.isDisplayed();
return WorkSheetLabel;
}

public WebElement verifyEnabled_WorkSheetLabel() throws Exception {
try{
WorkSheetLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!WorkSheetLabel.isEnabled()) {
throw new Exception("WorkSheetLabel is not Enabled");
}
return WorkSheetLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_WorkSheetLabel(){
try{
return waitForObject(this.PAGE, "WorkSheetLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_WorkSheetLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(WorkSheetLabel).perform();
WorkSheetLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SelectClientWorksheetCheckBox(String attributeName, String expectedValue){
if(SelectClientWorksheetCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectClientWorksheetCheckBox(){
if (getElement_SelectClientWorksheetCheckBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SelectClientWorksheetCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SelectClientWorksheetCheckBox()==null) return null;
}
SelectClientWorksheetCheckBox.isDisplayed();
return SelectClientWorksheetCheckBox;
}

public WebElement verifyEnabled_SelectClientWorksheetCheckBox() throws Exception {
try{
SelectClientWorksheetCheckBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SelectClientWorksheetCheckBox.isEnabled()) {
throw new Exception("SelectClientWorksheetCheckBox is not Enabled");
}
return SelectClientWorksheetCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectClientWorksheetCheckBox(){
try{
return waitForObject(this.PAGE, "SelectClientWorksheetCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectClientWorksheetCheckBox(){
if(!SelectClientWorksheetCheckBox.isSelected()){
SelectClientWorksheetCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_SelectClientWorksheetCheckBox(){
if(SelectClientWorksheetCheckBox.isSelected()){
SelectClientWorksheetCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectClientWorksheetCheckBox(){
return SelectClientWorksheetCheckBox.isSelected();
}

public void click_AssessImmunizeButton(){
AssessImmunizeButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AssessImmunizeButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AssessImmunizeButton).click(AssessImmunizeButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AssessImmunizeButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AssessImmunizeButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AssessImmunizeButton(String attributeName, String expectedValue){
if(AssessImmunizeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AssessImmunizeButton(){
if (getElement_AssessImmunizeButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AssessImmunizeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AssessImmunizeButton()==null) return null;
}
AssessImmunizeButton.isDisplayed();
return AssessImmunizeButton;
}

public WebElement verifyEnabled_AssessImmunizeButton() throws Exception {
try{
AssessImmunizeButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AssessImmunizeButton.isEnabled()) {
throw new Exception("AssessImmunizeButton is not Enabled");
}
return AssessImmunizeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AssessImmunizeButton(){
try{
return waitForObject(this.PAGE, "AssessImmunizeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AssessImmunizeLabel(){
AssessImmunizeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AssessImmunizeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AssessImmunizeLabel).click(AssessImmunizeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AssessImmunizeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AssessImmunizeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_AssessImmunizeLabel(){
if (getElement_AssessImmunizeLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AssessImmunizeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AssessImmunizeLabel()==null) return null;
}
AssessImmunizeLabel.isDisplayed();
return AssessImmunizeLabel;
}

public WebElement verifyEnabled_AssessImmunizeLabel() throws Exception {
try{
AssessImmunizeLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AssessImmunizeLabel.isEnabled()) {
throw new Exception("AssessImmunizeLabel is not Enabled");
}
return AssessImmunizeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AssessImmunizeLabel(){
try{
return waitForObject(this.PAGE, "AssessImmunizeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AssessImmunizeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AssessImmunizeLabel).perform();
AssessImmunizeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RecordConsentButton(){
RecordConsentButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RecordConsentButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RecordConsentButton).click(RecordConsentButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RecordConsentButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RecordConsentButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RecordConsentButton(String attributeName, String expectedValue){
if(RecordConsentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RecordConsentButton(){
if (getElement_RecordConsentButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RecordConsentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RecordConsentButton()==null) return null;
}
RecordConsentButton.isDisplayed();
return RecordConsentButton;
}

public WebElement verifyEnabled_RecordConsentButton() throws Exception {
try{
RecordConsentButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RecordConsentButton.isEnabled()) {
throw new Exception("RecordConsentButton is not Enabled");
}
return RecordConsentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RecordConsentButton(){
try{
return waitForObject(this.PAGE, "RecordConsentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RecordConsentLabel(){
RecordConsentLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RecordConsentLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RecordConsentLabel).click(RecordConsentLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RecordConsentLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RecordConsentLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RecordConsentLabel(){
if (getElement_RecordConsentLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RecordConsentLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RecordConsentLabel()==null) return null;
}
RecordConsentLabel.isDisplayed();
return RecordConsentLabel;
}

public WebElement verifyEnabled_RecordConsentLabel() throws Exception {
try{
RecordConsentLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RecordConsentLabel.isEnabled()) {
throw new Exception("RecordConsentLabel is not Enabled");
}
return RecordConsentLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RecordConsentLabel(){
try{
return waitForObject(this.PAGE, "RecordConsentLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RecordConsentLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RecordConsentLabel).perform();
RecordConsentLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SelectAgentForConsentCheckBox(String attributeName, String expectedValue){
if(SelectAgentForConsentCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectAgentForConsentCheckBox(){
if (getElement_SelectAgentForConsentCheckBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SelectAgentForConsentCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SelectAgentForConsentCheckBox()==null) return null;
}
SelectAgentForConsentCheckBox.isDisplayed();
return SelectAgentForConsentCheckBox;
}

public WebElement verifyEnabled_SelectAgentForConsentCheckBox() throws Exception {
try{
SelectAgentForConsentCheckBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SelectAgentForConsentCheckBox.isEnabled()) {
throw new Exception("SelectAgentForConsentCheckBox is not Enabled");
}
return SelectAgentForConsentCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectAgentForConsentCheckBox(){
try{
return waitForObject(this.PAGE, "SelectAgentForConsentCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectAgentForConsentCheckBox(){
if(!SelectAgentForConsentCheckBox.isSelected()){
SelectAgentForConsentCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_SelectAgentForConsentCheckBox(){
if(SelectAgentForConsentCheckBox.isSelected()){
SelectAgentForConsentCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectAgentForConsentCheckBox(){
return SelectAgentForConsentCheckBox.isSelected();
}

public void click_SaveConsentButton(){
SaveConsentButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveConsentButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveConsentButton).click(SaveConsentButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveConsentButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveConsentButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveConsentButton(String attributeName, String expectedValue){
if(SaveConsentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveConsentButton(){
if (getElement_SaveConsentButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SaveConsentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SaveConsentButton()==null) return null;
}
SaveConsentButton.isDisplayed();
return SaveConsentButton;
}

public WebElement verifyEnabled_SaveConsentButton() throws Exception {
try{
SaveConsentButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SaveConsentButton.isEnabled()) {
throw new Exception("SaveConsentButton is not Enabled");
}
return SaveConsentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveConsentButton(){
try{
return waitForObject(this.PAGE, "SaveConsentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ConsentSavedLabel(){
ConsentSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConsentSavedLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ConsentSavedLabel).click(ConsentSavedLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConsentSavedLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ConsentSavedLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ConsentSavedLabel(){
if (getElement_ConsentSavedLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ConsentSavedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ConsentSavedLabel()==null) return null;
}
ConsentSavedLabel.isDisplayed();
return ConsentSavedLabel;
}

public WebElement verifyEnabled_ConsentSavedLabel() throws Exception {
try{
ConsentSavedLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ConsentSavedLabel.isEnabled()) {
throw new Exception("ConsentSavedLabel is not Enabled");
}
return ConsentSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConsentSavedLabel(){
try{
return waitForObject(this.PAGE, "ConsentSavedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ConsentSavedLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ConsentSavedLabel).perform();
ConsentSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RecordImmsButton(){
RecordImmsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RecordImmsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RecordImmsButton).click(RecordImmsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RecordImmsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RecordImmsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RecordImmsButton(String attributeName, String expectedValue){
if(RecordImmsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RecordImmsButton(){
if (getElement_RecordImmsButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RecordImmsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RecordImmsButton()==null) return null;
}
RecordImmsButton.isDisplayed();
return RecordImmsButton;
}

public WebElement verifyEnabled_RecordImmsButton() throws Exception {
try{
RecordImmsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RecordImmsButton.isEnabled()) {
throw new Exception("RecordImmsButton is not Enabled");
}
return RecordImmsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RecordImmsButton(){
try{
return waitForObject(this.PAGE, "RecordImmsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RecordImmsLabel(){
RecordImmsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RecordImmsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RecordImmsLabel).click(RecordImmsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RecordImmsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RecordImmsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RecordImmsLabel(){
if (getElement_RecordImmsLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RecordImmsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RecordImmsLabel()==null) return null;
}
RecordImmsLabel.isDisplayed();
return RecordImmsLabel;
}

public WebElement verifyEnabled_RecordImmsLabel() throws Exception {
try{
RecordImmsLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RecordImmsLabel.isEnabled()) {
throw new Exception("RecordImmsLabel is not Enabled");
}
return RecordImmsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RecordImmsLabel(){
try{
return waitForObject(this.PAGE, "RecordImmsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RecordImmsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RecordImmsLabel).perform();
RecordImmsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SelectAgentForImmCheckBox(String attributeName, String expectedValue){
if(SelectAgentForImmCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectAgentForImmCheckBox(){
if (getElement_SelectAgentForImmCheckBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SelectAgentForImmCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SelectAgentForImmCheckBox()==null) return null;
}
SelectAgentForImmCheckBox.isDisplayed();
return SelectAgentForImmCheckBox;
}

public WebElement verifyEnabled_SelectAgentForImmCheckBox() throws Exception {
try{
SelectAgentForImmCheckBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SelectAgentForImmCheckBox.isEnabled()) {
throw new Exception("SelectAgentForImmCheckBox is not Enabled");
}
return SelectAgentForImmCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectAgentForImmCheckBox(){
try{
return waitForObject(this.PAGE, "SelectAgentForImmCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectAgentForImmCheckBox(){
if(!SelectAgentForImmCheckBox.isSelected()){
SelectAgentForImmCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_SelectAgentForImmCheckBox(){
if(SelectAgentForImmCheckBox.isSelected()){
SelectAgentForImmCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectAgentForImmCheckBox(){
return SelectAgentForImmCheckBox.isSelected();
}

public void click_SiteButton(){
SiteButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SiteButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SiteButton).click(SiteButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SiteButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SiteButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SiteButton(String attributeName, String expectedValue){
if(SiteButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SiteButton(){
if (getElement_SiteButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SiteButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SiteButton()==null) return null;
}
SiteButton.isDisplayed();
return SiteButton;
}

public WebElement verifyEnabled_SiteButton() throws Exception {
try{
SiteButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SiteButton.isEnabled()) {
throw new Exception("SiteButton is not Enabled");
}
return SiteButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SiteButton(){
try{
return waitForObject(this.PAGE, "SiteButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SiteLabel(){
SiteLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SiteLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SiteLabel).click(SiteLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SiteLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SiteLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_SiteLabel(){
if (getElement_SiteLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SiteLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SiteLabel()==null) return null;
}
SiteLabel.isDisplayed();
return SiteLabel;
}

public WebElement verifyEnabled_SiteLabel() throws Exception {
try{
SiteLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SiteLabel.isEnabled()) {
throw new Exception("SiteLabel is not Enabled");
}
return SiteLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SiteLabel(){
try{
return waitForObject(this.PAGE, "SiteLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SiteLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SiteLabel).perform();
SiteLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveImmsButton(){
SaveImmsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveImmsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveImmsButton).click(SaveImmsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveImmsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveImmsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveImmsButton(String attributeName, String expectedValue){
if(SaveImmsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveImmsButton(){
if (getElement_SaveImmsButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SaveImmsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SaveImmsButton()==null) return null;
}
SaveImmsButton.isDisplayed();
return SaveImmsButton;
}

public WebElement verifyEnabled_SaveImmsButton() throws Exception {
try{
SaveImmsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SaveImmsButton.isEnabled()) {
throw new Exception("SaveImmsButton is not Enabled");
}
return SaveImmsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveImmsButton(){
try{
return waitForObject(this.PAGE, "SaveImmsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ImmsSavedLabel(){
ImmsSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmsSavedLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmsSavedLabel).click(ImmsSavedLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmsSavedLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmsSavedLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ImmsSavedLabel(){
if (getElement_ImmsSavedLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ImmsSavedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ImmsSavedLabel()==null) return null;
}
ImmsSavedLabel.isDisplayed();
return ImmsSavedLabel;
}

public WebElement verifyEnabled_ImmsSavedLabel() throws Exception {
try{
ImmsSavedLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ImmsSavedLabel.isEnabled()) {
throw new Exception("ImmsSavedLabel is not Enabled");
}
return ImmsSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmsSavedLabel(){
try{
return waitForObject(this.PAGE, "ImmsSavedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmsSavedLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmsSavedLabel).perform();
ImmsSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnButton(){
ReturnButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnButton).click(ReturnButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReturnButton(String attributeName, String expectedValue){
if(ReturnButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnButton(){
if (getElement_ReturnButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReturnButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReturnButton()==null) return null;
}
ReturnButton.isDisplayed();
return ReturnButton;
}

public WebElement verifyEnabled_ReturnButton() throws Exception {
try{
ReturnButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReturnButton.isEnabled()) {
throw new Exception("ReturnButton is not Enabled");
}
return ReturnButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnButton(){
try{
return waitForObject(this.PAGE, "ReturnButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CohortIDLabel(){
CohortIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CohortIDLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CohortIDLabel).click(CohortIDLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CohortIDLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CohortIDLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_CohortIDLabel(){
if (getElement_CohortIDLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CohortIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CohortIDLabel()==null) return null;
}
CohortIDLabel.isDisplayed();
return CohortIDLabel;
}

public WebElement verifyEnabled_CohortIDLabel() throws Exception {
try{
CohortIDLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CohortIDLabel.isEnabled()) {
throw new Exception("CohortIDLabel is not Enabled");
}
return CohortIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CohortIDLabel(){
try{
return waitForObject(this.PAGE, "CohortIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CohortIDLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CohortIDLabel).perform();
CohortIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CloseRecordImmButton(){
CloseRecordImmButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CloseRecordImmButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CloseRecordImmButton).click(CloseRecordImmButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CloseRecordImmButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CloseRecordImmButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CloseRecordImmButton(String attributeName, String expectedValue){
if(CloseRecordImmButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CloseRecordImmButton(){
if (getElement_CloseRecordImmButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CloseRecordImmButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CloseRecordImmButton()==null) return null;
}
CloseRecordImmButton.isDisplayed();
return CloseRecordImmButton;
}

public WebElement verifyEnabled_CloseRecordImmButton() throws Exception {
try{
CloseRecordImmButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CloseRecordImmButton.isEnabled()) {
throw new Exception("CloseRecordImmButton is not Enabled");
}
return CloseRecordImmButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CloseRecordImmButton(){
try{
return waitForObject(this.PAGE, "CloseRecordImmButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CloseRecordConsentButton(){
CloseRecordConsentButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CloseRecordConsentButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CloseRecordConsentButton).click(CloseRecordConsentButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CloseRecordConsentButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CloseRecordConsentButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CloseRecordConsentButton(String attributeName, String expectedValue){
if(CloseRecordConsentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CloseRecordConsentButton(){
if (getElement_CloseRecordConsentButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CloseRecordConsentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CloseRecordConsentButton()==null) return null;
}
CloseRecordConsentButton.isDisplayed();
return CloseRecordConsentButton;
}

public WebElement verifyEnabled_CloseRecordConsentButton() throws Exception {
try{
CloseRecordConsentButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CloseRecordConsentButton.isEnabled()) {
throw new Exception("CloseRecordConsentButton is not Enabled");
}
return CloseRecordConsentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CloseRecordConsentButton(){
try{
return waitForObject(this.PAGE, "CloseRecordConsentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "IMM_MassImms [MassImmsLabel]";
if (verifyPresent_MassImmsLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [EventIDTextBox]";
if (verifyPresent_EventIDTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SearchEventButton]";
if (verifyPresent_SearchEventButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [CreateButton]";
if (verifyPresent_CreateButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [CreateLabel]";
if (verifyPresent_CreateLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [EventTitleTextBox]";
if (verifyPresent_EventTitleTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [AddDateButton]";
if (verifyPresent_AddDateButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [AddDateLabel]";
if (verifyPresent_AddDateLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [EventDateTextBox]";
if (verifyPresent_EventDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [ApplyDateButton]";
if (verifyPresent_ApplyDateButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SelectDateRadioButton]";
if (verifyPresent_SelectDateRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [CalendarButton]";
if (verifyPresent_CalendarButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [DateWidgetWebElement]";
if (verifyPresent_DateWidgetWebElement() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [EventTypeButton]";
if (verifyPresent_EventTypeButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [EventTypeLabel]";
if (verifyPresent_EventTypeLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [AddAgentButton]";
if (verifyPresent_AddAgentButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [AddAgentLabel]";
if (verifyPresent_AddAgentLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [AgentButton]";
if (verifyPresent_AgentButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [AgentLabel]";
if (verifyPresent_AgentLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [RouteButton]";
if (verifyPresent_RouteButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [RouteLabel]";
if (verifyPresent_RouteLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [LotNumberButton]";
if (verifyPresent_LotNumberButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [LotNumberLabel]";
if (verifyPresent_LotNumberLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [ReasonButton]";
if (verifyPresent_ReasonButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [ReasonLabel]";
if (verifyPresent_ReasonLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [ApplyAgentButton]";
if (verifyPresent_ApplyAgentButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SelectAgentRadioButton]";
if (verifyPresent_SelectAgentRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [AddProviderButton]";
if (verifyPresent_AddProviderButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [AddProviderLabel]";
if (verifyPresent_AddProviderLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [ProviderTextBox]";
if (verifyPresent_ProviderTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [ProviderLabel]";
if (verifyPresent_ProviderLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [ApplyProviderButton]";
if (verifyPresent_ApplyProviderButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SelectProviderRadioButton]";
if (verifyPresent_SelectProviderRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SaveButton]";
if (verifyPresent_SaveButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [EventSavedLabel]";
if (verifyPresent_EventSavedLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SearchClientButton]";
if (verifyPresent_SearchClientButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [LastNameTextBox]";
if (verifyPresent_LastNameTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [FirstNameTextBox]";
if (verifyPresent_FirstNameTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [DOBRadioButton]";
if (verifyPresent_DOBRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [DOBTextBox]";
if (verifyPresent_DOBTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SearchButton]";
if (verifyPresent_SearchButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [TotalLabel]";
if (verifyPresent_TotalLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SelectClientCheckBox]";
if (verifyPresent_SelectClientCheckBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SelectReturnButton]";
if (verifyPresent_SelectReturnButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [EventUpdatedLabel]";
if (verifyPresent_EventUpdatedLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [EventIDLabel]";
if (verifyPresent_EventIDLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [WorkSheetButton]";
if (verifyPresent_WorkSheetButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [WorkSheetLabel]";
if (verifyPresent_WorkSheetLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SelectClientWorksheetCheckBox]";
if (verifyPresent_SelectClientWorksheetCheckBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [AssessImmunizeButton]";
if (verifyPresent_AssessImmunizeButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [AssessImmunizeLabel]";
if (verifyPresent_AssessImmunizeLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [RecordConsentButton]";
if (verifyPresent_RecordConsentButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [RecordConsentLabel]";
if (verifyPresent_RecordConsentLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SelectAgentForConsentCheckBox]";
if (verifyPresent_SelectAgentForConsentCheckBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SaveConsentButton]";
if (verifyPresent_SaveConsentButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [ConsentSavedLabel]";
if (verifyPresent_ConsentSavedLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [RecordImmsButton]";
if (verifyPresent_RecordImmsButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [RecordImmsLabel]";
if (verifyPresent_RecordImmsLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SelectAgentForImmCheckBox]";
if (verifyPresent_SelectAgentForImmCheckBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SiteButton]";
if (verifyPresent_SiteButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SiteLabel]";
if (verifyPresent_SiteLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [SaveImmsButton]";
if (verifyPresent_SaveImmsButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [ImmsSavedLabel]";
if (verifyPresent_ImmsSavedLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [ReturnButton]";
if (verifyPresent_ReturnButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [CohortIDLabel]";
if (verifyPresent_CohortIDLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [CloseRecordImmButton]";
if (verifyPresent_CloseRecordImmButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_MassImms [CloseRecordConsentButton]";
if (verifyPresent_CloseRecordConsentButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
