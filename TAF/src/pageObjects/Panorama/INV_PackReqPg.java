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

public class INV_PackReqPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_PackReqPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipToHPLabel")
private WebElement ShipToHPLabel;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequisitionTypeLabel")
private WebElement RequisitionTypeLabel;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PickupDateDropDown")
private WebElement PickupDateDropDown;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReqStatusLabel")
private WebElement ReqStatusLabel;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReqIDLabel")
private WebElement ReqIDLabel;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeliveryMethodDropDown")
private WebElement DeliveryMethodDropDown;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PickedQTYTextBox")
private WebElement PickedQTYTextBox;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RemainingQTYToPackTextBox")
private WebElement RemainingQTYToPackTextBox;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddContainerButton")
private WebElement AddContainerButton;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Container1CheckBox")
private WebElement Container1CheckBox;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PrintShippingLabelDropDown")
private WebElement PrintShippingLabelDropDown;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PrintLabelsButton")
private WebElement PrintLabelsButton;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PackingReportDropDown")
private WebElement PackingReportDropDown;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PrintReportButton")
private WebElement PrintReportButton;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelRequisitionButton")
private WebElement CancelRequisitionButton;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NotDeliveredButton")
private WebElement NotDeliveredButton;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResetToPackedButton")
private WebElement ResetToPackedButton;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeliveredButton")
private WebElement DeliveredButton;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AttachDocumentButton")
private WebElement AttachDocumentButton;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CompletePackingButton")
private WebElement CompletePackingButton;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CompleteShippingButton")
private WebElement CompleteShippingButton;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveAsDraftButton")
private WebElement SaveAsDraftButton;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CompletePackingToTransitShippingButton")
private WebElement CompletePackingToTransitShippingButton;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenerateShippingManifestButton")
private WebElement GenerateShippingManifestButton;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0160ShippingLabelWebElement")
private WebElement RO0160ShippingLabelWebElement;

@SearchWith (inPage = INV_PackReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0150BPackingSlipWebElement")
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
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "PageTitleLabel");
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
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "ShipToHPLabel");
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
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "ShipToHPLabel");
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
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "RequisitionTypeLabel");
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
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "RequisitionTypeLabel");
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
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "PickupDateDropDown");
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
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "PickupDateDropDown");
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
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "ReqStatusLabel");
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
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "ReqStatusLabel");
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
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "ReqIDLabel");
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
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "ReqIDLabel");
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
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "DeliveryMethodDropDown");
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
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "DeliveryMethodDropDown");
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

