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

public class INV_RecncVarncPrmPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_RecncVarncPrmPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_RecncVarncPrmPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_RecncVarncPrmPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CountNumberTextBox")
private WebElement CountNumberTextBox;

@SearchWith (inPage = INV_RecncVarncPrmPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RetrieveCountButton")
private WebElement RetrieveCountButton;

@SearchWith (inPage = INV_RecncVarncPrmPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SortSequenceDropDown")
private WebElement SortSequenceDropDown;

@SearchWith (inPage = INV_RecncVarncPrmPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateVarianceReportButton")
private WebElement CreateVarianceReportButton;

@SearchWith (inPage = INV_RecncVarncPrmPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RecountButton")
private WebElement RecountButton;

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
ObjectRepository.updateRepository(INV_RecncVarncPrmPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_RecncVarncPrmPg.PAGE, "PageTitleLabel");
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
ObjectRepository.updateRepository(INV_RecncVarncPrmPg.PAGE, "CountNumberTextBox");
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
return waitForObject(driver, properties, INV_RecncVarncPrmPg.PAGE, "CountNumberTextBox");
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

public void click_RetrieveCountButton(Properties properties){
RetrieveCountButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RetrieveCountButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RetrieveCountButton).click(RetrieveCountButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RetrieveCountButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RetrieveCountButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RetrieveCountButton(String attributeName, String expectedValue){
if(RetrieveCountButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RetrieveCountButton(WebDriver driver, Properties properties){
if (getElement_RetrieveCountButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RecncVarncPrmPg.PAGE, "RetrieveCountButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RetrieveCountButton(driver, properties)==null) return null;
}
RetrieveCountButton.isDisplayed();
return RetrieveCountButton;
}

public WebElement verifyEnabled_RetrieveCountButton(Properties properties) throws Exception {
try{
RetrieveCountButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RetrieveCountButton.isEnabled()) {
throw new Exception("RetrieveCountButton is not Enabled");
}
return RetrieveCountButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RetrieveCountButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RecncVarncPrmPg.PAGE, "RetrieveCountButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SortSequenceDropDown(String attributeName, String expectedValue){
if(SortSequenceDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SortSequenceDropDown(WebDriver driver, Properties properties){
if (getElement_SortSequenceDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RecncVarncPrmPg.PAGE, "SortSequenceDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SortSequenceDropDown(driver, properties)==null) return null;
}
SortSequenceDropDown.isDisplayed();
return SortSequenceDropDown;
}

public WebElement verifyEnabled_SortSequenceDropDown(Properties properties) throws Exception {
try{
SortSequenceDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SortSequenceDropDown.isEnabled()) {
throw new Exception("SortSequenceDropDown is not Enabled");
}
return SortSequenceDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SortSequenceDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RecncVarncPrmPg.PAGE, "SortSequenceDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SortSequenceDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (SortSequenceDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_SortSequenceDropDown(String inputdata, Properties properties){
new Select (SortSequenceDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_SortSequenceDropDown(){
return new Select (SortSequenceDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_SortSequenceDropDown(){
return new Select (SortSequenceDropDown).getFirstSelectedOption().getAttribute("value");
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
ObjectRepository.updateRepository(INV_RecncVarncPrmPg.PAGE, "CreateVarianceReportButton");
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
return waitForObject(driver, properties, INV_RecncVarncPrmPg.PAGE, "CreateVarianceReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RecountButton(Properties properties){
RecountButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecountButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RecountButton).click(RecountButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecountButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RecountButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RecountButton(String attributeName, String expectedValue){
if(RecountButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RecountButton(WebDriver driver, Properties properties){
if (getElement_RecountButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RecncVarncPrmPg.PAGE, "RecountButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RecountButton(driver, properties)==null) return null;
}
RecountButton.isDisplayed();
return RecountButton;
}

public WebElement verifyEnabled_RecountButton(Properties properties) throws Exception {
try{
RecountButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RecountButton.isEnabled()) {
throw new Exception("RecountButton is not Enabled");
}
return RecountButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RecountButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RecncVarncPrmPg.PAGE, "RecountButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_RecncVarncPrmPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RecncVarncPrmPg [CountNumberTextBox]";
if (verifyPresent_CountNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RecncVarncPrmPg [RetrieveCountButton]";
if (verifyPresent_RetrieveCountButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RecncVarncPrmPg [SortSequenceDropDown]";
if (verifyPresent_SortSequenceDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RecncVarncPrmPg [CreateVarianceReportButton]";
if (verifyPresent_CreateVarianceReportButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RecncVarncPrmPg [RecountButton]";
if (verifyPresent_RecountButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
