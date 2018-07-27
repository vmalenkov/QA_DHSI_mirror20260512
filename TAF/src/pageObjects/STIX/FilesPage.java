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
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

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

public void click_FilesButton(){
FilesButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FilesButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FilesButton).click(FilesButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FilesButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FilesButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_FilesButton(String attributeName, String expectedValue){
if(FilesButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FilesButton(){
if (getElement_FilesButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "FilesButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_FilesButton()==null) return null;
}
FilesButton.isDisplayed();
return FilesButton;
}

public WebElement verifyEnabled_FilesButton() throws Exception {
try{
FilesButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!FilesButton.isEnabled()) {
throw new Exception("FilesButton is not Enabled");
}
return FilesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FilesButton(){
try{
return waitForObject(this.PAGE, "FilesButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SchoolsButton(){
SchoolsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SchoolsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SchoolsButton).click(SchoolsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SchoolsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SchoolsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SchoolsButton(String attributeName, String expectedValue){
if(SchoolsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SchoolsButton(){
if (getElement_SchoolsButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SchoolsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SchoolsButton()==null) return null;
}
SchoolsButton.isDisplayed();
return SchoolsButton;
}

public WebElement verifyEnabled_SchoolsButton() throws Exception {
try{
SchoolsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SchoolsButton.isEnabled()) {
throw new Exception("SchoolsButton is not Enabled");
}
return SchoolsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SchoolsButton(){
try{
return waitForObject(this.PAGE, "SchoolsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_StudentsButton(){
StudentsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StudentsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StudentsButton).click(StudentsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StudentsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StudentsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_StudentsButton(String attributeName, String expectedValue){
if(StudentsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StudentsButton(){
if (getElement_StudentsButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "StudentsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_StudentsButton()==null) return null;
}
StudentsButton.isDisplayed();
return StudentsButton;
}

public WebElement verifyEnabled_StudentsButton() throws Exception {
try{
StudentsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!StudentsButton.isEnabled()) {
throw new Exception("StudentsButton is not Enabled");
}
return StudentsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StudentsButton(){
try{
return waitForObject(this.PAGE, "StudentsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_StudentDetailsButton(){
StudentDetailsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StudentDetailsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StudentDetailsButton).click(StudentDetailsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StudentDetailsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StudentDetailsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_StudentDetailsButton(String attributeName, String expectedValue){
if(StudentDetailsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StudentDetailsButton(){
if (getElement_StudentDetailsButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "StudentDetailsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_StudentDetailsButton()==null) return null;
}
StudentDetailsButton.isDisplayed();
return StudentDetailsButton;
}

public WebElement verifyEnabled_StudentDetailsButton() throws Exception {
try{
StudentDetailsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!StudentDetailsButton.isEnabled()) {
throw new Exception("StudentDetailsButton is not Enabled");
}
return StudentDetailsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StudentDetailsButton(){
try{
return waitForObject(this.PAGE, "StudentDetailsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_MessagesButton(){
MessagesButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MessagesButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MessagesButton).click(MessagesButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MessagesButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MessagesButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_MessagesButton(String attributeName, String expectedValue){
if(MessagesButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MessagesButton(){
if (getElement_MessagesButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "MessagesButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_MessagesButton()==null) return null;
}
MessagesButton.isDisplayed();
return MessagesButton;
}

public WebElement verifyEnabled_MessagesButton() throws Exception {
try{
MessagesButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!MessagesButton.isEnabled()) {
throw new Exception("MessagesButton is not Enabled");
}
return MessagesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MessagesButton(){
try{
return waitForObject(this.PAGE, "MessagesButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "FilesPage [FilesButton]";
if (verifyPresent_FilesButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "FilesPage [SchoolsButton]";
if (verifyPresent_SchoolsButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "FilesPage [StudentsButton]";
if (verifyPresent_StudentsButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "FilesPage [StudentDetailsButton]";
if (verifyPresent_StudentDetailsButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "FilesPage [MessagesButton]";
if (verifyPresent_MessagesButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
