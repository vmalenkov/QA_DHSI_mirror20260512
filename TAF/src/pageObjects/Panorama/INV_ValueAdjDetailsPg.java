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

public class INV_ValueAdjDetailsPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_ValueAdjDetailsPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_ValueAdjDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_ValueAdjDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GrossAdjustmentAmountTextBox")
private WebElement GrossAdjustmentAmountTextBox;

@SearchWith (inPage = INV_ValueAdjDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddAttachmentButton")
private WebElement AddAttachmentButton;

@SearchWith (inPage = INV_ValueAdjDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdjustWeightedAverageCostButton")
private WebElement AdjustWeightedAverageCostButton;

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
ObjectRepository.updateRepository(INV_ValueAdjDetailsPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_ValueAdjDetailsPg.PAGE, "PageTitleLabel");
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

public void fill_GrossAdjustmentAmountTextBox(String expectedValue, long millis) throws Exception {
GrossAdjustmentAmountTextBox.clear();
if(expectedValue.trim().length()>0){
GrossAdjustmentAmountTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_GrossAdjustmentAmountTextBox(Properties properties){
GrossAdjustmentAmountTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GrossAdjustmentAmountTextBox(Properties properties){
GrossAdjustmentAmountTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_GrossAdjustmentAmountTextBox(){
return GrossAdjustmentAmountTextBox.getAttribute("value");
}

public void assertText_GrossAdjustmentAmountTextBox(String expectedValue){
Assert.assertEquals(expectedValue, GrossAdjustmentAmountTextBox.getText());
}

public boolean verifyText_GrossAdjustmentAmountTextBox(String expectedValue){
if(GrossAdjustmentAmountTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_GrossAdjustmentAmountTextBox(String attributeName, String expectedValue){
if(GrossAdjustmentAmountTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GrossAdjustmentAmountTextBox(WebDriver driver, Properties properties){
if (getElement_GrossAdjustmentAmountTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ValueAdjDetailsPg.PAGE, "GrossAdjustmentAmountTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GrossAdjustmentAmountTextBox(driver, properties)==null) return null;
}
GrossAdjustmentAmountTextBox.isDisplayed();
return GrossAdjustmentAmountTextBox;
}

public WebElement verifyEnabled_GrossAdjustmentAmountTextBox(Properties properties) throws Exception {
try{
GrossAdjustmentAmountTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GrossAdjustmentAmountTextBox.isEnabled()) {
throw new Exception("GrossAdjustmentAmountTextBox is not Enabled");
}
return GrossAdjustmentAmountTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GrossAdjustmentAmountTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ValueAdjDetailsPg.PAGE, "GrossAdjustmentAmountTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_GrossAdjustmentAmountTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GrossAdjustmentAmountTextBox).perform();
GrossAdjustmentAmountTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAttachmentButton(Properties properties){
AddAttachmentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAttachmentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddAttachmentButton).click(AddAttachmentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAttachmentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddAttachmentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddAttachmentButton(String attributeName, String expectedValue){
if(AddAttachmentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddAttachmentButton(WebDriver driver, Properties properties){
if (getElement_AddAttachmentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ValueAdjDetailsPg.PAGE, "AddAttachmentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddAttachmentButton(driver, properties)==null) return null;
}
AddAttachmentButton.isDisplayed();
return AddAttachmentButton;
}

public WebElement verifyEnabled_AddAttachmentButton(Properties properties) throws Exception {
try{
AddAttachmentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddAttachmentButton.isEnabled()) {
throw new Exception("AddAttachmentButton is not Enabled");
}
return AddAttachmentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddAttachmentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ValueAdjDetailsPg.PAGE, "AddAttachmentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AdjustWeightedAverageCostButton(Properties properties){
AdjustWeightedAverageCostButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdjustWeightedAverageCostButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdjustWeightedAverageCostButton).click(AdjustWeightedAverageCostButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdjustWeightedAverageCostButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AdjustWeightedAverageCostButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AdjustWeightedAverageCostButton(String attributeName, String expectedValue){
if(AdjustWeightedAverageCostButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdjustWeightedAverageCostButton(WebDriver driver, Properties properties){
if (getElement_AdjustWeightedAverageCostButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ValueAdjDetailsPg.PAGE, "AdjustWeightedAverageCostButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdjustWeightedAverageCostButton(driver, properties)==null) return null;
}
AdjustWeightedAverageCostButton.isDisplayed();
return AdjustWeightedAverageCostButton;
}

public WebElement verifyEnabled_AdjustWeightedAverageCostButton(Properties properties) throws Exception {
try{
AdjustWeightedAverageCostButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdjustWeightedAverageCostButton.isEnabled()) {
throw new Exception("AdjustWeightedAverageCostButton is not Enabled");
}
return AdjustWeightedAverageCostButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdjustWeightedAverageCostButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ValueAdjDetailsPg.PAGE, "AdjustWeightedAverageCostButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_ValueAdjDetailsPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ValueAdjDetailsPg [GrossAdjustmentAmountTextBox]";
if (verifyPresent_GrossAdjustmentAmountTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ValueAdjDetailsPg [AddAttachmentButton]";
if (verifyPresent_AddAttachmentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ValueAdjDetailsPg [AdjustWeightedAverageCostButton]";
if (verifyPresent_AdjustWeightedAverageCostButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
