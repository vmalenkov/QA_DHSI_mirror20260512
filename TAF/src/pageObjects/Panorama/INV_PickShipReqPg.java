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

public class INV_PickShipReqPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_PickShipReqPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_PickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_PickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipToHPLabel")
private WebElement ShipToHPLabel;

@SearchWith (inPage = INV_PickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequisitionTypeLabel")
private WebElement RequisitionTypeLabel;

@SearchWith (inPage = INV_PickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PickupDateDropDown")
private WebElement PickupDateDropDown;

@SearchWith (inPage = INV_PickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReqStatusLabel")
private WebElement ReqStatusLabel;

@SearchWith (inPage = INV_PickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReqIDLabel")
private WebElement ReqIDLabel;

@SearchWith (inPage = INV_PickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeliveryMethodDropDown")
private WebElement DeliveryMethodDropDown;

@SearchWith (inPage = INV_PickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PickQTYRow1TextBox")
private WebElement PickQTYRow1TextBox;

@SearchWith (inPage = INV_PickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelReqButton")
private WebElement CancelReqButton;

@SearchWith (inPage = INV_PickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AttachDocButton")
private WebElement AttachDocButton;

@SearchWith (inPage = INV_PickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveAsDraftButton")
private WebElement SaveAsDraftButton;

@SearchWith (inPage = INV_PickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CompletePickingButton")
private WebElement CompletePickingButton;

@SearchWith (inPage = INV_PickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CompletePickingToPackingButton")
private WebElement CompletePickingToPackingButton;

@SearchWith (inPage = INV_PickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

@SearchWith (inPage = INV_PickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0160ShippingLabelWebElement")
private WebElement RO0160ShippingLabelWebElement;

@SearchWith (inPage = INV_PickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0150BPackingSlipWebElement")
private WebElement RO0150BPackingSlipWebElement;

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
ObjectRepository.updateRepository(INV_PickShipReqPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_PickShipReqPg.PAGE, "PageTitleLabel");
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
ObjectRepository.updateRepository(INV_PickShipReqPg.PAGE, "ShipToHPLabel");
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
return waitForObject(driver, properties, INV_PickShipReqPg.PAGE, "ShipToHPLabel");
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

public void click_RequisitionTypeLabel(Properties properties){
RequisitionTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionTypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionTypeLabel).click(RequisitionTypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionTypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RequisitionTypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RequisitionTypeLabel(){
return RequisitionTypeLabel.getText();
}

public void assertText_RequisitionTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RequisitionTypeLabel.getText());
}

public boolean verifyText_RequisitionTypeLabel(String expectedValue){
if(RequisitionTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequisitionTypeLabel(String attributeName, String expectedValue){
if(RequisitionTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequisitionTypeLabel(WebDriver driver, Properties properties){
if (getElement_RequisitionTypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PickShipReqPg.PAGE, "RequisitionTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RequisitionTypeLabel(driver, properties)==null) return null;
}
RequisitionTypeLabel.isDisplayed();
return RequisitionTypeLabel;
}

public WebElement verifyEnabled_RequisitionTypeLabel(Properties properties) throws Exception {
try{
RequisitionTypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RequisitionTypeLabel.isEnabled()) {
throw new Exception("RequisitionTypeLabel is not Enabled");
}
return RequisitionTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequisitionTypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PickShipReqPg.PAGE, "RequisitionTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequisitionTypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionTypeLabel).perform();
RequisitionTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PickupDateDropDown(String attributeName, String expectedValue){
if(PickupDateDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PickupDateDropDown(WebDriver driver, Properties properties){
if (getElement_PickupDateDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PickShipReqPg.PAGE, "PickupDateDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PickupDateDropDown(driver, properties)==null) return null;
}
PickupDateDropDown.isDisplayed();
return PickupDateDropDown;
}

public WebElement verifyEnabled_PickupDateDropDown(Properties properties) throws Exception {
try{
PickupDateDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PickupDateDropDown.isEnabled()) {
throw new Exception("PickupDateDropDown is not Enabled");
}
return PickupDateDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PickupDateDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PickShipReqPg.PAGE, "PickupDateDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PickupDateDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (PickupDateDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_PickupDateDropDown(String inputdata, Properties properties){
new Select (PickupDateDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PickupDateDropDown(){
return new Select (PickupDateDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PickupDateDropDown(){
return new Select (PickupDateDropDown).getFirstSelectedOption().getAttribute("value");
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
ObjectRepository.updateRepository(INV_PickShipReqPg.PAGE, "ReqStatusLabel");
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
return waitForObject(driver, properties, INV_PickShipReqPg.PAGE, "ReqStatusLabel");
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
ObjectRepository.updateRepository(INV_PickShipReqPg.PAGE, "ReqIDLabel");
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
return waitForObject(driver, properties, INV_PickShipReqPg.PAGE, "ReqIDLabel");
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
ObjectRepository.updateRepository(INV_PickShipReqPg.PAGE, "DeliveryMethodDropDown");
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
return waitForObject(driver, properties, INV_PickShipReqPg.PAGE, "DeliveryMethodDropDown");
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

public void fill_PickQTYRow1TextBox(String expectedValue, long millis) throws Exception {
PickQTYRow1TextBox.clear();
if(expectedValue.trim().length()>0){
PickQTYRow1TextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PickQTYRow1TextBox(Properties properties){
PickQTYRow1TextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PickQTYRow1TextBox(Properties properties){
PickQTYRow1TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PickQTYRow1TextBox(){
return PickQTYRow1TextBox.getAttribute("value");
}

public void assertText_PickQTYRow1TextBox(String expectedValue){
Assert.assertEquals(expectedValue, PickQTYRow1TextBox.getText());
}

public boolean verifyText_PickQTYRow1TextBox(String expectedValue){
if(PickQTYRow1TextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PickQTYRow1TextBox(String attributeName, String expectedValue){
if(PickQTYRow1TextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PickQTYRow1TextBox(WebDriver driver, Properties properties){
if (getElement_PickQTYRow1TextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PickShipReqPg.PAGE, "PickQTYRow1TextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PickQTYRow1TextBox(driver, properties)==null) return null;
}
PickQTYRow1TextBox.isDisplayed();
return PickQTYRow1TextBox;
}

public WebElement verifyEnabled_PickQTYRow1TextBox(Properties properties) throws Exception {
try{
PickQTYRow1TextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PickQTYRow1TextBox.isEnabled()) {
throw new Exception("PickQTYRow1TextBox is not Enabled");
}
return PickQTYRow1TextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PickQTYRow1TextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PickShipReqPg.PAGE, "PickQTYRow1TextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PickQTYRow1TextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PickQTYRow1TextBox).perform();
PickQTYRow1TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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
ObjectRepository.updateRepository(INV_PickShipReqPg.PAGE, "CancelReqButton");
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
return waitForObject(driver, properties, INV_PickShipReqPg.PAGE, "CancelReqButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AttachDocButton(Properties properties){
AttachDocButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AttachDocButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AttachDocButton).click(AttachDocButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AttachDocButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AttachDocButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AttachDocButton(String attributeName, String expectedValue){
if(AttachDocButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AttachDocButton(WebDriver driver, Properties properties){
if (getElement_AttachDocButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PickShipReqPg.PAGE, "AttachDocButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AttachDocButton(driver, properties)==null) return null;
}
AttachDocButton.isDisplayed();
return AttachDocButton;
}

public WebElement verifyEnabled_AttachDocButton(Properties properties) throws Exception {
try{
AttachDocButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AttachDocButton.isEnabled()) {
throw new Exception("AttachDocButton is not Enabled");
}
return AttachDocButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AttachDocButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PickShipReqPg.PAGE, "AttachDocButton");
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
ObjectRepository.updateRepository(INV_PickShipReqPg.PAGE, "SaveAsDraftButton");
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
return waitForObject(driver, properties, INV_PickShipReqPg.PAGE, "SaveAsDraftButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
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
ObjectRepository.updateRepository(INV_PickShipReqPg.PAGE, "CompletePickingButton");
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
return waitForObject(driver, properties, INV_PickShipReqPg.PAGE, "CompletePickingButton");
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
ObjectRepository.updateRepository(INV_PickShipReqPg.PAGE, "CompletePickingToPackingButton");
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
return waitForObject(driver, properties, INV_PickShipReqPg.PAGE, "CompletePickingToPackingButton");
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
ObjectRepository.updateRepository(INV_PickShipReqPg.PAGE, "CancelButton");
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
return waitForObject(driver, properties, INV_PickShipReqPg.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0160ShippingLabelWebElement(Properties properties){
RO0160ShippingLabelWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0160ShippingLabelWebElement(){
return RO0160ShippingLabelWebElement.getText();
}

public void assertText_RO0160ShippingLabelWebElement(String expectedValue){
Assert.assertEquals(expectedValue, RO0160ShippingLabelWebElement.getText());
}

public boolean verifyText_RO0160ShippingLabelWebElement(String expectedValue){
if(RO0160ShippingLabelWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0160ShippingLabelWebElement(String attributeName, String expectedValue){
if(RO0160ShippingLabelWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0160ShippingLabelWebElement(WebDriver driver, Properties properties){
if (getElement_RO0160ShippingLabelWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PickShipReqPg.PAGE, "RO0160ShippingLabelWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0160ShippingLabelWebElement(driver, properties)==null) return null;
}
RO0160ShippingLabelWebElement.isDisplayed();
return RO0160ShippingLabelWebElement;
}

public WebElement verifyEnabled_RO0160ShippingLabelWebElement(Properties properties) throws Exception {
try{
RO0160ShippingLabelWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0160ShippingLabelWebElement.isEnabled()) {
throw new Exception("RO0160ShippingLabelWebElement is not Enabled");
}
return RO0160ShippingLabelWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0160ShippingLabelWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PickShipReqPg.PAGE, "RO0160ShippingLabelWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0150BPackingSlipWebElement(Properties properties){
RO0150BPackingSlipWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0150BPackingSlipWebElement(){
return RO0150BPackingSlipWebElement.getText();
}

public void assertText_RO0150BPackingSlipWebElement(String expectedValue){
Assert.assertEquals(expectedValue, RO0150BPackingSlipWebElement.getText());
}

public boolean verifyText_RO0150BPackingSlipWebElement(String expectedValue){
if(RO0150BPackingSlipWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0150BPackingSlipWebElement(String attributeName, String expectedValue){
if(RO0150BPackingSlipWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150BPackingSlipWebElement(WebDriver driver, Properties properties){
if (getElement_RO0150BPackingSlipWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PickShipReqPg.PAGE, "RO0150BPackingSlipWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0150BPackingSlipWebElement(driver, properties)==null) return null;
}
RO0150BPackingSlipWebElement.isDisplayed();
return RO0150BPackingSlipWebElement;
}

public WebElement verifyEnabled_RO0150BPackingSlipWebElement(Properties properties) throws Exception {
try{
RO0150BPackingSlipWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0150BPackingSlipWebElement.isEnabled()) {
throw new Exception("RO0150BPackingSlipWebElement is not Enabled");
}
return RO0150BPackingSlipWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150BPackingSlipWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PickShipReqPg.PAGE, "RO0150BPackingSlipWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_PickShipReqPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [ShipToHPLabel]";
if (verifyPresent_ShipToHPLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [RequisitionTypeLabel]";
if (verifyPresent_RequisitionTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [PickupDateDropDown]";
if (verifyPresent_PickupDateDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [ReqStatusLabel]";
if (verifyPresent_ReqStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [ReqIDLabel]";
if (verifyPresent_ReqIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [DeliveryMethodDropDown]";
if (verifyPresent_DeliveryMethodDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [PickQTYRow1TextBox]";
if (verifyPresent_PickQTYRow1TextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [CancelReqButton]";
if (verifyPresent_CancelReqButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [AttachDocButton]";
if (verifyPresent_AttachDocButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [SaveAsDraftButton]";
if (verifyPresent_SaveAsDraftButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [CompletePickingButton]";
if (verifyPresent_CompletePickingButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [CompletePickingToPackingButton]";
if (verifyPresent_CompletePickingToPackingButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [CancelButton]";
if (verifyPresent_CancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [RO0160ShippingLabelWebElement]";
if (verifyPresent_RO0160ShippingLabelWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [RO0150BPackingSlipWebElement]";
if (verifyPresent_RO0150BPackingSlipWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
