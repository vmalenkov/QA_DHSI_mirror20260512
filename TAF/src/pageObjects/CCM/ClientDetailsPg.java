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

public class ClientDetailsPg extends  pageObjects.BasePage {

public static final String PAGE = "CCM.ClientDetailsPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_CCM.json";

@SearchWith (inPage = ClientDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientNameLabel")
private WebElement ClientNameLabel;

@SearchWith (inPage = ClientDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateofBirthLabel")
private WebElement DateofBirthLabel;

@SearchWith (inPage = ClientDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SexLabel")
private WebElement SexLabel;

public void click_ClientNameLabel(Properties properties){
ClientNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientNameLabel).click(ClientNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientNameLabel(){
return ClientNameLabel.getText();
}

public void assertText_ClientNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientNameLabel.getText());
}

public boolean verifyText_ClientNameLabel(String expectedValue){
if(ClientNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientNameLabel(String attributeName, String expectedValue){
if(ClientNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientNameLabel(WebDriver driver, Properties properties){
if (getElement_ClientNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientDetailsPg.PAGE, "ClientNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientNameLabel(driver, properties)==null) return null;
}
ClientNameLabel.isDisplayed();
return ClientNameLabel;
}

public WebElement verifyEnabled_ClientNameLabel(Properties properties) throws Exception {
try{
ClientNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientNameLabel.isEnabled()) {
throw new Exception("ClientNameLabel is not Enabled");
}
return ClientNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientDetailsPg.PAGE, "ClientNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientNameLabel).perform();
ClientNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateofBirthLabel(Properties properties){
DateofBirthLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateofBirthLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateofBirthLabel).click(DateofBirthLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateofBirthLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DateofBirthLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateofBirthLabel(){
return DateofBirthLabel.getText();
}

public void assertText_DateofBirthLabel(String expectedValue){
Assert.assertEquals(expectedValue, DateofBirthLabel.getText());
}

public boolean verifyText_DateofBirthLabel(String expectedValue){
if(DateofBirthLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateofBirthLabel(String attributeName, String expectedValue){
if(DateofBirthLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateofBirthLabel(WebDriver driver, Properties properties){
if (getElement_DateofBirthLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientDetailsPg.PAGE, "DateofBirthLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateofBirthLabel(driver, properties)==null) return null;
}
DateofBirthLabel.isDisplayed();
return DateofBirthLabel;
}

public WebElement verifyEnabled_DateofBirthLabel(Properties properties) throws Exception {
try{
DateofBirthLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateofBirthLabel.isEnabled()) {
throw new Exception("DateofBirthLabel is not Enabled");
}
return DateofBirthLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateofBirthLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientDetailsPg.PAGE, "DateofBirthLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateofBirthLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateofBirthLabel).perform();
DateofBirthLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SexLabel(Properties properties){
SexLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SexLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SexLabel).click(SexLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SexLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SexLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SexLabel(){
return SexLabel.getText();
}

public void assertText_SexLabel(String expectedValue){
Assert.assertEquals(expectedValue, SexLabel.getText());
}

public boolean verifyText_SexLabel(String expectedValue){
if(SexLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SexLabel(String attributeName, String expectedValue){
if(SexLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SexLabel(WebDriver driver, Properties properties){
if (getElement_SexLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientDetailsPg.PAGE, "SexLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SexLabel(driver, properties)==null) return null;
}
SexLabel.isDisplayed();
return SexLabel;
}

public WebElement verifyEnabled_SexLabel(Properties properties) throws Exception {
try{
SexLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SexLabel.isEnabled()) {
throw new Exception("SexLabel is not Enabled");
}
return SexLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SexLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientDetailsPg.PAGE, "SexLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SexLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SexLabel).perform();
SexLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "ClientDetailsPg [ClientNameLabel]";
if (verifyPresent_ClientNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientDetailsPg [DateofBirthLabel]";
if (verifyPresent_DateofBirthLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientDetailsPg [SexLabel]";
if (verifyPresent_SexLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
