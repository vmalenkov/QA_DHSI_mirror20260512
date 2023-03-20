package pageObjects.Covax;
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

public class Shipment extends  pageObjects.BasePage {

public static final String PAGE = "Covax.Shipment";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_Covax.json";

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipmentTabLabel")
private WebElement ShipmentTabLabel;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewButton")
private WebElement NewButton;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StatusLabel")
private WebElement StatusLabel;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StatusShippedLabel")
private WebElement StatusShippedLabel;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AOTextBox")
private WebElement AOTextBox;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShippedDateTextBox")
private WebElement ShippedDateTextBox;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReceivedDateTextBox")
private WebElement ReceivedDateTextBox;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveNewButton")
private WebElement SaveNewButton;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipmentTitleLabel")
private WebElement ShipmentTitleLabel;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SystemInfoLabel")
private WebElement SystemInfoLabel;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipmentTotalsLabel")
private WebElement ShipmentTotalsLabel;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HistoricalTotalsLabel")
private WebElement HistoricalTotalsLabel;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportLinksLabel")
private WebElement ReportLinksLabel;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewShipmentLineItemsButton")
private WebElement NewShipmentLineItemsButton;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductLotTextBox")
private WebElement ProductLotTextBox;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShippedDosesTextBox")
private WebElement ShippedDosesTextBox;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LineItemSavedLabel")
private WebElement LineItemSavedLabel;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LineItemLabel")
private WebElement LineItemLabel;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReceiveInventoryButton")
private WebElement ReceiveInventoryButton;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReceiveInventoryLabel")
private WebElement ReceiveInventoryLabel;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MessageLabel")
private WebElement MessageLabel;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NextButton")
private WebElement NextButton;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewInvCreatedMessageLabel")
private WebElement NewInvCreatedMessageLabel;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InvReceivedMessageLabel")
private WebElement InvReceivedMessageLabel;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FinishButton")
private WebElement FinishButton;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LineItemStatusLabel")
private WebElement LineItemStatusLabel;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipmentIDLabel")
private WebElement ShipmentIDLabel;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipmentStatusLabel")
private WebElement ShipmentStatusLabel;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InvTabLabel")
private WebElement InvTabLabel;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RecentlyViewedLabel")
private WebElement RecentlyViewedLabel;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RelatedEventsTabLabel")
private WebElement RelatedEventsTabLabel;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewEventInvButton")
private WebElement NewEventInvButton;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VENameTextBox")
private WebElement VENameTextBox;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VEIStatusLabel")
private WebElement VEIStatusLabel;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VEIStatusActiveLabel")
private WebElement VEIStatusActiveLabel;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AllocatedDosesTextBox")
private WebElement AllocatedDosesTextBox;

@SearchWith (inPage = Shipment.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EventInvSavedLabel")
private WebElement EventInvSavedLabel;

public void click_ShipmentTabLabel(Properties properties){
ShipmentTabLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipmentTabLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipmentTabLabel).click(ShipmentTabLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipmentTabLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipmentTabLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ShipmentTabLabel(){
return ShipmentTabLabel.getText();
}

public void assertText_ShipmentTabLabel(String expectedValue){
Assert.assertEquals(expectedValue, ShipmentTabLabel.getText());
}

public boolean verifyText_ShipmentTabLabel(String expectedValue){
if(ShipmentTabLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShipmentTabLabel(String attributeName, String expectedValue){
if(ShipmentTabLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipmentTabLabel(WebDriver driver, Properties properties){
if (getElement_ShipmentTabLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "ShipmentTabLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShipmentTabLabel(driver, properties)==null) return null;
}
ShipmentTabLabel.isDisplayed();
return ShipmentTabLabel;
}

public WebElement verifyEnabled_ShipmentTabLabel(Properties properties) throws Exception {
try{
ShipmentTabLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShipmentTabLabel.isEnabled()) {
throw new Exception("ShipmentTabLabel is not Enabled");
}
return ShipmentTabLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipmentTabLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "ShipmentTabLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipmentTabLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipmentTabLabel).perform();
ShipmentTabLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewButton(Properties properties){
NewButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewButton).click(NewButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NewButton(String attributeName, String expectedValue){
if(NewButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewButton(WebDriver driver, Properties properties){
if (getElement_NewButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "NewButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewButton(driver, properties)==null) return null;
}
NewButton.isDisplayed();
return NewButton;
}

public WebElement verifyEnabled_NewButton(Properties properties) throws Exception {
try{
NewButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewButton.isEnabled()) {
throw new Exception("NewButton is not Enabled");
}
return NewButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "NewButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_StatusLabel(Properties properties){
StatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StatusLabel).click(StatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StatusLabel(){
return StatusLabel.getText();
}

public void assertText_StatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, StatusLabel.getText());
}

public boolean verifyText_StatusLabel(String expectedValue){
if(StatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StatusLabel(String attributeName, String expectedValue){
if(StatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StatusLabel(WebDriver driver, Properties properties){
if (getElement_StatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "StatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StatusLabel(driver, properties)==null) return null;
}
StatusLabel.isDisplayed();
return StatusLabel;
}

public WebElement verifyEnabled_StatusLabel(Properties properties) throws Exception {
try{
StatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StatusLabel.isEnabled()) {
throw new Exception("StatusLabel is not Enabled");
}
return StatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "StatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StatusLabel).perform();
StatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StatusShippedLabel(Properties properties){
StatusShippedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StatusShippedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StatusShippedLabel).click(StatusShippedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StatusShippedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StatusShippedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StatusShippedLabel(){
return StatusShippedLabel.getText();
}

public void assertText_StatusShippedLabel(String expectedValue){
Assert.assertEquals(expectedValue, StatusShippedLabel.getText());
}

public boolean verifyText_StatusShippedLabel(String expectedValue){
if(StatusShippedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StatusShippedLabel(String attributeName, String expectedValue){
if(StatusShippedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StatusShippedLabel(WebDriver driver, Properties properties){
if (getElement_StatusShippedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "StatusShippedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StatusShippedLabel(driver, properties)==null) return null;
}
StatusShippedLabel.isDisplayed();
return StatusShippedLabel;
}

public WebElement verifyEnabled_StatusShippedLabel(Properties properties) throws Exception {
try{
StatusShippedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StatusShippedLabel.isEnabled()) {
throw new Exception("StatusShippedLabel is not Enabled");
}
return StatusShippedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StatusShippedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "StatusShippedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StatusShippedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StatusShippedLabel).perform();
StatusShippedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AOTextBox(String expectedValue, long millis) throws Exception {
AOTextBox.clear();
if(expectedValue.trim().length()>0){
AOTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AOTextBox(Properties properties){
AOTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AOTextBox(Properties properties){
AOTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AOTextBox(){
return AOTextBox.getAttribute("value");
}

public void assertText_AOTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AOTextBox.getText());
}

public boolean verifyText_AOTextBox(String expectedValue){
if(AOTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AOTextBox(String attributeName, String expectedValue){
if(AOTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AOTextBox(WebDriver driver, Properties properties){
if (getElement_AOTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "AOTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AOTextBox(driver, properties)==null) return null;
}
AOTextBox.isDisplayed();
return AOTextBox;
}

public WebElement verifyEnabled_AOTextBox(Properties properties) throws Exception {
try{
AOTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AOTextBox.isEnabled()) {
throw new Exception("AOTextBox is not Enabled");
}
return AOTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AOTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "AOTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AOTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AOTextBox).perform();
AOTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ShippedDateTextBox(String expectedValue, long millis) throws Exception {
ShippedDateTextBox.clear();
if(expectedValue.trim().length()>0){
ShippedDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ShippedDateTextBox(Properties properties){
ShippedDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShippedDateTextBox(Properties properties){
ShippedDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ShippedDateTextBox(){
return ShippedDateTextBox.getAttribute("value");
}

public void assertText_ShippedDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ShippedDateTextBox.getText());
}

public boolean verifyText_ShippedDateTextBox(String expectedValue){
if(ShippedDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShippedDateTextBox(String attributeName, String expectedValue){
if(ShippedDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShippedDateTextBox(WebDriver driver, Properties properties){
if (getElement_ShippedDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "ShippedDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShippedDateTextBox(driver, properties)==null) return null;
}
ShippedDateTextBox.isDisplayed();
return ShippedDateTextBox;
}

public WebElement verifyEnabled_ShippedDateTextBox(Properties properties) throws Exception {
try{
ShippedDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShippedDateTextBox.isEnabled()) {
throw new Exception("ShippedDateTextBox is not Enabled");
}
return ShippedDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShippedDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "ShippedDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShippedDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShippedDateTextBox).perform();
ShippedDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ReceivedDateTextBox(String expectedValue, long millis) throws Exception {
ReceivedDateTextBox.clear();
if(expectedValue.trim().length()>0){
ReceivedDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ReceivedDateTextBox(Properties properties){
ReceivedDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReceivedDateTextBox(Properties properties){
ReceivedDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReceivedDateTextBox(){
return ReceivedDateTextBox.getAttribute("value");
}

public void assertText_ReceivedDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ReceivedDateTextBox.getText());
}

public boolean verifyText_ReceivedDateTextBox(String expectedValue){
if(ReceivedDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReceivedDateTextBox(String attributeName, String expectedValue){
if(ReceivedDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReceivedDateTextBox(WebDriver driver, Properties properties){
if (getElement_ReceivedDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "ReceivedDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReceivedDateTextBox(driver, properties)==null) return null;
}
ReceivedDateTextBox.isDisplayed();
return ReceivedDateTextBox;
}

public WebElement verifyEnabled_ReceivedDateTextBox(Properties properties) throws Exception {
try{
ReceivedDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReceivedDateTextBox.isEnabled()) {
throw new Exception("ReceivedDateTextBox is not Enabled");
}
return ReceivedDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReceivedDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "ReceivedDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReceivedDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReceivedDateTextBox).perform();
ReceivedDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton(Properties properties){
SaveButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveButton).click(SaveButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveButton(String attributeName, String expectedValue){
if(SaveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveButton(WebDriver driver, Properties properties){
if (getElement_SaveButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "SaveButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveButton(driver, properties)==null) return null;
}
SaveButton.isDisplayed();
return SaveButton;
}

public WebElement verifyEnabled_SaveButton(Properties properties) throws Exception {
try{
SaveButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveButton.isEnabled()) {
throw new Exception("SaveButton is not Enabled");
}
return SaveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "SaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveNewButton(Properties properties){
SaveNewButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveNewButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveNewButton).click(SaveNewButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveNewButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveNewButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveNewButton(String attributeName, String expectedValue){
if(SaveNewButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveNewButton(WebDriver driver, Properties properties){
if (getElement_SaveNewButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "SaveNewButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveNewButton(driver, properties)==null) return null;
}
SaveNewButton.isDisplayed();
return SaveNewButton;
}

public WebElement verifyEnabled_SaveNewButton(Properties properties) throws Exception {
try{
SaveNewButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveNewButton.isEnabled()) {
throw new Exception("SaveNewButton is not Enabled");
}
return SaveNewButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveNewButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "SaveNewButton");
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
ObjectRepository.updateRepository(Shipment.PAGE, "CancelButton");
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
return waitForObject(driver, properties, Shipment.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ShipmentTitleLabel(Properties properties){
ShipmentTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipmentTitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipmentTitleLabel).click(ShipmentTitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipmentTitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipmentTitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ShipmentTitleLabel(){
return ShipmentTitleLabel.getText();
}

public void assertText_ShipmentTitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, ShipmentTitleLabel.getText());
}

public boolean verifyText_ShipmentTitleLabel(String expectedValue){
if(ShipmentTitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShipmentTitleLabel(String attributeName, String expectedValue){
if(ShipmentTitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipmentTitleLabel(WebDriver driver, Properties properties){
if (getElement_ShipmentTitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "ShipmentTitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShipmentTitleLabel(driver, properties)==null) return null;
}
ShipmentTitleLabel.isDisplayed();
return ShipmentTitleLabel;
}

public WebElement verifyEnabled_ShipmentTitleLabel(Properties properties) throws Exception {
try{
ShipmentTitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShipmentTitleLabel.isEnabled()) {
throw new Exception("ShipmentTitleLabel is not Enabled");
}
return ShipmentTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipmentTitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "ShipmentTitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipmentTitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipmentTitleLabel).perform();
ShipmentTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SystemInfoLabel(Properties properties){
SystemInfoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SystemInfoLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SystemInfoLabel).click(SystemInfoLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SystemInfoLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SystemInfoLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SystemInfoLabel(){
return SystemInfoLabel.getText();
}

public void assertText_SystemInfoLabel(String expectedValue){
Assert.assertEquals(expectedValue, SystemInfoLabel.getText());
}

public boolean verifyText_SystemInfoLabel(String expectedValue){
if(SystemInfoLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SystemInfoLabel(String attributeName, String expectedValue){
if(SystemInfoLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SystemInfoLabel(WebDriver driver, Properties properties){
if (getElement_SystemInfoLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "SystemInfoLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SystemInfoLabel(driver, properties)==null) return null;
}
SystemInfoLabel.isDisplayed();
return SystemInfoLabel;
}

public WebElement verifyEnabled_SystemInfoLabel(Properties properties) throws Exception {
try{
SystemInfoLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SystemInfoLabel.isEnabled()) {
throw new Exception("SystemInfoLabel is not Enabled");
}
return SystemInfoLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SystemInfoLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "SystemInfoLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SystemInfoLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SystemInfoLabel).perform();
SystemInfoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipmentTotalsLabel(Properties properties){
ShipmentTotalsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipmentTotalsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipmentTotalsLabel).click(ShipmentTotalsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipmentTotalsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipmentTotalsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ShipmentTotalsLabel(){
return ShipmentTotalsLabel.getText();
}

public void assertText_ShipmentTotalsLabel(String expectedValue){
Assert.assertEquals(expectedValue, ShipmentTotalsLabel.getText());
}

public boolean verifyText_ShipmentTotalsLabel(String expectedValue){
if(ShipmentTotalsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShipmentTotalsLabel(String attributeName, String expectedValue){
if(ShipmentTotalsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipmentTotalsLabel(WebDriver driver, Properties properties){
if (getElement_ShipmentTotalsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "ShipmentTotalsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShipmentTotalsLabel(driver, properties)==null) return null;
}
ShipmentTotalsLabel.isDisplayed();
return ShipmentTotalsLabel;
}

public WebElement verifyEnabled_ShipmentTotalsLabel(Properties properties) throws Exception {
try{
ShipmentTotalsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShipmentTotalsLabel.isEnabled()) {
throw new Exception("ShipmentTotalsLabel is not Enabled");
}
return ShipmentTotalsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipmentTotalsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "ShipmentTotalsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipmentTotalsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipmentTotalsLabel).perform();
ShipmentTotalsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HistoricalTotalsLabel(Properties properties){
HistoricalTotalsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HistoricalTotalsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HistoricalTotalsLabel).click(HistoricalTotalsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HistoricalTotalsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HistoricalTotalsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HistoricalTotalsLabel(){
return HistoricalTotalsLabel.getText();
}

public void assertText_HistoricalTotalsLabel(String expectedValue){
Assert.assertEquals(expectedValue, HistoricalTotalsLabel.getText());
}

public boolean verifyText_HistoricalTotalsLabel(String expectedValue){
if(HistoricalTotalsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HistoricalTotalsLabel(String attributeName, String expectedValue){
if(HistoricalTotalsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HistoricalTotalsLabel(WebDriver driver, Properties properties){
if (getElement_HistoricalTotalsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "HistoricalTotalsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HistoricalTotalsLabel(driver, properties)==null) return null;
}
HistoricalTotalsLabel.isDisplayed();
return HistoricalTotalsLabel;
}

public WebElement verifyEnabled_HistoricalTotalsLabel(Properties properties) throws Exception {
try{
HistoricalTotalsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HistoricalTotalsLabel.isEnabled()) {
throw new Exception("HistoricalTotalsLabel is not Enabled");
}
return HistoricalTotalsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HistoricalTotalsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "HistoricalTotalsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HistoricalTotalsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HistoricalTotalsLabel).perform();
HistoricalTotalsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportLinksLabel(Properties properties){
ReportLinksLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportLinksLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportLinksLabel).click(ReportLinksLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportLinksLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReportLinksLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReportLinksLabel(){
return ReportLinksLabel.getText();
}

public void assertText_ReportLinksLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReportLinksLabel.getText());
}

public boolean verifyText_ReportLinksLabel(String expectedValue){
if(ReportLinksLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReportLinksLabel(String attributeName, String expectedValue){
if(ReportLinksLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportLinksLabel(WebDriver driver, Properties properties){
if (getElement_ReportLinksLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "ReportLinksLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReportLinksLabel(driver, properties)==null) return null;
}
ReportLinksLabel.isDisplayed();
return ReportLinksLabel;
}

public WebElement verifyEnabled_ReportLinksLabel(Properties properties) throws Exception {
try{
ReportLinksLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReportLinksLabel.isEnabled()) {
throw new Exception("ReportLinksLabel is not Enabled");
}
return ReportLinksLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportLinksLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "ReportLinksLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReportLinksLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportLinksLabel).perform();
ReportLinksLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewShipmentLineItemsButton(Properties properties){
NewShipmentLineItemsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewShipmentLineItemsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewShipmentLineItemsButton).click(NewShipmentLineItemsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewShipmentLineItemsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewShipmentLineItemsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NewShipmentLineItemsButton(String attributeName, String expectedValue){
if(NewShipmentLineItemsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewShipmentLineItemsButton(WebDriver driver, Properties properties){
if (getElement_NewShipmentLineItemsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "NewShipmentLineItemsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewShipmentLineItemsButton(driver, properties)==null) return null;
}
NewShipmentLineItemsButton.isDisplayed();
return NewShipmentLineItemsButton;
}

public WebElement verifyEnabled_NewShipmentLineItemsButton(Properties properties) throws Exception {
try{
NewShipmentLineItemsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewShipmentLineItemsButton.isEnabled()) {
throw new Exception("NewShipmentLineItemsButton is not Enabled");
}
return NewShipmentLineItemsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewShipmentLineItemsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "NewShipmentLineItemsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_ProductLotTextBox(String expectedValue, long millis) throws Exception {
ProductLotTextBox.clear();
if(expectedValue.trim().length()>0){
ProductLotTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProductLotTextBox(Properties properties){
ProductLotTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductLotTextBox(Properties properties){
ProductLotTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProductLotTextBox(){
return ProductLotTextBox.getAttribute("value");
}

public void assertText_ProductLotTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProductLotTextBox.getText());
}

public boolean verifyText_ProductLotTextBox(String expectedValue){
if(ProductLotTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProductLotTextBox(String attributeName, String expectedValue){
if(ProductLotTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductLotTextBox(WebDriver driver, Properties properties){
if (getElement_ProductLotTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "ProductLotTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductLotTextBox(driver, properties)==null) return null;
}
ProductLotTextBox.isDisplayed();
return ProductLotTextBox;
}

public WebElement verifyEnabled_ProductLotTextBox(Properties properties) throws Exception {
try{
ProductLotTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductLotTextBox.isEnabled()) {
throw new Exception("ProductLotTextBox is not Enabled");
}
return ProductLotTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductLotTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "ProductLotTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProductLotTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductLotTextBox).perform();
ProductLotTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ShippedDosesTextBox(String expectedValue, long millis) throws Exception {
ShippedDosesTextBox.clear();
if(expectedValue.trim().length()>0){
ShippedDosesTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ShippedDosesTextBox(Properties properties){
ShippedDosesTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShippedDosesTextBox(Properties properties){
ShippedDosesTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ShippedDosesTextBox(){
return ShippedDosesTextBox.getAttribute("value");
}

public void assertText_ShippedDosesTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ShippedDosesTextBox.getText());
}

public boolean verifyText_ShippedDosesTextBox(String expectedValue){
if(ShippedDosesTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShippedDosesTextBox(String attributeName, String expectedValue){
if(ShippedDosesTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShippedDosesTextBox(WebDriver driver, Properties properties){
if (getElement_ShippedDosesTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "ShippedDosesTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShippedDosesTextBox(driver, properties)==null) return null;
}
ShippedDosesTextBox.isDisplayed();
return ShippedDosesTextBox;
}

public WebElement verifyEnabled_ShippedDosesTextBox(Properties properties) throws Exception {
try{
ShippedDosesTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShippedDosesTextBox.isEnabled()) {
throw new Exception("ShippedDosesTextBox is not Enabled");
}
return ShippedDosesTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShippedDosesTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "ShippedDosesTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShippedDosesTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShippedDosesTextBox).perform();
ShippedDosesTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LineItemSavedLabel(Properties properties){
LineItemSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LineItemSavedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LineItemSavedLabel).click(LineItemSavedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LineItemSavedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LineItemSavedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LineItemSavedLabel(){
return LineItemSavedLabel.getText();
}

public void assertText_LineItemSavedLabel(String expectedValue){
Assert.assertEquals(expectedValue, LineItemSavedLabel.getText());
}

public boolean verifyText_LineItemSavedLabel(String expectedValue){
if(LineItemSavedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LineItemSavedLabel(String attributeName, String expectedValue){
if(LineItemSavedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LineItemSavedLabel(WebDriver driver, Properties properties){
if (getElement_LineItemSavedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "LineItemSavedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LineItemSavedLabel(driver, properties)==null) return null;
}
LineItemSavedLabel.isDisplayed();
return LineItemSavedLabel;
}

public WebElement verifyEnabled_LineItemSavedLabel(Properties properties) throws Exception {
try{
LineItemSavedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LineItemSavedLabel.isEnabled()) {
throw new Exception("LineItemSavedLabel is not Enabled");
}
return LineItemSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LineItemSavedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "LineItemSavedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LineItemSavedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LineItemSavedLabel).perform();
LineItemSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LineItemLabel(Properties properties){
LineItemLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LineItemLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LineItemLabel).click(LineItemLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LineItemLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LineItemLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LineItemLabel(){
return LineItemLabel.getText();
}

public void assertText_LineItemLabel(String expectedValue){
Assert.assertEquals(expectedValue, LineItemLabel.getText());
}

public boolean verifyText_LineItemLabel(String expectedValue){
if(LineItemLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LineItemLabel(String attributeName, String expectedValue){
if(LineItemLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LineItemLabel(WebDriver driver, Properties properties){
if (getElement_LineItemLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "LineItemLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LineItemLabel(driver, properties)==null) return null;
}
LineItemLabel.isDisplayed();
return LineItemLabel;
}

public WebElement verifyEnabled_LineItemLabel(Properties properties) throws Exception {
try{
LineItemLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LineItemLabel.isEnabled()) {
throw new Exception("LineItemLabel is not Enabled");
}
return LineItemLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LineItemLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "LineItemLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LineItemLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LineItemLabel).perform();
LineItemLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReceiveInventoryButton(Properties properties){
ReceiveInventoryButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReceiveInventoryButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReceiveInventoryButton).click(ReceiveInventoryButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReceiveInventoryButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReceiveInventoryButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReceiveInventoryButton(String attributeName, String expectedValue){
if(ReceiveInventoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReceiveInventoryButton(WebDriver driver, Properties properties){
if (getElement_ReceiveInventoryButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "ReceiveInventoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReceiveInventoryButton(driver, properties)==null) return null;
}
ReceiveInventoryButton.isDisplayed();
return ReceiveInventoryButton;
}

public WebElement verifyEnabled_ReceiveInventoryButton(Properties properties) throws Exception {
try{
ReceiveInventoryButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReceiveInventoryButton.isEnabled()) {
throw new Exception("ReceiveInventoryButton is not Enabled");
}
return ReceiveInventoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReceiveInventoryButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "ReceiveInventoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReceiveInventoryLabel(Properties properties){
ReceiveInventoryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReceiveInventoryLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReceiveInventoryLabel).click(ReceiveInventoryLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReceiveInventoryLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReceiveInventoryLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReceiveInventoryLabel(){
return ReceiveInventoryLabel.getText();
}

public void assertText_ReceiveInventoryLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReceiveInventoryLabel.getText());
}

public boolean verifyText_ReceiveInventoryLabel(String expectedValue){
if(ReceiveInventoryLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReceiveInventoryLabel(String attributeName, String expectedValue){
if(ReceiveInventoryLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReceiveInventoryLabel(WebDriver driver, Properties properties){
if (getElement_ReceiveInventoryLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "ReceiveInventoryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReceiveInventoryLabel(driver, properties)==null) return null;
}
ReceiveInventoryLabel.isDisplayed();
return ReceiveInventoryLabel;
}

public WebElement verifyEnabled_ReceiveInventoryLabel(Properties properties) throws Exception {
try{
ReceiveInventoryLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReceiveInventoryLabel.isEnabled()) {
throw new Exception("ReceiveInventoryLabel is not Enabled");
}
return ReceiveInventoryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReceiveInventoryLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "ReceiveInventoryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReceiveInventoryLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReceiveInventoryLabel).perform();
ReceiveInventoryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MessageLabel(Properties properties){
MessageLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MessageLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MessageLabel).click(MessageLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MessageLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MessageLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_MessageLabel(){
return MessageLabel.getText();
}

public void assertText_MessageLabel(String expectedValue){
Assert.assertEquals(expectedValue, MessageLabel.getText());
}

public boolean verifyText_MessageLabel(String expectedValue){
if(MessageLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MessageLabel(String attributeName, String expectedValue){
if(MessageLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MessageLabel(WebDriver driver, Properties properties){
if (getElement_MessageLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "MessageLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MessageLabel(driver, properties)==null) return null;
}
MessageLabel.isDisplayed();
return MessageLabel;
}

public WebElement verifyEnabled_MessageLabel(Properties properties) throws Exception {
try{
MessageLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MessageLabel.isEnabled()) {
throw new Exception("MessageLabel is not Enabled");
}
return MessageLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MessageLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "MessageLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MessageLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MessageLabel).perform();
MessageLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextButton(Properties properties){
NextButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NextButton).click(NextButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NextButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NextButton(String attributeName, String expectedValue){
if(NextButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NextButton(WebDriver driver, Properties properties){
if (getElement_NextButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "NextButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NextButton(driver, properties)==null) return null;
}
NextButton.isDisplayed();
return NextButton;
}

public WebElement verifyEnabled_NextButton(Properties properties) throws Exception {
try{
NextButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NextButton.isEnabled()) {
throw new Exception("NextButton is not Enabled");
}
return NextButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NextButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "NextButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NewInvCreatedMessageLabel(Properties properties){
NewInvCreatedMessageLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewInvCreatedMessageLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewInvCreatedMessageLabel).click(NewInvCreatedMessageLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewInvCreatedMessageLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewInvCreatedMessageLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NewInvCreatedMessageLabel(){
return NewInvCreatedMessageLabel.getText();
}

public void assertText_NewInvCreatedMessageLabel(String expectedValue){
Assert.assertEquals(expectedValue, NewInvCreatedMessageLabel.getText());
}

public boolean verifyText_NewInvCreatedMessageLabel(String expectedValue){
if(NewInvCreatedMessageLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NewInvCreatedMessageLabel(String attributeName, String expectedValue){
if(NewInvCreatedMessageLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewInvCreatedMessageLabel(WebDriver driver, Properties properties){
if (getElement_NewInvCreatedMessageLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "NewInvCreatedMessageLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewInvCreatedMessageLabel(driver, properties)==null) return null;
}
NewInvCreatedMessageLabel.isDisplayed();
return NewInvCreatedMessageLabel;
}

public WebElement verifyEnabled_NewInvCreatedMessageLabel(Properties properties) throws Exception {
try{
NewInvCreatedMessageLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewInvCreatedMessageLabel.isEnabled()) {
throw new Exception("NewInvCreatedMessageLabel is not Enabled");
}
return NewInvCreatedMessageLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewInvCreatedMessageLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "NewInvCreatedMessageLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NewInvCreatedMessageLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewInvCreatedMessageLabel).perform();
NewInvCreatedMessageLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvReceivedMessageLabel(Properties properties){
InvReceivedMessageLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvReceivedMessageLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InvReceivedMessageLabel).click(InvReceivedMessageLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvReceivedMessageLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InvReceivedMessageLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InvReceivedMessageLabel(){
return InvReceivedMessageLabel.getText();
}

public void assertText_InvReceivedMessageLabel(String expectedValue){
Assert.assertEquals(expectedValue, InvReceivedMessageLabel.getText());
}

public boolean verifyText_InvReceivedMessageLabel(String expectedValue){
if(InvReceivedMessageLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InvReceivedMessageLabel(String attributeName, String expectedValue){
if(InvReceivedMessageLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InvReceivedMessageLabel(WebDriver driver, Properties properties){
if (getElement_InvReceivedMessageLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "InvReceivedMessageLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InvReceivedMessageLabel(driver, properties)==null) return null;
}
InvReceivedMessageLabel.isDisplayed();
return InvReceivedMessageLabel;
}

public WebElement verifyEnabled_InvReceivedMessageLabel(Properties properties) throws Exception {
try{
InvReceivedMessageLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InvReceivedMessageLabel.isEnabled()) {
throw new Exception("InvReceivedMessageLabel is not Enabled");
}
return InvReceivedMessageLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InvReceivedMessageLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "InvReceivedMessageLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InvReceivedMessageLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InvReceivedMessageLabel).perform();
InvReceivedMessageLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FinishButton(Properties properties){
FinishButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FinishButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FinishButton).click(FinishButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FinishButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FinishButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_FinishButton(String attributeName, String expectedValue){
if(FinishButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FinishButton(WebDriver driver, Properties properties){
if (getElement_FinishButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "FinishButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FinishButton(driver, properties)==null) return null;
}
FinishButton.isDisplayed();
return FinishButton;
}

public WebElement verifyEnabled_FinishButton(Properties properties) throws Exception {
try{
FinishButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FinishButton.isEnabled()) {
throw new Exception("FinishButton is not Enabled");
}
return FinishButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FinishButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "FinishButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_LineItemStatusLabel(Properties properties){
LineItemStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LineItemStatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LineItemStatusLabel).click(LineItemStatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LineItemStatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LineItemStatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LineItemStatusLabel(){
return LineItemStatusLabel.getText();
}

public void assertText_LineItemStatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, LineItemStatusLabel.getText());
}

public boolean verifyText_LineItemStatusLabel(String expectedValue){
if(LineItemStatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LineItemStatusLabel(String attributeName, String expectedValue){
if(LineItemStatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LineItemStatusLabel(WebDriver driver, Properties properties){
if (getElement_LineItemStatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "LineItemStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LineItemStatusLabel(driver, properties)==null) return null;
}
LineItemStatusLabel.isDisplayed();
return LineItemStatusLabel;
}

public WebElement verifyEnabled_LineItemStatusLabel(Properties properties) throws Exception {
try{
LineItemStatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LineItemStatusLabel.isEnabled()) {
throw new Exception("LineItemStatusLabel is not Enabled");
}
return LineItemStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LineItemStatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "LineItemStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LineItemStatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LineItemStatusLabel).perform();
LineItemStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipmentIDLabel(Properties properties){
ShipmentIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipmentIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipmentIDLabel).click(ShipmentIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipmentIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipmentIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ShipmentIDLabel(){
return ShipmentIDLabel.getText();
}

public void assertText_ShipmentIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, ShipmentIDLabel.getText());
}

public boolean verifyText_ShipmentIDLabel(String expectedValue){
if(ShipmentIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShipmentIDLabel(String attributeName, String expectedValue){
if(ShipmentIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipmentIDLabel(WebDriver driver, Properties properties){
if (getElement_ShipmentIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "ShipmentIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShipmentIDLabel(driver, properties)==null) return null;
}
ShipmentIDLabel.isDisplayed();
return ShipmentIDLabel;
}

public WebElement verifyEnabled_ShipmentIDLabel(Properties properties) throws Exception {
try{
ShipmentIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShipmentIDLabel.isEnabled()) {
throw new Exception("ShipmentIDLabel is not Enabled");
}
return ShipmentIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipmentIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "ShipmentIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipmentIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipmentIDLabel).perform();
ShipmentIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipmentStatusLabel(Properties properties){
ShipmentStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipmentStatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipmentStatusLabel).click(ShipmentStatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipmentStatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipmentStatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ShipmentStatusLabel(){
return ShipmentStatusLabel.getText();
}

public void assertText_ShipmentStatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, ShipmentStatusLabel.getText());
}

public boolean verifyText_ShipmentStatusLabel(String expectedValue){
if(ShipmentStatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShipmentStatusLabel(String attributeName, String expectedValue){
if(ShipmentStatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipmentStatusLabel(WebDriver driver, Properties properties){
if (getElement_ShipmentStatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "ShipmentStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShipmentStatusLabel(driver, properties)==null) return null;
}
ShipmentStatusLabel.isDisplayed();
return ShipmentStatusLabel;
}

public WebElement verifyEnabled_ShipmentStatusLabel(Properties properties) throws Exception {
try{
ShipmentStatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShipmentStatusLabel.isEnabled()) {
throw new Exception("ShipmentStatusLabel is not Enabled");
}
return ShipmentStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipmentStatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "ShipmentStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipmentStatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipmentStatusLabel).perform();
ShipmentStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvTabLabel(Properties properties){
InvTabLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvTabLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InvTabLabel).click(InvTabLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvTabLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InvTabLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InvTabLabel(){
return InvTabLabel.getText();
}

public void assertText_InvTabLabel(String expectedValue){
Assert.assertEquals(expectedValue, InvTabLabel.getText());
}

public boolean verifyText_InvTabLabel(String expectedValue){
if(InvTabLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InvTabLabel(String attributeName, String expectedValue){
if(InvTabLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InvTabLabel(WebDriver driver, Properties properties){
if (getElement_InvTabLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "InvTabLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InvTabLabel(driver, properties)==null) return null;
}
InvTabLabel.isDisplayed();
return InvTabLabel;
}

public WebElement verifyEnabled_InvTabLabel(Properties properties) throws Exception {
try{
InvTabLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InvTabLabel.isEnabled()) {
throw new Exception("InvTabLabel is not Enabled");
}
return InvTabLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InvTabLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "InvTabLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InvTabLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InvTabLabel).perform();
InvTabLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecentlyViewedLabel(Properties properties){
RecentlyViewedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecentlyViewedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RecentlyViewedLabel).click(RecentlyViewedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecentlyViewedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RecentlyViewedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RecentlyViewedLabel(){
return RecentlyViewedLabel.getText();
}

public void assertText_RecentlyViewedLabel(String expectedValue){
Assert.assertEquals(expectedValue, RecentlyViewedLabel.getText());
}

public boolean verifyText_RecentlyViewedLabel(String expectedValue){
if(RecentlyViewedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RecentlyViewedLabel(String attributeName, String expectedValue){
if(RecentlyViewedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RecentlyViewedLabel(WebDriver driver, Properties properties){
if (getElement_RecentlyViewedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "RecentlyViewedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RecentlyViewedLabel(driver, properties)==null) return null;
}
RecentlyViewedLabel.isDisplayed();
return RecentlyViewedLabel;
}

public WebElement verifyEnabled_RecentlyViewedLabel(Properties properties) throws Exception {
try{
RecentlyViewedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RecentlyViewedLabel.isEnabled()) {
throw new Exception("RecentlyViewedLabel is not Enabled");
}
return RecentlyViewedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RecentlyViewedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "RecentlyViewedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RecentlyViewedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RecentlyViewedLabel).perform();
RecentlyViewedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RelatedEventsTabLabel(Properties properties){
RelatedEventsTabLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RelatedEventsTabLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RelatedEventsTabLabel).click(RelatedEventsTabLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RelatedEventsTabLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RelatedEventsTabLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RelatedEventsTabLabel(){
return RelatedEventsTabLabel.getText();
}

public void assertText_RelatedEventsTabLabel(String expectedValue){
Assert.assertEquals(expectedValue, RelatedEventsTabLabel.getText());
}

public boolean verifyText_RelatedEventsTabLabel(String expectedValue){
if(RelatedEventsTabLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RelatedEventsTabLabel(String attributeName, String expectedValue){
if(RelatedEventsTabLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RelatedEventsTabLabel(WebDriver driver, Properties properties){
if (getElement_RelatedEventsTabLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "RelatedEventsTabLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RelatedEventsTabLabel(driver, properties)==null) return null;
}
RelatedEventsTabLabel.isDisplayed();
return RelatedEventsTabLabel;
}

public WebElement verifyEnabled_RelatedEventsTabLabel(Properties properties) throws Exception {
try{
RelatedEventsTabLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RelatedEventsTabLabel.isEnabled()) {
throw new Exception("RelatedEventsTabLabel is not Enabled");
}
return RelatedEventsTabLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RelatedEventsTabLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "RelatedEventsTabLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RelatedEventsTabLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RelatedEventsTabLabel).perform();
RelatedEventsTabLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewEventInvButton(Properties properties){
NewEventInvButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewEventInvButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewEventInvButton).click(NewEventInvButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewEventInvButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewEventInvButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NewEventInvButton(String attributeName, String expectedValue){
if(NewEventInvButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewEventInvButton(WebDriver driver, Properties properties){
if (getElement_NewEventInvButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "NewEventInvButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewEventInvButton(driver, properties)==null) return null;
}
NewEventInvButton.isDisplayed();
return NewEventInvButton;
}

public WebElement verifyEnabled_NewEventInvButton(Properties properties) throws Exception {
try{
NewEventInvButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewEventInvButton.isEnabled()) {
throw new Exception("NewEventInvButton is not Enabled");
}
return NewEventInvButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewEventInvButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "NewEventInvButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_VENameTextBox(String expectedValue, long millis) throws Exception {
VENameTextBox.clear();
if(expectedValue.trim().length()>0){
VENameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_VENameTextBox(Properties properties){
VENameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VENameTextBox(Properties properties){
VENameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_VENameTextBox(){
return VENameTextBox.getAttribute("value");
}

public void assertText_VENameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, VENameTextBox.getText());
}

public boolean verifyText_VENameTextBox(String expectedValue){
if(VENameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_VENameTextBox(String attributeName, String expectedValue){
if(VENameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VENameTextBox(WebDriver driver, Properties properties){
if (getElement_VENameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "VENameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VENameTextBox(driver, properties)==null) return null;
}
VENameTextBox.isDisplayed();
return VENameTextBox;
}

public WebElement verifyEnabled_VENameTextBox(Properties properties) throws Exception {
try{
VENameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VENameTextBox.isEnabled()) {
throw new Exception("VENameTextBox is not Enabled");
}
return VENameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VENameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "VENameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_VENameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VENameTextBox).perform();
VENameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VEIStatusLabel(Properties properties){
VEIStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VEIStatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VEIStatusLabel).click(VEIStatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VEIStatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", VEIStatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_VEIStatusLabel(){
return VEIStatusLabel.getText();
}

public void assertText_VEIStatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, VEIStatusLabel.getText());
}

public boolean verifyText_VEIStatusLabel(String expectedValue){
if(VEIStatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_VEIStatusLabel(String attributeName, String expectedValue){
if(VEIStatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VEIStatusLabel(WebDriver driver, Properties properties){
if (getElement_VEIStatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "VEIStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VEIStatusLabel(driver, properties)==null) return null;
}
VEIStatusLabel.isDisplayed();
return VEIStatusLabel;
}

public WebElement verifyEnabled_VEIStatusLabel(Properties properties) throws Exception {
try{
VEIStatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VEIStatusLabel.isEnabled()) {
throw new Exception("VEIStatusLabel is not Enabled");
}
return VEIStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VEIStatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "VEIStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_VEIStatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VEIStatusLabel).perform();
VEIStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VEIStatusActiveLabel(Properties properties){
VEIStatusActiveLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VEIStatusActiveLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VEIStatusActiveLabel).click(VEIStatusActiveLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VEIStatusActiveLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", VEIStatusActiveLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_VEIStatusActiveLabel(){
return VEIStatusActiveLabel.getText();
}

public void assertText_VEIStatusActiveLabel(String expectedValue){
Assert.assertEquals(expectedValue, VEIStatusActiveLabel.getText());
}

public boolean verifyText_VEIStatusActiveLabel(String expectedValue){
if(VEIStatusActiveLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_VEIStatusActiveLabel(String attributeName, String expectedValue){
if(VEIStatusActiveLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VEIStatusActiveLabel(WebDriver driver, Properties properties){
if (getElement_VEIStatusActiveLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "VEIStatusActiveLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VEIStatusActiveLabel(driver, properties)==null) return null;
}
VEIStatusActiveLabel.isDisplayed();
return VEIStatusActiveLabel;
}

public WebElement verifyEnabled_VEIStatusActiveLabel(Properties properties) throws Exception {
try{
VEIStatusActiveLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VEIStatusActiveLabel.isEnabled()) {
throw new Exception("VEIStatusActiveLabel is not Enabled");
}
return VEIStatusActiveLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VEIStatusActiveLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "VEIStatusActiveLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_VEIStatusActiveLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VEIStatusActiveLabel).perform();
VEIStatusActiveLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AllocatedDosesTextBox(String expectedValue, long millis) throws Exception {
AllocatedDosesTextBox.clear();
if(expectedValue.trim().length()>0){
AllocatedDosesTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AllocatedDosesTextBox(Properties properties){
AllocatedDosesTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AllocatedDosesTextBox(Properties properties){
AllocatedDosesTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AllocatedDosesTextBox(){
return AllocatedDosesTextBox.getAttribute("value");
}

public void assertText_AllocatedDosesTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AllocatedDosesTextBox.getText());
}

public boolean verifyText_AllocatedDosesTextBox(String expectedValue){
if(AllocatedDosesTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AllocatedDosesTextBox(String attributeName, String expectedValue){
if(AllocatedDosesTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AllocatedDosesTextBox(WebDriver driver, Properties properties){
if (getElement_AllocatedDosesTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "AllocatedDosesTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AllocatedDosesTextBox(driver, properties)==null) return null;
}
AllocatedDosesTextBox.isDisplayed();
return AllocatedDosesTextBox;
}

public WebElement verifyEnabled_AllocatedDosesTextBox(Properties properties) throws Exception {
try{
AllocatedDosesTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AllocatedDosesTextBox.isEnabled()) {
throw new Exception("AllocatedDosesTextBox is not Enabled");
}
return AllocatedDosesTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AllocatedDosesTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "AllocatedDosesTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AllocatedDosesTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AllocatedDosesTextBox).perform();
AllocatedDosesTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventInvSavedLabel(Properties properties){
EventInvSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventInvSavedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventInvSavedLabel).click(EventInvSavedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EventInvSavedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EventInvSavedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EventInvSavedLabel(){
return EventInvSavedLabel.getText();
}

public void assertText_EventInvSavedLabel(String expectedValue){
Assert.assertEquals(expectedValue, EventInvSavedLabel.getText());
}

public boolean verifyText_EventInvSavedLabel(String expectedValue){
if(EventInvSavedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EventInvSavedLabel(String attributeName, String expectedValue){
if(EventInvSavedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EventInvSavedLabel(WebDriver driver, Properties properties){
if (getElement_EventInvSavedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Shipment.PAGE, "EventInvSavedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EventInvSavedLabel(driver, properties)==null) return null;
}
EventInvSavedLabel.isDisplayed();
return EventInvSavedLabel;
}

public WebElement verifyEnabled_EventInvSavedLabel(Properties properties) throws Exception {
try{
EventInvSavedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EventInvSavedLabel.isEnabled()) {
throw new Exception("EventInvSavedLabel is not Enabled");
}
return EventInvSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EventInvSavedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Shipment.PAGE, "EventInvSavedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EventInvSavedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EventInvSavedLabel).perform();
EventInvSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "Shipment [ShipmentTabLabel]";
if (verifyPresent_ShipmentTabLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [NewButton]";
if (verifyPresent_NewButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [StatusLabel]";
if (verifyPresent_StatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [StatusShippedLabel]";
if (verifyPresent_StatusShippedLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [AOTextBox]";
if (verifyPresent_AOTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [ShippedDateTextBox]";
if (verifyPresent_ShippedDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [ReceivedDateTextBox]";
if (verifyPresent_ReceivedDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [SaveNewButton]";
if (verifyPresent_SaveNewButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [CancelButton]";
if (verifyPresent_CancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [ShipmentTitleLabel]";
if (verifyPresent_ShipmentTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [SystemInfoLabel]";
if (verifyPresent_SystemInfoLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [ShipmentTotalsLabel]";
if (verifyPresent_ShipmentTotalsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [HistoricalTotalsLabel]";
if (verifyPresent_HistoricalTotalsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [ReportLinksLabel]";
if (verifyPresent_ReportLinksLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [NewShipmentLineItemsButton]";
if (verifyPresent_NewShipmentLineItemsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [ProductLotTextBox]";
if (verifyPresent_ProductLotTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [ShippedDosesTextBox]";
if (verifyPresent_ShippedDosesTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [LineItemSavedLabel]";
if (verifyPresent_LineItemSavedLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [LineItemLabel]";
if (verifyPresent_LineItemLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [ReceiveInventoryButton]";
if (verifyPresent_ReceiveInventoryButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [ReceiveInventoryLabel]";
if (verifyPresent_ReceiveInventoryLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [MessageLabel]";
if (verifyPresent_MessageLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [NextButton]";
if (verifyPresent_NextButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [NewInvCreatedMessageLabel]";
if (verifyPresent_NewInvCreatedMessageLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [InvReceivedMessageLabel]";
if (verifyPresent_InvReceivedMessageLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [FinishButton]";
if (verifyPresent_FinishButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [LineItemStatusLabel]";
if (verifyPresent_LineItemStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [ShipmentIDLabel]";
if (verifyPresent_ShipmentIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [ShipmentStatusLabel]";
if (verifyPresent_ShipmentStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [InvTabLabel]";
if (verifyPresent_InvTabLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [RecentlyViewedLabel]";
if (verifyPresent_RecentlyViewedLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [RelatedEventsTabLabel]";
if (verifyPresent_RelatedEventsTabLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [NewEventInvButton]";
if (verifyPresent_NewEventInvButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [VENameTextBox]";
if (verifyPresent_VENameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [VEIStatusLabel]";
if (verifyPresent_VEIStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [VEIStatusActiveLabel]";
if (verifyPresent_VEIStatusActiveLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [AllocatedDosesTextBox]";
if (verifyPresent_AllocatedDosesTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Shipment [EventInvSavedLabel]";
if (verifyPresent_EventInvSavedLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
