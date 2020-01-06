package pageObjects.PHIX;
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

public class ClientInfoPage extends  pageObjects.BasePage {

public static final String PAGE = "PHIX.ClientInfoPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_extentions.json";

@SearchWith (inPage = ClientInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstNameLabel")
private WebElement FirstNameLabel;

@SearchWith (inPage = ClientInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastNameLabel")
private WebElement LastNameLabel;

@SearchWith (inPage = ClientInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenderLabel")
private WebElement GenderLabel;

@SearchWith (inPage = ClientInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateOfBirthLabel")
private WebElement DateOfBirthLabel;

@SearchWith (inPage = ClientInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HealthCardNumberLabel")
private WebElement HealthCardNumberLabel;

@SearchWith (inPage = ClientInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddressLabel")
private WebElement AddressLabel;

@SearchWith (inPage = ClientInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SibmuttedImmsWebElement")
private WebElement SibmuttedImmsWebElement;

public void click_FirstNameLabel(Properties properties){
FirstNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FirstNameLabel).click(FirstNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FirstNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FirstNameLabel(){
return FirstNameLabel.getText();
}

public void assertText_FirstNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, FirstNameLabel.getText());
}

public boolean verifyText_FirstNameLabel(String expectedValue){
if(FirstNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FirstNameLabel(String attributeName, String expectedValue){
if(FirstNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstNameLabel(WebDriver driver, Properties properties){
if (getElement_FirstNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientInfoPage.PAGE, "FirstNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FirstNameLabel(driver, properties)==null) return null;
}
FirstNameLabel.isDisplayed();
return FirstNameLabel;
}

public WebElement verifyEnabled_FirstNameLabel(Properties properties) throws Exception {
try{
FirstNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FirstNameLabel.isEnabled()) {
throw new Exception("FirstNameLabel is not Enabled");
}
return FirstNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientInfoPage.PAGE, "FirstNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FirstNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FirstNameLabel).perform();
FirstNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastNameLabel(Properties properties){
LastNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastNameLabel).click(LastNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LastNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LastNameLabel(){
return LastNameLabel.getText();
}

public void assertText_LastNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, LastNameLabel.getText());
}

public boolean verifyText_LastNameLabel(String expectedValue){
if(LastNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LastNameLabel(String attributeName, String expectedValue){
if(LastNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LastNameLabel(WebDriver driver, Properties properties){
if (getElement_LastNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientInfoPage.PAGE, "LastNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LastNameLabel(driver, properties)==null) return null;
}
LastNameLabel.isDisplayed();
return LastNameLabel;
}

public WebElement verifyEnabled_LastNameLabel(Properties properties) throws Exception {
try{
LastNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LastNameLabel.isEnabled()) {
throw new Exception("LastNameLabel is not Enabled");
}
return LastNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientInfoPage.PAGE, "LastNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastNameLabel).perform();
LastNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderLabel(Properties properties){
GenderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GenderLabel).click(GenderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_GenderLabel(){
return GenderLabel.getText();
}

public void assertText_GenderLabel(String expectedValue){
Assert.assertEquals(expectedValue, GenderLabel.getText());
}

public boolean verifyText_GenderLabel(String expectedValue){
if(GenderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_GenderLabel(String attributeName, String expectedValue){
if(GenderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenderLabel(WebDriver driver, Properties properties){
if (getElement_GenderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientInfoPage.PAGE, "GenderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GenderLabel(driver, properties)==null) return null;
}
GenderLabel.isDisplayed();
return GenderLabel;
}

public WebElement verifyEnabled_GenderLabel(Properties properties) throws Exception {
try{
GenderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GenderLabel.isEnabled()) {
throw new Exception("GenderLabel is not Enabled");
}
return GenderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientInfoPage.PAGE, "GenderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_GenderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GenderLabel).perform();
GenderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateOfBirthLabel(Properties properties){
DateOfBirthLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateOfBirthLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateOfBirthLabel).click(DateOfBirthLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateOfBirthLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DateOfBirthLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateOfBirthLabel(){
return DateOfBirthLabel.getText();
}

public void assertText_DateOfBirthLabel(String expectedValue){
Assert.assertEquals(expectedValue, DateOfBirthLabel.getText());
}

public boolean verifyText_DateOfBirthLabel(String expectedValue){
if(DateOfBirthLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateOfBirthLabel(String attributeName, String expectedValue){
if(DateOfBirthLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateOfBirthLabel(WebDriver driver, Properties properties){
if (getElement_DateOfBirthLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientInfoPage.PAGE, "DateOfBirthLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateOfBirthLabel(driver, properties)==null) return null;
}
DateOfBirthLabel.isDisplayed();
return DateOfBirthLabel;
}

public WebElement verifyEnabled_DateOfBirthLabel(Properties properties) throws Exception {
try{
DateOfBirthLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateOfBirthLabel.isEnabled()) {
throw new Exception("DateOfBirthLabel is not Enabled");
}
return DateOfBirthLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateOfBirthLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientInfoPage.PAGE, "DateOfBirthLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateOfBirthLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateOfBirthLabel).perform();
DateOfBirthLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HealthCardNumberLabel(Properties properties){
HealthCardNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HealthCardNumberLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HealthCardNumberLabel).click(HealthCardNumberLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HealthCardNumberLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HealthCardNumberLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HealthCardNumberLabel(){
return HealthCardNumberLabel.getText();
}

public void assertText_HealthCardNumberLabel(String expectedValue){
Assert.assertEquals(expectedValue, HealthCardNumberLabel.getText());
}

public boolean verifyText_HealthCardNumberLabel(String expectedValue){
if(HealthCardNumberLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HealthCardNumberLabel(String attributeName, String expectedValue){
if(HealthCardNumberLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HealthCardNumberLabel(WebDriver driver, Properties properties){
if (getElement_HealthCardNumberLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientInfoPage.PAGE, "HealthCardNumberLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HealthCardNumberLabel(driver, properties)==null) return null;
}
HealthCardNumberLabel.isDisplayed();
return HealthCardNumberLabel;
}

public WebElement verifyEnabled_HealthCardNumberLabel(Properties properties) throws Exception {
try{
HealthCardNumberLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HealthCardNumberLabel.isEnabled()) {
throw new Exception("HealthCardNumberLabel is not Enabled");
}
return HealthCardNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HealthCardNumberLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientInfoPage.PAGE, "HealthCardNumberLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HealthCardNumberLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HealthCardNumberLabel).perform();
HealthCardNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddressLabel(Properties properties){
AddressLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddressLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddressLabel).click(AddressLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddressLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddressLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddressLabel(){
return AddressLabel.getText();
}

public void assertText_AddressLabel(String expectedValue){
Assert.assertEquals(expectedValue, AddressLabel.getText());
}

public boolean verifyText_AddressLabel(String expectedValue){
if(AddressLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddressLabel(String attributeName, String expectedValue){
if(AddressLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressLabel(WebDriver driver, Properties properties){
if (getElement_AddressLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientInfoPage.PAGE, "AddressLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddressLabel(driver, properties)==null) return null;
}
AddressLabel.isDisplayed();
return AddressLabel;
}

public WebElement verifyEnabled_AddressLabel(Properties properties) throws Exception {
try{
AddressLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddressLabel.isEnabled()) {
throw new Exception("AddressLabel is not Enabled");
}
return AddressLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddressLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientInfoPage.PAGE, "AddressLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddressLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddressLabel).perform();
AddressLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SibmuttedImmsWebElement(Properties properties){
SibmuttedImmsWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SibmuttedImmsWebElement(){
return SibmuttedImmsWebElement.getText();
}

public void assertText_SibmuttedImmsWebElement(String expectedValue){
Assert.assertEquals(expectedValue, SibmuttedImmsWebElement.getText());
}

public boolean verifyText_SibmuttedImmsWebElement(String expectedValue){
if(SibmuttedImmsWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SibmuttedImmsWebElement(String attributeName, String expectedValue){
if(SibmuttedImmsWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SibmuttedImmsWebElement(WebDriver driver, Properties properties){
if (getElement_SibmuttedImmsWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClientInfoPage.PAGE, "SibmuttedImmsWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SibmuttedImmsWebElement(driver, properties)==null) return null;
}
SibmuttedImmsWebElement.isDisplayed();
return SibmuttedImmsWebElement;
}

public WebElement verifyEnabled_SibmuttedImmsWebElement(Properties properties) throws Exception {
try{
SibmuttedImmsWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SibmuttedImmsWebElement.isEnabled()) {
throw new Exception("SibmuttedImmsWebElement is not Enabled");
}
return SibmuttedImmsWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SibmuttedImmsWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClientInfoPage.PAGE, "SibmuttedImmsWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "ClientInfoPage [FirstNameLabel]";
if (verifyPresent_FirstNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientInfoPage [LastNameLabel]";
if (verifyPresent_LastNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientInfoPage [GenderLabel]";
if (verifyPresent_GenderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientInfoPage [DateOfBirthLabel]";
if (verifyPresent_DateOfBirthLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientInfoPage [HealthCardNumberLabel]";
if (verifyPresent_HealthCardNumberLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientInfoPage [AddressLabel]";
if (verifyPresent_AddressLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClientInfoPage [SibmuttedImmsWebElement]";
if (verifyPresent_SibmuttedImmsWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
