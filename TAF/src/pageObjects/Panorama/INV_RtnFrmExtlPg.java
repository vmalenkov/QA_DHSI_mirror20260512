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

public class INV_RtnFrmExtlPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_RtnFrmExtlPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_RtnFrmExtlPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_RtnFrmExtlPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipFromHPLabel")
private WebElement ShipFromHPLabel;

@SearchWith (inPage = INV_RtnFrmExtlPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipToHPLabel")
private WebElement ShipToHPLabel;

@SearchWith (inPage = INV_RtnFrmExtlPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RetStatusLabel")
private WebElement RetStatusLabel;

@SearchWith (inPage = INV_RtnFrmExtlPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RetTypeDropDown")
private WebElement RetTypeDropDown;

@SearchWith (inPage = INV_RtnFrmExtlPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RetIDLabel")
private WebElement RetIDLabel;

@SearchWith (inPage = INV_RtnFrmExtlPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LotNumber1DropDown")
private WebElement LotNumber1DropDown;

@SearchWith (inPage = INV_RtnFrmExtlPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ApprovedQTY1TextBox")
private WebElement ApprovedQTY1TextBox;

@SearchWith (inPage = INV_RtnFrmExtlPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReasonForReturn1DropDown")
private WebElement ReasonForReturn1DropDown;

@SearchWith (inPage = INV_RtnFrmExtlPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelLineItemButton")
private WebElement CancelLineItemButton;

@SearchWith (inPage = INV_RtnFrmExtlPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResetInvoiceStatusButton")
private WebElement ResetInvoiceStatusButton;

@SearchWith (inPage = INV_RtnFrmExtlPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DuplicateLineItemButton")
private WebElement DuplicateLineItemButton;

@SearchWith (inPage = INV_RtnFrmExtlPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveLineItemButton")
private WebElement SaveLineItemButton;

@SearchWith (inPage = INV_RtnFrmExtlPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddCatalogueItemButton")
private WebElement AddCatalogueItemButton;

@SearchWith (inPage = INV_RtnFrmExtlPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveAsDraftButton")
private WebElement SaveAsDraftButton;

@SearchWith (inPage = INV_RtnFrmExtlPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubmitReturnButton")
private WebElement SubmitReturnButton;

@SearchWith (inPage = INV_RtnFrmExtlPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelReturnButton")
private WebElement CancelReturnButton;

@SearchWith (inPage = INV_RtnFrmExtlPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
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
ObjectRepository.updateRepository(INV_RtnFrmExtlPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_RtnFrmExtlPg.PAGE, "PageTitleLabel");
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
ObjectRepository.updateRepository(INV_RtnFrmExtlPg.PAGE, "ShipFromHPLabel");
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
return waitForObject(driver, properties, INV_RtnFrmExtlPg.PAGE, "ShipFromHPLabel");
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
ObjectRepository.updateRepository(INV_RtnFrmExtlPg.PAGE, "ShipToHPLabel");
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
return waitForObject(driver, properties, INV_RtnFrmExtlPg.PAGE, "ShipToHPLabel");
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

public void click_RetStatusLabel(Properties properties){
RetStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RetStatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RetStatusLabel).click(RetStatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RetStatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RetStatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RetStatusLabel(){
return RetStatusLabel.getText();
}

public void assertText_RetStatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, RetStatusLabel.getText());
}

public boolean verifyText_RetStatusLabel(String expectedValue){
if(RetStatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RetStatusLabel(String attributeName, String expectedValue){
if(RetStatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RetStatusLabel(WebDriver driver, Properties properties){
if (getElement_RetStatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnFrmExtlPg.PAGE, "RetStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RetStatusLabel(driver, properties)==null) return null;
}
RetStatusLabel.isDisplayed();
return RetStatusLabel;
}

public WebElement verifyEnabled_RetStatusLabel(Properties properties) throws Exception {
try{
RetStatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RetStatusLabel.isEnabled()) {
throw new Exception("RetStatusLabel is not Enabled");
}
return RetStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RetStatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnFrmExtlPg.PAGE, "RetStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RetStatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RetStatusLabel).perform();
RetStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RetTypeDropDown(String attributeName, String expectedValue){
if(RetTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RetTypeDropDown(WebDriver driver, Properties properties){
if (getElement_RetTypeDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnFrmExtlPg.PAGE, "RetTypeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RetTypeDropDown(driver, properties)==null) return null;
}
RetTypeDropDown.isDisplayed();
return RetTypeDropDown;
}

public WebElement verifyEnabled_RetTypeDropDown(Properties properties) throws Exception {
try{
RetTypeDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RetTypeDropDown.isEnabled()) {
throw new Exception("RetTypeDropDown is not Enabled");
}
return RetTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RetTypeDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnFrmExtlPg.PAGE, "RetTypeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RetTypeDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (RetTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_RetTypeDropDown(String inputdata, Properties properties){
new Select (RetTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_RetTypeDropDown(){
return new Select (RetTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_RetTypeDropDown(){
return new Select (RetTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_RetIDLabel(Properties properties){
RetIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RetIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RetIDLabel).click(RetIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RetIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RetIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RetIDLabel(){
return RetIDLabel.getText();
}

public void assertText_RetIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, RetIDLabel.getText());
}

public boolean verifyText_RetIDLabel(String expectedValue){
if(RetIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RetIDLabel(String attributeName, String expectedValue){
if(RetIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RetIDLabel(WebDriver driver, Properties properties){
if (getElement_RetIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnFrmExtlPg.PAGE, "RetIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RetIDLabel(driver, properties)==null) return null;
}
RetIDLabel.isDisplayed();
return RetIDLabel;
}

public WebElement verifyEnabled_RetIDLabel(Properties properties) throws Exception {
try{
RetIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RetIDLabel.isEnabled()) {
throw new Exception("RetIDLabel is not Enabled");
}
return RetIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RetIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnFrmExtlPg.PAGE, "RetIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RetIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RetIDLabel).perform();
RetIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LotNumber1DropDown(String attributeName, String expectedValue){
if(LotNumber1DropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotNumber1DropDown(WebDriver driver, Properties properties){
if (getElement_LotNumber1DropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnFrmExtlPg.PAGE, "LotNumber1DropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LotNumber1DropDown(driver, properties)==null) return null;
}
LotNumber1DropDown.isDisplayed();
return LotNumber1DropDown;
}

public WebElement verifyEnabled_LotNumber1DropDown(Properties properties) throws Exception {
try{
LotNumber1DropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LotNumber1DropDown.isEnabled()) {
throw new Exception("LotNumber1DropDown is not Enabled");
}
return LotNumber1DropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LotNumber1DropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnFrmExtlPg.PAGE, "LotNumber1DropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_LotNumber1DropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (LotNumber1DropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_LotNumber1DropDown(String inputdata, Properties properties){
new Select (LotNumber1DropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_LotNumber1DropDown(){
return new Select (LotNumber1DropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_LotNumber1DropDown(){
return new Select (LotNumber1DropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_ApprovedQTY1TextBox(String expectedValue, long millis) throws Exception {
ApprovedQTY1TextBox.clear();
if(expectedValue.trim().length()>0){
ApprovedQTY1TextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ApprovedQTY1TextBox(Properties properties){
ApprovedQTY1TextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApprovedQTY1TextBox(Properties properties){
ApprovedQTY1TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ApprovedQTY1TextBox(){
return ApprovedQTY1TextBox.getAttribute("value");
}

public void assertText_ApprovedQTY1TextBox(String expectedValue){
Assert.assertEquals(expectedValue, ApprovedQTY1TextBox.getText());
}

public boolean verifyText_ApprovedQTY1TextBox(String expectedValue){
if(ApprovedQTY1TextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ApprovedQTY1TextBox(String attributeName, String expectedValue){
if(ApprovedQTY1TextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApprovedQTY1TextBox(WebDriver driver, Properties properties){
if (getElement_ApprovedQTY1TextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnFrmExtlPg.PAGE, "ApprovedQTY1TextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ApprovedQTY1TextBox(driver, properties)==null) return null;
}
ApprovedQTY1TextBox.isDisplayed();
return ApprovedQTY1TextBox;
}

public WebElement verifyEnabled_ApprovedQTY1TextBox(Properties properties) throws Exception {
try{
ApprovedQTY1TextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ApprovedQTY1TextBox.isEnabled()) {
throw new Exception("ApprovedQTY1TextBox is not Enabled");
}
return ApprovedQTY1TextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ApprovedQTY1TextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnFrmExtlPg.PAGE, "ApprovedQTY1TextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ApprovedQTY1TextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ApprovedQTY1TextBox).perform();
ApprovedQTY1TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReasonForReturn1DropDown(String attributeName, String expectedValue){
if(ReasonForReturn1DropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReasonForReturn1DropDown(WebDriver driver, Properties properties){
if (getElement_ReasonForReturn1DropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnFrmExtlPg.PAGE, "ReasonForReturn1DropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReasonForReturn1DropDown(driver, properties)==null) return null;
}
ReasonForReturn1DropDown.isDisplayed();
return ReasonForReturn1DropDown;
}

public WebElement verifyEnabled_ReasonForReturn1DropDown(Properties properties) throws Exception {
try{
ReasonForReturn1DropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReasonForReturn1DropDown.isEnabled()) {
throw new Exception("ReasonForReturn1DropDown is not Enabled");
}
return ReasonForReturn1DropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReasonForReturn1DropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnFrmExtlPg.PAGE, "ReasonForReturn1DropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReasonForReturn1DropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ReasonForReturn1DropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ReasonForReturn1DropDown(String inputdata, Properties properties){
new Select (ReasonForReturn1DropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ReasonForReturn1DropDown(){
return new Select (ReasonForReturn1DropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ReasonForReturn1DropDown(){
return new Select (ReasonForReturn1DropDown).getFirstSelectedOption().getAttribute("value");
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
ObjectRepository.updateRepository(INV_RtnFrmExtlPg.PAGE, "CancelLineItemButton");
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
return waitForObject(driver, properties, INV_RtnFrmExtlPg.PAGE, "CancelLineItemButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ResetInvoiceStatusButton(Properties properties){
ResetInvoiceStatusButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetInvoiceStatusButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ResetInvoiceStatusButton).click(ResetInvoiceStatusButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetInvoiceStatusButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResetInvoiceStatusButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ResetInvoiceStatusButton(String attributeName, String expectedValue){
if(ResetInvoiceStatusButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResetInvoiceStatusButton(WebDriver driver, Properties properties){
if (getElement_ResetInvoiceStatusButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnFrmExtlPg.PAGE, "ResetInvoiceStatusButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ResetInvoiceStatusButton(driver, properties)==null) return null;
}
ResetInvoiceStatusButton.isDisplayed();
return ResetInvoiceStatusButton;
}

public WebElement verifyEnabled_ResetInvoiceStatusButton(Properties properties) throws Exception {
try{
ResetInvoiceStatusButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ResetInvoiceStatusButton.isEnabled()) {
throw new Exception("ResetInvoiceStatusButton is not Enabled");
}
return ResetInvoiceStatusButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResetInvoiceStatusButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnFrmExtlPg.PAGE, "ResetInvoiceStatusButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DuplicateLineItemButton(Properties properties){
DuplicateLineItemButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DuplicateLineItemButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DuplicateLineItemButton).click(DuplicateLineItemButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DuplicateLineItemButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DuplicateLineItemButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DuplicateLineItemButton(String attributeName, String expectedValue){
if(DuplicateLineItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DuplicateLineItemButton(WebDriver driver, Properties properties){
if (getElement_DuplicateLineItemButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnFrmExtlPg.PAGE, "DuplicateLineItemButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DuplicateLineItemButton(driver, properties)==null) return null;
}
DuplicateLineItemButton.isDisplayed();
return DuplicateLineItemButton;
}

public WebElement verifyEnabled_DuplicateLineItemButton(Properties properties) throws Exception {
try{
DuplicateLineItemButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DuplicateLineItemButton.isEnabled()) {
throw new Exception("DuplicateLineItemButton is not Enabled");
}
return DuplicateLineItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DuplicateLineItemButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnFrmExtlPg.PAGE, "DuplicateLineItemButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveLineItemButton(Properties properties){
SaveLineItemButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveLineItemButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveLineItemButton).click(SaveLineItemButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveLineItemButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveLineItemButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveLineItemButton(String attributeName, String expectedValue){
if(SaveLineItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveLineItemButton(WebDriver driver, Properties properties){
if (getElement_SaveLineItemButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnFrmExtlPg.PAGE, "SaveLineItemButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveLineItemButton(driver, properties)==null) return null;
}
SaveLineItemButton.isDisplayed();
return SaveLineItemButton;
}

public WebElement verifyEnabled_SaveLineItemButton(Properties properties) throws Exception {
try{
SaveLineItemButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveLineItemButton.isEnabled()) {
throw new Exception("SaveLineItemButton is not Enabled");
}
return SaveLineItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveLineItemButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnFrmExtlPg.PAGE, "SaveLineItemButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddCatalogueItemButton(Properties properties){
AddCatalogueItemButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddCatalogueItemButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddCatalogueItemButton).click(AddCatalogueItemButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddCatalogueItemButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddCatalogueItemButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddCatalogueItemButton(String attributeName, String expectedValue){
if(AddCatalogueItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddCatalogueItemButton(WebDriver driver, Properties properties){
if (getElement_AddCatalogueItemButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnFrmExtlPg.PAGE, "AddCatalogueItemButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddCatalogueItemButton(driver, properties)==null) return null;
}
AddCatalogueItemButton.isDisplayed();
return AddCatalogueItemButton;
}

public WebElement verifyEnabled_AddCatalogueItemButton(Properties properties) throws Exception {
try{
AddCatalogueItemButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddCatalogueItemButton.isEnabled()) {
throw new Exception("AddCatalogueItemButton is not Enabled");
}
return AddCatalogueItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddCatalogueItemButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnFrmExtlPg.PAGE, "AddCatalogueItemButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveAsDraftButton(Properties properties){
SaveAsDraftButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAsDraftButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveAsDraftButton).click(SaveAsDraftButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAsDraftButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveAsDraftButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveAsDraftButton(String attributeName, String expectedValue){
if(SaveAsDraftButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveAsDraftButton(WebDriver driver, Properties properties){
if (getElement_SaveAsDraftButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnFrmExtlPg.PAGE, "SaveAsDraftButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveAsDraftButton(driver, properties)==null) return null;
}
SaveAsDraftButton.isDisplayed();
return SaveAsDraftButton;
}

public WebElement verifyEnabled_SaveAsDraftButton(Properties properties) throws Exception {
try{
SaveAsDraftButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveAsDraftButton.isEnabled()) {
throw new Exception("SaveAsDraftButton is not Enabled");
}
return SaveAsDraftButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveAsDraftButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnFrmExtlPg.PAGE, "SaveAsDraftButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SubmitReturnButton(Properties properties){
SubmitReturnButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitReturnButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitReturnButton).click(SubmitReturnButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitReturnButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubmitReturnButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SubmitReturnButton(String attributeName, String expectedValue){
if(SubmitReturnButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitReturnButton(WebDriver driver, Properties properties){
if (getElement_SubmitReturnButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnFrmExtlPg.PAGE, "SubmitReturnButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SubmitReturnButton(driver, properties)==null) return null;
}
SubmitReturnButton.isDisplayed();
return SubmitReturnButton;
}

public WebElement verifyEnabled_SubmitReturnButton(Properties properties) throws Exception {
try{
SubmitReturnButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SubmitReturnButton.isEnabled()) {
throw new Exception("SubmitReturnButton is not Enabled");
}
return SubmitReturnButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubmitReturnButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnFrmExtlPg.PAGE, "SubmitReturnButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelReturnButton(Properties properties){
CancelReturnButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelReturnButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancelReturnButton).click(CancelReturnButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelReturnButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelReturnButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelReturnButton(String attributeName, String expectedValue){
if(CancelReturnButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelReturnButton(WebDriver driver, Properties properties){
if (getElement_CancelReturnButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnFrmExtlPg.PAGE, "CancelReturnButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CancelReturnButton(driver, properties)==null) return null;
}
CancelReturnButton.isDisplayed();
return CancelReturnButton;
}

public WebElement verifyEnabled_CancelReturnButton(Properties properties) throws Exception {
try{
CancelReturnButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CancelReturnButton.isEnabled()) {
throw new Exception("CancelReturnButton is not Enabled");
}
return CancelReturnButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelReturnButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnFrmExtlPg.PAGE, "CancelReturnButton");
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
ObjectRepository.updateRepository(INV_RtnFrmExtlPg.PAGE, "CancelButton");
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
return waitForObject(driver, properties, INV_RtnFrmExtlPg.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_RtnFrmExtlPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnFrmExtlPg [ShipFromHPLabel]";
if (verifyPresent_ShipFromHPLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnFrmExtlPg [ShipToHPLabel]";
if (verifyPresent_ShipToHPLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnFrmExtlPg [RetStatusLabel]";
if (verifyPresent_RetStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnFrmExtlPg [RetTypeDropDown]";
if (verifyPresent_RetTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnFrmExtlPg [RetIDLabel]";
if (verifyPresent_RetIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnFrmExtlPg [CancelLineItemButton]";
if (verifyPresent_CancelLineItemButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnFrmExtlPg [ResetInvoiceStatusButton]";
if (verifyPresent_ResetInvoiceStatusButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnFrmExtlPg [DuplicateLineItemButton]";
if (verifyPresent_DuplicateLineItemButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnFrmExtlPg [AddCatalogueItemButton]";
if (verifyPresent_AddCatalogueItemButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnFrmExtlPg [SaveAsDraftButton]";
if (verifyPresent_SaveAsDraftButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnFrmExtlPg [SubmitReturnButton]";
if (verifyPresent_SubmitReturnButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnFrmExtlPg [CancelReturnButton]";
if (verifyPresent_CancelReturnButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnFrmExtlPg [CancelButton]";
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
