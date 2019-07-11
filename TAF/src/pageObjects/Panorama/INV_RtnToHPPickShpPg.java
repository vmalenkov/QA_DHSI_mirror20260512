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

public class INV_RtnToHPPickShpPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_RtnToHPPickShpPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_RtnToHPPickShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_RtnToHPPickShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipFromHPLabel")
private WebElement ShipFromHPLabel;

@SearchWith (inPage = INV_RtnToHPPickShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipToHPLabel")
private WebElement ShipToHPLabel;

@SearchWith (inPage = INV_RtnToHPPickShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnTypeLabel")
private WebElement ReturnTypeLabel;

@SearchWith (inPage = INV_RtnToHPPickShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RetStatusLabel")
private WebElement RetStatusLabel;

@SearchWith (inPage = INV_RtnToHPPickShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RetIDLabel")
private WebElement RetIDLabel;

@SearchWith (inPage = INV_RtnToHPPickShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeliveryMethodDropDown")
private WebElement DeliveryMethodDropDown;

@SearchWith (inPage = INV_RtnToHPPickShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CarrierTrackingNumberTextBox")
private WebElement CarrierTrackingNumberTextBox;

@SearchWith (inPage = INV_RtnToHPPickShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShippingPaymentTypeCheckBox")
private WebElement ShippingPaymentTypeCheckBox;

@SearchWith (inPage = INV_RtnToHPPickShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShippingCommentsTextBox")
private WebElement ShippingCommentsTextBox;

@SearchWith (inPage = INV_RtnToHPPickShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CompletePickingButton")
private WebElement CompletePickingButton;

@SearchWith (inPage = INV_RtnToHPPickShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CompletePickingToPackingButton")
private WebElement CompletePickingToPackingButton;

@SearchWith (inPage = INV_RtnToHPPickShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PickQTY1TextBox")
private WebElement PickQTY1TextBox;

@SearchWith (inPage = INV_RtnToHPPickShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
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
ObjectRepository.updateRepository(INV_RtnToHPPickShpPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_RtnToHPPickShpPg.PAGE, "PageTitleLabel");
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
ObjectRepository.updateRepository(INV_RtnToHPPickShpPg.PAGE, "ShipFromHPLabel");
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
return waitForObject(driver, properties, INV_RtnToHPPickShpPg.PAGE, "ShipFromHPLabel");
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
ObjectRepository.updateRepository(INV_RtnToHPPickShpPg.PAGE, "ShipToHPLabel");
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
return waitForObject(driver, properties, INV_RtnToHPPickShpPg.PAGE, "ShipToHPLabel");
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
ObjectRepository.updateRepository(INV_RtnToHPPickShpPg.PAGE, "ReturnTypeLabel");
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
return waitForObject(driver, properties, INV_RtnToHPPickShpPg.PAGE, "ReturnTypeLabel");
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
ObjectRepository.updateRepository(INV_RtnToHPPickShpPg.PAGE, "RetStatusLabel");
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
return waitForObject(driver, properties, INV_RtnToHPPickShpPg.PAGE, "RetStatusLabel");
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
ObjectRepository.updateRepository(INV_RtnToHPPickShpPg.PAGE, "RetIDLabel");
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
return waitForObject(driver, properties, INV_RtnToHPPickShpPg.PAGE, "RetIDLabel");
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
ObjectRepository.updateRepository(INV_RtnToHPPickShpPg.PAGE, "DeliveryMethodDropDown");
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
return waitForObject(driver, properties, INV_RtnToHPPickShpPg.PAGE, "DeliveryMethodDropDown");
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
ObjectRepository.updateRepository(INV_RtnToHPPickShpPg.PAGE, "CarrierTrackingNumberTextBox");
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
return waitForObject(driver, properties, INV_RtnToHPPickShpPg.PAGE, "CarrierTrackingNumberTextBox");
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
ObjectRepository.updateRepository(INV_RtnToHPPickShpPg.PAGE, "ShippingPaymentTypeCheckBox");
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
return waitForObject(driver, properties, INV_RtnToHPPickShpPg.PAGE, "ShippingPaymentTypeCheckBox");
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
ObjectRepository.updateRepository(INV_RtnToHPPickShpPg.PAGE, "ShippingCommentsTextBox");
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
return waitForObject(driver, properties, INV_RtnToHPPickShpPg.PAGE, "ShippingCommentsTextBox");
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

public void click_CompletePickingButton(Properties properties){
CompletePickingButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CompletePickingButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CompletePickingButton).click(CompletePickingButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CompletePickingButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CompletePickingButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CompletePickingButton(String attributeName, String expectedValue){
if(CompletePickingButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CompletePickingButton(WebDriver driver, Properties properties){
if (getElement_CompletePickingButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnToHPPickShpPg.PAGE, "CompletePickingButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CompletePickingButton(driver, properties)==null) return null;
}
CompletePickingButton.isDisplayed();
return CompletePickingButton;
}

public WebElement verifyEnabled_CompletePickingButton(Properties properties) throws Exception {
try{
CompletePickingButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CompletePickingButton.isEnabled()) {
throw new Exception("CompletePickingButton is not Enabled");
}
return CompletePickingButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CompletePickingButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnToHPPickShpPg.PAGE, "CompletePickingButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CompletePickingToPackingButton(Properties properties){
CompletePickingToPackingButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CompletePickingToPackingButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CompletePickingToPackingButton).click(CompletePickingToPackingButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CompletePickingToPackingButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CompletePickingToPackingButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CompletePickingToPackingButton(String attributeName, String expectedValue){
if(CompletePickingToPackingButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CompletePickingToPackingButton(WebDriver driver, Properties properties){
if (getElement_CompletePickingToPackingButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnToHPPickShpPg.PAGE, "CompletePickingToPackingButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CompletePickingToPackingButton(driver, properties)==null) return null;
}
CompletePickingToPackingButton.isDisplayed();
return CompletePickingToPackingButton;
}

public WebElement verifyEnabled_CompletePickingToPackingButton(Properties properties) throws Exception {
try{
CompletePickingToPackingButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CompletePickingToPackingButton.isEnabled()) {
throw new Exception("CompletePickingToPackingButton is not Enabled");
}
return CompletePickingToPackingButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CompletePickingToPackingButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnToHPPickShpPg.PAGE, "CompletePickingToPackingButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_PickQTY1TextBox(String expectedValue, long millis) throws Exception {
PickQTY1TextBox.clear();
if(expectedValue.trim().length()>0){
PickQTY1TextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PickQTY1TextBox(Properties properties){
PickQTY1TextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PickQTY1TextBox(Properties properties){
PickQTY1TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PickQTY1TextBox(){
return PickQTY1TextBox.getAttribute("value");
}

public void assertText_PickQTY1TextBox(String expectedValue){
Assert.assertEquals(expectedValue, PickQTY1TextBox.getText());
}

public boolean verifyText_PickQTY1TextBox(String expectedValue){
if(PickQTY1TextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PickQTY1TextBox(String attributeName, String expectedValue){
if(PickQTY1TextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PickQTY1TextBox(WebDriver driver, Properties properties){
if (getElement_PickQTY1TextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_RtnToHPPickShpPg.PAGE, "PickQTY1TextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PickQTY1TextBox(driver, properties)==null) return null;
}
PickQTY1TextBox.isDisplayed();
return PickQTY1TextBox;
}

public WebElement verifyEnabled_PickQTY1TextBox(Properties properties) throws Exception {
try{
PickQTY1TextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PickQTY1TextBox.isEnabled()) {
throw new Exception("PickQTY1TextBox is not Enabled");
}
return PickQTY1TextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PickQTY1TextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_RtnToHPPickShpPg.PAGE, "PickQTY1TextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PickQTY1TextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PickQTY1TextBox).perform();
PickQTY1TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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
ObjectRepository.updateRepository(INV_RtnToHPPickShpPg.PAGE, "CancelButton");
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
return waitForObject(driver, properties, INV_RtnToHPPickShpPg.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_RtnToHPPickShpPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPickShpPg [ShipFromHPLabel]";
if (verifyPresent_ShipFromHPLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPickShpPg [ShipToHPLabel]";
if (verifyPresent_ShipToHPLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPickShpPg [ReturnTypeLabel]";
if (verifyPresent_ReturnTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPickShpPg [RetStatusLabel]";
if (verifyPresent_RetStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPickShpPg [RetIDLabel]";
if (verifyPresent_RetIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPickShpPg [DeliveryMethodDropDown]";
if (verifyPresent_DeliveryMethodDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPickShpPg [CarrierTrackingNumberTextBox]";
if (verifyPresent_CarrierTrackingNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPickShpPg [ShippingPaymentTypeCheckBox]";
if (verifyPresent_ShippingPaymentTypeCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPickShpPg [ShippingCommentsTextBox]";
if (verifyPresent_ShippingCommentsTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPickShpPg [CompletePickingButton]";
if (verifyPresent_CompletePickingButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPickShpPg [CompletePickingToPackingButton]";
if (verifyPresent_CompletePickingToPackingButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPickShpPg [PickQTY1TextBox]";
if (verifyPresent_PickQTY1TextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_RtnToHPPickShpPg [CancelButton]";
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
