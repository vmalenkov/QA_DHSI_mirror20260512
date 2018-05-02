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

public class INV_ReportsPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_ReportsPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InventorySectionLabel")
private WebElement InventorySectionLabel;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InventoryReportsButton")
private WebElement InventoryReportsButton;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010Link")
private WebElement RO0010Link;

public void click_PageTitleLabel(){
PageTitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).click(PageTitleLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PageTitleLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PageTitleLabel(){
if (getElement_PageTitleLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PageTitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PageTitleLabel()==null) return null;
}
PageTitleLabel.isDisplayed();
return PageTitleLabel;
}

public WebElement verifyEnabled_PageTitleLabel() throws Exception {
try{
PageTitleLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PageTitleLabel.isEnabled()) {
throw new Exception("PageTitleLabel is not Enabled");
}
return PageTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PageTitleLabel(){
try{
return waitForObject(this.PAGE, "PageTitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PageTitleLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).perform();
PageTitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_InventorySectionLabel(){
InventorySectionLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_InventorySectionLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(InventorySectionLabel).click(InventorySectionLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_InventorySectionLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InventorySectionLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_InventorySectionLabel(){
return InventorySectionLabel.getText();
}

public void assertText_InventorySectionLabel(String expectedValue){
Assert.assertEquals(expectedValue, InventorySectionLabel.getText());
}

public boolean verifyText_InventorySectionLabel(String expectedValue){
if(InventorySectionLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InventorySectionLabel(String attributeName, String expectedValue){
if(InventorySectionLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InventorySectionLabel(){
if (getElement_InventorySectionLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "InventorySectionLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_InventorySectionLabel()==null) return null;
}
InventorySectionLabel.isDisplayed();
return InventorySectionLabel;
}

public WebElement verifyEnabled_InventorySectionLabel() throws Exception {
try{
InventorySectionLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!InventorySectionLabel.isEnabled()) {
throw new Exception("InventorySectionLabel is not Enabled");
}
return InventorySectionLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InventorySectionLabel(){
try{
return waitForObject(this.PAGE, "InventorySectionLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InventorySectionLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(InventorySectionLabel).perform();
InventorySectionLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_InventoryReportsButton(){
InventoryReportsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_InventoryReportsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(InventoryReportsButton).click(InventoryReportsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_InventoryReportsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InventoryReportsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_InventoryReportsButton(String attributeName, String expectedValue){
if(InventoryReportsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InventoryReportsButton(){
if (getElement_InventoryReportsButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "InventoryReportsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_InventoryReportsButton()==null) return null;
}
InventoryReportsButton.isDisplayed();
return InventoryReportsButton;
}

public WebElement verifyEnabled_InventoryReportsButton() throws Exception {
try{
InventoryReportsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!InventoryReportsButton.isEnabled()) {
throw new Exception("InventoryReportsButton is not Enabled");
}
return InventoryReportsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InventoryReportsButton(){
try{
return waitForObject(this.PAGE, "InventoryReportsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0010Link(){
RO0010Link.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010Link_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010Link).click(RO0010Link).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010Link_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0010Link);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RO0010Link(){
return RO0010Link.getText();
}

public void assertText_RO0010Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0010Link.getText());
}

public boolean verifyText_RO0010Link(String expectedValue){
if(RO0010Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0010Link(String attributeName, String expectedValue){
if(RO0010Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010Link(){
if (getElement_RO0010Link() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010Link()==null) return null;
}
RO0010Link.isDisplayed();
return RO0010Link;
}

public WebElement verifyEnabled_RO0010Link() throws Exception {
try{
RO0010Link.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010Link.isEnabled()) {
throw new Exception("RO0010Link is not Enabled");
}
return RO0010Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010Link(){
try{
return waitForObject(this.PAGE, "RO0010Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0010Link(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010Link).perform();
RO0010Link.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "INV_ReportsPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportsPg [InventorySectionLabel]";
if (verifyPresent_InventorySectionLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportsPg [InventoryReportsButton]";
if (verifyPresent_InventoryReportsButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
