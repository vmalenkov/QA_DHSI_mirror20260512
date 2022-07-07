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

public class SubmissionCompletePage extends  pageObjects.BasePage {

public static final String PAGE = "ICON.SubmissionCompletePage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_icon.json";

@SearchWith (inPage = SubmissionCompletePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReferenceNumberLabel")
private WebElement ReferenceNumberLabel;

@SearchWith (inPage = SubmissionCompletePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DownloadPrintableFileButton")
private WebElement DownloadPrintableFileButton;

@SearchWith (inPage = SubmissionCompletePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TakeQuickSurveyButton")
private WebElement TakeQuickSurveyButton;

@SearchWith (inPage = SubmissionCompletePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnHomeButton")
private WebElement ReturnHomeButton;

@SearchWith (inPage = SubmissionCompletePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CompletionHomeButton")
private WebElement CompletionHomeButton;

@SearchWith (inPage = SubmissionCompletePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContinueGetStartedButton")
private WebElement ContinueGetStartedButton;

@SearchWith (inPage = SubmissionCompletePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PublicDeviceDownloadButton")
private WebElement PublicDeviceDownloadButton;

@SearchWith (inPage = SubmissionCompletePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PublicDeviceCancelButton")
private WebElement PublicDeviceCancelButton;

@SearchWith (inPage = SubmissionCompletePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ModalPersonalHealthInformationCloseButton")
private WebElement ModalPersonalHealthInformationCloseButton;

public void click_ReferenceNumberLabel(Properties properties){
ReferenceNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReferenceNumberLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReferenceNumberLabel).click(ReferenceNumberLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReferenceNumberLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReferenceNumberLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReferenceNumberLabel(){
return ReferenceNumberLabel.getText();
}

public void assertText_ReferenceNumberLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReferenceNumberLabel.getText());
}

public boolean verifyText_ReferenceNumberLabel(String expectedValue){
if(ReferenceNumberLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReferenceNumberLabel(String attributeName, String expectedValue){
if(ReferenceNumberLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReferenceNumberLabel(WebDriver driver, Properties properties){
if (getElement_ReferenceNumberLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmissionCompletePage.PAGE, "ReferenceNumberLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReferenceNumberLabel(driver, properties)==null) return null;
}
ReferenceNumberLabel.isDisplayed();
return ReferenceNumberLabel;
}

public WebElement verifyEnabled_ReferenceNumberLabel(Properties properties) throws Exception {
try{
ReferenceNumberLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReferenceNumberLabel.isEnabled()) {
throw new Exception("ReferenceNumberLabel is not Enabled");
}
return ReferenceNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReferenceNumberLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmissionCompletePage.PAGE, "ReferenceNumberLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReferenceNumberLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReferenceNumberLabel).perform();
ReferenceNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DownloadPrintableFileButton(Properties properties){
DownloadPrintableFileButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DownloadPrintableFileButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DownloadPrintableFileButton).click(DownloadPrintableFileButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DownloadPrintableFileButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DownloadPrintableFileButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DownloadPrintableFileButton(String attributeName, String expectedValue){
if(DownloadPrintableFileButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DownloadPrintableFileButton(WebDriver driver, Properties properties){
if (getElement_DownloadPrintableFileButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmissionCompletePage.PAGE, "DownloadPrintableFileButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DownloadPrintableFileButton(driver, properties)==null) return null;
}
DownloadPrintableFileButton.isDisplayed();
return DownloadPrintableFileButton;
}

public WebElement verifyEnabled_DownloadPrintableFileButton(Properties properties) throws Exception {
try{
DownloadPrintableFileButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DownloadPrintableFileButton.isEnabled()) {
throw new Exception("DownloadPrintableFileButton is not Enabled");
}
return DownloadPrintableFileButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DownloadPrintableFileButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmissionCompletePage.PAGE, "DownloadPrintableFileButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_TakeQuickSurveyButton(Properties properties){
TakeQuickSurveyButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TakeQuickSurveyButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TakeQuickSurveyButton).click(TakeQuickSurveyButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TakeQuickSurveyButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TakeQuickSurveyButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_TakeQuickSurveyButton(String attributeName, String expectedValue){
if(TakeQuickSurveyButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TakeQuickSurveyButton(WebDriver driver, Properties properties){
if (getElement_TakeQuickSurveyButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmissionCompletePage.PAGE, "TakeQuickSurveyButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TakeQuickSurveyButton(driver, properties)==null) return null;
}
TakeQuickSurveyButton.isDisplayed();
return TakeQuickSurveyButton;
}

public WebElement verifyEnabled_TakeQuickSurveyButton(Properties properties) throws Exception {
try{
TakeQuickSurveyButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TakeQuickSurveyButton.isEnabled()) {
throw new Exception("TakeQuickSurveyButton is not Enabled");
}
return TakeQuickSurveyButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TakeQuickSurveyButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmissionCompletePage.PAGE, "TakeQuickSurveyButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReturnHomeButton(Properties properties){
ReturnHomeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnHomeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnHomeButton).click(ReturnHomeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnHomeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnHomeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReturnHomeButton(String attributeName, String expectedValue){
if(ReturnHomeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnHomeButton(WebDriver driver, Properties properties){
if (getElement_ReturnHomeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmissionCompletePage.PAGE, "ReturnHomeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReturnHomeButton(driver, properties)==null) return null;
}
ReturnHomeButton.isDisplayed();
return ReturnHomeButton;
}

public WebElement verifyEnabled_ReturnHomeButton(Properties properties) throws Exception {
try{
ReturnHomeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReturnHomeButton.isEnabled()) {
throw new Exception("ReturnHomeButton is not Enabled");
}
return ReturnHomeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnHomeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmissionCompletePage.PAGE, "ReturnHomeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CompletionHomeButton(Properties properties){
CompletionHomeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CompletionHomeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CompletionHomeButton).click(CompletionHomeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CompletionHomeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CompletionHomeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CompletionHomeButton(String attributeName, String expectedValue){
if(CompletionHomeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CompletionHomeButton(WebDriver driver, Properties properties){
if (getElement_CompletionHomeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmissionCompletePage.PAGE, "CompletionHomeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CompletionHomeButton(driver, properties)==null) return null;
}
CompletionHomeButton.isDisplayed();
return CompletionHomeButton;
}

public WebElement verifyEnabled_CompletionHomeButton(Properties properties) throws Exception {
try{
CompletionHomeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CompletionHomeButton.isEnabled()) {
throw new Exception("CompletionHomeButton is not Enabled");
}
return CompletionHomeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CompletionHomeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmissionCompletePage.PAGE, "CompletionHomeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ContinueGetStartedButton(Properties properties){
ContinueGetStartedButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinueGetStartedButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContinueGetStartedButton).click(ContinueGetStartedButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinueGetStartedButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContinueGetStartedButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ContinueGetStartedButton(String attributeName, String expectedValue){
if(ContinueGetStartedButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContinueGetStartedButton(WebDriver driver, Properties properties){
if (getElement_ContinueGetStartedButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmissionCompletePage.PAGE, "ContinueGetStartedButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContinueGetStartedButton(driver, properties)==null) return null;
}
ContinueGetStartedButton.isDisplayed();
return ContinueGetStartedButton;
}

public WebElement verifyEnabled_ContinueGetStartedButton(Properties properties) throws Exception {
try{
ContinueGetStartedButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContinueGetStartedButton.isEnabled()) {
throw new Exception("ContinueGetStartedButton is not Enabled");
}
return ContinueGetStartedButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContinueGetStartedButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmissionCompletePage.PAGE, "ContinueGetStartedButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PublicDeviceDownloadButton(Properties properties){
PublicDeviceDownloadButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PublicDeviceDownloadButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PublicDeviceDownloadButton).click(PublicDeviceDownloadButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PublicDeviceDownloadButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PublicDeviceDownloadButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PublicDeviceDownloadButton(String attributeName, String expectedValue){
if(PublicDeviceDownloadButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PublicDeviceDownloadButton(WebDriver driver, Properties properties){
if (getElement_PublicDeviceDownloadButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmissionCompletePage.PAGE, "PublicDeviceDownloadButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PublicDeviceDownloadButton(driver, properties)==null) return null;
}
PublicDeviceDownloadButton.isDisplayed();
return PublicDeviceDownloadButton;
}

public WebElement verifyEnabled_PublicDeviceDownloadButton(Properties properties) throws Exception {
try{
PublicDeviceDownloadButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PublicDeviceDownloadButton.isEnabled()) {
throw new Exception("PublicDeviceDownloadButton is not Enabled");
}
return PublicDeviceDownloadButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PublicDeviceDownloadButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmissionCompletePage.PAGE, "PublicDeviceDownloadButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PublicDeviceCancelButton(Properties properties){
PublicDeviceCancelButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PublicDeviceCancelButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PublicDeviceCancelButton).click(PublicDeviceCancelButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PublicDeviceCancelButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PublicDeviceCancelButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PublicDeviceCancelButton(String attributeName, String expectedValue){
if(PublicDeviceCancelButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PublicDeviceCancelButton(WebDriver driver, Properties properties){
if (getElement_PublicDeviceCancelButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmissionCompletePage.PAGE, "PublicDeviceCancelButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PublicDeviceCancelButton(driver, properties)==null) return null;
}
PublicDeviceCancelButton.isDisplayed();
return PublicDeviceCancelButton;
}

public WebElement verifyEnabled_PublicDeviceCancelButton(Properties properties) throws Exception {
try{
PublicDeviceCancelButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PublicDeviceCancelButton.isEnabled()) {
throw new Exception("PublicDeviceCancelButton is not Enabled");
}
return PublicDeviceCancelButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PublicDeviceCancelButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmissionCompletePage.PAGE, "PublicDeviceCancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ModalPersonalHealthInformationCloseButton(Properties properties){
ModalPersonalHealthInformationCloseButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ModalPersonalHealthInformationCloseButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ModalPersonalHealthInformationCloseButton).click(ModalPersonalHealthInformationCloseButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ModalPersonalHealthInformationCloseButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ModalPersonalHealthInformationCloseButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ModalPersonalHealthInformationCloseButton(String attributeName, String expectedValue){
if(ModalPersonalHealthInformationCloseButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ModalPersonalHealthInformationCloseButton(WebDriver driver, Properties properties){
if (getElement_ModalPersonalHealthInformationCloseButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmissionCompletePage.PAGE, "ModalPersonalHealthInformationCloseButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ModalPersonalHealthInformationCloseButton(driver, properties)==null) return null;
}
ModalPersonalHealthInformationCloseButton.isDisplayed();
return ModalPersonalHealthInformationCloseButton;
}

public WebElement verifyEnabled_ModalPersonalHealthInformationCloseButton(Properties properties) throws Exception {
try{
ModalPersonalHealthInformationCloseButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ModalPersonalHealthInformationCloseButton.isEnabled()) {
throw new Exception("ModalPersonalHealthInformationCloseButton is not Enabled");
}
return ModalPersonalHealthInformationCloseButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ModalPersonalHealthInformationCloseButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmissionCompletePage.PAGE, "ModalPersonalHealthInformationCloseButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "SubmissionCompletePage [ReferenceNumberLabel]";
if (verifyPresent_ReferenceNumberLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmissionCompletePage [DownloadPrintableFileButton]";
if (verifyPresent_DownloadPrintableFileButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmissionCompletePage [TakeQuickSurveyButton]";
if (verifyPresent_TakeQuickSurveyButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmissionCompletePage [ReturnHomeButton]";
if (verifyPresent_ReturnHomeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmissionCompletePage [CompletionHomeButton]";
if (verifyPresent_CompletionHomeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmissionCompletePage [ContinueGetStartedButton]";
if (verifyPresent_ContinueGetStartedButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmissionCompletePage [PublicDeviceDownloadButton]";
if (verifyPresent_PublicDeviceDownloadButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmissionCompletePage [PublicDeviceCancelButton]";
if (verifyPresent_PublicDeviceCancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SubmissionCompletePage [ModalPersonalHealthInformationCloseButton]";
if (verifyPresent_ModalPersonalHealthInformationCloseButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
