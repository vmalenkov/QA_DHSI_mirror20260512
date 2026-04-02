package pageObjects.REACT;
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

public class ClientDetails extends  pageObjects.BasePage {

public static final String PAGE = "REACT.ClientDetails";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_REACTIMM.json";

@SearchWith (inPage = ClientDetails.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientLabel")
private WebElement ClientLabel;

@SearchWith (inPage = ClientDetails.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientIDLabel")
private WebElement ClientIDLabel;

@SearchWith (inPage = ClientDetails.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientDetailsLabel")
private WebElement ClientDetailsLabel;

@SearchWith (inPage = ClientDetails.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PersonalInformationLink")
private WebElement PersonalInformationLink;

@SearchWith (inPage = ClientDetails.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContactInformationLink")
private WebElement ContactInformationLink;

public void click_ClientLabel(Properties properties){
ClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientLabel).click(ClientLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientLabel(){
return ClientLabel.getText();
}

public void assertText_ClientLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientLabel.getText());
}

public boolean verifyText_ClientLabel(String expectedValue){
if(ClientLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientLabel(String attributeName, String expectedValue){
if(ClientLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientLabel(WebDriver driver, Properties properties){
if (getElement_ClientLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientDetails.PAGE, "ClientLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientLabel(driver, properties)==null) return null;
}
ClientLabel.isDisplayed();
return ClientLabel;
}

public WebElement verifyEnabled_ClientLabel(Properties properties) throws Exception {
try{
ClientLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientLabel.isEnabled()) {
throw new Exception("ClientLabel is not Enabled");
}
return ClientLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientDetails.PAGE, "ClientLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientLabel).perform();
ClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientIDLabel(Properties properties){
ClientIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientIDLabel).click(ClientIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientIDLabel(){
return ClientIDLabel.getText();
}

public void assertText_ClientIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientIDLabel.getText());
}

public boolean verifyText_ClientIDLabel(String expectedValue){
if(ClientIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientIDLabel(String attributeName, String expectedValue){
if(ClientIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientIDLabel(WebDriver driver, Properties properties){
if (getElement_ClientIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientDetails.PAGE, "ClientIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientIDLabel(driver, properties)==null) return null;
}
ClientIDLabel.isDisplayed();
return ClientIDLabel;
}

public WebElement verifyEnabled_ClientIDLabel(Properties properties) throws Exception {
try{
ClientIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientIDLabel.isEnabled()) {
throw new Exception("ClientIDLabel is not Enabled");
}
return ClientIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientDetails.PAGE, "ClientIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientIDLabel).perform();
ClientIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientDetailsLabel(Properties properties){
ClientDetailsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientDetailsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientDetailsLabel).click(ClientDetailsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientDetailsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientDetailsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientDetailsLabel(){
return ClientDetailsLabel.getText();
}

public void assertText_ClientDetailsLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClientDetailsLabel.getText());
}

public boolean verifyText_ClientDetailsLabel(String expectedValue){
if(ClientDetailsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientDetailsLabel(String attributeName, String expectedValue){
if(ClientDetailsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientDetailsLabel(WebDriver driver, Properties properties){
if (getElement_ClientDetailsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientDetails.PAGE, "ClientDetailsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientDetailsLabel(driver, properties)==null) return null;
}
ClientDetailsLabel.isDisplayed();
return ClientDetailsLabel;
}

public WebElement verifyEnabled_ClientDetailsLabel(Properties properties) throws Exception {
try{
ClientDetailsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientDetailsLabel.isEnabled()) {
throw new Exception("ClientDetailsLabel is not Enabled");
}
return ClientDetailsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientDetailsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientDetails.PAGE, "ClientDetailsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientDetailsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientDetailsLabel).perform();
ClientDetailsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PersonalInformationLink(Properties properties){
PersonalInformationLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PersonalInformationLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PersonalInformationLink).click(PersonalInformationLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PersonalInformationLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PersonalInformationLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PersonalInformationLink(){
return PersonalInformationLink.getText();
}

public void assertText_PersonalInformationLink(String expectedValue){
Assert.assertEquals(expectedValue, PersonalInformationLink.getText());
}

public boolean verifyText_PersonalInformationLink(String expectedValue){
if(PersonalInformationLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PersonalInformationLink(String attributeName, String expectedValue){
if(PersonalInformationLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PersonalInformationLink(WebDriver driver, Properties properties){
if (getElement_PersonalInformationLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientDetails.PAGE, "PersonalInformationLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PersonalInformationLink(driver, properties)==null) return null;
}
PersonalInformationLink.isDisplayed();
return PersonalInformationLink;
}

public WebElement verifyEnabled_PersonalInformationLink(Properties properties) throws Exception {
try{
PersonalInformationLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PersonalInformationLink.isEnabled()) {
throw new Exception("PersonalInformationLink is not Enabled");
}
return PersonalInformationLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PersonalInformationLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientDetails.PAGE, "PersonalInformationLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PersonalInformationLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PersonalInformationLink).perform();
PersonalInformationLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContactInformationLink(Properties properties){
ContactInformationLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContactInformationLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContactInformationLink).click(ContactInformationLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContactInformationLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContactInformationLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ContactInformationLink(){
return ContactInformationLink.getText();
}

public void assertText_ContactInformationLink(String expectedValue){
Assert.assertEquals(expectedValue, ContactInformationLink.getText());
}

public boolean verifyText_ContactInformationLink(String expectedValue){
if(ContactInformationLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContactInformationLink(String attributeName, String expectedValue){
if(ContactInformationLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContactInformationLink(WebDriver driver, Properties properties){
if (getElement_ContactInformationLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientDetails.PAGE, "ContactInformationLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContactInformationLink(driver, properties)==null) return null;
}
ContactInformationLink.isDisplayed();
return ContactInformationLink;
}

public WebElement verifyEnabled_ContactInformationLink(Properties properties) throws Exception {
try{
ContactInformationLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContactInformationLink.isEnabled()) {
throw new Exception("ContactInformationLink is not Enabled");
}
return ContactInformationLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContactInformationLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientDetails.PAGE, "ContactInformationLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContactInformationLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContactInformationLink).perform();
ContactInformationLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "ClientDetails [ClientLabel]";
if (verifyPresent_ClientLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientDetails [ClientIDLabel]";
if (verifyPresent_ClientIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientDetails [ClientDetailsLabel]";
if (verifyPresent_ClientDetailsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientDetails [PersonalInformationLink]";
if (verifyPresent_PersonalInformationLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientDetails [ContactInformationLink]";
if (verifyPresent_ContactInformationLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
