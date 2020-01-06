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

public class PHIXFileUploadPage extends  pageObjects.BasePage {

public static final String PAGE = "PHIX.PHIXFileUploadPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_extentions.json";

@SearchWith (inPage = PHIXFileUploadPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BrowseButton")
private WebElement BrowseButton;

@SearchWith (inPage = PHIXFileUploadPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FileSelectedLabel")
private WebElement FileSelectedLabel;

@SearchWith (inPage = PHIXFileUploadPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PasswordTextBox")
private WebElement PasswordTextBox;

@SearchWith (inPage = PHIXFileUploadPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SourceTypeDropDown")
private WebElement SourceTypeDropDown;

@SearchWith (inPage = PHIXFileUploadPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UploadButton")
private WebElement UploadButton;

@SearchWith (inPage = PHIXFileUploadPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DownloadButton")
private WebElement DownloadButton;

@SearchWith (inPage = PHIXFileUploadPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UploadResultsLabel")
private WebElement UploadResultsLabel;
private String defaultvalue_UploadResultsLabel = "has been successfully uploaded";
public String defaultvalue_UploadResultsLabel (){
return defaultvalue_UploadResultsLabel;
}


public void click_BrowseButton(Properties properties){
BrowseButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BrowseButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BrowseButton).click(BrowseButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BrowseButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BrowseButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_BrowseButton(String attributeName, String expectedValue){
if(BrowseButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BrowseButton(WebDriver driver, Properties properties){
if (getElement_BrowseButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PHIXFileUploadPage.PAGE, "BrowseButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BrowseButton(driver, properties)==null) return null;
}
BrowseButton.isDisplayed();
return BrowseButton;
}

public WebElement verifyEnabled_BrowseButton(Properties properties) throws Exception {
try{
BrowseButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BrowseButton.isEnabled()) {
throw new Exception("BrowseButton is not Enabled");
}
return BrowseButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BrowseButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PHIXFileUploadPage.PAGE, "BrowseButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_FileSelectedLabel(Properties properties){
FileSelectedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FileSelectedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FileSelectedLabel).click(FileSelectedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FileSelectedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FileSelectedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FileSelectedLabel(){
return FileSelectedLabel.getText();
}

public void assertText_FileSelectedLabel(String expectedValue){
Assert.assertEquals(expectedValue, FileSelectedLabel.getText());
}

public boolean verifyText_FileSelectedLabel(String expectedValue){
if(FileSelectedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FileSelectedLabel(String attributeName, String expectedValue){
if(FileSelectedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FileSelectedLabel(WebDriver driver, Properties properties){
if (getElement_FileSelectedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PHIXFileUploadPage.PAGE, "FileSelectedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FileSelectedLabel(driver, properties)==null) return null;
}
FileSelectedLabel.isDisplayed();
return FileSelectedLabel;
}

public WebElement verifyEnabled_FileSelectedLabel(Properties properties) throws Exception {
try{
FileSelectedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FileSelectedLabel.isEnabled()) {
throw new Exception("FileSelectedLabel is not Enabled");
}
return FileSelectedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FileSelectedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PHIXFileUploadPage.PAGE, "FileSelectedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FileSelectedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FileSelectedLabel).perform();
FileSelectedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PasswordTextBox(String expectedValue, long millis) throws Exception {
PasswordTextBox.clear();
if(expectedValue.trim().length()>0){
PasswordTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PasswordTextBox(Properties properties){
PasswordTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PasswordTextBox(Properties properties){
PasswordTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PasswordTextBox(){
return PasswordTextBox.getAttribute("value");
}

public void assertText_PasswordTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PasswordTextBox.getText());
}

public boolean verifyText_PasswordTextBox(String expectedValue){
if(PasswordTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PasswordTextBox(String attributeName, String expectedValue){
if(PasswordTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PasswordTextBox(WebDriver driver, Properties properties){
if (getElement_PasswordTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PHIXFileUploadPage.PAGE, "PasswordTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PasswordTextBox(driver, properties)==null) return null;
}
PasswordTextBox.isDisplayed();
return PasswordTextBox;
}

public WebElement verifyEnabled_PasswordTextBox(Properties properties) throws Exception {
try{
PasswordTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PasswordTextBox.isEnabled()) {
throw new Exception("PasswordTextBox is not Enabled");
}
return PasswordTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PasswordTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PHIXFileUploadPage.PAGE, "PasswordTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PasswordTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PasswordTextBox).perform();
PasswordTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SourceTypeDropDown(String attributeName, String expectedValue){
if(SourceTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SourceTypeDropDown(WebDriver driver, Properties properties){
if (getElement_SourceTypeDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PHIXFileUploadPage.PAGE, "SourceTypeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SourceTypeDropDown(driver, properties)==null) return null;
}
SourceTypeDropDown.isDisplayed();
return SourceTypeDropDown;
}

public WebElement verifyEnabled_SourceTypeDropDown(Properties properties) throws Exception {
try{
SourceTypeDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SourceTypeDropDown.isEnabled()) {
throw new Exception("SourceTypeDropDown is not Enabled");
}
return SourceTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SourceTypeDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PHIXFileUploadPage.PAGE, "SourceTypeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SourceTypeDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (SourceTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_SourceTypeDropDown(String inputdata, Properties properties){
new Select (SourceTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_SourceTypeDropDown(){
return new Select (SourceTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_SourceTypeDropDown(){
return new Select (SourceTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_UploadButton(Properties properties){
UploadButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UploadButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UploadButton).click(UploadButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UploadButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UploadButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UploadButton(String attributeName, String expectedValue){
if(UploadButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UploadButton(WebDriver driver, Properties properties){
if (getElement_UploadButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PHIXFileUploadPage.PAGE, "UploadButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UploadButton(driver, properties)==null) return null;
}
UploadButton.isDisplayed();
return UploadButton;
}

public WebElement verifyEnabled_UploadButton(Properties properties) throws Exception {
try{
UploadButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UploadButton.isEnabled()) {
throw new Exception("UploadButton is not Enabled");
}
return UploadButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UploadButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PHIXFileUploadPage.PAGE, "UploadButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DownloadButton(Properties properties){
DownloadButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DownloadButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DownloadButton).click(DownloadButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DownloadButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DownloadButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DownloadButton(String attributeName, String expectedValue){
if(DownloadButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DownloadButton(WebDriver driver, Properties properties){
if (getElement_DownloadButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PHIXFileUploadPage.PAGE, "DownloadButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DownloadButton(driver, properties)==null) return null;
}
DownloadButton.isDisplayed();
return DownloadButton;
}

public WebElement verifyEnabled_DownloadButton(Properties properties) throws Exception {
try{
DownloadButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DownloadButton.isEnabled()) {
throw new Exception("DownloadButton is not Enabled");
}
return DownloadButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DownloadButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PHIXFileUploadPage.PAGE, "DownloadButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_UploadResultsLabel(Properties properties){
UploadResultsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UploadResultsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UploadResultsLabel).click(UploadResultsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UploadResultsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UploadResultsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_UploadResultsLabel(){
return UploadResultsLabel.getText();
}

public void assertText_UploadResultsLabel(String expectedValue){
Assert.assertEquals(expectedValue, UploadResultsLabel.getText());
}

public boolean verifyText_UploadResultsLabel(String expectedValue){
if(UploadResultsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UploadResultsLabel(String attributeName, String expectedValue){
if(UploadResultsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UploadResultsLabel(WebDriver driver, Properties properties){
if (getElement_UploadResultsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PHIXFileUploadPage.PAGE, "UploadResultsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UploadResultsLabel(driver, properties)==null) return null;
}
UploadResultsLabel.isDisplayed();
return UploadResultsLabel;
}

public WebElement verifyEnabled_UploadResultsLabel(Properties properties) throws Exception {
try{
UploadResultsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UploadResultsLabel.isEnabled()) {
throw new Exception("UploadResultsLabel is not Enabled");
}
return UploadResultsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UploadResultsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PHIXFileUploadPage.PAGE, "UploadResultsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UploadResultsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UploadResultsLabel).perform();
UploadResultsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "PHIXFileUploadPage [BrowseButton]";
if (verifyPresent_BrowseButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PHIXFileUploadPage [FileSelectedLabel]";
if (verifyPresent_FileSelectedLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PHIXFileUploadPage [PasswordTextBox]";
if (verifyPresent_PasswordTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PHIXFileUploadPage [SourceTypeDropDown]";
if (verifyPresent_SourceTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PHIXFileUploadPage [UploadButton]";
if (verifyPresent_UploadButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PHIXFileUploadPage [DownloadButton]";
if (verifyPresent_DownloadButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PHIXFileUploadPage [UploadResultsLabel]";
if (verifyPresent_UploadResultsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
