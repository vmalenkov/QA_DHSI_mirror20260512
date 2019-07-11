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

public class INV_CreateNewReqPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_CreateNewReqPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveReqTopButton")
private WebElement SaveReqTopButton;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubmitReqTopButton")
private WebElement SubmitReqTopButton;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateNewReqTopButton")
private WebElement CreateNewReqTopButton;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelTopButton")
private WebElement CancelTopButton;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PrintTopButton")
private WebElement PrintTopButton;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReqIDLabel")
private WebElement ReqIDLabel;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReqTypeLabel")
private WebElement ReqTypeLabel;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipToHPTextBox")
private WebElement ShipToHPTextBox;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipToHPSearchTextBox")
private WebElement ShipToHPSearchTextBox;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequstorReqDateYTextBox")
private WebElement RequstorReqDateYTextBox;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequstorReqDateMTextBox")
private WebElement RequstorReqDateMTextBox;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequstorReqDateDTextBox")
private WebElement RequstorReqDateDTextBox;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipToAddressDropDown")
private WebElement ShipToAddressDropDown;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BillToAddressDropDown")
private WebElement BillToAddressDropDown;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequiredDeliveryDropDown")
private WebElement RequiredDeliveryDropDown;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequestedDateLabel")
private WebElement RequestedDateLabel;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PreferredDeliveryMethodDropDown")
private WebElement PreferredDeliveryMethodDropDown;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipFromHPDropDown")
private WebElement ShipFromHPDropDown;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReqStatusLabel")
private WebElement ReqStatusLabel;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShowHistoryButton")
private WebElement ShowHistoryButton;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddCatalogueItemsButton")
private WebElement AddCatalogueItemsButton;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddOrderSetButton")
private WebElement AddOrderSetButton;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectAllButton")
private WebElement SelectAllButton;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeselectAllButton")
private WebElement DeselectAllButton;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReconcileButton")
private WebElement ReconcileButton;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RemoveLineItemsButton")
private WebElement RemoveLineItemsButton;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResetInvoiceStatusButton")
private WebElement ResetInvoiceStatusButton;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstLineItemCheckBox")
private WebElement FirstLineItemCheckBox;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveReqButton")
private WebElement SaveReqButton;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubmitReqButton")
private WebElement SubmitReqButton;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateNewReqButton")
private WebElement CreateNewReqButton;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PrintButton")
private WebElement PrintButton;

@SearchWith (inPage = INV_CreateNewReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelRequisitionButton")
private WebElement CancelRequisitionButton;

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
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "PageTitleLabel");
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

