package pageObjects.REACT;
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

public class SearchCreateClient extends  pageObjects.BasePage {

public static final String PAGE = "REACT.SearchCreateClient";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_REACTIMM.json";

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GuidedWorkflowLabel")
private WebElement GuidedWorkflowLabel;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchCreateClientLabel")
private WebElement SearchCreateClientLabel;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientDetailsLabel")
private WebElement ClientDetailsLabel;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationProfileLabel")
private WebElement ImmunizationProfileLabel;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectImmunizationEventLabel")
private WebElement SelectImmunizationEventLabel;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SpecifyAgentsLabel")
private WebElement SpecifyAgentsLabel;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RecordConsentLabel")
private WebElement RecordConsentLabel;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DoseInformationLabel")
private WebElement DoseInformationLabel;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PreviousButton")
private WebElement PreviousButton;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NextButton")
private WebElement NextButton;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HCNLabel")
private WebElement HCNLabel;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HCNTextBox")
private WebElement HCNTextBox;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdvancedSearchLink")
private WebElement AdvancedSearchLink;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastNameTextBox")
private WebElement LastNameTextBox;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstNameTextBox")
private WebElement FirstNameTextBox;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MiddleNameTextBox")
private WebElement MiddleNameTextBox;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DOBTextBox")
private WebElement DOBTextBox;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenderTextBox")
private WebElement GenderTextBox;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PhoneCountryNameTextBox")
private WebElement PhoneCountryNameTextBox;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PhoneCountryCodeTextBox")
private WebElement PhoneCountryCodeTextBox;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PhoneNumberTextBox")
private WebElement PhoneNumberTextBox;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PhoneExtTextBox")
private WebElement PhoneExtTextBox;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PostalCodeTextBox")
private WebElement PostalCodeTextBox;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientIDTypeTextBox")
private WebElement ClientIDTypeTextBox;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "IdentifierTextBox")
private WebElement IdentifierTextBox;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdvancedSearchButton")
private WebElement AdvancedSearchButton;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateClientButton")
private WebElement CreateClientButton;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchResultsLabel")
private WebElement SearchResultsLabel;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTableClientIDLabel")
private WebElement SearchTableClientIDLabel;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTableClientID_row1Label")
private WebElement SearchTableClientID_row1Label;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTableHCNLabel")
private WebElement SearchTableHCNLabel;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTableHCN_row1Label")
private WebElement SearchTableHCN_row1Label;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTableLastNameLabel")
private WebElement SearchTableLastNameLabel;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTableLastName_row1Label")
private WebElement SearchTableLastName_row1Label;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTableFirstNameLabel")
private WebElement SearchTableFirstNameLabel;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTableFirstName_row1Label")
private WebElement SearchTableFirstName_row1Label;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTableMiddleNameLabel")
private WebElement SearchTableMiddleNameLabel;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTableMiddleName_row1Label")
private WebElement SearchTableMiddleName_row1Label;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTableGenderLabel")
private WebElement SearchTableGenderLabel;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTableGender_row1Label")
private WebElement SearchTableGender_row1Label;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTableDOBLabel")
private WebElement SearchTableDOBLabel;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTableDOB_row1Label")
private WebElement SearchTableDOB_row1Label;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTablePostalCodeLabel")
private WebElement SearchTablePostalCodeLabel;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTablePostalCode_row1Label")
private WebElement SearchTablePostalCode_row1Label;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTablePhoneNumberLabel")
private WebElement SearchTablePhoneNumberLabel;

