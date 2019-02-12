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

public class INV_PDRReceiveProdPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_PDRReceiveProdPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_PDRReceiveProdPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_PDRReceiveProdPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PDRNumberLabel")
private WebElement PDRNumberLabel;

@SearchWith (inPage = INV_PDRReceiveProdPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PDRStatusLabel")
private WebElement PDRStatusLabel;

@SearchWith (inPage = INV_PDRReceiveProdPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPLabel")
private WebElement HPLabel;

@SearchWith (inPage = INV_PDRReceiveProdPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContactNameLabel")
private WebElement ContactNameLabel;

@SearchWith (inPage = INV_PDRReceiveProdPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContactPhoneLabel")
private WebElement ContactPhoneLabel;

@SearchWith (inPage = INV_PDRReceiveProdPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContractNbLabel")
private WebElement ContractNbLabel;

@SearchWith (inPage = INV_PDRReceiveProdPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReceivedPDRButton")
private WebElement ReceivedPDRButton;

@SearchWith (inPage = INV_PDRReceiveProdPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelReceivedItemButton")
private WebElement CancelReceivedItemButton;

@SearchWith (inPage = INV_PDRReceiveProdPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Item1WebElement")
private WebElement Item1WebElement;

@SearchWith (inPage = INV_PDRReceiveProdPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddReceivedItemButton")
private WebElement AddReceivedItemButton;

@SearchWith (inPage = INV_PDRReceiveProdPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PrintLabelButton")
private WebElement PrintLabelButton;

@SearchWith (inPage = INV_PDRReceiveProdPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ExpandRow1Button")
private WebElement ExpandRow1Button;

@SearchWith (inPage = INV_PDRReceiveProdPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = INV_PDRReceiveProdPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

@SearchWith (inPage = INV_PDRReceiveProdPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PrintButton")
private WebElement PrintButton;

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
ObjectRepository.updateRepository(INV_PDRReceiveProdPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_PDRReceiveProdPg.PAGE, "PageTitleLabel");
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

public void click_PDRNumberLabel(Properties properties){
PDRNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PDRNumberLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PDRNumberLabel).click(PDRNumberLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PDRNumberLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PDRNumberLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PDRNumberLabel(){
return PDRNumberLabel.getText();
}

public void assertText_PDRNumberLabel(String expectedValue){
Assert.assertEquals(expectedValue, PDRNumberLabel.getText());
}

public boolean verifyText_PDRNumberLabel(String expectedValue){
if(PDRNumberLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PDRNumberLabel(String attributeName, String expectedValue){
if(PDRNumberLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PDRNumberLabel(WebDriver driver, Properties properties){
if (getElement_PDRNumberLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRReceiveProdPg.PAGE, "PDRNumberLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PDRNumberLabel(driver, properties)==null) return null;
}
PDRNumberLabel.isDisplayed();
return PDRNumberLabel;
}

public WebElement verifyEnabled_PDRNumberLabel(Properties properties) throws Exception {
try{
PDRNumberLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PDRNumberLabel.isEnabled()) {
throw new Exception("PDRNumberLabel is not Enabled");
}
return PDRNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PDRNumberLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRReceiveProdPg.PAGE, "PDRNumberLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PDRNumberLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PDRNumberLabel).perform();
PDRNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PDRStatusLabel(Properties properties){
PDRStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PDRStatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PDRStatusLabel).click(PDRStatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PDRStatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PDRStatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PDRStatusLabel(){
return PDRStatusLabel.getText();
}

public void assertText_PDRStatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, PDRStatusLabel.getText());
}

public boolean verifyText_PDRStatusLabel(String expectedValue){
if(PDRStatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PDRStatusLabel(String attributeName, String expectedValue){
if(PDRStatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PDRStatusLabel(WebDriver driver, Properties properties){
if (getElement_PDRStatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRReceiveProdPg.PAGE, "PDRStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PDRStatusLabel(driver, properties)==null) return null;
}
PDRStatusLabel.isDisplayed();
return PDRStatusLabel;
}

public WebElement verifyEnabled_PDRStatusLabel(Properties properties) throws Exception {
try{
PDRStatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PDRStatusLabel.isEnabled()) {
throw new Exception("PDRStatusLabel is not Enabled");
}
return PDRStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PDRStatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRReceiveProdPg.PAGE, "PDRStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PDRStatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PDRStatusLabel).perform();
PDRStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPLabel(Properties properties){
HPLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HPLabel).click(HPLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HPLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HPLabel(){
return HPLabel.getText();
}

public void assertText_HPLabel(String expectedValue){
Assert.assertEquals(expectedValue, HPLabel.getText());
}

public boolean verifyText_HPLabel(String expectedValue){
if(HPLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPLabel(String attributeName, String expectedValue){
if(HPLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPLabel(WebDriver driver, Properties properties){
if (getElement_HPLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRReceiveProdPg.PAGE, "HPLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPLabel(driver, properties)==null) return null;
}
HPLabel.isDisplayed();
return HPLabel;
}

public WebElement verifyEnabled_HPLabel(Properties properties) throws Exception {
try{
HPLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPLabel.isEnabled()) {
throw new Exception("HPLabel is not Enabled");
}
return HPLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRReceiveProdPg.PAGE, "HPLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HPLabel).perform();
HPLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContactNameLabel(Properties properties){
ContactNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContactNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContactNameLabel).click(ContactNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContactNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContactNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ContactNameLabel(){
return ContactNameLabel.getText();
}

public void assertText_ContactNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, ContactNameLabel.getText());
}

public boolean verifyText_ContactNameLabel(String expectedValue){
if(ContactNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContactNameLabel(String attributeName, String expectedValue){
if(ContactNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContactNameLabel(WebDriver driver, Properties properties){
if (getElement_ContactNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRReceiveProdPg.PAGE, "ContactNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContactNameLabel(driver, properties)==null) return null;
}
ContactNameLabel.isDisplayed();
return ContactNameLabel;
}

public WebElement verifyEnabled_ContactNameLabel(Properties properties) throws Exception {
try{
ContactNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContactNameLabel.isEnabled()) {
throw new Exception("ContactNameLabel is not Enabled");
}
return ContactNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContactNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRReceiveProdPg.PAGE, "ContactNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContactNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContactNameLabel).perform();
ContactNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContactPhoneLabel(Properties properties){
ContactPhoneLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContactPhoneLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContactPhoneLabel).click(ContactPhoneLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContactPhoneLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContactPhoneLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ContactPhoneLabel(){
return ContactPhoneLabel.getText();
}

public void assertText_ContactPhoneLabel(String expectedValue){
Assert.assertEquals(expectedValue, ContactPhoneLabel.getText());
}

public boolean verifyText_ContactPhoneLabel(String expectedValue){
if(ContactPhoneLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContactPhoneLabel(String attributeName, String expectedValue){
if(ContactPhoneLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContactPhoneLabel(WebDriver driver, Properties properties){
if (getElement_ContactPhoneLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRReceiveProdPg.PAGE, "ContactPhoneLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContactPhoneLabel(driver, properties)==null) return null;
}
ContactPhoneLabel.isDisplayed();
return ContactPhoneLabel;
}

public WebElement verifyEnabled_ContactPhoneLabel(Properties properties) throws Exception {
try{
ContactPhoneLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContactPhoneLabel.isEnabled()) {
throw new Exception("ContactPhoneLabel is not Enabled");
}
return ContactPhoneLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContactPhoneLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRReceiveProdPg.PAGE, "ContactPhoneLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContactPhoneLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContactPhoneLabel).perform();
ContactPhoneLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContractNbLabel(Properties properties){
ContractNbLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContractNbLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContractNbLabel).click(ContractNbLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContractNbLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContractNbLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ContractNbLabel(){
return ContractNbLabel.getText();
}

public void assertText_ContractNbLabel(String expectedValue){
Assert.assertEquals(expectedValue, ContractNbLabel.getText());
}

public boolean verifyText_ContractNbLabel(String expectedValue){
if(ContractNbLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContractNbLabel(String attributeName, String expectedValue){
if(ContractNbLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContractNbLabel(WebDriver driver, Properties properties){
if (getElement_ContractNbLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRReceiveProdPg.PAGE, "ContractNbLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContractNbLabel(driver, properties)==null) return null;
}
ContractNbLabel.isDisplayed();
return ContractNbLabel;
}

public WebElement verifyEnabled_ContractNbLabel(Properties properties) throws Exception {
try{
ContractNbLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContractNbLabel.isEnabled()) {
throw new Exception("ContractNbLabel is not Enabled");
}
return ContractNbLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContractNbLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRReceiveProdPg.PAGE, "ContractNbLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContractNbLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContractNbLabel).perform();
ContractNbLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReceivedPDRButton(Properties properties){
ReceivedPDRButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReceivedPDRButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReceivedPDRButton).click(ReceivedPDRButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReceivedPDRButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReceivedPDRButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReceivedPDRButton(String attributeName, String expectedValue){
if(ReceivedPDRButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReceivedPDRButton(WebDriver driver, Properties properties){
if (getElement_ReceivedPDRButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRReceiveProdPg.PAGE, "ReceivedPDRButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReceivedPDRButton(driver, properties)==null) return null;
}
ReceivedPDRButton.isDisplayed();
return ReceivedPDRButton;
}

public WebElement verifyEnabled_ReceivedPDRButton(Properties properties) throws Exception {
try{
ReceivedPDRButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReceivedPDRButton.isEnabled()) {
throw new Exception("ReceivedPDRButton is not Enabled");
}
return ReceivedPDRButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReceivedPDRButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRReceiveProdPg.PAGE, "ReceivedPDRButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelReceivedItemButton(Properties properties){
CancelReceivedItemButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelReceivedItemButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancelReceivedItemButton).click(CancelReceivedItemButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelReceivedItemButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelReceivedItemButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelReceivedItemButton(String attributeName, String expectedValue){
if(CancelReceivedItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelReceivedItemButton(WebDriver driver, Properties properties){
if (getElement_CancelReceivedItemButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRReceiveProdPg.PAGE, "CancelReceivedItemButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CancelReceivedItemButton(driver, properties)==null) return null;
}
CancelReceivedItemButton.isDisplayed();
return CancelReceivedItemButton;
}

public WebElement verifyEnabled_CancelReceivedItemButton(Properties properties) throws Exception {
try{
CancelReceivedItemButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CancelReceivedItemButton.isEnabled()) {
throw new Exception("CancelReceivedItemButton is not Enabled");
}
return CancelReceivedItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelReceivedItemButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRReceiveProdPg.PAGE, "CancelReceivedItemButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_Item1WebElement(Properties properties){
Item1WebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_Item1WebElement(){
return Item1WebElement.getText();
}

public void assertText_Item1WebElement(String expectedValue){
Assert.assertEquals(expectedValue, Item1WebElement.getText());
}

public boolean verifyText_Item1WebElement(String expectedValue){
if(Item1WebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_Item1WebElement(String attributeName, String expectedValue){
if(Item1WebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Item1WebElement(WebDriver driver, Properties properties){
if (getElement_Item1WebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRReceiveProdPg.PAGE, "Item1WebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Item1WebElement(driver, properties)==null) return null;
}
Item1WebElement.isDisplayed();
return Item1WebElement;
}

public WebElement verifyEnabled_Item1WebElement(Properties properties) throws Exception {
try{
Item1WebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Item1WebElement.isEnabled()) {
throw new Exception("Item1WebElement is not Enabled");
}
return Item1WebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Item1WebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRReceiveProdPg.PAGE, "Item1WebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddReceivedItemButton(Properties properties){
AddReceivedItemButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddReceivedItemButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddReceivedItemButton).click(AddReceivedItemButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddReceivedItemButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddReceivedItemButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddReceivedItemButton(String attributeName, String expectedValue){
if(AddReceivedItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddReceivedItemButton(WebDriver driver, Properties properties){
if (getElement_AddReceivedItemButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRReceiveProdPg.PAGE, "AddReceivedItemButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddReceivedItemButton(driver, properties)==null) return null;
}
AddReceivedItemButton.isDisplayed();
return AddReceivedItemButton;
}

public WebElement verifyEnabled_AddReceivedItemButton(Properties properties) throws Exception {
try{
AddReceivedItemButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddReceivedItemButton.isEnabled()) {
throw new Exception("AddReceivedItemButton is not Enabled");
}
return AddReceivedItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddReceivedItemButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRReceiveProdPg.PAGE, "AddReceivedItemButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PrintLabelButton(Properties properties){
PrintLabelButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintLabelButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PrintLabelButton).click(PrintLabelButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintLabelButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintLabelButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintLabelButton(String attributeName, String expectedValue){
if(PrintLabelButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintLabelButton(WebDriver driver, Properties properties){
if (getElement_PrintLabelButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRReceiveProdPg.PAGE, "PrintLabelButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PrintLabelButton(driver, properties)==null) return null;
}
PrintLabelButton.isDisplayed();
return PrintLabelButton;
}

public WebElement verifyEnabled_PrintLabelButton(Properties properties) throws Exception {
try{
PrintLabelButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PrintLabelButton.isEnabled()) {
throw new Exception("PrintLabelButton is not Enabled");
}
return PrintLabelButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintLabelButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRReceiveProdPg.PAGE, "PrintLabelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ExpandRow1Button(Properties properties){
ExpandRow1Button.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExpandRow1Button_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ExpandRow1Button).click(ExpandRow1Button).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExpandRow1Button_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ExpandRow1Button);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ExpandRow1Button(String attributeName, String expectedValue){
if(ExpandRow1Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExpandRow1Button(WebDriver driver, Properties properties){
if (getElement_ExpandRow1Button(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRReceiveProdPg.PAGE, "ExpandRow1Button");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ExpandRow1Button(driver, properties)==null) return null;
}
ExpandRow1Button.isDisplayed();
return ExpandRow1Button;
}

public WebElement verifyEnabled_ExpandRow1Button(Properties properties) throws Exception {
try{
ExpandRow1Button.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ExpandRow1Button.isEnabled()) {
throw new Exception("ExpandRow1Button is not Enabled");
}
return ExpandRow1Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ExpandRow1Button(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRReceiveProdPg.PAGE, "ExpandRow1Button");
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
ObjectRepository.updateRepository(INV_PDRReceiveProdPg.PAGE, "SaveButton");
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
return waitForObject(driver, properties, INV_PDRReceiveProdPg.PAGE, "SaveButton");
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
ObjectRepository.updateRepository(INV_PDRReceiveProdPg.PAGE, "CancelButton");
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
return waitForObject(driver, properties, INV_PDRReceiveProdPg.PAGE, "CancelButton");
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
ObjectRepository.updateRepository(INV_PDRReceiveProdPg.PAGE, "PrintButton");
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
return waitForObject(driver, properties, INV_PDRReceiveProdPg.PAGE, "PrintButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_PDRReceiveProdPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRReceiveProdPg [PDRNumberLabel]";
if (verifyPresent_PDRNumberLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRReceiveProdPg [PDRStatusLabel]";
if (verifyPresent_PDRStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRReceiveProdPg [HPLabel]";
if (verifyPresent_HPLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRReceiveProdPg [ContactNameLabel]";
if (verifyPresent_ContactNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRReceiveProdPg [ContactPhoneLabel]";
if (verifyPresent_ContactPhoneLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRReceiveProdPg [ContractNbLabel]";
if (verifyPresent_ContractNbLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRReceiveProdPg [ReceivedPDRButton]";
if (verifyPresent_ReceivedPDRButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRReceiveProdPg [CancelReceivedItemButton]";
if (verifyPresent_CancelReceivedItemButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRReceiveProdPg [AddReceivedItemButton]";
if (verifyPresent_AddReceivedItemButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRReceiveProdPg [PrintLabelButton]";
if (verifyPresent_PrintLabelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRReceiveProdPg [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRReceiveProdPg [CancelButton]";
if (verifyPresent_CancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRReceiveProdPg [PrintButton]";
if (verifyPresent_PrintButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
