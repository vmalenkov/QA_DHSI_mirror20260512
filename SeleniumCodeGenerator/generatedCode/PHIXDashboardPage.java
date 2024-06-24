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

public class PHIXDashboardPage extends  pageObjects.BasePage {

public static final String PAGE = "PHIX.PHIXDashboardPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_extentions.json";

@SearchWith (inPage = PHIXDashboardPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HeaderTitleLabel")
private WebElement HeaderTitleLabel;
private String defaultvalue_HeaderTitleLabel = "Public Health Information Exchange";
public String defaultvalue_HeaderTitleLabel (){
return defaultvalue_HeaderTitleLabel;
}


@SearchWith (inPage = PHIXDashboardPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FileUploadButton")
private WebElement FileUploadButton;

@SearchWith (inPage = PHIXDashboardPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GridFilterSourceTextBox")
private WebElement GridFilterSourceTextBox;

@SearchWith (inPage = PHIXDashboardPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientGridWebElement")
private WebElement ClientGridWebElement;

@SearchWith (inPage = PHIXDashboardPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientGridHeadersWebElement")
private WebElement ClientGridHeadersWebElement;

public void click_HeaderTitleLabel(Properties properties){
HeaderTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HeaderTitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HeaderTitleLabel).click(HeaderTitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HeaderTitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HeaderTitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HeaderTitleLabel(){
return HeaderTitleLabel.getText();
}

public void assertText_HeaderTitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, HeaderTitleLabel.getText());
}

public boolean verifyText_HeaderTitleLabel(String expectedValue){
if(HeaderTitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HeaderTitleLabel(String attributeName, String expectedValue){
if(HeaderTitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HeaderTitleLabel(WebDriver driver, Properties properties){
if (getElement_HeaderTitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PHIXDashboardPage.PAGE, "HeaderTitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HeaderTitleLabel(driver, properties)==null) return null;
}
HeaderTitleLabel.isDisplayed();
return HeaderTitleLabel;
}

public WebElement verifyEnabled_HeaderTitleLabel(Properties properties) throws Exception {
try{
HeaderTitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HeaderTitleLabel.isEnabled()) {
throw new Exception("HeaderTitleLabel is not Enabled");
}
return HeaderTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HeaderTitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PHIXDashboardPage.PAGE, "HeaderTitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HeaderTitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HeaderTitleLabel).perform();
HeaderTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FileUploadButton(Properties properties){
FileUploadButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FileUploadButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FileUploadButton).click(FileUploadButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FileUploadButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FileUploadButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_FileUploadButton(String attributeName, String expectedValue){
if(FileUploadButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FileUploadButton(WebDriver driver, Properties properties){
if (getElement_FileUploadButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PHIXDashboardPage.PAGE, "FileUploadButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FileUploadButton(driver, properties)==null) return null;
}
FileUploadButton.isDisplayed();
return FileUploadButton;
}

public WebElement verifyEnabled_FileUploadButton(Properties properties) throws Exception {
try{
FileUploadButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FileUploadButton.isEnabled()) {
throw new Exception("FileUploadButton is not Enabled");
}
return FileUploadButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FileUploadButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PHIXDashboardPage.PAGE, "FileUploadButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_GridFilterSourceTextBox(String expectedValue, long millis) throws Exception {
GridFilterSourceTextBox.clear();
if(expectedValue.trim().length()>0){
GridFilterSourceTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_GridFilterSourceTextBox(Properties properties){
GridFilterSourceTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GridFilterSourceTextBox(Properties properties){
GridFilterSourceTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_GridFilterSourceTextBox(){
return GridFilterSourceTextBox.getAttribute("value");
}

public void assertText_GridFilterSourceTextBox(String expectedValue){
Assert.assertEquals(expectedValue, GridFilterSourceTextBox.getText());
}

public boolean verifyText_GridFilterSourceTextBox(String expectedValue){
if(GridFilterSourceTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_GridFilterSourceTextBox(String attributeName, String expectedValue){
if(GridFilterSourceTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GridFilterSourceTextBox(WebDriver driver, Properties properties){
if (getElement_GridFilterSourceTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PHIXDashboardPage.PAGE, "GridFilterSourceTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GridFilterSourceTextBox(driver, properties)==null) return null;
}
GridFilterSourceTextBox.isDisplayed();
return GridFilterSourceTextBox;
}

public WebElement verifyEnabled_GridFilterSourceTextBox(Properties properties) throws Exception {
try{
GridFilterSourceTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GridFilterSourceTextBox.isEnabled()) {
throw new Exception("GridFilterSourceTextBox is not Enabled");
}
return GridFilterSourceTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GridFilterSourceTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PHIXDashboardPage.PAGE, "GridFilterSourceTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_GridFilterSourceTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GridFilterSourceTextBox).perform();
GridFilterSourceTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientGridWebElement(Properties properties){
ClientGridWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientGridWebElement(){
return ClientGridWebElement.getText();
}

public void assertText_ClientGridWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ClientGridWebElement.getText());
}

public boolean verifyText_ClientGridWebElement(String expectedValue){
if(ClientGridWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientGridWebElement(String attributeName, String expectedValue){
if(ClientGridWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientGridWebElement(WebDriver driver, Properties properties){
if (getElement_ClientGridWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PHIXDashboardPage.PAGE, "ClientGridWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientGridWebElement(driver, properties)==null) return null;
}
ClientGridWebElement.isDisplayed();
return ClientGridWebElement;
}

public WebElement verifyEnabled_ClientGridWebElement(Properties properties) throws Exception {
try{
ClientGridWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientGridWebElement.isEnabled()) {
throw new Exception("ClientGridWebElement is not Enabled");
}
return ClientGridWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientGridWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PHIXDashboardPage.PAGE, "ClientGridWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ClientGridHeadersWebElement(Properties properties){
ClientGridHeadersWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientGridHeadersWebElement(){
return ClientGridHeadersWebElement.getText();
}

public void assertText_ClientGridHeadersWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ClientGridHeadersWebElement.getText());
}

public boolean verifyText_ClientGridHeadersWebElement(String expectedValue){
if(ClientGridHeadersWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientGridHeadersWebElement(String attributeName, String expectedValue){
if(ClientGridHeadersWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientGridHeadersWebElement(WebDriver driver, Properties properties){
if (getElement_ClientGridHeadersWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PHIXDashboardPage.PAGE, "ClientGridHeadersWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientGridHeadersWebElement(driver, properties)==null) return null;
}
ClientGridHeadersWebElement.isDisplayed();
return ClientGridHeadersWebElement;
}

public WebElement verifyEnabled_ClientGridHeadersWebElement(Properties properties) throws Exception {
try{
ClientGridHeadersWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientGridHeadersWebElement.isEnabled()) {
throw new Exception("ClientGridHeadersWebElement is not Enabled");
}
return ClientGridHeadersWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientGridHeadersWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PHIXDashboardPage.PAGE, "ClientGridHeadersWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "PHIXDashboardPage [HeaderTitleLabel]";
if (verifyPresent_HeaderTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PHIXDashboardPage [FileUploadButton]";
if (verifyPresent_FileUploadButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PHIXDashboardPage [GridFilterSourceTextBox]";
if (verifyPresent_GridFilterSourceTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PHIXDashboardPage [ClientGridWebElement]";
if (verifyPresent_ClientGridWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PHIXDashboardPage [ClientGridHeadersWebElement]";
if (verifyPresent_ClientGridHeadersWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