public void fill_PickedQTYTextBox(String expectedValue, long millis) throws Exception {
PickedQTYTextBox.clear();
if(expectedValue.trim().length()>0){
PickedQTYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PickedQTYTextBox(Properties properties){
PickedQTYTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PickedQTYTextBox(Properties properties){
PickedQTYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PickedQTYTextBox(){
return PickedQTYTextBox.getAttribute("value");
}

public void assertText_PickedQTYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PickedQTYTextBox.getText());
}

public boolean verifyText_PickedQTYTextBox(String expectedValue){
if(PickedQTYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PickedQTYTextBox(String attributeName, String expectedValue){
if(PickedQTYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PickedQTYTextBox(WebDriver driver, Properties properties){
if (getElement_PickedQTYTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "PickedQTYTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PickedQTYTextBox(driver, properties)==null) return null;
}
PickedQTYTextBox.isDisplayed();
return PickedQTYTextBox;
}

public WebElement verifyEnabled_PickedQTYTextBox(Properties properties) throws Exception {
try{
PickedQTYTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PickedQTYTextBox.isEnabled()) {
throw new Exception("PickedQTYTextBox is not Enabled");
}
return PickedQTYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PickedQTYTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "PickedQTYTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PickedQTYTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PickedQTYTextBox).perform();
PickedQTYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RemainingQTYToPackTextBox(String expectedValue, long millis) throws Exception {
RemainingQTYToPackTextBox.clear();
if(expectedValue.trim().length()>0){
RemainingQTYToPackTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RemainingQTYToPackTextBox(Properties properties){
RemainingQTYToPackTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RemainingQTYToPackTextBox(Properties properties){
RemainingQTYToPackTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RemainingQTYToPackTextBox(){
return RemainingQTYToPackTextBox.getAttribute("value");
}

public void assertText_RemainingQTYToPackTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RemainingQTYToPackTextBox.getText());
}

public boolean verifyText_RemainingQTYToPackTextBox(String expectedValue){
if(RemainingQTYToPackTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RemainingQTYToPackTextBox(String attributeName, String expectedValue){
if(RemainingQTYToPackTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RemainingQTYToPackTextBox(WebDriver driver, Properties properties){
if (getElement_RemainingQTYToPackTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "RemainingQTYToPackTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RemainingQTYToPackTextBox(driver, properties)==null) return null;
}
RemainingQTYToPackTextBox.isDisplayed();
return RemainingQTYToPackTextBox;
}

public WebElement verifyEnabled_RemainingQTYToPackTextBox(Properties properties) throws Exception {
try{
RemainingQTYToPackTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RemainingQTYToPackTextBox.isEnabled()) {
throw new Exception("RemainingQTYToPackTextBox is not Enabled");
}
return RemainingQTYToPackTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RemainingQTYToPackTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "RemainingQTYToPackTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RemainingQTYToPackTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RemainingQTYToPackTextBox).perform();
RemainingQTYToPackTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddContainerButton(Properties properties){
AddContainerButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddContainerButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddContainerButton).click(AddContainerButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddContainerButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddContainerButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddContainerButton(String attributeName, String expectedValue){
if(AddContainerButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddContainerButton(WebDriver driver, Properties properties){
if (getElement_AddContainerButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "AddContainerButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddContainerButton(driver, properties)==null) return null;
}
AddContainerButton.isDisplayed();
return AddContainerButton;
}

public WebElement verifyEnabled_AddContainerButton(Properties properties) throws Exception {
try{
AddContainerButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddContainerButton.isEnabled()) {
throw new Exception("AddContainerButton is not Enabled");
}
return AddContainerButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddContainerButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "AddContainerButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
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
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "Container1CheckBox");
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
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "Container1CheckBox");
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

public boolean verifyAttribute_PrintShippingLabelDropDown(String attributeName, String expectedValue){
if(PrintShippingLabelDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintShippingLabelDropDown(WebDriver driver, Properties properties){
if (getElement_PrintShippingLabelDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "PrintShippingLabelDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PrintShippingLabelDropDown(driver, properties)==null) return null;
}
PrintShippingLabelDropDown.isDisplayed();
return PrintShippingLabelDropDown;
}

public WebElement verifyEnabled_PrintShippingLabelDropDown(Properties properties) throws Exception {
try{
PrintShippingLabelDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PrintShippingLabelDropDown.isEnabled()) {
throw new Exception("PrintShippingLabelDropDown is not Enabled");
}
return PrintShippingLabelDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintShippingLabelDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "PrintShippingLabelDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PrintShippingLabelDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (PrintShippingLabelDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_PrintShippingLabelDropDown(String inputdata, Properties properties){
new Select (PrintShippingLabelDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PrintShippingLabelDropDown(){
return new Select (PrintShippingLabelDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PrintShippingLabelDropDown(){
return new Select (PrintShippingLabelDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_PrintLabelsButton(Properties properties){
PrintLabelsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintLabelsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PrintLabelsButton).click(PrintLabelsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintLabelsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintLabelsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintLabelsButton(String attributeName, String expectedValue){
if(PrintLabelsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintLabelsButton(WebDriver driver, Properties properties){
if (getElement_PrintLabelsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "PrintLabelsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PrintLabelsButton(driver, properties)==null) return null;
}
PrintLabelsButton.isDisplayed();
return PrintLabelsButton;
}

public WebElement verifyEnabled_PrintLabelsButton(Properties properties) throws Exception {
try{
PrintLabelsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PrintLabelsButton.isEnabled()) {
throw new Exception("PrintLabelsButton is not Enabled");
}
return PrintLabelsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintLabelsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "PrintLabelsButton");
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
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "PackingReportDropDown");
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
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "PackingReportDropDown");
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

public void click_PrintReportButton(Properties properties){
PrintReportButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintReportButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PrintReportButton).click(PrintReportButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintReportButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintReportButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintReportButton(String attributeName, String expectedValue){
if(PrintReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintReportButton(WebDriver driver, Properties properties){
if (getElement_PrintReportButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "PrintReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PrintReportButton(driver, properties)==null) return null;
}
PrintReportButton.isDisplayed();
return PrintReportButton;
}

public WebElement verifyEnabled_PrintReportButton(Properties properties) throws Exception {
try{
PrintReportButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PrintReportButton.isEnabled()) {
throw new Exception("PrintReportButton is not Enabled");
}
return PrintReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintReportButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "PrintReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelRequisitionButton(Properties properties){
CancelRequisitionButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelRequisitionButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancelRequisitionButton).click(CancelRequisitionButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelRequisitionButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelRequisitionButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelRequisitionButton(String attributeName, String expectedValue){
if(CancelRequisitionButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelRequisitionButton(WebDriver driver, Properties properties){
if (getElement_CancelRequisitionButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "CancelRequisitionButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CancelRequisitionButton(driver, properties)==null) return null;
}
CancelRequisitionButton.isDisplayed();
return CancelRequisitionButton;
}

public WebElement verifyEnabled_CancelRequisitionButton(Properties properties) throws Exception {
try{
CancelRequisitionButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CancelRequisitionButton.isEnabled()) {
throw new Exception("CancelRequisitionButton is not Enabled");
}
return CancelRequisitionButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelRequisitionButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "CancelRequisitionButton");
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
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "NotDeliveredButton");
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
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "NotDeliveredButton");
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
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "ResetToPackedButton");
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
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "ResetToPackedButton");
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
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "DeliveredButton");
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
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "DeliveredButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AttachDocumentButton(Properties properties){
AttachDocumentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AttachDocumentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AttachDocumentButton).click(AttachDocumentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AttachDocumentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AttachDocumentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AttachDocumentButton(String attributeName, String expectedValue){
if(AttachDocumentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AttachDocumentButton(WebDriver driver, Properties properties){
if (getElement_AttachDocumentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "AttachDocumentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AttachDocumentButton(driver, properties)==null) return null;
}
AttachDocumentButton.isDisplayed();
return AttachDocumentButton;
}

public WebElement verifyEnabled_AttachDocumentButton(Properties properties) throws Exception {
try{
AttachDocumentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AttachDocumentButton.isEnabled()) {
throw new Exception("AttachDocumentButton is not Enabled");
}
return AttachDocumentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AttachDocumentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "AttachDocumentButton");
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
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "CompletePackingButton");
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
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "CompletePackingButton");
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
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "CompleteShippingButton");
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
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "CompleteShippingButton");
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
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "SaveAsDraftButton");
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
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "SaveAsDraftButton");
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
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "CompletePackingToTransitShippingButton");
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
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "CompletePackingToTransitShippingButton");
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
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "GenerateShippingManifestButton");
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
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "GenerateShippingManifestButton");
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
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "CancelButton");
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
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "CancelButton");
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
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "RO0160ShippingLabelWebElement");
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
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "RO0160ShippingLabelWebElement");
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
ObjectRepository.updateRepository(INV_PackReqPg.PAGE, "RO0150BPackingSlipWebElement");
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
return waitForObject(driver, properties, INV_PackReqPg.PAGE, "RO0150BPackingSlipWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_PackReqPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [ShipToHPLabel]";
if (verifyPresent_ShipToHPLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [RequisitionTypeLabel]";
if (verifyPresent_RequisitionTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [PickupDateDropDown]";
if (verifyPresent_PickupDateDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [ReqStatusLabel]";
if (verifyPresent_ReqStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [ReqIDLabel]";
if (verifyPresent_ReqIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [DeliveryMethodDropDown]";
if (verifyPresent_DeliveryMethodDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [PrintShippingLabelDropDown]";
if (verifyPresent_PrintShippingLabelDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [PrintLabelsButton]";
if (verifyPresent_PrintLabelsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [PackingReportDropDown]";
if (verifyPresent_PackingReportDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [PrintReportButton]";
if (verifyPresent_PrintReportButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [CancelRequisitionButton]";
if (verifyPresent_CancelRequisitionButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [NotDeliveredButton]";
if (verifyPresent_NotDeliveredButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [ResetToPackedButton]";
if (verifyPresent_ResetToPackedButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [DeliveredButton]";
if (verifyPresent_DeliveredButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [AttachDocumentButton]";
if (verifyPresent_AttachDocumentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [CompletePackingButton]";
if (verifyPresent_CompletePackingButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [CompleteShippingButton]";
if (verifyPresent_CompleteShippingButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [SaveAsDraftButton]";
if (verifyPresent_SaveAsDraftButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [CompletePackingToTransitShippingButton]";
if (verifyPresent_CompletePackingToTransitShippingButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [GenerateShippingManifestButton]";
if (verifyPresent_GenerateShippingManifestButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [CancelButton]";
if (verifyPresent_CancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [RO0160ShippingLabelWebElement]";
if (verifyPresent_RO0160ShippingLabelWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [RO0150BPackingSlipWebElement]";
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
