package pageObjects.Panorama;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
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

public WebElement verifyPresent_orgSelectDropDown(){
if (getElement_orgSelectDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "orgSelectDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_orgSelectDropDown()==null) return null;
}
orgSelectDropDown.isDisplayed();
return orgSelectDropDown;
}

public WebElement verifyEnabled_orgSelectDropDown() throws Exception {
try{
orgSelectDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!orgSelectDropDown.isEnabled()) {
throw new Exception("orgSelectDropDown is not Enabled");
}
return orgSelectDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_orgSelectDropDown(){
try{
return waitForObject(this.PAGE, "orgSelectDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_orgSelectDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (orgSelectDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_orgSelectDropDown(String inputdata){
new Select (orgSelectDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_orgSelectDropDown(){
return new Select (orgSelectDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_orgSelectDropDown(){
return new Select (orgSelectDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_oneroleValueLabel(){
oneroleValueLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_oneroleValueLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(oneroleValueLabel).click(oneroleValueLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_oneroleValueLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", oneroleValueLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_oneroleValueLabel(){
if (getElement_oneroleValueLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "oneroleValueLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_oneroleValueLabel()==null) return null;
}
oneroleValueLabel.isDisplayed();
return oneroleValueLabel;
}

public WebElement verifyEnabled_oneroleValueLabel() throws Exception {
try{
oneroleValueLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!oneroleValueLabel.isEnabled()) {
throw new Exception("oneroleValueLabel is not Enabled");
}
return oneroleValueLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_oneroleValueLabel(){
try{
return waitForObject(this.PAGE, "oneroleValueLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_oneroleValueLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(oneroleValueLabel).perform();
oneroleValueLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_roleSelectDropDown(String attributeName, String expectedValue){
if(roleSelectDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_roleSelectDropDown(){
if (getElement_roleSelectDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "roleSelectDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_roleSelectDropDown()==null) return null;
}
roleSelectDropDown.isDisplayed();
return roleSelectDropDown;
}

public WebElement verifyEnabled_roleSelectDropDown() throws Exception {
try{
roleSelectDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!roleSelectDropDown.isEnabled()) {
throw new Exception("roleSelectDropDown is not Enabled");
}
return roleSelectDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_roleSelectDropDown(){
try{
return waitForObject(this.PAGE, "roleSelectDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_roleSelectDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (roleSelectDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_roleSelectDropDown(String inputdata){
new Select (roleSelectDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_roleSelectDropDown(){
return new Select (roleSelectDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_roleSelectDropDown(){
return new Select (roleSelectDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_submitButton(){
submitButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_submitButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(submitButton).click(submitButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_submitButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", submitButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_submitButton(String attributeName, String expectedValue){
if(submitButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_submitButton(){
if (getElement_submitButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "submitButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_submitButton()==null) return null;
}
submitButton.isDisplayed();
return submitButton;
}

public WebElement verifyEnabled_submitButton() throws Exception {
try{
submitButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!submitButton.isEnabled()) {
throw new Exception("submitButton is not Enabled");
}
return submitButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_submitButton(){
try{
return waitForObject(this.PAGE, "submitButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "SecurityWebPortalPage [orgSelectDropDown]";
if (verifyPresent_orgSelectDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SecurityWebPortalPage [roleSelectDropDown]";
if (verifyPresent_roleSelectDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "SecurityWebPortalPage [submitButton]";
if (verifyPresent_submitButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
