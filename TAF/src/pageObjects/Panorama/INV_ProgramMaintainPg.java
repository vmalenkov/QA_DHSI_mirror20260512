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

public class INV_ProgramMaintainPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_ProgramMaintainPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_ProgramMaintainPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_ProgramMaintainPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProgramNameTextBox")
private WebElement ProgramNameTextBox;

@SearchWith (inPage = INV_ProgramMaintainPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProgramCodeTextBox")
private WebElement ProgramCodeTextBox;

@SearchWith (inPage = INV_ProgramMaintainPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UpdateAddressButton")
private WebElement UpdateAddressButton;

@SearchWith (inPage = INV_ProgramMaintainPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeleteAddressButton")
private WebElement DeleteAddressButton;

@SearchWith (inPage = INV_ProgramMaintainPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddAddressButton")
private WebElement AddAddressButton;

@SearchWith (inPage = INV_ProgramMaintainPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddressTableWebElement")
private WebElement AddressTableWebElement;

@SearchWith (inPage = INV_ProgramMaintainPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = INV_ProgramMaintainPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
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
ObjectRepository.updateRepository(INV_ProgramMaintainPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_ProgramMaintainPg.PAGE, "PageTitleLabel");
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

public void fill_ProgramNameTextBox(String expectedValue, long millis) throws Exception {
ProgramNameTextBox.clear();
if(expectedValue.trim().length()>0){
ProgramNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProgramNameTextBox(Properties properties){
ProgramNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProgramNameTextBox(Properties properties){
ProgramNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProgramNameTextBox(){
return ProgramNameTextBox.getAttribute("value");
}

public void assertText_ProgramNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProgramNameTextBox.getText());
}

public boolean verifyText_ProgramNameTextBox(String expectedValue){
if(ProgramNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProgramNameTextBox(String attributeName, String expectedValue){
if(ProgramNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProgramNameTextBox(WebDriver driver, Properties properties){
if (getElement_ProgramNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProgramMaintainPg.PAGE, "ProgramNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProgramNameTextBox(driver, properties)==null) return null;
}
ProgramNameTextBox.isDisplayed();
return ProgramNameTextBox;
}

public WebElement verifyEnabled_ProgramNameTextBox(Properties properties) throws Exception {
try{
ProgramNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProgramNameTextBox.isEnabled()) {
throw new Exception("ProgramNameTextBox is not Enabled");
}
return ProgramNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProgramNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProgramMaintainPg.PAGE, "ProgramNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProgramNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProgramNameTextBox).perform();
ProgramNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ProgramCodeTextBox(String expectedValue, long millis) throws Exception {
ProgramCodeTextBox.clear();
if(expectedValue.trim().length()>0){
ProgramCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProgramCodeTextBox(Properties properties){
ProgramCodeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProgramCodeTextBox(Properties properties){
ProgramCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProgramCodeTextBox(){
return ProgramCodeTextBox.getAttribute("value");
}

public void assertText_ProgramCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProgramCodeTextBox.getText());
}

public boolean verifyText_ProgramCodeTextBox(String expectedValue){
if(ProgramCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProgramCodeTextBox(String attributeName, String expectedValue){
if(ProgramCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProgramCodeTextBox(WebDriver driver, Properties properties){
if (getElement_ProgramCodeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProgramMaintainPg.PAGE, "ProgramCodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProgramCodeTextBox(driver, properties)==null) return null;
}
ProgramCodeTextBox.isDisplayed();
return ProgramCodeTextBox;
}

public WebElement verifyEnabled_ProgramCodeTextBox(Properties properties) throws Exception {
try{
ProgramCodeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProgramCodeTextBox.isEnabled()) {
throw new Exception("ProgramCodeTextBox is not Enabled");
}
return ProgramCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProgramCodeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProgramMaintainPg.PAGE, "ProgramCodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProgramCodeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProgramCodeTextBox).perform();
ProgramCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateAddressButton(Properties properties){
UpdateAddressButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateAddressButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateAddressButton).click(UpdateAddressButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateAddressButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateAddressButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateAddressButton(String attributeName, String expectedValue){
if(UpdateAddressButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateAddressButton(WebDriver driver, Properties properties){
if (getElement_UpdateAddressButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProgramMaintainPg.PAGE, "UpdateAddressButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UpdateAddressButton(driver, properties)==null) return null;
}
UpdateAddressButton.isDisplayed();
return UpdateAddressButton;
}

public WebElement verifyEnabled_UpdateAddressButton(Properties properties) throws Exception {
try{
UpdateAddressButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UpdateAddressButton.isEnabled()) {
throw new Exception("UpdateAddressButton is not Enabled");
}
return UpdateAddressButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UpdateAddressButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProgramMaintainPg.PAGE, "UpdateAddressButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DeleteAddressButton(Properties properties){
DeleteAddressButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeleteAddressButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DeleteAddressButton).click(DeleteAddressButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeleteAddressButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeleteAddressButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeleteAddressButton(String attributeName, String expectedValue){
if(DeleteAddressButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeleteAddressButton(WebDriver driver, Properties properties){
if (getElement_DeleteAddressButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProgramMaintainPg.PAGE, "DeleteAddressButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DeleteAddressButton(driver, properties)==null) return null;
}
DeleteAddressButton.isDisplayed();
return DeleteAddressButton;
}

public WebElement verifyEnabled_DeleteAddressButton(Properties properties) throws Exception {
try{
DeleteAddressButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DeleteAddressButton.isEnabled()) {
throw new Exception("DeleteAddressButton is not Enabled");
}
return DeleteAddressButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeleteAddressButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProgramMaintainPg.PAGE, "DeleteAddressButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddAddressButton(Properties properties){
AddAddressButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAddressButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddAddressButton).click(AddAddressButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddAddressButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddAddressButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddAddressButton(String attributeName, String expectedValue){
if(AddAddressButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddAddressButton(WebDriver driver, Properties properties){
if (getElement_AddAddressButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProgramMaintainPg.PAGE, "AddAddressButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddAddressButton(driver, properties)==null) return null;
}
AddAddressButton.isDisplayed();
return AddAddressButton;
}

public WebElement verifyEnabled_AddAddressButton(Properties properties) throws Exception {
try{
AddAddressButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddAddressButton.isEnabled()) {
throw new Exception("AddAddressButton is not Enabled");
}
return AddAddressButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddAddressButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProgramMaintainPg.PAGE, "AddAddressButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddressTableWebElement(Properties properties){
AddressTableWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddressTableWebElement(){
return AddressTableWebElement.getText();
}

public void assertText_AddressTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, AddressTableWebElement.getText());
}

public boolean verifyText_AddressTableWebElement(String expectedValue){
if(AddressTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddressTableWebElement(String attributeName, String expectedValue){
if(AddressTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressTableWebElement(WebDriver driver, Properties properties){
if (getElement_AddressTableWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProgramMaintainPg.PAGE, "AddressTableWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddressTableWebElement(driver, properties)==null) return null;
}
AddressTableWebElement.isDisplayed();
return AddressTableWebElement;
}

public WebElement verifyEnabled_AddressTableWebElement(Properties properties) throws Exception {
try{
AddressTableWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddressTableWebElement.isEnabled()) {
throw new Exception("AddressTableWebElement is not Enabled");
}
return AddressTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddressTableWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProgramMaintainPg.PAGE, "AddressTableWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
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
ObjectRepository.updateRepository(INV_ProgramMaintainPg.PAGE, "SaveButton");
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
return waitForObject(driver, properties, INV_ProgramMaintainPg.PAGE, "SaveButton");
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
ObjectRepository.updateRepository(INV_ProgramMaintainPg.PAGE, "CancelButton");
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
return waitForObject(driver, properties, INV_ProgramMaintainPg.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_ProgramMaintainPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProgramMaintainPg [ProgramNameTextBox]";
if (verifyPresent_ProgramNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProgramMaintainPg [ProgramCodeTextBox]";
if (verifyPresent_ProgramCodeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProgramMaintainPg [UpdateAddressButton]";
if (verifyPresent_UpdateAddressButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProgramMaintainPg [DeleteAddressButton]";
if (verifyPresent_DeleteAddressButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProgramMaintainPg [AddAddressButton]";
if (verifyPresent_AddAddressButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProgramMaintainPg [AddressTableWebElement]";
if (verifyPresent_AddressTableWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProgramMaintainPg [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProgramMaintainPg [CancelButton]";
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
