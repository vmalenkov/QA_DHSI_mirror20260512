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

public class INV_RtnProdToHPPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_RtnProdToHPPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_RtnProdToHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_RtnProdToHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipFromHPLabel")
private WebElement ShipFromHPLabel;

@SearchWith (inPage = INV_RtnProdToHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipToHPLabel")
private WebElement ShipToHPLabel;

@SearchWith (inPage = INV_RtnProdToHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnTypeDropDown")
private WebElement ReturnTypeDropDown;

@SearchWith (inPage = INV_RtnProdToHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequisitionReturnDateLabel")
private WebElement RequisitionReturnDateLabel;

@SearchWith (inPage = INV_RtnProdToHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RetStatusLabel")
private WebElement RetStatusLabel;

@SearchWith (inPage = INV_RtnProdToHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RetIDLabel")
private WebElement RetIDLabel;

@SearchWith (inPage = INV_RtnProdToHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddAdditionalLineItemButton")
private WebElement AddAdditionalLineItemButton;

@SearchWith (inPage = INV_RtnProdToHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelLineItemButton")
private WebElement CancelLineItemButton;

@SearchWith (inPage = INV_RtnProdToHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResetInvoiceStatusButton")
private WebElement ResetInvoiceStatusButton;

@SearchWith (inPage = INV_RtnProdToHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DuplicateLineItemButton")
private WebElement DuplicateLineItemButton;

@SearchWith (inPage = INV_RtnProdToHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveLineItemButton")
private WebElement SaveLineItemButton;

@SearchWith (inPage = INV_RtnProdToHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FilterLineItemButton")
private WebElement FilterLineItemButton;

@SearchWith (inPage = INV_RtnProdToHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectLineItem1CheckBox")
private WebElement SelectLineItem1CheckBox;

@SearchWith (inPage = INV_RtnProdToHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ExpandLineItem1Button")
private WebElement ExpandLineItem1Button;

@SearchWith (inPage = INV_RtnProdToHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequestedRetQTY1TextBox")
private WebElement RequestedRetQTY1TextBox;

@SearchWith (inPage = INV_RtnProdToHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubmitReturnButton")
private WebElement SubmitReturnButton;

@SearchWith (inPage = INV_RtnProdToHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

@SearchWith (inPage = INV_RtnProdToHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelReturnButton")
private WebElement CancelReturnButton;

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
ObjectRepository.updateRepository(INV_RtnProdToHPPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_RtnProdToHPPg.PAGE, "PageTitleLabel");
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
ObjectRepository.updateRepository(INV_RtnProdToHPPg.PAGE, "ShipFromHPLabel");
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
return waitForObject(driver, properties, INV_RtnProdToHPPg.PAGE, "ShipFromHPLabel");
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
ObjectRepository.updateRepository(INV_RtnProdToHPPg.PAGE, "ShipToHPLabel");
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
return waitForObject(driver, properties, INV_RtnProdToHPPg.PAGE, "ShipToHPLabel");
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

public boolean verifyAttribute_ReturnTypeDropDown(String attributeName, String expectedValue){
if(ReturnTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnTypeDropDown(WebDriver driver, Properties properties){
if (getElement_ReturnTypeDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnProdToHPPg.PAGE, "ReturnTypeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReturnTypeDropDown(driver, properties)==null) return null;
}
ReturnTypeDropDown.isDisplayed();
return ReturnTypeDropDown;
}

public WebElement verifyEnabled_ReturnTypeDropDown(Properties properties) throws Exception {
try{
ReturnTypeDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReturnTypeDropDown.isEnabled()) {
throw new Exception("ReturnTypeDropDown is not Enabled");
}
return ReturnTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnTypeDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnProdToHPPg.PAGE, "ReturnTypeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReturnTypeDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ReturnTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ReturnTypeDropDown(String inputdata, Properties properties){
new Select (ReturnTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ReturnTypeDropDown(){
return new Select (ReturnTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ReturnTypeDropDown(){
return new Select (ReturnTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_RequisitionReturnDateLabel(Properties properties){
RequisitionReturnDateLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionReturnDateLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionReturnDateLabel).click(RequisitionReturnDateLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionReturnDateLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RequisitionReturnDateLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RequisitionReturnDateLabel(){
return RequisitionReturnDateLabel.getText();
}

public void assertText_RequisitionReturnDateLabel(String expectedValue){
Assert.assertEquals(expectedValue, RequisitionReturnDateLabel.getText());
}

public boolean verifyText_RequisitionReturnDateLabel(String expectedValue){
if(RequisitionReturnDateLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequisitionReturnDateLabel(String attributeName, String expectedValue){
if(RequisitionReturnDateLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequisitionReturnDateLabel(WebDriver driver, Properties properties){
if (getElement_RequisitionReturnDateLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnProdToHPPg.PAGE, "RequisitionReturnDateLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RequisitionReturnDateLabel(driver, properties)==null) return null;
}
RequisitionReturnDateLabel.isDisplayed();
return RequisitionReturnDateLabel;
}

public WebElement verifyEnabled_RequisitionReturnDateLabel(Properties properties) throws Exception {
try{
RequisitionReturnDateLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RequisitionReturnDateLabel.isEnabled()) {
throw new Exception("RequisitionReturnDateLabel is not Enabled");
}
return RequisitionReturnDateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequisitionReturnDateLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnProdToHPPg.PAGE, "RequisitionReturnDateLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequisitionReturnDateLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionReturnDateLabel).perform();
RequisitionReturnDateLabel.click();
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
ObjectRepository.updateRepository(INV_RtnProdToHPPg.PAGE, "RetStatusLabel");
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
return waitForObject(driver, properties, INV_RtnProdToHPPg.PAGE, "RetStatusLabel");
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
ObjectRepository.updateRepository(INV_RtnProdToHPPg.PAGE, "RetIDLabel");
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
return waitForObject(driver, properties, INV_RtnProdToHPPg.PAGE, "RetIDLabel");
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

public void click_AddAdditionalLineItemButton(Properties properties){
AddAdditionalLineItemButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAdditionalLineItemButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddAdditionalLineItemButton).click(AddAdditionalLineItemButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAdditionalLineItemButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddAdditionalLineItemButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddAdditionalLineItemButton(String attributeName, String expectedValue){
if(AddAdditionalLineItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddAdditionalLineItemButton(WebDriver driver, Properties properties){
if (getElement_AddAdditionalLineItemButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnProdToHPPg.PAGE, "AddAdditionalLineItemButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddAdditionalLineItemButton(driver, properties)==null) return null;
}
AddAdditionalLineItemButton.isDisplayed();
return AddAdditionalLineItemButton;
}

public WebElement verifyEnabled_AddAdditionalLineItemButton(Properties properties) throws Exception {
try{
AddAdditionalLineItemButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddAdditionalLineItemButton.isEnabled()) {
throw new Exception("AddAdditionalLineItemButton is not Enabled");
}
return AddAdditionalLineItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddAdditionalLineItemButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnProdToHPPg.PAGE, "AddAdditionalLineItemButton");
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
ObjectRepository.updateRepository(INV_RtnProdToHPPg.PAGE, "CancelLineItemButton");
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
return waitForObject(driver, properties, INV_RtnProdToHPPg.PAGE, "CancelLineItemButton");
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
ObjectRepository.updateRepository(INV_RtnProdToHPPg.PAGE, "ResetInvoiceStatusButton");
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
return waitForObject(driver, properties, INV_RtnProdToHPPg.PAGE, "ResetInvoiceStatusButton");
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
ObjectRepository.updateRepository(INV_RtnProdToHPPg.PAGE, "DuplicateLineItemButton");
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
return waitForObject(driver, properties, INV_RtnProdToHPPg.PAGE, "DuplicateLineItemButton");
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
ObjectRepository.updateRepository(INV_RtnProdToHPPg.PAGE, "SaveLineItemButton");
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
return waitForObject(driver, properties, INV_RtnProdToHPPg.PAGE, "SaveLineItemButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_FilterLineItemButton(Properties properties){
FilterLineItemButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FilterLineItemButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FilterLineItemButton).click(FilterLineItemButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FilterLineItemButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FilterLineItemButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_FilterLineItemButton(String attributeName, String expectedValue){
if(FilterLineItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FilterLineItemButton(WebDriver driver, Properties properties){
if (getElement_FilterLineItemButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnProdToHPPg.PAGE, "FilterLineItemButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FilterLineItemButton(driver, properties)==null) return null;
}
FilterLineItemButton.isDisplayed();
return FilterLineItemButton;
}

public WebElement verifyEnabled_FilterLineItemButton(Properties properties) throws Exception {
try{
FilterLineItemButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FilterLineItemButton.isEnabled()) {
throw new Exception("FilterLineItemButton is not Enabled");
}
return FilterLineItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FilterLineItemButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnProdToHPPg.PAGE, "FilterLineItemButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SelectLineItem1CheckBox(String attributeName, String expectedValue){
if(SelectLineItem1CheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectLineItem1CheckBox(WebDriver driver, Properties properties){
if (getElement_SelectLineItem1CheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnProdToHPPg.PAGE, "SelectLineItem1CheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectLineItem1CheckBox(driver, properties)==null) return null;
}
SelectLineItem1CheckBox.isDisplayed();
return SelectLineItem1CheckBox;
}

public WebElement verifyEnabled_SelectLineItem1CheckBox(Properties properties) throws Exception {
try{
SelectLineItem1CheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectLineItem1CheckBox.isEnabled()) {
throw new Exception("SelectLineItem1CheckBox is not Enabled");
}
return SelectLineItem1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectLineItem1CheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnProdToHPPg.PAGE, "SelectLineItem1CheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectLineItem1CheckBox(Properties properties){
if(!SelectLineItem1CheckBox.isSelected()){
SelectLineItem1CheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_SelectLineItem1CheckBox(Properties properties){
if(SelectLineItem1CheckBox.isSelected()){
SelectLineItem1CheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectLineItem1CheckBox(){
return SelectLineItem1CheckBox.isSelected();
}

public void click_ExpandLineItem1Button(Properties properties){
ExpandLineItem1Button.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExpandLineItem1Button_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ExpandLineItem1Button).click(ExpandLineItem1Button).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExpandLineItem1Button_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ExpandLineItem1Button);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ExpandLineItem1Button(String attributeName, String expectedValue){
if(ExpandLineItem1Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExpandLineItem1Button(WebDriver driver, Properties properties){
if (getElement_ExpandLineItem1Button(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnProdToHPPg.PAGE, "ExpandLineItem1Button");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ExpandLineItem1Button(driver, properties)==null) return null;
}
ExpandLineItem1Button.isDisplayed();
return ExpandLineItem1Button;
}

public WebElement verifyEnabled_ExpandLineItem1Button(Properties properties) throws Exception {
try{
ExpandLineItem1Button.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ExpandLineItem1Button.isEnabled()) {
throw new Exception("ExpandLineItem1Button is not Enabled");
}
return ExpandLineItem1Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ExpandLineItem1Button(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnProdToHPPg.PAGE, "ExpandLineItem1Button");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_RequestedRetQTY1TextBox(String expectedValue, long millis) throws Exception {
RequestedRetQTY1TextBox.clear();
if(expectedValue.trim().length()>0){
RequestedRetQTY1TextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RequestedRetQTY1TextBox(Properties properties){
RequestedRetQTY1TextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequestedRetQTY1TextBox(Properties properties){
RequestedRetQTY1TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RequestedRetQTY1TextBox(){
return RequestedRetQTY1TextBox.getAttribute("value");
}

public void assertText_RequestedRetQTY1TextBox(String expectedValue){
Assert.assertEquals(expectedValue, RequestedRetQTY1TextBox.getText());
}

public boolean verifyText_RequestedRetQTY1TextBox(String expectedValue){
if(RequestedRetQTY1TextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequestedRetQTY1TextBox(String attributeName, String expectedValue){
if(RequestedRetQTY1TextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequestedRetQTY1TextBox(WebDriver driver, Properties properties){
if (getElement_RequestedRetQTY1TextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnProdToHPPg.PAGE, "RequestedRetQTY1TextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RequestedRetQTY1TextBox(driver, properties)==null) return null;
}
RequestedRetQTY1TextBox.isDisplayed();
return RequestedRetQTY1TextBox;
}

public WebElement verifyEnabled_RequestedRetQTY1TextBox(Properties properties) throws Exception {
try{
RequestedRetQTY1TextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RequestedRetQTY1TextBox.isEnabled()) {
throw new Exception("RequestedRetQTY1TextBox is not Enabled");
}
return RequestedRetQTY1TextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequestedRetQTY1TextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnProdToHPPg.PAGE, "RequestedRetQTY1TextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequestedRetQTY1TextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequestedRetQTY1TextBox).perform();
RequestedRetQTY1TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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
ObjectRepository.updateRepository(INV_RtnProdToHPPg.PAGE, "SubmitReturnButton");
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
return waitForObject(driver, properties, INV_RtnProdToHPPg.PAGE, "SubmitReturnButton");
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
ObjectRepository.updateRepository(INV_RtnProdToHPPg.PAGE, "CancelButton");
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
return waitForObject(driver, properties, INV_RtnProdToHPPg.PAGE, "CancelButton");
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
ObjectRepository.updateRepository(INV_RtnProdToHPPg.PAGE, "CancelReturnButton");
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
return waitForObject(driver, properties, INV_RtnProdToHPPg.PAGE, "CancelReturnButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_RtnProdToHPPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnProdToHPPg [ShipFromHPLabel]";
if (verifyPresent_ShipFromHPLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnProdToHPPg [ShipToHPLabel]";
if (verifyPresent_ShipToHPLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnProdToHPPg [ReturnTypeDropDown]";
if (verifyPresent_ReturnTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnProdToHPPg [RetStatusLabel]";
if (verifyPresent_RetStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnProdToHPPg [RetIDLabel]";
if (verifyPresent_RetIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnProdToHPPg [AddAdditionalLineItemButton]";
if (verifyPresent_AddAdditionalLineItemButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnProdToHPPg [CancelLineItemButton]";
if (verifyPresent_CancelLineItemButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnProdToHPPg [ResetInvoiceStatusButton]";
if (verifyPresent_ResetInvoiceStatusButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnProdToHPPg [DuplicateLineItemButton]";
if (verifyPresent_DuplicateLineItemButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnProdToHPPg [FilterLineItemButton]";
if (verifyPresent_FilterLineItemButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnProdToHPPg [SubmitReturnButton]";
if (verifyPresent_SubmitReturnButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnProdToHPPg [CancelButton]";
if (verifyPresent_CancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnProdToHPPg [CancelReturnButton]";
if (verifyPresent_CancelReturnButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
