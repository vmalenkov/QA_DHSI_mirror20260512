package pageObjects.OHISS;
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

public class ScreeningSessionSearchPg extends  pageObjects.BasePage {

public static final String PAGE = "OHISS.ScreeningSessionSearchPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_OHISS.json";

@SearchWith (inPage = ScreeningSessionSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SessionStatusDropDown")
private WebElement SessionStatusDropDown;

@SearchWith (inPage = ScreeningSessionSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreatedByDropDown")
private WebElement CreatedByDropDown;

@SearchWith (inPage = ScreeningSessionSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FromDateTextBox")
private WebElement FromDateTextBox;

@SearchWith (inPage = ScreeningSessionSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewSessionButton")
private WebElement NewSessionButton;

@SearchWith (inPage = ScreeningSessionSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = ScreeningSessionSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResetButton")
private WebElement ResetButton;

public boolean verifyAttribute_SessionStatusDropDown(String attributeName, String expectedValue){
if(SessionStatusDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SessionStatusDropDown(WebDriver driver, Properties properties){
if (getElement_SessionStatusDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningSessionSearchPg.PAGE, "SessionStatusDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SessionStatusDropDown(driver, properties)==null) return null;
}
SessionStatusDropDown.isDisplayed();
return SessionStatusDropDown;
}

public WebElement verifyEnabled_SessionStatusDropDown(Properties properties) throws Exception {
try{
SessionStatusDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SessionStatusDropDown.isEnabled()) {
throw new Exception("SessionStatusDropDown is not Enabled");
}
return SessionStatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SessionStatusDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningSessionSearchPg.PAGE, "SessionStatusDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SessionStatusDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (SessionStatusDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_SessionStatusDropDown(String inputdata, Properties properties){
new Select (SessionStatusDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_SessionStatusDropDown(){
return new Select (SessionStatusDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_SessionStatusDropDown(){
return new Select (SessionStatusDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_CreatedByDropDown(String attributeName, String expectedValue){
if(CreatedByDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreatedByDropDown(WebDriver driver, Properties properties){
if (getElement_CreatedByDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningSessionSearchPg.PAGE, "CreatedByDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CreatedByDropDown(driver, properties)==null) return null;
}
CreatedByDropDown.isDisplayed();
return CreatedByDropDown;
}

public WebElement verifyEnabled_CreatedByDropDown(Properties properties) throws Exception {
try{
CreatedByDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CreatedByDropDown.isEnabled()) {
throw new Exception("CreatedByDropDown is not Enabled");
}
return CreatedByDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreatedByDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningSessionSearchPg.PAGE, "CreatedByDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_CreatedByDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (CreatedByDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_CreatedByDropDown(String inputdata, Properties properties){
new Select (CreatedByDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_CreatedByDropDown(){
return new Select (CreatedByDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_CreatedByDropDown(){
return new Select (CreatedByDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_FromDateTextBox(String expectedValue, long millis) throws Exception {
FromDateTextBox.clear();
if(expectedValue.trim().length()>0){
FromDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_FromDateTextBox(Properties properties){
FromDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FromDateTextBox(Properties properties){
FromDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FromDateTextBox(){
return FromDateTextBox.getAttribute("value");
}

public void assertText_FromDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, FromDateTextBox.getText());
}

public boolean verifyText_FromDateTextBox(String expectedValue){
if(FromDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FromDateTextBox(String attributeName, String expectedValue){
if(FromDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FromDateTextBox(WebDriver driver, Properties properties){
if (getElement_FromDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningSessionSearchPg.PAGE, "FromDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FromDateTextBox(driver, properties)==null) return null;
}
FromDateTextBox.isDisplayed();
return FromDateTextBox;
}

public WebElement verifyEnabled_FromDateTextBox(Properties properties) throws Exception {
try{
FromDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FromDateTextBox.isEnabled()) {
throw new Exception("FromDateTextBox is not Enabled");
}
return FromDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FromDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningSessionSearchPg.PAGE, "FromDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FromDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FromDateTextBox).perform();
FromDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewSessionButton(Properties properties){
NewSessionButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewSessionButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewSessionButton).click(NewSessionButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewSessionButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewSessionButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NewSessionButton(String attributeName, String expectedValue){
if(NewSessionButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewSessionButton(WebDriver driver, Properties properties){
if (getElement_NewSessionButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningSessionSearchPg.PAGE, "NewSessionButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewSessionButton(driver, properties)==null) return null;
}
NewSessionButton.isDisplayed();
return NewSessionButton;
}

public WebElement verifyEnabled_NewSessionButton(Properties properties) throws Exception {
try{
NewSessionButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewSessionButton.isEnabled()) {
throw new Exception("NewSessionButton is not Enabled");
}
return NewSessionButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewSessionButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningSessionSearchPg.PAGE, "NewSessionButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SearchButton(Properties properties){
SearchButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchButton).click(SearchButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchButton(String attributeName, String expectedValue){
if(SearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchButton(WebDriver driver, Properties properties){
if (getElement_SearchButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningSessionSearchPg.PAGE, "SearchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchButton(driver, properties)==null) return null;
}
SearchButton.isDisplayed();
return SearchButton;
}

public WebElement verifyEnabled_SearchButton(Properties properties) throws Exception {
try{
SearchButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchButton.isEnabled()) {
throw new Exception("SearchButton is not Enabled");
}
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningSessionSearchPg.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ResetButton(Properties properties){
ResetButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ResetButton).click(ResetButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResetButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ResetButton(String attributeName, String expectedValue){
if(ResetButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResetButton(WebDriver driver, Properties properties){
if (getElement_ResetButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ScreeningSessionSearchPg.PAGE, "ResetButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ResetButton(driver, properties)==null) return null;
}
ResetButton.isDisplayed();
return ResetButton;
}

public WebElement verifyEnabled_ResetButton(Properties properties) throws Exception {
try{
ResetButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ResetButton.isEnabled()) {
throw new Exception("ResetButton is not Enabled");
}
return ResetButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResetButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ScreeningSessionSearchPg.PAGE, "ResetButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "ScreeningSessionSearchPg [SessionStatusDropDown]";
if (verifyPresent_SessionStatusDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningSessionSearchPg [CreatedByDropDown]";
if (verifyPresent_CreatedByDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningSessionSearchPg [FromDateTextBox]";
if (verifyPresent_FromDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningSessionSearchPg [NewSessionButton]";
if (verifyPresent_NewSessionButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningSessionSearchPg [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ScreeningSessionSearchPg [ResetButton]";
if (verifyPresent_ResetButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
