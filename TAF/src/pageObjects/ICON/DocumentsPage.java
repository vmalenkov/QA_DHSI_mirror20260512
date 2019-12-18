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

public class DocumentsPage extends  pageObjects.BasePage {

public static final String PAGE = "ICON.DocumentsPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_icon.json";

@SearchWith (inPage = DocumentsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ChooseFileButton")
private WebElement ChooseFileButton;

@SearchWith (inPage = DocumentsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UploadedFilesTableWebElement")
private WebElement UploadedFilesTableWebElement;

@SearchWith (inPage = DocumentsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BackToImmunizationsButton")
private WebElement BackToImmunizationsButton;

@SearchWith (inPage = DocumentsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveAndProceedToPatientButton")
private WebElement SaveAndProceedToPatientButton;

@SearchWith (inPage = DocumentsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ChooseFileTextBox")
private WebElement ChooseFileTextBox;

public void click_ChooseFileButton(Properties properties){
ChooseFileButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChooseFileButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ChooseFileButton).click(ChooseFileButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChooseFileButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ChooseFileButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ChooseFileButton(String attributeName, String expectedValue){
if(ChooseFileButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ChooseFileButton(WebDriver driver, Properties properties){
if (getElement_ChooseFileButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(DocumentsPage.PAGE, "ChooseFileButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ChooseFileButton(driver, properties)==null) return null;
}
ChooseFileButton.isDisplayed();
return ChooseFileButton;
}

public WebElement verifyEnabled_ChooseFileButton(Properties properties) throws Exception {
try{
ChooseFileButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ChooseFileButton.isEnabled()) {
throw new Exception("ChooseFileButton is not Enabled");
}
return ChooseFileButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ChooseFileButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, DocumentsPage.PAGE, "ChooseFileButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_UploadedFilesTableWebElement(Properties properties){
UploadedFilesTableWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_UploadedFilesTableWebElement(){
return UploadedFilesTableWebElement.getText();
}

public void assertText_UploadedFilesTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, UploadedFilesTableWebElement.getText());
}

public boolean verifyText_UploadedFilesTableWebElement(String expectedValue){
if(UploadedFilesTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UploadedFilesTableWebElement(String attributeName, String expectedValue){
if(UploadedFilesTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UploadedFilesTableWebElement(WebDriver driver, Properties properties){
if (getElement_UploadedFilesTableWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(DocumentsPage.PAGE, "UploadedFilesTableWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UploadedFilesTableWebElement(driver, properties)==null) return null;
}
UploadedFilesTableWebElement.isDisplayed();
return UploadedFilesTableWebElement;
}

public WebElement verifyEnabled_UploadedFilesTableWebElement(Properties properties) throws Exception {
try{
UploadedFilesTableWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UploadedFilesTableWebElement.isEnabled()) {
throw new Exception("UploadedFilesTableWebElement is not Enabled");
}
return UploadedFilesTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UploadedFilesTableWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, DocumentsPage.PAGE, "UploadedFilesTableWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_BackToImmunizationsButton(Properties properties){
BackToImmunizationsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToImmunizationsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BackToImmunizationsButton).click(BackToImmunizationsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToImmunizationsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BackToImmunizationsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_BackToImmunizationsButton(String attributeName, String expectedValue){
if(BackToImmunizationsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BackToImmunizationsButton(WebDriver driver, Properties properties){
if (getElement_BackToImmunizationsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(DocumentsPage.PAGE, "BackToImmunizationsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BackToImmunizationsButton(driver, properties)==null) return null;
}
BackToImmunizationsButton.isDisplayed();
return BackToImmunizationsButton;
}

public WebElement verifyEnabled_BackToImmunizationsButton(Properties properties) throws Exception {
try{
BackToImmunizationsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BackToImmunizationsButton.isEnabled()) {
throw new Exception("BackToImmunizationsButton is not Enabled");
}
return BackToImmunizationsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BackToImmunizationsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, DocumentsPage.PAGE, "BackToImmunizationsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveAndProceedToPatientButton(Properties properties){
SaveAndProceedToPatientButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToPatientButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveAndProceedToPatientButton).click(SaveAndProceedToPatientButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToPatientButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveAndProceedToPatientButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveAndProceedToPatientButton(String attributeName, String expectedValue){
if(SaveAndProceedToPatientButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveAndProceedToPatientButton(WebDriver driver, Properties properties){
if (getElement_SaveAndProceedToPatientButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(DocumentsPage.PAGE, "SaveAndProceedToPatientButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveAndProceedToPatientButton(driver, properties)==null) return null;
}
SaveAndProceedToPatientButton.isDisplayed();
return SaveAndProceedToPatientButton;
}

public WebElement verifyEnabled_SaveAndProceedToPatientButton(Properties properties) throws Exception {
try{
SaveAndProceedToPatientButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveAndProceedToPatientButton.isEnabled()) {
throw new Exception("SaveAndProceedToPatientButton is not Enabled");
}
return SaveAndProceedToPatientButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveAndProceedToPatientButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, DocumentsPage.PAGE, "SaveAndProceedToPatientButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_ChooseFileTextBox(String expectedValue, long millis) throws Exception {
ChooseFileTextBox.clear();
if(expectedValue.trim().length()>0){
ChooseFileTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ChooseFileTextBox(Properties properties){
ChooseFileTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChooseFileTextBox(Properties properties){
ChooseFileTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ChooseFileTextBox(){
return ChooseFileTextBox.getAttribute("value");
}

public void assertText_ChooseFileTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ChooseFileTextBox.getText());
}

public boolean verifyText_ChooseFileTextBox(String expectedValue){
if(ChooseFileTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ChooseFileTextBox(String attributeName, String expectedValue){
if(ChooseFileTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ChooseFileTextBox(WebDriver driver, Properties properties){
if (getElement_ChooseFileTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(DocumentsPage.PAGE, "ChooseFileTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ChooseFileTextBox(driver, properties)==null) return null;
}
ChooseFileTextBox.isDisplayed();
return ChooseFileTextBox;
}

public WebElement verifyEnabled_ChooseFileTextBox(Properties properties) throws Exception {
try{
ChooseFileTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ChooseFileTextBox.isEnabled()) {
throw new Exception("ChooseFileTextBox is not Enabled");
}
return ChooseFileTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ChooseFileTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, DocumentsPage.PAGE, "ChooseFileTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ChooseFileTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ChooseFileTextBox).perform();
ChooseFileTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "DocumentsPage [ChooseFileButton]";
if (verifyPresent_ChooseFileButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "DocumentsPage [UploadedFilesTableWebElement]";
if (verifyPresent_UploadedFilesTableWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "DocumentsPage [BackToImmunizationsButton]";
if (verifyPresent_BackToImmunizationsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "DocumentsPage [SaveAndProceedToPatientButton]";
if (verifyPresent_SaveAndProceedToPatientButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "DocumentsPage [ChooseFileTextBox]";
if (verifyPresent_ChooseFileTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
