package pageObjects.OneId;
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

public class SecurityQuestionsPg extends  pageObjects.BasePage {

public static final String PAGE = "OneId.SecurityQuestionsPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_OneId.json";

@SearchWith (inPage = SecurityQuestionsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "QuestionLabel")
private WebElement QuestionLabel;

@SearchWith (inPage = SecurityQuestionsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AnswerTextBox")
private WebElement AnswerTextBox;

@SearchWith (inPage = SecurityQuestionsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContinueButton")
private WebElement ContinueButton;

public void click_QuestionLabel(Properties properties){
QuestionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QuestionLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(QuestionLabel).click(QuestionLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QuestionLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", QuestionLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_QuestionLabel(){
return QuestionLabel.getText();
}

public void assertText_QuestionLabel(String expectedValue){
Assert.assertEquals(expectedValue, QuestionLabel.getText());
}

public boolean verifyText_QuestionLabel(String expectedValue){
if(QuestionLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_QuestionLabel(String attributeName, String expectedValue){
if(QuestionLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_QuestionLabel(WebDriver driver, Properties properties){
if (getElement_QuestionLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SecurityQuestionsPg.PAGE, "QuestionLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_QuestionLabel(driver, properties)==null) return null;
}
QuestionLabel.isDisplayed();
return QuestionLabel;
}

public WebElement verifyEnabled_QuestionLabel(Properties properties) throws Exception {
try{
QuestionLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!QuestionLabel.isEnabled()) {
throw new Exception("QuestionLabel is not Enabled");
}
return QuestionLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_QuestionLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SecurityQuestionsPg.PAGE, "QuestionLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_QuestionLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(QuestionLabel).perform();
QuestionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AnswerTextBox(String expectedValue, long millis) throws Exception {
AnswerTextBox.clear();
if(expectedValue.trim().length()>0){
AnswerTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AnswerTextBox(Properties properties){
AnswerTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AnswerTextBox(Properties properties){
AnswerTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AnswerTextBox(){
return AnswerTextBox.getAttribute("value");
}

public void assertText_AnswerTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AnswerTextBox.getText());
}

public boolean verifyText_AnswerTextBox(String expectedValue){
if(AnswerTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AnswerTextBox(String attributeName, String expectedValue){
if(AnswerTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AnswerTextBox(WebDriver driver, Properties properties){
if (getElement_AnswerTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SecurityQuestionsPg.PAGE, "AnswerTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AnswerTextBox(driver, properties)==null) return null;
}
AnswerTextBox.isDisplayed();
return AnswerTextBox;
}

public WebElement verifyEnabled_AnswerTextBox(Properties properties) throws Exception {
try{
AnswerTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AnswerTextBox.isEnabled()) {
throw new Exception("AnswerTextBox is not Enabled");
}
return AnswerTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AnswerTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SecurityQuestionsPg.PAGE, "AnswerTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AnswerTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AnswerTextBox).perform();
AnswerTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinueButton(Properties properties){
ContinueButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinueButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContinueButton).click(ContinueButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinueButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContinueButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ContinueButton(String attributeName, String expectedValue){
if(ContinueButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContinueButton(WebDriver driver, Properties properties){
if (getElement_ContinueButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SecurityQuestionsPg.PAGE, "ContinueButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContinueButton(driver, properties)==null) return null;
}
ContinueButton.isDisplayed();
return ContinueButton;
}

public WebElement verifyEnabled_ContinueButton(Properties properties) throws Exception {
try{
ContinueButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContinueButton.isEnabled()) {
throw new Exception("ContinueButton is not Enabled");
}
return ContinueButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContinueButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SecurityQuestionsPg.PAGE, "ContinueButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "SecurityQuestionsPg [QuestionLabel]";
if (verifyPresent_QuestionLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SecurityQuestionsPg [AnswerTextBox]";
if (verifyPresent_AnswerTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SecurityQuestionsPg [ContinueButton]";
if (verifyPresent_ContinueButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
