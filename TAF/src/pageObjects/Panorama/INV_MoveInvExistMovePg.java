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

public class INV_MoveInvExistMovePg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_MoveInvExistMovePg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_MoveInvExistMovePg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_MoveInvExistMovePg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPLFromLabel")
private WebElement HPLFromLabel;

@SearchWith (inPage = INV_MoveInvExistMovePg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPLToLink")
private WebElement HPLToLink;

@SearchWith (inPage = INV_MoveInvExistMovePg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReasonToMoveTextBox")
private WebElement ReasonToMoveTextBox;

@SearchWith (inPage = INV_MoveInvExistMovePg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "QTYToMoveLabel")
private WebElement QTYToMoveLabel;

@SearchWith (inPage = INV_MoveInvExistMovePg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PrintButton")
private WebElement PrintButton;

@SearchWith (inPage = INV_MoveInvExistMovePg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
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
ObjectRepository.updateRepository(INV_MoveInvExistMovePg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_MoveInvExistMovePg.PAGE, "PageTitleLabel");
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

public void click_HPLFromLabel(Properties properties){
HPLFromLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPLFromLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HPLFromLabel).click(HPLFromLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPLFromLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HPLFromLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HPLFromLabel(){
return HPLFromLabel.getText();
}

public void assertText_HPLFromLabel(String expectedValue){
Assert.assertEquals(expectedValue, HPLFromLabel.getText());
}

public boolean verifyText_HPLFromLabel(String expectedValue){
if(HPLFromLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPLFromLabel(String attributeName, String expectedValue){
if(HPLFromLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPLFromLabel(WebDriver driver, Properties properties){
if (getElement_HPLFromLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MoveInvExistMovePg.PAGE, "HPLFromLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPLFromLabel(driver, properties)==null) return null;
}
HPLFromLabel.isDisplayed();
return HPLFromLabel;
}

public WebElement verifyEnabled_HPLFromLabel(Properties properties) throws Exception {
try{
HPLFromLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPLFromLabel.isEnabled()) {
throw new Exception("HPLFromLabel is not Enabled");
}
return HPLFromLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPLFromLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MoveInvExistMovePg.PAGE, "HPLFromLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPLFromLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HPLFromLabel).perform();
HPLFromLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPLToLink(Properties properties){
HPLToLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPLToLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HPLToLink).click(HPLToLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPLToLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HPLToLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HPLToLink(){
return HPLToLink.getText();
}

public void assertText_HPLToLink(String expectedValue){
Assert.assertEquals(expectedValue, HPLToLink.getText());
}

public boolean verifyText_HPLToLink(String expectedValue){
if(HPLToLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPLToLink(String attributeName, String expectedValue){
if(HPLToLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPLToLink(WebDriver driver, Properties properties){
if (getElement_HPLToLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MoveInvExistMovePg.PAGE, "HPLToLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPLToLink(driver, properties)==null) return null;
}
HPLToLink.isDisplayed();
return HPLToLink;
}

public WebElement verifyEnabled_HPLToLink(Properties properties) throws Exception {
try{
HPLToLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPLToLink.isEnabled()) {
throw new Exception("HPLToLink is not Enabled");
}
return HPLToLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPLToLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MoveInvExistMovePg.PAGE, "HPLToLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPLToLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HPLToLink).perform();
HPLToLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ReasonToMoveTextBox(String expectedValue, long millis) throws Exception {
ReasonToMoveTextBox.clear();
if(expectedValue.trim().length()>0){
ReasonToMoveTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ReasonToMoveTextBox(Properties properties){
ReasonToMoveTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReasonToMoveTextBox(Properties properties){
ReasonToMoveTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReasonToMoveTextBox(){
return ReasonToMoveTextBox.getAttribute("value");
}

public void assertText_ReasonToMoveTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ReasonToMoveTextBox.getText());
}

public boolean verifyText_ReasonToMoveTextBox(String expectedValue){
if(ReasonToMoveTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReasonToMoveTextBox(String attributeName, String expectedValue){
if(ReasonToMoveTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReasonToMoveTextBox(WebDriver driver, Properties properties){
if (getElement_ReasonToMoveTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MoveInvExistMovePg.PAGE, "ReasonToMoveTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReasonToMoveTextBox(driver, properties)==null) return null;
}
ReasonToMoveTextBox.isDisplayed();
return ReasonToMoveTextBox;
}

public WebElement verifyEnabled_ReasonToMoveTextBox(Properties properties) throws Exception {
try{
ReasonToMoveTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReasonToMoveTextBox.isEnabled()) {
throw new Exception("ReasonToMoveTextBox is not Enabled");
}
return ReasonToMoveTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReasonToMoveTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MoveInvExistMovePg.PAGE, "ReasonToMoveTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReasonToMoveTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReasonToMoveTextBox).perform();
ReasonToMoveTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QTYToMoveLabel(Properties properties){
QTYToMoveLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QTYToMoveLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(QTYToMoveLabel).click(QTYToMoveLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_QTYToMoveLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", QTYToMoveLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_QTYToMoveLabel(){
return QTYToMoveLabel.getText();
}

public void assertText_QTYToMoveLabel(String expectedValue){
Assert.assertEquals(expectedValue, QTYToMoveLabel.getText());
}

public boolean verifyText_QTYToMoveLabel(String expectedValue){
if(QTYToMoveLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_QTYToMoveLabel(String attributeName, String expectedValue){
if(QTYToMoveLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_QTYToMoveLabel(WebDriver driver, Properties properties){
if (getElement_QTYToMoveLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MoveInvExistMovePg.PAGE, "QTYToMoveLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_QTYToMoveLabel(driver, properties)==null) return null;
}
QTYToMoveLabel.isDisplayed();
return QTYToMoveLabel;
}

public WebElement verifyEnabled_QTYToMoveLabel(Properties properties) throws Exception {
try{
QTYToMoveLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!QTYToMoveLabel.isEnabled()) {
throw new Exception("QTYToMoveLabel is not Enabled");
}
return QTYToMoveLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_QTYToMoveLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MoveInvExistMovePg.PAGE, "QTYToMoveLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_QTYToMoveLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(QTYToMoveLabel).perform();
QTYToMoveLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintButton(Properties properties){
PrintButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PrintButton).click(PrintButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintButton(String attributeName, String expectedValue){
if(PrintButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintButton(WebDriver driver, Properties properties){
if (getElement_PrintButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MoveInvExistMovePg.PAGE, "PrintButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PrintButton(driver, properties)==null) return null;
}
PrintButton.isDisplayed();
return PrintButton;
}

public WebElement verifyEnabled_PrintButton(Properties properties) throws Exception {
try{
PrintButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PrintButton.isEnabled()) {
throw new Exception("PrintButton is not Enabled");
}
return PrintButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MoveInvExistMovePg.PAGE, "PrintButton");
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
ObjectRepository.updateRepository(INV_MoveInvExistMovePg.PAGE, "CancelButton");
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
return waitForObject(driver, properties, INV_MoveInvExistMovePg.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_MoveInvExistMovePg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MoveInvExistMovePg [HPLFromLabel]";
if (verifyPresent_HPLFromLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MoveInvExistMovePg [HPLToLink]";
if (verifyPresent_HPLToLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MoveInvExistMovePg [ReasonToMoveTextBox]";
if (verifyPresent_ReasonToMoveTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MoveInvExistMovePg [QTYToMoveLabel]";
if (verifyPresent_QTYToMoveLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MoveInvExistMovePg [PrintButton]";
if (verifyPresent_PrintButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MoveInvExistMovePg [CancelButton]";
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
