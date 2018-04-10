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
public class IMM_ForecastQuery extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='layout-toolbar-title']")
private WebElement ForecastQueryLabel;
private String defaultvalue_ForecastQueryLabel = "Create Forecast Query";
public String defaultvalue_ForecastQueryLabel (){
return defaultvalue_ForecastQueryLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='form:ForecastStatusSearchCriteria_ForecastStatusAsOfDate:dateInput_input']")
private WebElement DateTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:ForecastStatusSearchCriteria_ClientDOBRange:frompicker:dateInput_input']")
private WebElement DOBFromTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:ForecastStatusSearchCriteria_ClientDOBRange:topicker:dateInput_input']")
private WebElement DOBToTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:ForecastStatusSearchCriteria_ForecastByRadio:selectOneRadio']/tbody/tr/td[3]/div/div[2]/span")
private WebElement ByDiseaseRadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:ForecastStatusSearchCriteria_DiseaseGroup:iTermSelectManyMenu']/div[2]/ul/li[1]")
private WebElement ISPALabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:ForecastStatusSearchCriteria_diseasePickList:pickList']/div[2]/div/button[2]")
private WebElement AddAllButton;

@FindBy(how=How.XPATH, using=".//*[@id='actionMenuSearch:commandButtonId']")
private WebElement GenerateClientListButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:ForecastStatusSearchResults_DataTable:dataTable_paginator_bottom']/span[1]")
private WebElement TotalLabel;

@FindBy(how=How.XPATH, using=".//*[@id='actionMenuSaveQueryAndList:commandButtonId']")
private WebElement SaveQueryClientListButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:ForecastStatusSearchResults_SaveQueryAndListPanel_saveQueryAndListDialogId_title']")
private WebElement SaveQueryClientListLabel;
private String defaultvalue_SaveQueryClientListLabel = "Save Query and Client List";
public String defaultvalue_SaveQueryClientListLabel (){
return defaultvalue_SaveQueryClientListLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='form:ForecastStatusSearchResults_SaveQueryAndListPanel_QueryName:inputText']")
private WebElement QueryNameTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:ForecastStatusSearchResults_SaveQueryAndListPanel_QueryType:iTermSelectOneMenu']/div[3]/span")
private WebElement QueryTypeButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:ForecastStatusSearchResults_SaveQueryAndListPanel_QueryType:iTermSelectOneMenu_4']")
private WebElement QueryTypeLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:ForecastStatusSearchResults_SaveQueryAndListPanel_inactivationDatePicker:dateInput_input']")
private WebElement InactivationDateTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:ForecastStatusSearchResults_SaveQueryAndListPanel_ClientListName:inputText']")
private WebElement ClientListNameTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:ForecastStatusSearchResults_SaveQueryAndListPanel_querySaveButtonId:commandButtonId']")
private WebElement SaveButton;

@FindBy(how=How.XPATH, using=".//*[@id='infoMessage_container']/div[2]/div/div[2]/span")
private WebElement ListSavedLabel;
private String defaultvalue_ListSavedLabel = "Client List was successfully saved.";
public String defaultvalue_ListSavedLabel (){
return defaultvalue_ListSavedLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='form:queryInfoPanel']/span[2]")
private WebElement QueryIDLabel;

@FindBy(how=How.XPATH, using=".//*[@id='layout-toolbar-title']")
private WebElement SearchForecastQueryLabel;
private String defaultvalue_SearchForecastQueryLabel = "Search Forecast Query";
public String defaultvalue_SearchForecastQueryLabel (){
return defaultvalue_SearchForecastQueryLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='form:forecastStatusQuerySearchCriteria_QueryID:inputText']")
private WebElement QueryIDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='actionMenuSearch:commandButtonId']")
private WebElement SearchButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:queryResultsDataTable:dataTable_paginator_bottom']/span[1]")
private WebElement Total1Label;
private String defaultvalue_Total1Label = "Total: 1";
public String defaultvalue_Total1Label (){
return defaultvalue_Total1Label;
}


