package pageObjects.Panorama;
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

public class PanoramaSFCovax extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.PanoramaSFCovax";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = PanoramaSFCovax.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UserNameTextBox")
private WebElement UserNameTextBox;

@SearchWith (inPage = PanoramaSFCovax.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PasswordTextBox")
private WebElement PasswordTextBox;

@SearchWith (inPage = PanoramaSFCovax.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LogInButton")
private WebElement LogInButton;

@SearchWith (inPage = PanoramaSFCovax.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AcceptPolicyButton")
private WebElement AcceptPolicyButton;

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
ObjectRepository.updateRepository(PanoramaSFCovax.PAGE, "UserNameTextBox");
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
return waitForObject(driver, properties, PanoramaSFCovax.PAGE, "UserNameTextBox");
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
ObjectRepository.updateRepository(PanoramaSFCovax.PAGE, "PasswordTextBox");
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
return waitForObject(driver, properties, PanoramaSFCovax.PAGE, "PasswordTextBox");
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

public void click_LogInButton(Properties properties){
LogInButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LogInButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LogInButton).click(LogInButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LogInButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LogInButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LogInButton(String attributeName, String expectedValue){
if(LogInButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LogInButton(WebDriver driver, Properties properties){
if (getElement_LogInButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaSFCovax.PAGE, "LogInButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LogInButton(driver, properties)==null) return null;
}
LogInButton.isDisplayed();
return LogInButton;
}

public WebElement verifyEnabled_LogInButton(Properties properties) throws Exception {
try{
LogInButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LogInButton.isEnabled()) {
throw new Exception("LogInButton is not Enabled");
}
return LogInButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LogInButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaSFCovax.PAGE, "LogInButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AcceptPolicyButton(Properties properties){
AcceptPolicyButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AcceptPolicyButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AcceptPolicyButton).click(AcceptPolicyButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AcceptPolicyButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AcceptPolicyButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AcceptPolicyButton(String attributeName, String expectedValue){
if(AcceptPolicyButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AcceptPolicyButton(WebDriver driver, Properties properties){
if (getElement_AcceptPolicyButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PanoramaSFCovax.PAGE, "AcceptPolicyButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AcceptPolicyButton(driver, properties)==null) return null;
}
AcceptPolicyButton.isDisplayed();
return AcceptPolicyButton;
}

public WebElement verifyEnabled_AcceptPolicyButton(Properties properties) throws Exception {
try{
AcceptPolicyButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AcceptPolicyButton.isEnabled()) {
throw new Exception("AcceptPolicyButton is not Enabled");
}
return AcceptPolicyButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AcceptPolicyButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PanoramaSFCovax.PAGE, "AcceptPolicyButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "PanoramaSFCovax [UserNameTextBox]";
if (verifyPresent_UserNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaSFCovax [PasswordTextBox]";
if (verifyPresent_PasswordTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaSFCovax [LogInButton]";
if (verifyPresent_LogInButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PanoramaSFCovax [AcceptPolicyButton]";
if (verifyPresent_AcceptPolicyButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
