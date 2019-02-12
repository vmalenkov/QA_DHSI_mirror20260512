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

public class INV_HPLSearchPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_HPLSearchPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_HPLSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_HPLSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPTextBox")
private WebElement HPTextBox;

@SearchWith (inPage = INV_HPLSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPSearchLink")
private WebElement HPSearchLink;

@SearchWith (inPage = INV_HPLSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OverrideHPSecurityCheckBox")
private WebElement OverrideHPSecurityCheckBox;

@SearchWith (inPage = INV_HPLSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = INV_HPLSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UpdateHPLButton")
private WebElement UpdateHPLButton;

@SearchWith (inPage = INV_HPLSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateNewHPLButton")
private WebElement CreateNewHPLButton;

@SearchWith (inPage = INV_HPLSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPLRow1CheckBox")
private WebElement HPLRow1CheckBox;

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
ObjectRepository.updateRepository(INV_HPLSearchPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_HPLSearchPg.PAGE, "PageTitleLabel");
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

public void fill_HPTextBox(String expectedValue, long millis) throws Exception {
HPTextBox.clear();
if(expectedValue.trim().length()>0){
HPTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HPTextBox(Properties properties){
HPTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPTextBox(Properties properties){
HPTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HPTextBox(){
return HPTextBox.getAttribute("value");
}

public void assertText_HPTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HPTextBox.getText());
}

public boolean verifyText_HPTextBox(String expectedValue){
if(HPTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPTextBox(String attributeName, String expectedValue){
if(HPTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPTextBox(WebDriver driver, Properties properties){
if (getElement_HPTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPLSearchPg.PAGE, "HPTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPTextBox(driver, properties)==null) return null;
}
HPTextBox.isDisplayed();
return HPTextBox;
}

public WebElement verifyEnabled_HPTextBox(Properties properties) throws Exception {
try{
HPTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPTextBox.isEnabled()) {
throw new Exception("HPTextBox is not Enabled");
}
return HPTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPLSearchPg.PAGE, "HPTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HPTextBox).perform();
HPTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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
ObjectRepository.updateRepository(INV_HPLSearchPg.PAGE, "HPSearchLink");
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
return waitForObject(driver, properties, INV_HPLSearchPg.PAGE, "HPSearchLink");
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

public boolean verifyAttribute_OverrideHPSecurityCheckBox(String attributeName, String expectedValue){
if(OverrideHPSecurityCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OverrideHPSecurityCheckBox(WebDriver driver, Properties properties){
if (getElement_OverrideHPSecurityCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPLSearchPg.PAGE, "OverrideHPSecurityCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OverrideHPSecurityCheckBox(driver, properties)==null) return null;
}
OverrideHPSecurityCheckBox.isDisplayed();
return OverrideHPSecurityCheckBox;
}

public WebElement verifyEnabled_OverrideHPSecurityCheckBox(Properties properties) throws Exception {
try{
OverrideHPSecurityCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OverrideHPSecurityCheckBox.isEnabled()) {
throw new Exception("OverrideHPSecurityCheckBox is not Enabled");
}
return OverrideHPSecurityCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OverrideHPSecurityCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPLSearchPg.PAGE, "OverrideHPSecurityCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_OverrideHPSecurityCheckBox(Properties properties){
if(!OverrideHPSecurityCheckBox.isSelected()){
OverrideHPSecurityCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_OverrideHPSecurityCheckBox(Properties properties){
if(OverrideHPSecurityCheckBox.isSelected()){
OverrideHPSecurityCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_OverrideHPSecurityCheckBox(){
return OverrideHPSecurityCheckBox.isSelected();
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
ObjectRepository.updateRepository(INV_HPLSearchPg.PAGE, "SearchButton");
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
return waitForObject(driver, properties, INV_HPLSearchPg.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_UpdateHPLButton(Properties properties){
UpdateHPLButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateHPLButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateHPLButton).click(UpdateHPLButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateHPLButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateHPLButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateHPLButton(String attributeName, String expectedValue){
if(UpdateHPLButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateHPLButton(WebDriver driver, Properties properties){
if (getElement_UpdateHPLButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPLSearchPg.PAGE, "UpdateHPLButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UpdateHPLButton(driver, properties)==null) return null;
}
UpdateHPLButton.isDisplayed();
return UpdateHPLButton;
}

public WebElement verifyEnabled_UpdateHPLButton(Properties properties) throws Exception {
try{
UpdateHPLButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UpdateHPLButton.isEnabled()) {
throw new Exception("UpdateHPLButton is not Enabled");
}
return UpdateHPLButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UpdateHPLButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPLSearchPg.PAGE, "UpdateHPLButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateNewHPLButton(Properties properties){
CreateNewHPLButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewHPLButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreateNewHPLButton).click(CreateNewHPLButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewHPLButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateNewHPLButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateNewHPLButton(String attributeName, String expectedValue){
if(CreateNewHPLButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateNewHPLButton(WebDriver driver, Properties properties){
if (getElement_CreateNewHPLButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPLSearchPg.PAGE, "CreateNewHPLButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CreateNewHPLButton(driver, properties)==null) return null;
}
CreateNewHPLButton.isDisplayed();
return CreateNewHPLButton;
}

public WebElement verifyEnabled_CreateNewHPLButton(Properties properties) throws Exception {
try{
CreateNewHPLButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CreateNewHPLButton.isEnabled()) {
throw new Exception("CreateNewHPLButton is not Enabled");
}
return CreateNewHPLButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateNewHPLButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPLSearchPg.PAGE, "CreateNewHPLButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_HPLRow1CheckBox(String attributeName, String expectedValue){
if(HPLRow1CheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPLRow1CheckBox(WebDriver driver, Properties properties){
if (getElement_HPLRow1CheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPLSearchPg.PAGE, "HPLRow1CheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPLRow1CheckBox(driver, properties)==null) return null;
}
HPLRow1CheckBox.isDisplayed();
return HPLRow1CheckBox;
}

public WebElement verifyEnabled_HPLRow1CheckBox(Properties properties) throws Exception {
try{
HPLRow1CheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPLRow1CheckBox.isEnabled()) {
throw new Exception("HPLRow1CheckBox is not Enabled");
}
return HPLRow1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPLRow1CheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPLSearchPg.PAGE, "HPLRow1CheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPLRow1CheckBox(Properties properties){
if(!HPLRow1CheckBox.isSelected()){
HPLRow1CheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_HPLRow1CheckBox(Properties properties){
if(HPLRow1CheckBox.isSelected()){
HPLRow1CheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_HPLRow1CheckBox(){
return HPLRow1CheckBox.isSelected();
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_HPLSearchPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPLSearchPg [HPTextBox]";
if (verifyPresent_HPTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPLSearchPg [HPSearchLink]";
if (verifyPresent_HPSearchLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPLSearchPg [OverrideHPSecurityCheckBox]";
if (verifyPresent_OverrideHPSecurityCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPLSearchPg [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPLSearchPg [UpdateHPLButton]";
if (verifyPresent_UpdateHPLButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPLSearchPg [CreateNewHPLButton]";
if (verifyPresent_CreateNewHPLButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
