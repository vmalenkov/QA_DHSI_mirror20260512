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

public class CDContactInformation extends  pageObjects.BasePage {

public static final String PAGE = "REACT.CDContactInformation";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_REACTIMM.json";

@SearchWith (inPage = CDContactInformation.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddTelephoneNumberButton")
private WebElement AddTelephoneNumberButton;

@SearchWith (inPage = CDContactInformation.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddAddressButton")
private WebElement AddAddressButton;

@SearchWith (inPage = CDContactInformation.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddEmailAddressButton")
private WebElement AddEmailAddressButton;

@SearchWith (inPage = CDContactInformation.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HCNTextBox")
private WebElement HCNTextBox;

@SearchWith (inPage = CDContactInformation.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastNameTextBox")
private WebElement LastNameTextBox;

@SearchWith (inPage = CDContactInformation.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstNameTextBox")
private WebElement FirstNameTextBox;

@SearchWith (inPage = CDContactInformation.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenderTextBox")
private WebElement GenderTextBox;

@SearchWith (inPage = CDContactInformation.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DOBTextBox")
private WebElement DOBTextBox;

@SearchWith (inPage = CDContactInformation.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddAdditionalButton")
private WebElement AddAdditionalButton;

public void click_AddTelephoneNumberButton(Properties properties){
AddTelephoneNumberButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddTelephoneNumberButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddTelephoneNumberButton).click(AddTelephoneNumberButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddTelephoneNumberButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddTelephoneNumberButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddTelephoneNumberButton(String attributeName, String expectedValue){
if(AddTelephoneNumberButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddTelephoneNumberButton(WebDriver driver, Properties properties){
if (getElement_AddTelephoneNumberButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CDContactInformation.PAGE, "AddTelephoneNumberButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddTelephoneNumberButton(driver, properties)==null) return null;
}
AddTelephoneNumberButton.isDisplayed();
return AddTelephoneNumberButton;
}

public WebElement verifyEnabled_AddTelephoneNumberButton(Properties properties) throws Exception {
try{
AddTelephoneNumberButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddTelephoneNumberButton.isEnabled()) {
throw new Exception("AddTelephoneNumberButton is not Enabled");
}
return AddTelephoneNumberButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddTelephoneNumberButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CDContactInformation.PAGE, "AddTelephoneNumberButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddAddressButton(Properties properties){
AddAddressButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAddressButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddAddressButton).click(AddAddressButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAddressButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddAddressButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddAddressButton(String attributeName, String expectedValue){
if(AddAddressButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddAddressButton(WebDriver driver, Properties properties){
if (getElement_AddAddressButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CDContactInformation.PAGE, "AddAddressButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddAddressButton(driver, properties)==null) return null;
}
AddAddressButton.isDisplayed();
return AddAddressButton;
}

public WebElement verifyEnabled_AddAddressButton(Properties properties) throws Exception {
try{
AddAddressButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddAddressButton.isEnabled()) {
throw new Exception("AddAddressButton is not Enabled");
}
return AddAddressButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddAddressButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CDContactInformation.PAGE, "AddAddressButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddEmailAddressButton(Properties properties){
AddEmailAddressButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddEmailAddressButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddEmailAddressButton).click(AddEmailAddressButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddEmailAddressButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddEmailAddressButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddEmailAddressButton(String attributeName, String expectedValue){
if(AddEmailAddressButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddEmailAddressButton(WebDriver driver, Properties properties){
if (getElement_AddEmailAddressButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CDContactInformation.PAGE, "AddEmailAddressButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddEmailAddressButton(driver, properties)==null) return null;
}
AddEmailAddressButton.isDisplayed();
return AddEmailAddressButton;
}

public WebElement verifyEnabled_AddEmailAddressButton(Properties properties) throws Exception {
try{
AddEmailAddressButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddEmailAddressButton.isEnabled()) {
throw new Exception("AddEmailAddressButton is not Enabled");
}
return AddEmailAddressButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddEmailAddressButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CDContactInformation.PAGE, "AddEmailAddressButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_HCNTextBox(String expectedValue, long millis) throws Exception {
HCNTextBox.clear();
if(expectedValue.trim().length()>0){
HCNTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HCNTextBox(Properties properties){
HCNTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HCNTextBox(Properties properties){
HCNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HCNTextBox(){
return HCNTextBox.getAttribute("value");
}

public void assertText_HCNTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HCNTextBox.getText());
}

public boolean verifyText_HCNTextBox(String expectedValue){
if(HCNTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HCNTextBox(String attributeName, String expectedValue){
if(HCNTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HCNTextBox(WebDriver driver, Properties properties){
if (getElement_HCNTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CDContactInformation.PAGE, "HCNTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HCNTextBox(driver, properties)==null) return null;
}
HCNTextBox.isDisplayed();
return HCNTextBox;
}

public WebElement verifyEnabled_HCNTextBox(Properties properties) throws Exception {
try{
HCNTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HCNTextBox.isEnabled()) {
throw new Exception("HCNTextBox is not Enabled");
}
return HCNTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HCNTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CDContactInformation.PAGE, "HCNTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HCNTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HCNTextBox).perform();
HCNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_LastNameTextBox(String expectedValue, long millis) throws Exception {
LastNameTextBox.clear();
if(expectedValue.trim().length()>0){
LastNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_LastNameTextBox(Properties properties){
LastNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastNameTextBox(Properties properties){
LastNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LastNameTextBox(){
return LastNameTextBox.getAttribute("value");
}

public void assertText_LastNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, LastNameTextBox.getText());
}

public boolean verifyText_LastNameTextBox(String expectedValue){
if(LastNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LastNameTextBox(String attributeName, String expectedValue){
if(LastNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LastNameTextBox(WebDriver driver, Properties properties){
if (getElement_LastNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CDContactInformation.PAGE, "LastNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LastNameTextBox(driver, properties)==null) return null;
}
LastNameTextBox.isDisplayed();
return LastNameTextBox;
}

public WebElement verifyEnabled_LastNameTextBox(Properties properties) throws Exception {
try{
LastNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LastNameTextBox.isEnabled()) {
throw new Exception("LastNameTextBox is not Enabled");
}
return LastNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CDContactInformation.PAGE, "LastNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastNameTextBox).perform();
LastNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_FirstNameTextBox(String expectedValue, long millis) throws Exception {
FirstNameTextBox.clear();
if(expectedValue.trim().length()>0){
FirstNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_FirstNameTextBox(Properties properties){
FirstNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstNameTextBox(Properties properties){
FirstNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FirstNameTextBox(){
return FirstNameTextBox.getAttribute("value");
}

public void assertText_FirstNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, FirstNameTextBox.getText());
}

public boolean verifyText_FirstNameTextBox(String expectedValue){
if(FirstNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FirstNameTextBox(String attributeName, String expectedValue){
if(FirstNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstNameTextBox(WebDriver driver, Properties properties){
if (getElement_FirstNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CDContactInformation.PAGE, "FirstNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FirstNameTextBox(driver, properties)==null) return null;
}
FirstNameTextBox.isDisplayed();
return FirstNameTextBox;
}

public WebElement verifyEnabled_FirstNameTextBox(Properties properties) throws Exception {
try{
FirstNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FirstNameTextBox.isEnabled()) {
throw new Exception("FirstNameTextBox is not Enabled");
}
return FirstNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CDContactInformation.PAGE, "FirstNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FirstNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FirstNameTextBox).perform();
FirstNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_GenderTextBox(String expectedValue, long millis) throws Exception {
GenderTextBox.clear();
if(expectedValue.trim().length()>0){
GenderTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_GenderTextBox(Properties properties){
GenderTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenderTextBox(Properties properties){
GenderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_GenderTextBox(){
return GenderTextBox.getAttribute("value");
}

public void assertText_GenderTextBox(String expectedValue){
Assert.assertEquals(expectedValue, GenderTextBox.getText());
}

public boolean verifyText_GenderTextBox(String expectedValue){
if(GenderTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_GenderTextBox(String attributeName, String expectedValue){
if(GenderTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenderTextBox(WebDriver driver, Properties properties){
if (getElement_GenderTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CDContactInformation.PAGE, "GenderTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GenderTextBox(driver, properties)==null) return null;
}
GenderTextBox.isDisplayed();
return GenderTextBox;
}

public WebElement verifyEnabled_GenderTextBox(Properties properties) throws Exception {
try{
GenderTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GenderTextBox.isEnabled()) {
throw new Exception("GenderTextBox is not Enabled");
}
return GenderTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenderTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CDContactInformation.PAGE, "GenderTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_GenderTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GenderTextBox).perform();
GenderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DOBTextBox(String expectedValue, long millis) throws Exception {
DOBTextBox.clear();
if(expectedValue.trim().length()>0){
DOBTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DOBTextBox(Properties properties){
DOBTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DOBTextBox(Properties properties){
DOBTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DOBTextBox(){
return DOBTextBox.getAttribute("value");
}

public void assertText_DOBTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DOBTextBox.getText());
}

public boolean verifyText_DOBTextBox(String expectedValue){
if(DOBTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DOBTextBox(String attributeName, String expectedValue){
if(DOBTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DOBTextBox(WebDriver driver, Properties properties){
if (getElement_DOBTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CDContactInformation.PAGE, "DOBTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DOBTextBox(driver, properties)==null) return null;
}
DOBTextBox.isDisplayed();
return DOBTextBox;
}

public WebElement verifyEnabled_DOBTextBox(Properties properties) throws Exception {
try{
DOBTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DOBTextBox.isEnabled()) {
throw new Exception("DOBTextBox is not Enabled");
}
return DOBTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DOBTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CDContactInformation.PAGE, "DOBTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DOBTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DOBTextBox).perform();
DOBTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAdditionalButton(Properties properties){
AddAdditionalButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAdditionalButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddAdditionalButton).click(AddAdditionalButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAdditionalButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddAdditionalButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddAdditionalButton(String attributeName, String expectedValue){
if(AddAdditionalButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddAdditionalButton(WebDriver driver, Properties properties){
if (getElement_AddAdditionalButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CDContactInformation.PAGE, "AddAdditionalButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddAdditionalButton(driver, properties)==null) return null;
}
AddAdditionalButton.isDisplayed();
return AddAdditionalButton;
}

public WebElement verifyEnabled_AddAdditionalButton(Properties properties) throws Exception {
try{
AddAdditionalButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddAdditionalButton.isEnabled()) {
throw new Exception("AddAdditionalButton is not Enabled");
}
return AddAdditionalButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddAdditionalButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CDContactInformation.PAGE, "AddAdditionalButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "CDContactInformation [AddTelephoneNumberButton]";
if (verifyPresent_AddTelephoneNumberButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "CDContactInformation [AddAddressButton]";
if (verifyPresent_AddAddressButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "CDContactInformation [AddEmailAddressButton]";
if (verifyPresent_AddEmailAddressButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
