package pageObjects.PEAR;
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

public class LoginPage extends  pageObjects.BasePage {

public static final String PAGE = "PEAR.LoginPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_pear.json";

@SearchWith (inPage = LoginPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UserIDTextBox")
private WebElement UserIDTextBox;

@SearchWith (inPage = LoginPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PasswordTextBox")
private WebElement PasswordTextBox;

@SearchWith (inPage = LoginPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SignInButton")
private WebElement SignInButton;

public void fill_UserIDTextBox(String expectedValue, long millis) throws Exception {
UserIDTextBox.clear();
if(expectedValue.trim().length()>0){
UserIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_UserIDTextBox(Properties properties){
UserIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UserIDTextBox(Properties properties){
UserIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_UserIDTextBox(){
return UserIDTextBox.getAttribute("value");
}

public void assertText_UserIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, UserIDTextBox.getText());
}

public boolean verifyText_UserIDTextBox(String expectedValue){
if(UserIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UserIDTextBox(String attributeName, String expectedValue){
if(UserIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UserIDTextBox(WebDriver driver, Properties properties){
if (getElement_UserIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LoginPage.PAGE, "UserIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UserIDTextBox(driver, properties)==null) return null;
}
UserIDTextBox.isDisplayed();
return UserIDTextBox;
}

public WebElement verifyEnabled_UserIDTextBox(Properties properties) throws Exception {
try{
UserIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UserIDTextBox.isEnabled()) {
throw new Exception("UserIDTextBox is not Enabled");
}
return UserIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UserIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LoginPage.PAGE, "UserIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UserIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UserIDTextBox).perform();
UserIDTextBox.click();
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
ObjectRepository.updateRepository(LoginPage.PAGE, "PasswordTextBox");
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
return waitForObject(driver, properties, LoginPage.PAGE, "PasswordTextBox");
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
ObjectRepository.updateRepository(LoginPage.PAGE, "SignInButton");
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
return waitForObject(driver, properties, LoginPage.PAGE, "SignInButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "LoginPage [UserIDTextBox]";
if (verifyPresent_UserIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LoginPage [PasswordTextBox]";
if (verifyPresent_PasswordTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LoginPage [SignInButton]";
if (verifyPresent_SignInButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
