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

public class INV_SPRSearchPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_SPRSearchPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_SPRSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_SPRSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SPRStatusDropDown")
private WebElement SPRStatusDropDown;

@SearchWith (inPage = INV_SPRSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SPRNumberTextBox")
private WebElement SPRNumberTextBox;

@SearchWith (inPage = INV_SPRSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProdAltIDTextBox")
private WebElement ProdAltIDTextBox;

@SearchWith (inPage = INV_SPRSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = INV_SPRSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UpdateButton")
private WebElement UpdateButton;

@SearchWith (inPage = INV_SPRSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateNewSPRButton")
private WebElement CreateNewSPRButton;

@SearchWith (inPage = INV_SPRSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchResultRow1CheckBox")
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
ObjectRepository.updateRepository(INV_SPRSearchPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_SPRSearchPg.PAGE, "PageTitleLabel");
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

public boolean verifyAttribute_SPRStatusDropDown(String attributeName, String expectedValue){
if(SPRStatusDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SPRStatusDropDown(WebDriver driver, Properties properties){
if (getElement_SPRStatusDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SPRSearchPg.PAGE, "SPRStatusDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SPRStatusDropDown(driver, properties)==null) return null;
}
SPRStatusDropDown.isDisplayed();
return SPRStatusDropDown;
}

public WebElement verifyEnabled_SPRStatusDropDown(Properties properties) throws Exception {
try{
SPRStatusDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SPRStatusDropDown.isEnabled()) {
throw new Exception("SPRStatusDropDown is not Enabled");
}
return SPRStatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SPRStatusDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SPRSearchPg.PAGE, "SPRStatusDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SPRStatusDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (SPRStatusDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_SPRStatusDropDown(String inputdata, Properties properties){
new Select (SPRStatusDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_SPRStatusDropDown(){
return new Select (SPRStatusDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_SPRStatusDropDown(){
return new Select (SPRStatusDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_SPRNumberTextBox(String expectedValue, long millis) throws Exception {
SPRNumberTextBox.clear();
if(expectedValue.trim().length()>0){
SPRNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SPRNumberTextBox(Properties properties){
SPRNumberTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SPRNumberTextBox(Properties properties){
SPRNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SPRNumberTextBox(){
return SPRNumberTextBox.getAttribute("value");
}

public void assertText_SPRNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SPRNumberTextBox.getText());
}

public boolean verifyText_SPRNumberTextBox(String expectedValue){
if(SPRNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SPRNumberTextBox(String attributeName, String expectedValue){
if(SPRNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SPRNumberTextBox(WebDriver driver, Properties properties){
if (getElement_SPRNumberTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SPRSearchPg.PAGE, "SPRNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SPRNumberTextBox(driver, properties)==null) return null;
}
SPRNumberTextBox.isDisplayed();
return SPRNumberTextBox;
}

public WebElement verifyEnabled_SPRNumberTextBox(Properties properties) throws Exception {
try{
SPRNumberTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SPRNumberTextBox.isEnabled()) {
throw new Exception("SPRNumberTextBox is not Enabled");
}
return SPRNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SPRNumberTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SPRSearchPg.PAGE, "SPRNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SPRNumberTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SPRNumberTextBox).perform();
SPRNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ProdAltIDTextBox(String expectedValue, long millis) throws Exception {
ProdAltIDTextBox.clear();
if(expectedValue.trim().length()>0){
ProdAltIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProdAltIDTextBox(Properties properties){
ProdAltIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProdAltIDTextBox(Properties properties){
ProdAltIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProdAltIDTextBox(){
return ProdAltIDTextBox.getAttribute("value");
}

public void assertText_ProdAltIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProdAltIDTextBox.getText());
}

public boolean verifyText_ProdAltIDTextBox(String expectedValue){
if(ProdAltIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProdAltIDTextBox(String attributeName, String expectedValue){
if(ProdAltIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProdAltIDTextBox(WebDriver driver, Properties properties){
if (getElement_ProdAltIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SPRSearchPg.PAGE, "ProdAltIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProdAltIDTextBox(driver, properties)==null) return null;
}
ProdAltIDTextBox.isDisplayed();
return ProdAltIDTextBox;
}

public WebElement verifyEnabled_ProdAltIDTextBox(Properties properties) throws Exception {
try{
ProdAltIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProdAltIDTextBox.isEnabled()) {
throw new Exception("ProdAltIDTextBox is not Enabled");
}
return ProdAltIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProdAltIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SPRSearchPg.PAGE, "ProdAltIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProdAltIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProdAltIDTextBox).perform();
ProdAltIDTextBox.click();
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
ObjectRepository.updateRepository(INV_SPRSearchPg.PAGE, "SearchButton");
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
return waitForObject(driver, properties, INV_SPRSearchPg.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_UpdateButton(Properties properties){
UpdateButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateButton).click(UpdateButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateButton(String attributeName, String expectedValue){
if(UpdateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateButton(WebDriver driver, Properties properties){
if (getElement_UpdateButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SPRSearchPg.PAGE, "UpdateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UpdateButton(driver, properties)==null) return null;
}
UpdateButton.isDisplayed();
return UpdateButton;
}

public WebElement verifyEnabled_UpdateButton(Properties properties) throws Exception {
try{
UpdateButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UpdateButton.isEnabled()) {
throw new Exception("UpdateButton is not Enabled");
}
return UpdateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UpdateButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SPRSearchPg.PAGE, "UpdateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateNewSPRButton(Properties properties){
CreateNewSPRButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewSPRButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreateNewSPRButton).click(CreateNewSPRButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewSPRButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateNewSPRButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateNewSPRButton(String attributeName, String expectedValue){
if(CreateNewSPRButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateNewSPRButton(WebDriver driver, Properties properties){
if (getElement_CreateNewSPRButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SPRSearchPg.PAGE, "CreateNewSPRButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CreateNewSPRButton(driver, properties)==null) return null;
}
CreateNewSPRButton.isDisplayed();
return CreateNewSPRButton;
}

public WebElement verifyEnabled_CreateNewSPRButton(Properties properties) throws Exception {
try{
CreateNewSPRButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CreateNewSPRButton.isEnabled()) {
throw new Exception("CreateNewSPRButton is not Enabled");
}
return CreateNewSPRButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateNewSPRButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SPRSearchPg.PAGE, "CreateNewSPRButton");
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
ObjectRepository.updateRepository(INV_SPRSearchPg.PAGE, "SearchResultRow1CheckBox");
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
return waitForObject(driver, properties, INV_SPRSearchPg.PAGE, "SearchResultRow1CheckBox");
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
action = "INV_SPRSearchPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SPRSearchPg [SPRStatusDropDown]";
if (verifyPresent_SPRStatusDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SPRSearchPg [SPRNumberTextBox]";
if (verifyPresent_SPRNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SPRSearchPg [ProdAltIDTextBox]";
if (verifyPresent_ProdAltIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SPRSearchPg [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SPRSearchPg [UpdateButton]";
if (verifyPresent_UpdateButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SPRSearchPg [CreateNewSPRButton]";
if (verifyPresent_CreateNewSPRButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
