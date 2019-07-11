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

public class INV_PhsInvCntRecountPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_PhsInvCntRecountPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_PhsInvCntRecountPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_PhsInvCntRecountPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CountNumberTextBox")
private WebElement CountNumberTextBox;

@SearchWith (inPage = INV_PhsInvCntRecountPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = INV_PhsInvCntRecountPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnItemTableWebElement")
private WebElement ReturnItemTableWebElement;

@SearchWith (inPage = INV_PhsInvCntRecountPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = INV_PhsInvCntRecountPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CountIsCompleteButton")
private WebElement CountIsCompleteButton;

@SearchWith (inPage = INV_PhsInvCntRecountPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateVarianceReportButton")
private WebElement CreateVarianceReportButton;

public void click_PageTitleLabel(Properties properties){
PageTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).click(PageTitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PageTitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PageTitleLabel(){
return PageTitleLabel.getText();
}

public void assertText_PageTitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, PageTitleLabel.getText());
}

public boolean verifyText_PageTitleLabel(String expectedValue){
if(PageTitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PageTitleLabel(String attributeName, String expectedValue){
if(PageTitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PageTitleLabel(WebDriver driver, Properties properties){
if (getElement_PageTitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PhsInvCntRecountPg.PAGE, "PageTitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PageTitleLabel(driver, properties)==null) return null;
}
PageTitleLabel.isDisplayed();
return PageTitleLabel;
}

public WebElement verifyEnabled_PageTitleLabel(Properties properties) throws Exception {
try{
PageTitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PageTitleLabel.isEnabled()) {
throw new Exception("PageTitleLabel is not Enabled");
}
return PageTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PageTitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PhsInvCntRecountPg.PAGE, "PageTitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PageTitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).perform();
PageTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CountNumberTextBox(String expectedValue, long millis) throws Exception {
CountNumberTextBox.clear();
if(expectedValue.trim().length()>0){
CountNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CountNumberTextBox(Properties properties){
CountNumberTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CountNumberTextBox(Properties properties){
CountNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CountNumberTextBox(){
return CountNumberTextBox.getAttribute("value");
}

public void assertText_CountNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CountNumberTextBox.getText());
}

public boolean verifyText_CountNumberTextBox(String expectedValue){
if(CountNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CountNumberTextBox(String attributeName, String expectedValue){
if(CountNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CountNumberTextBox(WebDriver driver, Properties properties){
if (getElement_CountNumberTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PhsInvCntRecountPg.PAGE, "CountNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CountNumberTextBox(driver, properties)==null) return null;
}
CountNumberTextBox.isDisplayed();
return CountNumberTextBox;
}

public WebElement verifyEnabled_CountNumberTextBox(Properties properties) throws Exception {
try{
CountNumberTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CountNumberTextBox.isEnabled()) {
throw new Exception("CountNumberTextBox is not Enabled");
}
return CountNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CountNumberTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PhsInvCntRecountPg.PAGE, "CountNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CountNumberTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CountNumberTextBox).perform();
CountNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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
ObjectRepository.updateRepository(INV_PhsInvCntRecountPg.PAGE, "SearchButton");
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
return waitForObject(driver, properties, INV_PhsInvCntRecountPg.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReturnItemTableWebElement(Properties properties){
ReturnItemTableWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReturnItemTableWebElement(){
return ReturnItemTableWebElement.getText();
}

public void assertText_ReturnItemTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ReturnItemTableWebElement.getText());
}

public boolean verifyText_ReturnItemTableWebElement(String expectedValue){
if(ReturnItemTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReturnItemTableWebElement(String attributeName, String expectedValue){
if(ReturnItemTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnItemTableWebElement(WebDriver driver, Properties properties){
if (getElement_ReturnItemTableWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PhsInvCntRecountPg.PAGE, "ReturnItemTableWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReturnItemTableWebElement(driver, properties)==null) return null;
}
ReturnItemTableWebElement.isDisplayed();
return ReturnItemTableWebElement;
}

public WebElement verifyEnabled_ReturnItemTableWebElement(Properties properties) throws Exception {
try{
ReturnItemTableWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReturnItemTableWebElement.isEnabled()) {
throw new Exception("ReturnItemTableWebElement is not Enabled");
}
return ReturnItemTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnItemTableWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PhsInvCntRecountPg.PAGE, "ReturnItemTableWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveButton(Properties properties){
SaveButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveButton).click(SaveButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveButton(String attributeName, String expectedValue){
if(SaveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveButton(WebDriver driver, Properties properties){
if (getElement_SaveButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PhsInvCntRecountPg.PAGE, "SaveButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveButton(driver, properties)==null) return null;
}
SaveButton.isDisplayed();
return SaveButton;
}

public WebElement verifyEnabled_SaveButton(Properties properties) throws Exception {
try{
SaveButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveButton.isEnabled()) {
throw new Exception("SaveButton is not Enabled");
}
return SaveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PhsInvCntRecountPg.PAGE, "SaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CountIsCompleteButton(Properties properties){
CountIsCompleteButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CountIsCompleteButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CountIsCompleteButton).click(CountIsCompleteButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CountIsCompleteButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CountIsCompleteButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CountIsCompleteButton(String attributeName, String expectedValue){
if(CountIsCompleteButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CountIsCompleteButton(WebDriver driver, Properties properties){
if (getElement_CountIsCompleteButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PhsInvCntRecountPg.PAGE, "CountIsCompleteButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CountIsCompleteButton(driver, properties)==null) return null;
}
CountIsCompleteButton.isDisplayed();
return CountIsCompleteButton;
}

public WebElement verifyEnabled_CountIsCompleteButton(Properties properties) throws Exception {
try{
CountIsCompleteButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CountIsCompleteButton.isEnabled()) {
throw new Exception("CountIsCompleteButton is not Enabled");
}
return CountIsCompleteButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CountIsCompleteButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PhsInvCntRecountPg.PAGE, "CountIsCompleteButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateVarianceReportButton(Properties properties){
CreateVarianceReportButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateVarianceReportButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreateVarianceReportButton).click(CreateVarianceReportButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateVarianceReportButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateVarianceReportButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateVarianceReportButton(String attributeName, String expectedValue){
if(CreateVarianceReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateVarianceReportButton(WebDriver driver, Properties properties){
if (getElement_CreateVarianceReportButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PhsInvCntRecountPg.PAGE, "CreateVarianceReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CreateVarianceReportButton(driver, properties)==null) return null;
}
CreateVarianceReportButton.isDisplayed();
return CreateVarianceReportButton;
}

public WebElement verifyEnabled_CreateVarianceReportButton(Properties properties) throws Exception {
try{
CreateVarianceReportButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CreateVarianceReportButton.isEnabled()) {
throw new Exception("CreateVarianceReportButton is not Enabled");
}
return CreateVarianceReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateVarianceReportButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PhsInvCntRecountPg.PAGE, "CreateVarianceReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_PhsInvCntRecountPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PhsInvCntRecountPg [CountNumberTextBox]";
if (verifyPresent_CountNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PhsInvCntRecountPg [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PhsInvCntRecountPg [ReturnItemTableWebElement]";
if (verifyPresent_ReturnItemTableWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PhsInvCntRecountPg [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PhsInvCntRecountPg [CountIsCompleteButton]";
if (verifyPresent_CountIsCompleteButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PhsInvCntRecountPg [CreateVarianceReportButton]";
if (verifyPresent_CreateVarianceReportButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
