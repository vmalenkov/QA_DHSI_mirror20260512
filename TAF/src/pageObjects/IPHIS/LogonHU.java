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

public class LogonHU extends  pageObjects.BasePage {

public static final String PAGE = "IPHIS.LogonHU";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_IPHIS.json";

@SearchWith (inPage = LogonHU.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HealthUnitDropDown")
private WebElement HealthUnitDropDown;

@SearchWith (inPage = LogonHU.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NextLink")
private WebElement NextLink;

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
ObjectRepository.updateRepository(LogonHU.PAGE, "HealthUnitDropDown");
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
return waitForObject(driver, properties, LogonHU.PAGE, "HealthUnitDropDown");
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

public void click_NextLink(Properties properties){
NextLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NextLink).click(NextLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NextLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NextLink(){
return NextLink.getText();
}

public void assertText_NextLink(String expectedValue){
Assert.assertEquals(expectedValue, NextLink.getText());
}

public boolean verifyText_NextLink(String expectedValue){
if(NextLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NextLink(String attributeName, String expectedValue){
if(NextLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NextLink(WebDriver driver, Properties properties){
if (getElement_NextLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(LogonHU.PAGE, "NextLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NextLink(driver, properties)==null) return null;
}
NextLink.isDisplayed();
return NextLink;
}

public WebElement verifyEnabled_NextLink(Properties properties) throws Exception {
try{
NextLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NextLink.isEnabled()) {
throw new Exception("NextLink is not Enabled");
}
return NextLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NextLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, LogonHU.PAGE, "NextLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NextLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NextLink).perform();
NextLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "LogonHU [HealthUnitDropDown]";
if (verifyPresent_HealthUnitDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "LogonHU [NextLink]";
if (verifyPresent_NextLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
