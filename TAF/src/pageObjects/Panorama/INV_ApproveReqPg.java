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

public class INV_ApproveReqPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_ApproveReqPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReqIDLabel")
private WebElement ReqIDLabel;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReqTypeLabel")
private WebElement ReqTypeLabel;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipToHPLabel")
private WebElement ShipToHPLabel;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequstorReqDateLabel")
private WebElement RequstorReqDateLabel;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PickDateYTextBox")
private WebElement PickDateYTextBox;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PickDateMTextBox")
private WebElement PickDateMTextBox;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PickDateDTextBox")
private WebElement PickDateDTextBox;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequiredDeliveryDropDown")
private WebElement RequiredDeliveryDropDown;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PreferredDeliveryMethodDropDown")
private WebElement PreferredDeliveryMethodDropDown;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipFromHPLabel")
private WebElement ShipFromHPLabel;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReqStatusLabel")
private WebElement ReqStatusLabel;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectAllButton")
private WebElement SelectAllButton;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeselectAllButton")
private WebElement DeselectAllButton;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddLineItemButton")
private WebElement AddLineItemButton;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelLineItemButton")
private WebElement CancelLineItemButton;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DenyLineItemButton")
private WebElement DenyLineItemButton;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AssignLotsHPLsButton")
private WebElement AssignLotsHPLsButton;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstLIStatusLabel")
private WebElement FirstLIStatusLabel;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstLIApprovedQTYTextBox")
private WebElement FirstLIApprovedQTYTextBox;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstLineItemCheckBox")
private WebElement FirstLineItemCheckBox;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveReqButton")
private WebElement SaveReqButton;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ApproveReqButton")
private WebElement ApproveReqButton;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ApproveAndPickButton")
private WebElement ApproveAndPickButton;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DenyReqButton")
private WebElement DenyReqButton;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelReqButton")
private WebElement CancelReqButton;

@SearchWith (inPage = INV_ApproveReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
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
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "PageTitleLabel");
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

public void click_ReqIDLabel(Properties properties){
ReqIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReqIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReqIDLabel).click(ReqIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReqIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReqIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReqIDLabel(){
return ReqIDLabel.getText();
}

public void assertText_ReqIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReqIDLabel.getText());
}

