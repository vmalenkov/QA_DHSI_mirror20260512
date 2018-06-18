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

public void fill_PickQTYRow1TextBox(String expectedValue, long millis) throws Exception {
PickQTYRow1TextBox.clear();
if(expectedValue.trim().length()>0){
PickQTYRow1TextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PickQTYRow1TextBox(){
PickQTYRow1TextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PickQTYRow1TextBox(){
PickQTYRow1TextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PickQTYRow1TextBox(){
if (getElement_PickQTYRow1TextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PickQTYRow1TextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PickQTYRow1TextBox()==null) return null;
}
PickQTYRow1TextBox.isDisplayed();
return PickQTYRow1TextBox;
}

public WebElement verifyEnabled_PickQTYRow1TextBox() throws Exception {
try{
PickQTYRow1TextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PickQTYRow1TextBox.isEnabled()) {
throw new Exception("PickQTYRow1TextBox is not Enabled");
}
return PickQTYRow1TextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PickQTYRow1TextBox(){
try{
return waitForObject(this.PAGE, "PickQTYRow1TextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PickQTYRow1TextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PickQTYRow1TextBox).perform();
PickQTYRow1TextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelReqButton(){
CancelReqButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelReqButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CancelReqButton).click(CancelReqButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelReqButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelReqButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelReqButton(String attributeName, String expectedValue){
if(CancelReqButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelReqButton(){
if (getElement_CancelReqButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CancelReqButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CancelReqButton()==null) return null;
}
CancelReqButton.isDisplayed();
return CancelReqButton;
}

public WebElement verifyEnabled_CancelReqButton() throws Exception {
try{
CancelReqButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CancelReqButton.isEnabled()) {
throw new Exception("CancelReqButton is not Enabled");
}
return CancelReqButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelReqButton(){
try{
return waitForObject(this.PAGE, "CancelReqButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AttachDocButton(){
AttachDocButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AttachDocButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AttachDocButton).click(AttachDocButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AttachDocButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AttachDocButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AttachDocButton(String attributeName, String expectedValue){
if(AttachDocButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AttachDocButton(){
if (getElement_AttachDocButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AttachDocButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AttachDocButton()==null) return null;
}
AttachDocButton.isDisplayed();
return AttachDocButton;
}

public WebElement verifyEnabled_AttachDocButton() throws Exception {
try{
AttachDocButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AttachDocButton.isEnabled()) {
throw new Exception("AttachDocButton is not Enabled");
}
return AttachDocButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AttachDocButton(){
try{
return waitForObject(this.PAGE, "AttachDocButton");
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

public void click_CompletePickingButton(){
CompletePickingButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompletePickingButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CompletePickingButton).click(CompletePickingButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompletePickingButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CompletePickingButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CompletePickingButton(String attributeName, String expectedValue){
if(CompletePickingButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CompletePickingButton(){
if (getElement_CompletePickingButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CompletePickingButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CompletePickingButton()==null) return null;
}
CompletePickingButton.isDisplayed();
return CompletePickingButton;
}

public WebElement verifyEnabled_CompletePickingButton() throws Exception {
try{
CompletePickingButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CompletePickingButton.isEnabled()) {
throw new Exception("CompletePickingButton is not Enabled");
}
return CompletePickingButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CompletePickingButton(){
try{
return waitForObject(this.PAGE, "CompletePickingButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CompletePickingToPackingButton(){
CompletePickingToPackingButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompletePickingToPackingButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CompletePickingToPackingButton).click(CompletePickingToPackingButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompletePickingToPackingButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CompletePickingToPackingButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CompletePickingToPackingButton(String attributeName, String expectedValue){
if(CompletePickingToPackingButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CompletePickingToPackingButton(){
if (getElement_CompletePickingToPackingButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CompletePickingToPackingButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CompletePickingToPackingButton()==null) return null;
}
CompletePickingToPackingButton.isDisplayed();
return CompletePickingToPackingButton;
}

public WebElement verifyEnabled_CompletePickingToPackingButton() throws Exception {
try{
CompletePickingToPackingButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CompletePickingToPackingButton.isEnabled()) {
throw new Exception("CompletePickingToPackingButton is not Enabled");
}
return CompletePickingToPackingButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CompletePickingToPackingButton(){
try{
return waitForObject(this.PAGE, "CompletePickingToPackingButton");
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
action = "INV_PickShipReqPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [ShipToHPLabel]";
if (verifyPresent_ShipToHPLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [RequisitionTypeLabel]";
if (verifyPresent_RequisitionTypeLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [PickupDateDropDown]";
if (verifyPresent_PickupDateDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [ReqStatusLabel]";
if (verifyPresent_ReqStatusLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [ReqIDLabel]";
if (verifyPresent_ReqIDLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [DeliveryMethodDropDown]";
if (verifyPresent_DeliveryMethodDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [PickQTYRow1TextBox]";
if (verifyPresent_PickQTYRow1TextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [CancelReqButton]";
if (verifyPresent_CancelReqButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [AttachDocButton]";
if (verifyPresent_AttachDocButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [SaveAsDraftButton]";
if (verifyPresent_SaveAsDraftButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [CompletePickingButton]";
if (verifyPresent_CompletePickingButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [CompletePickingToPackingButton]";
if (verifyPresent_CompletePickingToPackingButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PickShipReqPg [CancelButton]";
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
