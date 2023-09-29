package pageObjects.IPHIS;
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

public class ClientSrhResult extends  pageObjects.BasePage {

public static final String PAGE = "IPHIS.ClientSrhResult";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_IPHIS.json";

@SearchWith (inPage = ClientSrhResult.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ExactNameMatch_HeaderTextBox")
private WebElement ExactNameMatch_HeaderTextBox;

@SearchWith (inPage = ClientSrhResult.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientSrhResult_NoClientLabel")
private WebElement ClientSrhResult_NoClientLabel;

@SearchWith (inPage = ClientSrhResult.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddClientButton")
private WebElement AddClientButton;

@SearchWith (inPage = ClientSrhResult.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DetailButton")
private WebElement DetailButton;

public void fill_ExactNameMatch_HeaderTextBox(String expectedValue, long millis) throws Exception {
ExactNameMatch_HeaderTextBox.clear();
if(expectedValue.trim().length()>0){
ExactNameMatch_HeaderTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ExactNameMatch_HeaderTextBox(Properties properties){
ExactNameMatch_HeaderTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExactNameMatch_HeaderTextBox(Properties properties){
ExactNameMatch_HeaderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ExactNameMatch_HeaderTextBox(){
return ExactNameMatch_HeaderTextBox.getAttribute("value");
}

public void assertText_ExactNameMatch_HeaderTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ExactNameMatch_HeaderTextBox.getText());
}

public boolean verifyText_ExactNameMatch_HeaderTextBox(String expectedValue){
if(ExactNameMatch_HeaderTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ExactNameMatch_HeaderTextBox(String attributeName, String expectedValue){
if(ExactNameMatch_HeaderTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExactNameMatch_HeaderTextBox(WebDriver driver, Properties properties){
if (getElement_ExactNameMatch_HeaderTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSrhResult.PAGE, "ExactNameMatch_HeaderTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ExactNameMatch_HeaderTextBox(driver, properties)==null) return null;
}
ExactNameMatch_HeaderTextBox.isDisplayed();
return ExactNameMatch_HeaderTextBox;
}

public WebElement verifyEnabled_ExactNameMatch_HeaderTextBox(Properties properties) throws Exception {
try{
ExactNameMatch_HeaderTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ExactNameMatch_HeaderTextBox.isEnabled()) {
throw new Exception("ExactNameMatch_HeaderTextBox is not Enabled");
}
return ExactNameMatch_HeaderTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ExactNameMatch_HeaderTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSrhResult.PAGE, "ExactNameMatch_HeaderTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ExactNameMatch_HeaderTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ExactNameMatch_HeaderTextBox).perform();
ExactNameMatch_HeaderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSrhResult_NoClientLabel(Properties properties){
ClientSrhResult_NoClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSrhResult_NoClientLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSrhResult_NoClientLabel).click(ClientSrhResult_NoClientLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientSrhResult_NoClientLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientSrhResult_NoClientLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientSrhResult_NoClientLabel(){
return ClientSrhResult_NoClientLabel.getText();
}

public void assertText_ClientSrhResult_NoClientLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientSrhResult_NoClientLabel.getText());
}

public boolean verifyText_ClientSrhResult_NoClientLabel(String expectedValue){
if(ClientSrhResult_NoClientLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientSrhResult_NoClientLabel(String attributeName, String expectedValue){
if(ClientSrhResult_NoClientLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientSrhResult_NoClientLabel(WebDriver driver, Properties properties){
if (getElement_ClientSrhResult_NoClientLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSrhResult.PAGE, "ClientSrhResult_NoClientLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientSrhResult_NoClientLabel(driver, properties)==null) return null;
}
ClientSrhResult_NoClientLabel.isDisplayed();
return ClientSrhResult_NoClientLabel;
}

public WebElement verifyEnabled_ClientSrhResult_NoClientLabel(Properties properties) throws Exception {
try{
ClientSrhResult_NoClientLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientSrhResult_NoClientLabel.isEnabled()) {
throw new Exception("ClientSrhResult_NoClientLabel is not Enabled");
}
return ClientSrhResult_NoClientLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientSrhResult_NoClientLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSrhResult.PAGE, "ClientSrhResult_NoClientLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientSrhResult_NoClientLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientSrhResult_NoClientLabel).perform();
ClientSrhResult_NoClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddClientButton(Properties properties){
AddClientButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddClientButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddClientButton).click(AddClientButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddClientButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddClientButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddClientButton(String attributeName, String expectedValue){
if(AddClientButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddClientButton(WebDriver driver, Properties properties){
if (getElement_AddClientButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSrhResult.PAGE, "AddClientButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddClientButton(driver, properties)==null) return null;
}
AddClientButton.isDisplayed();
return AddClientButton;
}

public WebElement verifyEnabled_AddClientButton(Properties properties) throws Exception {
try{
AddClientButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddClientButton.isEnabled()) {
throw new Exception("AddClientButton is not Enabled");
}
return AddClientButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddClientButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSrhResult.PAGE, "AddClientButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DetailButton(Properties properties){
DetailButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DetailButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DetailButton).click(DetailButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DetailButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DetailButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DetailButton(String attributeName, String expectedValue){
if(DetailButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DetailButton(WebDriver driver, Properties properties){
if (getElement_DetailButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientSrhResult.PAGE, "DetailButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DetailButton(driver, properties)==null) return null;
}
DetailButton.isDisplayed();
return DetailButton;
}

public WebElement verifyEnabled_DetailButton(Properties properties) throws Exception {
try{
DetailButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DetailButton.isEnabled()) {
throw new Exception("DetailButton is not Enabled");
}
return DetailButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DetailButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientSrhResult.PAGE, "DetailButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "ClientSrhResult [ExactNameMatch_HeaderTextBox]";
if (verifyPresent_ExactNameMatch_HeaderTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSrhResult [ClientSrhResult_NoClientLabel]";
if (verifyPresent_ClientSrhResult_NoClientLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSrhResult [AddClientButton]";
if (verifyPresent_AddClientButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientSrhResult [DetailButton]";
if (verifyPresent_DetailButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
