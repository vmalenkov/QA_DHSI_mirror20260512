package pageObjects.CCM;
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

public class Login extends  pageObjects.BasePage {

public static final String PAGE = "CCM.Login";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_CCM.json";

@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UserNameTextBox")
private WebElement UserNameTextBox;

@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PasswordTextBox")
private WebElement PasswordTextBox;

@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LoginButton")
private WebElement LoginButton;

@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AUPLabel")
private WebElement AUPLabel;

@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "IAcceptButton")
private WebElement IAcceptButton;

@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "IdeclineButton")
private WebElement IdeclineButton;

@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FinishButton")
private WebElement FinishButton;

@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContactTracingLabel")
private WebElement ContactTracingLabel;

public void fill_UserNameTextBox(String expectedValue, long millis) throws Exception {
UserNameTextBox.clear();
if(expectedValue.trim().length()>0){
UserNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_UserNameTextBox(Properties properties){
UserNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UserNameTextBox(Properties properties){
UserNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_UserNameTextBox(){
return UserNameTextBox.getAttribute("value");
}

public void assertText_UserNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, UserNameTextBox.getText());
}

public boolean verifyText_UserNameTextBox(String expectedValue){
if(UserNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UserNameTextBox(String attributeName, String expectedValue){
if(UserNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UserNameTextBox(WebDriver driver, Properties properties){
if (getElement_UserNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Login.PAGE, "UserNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UserNameTextBox(driver, properties)==null) return null;
}
UserNameTextBox.isDisplayed();
return UserNameTextBox;
}

public WebElement verifyEnabled_UserNameTextBox(Properties properties) throws Exception {
try{
UserNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UserNameTextBox.isEnabled()) {
throw new Exception("UserNameTextBox is not Enabled");
}
return UserNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UserNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Login.PAGE, "UserNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UserNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UserNameTextBox).perform();
UserNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PasswordTextBox(String expectedValue, long millis) throws Exception {
PasswordTextBox.clear();
if(expectedValue.trim().length()>0){
PasswordTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PasswordTextBox(Properties properties){
PasswordTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PasswordTextBox(Properties properties){
PasswordTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PasswordTextBox(){
return PasswordTextBox.getAttribute("value");
}

public void assertText_PasswordTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PasswordTextBox.getText());
}

public boolean verifyText_PasswordTextBox(String expectedValue){
if(PasswordTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PasswordTextBox(String attributeName, String expectedValue){
if(PasswordTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PasswordTextBox(WebDriver driver, Properties properties){
if (getElement_PasswordTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Login.PAGE, "PasswordTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PasswordTextBox(driver, properties)==null) return null;
}
PasswordTextBox.isDisplayed();
return PasswordTextBox;
}

public WebElement verifyEnabled_PasswordTextBox(Properties properties) throws Exception {
try{
PasswordTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PasswordTextBox.isEnabled()) {
throw new Exception("PasswordTextBox is not Enabled");
}
return PasswordTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PasswordTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Login.PAGE, "PasswordTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PasswordTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PasswordTextBox).perform();
PasswordTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LoginButton(Properties properties){
LoginButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LoginButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LoginButton).click(LoginButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LoginButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LoginButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LoginButton(String attributeName, String expectedValue){
if(LoginButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LoginButton(WebDriver driver, Properties properties){
if (getElement_LoginButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Login.PAGE, "LoginButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LoginButton(driver, properties)==null) return null;
}
LoginButton.isDisplayed();
return LoginButton;
}

public WebElement verifyEnabled_LoginButton(Properties properties) throws Exception {
try{
LoginButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LoginButton.isEnabled()) {
throw new Exception("LoginButton is not Enabled");
}
return LoginButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LoginButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Login.PAGE, "LoginButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AUPLabel(Properties properties){
AUPLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AUPLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AUPLabel).click(AUPLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AUPLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AUPLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AUPLabel(){
return AUPLabel.getText();
}

public void assertText_AUPLabel(String expectedValue){
Assert.assertEquals(expectedValue, AUPLabel.getText());
}

public boolean verifyText_AUPLabel(String expectedValue){
if(AUPLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AUPLabel(String attributeName, String expectedValue){
if(AUPLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AUPLabel(WebDriver driver, Properties properties){
if (getElement_AUPLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Login.PAGE, "AUPLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AUPLabel(driver, properties)==null) return null;
}
AUPLabel.isDisplayed();
return AUPLabel;
}

public WebElement verifyEnabled_AUPLabel(Properties properties) throws Exception {
try{
AUPLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AUPLabel.isEnabled()) {
throw new Exception("AUPLabel is not Enabled");
}
return AUPLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AUPLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Login.PAGE, "AUPLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AUPLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AUPLabel).perform();
AUPLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IAcceptButton(Properties properties){
IAcceptButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IAcceptButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(IAcceptButton).click(IAcceptButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IAcceptButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", IAcceptButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_IAcceptButton(String attributeName, String expectedValue){
if(IAcceptButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_IAcceptButton(WebDriver driver, Properties properties){
if (getElement_IAcceptButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Login.PAGE, "IAcceptButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_IAcceptButton(driver, properties)==null) return null;
}
IAcceptButton.isDisplayed();
return IAcceptButton;
}

public WebElement verifyEnabled_IAcceptButton(Properties properties) throws Exception {
try{
IAcceptButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!IAcceptButton.isEnabled()) {
throw new Exception("IAcceptButton is not Enabled");
}
return IAcceptButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_IAcceptButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Login.PAGE, "IAcceptButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_IdeclineButton(Properties properties){
IdeclineButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IdeclineButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(IdeclineButton).click(IdeclineButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IdeclineButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", IdeclineButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_IdeclineButton(String attributeName, String expectedValue){
if(IdeclineButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_IdeclineButton(WebDriver driver, Properties properties){
if (getElement_IdeclineButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Login.PAGE, "IdeclineButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_IdeclineButton(driver, properties)==null) return null;
}
IdeclineButton.isDisplayed();
return IdeclineButton;
}

public WebElement verifyEnabled_IdeclineButton(Properties properties) throws Exception {
try{
IdeclineButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!IdeclineButton.isEnabled()) {
throw new Exception("IdeclineButton is not Enabled");
}
return IdeclineButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_IdeclineButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Login.PAGE, "IdeclineButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_FinishButton(Properties properties){
FinishButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FinishButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FinishButton).click(FinishButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FinishButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FinishButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_FinishButton(String attributeName, String expectedValue){
if(FinishButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FinishButton(WebDriver driver, Properties properties){
if (getElement_FinishButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Login.PAGE, "FinishButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FinishButton(driver, properties)==null) return null;
}
FinishButton.isDisplayed();
return FinishButton;
}

public WebElement verifyEnabled_FinishButton(Properties properties) throws Exception {
try{
FinishButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FinishButton.isEnabled()) {
throw new Exception("FinishButton is not Enabled");
}
return FinishButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FinishButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Login.PAGE, "FinishButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ContactTracingLabel(Properties properties){
ContactTracingLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContactTracingLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContactTracingLabel).click(ContactTracingLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContactTracingLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContactTracingLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ContactTracingLabel(){
return ContactTracingLabel.getText();
}

public void assertText_ContactTracingLabel(String expectedValue){
Assert.assertEquals(expectedValue, ContactTracingLabel.getText());
}

public boolean verifyText_ContactTracingLabel(String expectedValue){
if(ContactTracingLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContactTracingLabel(String attributeName, String expectedValue){
if(ContactTracingLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContactTracingLabel(WebDriver driver, Properties properties){
if (getElement_ContactTracingLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Login.PAGE, "ContactTracingLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContactTracingLabel(driver, properties)==null) return null;
}
ContactTracingLabel.isDisplayed();
return ContactTracingLabel;
}

public WebElement verifyEnabled_ContactTracingLabel(Properties properties) throws Exception {
try{
ContactTracingLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContactTracingLabel.isEnabled()) {
throw new Exception("ContactTracingLabel is not Enabled");
}
return ContactTracingLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContactTracingLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Login.PAGE, "ContactTracingLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContactTracingLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContactTracingLabel).perform();
ContactTracingLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "Login [UserNameTextBox]";
if (verifyPresent_UserNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Login [PasswordTextBox]";
if (verifyPresent_PasswordTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Login [LoginButton]";
if (verifyPresent_LoginButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Login [AUPLabel]";
if (verifyPresent_AUPLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Login [IAcceptButton]";
if (verifyPresent_IAcceptButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Login [IdeclineButton]";
if (verifyPresent_IdeclineButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Login [FinishButton]";
if (verifyPresent_FinishButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Login [ContactTracingLabel]";
if (verifyPresent_ContactTracingLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
