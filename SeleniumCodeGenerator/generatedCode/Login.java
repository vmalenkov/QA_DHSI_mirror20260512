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

public class Login extends  pageObjects.BasePage {

public static final String PAGE = "OneId.Login";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_OneId.json";

@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HeaderSignInButton")
private WebElement HeaderSignInButton;

@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OneIDButton")
private WebElement OneIDButton;

@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LoginIDTextBox")
private WebElement LoginIDTextBox;

@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PasswordTextBox")
private WebElement PasswordTextBox;

@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LoginButton")
private WebElement LoginButton;

@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "QuestionLabel")
private WebElement QuestionLabel;

@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AnswerTextBox")
private WebElement AnswerTextBox;

@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContinueButton")
private WebElement ContinueButton;

public void click_HeaderSignInButton(Properties properties){
HeaderSignInButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HeaderSignInButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HeaderSignInButton).click(HeaderSignInButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HeaderSignInButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HeaderSignInButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_HeaderSignInButton(String attributeName, String expectedValue){
if(HeaderSignInButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HeaderSignInButton(WebDriver driver, Properties properties){
if (getElement_HeaderSignInButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Login.PAGE, "HeaderSignInButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HeaderSignInButton(driver, properties)==null) return null;
}
HeaderSignInButton.isDisplayed();
return HeaderSignInButton;
}

public WebElement verifyEnabled_HeaderSignInButton(Properties properties) throws Exception {
try{
HeaderSignInButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HeaderSignInButton.isEnabled()) {
throw new Exception("HeaderSignInButton is not Enabled");
}
return HeaderSignInButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HeaderSignInButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Login.PAGE, "HeaderSignInButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_OneIDButton(Properties properties){
OneIDButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OneIDButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OneIDButton).click(OneIDButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OneIDButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OneIDButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_OneIDButton(String attributeName, String expectedValue){
if(OneIDButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OneIDButton(WebDriver driver, Properties properties){
if (getElement_OneIDButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Login.PAGE, "OneIDButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OneIDButton(driver, properties)==null) return null;
}
OneIDButton.isDisplayed();
return OneIDButton;
}

public WebElement verifyEnabled_OneIDButton(Properties properties) throws Exception {
try{
OneIDButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OneIDButton.isEnabled()) {
throw new Exception("OneIDButton is not Enabled");
}
return OneIDButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OneIDButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Login.PAGE, "OneIDButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_LoginIDTextBox(String expectedValue, long millis) throws Exception {
LoginIDTextBox.clear();
if(expectedValue.trim().length()>0){
LoginIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_LoginIDTextBox(Properties properties){
LoginIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LoginIDTextBox(Properties properties){
LoginIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LoginIDTextBox(){
return LoginIDTextBox.getAttribute("value");
}

public void assertText_LoginIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, LoginIDTextBox.getText());
}

public boolean verifyText_LoginIDTextBox(String expectedValue){
if(LoginIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LoginIDTextBox(String attributeName, String expectedValue){
if(LoginIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LoginIDTextBox(WebDriver driver, Properties properties){
if (getElement_LoginIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Login.PAGE, "LoginIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LoginIDTextBox(driver, properties)==null) return null;
}
LoginIDTextBox.isDisplayed();
return LoginIDTextBox;
}

public WebElement verifyEnabled_LoginIDTextBox(Properties properties) throws Exception {
try{
LoginIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LoginIDTextBox.isEnabled()) {
throw new Exception("LoginIDTextBox is not Enabled");
}
return LoginIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LoginIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Login.PAGE, "LoginIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LoginIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LoginIDTextBox).perform();
LoginIDTextBox.click();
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
ObjectRepository.updateRepository(Login.PAGE, "PasswordTextBox");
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
return waitForObject(driver, properties, Login.PAGE, "PasswordTextBox");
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

public void click_LoginButton(Properties properties){
LoginButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LoginButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LoginButton).click(LoginButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LoginButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LoginButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LoginButton(String attributeName, String expectedValue){
if(LoginButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LoginButton(WebDriver driver, Properties properties){
if (getElement_LoginButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Login.PAGE, "LoginButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LoginButton(driver, properties)==null) return null;
}
LoginButton.isDisplayed();
return LoginButton;
}

public WebElement verifyEnabled_LoginButton(Properties properties) throws Exception {
try{
LoginButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LoginButton.isEnabled()) {
throw new Exception("LoginButton is not Enabled");
}
return LoginButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LoginButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Login.PAGE, "LoginButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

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
ObjectRepository.updateRepository(Login.PAGE, "QuestionLabel");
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
return waitForObject(driver, properties, Login.PAGE, "QuestionLabel");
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
ObjectRepository.updateRepository(Login.PAGE, "AnswerTextBox");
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
return waitForObject(driver, properties, Login.PAGE, "AnswerTextBox");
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
ObjectRepository.updateRepository(Login.PAGE, "ContinueButton");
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
return waitForObject(driver, properties, Login.PAGE, "ContinueButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "Login [HeaderSignInButton]";
if (verifyPresent_HeaderSignInButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Login [OneIDButton]";
if (verifyPresent_OneIDButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Login [LoginIDTextBox]";
if (verifyPresent_LoginIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Login [PasswordTextBox]";
if (verifyPresent_PasswordTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Login [LoginButton]";
if (verifyPresent_LoginButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Login [QuestionLabel]";
if (verifyPresent_QuestionLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Login [AnswerTextBox]";
if (verifyPresent_AnswerTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Login [ContinueButton]";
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
