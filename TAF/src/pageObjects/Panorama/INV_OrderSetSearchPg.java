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

public boolean verifyAttribute_OSNameDropDown(String attributeName, String expectedValue){
if(OSNameDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OSNameDropDown(){
if (getElement_OSNameDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "OSNameDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_OSNameDropDown()==null) return null;
}
OSNameDropDown.isDisplayed();
return OSNameDropDown;
}

public WebElement verifyEnabled_OSNameDropDown() throws Exception {
try{
OSNameDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!OSNameDropDown.isEnabled()) {
throw new Exception("OSNameDropDown is not Enabled");
}
return OSNameDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OSNameDropDown(){
try{
return waitForObject(this.PAGE, "OSNameDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_OSNameDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (OSNameDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_OSNameDropDown(String inputdata){
new Select (OSNameDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_OSStatusDropDown(){
if (getElement_OSStatusDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "OSStatusDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_OSStatusDropDown()==null) return null;
}
OSStatusDropDown.isDisplayed();
return OSStatusDropDown;
}

public WebElement verifyEnabled_OSStatusDropDown() throws Exception {
try{
OSStatusDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!OSStatusDropDown.isEnabled()) {
throw new Exception("OSStatusDropDown is not Enabled");
}
return OSStatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OSStatusDropDown(){
try{
return waitForObject(this.PAGE, "OSStatusDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_OSStatusDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (OSStatusDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_OSStatusDropDown(String inputdata){
new Select (OSStatusDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ReplenishmentSrsDropDown(){
if (getElement_ReplenishmentSrsDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReplenishmentSrsDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReplenishmentSrsDropDown()==null) return null;
}
ReplenishmentSrsDropDown.isDisplayed();
return ReplenishmentSrsDropDown;
}

public WebElement verifyEnabled_ReplenishmentSrsDropDown() throws Exception {
try{
ReplenishmentSrsDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReplenishmentSrsDropDown.isEnabled()) {
throw new Exception("ReplenishmentSrsDropDown is not Enabled");
}
return ReplenishmentSrsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReplenishmentSrsDropDown(){
try{
return waitForObject(this.PAGE, "ReplenishmentSrsDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReplenishmentSrsDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ReplenishmentSrsDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ReplenishmentSrsDropDown(String inputdata){
new Select (ReplenishmentSrsDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ReplenishmentSrsDropDown(){
return new Select (ReplenishmentSrsDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ReplenishmentSrsDropDown(){
return new Select (ReplenishmentSrsDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_HPSearchLink(){
HPSearchLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPSearchLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPSearchLink).click(HPSearchLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPSearchLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HPSearchLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_HPSearchLink(){
if (getElement_HPSearchLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HPSearchLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HPSearchLink()==null) return null;
}
HPSearchLink.isDisplayed();
return HPSearchLink;
}

public WebElement verifyEnabled_HPSearchLink() throws Exception {
try{
HPSearchLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HPSearchLink.isEnabled()) {
throw new Exception("HPSearchLink is not Enabled");
}
return HPSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPSearchLink(){
try{
return waitForObject(this.PAGE, "HPSearchLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPSearchLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPSearchLink).perform();
HPSearchLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CISearchLink(){
CISearchLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CISearchLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CISearchLink).click(CISearchLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CISearchLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CISearchLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_CISearchLink(){
if (getElement_CISearchLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CISearchLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CISearchLink()==null) return null;
}
CISearchLink.isDisplayed();
return CISearchLink;
}

public WebElement verifyEnabled_CISearchLink() throws Exception {
try{
CISearchLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CISearchLink.isEnabled()) {
throw new Exception("CISearchLink is not Enabled");
}
return CISearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CISearchLink(){
try{
return waitForObject(this.PAGE, "CISearchLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CISearchLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CISearchLink).perform();
CISearchLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton(){
SearchButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchButton).click(SearchButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchButton(String attributeName, String expectedValue){
if(SearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchButton(){
if (getElement_SearchButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SearchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SearchButton()==null) return null;
}
SearchButton.isDisplayed();
return SearchButton;
}

public WebElement verifyEnabled_SearchButton() throws Exception {
try{
SearchButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SearchButton.isEnabled()) {
throw new Exception("SearchButton is not Enabled");
}
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchButton(){
try{
return waitForObject(this.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_UpdateOSButton(){
UpdateOSButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateOSButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateOSButton).click(UpdateOSButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateOSButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateOSButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateOSButton(String attributeName, String expectedValue){
if(UpdateOSButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateOSButton(){
if (getElement_UpdateOSButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "UpdateOSButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_UpdateOSButton()==null) return null;
}
UpdateOSButton.isDisplayed();
return UpdateOSButton;
}

public WebElement verifyEnabled_UpdateOSButton() throws Exception {
try{
UpdateOSButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!UpdateOSButton.isEnabled()) {
throw new Exception("UpdateOSButton is not Enabled");
}
return UpdateOSButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UpdateOSButton(){
try{
return waitForObject(this.PAGE, "UpdateOSButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DeleteOSButton(){
DeleteOSButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeleteOSButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DeleteOSButton).click(DeleteOSButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeleteOSButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeleteOSButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeleteOSButton(String attributeName, String expectedValue){
if(DeleteOSButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeleteOSButton(){
if (getElement_DeleteOSButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "DeleteOSButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_DeleteOSButton()==null) return null;
}
DeleteOSButton.isDisplayed();
return DeleteOSButton;
}

public WebElement verifyEnabled_DeleteOSButton() throws Exception {
try{
DeleteOSButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!DeleteOSButton.isEnabled()) {
throw new Exception("DeleteOSButton is not Enabled");
}
return DeleteOSButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeleteOSButton(){
try{
return waitForObject(this.PAGE, "DeleteOSButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateOSButton(){
CreateOSButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateOSButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CreateOSButton).click(CreateOSButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateOSButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateOSButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateOSButton(String attributeName, String expectedValue){
if(CreateOSButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateOSButton(){
if (getElement_CreateOSButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CreateOSButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CreateOSButton()==null) return null;
}
CreateOSButton.isDisplayed();
return CreateOSButton;
}

public WebElement verifyEnabled_CreateOSButton() throws Exception {
try{
CreateOSButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CreateOSButton.isEnabled()) {
throw new Exception("CreateOSButton is not Enabled");
}
return CreateOSButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateOSButton(){
try{
return waitForObject(this.PAGE, "CreateOSButton");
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

public WebElement verifyPresent_SearchResultRow1CheckBox(){
if (getElement_SearchResultRow1CheckBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SearchResultRow1CheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SearchResultRow1CheckBox()==null) return null;
}
SearchResultRow1CheckBox.isDisplayed();
return SearchResultRow1CheckBox;
}

public WebElement verifyEnabled_SearchResultRow1CheckBox() throws Exception {
try{
SearchResultRow1CheckBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SearchResultRow1CheckBox.isEnabled()) {
throw new Exception("SearchResultRow1CheckBox is not Enabled");
}
return SearchResultRow1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchResultRow1CheckBox(){
try{
return waitForObject(this.PAGE, "SearchResultRow1CheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SearchResultRow1CheckBox(){
if(!SearchResultRow1CheckBox.isSelected()){
SearchResultRow1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_SearchResultRow1CheckBox(){
if(SearchResultRow1CheckBox.isSelected()){
SearchResultRow1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SearchResultRow1CheckBox(){
return SearchResultRow1CheckBox.isSelected();
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "INV_OrderSetSearchPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetSearchPg [OSNameDropDown]";
if (verifyPresent_OSNameDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetSearchPg [OSStatusDropDown]";
if (verifyPresent_OSStatusDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetSearchPg [ReplenishmentSrsDropDown]";
if (verifyPresent_ReplenishmentSrsDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetSearchPg [HPSearchLink]";
if (verifyPresent_HPSearchLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetSearchPg [CISearchLink]";
if (verifyPresent_CISearchLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetSearchPg [SearchButton]";
if (verifyPresent_SearchButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetSearchPg [UpdateOSButton]";
if (verifyPresent_UpdateOSButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetSearchPg [DeleteOSButton]";
if (verifyPresent_DeleteOSButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetSearchPg [CreateOSButton]";
if (verifyPresent_CreateOSButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