@FindBy(how=How.XPATH, using=".//*[@id='form:queryResultsDataTable:dataTable_data']/tr/td[2]/div")
private WebElement ExpandButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:queryResultsDataTable:dataTable:0:ResultSetDataTable:dataTable_data']/tr/td[1]/div/div[2]/span")
private WebElement SelectListRadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:queryResultsDataTable:dataTable:0:ResultSetDataTable:forecastStatusQueryResultsgenerateLetterButtonId:actionButtonId:commandButtonId']")
private WebElement GenerateDocumentButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:generateLetterDialog_title']")
private WebElement CommTemplatesLabel;
private String defaultvalue_CommTemplatesLabel = "Communication Templates";
public String defaultvalue_CommTemplatesLabel (){
return defaultvalue_CommTemplatesLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='form:comm11:_encounter:selectOneMenu']/div[3]/span")
private WebElement EncounterGroupButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:comm11:_encounter:selectOneMenu_3']")
private WebElement ImmunizationLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:comm11:_Category:selectOneMenu']/div[3]/span")
private WebElement CategoryButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:comm11:_Category:selectOneMenu_1']")
private WebElement CategoryLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:comm11:_Template:selectOneMenu']/div[3]/span")
private WebElement TemplatesButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:comm11:_Template:selectOneMenu_1']")
private WebElement TemplatesLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:comm11:j_id_3_38f:0:_inpuText:inputText']")
private WebElement HeaderFooterTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:comm11:j_id_3_38f:1:_inpuText:inputText']")
private WebElement AddressTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:comm11:j_id_3_38f:2:_inpuText:inputText']")
private WebElement InvalidStatusTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:comm11:j_id_3_38f:3:_inpuText:inputText']")
private WebElement ConsentBoxTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:comm11:j_id_3_38f:4:_inpuText:inputText']")
private WebElement SuspensionDateTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:comm11:j_id_3_38f:5:_inpuText:inputText']")
private WebElement IncludeOIIDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:comm11:j_id_3_38v:0:paramDate_:dateInput_input']")
private WebElement ReturnDateTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:comm11:previewCommunicationBtn:commandButtonId']")
private WebElement PreviewReportButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:comm11:generateCommunicationBtn:commandButtonId']")
private WebElement SaveSendReportButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:generateLetterDialog']/div[1]/a/span")
private WebElement CloseCTWindowButton;

