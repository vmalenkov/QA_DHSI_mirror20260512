package pageObjects.Covax;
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

public class ClientSearch extends  pageObjects.BasePage {

public static final String PAGE = "Covax.ClientSearch";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_Covax.json";

@SearchWith (inPage = ClientSearch.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientSearchTabLabel")
private WebElement ClientSearchTabLabel;

@SearchWith (inPage = ClientSearch.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HCNTextBox")
private WebElement HCNTextBox;

@SearchWith (inPage = ClientSearch.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HCNUnavailableCheckBox")
private WebElement HCNUnavailableCheckBox;

@SearchWith (inPage = ClientSearch.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchClientButton")
private WebElement SearchClientButton;

@SearchWith (inPage = ClientSearch.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateNewClientButton")
private WebElement CreateNewClientButton;

@SearchWith (inPage = ClientSearch.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClearButton")
private WebElement ClearButton;

@SearchWith (inPage = ClientSearch.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchClientLabel")
private WebElement SearchClientLabel;

@SearchWith (inPage = ClientSearch.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstNameTextBox")
private WebElement FirstNameTextBox;

@SearchWith (inPage = ClientSearch.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastNameTextBox")
private WebElement LastNameTextBox;

@SearchWith (inPage = ClientSearch.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenderLabel")
private WebElement GenderLabel;
private String defaultvalue_GenderLabel = "";
public String defaultvalue_GenderLabel (){
return defaultvalue_GenderLabel;
}


@SearchWith (inPage = ClientSearch.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DOBTextBox")
private WebElement DOBTextBox;

@SearchWith (inPage = ClientSearch.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProvincialRegistryLabel")
private WebElement ProvincialRegistryLabel;

@SearchWith (inPage = ClientSearch.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PreviousButton")
private WebElement PreviousButton;

@SearchWith (inPage = ClientSearch.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NextButton")
private WebElement NextButton;

@SearchWith (inPage = ClientSearch.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NoRecordFoundLabel")
private WebElement NoRecordFoundLabel;
private String defaultvalue_NoRecordFoundLabel = "No Records Found";
public String defaultvalue_NoRecordFoundLabel (){
return defaultvalue_NoRecordFoundLabel;
}


@SearchWith (inPage = ClientSearch.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientSearchResultsLabel")
private WebElement ClientSearchResultsLabel;

@SearchWith (inPage = ClientSearch.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientNameLink")
private WebElement ClientNameLink;

public void click_ClientSearchTabLabel(Properties properties){
ClientSearchTabLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSearchTabLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSearchTabLabel).click(ClientSearchTabLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSearchTabLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientSearchTabLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientSearchTabLabel(){
return ClientSearchTabLabel.getText();
}

public void assertText_ClientSearchTabLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientSearchTabLabel.getText());
}

public boolean verifyText_ClientSearchTabLabel(String expectedValue){
if(ClientSearchTabLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientSearchTabLabel(String attributeName, String expectedValue){
if(ClientSearchTabLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientSearchTabLabel(WebDriver driver, Properties properties){
if (getElement_ClientSearchTabLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearch.PAGE, "ClientSearchTabLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientSearchTabLabel(driver, properties)==null) return null;
}
ClientSearchTabLabel.isDisplayed();
return ClientSearchTabLabel;
}

public WebElement verifyEnabled_ClientSearchTabLabel(Properties properties) throws Exception {
try{
ClientSearchTabLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientSearchTabLabel.isEnabled()) {
throw new Exception("ClientSearchTabLabel is not Enabled");
}
return ClientSearchTabLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientSearchTabLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearch.PAGE, "ClientSearchTabLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientSearchTabLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSearchTabLabel).perform();
ClientSearchTabLabel.click();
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
ObjectRepository.updateRepository(ClientSearch.PAGE, "HCNTextBox");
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
return waitForObject(driver, properties, ClientSearch.PAGE, "HCNTextBox");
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

public boolean verifyAttribute_HCNUnavailableCheckBox(String attributeName, String expectedValue){
if(HCNUnavailableCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HCNUnavailableCheckBox(WebDriver driver, Properties properties){
if (getElement_HCNUnavailableCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearch.PAGE, "HCNUnavailableCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HCNUnavailableCheckBox(driver, properties)==null) return null;
}
HCNUnavailableCheckBox.isDisplayed();
return HCNUnavailableCheckBox;
}

public WebElement verifyEnabled_HCNUnavailableCheckBox(Properties properties) throws Exception {
try{
HCNUnavailableCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HCNUnavailableCheckBox.isEnabled()) {
throw new Exception("HCNUnavailableCheckBox is not Enabled");
}
return HCNUnavailableCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HCNUnavailableCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearch.PAGE, "HCNUnavailableCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HCNUnavailableCheckBox(Properties properties){
if(!HCNUnavailableCheckBox.isSelected()){
HCNUnavailableCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_HCNUnavailableCheckBox(Properties properties){
if(HCNUnavailableCheckBox.isSelected()){
HCNUnavailableCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_HCNUnavailableCheckBox(){
return HCNUnavailableCheckBox.isSelected();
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
ObjectRepository.updateRepository(ClientSearch.PAGE, "SearchClientButton");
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
return waitForObject(driver, properties, ClientSearch.PAGE, "SearchClientButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateNewClientButton(Properties properties){
CreateNewClientButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewClientButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreateNewClientButton).click(CreateNewClientButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewClientButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateNewClientButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateNewClientButton(String attributeName, String expectedValue){
if(CreateNewClientButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateNewClientButton(WebDriver driver, Properties properties){
if (getElement_CreateNewClientButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearch.PAGE, "CreateNewClientButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CreateNewClientButton(driver, properties)==null) return null;
}
CreateNewClientButton.isDisplayed();
return CreateNewClientButton;
}

public WebElement verifyEnabled_CreateNewClientButton(Properties properties) throws Exception {
try{
CreateNewClientButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CreateNewClientButton.isEnabled()) {
throw new Exception("CreateNewClientButton is not Enabled");
}
return CreateNewClientButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateNewClientButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearch.PAGE, "CreateNewClientButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ClearButton(Properties properties){
ClearButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClearButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClearButton).click(ClearButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClearButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClearButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ClearButton(String attributeName, String expectedValue){
if(ClearButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClearButton(WebDriver driver, Properties properties){
if (getElement_ClearButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearch.PAGE, "ClearButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClearButton(driver, properties)==null) return null;
}
ClearButton.isDisplayed();
return ClearButton;
}

public WebElement verifyEnabled_ClearButton(Properties properties) throws Exception {
try{
ClearButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClearButton.isEnabled()) {
throw new Exception("ClearButton is not Enabled");
}
return ClearButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClearButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearch.PAGE, "ClearButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SearchClientLabel(Properties properties){
SearchClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchClientLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchClientLabel).click(SearchClientLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchClientLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchClientLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchClientLabel(){
return SearchClientLabel.getText();
}

public void assertText_SearchClientLabel(String expectedValue){
Assert.assertEquals(expectedValue, SearchClientLabel.getText());
}

public boolean verifyText_SearchClientLabel(String expectedValue){
if(SearchClientLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchClientLabel(String attributeName, String expectedValue){
if(SearchClientLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchClientLabel(WebDriver driver, Properties properties){
if (getElement_SearchClientLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearch.PAGE, "SearchClientLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchClientLabel(driver, properties)==null) return null;
}
SearchClientLabel.isDisplayed();
return SearchClientLabel;
}

public WebElement verifyEnabled_SearchClientLabel(Properties properties) throws Exception {
try{
SearchClientLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchClientLabel.isEnabled()) {
throw new Exception("SearchClientLabel is not Enabled");
}
return SearchClientLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchClientLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearch.PAGE, "SearchClientLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchClientLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchClientLabel).perform();
SearchClientLabel.click();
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
ObjectRepository.updateRepository(ClientSearch.PAGE, "FirstNameTextBox");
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
return waitForObject(driver, properties, ClientSearch.PAGE, "FirstNameTextBox");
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
ObjectRepository.updateRepository(ClientSearch.PAGE, "LastNameTextBox");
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
return waitForObject(driver, properties, ClientSearch.PAGE, "LastNameTextBox");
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

public void click_GenderLabel(Properties properties){
GenderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GenderLabel).click(GenderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_GenderLabel(){
return GenderLabel.getText();
}

public void assertText_GenderLabel(String expectedValue){
Assert.assertEquals(expectedValue, GenderLabel.getText());
}

public boolean verifyText_GenderLabel(String expectedValue){
if(GenderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_GenderLabel(String attributeName, String expectedValue){
if(GenderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenderLabel(WebDriver driver, Properties properties){
if (getElement_GenderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearch.PAGE, "GenderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GenderLabel(driver, properties)==null) return null;
}
GenderLabel.isDisplayed();
return GenderLabel;
}

public WebElement verifyEnabled_GenderLabel(Properties properties) throws Exception {
try{
GenderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GenderLabel.isEnabled()) {
throw new Exception("GenderLabel is not Enabled");
}
return GenderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearch.PAGE, "GenderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_GenderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GenderLabel).perform();
GenderLabel.click();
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
ObjectRepository.updateRepository(ClientSearch.PAGE, "DOBTextBox");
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
return waitForObject(driver, properties, ClientSearch.PAGE, "DOBTextBox");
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

public void click_ProvincialRegistryLabel(Properties properties){
ProvincialRegistryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProvincialRegistryLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProvincialRegistryLabel).click(ProvincialRegistryLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProvincialRegistryLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProvincialRegistryLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProvincialRegistryLabel(){
return ProvincialRegistryLabel.getText();
}

public void assertText_ProvincialRegistryLabel(String expectedValue){
Assert.assertEquals(expectedValue, ProvincialRegistryLabel.getText());
}

public boolean verifyText_ProvincialRegistryLabel(String expectedValue){
if(ProvincialRegistryLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProvincialRegistryLabel(String attributeName, String expectedValue){
if(ProvincialRegistryLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProvincialRegistryLabel(WebDriver driver, Properties properties){
if (getElement_ProvincialRegistryLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearch.PAGE, "ProvincialRegistryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProvincialRegistryLabel(driver, properties)==null) return null;
}
ProvincialRegistryLabel.isDisplayed();
return ProvincialRegistryLabel;
}

public WebElement verifyEnabled_ProvincialRegistryLabel(Properties properties) throws Exception {
try{
ProvincialRegistryLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProvincialRegistryLabel.isEnabled()) {
throw new Exception("ProvincialRegistryLabel is not Enabled");
}
return ProvincialRegistryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProvincialRegistryLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearch.PAGE, "ProvincialRegistryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProvincialRegistryLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProvincialRegistryLabel).perform();
ProvincialRegistryLabel.click();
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
ObjectRepository.updateRepository(ClientSearch.PAGE, "PreviousButton");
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
return waitForObject(driver, properties, ClientSearch.PAGE, "PreviousButton");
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
ObjectRepository.updateRepository(ClientSearch.PAGE, "NextButton");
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
return waitForObject(driver, properties, ClientSearch.PAGE, "NextButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NoRecordFoundLabel(Properties properties){
NoRecordFoundLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoRecordFoundLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NoRecordFoundLabel).click(NoRecordFoundLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NoRecordFoundLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NoRecordFoundLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NoRecordFoundLabel(){
return NoRecordFoundLabel.getText();
}

public void assertText_NoRecordFoundLabel(String expectedValue){
Assert.assertEquals(expectedValue, NoRecordFoundLabel.getText());
}

public boolean verifyText_NoRecordFoundLabel(String expectedValue){
if(NoRecordFoundLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NoRecordFoundLabel(String attributeName, String expectedValue){
if(NoRecordFoundLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NoRecordFoundLabel(WebDriver driver, Properties properties){
if (getElement_NoRecordFoundLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearch.PAGE, "NoRecordFoundLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NoRecordFoundLabel(driver, properties)==null) return null;
}
NoRecordFoundLabel.isDisplayed();
return NoRecordFoundLabel;
}

public WebElement verifyEnabled_NoRecordFoundLabel(Properties properties) throws Exception {
try{
NoRecordFoundLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NoRecordFoundLabel.isEnabled()) {
throw new Exception("NoRecordFoundLabel is not Enabled");
}
return NoRecordFoundLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NoRecordFoundLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearch.PAGE, "NoRecordFoundLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NoRecordFoundLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NoRecordFoundLabel).perform();
NoRecordFoundLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSearchResultsLabel(Properties properties){
ClientSearchResultsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSearchResultsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSearchResultsLabel).click(ClientSearchResultsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSearchResultsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientSearchResultsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientSearchResultsLabel(){
return ClientSearchResultsLabel.getText();
}

public void assertText_ClientSearchResultsLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientSearchResultsLabel.getText());
}

public boolean verifyText_ClientSearchResultsLabel(String expectedValue){
if(ClientSearchResultsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientSearchResultsLabel(String attributeName, String expectedValue){
if(ClientSearchResultsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientSearchResultsLabel(WebDriver driver, Properties properties){
if (getElement_ClientSearchResultsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearch.PAGE, "ClientSearchResultsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientSearchResultsLabel(driver, properties)==null) return null;
}
ClientSearchResultsLabel.isDisplayed();
return ClientSearchResultsLabel;
}

public WebElement verifyEnabled_ClientSearchResultsLabel(Properties properties) throws Exception {
try{
ClientSearchResultsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientSearchResultsLabel.isEnabled()) {
throw new Exception("ClientSearchResultsLabel is not Enabled");
}
return ClientSearchResultsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientSearchResultsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearch.PAGE, "ClientSearchResultsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientSearchResultsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSearchResultsLabel).perform();
ClientSearchResultsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientNameLink(Properties properties){
ClientNameLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientNameLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientNameLink).click(ClientNameLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientNameLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientNameLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientNameLink(){
return ClientNameLink.getText();
}

public void assertText_ClientNameLink(String expectedValue){
Assert.assertEquals(expectedValue, ClientNameLink.getText());
}

public boolean verifyText_ClientNameLink(String expectedValue){
if(ClientNameLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientNameLink(String attributeName, String expectedValue){
if(ClientNameLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientNameLink(WebDriver driver, Properties properties){
if (getElement_ClientNameLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSearch.PAGE, "ClientNameLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientNameLink(driver, properties)==null) return null;
}
ClientNameLink.isDisplayed();
return ClientNameLink;
}

public WebElement verifyEnabled_ClientNameLink(Properties properties) throws Exception {
try{
ClientNameLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientNameLink.isEnabled()) {
throw new Exception("ClientNameLink is not Enabled");
}
return ClientNameLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientNameLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSearch.PAGE, "ClientNameLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientNameLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientNameLink).perform();
ClientNameLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "ClientSearch [ClientSearchTabLabel]";
if (verifyPresent_ClientSearchTabLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearch [HCNTextBox]";
if (verifyPresent_HCNTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearch [HCNUnavailableCheckBox]";
if (verifyPresent_HCNUnavailableCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearch [SearchClientButton]";
if (verifyPresent_SearchClientButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearch [CreateNewClientButton]";
if (verifyPresent_CreateNewClientButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearch [ClearButton]";
if (verifyPresent_ClearButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearch [SearchClientLabel]";
if (verifyPresent_SearchClientLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearch [FirstNameTextBox]";
if (verifyPresent_FirstNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearch [LastNameTextBox]";
if (verifyPresent_LastNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearch [GenderLabel]";
if (verifyPresent_GenderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearch [DOBTextBox]";
if (verifyPresent_DOBTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearch [ProvincialRegistryLabel]";
if (verifyPresent_ProvincialRegistryLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearch [PreviousButton]";
if (verifyPresent_PreviousButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearch [NextButton]";
if (verifyPresent_NextButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearch [NoRecordFoundLabel]";
if (verifyPresent_NoRecordFoundLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearch [ClientSearchResultsLabel]";
if (verifyPresent_ClientSearchResultsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSearch [ClientNameLink]";
if (verifyPresent_ClientNameLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