@SearchWith (inPage = SearchCreateClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTablePhoneNumber_row1Label")
private WebElement SearchTablePhoneNumber_row1Label;

public void click_GuidedWorkflowLabel(Properties properties){
GuidedWorkflowLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GuidedWorkflowLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GuidedWorkflowLabel).click(GuidedWorkflowLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GuidedWorkflowLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GuidedWorkflowLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_GuidedWorkflowLabel(){
return GuidedWorkflowLabel.getText();
}

public void assertText_GuidedWorkflowLabel(String expectedValue){
Assert.assertEquals(expectedValue, GuidedWorkflowLabel.getText());
}

public boolean verifyText_GuidedWorkflowLabel(String expectedValue){
if(GuidedWorkflowLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_GuidedWorkflowLabel(String attributeName, String expectedValue){
if(GuidedWorkflowLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GuidedWorkflowLabel(WebDriver driver, Properties properties){
if (getElement_GuidedWorkflowLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "GuidedWorkflowLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GuidedWorkflowLabel(driver, properties)==null) return null;
}
GuidedWorkflowLabel.isDisplayed();
return GuidedWorkflowLabel;
}

public WebElement verifyEnabled_GuidedWorkflowLabel(Properties properties) throws Exception {
try{
GuidedWorkflowLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GuidedWorkflowLabel.isEnabled()) {
throw new Exception("GuidedWorkflowLabel is not Enabled");
}
return GuidedWorkflowLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GuidedWorkflowLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "GuidedWorkflowLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_GuidedWorkflowLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GuidedWorkflowLabel).perform();
GuidedWorkflowLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchCreateClientLabel(Properties properties){
SearchCreateClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchCreateClientLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchCreateClientLabel).click(SearchCreateClientLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchCreateClientLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchCreateClientLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchCreateClientLabel(){
return SearchCreateClientLabel.getText();
}

public void assertText_SearchCreateClientLabel(String expectedValue){
Assert.assertEquals(expectedValue, SearchCreateClientLabel.getText());
}

public boolean verifyText_SearchCreateClientLabel(String expectedValue){
if(SearchCreateClientLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchCreateClientLabel(String attributeName, String expectedValue){
if(SearchCreateClientLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchCreateClientLabel(WebDriver driver, Properties properties){
if (getElement_SearchCreateClientLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "SearchCreateClientLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchCreateClientLabel(driver, properties)==null) return null;
}
SearchCreateClientLabel.isDisplayed();
return SearchCreateClientLabel;
}

public WebElement verifyEnabled_SearchCreateClientLabel(Properties properties) throws Exception {
try{
SearchCreateClientLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchCreateClientLabel.isEnabled()) {
throw new Exception("SearchCreateClientLabel is not Enabled");
}
return SearchCreateClientLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchCreateClientLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "SearchCreateClientLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchCreateClientLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchCreateClientLabel).perform();
SearchCreateClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientDetailsLabel(Properties properties){
ClientDetailsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientDetailsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientDetailsLabel).click(ClientDetailsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientDetailsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientDetailsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientDetailsLabel(){
return ClientDetailsLabel.getText();
}

public void assertText_ClientDetailsLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientDetailsLabel.getText());
}

public boolean verifyText_ClientDetailsLabel(String expectedValue){
if(ClientDetailsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientDetailsLabel(String attributeName, String expectedValue){
if(ClientDetailsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientDetailsLabel(WebDriver driver, Properties properties){
if (getElement_ClientDetailsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "ClientDetailsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientDetailsLabel(driver, properties)==null) return null;
}
ClientDetailsLabel.isDisplayed();
return ClientDetailsLabel;
}

public WebElement verifyEnabled_ClientDetailsLabel(Properties properties) throws Exception {
try{
ClientDetailsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientDetailsLabel.isEnabled()) {
throw new Exception("ClientDetailsLabel is not Enabled");
}
return ClientDetailsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientDetailsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "ClientDetailsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientDetailsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientDetailsLabel).perform();
ClientDetailsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationProfileLabel(Properties properties){
ImmunizationProfileLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationProfileLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationProfileLabel).click(ImmunizationProfileLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationProfileLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationProfileLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationProfileLabel(){
return ImmunizationProfileLabel.getText();
}

public void assertText_ImmunizationProfileLabel(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationProfileLabel.getText());
}

public boolean verifyText_ImmunizationProfileLabel(String expectedValue){
if(ImmunizationProfileLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationProfileLabel(String attributeName, String expectedValue){
if(ImmunizationProfileLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationProfileLabel(WebDriver driver, Properties properties){
if (getElement_ImmunizationProfileLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "ImmunizationProfileLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizationProfileLabel(driver, properties)==null) return null;
}
ImmunizationProfileLabel.isDisplayed();
return ImmunizationProfileLabel;
}

public WebElement verifyEnabled_ImmunizationProfileLabel(Properties properties) throws Exception {
try{
ImmunizationProfileLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizationProfileLabel.isEnabled()) {
throw new Exception("ImmunizationProfileLabel is not Enabled");
}
return ImmunizationProfileLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizationProfileLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "ImmunizationProfileLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationProfileLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationProfileLabel).perform();
ImmunizationProfileLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectImmunizationEventLabel(Properties properties){
SelectImmunizationEventLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectImmunizationEventLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SelectImmunizationEventLabel).click(SelectImmunizationEventLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectImmunizationEventLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SelectImmunizationEventLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SelectImmunizationEventLabel(){
return SelectImmunizationEventLabel.getText();
}

public void assertText_SelectImmunizationEventLabel(String expectedValue){
Assert.assertEquals(expectedValue, SelectImmunizationEventLabel.getText());
}

public boolean verifyText_SelectImmunizationEventLabel(String expectedValue){
if(SelectImmunizationEventLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SelectImmunizationEventLabel(String attributeName, String expectedValue){
if(SelectImmunizationEventLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectImmunizationEventLabel(WebDriver driver, Properties properties){
if (getElement_SelectImmunizationEventLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "SelectImmunizationEventLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectImmunizationEventLabel(driver, properties)==null) return null;
}
SelectImmunizationEventLabel.isDisplayed();
return SelectImmunizationEventLabel;
}

public WebElement verifyEnabled_SelectImmunizationEventLabel(Properties properties) throws Exception {
try{
SelectImmunizationEventLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectImmunizationEventLabel.isEnabled()) {
throw new Exception("SelectImmunizationEventLabel is not Enabled");
}
return SelectImmunizationEventLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectImmunizationEventLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "SelectImmunizationEventLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SelectImmunizationEventLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SelectImmunizationEventLabel).perform();
SelectImmunizationEventLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SpecifyAgentsLabel(Properties properties){
SpecifyAgentsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SpecifyAgentsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SpecifyAgentsLabel).click(SpecifyAgentsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SpecifyAgentsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SpecifyAgentsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SpecifyAgentsLabel(){
return SpecifyAgentsLabel.getText();
}

public void assertText_SpecifyAgentsLabel(String expectedValue){
Assert.assertEquals(expectedValue, SpecifyAgentsLabel.getText());
}

public boolean verifyText_SpecifyAgentsLabel(String expectedValue){
if(SpecifyAgentsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SpecifyAgentsLabel(String attributeName, String expectedValue){
if(SpecifyAgentsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SpecifyAgentsLabel(WebDriver driver, Properties properties){
if (getElement_SpecifyAgentsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "SpecifyAgentsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SpecifyAgentsLabel(driver, properties)==null) return null;
}
SpecifyAgentsLabel.isDisplayed();
return SpecifyAgentsLabel;
}

public WebElement verifyEnabled_SpecifyAgentsLabel(Properties properties) throws Exception {
try{
SpecifyAgentsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SpecifyAgentsLabel.isEnabled()) {
throw new Exception("SpecifyAgentsLabel is not Enabled");
}
return SpecifyAgentsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SpecifyAgentsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "SpecifyAgentsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SpecifyAgentsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SpecifyAgentsLabel).perform();
SpecifyAgentsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "RecordConsentLabel");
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
return waitForObject(driver, properties, SearchCreateClient.PAGE, "RecordConsentLabel");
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

public void click_DoseInformationLabel(Properties properties){
DoseInformationLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DoseInformationLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DoseInformationLabel).click(DoseInformationLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DoseInformationLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DoseInformationLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DoseInformationLabel(){
return DoseInformationLabel.getText();
}

public void assertText_DoseInformationLabel(String expectedValue){
Assert.assertEquals(expectedValue, DoseInformationLabel.getText());
}

public boolean verifyText_DoseInformationLabel(String expectedValue){
if(DoseInformationLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DoseInformationLabel(String attributeName, String expectedValue){
if(DoseInformationLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DoseInformationLabel(WebDriver driver, Properties properties){
if (getElement_DoseInformationLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "DoseInformationLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DoseInformationLabel(driver, properties)==null) return null;
}
DoseInformationLabel.isDisplayed();
return DoseInformationLabel;
}

public WebElement verifyEnabled_DoseInformationLabel(Properties properties) throws Exception {
try{
DoseInformationLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DoseInformationLabel.isEnabled()) {
throw new Exception("DoseInformationLabel is not Enabled");
}
return DoseInformationLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DoseInformationLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "DoseInformationLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DoseInformationLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DoseInformationLabel).perform();
DoseInformationLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PreviousButton(Properties properties){
PreviousButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PreviousButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PreviousButton).click(PreviousButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PreviousButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PreviousButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PreviousButton(String attributeName, String expectedValue){
if(PreviousButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PreviousButton(WebDriver driver, Properties properties){
if (getElement_PreviousButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "PreviousButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PreviousButton(driver, properties)==null) return null;
}
PreviousButton.isDisplayed();
return PreviousButton;
}

public WebElement verifyEnabled_PreviousButton(Properties properties) throws Exception {
try{
PreviousButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PreviousButton.isEnabled()) {
throw new Exception("PreviousButton is not Enabled");
}
return PreviousButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PreviousButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "PreviousButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NextButton(Properties properties){
NextButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NextButton).click(NextButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NextButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NextButton(String attributeName, String expectedValue){
if(NextButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NextButton(WebDriver driver, Properties properties){
if (getElement_NextButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "NextButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NextButton(driver, properties)==null) return null;
}
NextButton.isDisplayed();
return NextButton;
}

public WebElement verifyEnabled_NextButton(Properties properties) throws Exception {
try{
NextButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NextButton.isEnabled()) {
throw new Exception("NextButton is not Enabled");
}
return NextButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NextButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "NextButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_HCNLabel(Properties properties){
HCNLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HCNLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HCNLabel).click(HCNLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HCNLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HCNLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HCNLabel(){
return HCNLabel.getText();
}

public void assertText_HCNLabel(String expectedValue){
Assert.assertEquals(expectedValue, HCNLabel.getText());
}

public boolean verifyText_HCNLabel(String expectedValue){
if(HCNLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HCNLabel(String attributeName, String expectedValue){
if(HCNLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HCNLabel(WebDriver driver, Properties properties){
if (getElement_HCNLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "HCNLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HCNLabel(driver, properties)==null) return null;
}
HCNLabel.isDisplayed();
return HCNLabel;
}

public WebElement verifyEnabled_HCNLabel(Properties properties) throws Exception {
try{
HCNLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HCNLabel.isEnabled()) {
throw new Exception("HCNLabel is not Enabled");
}
return HCNLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HCNLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "HCNLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HCNLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HCNLabel).perform();
HCNLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_HCNTextBox(String expectedValue, long millis) throws Exception {
HCNTextBox.clear();
if(expectedValue.trim().length()>0){
HCNTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HCNTextBox(Properties properties){
HCNTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HCNTextBox(Properties properties){
HCNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HCNTextBox(){
return HCNTextBox.getAttribute("value");
}

public void assertText_HCNTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HCNTextBox.getText());
}

public boolean verifyText_HCNTextBox(String expectedValue){
if(HCNTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HCNTextBox(String attributeName, String expectedValue){
if(HCNTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HCNTextBox(WebDriver driver, Properties properties){
if (getElement_HCNTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "HCNTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HCNTextBox(driver, properties)==null) return null;
}
HCNTextBox.isDisplayed();
return HCNTextBox;
}

public WebElement verifyEnabled_HCNTextBox(Properties properties) throws Exception {
try{
HCNTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HCNTextBox.isEnabled()) {
throw new Exception("HCNTextBox is not Enabled");
}
return HCNTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HCNTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "HCNTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HCNTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HCNTextBox).perform();
HCNTextBox.click();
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
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "SearchButton");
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
return waitForObject(driver, properties, SearchCreateClient.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AdvancedSearchLink(Properties properties){
AdvancedSearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdvancedSearchLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdvancedSearchLink).click(AdvancedSearchLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdvancedSearchLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AdvancedSearchLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AdvancedSearchLink(){
return AdvancedSearchLink.getText();
}

public void assertText_AdvancedSearchLink(String expectedValue){
Assert.assertEquals(expectedValue, AdvancedSearchLink.getText());
}

public boolean verifyText_AdvancedSearchLink(String expectedValue){
if(AdvancedSearchLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AdvancedSearchLink(String attributeName, String expectedValue){
if(AdvancedSearchLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdvancedSearchLink(WebDriver driver, Properties properties){
if (getElement_AdvancedSearchLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "AdvancedSearchLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdvancedSearchLink(driver, properties)==null) return null;
}
AdvancedSearchLink.isDisplayed();
return AdvancedSearchLink;
}

public WebElement verifyEnabled_AdvancedSearchLink(Properties properties) throws Exception {
try{
AdvancedSearchLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdvancedSearchLink.isEnabled()) {
throw new Exception("AdvancedSearchLink is not Enabled");
}
return AdvancedSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdvancedSearchLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "AdvancedSearchLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AdvancedSearchLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdvancedSearchLink).perform();
AdvancedSearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "LastNameTextBox");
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
return waitForObject(driver, properties, SearchCreateClient.PAGE, "LastNameTextBox");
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
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "FirstNameTextBox");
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
return waitForObject(driver, properties, SearchCreateClient.PAGE, "FirstNameTextBox");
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

public void fill_MiddleNameTextBox(String expectedValue, long millis) throws Exception {
MiddleNameTextBox.clear();
if(expectedValue.trim().length()>0){
MiddleNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_MiddleNameTextBox(Properties properties){
MiddleNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MiddleNameTextBox(Properties properties){
MiddleNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_MiddleNameTextBox(){
return MiddleNameTextBox.getAttribute("value");
}

public void assertText_MiddleNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, MiddleNameTextBox.getText());
}

public boolean verifyText_MiddleNameTextBox(String expectedValue){
if(MiddleNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MiddleNameTextBox(String attributeName, String expectedValue){
if(MiddleNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MiddleNameTextBox(WebDriver driver, Properties properties){
if (getElement_MiddleNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "MiddleNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MiddleNameTextBox(driver, properties)==null) return null;
}
MiddleNameTextBox.isDisplayed();
return MiddleNameTextBox;
}

public WebElement verifyEnabled_MiddleNameTextBox(Properties properties) throws Exception {
try{
MiddleNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MiddleNameTextBox.isEnabled()) {
throw new Exception("MiddleNameTextBox is not Enabled");
}
return MiddleNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MiddleNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "MiddleNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MiddleNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MiddleNameTextBox).perform();
MiddleNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "DOBTextBox");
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
return waitForObject(driver, properties, SearchCreateClient.PAGE, "DOBTextBox");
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

public void fill_GenderTextBox(String expectedValue, long millis) throws Exception {
GenderTextBox.clear();
if(expectedValue.trim().length()>0){
GenderTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_GenderTextBox(Properties properties){
GenderTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderTextBox(Properties properties){
GenderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_GenderTextBox(){
return GenderTextBox.getAttribute("value");
}

public void assertText_GenderTextBox(String expectedValue){
Assert.assertEquals(expectedValue, GenderTextBox.getText());
}

public boolean verifyText_GenderTextBox(String expectedValue){
if(GenderTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_GenderTextBox(String attributeName, String expectedValue){
if(GenderTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenderTextBox(WebDriver driver, Properties properties){
if (getElement_GenderTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "GenderTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GenderTextBox(driver, properties)==null) return null;
}
GenderTextBox.isDisplayed();
return GenderTextBox;
}

public WebElement verifyEnabled_GenderTextBox(Properties properties) throws Exception {
try{
GenderTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GenderTextBox.isEnabled()) {
throw new Exception("GenderTextBox is not Enabled");
}
return GenderTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenderTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "GenderTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_GenderTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GenderTextBox).perform();
GenderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PhoneCountryNameTextBox(String expectedValue, long millis) throws Exception {
PhoneCountryNameTextBox.clear();
if(expectedValue.trim().length()>0){
PhoneCountryNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PhoneCountryNameTextBox(Properties properties){
PhoneCountryNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PhoneCountryNameTextBox(Properties properties){
PhoneCountryNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PhoneCountryNameTextBox(){
return PhoneCountryNameTextBox.getAttribute("value");
}

public void assertText_PhoneCountryNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PhoneCountryNameTextBox.getText());
}

public boolean verifyText_PhoneCountryNameTextBox(String expectedValue){
if(PhoneCountryNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PhoneCountryNameTextBox(String attributeName, String expectedValue){
if(PhoneCountryNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PhoneCountryNameTextBox(WebDriver driver, Properties properties){
if (getElement_PhoneCountryNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "PhoneCountryNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PhoneCountryNameTextBox(driver, properties)==null) return null;
}
PhoneCountryNameTextBox.isDisplayed();
return PhoneCountryNameTextBox;
}

public WebElement verifyEnabled_PhoneCountryNameTextBox(Properties properties) throws Exception {
try{
PhoneCountryNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PhoneCountryNameTextBox.isEnabled()) {
throw new Exception("PhoneCountryNameTextBox is not Enabled");
}
return PhoneCountryNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PhoneCountryNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "PhoneCountryNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PhoneCountryNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PhoneCountryNameTextBox).perform();
PhoneCountryNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PhoneCountryCodeTextBox(String expectedValue, long millis) throws Exception {
PhoneCountryCodeTextBox.clear();
if(expectedValue.trim().length()>0){
PhoneCountryCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PhoneCountryCodeTextBox(Properties properties){
PhoneCountryCodeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PhoneCountryCodeTextBox(Properties properties){
PhoneCountryCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PhoneCountryCodeTextBox(){
return PhoneCountryCodeTextBox.getAttribute("value");
}

public void assertText_PhoneCountryCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PhoneCountryCodeTextBox.getText());
}

public boolean verifyText_PhoneCountryCodeTextBox(String expectedValue){
if(PhoneCountryCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PhoneCountryCodeTextBox(String attributeName, String expectedValue){
if(PhoneCountryCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PhoneCountryCodeTextBox(WebDriver driver, Properties properties){
if (getElement_PhoneCountryCodeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "PhoneCountryCodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PhoneCountryCodeTextBox(driver, properties)==null) return null;
}
PhoneCountryCodeTextBox.isDisplayed();
return PhoneCountryCodeTextBox;
}

public WebElement verifyEnabled_PhoneCountryCodeTextBox(Properties properties) throws Exception {
try{
PhoneCountryCodeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PhoneCountryCodeTextBox.isEnabled()) {
throw new Exception("PhoneCountryCodeTextBox is not Enabled");
}
return PhoneCountryCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PhoneCountryCodeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "PhoneCountryCodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PhoneCountryCodeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PhoneCountryCodeTextBox).perform();
PhoneCountryCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PhoneNumberTextBox(String expectedValue, long millis) throws Exception {
PhoneNumberTextBox.clear();
if(expectedValue.trim().length()>0){
PhoneNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PhoneNumberTextBox(Properties properties){
PhoneNumberTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PhoneNumberTextBox(Properties properties){
PhoneNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PhoneNumberTextBox(){
return PhoneNumberTextBox.getAttribute("value");
}

public void assertText_PhoneNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PhoneNumberTextBox.getText());
}

public boolean verifyText_PhoneNumberTextBox(String expectedValue){
if(PhoneNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PhoneNumberTextBox(String attributeName, String expectedValue){
if(PhoneNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PhoneNumberTextBox(WebDriver driver, Properties properties){
if (getElement_PhoneNumberTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "PhoneNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PhoneNumberTextBox(driver, properties)==null) return null;
}
PhoneNumberTextBox.isDisplayed();
return PhoneNumberTextBox;
}

public WebElement verifyEnabled_PhoneNumberTextBox(Properties properties) throws Exception {
try{
PhoneNumberTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PhoneNumberTextBox.isEnabled()) {
throw new Exception("PhoneNumberTextBox is not Enabled");
}
return PhoneNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PhoneNumberTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "PhoneNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PhoneNumberTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PhoneNumberTextBox).perform();
PhoneNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PhoneExtTextBox(String expectedValue, long millis) throws Exception {
PhoneExtTextBox.clear();
if(expectedValue.trim().length()>0){
PhoneExtTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PhoneExtTextBox(Properties properties){
PhoneExtTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PhoneExtTextBox(Properties properties){
PhoneExtTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PhoneExtTextBox(){
return PhoneExtTextBox.getAttribute("value");
}

public void assertText_PhoneExtTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PhoneExtTextBox.getText());
}

public boolean verifyText_PhoneExtTextBox(String expectedValue){
if(PhoneExtTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PhoneExtTextBox(String attributeName, String expectedValue){
if(PhoneExtTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PhoneExtTextBox(WebDriver driver, Properties properties){
if (getElement_PhoneExtTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "PhoneExtTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PhoneExtTextBox(driver, properties)==null) return null;
}
PhoneExtTextBox.isDisplayed();
return PhoneExtTextBox;
}

public WebElement verifyEnabled_PhoneExtTextBox(Properties properties) throws Exception {
try{
PhoneExtTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PhoneExtTextBox.isEnabled()) {
throw new Exception("PhoneExtTextBox is not Enabled");
}
return PhoneExtTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PhoneExtTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "PhoneExtTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PhoneExtTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PhoneExtTextBox).perform();
PhoneExtTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PostalCodeTextBox(String expectedValue, long millis) throws Exception {
PostalCodeTextBox.clear();
if(expectedValue.trim().length()>0){
PostalCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PostalCodeTextBox(Properties properties){
PostalCodeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PostalCodeTextBox(Properties properties){
PostalCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PostalCodeTextBox(){
return PostalCodeTextBox.getAttribute("value");
}

public void assertText_PostalCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PostalCodeTextBox.getText());
}

public boolean verifyText_PostalCodeTextBox(String expectedValue){
if(PostalCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PostalCodeTextBox(String attributeName, String expectedValue){
if(PostalCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PostalCodeTextBox(WebDriver driver, Properties properties){
if (getElement_PostalCodeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "PostalCodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PostalCodeTextBox(driver, properties)==null) return null;
}
PostalCodeTextBox.isDisplayed();
return PostalCodeTextBox;
}

public WebElement verifyEnabled_PostalCodeTextBox(Properties properties) throws Exception {
try{
PostalCodeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PostalCodeTextBox.isEnabled()) {
throw new Exception("PostalCodeTextBox is not Enabled");
}
return PostalCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PostalCodeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "PostalCodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PostalCodeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PostalCodeTextBox).perform();
PostalCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ClientIDTypeTextBox(String expectedValue, long millis) throws Exception {
ClientIDTypeTextBox.clear();
if(expectedValue.trim().length()>0){
ClientIDTypeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ClientIDTypeTextBox(Properties properties){
ClientIDTypeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientIDTypeTextBox(Properties properties){
ClientIDTypeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientIDTypeTextBox(){
return ClientIDTypeTextBox.getAttribute("value");
}

public void assertText_ClientIDTypeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ClientIDTypeTextBox.getText());
}

public boolean verifyText_ClientIDTypeTextBox(String expectedValue){
if(ClientIDTypeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientIDTypeTextBox(String attributeName, String expectedValue){
if(ClientIDTypeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientIDTypeTextBox(WebDriver driver, Properties properties){
if (getElement_ClientIDTypeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "ClientIDTypeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientIDTypeTextBox(driver, properties)==null) return null;
}
ClientIDTypeTextBox.isDisplayed();
return ClientIDTypeTextBox;
}

public WebElement verifyEnabled_ClientIDTypeTextBox(Properties properties) throws Exception {
try{
ClientIDTypeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientIDTypeTextBox.isEnabled()) {
throw new Exception("ClientIDTypeTextBox is not Enabled");
}
return ClientIDTypeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientIDTypeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "ClientIDTypeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientIDTypeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientIDTypeTextBox).perform();
ClientIDTypeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_IdentifierTextBox(String expectedValue, long millis) throws Exception {
IdentifierTextBox.clear();
if(expectedValue.trim().length()>0){
IdentifierTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_IdentifierTextBox(Properties properties){
IdentifierTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IdentifierTextBox(Properties properties){
IdentifierTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_IdentifierTextBox(){
return IdentifierTextBox.getAttribute("value");
}

public void assertText_IdentifierTextBox(String expectedValue){
Assert.assertEquals(expectedValue, IdentifierTextBox.getText());
}

public boolean verifyText_IdentifierTextBox(String expectedValue){
if(IdentifierTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_IdentifierTextBox(String attributeName, String expectedValue){
if(IdentifierTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_IdentifierTextBox(WebDriver driver, Properties properties){
if (getElement_IdentifierTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "IdentifierTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_IdentifierTextBox(driver, properties)==null) return null;
}
IdentifierTextBox.isDisplayed();
return IdentifierTextBox;
}

public WebElement verifyEnabled_IdentifierTextBox(Properties properties) throws Exception {
try{
IdentifierTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!IdentifierTextBox.isEnabled()) {
throw new Exception("IdentifierTextBox is not Enabled");
}
return IdentifierTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_IdentifierTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "IdentifierTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_IdentifierTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(IdentifierTextBox).perform();
IdentifierTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdvancedSearchButton(Properties properties){
AdvancedSearchButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdvancedSearchButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdvancedSearchButton).click(AdvancedSearchButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdvancedSearchButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AdvancedSearchButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AdvancedSearchButton(String attributeName, String expectedValue){
if(AdvancedSearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdvancedSearchButton(WebDriver driver, Properties properties){
if (getElement_AdvancedSearchButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "AdvancedSearchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdvancedSearchButton(driver, properties)==null) return null;
}
AdvancedSearchButton.isDisplayed();
return AdvancedSearchButton;
}

public WebElement verifyEnabled_AdvancedSearchButton(Properties properties) throws Exception {
try{
AdvancedSearchButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdvancedSearchButton.isEnabled()) {
throw new Exception("AdvancedSearchButton is not Enabled");
}
return AdvancedSearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdvancedSearchButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "AdvancedSearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateClientButton(Properties properties){
CreateClientButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateClientButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreateClientButton).click(CreateClientButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateClientButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateClientButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateClientButton(String attributeName, String expectedValue){
if(CreateClientButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateClientButton(WebDriver driver, Properties properties){
if (getElement_CreateClientButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "CreateClientButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CreateClientButton(driver, properties)==null) return null;
}
CreateClientButton.isDisplayed();
return CreateClientButton;
}

public WebElement verifyEnabled_CreateClientButton(Properties properties) throws Exception {
try{
CreateClientButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CreateClientButton.isEnabled()) {
throw new Exception("CreateClientButton is not Enabled");
}
return CreateClientButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateClientButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "CreateClientButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SearchResultsLabel(Properties properties){
SearchResultsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchResultsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchResultsLabel).click(SearchResultsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchResultsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchResultsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchResultsLabel(){
return SearchResultsLabel.getText();
}

public void assertText_SearchResultsLabel(String expectedValue){
Assert.assertEquals(expectedValue, SearchResultsLabel.getText());
}

public boolean verifyText_SearchResultsLabel(String expectedValue){
if(SearchResultsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchResultsLabel(String attributeName, String expectedValue){
if(SearchResultsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchResultsLabel(WebDriver driver, Properties properties){
if (getElement_SearchResultsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "SearchResultsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchResultsLabel(driver, properties)==null) return null;
}
SearchResultsLabel.isDisplayed();
return SearchResultsLabel;
}

public WebElement verifyEnabled_SearchResultsLabel(Properties properties) throws Exception {
try{
SearchResultsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchResultsLabel.isEnabled()) {
throw new Exception("SearchResultsLabel is not Enabled");
}
return SearchResultsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchResultsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "SearchResultsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchResultsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchResultsLabel).perform();
SearchResultsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableClientIDLabel(Properties properties){
SearchTableClientIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableClientIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableClientIDLabel).click(SearchTableClientIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableClientIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchTableClientIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchTableClientIDLabel(){
return SearchTableClientIDLabel.getText();
}

public void assertText_SearchTableClientIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, SearchTableClientIDLabel.getText());
}

public boolean verifyText_SearchTableClientIDLabel(String expectedValue){
if(SearchTableClientIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchTableClientIDLabel(String attributeName, String expectedValue){
if(SearchTableClientIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchTableClientIDLabel(WebDriver driver, Properties properties){
if (getElement_SearchTableClientIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "SearchTableClientIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchTableClientIDLabel(driver, properties)==null) return null;
}
SearchTableClientIDLabel.isDisplayed();
return SearchTableClientIDLabel;
}

public WebElement verifyEnabled_SearchTableClientIDLabel(Properties properties) throws Exception {
try{
SearchTableClientIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchTableClientIDLabel.isEnabled()) {
throw new Exception("SearchTableClientIDLabel is not Enabled");
}
return SearchTableClientIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchTableClientIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "SearchTableClientIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchTableClientIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableClientIDLabel).perform();
SearchTableClientIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableClientID_row1Label(Properties properties){
SearchTableClientID_row1Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableClientID_row1Label_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableClientID_row1Label).click(SearchTableClientID_row1Label).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableClientID_row1Label_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchTableClientID_row1Label);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchTableClientID_row1Label(){
return SearchTableClientID_row1Label.getText();
}

public void assertText_SearchTableClientID_row1Label(String expectedValue){
Assert.assertEquals(expectedValue, SearchTableClientID_row1Label.getText());
}

public boolean verifyText_SearchTableClientID_row1Label(String expectedValue){
if(SearchTableClientID_row1Label.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchTableClientID_row1Label(String attributeName, String expectedValue){
if(SearchTableClientID_row1Label.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchTableClientID_row1Label(WebDriver driver, Properties properties){
if (getElement_SearchTableClientID_row1Label(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "SearchTableClientID_row1Label");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchTableClientID_row1Label(driver, properties)==null) return null;
}
SearchTableClientID_row1Label.isDisplayed();
return SearchTableClientID_row1Label;
}

public WebElement verifyEnabled_SearchTableClientID_row1Label(Properties properties) throws Exception {
try{
SearchTableClientID_row1Label.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchTableClientID_row1Label.isEnabled()) {
throw new Exception("SearchTableClientID_row1Label is not Enabled");
}
return SearchTableClientID_row1Label;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchTableClientID_row1Label(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "SearchTableClientID_row1Label");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchTableClientID_row1Label(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableClientID_row1Label).perform();
SearchTableClientID_row1Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableHCNLabel(Properties properties){
SearchTableHCNLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableHCNLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableHCNLabel).click(SearchTableHCNLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableHCNLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchTableHCNLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchTableHCNLabel(){
return SearchTableHCNLabel.getText();
}

public void assertText_SearchTableHCNLabel(String expectedValue){
Assert.assertEquals(expectedValue, SearchTableHCNLabel.getText());
}

public boolean verifyText_SearchTableHCNLabel(String expectedValue){
if(SearchTableHCNLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchTableHCNLabel(String attributeName, String expectedValue){
if(SearchTableHCNLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchTableHCNLabel(WebDriver driver, Properties properties){
if (getElement_SearchTableHCNLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "SearchTableHCNLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchTableHCNLabel(driver, properties)==null) return null;
}
SearchTableHCNLabel.isDisplayed();
return SearchTableHCNLabel;
}

public WebElement verifyEnabled_SearchTableHCNLabel(Properties properties) throws Exception {
try{
SearchTableHCNLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchTableHCNLabel.isEnabled()) {
throw new Exception("SearchTableHCNLabel is not Enabled");
}
return SearchTableHCNLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchTableHCNLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "SearchTableHCNLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchTableHCNLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableHCNLabel).perform();
SearchTableHCNLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableHCN_row1Label(Properties properties){
SearchTableHCN_row1Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableHCN_row1Label_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableHCN_row1Label).click(SearchTableHCN_row1Label).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableHCN_row1Label_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchTableHCN_row1Label);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchTableHCN_row1Label(){
return SearchTableHCN_row1Label.getText();
}

public void assertText_SearchTableHCN_row1Label(String expectedValue){
Assert.assertEquals(expectedValue, SearchTableHCN_row1Label.getText());
}

public boolean verifyText_SearchTableHCN_row1Label(String expectedValue){
if(SearchTableHCN_row1Label.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchTableHCN_row1Label(String attributeName, String expectedValue){
if(SearchTableHCN_row1Label.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchTableHCN_row1Label(WebDriver driver, Properties properties){
if (getElement_SearchTableHCN_row1Label(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "SearchTableHCN_row1Label");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchTableHCN_row1Label(driver, properties)==null) return null;
}
SearchTableHCN_row1Label.isDisplayed();
return SearchTableHCN_row1Label;
}

public WebElement verifyEnabled_SearchTableHCN_row1Label(Properties properties) throws Exception {
try{
SearchTableHCN_row1Label.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchTableHCN_row1Label.isEnabled()) {
throw new Exception("SearchTableHCN_row1Label is not Enabled");
}
return SearchTableHCN_row1Label;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchTableHCN_row1Label(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "SearchTableHCN_row1Label");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchTableHCN_row1Label(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableHCN_row1Label).perform();
SearchTableHCN_row1Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableLastNameLabel(Properties properties){
SearchTableLastNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableLastNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableLastNameLabel).click(SearchTableLastNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableLastNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchTableLastNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchTableLastNameLabel(){
return SearchTableLastNameLabel.getText();
}

public void assertText_SearchTableLastNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, SearchTableLastNameLabel.getText());
}

public boolean verifyText_SearchTableLastNameLabel(String expectedValue){
if(SearchTableLastNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchTableLastNameLabel(String attributeName, String expectedValue){
if(SearchTableLastNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchTableLastNameLabel(WebDriver driver, Properties properties){
if (getElement_SearchTableLastNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "SearchTableLastNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchTableLastNameLabel(driver, properties)==null) return null;
}
SearchTableLastNameLabel.isDisplayed();
return SearchTableLastNameLabel;
}

public WebElement verifyEnabled_SearchTableLastNameLabel(Properties properties) throws Exception {
try{
SearchTableLastNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchTableLastNameLabel.isEnabled()) {
throw new Exception("SearchTableLastNameLabel is not Enabled");
}
return SearchTableLastNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchTableLastNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "SearchTableLastNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchTableLastNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableLastNameLabel).perform();
SearchTableLastNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableLastName_row1Label(Properties properties){
SearchTableLastName_row1Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableLastName_row1Label_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableLastName_row1Label).click(SearchTableLastName_row1Label).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableLastName_row1Label_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchTableLastName_row1Label);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchTableLastName_row1Label(){
return SearchTableLastName_row1Label.getText();
}

public void assertText_SearchTableLastName_row1Label(String expectedValue){
Assert.assertEquals(expectedValue, SearchTableLastName_row1Label.getText());
}

public boolean verifyText_SearchTableLastName_row1Label(String expectedValue){
if(SearchTableLastName_row1Label.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchTableLastName_row1Label(String attributeName, String expectedValue){
if(SearchTableLastName_row1Label.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchTableLastName_row1Label(WebDriver driver, Properties properties){
if (getElement_SearchTableLastName_row1Label(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "SearchTableLastName_row1Label");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchTableLastName_row1Label(driver, properties)==null) return null;
}
SearchTableLastName_row1Label.isDisplayed();
return SearchTableLastName_row1Label;
}

public WebElement verifyEnabled_SearchTableLastName_row1Label(Properties properties) throws Exception {
try{
SearchTableLastName_row1Label.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchTableLastName_row1Label.isEnabled()) {
throw new Exception("SearchTableLastName_row1Label is not Enabled");
}
return SearchTableLastName_row1Label;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchTableLastName_row1Label(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "SearchTableLastName_row1Label");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchTableLastName_row1Label(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableLastName_row1Label).perform();
SearchTableLastName_row1Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableFirstNameLabel(Properties properties){
SearchTableFirstNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableFirstNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableFirstNameLabel).click(SearchTableFirstNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableFirstNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchTableFirstNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchTableFirstNameLabel(){
return SearchTableFirstNameLabel.getText();
}

public void assertText_SearchTableFirstNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, SearchTableFirstNameLabel.getText());
}

public boolean verifyText_SearchTableFirstNameLabel(String expectedValue){
if(SearchTableFirstNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchTableFirstNameLabel(String attributeName, String expectedValue){
if(SearchTableFirstNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchTableFirstNameLabel(WebDriver driver, Properties properties){
if (getElement_SearchTableFirstNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "SearchTableFirstNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchTableFirstNameLabel(driver, properties)==null) return null;
}
SearchTableFirstNameLabel.isDisplayed();
return SearchTableFirstNameLabel;
}

public WebElement verifyEnabled_SearchTableFirstNameLabel(Properties properties) throws Exception {
try{
SearchTableFirstNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchTableFirstNameLabel.isEnabled()) {
throw new Exception("SearchTableFirstNameLabel is not Enabled");
}
return SearchTableFirstNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchTableFirstNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "SearchTableFirstNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchTableFirstNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableFirstNameLabel).perform();
SearchTableFirstNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableFirstName_row1Label(Properties properties){
SearchTableFirstName_row1Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableFirstName_row1Label_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableFirstName_row1Label).click(SearchTableFirstName_row1Label).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableFirstName_row1Label_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchTableFirstName_row1Label);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchTableFirstName_row1Label(){
return SearchTableFirstName_row1Label.getText();
}

public void assertText_SearchTableFirstName_row1Label(String expectedValue){
Assert.assertEquals(expectedValue, SearchTableFirstName_row1Label.getText());
}

public boolean verifyText_SearchTableFirstName_row1Label(String expectedValue){
if(SearchTableFirstName_row1Label.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchTableFirstName_row1Label(String attributeName, String expectedValue){
if(SearchTableFirstName_row1Label.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchTableFirstName_row1Label(WebDriver driver, Properties properties){
if (getElement_SearchTableFirstName_row1Label(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "SearchTableFirstName_row1Label");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchTableFirstName_row1Label(driver, properties)==null) return null;
}
SearchTableFirstName_row1Label.isDisplayed();
return SearchTableFirstName_row1Label;
}

public WebElement verifyEnabled_SearchTableFirstName_row1Label(Properties properties) throws Exception {
try{
SearchTableFirstName_row1Label.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchTableFirstName_row1Label.isEnabled()) {
throw new Exception("SearchTableFirstName_row1Label is not Enabled");
}
return SearchTableFirstName_row1Label;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchTableFirstName_row1Label(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "SearchTableFirstName_row1Label");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchTableFirstName_row1Label(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableFirstName_row1Label).perform();
SearchTableFirstName_row1Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableMiddleNameLabel(Properties properties){
SearchTableMiddleNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableMiddleNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableMiddleNameLabel).click(SearchTableMiddleNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableMiddleNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchTableMiddleNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchTableMiddleNameLabel(){
return SearchTableMiddleNameLabel.getText();
}

public void assertText_SearchTableMiddleNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, SearchTableMiddleNameLabel.getText());
}

public boolean verifyText_SearchTableMiddleNameLabel(String expectedValue){
if(SearchTableMiddleNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchTableMiddleNameLabel(String attributeName, String expectedValue){
if(SearchTableMiddleNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchTableMiddleNameLabel(WebDriver driver, Properties properties){
if (getElement_SearchTableMiddleNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "SearchTableMiddleNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchTableMiddleNameLabel(driver, properties)==null) return null;
}
SearchTableMiddleNameLabel.isDisplayed();
return SearchTableMiddleNameLabel;
}

public WebElement verifyEnabled_SearchTableMiddleNameLabel(Properties properties) throws Exception {
try{
SearchTableMiddleNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchTableMiddleNameLabel.isEnabled()) {
throw new Exception("SearchTableMiddleNameLabel is not Enabled");
}
return SearchTableMiddleNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchTableMiddleNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "SearchTableMiddleNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchTableMiddleNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableMiddleNameLabel).perform();
SearchTableMiddleNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableMiddleName_row1Label(Properties properties){
SearchTableMiddleName_row1Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableMiddleName_row1Label_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableMiddleName_row1Label).click(SearchTableMiddleName_row1Label).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableMiddleName_row1Label_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchTableMiddleName_row1Label);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchTableMiddleName_row1Label(){
return SearchTableMiddleName_row1Label.getText();
}

public void assertText_SearchTableMiddleName_row1Label(String expectedValue){
Assert.assertEquals(expectedValue, SearchTableMiddleName_row1Label.getText());
}

public boolean verifyText_SearchTableMiddleName_row1Label(String expectedValue){
if(SearchTableMiddleName_row1Label.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchTableMiddleName_row1Label(String attributeName, String expectedValue){
if(SearchTableMiddleName_row1Label.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchTableMiddleName_row1Label(WebDriver driver, Properties properties){
if (getElement_SearchTableMiddleName_row1Label(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "SearchTableMiddleName_row1Label");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchTableMiddleName_row1Label(driver, properties)==null) return null;
}
SearchTableMiddleName_row1Label.isDisplayed();
return SearchTableMiddleName_row1Label;
}

public WebElement verifyEnabled_SearchTableMiddleName_row1Label(Properties properties) throws Exception {
try{
SearchTableMiddleName_row1Label.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchTableMiddleName_row1Label.isEnabled()) {
throw new Exception("SearchTableMiddleName_row1Label is not Enabled");
}
return SearchTableMiddleName_row1Label;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchTableMiddleName_row1Label(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "SearchTableMiddleName_row1Label");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchTableMiddleName_row1Label(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableMiddleName_row1Label).perform();
SearchTableMiddleName_row1Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableGenderLabel(Properties properties){
SearchTableGenderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableGenderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableGenderLabel).click(SearchTableGenderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableGenderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchTableGenderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchTableGenderLabel(){
return SearchTableGenderLabel.getText();
}

public void assertText_SearchTableGenderLabel(String expectedValue){
Assert.assertEquals(expectedValue, SearchTableGenderLabel.getText());
}

public boolean verifyText_SearchTableGenderLabel(String expectedValue){
if(SearchTableGenderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchTableGenderLabel(String attributeName, String expectedValue){
if(SearchTableGenderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchTableGenderLabel(WebDriver driver, Properties properties){
if (getElement_SearchTableGenderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "SearchTableGenderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchTableGenderLabel(driver, properties)==null) return null;
}
SearchTableGenderLabel.isDisplayed();
return SearchTableGenderLabel;
}

public WebElement verifyEnabled_SearchTableGenderLabel(Properties properties) throws Exception {
try{
SearchTableGenderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchTableGenderLabel.isEnabled()) {
throw new Exception("SearchTableGenderLabel is not Enabled");
}
return SearchTableGenderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchTableGenderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "SearchTableGenderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchTableGenderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableGenderLabel).perform();
SearchTableGenderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableGender_row1Label(Properties properties){
SearchTableGender_row1Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableGender_row1Label_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableGender_row1Label).click(SearchTableGender_row1Label).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableGender_row1Label_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchTableGender_row1Label);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchTableGender_row1Label(){
return SearchTableGender_row1Label.getText();
}

public void assertText_SearchTableGender_row1Label(String expectedValue){
Assert.assertEquals(expectedValue, SearchTableGender_row1Label.getText());
}

public boolean verifyText_SearchTableGender_row1Label(String expectedValue){
if(SearchTableGender_row1Label.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchTableGender_row1Label(String attributeName, String expectedValue){
if(SearchTableGender_row1Label.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchTableGender_row1Label(WebDriver driver, Properties properties){
if (getElement_SearchTableGender_row1Label(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "SearchTableGender_row1Label");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchTableGender_row1Label(driver, properties)==null) return null;
}
SearchTableGender_row1Label.isDisplayed();
return SearchTableGender_row1Label;
}

public WebElement verifyEnabled_SearchTableGender_row1Label(Properties properties) throws Exception {
try{
SearchTableGender_row1Label.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchTableGender_row1Label.isEnabled()) {
throw new Exception("SearchTableGender_row1Label is not Enabled");
}
return SearchTableGender_row1Label;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchTableGender_row1Label(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "SearchTableGender_row1Label");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchTableGender_row1Label(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableGender_row1Label).perform();
SearchTableGender_row1Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableDOBLabel(Properties properties){
SearchTableDOBLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableDOBLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableDOBLabel).click(SearchTableDOBLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableDOBLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchTableDOBLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchTableDOBLabel(){
return SearchTableDOBLabel.getText();
}

public void assertText_SearchTableDOBLabel(String expectedValue){
Assert.assertEquals(expectedValue, SearchTableDOBLabel.getText());
}

public boolean verifyText_SearchTableDOBLabel(String expectedValue){
if(SearchTableDOBLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchTableDOBLabel(String attributeName, String expectedValue){
if(SearchTableDOBLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchTableDOBLabel(WebDriver driver, Properties properties){
if (getElement_SearchTableDOBLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "SearchTableDOBLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchTableDOBLabel(driver, properties)==null) return null;
}
SearchTableDOBLabel.isDisplayed();
return SearchTableDOBLabel;
}

public WebElement verifyEnabled_SearchTableDOBLabel(Properties properties) throws Exception {
try{
SearchTableDOBLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchTableDOBLabel.isEnabled()) {
throw new Exception("SearchTableDOBLabel is not Enabled");
}
return SearchTableDOBLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchTableDOBLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "SearchTableDOBLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchTableDOBLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableDOBLabel).perform();
SearchTableDOBLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableDOB_row1Label(Properties properties){
SearchTableDOB_row1Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableDOB_row1Label_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableDOB_row1Label).click(SearchTableDOB_row1Label).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTableDOB_row1Label_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchTableDOB_row1Label);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchTableDOB_row1Label(){
return SearchTableDOB_row1Label.getText();
}

public void assertText_SearchTableDOB_row1Label(String expectedValue){
Assert.assertEquals(expectedValue, SearchTableDOB_row1Label.getText());
}

public boolean verifyText_SearchTableDOB_row1Label(String expectedValue){
if(SearchTableDOB_row1Label.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchTableDOB_row1Label(String attributeName, String expectedValue){
if(SearchTableDOB_row1Label.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchTableDOB_row1Label(WebDriver driver, Properties properties){
if (getElement_SearchTableDOB_row1Label(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "SearchTableDOB_row1Label");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchTableDOB_row1Label(driver, properties)==null) return null;
}
SearchTableDOB_row1Label.isDisplayed();
return SearchTableDOB_row1Label;
}

public WebElement verifyEnabled_SearchTableDOB_row1Label(Properties properties) throws Exception {
try{
SearchTableDOB_row1Label.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchTableDOB_row1Label.isEnabled()) {
throw new Exception("SearchTableDOB_row1Label is not Enabled");
}
return SearchTableDOB_row1Label;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchTableDOB_row1Label(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "SearchTableDOB_row1Label");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchTableDOB_row1Label(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTableDOB_row1Label).perform();
SearchTableDOB_row1Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTablePostalCodeLabel(Properties properties){
SearchTablePostalCodeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTablePostalCodeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTablePostalCodeLabel).click(SearchTablePostalCodeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTablePostalCodeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchTablePostalCodeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchTablePostalCodeLabel(){
return SearchTablePostalCodeLabel.getText();
}

public void assertText_SearchTablePostalCodeLabel(String expectedValue){
Assert.assertEquals(expectedValue, SearchTablePostalCodeLabel.getText());
}

public boolean verifyText_SearchTablePostalCodeLabel(String expectedValue){
if(SearchTablePostalCodeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchTablePostalCodeLabel(String attributeName, String expectedValue){
if(SearchTablePostalCodeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchTablePostalCodeLabel(WebDriver driver, Properties properties){
if (getElement_SearchTablePostalCodeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "SearchTablePostalCodeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchTablePostalCodeLabel(driver, properties)==null) return null;
}
SearchTablePostalCodeLabel.isDisplayed();
return SearchTablePostalCodeLabel;
}

public WebElement verifyEnabled_SearchTablePostalCodeLabel(Properties properties) throws Exception {
try{
SearchTablePostalCodeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchTablePostalCodeLabel.isEnabled()) {
throw new Exception("SearchTablePostalCodeLabel is not Enabled");
}
return SearchTablePostalCodeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchTablePostalCodeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "SearchTablePostalCodeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchTablePostalCodeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTablePostalCodeLabel).perform();
SearchTablePostalCodeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTablePostalCode_row1Label(Properties properties){
SearchTablePostalCode_row1Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTablePostalCode_row1Label_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTablePostalCode_row1Label).click(SearchTablePostalCode_row1Label).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTablePostalCode_row1Label_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchTablePostalCode_row1Label);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchTablePostalCode_row1Label(){
return SearchTablePostalCode_row1Label.getText();
}

public void assertText_SearchTablePostalCode_row1Label(String expectedValue){
Assert.assertEquals(expectedValue, SearchTablePostalCode_row1Label.getText());
}

public boolean verifyText_SearchTablePostalCode_row1Label(String expectedValue){
if(SearchTablePostalCode_row1Label.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchTablePostalCode_row1Label(String attributeName, String expectedValue){
if(SearchTablePostalCode_row1Label.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchTablePostalCode_row1Label(WebDriver driver, Properties properties){
if (getElement_SearchTablePostalCode_row1Label(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "SearchTablePostalCode_row1Label");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchTablePostalCode_row1Label(driver, properties)==null) return null;
}
SearchTablePostalCode_row1Label.isDisplayed();
return SearchTablePostalCode_row1Label;
}

public WebElement verifyEnabled_SearchTablePostalCode_row1Label(Properties properties) throws Exception {
try{
SearchTablePostalCode_row1Label.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchTablePostalCode_row1Label.isEnabled()) {
throw new Exception("SearchTablePostalCode_row1Label is not Enabled");
}
return SearchTablePostalCode_row1Label;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchTablePostalCode_row1Label(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "SearchTablePostalCode_row1Label");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchTablePostalCode_row1Label(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTablePostalCode_row1Label).perform();
SearchTablePostalCode_row1Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTablePhoneNumberLabel(Properties properties){
SearchTablePhoneNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTablePhoneNumberLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTablePhoneNumberLabel).click(SearchTablePhoneNumberLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTablePhoneNumberLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchTablePhoneNumberLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchTablePhoneNumberLabel(){
return SearchTablePhoneNumberLabel.getText();
}

public void assertText_SearchTablePhoneNumberLabel(String expectedValue){
Assert.assertEquals(expectedValue, SearchTablePhoneNumberLabel.getText());
}

public boolean verifyText_SearchTablePhoneNumberLabel(String expectedValue){
if(SearchTablePhoneNumberLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchTablePhoneNumberLabel(String attributeName, String expectedValue){
if(SearchTablePhoneNumberLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchTablePhoneNumberLabel(WebDriver driver, Properties properties){
if (getElement_SearchTablePhoneNumberLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "SearchTablePhoneNumberLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchTablePhoneNumberLabel(driver, properties)==null) return null;
}
SearchTablePhoneNumberLabel.isDisplayed();
return SearchTablePhoneNumberLabel;
}

public WebElement verifyEnabled_SearchTablePhoneNumberLabel(Properties properties) throws Exception {
try{
SearchTablePhoneNumberLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchTablePhoneNumberLabel.isEnabled()) {
throw new Exception("SearchTablePhoneNumberLabel is not Enabled");
}
return SearchTablePhoneNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchTablePhoneNumberLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "SearchTablePhoneNumberLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchTablePhoneNumberLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTablePhoneNumberLabel).perform();
SearchTablePhoneNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTablePhoneNumber_row1Label(Properties properties){
SearchTablePhoneNumber_row1Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTablePhoneNumber_row1Label_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTablePhoneNumber_row1Label).click(SearchTablePhoneNumber_row1Label).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchTablePhoneNumber_row1Label_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchTablePhoneNumber_row1Label);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchTablePhoneNumber_row1Label(){
return SearchTablePhoneNumber_row1Label.getText();
}

public void assertText_SearchTablePhoneNumber_row1Label(String expectedValue){
Assert.assertEquals(expectedValue, SearchTablePhoneNumber_row1Label.getText());
}

public boolean verifyText_SearchTablePhoneNumber_row1Label(String expectedValue){
if(SearchTablePhoneNumber_row1Label.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchTablePhoneNumber_row1Label(String attributeName, String expectedValue){
if(SearchTablePhoneNumber_row1Label.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchTablePhoneNumber_row1Label(WebDriver driver, Properties properties){
if (getElement_SearchTablePhoneNumber_row1Label(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchCreateClient.PAGE, "SearchTablePhoneNumber_row1Label");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchTablePhoneNumber_row1Label(driver, properties)==null) return null;
}
SearchTablePhoneNumber_row1Label.isDisplayed();
return SearchTablePhoneNumber_row1Label;
}

public WebElement verifyEnabled_SearchTablePhoneNumber_row1Label(Properties properties) throws Exception {
try{
SearchTablePhoneNumber_row1Label.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchTablePhoneNumber_row1Label.isEnabled()) {
throw new Exception("SearchTablePhoneNumber_row1Label is not Enabled");
}
return SearchTablePhoneNumber_row1Label;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchTablePhoneNumber_row1Label(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchCreateClient.PAGE, "SearchTablePhoneNumber_row1Label");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchTablePhoneNumber_row1Label(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchTablePhoneNumber_row1Label).perform();
SearchTablePhoneNumber_row1Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "SearchCreateClient [GuidedWorkflowLabel]";
if (verifyPresent_GuidedWorkflowLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchCreateClient [SearchCreateClientLabel]";
if (verifyPresent_SearchCreateClientLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchCreateClient [ClientDetailsLabel]";
if (verifyPresent_ClientDetailsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchCreateClient [ImmunizationProfileLabel]";
if (verifyPresent_ImmunizationProfileLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchCreateClient [SelectImmunizationEventLabel]";
if (verifyPresent_SelectImmunizationEventLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchCreateClient [SpecifyAgentsLabel]";
if (verifyPresent_SpecifyAgentsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchCreateClient [RecordConsentLabel]";
if (verifyPresent_RecordConsentLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchCreateClient [DoseInformationLabel]";
if (verifyPresent_DoseInformationLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchCreateClient [PreviousButton]";
if (verifyPresent_PreviousButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchCreateClient [NextButton]";
if (verifyPresent_NextButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchCreateClient [HCNLabel]";
if (verifyPresent_HCNLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchCreateClient [HCNTextBox]";
if (verifyPresent_HCNTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchCreateClient [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchCreateClient [AdvancedSearchLink]";
if (verifyPresent_AdvancedSearchLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