public void click_ForecastQueryLabel(){
ForecastQueryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ForecastQueryLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ForecastQueryLabel).click(ForecastQueryLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ForecastQueryLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ForecastQueryLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ForecastQueryLabel(){
return ForecastQueryLabel.getText();
}

public void assertText_ForecastQueryLabel(String expectedValue){
Assert.assertEquals(expectedValue, ForecastQueryLabel.getText());
}

public boolean verifyText_ForecastQueryLabel(String expectedValue){
if(ForecastQueryLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ForecastQueryLabel(String attributeName, String expectedValue){
if(ForecastQueryLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ForecastQueryLabel(){
try{
ForecastQueryLabel.isDisplayed();
return ForecastQueryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ForecastQueryLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ForecastQueryLabel).perform();
ForecastQueryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_DateTextBox(String expectedValue, long millis) throws Exception {
DateTextBox.clear();
if(expectedValue.trim().length()>0){
DateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateTextBox(){
DateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DateTextBox(){
DateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_DateTextBox(){
return DateTextBox.getAttribute("value");
}

public void assertText_DateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DateTextBox.getText());
}

public boolean verifyText_DateTextBox(String expectedValue){
if(DateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateTextBox(String attributeName, String expectedValue){
if(DateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateTextBox(){
try{
DateTextBox.isDisplayed();
return DateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DateTextBox).perform();
DateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_DOBFromTextBox(String expectedValue, long millis) throws Exception {
DOBFromTextBox.clear();
if(expectedValue.trim().length()>0){
DOBFromTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DOBFromTextBox(){
DOBFromTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DOBFromTextBox(){
DOBFromTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_DOBFromTextBox(){
return DOBFromTextBox.getAttribute("value");
}

public void assertText_DOBFromTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DOBFromTextBox.getText());
}

public boolean verifyText_DOBFromTextBox(String expectedValue){
if(DOBFromTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DOBFromTextBox(String attributeName, String expectedValue){
if(DOBFromTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DOBFromTextBox(){
try{
DOBFromTextBox.isDisplayed();
return DOBFromTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DOBFromTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DOBFromTextBox).perform();
DOBFromTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_DOBToTextBox(String expectedValue, long millis) throws Exception {
DOBToTextBox.clear();
if(expectedValue.trim().length()>0){
DOBToTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DOBToTextBox(){
DOBToTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DOBToTextBox(){
DOBToTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_DOBToTextBox(){
return DOBToTextBox.getAttribute("value");
}

public void assertText_DOBToTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DOBToTextBox.getText());
}

public boolean verifyText_DOBToTextBox(String expectedValue){
if(DOBToTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DOBToTextBox(String attributeName, String expectedValue){
if(DOBToTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DOBToTextBox(){
try{
DOBToTextBox.isDisplayed();
return DOBToTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DOBToTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DOBToTextBox).perform();
DOBToTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ByDiseaseRadioButton(String attributeName, String expectedValue){
if(ByDiseaseRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ByDiseaseRadioButton(){
try{
ByDiseaseRadioButton.isDisplayed();
return ByDiseaseRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ByDiseaseRadioButton(){
if(!ByDiseaseRadioButton.isSelected()){
ByDiseaseRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ByDiseaseRadioButton(){
return ByDiseaseRadioButton.isSelected();
}

public void click_ISPALabel(){
ISPALabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ISPALabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ISPALabel).click(ISPALabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ISPALabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ISPALabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ISPALabel(){
return ISPALabel.getText();
}

public void assertText_ISPALabel(String expectedValue){
Assert.assertEquals(expectedValue, ISPALabel.getText());
}

public boolean verifyText_ISPALabel(String expectedValue){
if(ISPALabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ISPALabel(String attributeName, String expectedValue){
if(ISPALabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ISPALabel(){
try{
ISPALabel.isDisplayed();
return ISPALabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ISPALabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ISPALabel).perform();
ISPALabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddAllButton(){
AddAllButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddAllButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddAllButton).click(AddAllButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddAllButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddAllButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddAllButton(String attributeName, String expectedValue){
if(AddAllButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddAllButton(){
try{
AddAllButton.isDisplayed();
return AddAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_GenerateClientListButton(){
GenerateClientListButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateClientListButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(GenerateClientListButton).click(GenerateClientListButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateClientListButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenerateClientListButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenerateClientListButton(String attributeName, String expectedValue){
if(GenerateClientListButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenerateClientListButton(){
try{
GenerateClientListButton.isDisplayed();
return GenerateClientListButton;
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

public void click_SaveQueryClientListButton(){
SaveQueryClientListButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveQueryClientListButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveQueryClientListButton).click(SaveQueryClientListButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveQueryClientListButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveQueryClientListButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveQueryClientListButton(String attributeName, String expectedValue){
if(SaveQueryClientListButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveQueryClientListButton(){
try{
SaveQueryClientListButton.isDisplayed();
return SaveQueryClientListButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveQueryClientListLabel(){
SaveQueryClientListLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveQueryClientListLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveQueryClientListLabel).click(SaveQueryClientListLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveQueryClientListLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveQueryClientListLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SaveQueryClientListLabel(){
return SaveQueryClientListLabel.getText();
}

public void assertText_SaveQueryClientListLabel(String expectedValue){
Assert.assertEquals(expectedValue, SaveQueryClientListLabel.getText());
}

public boolean verifyText_SaveQueryClientListLabel(String expectedValue){
if(SaveQueryClientListLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SaveQueryClientListLabel(String attributeName, String expectedValue){
if(SaveQueryClientListLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveQueryClientListLabel(){
try{
SaveQueryClientListLabel.isDisplayed();
return SaveQueryClientListLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SaveQueryClientListLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveQueryClientListLabel).perform();
SaveQueryClientListLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_QueryNameTextBox(String expectedValue, long millis) throws Exception {
QueryNameTextBox.clear();
if(expectedValue.trim().length()>0){
QueryNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_QueryNameTextBox(){
QueryNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QueryNameTextBox(){
QueryNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_QueryNameTextBox(){
return QueryNameTextBox.getAttribute("value");
}

public void assertText_QueryNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, QueryNameTextBox.getText());
}

public boolean verifyText_QueryNameTextBox(String expectedValue){
if(QueryNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_QueryNameTextBox(String attributeName, String expectedValue){
if(QueryNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_QueryNameTextBox(){
try{
QueryNameTextBox.isDisplayed();
return QueryNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_QueryNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(QueryNameTextBox).perform();
QueryNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QueryTypeButton(){
QueryTypeButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QueryTypeButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(QueryTypeButton).click(QueryTypeButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QueryTypeButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", QueryTypeButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_QueryTypeButton(String attributeName, String expectedValue){
if(QueryTypeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_QueryTypeButton(){
try{
QueryTypeButton.isDisplayed();
return QueryTypeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_QueryTypeLabel(){
QueryTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QueryTypeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(QueryTypeLabel).click(QueryTypeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QueryTypeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", QueryTypeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_QueryTypeLabel(){
return QueryTypeLabel.getText();
}

public void assertText_QueryTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, QueryTypeLabel.getText());
}

public boolean verifyText_QueryTypeLabel(String expectedValue){
if(QueryTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_QueryTypeLabel(String attributeName, String expectedValue){
if(QueryTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_QueryTypeLabel(){
try{
QueryTypeLabel.isDisplayed();
return QueryTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_QueryTypeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(QueryTypeLabel).perform();
QueryTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_InactivationDateTextBox(String expectedValue, long millis) throws Exception {
InactivationDateTextBox.clear();
if(expectedValue.trim().length()>0){
InactivationDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_InactivationDateTextBox(){
InactivationDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_InactivationDateTextBox(){
InactivationDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_InactivationDateTextBox(){
return InactivationDateTextBox.getAttribute("value");
}

public void assertText_InactivationDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, InactivationDateTextBox.getText());
}

public boolean verifyText_InactivationDateTextBox(String expectedValue){
if(InactivationDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InactivationDateTextBox(String attributeName, String expectedValue){
if(InactivationDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InactivationDateTextBox(){
try{
InactivationDateTextBox.isDisplayed();
return InactivationDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InactivationDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(InactivationDateTextBox).perform();
InactivationDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ClientListNameTextBox(String expectedValue, long millis) throws Exception {
ClientListNameTextBox.clear();
if(expectedValue.trim().length()>0){
ClientListNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ClientListNameTextBox(){
ClientListNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientListNameTextBox(){
ClientListNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ClientListNameTextBox(){
return ClientListNameTextBox.getAttribute("value");
}

public void assertText_ClientListNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ClientListNameTextBox.getText());
}

public boolean verifyText_ClientListNameTextBox(String expectedValue){
if(ClientListNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientListNameTextBox(String attributeName, String expectedValue){
if(ClientListNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientListNameTextBox(){
try{
ClientListNameTextBox.isDisplayed();
return ClientListNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientListNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientListNameTextBox).perform();
ClientListNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public void click_ListSavedLabel(){
ListSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ListSavedLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ListSavedLabel).click(ListSavedLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ListSavedLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ListSavedLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ListSavedLabel(){
return ListSavedLabel.getText();
}

public void assertText_ListSavedLabel(String expectedValue){
Assert.assertEquals(expectedValue, ListSavedLabel.getText());
}

public boolean verifyText_ListSavedLabel(String expectedValue){
if(ListSavedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ListSavedLabel(String attributeName, String expectedValue){
if(ListSavedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ListSavedLabel(){
try{
ListSavedLabel.isDisplayed();
return ListSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ListSavedLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ListSavedLabel).perform();
ListSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QueryIDLabel(){
QueryIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QueryIDLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(QueryIDLabel).click(QueryIDLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QueryIDLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", QueryIDLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_QueryIDLabel(){
return QueryIDLabel.getText();
}

public void assertText_QueryIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, QueryIDLabel.getText());
}

public boolean verifyText_QueryIDLabel(String expectedValue){
if(QueryIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_QueryIDLabel(String attributeName, String expectedValue){
if(QueryIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_QueryIDLabel(){
try{
QueryIDLabel.isDisplayed();
return QueryIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_QueryIDLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(QueryIDLabel).perform();
QueryIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchForecastQueryLabel(){
SearchForecastQueryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchForecastQueryLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchForecastQueryLabel).click(SearchForecastQueryLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchForecastQueryLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchForecastQueryLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SearchForecastQueryLabel(){
return SearchForecastQueryLabel.getText();
}

public void assertText_SearchForecastQueryLabel(String expectedValue){
Assert.assertEquals(expectedValue, SearchForecastQueryLabel.getText());
}

public boolean verifyText_SearchForecastQueryLabel(String expectedValue){
if(SearchForecastQueryLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchForecastQueryLabel(String attributeName, String expectedValue){
if(SearchForecastQueryLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchForecastQueryLabel(){
try{
SearchForecastQueryLabel.isDisplayed();
return SearchForecastQueryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchForecastQueryLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchForecastQueryLabel).perform();
SearchForecastQueryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_QueryIDTextBox(String expectedValue, long millis) throws Exception {
QueryIDTextBox.clear();
if(expectedValue.trim().length()>0){
QueryIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_QueryIDTextBox(){
QueryIDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QueryIDTextBox(){
QueryIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_QueryIDTextBox(){
return QueryIDTextBox.getAttribute("value");
}

public void assertText_QueryIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, QueryIDTextBox.getText());
}

public boolean verifyText_QueryIDTextBox(String expectedValue){
if(QueryIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_QueryIDTextBox(String attributeName, String expectedValue){
if(QueryIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_QueryIDTextBox(){
try{
QueryIDTextBox.isDisplayed();
return QueryIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_QueryIDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(QueryIDTextBox).perform();
QueryIDTextBox.click();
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

public void click_Total1Label(){
Total1Label.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Total1Label_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Total1Label).click(Total1Label).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Total1Label_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Total1Label);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_Total1Label(){
return Total1Label.getText();
}

public void assertText_Total1Label(String expectedValue){
Assert.assertEquals(expectedValue, Total1Label.getText());
}

public boolean verifyText_Total1Label(String expectedValue){
if(Total1Label.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Total1Label(String attributeName, String expectedValue){
if(Total1Label.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Total1Label(){
try{
Total1Label.isDisplayed();
return Total1Label;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_Total1Label(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Total1Label).perform();
Total1Label.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ExpandButton(){
ExpandButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ExpandButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ExpandButton).click(ExpandButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ExpandButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ExpandButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ExpandButton(String attributeName, String expectedValue){
if(ExpandButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExpandButton(){
try{
ExpandButton.isDisplayed();
return ExpandButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SelectListRadioButton(String attributeName, String expectedValue){
if(SelectListRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectListRadioButton(){
try{
SelectListRadioButton.isDisplayed();
return SelectListRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectListRadioButton(){
if(!SelectListRadioButton.isSelected()){
SelectListRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectListRadioButton(){
return SelectListRadioButton.isSelected();
}

public void click_GenerateDocumentButton(){
GenerateDocumentButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateDocumentButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(GenerateDocumentButton).click(GenerateDocumentButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateDocumentButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenerateDocumentButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenerateDocumentButton(String attributeName, String expectedValue){
if(GenerateDocumentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenerateDocumentButton(){
try{
GenerateDocumentButton.isDisplayed();
return GenerateDocumentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CommTemplatesLabel(){
CommTemplatesLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CommTemplatesLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CommTemplatesLabel).click(CommTemplatesLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CommTemplatesLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CommTemplatesLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CommTemplatesLabel(){
return CommTemplatesLabel.getText();
}

public void assertText_CommTemplatesLabel(String expectedValue){
Assert.assertEquals(expectedValue, CommTemplatesLabel.getText());
}

public boolean verifyText_CommTemplatesLabel(String expectedValue){
if(CommTemplatesLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CommTemplatesLabel(String attributeName, String expectedValue){
if(CommTemplatesLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CommTemplatesLabel(){
try{
CommTemplatesLabel.isDisplayed();
return CommTemplatesLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CommTemplatesLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CommTemplatesLabel).perform();
CommTemplatesLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EncounterGroupButton(){
EncounterGroupButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EncounterGroupButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EncounterGroupButton).click(EncounterGroupButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EncounterGroupButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EncounterGroupButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EncounterGroupButton(String attributeName, String expectedValue){
if(EncounterGroupButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EncounterGroupButton(){
try{
EncounterGroupButton.isDisplayed();
return EncounterGroupButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ImmunizationLabel(){
ImmunizationLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationLabel).click(ImmunizationLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationLabel(){
return ImmunizationLabel.getText();
}

public void assertText_ImmunizationLabel(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationLabel.getText());
}

public boolean verifyText_ImmunizationLabel(String expectedValue){
if(ImmunizationLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationLabel(String attributeName, String expectedValue){
if(ImmunizationLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationLabel(){
try{
ImmunizationLabel.isDisplayed();
return ImmunizationLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationLabel).perform();
ImmunizationLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CategoryButton(){
CategoryButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CategoryButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CategoryButton).click(CategoryButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CategoryButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CategoryButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CategoryButton(String attributeName, String expectedValue){
if(CategoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CategoryButton(){
try{
CategoryButton.isDisplayed();
return CategoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CategoryLabel(){
CategoryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CategoryLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CategoryLabel).click(CategoryLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CategoryLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CategoryLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CategoryLabel(){
return CategoryLabel.getText();
}

public void assertText_CategoryLabel(String expectedValue){
Assert.assertEquals(expectedValue, CategoryLabel.getText());
}

public boolean verifyText_CategoryLabel(String expectedValue){
if(CategoryLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CategoryLabel(String attributeName, String expectedValue){
if(CategoryLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CategoryLabel(){
try{
CategoryLabel.isDisplayed();
return CategoryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CategoryLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CategoryLabel).perform();
CategoryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_TemplatesButton(){
TemplatesButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_TemplatesButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(TemplatesButton).click(TemplatesButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_TemplatesButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TemplatesButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_TemplatesButton(String attributeName, String expectedValue){
if(TemplatesButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TemplatesButton(){
try{
TemplatesButton.isDisplayed();
return TemplatesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_TemplatesLabel(){
TemplatesLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_TemplatesLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(TemplatesLabel).click(TemplatesLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_TemplatesLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TemplatesLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_TemplatesLabel(){
return TemplatesLabel.getText();
}

public void assertText_TemplatesLabel(String expectedValue){
Assert.assertEquals(expectedValue, TemplatesLabel.getText());
}

public boolean verifyText_TemplatesLabel(String expectedValue){
if(TemplatesLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TemplatesLabel(String attributeName, String expectedValue){
if(TemplatesLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TemplatesLabel(){
try{
TemplatesLabel.isDisplayed();
return TemplatesLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TemplatesLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(TemplatesLabel).perform();
TemplatesLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_HeaderFooterTextBox(String expectedValue, long millis) throws Exception {
HeaderFooterTextBox.clear();
if(expectedValue.trim().length()>0){
HeaderFooterTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HeaderFooterTextBox(){
HeaderFooterTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HeaderFooterTextBox(){
HeaderFooterTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HeaderFooterTextBox(){
return HeaderFooterTextBox.getAttribute("value");
}

public void assertText_HeaderFooterTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HeaderFooterTextBox.getText());
}

public boolean verifyText_HeaderFooterTextBox(String expectedValue){
if(HeaderFooterTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HeaderFooterTextBox(String attributeName, String expectedValue){
if(HeaderFooterTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HeaderFooterTextBox(){
try{
HeaderFooterTextBox.isDisplayed();
return HeaderFooterTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HeaderFooterTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HeaderFooterTextBox).perform();
HeaderFooterTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_AddressTextBox(String expectedValue, long millis) throws Exception {
AddressTextBox.clear();
if(expectedValue.trim().length()>0){
AddressTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddressTextBox(){
AddressTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddressTextBox(){
AddressTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_AddressTextBox(){
return AddressTextBox.getAttribute("value");
}

public void assertText_AddressTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddressTextBox.getText());
}

public boolean verifyText_AddressTextBox(String expectedValue){
if(AddressTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddressTextBox(String attributeName, String expectedValue){
if(AddressTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressTextBox(){
try{
AddressTextBox.isDisplayed();
return AddressTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddressTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddressTextBox).perform();
AddressTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_InvalidStatusTextBox(String expectedValue, long millis) throws Exception {
InvalidStatusTextBox.clear();
if(expectedValue.trim().length()>0){
InvalidStatusTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_InvalidStatusTextBox(){
InvalidStatusTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_InvalidStatusTextBox(){
InvalidStatusTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_InvalidStatusTextBox(){
return InvalidStatusTextBox.getAttribute("value");
}

public void assertText_InvalidStatusTextBox(String expectedValue){
Assert.assertEquals(expectedValue, InvalidStatusTextBox.getText());
}

public boolean verifyText_InvalidStatusTextBox(String expectedValue){
if(InvalidStatusTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InvalidStatusTextBox(String attributeName, String expectedValue){
if(InvalidStatusTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InvalidStatusTextBox(){
try{
InvalidStatusTextBox.isDisplayed();
return InvalidStatusTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InvalidStatusTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(InvalidStatusTextBox).perform();
InvalidStatusTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ConsentBoxTextBox(String expectedValue, long millis) throws Exception {
ConsentBoxTextBox.clear();
if(expectedValue.trim().length()>0){
ConsentBoxTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ConsentBoxTextBox(){
ConsentBoxTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConsentBoxTextBox(){
ConsentBoxTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ConsentBoxTextBox(){
return ConsentBoxTextBox.getAttribute("value");
}

public void assertText_ConsentBoxTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ConsentBoxTextBox.getText());
}

public boolean verifyText_ConsentBoxTextBox(String expectedValue){
if(ConsentBoxTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ConsentBoxTextBox(String attributeName, String expectedValue){
if(ConsentBoxTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConsentBoxTextBox(){
try{
ConsentBoxTextBox.isDisplayed();
return ConsentBoxTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ConsentBoxTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ConsentBoxTextBox).perform();
ConsentBoxTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_SuspensionDateTextBox(String expectedValue, long millis) throws Exception {
SuspensionDateTextBox.clear();
if(expectedValue.trim().length()>0){
SuspensionDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SuspensionDateTextBox(){
SuspensionDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SuspensionDateTextBox(){
SuspensionDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SuspensionDateTextBox(){
return SuspensionDateTextBox.getAttribute("value");
}

public void assertText_SuspensionDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SuspensionDateTextBox.getText());
}

public boolean verifyText_SuspensionDateTextBox(String expectedValue){
if(SuspensionDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SuspensionDateTextBox(String attributeName, String expectedValue){
if(SuspensionDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SuspensionDateTextBox(){
try{
SuspensionDateTextBox.isDisplayed();
return SuspensionDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SuspensionDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SuspensionDateTextBox).perform();
SuspensionDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_IncludeOIIDTextBox(String expectedValue, long millis) throws Exception {
IncludeOIIDTextBox.clear();
if(expectedValue.trim().length()>0){
IncludeOIIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_IncludeOIIDTextBox(){
IncludeOIIDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_IncludeOIIDTextBox(){
IncludeOIIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_IncludeOIIDTextBox(){
return IncludeOIIDTextBox.getAttribute("value");
}

public void assertText_IncludeOIIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, IncludeOIIDTextBox.getText());
}

public boolean verifyText_IncludeOIIDTextBox(String expectedValue){
if(IncludeOIIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_IncludeOIIDTextBox(String attributeName, String expectedValue){
if(IncludeOIIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_IncludeOIIDTextBox(){
try{
IncludeOIIDTextBox.isDisplayed();
return IncludeOIIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_IncludeOIIDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(IncludeOIIDTextBox).perform();
IncludeOIIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ReturnDateTextBox(String expectedValue, long millis) throws Exception {
ReturnDateTextBox.clear();
if(expectedValue.trim().length()>0){
ReturnDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ReturnDateTextBox(){
ReturnDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnDateTextBox(){
ReturnDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ReturnDateTextBox(){
return ReturnDateTextBox.getAttribute("value");
}

public void assertText_ReturnDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ReturnDateTextBox.getText());
}

public boolean verifyText_ReturnDateTextBox(String expectedValue){
if(ReturnDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReturnDateTextBox(String attributeName, String expectedValue){
if(ReturnDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnDateTextBox(){
try{
ReturnDateTextBox.isDisplayed();
return ReturnDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReturnDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnDateTextBox).perform();
ReturnDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PreviewReportButton(){
PreviewReportButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PreviewReportButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PreviewReportButton).click(PreviewReportButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PreviewReportButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PreviewReportButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PreviewReportButton(String attributeName, String expectedValue){
if(PreviewReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PreviewReportButton(){
try{
PreviewReportButton.isDisplayed();
return PreviewReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveSendReportButton(){
SaveSendReportButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveSendReportButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveSendReportButton).click(SaveSendReportButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveSendReportButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveSendReportButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveSendReportButton(String attributeName, String expectedValue){
if(SaveSendReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveSendReportButton(){
try{
SaveSendReportButton.isDisplayed();
return SaveSendReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CloseCTWindowButton(){
CloseCTWindowButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CloseCTWindowButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CloseCTWindowButton).click(CloseCTWindowButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CloseCTWindowButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CloseCTWindowButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CloseCTWindowButton(String attributeName, String expectedValue){
if(CloseCTWindowButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CloseCTWindowButton(){
try{
CloseCTWindowButton.isDisplayed();
return CloseCTWindowButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
