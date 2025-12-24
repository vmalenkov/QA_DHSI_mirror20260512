package pageObjects.REACT;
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

public static final String PAGE = "REACT.Login";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_REACTIMM.json";

@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HeaderLabel")
private WebElement HeaderLabel;
private String defaultvalue_HeaderLabel = "Panorama QA3";
public String defaultvalue_HeaderLabel (){
return defaultvalue_HeaderLabel;
}


@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SignInTitleLabel")
private WebElement SignInTitleLabel;
private String defaultvalue_SignInTitleLabel = "Sign in to your account";
public String defaultvalue_SignInTitleLabel (){
return defaultvalue_SignInTitleLabel;
}


@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UserNameTextBox")
private WebElement UserNameTextBox;

@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PasswordTextBox")
private WebElement PasswordTextBox;

@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SignInButton")
private WebElement SignInButton;

@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DropdownLabel")
private WebElement DropdownLabel;

@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RoleAndLanguageLabel")
private WebElement RoleAndLanguageLabel;
private String defaultvalue_RoleAndLanguageLabel = "Login - Role and Language Selection";
public String defaultvalue_RoleAndLanguageLabel (){
return defaultvalue_RoleAndLanguageLabel;
}


@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NextButton")
private WebElement NextButton;

@SearchWith (inPage = Login.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DashboardLabel")
private WebElement DashboardLabel;
private String defaultvalue_DashboardLabel = "Dashboard";
public String defaultvalue_DashboardLabel (){
return defaultvalue_DashboardLabel;
}


public void click_HeaderLabel(Properties properties){
HeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HeaderLabel).click(HeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HeaderLabel(){
return HeaderLabel.getText();
}

public void assertText_HeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, HeaderLabel.getText());
}

