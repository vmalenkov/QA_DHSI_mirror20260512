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

public class INV_RtnToHPPackPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_RtnToHPPackPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipFromHPLabel")
private WebElement ShipFromHPLabel;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipToHPLabel")
private WebElement ShipToHPLabel;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnTypeLabel")
private WebElement ReturnTypeLabel;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RetStatusLabel")
private WebElement RetStatusLabel;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RetIDLabel")
private WebElement RetIDLabel;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeliveryMethodDropDown")
private WebElement DeliveryMethodDropDown;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CarrierTrackingNumberTextBox")
private WebElement CarrierTrackingNumberTextBox;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShippingPaymentTypeCheckBox")
private WebElement ShippingPaymentTypeCheckBox;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShippingCommentsTextBox")
private WebElement ShippingCommentsTextBox;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Container1CheckBox")
private WebElement Container1CheckBox;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContainerWaight1TextBox")
private WebElement ContainerWaight1TextBox;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShippingLabelTextBox")
private WebElement ShippingLabelTextBox;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShippingLabelDropDown")
private WebElement ShippingLabelDropDown;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShippingLabelButton")
private WebElement ShippingLabelButton;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PackingReportDropDown")
private WebElement PackingReportDropDown;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PackingReportButton")
private WebElement PackingReportButton;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NotDeliveredButton")
private WebElement NotDeliveredButton;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResetToPackedButton")
private WebElement ResetToPackedButton;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeliveredButton")
private WebElement DeliveredButton;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CompletePackingButton")
private WebElement CompletePackingButton;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CompleteShippingButton")
private WebElement CompleteShippingButton;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveAsDraftButton")
private WebElement SaveAsDraftButton;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CompletePackingToTransitShippingButton")
private WebElement CompletePackingToTransitShippingButton;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenerateShippingManifestButton")
private WebElement GenerateShippingManifestButton;

@SearchWith (inPage = INV_RtnToHPPackPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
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
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "PageTitleLabel");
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
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "ShipFromHPLabel");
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
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "ShipFromHPLabel");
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
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "ShipToHPLabel");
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
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "ShipToHPLabel");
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

public void click_ReturnTypeLabel(Properties properties){
ReturnTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnTypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnTypeLabel).click(ReturnTypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnTypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnTypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReturnTypeLabel(){
return ReturnTypeLabel.getText();
}

public void assertText_ReturnTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReturnTypeLabel.getText());
}

