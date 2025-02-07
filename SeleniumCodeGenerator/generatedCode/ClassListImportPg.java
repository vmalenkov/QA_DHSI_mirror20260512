package pageObjects.OHISS;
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

public class ClassListImportPg extends  pageObjects.BasePage {

public static final String PAGE = "OHISS.ClassListImportPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_OHISS.json";

@SearchWith (inPage = ClassListImportPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ChooseFileButton")
private WebElement ChooseFileButton;

@SearchWith (inPage = ClassListImportPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ChooseFileTextBox")
private WebElement ChooseFileTextBox;

@SearchWith (inPage = ClassListImportPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImportButton")
private WebElement ImportButton;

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
ObjectRepository.updateRepository(ClassListImportPg.PAGE, "ChooseFileButton");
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
return waitForObject(driver, properties, ClassListImportPg.PAGE, "ChooseFileButton");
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
ObjectRepository.updateRepository(ClassListImportPg.PAGE, "ChooseFileTextBox");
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
return waitForObject(driver, properties, ClassListImportPg.PAGE, "ChooseFileTextBox");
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

public void click_ImportButton(Properties properties){
ImportButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImportButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImportButton).click(ImportButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImportButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImportButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ImportButton(String attributeName, String expectedValue){
if(ImportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImportButton(WebDriver driver, Properties properties){
if (getElement_ImportButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClassListImportPg.PAGE, "ImportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImportButton(driver, properties)==null) return null;
}
ImportButton.isDisplayed();
return ImportButton;
}

public WebElement verifyEnabled_ImportButton(Properties properties) throws Exception {
try{
ImportButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImportButton.isEnabled()) {
throw new Exception("ImportButton is not Enabled");
}
return ImportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImportButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClassListImportPg.PAGE, "ImportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "ClassListImportPg [ChooseFileButton]";
if (verifyPresent_ChooseFileButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClassListImportPg [ChooseFileTextBox]";
if (verifyPresent_ChooseFileTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClassListImportPg [ImportButton]";
if (verifyPresent_ImportButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
