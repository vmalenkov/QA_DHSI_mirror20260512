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

public class SelectPHUOfficePg extends  pageObjects.BasePage {

public static final String PAGE = "OHISS.SelectPHUOfficePg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_OHISS.json";

@SearchWith (inPage = SelectPHUOfficePg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "phuSelectDropDown")
private WebElement phuSelectDropDown;

@SearchWith (inPage = SelectPHUOfficePg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GoButton")
private WebElement GoButton;

public boolean verifyAttribute_phuSelectDropDown(String attributeName, String expectedValue){
if(phuSelectDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_phuSelectDropDown(WebDriver driver, Properties properties){
if (getElement_phuSelectDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectPHUOfficePg.PAGE, "phuSelectDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_phuSelectDropDown(driver, properties)==null) return null;
}
phuSelectDropDown.isDisplayed();
return phuSelectDropDown;
}

public WebElement verifyEnabled_phuSelectDropDown(Properties properties) throws Exception {
try{
phuSelectDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!phuSelectDropDown.isEnabled()) {
throw new Exception("phuSelectDropDown is not Enabled");
}
return phuSelectDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_phuSelectDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectPHUOfficePg.PAGE, "phuSelectDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_phuSelectDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (phuSelectDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_phuSelectDropDown(String inputdata, Properties properties){
new Select (phuSelectDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_phuSelectDropDown(){
return new Select (phuSelectDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_phuSelectDropDown(){
return new Select (phuSelectDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_GoButton(Properties properties){
GoButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GoButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GoButton).click(GoButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GoButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GoButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GoButton(String attributeName, String expectedValue){
if(GoButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GoButton(WebDriver driver, Properties properties){
if (getElement_GoButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SelectPHUOfficePg.PAGE, "GoButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GoButton(driver, properties)==null) return null;
}
GoButton.isDisplayed();
return GoButton;
}

public WebElement verifyEnabled_GoButton(Properties properties) throws Exception {
try{
GoButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GoButton.isEnabled()) {
throw new Exception("GoButton is not Enabled");
}
return GoButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GoButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SelectPHUOfficePg.PAGE, "GoButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "SelectPHUOfficePg [phuSelectDropDown]";
if (verifyPresent_phuSelectDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SelectPHUOfficePg [GoButton]";
if (verifyPresent_GoButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