public boolean verifyText_HeaderLabel(String expectedValue){
if(HeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HeaderLabel(String attributeName, String expectedValue){
if(HeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HeaderLabel(WebDriver driver, Properties properties){
if (getElement_HeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Login.PAGE, "HeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HeaderLabel(driver, properties)==null) return null;
}
HeaderLabel.isDisplayed();
return HeaderLabel;
}

public WebElement verifyEnabled_HeaderLabel(Properties properties) throws Exception {
try{
HeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HeaderLabel.isEnabled()) {
throw new Exception("HeaderLabel is not Enabled");
}
return HeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Login.PAGE, "HeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HeaderLabel).perform();
HeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SignInTitleLabel(Properties properties){
SignInTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SignInTitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SignInTitleLabel).click(SignInTitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SignInTitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SignInTitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SignInTitleLabel(){
return SignInTitleLabel.getText();
}

public void assertText_SignInTitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, SignInTitleLabel.getText());
}

public boolean verifyText_SignInTitleLabel(String expectedValue){
if(SignInTitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SignInTitleLabel(String attributeName, String expectedValue){
if(SignInTitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SignInTitleLabel(WebDriver driver, Properties properties){
if (getElement_SignInTitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Login.PAGE, "SignInTitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SignInTitleLabel(driver, properties)==null) return null;
}
SignInTitleLabel.isDisplayed();
return SignInTitleLabel;
}

public WebElement verifyEnabled_SignInTitleLabel(Properties properties) throws Exception {
try{
SignInTitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SignInTitleLabel.isEnabled()) {
throw new Exception("SignInTitleLabel is not Enabled");
}
return SignInTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SignInTitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Login.PAGE, "SignInTitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SignInTitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SignInTitleLabel).perform();
SignInTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_UserNameTextBox(String expectedValue, long millis) throws Exception {
UserNameTextBox.clear();
if(expectedValue.trim().length()>0){
UserNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_UserNameTextBox(Properties properties){
UserNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UserNameTextBox(Properties properties){
UserNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_UserNameTextBox(){
return UserNameTextBox.getAttribute("value");
}

public void assertText_UserNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, UserNameTextBox.getText());
}

public boolean verifyText_UserNameTextBox(String expectedValue){
if(UserNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UserNameTextBox(String attributeName, String expectedValue){
if(UserNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UserNameTextBox(WebDriver driver, Properties properties){
if (getElement_UserNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Login.PAGE, "UserNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UserNameTextBox(driver, properties)==null) return null;
}
UserNameTextBox.isDisplayed();
return UserNameTextBox;
}

public WebElement verifyEnabled_UserNameTextBox(Properties properties) throws Exception {
try{
UserNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UserNameTextBox.isEnabled()) {
throw new Exception("UserNameTextBox is not Enabled");
}
return UserNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UserNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Login.PAGE, "UserNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UserNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UserNameTextBox).perform();
UserNameTextBox.click();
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

public void click_SignInButton(Properties properties){
SignInButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SignInButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SignInButton).click(SignInButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SignInButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SignInButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SignInButton(String attributeName, String expectedValue){
if(SignInButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SignInButton(WebDriver driver, Properties properties){
if (getElement_SignInButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Login.PAGE, "SignInButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SignInButton(driver, properties)==null) return null;
}
SignInButton.isDisplayed();
return SignInButton;
}

public WebElement verifyEnabled_SignInButton(Properties properties) throws Exception {
try{
SignInButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SignInButton.isEnabled()) {
throw new Exception("SignInButton is not Enabled");
}
return SignInButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SignInButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Login.PAGE, "SignInButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DropdownLabel(Properties properties){
DropdownLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DropdownLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DropdownLabel).click(DropdownLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DropdownLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DropdownLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DropdownLabel(){
return DropdownLabel.getText();
}

public void assertText_DropdownLabel(String expectedValue){
Assert.assertEquals(expectedValue, DropdownLabel.getText());
}

public boolean verifyText_DropdownLabel(String expectedValue){
if(DropdownLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DropdownLabel(String attributeName, String expectedValue){
if(DropdownLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DropdownLabel(WebDriver driver, Properties properties){
if (getElement_DropdownLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Login.PAGE, "DropdownLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DropdownLabel(driver, properties)==null) return null;
}
DropdownLabel.isDisplayed();
return DropdownLabel;
}

public WebElement verifyEnabled_DropdownLabel(Properties properties) throws Exception {
try{
DropdownLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DropdownLabel.isEnabled()) {
throw new Exception("DropdownLabel is not Enabled");
}
return DropdownLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DropdownLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Login.PAGE, "DropdownLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DropdownLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DropdownLabel).perform();
DropdownLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RoleAndLanguageLabel(Properties properties){
RoleAndLanguageLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RoleAndLanguageLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RoleAndLanguageLabel).click(RoleAndLanguageLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RoleAndLanguageLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RoleAndLanguageLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RoleAndLanguageLabel(){
return RoleAndLanguageLabel.getText();
}

public void assertText_RoleAndLanguageLabel(String expectedValue){
Assert.assertEquals(expectedValue, RoleAndLanguageLabel.getText());
}

public boolean verifyText_RoleAndLanguageLabel(String expectedValue){
if(RoleAndLanguageLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RoleAndLanguageLabel(String attributeName, String expectedValue){
if(RoleAndLanguageLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RoleAndLanguageLabel(WebDriver driver, Properties properties){
if (getElement_RoleAndLanguageLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Login.PAGE, "RoleAndLanguageLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RoleAndLanguageLabel(driver, properties)==null) return null;
}
RoleAndLanguageLabel.isDisplayed();
return RoleAndLanguageLabel;
}

public WebElement verifyEnabled_RoleAndLanguageLabel(Properties properties) throws Exception {
try{
RoleAndLanguageLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RoleAndLanguageLabel.isEnabled()) {
throw new Exception("RoleAndLanguageLabel is not Enabled");
}
return RoleAndLanguageLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RoleAndLanguageLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Login.PAGE, "RoleAndLanguageLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RoleAndLanguageLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RoleAndLanguageLabel).perform();
RoleAndLanguageLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextButton(Properties properties){
NextButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NextButton).click(NextButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NextButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NextButton(String attributeName, String expectedValue){
if(NextButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NextButton(WebDriver driver, Properties properties){
if (getElement_NextButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Login.PAGE, "NextButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NextButton(driver, properties)==null) return null;
}
NextButton.isDisplayed();
return NextButton;
}

public WebElement verifyEnabled_NextButton(Properties properties) throws Exception {
try{
NextButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NextButton.isEnabled()) {
throw new Exception("NextButton is not Enabled");
}
return NextButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NextButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Login.PAGE, "NextButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DashboardLabel(Properties properties){
DashboardLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DashboardLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DashboardLabel).click(DashboardLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DashboardLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DashboardLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DashboardLabel(){
return DashboardLabel.getText();
}

public void assertText_DashboardLabel(String expectedValue){
Assert.assertEquals(expectedValue, DashboardLabel.getText());
}

public boolean verifyText_DashboardLabel(String expectedValue){
if(DashboardLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DashboardLabel(String attributeName, String expectedValue){
if(DashboardLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DashboardLabel(WebDriver driver, Properties properties){
if (getElement_DashboardLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Login.PAGE, "DashboardLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DashboardLabel(driver, properties)==null) return null;
}
DashboardLabel.isDisplayed();
return DashboardLabel;
}

public WebElement verifyEnabled_DashboardLabel(Properties properties) throws Exception {
try{
DashboardLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DashboardLabel.isEnabled()) {
throw new Exception("DashboardLabel is not Enabled");
}
return DashboardLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DashboardLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Login.PAGE, "DashboardLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DashboardLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DashboardLabel).perform();
DashboardLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "Login [HeaderLabel]";
if (verifyPresent_HeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Login [SignInTitleLabel]";
if (verifyPresent_SignInTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Login [UserNameTextBox]";
if (verifyPresent_UserNameTextBox(driver, properties) == null) {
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
action = "Login [SignInButton]";
if (verifyPresent_SignInButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Login [DropdownLabel]";
if (verifyPresent_DropdownLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Login [RoleAndLanguageLabel]";
if (verifyPresent_RoleAndLanguageLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Login [NextButton]";
if (verifyPresent_NextButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Login [DashboardLabel]";
if (verifyPresent_DashboardLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
