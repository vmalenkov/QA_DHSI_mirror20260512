package pageObjects.ICON;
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

public class WebmailLoginPage extends  pageObjects.BasePage {

public static final String PAGE = "ICON.WebmailLoginPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_icon.json";

@SearchWith (inPage = WebmailLoginPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SignInMainButton")
private WebElement SignInMainButton;

@SearchWith (inPage = WebmailLoginPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UsernameTextBox")
private WebElement UsernameTextBox;

@SearchWith (inPage = WebmailLoginPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NextButton")
private WebElement NextButton;

@SearchWith (inPage = WebmailLoginPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PasswordTextBox")
private WebElement PasswordTextBox;

@SearchWith (inPage = WebmailLoginPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SignInButton")
private WebElement SignInButton;

@SearchWith (inPage = WebmailLoginPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeclineButton")
private WebElement DeclineButton;

@SearchWith (inPage = WebmailLoginPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UsePasswordButton")
private WebElement UsePasswordButton;

public void click_SignInMainButton(Properties properties){
SignInMainButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SignInMainButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SignInMainButton).click(SignInMainButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SignInMainButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SignInMainButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SignInMainButton(String attributeName, String expectedValue){
if(SignInMainButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SignInMainButton(WebDriver driver, Properties properties){
if (getElement_SignInMainButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WebmailLoginPage.PAGE, "SignInMainButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SignInMainButton(driver, properties)==null) return null;
}
SignInMainButton.isDisplayed();
return SignInMainButton;
}

public WebElement verifyEnabled_SignInMainButton(Properties properties) throws Exception {
try{
SignInMainButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SignInMainButton.isEnabled()) {
throw new Exception("SignInMainButton is not Enabled");
}
return SignInMainButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SignInMainButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WebmailLoginPage.PAGE, "SignInMainButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_UsernameTextBox(String expectedValue, long millis) throws Exception {
UsernameTextBox.clear();
if(expectedValue.trim().length()>0){
UsernameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_UsernameTextBox(Properties properties){
UsernameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UsernameTextBox(Properties properties){
UsernameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_UsernameTextBox(){
return UsernameTextBox.getAttribute("value");
}

public void assertText_UsernameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, UsernameTextBox.getText());
}

public boolean verifyText_UsernameTextBox(String expectedValue){
if(UsernameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UsernameTextBox(String attributeName, String expectedValue){
if(UsernameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UsernameTextBox(WebDriver driver, Properties properties){
if (getElement_UsernameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WebmailLoginPage.PAGE, "UsernameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UsernameTextBox(driver, properties)==null) return null;
}
UsernameTextBox.isDisplayed();
return UsernameTextBox;
}

public WebElement verifyEnabled_UsernameTextBox(Properties properties) throws Exception {
try{
UsernameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UsernameTextBox.isEnabled()) {
throw new Exception("UsernameTextBox is not Enabled");
}
return UsernameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UsernameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WebmailLoginPage.PAGE, "UsernameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UsernameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UsernameTextBox).perform();
UsernameTextBox.click();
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
ObjectRepository.updateRepository(WebmailLoginPage.PAGE, "NextButton");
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
return waitForObject(driver, properties, WebmailLoginPage.PAGE, "NextButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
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
ObjectRepository.updateRepository(WebmailLoginPage.PAGE, "PasswordTextBox");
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
return waitForObject(driver, properties, WebmailLoginPage.PAGE, "PasswordTextBox");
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

public void click_SignInButton(Properties properties){
SignInButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SignInButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SignInButton).click(SignInButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SignInButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SignInButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SignInButton(String attributeName, String expectedValue){
if(SignInButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SignInButton(WebDriver driver, Properties properties){
if (getElement_SignInButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WebmailLoginPage.PAGE, "SignInButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SignInButton(driver, properties)==null) return null;
}
SignInButton.isDisplayed();
return SignInButton;
}

public WebElement verifyEnabled_SignInButton(Properties properties) throws Exception {
try{
SignInButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SignInButton.isEnabled()) {
throw new Exception("SignInButton is not Enabled");
}
return SignInButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SignInButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WebmailLoginPage.PAGE, "SignInButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DeclineButton(Properties properties){
DeclineButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeclineButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DeclineButton).click(DeclineButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeclineButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeclineButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeclineButton(String attributeName, String expectedValue){
if(DeclineButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeclineButton(WebDriver driver, Properties properties){
if (getElement_DeclineButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WebmailLoginPage.PAGE, "DeclineButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DeclineButton(driver, properties)==null) return null;
}
DeclineButton.isDisplayed();
return DeclineButton;
}

public WebElement verifyEnabled_DeclineButton(Properties properties) throws Exception {
try{
DeclineButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DeclineButton.isEnabled()) {
throw new Exception("DeclineButton is not Enabled");
}
return DeclineButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeclineButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WebmailLoginPage.PAGE, "DeclineButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_UsePasswordButton(Properties properties){
UsePasswordButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UsePasswordButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UsePasswordButton).click(UsePasswordButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UsePasswordButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UsePasswordButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UsePasswordButton(String attributeName, String expectedValue){
if(UsePasswordButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UsePasswordButton(WebDriver driver, Properties properties){
if (getElement_UsePasswordButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WebmailLoginPage.PAGE, "UsePasswordButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UsePasswordButton(driver, properties)==null) return null;
}
UsePasswordButton.isDisplayed();
return UsePasswordButton;
}

public WebElement verifyEnabled_UsePasswordButton(Properties properties) throws Exception {
try{
UsePasswordButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UsePasswordButton.isEnabled()) {
throw new Exception("UsePasswordButton is not Enabled");
}
return UsePasswordButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UsePasswordButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WebmailLoginPage.PAGE, "UsePasswordButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "WebmailLoginPage [SignInMainButton]";
if (verifyPresent_SignInMainButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WebmailLoginPage [UsernameTextBox]";
if (verifyPresent_UsernameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WebmailLoginPage [NextButton]";
if (verifyPresent_NextButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WebmailLoginPage [PasswordTextBox]";
if (verifyPresent_PasswordTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WebmailLoginPage [SignInButton]";
if (verifyPresent_SignInButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WebmailLoginPage [DeclineButton]";
if (verifyPresent_DeclineButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WebmailLoginPage [UsePasswordButton]";
if (verifyPresent_UsePasswordButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
