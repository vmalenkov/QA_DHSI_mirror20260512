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

public class TwoOptionsPage extends  pageObjects.BasePage {

public static final String PAGE = "ICON.TwoOptionsPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_icon.json";

@SearchWith (inPage = TwoOptionsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubmitForMyselfButton")
private WebElement SubmitForMyselfButton;

@SearchWith (inPage = TwoOptionsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubmitForDependentButton")
private WebElement SubmitForDependentButton;

public void click_SubmitForMyselfButton(Properties properties){
SubmitForMyselfButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitForMyselfButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitForMyselfButton).click(SubmitForMyselfButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitForMyselfButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubmitForMyselfButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SubmitForMyselfButton(String attributeName, String expectedValue){
if(SubmitForMyselfButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitForMyselfButton(WebDriver driver, Properties properties){
if (getElement_SubmitForMyselfButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(TwoOptionsPage.PAGE, "SubmitForMyselfButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SubmitForMyselfButton(driver, properties)==null) return null;
}
SubmitForMyselfButton.isDisplayed();
return SubmitForMyselfButton;
}

public WebElement verifyEnabled_SubmitForMyselfButton(Properties properties) throws Exception {
try{
SubmitForMyselfButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SubmitForMyselfButton.isEnabled()) {
throw new Exception("SubmitForMyselfButton is not Enabled");
}
return SubmitForMyselfButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubmitForMyselfButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, TwoOptionsPage.PAGE, "SubmitForMyselfButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SubmitForDependentButton(Properties properties){
SubmitForDependentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitForDependentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitForDependentButton).click(SubmitForDependentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitForDependentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubmitForDependentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SubmitForDependentButton(String attributeName, String expectedValue){
if(SubmitForDependentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitForDependentButton(WebDriver driver, Properties properties){
if (getElement_SubmitForDependentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(TwoOptionsPage.PAGE, "SubmitForDependentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SubmitForDependentButton(driver, properties)==null) return null;
}
SubmitForDependentButton.isDisplayed();
return SubmitForDependentButton;
}

public WebElement verifyEnabled_SubmitForDependentButton(Properties properties) throws Exception {
try{
SubmitForDependentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SubmitForDependentButton.isEnabled()) {
throw new Exception("SubmitForDependentButton is not Enabled");
}
return SubmitForDependentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubmitForDependentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, TwoOptionsPage.PAGE, "SubmitForDependentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "TwoOptionsPage [SubmitForMyselfButton]";
if (verifyPresent_SubmitForMyselfButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "TwoOptionsPage [SubmitForDependentButton]";
if (verifyPresent_SubmitForDependentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
