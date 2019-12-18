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

public class WebmailInboxPage extends  pageObjects.BasePage {

public static final String PAGE = "ICON.WebmailInboxPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_icon.json";

@SearchWith (inPage = WebmailInboxPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResetPINEmailWebElement")
private WebElement ResetPINEmailWebElement;

@SearchWith (inPage = WebmailInboxPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResetPINButton")
private WebElement ResetPINButton;

public void click_ResetPINEmailWebElement(Properties properties){
ResetPINEmailWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ResetPINEmailWebElement(){
return ResetPINEmailWebElement.getText();
}

public void assertText_ResetPINEmailWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ResetPINEmailWebElement.getText());
}

public boolean verifyText_ResetPINEmailWebElement(String expectedValue){
if(ResetPINEmailWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ResetPINEmailWebElement(String attributeName, String expectedValue){
if(ResetPINEmailWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResetPINEmailWebElement(WebDriver driver, Properties properties){
if (getElement_ResetPINEmailWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(WebmailInboxPage.PAGE, "ResetPINEmailWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ResetPINEmailWebElement(driver, properties)==null) return null;
}
ResetPINEmailWebElement.isDisplayed();
return ResetPINEmailWebElement;
}

public WebElement verifyEnabled_ResetPINEmailWebElement(Properties properties) throws Exception {
try{
ResetPINEmailWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ResetPINEmailWebElement.isEnabled()) {
throw new Exception("ResetPINEmailWebElement is not Enabled");
}
return ResetPINEmailWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResetPINEmailWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, WebmailInboxPage.PAGE, "ResetPINEmailWebElement");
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
ObjectRepository.updateRepository(WebmailInboxPage.PAGE, "ResetPINButton");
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
return waitForObject(driver, properties, WebmailInboxPage.PAGE, "ResetPINButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "WebmailInboxPage [ResetPINEmailWebElement]";
if (verifyPresent_ResetPINEmailWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "WebmailInboxPage [ResetPINButton]";
if (verifyPresent_ResetPINButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
