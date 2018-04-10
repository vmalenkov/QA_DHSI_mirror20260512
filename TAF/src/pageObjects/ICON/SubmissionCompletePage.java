package pageObjects.ICON;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;
import utility.Properties;
public class SubmissionCompletePage extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//confirmation-message/div/div[2]/p[1]")
private WebElement ReferenceNumberLabel;

@FindBy(how=How.XPATH, using=".//*[@id='completion-save-pdf-button']")
private WebElement DownloadPrintableFileButton;

@FindBy(how=How.XPATH, using=".//*[@id='completion-survey-link']")
private WebElement TakeQuickSurveyButton;

@FindBy(how=How.XPATH, using=".//button[./div='Return Home']")
private WebElement ReturnHomeButton;

@FindBy(how=How.XPATH, using=".//span [@class='icon-modal-close-button pull-right']")
private WebElement ModalPersonalHealthInformationCloseButton;

@FindBy(how=How.XPATH, using=".//*[@id='completion-home']")
private WebElement CompletionHomeButton;

@FindBy(how=How.XPATH, using=".//anon-self-submission/.//*[@id='home-anon-submit']")
private WebElement AnonSubmitButton;

public void click_ReferenceNumberLabel(){
ReferenceNumberLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReferenceNumberLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReferenceNumberLabel).click(ReferenceNumberLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReferenceNumberLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReferenceNumberLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ReferenceNumberLabel(){
try{
ReferenceNumberLabel.isDisplayed();
return ReferenceNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReferenceNumberLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReferenceNumberLabel).perform();
ReferenceNumberLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DownloadPrintableFileButton(){
DownloadPrintableFileButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DownloadPrintableFileButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DownloadPrintableFileButton).click(DownloadPrintableFileButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DownloadPrintableFileButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DownloadPrintableFileButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DownloadPrintableFileButton(String attributeName, String expectedValue){
if(DownloadPrintableFileButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DownloadPrintableFileButton(){
try{
DownloadPrintableFileButton.isDisplayed();
return DownloadPrintableFileButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_TakeQuickSurveyButton(){
TakeQuickSurveyButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_TakeQuickSurveyButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(TakeQuickSurveyButton).click(TakeQuickSurveyButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_TakeQuickSurveyButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", TakeQuickSurveyButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_TakeQuickSurveyButton(String attributeName, String expectedValue){
if(TakeQuickSurveyButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TakeQuickSurveyButton(){
try{
TakeQuickSurveyButton.isDisplayed();
return TakeQuickSurveyButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReturnHomeButton(){
ReturnHomeButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnHomeButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnHomeButton).click(ReturnHomeButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnHomeButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnHomeButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReturnHomeButton(String attributeName, String expectedValue){
if(ReturnHomeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnHomeButton(){
try{
ReturnHomeButton.isDisplayed();
return ReturnHomeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ModalPersonalHealthInformationCloseButton(){
ModalPersonalHealthInformationCloseButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ModalPersonalHealthInformationCloseButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ModalPersonalHealthInformationCloseButton).click(ModalPersonalHealthInformationCloseButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ModalPersonalHealthInformationCloseButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ModalPersonalHealthInformationCloseButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ModalPersonalHealthInformationCloseButton(String attributeName, String expectedValue){
if(ModalPersonalHealthInformationCloseButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ModalPersonalHealthInformationCloseButton(){
try{
ModalPersonalHealthInformationCloseButton.isDisplayed();
return ModalPersonalHealthInformationCloseButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CompletionHomeButton(){
CompletionHomeButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompletionHomeButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CompletionHomeButton).click(CompletionHomeButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompletionHomeButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CompletionHomeButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CompletionHomeButton(String attributeName, String expectedValue){
if(CompletionHomeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CompletionHomeButton(){
try{
CompletionHomeButton.isDisplayed();
return CompletionHomeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AnonSubmitButton(){
AnonSubmitButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AnonSubmitButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AnonSubmitButton).click(AnonSubmitButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AnonSubmitButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AnonSubmitButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AnonSubmitButton(String attributeName, String expectedValue){
if(AnonSubmitButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AnonSubmitButton(){
try{
AnonSubmitButton.isDisplayed();
return AnonSubmitButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
