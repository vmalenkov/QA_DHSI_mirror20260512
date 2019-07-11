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

public class INV_ViewPostedJNsPage extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_ViewPostedJNsPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_ViewPostedJNsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_ViewPostedJNsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RemoveButton")
private WebElement RemoveButton;

@SearchWith (inPage = INV_ViewPostedJNsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateJNButton")
private WebElement CreateJNButton;

@SearchWith (inPage = INV_ViewPostedJNsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TableWebElement")
private WebElement TableWebElement;

public void click_PageTitleLabel(Properties properties){
PageTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).click(PageTitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PageTitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PageTitleLabel(){
return PageTitleLabel.getText();
}

public void assertText_PageTitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, PageTitleLabel.getText());
}

public boolean verifyText_PageTitleLabel(String expectedValue){
if(PageTitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PageTitleLabel(String attributeName, String expectedValue){
if(PageTitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PageTitleLabel(WebDriver driver, Properties properties){
if (getElement_PageTitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ViewPostedJNsPage.PAGE, "PageTitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PageTitleLabel(driver, properties)==null) return null;
}
PageTitleLabel.isDisplayed();
return PageTitleLabel;
}

public WebElement verifyEnabled_PageTitleLabel(Properties properties) throws Exception {
try{
PageTitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PageTitleLabel.isEnabled()) {
throw new Exception("PageTitleLabel is not Enabled");
}
return PageTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PageTitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ViewPostedJNsPage.PAGE, "PageTitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PageTitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).perform();
PageTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RemoveButton(Properties properties){
RemoveButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RemoveButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RemoveButton).click(RemoveButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RemoveButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RemoveButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RemoveButton(String attributeName, String expectedValue){
if(RemoveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RemoveButton(WebDriver driver, Properties properties){
if (getElement_RemoveButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ViewPostedJNsPage.PAGE, "RemoveButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RemoveButton(driver, properties)==null) return null;
}
RemoveButton.isDisplayed();
return RemoveButton;
}

public WebElement verifyEnabled_RemoveButton(Properties properties) throws Exception {
try{
RemoveButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RemoveButton.isEnabled()) {
throw new Exception("RemoveButton is not Enabled");
}
return RemoveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RemoveButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ViewPostedJNsPage.PAGE, "RemoveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateJNButton(Properties properties){
CreateJNButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateJNButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreateJNButton).click(CreateJNButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateJNButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateJNButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateJNButton(String attributeName, String expectedValue){
if(CreateJNButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateJNButton(WebDriver driver, Properties properties){
if (getElement_CreateJNButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ViewPostedJNsPage.PAGE, "CreateJNButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CreateJNButton(driver, properties)==null) return null;
}
CreateJNButton.isDisplayed();
return CreateJNButton;
}

public WebElement verifyEnabled_CreateJNButton(Properties properties) throws Exception {
try{
CreateJNButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CreateJNButton.isEnabled()) {
throw new Exception("CreateJNButton is not Enabled");
}
return CreateJNButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateJNButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ViewPostedJNsPage.PAGE, "CreateJNButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_TableWebElement(Properties properties){
TableWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TableWebElement(){
return TableWebElement.getText();
}

public void assertText_TableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, TableWebElement.getText());
}

public boolean verifyText_TableWebElement(String expectedValue){
if(TableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TableWebElement(String attributeName, String expectedValue){
if(TableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TableWebElement(WebDriver driver, Properties properties){
if (getElement_TableWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ViewPostedJNsPage.PAGE, "TableWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TableWebElement(driver, properties)==null) return null;
}
TableWebElement.isDisplayed();
return TableWebElement;
}

public WebElement verifyEnabled_TableWebElement(Properties properties) throws Exception {
try{
TableWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TableWebElement.isEnabled()) {
throw new Exception("TableWebElement is not Enabled");
}
return TableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TableWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ViewPostedJNsPage.PAGE, "TableWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_ViewPostedJNsPage [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ViewPostedJNsPage [RemoveButton]";
if (verifyPresent_RemoveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ViewPostedJNsPage [CreateJNButton]";
if (verifyPresent_CreateJNButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ViewPostedJNsPage [TableWebElement]";
if (verifyPresent_TableWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
