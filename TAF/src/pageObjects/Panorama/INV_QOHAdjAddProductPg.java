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

public class INV_QOHAdjAddProductPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_QOHAdjAddProductPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_QOHAdjAddProductPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_QOHAdjAddProductPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LotNumberRow1DropDown")
private WebElement LotNumberRow1DropDown;

@SearchWith (inPage = INV_QOHAdjAddProductPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPLRow1DropDown")
private WebElement HPLRow1DropDown;

@SearchWith (inPage = INV_QOHAdjAddProductPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "QtyToHPLRow1TextBox")
private WebElement QtyToHPLRow1TextBox;

@SearchWith (inPage = INV_QOHAdjAddProductPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ConfirmButton")
private WebElement ConfirmButton;

@SearchWith (inPage = INV_QOHAdjAddProductPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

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
ObjectRepository.updateRepository(INV_QOHAdjAddProductPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_QOHAdjAddProductPg.PAGE, "PageTitleLabel");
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

public boolean verifyAttribute_LotNumberRow1DropDown(String attributeName, String expectedValue){
if(LotNumberRow1DropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotNumberRow1DropDown(WebDriver driver, Properties properties){
if (getElement_LotNumberRow1DropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_QOHAdjAddProductPg.PAGE, "LotNumberRow1DropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LotNumberRow1DropDown(driver, properties)==null) return null;
}
LotNumberRow1DropDown.isDisplayed();
return LotNumberRow1DropDown;
}

public WebElement verifyEnabled_LotNumberRow1DropDown(Properties properties) throws Exception {
try{
LotNumberRow1DropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LotNumberRow1DropDown.isEnabled()) {
throw new Exception("LotNumberRow1DropDown is not Enabled");
}
return LotNumberRow1DropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LotNumberRow1DropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_QOHAdjAddProductPg.PAGE, "LotNumberRow1DropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_LotNumberRow1DropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (LotNumberRow1DropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_LotNumberRow1DropDown(String inputdata, Properties properties){
new Select (LotNumberRow1DropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_LotNumberRow1DropDown(){
return new Select (LotNumberRow1DropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_LotNumberRow1DropDown(){
return new Select (LotNumberRow1DropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_HPLRow1DropDown(String attributeName, String expectedValue){
if(HPLRow1DropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPLRow1DropDown(WebDriver driver, Properties properties){
if (getElement_HPLRow1DropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_QOHAdjAddProductPg.PAGE, "HPLRow1DropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPLRow1DropDown(driver, properties)==null) return null;
}
HPLRow1DropDown.isDisplayed();
return HPLRow1DropDown;
}

public WebElement verifyEnabled_HPLRow1DropDown(Properties properties) throws Exception {
try{
HPLRow1DropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPLRow1DropDown.isEnabled()) {
throw new Exception("HPLRow1DropDown is not Enabled");
}
return HPLRow1DropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPLRow1DropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_QOHAdjAddProductPg.PAGE, "HPLRow1DropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPLRow1DropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (HPLRow1DropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_HPLRow1DropDown(String inputdata, Properties properties){
new Select (HPLRow1DropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_HPLRow1DropDown(){
return new Select (HPLRow1DropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_HPLRow1DropDown(){
return new Select (HPLRow1DropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_QtyToHPLRow1TextBox(String expectedValue, long millis) throws Exception {
QtyToHPLRow1TextBox.clear();
if(expectedValue.trim().length()>0){
QtyToHPLRow1TextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_QtyToHPLRow1TextBox(Properties properties){
QtyToHPLRow1TextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QtyToHPLRow1TextBox(Properties properties){
QtyToHPLRow1TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_QtyToHPLRow1TextBox(){
return QtyToHPLRow1TextBox.getAttribute("value");
}

public void assertText_QtyToHPLRow1TextBox(String expectedValue){
Assert.assertEquals(expectedValue, QtyToHPLRow1TextBox.getText());
}

public boolean verifyText_QtyToHPLRow1TextBox(String expectedValue){
if(QtyToHPLRow1TextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_QtyToHPLRow1TextBox(String attributeName, String expectedValue){
if(QtyToHPLRow1TextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_QtyToHPLRow1TextBox(WebDriver driver, Properties properties){
if (getElement_QtyToHPLRow1TextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_QOHAdjAddProductPg.PAGE, "QtyToHPLRow1TextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_QtyToHPLRow1TextBox(driver, properties)==null) return null;
}
QtyToHPLRow1TextBox.isDisplayed();
return QtyToHPLRow1TextBox;
}

public WebElement verifyEnabled_QtyToHPLRow1TextBox(Properties properties) throws Exception {
try{
QtyToHPLRow1TextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!QtyToHPLRow1TextBox.isEnabled()) {
throw new Exception("QtyToHPLRow1TextBox is not Enabled");
}
return QtyToHPLRow1TextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_QtyToHPLRow1TextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_QOHAdjAddProductPg.PAGE, "QtyToHPLRow1TextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_QtyToHPLRow1TextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(QtyToHPLRow1TextBox).perform();
QtyToHPLRow1TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmButton(Properties properties){
ConfirmButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConfirmButton).click(ConfirmButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ConfirmButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ConfirmButton(String attributeName, String expectedValue){
if(ConfirmButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConfirmButton(WebDriver driver, Properties properties){
if (getElement_ConfirmButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_QOHAdjAddProductPg.PAGE, "ConfirmButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ConfirmButton(driver, properties)==null) return null;
}
ConfirmButton.isDisplayed();
return ConfirmButton;
}

public WebElement verifyEnabled_ConfirmButton(Properties properties) throws Exception {
try{
ConfirmButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ConfirmButton.isEnabled()) {
throw new Exception("ConfirmButton is not Enabled");
}
return ConfirmButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConfirmButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_QOHAdjAddProductPg.PAGE, "ConfirmButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelButton(Properties properties){
CancelButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancelButton).click(CancelButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelButton(String attributeName, String expectedValue){
if(CancelButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelButton(WebDriver driver, Properties properties){
if (getElement_CancelButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_QOHAdjAddProductPg.PAGE, "CancelButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CancelButton(driver, properties)==null) return null;
}
CancelButton.isDisplayed();
return CancelButton;
}

public WebElement verifyEnabled_CancelButton(Properties properties) throws Exception {
try{
CancelButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CancelButton.isEnabled()) {
throw new Exception("CancelButton is not Enabled");
}
return CancelButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_QOHAdjAddProductPg.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_QOHAdjAddProductPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_QOHAdjAddProductPg [LotNumberRow1DropDown]";
if (verifyPresent_LotNumberRow1DropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_QOHAdjAddProductPg [HPLRow1DropDown]";
if (verifyPresent_HPLRow1DropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_QOHAdjAddProductPg [QtyToHPLRow1TextBox]";
if (verifyPresent_QtyToHPLRow1TextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_QOHAdjAddProductPg [ConfirmButton]";
if (verifyPresent_ConfirmButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_QOHAdjAddProductPg [CancelButton]";
if (verifyPresent_CancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
