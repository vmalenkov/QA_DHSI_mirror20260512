package pageObjects.IPHIS;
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

public class LogonPg extends  pageObjects.BasePage {

public static final String PAGE = "IPHIS.LogonPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_IPHIS.json";

@SearchWith (inPage = LogonPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UsernameTextBox")
private WebElement UsernameTextBox;

@SearchWith (inPage = LogonPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PasswordTextBox")
private WebElement PasswordTextBox;

@SearchWith (inPage = LogonPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LogonButton")
private WebElement LogonButton;

@SearchWith (inPage = LogonPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HealthUnitDropDown")
private WebElement HealthUnitDropDown;
private String defaultvalue_HealthUnitDropDown = "";
public String defaultvalue_HealthUnitDropDown (){
return defaultvalue_HealthUnitDropDown;
}


@SearchWith (inPage = LogonPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NextButton")
private WebElement NextButton;

public void fill_UsernameTextBox(String expectedValue, long millis) throws Exception {
UsernameTextBox.clear();
if(expectedValue.trim().length()>0){
UsernameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_UsernameTextBox(Properties properties){
UsernameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UsernameTextBox(Properties properties){
UsernameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_UsernameTextBox(){
return UsernameTextBox.getAttribute("value");
}

public void assertText_UsernameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, UsernameTextBox.getText());
}

public boolean verifyText_UsernameTextBox(String expectedValue){
if(UsernameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UsernameTextBox(String attributeName, String expectedValue){
if(UsernameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UsernameTextBox(WebDriver driver, Properties properties){
if (getElement_UsernameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LogonPg.PAGE, "UsernameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UsernameTextBox(driver, properties)==null) return null;
}
UsernameTextBox.isDisplayed();
return UsernameTextBox;
}

public WebElement verifyEnabled_UsernameTextBox(Properties properties) throws Exception {
try{
UsernameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UsernameTextBox.isEnabled()) {
throw new Exception("UsernameTextBox is not Enabled");
}
return UsernameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UsernameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LogonPg.PAGE, "UsernameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UsernameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UsernameTextBox).perform();
UsernameTextBox.click();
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
ObjectRepository.updateRepository(LogonPg.PAGE, "PasswordTextBox");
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
return waitForObject(driver, properties, LogonPg.PAGE, "PasswordTextBox");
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

public void click_LogonButton(Properties properties){
LogonButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LogonButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LogonButton).click(LogonButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LogonButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LogonButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LogonButton(String attributeName, String expectedValue){
if(LogonButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LogonButton(WebDriver driver, Properties properties){
if (getElement_LogonButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LogonPg.PAGE, "LogonButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LogonButton(driver, properties)==null) return null;
}
LogonButton.isDisplayed();
return LogonButton;
}

public WebElement verifyEnabled_LogonButton(Properties properties) throws Exception {
try{
LogonButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LogonButton.isEnabled()) {
throw new Exception("LogonButton is not Enabled");
}
return LogonButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LogonButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LogonPg.PAGE, "LogonButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_HealthUnitDropDown(String attributeName, String expectedValue){
if(HealthUnitDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HealthUnitDropDown(WebDriver driver, Properties properties){
if (getElement_HealthUnitDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LogonPg.PAGE, "HealthUnitDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HealthUnitDropDown(driver, properties)==null) return null;
}
HealthUnitDropDown.isDisplayed();
return HealthUnitDropDown;
}

public WebElement verifyEnabled_HealthUnitDropDown(Properties properties) throws Exception {
try{
HealthUnitDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HealthUnitDropDown.isEnabled()) {
throw new Exception("HealthUnitDropDown is not Enabled");
}
return HealthUnitDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HealthUnitDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LogonPg.PAGE, "HealthUnitDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HealthUnitDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (HealthUnitDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_HealthUnitDropDown(String inputdata, Properties properties){
new Select (HealthUnitDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_HealthUnitDropDown(){
return new Select (HealthUnitDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_HealthUnitDropDown(){
return new Select (HealthUnitDropDown).getFirstSelectedOption().getAttribute("value");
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
ObjectRepository.updateRepository(LogonPg.PAGE, "NextButton");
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
return waitForObject(driver, properties, LogonPg.PAGE, "NextButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "LogonPg [UsernameTextBox]";
if (verifyPresent_UsernameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LogonPg [PasswordTextBox]";
if (verifyPresent_PasswordTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LogonPg [LogonButton]";
if (verifyPresent_LogonButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LogonPg [HealthUnitDropDown]";
if (verifyPresent_HealthUnitDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LogonPg [NextButton]";
if (verifyPresent_NextButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
