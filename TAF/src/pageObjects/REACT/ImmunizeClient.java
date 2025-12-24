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

public class ImmunizeClient extends  pageObjects.BasePage {

public static final String PAGE = "REACT.ImmunizeClient";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_REACTIMM.json";

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DashboardLabel")
private WebElement DashboardLabel;
private String defaultvalue_DashboardLabel = "Dashboard";
public String defaultvalue_DashboardLabel (){
return defaultvalue_DashboardLabel;
}


@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizeClientTileLink")
private WebElement ImmunizeClientTileLink;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GuidedWorkflowLabel")
private WebElement GuidedWorkflowLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchCreateClientLabel")
private WebElement SearchCreateClientLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientDetailsLabel")
private WebElement ClientDetailsLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImmunizationProfileLabel")
private WebElement ImmunizationProfileLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectImmunizationEventLabel")
private WebElement SelectImmunizationEventLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SpecifyAgentsLabel")
private WebElement SpecifyAgentsLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RecordConsentLabel")
private WebElement RecordConsentLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DoseInformationLabel")
private WebElement DoseInformationLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NextButton")
private WebElement NextButton;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HCNLabel")
private WebElement HCNLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HCNTextBox")
private WebElement HCNTextBox;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdvancedSearchButton")
private WebElement AdvancedSearchButton;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchResultsLabel")
private WebElement SearchResultsLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTableClientIDLabel")
private WebElement SearchTableClientIDLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTableHCNLabel")
private WebElement SearchTableHCNLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTableLastNameLabel")
private WebElement SearchTableLastNameLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTableFirstNameLabel")
private WebElement SearchTableFirstNameLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTableMiddleNameLabel")
private WebElement SearchTableMiddleNameLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTableGenderLabel")
private WebElement SearchTableGenderLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTableDOBLabel")
private WebElement SearchTableDOBLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTablePostalCodeLabel")
private WebElement SearchTablePostalCodeLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchTablePhoneNumberLabel")
private WebElement SearchTablePhoneNumberLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdvancedSearchLabel")
private WebElement AdvancedSearchLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdvSearchHCNTextBox")
private WebElement AdvSearchHCNTextBox;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdvSearchLastNameTextBox")
private WebElement AdvSearchLastNameTextBox;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdvSearchFirstNameTextBox")
private WebElement AdvSearchFirstNameTextBox;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdvSearchMiddleNameTextBox")
private WebElement AdvSearchMiddleNameTextBox;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdvSearchDOBTextBox")
private WebElement AdvSearchDOBTextBox;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdvSearchGenderDropDown")
private WebElement AdvSearchGenderDropDown;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdvSearchPhoneCountryNameDropDown")
private WebElement AdvSearchPhoneCountryNameDropDown;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdvSearchPhoneCountryCodeTextBox")
private WebElement AdvSearchPhoneCountryCodeTextBox;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdvSearchPhoneNumberTextBox")
private WebElement AdvSearchPhoneNumberTextBox;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdvSearchPhoneExtTextBox")
private WebElement AdvSearchPhoneExtTextBox;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdvSearchPostalCodeTextBox")
private WebElement AdvSearchPostalCodeTextBox;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdvSearchClientIDDropDown")
private WebElement AdvSearchClientIDDropDown;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdvSearchIdentifierTextBox")
private WebElement AdvSearchIdentifierTextBox;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdvSearchSearchButton")
private WebElement AdvSearchSearchButton;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateClientButton")
private WebElement CreateClientButton;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateClientLabel")
private WebElement CreateClientLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenderButton")
private WebElement GenderButton;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FemaleLabel")
private WebElement FemaleLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MaleLabel")
private WebElement MaleLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OtherLabel")
private WebElement OtherLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UndifferentiatedLabel")
private WebElement UndifferentiatedLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UnknownLabel")
private WebElement UnknownLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NoResultsFoundLabel")
private WebElement NoResultsFoundLabel;

@SearchWith (inPage = ImmunizeClient.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OIIDLabel")
private WebElement OIIDLabel;

public void click_DashboardLabel(Properties properties){
DashboardLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DashboardLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DashboardLabel).click(DashboardLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DashboardLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DashboardLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DashboardLabel(){
return DashboardLabel.getText();
}

public void assertText_DashboardLabel(String expectedValue){
Assert.assertEquals(expectedValue, DashboardLabel.getText());
}

public boolean verifyText_DashboardLabel(String expectedValue){
if(DashboardLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DashboardLabel(String attributeName, String expectedValue){
if(DashboardLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DashboardLabel(WebDriver driver, Properties properties){
if (getElement_DashboardLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "DashboardLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DashboardLabel(driver, properties)==null) return null;
}
DashboardLabel.isDisplayed();
return DashboardLabel;
}

public WebElement verifyEnabled_DashboardLabel(Properties properties) throws Exception {
try{
DashboardLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DashboardLabel.isEnabled()) {
throw new Exception("DashboardLabel is not Enabled");
}
return DashboardLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DashboardLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "DashboardLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DashboardLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DashboardLabel).perform();
DashboardLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizeClientTileLink(Properties properties){
ImmunizeClientTileLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizeClientTileLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizeClientTileLink).click(ImmunizeClientTileLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizeClientTileLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizeClientTileLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizeClientTileLink(){
return ImmunizeClientTileLink.getText();
}

public void assertText_ImmunizeClientTileLink(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizeClientTileLink.getText());
}

public boolean verifyText_ImmunizeClientTileLink(String expectedValue){
if(ImmunizeClientTileLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizeClientTileLink(String attributeName, String expectedValue){
if(ImmunizeClientTileLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizeClientTileLink(WebDriver driver, Properties properties){
if (getElement_ImmunizeClientTileLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "ImmunizeClientTileLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImmunizeClientTileLink(driver, properties)==null) return null;
}
ImmunizeClientTileLink.isDisplayed();
return ImmunizeClientTileLink;
}

public WebElement verifyEnabled_ImmunizeClientTileLink(Properties properties) throws Exception {
try{
ImmunizeClientTileLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImmunizeClientTileLink.isEnabled()) {
throw new Exception("ImmunizeClientTileLink is not Enabled");
}
return ImmunizeClientTileLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImmunizeClientTileLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "ImmunizeClientTileLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizeClientTileLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizeClientTileLink).perform();
ImmunizeClientTileLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "GuidedWorkflowLabel");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "GuidedWorkflowLabel");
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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "SearchCreateClientLabel");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "SearchCreateClientLabel");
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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "ClientDetailsLabel");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "ClientDetailsLabel");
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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "ImmunizationProfileLabel");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "ImmunizationProfileLabel");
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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "SelectImmunizationEventLabel");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "SelectImmunizationEventLabel");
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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "SpecifyAgentsLabel");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "SpecifyAgentsLabel");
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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "RecordConsentLabel");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "RecordConsentLabel");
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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "DoseInformationLabel");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "DoseInformationLabel");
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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "NextButton");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "NextButton");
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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "HCNLabel");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "HCNLabel");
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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "HCNTextBox");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "HCNTextBox");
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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "SearchButton");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "AdvancedSearchButton");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "AdvancedSearchButton");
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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "SearchResultsLabel");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "SearchResultsLabel");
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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "SearchTableClientIDLabel");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "SearchTableClientIDLabel");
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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "SearchTableHCNLabel");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "SearchTableHCNLabel");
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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "SearchTableLastNameLabel");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "SearchTableLastNameLabel");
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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "SearchTableFirstNameLabel");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "SearchTableFirstNameLabel");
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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "SearchTableMiddleNameLabel");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "SearchTableMiddleNameLabel");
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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "SearchTableGenderLabel");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "SearchTableGenderLabel");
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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "SearchTableDOBLabel");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "SearchTableDOBLabel");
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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "SearchTablePostalCodeLabel");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "SearchTablePostalCodeLabel");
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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "SearchTablePhoneNumberLabel");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "SearchTablePhoneNumberLabel");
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

