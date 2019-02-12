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

public class INV_OrderSetSearchPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_OrderSetSearchPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_OrderSetSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_OrderSetSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OSNameDropDown")
private WebElement OSNameDropDown;

@SearchWith (inPage = INV_OrderSetSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OSStatusDropDown")
private WebElement OSStatusDropDown;

@SearchWith (inPage = INV_OrderSetSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReplenishmentSrsDropDown")
private WebElement ReplenishmentSrsDropDown;

@SearchWith (inPage = INV_OrderSetSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPSearchLink")
private WebElement HPSearchLink;

@SearchWith (inPage = INV_OrderSetSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CISearchLink")
private WebElement CISearchLink;

@SearchWith (inPage = INV_OrderSetSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = INV_OrderSetSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UpdateOSButton")
private WebElement UpdateOSButton;

@SearchWith (inPage = INV_OrderSetSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeleteOSButton")
private WebElement DeleteOSButton;

@SearchWith (inPage = INV_OrderSetSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateOSButton")
private WebElement CreateOSButton;

@SearchWith (inPage = INV_OrderSetSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchResultRow1CheckBox")
private WebElement SearchResultRow1CheckBox;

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
ObjectRepository.updateRepository(INV_OrderSetSearchPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_OrderSetSearchPg.PAGE, "PageTitleLabel");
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

public boolean verifyAttribute_OSNameDropDown(String attributeName, String expectedValue){
if(OSNameDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OSNameDropDown(WebDriver driver, Properties properties){
if (getElement_OSNameDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_OrderSetSearchPg.PAGE, "OSNameDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OSNameDropDown(driver, properties)==null) return null;
}
OSNameDropDown.isDisplayed();
return OSNameDropDown;
}

public WebElement verifyEnabled_OSNameDropDown(Properties properties) throws Exception {
try{
OSNameDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OSNameDropDown.isEnabled()) {
throw new Exception("OSNameDropDown is not Enabled");
}
return OSNameDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OSNameDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_OrderSetSearchPg.PAGE, "OSNameDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_OSNameDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (OSNameDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_OSNameDropDown(String inputdata, Properties properties){
new Select (OSNameDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_OSNameDropDown(){
return new Select (OSNameDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_OSNameDropDown(){
return new Select (OSNameDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_OSStatusDropDown(String attributeName, String expectedValue){
if(OSStatusDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OSStatusDropDown(WebDriver driver, Properties properties){
if (getElement_OSStatusDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_OrderSetSearchPg.PAGE, "OSStatusDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OSStatusDropDown(driver, properties)==null) return null;
}
OSStatusDropDown.isDisplayed();
return OSStatusDropDown;
}

public WebElement verifyEnabled_OSStatusDropDown(Properties properties) throws Exception {
try{
OSStatusDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OSStatusDropDown.isEnabled()) {
throw new Exception("OSStatusDropDown is not Enabled");
}
return OSStatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OSStatusDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_OrderSetSearchPg.PAGE, "OSStatusDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_OSStatusDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (OSStatusDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_OSStatusDropDown(String inputdata, Properties properties){
new Select (OSStatusDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_OSStatusDropDown(){
return new Select (OSStatusDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_OSStatusDropDown(){
return new Select (OSStatusDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_ReplenishmentSrsDropDown(String attributeName, String expectedValue){
if(ReplenishmentSrsDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReplenishmentSrsDropDown(WebDriver driver, Properties properties){
if (getElement_ReplenishmentSrsDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_OrderSetSearchPg.PAGE, "ReplenishmentSrsDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReplenishmentSrsDropDown(driver, properties)==null) return null;
}
ReplenishmentSrsDropDown.isDisplayed();
return ReplenishmentSrsDropDown;
}

public WebElement verifyEnabled_ReplenishmentSrsDropDown(Properties properties) throws Exception {
try{
ReplenishmentSrsDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReplenishmentSrsDropDown.isEnabled()) {
throw new Exception("ReplenishmentSrsDropDown is not Enabled");
}
return ReplenishmentSrsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReplenishmentSrsDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_OrderSetSearchPg.PAGE, "ReplenishmentSrsDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReplenishmentSrsDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ReplenishmentSrsDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ReplenishmentSrsDropDown(String inputdata, Properties properties){
new Select (ReplenishmentSrsDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ReplenishmentSrsDropDown(){
return new Select (ReplenishmentSrsDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ReplenishmentSrsDropDown(){
return new Select (ReplenishmentSrsDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_HPSearchLink(Properties properties){
HPSearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPSearchLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HPSearchLink).click(HPSearchLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPSearchLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HPSearchLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HPSearchLink(){
return HPSearchLink.getText();
}

public void assertText_HPSearchLink(String expectedValue){
Assert.assertEquals(expectedValue, HPSearchLink.getText());
}

public boolean verifyText_HPSearchLink(String expectedValue){
if(HPSearchLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPSearchLink(String attributeName, String expectedValue){
if(HPSearchLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPSearchLink(WebDriver driver, Properties properties){
if (getElement_HPSearchLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_OrderSetSearchPg.PAGE, "HPSearchLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPSearchLink(driver, properties)==null) return null;
}
HPSearchLink.isDisplayed();
return HPSearchLink;
}

public WebElement verifyEnabled_HPSearchLink(Properties properties) throws Exception {
try{
HPSearchLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPSearchLink.isEnabled()) {
throw new Exception("HPSearchLink is not Enabled");
}
return HPSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPSearchLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_OrderSetSearchPg.PAGE, "HPSearchLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPSearchLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HPSearchLink).perform();
HPSearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CISearchLink(Properties properties){
CISearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CISearchLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CISearchLink).click(CISearchLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CISearchLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CISearchLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CISearchLink(){
return CISearchLink.getText();
}

public void assertText_CISearchLink(String expectedValue){
Assert.assertEquals(expectedValue, CISearchLink.getText());
}

public boolean verifyText_CISearchLink(String expectedValue){
if(CISearchLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CISearchLink(String attributeName, String expectedValue){
if(CISearchLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CISearchLink(WebDriver driver, Properties properties){
if (getElement_CISearchLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_OrderSetSearchPg.PAGE, "CISearchLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CISearchLink(driver, properties)==null) return null;
}
CISearchLink.isDisplayed();
return CISearchLink;
}

public WebElement verifyEnabled_CISearchLink(Properties properties) throws Exception {
try{
CISearchLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CISearchLink.isEnabled()) {
throw new Exception("CISearchLink is not Enabled");
}
return CISearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CISearchLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_OrderSetSearchPg.PAGE, "CISearchLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CISearchLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CISearchLink).perform();
CISearchLink.click();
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
ObjectRepository.updateRepository(INV_OrderSetSearchPg.PAGE, "SearchButton");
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
return waitForObject(driver, properties, INV_OrderSetSearchPg.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_UpdateOSButton(Properties properties){
UpdateOSButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateOSButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateOSButton).click(UpdateOSButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateOSButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateOSButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateOSButton(String attributeName, String expectedValue){
if(UpdateOSButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateOSButton(WebDriver driver, Properties properties){
if (getElement_UpdateOSButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_OrderSetSearchPg.PAGE, "UpdateOSButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UpdateOSButton(driver, properties)==null) return null;
}
UpdateOSButton.isDisplayed();
return UpdateOSButton;
}

public WebElement verifyEnabled_UpdateOSButton(Properties properties) throws Exception {
try{
UpdateOSButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UpdateOSButton.isEnabled()) {
throw new Exception("UpdateOSButton is not Enabled");
}
return UpdateOSButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UpdateOSButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_OrderSetSearchPg.PAGE, "UpdateOSButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DeleteOSButton(Properties properties){
DeleteOSButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeleteOSButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DeleteOSButton).click(DeleteOSButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeleteOSButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeleteOSButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeleteOSButton(String attributeName, String expectedValue){
if(DeleteOSButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeleteOSButton(WebDriver driver, Properties properties){
if (getElement_DeleteOSButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_OrderSetSearchPg.PAGE, "DeleteOSButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DeleteOSButton(driver, properties)==null) return null;
}
DeleteOSButton.isDisplayed();
return DeleteOSButton;
}

public WebElement verifyEnabled_DeleteOSButton(Properties properties) throws Exception {
try{
DeleteOSButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DeleteOSButton.isEnabled()) {
throw new Exception("DeleteOSButton is not Enabled");
}
return DeleteOSButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeleteOSButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_OrderSetSearchPg.PAGE, "DeleteOSButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateOSButton(Properties properties){
CreateOSButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateOSButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreateOSButton).click(CreateOSButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateOSButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateOSButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateOSButton(String attributeName, String expectedValue){
if(CreateOSButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateOSButton(WebDriver driver, Properties properties){
if (getElement_CreateOSButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_OrderSetSearchPg.PAGE, "CreateOSButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CreateOSButton(driver, properties)==null) return null;
}
CreateOSButton.isDisplayed();
return CreateOSButton;
}

public WebElement verifyEnabled_CreateOSButton(Properties properties) throws Exception {
try{
CreateOSButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CreateOSButton.isEnabled()) {
throw new Exception("CreateOSButton is not Enabled");
}
return CreateOSButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateOSButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_OrderSetSearchPg.PAGE, "CreateOSButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SearchResultRow1CheckBox(String attributeName, String expectedValue){
if(SearchResultRow1CheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchResultRow1CheckBox(WebDriver driver, Properties properties){
if (getElement_SearchResultRow1CheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_OrderSetSearchPg.PAGE, "SearchResultRow1CheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchResultRow1CheckBox(driver, properties)==null) return null;
}
SearchResultRow1CheckBox.isDisplayed();
return SearchResultRow1CheckBox;
}

public WebElement verifyEnabled_SearchResultRow1CheckBox(Properties properties) throws Exception {
try{
SearchResultRow1CheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchResultRow1CheckBox.isEnabled()) {
throw new Exception("SearchResultRow1CheckBox is not Enabled");
}
return SearchResultRow1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchResultRow1CheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_OrderSetSearchPg.PAGE, "SearchResultRow1CheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SearchResultRow1CheckBox(Properties properties){
if(!SearchResultRow1CheckBox.isSelected()){
SearchResultRow1CheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_SearchResultRow1CheckBox(Properties properties){
if(SearchResultRow1CheckBox.isSelected()){
SearchResultRow1CheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SearchResultRow1CheckBox(){
return SearchResultRow1CheckBox.isSelected();
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_OrderSetSearchPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetSearchPg [OSNameDropDown]";
if (verifyPresent_OSNameDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetSearchPg [OSStatusDropDown]";
if (verifyPresent_OSStatusDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetSearchPg [ReplenishmentSrsDropDown]";
if (verifyPresent_ReplenishmentSrsDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetSearchPg [HPSearchLink]";
if (verifyPresent_HPSearchLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetSearchPg [CISearchLink]";
if (verifyPresent_CISearchLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetSearchPg [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetSearchPg [UpdateOSButton]";
if (verifyPresent_UpdateOSButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetSearchPg [DeleteOSButton]";
if (verifyPresent_DeleteOSButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetSearchPg [CreateOSButton]";
if (verifyPresent_CreateOSButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
