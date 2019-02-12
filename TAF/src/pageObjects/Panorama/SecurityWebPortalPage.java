package pageObjects.Panorama;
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

public class SecurityWebPortalPage extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.SecurityWebPortalPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = SecurityWebPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "orgSelectDropDown")
private WebElement orgSelectDropDown;

@SearchWith (inPage = SecurityWebPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "oneroleValueLabel")
private WebElement oneroleValueLabel;

@SearchWith (inPage = SecurityWebPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "roleSelectDropDown")
private WebElement roleSelectDropDown;

@SearchWith (inPage = SecurityWebPortalPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "submitButton")
private WebElement submitButton;

public boolean verifyAttribute_orgSelectDropDown(String attributeName, String expectedValue){
if(orgSelectDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_orgSelectDropDown(WebDriver driver, Properties properties){
if (getElement_orgSelectDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SecurityWebPortalPage.PAGE, "orgSelectDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_orgSelectDropDown(driver, properties)==null) return null;
}
orgSelectDropDown.isDisplayed();
return orgSelectDropDown;
}

public WebElement verifyEnabled_orgSelectDropDown(Properties properties) throws Exception {
try{
orgSelectDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!orgSelectDropDown.isEnabled()) {
throw new Exception("orgSelectDropDown is not Enabled");
}
return orgSelectDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_orgSelectDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SecurityWebPortalPage.PAGE, "orgSelectDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_orgSelectDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (orgSelectDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_orgSelectDropDown(String inputdata, Properties properties){
new Select (orgSelectDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_orgSelectDropDown(){
return new Select (orgSelectDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_orgSelectDropDown(){
return new Select (orgSelectDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_oneroleValueLabel(Properties properties){
oneroleValueLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_oneroleValueLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(oneroleValueLabel).click(oneroleValueLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_oneroleValueLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", oneroleValueLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_oneroleValueLabel(){
return oneroleValueLabel.getText();
}

public void assertText_oneroleValueLabel(String expectedValue){
Assert.assertEquals(expectedValue, oneroleValueLabel.getText());
}

public boolean verifyText_oneroleValueLabel(String expectedValue){
if(oneroleValueLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_oneroleValueLabel(String attributeName, String expectedValue){
if(oneroleValueLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_oneroleValueLabel(WebDriver driver, Properties properties){
if (getElement_oneroleValueLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SecurityWebPortalPage.PAGE, "oneroleValueLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_oneroleValueLabel(driver, properties)==null) return null;
}
oneroleValueLabel.isDisplayed();
return oneroleValueLabel;
}

public WebElement verifyEnabled_oneroleValueLabel(Properties properties) throws Exception {
try{
oneroleValueLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!oneroleValueLabel.isEnabled()) {
throw new Exception("oneroleValueLabel is not Enabled");
}
return oneroleValueLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_oneroleValueLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SecurityWebPortalPage.PAGE, "oneroleValueLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_oneroleValueLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(oneroleValueLabel).perform();
oneroleValueLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_roleSelectDropDown(String attributeName, String expectedValue){
if(roleSelectDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_roleSelectDropDown(WebDriver driver, Properties properties){
if (getElement_roleSelectDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SecurityWebPortalPage.PAGE, "roleSelectDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_roleSelectDropDown(driver, properties)==null) return null;
}
roleSelectDropDown.isDisplayed();
return roleSelectDropDown;
}

public WebElement verifyEnabled_roleSelectDropDown(Properties properties) throws Exception {
try{
roleSelectDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!roleSelectDropDown.isEnabled()) {
throw new Exception("roleSelectDropDown is not Enabled");
}
return roleSelectDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_roleSelectDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SecurityWebPortalPage.PAGE, "roleSelectDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_roleSelectDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (roleSelectDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_roleSelectDropDown(String inputdata, Properties properties){
new Select (roleSelectDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_roleSelectDropDown(){
return new Select (roleSelectDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_roleSelectDropDown(){
return new Select (roleSelectDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_submitButton(Properties properties){
submitButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_submitButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(submitButton).click(submitButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_submitButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", submitButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_submitButton(String attributeName, String expectedValue){
if(submitButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_submitButton(WebDriver driver, Properties properties){
if (getElement_submitButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(SecurityWebPortalPage.PAGE, "submitButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_submitButton(driver, properties)==null) return null;
}
submitButton.isDisplayed();
return submitButton;
}

public WebElement verifyEnabled_submitButton(Properties properties) throws Exception {
try{
submitButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!submitButton.isEnabled()) {
throw new Exception("submitButton is not Enabled");
}
return submitButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_submitButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, SecurityWebPortalPage.PAGE, "submitButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "SecurityWebPortalPage [orgSelectDropDown]";
if (verifyPresent_orgSelectDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SecurityWebPortalPage [roleSelectDropDown]";
if (verifyPresent_roleSelectDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SecurityWebPortalPage [submitButton]";
if (verifyPresent_submitButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
