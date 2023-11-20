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

public class CaseSrhResult extends  pageObjects.BasePage {

public static final String PAGE = "IPHIS.CaseSrhResult";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_IPHIS.json";

@SearchWith (inPage = CaseSrhResult.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OutbreakNumber_HeaderTextBox")
private WebElement OutbreakNumber_HeaderTextBox;

@SearchWith (inPage = CaseSrhResult.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Detail_1st_CaseButton")
private WebElement Detail_1st_CaseButton;

@SearchWith (inPage = CaseSrhResult.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewCaseButton")
private WebElement NewCaseButton;

public void fill_OutbreakNumber_HeaderTextBox(String expectedValue, long millis) throws Exception {
OutbreakNumber_HeaderTextBox.clear();
if(expectedValue.trim().length()>0){
OutbreakNumber_HeaderTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OutbreakNumber_HeaderTextBox(Properties properties){
OutbreakNumber_HeaderTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OutbreakNumber_HeaderTextBox(Properties properties){
OutbreakNumber_HeaderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OutbreakNumber_HeaderTextBox(){
return OutbreakNumber_HeaderTextBox.getAttribute("value");
}

public void assertText_OutbreakNumber_HeaderTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OutbreakNumber_HeaderTextBox.getText());
}

public boolean verifyText_OutbreakNumber_HeaderTextBox(String expectedValue){
if(OutbreakNumber_HeaderTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OutbreakNumber_HeaderTextBox(String attributeName, String expectedValue){
if(OutbreakNumber_HeaderTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OutbreakNumber_HeaderTextBox(WebDriver driver, Properties properties){
if (getElement_OutbreakNumber_HeaderTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CaseSrhResult.PAGE, "OutbreakNumber_HeaderTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OutbreakNumber_HeaderTextBox(driver, properties)==null) return null;
}
OutbreakNumber_HeaderTextBox.isDisplayed();
return OutbreakNumber_HeaderTextBox;
}

public WebElement verifyEnabled_OutbreakNumber_HeaderTextBox(Properties properties) throws Exception {
try{
OutbreakNumber_HeaderTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OutbreakNumber_HeaderTextBox.isEnabled()) {
throw new Exception("OutbreakNumber_HeaderTextBox is not Enabled");
}
return OutbreakNumber_HeaderTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OutbreakNumber_HeaderTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CaseSrhResult.PAGE, "OutbreakNumber_HeaderTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OutbreakNumber_HeaderTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OutbreakNumber_HeaderTextBox).perform();
OutbreakNumber_HeaderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Detail_1st_CaseButton(Properties properties){
Detail_1st_CaseButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Detail_1st_CaseButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Detail_1st_CaseButton).click(Detail_1st_CaseButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Detail_1st_CaseButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Detail_1st_CaseButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_Detail_1st_CaseButton(String attributeName, String expectedValue){
if(Detail_1st_CaseButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Detail_1st_CaseButton(WebDriver driver, Properties properties){
if (getElement_Detail_1st_CaseButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CaseSrhResult.PAGE, "Detail_1st_CaseButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Detail_1st_CaseButton(driver, properties)==null) return null;
}
Detail_1st_CaseButton.isDisplayed();
return Detail_1st_CaseButton;
}

public WebElement verifyEnabled_Detail_1st_CaseButton(Properties properties) throws Exception {
try{
Detail_1st_CaseButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Detail_1st_CaseButton.isEnabled()) {
throw new Exception("Detail_1st_CaseButton is not Enabled");
}
return Detail_1st_CaseButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Detail_1st_CaseButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CaseSrhResult.PAGE, "Detail_1st_CaseButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NewCaseButton(Properties properties){
NewCaseButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewCaseButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewCaseButton).click(NewCaseButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewCaseButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewCaseButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NewCaseButton(String attributeName, String expectedValue){
if(NewCaseButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewCaseButton(WebDriver driver, Properties properties){
if (getElement_NewCaseButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(CaseSrhResult.PAGE, "NewCaseButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewCaseButton(driver, properties)==null) return null;
}
NewCaseButton.isDisplayed();
return NewCaseButton;
}

public WebElement verifyEnabled_NewCaseButton(Properties properties) throws Exception {
try{
NewCaseButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewCaseButton.isEnabled()) {
throw new Exception("NewCaseButton is not Enabled");
}
return NewCaseButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewCaseButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, CaseSrhResult.PAGE, "NewCaseButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "CaseSrhResult [OutbreakNumber_HeaderTextBox]";
if (verifyPresent_OutbreakNumber_HeaderTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "CaseSrhResult [Detail_1st_CaseButton]";
if (verifyPresent_Detail_1st_CaseButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "CaseSrhResult [NewCaseButton]";
if (verifyPresent_NewCaseButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