public void click_SaveReqTopButton(Properties properties){
SaveReqTopButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveReqTopButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveReqTopButton).click(SaveReqTopButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveReqTopButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveReqTopButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveReqTopButton(String attributeName, String expectedValue){
if(SaveReqTopButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveReqTopButton(WebDriver driver, Properties properties){
if (getElement_SaveReqTopButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "SaveReqTopButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveReqTopButton(driver, properties)==null) return null;
}
SaveReqTopButton.isDisplayed();
return SaveReqTopButton;
}

public WebElement verifyEnabled_SaveReqTopButton(Properties properties) throws Exception {
try{
SaveReqTopButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveReqTopButton.isEnabled()) {
throw new Exception("SaveReqTopButton is not Enabled");
}
return SaveReqTopButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveReqTopButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "SaveReqTopButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SubmitReqTopButton(Properties properties){
SubmitReqTopButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitReqTopButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitReqTopButton).click(SubmitReqTopButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitReqTopButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubmitReqTopButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SubmitReqTopButton(String attributeName, String expectedValue){
if(SubmitReqTopButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitReqTopButton(WebDriver driver, Properties properties){
if (getElement_SubmitReqTopButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "SubmitReqTopButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SubmitReqTopButton(driver, properties)==null) return null;
}
SubmitReqTopButton.isDisplayed();
return SubmitReqTopButton;
}

public WebElement verifyEnabled_SubmitReqTopButton(Properties properties) throws Exception {
try{
SubmitReqTopButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SubmitReqTopButton.isEnabled()) {
throw new Exception("SubmitReqTopButton is not Enabled");
}
return SubmitReqTopButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubmitReqTopButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "SubmitReqTopButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateNewReqTopButton(Properties properties){
CreateNewReqTopButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewReqTopButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreateNewReqTopButton).click(CreateNewReqTopButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewReqTopButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateNewReqTopButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateNewReqTopButton(String attributeName, String expectedValue){
if(CreateNewReqTopButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateNewReqTopButton(WebDriver driver, Properties properties){
if (getElement_CreateNewReqTopButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "CreateNewReqTopButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CreateNewReqTopButton(driver, properties)==null) return null;
}
CreateNewReqTopButton.isDisplayed();
return CreateNewReqTopButton;
}

public WebElement verifyEnabled_CreateNewReqTopButton(Properties properties) throws Exception {
try{
CreateNewReqTopButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CreateNewReqTopButton.isEnabled()) {
throw new Exception("CreateNewReqTopButton is not Enabled");
}
return CreateNewReqTopButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateNewReqTopButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "CreateNewReqTopButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelTopButton(Properties properties){
CancelTopButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelTopButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancelTopButton).click(CancelTopButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelTopButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelTopButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelTopButton(String attributeName, String expectedValue){
if(CancelTopButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelTopButton(WebDriver driver, Properties properties){
if (getElement_CancelTopButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "CancelTopButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CancelTopButton(driver, properties)==null) return null;
}
CancelTopButton.isDisplayed();
return CancelTopButton;
}

public WebElement verifyEnabled_CancelTopButton(Properties properties) throws Exception {
try{
CancelTopButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CancelTopButton.isEnabled()) {
throw new Exception("CancelTopButton is not Enabled");
}
return CancelTopButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelTopButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "CancelTopButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PrintTopButton(Properties properties){
PrintTopButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintTopButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PrintTopButton).click(PrintTopButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintTopButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintTopButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintTopButton(String attributeName, String expectedValue){
if(PrintTopButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintTopButton(WebDriver driver, Properties properties){
if (getElement_PrintTopButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "PrintTopButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PrintTopButton(driver, properties)==null) return null;
}
PrintTopButton.isDisplayed();
return PrintTopButton;
}

public WebElement verifyEnabled_PrintTopButton(Properties properties) throws Exception {
try{
PrintTopButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PrintTopButton.isEnabled()) {
throw new Exception("PrintTopButton is not Enabled");
}
return PrintTopButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintTopButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "PrintTopButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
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
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "ReqIDLabel");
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
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "ReqIDLabel");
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
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "ReqTypeLabel");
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
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "ReqTypeLabel");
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

public void fill_ShipToHPTextBox(String expectedValue, long millis) throws Exception {
ShipToHPTextBox.clear();
if(expectedValue.trim().length()>0){
ShipToHPTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ShipToHPTextBox(Properties properties){
ShipToHPTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPTextBox(Properties properties){
ShipToHPTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ShipToHPTextBox(){
return ShipToHPTextBox.getAttribute("value");
}

public void assertText_ShipToHPTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ShipToHPTextBox.getText());
}

public boolean verifyText_ShipToHPTextBox(String expectedValue){
if(ShipToHPTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShipToHPTextBox(String attributeName, String expectedValue){
if(ShipToHPTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipToHPTextBox(WebDriver driver, Properties properties){
if (getElement_ShipToHPTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "ShipToHPTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShipToHPTextBox(driver, properties)==null) return null;
}
ShipToHPTextBox.isDisplayed();
return ShipToHPTextBox;
}

public WebElement verifyEnabled_ShipToHPTextBox(Properties properties) throws Exception {
try{
ShipToHPTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShipToHPTextBox.isEnabled()) {
throw new Exception("ShipToHPTextBox is not Enabled");
}
return ShipToHPTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipToHPTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "ShipToHPTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipToHPTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToHPTextBox).perform();
ShipToHPTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ShipToHPSearchTextBox(String expectedValue, long millis) throws Exception {
ShipToHPSearchTextBox.clear();
if(expectedValue.trim().length()>0){
ShipToHPSearchTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ShipToHPSearchTextBox(Properties properties){
ShipToHPSearchTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPSearchTextBox(Properties properties){
ShipToHPSearchTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ShipToHPSearchTextBox(){
return ShipToHPSearchTextBox.getAttribute("value");
}

public void assertText_ShipToHPSearchTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ShipToHPSearchTextBox.getText());
}

public boolean verifyText_ShipToHPSearchTextBox(String expectedValue){
if(ShipToHPSearchTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShipToHPSearchTextBox(String attributeName, String expectedValue){
if(ShipToHPSearchTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipToHPSearchTextBox(WebDriver driver, Properties properties){
if (getElement_ShipToHPSearchTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "ShipToHPSearchTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShipToHPSearchTextBox(driver, properties)==null) return null;
}
ShipToHPSearchTextBox.isDisplayed();
return ShipToHPSearchTextBox;
}

public WebElement verifyEnabled_ShipToHPSearchTextBox(Properties properties) throws Exception {
try{
ShipToHPSearchTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShipToHPSearchTextBox.isEnabled()) {
throw new Exception("ShipToHPSearchTextBox is not Enabled");
}
return ShipToHPSearchTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipToHPSearchTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "ShipToHPSearchTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipToHPSearchTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToHPSearchTextBox).perform();
ShipToHPSearchTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RequstorReqDateYTextBox(String expectedValue, long millis) throws Exception {
RequstorReqDateYTextBox.clear();
if(expectedValue.trim().length()>0){
RequstorReqDateYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RequstorReqDateYTextBox(Properties properties){
RequstorReqDateYTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequstorReqDateYTextBox(Properties properties){
RequstorReqDateYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RequstorReqDateYTextBox(){
return RequstorReqDateYTextBox.getAttribute("value");
}

public void assertText_RequstorReqDateYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RequstorReqDateYTextBox.getText());
}

public boolean verifyText_RequstorReqDateYTextBox(String expectedValue){
if(RequstorReqDateYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequstorReqDateYTextBox(String attributeName, String expectedValue){
if(RequstorReqDateYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequstorReqDateYTextBox(WebDriver driver, Properties properties){
if (getElement_RequstorReqDateYTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "RequstorReqDateYTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RequstorReqDateYTextBox(driver, properties)==null) return null;
}
RequstorReqDateYTextBox.isDisplayed();
return RequstorReqDateYTextBox;
}

public WebElement verifyEnabled_RequstorReqDateYTextBox(Properties properties) throws Exception {
try{
RequstorReqDateYTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RequstorReqDateYTextBox.isEnabled()) {
throw new Exception("RequstorReqDateYTextBox is not Enabled");
}
return RequstorReqDateYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequstorReqDateYTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "RequstorReqDateYTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequstorReqDateYTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequstorReqDateYTextBox).perform();
RequstorReqDateYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RequstorReqDateMTextBox(String expectedValue, long millis) throws Exception {
RequstorReqDateMTextBox.clear();
if(expectedValue.trim().length()>0){
RequstorReqDateMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RequstorReqDateMTextBox(Properties properties){
RequstorReqDateMTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequstorReqDateMTextBox(Properties properties){
RequstorReqDateMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RequstorReqDateMTextBox(){
return RequstorReqDateMTextBox.getAttribute("value");
}

public void assertText_RequstorReqDateMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RequstorReqDateMTextBox.getText());
}

public boolean verifyText_RequstorReqDateMTextBox(String expectedValue){
if(RequstorReqDateMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequstorReqDateMTextBox(String attributeName, String expectedValue){
if(RequstorReqDateMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequstorReqDateMTextBox(WebDriver driver, Properties properties){
if (getElement_RequstorReqDateMTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "RequstorReqDateMTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RequstorReqDateMTextBox(driver, properties)==null) return null;
}
RequstorReqDateMTextBox.isDisplayed();
return RequstorReqDateMTextBox;
}

public WebElement verifyEnabled_RequstorReqDateMTextBox(Properties properties) throws Exception {
try{
RequstorReqDateMTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RequstorReqDateMTextBox.isEnabled()) {
throw new Exception("RequstorReqDateMTextBox is not Enabled");
}
return RequstorReqDateMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequstorReqDateMTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "RequstorReqDateMTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequstorReqDateMTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequstorReqDateMTextBox).perform();
RequstorReqDateMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RequstorReqDateDTextBox(String expectedValue, long millis) throws Exception {
RequstorReqDateDTextBox.clear();
if(expectedValue.trim().length()>0){
RequstorReqDateDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RequstorReqDateDTextBox(Properties properties){
RequstorReqDateDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequstorReqDateDTextBox(Properties properties){
RequstorReqDateDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RequstorReqDateDTextBox(){
return RequstorReqDateDTextBox.getAttribute("value");
}

public void assertText_RequstorReqDateDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RequstorReqDateDTextBox.getText());
}

public boolean verifyText_RequstorReqDateDTextBox(String expectedValue){
if(RequstorReqDateDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequstorReqDateDTextBox(String attributeName, String expectedValue){
if(RequstorReqDateDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequstorReqDateDTextBox(WebDriver driver, Properties properties){
if (getElement_RequstorReqDateDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "RequstorReqDateDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RequstorReqDateDTextBox(driver, properties)==null) return null;
}
RequstorReqDateDTextBox.isDisplayed();
return RequstorReqDateDTextBox;
}

public WebElement verifyEnabled_RequstorReqDateDTextBox(Properties properties) throws Exception {
try{
RequstorReqDateDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RequstorReqDateDTextBox.isEnabled()) {
throw new Exception("RequstorReqDateDTextBox is not Enabled");
}
return RequstorReqDateDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequstorReqDateDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "RequstorReqDateDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequstorReqDateDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequstorReqDateDTextBox).perform();
RequstorReqDateDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShipToAddressDropDown(String attributeName, String expectedValue){
if(ShipToAddressDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipToAddressDropDown(WebDriver driver, Properties properties){
if (getElement_ShipToAddressDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "ShipToAddressDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShipToAddressDropDown(driver, properties)==null) return null;
}
ShipToAddressDropDown.isDisplayed();
return ShipToAddressDropDown;
}

public WebElement verifyEnabled_ShipToAddressDropDown(Properties properties) throws Exception {
try{
ShipToAddressDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShipToAddressDropDown.isEnabled()) {
throw new Exception("ShipToAddressDropDown is not Enabled");
}
return ShipToAddressDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipToAddressDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "ShipToAddressDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ShipToAddressDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ShipToAddressDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ShipToAddressDropDown(String inputdata, Properties properties){
new Select (ShipToAddressDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ShipToAddressDropDown(){
return new Select (ShipToAddressDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ShipToAddressDropDown(){
return new Select (ShipToAddressDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_BillToAddressDropDown(String attributeName, String expectedValue){
if(BillToAddressDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BillToAddressDropDown(WebDriver driver, Properties properties){
if (getElement_BillToAddressDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "BillToAddressDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BillToAddressDropDown(driver, properties)==null) return null;
}
BillToAddressDropDown.isDisplayed();
return BillToAddressDropDown;
}

public WebElement verifyEnabled_BillToAddressDropDown(Properties properties) throws Exception {
try{
BillToAddressDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BillToAddressDropDown.isEnabled()) {
throw new Exception("BillToAddressDropDown is not Enabled");
}
return BillToAddressDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BillToAddressDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "BillToAddressDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_BillToAddressDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (BillToAddressDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_BillToAddressDropDown(String inputdata, Properties properties){
new Select (BillToAddressDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_BillToAddressDropDown(){
return new Select (BillToAddressDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_BillToAddressDropDown(){
return new Select (BillToAddressDropDown).getFirstSelectedOption().getAttribute("value");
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
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "RequiredDeliveryDropDown");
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
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "RequiredDeliveryDropDown");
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

public void click_RequestedDateLabel(Properties properties){
RequestedDateLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequestedDateLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequestedDateLabel).click(RequestedDateLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequestedDateLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RequestedDateLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RequestedDateLabel(){
return RequestedDateLabel.getText();
}

public void assertText_RequestedDateLabel(String expectedValue){
Assert.assertEquals(expectedValue, RequestedDateLabel.getText());
}

public boolean verifyText_RequestedDateLabel(String expectedValue){
if(RequestedDateLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequestedDateLabel(String attributeName, String expectedValue){
if(RequestedDateLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequestedDateLabel(WebDriver driver, Properties properties){
if (getElement_RequestedDateLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "RequestedDateLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RequestedDateLabel(driver, properties)==null) return null;
}
RequestedDateLabel.isDisplayed();
return RequestedDateLabel;
}

public WebElement verifyEnabled_RequestedDateLabel(Properties properties) throws Exception {
try{
RequestedDateLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RequestedDateLabel.isEnabled()) {
throw new Exception("RequestedDateLabel is not Enabled");
}
return RequestedDateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequestedDateLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "RequestedDateLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequestedDateLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequestedDateLabel).perform();
RequestedDateLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "PreferredDeliveryMethodDropDown");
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
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "PreferredDeliveryMethodDropDown");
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

public boolean verifyAttribute_ShipFromHPDropDown(String attributeName, String expectedValue){
if(ShipFromHPDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipFromHPDropDown(WebDriver driver, Properties properties){
if (getElement_ShipFromHPDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "ShipFromHPDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShipFromHPDropDown(driver, properties)==null) return null;
}
ShipFromHPDropDown.isDisplayed();
return ShipFromHPDropDown;
}

public WebElement verifyEnabled_ShipFromHPDropDown(Properties properties) throws Exception {
try{
ShipFromHPDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShipFromHPDropDown.isEnabled()) {
throw new Exception("ShipFromHPDropDown is not Enabled");
}
return ShipFromHPDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipFromHPDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "ShipFromHPDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ShipFromHPDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ShipFromHPDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ShipFromHPDropDown(String inputdata, Properties properties){
new Select (ShipFromHPDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ShipFromHPDropDown(){
return new Select (ShipFromHPDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ShipFromHPDropDown(){
return new Select (ShipFromHPDropDown).getFirstSelectedOption().getAttribute("value");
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
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "ReqStatusLabel");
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
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "ReqStatusLabel");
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

public void click_ShowHistoryButton(Properties properties){
ShowHistoryButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowHistoryButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShowHistoryButton).click(ShowHistoryButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowHistoryButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShowHistoryButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShowHistoryButton(String attributeName, String expectedValue){
if(ShowHistoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShowHistoryButton(WebDriver driver, Properties properties){
if (getElement_ShowHistoryButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "ShowHistoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShowHistoryButton(driver, properties)==null) return null;
}
ShowHistoryButton.isDisplayed();
return ShowHistoryButton;
}

public WebElement verifyEnabled_ShowHistoryButton(Properties properties) throws Exception {
try{
ShowHistoryButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShowHistoryButton.isEnabled()) {
throw new Exception("ShowHistoryButton is not Enabled");
}
return ShowHistoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShowHistoryButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "ShowHistoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddCatalogueItemsButton(Properties properties){
AddCatalogueItemsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddCatalogueItemsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddCatalogueItemsButton).click(AddCatalogueItemsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddCatalogueItemsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddCatalogueItemsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddCatalogueItemsButton(String attributeName, String expectedValue){
if(AddCatalogueItemsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddCatalogueItemsButton(WebDriver driver, Properties properties){
if (getElement_AddCatalogueItemsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "AddCatalogueItemsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddCatalogueItemsButton(driver, properties)==null) return null;
}
AddCatalogueItemsButton.isDisplayed();
return AddCatalogueItemsButton;
}

public WebElement verifyEnabled_AddCatalogueItemsButton(Properties properties) throws Exception {
try{
AddCatalogueItemsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddCatalogueItemsButton.isEnabled()) {
throw new Exception("AddCatalogueItemsButton is not Enabled");
}
return AddCatalogueItemsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddCatalogueItemsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "AddCatalogueItemsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddOrderSetButton(Properties properties){
AddOrderSetButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOrderSetButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddOrderSetButton).click(AddOrderSetButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddOrderSetButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddOrderSetButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddOrderSetButton(String attributeName, String expectedValue){
if(AddOrderSetButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddOrderSetButton(WebDriver driver, Properties properties){
if (getElement_AddOrderSetButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "AddOrderSetButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddOrderSetButton(driver, properties)==null) return null;
}
AddOrderSetButton.isDisplayed();
return AddOrderSetButton;
}

public WebElement verifyEnabled_AddOrderSetButton(Properties properties) throws Exception {
try{
AddOrderSetButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddOrderSetButton.isEnabled()) {
throw new Exception("AddOrderSetButton is not Enabled");
}
return AddOrderSetButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddOrderSetButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "AddOrderSetButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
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
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "SelectAllButton");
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
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "SelectAllButton");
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
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "DeselectAllButton");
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
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "DeselectAllButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReconcileButton(Properties properties){
ReconcileButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReconcileButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReconcileButton).click(ReconcileButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReconcileButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReconcileButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReconcileButton(String attributeName, String expectedValue){
if(ReconcileButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReconcileButton(WebDriver driver, Properties properties){
if (getElement_ReconcileButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "ReconcileButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReconcileButton(driver, properties)==null) return null;
}
ReconcileButton.isDisplayed();
return ReconcileButton;
}

public WebElement verifyEnabled_ReconcileButton(Properties properties) throws Exception {
try{
ReconcileButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReconcileButton.isEnabled()) {
throw new Exception("ReconcileButton is not Enabled");
}
return ReconcileButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReconcileButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "ReconcileButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RemoveLineItemsButton(Properties properties){
RemoveLineItemsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RemoveLineItemsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RemoveLineItemsButton).click(RemoveLineItemsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RemoveLineItemsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RemoveLineItemsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RemoveLineItemsButton(String attributeName, String expectedValue){
if(RemoveLineItemsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RemoveLineItemsButton(WebDriver driver, Properties properties){
if (getElement_RemoveLineItemsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "RemoveLineItemsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RemoveLineItemsButton(driver, properties)==null) return null;
}
RemoveLineItemsButton.isDisplayed();
return RemoveLineItemsButton;
}

public WebElement verifyEnabled_RemoveLineItemsButton(Properties properties) throws Exception {
try{
RemoveLineItemsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RemoveLineItemsButton.isEnabled()) {
throw new Exception("RemoveLineItemsButton is not Enabled");
}
return RemoveLineItemsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RemoveLineItemsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "RemoveLineItemsButton");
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
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "ResetInvoiceStatusButton");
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
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "ResetInvoiceStatusButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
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
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "FirstLineItemCheckBox");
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
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "FirstLineItemCheckBox");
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
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "SaveReqButton");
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
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "SaveReqButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SubmitReqButton(Properties properties){
SubmitReqButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitReqButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitReqButton).click(SubmitReqButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitReqButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubmitReqButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SubmitReqButton(String attributeName, String expectedValue){
if(SubmitReqButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitReqButton(WebDriver driver, Properties properties){
if (getElement_SubmitReqButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "SubmitReqButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SubmitReqButton(driver, properties)==null) return null;
}
SubmitReqButton.isDisplayed();
return SubmitReqButton;
}

public WebElement verifyEnabled_SubmitReqButton(Properties properties) throws Exception {
try{
SubmitReqButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SubmitReqButton.isEnabled()) {
throw new Exception("SubmitReqButton is not Enabled");
}
return SubmitReqButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubmitReqButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "SubmitReqButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateNewReqButton(Properties properties){
CreateNewReqButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewReqButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreateNewReqButton).click(CreateNewReqButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewReqButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateNewReqButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateNewReqButton(String attributeName, String expectedValue){
if(CreateNewReqButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateNewReqButton(WebDriver driver, Properties properties){
if (getElement_CreateNewReqButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "CreateNewReqButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CreateNewReqButton(driver, properties)==null) return null;
}
CreateNewReqButton.isDisplayed();
return CreateNewReqButton;
}

public WebElement verifyEnabled_CreateNewReqButton(Properties properties) throws Exception {
try{
CreateNewReqButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CreateNewReqButton.isEnabled()) {
throw new Exception("CreateNewReqButton is not Enabled");
}
return CreateNewReqButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateNewReqButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "CreateNewReqButton");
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
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "CancelButton");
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
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PrintButton(Properties properties){
PrintButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PrintButton).click(PrintButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintButton(String attributeName, String expectedValue){
if(PrintButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintButton(WebDriver driver, Properties properties){
if (getElement_PrintButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "PrintButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PrintButton(driver, properties)==null) return null;
}
PrintButton.isDisplayed();
return PrintButton;
}

public WebElement verifyEnabled_PrintButton(Properties properties) throws Exception {
try{
PrintButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PrintButton.isEnabled()) {
throw new Exception("PrintButton is not Enabled");
}
return PrintButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "PrintButton");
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
ObjectRepository.updateRepository(INV_CreateNewReqPg.PAGE, "CancelRequisitionButton");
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
return waitForObject(driver, properties, INV_CreateNewReqPg.PAGE, "CancelRequisitionButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_CreateNewReqPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [SaveReqTopButton]";
if (verifyPresent_SaveReqTopButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [SubmitReqTopButton]";
if (verifyPresent_SubmitReqTopButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [CreateNewReqTopButton]";
if (verifyPresent_CreateNewReqTopButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [CancelTopButton]";
if (verifyPresent_CancelTopButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [PrintTopButton]";
if (verifyPresent_PrintTopButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [ReqIDLabel]";
if (verifyPresent_ReqIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [ReqTypeLabel]";
if (verifyPresent_ReqTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [ShipToHPTextBox]";
if (verifyPresent_ShipToHPTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [ShipToHPSearchTextBox]";
if (verifyPresent_ShipToHPSearchTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [RequstorReqDateYTextBox]";
if (verifyPresent_RequstorReqDateYTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [RequstorReqDateMTextBox]";
if (verifyPresent_RequstorReqDateMTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [RequstorReqDateDTextBox]";
if (verifyPresent_RequstorReqDateDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [ShipToAddressDropDown]";
if (verifyPresent_ShipToAddressDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [BillToAddressDropDown]";
if (verifyPresent_BillToAddressDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [RequiredDeliveryDropDown]";
if (verifyPresent_RequiredDeliveryDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [RequestedDateLabel]";
if (verifyPresent_RequestedDateLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [PreferredDeliveryMethodDropDown]";
if (verifyPresent_PreferredDeliveryMethodDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [ShipFromHPDropDown]";
if (verifyPresent_ShipFromHPDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [ReqStatusLabel]";
if (verifyPresent_ReqStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [ShowHistoryButton]";
if (verifyPresent_ShowHistoryButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [AddCatalogueItemsButton]";
if (verifyPresent_AddCatalogueItemsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [AddOrderSetButton]";
if (verifyPresent_AddOrderSetButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [SelectAllButton]";
if (verifyPresent_SelectAllButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [DeselectAllButton]";
if (verifyPresent_DeselectAllButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [ReconcileButton]";
if (verifyPresent_ReconcileButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [RemoveLineItemsButton]";
if (verifyPresent_RemoveLineItemsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [ResetInvoiceStatusButton]";
if (verifyPresent_ResetInvoiceStatusButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [SaveReqButton]";
if (verifyPresent_SaveReqButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [SubmitReqButton]";
if (verifyPresent_SubmitReqButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [CreateNewReqButton]";
if (verifyPresent_CreateNewReqButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [CancelButton]";
if (verifyPresent_CancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [PrintButton]";
if (verifyPresent_PrintButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewReqPg [CancelRequisitionButton]";
if (verifyPresent_CancelRequisitionButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
