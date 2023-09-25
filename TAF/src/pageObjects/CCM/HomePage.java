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

public class HomePage extends  pageObjects.BasePage {

public static final String PAGE = "CCM.HomePage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_CCM.json";

@SearchWith (inPage = HomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "WelcomeLabel")
private WebElement WelcomeLabel;

@SearchWith (inPage = HomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NavigationStartButton")
private WebElement NavigationStartButton;

@SearchWith (inPage = HomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CloseTabButton")
private WebElement CloseTabButton;

@SearchWith (inPage = HomePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ViewAllButton")
private WebElement ViewAllButton;

public void click_WelcomeLabel(Properties properties){
WelcomeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WelcomeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WelcomeLabel).click(WelcomeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WelcomeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", WelcomeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_WelcomeLabel(){
return WelcomeLabel.getText();
}

public void assertText_WelcomeLabel(String expectedValue){
Assert.assertEquals(expectedValue, WelcomeLabel.getText());
}

public boolean verifyText_WelcomeLabel(String expectedValue){
if(WelcomeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_WelcomeLabel(String attributeName, String expectedValue){
if(WelcomeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_WelcomeLabel(WebDriver driver, Properties properties){
if (getElement_WelcomeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(HomePage.PAGE, "WelcomeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_WelcomeLabel(driver, properties)==null) return null;
}
WelcomeLabel.isDisplayed();
return WelcomeLabel;
}

public WebElement verifyEnabled_WelcomeLabel(Properties properties) throws Exception {
try{
WelcomeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!WelcomeLabel.isEnabled()) {
throw new Exception("WelcomeLabel is not Enabled");
}
return WelcomeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_WelcomeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, HomePage.PAGE, "WelcomeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_WelcomeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WelcomeLabel).perform();
WelcomeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NavigationStartButton(Properties properties){
NavigationStartButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NavigationStartButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NavigationStartButton).click(NavigationStartButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NavigationStartButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NavigationStartButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NavigationStartButton(String attributeName, String expectedValue){
if(NavigationStartButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NavigationStartButton(WebDriver driver, Properties properties){
if (getElement_NavigationStartButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(HomePage.PAGE, "NavigationStartButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NavigationStartButton(driver, properties)==null) return null;
}
NavigationStartButton.isDisplayed();
return NavigationStartButton;
}

public WebElement verifyEnabled_NavigationStartButton(Properties properties) throws Exception {
try{
NavigationStartButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NavigationStartButton.isEnabled()) {
throw new Exception("NavigationStartButton is not Enabled");
}
return NavigationStartButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NavigationStartButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, HomePage.PAGE, "NavigationStartButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CloseTabButton(Properties properties){
CloseTabButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CloseTabButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CloseTabButton).click(CloseTabButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CloseTabButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CloseTabButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CloseTabButton(String attributeName, String expectedValue){
if(CloseTabButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CloseTabButton(WebDriver driver, Properties properties){
if (getElement_CloseTabButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(HomePage.PAGE, "CloseTabButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CloseTabButton(driver, properties)==null) return null;
}
CloseTabButton.isDisplayed();
return CloseTabButton;
}

public WebElement verifyEnabled_CloseTabButton(Properties properties) throws Exception {
try{
CloseTabButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CloseTabButton.isEnabled()) {
throw new Exception("CloseTabButton is not Enabled");
}
return CloseTabButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CloseTabButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, HomePage.PAGE, "CloseTabButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ViewAllButton(Properties properties){
ViewAllButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewAllButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ViewAllButton).click(ViewAllButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewAllButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewAllButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewAllButton(String attributeName, String expectedValue){
if(ViewAllButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewAllButton(WebDriver driver, Properties properties){
if (getElement_ViewAllButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(HomePage.PAGE, "ViewAllButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ViewAllButton(driver, properties)==null) return null;
}
ViewAllButton.isDisplayed();
return ViewAllButton;
}

public WebElement verifyEnabled_ViewAllButton(Properties properties) throws Exception {
try{
ViewAllButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ViewAllButton.isEnabled()) {
throw new Exception("ViewAllButton is not Enabled");
}
return ViewAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ViewAllButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, HomePage.PAGE, "ViewAllButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "HomePage [WelcomeLabel]";
if (verifyPresent_WelcomeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "HomePage [NavigationStartButton]";
if (verifyPresent_NavigationStartButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