public void click_AdvancedSearchLabel(Properties properties){
AdvancedSearchLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdvancedSearchLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdvancedSearchLabel).click(AdvancedSearchLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdvancedSearchLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AdvancedSearchLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AdvancedSearchLabel(){
return AdvancedSearchLabel.getText();
}

public void assertText_AdvancedSearchLabel(String expectedValue){
Assert.assertEquals(expectedValue, AdvancedSearchLabel.getText());
}

public boolean verifyText_AdvancedSearchLabel(String expectedValue){
if(AdvancedSearchLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AdvancedSearchLabel(String attributeName, String expectedValue){
if(AdvancedSearchLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdvancedSearchLabel(WebDriver driver, Properties properties){
if (getElement_AdvancedSearchLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "AdvancedSearchLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdvancedSearchLabel(driver, properties)==null) return null;
}
AdvancedSearchLabel.isDisplayed();
return AdvancedSearchLabel;
}

public WebElement verifyEnabled_AdvancedSearchLabel(Properties properties) throws Exception {
try{
AdvancedSearchLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdvancedSearchLabel.isEnabled()) {
throw new Exception("AdvancedSearchLabel is not Enabled");
}
return AdvancedSearchLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdvancedSearchLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "AdvancedSearchLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AdvancedSearchLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdvancedSearchLabel).perform();
AdvancedSearchLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AdvSearchHCNTextBox(String expectedValue, long millis) throws Exception {
AdvSearchHCNTextBox.clear();
if(expectedValue.trim().length()>0){
AdvSearchHCNTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AdvSearchHCNTextBox(Properties properties){
AdvSearchHCNTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdvSearchHCNTextBox(Properties properties){
AdvSearchHCNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AdvSearchHCNTextBox(){
return AdvSearchHCNTextBox.getAttribute("value");
}

public void assertText_AdvSearchHCNTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AdvSearchHCNTextBox.getText());
}

public boolean verifyText_AdvSearchHCNTextBox(String expectedValue){
if(AdvSearchHCNTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AdvSearchHCNTextBox(String attributeName, String expectedValue){
if(AdvSearchHCNTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdvSearchHCNTextBox(WebDriver driver, Properties properties){
if (getElement_AdvSearchHCNTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "AdvSearchHCNTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdvSearchHCNTextBox(driver, properties)==null) return null;
}
AdvSearchHCNTextBox.isDisplayed();
return AdvSearchHCNTextBox;
}

public WebElement verifyEnabled_AdvSearchHCNTextBox(Properties properties) throws Exception {
try{
AdvSearchHCNTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdvSearchHCNTextBox.isEnabled()) {
throw new Exception("AdvSearchHCNTextBox is not Enabled");
}
return AdvSearchHCNTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdvSearchHCNTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "AdvSearchHCNTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AdvSearchHCNTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdvSearchHCNTextBox).perform();
AdvSearchHCNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AdvSearchLastNameTextBox(String expectedValue, long millis) throws Exception {
AdvSearchLastNameTextBox.clear();
if(expectedValue.trim().length()>0){
AdvSearchLastNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AdvSearchLastNameTextBox(Properties properties){
AdvSearchLastNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdvSearchLastNameTextBox(Properties properties){
AdvSearchLastNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AdvSearchLastNameTextBox(){
return AdvSearchLastNameTextBox.getAttribute("value");
}

public void assertText_AdvSearchLastNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AdvSearchLastNameTextBox.getText());
}

public boolean verifyText_AdvSearchLastNameTextBox(String expectedValue){
if(AdvSearchLastNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AdvSearchLastNameTextBox(String attributeName, String expectedValue){
if(AdvSearchLastNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdvSearchLastNameTextBox(WebDriver driver, Properties properties){
if (getElement_AdvSearchLastNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "AdvSearchLastNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdvSearchLastNameTextBox(driver, properties)==null) return null;
}
AdvSearchLastNameTextBox.isDisplayed();
return AdvSearchLastNameTextBox;
}

public WebElement verifyEnabled_AdvSearchLastNameTextBox(Properties properties) throws Exception {
try{
AdvSearchLastNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdvSearchLastNameTextBox.isEnabled()) {
throw new Exception("AdvSearchLastNameTextBox is not Enabled");
}
return AdvSearchLastNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdvSearchLastNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "AdvSearchLastNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AdvSearchLastNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdvSearchLastNameTextBox).perform();
AdvSearchLastNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AdvSearchFirstNameTextBox(String expectedValue, long millis) throws Exception {
AdvSearchFirstNameTextBox.clear();
if(expectedValue.trim().length()>0){
AdvSearchFirstNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AdvSearchFirstNameTextBox(Properties properties){
AdvSearchFirstNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdvSearchFirstNameTextBox(Properties properties){
AdvSearchFirstNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AdvSearchFirstNameTextBox(){
return AdvSearchFirstNameTextBox.getAttribute("value");
}

public void assertText_AdvSearchFirstNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AdvSearchFirstNameTextBox.getText());
}

public boolean verifyText_AdvSearchFirstNameTextBox(String expectedValue){
if(AdvSearchFirstNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AdvSearchFirstNameTextBox(String attributeName, String expectedValue){
if(AdvSearchFirstNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdvSearchFirstNameTextBox(WebDriver driver, Properties properties){
if (getElement_AdvSearchFirstNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "AdvSearchFirstNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdvSearchFirstNameTextBox(driver, properties)==null) return null;
}
AdvSearchFirstNameTextBox.isDisplayed();
return AdvSearchFirstNameTextBox;
}

public WebElement verifyEnabled_AdvSearchFirstNameTextBox(Properties properties) throws Exception {
try{
AdvSearchFirstNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdvSearchFirstNameTextBox.isEnabled()) {
throw new Exception("AdvSearchFirstNameTextBox is not Enabled");
}
return AdvSearchFirstNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdvSearchFirstNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "AdvSearchFirstNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AdvSearchFirstNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdvSearchFirstNameTextBox).perform();
AdvSearchFirstNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AdvSearchMiddleNameTextBox(String expectedValue, long millis) throws Exception {
AdvSearchMiddleNameTextBox.clear();
if(expectedValue.trim().length()>0){
AdvSearchMiddleNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AdvSearchMiddleNameTextBox(Properties properties){
AdvSearchMiddleNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdvSearchMiddleNameTextBox(Properties properties){
AdvSearchMiddleNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AdvSearchMiddleNameTextBox(){
return AdvSearchMiddleNameTextBox.getAttribute("value");
}

public void assertText_AdvSearchMiddleNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AdvSearchMiddleNameTextBox.getText());
}

public boolean verifyText_AdvSearchMiddleNameTextBox(String expectedValue){
if(AdvSearchMiddleNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AdvSearchMiddleNameTextBox(String attributeName, String expectedValue){
if(AdvSearchMiddleNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdvSearchMiddleNameTextBox(WebDriver driver, Properties properties){
if (getElement_AdvSearchMiddleNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "AdvSearchMiddleNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdvSearchMiddleNameTextBox(driver, properties)==null) return null;
}
AdvSearchMiddleNameTextBox.isDisplayed();
return AdvSearchMiddleNameTextBox;
}

public WebElement verifyEnabled_AdvSearchMiddleNameTextBox(Properties properties) throws Exception {
try{
AdvSearchMiddleNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdvSearchMiddleNameTextBox.isEnabled()) {
throw new Exception("AdvSearchMiddleNameTextBox is not Enabled");
}
return AdvSearchMiddleNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdvSearchMiddleNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "AdvSearchMiddleNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AdvSearchMiddleNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdvSearchMiddleNameTextBox).perform();
AdvSearchMiddleNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AdvSearchDOBTextBox(String expectedValue, long millis) throws Exception {
AdvSearchDOBTextBox.clear();
if(expectedValue.trim().length()>0){
AdvSearchDOBTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AdvSearchDOBTextBox(Properties properties){
AdvSearchDOBTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdvSearchDOBTextBox(Properties properties){
AdvSearchDOBTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AdvSearchDOBTextBox(){
return AdvSearchDOBTextBox.getAttribute("value");
}

public void assertText_AdvSearchDOBTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AdvSearchDOBTextBox.getText());
}

public boolean verifyText_AdvSearchDOBTextBox(String expectedValue){
if(AdvSearchDOBTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AdvSearchDOBTextBox(String attributeName, String expectedValue){
if(AdvSearchDOBTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdvSearchDOBTextBox(WebDriver driver, Properties properties){
if (getElement_AdvSearchDOBTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "AdvSearchDOBTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdvSearchDOBTextBox(driver, properties)==null) return null;
}
AdvSearchDOBTextBox.isDisplayed();
return AdvSearchDOBTextBox;
}

public WebElement verifyEnabled_AdvSearchDOBTextBox(Properties properties) throws Exception {
try{
AdvSearchDOBTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdvSearchDOBTextBox.isEnabled()) {
throw new Exception("AdvSearchDOBTextBox is not Enabled");
}
return AdvSearchDOBTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdvSearchDOBTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "AdvSearchDOBTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AdvSearchDOBTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdvSearchDOBTextBox).perform();
AdvSearchDOBTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AdvSearchGenderDropDown(String attributeName, String expectedValue){
if(AdvSearchGenderDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdvSearchGenderDropDown(WebDriver driver, Properties properties){
if (getElement_AdvSearchGenderDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "AdvSearchGenderDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdvSearchGenderDropDown(driver, properties)==null) return null;
}
AdvSearchGenderDropDown.isDisplayed();
return AdvSearchGenderDropDown;
}

public WebElement verifyEnabled_AdvSearchGenderDropDown(Properties properties) throws Exception {
try{
AdvSearchGenderDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdvSearchGenderDropDown.isEnabled()) {
throw new Exception("AdvSearchGenderDropDown is not Enabled");
}
return AdvSearchGenderDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdvSearchGenderDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "AdvSearchGenderDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AdvSearchGenderDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (AdvSearchGenderDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_AdvSearchGenderDropDown(String inputdata, Properties properties){
new Select (AdvSearchGenderDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_AdvSearchGenderDropDown(){
return new Select (AdvSearchGenderDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_AdvSearchGenderDropDown(){
return new Select (AdvSearchGenderDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_AdvSearchPhoneCountryNameDropDown(String attributeName, String expectedValue){
if(AdvSearchPhoneCountryNameDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdvSearchPhoneCountryNameDropDown(WebDriver driver, Properties properties){
if (getElement_AdvSearchPhoneCountryNameDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "AdvSearchPhoneCountryNameDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdvSearchPhoneCountryNameDropDown(driver, properties)==null) return null;
}
AdvSearchPhoneCountryNameDropDown.isDisplayed();
return AdvSearchPhoneCountryNameDropDown;
}

public WebElement verifyEnabled_AdvSearchPhoneCountryNameDropDown(Properties properties) throws Exception {
try{
AdvSearchPhoneCountryNameDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdvSearchPhoneCountryNameDropDown.isEnabled()) {
throw new Exception("AdvSearchPhoneCountryNameDropDown is not Enabled");
}
return AdvSearchPhoneCountryNameDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdvSearchPhoneCountryNameDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "AdvSearchPhoneCountryNameDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AdvSearchPhoneCountryNameDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (AdvSearchPhoneCountryNameDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_AdvSearchPhoneCountryNameDropDown(String inputdata, Properties properties){
new Select (AdvSearchPhoneCountryNameDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_AdvSearchPhoneCountryNameDropDown(){
return new Select (AdvSearchPhoneCountryNameDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_AdvSearchPhoneCountryNameDropDown(){
return new Select (AdvSearchPhoneCountryNameDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_AdvSearchPhoneCountryCodeTextBox(String expectedValue, long millis) throws Exception {
AdvSearchPhoneCountryCodeTextBox.clear();
if(expectedValue.trim().length()>0){
AdvSearchPhoneCountryCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AdvSearchPhoneCountryCodeTextBox(Properties properties){
AdvSearchPhoneCountryCodeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdvSearchPhoneCountryCodeTextBox(Properties properties){
AdvSearchPhoneCountryCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AdvSearchPhoneCountryCodeTextBox(){
return AdvSearchPhoneCountryCodeTextBox.getAttribute("value");
}

public void assertText_AdvSearchPhoneCountryCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AdvSearchPhoneCountryCodeTextBox.getText());
}

public boolean verifyText_AdvSearchPhoneCountryCodeTextBox(String expectedValue){
if(AdvSearchPhoneCountryCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AdvSearchPhoneCountryCodeTextBox(String attributeName, String expectedValue){
if(AdvSearchPhoneCountryCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdvSearchPhoneCountryCodeTextBox(WebDriver driver, Properties properties){
if (getElement_AdvSearchPhoneCountryCodeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "AdvSearchPhoneCountryCodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdvSearchPhoneCountryCodeTextBox(driver, properties)==null) return null;
}
AdvSearchPhoneCountryCodeTextBox.isDisplayed();
return AdvSearchPhoneCountryCodeTextBox;
}

public WebElement verifyEnabled_AdvSearchPhoneCountryCodeTextBox(Properties properties) throws Exception {
try{
AdvSearchPhoneCountryCodeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdvSearchPhoneCountryCodeTextBox.isEnabled()) {
throw new Exception("AdvSearchPhoneCountryCodeTextBox is not Enabled");
}
return AdvSearchPhoneCountryCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdvSearchPhoneCountryCodeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "AdvSearchPhoneCountryCodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AdvSearchPhoneCountryCodeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdvSearchPhoneCountryCodeTextBox).perform();
AdvSearchPhoneCountryCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AdvSearchPhoneNumberTextBox(String expectedValue, long millis) throws Exception {
AdvSearchPhoneNumberTextBox.clear();
if(expectedValue.trim().length()>0){
AdvSearchPhoneNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AdvSearchPhoneNumberTextBox(Properties properties){
AdvSearchPhoneNumberTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdvSearchPhoneNumberTextBox(Properties properties){
AdvSearchPhoneNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AdvSearchPhoneNumberTextBox(){
return AdvSearchPhoneNumberTextBox.getAttribute("value");
}

public void assertText_AdvSearchPhoneNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AdvSearchPhoneNumberTextBox.getText());
}

public boolean verifyText_AdvSearchPhoneNumberTextBox(String expectedValue){
if(AdvSearchPhoneNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AdvSearchPhoneNumberTextBox(String attributeName, String expectedValue){
if(AdvSearchPhoneNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdvSearchPhoneNumberTextBox(WebDriver driver, Properties properties){
if (getElement_AdvSearchPhoneNumberTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "AdvSearchPhoneNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdvSearchPhoneNumberTextBox(driver, properties)==null) return null;
}
AdvSearchPhoneNumberTextBox.isDisplayed();
return AdvSearchPhoneNumberTextBox;
}

public WebElement verifyEnabled_AdvSearchPhoneNumberTextBox(Properties properties) throws Exception {
try{
AdvSearchPhoneNumberTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdvSearchPhoneNumberTextBox.isEnabled()) {
throw new Exception("AdvSearchPhoneNumberTextBox is not Enabled");
}
return AdvSearchPhoneNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdvSearchPhoneNumberTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "AdvSearchPhoneNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AdvSearchPhoneNumberTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdvSearchPhoneNumberTextBox).perform();
AdvSearchPhoneNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AdvSearchPhoneExtTextBox(String expectedValue, long millis) throws Exception {
AdvSearchPhoneExtTextBox.clear();
if(expectedValue.trim().length()>0){
AdvSearchPhoneExtTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AdvSearchPhoneExtTextBox(Properties properties){
AdvSearchPhoneExtTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdvSearchPhoneExtTextBox(Properties properties){
AdvSearchPhoneExtTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AdvSearchPhoneExtTextBox(){
return AdvSearchPhoneExtTextBox.getAttribute("value");
}

public void assertText_AdvSearchPhoneExtTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AdvSearchPhoneExtTextBox.getText());
}

public boolean verifyText_AdvSearchPhoneExtTextBox(String expectedValue){
if(AdvSearchPhoneExtTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AdvSearchPhoneExtTextBox(String attributeName, String expectedValue){
if(AdvSearchPhoneExtTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdvSearchPhoneExtTextBox(WebDriver driver, Properties properties){
if (getElement_AdvSearchPhoneExtTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "AdvSearchPhoneExtTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdvSearchPhoneExtTextBox(driver, properties)==null) return null;
}
AdvSearchPhoneExtTextBox.isDisplayed();
return AdvSearchPhoneExtTextBox;
}

public WebElement verifyEnabled_AdvSearchPhoneExtTextBox(Properties properties) throws Exception {
try{
AdvSearchPhoneExtTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdvSearchPhoneExtTextBox.isEnabled()) {
throw new Exception("AdvSearchPhoneExtTextBox is not Enabled");
}
return AdvSearchPhoneExtTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdvSearchPhoneExtTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "AdvSearchPhoneExtTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AdvSearchPhoneExtTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdvSearchPhoneExtTextBox).perform();
AdvSearchPhoneExtTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AdvSearchPostalCodeTextBox(String expectedValue, long millis) throws Exception {
AdvSearchPostalCodeTextBox.clear();
if(expectedValue.trim().length()>0){
AdvSearchPostalCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AdvSearchPostalCodeTextBox(Properties properties){
AdvSearchPostalCodeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdvSearchPostalCodeTextBox(Properties properties){
AdvSearchPostalCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AdvSearchPostalCodeTextBox(){
return AdvSearchPostalCodeTextBox.getAttribute("value");
}

public void assertText_AdvSearchPostalCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AdvSearchPostalCodeTextBox.getText());
}

public boolean verifyText_AdvSearchPostalCodeTextBox(String expectedValue){
if(AdvSearchPostalCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AdvSearchPostalCodeTextBox(String attributeName, String expectedValue){
if(AdvSearchPostalCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdvSearchPostalCodeTextBox(WebDriver driver, Properties properties){
if (getElement_AdvSearchPostalCodeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "AdvSearchPostalCodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdvSearchPostalCodeTextBox(driver, properties)==null) return null;
}
AdvSearchPostalCodeTextBox.isDisplayed();
return AdvSearchPostalCodeTextBox;
}

public WebElement verifyEnabled_AdvSearchPostalCodeTextBox(Properties properties) throws Exception {
try{
AdvSearchPostalCodeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdvSearchPostalCodeTextBox.isEnabled()) {
throw new Exception("AdvSearchPostalCodeTextBox is not Enabled");
}
return AdvSearchPostalCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdvSearchPostalCodeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "AdvSearchPostalCodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AdvSearchPostalCodeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdvSearchPostalCodeTextBox).perform();
AdvSearchPostalCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AdvSearchClientIDDropDown(String attributeName, String expectedValue){
if(AdvSearchClientIDDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdvSearchClientIDDropDown(WebDriver driver, Properties properties){
if (getElement_AdvSearchClientIDDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "AdvSearchClientIDDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdvSearchClientIDDropDown(driver, properties)==null) return null;
}
AdvSearchClientIDDropDown.isDisplayed();
return AdvSearchClientIDDropDown;
}

public WebElement verifyEnabled_AdvSearchClientIDDropDown(Properties properties) throws Exception {
try{
AdvSearchClientIDDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdvSearchClientIDDropDown.isEnabled()) {
throw new Exception("AdvSearchClientIDDropDown is not Enabled");
}
return AdvSearchClientIDDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdvSearchClientIDDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "AdvSearchClientIDDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_AdvSearchClientIDDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (AdvSearchClientIDDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_AdvSearchClientIDDropDown(String inputdata, Properties properties){
new Select (AdvSearchClientIDDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_AdvSearchClientIDDropDown(){
return new Select (AdvSearchClientIDDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_AdvSearchClientIDDropDown(){
return new Select (AdvSearchClientIDDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_AdvSearchIdentifierTextBox(String expectedValue, long millis) throws Exception {
AdvSearchIdentifierTextBox.clear();
if(expectedValue.trim().length()>0){
AdvSearchIdentifierTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AdvSearchIdentifierTextBox(Properties properties){
AdvSearchIdentifierTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdvSearchIdentifierTextBox(Properties properties){
AdvSearchIdentifierTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AdvSearchIdentifierTextBox(){
return AdvSearchIdentifierTextBox.getAttribute("value");
}

public void assertText_AdvSearchIdentifierTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AdvSearchIdentifierTextBox.getText());
}

public boolean verifyText_AdvSearchIdentifierTextBox(String expectedValue){
if(AdvSearchIdentifierTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AdvSearchIdentifierTextBox(String attributeName, String expectedValue){
if(AdvSearchIdentifierTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdvSearchIdentifierTextBox(WebDriver driver, Properties properties){
if (getElement_AdvSearchIdentifierTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "AdvSearchIdentifierTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdvSearchIdentifierTextBox(driver, properties)==null) return null;
}
AdvSearchIdentifierTextBox.isDisplayed();
return AdvSearchIdentifierTextBox;
}

public WebElement verifyEnabled_AdvSearchIdentifierTextBox(Properties properties) throws Exception {
try{
AdvSearchIdentifierTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdvSearchIdentifierTextBox.isEnabled()) {
throw new Exception("AdvSearchIdentifierTextBox is not Enabled");
}
return AdvSearchIdentifierTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdvSearchIdentifierTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "AdvSearchIdentifierTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AdvSearchIdentifierTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdvSearchIdentifierTextBox).perform();
AdvSearchIdentifierTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdvSearchSearchButton(Properties properties){
AdvSearchSearchButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdvSearchSearchButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdvSearchSearchButton).click(AdvSearchSearchButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdvSearchSearchButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AdvSearchSearchButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AdvSearchSearchButton(String attributeName, String expectedValue){
if(AdvSearchSearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdvSearchSearchButton(WebDriver driver, Properties properties){
if (getElement_AdvSearchSearchButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "AdvSearchSearchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdvSearchSearchButton(driver, properties)==null) return null;
}
AdvSearchSearchButton.isDisplayed();
return AdvSearchSearchButton;
}

public WebElement verifyEnabled_AdvSearchSearchButton(Properties properties) throws Exception {
try{
AdvSearchSearchButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdvSearchSearchButton.isEnabled()) {
throw new Exception("AdvSearchSearchButton is not Enabled");
}
return AdvSearchSearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdvSearchSearchButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "AdvSearchSearchButton");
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
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "CreateClientButton");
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
return waitForObject(driver, properties, ImmunizeClient.PAGE, "CreateClientButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateClientLabel(Properties properties){
CreateClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateClientLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreateClientLabel).click(CreateClientLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateClientLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateClientLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CreateClientLabel(){
return CreateClientLabel.getText();
}

public void assertText_CreateClientLabel(String expectedValue){
Assert.assertEquals(expectedValue, CreateClientLabel.getText());
}

public boolean verifyText_CreateClientLabel(String expectedValue){
if(CreateClientLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CreateClientLabel(String attributeName, String expectedValue){
if(CreateClientLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateClientLabel(WebDriver driver, Properties properties){
if (getElement_CreateClientLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "CreateClientLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CreateClientLabel(driver, properties)==null) return null;
}
CreateClientLabel.isDisplayed();
return CreateClientLabel;
}

public WebElement verifyEnabled_CreateClientLabel(Properties properties) throws Exception {
try{
CreateClientLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CreateClientLabel.isEnabled()) {
throw new Exception("CreateClientLabel is not Enabled");
}
return CreateClientLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateClientLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "CreateClientLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CreateClientLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreateClientLabel).perform();
CreateClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderButton(Properties properties){
GenderButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GenderButton).click(GenderButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenderButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenderButton(String attributeName, String expectedValue){
if(GenderButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenderButton(WebDriver driver, Properties properties){
if (getElement_GenderButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "GenderButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GenderButton(driver, properties)==null) return null;
}
GenderButton.isDisplayed();
return GenderButton;
}

public WebElement verifyEnabled_GenderButton(Properties properties) throws Exception {
try{
GenderButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GenderButton.isEnabled()) {
throw new Exception("GenderButton is not Enabled");
}
return GenderButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenderButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "GenderButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_FemaleLabel(Properties properties){
FemaleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FemaleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FemaleLabel).click(FemaleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FemaleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FemaleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FemaleLabel(){
return FemaleLabel.getText();
}

public void assertText_FemaleLabel(String expectedValue){
Assert.assertEquals(expectedValue, FemaleLabel.getText());
}

public boolean verifyText_FemaleLabel(String expectedValue){
if(FemaleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FemaleLabel(String attributeName, String expectedValue){
if(FemaleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FemaleLabel(WebDriver driver, Properties properties){
if (getElement_FemaleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "FemaleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FemaleLabel(driver, properties)==null) return null;
}
FemaleLabel.isDisplayed();
return FemaleLabel;
}

public WebElement verifyEnabled_FemaleLabel(Properties properties) throws Exception {
try{
FemaleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FemaleLabel.isEnabled()) {
throw new Exception("FemaleLabel is not Enabled");
}
return FemaleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FemaleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "FemaleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FemaleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FemaleLabel).perform();
FemaleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MaleLabel(Properties properties){
MaleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MaleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MaleLabel).click(MaleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MaleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MaleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_MaleLabel(){
return MaleLabel.getText();
}

public void assertText_MaleLabel(String expectedValue){
Assert.assertEquals(expectedValue, MaleLabel.getText());
}

public boolean verifyText_MaleLabel(String expectedValue){
if(MaleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MaleLabel(String attributeName, String expectedValue){
if(MaleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MaleLabel(WebDriver driver, Properties properties){
if (getElement_MaleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "MaleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MaleLabel(driver, properties)==null) return null;
}
MaleLabel.isDisplayed();
return MaleLabel;
}

public WebElement verifyEnabled_MaleLabel(Properties properties) throws Exception {
try{
MaleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MaleLabel.isEnabled()) {
throw new Exception("MaleLabel is not Enabled");
}
return MaleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MaleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "MaleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MaleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MaleLabel).perform();
MaleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OtherLabel(Properties properties){
OtherLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OtherLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OtherLabel).click(OtherLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OtherLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OtherLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OtherLabel(){
return OtherLabel.getText();
}

public void assertText_OtherLabel(String expectedValue){
Assert.assertEquals(expectedValue, OtherLabel.getText());
}

public boolean verifyText_OtherLabel(String expectedValue){
if(OtherLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OtherLabel(String attributeName, String expectedValue){
if(OtherLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OtherLabel(WebDriver driver, Properties properties){
if (getElement_OtherLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "OtherLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OtherLabel(driver, properties)==null) return null;
}
OtherLabel.isDisplayed();
return OtherLabel;
}

public WebElement verifyEnabled_OtherLabel(Properties properties) throws Exception {
try{
OtherLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OtherLabel.isEnabled()) {
throw new Exception("OtherLabel is not Enabled");
}
return OtherLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OtherLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "OtherLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OtherLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OtherLabel).perform();
OtherLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UndifferentiatedLabel(Properties properties){
UndifferentiatedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UndifferentiatedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UndifferentiatedLabel).click(UndifferentiatedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UndifferentiatedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UndifferentiatedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_UndifferentiatedLabel(){
return UndifferentiatedLabel.getText();
}

public void assertText_UndifferentiatedLabel(String expectedValue){
Assert.assertEquals(expectedValue, UndifferentiatedLabel.getText());
}

public boolean verifyText_UndifferentiatedLabel(String expectedValue){
if(UndifferentiatedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UndifferentiatedLabel(String attributeName, String expectedValue){
if(UndifferentiatedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UndifferentiatedLabel(WebDriver driver, Properties properties){
if (getElement_UndifferentiatedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "UndifferentiatedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UndifferentiatedLabel(driver, properties)==null) return null;
}
UndifferentiatedLabel.isDisplayed();
return UndifferentiatedLabel;
}

public WebElement verifyEnabled_UndifferentiatedLabel(Properties properties) throws Exception {
try{
UndifferentiatedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UndifferentiatedLabel.isEnabled()) {
throw new Exception("UndifferentiatedLabel is not Enabled");
}
return UndifferentiatedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UndifferentiatedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "UndifferentiatedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UndifferentiatedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UndifferentiatedLabel).perform();
UndifferentiatedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UnknownLabel(Properties properties){
UnknownLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UnknownLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UnknownLabel).click(UnknownLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UnknownLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UnknownLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_UnknownLabel(){
return UnknownLabel.getText();
}

public void assertText_UnknownLabel(String expectedValue){
Assert.assertEquals(expectedValue, UnknownLabel.getText());
}

public boolean verifyText_UnknownLabel(String expectedValue){
if(UnknownLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UnknownLabel(String attributeName, String expectedValue){
if(UnknownLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UnknownLabel(WebDriver driver, Properties properties){
if (getElement_UnknownLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "UnknownLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UnknownLabel(driver, properties)==null) return null;
}
UnknownLabel.isDisplayed();
return UnknownLabel;
}

public WebElement verifyEnabled_UnknownLabel(Properties properties) throws Exception {
try{
UnknownLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UnknownLabel.isEnabled()) {
throw new Exception("UnknownLabel is not Enabled");
}
return UnknownLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UnknownLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "UnknownLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UnknownLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UnknownLabel).perform();
UnknownLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoResultsFoundLabel(Properties properties){
NoResultsFoundLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoResultsFoundLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NoResultsFoundLabel).click(NoResultsFoundLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoResultsFoundLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NoResultsFoundLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NoResultsFoundLabel(){
return NoResultsFoundLabel.getText();
}

public void assertText_NoResultsFoundLabel(String expectedValue){
Assert.assertEquals(expectedValue, NoResultsFoundLabel.getText());
}

public boolean verifyText_NoResultsFoundLabel(String expectedValue){
if(NoResultsFoundLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NoResultsFoundLabel(String attributeName, String expectedValue){
if(NoResultsFoundLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NoResultsFoundLabel(WebDriver driver, Properties properties){
if (getElement_NoResultsFoundLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "NoResultsFoundLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NoResultsFoundLabel(driver, properties)==null) return null;
}
NoResultsFoundLabel.isDisplayed();
return NoResultsFoundLabel;
}

public WebElement verifyEnabled_NoResultsFoundLabel(Properties properties) throws Exception {
try{
NoResultsFoundLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NoResultsFoundLabel.isEnabled()) {
throw new Exception("NoResultsFoundLabel is not Enabled");
}
return NoResultsFoundLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NoResultsFoundLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "NoResultsFoundLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NoResultsFoundLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NoResultsFoundLabel).perform();
NoResultsFoundLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OIIDLabel(Properties properties){
OIIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OIIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OIIDLabel).click(OIIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OIIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OIIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OIIDLabel(){
return OIIDLabel.getText();
}

public void assertText_OIIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, OIIDLabel.getText());
}

public boolean verifyText_OIIDLabel(String expectedValue){
if(OIIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OIIDLabel(String attributeName, String expectedValue){
if(OIIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OIIDLabel(WebDriver driver, Properties properties){
if (getElement_OIIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ImmunizeClient.PAGE, "OIIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OIIDLabel(driver, properties)==null) return null;
}
OIIDLabel.isDisplayed();
return OIIDLabel;
}

public WebElement verifyEnabled_OIIDLabel(Properties properties) throws Exception {
try{
OIIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OIIDLabel.isEnabled()) {
throw new Exception("OIIDLabel is not Enabled");
}
return OIIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OIIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ImmunizeClient.PAGE, "OIIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OIIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OIIDLabel).perform();
OIIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "ImmunizeClient [DashboardLabel]";
if (verifyPresent_DashboardLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [ImmunizeClientTileLink]";
if (verifyPresent_ImmunizeClientTileLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [GuidedWorkflowLabel]";
if (verifyPresent_GuidedWorkflowLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [SearchCreateClientLabel]";
if (verifyPresent_SearchCreateClientLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [ClientDetailsLabel]";
if (verifyPresent_ClientDetailsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [ImmunizationProfileLabel]";
if (verifyPresent_ImmunizationProfileLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [SelectImmunizationEventLabel]";
if (verifyPresent_SelectImmunizationEventLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [SpecifyAgentsLabel]";
if (verifyPresent_SpecifyAgentsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [RecordConsentLabel]";
if (verifyPresent_RecordConsentLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [DoseInformationLabel]";
if (verifyPresent_DoseInformationLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [NextButton]";
if (verifyPresent_NextButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [HCNLabel]";
if (verifyPresent_HCNLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [HCNTextBox]";
if (verifyPresent_HCNTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [AdvancedSearchButton]";
if (verifyPresent_AdvancedSearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [SearchResultsLabel]";
if (verifyPresent_SearchResultsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [SearchTableClientIDLabel]";
if (verifyPresent_SearchTableClientIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [SearchTableHCNLabel]";
if (verifyPresent_SearchTableHCNLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [SearchTableLastNameLabel]";
if (verifyPresent_SearchTableLastNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [SearchTableFirstNameLabel]";
if (verifyPresent_SearchTableFirstNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [SearchTableMiddleNameLabel]";
if (verifyPresent_SearchTableMiddleNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [SearchTableGenderLabel]";
if (verifyPresent_SearchTableGenderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [SearchTableDOBLabel]";
if (verifyPresent_SearchTableDOBLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [SearchTablePostalCodeLabel]";
if (verifyPresent_SearchTablePostalCodeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [SearchTablePhoneNumberLabel]";
if (verifyPresent_SearchTablePhoneNumberLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [AdvancedSearchLabel]";
if (verifyPresent_AdvancedSearchLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [AdvSearchHCNTextBox]";
if (verifyPresent_AdvSearchHCNTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [AdvSearchLastNameTextBox]";
if (verifyPresent_AdvSearchLastNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [AdvSearchFirstNameTextBox]";
if (verifyPresent_AdvSearchFirstNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [AdvSearchMiddleNameTextBox]";
if (verifyPresent_AdvSearchMiddleNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [AdvSearchDOBTextBox]";
if (verifyPresent_AdvSearchDOBTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [AdvSearchGenderDropDown]";
if (verifyPresent_AdvSearchGenderDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [AdvSearchPhoneCountryNameDropDown]";
if (verifyPresent_AdvSearchPhoneCountryNameDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [AdvSearchPhoneCountryCodeTextBox]";
if (verifyPresent_AdvSearchPhoneCountryCodeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [AdvSearchPhoneNumberTextBox]";
if (verifyPresent_AdvSearchPhoneNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [AdvSearchPhoneExtTextBox]";
if (verifyPresent_AdvSearchPhoneExtTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [AdvSearchPostalCodeTextBox]";
if (verifyPresent_AdvSearchPostalCodeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [AdvSearchClientIDDropDown]";
if (verifyPresent_AdvSearchClientIDDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [AdvSearchIdentifierTextBox]";
if (verifyPresent_AdvSearchIdentifierTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [AdvSearchSearchButton]";
if (verifyPresent_AdvSearchSearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [CreateClientButton]";
if (verifyPresent_CreateClientButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [CreateClientLabel]";
if (verifyPresent_CreateClientLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [GenderButton]";
if (verifyPresent_GenderButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [FemaleLabel]";
if (verifyPresent_FemaleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [MaleLabel]";
if (verifyPresent_MaleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [OtherLabel]";
if (verifyPresent_OtherLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [UndifferentiatedLabel]";
if (verifyPresent_UndifferentiatedLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [UnknownLabel]";
if (verifyPresent_UnknownLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [NoResultsFoundLabel]";
if (verifyPresent_NoResultsFoundLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ImmunizeClient [OIIDLabel]";
if (verifyPresent_OIIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
