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

public class SubmitterPage extends  pageObjects.BasePage {

public static final String PAGE = "ICON.SubmitterPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_icon.json";

@SearchWith (inPage = SubmitterPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstNameTextBox")
private WebElement FirstNameTextBox;

@SearchWith (inPage = SubmitterPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastNameTextBox")
private WebElement LastNameTextBox;

@SearchWith (inPage = SubmitterPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PhoneNumTextBox")
private WebElement PhoneNumTextBox;

@SearchWith (inPage = SubmitterPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PhoneExtTextBox")
private WebElement PhoneExtTextBox;

@SearchWith (inPage = SubmitterPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EmailTextBox")
private WebElement EmailTextBox;

@SearchWith (inPage = SubmitterPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ConfirmEmailTextBox")
private WebElement ConfirmEmailTextBox;

@SearchWith (inPage = SubmitterPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BackToPatientButton")
private WebElement BackToPatientButton;

@SearchWith (inPage = SubmitterPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveAndProceedToReviewButton")
private WebElement SaveAndProceedToReviewButton;

@SearchWith (inPage = SubmitterPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BackToDocumentsButton")
private WebElement BackToDocumentsButton;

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
ObjectRepository.updateRepository(SubmitterPage.PAGE, "FirstNameTextBox");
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
return waitForObject(driver, properties, SubmitterPage.PAGE, "FirstNameTextBox");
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
ObjectRepository.updateRepository(SubmitterPage.PAGE, "LastNameTextBox");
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
return waitForObject(driver, properties, SubmitterPage.PAGE, "LastNameTextBox");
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

public void fill_PhoneNumTextBox(String expectedValue, long millis) throws Exception {
PhoneNumTextBox.clear();
if(expectedValue.trim().length()>0){
PhoneNumTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PhoneNumTextBox(Properties properties){
PhoneNumTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PhoneNumTextBox(Properties properties){
PhoneNumTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PhoneNumTextBox(){
return PhoneNumTextBox.getAttribute("value");
}

public void assertText_PhoneNumTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PhoneNumTextBox.getText());
}

public boolean verifyText_PhoneNumTextBox(String expectedValue){
if(PhoneNumTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PhoneNumTextBox(String attributeName, String expectedValue){
if(PhoneNumTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PhoneNumTextBox(WebDriver driver, Properties properties){
if (getElement_PhoneNumTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitterPage.PAGE, "PhoneNumTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PhoneNumTextBox(driver, properties)==null) return null;
}
PhoneNumTextBox.isDisplayed();
return PhoneNumTextBox;
}

public WebElement verifyEnabled_PhoneNumTextBox(Properties properties) throws Exception {
try{
PhoneNumTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PhoneNumTextBox.isEnabled()) {
throw new Exception("PhoneNumTextBox is not Enabled");
}
return PhoneNumTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PhoneNumTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitterPage.PAGE, "PhoneNumTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PhoneNumTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PhoneNumTextBox).perform();
PhoneNumTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PhoneExtTextBox(String expectedValue, long millis) throws Exception {
PhoneExtTextBox.clear();
if(expectedValue.trim().length()>0){
PhoneExtTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PhoneExtTextBox(Properties properties){
PhoneExtTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PhoneExtTextBox(Properties properties){
PhoneExtTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PhoneExtTextBox(){
return PhoneExtTextBox.getAttribute("value");
}

public void assertText_PhoneExtTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PhoneExtTextBox.getText());
}

public boolean verifyText_PhoneExtTextBox(String expectedValue){
if(PhoneExtTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PhoneExtTextBox(String attributeName, String expectedValue){
if(PhoneExtTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PhoneExtTextBox(WebDriver driver, Properties properties){
if (getElement_PhoneExtTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitterPage.PAGE, "PhoneExtTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PhoneExtTextBox(driver, properties)==null) return null;
}
PhoneExtTextBox.isDisplayed();
return PhoneExtTextBox;
}

public WebElement verifyEnabled_PhoneExtTextBox(Properties properties) throws Exception {
try{
PhoneExtTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PhoneExtTextBox.isEnabled()) {
throw new Exception("PhoneExtTextBox is not Enabled");
}
return PhoneExtTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PhoneExtTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitterPage.PAGE, "PhoneExtTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PhoneExtTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PhoneExtTextBox).perform();
PhoneExtTextBox.click();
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
ObjectRepository.updateRepository(SubmitterPage.PAGE, "EmailTextBox");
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
return waitForObject(driver, properties, SubmitterPage.PAGE, "EmailTextBox");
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
ObjectRepository.updateRepository(SubmitterPage.PAGE, "ConfirmEmailTextBox");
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
return waitForObject(driver, properties, SubmitterPage.PAGE, "ConfirmEmailTextBox");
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

public void click_BackToPatientButton(Properties properties){
BackToPatientButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToPatientButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BackToPatientButton).click(BackToPatientButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToPatientButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BackToPatientButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_BackToPatientButton(String attributeName, String expectedValue){
if(BackToPatientButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BackToPatientButton(WebDriver driver, Properties properties){
if (getElement_BackToPatientButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitterPage.PAGE, "BackToPatientButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BackToPatientButton(driver, properties)==null) return null;
}
BackToPatientButton.isDisplayed();
return BackToPatientButton;
}

public WebElement verifyEnabled_BackToPatientButton(Properties properties) throws Exception {
try{
BackToPatientButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BackToPatientButton.isEnabled()) {
throw new Exception("BackToPatientButton is not Enabled");
}
return BackToPatientButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BackToPatientButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitterPage.PAGE, "BackToPatientButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveAndProceedToReviewButton(Properties properties){
SaveAndProceedToReviewButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToReviewButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveAndProceedToReviewButton).click(SaveAndProceedToReviewButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToReviewButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveAndProceedToReviewButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveAndProceedToReviewButton(String attributeName, String expectedValue){
if(SaveAndProceedToReviewButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveAndProceedToReviewButton(WebDriver driver, Properties properties){
if (getElement_SaveAndProceedToReviewButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitterPage.PAGE, "SaveAndProceedToReviewButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveAndProceedToReviewButton(driver, properties)==null) return null;
}
SaveAndProceedToReviewButton.isDisplayed();
return SaveAndProceedToReviewButton;
}

public WebElement verifyEnabled_SaveAndProceedToReviewButton(Properties properties) throws Exception {
try{
SaveAndProceedToReviewButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveAndProceedToReviewButton.isEnabled()) {
throw new Exception("SaveAndProceedToReviewButton is not Enabled");
}
return SaveAndProceedToReviewButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveAndProceedToReviewButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitterPage.PAGE, "SaveAndProceedToReviewButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_BackToDocumentsButton(Properties properties){
BackToDocumentsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToDocumentsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BackToDocumentsButton).click(BackToDocumentsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToDocumentsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BackToDocumentsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_BackToDocumentsButton(String attributeName, String expectedValue){
if(BackToDocumentsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BackToDocumentsButton(WebDriver driver, Properties properties){
if (getElement_BackToDocumentsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmitterPage.PAGE, "BackToDocumentsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BackToDocumentsButton(driver, properties)==null) return null;
}
BackToDocumentsButton.isDisplayed();
return BackToDocumentsButton;
}

public WebElement verifyEnabled_BackToDocumentsButton(Properties properties) throws Exception {
try{
BackToDocumentsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BackToDocumentsButton.isEnabled()) {
throw new Exception("BackToDocumentsButton is not Enabled");
}
return BackToDocumentsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BackToDocumentsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmitterPage.PAGE, "BackToDocumentsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "SubmitterPage [FirstNameTextBox]";
if (verifyPresent_FirstNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitterPage [LastNameTextBox]";
if (verifyPresent_LastNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitterPage [PhoneNumTextBox]";
if (verifyPresent_PhoneNumTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitterPage [PhoneExtTextBox]";
if (verifyPresent_PhoneExtTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitterPage [EmailTextBox]";
if (verifyPresent_EmailTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitterPage [ConfirmEmailTextBox]";
if (verifyPresent_ConfirmEmailTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitterPage [BackToPatientButton]";
if (verifyPresent_BackToPatientButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitterPage [SaveAndProceedToReviewButton]";
if (verifyPresent_SaveAndProceedToReviewButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmitterPage [BackToDocumentsButton]";
if (verifyPresent_BackToDocumentsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
