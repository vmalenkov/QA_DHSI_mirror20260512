package pageObjects.CPP;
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

public class ContactInfo extends  pageObjects.BasePage {

public static final String PAGE = "CPP.ContactInfo";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_CPP.json";

@SearchWith (inPage = ContactInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TitleLabel")
private WebElement TitleLabel;
private String defaultvalue_TitleLabel = "You are eligible for a vaccination";
public String defaultvalue_TitleLabel (){
return defaultvalue_TitleLabel;
}


@SearchWith (inPage = ContactInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EmailTextBox")
private WebElement EmailTextBox;

@SearchWith (inPage = ContactInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ConfirmEmailTextBox")
private WebElement ConfirmEmailTextBox;

@SearchWith (inPage = ContactInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MobileTextBox")
private WebElement MobileTextBox;

@SearchWith (inPage = ContactInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BackToMenuButton")
private WebElement BackToMenuButton;

@SearchWith (inPage = ContactInfo.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BookAppointmentButton")
private WebElement BookAppointmentButton;

public void click_TitleLabel(Properties properties){
TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TitleLabel).click(TitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TitleLabel(){
return TitleLabel.getText();
}

public void assertText_TitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, TitleLabel.getText());
}

public boolean verifyText_TitleLabel(String expectedValue){
if(TitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TitleLabel(String attributeName, String expectedValue){
if(TitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TitleLabel(WebDriver driver, Properties properties){
if (getElement_TitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ContactInfo.PAGE, "TitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TitleLabel(driver, properties)==null) return null;
}
TitleLabel.isDisplayed();
return TitleLabel;
}

public WebElement verifyEnabled_TitleLabel(Properties properties) throws Exception {
try{
TitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TitleLabel.isEnabled()) {
throw new Exception("TitleLabel is not Enabled");
}
return TitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ContactInfo.PAGE, "TitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TitleLabel).perform();
TitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_EmailTextBox(String expectedValue, long millis) throws Exception {
EmailTextBox.clear();
if(expectedValue.trim().length()>0){
EmailTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EmailTextBox(Properties properties){
EmailTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EmailTextBox(Properties properties){
EmailTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EmailTextBox(){
return EmailTextBox.getAttribute("value");
}

public void assertText_EmailTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EmailTextBox.getText());
}

public boolean verifyText_EmailTextBox(String expectedValue){
if(EmailTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EmailTextBox(String attributeName, String expectedValue){
if(EmailTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EmailTextBox(WebDriver driver, Properties properties){
if (getElement_EmailTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ContactInfo.PAGE, "EmailTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EmailTextBox(driver, properties)==null) return null;
}
EmailTextBox.isDisplayed();
return EmailTextBox;
}

public WebElement verifyEnabled_EmailTextBox(Properties properties) throws Exception {
try{
EmailTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EmailTextBox.isEnabled()) {
throw new Exception("EmailTextBox is not Enabled");
}
return EmailTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EmailTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ContactInfo.PAGE, "EmailTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EmailTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EmailTextBox).perform();
EmailTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ConfirmEmailTextBox(String expectedValue, long millis) throws Exception {
ConfirmEmailTextBox.clear();
if(expectedValue.trim().length()>0){
ConfirmEmailTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ConfirmEmailTextBox(Properties properties){
ConfirmEmailTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmEmailTextBox(Properties properties){
ConfirmEmailTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ConfirmEmailTextBox(){
return ConfirmEmailTextBox.getAttribute("value");
}

public void assertText_ConfirmEmailTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ConfirmEmailTextBox.getText());
}

public boolean verifyText_ConfirmEmailTextBox(String expectedValue){
if(ConfirmEmailTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ConfirmEmailTextBox(String attributeName, String expectedValue){
if(ConfirmEmailTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConfirmEmailTextBox(WebDriver driver, Properties properties){
if (getElement_ConfirmEmailTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ContactInfo.PAGE, "ConfirmEmailTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ConfirmEmailTextBox(driver, properties)==null) return null;
}
ConfirmEmailTextBox.isDisplayed();
return ConfirmEmailTextBox;
}

public WebElement verifyEnabled_ConfirmEmailTextBox(Properties properties) throws Exception {
try{
ConfirmEmailTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ConfirmEmailTextBox.isEnabled()) {
throw new Exception("ConfirmEmailTextBox is not Enabled");
}
return ConfirmEmailTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConfirmEmailTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ContactInfo.PAGE, "ConfirmEmailTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ConfirmEmailTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConfirmEmailTextBox).perform();
ConfirmEmailTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_MobileTextBox(String expectedValue, long millis) throws Exception {
MobileTextBox.clear();
if(expectedValue.trim().length()>0){
MobileTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_MobileTextBox(Properties properties){
MobileTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MobileTextBox(Properties properties){
MobileTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_MobileTextBox(){
return MobileTextBox.getAttribute("value");
}

public void assertText_MobileTextBox(String expectedValue){
Assert.assertEquals(expectedValue, MobileTextBox.getText());
}

public boolean verifyText_MobileTextBox(String expectedValue){
if(MobileTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MobileTextBox(String attributeName, String expectedValue){
if(MobileTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MobileTextBox(WebDriver driver, Properties properties){
if (getElement_MobileTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ContactInfo.PAGE, "MobileTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MobileTextBox(driver, properties)==null) return null;
}
MobileTextBox.isDisplayed();
return MobileTextBox;
}

public WebElement verifyEnabled_MobileTextBox(Properties properties) throws Exception {
try{
MobileTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MobileTextBox.isEnabled()) {
throw new Exception("MobileTextBox is not Enabled");
}
return MobileTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MobileTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ContactInfo.PAGE, "MobileTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MobileTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MobileTextBox).perform();
MobileTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToMenuButton(Properties properties){
BackToMenuButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToMenuButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BackToMenuButton).click(BackToMenuButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToMenuButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BackToMenuButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_BackToMenuButton(String attributeName, String expectedValue){
if(BackToMenuButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BackToMenuButton(WebDriver driver, Properties properties){
if (getElement_BackToMenuButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ContactInfo.PAGE, "BackToMenuButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BackToMenuButton(driver, properties)==null) return null;
}
BackToMenuButton.isDisplayed();
return BackToMenuButton;
}

public WebElement verifyEnabled_BackToMenuButton(Properties properties) throws Exception {
try{
BackToMenuButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BackToMenuButton.isEnabled()) {
throw new Exception("BackToMenuButton is not Enabled");
}
return BackToMenuButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BackToMenuButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ContactInfo.PAGE, "BackToMenuButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_BookAppointmentButton(Properties properties){
BookAppointmentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BookAppointmentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BookAppointmentButton).click(BookAppointmentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BookAppointmentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BookAppointmentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_BookAppointmentButton(String attributeName, String expectedValue){
if(BookAppointmentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BookAppointmentButton(WebDriver driver, Properties properties){
if (getElement_BookAppointmentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ContactInfo.PAGE, "BookAppointmentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BookAppointmentButton(driver, properties)==null) return null;
}
BookAppointmentButton.isDisplayed();
return BookAppointmentButton;
}

public WebElement verifyEnabled_BookAppointmentButton(Properties properties) throws Exception {
try{
BookAppointmentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BookAppointmentButton.isEnabled()) {
throw new Exception("BookAppointmentButton is not Enabled");
}
return BookAppointmentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BookAppointmentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ContactInfo.PAGE, "BookAppointmentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "ContactInfo [TitleLabel]";
if (verifyPresent_TitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ContactInfo [EmailTextBox]";
if (verifyPresent_EmailTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ContactInfo [ConfirmEmailTextBox]";
if (verifyPresent_ConfirmEmailTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ContactInfo [MobileTextBox]";
if (verifyPresent_MobileTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ContactInfo [BackToMenuButton]";
if (verifyPresent_BackToMenuButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ContactInfo [BookAppointmentButton]";
if (verifyPresent_BookAppointmentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
