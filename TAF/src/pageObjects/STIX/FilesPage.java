package pageObjects.STIX;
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

public class FilesPage extends  pageObjects.BasePage {

public static final String PAGE = "STIX.FilesPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_extentions.json";

@SearchWith (inPage = FilesPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FilesButton")
private WebElement FilesButton;

@SearchWith (inPage = FilesPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SchoolsButton")
private WebElement SchoolsButton;

@SearchWith (inPage = FilesPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StudentsButton")
private WebElement StudentsButton;

@SearchWith (inPage = FilesPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StudentDetailsButton")
private WebElement StudentDetailsButton;

@SearchWith (inPage = FilesPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MessagesButton")
private WebElement MessagesButton;

public void click_FilesButton(Properties properties){
FilesButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FilesButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FilesButton).click(FilesButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FilesButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FilesButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_FilesButton(String attributeName, String expectedValue){
if(FilesButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FilesButton(WebDriver driver, Properties properties){
if (getElement_FilesButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(FilesPage.PAGE, "FilesButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FilesButton(driver, properties)==null) return null;
}
FilesButton.isDisplayed();
return FilesButton;
}

public WebElement verifyEnabled_FilesButton(Properties properties) throws Exception {
try{
FilesButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FilesButton.isEnabled()) {
throw new Exception("FilesButton is not Enabled");
}
return FilesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FilesButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, FilesPage.PAGE, "FilesButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SchoolsButton(Properties properties){
SchoolsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SchoolsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SchoolsButton).click(SchoolsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SchoolsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SchoolsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SchoolsButton(String attributeName, String expectedValue){
if(SchoolsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SchoolsButton(WebDriver driver, Properties properties){
if (getElement_SchoolsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(FilesPage.PAGE, "SchoolsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SchoolsButton(driver, properties)==null) return null;
}
SchoolsButton.isDisplayed();
return SchoolsButton;
}

public WebElement verifyEnabled_SchoolsButton(Properties properties) throws Exception {
try{
SchoolsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SchoolsButton.isEnabled()) {
throw new Exception("SchoolsButton is not Enabled");
}
return SchoolsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SchoolsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, FilesPage.PAGE, "SchoolsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_StudentsButton(Properties properties){
StudentsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StudentsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StudentsButton).click(StudentsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StudentsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StudentsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_StudentsButton(String attributeName, String expectedValue){
if(StudentsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StudentsButton(WebDriver driver, Properties properties){
if (getElement_StudentsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(FilesPage.PAGE, "StudentsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StudentsButton(driver, properties)==null) return null;
}
StudentsButton.isDisplayed();
return StudentsButton;
}

public WebElement verifyEnabled_StudentsButton(Properties properties) throws Exception {
try{
StudentsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StudentsButton.isEnabled()) {
throw new Exception("StudentsButton is not Enabled");
}
return StudentsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StudentsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, FilesPage.PAGE, "StudentsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_StudentDetailsButton(Properties properties){
StudentDetailsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StudentDetailsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StudentDetailsButton).click(StudentDetailsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StudentDetailsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StudentDetailsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_StudentDetailsButton(String attributeName, String expectedValue){
if(StudentDetailsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StudentDetailsButton(WebDriver driver, Properties properties){
if (getElement_StudentDetailsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(FilesPage.PAGE, "StudentDetailsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StudentDetailsButton(driver, properties)==null) return null;
}
StudentDetailsButton.isDisplayed();
return StudentDetailsButton;
}

public WebElement verifyEnabled_StudentDetailsButton(Properties properties) throws Exception {
try{
StudentDetailsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StudentDetailsButton.isEnabled()) {
throw new Exception("StudentDetailsButton is not Enabled");
}
return StudentDetailsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StudentDetailsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, FilesPage.PAGE, "StudentDetailsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_MessagesButton(Properties properties){
MessagesButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MessagesButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MessagesButton).click(MessagesButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MessagesButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MessagesButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_MessagesButton(String attributeName, String expectedValue){
if(MessagesButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MessagesButton(WebDriver driver, Properties properties){
if (getElement_MessagesButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(FilesPage.PAGE, "MessagesButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MessagesButton(driver, properties)==null) return null;
}
MessagesButton.isDisplayed();
return MessagesButton;
}

public WebElement verifyEnabled_MessagesButton(Properties properties) throws Exception {
try{
MessagesButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MessagesButton.isEnabled()) {
throw new Exception("MessagesButton is not Enabled");
}
return MessagesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MessagesButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, FilesPage.PAGE, "MessagesButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "FilesPage [FilesButton]";
if (verifyPresent_FilesButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "FilesPage [SchoolsButton]";
if (verifyPresent_SchoolsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "FilesPage [StudentsButton]";
if (verifyPresent_StudentsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "FilesPage [StudentDetailsButton]";
if (verifyPresent_StudentDetailsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "FilesPage [MessagesButton]";
if (verifyPresent_MessagesButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
