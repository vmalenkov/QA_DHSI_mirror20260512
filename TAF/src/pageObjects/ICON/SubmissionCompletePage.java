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
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = SubmissionCompletePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReferenceNumberLabel")
private WebElement ReferenceNumberLabel;

@SearchWith (inPage = SubmissionCompletePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DownloadPrintableFileButton")
private WebElement DownloadPrintableFileButton;

@SearchWith (inPage = SubmissionCompletePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TakeQuickSurveyButton")
private WebElement TakeQuickSurveyButton;

@SearchWith (inPage = SubmissionCompletePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnHomeButton")
private WebElement ReturnHomeButton;

@SearchWith (inPage = SubmissionCompletePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ModalPersonalHealthInformationCloseButton")
private WebElement ModalPersonalHealthInformationCloseButton;

@SearchWith (inPage = SubmissionCompletePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CompletionHomeButton")
private WebElement CompletionHomeButton;

@SearchWith (inPage = SubmissionCompletePage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AnonSubmitButton")
private WebElement AnonSubmitButton;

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

public void click_AnonSubmitButton(Properties properties){
AnonSubmitButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AnonSubmitButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AnonSubmitButton).click(AnonSubmitButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AnonSubmitButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AnonSubmitButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AnonSubmitButton(String attributeName, String expectedValue){
if(AnonSubmitButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AnonSubmitButton(WebDriver driver, Properties properties){
if (getElement_AnonSubmitButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SubmissionCompletePage.PAGE, "AnonSubmitButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AnonSubmitButton(driver, properties)==null) return null;
}
AnonSubmitButton.isDisplayed();
return AnonSubmitButton;
}

public WebElement verifyEnabled_AnonSubmitButton(Properties properties) throws Exception {
try{
AnonSubmitButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AnonSubmitButton.isEnabled()) {
throw new Exception("AnonSubmitButton is not Enabled");
}
return AnonSubmitButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AnonSubmitButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SubmissionCompletePage.PAGE, "AnonSubmitButton");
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
action = "SubmissionCompletePage [ModalPersonalHealthInformationCloseButton]";
if (verifyPresent_ModalPersonalHealthInformationCloseButton(driver, properties) == null) {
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
action = "SubmissionCompletePage [AnonSubmitButton]";
if (verifyPresent_AnonSubmitButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
