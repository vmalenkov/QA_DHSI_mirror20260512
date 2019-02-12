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

public class INV_ProductLotSearchPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_ProductLotSearchPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_ProductLotSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_ProductLotSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CICodeSearchLink")
private WebElement CICodeSearchLink;

@SearchWith (inPage = INV_ProductLotSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CICodeLabel")
private WebElement CICodeLabel;

@SearchWith (inPage = INV_ProductLotSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LonNumberTextBox")
private WebElement LonNumberTextBox;

@SearchWith (inPage = INV_ProductLotSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = INV_ProductLotSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UpdateProductLotButton")
private WebElement UpdateProductLotButton;

@SearchWith (inPage = INV_ProductLotSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateCCSublotButton")
private WebElement CreateCCSublotButton;

@SearchWith (inPage = INV_ProductLotSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateNewRepackagedSublotButton")
private WebElement CreateNewRepackagedSublotButton;

@SearchWith (inPage = INV_ProductLotSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateNewLotButton")
private WebElement CreateNewLotButton;

@SearchWith (inPage = INV_ProductLotSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LotRow1CheckBox")
private WebElement LotRow1CheckBox;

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
ObjectRepository.updateRepository(INV_ProductLotSearchPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_ProductLotSearchPg.PAGE, "PageTitleLabel");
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

public void click_CICodeSearchLink(Properties properties){
CICodeSearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CICodeSearchLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeSearchLink).click(CICodeSearchLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CICodeSearchLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CICodeSearchLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CICodeSearchLink(){
return CICodeSearchLink.getText();
}

public void assertText_CICodeSearchLink(String expectedValue){
Assert.assertEquals(expectedValue, CICodeSearchLink.getText());
}

public boolean verifyText_CICodeSearchLink(String expectedValue){
if(CICodeSearchLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CICodeSearchLink(String attributeName, String expectedValue){
if(CICodeSearchLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CICodeSearchLink(WebDriver driver, Properties properties){
if (getElement_CICodeSearchLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProductLotSearchPg.PAGE, "CICodeSearchLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CICodeSearchLink(driver, properties)==null) return null;
}
CICodeSearchLink.isDisplayed();
return CICodeSearchLink;
}

public WebElement verifyEnabled_CICodeSearchLink(Properties properties) throws Exception {
try{
CICodeSearchLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CICodeSearchLink.isEnabled()) {
throw new Exception("CICodeSearchLink is not Enabled");
}
return CICodeSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CICodeSearchLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProductLotSearchPg.PAGE, "CICodeSearchLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CICodeSearchLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeSearchLink).perform();
CICodeSearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CICodeLabel(Properties properties){
CICodeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CICodeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeLabel).click(CICodeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CICodeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CICodeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CICodeLabel(){
return CICodeLabel.getText();
}

public void assertText_CICodeLabel(String expectedValue){
Assert.assertEquals(expectedValue, CICodeLabel.getText());
}

public boolean verifyText_CICodeLabel(String expectedValue){
if(CICodeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CICodeLabel(String attributeName, String expectedValue){
if(CICodeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CICodeLabel(WebDriver driver, Properties properties){
if (getElement_CICodeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProductLotSearchPg.PAGE, "CICodeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CICodeLabel(driver, properties)==null) return null;
}
CICodeLabel.isDisplayed();
return CICodeLabel;
}

public WebElement verifyEnabled_CICodeLabel(Properties properties) throws Exception {
try{
CICodeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CICodeLabel.isEnabled()) {
throw new Exception("CICodeLabel is not Enabled");
}
return CICodeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CICodeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProductLotSearchPg.PAGE, "CICodeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CICodeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeLabel).perform();
CICodeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_LonNumberTextBox(String expectedValue, long millis) throws Exception {
LonNumberTextBox.clear();
if(expectedValue.trim().length()>0){
LonNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_LonNumberTextBox(Properties properties){
LonNumberTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LonNumberTextBox(Properties properties){
LonNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LonNumberTextBox(){
return LonNumberTextBox.getAttribute("value");
}

public void assertText_LonNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, LonNumberTextBox.getText());
}

public boolean verifyText_LonNumberTextBox(String expectedValue){
if(LonNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LonNumberTextBox(String attributeName, String expectedValue){
if(LonNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LonNumberTextBox(WebDriver driver, Properties properties){
if (getElement_LonNumberTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProductLotSearchPg.PAGE, "LonNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LonNumberTextBox(driver, properties)==null) return null;
}
LonNumberTextBox.isDisplayed();
return LonNumberTextBox;
}

public WebElement verifyEnabled_LonNumberTextBox(Properties properties) throws Exception {
try{
LonNumberTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LonNumberTextBox.isEnabled()) {
throw new Exception("LonNumberTextBox is not Enabled");
}
return LonNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LonNumberTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProductLotSearchPg.PAGE, "LonNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LonNumberTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LonNumberTextBox).perform();
LonNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton(Properties properties){
SearchButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchButton).click(SearchButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchButton(String attributeName, String expectedValue){
if(SearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchButton(WebDriver driver, Properties properties){
if (getElement_SearchButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProductLotSearchPg.PAGE, "SearchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchButton(driver, properties)==null) return null;
}
SearchButton.isDisplayed();
return SearchButton;
}

public WebElement verifyEnabled_SearchButton(Properties properties) throws Exception {
try{
SearchButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchButton.isEnabled()) {
throw new Exception("SearchButton is not Enabled");
}
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProductLotSearchPg.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_UpdateProductLotButton(Properties properties){
UpdateProductLotButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateProductLotButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateProductLotButton).click(UpdateProductLotButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateProductLotButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateProductLotButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateProductLotButton(String attributeName, String expectedValue){
if(UpdateProductLotButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateProductLotButton(WebDriver driver, Properties properties){
if (getElement_UpdateProductLotButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProductLotSearchPg.PAGE, "UpdateProductLotButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UpdateProductLotButton(driver, properties)==null) return null;
}
UpdateProductLotButton.isDisplayed();
return UpdateProductLotButton;
}

public WebElement verifyEnabled_UpdateProductLotButton(Properties properties) throws Exception {
try{
UpdateProductLotButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UpdateProductLotButton.isEnabled()) {
throw new Exception("UpdateProductLotButton is not Enabled");
}
return UpdateProductLotButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UpdateProductLotButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProductLotSearchPg.PAGE, "UpdateProductLotButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateCCSublotButton(Properties properties){
CreateCCSublotButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateCCSublotButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreateCCSublotButton).click(CreateCCSublotButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateCCSublotButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateCCSublotButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateCCSublotButton(String attributeName, String expectedValue){
if(CreateCCSublotButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateCCSublotButton(WebDriver driver, Properties properties){
if (getElement_CreateCCSublotButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProductLotSearchPg.PAGE, "CreateCCSublotButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CreateCCSublotButton(driver, properties)==null) return null;
}
CreateCCSublotButton.isDisplayed();
return CreateCCSublotButton;
}

public WebElement verifyEnabled_CreateCCSublotButton(Properties properties) throws Exception {
try{
CreateCCSublotButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CreateCCSublotButton.isEnabled()) {
throw new Exception("CreateCCSublotButton is not Enabled");
}
return CreateCCSublotButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateCCSublotButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProductLotSearchPg.PAGE, "CreateCCSublotButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateNewRepackagedSublotButton(Properties properties){
CreateNewRepackagedSublotButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewRepackagedSublotButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreateNewRepackagedSublotButton).click(CreateNewRepackagedSublotButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewRepackagedSublotButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateNewRepackagedSublotButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateNewRepackagedSublotButton(String attributeName, String expectedValue){
if(CreateNewRepackagedSublotButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateNewRepackagedSublotButton(WebDriver driver, Properties properties){
if (getElement_CreateNewRepackagedSublotButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProductLotSearchPg.PAGE, "CreateNewRepackagedSublotButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CreateNewRepackagedSublotButton(driver, properties)==null) return null;
}
CreateNewRepackagedSublotButton.isDisplayed();
return CreateNewRepackagedSublotButton;
}

public WebElement verifyEnabled_CreateNewRepackagedSublotButton(Properties properties) throws Exception {
try{
CreateNewRepackagedSublotButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CreateNewRepackagedSublotButton.isEnabled()) {
throw new Exception("CreateNewRepackagedSublotButton is not Enabled");
}
return CreateNewRepackagedSublotButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateNewRepackagedSublotButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProductLotSearchPg.PAGE, "CreateNewRepackagedSublotButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateNewLotButton(Properties properties){
CreateNewLotButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewLotButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreateNewLotButton).click(CreateNewLotButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewLotButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateNewLotButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateNewLotButton(String attributeName, String expectedValue){
if(CreateNewLotButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateNewLotButton(WebDriver driver, Properties properties){
if (getElement_CreateNewLotButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProductLotSearchPg.PAGE, "CreateNewLotButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CreateNewLotButton(driver, properties)==null) return null;
}
CreateNewLotButton.isDisplayed();
return CreateNewLotButton;
}

public WebElement verifyEnabled_CreateNewLotButton(Properties properties) throws Exception {
try{
CreateNewLotButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CreateNewLotButton.isEnabled()) {
throw new Exception("CreateNewLotButton is not Enabled");
}
return CreateNewLotButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateNewLotButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProductLotSearchPg.PAGE, "CreateNewLotButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_LotRow1CheckBox(String attributeName, String expectedValue){
if(LotRow1CheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotRow1CheckBox(WebDriver driver, Properties properties){
if (getElement_LotRow1CheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProductLotSearchPg.PAGE, "LotRow1CheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LotRow1CheckBox(driver, properties)==null) return null;
}
LotRow1CheckBox.isDisplayed();
return LotRow1CheckBox;
}

public WebElement verifyEnabled_LotRow1CheckBox(Properties properties) throws Exception {
try{
LotRow1CheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LotRow1CheckBox.isEnabled()) {
throw new Exception("LotRow1CheckBox is not Enabled");
}
return LotRow1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LotRow1CheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProductLotSearchPg.PAGE, "LotRow1CheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_LotRow1CheckBox(Properties properties){
if(!LotRow1CheckBox.isSelected()){
LotRow1CheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_LotRow1CheckBox(Properties properties){
if(LotRow1CheckBox.isSelected()){
LotRow1CheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_LotRow1CheckBox(){
return LotRow1CheckBox.isSelected();
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_ProductLotSearchPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProductLotSearchPg [CICodeSearchLink]";
if (verifyPresent_CICodeSearchLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProductLotSearchPg [CICodeLabel]";
if (verifyPresent_CICodeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProductLotSearchPg [LonNumberTextBox]";
if (verifyPresent_LonNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProductLotSearchPg [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProductLotSearchPg [UpdateProductLotButton]";
if (verifyPresent_UpdateProductLotButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProductLotSearchPg [CreateCCSublotButton]";
if (verifyPresent_CreateCCSublotButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProductLotSearchPg [CreateNewRepackagedSublotButton]";
if (verifyPresent_CreateNewRepackagedSublotButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProductLotSearchPg [CreateNewLotButton]";
if (verifyPresent_CreateNewLotButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
