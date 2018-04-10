package pageObjects.Panorama;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;
import utility.Properties;
public class IMM_MassImms extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='layout-toolbar-title']")
private WebElement MassImmsLabel;
private String defaultvalue_MassImmsLabel = "Search Mass Imms Event";
public String defaultvalue_MassImmsLabel (){
return defaultvalue_MassImmsLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='massImmsSearchForm:_massimms_eventidText:inputText']")
private WebElement EventIDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='actionMenuSearch:commandButtonId']")
private WebElement SearchEventButton;

@FindBy(how=How.XPATH, using=".//*[@id='massImmsSearchForm:btnCreateMassImms:commandButtonId']")
private WebElement CreateButton;

@FindBy(how=How.XPATH, using=".//*[@id='layout-toolbar-title']")
private WebElement CreateLabel;
private String defaultvalue_CreateLabel = "Create Mass Imms Event";
public String defaultvalue_CreateLabel (){
return defaultvalue_CreateLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:massImmsDetails_massimms_titleinput:inputText']")
private WebElement EventTitleTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:multidates_DataTable:multidates_FactoryAddButton:btnAdd']")
private WebElement AddDateButton;

@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:multidates_DataTable:multidates_Factory:factoryToolbarTop']/div[1]/span/div")
private WebElement AddDateLabel;
private String defaultvalue_AddDateLabel = "Add Event Date";
public String defaultvalue_AddDateLabel (){
return defaultvalue_AddDateLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:multidates_DataTable:multidates_Factory:multidates_eventdateinput:dateInput_input']")
private WebElement EventDateTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:multidates_DataTable:multidates_Factory:_btnApplyAdd']")
private WebElement ApplyDateButton;

@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:multidates_DataTable:dataTable_data']/tr/td[1]/div/div[2]/span")
private WebElement SelectDateRadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:massImmsDetails_massimms_eventMultiDateDate:dateInput']/table/tbody/tr/td[2]/button")
private WebElement CalendarButton;

@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:massImmsDetails_massimms_eventtypeselone:iTermSelectOneMenu']/div[3]/span")
private WebElement EventTypeButton;

@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:massImmsDetails_massimms_eventtypeselone:iTermSelectOneMenu_4']")
private WebElement EventTypeLabel;

@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:immsAgent_DataTable:immsAgent_FactoryAddButton:btnAdd']")
private WebElement AddAgentButton;

@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:immsAgent_DataTable:immsAgent_Factory:factoryToolbarTop']/div[1]/span/div")
private WebElement AddAgentLabel;
private String defaultvalue_AddAgentLabel = "Add Immunizing Agents";
public String defaultvalue_AddAgentLabel (){
return defaultvalue_AddAgentLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:immsAgent_DataTable:immsAgent_Factory:immsAgent_AgentId:iTermSelectOneMenu']/div[3]/span")
private WebElement AgentButton;

@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:immsAgent_DataTable:immsAgent_Factory:immsAgent_AgentId:iTermSelectOneMenu_91']")
private WebElement AgentLabel;

@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:immsAgent_DataTable:immsAgent_Factory:immsAgentcreateImms_routeSelOne:iTermSelectOneMenu']/div[3]/span")
private WebElement RouteButton;

@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:immsAgent_DataTable:immsAgent_Factory:immsAgentcreateImms_routeSelOne:iTermSelectOneMenu_2']")
private WebElement RouteLabel;

@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:immsAgent_DataTable:immsAgent_Factory:immsAgent_lotNumber:lotNumberSelect:selectOneMenu']/div[3]/span")
private WebElement LotNumberButton;

@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:immsAgent_DataTable:immsAgent_Factory:immsAgent_lotNumber:lotNumberSelect:selectOneMenu_1']")
private WebElement LotNumberLabel;

@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:immsAgent_DataTable:immsAgent_Factory:immsAgent_reasonForImmunizationSelect:iTermSelectOneMenu']/div[3]/span")
private WebElement ReasonButton;

@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:immsAgent_DataTable:immsAgent_Factory:immsAgent_reasonForImmunizationSelect:iTermSelectOneMenu_4']")
private WebElement ReasonLabel;

@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:immsAgent_DataTable:immsAgent_Factory:Bottom_btnApplyAdd']")
private WebElement ApplyAgentButton;

@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:immsAgent_DataTable:dataTable_data']/tr/td[1]/div/div[2]/span")
private WebElement SelectAgentRadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:eventProvider_DataTable:eventProvider_FactoryAddButton:btnAdd']")
private WebElement AddProviderButton;

@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:eventProvider_DataTable:eventProvider_Factory:factoryToolbarTop']/div[1]/span/div")
private WebElement AddProviderLabel;
private String defaultvalue_AddProviderLabel = "Add Event Providers";
public String defaultvalue_AddProviderLabel (){
return defaultvalue_AddProviderLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:eventProvider_DataTable:eventProvider_Factory:eventProvider_providerFinder:providerAutoComplete:autoComplete_input']")
private WebElement ProviderTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:eventProvider_DataTable:eventProvider_Factory:eventProvider_providerFinder:providerAutoComplete:autoComplete_panel']/ul/li")
private WebElement ProviderLabel;

@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:eventProvider_DataTable:eventProvider_Factory:_btnApplyAdd']")
private WebElement ApplyProviderButton;

@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:eventProvider_DataTable:dataTable_data']/tr/td[1]/div/div[2]/span")
private WebElement SelectProviderRadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='actionMenuSubmit:commandButtonId']")
private WebElement SaveButton;

@FindBy(how=How.XPATH, using=".//*[@id='infoMessage_container']/div/div/div[2]/span")
private WebElement EventSavedLabel;
private String defaultvalue_EventSavedLabel = "Mass Immunization Event was successfully created.";
public String defaultvalue_EventSavedLabel (){
return defaultvalue_EventSavedLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:clientlist_search_clients_noconf:commandButtonId']")
private WebElement SearchClientButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientSearchId:searchComponentId:clientSearchBasic_Name:lastName1:inputText']")
private WebElement LastNameTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientSearchId:searchComponentId:clientSearchBasic_Name:firstName1:inputText']")
private WebElement FirstNameTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientSearchId:searchComponentId:clientSearchBasic_dobAgeCriteriaType:opt2']/div[2]/span")
private WebElement DOBRadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:clientSearchId:searchComponentId:clientSearchBasic_dobAgeCriteriaType:clientSearchBasic_dobAgeCriteriaTypeDob:dateInput_input']")
private WebElement DOBTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='actionMenuSearch:commandButtonId']")
private WebElement SearchButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:dataTable_paginator_bottom']/span[1]")
private WebElement TotalLabel;
private String defaultvalue_TotalLabel = "Total";
public String defaultvalue_TotalLabel (){
return defaultvalue_TotalLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:dataTable_data']/tr/td[1]/div/div[2]/span")
private WebElement SelectClientCheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:dataTable:selectAndReturnButtonId:actionButtonId:commandButtonId']")
private WebElement SelectReturnButton;

@FindBy(how=How.XPATH, using=".//*[@id='infoMessage_container']/div/div/div[2]/span")
private WebElement EventUpdatedLabel;
private String defaultvalue_EventUpdatedLabel = "Mass Immunization Event was successfully updated.";
public String defaultvalue_EventUpdatedLabel (){
return defaultvalue_EventUpdatedLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='createMassImmsForm:eventidoutput']")
private WebElement EventIDLabel;

@FindBy(how=How.XPATH, using=".//*[@id='worksheetaction:commandButtonId']")
private WebElement WorkSheetButton;

@FindBy(how=How.XPATH, using=".//*[@id='layout-toolbar-title']")
private WebElement WorkSheetLabel;
private String defaultvalue_WorkSheetLabel = "Event Worksheet";
public String defaultvalue_WorkSheetLabel (){
return defaultvalue_WorkSheetLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='worksheetForm:clientListContent_DataTable:dataTable_data']/tr/td[1]/div/div[2]/span")
private WebElement SelectClientWorksheetCheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='worksheetForm:clientListContent_DataTable:assess_and_immunize_button:actionButtonId:commandButtonId']")
private WebElement AssessImmunizeButton;

@FindBy(how=How.XPATH, using=".//*[@id='layout-toolbar-title']")
private WebElement AssessImmunizeLabel;
private String defaultvalue_AssessImmunizeLabel = "Assess and Immunize";
public String defaultvalue_AssessImmunizeLabel (){
return defaultvalue_AssessImmunizeLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='record_consent_button:commandButtonId']")
private WebElement RecordConsentButton;

@FindBy(how=How.XPATH, using=".//*[@id='factoryToolbarCenter']")
private WebElement RecordConsentLabel;

@FindBy(how=How.XPATH, using=".//*[@id='assessImmsForm:recordConsent:consentedAgents:selectManyCheckbox']/tbody/tr/td[1]/div/div[2]/span")
private WebElement SelectAgentForConsentCheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='assessImmsForm:recordConsent:doSaveButton:commandButtonId']")
private WebElement SaveConsentButton;

@FindBy(how=How.XPATH, using=".//*[@id='infoMessage_container']/div/div/div[2]/span")
private WebElement ConsentSavedLabel;
private String defaultvalue_ConsentSavedLabel = "Consent records for the selected client/agent combinations that are applicable to the event have been updated successfully.";
public String defaultvalue_ConsentSavedLabel (){
return defaultvalue_ConsentSavedLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='record_imms_button:commandButtonId']")
private WebElement RecordImmsButton;

@FindBy(how=How.XPATH, using=".//*[@id='factoryToolbarCenter']")
private WebElement RecordImmsLabel;

@FindBy(how=How.XPATH, using=".//*[@id='assessImmsForm:recordImms:j_id_3_4lt:factoryTable:dataTable_data']/tr/td[1]/div/div[2]/span")
private WebElement SelectAgentForImmCheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='assessImmsForm:recordImms:j_id_3_4lt:factoryTable:dataTable:0:siteOut:iTermSelectOneMenu']/div[3]/span")
private WebElement SiteButton;

@FindBy(how=How.XPATH, using=".//*[@id='assessImmsForm:recordImms:j_id_3_4lt:factoryTable:dataTable:0:siteOut:iTermSelectOneMenu_3']")
private WebElement SiteLabel;

@FindBy(how=How.XPATH, using=".//*[@id='assessImmsForm:recordImms:doSaveButton:commandButtonId']")
private WebElement SaveImmsButton;

@FindBy(how=How.XPATH, using=".//*[@id='infoMessage_container']/div/div/div[2]/span")
private WebElement ImmsSavedLabel;
private String defaultvalue_ImmsSavedLabel = "The immunization(s) have been saved successfully. The selected client forecast information will be refreshed by the next appropriate forecaster batch job.";
public String defaultvalue_ImmsSavedLabel (){
return defaultvalue_ImmsSavedLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='return_button:commandButtonId']")
private WebElement ReturnButton;

@FindBy(how=How.XPATH, using=".//*[@id='uiContextHeaderCCId:uiContextHeaderList:0:uiContextHeaderPanelheaderGridId:0:j_id_3_31y']/div[2]")
private WebElement CohortIDLabel;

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
try{
MassImmsLabel.isDisplayed();
return MassImmsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
EventIDTextBox.isDisplayed();
return EventIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SearchEventButton.isDisplayed();
return SearchEventButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
CreateButton.isDisplayed();
return CreateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
CreateLabel.isDisplayed();
return CreateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
EventTitleTextBox.isDisplayed();
return EventTitleTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
AddDateButton.isDisplayed();
return AddDateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
AddDateLabel.isDisplayed();
return AddDateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
EventDateTextBox.isDisplayed();
return EventDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ApplyDateButton.isDisplayed();
return ApplyDateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SelectDateRadioButton.isDisplayed();
return SelectDateRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
CalendarButton.isDisplayed();
return CalendarButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
EventTypeButton.isDisplayed();
return EventTypeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
EventTypeLabel.isDisplayed();
return EventTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
AddAgentButton.isDisplayed();
return AddAgentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
AddAgentLabel.isDisplayed();
return AddAgentLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
AgentButton.isDisplayed();
return AgentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
AgentLabel.isDisplayed();
return AgentLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
RouteButton.isDisplayed();
return RouteButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
RouteLabel.isDisplayed();
return RouteLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
LotNumberButton.isDisplayed();
return LotNumberButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
LotNumberLabel.isDisplayed();
return LotNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ReasonButton.isDisplayed();
return ReasonButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ReasonLabel.isDisplayed();
return ReasonLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ApplyAgentButton.isDisplayed();
return ApplyAgentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SelectAgentRadioButton.isDisplayed();
return SelectAgentRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
AddProviderButton.isDisplayed();
return AddProviderButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
AddProviderLabel.isDisplayed();
return AddProviderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ProviderTextBox.isDisplayed();
return ProviderTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ProviderLabel.isDisplayed();
return ProviderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ApplyProviderButton.isDisplayed();
return ApplyProviderButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SelectProviderRadioButton.isDisplayed();
return SelectProviderRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SaveButton.isDisplayed();
return SaveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
EventSavedLabel.isDisplayed();
return EventSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SearchClientButton.isDisplayed();
return SearchClientButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
LastNameTextBox.isDisplayed();
return LastNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
FirstNameTextBox.isDisplayed();
return FirstNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
DOBRadioButton.isDisplayed();
return DOBRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
DOBTextBox.isDisplayed();
return DOBTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SearchButton.isDisplayed();
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
TotalLabel.isDisplayed();
return TotalLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SelectClientCheckBox.isDisplayed();
return SelectClientCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SelectReturnButton.isDisplayed();
return SelectReturnButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
EventUpdatedLabel.isDisplayed();
return EventUpdatedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
EventIDLabel.isDisplayed();
return EventIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
WorkSheetButton.isDisplayed();
return WorkSheetButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
WorkSheetLabel.isDisplayed();
return WorkSheetLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SelectClientWorksheetCheckBox.isDisplayed();
return SelectClientWorksheetCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
AssessImmunizeButton.isDisplayed();
return AssessImmunizeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
AssessImmunizeLabel.isDisplayed();
return AssessImmunizeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
RecordConsentButton.isDisplayed();
return RecordConsentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
RecordConsentLabel.isDisplayed();
return RecordConsentLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SelectAgentForConsentCheckBox.isDisplayed();
return SelectAgentForConsentCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SaveConsentButton.isDisplayed();
return SaveConsentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ConsentSavedLabel.isDisplayed();
return ConsentSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
RecordImmsButton.isDisplayed();
return RecordImmsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
RecordImmsLabel.isDisplayed();
return RecordImmsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SelectAgentForImmCheckBox.isDisplayed();
return SelectAgentForImmCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SiteButton.isDisplayed();
return SiteButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SiteLabel.isDisplayed();
return SiteLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SaveImmsButton.isDisplayed();
return SaveImmsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ImmsSavedLabel.isDisplayed();
return ImmsSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ReturnButton.isDisplayed();
return ReturnButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
CohortIDLabel.isDisplayed();
return CohortIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CohortIDLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CohortIDLabel).perform();
CohortIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

}
