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
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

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

public void click_HeaderTitleLabel(){
HeaderTitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HeaderTitleLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HeaderTitleLabel).click(HeaderTitleLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HeaderTitleLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HeaderTitleLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_HeaderTitleLabel(){
if (getElement_HeaderTitleLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HeaderTitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HeaderTitleLabel()==null) return null;
}
HeaderTitleLabel.isDisplayed();
return HeaderTitleLabel;
}

public WebElement verifyEnabled_HeaderTitleLabel() throws Exception {
try{
HeaderTitleLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HeaderTitleLabel.isEnabled()) {
throw new Exception("HeaderTitleLabel is not Enabled");
}
return HeaderTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HeaderTitleLabel(){
try{
return waitForObject(this.PAGE, "HeaderTitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HeaderTitleLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HeaderTitleLabel).perform();
HeaderTitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_OIIDSearchTextBox(String expectedValue, long millis) throws Exception {
OIIDSearchTextBox.clear();
if(expectedValue.trim().length()>0){
OIIDSearchTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OIIDSearchTextBox(){
OIIDSearchTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OIIDSearchTextBox(){
OIIDSearchTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_OIIDSearchTextBox(){
if (getElement_OIIDSearchTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "OIIDSearchTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_OIIDSearchTextBox()==null) return null;
}
OIIDSearchTextBox.isDisplayed();
return OIIDSearchTextBox;
}

public WebElement verifyEnabled_OIIDSearchTextBox() throws Exception {
try{
OIIDSearchTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!OIIDSearchTextBox.isEnabled()) {
throw new Exception("OIIDSearchTextBox is not Enabled");
}
return OIIDSearchTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OIIDSearchTextBox(){
try{
return waitForObject(this.PAGE, "OIIDSearchTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OIIDSearchTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OIIDSearchTextBox).perform();
OIIDSearchTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OIIDSearchButton(){
OIIDSearchButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OIIDSearchButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OIIDSearchButton).click(OIIDSearchButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OIIDSearchButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OIIDSearchButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_OIIDSearchButton(String attributeName, String expectedValue){
if(OIIDSearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OIIDSearchButton(){
if (getElement_OIIDSearchButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "OIIDSearchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_OIIDSearchButton()==null) return null;
}
OIIDSearchButton.isDisplayed();
return OIIDSearchButton;
}

public WebElement verifyEnabled_OIIDSearchButton() throws Exception {
try{
OIIDSearchButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!OIIDSearchButton.isEnabled()) {
throw new Exception("OIIDSearchButton is not Enabled");
}
return OIIDSearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OIIDSearchButton(){
try{
return waitForObject(this.PAGE, "OIIDSearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_OIIDClearButton(){
OIIDClearButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OIIDClearButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OIIDClearButton).click(OIIDClearButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OIIDClearButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OIIDClearButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_OIIDClearButton(String attributeName, String expectedValue){
if(OIIDClearButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OIIDClearButton(){
if (getElement_OIIDClearButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "OIIDClearButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_OIIDClearButton()==null) return null;
}
OIIDClearButton.isDisplayed();
return OIIDClearButton;
}

public WebElement verifyEnabled_OIIDClearButton() throws Exception {
try{
OIIDClearButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!OIIDClearButton.isEnabled()) {
throw new Exception("OIIDClearButton is not Enabled");
}
return OIIDClearButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OIIDClearButton(){
try{
return waitForObject(this.PAGE, "OIIDClearButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ResetPINButton(){
ResetPINButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResetPINButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ResetPINButton).click(ResetPINButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResetPINButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResetPINButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ResetPINButton(String attributeName, String expectedValue){
if(ResetPINButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResetPINButton(){
if (getElement_ResetPINButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ResetPINButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ResetPINButton()==null) return null;
}
ResetPINButton.isDisplayed();
return ResetPINButton;
}

public WebElement verifyEnabled_ResetPINButton() throws Exception {
try{
ResetPINButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ResetPINButton.isEnabled()) {
throw new Exception("ResetPINButton is not Enabled");
}
return ResetPINButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResetPINButton(){
try{
return waitForObject(this.PAGE, "ResetPINButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_UpdateEmailButton(){
UpdateEmailButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateEmailButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateEmailButton).click(UpdateEmailButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateEmailButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateEmailButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateEmailButton(String attributeName, String expectedValue){
if(UpdateEmailButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateEmailButton(){
if (getElement_UpdateEmailButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "UpdateEmailButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_UpdateEmailButton()==null) return null;
}
UpdateEmailButton.isDisplayed();
return UpdateEmailButton;
}

public WebElement verifyEnabled_UpdateEmailButton() throws Exception {
try{
UpdateEmailButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!UpdateEmailButton.isEnabled()) {
throw new Exception("UpdateEmailButton is not Enabled");
}
return UpdateEmailButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UpdateEmailButton(){
try{
return waitForObject(this.PAGE, "UpdateEmailButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DisablePINButton(){
DisablePINButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DisablePINButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DisablePINButton).click(DisablePINButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DisablePINButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DisablePINButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DisablePINButton(String attributeName, String expectedValue){
if(DisablePINButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DisablePINButton(){
if (getElement_DisablePINButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "DisablePINButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_DisablePINButton()==null) return null;
}
DisablePINButton.isDisplayed();
return DisablePINButton;
}

public WebElement verifyEnabled_DisablePINButton() throws Exception {
try{
DisablePINButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!DisablePINButton.isEnabled()) {
throw new Exception("DisablePINButton is not Enabled");
}
return DisablePINButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DisablePINButton(){
try{
return waitForObject(this.PAGE, "DisablePINButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ClientTabButton(){
ClientTabButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientTabButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientTabButton).click(ClientTabButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientTabButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientTabButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ClientTabButton(String attributeName, String expectedValue){
if(ClientTabButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientTabButton(){
if (getElement_ClientTabButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ClientTabButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ClientTabButton()==null) return null;
}
ClientTabButton.isDisplayed();
return ClientTabButton;
}

public WebElement verifyEnabled_ClientTabButton() throws Exception {
try{
ClientTabButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ClientTabButton.isEnabled()) {
throw new Exception("ClientTabButton is not Enabled");
}
return ClientTabButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientTabButton(){
try{
return waitForObject(this.PAGE, "ClientTabButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_LoginAttemptsButton(){
LoginAttemptsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LoginAttemptsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LoginAttemptsButton).click(LoginAttemptsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LoginAttemptsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LoginAttemptsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LoginAttemptsButton(String attributeName, String expectedValue){
if(LoginAttemptsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LoginAttemptsButton(){
if (getElement_LoginAttemptsButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "LoginAttemptsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_LoginAttemptsButton()==null) return null;
}
LoginAttemptsButton.isDisplayed();
return LoginAttemptsButton;
}

public WebElement verifyEnabled_LoginAttemptsButton() throws Exception {
try{
LoginAttemptsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!LoginAttemptsButton.isEnabled()) {
throw new Exception("LoginAttemptsButton is not Enabled");
}
return LoginAttemptsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LoginAttemptsButton(){
try{
return waitForObject(this.PAGE, "LoginAttemptsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ClientFirstNameLabel(){
ClientFirstNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientFirstNameLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientFirstNameLabel).click(ClientFirstNameLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientFirstNameLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientFirstNameLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ClientFirstNameLabel(){
if (getElement_ClientFirstNameLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ClientFirstNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ClientFirstNameLabel()==null) return null;
}
ClientFirstNameLabel.isDisplayed();
return ClientFirstNameLabel;
}

public WebElement verifyEnabled_ClientFirstNameLabel() throws Exception {
try{
ClientFirstNameLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ClientFirstNameLabel.isEnabled()) {
throw new Exception("ClientFirstNameLabel is not Enabled");
}
return ClientFirstNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientFirstNameLabel(){
try{
return waitForObject(this.PAGE, "ClientFirstNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientFirstNameLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientFirstNameLabel).perform();
ClientFirstNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientMiddleNameLabel(){
ClientMiddleNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientMiddleNameLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientMiddleNameLabel).click(ClientMiddleNameLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientMiddleNameLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientMiddleNameLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ClientMiddleNameLabel(){
if (getElement_ClientMiddleNameLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ClientMiddleNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ClientMiddleNameLabel()==null) return null;
}
ClientMiddleNameLabel.isDisplayed();
return ClientMiddleNameLabel;
}

public WebElement verifyEnabled_ClientMiddleNameLabel() throws Exception {
try{
ClientMiddleNameLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ClientMiddleNameLabel.isEnabled()) {
throw new Exception("ClientMiddleNameLabel is not Enabled");
}
return ClientMiddleNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientMiddleNameLabel(){
try{
return waitForObject(this.PAGE, "ClientMiddleNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientMiddleNameLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientMiddleNameLabel).perform();
ClientMiddleNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientLastNameLabel(){
ClientLastNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientLastNameLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientLastNameLabel).click(ClientLastNameLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientLastNameLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientLastNameLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ClientLastNameLabel(){
if (getElement_ClientLastNameLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ClientLastNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ClientLastNameLabel()==null) return null;
}
ClientLastNameLabel.isDisplayed();
return ClientLastNameLabel;
}

public WebElement verifyEnabled_ClientLastNameLabel() throws Exception {
try{
ClientLastNameLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ClientLastNameLabel.isEnabled()) {
throw new Exception("ClientLastNameLabel is not Enabled");
}
return ClientLastNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientLastNameLabel(){
try{
return waitForObject(this.PAGE, "ClientLastNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientLastNameLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientLastNameLabel).perform();
ClientLastNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientHCNLabel(){
ClientHCNLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientHCNLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientHCNLabel).click(ClientHCNLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientHCNLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientHCNLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ClientHCNLabel(){
if (getElement_ClientHCNLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ClientHCNLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ClientHCNLabel()==null) return null;
}
ClientHCNLabel.isDisplayed();
return ClientHCNLabel;
}

public WebElement verifyEnabled_ClientHCNLabel() throws Exception {
try{
ClientHCNLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ClientHCNLabel.isEnabled()) {
throw new Exception("ClientHCNLabel is not Enabled");
}
return ClientHCNLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientHCNLabel(){
try{
return waitForObject(this.PAGE, "ClientHCNLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientHCNLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientHCNLabel).perform();
ClientHCNLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientGenderLabel(){
ClientGenderLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientGenderLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientGenderLabel).click(ClientGenderLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientGenderLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientGenderLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ClientGenderLabel(){
if (getElement_ClientGenderLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ClientGenderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ClientGenderLabel()==null) return null;
}
ClientGenderLabel.isDisplayed();
return ClientGenderLabel;
}

public WebElement verifyEnabled_ClientGenderLabel() throws Exception {
try{
ClientGenderLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ClientGenderLabel.isEnabled()) {
throw new Exception("ClientGenderLabel is not Enabled");
}
return ClientGenderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientGenderLabel(){
try{
return waitForObject(this.PAGE, "ClientGenderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientGenderLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientGenderLabel).perform();
ClientGenderLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientDOBLabel(){
ClientDOBLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientDOBLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientDOBLabel).click(ClientDOBLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientDOBLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientDOBLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ClientDOBLabel(){
if (getElement_ClientDOBLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ClientDOBLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ClientDOBLabel()==null) return null;
}
ClientDOBLabel.isDisplayed();
return ClientDOBLabel;
}

public WebElement verifyEnabled_ClientDOBLabel() throws Exception {
try{
ClientDOBLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ClientDOBLabel.isEnabled()) {
throw new Exception("ClientDOBLabel is not Enabled");
}
return ClientDOBLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientDOBLabel(){
try{
return waitForObject(this.PAGE, "ClientDOBLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientDOBLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientDOBLabel).perform();
ClientDOBLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientAgeLabel(){
ClientAgeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientAgeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientAgeLabel).click(ClientAgeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClientAgeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientAgeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ClientAgeLabel(){
if (getElement_ClientAgeLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ClientAgeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ClientAgeLabel()==null) return null;
}
ClientAgeLabel.isDisplayed();
return ClientAgeLabel;
}

public WebElement verifyEnabled_ClientAgeLabel() throws Exception {
try{
ClientAgeLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ClientAgeLabel.isEnabled()) {
throw new Exception("ClientAgeLabel is not Enabled");
}
return ClientAgeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientAgeLabel(){
try{
return waitForObject(this.PAGE, "ClientAgeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientAgeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClientAgeLabel).perform();
ClientAgeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestHistoryButton(){
LastRequestHistoryButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestHistoryButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestHistoryButton).click(LastRequestHistoryButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestHistoryButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LastRequestHistoryButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LastRequestHistoryButton(String attributeName, String expectedValue){
if(LastRequestHistoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LastRequestHistoryButton(){
if (getElement_LastRequestHistoryButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "LastRequestHistoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_LastRequestHistoryButton()==null) return null;
}
LastRequestHistoryButton.isDisplayed();
return LastRequestHistoryButton;
}

public WebElement verifyEnabled_LastRequestHistoryButton() throws Exception {
try{
LastRequestHistoryButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!LastRequestHistoryButton.isEnabled()) {
throw new Exception("LastRequestHistoryButton is not Enabled");
}
return LastRequestHistoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastRequestHistoryButton(){
try{
return waitForObject(this.PAGE, "LastRequestHistoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_LastRequestDescriptionLabel(){
LastRequestDescriptionLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestDescriptionLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestDescriptionLabel).click(LastRequestDescriptionLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestDescriptionLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LastRequestDescriptionLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_LastRequestDescriptionLabel(){
if (getElement_LastRequestDescriptionLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "LastRequestDescriptionLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_LastRequestDescriptionLabel()==null) return null;
}
LastRequestDescriptionLabel.isDisplayed();
return LastRequestDescriptionLabel;
}

public WebElement verifyEnabled_LastRequestDescriptionLabel() throws Exception {
try{
LastRequestDescriptionLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!LastRequestDescriptionLabel.isEnabled()) {
throw new Exception("LastRequestDescriptionLabel is not Enabled");
}
return LastRequestDescriptionLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastRequestDescriptionLabel(){
try{
return waitForObject(this.PAGE, "LastRequestDescriptionLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastRequestDescriptionLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestDescriptionLabel).perform();
LastRequestDescriptionLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequestorFirstNameLabel(){
RequestorFirstNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequestorFirstNameLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequestorFirstNameLabel).click(RequestorFirstNameLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequestorFirstNameLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RequestorFirstNameLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RequestorFirstNameLabel(){
if (getElement_RequestorFirstNameLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RequestorFirstNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RequestorFirstNameLabel()==null) return null;
}
RequestorFirstNameLabel.isDisplayed();
return RequestorFirstNameLabel;
}

public WebElement verifyEnabled_RequestorFirstNameLabel() throws Exception {
try{
RequestorFirstNameLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RequestorFirstNameLabel.isEnabled()) {
throw new Exception("RequestorFirstNameLabel is not Enabled");
}
return RequestorFirstNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequestorFirstNameLabel(){
try{
return waitForObject(this.PAGE, "RequestorFirstNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequestorFirstNameLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequestorFirstNameLabel).perform();
RequestorFirstNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequestorLastNameLabel(){
RequestorLastNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequestorLastNameLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequestorLastNameLabel).click(RequestorLastNameLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequestorLastNameLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RequestorLastNameLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RequestorLastNameLabel(){
if (getElement_RequestorLastNameLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RequestorLastNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RequestorLastNameLabel()==null) return null;
}
RequestorLastNameLabel.isDisplayed();
return RequestorLastNameLabel;
}

public WebElement verifyEnabled_RequestorLastNameLabel() throws Exception {
try{
RequestorLastNameLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RequestorLastNameLabel.isEnabled()) {
throw new Exception("RequestorLastNameLabel is not Enabled");
}
return RequestorLastNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequestorLastNameLabel(){
try{
return waitForObject(this.PAGE, "RequestorLastNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequestorLastNameLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequestorLastNameLabel).perform();
RequestorLastNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestRelationshipToClientLabel(){
LastRequestRelationshipToClientLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestRelationshipToClientLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestRelationshipToClientLabel).click(LastRequestRelationshipToClientLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestRelationshipToClientLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LastRequestRelationshipToClientLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_LastRequestRelationshipToClientLabel(){
if (getElement_LastRequestRelationshipToClientLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "LastRequestRelationshipToClientLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_LastRequestRelationshipToClientLabel()==null) return null;
}
LastRequestRelationshipToClientLabel.isDisplayed();
return LastRequestRelationshipToClientLabel;
}

public WebElement verifyEnabled_LastRequestRelationshipToClientLabel() throws Exception {
try{
LastRequestRelationshipToClientLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!LastRequestRelationshipToClientLabel.isEnabled()) {
throw new Exception("LastRequestRelationshipToClientLabel is not Enabled");
}
return LastRequestRelationshipToClientLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastRequestRelationshipToClientLabel(){
try{
return waitForObject(this.PAGE, "LastRequestRelationshipToClientLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastRequestRelationshipToClientLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestRelationshipToClientLabel).perform();
LastRequestRelationshipToClientLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestPhoneNumberLabel(){
LastRequestPhoneNumberLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestPhoneNumberLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestPhoneNumberLabel).click(LastRequestPhoneNumberLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestPhoneNumberLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LastRequestPhoneNumberLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_LastRequestPhoneNumberLabel(){
if (getElement_LastRequestPhoneNumberLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "LastRequestPhoneNumberLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_LastRequestPhoneNumberLabel()==null) return null;
}
LastRequestPhoneNumberLabel.isDisplayed();
return LastRequestPhoneNumberLabel;
}

public WebElement verifyEnabled_LastRequestPhoneNumberLabel() throws Exception {
try{
LastRequestPhoneNumberLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!LastRequestPhoneNumberLabel.isEnabled()) {
throw new Exception("LastRequestPhoneNumberLabel is not Enabled");
}
return LastRequestPhoneNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastRequestPhoneNumberLabel(){
try{
return waitForObject(this.PAGE, "LastRequestPhoneNumberLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastRequestPhoneNumberLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestPhoneNumberLabel).perform();
LastRequestPhoneNumberLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestEmailLabel(){
LastRequestEmailLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestEmailLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestEmailLabel).click(LastRequestEmailLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestEmailLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LastRequestEmailLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_LastRequestEmailLabel(){
if (getElement_LastRequestEmailLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "LastRequestEmailLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_LastRequestEmailLabel()==null) return null;
}
LastRequestEmailLabel.isDisplayed();
return LastRequestEmailLabel;
}

public WebElement verifyEnabled_LastRequestEmailLabel() throws Exception {
try{
LastRequestEmailLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!LastRequestEmailLabel.isEnabled()) {
throw new Exception("LastRequestEmailLabel is not Enabled");
}
return LastRequestEmailLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastRequestEmailLabel(){
try{
return waitForObject(this.PAGE, "LastRequestEmailLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastRequestEmailLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestEmailLabel).perform();
LastRequestEmailLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestDateAndTimeLabel(){
LastRequestDateAndTimeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestDateAndTimeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestDateAndTimeLabel).click(LastRequestDateAndTimeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestDateAndTimeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LastRequestDateAndTimeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_LastRequestDateAndTimeLabel(){
if (getElement_LastRequestDateAndTimeLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "LastRequestDateAndTimeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_LastRequestDateAndTimeLabel()==null) return null;
}
LastRequestDateAndTimeLabel.isDisplayed();
return LastRequestDateAndTimeLabel;
}

public WebElement verifyEnabled_LastRequestDateAndTimeLabel() throws Exception {
try{
LastRequestDateAndTimeLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!LastRequestDateAndTimeLabel.isEnabled()) {
throw new Exception("LastRequestDateAndTimeLabel is not Enabled");
}
return LastRequestDateAndTimeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastRequestDateAndTimeLabel(){
try{
return waitForObject(this.PAGE, "LastRequestDateAndTimeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastRequestDateAndTimeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestDateAndTimeLabel).perform();
LastRequestDateAndTimeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestPHULabel(){
LastRequestPHULabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestPHULabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestPHULabel).click(LastRequestPHULabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LastRequestPHULabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LastRequestPHULabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_LastRequestPHULabel(){
if (getElement_LastRequestPHULabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "LastRequestPHULabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_LastRequestPHULabel()==null) return null;
}
LastRequestPHULabel.isDisplayed();
return LastRequestPHULabel;
}

public WebElement verifyEnabled_LastRequestPHULabel() throws Exception {
try{
LastRequestPHULabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!LastRequestPHULabel.isEnabled()) {
throw new Exception("LastRequestPHULabel is not Enabled");
}
return LastRequestPHULabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastRequestPHULabel(){
try{
return waitForObject(this.PAGE, "LastRequestPHULabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastRequestPHULabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LastRequestPHULabel).perform();
LastRequestPHULabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "SearchPage [HeaderTitleLabel]";
if (verifyPresent_HeaderTitleLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [OIIDSearchTextBox]";
if (verifyPresent_OIIDSearchTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [OIIDSearchButton]";
if (verifyPresent_OIIDSearchButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [OIIDClearButton]";
if (verifyPresent_OIIDClearButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [ResetPINButton]";
if (verifyPresent_ResetPINButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [UpdateEmailButton]";
if (verifyPresent_UpdateEmailButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [DisablePINButton]";
if (verifyPresent_DisablePINButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [ClientTabButton]";
if (verifyPresent_ClientTabButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [LoginAttemptsButton]";
if (verifyPresent_LoginAttemptsButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [ClientFirstNameLabel]";
if (verifyPresent_ClientFirstNameLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [ClientMiddleNameLabel]";
if (verifyPresent_ClientMiddleNameLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [ClientLastNameLabel]";
if (verifyPresent_ClientLastNameLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [ClientHCNLabel]";
if (verifyPresent_ClientHCNLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [ClientGenderLabel]";
if (verifyPresent_ClientGenderLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [ClientDOBLabel]";
if (verifyPresent_ClientDOBLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [ClientAgeLabel]";
if (verifyPresent_ClientAgeLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [LastRequestHistoryButton]";
if (verifyPresent_LastRequestHistoryButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [LastRequestDescriptionLabel]";
if (verifyPresent_LastRequestDescriptionLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [RequestorFirstNameLabel]";
if (verifyPresent_RequestorFirstNameLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [RequestorLastNameLabel]";
if (verifyPresent_RequestorLastNameLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [LastRequestRelationshipToClientLabel]";
if (verifyPresent_LastRequestRelationshipToClientLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [LastRequestPhoneNumberLabel]";
if (verifyPresent_LastRequestPhoneNumberLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [LastRequestEmailLabel]";
if (verifyPresent_LastRequestEmailLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [LastRequestDateAndTimeLabel]";
if (verifyPresent_LastRequestDateAndTimeLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SearchPage [LastRequestPHULabel]";
if (verifyPresent_LastRequestPHULabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