public boolean verifyText_ReqIDLabel(String expectedValue){
if(ReqIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReqIDLabel(String attributeName, String expectedValue){
if(ReqIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReqIDLabel(WebDriver driver, Properties properties){
if (getElement_ReqIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "ReqIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReqIDLabel(driver, properties)==null) return null;
}
ReqIDLabel.isDisplayed();
return ReqIDLabel;
}

public WebElement verifyEnabled_ReqIDLabel(Properties properties) throws Exception {
try{
ReqIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReqIDLabel.isEnabled()) {
throw new Exception("ReqIDLabel is not Enabled");
}
return ReqIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReqIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "ReqIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReqIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReqIDLabel).perform();
ReqIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReqTypeLabel(Properties properties){
ReqTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReqTypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReqTypeLabel).click(ReqTypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReqTypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReqTypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReqTypeLabel(){
return ReqTypeLabel.getText();
}

public void assertText_ReqTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReqTypeLabel.getText());
}

public boolean verifyText_ReqTypeLabel(String expectedValue){
if(ReqTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReqTypeLabel(String attributeName, String expectedValue){
if(ReqTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReqTypeLabel(WebDriver driver, Properties properties){
if (getElement_ReqTypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "ReqTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReqTypeLabel(driver, properties)==null) return null;
}
ReqTypeLabel.isDisplayed();
return ReqTypeLabel;
}

public WebElement verifyEnabled_ReqTypeLabel(Properties properties) throws Exception {
try{
ReqTypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReqTypeLabel.isEnabled()) {
throw new Exception("ReqTypeLabel is not Enabled");
}
return ReqTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReqTypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "ReqTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReqTypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReqTypeLabel).perform();
ReqTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPLabel(Properties properties){
ShipToHPLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToHPLabel).click(ShipToHPLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipToHPLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ShipToHPLabel(){
return ShipToHPLabel.getText();
}

public void assertText_ShipToHPLabel(String expectedValue){
Assert.assertEquals(expectedValue, ShipToHPLabel.getText());
}

public boolean verifyText_ShipToHPLabel(String expectedValue){
if(ShipToHPLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShipToHPLabel(String attributeName, String expectedValue){
if(ShipToHPLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipToHPLabel(WebDriver driver, Properties properties){
if (getElement_ShipToHPLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "ShipToHPLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShipToHPLabel(driver, properties)==null) return null;
}
ShipToHPLabel.isDisplayed();
return ShipToHPLabel;
}

public WebElement verifyEnabled_ShipToHPLabel(Properties properties) throws Exception {
try{
ShipToHPLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShipToHPLabel.isEnabled()) {
throw new Exception("ShipToHPLabel is not Enabled");
}
return ShipToHPLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipToHPLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "ShipToHPLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipToHPLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToHPLabel).perform();
ShipToHPLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequstorReqDateLabel(Properties properties){
RequstorReqDateLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequstorReqDateLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequstorReqDateLabel).click(RequstorReqDateLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequstorReqDateLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RequstorReqDateLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RequstorReqDateLabel(){
return RequstorReqDateLabel.getText();
}

public void assertText_RequstorReqDateLabel(String expectedValue){
Assert.assertEquals(expectedValue, RequstorReqDateLabel.getText());
}

public boolean verifyText_RequstorReqDateLabel(String expectedValue){
if(RequstorReqDateLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequstorReqDateLabel(String attributeName, String expectedValue){
if(RequstorReqDateLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequstorReqDateLabel(WebDriver driver, Properties properties){
if (getElement_RequstorReqDateLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "RequstorReqDateLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RequstorReqDateLabel(driver, properties)==null) return null;
}
RequstorReqDateLabel.isDisplayed();
return RequstorReqDateLabel;
}

public WebElement verifyEnabled_RequstorReqDateLabel(Properties properties) throws Exception {
try{
RequstorReqDateLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RequstorReqDateLabel.isEnabled()) {
throw new Exception("RequstorReqDateLabel is not Enabled");
}
return RequstorReqDateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequstorReqDateLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "RequstorReqDateLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequstorReqDateLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequstorReqDateLabel).perform();
RequstorReqDateLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PickDateYTextBox(String expectedValue, long millis) throws Exception {
PickDateYTextBox.clear();
if(expectedValue.trim().length()>0){
PickDateYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PickDateYTextBox(Properties properties){
PickDateYTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PickDateYTextBox(Properties properties){
PickDateYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PickDateYTextBox(){
return PickDateYTextBox.getAttribute("value");
}

public void assertText_PickDateYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PickDateYTextBox.getText());
}

public boolean verifyText_PickDateYTextBox(String expectedValue){
if(PickDateYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PickDateYTextBox(String attributeName, String expectedValue){
if(PickDateYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PickDateYTextBox(WebDriver driver, Properties properties){
if (getElement_PickDateYTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "PickDateYTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PickDateYTextBox(driver, properties)==null) return null;
}
PickDateYTextBox.isDisplayed();
return PickDateYTextBox;
}

public WebElement verifyEnabled_PickDateYTextBox(Properties properties) throws Exception {
try{
PickDateYTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PickDateYTextBox.isEnabled()) {
throw new Exception("PickDateYTextBox is not Enabled");
}
return PickDateYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PickDateYTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "PickDateYTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PickDateYTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PickDateYTextBox).perform();
PickDateYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PickDateMTextBox(String expectedValue, long millis) throws Exception {
PickDateMTextBox.clear();
if(expectedValue.trim().length()>0){
PickDateMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PickDateMTextBox(Properties properties){
PickDateMTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PickDateMTextBox(Properties properties){
PickDateMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PickDateMTextBox(){
return PickDateMTextBox.getAttribute("value");
}

public void assertText_PickDateMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PickDateMTextBox.getText());
}

public boolean verifyText_PickDateMTextBox(String expectedValue){
if(PickDateMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PickDateMTextBox(String attributeName, String expectedValue){
if(PickDateMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PickDateMTextBox(WebDriver driver, Properties properties){
if (getElement_PickDateMTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "PickDateMTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PickDateMTextBox(driver, properties)==null) return null;
}
PickDateMTextBox.isDisplayed();
return PickDateMTextBox;
}

public WebElement verifyEnabled_PickDateMTextBox(Properties properties) throws Exception {
try{
PickDateMTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PickDateMTextBox.isEnabled()) {
throw new Exception("PickDateMTextBox is not Enabled");
}
return PickDateMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PickDateMTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "PickDateMTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PickDateMTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PickDateMTextBox).perform();
PickDateMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PickDateDTextBox(String expectedValue, long millis) throws Exception {
PickDateDTextBox.clear();
if(expectedValue.trim().length()>0){
PickDateDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PickDateDTextBox(Properties properties){
PickDateDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PickDateDTextBox(Properties properties){
PickDateDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PickDateDTextBox(){
return PickDateDTextBox.getAttribute("value");
}

public void assertText_PickDateDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PickDateDTextBox.getText());
}

public boolean verifyText_PickDateDTextBox(String expectedValue){
if(PickDateDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PickDateDTextBox(String attributeName, String expectedValue){
if(PickDateDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PickDateDTextBox(WebDriver driver, Properties properties){
if (getElement_PickDateDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "PickDateDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PickDateDTextBox(driver, properties)==null) return null;
}
PickDateDTextBox.isDisplayed();
return PickDateDTextBox;
}

public WebElement verifyEnabled_PickDateDTextBox(Properties properties) throws Exception {
try{
PickDateDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PickDateDTextBox.isEnabled()) {
throw new Exception("PickDateDTextBox is not Enabled");
}
return PickDateDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PickDateDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "PickDateDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PickDateDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PickDateDTextBox).perform();
PickDateDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RequiredDeliveryDropDown(String attributeName, String expectedValue){
if(RequiredDeliveryDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequiredDeliveryDropDown(WebDriver driver, Properties properties){
if (getElement_RequiredDeliveryDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "RequiredDeliveryDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RequiredDeliveryDropDown(driver, properties)==null) return null;
}
RequiredDeliveryDropDown.isDisplayed();
return RequiredDeliveryDropDown;
}

public WebElement verifyEnabled_RequiredDeliveryDropDown(Properties properties) throws Exception {
try{
RequiredDeliveryDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RequiredDeliveryDropDown.isEnabled()) {
throw new Exception("RequiredDeliveryDropDown is not Enabled");
}
return RequiredDeliveryDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequiredDeliveryDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "RequiredDeliveryDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RequiredDeliveryDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (RequiredDeliveryDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_RequiredDeliveryDropDown(String inputdata, Properties properties){
new Select (RequiredDeliveryDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_RequiredDeliveryDropDown(){
return new Select (RequiredDeliveryDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_RequiredDeliveryDropDown(){
return new Select (RequiredDeliveryDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_PreferredDeliveryMethodDropDown(String attributeName, String expectedValue){
if(PreferredDeliveryMethodDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PreferredDeliveryMethodDropDown(WebDriver driver, Properties properties){
if (getElement_PreferredDeliveryMethodDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "PreferredDeliveryMethodDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PreferredDeliveryMethodDropDown(driver, properties)==null) return null;
}
PreferredDeliveryMethodDropDown.isDisplayed();
return PreferredDeliveryMethodDropDown;
}

public WebElement verifyEnabled_PreferredDeliveryMethodDropDown(Properties properties) throws Exception {
try{
PreferredDeliveryMethodDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PreferredDeliveryMethodDropDown.isEnabled()) {
throw new Exception("PreferredDeliveryMethodDropDown is not Enabled");
}
return PreferredDeliveryMethodDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PreferredDeliveryMethodDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "PreferredDeliveryMethodDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PreferredDeliveryMethodDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (PreferredDeliveryMethodDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_PreferredDeliveryMethodDropDown(String inputdata, Properties properties){
new Select (PreferredDeliveryMethodDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PreferredDeliveryMethodDropDown(){
return new Select (PreferredDeliveryMethodDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PreferredDeliveryMethodDropDown(){
return new Select (PreferredDeliveryMethodDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_ShipFromHPLabel(Properties properties){
ShipFromHPLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipFromHPLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipFromHPLabel).click(ShipFromHPLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipFromHPLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipFromHPLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ShipFromHPLabel(){
return ShipFromHPLabel.getText();
}

public void assertText_ShipFromHPLabel(String expectedValue){
Assert.assertEquals(expectedValue, ShipFromHPLabel.getText());
}

public boolean verifyText_ShipFromHPLabel(String expectedValue){
if(ShipFromHPLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShipFromHPLabel(String attributeName, String expectedValue){
if(ShipFromHPLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipFromHPLabel(WebDriver driver, Properties properties){
if (getElement_ShipFromHPLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "ShipFromHPLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShipFromHPLabel(driver, properties)==null) return null;
}
ShipFromHPLabel.isDisplayed();
return ShipFromHPLabel;
}

public WebElement verifyEnabled_ShipFromHPLabel(Properties properties) throws Exception {
try{
ShipFromHPLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShipFromHPLabel.isEnabled()) {
throw new Exception("ShipFromHPLabel is not Enabled");
}
return ShipFromHPLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipFromHPLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "ShipFromHPLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipFromHPLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipFromHPLabel).perform();
ShipFromHPLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReqStatusLabel(Properties properties){
ReqStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReqStatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReqStatusLabel).click(ReqStatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReqStatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReqStatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReqStatusLabel(){
return ReqStatusLabel.getText();
}

public void assertText_ReqStatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReqStatusLabel.getText());
}

public boolean verifyText_ReqStatusLabel(String expectedValue){
if(ReqStatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReqStatusLabel(String attributeName, String expectedValue){
if(ReqStatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReqStatusLabel(WebDriver driver, Properties properties){
if (getElement_ReqStatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "ReqStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReqStatusLabel(driver, properties)==null) return null;
}
ReqStatusLabel.isDisplayed();
return ReqStatusLabel;
}

public WebElement verifyEnabled_ReqStatusLabel(Properties properties) throws Exception {
try{
ReqStatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReqStatusLabel.isEnabled()) {
throw new Exception("ReqStatusLabel is not Enabled");
}
return ReqStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReqStatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "ReqStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReqStatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReqStatusLabel).perform();
ReqStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectAllButton(Properties properties){
SelectAllButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectAllButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SelectAllButton).click(SelectAllButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectAllButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SelectAllButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SelectAllButton(String attributeName, String expectedValue){
if(SelectAllButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectAllButton(WebDriver driver, Properties properties){
if (getElement_SelectAllButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "SelectAllButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectAllButton(driver, properties)==null) return null;
}
SelectAllButton.isDisplayed();
return SelectAllButton;
}

public WebElement verifyEnabled_SelectAllButton(Properties properties) throws Exception {
try{
SelectAllButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectAllButton.isEnabled()) {
throw new Exception("SelectAllButton is not Enabled");
}
return SelectAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectAllButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "SelectAllButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DeselectAllButton(Properties properties){
DeselectAllButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeselectAllButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DeselectAllButton).click(DeselectAllButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeselectAllButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeselectAllButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeselectAllButton(String attributeName, String expectedValue){
if(DeselectAllButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeselectAllButton(WebDriver driver, Properties properties){
if (getElement_DeselectAllButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "DeselectAllButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DeselectAllButton(driver, properties)==null) return null;
}
DeselectAllButton.isDisplayed();
return DeselectAllButton;
}

public WebElement verifyEnabled_DeselectAllButton(Properties properties) throws Exception {
try{
DeselectAllButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DeselectAllButton.isEnabled()) {
throw new Exception("DeselectAllButton is not Enabled");
}
return DeselectAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeselectAllButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "DeselectAllButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddLineItemButton(Properties properties){
AddLineItemButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddLineItemButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddLineItemButton).click(AddLineItemButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddLineItemButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddLineItemButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddLineItemButton(String attributeName, String expectedValue){
if(AddLineItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddLineItemButton(WebDriver driver, Properties properties){
if (getElement_AddLineItemButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "AddLineItemButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddLineItemButton(driver, properties)==null) return null;
}
AddLineItemButton.isDisplayed();
return AddLineItemButton;
}

public WebElement verifyEnabled_AddLineItemButton(Properties properties) throws Exception {
try{
AddLineItemButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddLineItemButton.isEnabled()) {
throw new Exception("AddLineItemButton is not Enabled");
}
return AddLineItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddLineItemButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "AddLineItemButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelLineItemButton(Properties properties){
CancelLineItemButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelLineItemButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancelLineItemButton).click(CancelLineItemButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelLineItemButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelLineItemButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelLineItemButton(String attributeName, String expectedValue){
if(CancelLineItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelLineItemButton(WebDriver driver, Properties properties){
if (getElement_CancelLineItemButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "CancelLineItemButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CancelLineItemButton(driver, properties)==null) return null;
}
CancelLineItemButton.isDisplayed();
return CancelLineItemButton;
}

public WebElement verifyEnabled_CancelLineItemButton(Properties properties) throws Exception {
try{
CancelLineItemButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CancelLineItemButton.isEnabled()) {
throw new Exception("CancelLineItemButton is not Enabled");
}
return CancelLineItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelLineItemButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "CancelLineItemButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DenyLineItemButton(Properties properties){
DenyLineItemButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DenyLineItemButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DenyLineItemButton).click(DenyLineItemButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DenyLineItemButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DenyLineItemButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DenyLineItemButton(String attributeName, String expectedValue){
if(DenyLineItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DenyLineItemButton(WebDriver driver, Properties properties){
if (getElement_DenyLineItemButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "DenyLineItemButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DenyLineItemButton(driver, properties)==null) return null;
}
DenyLineItemButton.isDisplayed();
return DenyLineItemButton;
}

public WebElement verifyEnabled_DenyLineItemButton(Properties properties) throws Exception {
try{
DenyLineItemButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DenyLineItemButton.isEnabled()) {
throw new Exception("DenyLineItemButton is not Enabled");
}
return DenyLineItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DenyLineItemButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "DenyLineItemButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AssignLotsHPLsButton(Properties properties){
AssignLotsHPLsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AssignLotsHPLsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AssignLotsHPLsButton).click(AssignLotsHPLsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AssignLotsHPLsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AssignLotsHPLsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AssignLotsHPLsButton(String attributeName, String expectedValue){
if(AssignLotsHPLsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AssignLotsHPLsButton(WebDriver driver, Properties properties){
if (getElement_AssignLotsHPLsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "AssignLotsHPLsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AssignLotsHPLsButton(driver, properties)==null) return null;
}
AssignLotsHPLsButton.isDisplayed();
return AssignLotsHPLsButton;
}

public WebElement verifyEnabled_AssignLotsHPLsButton(Properties properties) throws Exception {
try{
AssignLotsHPLsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AssignLotsHPLsButton.isEnabled()) {
throw new Exception("AssignLotsHPLsButton is not Enabled");
}
return AssignLotsHPLsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AssignLotsHPLsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "AssignLotsHPLsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_FirstLIStatusLabel(Properties properties){
FirstLIStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstLIStatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FirstLIStatusLabel).click(FirstLIStatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstLIStatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FirstLIStatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FirstLIStatusLabel(){
return FirstLIStatusLabel.getText();
}

public void assertText_FirstLIStatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, FirstLIStatusLabel.getText());
}

public boolean verifyText_FirstLIStatusLabel(String expectedValue){
if(FirstLIStatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FirstLIStatusLabel(String attributeName, String expectedValue){
if(FirstLIStatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstLIStatusLabel(WebDriver driver, Properties properties){
if (getElement_FirstLIStatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "FirstLIStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FirstLIStatusLabel(driver, properties)==null) return null;
}
FirstLIStatusLabel.isDisplayed();
return FirstLIStatusLabel;
}

public WebElement verifyEnabled_FirstLIStatusLabel(Properties properties) throws Exception {
try{
FirstLIStatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FirstLIStatusLabel.isEnabled()) {
throw new Exception("FirstLIStatusLabel is not Enabled");
}
return FirstLIStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstLIStatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "FirstLIStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FirstLIStatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FirstLIStatusLabel).perform();
FirstLIStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_FirstLIApprovedQTYTextBox(String expectedValue, long millis) throws Exception {
FirstLIApprovedQTYTextBox.clear();
if(expectedValue.trim().length()>0){
FirstLIApprovedQTYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_FirstLIApprovedQTYTextBox(Properties properties){
FirstLIApprovedQTYTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstLIApprovedQTYTextBox(Properties properties){
FirstLIApprovedQTYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FirstLIApprovedQTYTextBox(){
return FirstLIApprovedQTYTextBox.getAttribute("value");
}

public void assertText_FirstLIApprovedQTYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, FirstLIApprovedQTYTextBox.getText());
}

public boolean verifyText_FirstLIApprovedQTYTextBox(String expectedValue){
if(FirstLIApprovedQTYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FirstLIApprovedQTYTextBox(String attributeName, String expectedValue){
if(FirstLIApprovedQTYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstLIApprovedQTYTextBox(WebDriver driver, Properties properties){
if (getElement_FirstLIApprovedQTYTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "FirstLIApprovedQTYTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FirstLIApprovedQTYTextBox(driver, properties)==null) return null;
}
FirstLIApprovedQTYTextBox.isDisplayed();
return FirstLIApprovedQTYTextBox;
}

public WebElement verifyEnabled_FirstLIApprovedQTYTextBox(Properties properties) throws Exception {
try{
FirstLIApprovedQTYTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FirstLIApprovedQTYTextBox.isEnabled()) {
throw new Exception("FirstLIApprovedQTYTextBox is not Enabled");
}
return FirstLIApprovedQTYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstLIApprovedQTYTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "FirstLIApprovedQTYTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FirstLIApprovedQTYTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FirstLIApprovedQTYTextBox).perform();
FirstLIApprovedQTYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_FirstLineItemCheckBox(String attributeName, String expectedValue){
if(FirstLineItemCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstLineItemCheckBox(WebDriver driver, Properties properties){
if (getElement_FirstLineItemCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "FirstLineItemCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FirstLineItemCheckBox(driver, properties)==null) return null;
}
FirstLineItemCheckBox.isDisplayed();
return FirstLineItemCheckBox;
}

public WebElement verifyEnabled_FirstLineItemCheckBox(Properties properties) throws Exception {
try{
FirstLineItemCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FirstLineItemCheckBox.isEnabled()) {
throw new Exception("FirstLineItemCheckBox is not Enabled");
}
return FirstLineItemCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstLineItemCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "FirstLineItemCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_FirstLineItemCheckBox(Properties properties){
if(!FirstLineItemCheckBox.isSelected()){
FirstLineItemCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_FirstLineItemCheckBox(Properties properties){
if(FirstLineItemCheckBox.isSelected()){
FirstLineItemCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_FirstLineItemCheckBox(){
return FirstLineItemCheckBox.isSelected();
}

public void click_SaveReqButton(Properties properties){
SaveReqButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveReqButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveReqButton).click(SaveReqButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveReqButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveReqButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveReqButton(String attributeName, String expectedValue){
if(SaveReqButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveReqButton(WebDriver driver, Properties properties){
if (getElement_SaveReqButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "SaveReqButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveReqButton(driver, properties)==null) return null;
}
SaveReqButton.isDisplayed();
return SaveReqButton;
}

public WebElement verifyEnabled_SaveReqButton(Properties properties) throws Exception {
try{
SaveReqButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveReqButton.isEnabled()) {
throw new Exception("SaveReqButton is not Enabled");
}
return SaveReqButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveReqButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "SaveReqButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ApproveReqButton(Properties properties){
ApproveReqButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApproveReqButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ApproveReqButton).click(ApproveReqButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApproveReqButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApproveReqButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApproveReqButton(String attributeName, String expectedValue){
if(ApproveReqButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApproveReqButton(WebDriver driver, Properties properties){
if (getElement_ApproveReqButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "ApproveReqButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ApproveReqButton(driver, properties)==null) return null;
}
ApproveReqButton.isDisplayed();
return ApproveReqButton;
}

public WebElement verifyEnabled_ApproveReqButton(Properties properties) throws Exception {
try{
ApproveReqButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ApproveReqButton.isEnabled()) {
throw new Exception("ApproveReqButton is not Enabled");
}
return ApproveReqButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ApproveReqButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "ApproveReqButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ApproveAndPickButton(Properties properties){
ApproveAndPickButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApproveAndPickButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ApproveAndPickButton).click(ApproveAndPickButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApproveAndPickButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApproveAndPickButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApproveAndPickButton(String attributeName, String expectedValue){
if(ApproveAndPickButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApproveAndPickButton(WebDriver driver, Properties properties){
if (getElement_ApproveAndPickButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "ApproveAndPickButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ApproveAndPickButton(driver, properties)==null) return null;
}
ApproveAndPickButton.isDisplayed();
return ApproveAndPickButton;
}

public WebElement verifyEnabled_ApproveAndPickButton(Properties properties) throws Exception {
try{
ApproveAndPickButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ApproveAndPickButton.isEnabled()) {
throw new Exception("ApproveAndPickButton is not Enabled");
}
return ApproveAndPickButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ApproveAndPickButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "ApproveAndPickButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DenyReqButton(Properties properties){
DenyReqButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DenyReqButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DenyReqButton).click(DenyReqButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DenyReqButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DenyReqButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DenyReqButton(String attributeName, String expectedValue){
if(DenyReqButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DenyReqButton(WebDriver driver, Properties properties){
if (getElement_DenyReqButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "DenyReqButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DenyReqButton(driver, properties)==null) return null;
}
DenyReqButton.isDisplayed();
return DenyReqButton;
}

public WebElement verifyEnabled_DenyReqButton(Properties properties) throws Exception {
try{
DenyReqButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DenyReqButton.isEnabled()) {
throw new Exception("DenyReqButton is not Enabled");
}
return DenyReqButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DenyReqButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "DenyReqButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelReqButton(Properties properties){
CancelReqButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelReqButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancelReqButton).click(CancelReqButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelReqButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelReqButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelReqButton(String attributeName, String expectedValue){
if(CancelReqButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelReqButton(WebDriver driver, Properties properties){
if (getElement_CancelReqButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "CancelReqButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CancelReqButton(driver, properties)==null) return null;
}
CancelReqButton.isDisplayed();
return CancelReqButton;
}

public WebElement verifyEnabled_CancelReqButton(Properties properties) throws Exception {
try{
CancelReqButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CancelReqButton.isEnabled()) {
throw new Exception("CancelReqButton is not Enabled");
}
return CancelReqButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelReqButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "CancelReqButton");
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
ObjectRepository.updateRepository(INV_ApproveReqPg.PAGE, "CancelButton");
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
return waitForObject(driver, properties, INV_ApproveReqPg.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_ApproveReqPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [ReqIDLabel]";
if (verifyPresent_ReqIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [ReqTypeLabel]";
if (verifyPresent_ReqTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [ShipToHPLabel]";
if (verifyPresent_ShipToHPLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [RequstorReqDateLabel]";
if (verifyPresent_RequstorReqDateLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [PickDateYTextBox]";
if (verifyPresent_PickDateYTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [PickDateMTextBox]";
if (verifyPresent_PickDateMTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [PickDateDTextBox]";
if (verifyPresent_PickDateDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [RequiredDeliveryDropDown]";
if (verifyPresent_RequiredDeliveryDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [PreferredDeliveryMethodDropDown]";
if (verifyPresent_PreferredDeliveryMethodDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [ShipFromHPLabel]";
if (verifyPresent_ShipFromHPLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [ReqStatusLabel]";
if (verifyPresent_ReqStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [SelectAllButton]";
if (verifyPresent_SelectAllButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [DeselectAllButton]";
if (verifyPresent_DeselectAllButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [AddLineItemButton]";
if (verifyPresent_AddLineItemButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [CancelLineItemButton]";
if (verifyPresent_CancelLineItemButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [DenyLineItemButton]";
if (verifyPresent_DenyLineItemButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [AssignLotsHPLsButton]";
if (verifyPresent_AssignLotsHPLsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [FirstLIStatusLabel]";
if (verifyPresent_FirstLIStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [FirstLIApprovedQTYTextBox]";
if (verifyPresent_FirstLIApprovedQTYTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [FirstLineItemCheckBox]";
if (verifyPresent_FirstLineItemCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [SaveReqButton]";
if (verifyPresent_SaveReqButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [ApproveReqButton]";
if (verifyPresent_ApproveReqButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [ApproveAndPickButton]";
if (verifyPresent_ApproveAndPickButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [DenyReqButton]";
if (verifyPresent_DenyReqButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [CancelReqButton]";
if (verifyPresent_CancelReqButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ApproveReqPg [CancelButton]";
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
