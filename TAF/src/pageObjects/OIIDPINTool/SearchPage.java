package pageObjects.OIIDPINTool;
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

public class SearchPage extends  pageObjects.BasePage {

public static final String PAGE = "OIIDPINTool.SearchPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_extentions.json";

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HeaderTitleLabel")
private WebElement HeaderTitleLabel;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OIIDSearchTextBox")
private WebElement OIIDSearchTextBox;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OIIDSearchButton")
private WebElement OIIDSearchButton;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OIIDClearButton")
private WebElement OIIDClearButton;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResetPINButton")
private WebElement ResetPINButton;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UpdateEmailButton")
private WebElement UpdateEmailButton;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DisablePINButton")
private WebElement DisablePINButton;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientTabButton")
private WebElement ClientTabButton;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LoginAttemptsButton")
private WebElement LoginAttemptsButton;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientFirstNameLabel")
private WebElement ClientFirstNameLabel;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientMiddleNameLabel")
private WebElement ClientMiddleNameLabel;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientLastNameLabel")
private WebElement ClientLastNameLabel;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientHCNLabel")
private WebElement ClientHCNLabel;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientGenderLabel")
private WebElement ClientGenderLabel;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientDOBLabel")
private WebElement ClientDOBLabel;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientAgeLabel")
private WebElement ClientAgeLabel;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastRequestHistoryButton")
private WebElement LastRequestHistoryButton;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastRequestDescriptionLabel")
private WebElement LastRequestDescriptionLabel;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequestorFirstNameLabel")
private WebElement RequestorFirstNameLabel;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequestorLastNameLabel")
private WebElement RequestorLastNameLabel;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastRequestRelationshipToClientLabel")
private WebElement LastRequestRelationshipToClientLabel;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastRequestPhoneNumberLabel")
private WebElement LastRequestPhoneNumberLabel;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastRequestEmailLabel")
private WebElement LastRequestEmailLabel;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastRequestDateAndTimeLabel")
private WebElement LastRequestDateAndTimeLabel;

@SearchWith (inPage = SearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastRequestPHULabel")
private WebElement LastRequestPHULabel;

public void click_HeaderTitleLabel(Properties properties){
HeaderTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HeaderTitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HeaderTitleLabel).click(HeaderTitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HeaderTitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HeaderTitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HeaderTitleLabel(){
return HeaderTitleLabel.getText();
}

public void assertText_HeaderTitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, HeaderTitleLabel.getText());
}

public boolean verifyText_HeaderTitleLabel(String expectedValue){
if(HeaderTitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HeaderTitleLabel(String attributeName, String expectedValue){
if(HeaderTitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HeaderTitleLabel(WebDriver driver, Properties properties){
if (getElement_HeaderTitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "HeaderTitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HeaderTitleLabel(driver, properties)==null) return null;
}
HeaderTitleLabel.isDisplayed();
return HeaderTitleLabel;
}

public WebElement verifyEnabled_HeaderTitleLabel(Properties properties) throws Exception {
try{
HeaderTitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HeaderTitleLabel.isEnabled()) {
throw new Exception("HeaderTitleLabel is not Enabled");
}
return HeaderTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HeaderTitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "HeaderTitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HeaderTitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HeaderTitleLabel).perform();
HeaderTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_OIIDSearchTextBox(String expectedValue, long millis) throws Exception {
OIIDSearchTextBox.clear();
if(expectedValue.trim().length()>0){
OIIDSearchTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OIIDSearchTextBox(Properties properties){
OIIDSearchTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OIIDSearchTextBox(Properties properties){
OIIDSearchTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OIIDSearchTextBox(){
return OIIDSearchTextBox.getAttribute("value");
}

public void assertText_OIIDSearchTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OIIDSearchTextBox.getText());
}

public boolean verifyText_OIIDSearchTextBox(String expectedValue){
if(OIIDSearchTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OIIDSearchTextBox(String attributeName, String expectedValue){
if(OIIDSearchTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OIIDSearchTextBox(WebDriver driver, Properties properties){
if (getElement_OIIDSearchTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "OIIDSearchTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OIIDSearchTextBox(driver, properties)==null) return null;
}
OIIDSearchTextBox.isDisplayed();
return OIIDSearchTextBox;
}

public WebElement verifyEnabled_OIIDSearchTextBox(Properties properties) throws Exception {
try{
OIIDSearchTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OIIDSearchTextBox.isEnabled()) {
throw new Exception("OIIDSearchTextBox is not Enabled");
}
return OIIDSearchTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OIIDSearchTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "OIIDSearchTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OIIDSearchTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OIIDSearchTextBox).perform();
OIIDSearchTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OIIDSearchButton(Properties properties){
OIIDSearchButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OIIDSearchButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OIIDSearchButton).click(OIIDSearchButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OIIDSearchButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OIIDSearchButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_OIIDSearchButton(String attributeName, String expectedValue){
if(OIIDSearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OIIDSearchButton(WebDriver driver, Properties properties){
if (getElement_OIIDSearchButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "OIIDSearchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OIIDSearchButton(driver, properties)==null) return null;
}
OIIDSearchButton.isDisplayed();
return OIIDSearchButton;
}

public WebElement verifyEnabled_OIIDSearchButton(Properties properties) throws Exception {
try{
OIIDSearchButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OIIDSearchButton.isEnabled()) {
throw new Exception("OIIDSearchButton is not Enabled");
}
return OIIDSearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OIIDSearchButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "OIIDSearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_OIIDClearButton(Properties properties){
OIIDClearButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OIIDClearButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OIIDClearButton).click(OIIDClearButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OIIDClearButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OIIDClearButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_OIIDClearButton(String attributeName, String expectedValue){
if(OIIDClearButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OIIDClearButton(WebDriver driver, Properties properties){
if (getElement_OIIDClearButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "OIIDClearButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OIIDClearButton(driver, properties)==null) return null;
}
OIIDClearButton.isDisplayed();
return OIIDClearButton;
}

public WebElement verifyEnabled_OIIDClearButton(Properties properties) throws Exception {
try{
OIIDClearButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OIIDClearButton.isEnabled()) {
throw new Exception("OIIDClearButton is not Enabled");
}
return OIIDClearButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OIIDClearButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "OIIDClearButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ResetPINButton(Properties properties){
ResetPINButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetPINButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ResetPINButton).click(ResetPINButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetPINButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResetPINButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ResetPINButton(String attributeName, String expectedValue){
if(ResetPINButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResetPINButton(WebDriver driver, Properties properties){
if (getElement_ResetPINButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "ResetPINButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ResetPINButton(driver, properties)==null) return null;
}
ResetPINButton.isDisplayed();
return ResetPINButton;
}

public WebElement verifyEnabled_ResetPINButton(Properties properties) throws Exception {
try{
ResetPINButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ResetPINButton.isEnabled()) {
throw new Exception("ResetPINButton is not Enabled");
}
return ResetPINButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResetPINButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "ResetPINButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_UpdateEmailButton(Properties properties){
UpdateEmailButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateEmailButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateEmailButton).click(UpdateEmailButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateEmailButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateEmailButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateEmailButton(String attributeName, String expectedValue){
if(UpdateEmailButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateEmailButton(WebDriver driver, Properties properties){
if (getElement_UpdateEmailButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "UpdateEmailButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UpdateEmailButton(driver, properties)==null) return null;
}
UpdateEmailButton.isDisplayed();
return UpdateEmailButton;
}

public WebElement verifyEnabled_UpdateEmailButton(Properties properties) throws Exception {
try{
UpdateEmailButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UpdateEmailButton.isEnabled()) {
throw new Exception("UpdateEmailButton is not Enabled");
}
return UpdateEmailButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UpdateEmailButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "UpdateEmailButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DisablePINButton(Properties properties){
DisablePINButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DisablePINButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DisablePINButton).click(DisablePINButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DisablePINButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DisablePINButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DisablePINButton(String attributeName, String expectedValue){
if(DisablePINButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DisablePINButton(WebDriver driver, Properties properties){
if (getElement_DisablePINButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "DisablePINButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DisablePINButton(driver, properties)==null) return null;
}
DisablePINButton.isDisplayed();
return DisablePINButton;
}

public WebElement verifyEnabled_DisablePINButton(Properties properties) throws Exception {
try{
DisablePINButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DisablePINButton.isEnabled()) {
throw new Exception("DisablePINButton is not Enabled");
}
return DisablePINButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DisablePINButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "DisablePINButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ClientTabButton(Properties properties){
ClientTabButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientTabButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientTabButton).click(ClientTabButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientTabButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientTabButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ClientTabButton(String attributeName, String expectedValue){
if(ClientTabButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientTabButton(WebDriver driver, Properties properties){
if (getElement_ClientTabButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "ClientTabButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientTabButton(driver, properties)==null) return null;
}
ClientTabButton.isDisplayed();
return ClientTabButton;
}

public WebElement verifyEnabled_ClientTabButton(Properties properties) throws Exception {
try{
ClientTabButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientTabButton.isEnabled()) {
throw new Exception("ClientTabButton is not Enabled");
}
return ClientTabButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientTabButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "ClientTabButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_LoginAttemptsButton(Properties properties){
LoginAttemptsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LoginAttemptsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LoginAttemptsButton).click(LoginAttemptsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LoginAttemptsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LoginAttemptsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LoginAttemptsButton(String attributeName, String expectedValue){
if(LoginAttemptsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LoginAttemptsButton(WebDriver driver, Properties properties){
if (getElement_LoginAttemptsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "LoginAttemptsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LoginAttemptsButton(driver, properties)==null) return null;
}
LoginAttemptsButton.isDisplayed();
return LoginAttemptsButton;
}

public WebElement verifyEnabled_LoginAttemptsButton(Properties properties) throws Exception {
try{
LoginAttemptsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LoginAttemptsButton.isEnabled()) {
throw new Exception("LoginAttemptsButton is not Enabled");
}
return LoginAttemptsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LoginAttemptsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "LoginAttemptsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ClientFirstNameLabel(Properties properties){
ClientFirstNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientFirstNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientFirstNameLabel).click(ClientFirstNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientFirstNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientFirstNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientFirstNameLabel(){
return ClientFirstNameLabel.getText();
}

public void assertText_ClientFirstNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientFirstNameLabel.getText());
}

public boolean verifyText_ClientFirstNameLabel(String expectedValue){
if(ClientFirstNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientFirstNameLabel(String attributeName, String expectedValue){
if(ClientFirstNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientFirstNameLabel(WebDriver driver, Properties properties){
if (getElement_ClientFirstNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "ClientFirstNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientFirstNameLabel(driver, properties)==null) return null;
}
ClientFirstNameLabel.isDisplayed();
return ClientFirstNameLabel;
}

public WebElement verifyEnabled_ClientFirstNameLabel(Properties properties) throws Exception {
try{
ClientFirstNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientFirstNameLabel.isEnabled()) {
throw new Exception("ClientFirstNameLabel is not Enabled");
}
return ClientFirstNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientFirstNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "ClientFirstNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientFirstNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientFirstNameLabel).perform();
ClientFirstNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientMiddleNameLabel(Properties properties){
ClientMiddleNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientMiddleNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientMiddleNameLabel).click(ClientMiddleNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientMiddleNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientMiddleNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientMiddleNameLabel(){
return ClientMiddleNameLabel.getText();
}

public void assertText_ClientMiddleNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientMiddleNameLabel.getText());
}

public boolean verifyText_ClientMiddleNameLabel(String expectedValue){
if(ClientMiddleNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientMiddleNameLabel(String attributeName, String expectedValue){
if(ClientMiddleNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientMiddleNameLabel(WebDriver driver, Properties properties){
if (getElement_ClientMiddleNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "ClientMiddleNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientMiddleNameLabel(driver, properties)==null) return null;
}
ClientMiddleNameLabel.isDisplayed();
return ClientMiddleNameLabel;
}

public WebElement verifyEnabled_ClientMiddleNameLabel(Properties properties) throws Exception {
try{
ClientMiddleNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientMiddleNameLabel.isEnabled()) {
throw new Exception("ClientMiddleNameLabel is not Enabled");
}
return ClientMiddleNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientMiddleNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "ClientMiddleNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientMiddleNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientMiddleNameLabel).perform();
ClientMiddleNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientLastNameLabel(Properties properties){
ClientLastNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientLastNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientLastNameLabel).click(ClientLastNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientLastNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientLastNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientLastNameLabel(){
return ClientLastNameLabel.getText();
}

public void assertText_ClientLastNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientLastNameLabel.getText());
}

public boolean verifyText_ClientLastNameLabel(String expectedValue){
if(ClientLastNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientLastNameLabel(String attributeName, String expectedValue){
if(ClientLastNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientLastNameLabel(WebDriver driver, Properties properties){
if (getElement_ClientLastNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "ClientLastNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientLastNameLabel(driver, properties)==null) return null;
}
ClientLastNameLabel.isDisplayed();
return ClientLastNameLabel;
}

public WebElement verifyEnabled_ClientLastNameLabel(Properties properties) throws Exception {
try{
ClientLastNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientLastNameLabel.isEnabled()) {
throw new Exception("ClientLastNameLabel is not Enabled");
}
return ClientLastNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientLastNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "ClientLastNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientLastNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientLastNameLabel).perform();
ClientLastNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientHCNLabel(Properties properties){
ClientHCNLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientHCNLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientHCNLabel).click(ClientHCNLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientHCNLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientHCNLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientHCNLabel(){
return ClientHCNLabel.getText();
}

public void assertText_ClientHCNLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientHCNLabel.getText());
}

public boolean verifyText_ClientHCNLabel(String expectedValue){
if(ClientHCNLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientHCNLabel(String attributeName, String expectedValue){
if(ClientHCNLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientHCNLabel(WebDriver driver, Properties properties){
if (getElement_ClientHCNLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "ClientHCNLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientHCNLabel(driver, properties)==null) return null;
}
ClientHCNLabel.isDisplayed();
return ClientHCNLabel;
}

public WebElement verifyEnabled_ClientHCNLabel(Properties properties) throws Exception {
try{
ClientHCNLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientHCNLabel.isEnabled()) {
throw new Exception("ClientHCNLabel is not Enabled");
}
return ClientHCNLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientHCNLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "ClientHCNLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientHCNLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientHCNLabel).perform();
ClientHCNLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientGenderLabel(Properties properties){
ClientGenderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientGenderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientGenderLabel).click(ClientGenderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientGenderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientGenderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientGenderLabel(){
return ClientGenderLabel.getText();
}

public void assertText_ClientGenderLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientGenderLabel.getText());
}

public boolean verifyText_ClientGenderLabel(String expectedValue){
if(ClientGenderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientGenderLabel(String attributeName, String expectedValue){
if(ClientGenderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientGenderLabel(WebDriver driver, Properties properties){
if (getElement_ClientGenderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "ClientGenderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientGenderLabel(driver, properties)==null) return null;
}
ClientGenderLabel.isDisplayed();
return ClientGenderLabel;
}

public WebElement verifyEnabled_ClientGenderLabel(Properties properties) throws Exception {
try{
ClientGenderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientGenderLabel.isEnabled()) {
throw new Exception("ClientGenderLabel is not Enabled");
}
return ClientGenderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientGenderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "ClientGenderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientGenderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientGenderLabel).perform();
ClientGenderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientDOBLabel(Properties properties){
ClientDOBLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientDOBLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientDOBLabel).click(ClientDOBLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientDOBLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientDOBLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientDOBLabel(){
return ClientDOBLabel.getText();
}

public void assertText_ClientDOBLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientDOBLabel.getText());
}

public boolean verifyText_ClientDOBLabel(String expectedValue){
if(ClientDOBLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientDOBLabel(String attributeName, String expectedValue){
if(ClientDOBLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientDOBLabel(WebDriver driver, Properties properties){
if (getElement_ClientDOBLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "ClientDOBLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientDOBLabel(driver, properties)==null) return null;
}
ClientDOBLabel.isDisplayed();
return ClientDOBLabel;
}

public WebElement verifyEnabled_ClientDOBLabel(Properties properties) throws Exception {
try{
ClientDOBLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientDOBLabel.isEnabled()) {
throw new Exception("ClientDOBLabel is not Enabled");
}
return ClientDOBLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientDOBLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "ClientDOBLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientDOBLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientDOBLabel).perform();
ClientDOBLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientAgeLabel(Properties properties){
ClientAgeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientAgeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientAgeLabel).click(ClientAgeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientAgeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientAgeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientAgeLabel(){
return ClientAgeLabel.getText();
}

public void assertText_ClientAgeLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientAgeLabel.getText());
}

public boolean verifyText_ClientAgeLabel(String expectedValue){
if(ClientAgeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientAgeLabel(String attributeName, String expectedValue){
if(ClientAgeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientAgeLabel(WebDriver driver, Properties properties){
if (getElement_ClientAgeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "ClientAgeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientAgeLabel(driver, properties)==null) return null;
}
ClientAgeLabel.isDisplayed();
return ClientAgeLabel;
}

public WebElement verifyEnabled_ClientAgeLabel(Properties properties) throws Exception {
try{
ClientAgeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientAgeLabel.isEnabled()) {
throw new Exception("ClientAgeLabel is not Enabled");
}
return ClientAgeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientAgeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "ClientAgeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientAgeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientAgeLabel).perform();
ClientAgeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestHistoryButton(Properties properties){
LastRequestHistoryButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestHistoryButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestHistoryButton).click(LastRequestHistoryButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestHistoryButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LastRequestHistoryButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LastRequestHistoryButton(String attributeName, String expectedValue){
if(LastRequestHistoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LastRequestHistoryButton(WebDriver driver, Properties properties){
if (getElement_LastRequestHistoryButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "LastRequestHistoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LastRequestHistoryButton(driver, properties)==null) return null;
}
LastRequestHistoryButton.isDisplayed();
return LastRequestHistoryButton;
}

public WebElement verifyEnabled_LastRequestHistoryButton(Properties properties) throws Exception {
try{
LastRequestHistoryButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LastRequestHistoryButton.isEnabled()) {
throw new Exception("LastRequestHistoryButton is not Enabled");
}
return LastRequestHistoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastRequestHistoryButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "LastRequestHistoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_LastRequestDescriptionLabel(Properties properties){
LastRequestDescriptionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestDescriptionLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestDescriptionLabel).click(LastRequestDescriptionLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestDescriptionLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LastRequestDescriptionLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LastRequestDescriptionLabel(){
return LastRequestDescriptionLabel.getText();
}

public void assertText_LastRequestDescriptionLabel(String expectedValue){
Assert.assertEquals(expectedValue, LastRequestDescriptionLabel.getText());
}

public boolean verifyText_LastRequestDescriptionLabel(String expectedValue){
if(LastRequestDescriptionLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LastRequestDescriptionLabel(String attributeName, String expectedValue){
if(LastRequestDescriptionLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LastRequestDescriptionLabel(WebDriver driver, Properties properties){
if (getElement_LastRequestDescriptionLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "LastRequestDescriptionLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LastRequestDescriptionLabel(driver, properties)==null) return null;
}
LastRequestDescriptionLabel.isDisplayed();
return LastRequestDescriptionLabel;
}

public WebElement verifyEnabled_LastRequestDescriptionLabel(Properties properties) throws Exception {
try{
LastRequestDescriptionLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LastRequestDescriptionLabel.isEnabled()) {
throw new Exception("LastRequestDescriptionLabel is not Enabled");
}
return LastRequestDescriptionLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastRequestDescriptionLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "LastRequestDescriptionLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastRequestDescriptionLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestDescriptionLabel).perform();
LastRequestDescriptionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequestorFirstNameLabel(Properties properties){
RequestorFirstNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequestorFirstNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequestorFirstNameLabel).click(RequestorFirstNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequestorFirstNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RequestorFirstNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RequestorFirstNameLabel(){
return RequestorFirstNameLabel.getText();
}

public void assertText_RequestorFirstNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, RequestorFirstNameLabel.getText());
}

public boolean verifyText_RequestorFirstNameLabel(String expectedValue){
if(RequestorFirstNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequestorFirstNameLabel(String attributeName, String expectedValue){
if(RequestorFirstNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequestorFirstNameLabel(WebDriver driver, Properties properties){
if (getElement_RequestorFirstNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "RequestorFirstNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RequestorFirstNameLabel(driver, properties)==null) return null;
}
RequestorFirstNameLabel.isDisplayed();
return RequestorFirstNameLabel;
}

public WebElement verifyEnabled_RequestorFirstNameLabel(Properties properties) throws Exception {
try{
RequestorFirstNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RequestorFirstNameLabel.isEnabled()) {
throw new Exception("RequestorFirstNameLabel is not Enabled");
}
return RequestorFirstNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequestorFirstNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "RequestorFirstNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequestorFirstNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequestorFirstNameLabel).perform();
RequestorFirstNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequestorLastNameLabel(Properties properties){
RequestorLastNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequestorLastNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequestorLastNameLabel).click(RequestorLastNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequestorLastNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RequestorLastNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RequestorLastNameLabel(){
return RequestorLastNameLabel.getText();
}

public void assertText_RequestorLastNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, RequestorLastNameLabel.getText());
}

public boolean verifyText_RequestorLastNameLabel(String expectedValue){
if(RequestorLastNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequestorLastNameLabel(String attributeName, String expectedValue){
if(RequestorLastNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequestorLastNameLabel(WebDriver driver, Properties properties){
if (getElement_RequestorLastNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "RequestorLastNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RequestorLastNameLabel(driver, properties)==null) return null;
}
RequestorLastNameLabel.isDisplayed();
return RequestorLastNameLabel;
}

public WebElement verifyEnabled_RequestorLastNameLabel(Properties properties) throws Exception {
try{
RequestorLastNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RequestorLastNameLabel.isEnabled()) {
throw new Exception("RequestorLastNameLabel is not Enabled");
}
return RequestorLastNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequestorLastNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "RequestorLastNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequestorLastNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequestorLastNameLabel).perform();
RequestorLastNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestRelationshipToClientLabel(Properties properties){
LastRequestRelationshipToClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestRelationshipToClientLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestRelationshipToClientLabel).click(LastRequestRelationshipToClientLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestRelationshipToClientLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LastRequestRelationshipToClientLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LastRequestRelationshipToClientLabel(){
return LastRequestRelationshipToClientLabel.getText();
}

public void assertText_LastRequestRelationshipToClientLabel(String expectedValue){
Assert.assertEquals(expectedValue, LastRequestRelationshipToClientLabel.getText());
}

public boolean verifyText_LastRequestRelationshipToClientLabel(String expectedValue){
if(LastRequestRelationshipToClientLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LastRequestRelationshipToClientLabel(String attributeName, String expectedValue){
if(LastRequestRelationshipToClientLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LastRequestRelationshipToClientLabel(WebDriver driver, Properties properties){
if (getElement_LastRequestRelationshipToClientLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "LastRequestRelationshipToClientLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LastRequestRelationshipToClientLabel(driver, properties)==null) return null;
}
LastRequestRelationshipToClientLabel.isDisplayed();
return LastRequestRelationshipToClientLabel;
}

public WebElement verifyEnabled_LastRequestRelationshipToClientLabel(Properties properties) throws Exception {
try{
LastRequestRelationshipToClientLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LastRequestRelationshipToClientLabel.isEnabled()) {
throw new Exception("LastRequestRelationshipToClientLabel is not Enabled");
}
return LastRequestRelationshipToClientLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastRequestRelationshipToClientLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "LastRequestRelationshipToClientLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastRequestRelationshipToClientLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestRelationshipToClientLabel).perform();
LastRequestRelationshipToClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestPhoneNumberLabel(Properties properties){
LastRequestPhoneNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestPhoneNumberLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestPhoneNumberLabel).click(LastRequestPhoneNumberLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestPhoneNumberLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LastRequestPhoneNumberLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LastRequestPhoneNumberLabel(){
return LastRequestPhoneNumberLabel.getText();
}

public void assertText_LastRequestPhoneNumberLabel(String expectedValue){
Assert.assertEquals(expectedValue, LastRequestPhoneNumberLabel.getText());
}

public boolean verifyText_LastRequestPhoneNumberLabel(String expectedValue){
if(LastRequestPhoneNumberLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LastRequestPhoneNumberLabel(String attributeName, String expectedValue){
if(LastRequestPhoneNumberLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LastRequestPhoneNumberLabel(WebDriver driver, Properties properties){
if (getElement_LastRequestPhoneNumberLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "LastRequestPhoneNumberLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LastRequestPhoneNumberLabel(driver, properties)==null) return null;
}
LastRequestPhoneNumberLabel.isDisplayed();
return LastRequestPhoneNumberLabel;
}

public WebElement verifyEnabled_LastRequestPhoneNumberLabel(Properties properties) throws Exception {
try{
LastRequestPhoneNumberLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LastRequestPhoneNumberLabel.isEnabled()) {
throw new Exception("LastRequestPhoneNumberLabel is not Enabled");
}
return LastRequestPhoneNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastRequestPhoneNumberLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "LastRequestPhoneNumberLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastRequestPhoneNumberLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestPhoneNumberLabel).perform();
LastRequestPhoneNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestEmailLabel(Properties properties){
LastRequestEmailLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestEmailLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestEmailLabel).click(LastRequestEmailLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestEmailLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LastRequestEmailLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LastRequestEmailLabel(){
return LastRequestEmailLabel.getText();
}

public void assertText_LastRequestEmailLabel(String expectedValue){
Assert.assertEquals(expectedValue, LastRequestEmailLabel.getText());
}

public boolean verifyText_LastRequestEmailLabel(String expectedValue){
if(LastRequestEmailLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LastRequestEmailLabel(String attributeName, String expectedValue){
if(LastRequestEmailLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LastRequestEmailLabel(WebDriver driver, Properties properties){
if (getElement_LastRequestEmailLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "LastRequestEmailLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LastRequestEmailLabel(driver, properties)==null) return null;
}
LastRequestEmailLabel.isDisplayed();
return LastRequestEmailLabel;
}

public WebElement verifyEnabled_LastRequestEmailLabel(Properties properties) throws Exception {
try{
LastRequestEmailLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LastRequestEmailLabel.isEnabled()) {
throw new Exception("LastRequestEmailLabel is not Enabled");
}
return LastRequestEmailLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastRequestEmailLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "LastRequestEmailLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastRequestEmailLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestEmailLabel).perform();
LastRequestEmailLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestDateAndTimeLabel(Properties properties){
LastRequestDateAndTimeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestDateAndTimeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestDateAndTimeLabel).click(LastRequestDateAndTimeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestDateAndTimeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LastRequestDateAndTimeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LastRequestDateAndTimeLabel(){
return LastRequestDateAndTimeLabel.getText();
}

public void assertText_LastRequestDateAndTimeLabel(String expectedValue){
Assert.assertEquals(expectedValue, LastRequestDateAndTimeLabel.getText());
}

public boolean verifyText_LastRequestDateAndTimeLabel(String expectedValue){
if(LastRequestDateAndTimeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LastRequestDateAndTimeLabel(String attributeName, String expectedValue){
if(LastRequestDateAndTimeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LastRequestDateAndTimeLabel(WebDriver driver, Properties properties){
if (getElement_LastRequestDateAndTimeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "LastRequestDateAndTimeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LastRequestDateAndTimeLabel(driver, properties)==null) return null;
}
LastRequestDateAndTimeLabel.isDisplayed();
return LastRequestDateAndTimeLabel;
}

public WebElement verifyEnabled_LastRequestDateAndTimeLabel(Properties properties) throws Exception {
try{
LastRequestDateAndTimeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LastRequestDateAndTimeLabel.isEnabled()) {
throw new Exception("LastRequestDateAndTimeLabel is not Enabled");
}
return LastRequestDateAndTimeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastRequestDateAndTimeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "LastRequestDateAndTimeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastRequestDateAndTimeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestDateAndTimeLabel).perform();
LastRequestDateAndTimeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestPHULabel(Properties properties){
LastRequestPHULabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestPHULabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestPHULabel).click(LastRequestPHULabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestPHULabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LastRequestPHULabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LastRequestPHULabel(){
return LastRequestPHULabel.getText();
}

public void assertText_LastRequestPHULabel(String expectedValue){
Assert.assertEquals(expectedValue, LastRequestPHULabel.getText());
}

public boolean verifyText_LastRequestPHULabel(String expectedValue){
if(LastRequestPHULabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LastRequestPHULabel(String attributeName, String expectedValue){
if(LastRequestPHULabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LastRequestPHULabel(WebDriver driver, Properties properties){
if (getElement_LastRequestPHULabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SearchPage.PAGE, "LastRequestPHULabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LastRequestPHULabel(driver, properties)==null) return null;
}
LastRequestPHULabel.isDisplayed();
return LastRequestPHULabel;
}

public WebElement verifyEnabled_LastRequestPHULabel(Properties properties) throws Exception {
try{
LastRequestPHULabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LastRequestPHULabel.isEnabled()) {
throw new Exception("LastRequestPHULabel is not Enabled");
}
return LastRequestPHULabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastRequestPHULabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SearchPage.PAGE, "LastRequestPHULabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastRequestPHULabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestPHULabel).perform();
LastRequestPHULabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "SearchPage [HeaderTitleLabel]";
if (verifyPresent_HeaderTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [OIIDSearchTextBox]";
if (verifyPresent_OIIDSearchTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [OIIDSearchButton]";
if (verifyPresent_OIIDSearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [OIIDClearButton]";
if (verifyPresent_OIIDClearButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [ResetPINButton]";
if (verifyPresent_ResetPINButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [UpdateEmailButton]";
if (verifyPresent_UpdateEmailButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [DisablePINButton]";
if (verifyPresent_DisablePINButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [ClientTabButton]";
if (verifyPresent_ClientTabButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [LoginAttemptsButton]";
if (verifyPresent_LoginAttemptsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [ClientFirstNameLabel]";
if (verifyPresent_ClientFirstNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [ClientMiddleNameLabel]";
if (verifyPresent_ClientMiddleNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [ClientLastNameLabel]";
if (verifyPresent_ClientLastNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [ClientHCNLabel]";
if (verifyPresent_ClientHCNLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [ClientGenderLabel]";
if (verifyPresent_ClientGenderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [ClientDOBLabel]";
if (verifyPresent_ClientDOBLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [ClientAgeLabel]";
if (verifyPresent_ClientAgeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [LastRequestHistoryButton]";
if (verifyPresent_LastRequestHistoryButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [LastRequestDescriptionLabel]";
if (verifyPresent_LastRequestDescriptionLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [RequestorFirstNameLabel]";
if (verifyPresent_RequestorFirstNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [RequestorLastNameLabel]";
if (verifyPresent_RequestorLastNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [LastRequestRelationshipToClientLabel]";
if (verifyPresent_LastRequestRelationshipToClientLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [LastRequestPhoneNumberLabel]";
if (verifyPresent_LastRequestPhoneNumberLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [LastRequestEmailLabel]";
if (verifyPresent_LastRequestEmailLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [LastRequestDateAndTimeLabel]";
if (verifyPresent_LastRequestDateAndTimeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [LastRequestPHULabel]";
if (verifyPresent_LastRequestPHULabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
