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

public void click_ShipToHPLabel(){
ShipToHPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToHPLabel).click(ShipToHPLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipToHPLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ShipToHPLabel(){
if (getElement_ShipToHPLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ShipToHPLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ShipToHPLabel()==null) return null;
}
ShipToHPLabel.isDisplayed();
return ShipToHPLabel;
}

public WebElement verifyEnabled_ShipToHPLabel() throws Exception {
try{
ShipToHPLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ShipToHPLabel.isEnabled()) {
throw new Exception("ShipToHPLabel is not Enabled");
}
return ShipToHPLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipToHPLabel(){
try{
return waitForObject(this.PAGE, "ShipToHPLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipToHPLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToHPLabel).perform();
ShipToHPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionTypeLabel(){
RequisitionTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionTypeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionTypeLabel).click(RequisitionTypeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionTypeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RequisitionTypeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RequisitionTypeLabel(){
if (getElement_RequisitionTypeLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RequisitionTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RequisitionTypeLabel()==null) return null;
}
RequisitionTypeLabel.isDisplayed();
return RequisitionTypeLabel;
}

public WebElement verifyEnabled_RequisitionTypeLabel() throws Exception {
try{
RequisitionTypeLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RequisitionTypeLabel.isEnabled()) {
throw new Exception("RequisitionTypeLabel is not Enabled");
}
return RequisitionTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequisitionTypeLabel(){
try{
return waitForObject(this.PAGE, "RequisitionTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequisitionTypeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionTypeLabel).perform();
RequisitionTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PickupDateDropDown(String attributeName, String expectedValue){
if(PickupDateDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PickupDateDropDown(){
if (getElement_PickupDateDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PickupDateDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PickupDateDropDown()==null) return null;
}
PickupDateDropDown.isDisplayed();
return PickupDateDropDown;
}

public WebElement verifyEnabled_PickupDateDropDown() throws Exception {
try{
PickupDateDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PickupDateDropDown.isEnabled()) {
throw new Exception("PickupDateDropDown is not Enabled");
}
return PickupDateDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PickupDateDropDown(){
try{
return waitForObject(this.PAGE, "PickupDateDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PickupDateDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (PickupDateDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_PickupDateDropDown(String inputdata){
new Select (PickupDateDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PickupDateDropDown(){
return new Select (PickupDateDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PickupDateDropDown(){
return new Select (PickupDateDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_ReqStatusLabel(){
ReqStatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReqStatusLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReqStatusLabel).click(ReqStatusLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReqStatusLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReqStatusLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ReqStatusLabel(){
if (getElement_ReqStatusLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReqStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReqStatusLabel()==null) return null;
}
ReqStatusLabel.isDisplayed();
return ReqStatusLabel;
}

public WebElement verifyEnabled_ReqStatusLabel() throws Exception {
try{
ReqStatusLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReqStatusLabel.isEnabled()) {
throw new Exception("ReqStatusLabel is not Enabled");
}
return ReqStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReqStatusLabel(){
try{
return waitForObject(this.PAGE, "ReqStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReqStatusLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReqStatusLabel).perform();
ReqStatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReqIDLabel(){
ReqIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReqIDLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReqIDLabel).click(ReqIDLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReqIDLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReqIDLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ReqIDLabel(){
if (getElement_ReqIDLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReqIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReqIDLabel()==null) return null;
}
ReqIDLabel.isDisplayed();
return ReqIDLabel;
}

public WebElement verifyEnabled_ReqIDLabel() throws Exception {
try{
ReqIDLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReqIDLabel.isEnabled()) {
throw new Exception("ReqIDLabel is not Enabled");
}
return ReqIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReqIDLabel(){
try{
return waitForObject(this.PAGE, "ReqIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReqIDLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReqIDLabel).perform();
ReqIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeliveryMethodDropDown(String attributeName, String expectedValue){
if(DeliveryMethodDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeliveryMethodDropDown(){
if (getElement_DeliveryMethodDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "DeliveryMethodDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_DeliveryMethodDropDown()==null) return null;
}
DeliveryMethodDropDown.isDisplayed();
return DeliveryMethodDropDown;
}

public WebElement verifyEnabled_DeliveryMethodDropDown() throws Exception {
try{
DeliveryMethodDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!DeliveryMethodDropDown.isEnabled()) {
throw new Exception("DeliveryMethodDropDown is not Enabled");
}
return DeliveryMethodDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeliveryMethodDropDown(){
try{
return waitForObject(this.PAGE, "DeliveryMethodDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DeliveryMethodDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (DeliveryMethodDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_DeliveryMethodDropDown(String inputdata){
new Select (DeliveryMethodDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public  void clear_PickedQTYTextBox(){
PickedQTYTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PickedQTYTextBox(){
PickedQTYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PickedQTYTextBox(){
if (getElement_PickedQTYTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PickedQTYTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PickedQTYTextBox()==null) return null;
}
PickedQTYTextBox.isDisplayed();
return PickedQTYTextBox;
}

public WebElement verifyEnabled_PickedQTYTextBox() throws Exception {
try{
PickedQTYTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PickedQTYTextBox.isEnabled()) {
throw new Exception("PickedQTYTextBox is not Enabled");
}
return PickedQTYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PickedQTYTextBox(){
try{
return waitForObject(this.PAGE, "PickedQTYTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PickedQTYTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PickedQTYTextBox).perform();
PickedQTYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RemainingQTYToPackTextBox(String expectedValue, long millis) throws Exception {
RemainingQTYToPackTextBox.clear();
if(expectedValue.trim().length()>0){
RemainingQTYToPackTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RemainingQTYToPackTextBox(){
RemainingQTYToPackTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RemainingQTYToPackTextBox(){
RemainingQTYToPackTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RemainingQTYToPackTextBox(){
if (getElement_RemainingQTYToPackTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RemainingQTYToPackTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RemainingQTYToPackTextBox()==null) return null;
}
RemainingQTYToPackTextBox.isDisplayed();
return RemainingQTYToPackTextBox;
}

public WebElement verifyEnabled_RemainingQTYToPackTextBox() throws Exception {
try{
RemainingQTYToPackTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RemainingQTYToPackTextBox.isEnabled()) {
throw new Exception("RemainingQTYToPackTextBox is not Enabled");
}
return RemainingQTYToPackTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RemainingQTYToPackTextBox(){
try{
return waitForObject(this.PAGE, "RemainingQTYToPackTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RemainingQTYToPackTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RemainingQTYToPackTextBox).perform();
RemainingQTYToPackTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddContainerButton(){
AddContainerButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddContainerButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddContainerButton).click(AddContainerButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddContainerButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddContainerButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddContainerButton(String attributeName, String expectedValue){
if(AddContainerButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddContainerButton(){
if (getElement_AddContainerButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AddContainerButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AddContainerButton()==null) return null;
}
AddContainerButton.isDisplayed();
return AddContainerButton;
}

public WebElement verifyEnabled_AddContainerButton() throws Exception {
try{
AddContainerButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AddContainerButton.isEnabled()) {
throw new Exception("AddContainerButton is not Enabled");
}
return AddContainerButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddContainerButton(){
try{
return waitForObject(this.PAGE, "AddContainerButton");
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

public WebElement verifyPresent_Container1CheckBox(){
if (getElement_Container1CheckBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "Container1CheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_Container1CheckBox()==null) return null;
}
Container1CheckBox.isDisplayed();
return Container1CheckBox;
}

public WebElement verifyEnabled_Container1CheckBox() throws Exception {
try{
Container1CheckBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!Container1CheckBox.isEnabled()) {
throw new Exception("Container1CheckBox is not Enabled");
}
return Container1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Container1CheckBox(){
try{
return waitForObject(this.PAGE, "Container1CheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_Container1CheckBox(){
if(!Container1CheckBox.isSelected()){
Container1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_Container1CheckBox(){
if(Container1CheckBox.isSelected()){
Container1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PrintShippingLabelDropDown(){
if (getElement_PrintShippingLabelDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PrintShippingLabelDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PrintShippingLabelDropDown()==null) return null;
}
PrintShippingLabelDropDown.isDisplayed();
return PrintShippingLabelDropDown;
}

public WebElement verifyEnabled_PrintShippingLabelDropDown() throws Exception {
try{
PrintShippingLabelDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PrintShippingLabelDropDown.isEnabled()) {
throw new Exception("PrintShippingLabelDropDown is not Enabled");
}
return PrintShippingLabelDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintShippingLabelDropDown(){
try{
return waitForObject(this.PAGE, "PrintShippingLabelDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PrintShippingLabelDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (PrintShippingLabelDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_PrintShippingLabelDropDown(String inputdata){
new Select (PrintShippingLabelDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PrintShippingLabelDropDown(){
return new Select (PrintShippingLabelDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PrintShippingLabelDropDown(){
return new Select (PrintShippingLabelDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_PrintLabelsButton(){
PrintLabelsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintLabelsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PrintLabelsButton).click(PrintLabelsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintLabelsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintLabelsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintLabelsButton(String attributeName, String expectedValue){
if(PrintLabelsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintLabelsButton(){
if (getElement_PrintLabelsButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PrintLabelsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PrintLabelsButton()==null) return null;
}
PrintLabelsButton.isDisplayed();
return PrintLabelsButton;
}

public WebElement verifyEnabled_PrintLabelsButton() throws Exception {
try{
PrintLabelsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PrintLabelsButton.isEnabled()) {
throw new Exception("PrintLabelsButton is not Enabled");
}
return PrintLabelsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintLabelsButton(){
try{
return waitForObject(this.PAGE, "PrintLabelsButton");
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

public WebElement verifyPresent_PackingReportDropDown(){
if (getElement_PackingReportDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PackingReportDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PackingReportDropDown()==null) return null;
}
PackingReportDropDown.isDisplayed();
return PackingReportDropDown;
}

public WebElement verifyEnabled_PackingReportDropDown() throws Exception {
try{
PackingReportDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PackingReportDropDown.isEnabled()) {
throw new Exception("PackingReportDropDown is not Enabled");
}
return PackingReportDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PackingReportDropDown(){
try{
return waitForObject(this.PAGE, "PackingReportDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PackingReportDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (PackingReportDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_PackingReportDropDown(String inputdata){
new Select (PackingReportDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PackingReportDropDown(){
return new Select (PackingReportDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PackingReportDropDown(){
return new Select (PackingReportDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_PrintReportButton(){
PrintReportButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintReportButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PrintReportButton).click(PrintReportButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintReportButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintReportButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintReportButton(String attributeName, String expectedValue){
if(PrintReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintReportButton(){
if (getElement_PrintReportButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PrintReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PrintReportButton()==null) return null;
}
PrintReportButton.isDisplayed();
return PrintReportButton;
}

public WebElement verifyEnabled_PrintReportButton() throws Exception {
try{
PrintReportButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PrintReportButton.isEnabled()) {
throw new Exception("PrintReportButton is not Enabled");
}
return PrintReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintReportButton(){
try{
return waitForObject(this.PAGE, "PrintReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelRequisitionButton(){
CancelRequisitionButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelRequisitionButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CancelRequisitionButton).click(CancelRequisitionButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelRequisitionButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelRequisitionButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelRequisitionButton(String attributeName, String expectedValue){
if(CancelRequisitionButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelRequisitionButton(){
if (getElement_CancelRequisitionButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CancelRequisitionButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CancelRequisitionButton()==null) return null;
}
CancelRequisitionButton.isDisplayed();
return CancelRequisitionButton;
}

public WebElement verifyEnabled_CancelRequisitionButton() throws Exception {
try{
CancelRequisitionButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CancelRequisitionButton.isEnabled()) {
throw new Exception("CancelRequisitionButton is not Enabled");
}
return CancelRequisitionButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelRequisitionButton(){
try{
return waitForObject(this.PAGE, "CancelRequisitionButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NotDeliveredButton(){
NotDeliveredButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NotDeliveredButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(NotDeliveredButton).click(NotDeliveredButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NotDeliveredButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NotDeliveredButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NotDeliveredButton(String attributeName, String expectedValue){
if(NotDeliveredButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NotDeliveredButton(){
if (getElement_NotDeliveredButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "NotDeliveredButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_NotDeliveredButton()==null) return null;
}
NotDeliveredButton.isDisplayed();
return NotDeliveredButton;
}

public WebElement verifyEnabled_NotDeliveredButton() throws Exception {
try{
NotDeliveredButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!NotDeliveredButton.isEnabled()) {
throw new Exception("NotDeliveredButton is not Enabled");
}
return NotDeliveredButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NotDeliveredButton(){
try{
return waitForObject(this.PAGE, "NotDeliveredButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ResetToPackedButton(){
ResetToPackedButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResetToPackedButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ResetToPackedButton).click(ResetToPackedButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResetToPackedButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResetToPackedButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ResetToPackedButton(String attributeName, String expectedValue){
if(ResetToPackedButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResetToPackedButton(){
if (getElement_ResetToPackedButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ResetToPackedButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ResetToPackedButton()==null) return null;
}
ResetToPackedButton.isDisplayed();
return ResetToPackedButton;
}

public WebElement verifyEnabled_ResetToPackedButton() throws Exception {
try{
ResetToPackedButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ResetToPackedButton.isEnabled()) {
throw new Exception("ResetToPackedButton is not Enabled");
}
return ResetToPackedButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResetToPackedButton(){
try{
return waitForObject(this.PAGE, "ResetToPackedButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DeliveredButton(){
DeliveredButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeliveredButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DeliveredButton).click(DeliveredButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeliveredButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeliveredButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeliveredButton(String attributeName, String expectedValue){
if(DeliveredButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeliveredButton(){
if (getElement_DeliveredButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "DeliveredButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_DeliveredButton()==null) return null;
}
DeliveredButton.isDisplayed();
return DeliveredButton;
}

public WebElement verifyEnabled_DeliveredButton() throws Exception {
try{
DeliveredButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!DeliveredButton.isEnabled()) {
throw new Exception("DeliveredButton is not Enabled");
}
return DeliveredButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeliveredButton(){
try{
return waitForObject(this.PAGE, "DeliveredButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AttachDocumentButton(){
AttachDocumentButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AttachDocumentButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AttachDocumentButton).click(AttachDocumentButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AttachDocumentButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AttachDocumentButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AttachDocumentButton(String attributeName, String expectedValue){
if(AttachDocumentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AttachDocumentButton(){
if (getElement_AttachDocumentButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AttachDocumentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AttachDocumentButton()==null) return null;
}
AttachDocumentButton.isDisplayed();
return AttachDocumentButton;
}

public WebElement verifyEnabled_AttachDocumentButton() throws Exception {
try{
AttachDocumentButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AttachDocumentButton.isEnabled()) {
throw new Exception("AttachDocumentButton is not Enabled");
}
return AttachDocumentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AttachDocumentButton(){
try{
return waitForObject(this.PAGE, "AttachDocumentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CompletePackingButton(){
CompletePackingButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompletePackingButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CompletePackingButton).click(CompletePackingButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompletePackingButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CompletePackingButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CompletePackingButton(String attributeName, String expectedValue){
if(CompletePackingButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CompletePackingButton(){
if (getElement_CompletePackingButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CompletePackingButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CompletePackingButton()==null) return null;
}
CompletePackingButton.isDisplayed();
return CompletePackingButton;
}

public WebElement verifyEnabled_CompletePackingButton() throws Exception {
try{
CompletePackingButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CompletePackingButton.isEnabled()) {
throw new Exception("CompletePackingButton is not Enabled");
}
return CompletePackingButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CompletePackingButton(){
try{
return waitForObject(this.PAGE, "CompletePackingButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CompleteShippingButton(){
CompleteShippingButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompleteShippingButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CompleteShippingButton).click(CompleteShippingButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompleteShippingButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CompleteShippingButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CompleteShippingButton(String attributeName, String expectedValue){
if(CompleteShippingButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CompleteShippingButton(){
if (getElement_CompleteShippingButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CompleteShippingButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CompleteShippingButton()==null) return null;
}
CompleteShippingButton.isDisplayed();
return CompleteShippingButton;
}

public WebElement verifyEnabled_CompleteShippingButton() throws Exception {
try{
CompleteShippingButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CompleteShippingButton.isEnabled()) {
throw new Exception("CompleteShippingButton is not Enabled");
}
return CompleteShippingButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CompleteShippingButton(){
try{
return waitForObject(this.PAGE, "CompleteShippingButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveAsDraftButton(){
SaveAsDraftButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveAsDraftButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveAsDraftButton).click(SaveAsDraftButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveAsDraftButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveAsDraftButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveAsDraftButton(String attributeName, String expectedValue){
if(SaveAsDraftButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveAsDraftButton(){
if (getElement_SaveAsDraftButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SaveAsDraftButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SaveAsDraftButton()==null) return null;
}
SaveAsDraftButton.isDisplayed();
return SaveAsDraftButton;
}

public WebElement verifyEnabled_SaveAsDraftButton() throws Exception {
try{
SaveAsDraftButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SaveAsDraftButton.isEnabled()) {
throw new Exception("SaveAsDraftButton is not Enabled");
}
return SaveAsDraftButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveAsDraftButton(){
try{
return waitForObject(this.PAGE, "SaveAsDraftButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CompletePackingToTransitShippingButton(){
CompletePackingToTransitShippingButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompletePackingToTransitShippingButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CompletePackingToTransitShippingButton).click(CompletePackingToTransitShippingButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompletePackingToTransitShippingButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CompletePackingToTransitShippingButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CompletePackingToTransitShippingButton(String attributeName, String expectedValue){
if(CompletePackingToTransitShippingButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CompletePackingToTransitShippingButton(){
if (getElement_CompletePackingToTransitShippingButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CompletePackingToTransitShippingButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CompletePackingToTransitShippingButton()==null) return null;
}
CompletePackingToTransitShippingButton.isDisplayed();
return CompletePackingToTransitShippingButton;
}

public WebElement verifyEnabled_CompletePackingToTransitShippingButton() throws Exception {
try{
CompletePackingToTransitShippingButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CompletePackingToTransitShippingButton.isEnabled()) {
throw new Exception("CompletePackingToTransitShippingButton is not Enabled");
}
return CompletePackingToTransitShippingButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CompletePackingToTransitShippingButton(){
try{
return waitForObject(this.PAGE, "CompletePackingToTransitShippingButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_GenerateShippingManifestButton(){
GenerateShippingManifestButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateShippingManifestButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(GenerateShippingManifestButton).click(GenerateShippingManifestButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateShippingManifestButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenerateShippingManifestButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenerateShippingManifestButton(String attributeName, String expectedValue){
if(GenerateShippingManifestButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenerateShippingManifestButton(){
if (getElement_GenerateShippingManifestButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "GenerateShippingManifestButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_GenerateShippingManifestButton()==null) return null;
}
GenerateShippingManifestButton.isDisplayed();
return GenerateShippingManifestButton;
}

public WebElement verifyEnabled_GenerateShippingManifestButton() throws Exception {
try{
GenerateShippingManifestButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!GenerateShippingManifestButton.isEnabled()) {
throw new Exception("GenerateShippingManifestButton is not Enabled");
}
return GenerateShippingManifestButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenerateShippingManifestButton(){
try{
return waitForObject(this.PAGE, "GenerateShippingManifestButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelButton(){
CancelButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CancelButton).click(CancelButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelButton(String attributeName, String expectedValue){
if(CancelButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelButton(){
if (getElement_CancelButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CancelButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CancelButton()==null) return null;
}
CancelButton.isDisplayed();
return CancelButton;
}

public WebElement verifyEnabled_CancelButton() throws Exception {
try{
CancelButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CancelButton.isEnabled()) {
throw new Exception("CancelButton is not Enabled");
}
return CancelButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelButton(){
try{
return waitForObject(this.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "INV_PackReqPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [ShipToHPLabel]";
if (verifyPresent_ShipToHPLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [RequisitionTypeLabel]";
if (verifyPresent_RequisitionTypeLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [PickupDateDropDown]";
if (verifyPresent_PickupDateDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [ReqStatusLabel]";
if (verifyPresent_ReqStatusLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [ReqIDLabel]";
if (verifyPresent_ReqIDLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [DeliveryMethodDropDown]";
if (verifyPresent_DeliveryMethodDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [PrintShippingLabelDropDown]";
if (verifyPresent_PrintShippingLabelDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [PrintLabelsButton]";
if (verifyPresent_PrintLabelsButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [PackingReportDropDown]";
if (verifyPresent_PackingReportDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [PrintReportButton]";
if (verifyPresent_PrintReportButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [CancelRequisitionButton]";
if (verifyPresent_CancelRequisitionButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [NotDeliveredButton]";
if (verifyPresent_NotDeliveredButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [ResetToPackedButton]";
if (verifyPresent_ResetToPackedButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [DeliveredButton]";
if (verifyPresent_DeliveredButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [AttachDocumentButton]";
if (verifyPresent_AttachDocumentButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [CompletePackingButton]";
if (verifyPresent_CompletePackingButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [CompleteShippingButton]";
if (verifyPresent_CompleteShippingButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [SaveAsDraftButton]";
if (verifyPresent_SaveAsDraftButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [CompletePackingToTransitShippingButton]";
if (verifyPresent_CompletePackingToTransitShippingButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [GenerateShippingManifestButton]";
if (verifyPresent_GenerateShippingManifestButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PackReqPg [CancelButton]";
if (verifyPresent_CancelButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
