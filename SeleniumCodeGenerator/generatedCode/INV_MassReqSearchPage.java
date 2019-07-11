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

public class INV_MassReqSearchPage extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_MassReqSearchPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_MassReqSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequisitionIdTextBox")
private WebElement RequisitionIdTextBox;

@SearchWith (inPage = INV_MassReqSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MassRequisitionStatusDropDown")
private WebElement MassRequisitionStatusDropDown;

@SearchWith (inPage = INV_MassReqSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = INV_MassReqSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "errorMsgsLabel")
private WebElement errorMsgsLabel;

@SearchWith (inPage = INV_MassReqSearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MassReqCreateButton")
private WebElement MassReqCreateButton;

public void fill_RequisitionIdTextBox(String expectedValue, long millis) throws Exception {
RequisitionIdTextBox.clear();
if(expectedValue.trim().length()>0){
RequisitionIdTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RequisitionIdTextBox(Properties properties){
RequisitionIdTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionIdTextBox(Properties properties){
RequisitionIdTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RequisitionIdTextBox(){
return RequisitionIdTextBox.getAttribute("value");
}

public void assertText_RequisitionIdTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RequisitionIdTextBox.getText());
}

public boolean verifyText_RequisitionIdTextBox(String expectedValue){
if(RequisitionIdTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequisitionIdTextBox(String attributeName, String expectedValue){
if(RequisitionIdTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequisitionIdTextBox(WebDriver driver, Properties properties){
if (getElement_RequisitionIdTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MassReqSearchPage.PAGE, "RequisitionIdTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RequisitionIdTextBox(driver, properties)==null) return null;
}
RequisitionIdTextBox.isDisplayed();
return RequisitionIdTextBox;
}

public WebElement verifyEnabled_RequisitionIdTextBox(Properties properties) throws Exception {
try{
RequisitionIdTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RequisitionIdTextBox.isEnabled()) {
throw new Exception("RequisitionIdTextBox is not Enabled");
}
return RequisitionIdTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequisitionIdTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MassReqSearchPage.PAGE, "RequisitionIdTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequisitionIdTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionIdTextBox).perform();
RequisitionIdTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_MassRequisitionStatusDropDown(String attributeName, String expectedValue){
if(MassRequisitionStatusDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MassRequisitionStatusDropDown(WebDriver driver, Properties properties){
if (getElement_MassRequisitionStatusDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MassReqSearchPage.PAGE, "MassRequisitionStatusDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MassRequisitionStatusDropDown(driver, properties)==null) return null;
}
MassRequisitionStatusDropDown.isDisplayed();
return MassRequisitionStatusDropDown;
}

public WebElement verifyEnabled_MassRequisitionStatusDropDown(Properties properties) throws Exception {
try{
MassRequisitionStatusDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MassRequisitionStatusDropDown.isEnabled()) {
throw new Exception("MassRequisitionStatusDropDown is not Enabled");
}
return MassRequisitionStatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MassRequisitionStatusDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MassReqSearchPage.PAGE, "MassRequisitionStatusDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_MassRequisitionStatusDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (MassRequisitionStatusDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_MassRequisitionStatusDropDown(String inputdata, Properties properties){
new Select (MassRequisitionStatusDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_MassRequisitionStatusDropDown(){
return new Select (MassRequisitionStatusDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_MassRequisitionStatusDropDown(){
return new Select (MassRequisitionStatusDropDown).getFirstSelectedOption().getAttribute("value");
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
ObjectRepository.updateRepository(INV_MassReqSearchPage.PAGE, "SearchButton");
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
return waitForObject(driver, properties, INV_MassReqSearchPage.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_errorMsgsLabel(Properties properties){
errorMsgsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_errorMsgsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(errorMsgsLabel).click(errorMsgsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_errorMsgsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", errorMsgsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_errorMsgsLabel(){
return errorMsgsLabel.getText();
}

public void assertText_errorMsgsLabel(String expectedValue){
Assert.assertEquals(expectedValue, errorMsgsLabel.getText());
}

public boolean verifyText_errorMsgsLabel(String expectedValue){
if(errorMsgsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_errorMsgsLabel(String attributeName, String expectedValue){
if(errorMsgsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_errorMsgsLabel(WebDriver driver, Properties properties){
if (getElement_errorMsgsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MassReqSearchPage.PAGE, "errorMsgsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_errorMsgsLabel(driver, properties)==null) return null;
}
errorMsgsLabel.isDisplayed();
return errorMsgsLabel;
}

public WebElement verifyEnabled_errorMsgsLabel(Properties properties) throws Exception {
try{
errorMsgsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!errorMsgsLabel.isEnabled()) {
throw new Exception("errorMsgsLabel is not Enabled");
}
return errorMsgsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_errorMsgsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MassReqSearchPage.PAGE, "errorMsgsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_errorMsgsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(errorMsgsLabel).perform();
errorMsgsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MassReqCreateButton(Properties properties){
MassReqCreateButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MassReqCreateButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MassReqCreateButton).click(MassReqCreateButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MassReqCreateButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MassReqCreateButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_MassReqCreateButton(String attributeName, String expectedValue){
if(MassReqCreateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MassReqCreateButton(WebDriver driver, Properties properties){
if (getElement_MassReqCreateButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MassReqSearchPage.PAGE, "MassReqCreateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MassReqCreateButton(driver, properties)==null) return null;
}
MassReqCreateButton.isDisplayed();
return MassReqCreateButton;
}

public WebElement verifyEnabled_MassReqCreateButton(Properties properties) throws Exception {
try{
MassReqCreateButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MassReqCreateButton.isEnabled()) {
throw new Exception("MassReqCreateButton is not Enabled");
}
return MassReqCreateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MassReqCreateButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MassReqSearchPage.PAGE, "MassReqCreateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_MassReqSearchPage [RequisitionIdTextBox]";
if (verifyPresent_RequisitionIdTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MassReqSearchPage [MassRequisitionStatusDropDown]";
if (verifyPresent_MassRequisitionStatusDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MassReqSearchPage [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MassReqSearchPage [errorMsgsLabel]";
if (verifyPresent_errorMsgsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MassReqSearchPage [MassReqCreateButton]";
if (verifyPresent_MassReqCreateButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