public boolean verifyText_ReturnTypeLabel(String expectedValue){
if(ReturnTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReturnTypeLabel(String attributeName, String expectedValue){
if(ReturnTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnTypeLabel(WebDriver driver, Properties properties){
if (getElement_ReturnTypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "ReturnTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReturnTypeLabel(driver, properties)==null) return null;
}
ReturnTypeLabel.isDisplayed();
return ReturnTypeLabel;
}

public WebElement verifyEnabled_ReturnTypeLabel(Properties properties) throws Exception {
try{
ReturnTypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReturnTypeLabel.isEnabled()) {
throw new Exception("ReturnTypeLabel is not Enabled");
}
return ReturnTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnTypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "ReturnTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReturnTypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnTypeLabel).perform();
ReturnTypeLabel.click();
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
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "RetStatusLabel");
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
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "RetStatusLabel");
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
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "RetIDLabel");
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
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "RetIDLabel");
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

public boolean verifyAttribute_DeliveryMethodDropDown(String attributeName, String expectedValue){
if(DeliveryMethodDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeliveryMethodDropDown(WebDriver driver, Properties properties){
if (getElement_DeliveryMethodDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "DeliveryMethodDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DeliveryMethodDropDown(driver, properties)==null) return null;
}
DeliveryMethodDropDown.isDisplayed();
return DeliveryMethodDropDown;
}

public WebElement verifyEnabled_DeliveryMethodDropDown(Properties properties) throws Exception {
try{
DeliveryMethodDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DeliveryMethodDropDown.isEnabled()) {
throw new Exception("DeliveryMethodDropDown is not Enabled");
}
return DeliveryMethodDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeliveryMethodDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "DeliveryMethodDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DeliveryMethodDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (DeliveryMethodDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_DeliveryMethodDropDown(String inputdata, Properties properties){
new Select (DeliveryMethodDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_DeliveryMethodDropDown(){
return new Select (DeliveryMethodDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_DeliveryMethodDropDown(){
return new Select (DeliveryMethodDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_CarrierTrackingNumberTextBox(String expectedValue, long millis) throws Exception {
CarrierTrackingNumberTextBox.clear();
if(expectedValue.trim().length()>0){
CarrierTrackingNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CarrierTrackingNumberTextBox(Properties properties){
CarrierTrackingNumberTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CarrierTrackingNumberTextBox(Properties properties){
CarrierTrackingNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CarrierTrackingNumberTextBox(){
return CarrierTrackingNumberTextBox.getAttribute("value");
}

public void assertText_CarrierTrackingNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CarrierTrackingNumberTextBox.getText());
}

public boolean verifyText_CarrierTrackingNumberTextBox(String expectedValue){
if(CarrierTrackingNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CarrierTrackingNumberTextBox(String attributeName, String expectedValue){
if(CarrierTrackingNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CarrierTrackingNumberTextBox(WebDriver driver, Properties properties){
if (getElement_CarrierTrackingNumberTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "CarrierTrackingNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CarrierTrackingNumberTextBox(driver, properties)==null) return null;
}
CarrierTrackingNumberTextBox.isDisplayed();
return CarrierTrackingNumberTextBox;
}

public WebElement verifyEnabled_CarrierTrackingNumberTextBox(Properties properties) throws Exception {
try{
CarrierTrackingNumberTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CarrierTrackingNumberTextBox.isEnabled()) {
throw new Exception("CarrierTrackingNumberTextBox is not Enabled");
}
return CarrierTrackingNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CarrierTrackingNumberTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "CarrierTrackingNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CarrierTrackingNumberTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CarrierTrackingNumberTextBox).perform();
CarrierTrackingNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShippingPaymentTypeCheckBox(String attributeName, String expectedValue){
if(ShippingPaymentTypeCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShippingPaymentTypeCheckBox(WebDriver driver, Properties properties){
if (getElement_ShippingPaymentTypeCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "ShippingPaymentTypeCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShippingPaymentTypeCheckBox(driver, properties)==null) return null;
}
ShippingPaymentTypeCheckBox.isDisplayed();
return ShippingPaymentTypeCheckBox;
}

public WebElement verifyEnabled_ShippingPaymentTypeCheckBox(Properties properties) throws Exception {
try{
ShippingPaymentTypeCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShippingPaymentTypeCheckBox.isEnabled()) {
throw new Exception("ShippingPaymentTypeCheckBox is not Enabled");
}
return ShippingPaymentTypeCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShippingPaymentTypeCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "ShippingPaymentTypeCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ShippingPaymentTypeCheckBox(Properties properties){
if(!ShippingPaymentTypeCheckBox.isSelected()){
ShippingPaymentTypeCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_ShippingPaymentTypeCheckBox(Properties properties){
if(ShippingPaymentTypeCheckBox.isSelected()){
ShippingPaymentTypeCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ShippingPaymentTypeCheckBox(){
return ShippingPaymentTypeCheckBox.isSelected();
}

public void fill_ShippingCommentsTextBox(String expectedValue, long millis) throws Exception {
ShippingCommentsTextBox.clear();
if(expectedValue.trim().length()>0){
ShippingCommentsTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ShippingCommentsTextBox(Properties properties){
ShippingCommentsTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShippingCommentsTextBox(Properties properties){
ShippingCommentsTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ShippingCommentsTextBox(){
return ShippingCommentsTextBox.getAttribute("value");
}

public void assertText_ShippingCommentsTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ShippingCommentsTextBox.getText());
}

public boolean verifyText_ShippingCommentsTextBox(String expectedValue){
if(ShippingCommentsTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShippingCommentsTextBox(String attributeName, String expectedValue){
if(ShippingCommentsTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShippingCommentsTextBox(WebDriver driver, Properties properties){
if (getElement_ShippingCommentsTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "ShippingCommentsTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShippingCommentsTextBox(driver, properties)==null) return null;
}
ShippingCommentsTextBox.isDisplayed();
return ShippingCommentsTextBox;
}

public WebElement verifyEnabled_ShippingCommentsTextBox(Properties properties) throws Exception {
try{
ShippingCommentsTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShippingCommentsTextBox.isEnabled()) {
throw new Exception("ShippingCommentsTextBox is not Enabled");
}
return ShippingCommentsTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShippingCommentsTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "ShippingCommentsTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShippingCommentsTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShippingCommentsTextBox).perform();
ShippingCommentsTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_Container1CheckBox(String attributeName, String expectedValue){
if(Container1CheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Container1CheckBox(WebDriver driver, Properties properties){
if (getElement_Container1CheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "Container1CheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Container1CheckBox(driver, properties)==null) return null;
}
Container1CheckBox.isDisplayed();
return Container1CheckBox;
}

public WebElement verifyEnabled_Container1CheckBox(Properties properties) throws Exception {
try{
Container1CheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Container1CheckBox.isEnabled()) {
throw new Exception("Container1CheckBox is not Enabled");
}
return Container1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Container1CheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "Container1CheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_Container1CheckBox(Properties properties){
if(!Container1CheckBox.isSelected()){
Container1CheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_Container1CheckBox(Properties properties){
if(Container1CheckBox.isSelected()){
Container1CheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_Container1CheckBox(){
return Container1CheckBox.isSelected();
}

public void fill_ContainerWaight1TextBox(String expectedValue, long millis) throws Exception {
ContainerWaight1TextBox.clear();
if(expectedValue.trim().length()>0){
ContainerWaight1TextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ContainerWaight1TextBox(Properties properties){
ContainerWaight1TextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContainerWaight1TextBox(Properties properties){
ContainerWaight1TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ContainerWaight1TextBox(){
return ContainerWaight1TextBox.getAttribute("value");
}

public void assertText_ContainerWaight1TextBox(String expectedValue){
Assert.assertEquals(expectedValue, ContainerWaight1TextBox.getText());
}

public boolean verifyText_ContainerWaight1TextBox(String expectedValue){
if(ContainerWaight1TextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContainerWaight1TextBox(String attributeName, String expectedValue){
if(ContainerWaight1TextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContainerWaight1TextBox(WebDriver driver, Properties properties){
if (getElement_ContainerWaight1TextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "ContainerWaight1TextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContainerWaight1TextBox(driver, properties)==null) return null;
}
ContainerWaight1TextBox.isDisplayed();
return ContainerWaight1TextBox;
}

public WebElement verifyEnabled_ContainerWaight1TextBox(Properties properties) throws Exception {
try{
ContainerWaight1TextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContainerWaight1TextBox.isEnabled()) {
throw new Exception("ContainerWaight1TextBox is not Enabled");
}
return ContainerWaight1TextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContainerWaight1TextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "ContainerWaight1TextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContainerWaight1TextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContainerWaight1TextBox).perform();
ContainerWaight1TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ShippingLabelTextBox(String expectedValue, long millis) throws Exception {
ShippingLabelTextBox.clear();
if(expectedValue.trim().length()>0){
ShippingLabelTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ShippingLabelTextBox(Properties properties){
ShippingLabelTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShippingLabelTextBox(Properties properties){
ShippingLabelTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ShippingLabelTextBox(){
return ShippingLabelTextBox.getAttribute("value");
}

public void assertText_ShippingLabelTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ShippingLabelTextBox.getText());
}

public boolean verifyText_ShippingLabelTextBox(String expectedValue){
if(ShippingLabelTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShippingLabelTextBox(String attributeName, String expectedValue){
if(ShippingLabelTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShippingLabelTextBox(WebDriver driver, Properties properties){
if (getElement_ShippingLabelTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "ShippingLabelTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShippingLabelTextBox(driver, properties)==null) return null;
}
ShippingLabelTextBox.isDisplayed();
return ShippingLabelTextBox;
}

public WebElement verifyEnabled_ShippingLabelTextBox(Properties properties) throws Exception {
try{
ShippingLabelTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShippingLabelTextBox.isEnabled()) {
throw new Exception("ShippingLabelTextBox is not Enabled");
}
return ShippingLabelTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShippingLabelTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "ShippingLabelTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShippingLabelTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShippingLabelTextBox).perform();
ShippingLabelTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShippingLabelDropDown(String attributeName, String expectedValue){
if(ShippingLabelDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShippingLabelDropDown(WebDriver driver, Properties properties){
if (getElement_ShippingLabelDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "ShippingLabelDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShippingLabelDropDown(driver, properties)==null) return null;
}
ShippingLabelDropDown.isDisplayed();
return ShippingLabelDropDown;
}

public WebElement verifyEnabled_ShippingLabelDropDown(Properties properties) throws Exception {
try{
ShippingLabelDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShippingLabelDropDown.isEnabled()) {
throw new Exception("ShippingLabelDropDown is not Enabled");
}
return ShippingLabelDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShippingLabelDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "ShippingLabelDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ShippingLabelDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ShippingLabelDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ShippingLabelDropDown(String inputdata, Properties properties){
new Select (ShippingLabelDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ShippingLabelDropDown(){
return new Select (ShippingLabelDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ShippingLabelDropDown(){
return new Select (ShippingLabelDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_ShippingLabelButton(Properties properties){
ShippingLabelButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShippingLabelButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShippingLabelButton).click(ShippingLabelButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShippingLabelButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShippingLabelButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShippingLabelButton(String attributeName, String expectedValue){
if(ShippingLabelButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShippingLabelButton(WebDriver driver, Properties properties){
if (getElement_ShippingLabelButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "ShippingLabelButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShippingLabelButton(driver, properties)==null) return null;
}
ShippingLabelButton.isDisplayed();
return ShippingLabelButton;
}

public WebElement verifyEnabled_ShippingLabelButton(Properties properties) throws Exception {
try{
ShippingLabelButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShippingLabelButton.isEnabled()) {
throw new Exception("ShippingLabelButton is not Enabled");
}
return ShippingLabelButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShippingLabelButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "ShippingLabelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_PackingReportDropDown(String attributeName, String expectedValue){
if(PackingReportDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PackingReportDropDown(WebDriver driver, Properties properties){
if (getElement_PackingReportDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "PackingReportDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PackingReportDropDown(driver, properties)==null) return null;
}
PackingReportDropDown.isDisplayed();
return PackingReportDropDown;
}

public WebElement verifyEnabled_PackingReportDropDown(Properties properties) throws Exception {
try{
PackingReportDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PackingReportDropDown.isEnabled()) {
throw new Exception("PackingReportDropDown is not Enabled");
}
return PackingReportDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PackingReportDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "PackingReportDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PackingReportDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (PackingReportDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_PackingReportDropDown(String inputdata, Properties properties){
new Select (PackingReportDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PackingReportDropDown(){
return new Select (PackingReportDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PackingReportDropDown(){
return new Select (PackingReportDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_PackingReportButton(Properties properties){
PackingReportButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PackingReportButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PackingReportButton).click(PackingReportButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PackingReportButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PackingReportButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PackingReportButton(String attributeName, String expectedValue){
if(PackingReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PackingReportButton(WebDriver driver, Properties properties){
if (getElement_PackingReportButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "PackingReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PackingReportButton(driver, properties)==null) return null;
}
PackingReportButton.isDisplayed();
return PackingReportButton;
}

public WebElement verifyEnabled_PackingReportButton(Properties properties) throws Exception {
try{
PackingReportButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PackingReportButton.isEnabled()) {
throw new Exception("PackingReportButton is not Enabled");
}
return PackingReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PackingReportButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "PackingReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NotDeliveredButton(Properties properties){
NotDeliveredButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NotDeliveredButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NotDeliveredButton).click(NotDeliveredButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NotDeliveredButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NotDeliveredButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NotDeliveredButton(String attributeName, String expectedValue){
if(NotDeliveredButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NotDeliveredButton(WebDriver driver, Properties properties){
if (getElement_NotDeliveredButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "NotDeliveredButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NotDeliveredButton(driver, properties)==null) return null;
}
NotDeliveredButton.isDisplayed();
return NotDeliveredButton;
}

public WebElement verifyEnabled_NotDeliveredButton(Properties properties) throws Exception {
try{
NotDeliveredButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NotDeliveredButton.isEnabled()) {
throw new Exception("NotDeliveredButton is not Enabled");
}
return NotDeliveredButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NotDeliveredButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "NotDeliveredButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ResetToPackedButton(Properties properties){
ResetToPackedButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetToPackedButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ResetToPackedButton).click(ResetToPackedButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetToPackedButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResetToPackedButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ResetToPackedButton(String attributeName, String expectedValue){
if(ResetToPackedButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResetToPackedButton(WebDriver driver, Properties properties){
if (getElement_ResetToPackedButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "ResetToPackedButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ResetToPackedButton(driver, properties)==null) return null;
}
ResetToPackedButton.isDisplayed();
return ResetToPackedButton;
}

public WebElement verifyEnabled_ResetToPackedButton(Properties properties) throws Exception {
try{
ResetToPackedButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ResetToPackedButton.isEnabled()) {
throw new Exception("ResetToPackedButton is not Enabled");
}
return ResetToPackedButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResetToPackedButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "ResetToPackedButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DeliveredButton(Properties properties){
DeliveredButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeliveredButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DeliveredButton).click(DeliveredButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeliveredButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeliveredButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeliveredButton(String attributeName, String expectedValue){
if(DeliveredButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeliveredButton(WebDriver driver, Properties properties){
if (getElement_DeliveredButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "DeliveredButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DeliveredButton(driver, properties)==null) return null;
}
DeliveredButton.isDisplayed();
return DeliveredButton;
}

public WebElement verifyEnabled_DeliveredButton(Properties properties) throws Exception {
try{
DeliveredButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DeliveredButton.isEnabled()) {
throw new Exception("DeliveredButton is not Enabled");
}
return DeliveredButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeliveredButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "DeliveredButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CompletePackingButton(Properties properties){
CompletePackingButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CompletePackingButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CompletePackingButton).click(CompletePackingButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CompletePackingButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CompletePackingButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CompletePackingButton(String attributeName, String expectedValue){
if(CompletePackingButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CompletePackingButton(WebDriver driver, Properties properties){
if (getElement_CompletePackingButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "CompletePackingButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CompletePackingButton(driver, properties)==null) return null;
}
CompletePackingButton.isDisplayed();
return CompletePackingButton;
}

public WebElement verifyEnabled_CompletePackingButton(Properties properties) throws Exception {
try{
CompletePackingButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CompletePackingButton.isEnabled()) {
throw new Exception("CompletePackingButton is not Enabled");
}
return CompletePackingButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CompletePackingButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "CompletePackingButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CompleteShippingButton(Properties properties){
CompleteShippingButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CompleteShippingButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CompleteShippingButton).click(CompleteShippingButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CompleteShippingButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CompleteShippingButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CompleteShippingButton(String attributeName, String expectedValue){
if(CompleteShippingButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CompleteShippingButton(WebDriver driver, Properties properties){
if (getElement_CompleteShippingButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "CompleteShippingButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CompleteShippingButton(driver, properties)==null) return null;
}
CompleteShippingButton.isDisplayed();
return CompleteShippingButton;
}

public WebElement verifyEnabled_CompleteShippingButton(Properties properties) throws Exception {
try{
CompleteShippingButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CompleteShippingButton.isEnabled()) {
throw new Exception("CompleteShippingButton is not Enabled");
}
return CompleteShippingButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CompleteShippingButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "CompleteShippingButton");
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
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "SaveAsDraftButton");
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
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "SaveAsDraftButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CompletePackingToTransitShippingButton(Properties properties){
CompletePackingToTransitShippingButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CompletePackingToTransitShippingButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CompletePackingToTransitShippingButton).click(CompletePackingToTransitShippingButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CompletePackingToTransitShippingButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CompletePackingToTransitShippingButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CompletePackingToTransitShippingButton(String attributeName, String expectedValue){
if(CompletePackingToTransitShippingButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CompletePackingToTransitShippingButton(WebDriver driver, Properties properties){
if (getElement_CompletePackingToTransitShippingButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "CompletePackingToTransitShippingButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CompletePackingToTransitShippingButton(driver, properties)==null) return null;
}
CompletePackingToTransitShippingButton.isDisplayed();
return CompletePackingToTransitShippingButton;
}

public WebElement verifyEnabled_CompletePackingToTransitShippingButton(Properties properties) throws Exception {
try{
CompletePackingToTransitShippingButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CompletePackingToTransitShippingButton.isEnabled()) {
throw new Exception("CompletePackingToTransitShippingButton is not Enabled");
}
return CompletePackingToTransitShippingButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CompletePackingToTransitShippingButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "CompletePackingToTransitShippingButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_GenerateShippingManifestButton(Properties properties){
GenerateShippingManifestButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenerateShippingManifestButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GenerateShippingManifestButton).click(GenerateShippingManifestButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenerateShippingManifestButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenerateShippingManifestButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenerateShippingManifestButton(String attributeName, String expectedValue){
if(GenerateShippingManifestButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenerateShippingManifestButton(WebDriver driver, Properties properties){
if (getElement_GenerateShippingManifestButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "GenerateShippingManifestButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GenerateShippingManifestButton(driver, properties)==null) return null;
}
GenerateShippingManifestButton.isDisplayed();
return GenerateShippingManifestButton;
}

public WebElement verifyEnabled_GenerateShippingManifestButton(Properties properties) throws Exception {
try{
GenerateShippingManifestButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GenerateShippingManifestButton.isEnabled()) {
throw new Exception("GenerateShippingManifestButton is not Enabled");
}
return GenerateShippingManifestButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenerateShippingManifestButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "GenerateShippingManifestButton");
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
ObjectRepository.updateRepository(INV_RtnToHPPackPg.PAGE, "CancelButton");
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
return waitForObject(driver, properties, INV_RtnToHPPackPg.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_RtnToHPPackPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [ShipFromHPLabel]";
if (verifyPresent_ShipFromHPLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [ShipToHPLabel]";
if (verifyPresent_ShipToHPLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [ReturnTypeLabel]";
if (verifyPresent_ReturnTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [RetStatusLabel]";
if (verifyPresent_RetStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [RetIDLabel]";
if (verifyPresent_RetIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [DeliveryMethodDropDown]";
if (verifyPresent_DeliveryMethodDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [CarrierTrackingNumberTextBox]";
if (verifyPresent_CarrierTrackingNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [ShippingPaymentTypeCheckBox]";
if (verifyPresent_ShippingPaymentTypeCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [ShippingCommentsTextBox]";
if (verifyPresent_ShippingCommentsTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [Container1CheckBox]";
if (verifyPresent_Container1CheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [ContainerWaight1TextBox]";
if (verifyPresent_ContainerWaight1TextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [ShippingLabelTextBox]";
if (verifyPresent_ShippingLabelTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [ShippingLabelDropDown]";
if (verifyPresent_ShippingLabelDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [ShippingLabelButton]";
if (verifyPresent_ShippingLabelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [PackingReportDropDown]";
if (verifyPresent_PackingReportDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [PackingReportButton]";
if (verifyPresent_PackingReportButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [NotDeliveredButton]";
if (verifyPresent_NotDeliveredButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [ResetToPackedButton]";
if (verifyPresent_ResetToPackedButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [DeliveredButton]";
if (verifyPresent_DeliveredButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [CompletePackingButton]";
if (verifyPresent_CompletePackingButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [CompleteShippingButton]";
if (verifyPresent_CompleteShippingButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [SaveAsDraftButton]";
if (verifyPresent_SaveAsDraftButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [CompletePackingToTransitShippingButton]";
if (verifyPresent_CompletePackingToTransitShippingButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [GenerateShippingManifestButton]";
if (verifyPresent_GenerateShippingManifestButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPackPg [CancelButton]";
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
