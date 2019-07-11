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

public class INV_AddCISearchPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_AddCISearchPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_AddCISearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_AddCISearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CICodeTextBox")
private WebElement CICodeTextBox;

@SearchWith (inPage = INV_AddCISearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductAlternateIdTextBox")
private WebElement ProductAlternateIdTextBox;

@SearchWith (inPage = INV_AddCISearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = INV_AddCISearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstRowSelectCheckBox")
private WebElement FirstRowSelectCheckBox;

@SearchWith (inPage = INV_AddCISearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectAllButton")
private WebElement SelectAllButton;

@SearchWith (inPage = INV_AddCISearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddCIButton")
private WebElement AddCIButton;

@SearchWith (inPage = INV_AddCISearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchResultsTableBodyWebElement")
private WebElement SearchResultsTableBodyWebElement;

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
ObjectRepository.updateRepository(INV_AddCISearchPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_AddCISearchPg.PAGE, "PageTitleLabel");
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

public void fill_CICodeTextBox(String expectedValue, long millis) throws Exception {
CICodeTextBox.clear();
if(expectedValue.trim().length()>0){
CICodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CICodeTextBox(Properties properties){
CICodeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CICodeTextBox(Properties properties){
CICodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CICodeTextBox(){
return CICodeTextBox.getAttribute("value");
}

public void assertText_CICodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CICodeTextBox.getText());
}

public boolean verifyText_CICodeTextBox(String expectedValue){
if(CICodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CICodeTextBox(String attributeName, String expectedValue){
if(CICodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CICodeTextBox(WebDriver driver, Properties properties){
if (getElement_CICodeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_AddCISearchPg.PAGE, "CICodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CICodeTextBox(driver, properties)==null) return null;
}
CICodeTextBox.isDisplayed();
return CICodeTextBox;
}

public WebElement verifyEnabled_CICodeTextBox(Properties properties) throws Exception {
try{
CICodeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CICodeTextBox.isEnabled()) {
throw new Exception("CICodeTextBox is not Enabled");
}
return CICodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CICodeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_AddCISearchPg.PAGE, "CICodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CICodeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeTextBox).perform();
CICodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ProductAlternateIdTextBox(String expectedValue, long millis) throws Exception {
ProductAlternateIdTextBox.clear();
if(expectedValue.trim().length()>0){
ProductAlternateIdTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProductAlternateIdTextBox(Properties properties){
ProductAlternateIdTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductAlternateIdTextBox(Properties properties){
ProductAlternateIdTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProductAlternateIdTextBox(){
return ProductAlternateIdTextBox.getAttribute("value");
}

public void assertText_ProductAlternateIdTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProductAlternateIdTextBox.getText());
}

public boolean verifyText_ProductAlternateIdTextBox(String expectedValue){
if(ProductAlternateIdTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProductAlternateIdTextBox(String attributeName, String expectedValue){
if(ProductAlternateIdTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductAlternateIdTextBox(WebDriver driver, Properties properties){
if (getElement_ProductAlternateIdTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_AddCISearchPg.PAGE, "ProductAlternateIdTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductAlternateIdTextBox(driver, properties)==null) return null;
}
ProductAlternateIdTextBox.isDisplayed();
return ProductAlternateIdTextBox;
}

public WebElement verifyEnabled_ProductAlternateIdTextBox(Properties properties) throws Exception {
try{
ProductAlternateIdTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductAlternateIdTextBox.isEnabled()) {
throw new Exception("ProductAlternateIdTextBox is not Enabled");
}
return ProductAlternateIdTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductAlternateIdTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_AddCISearchPg.PAGE, "ProductAlternateIdTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProductAlternateIdTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductAlternateIdTextBox).perform();
ProductAlternateIdTextBox.click();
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
ObjectRepository.updateRepository(INV_AddCISearchPg.PAGE, "SearchButton");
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
return waitForObject(driver, properties, INV_AddCISearchPg.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_FirstRowSelectCheckBox(String attributeName, String expectedValue){
if(FirstRowSelectCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstRowSelectCheckBox(WebDriver driver, Properties properties){
if (getElement_FirstRowSelectCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_AddCISearchPg.PAGE, "FirstRowSelectCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FirstRowSelectCheckBox(driver, properties)==null) return null;
}
FirstRowSelectCheckBox.isDisplayed();
return FirstRowSelectCheckBox;
}

public WebElement verifyEnabled_FirstRowSelectCheckBox(Properties properties) throws Exception {
try{
FirstRowSelectCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FirstRowSelectCheckBox.isEnabled()) {
throw new Exception("FirstRowSelectCheckBox is not Enabled");
}
return FirstRowSelectCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstRowSelectCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_AddCISearchPg.PAGE, "FirstRowSelectCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_FirstRowSelectCheckBox(Properties properties){
if(!FirstRowSelectCheckBox.isSelected()){
FirstRowSelectCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_FirstRowSelectCheckBox(Properties properties){
if(FirstRowSelectCheckBox.isSelected()){
FirstRowSelectCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_FirstRowSelectCheckBox(){
return FirstRowSelectCheckBox.isSelected();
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
ObjectRepository.updateRepository(INV_AddCISearchPg.PAGE, "SelectAllButton");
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
return waitForObject(driver, properties, INV_AddCISearchPg.PAGE, "SelectAllButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddCIButton(Properties properties){
AddCIButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddCIButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddCIButton).click(AddCIButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddCIButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddCIButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddCIButton(String attributeName, String expectedValue){
if(AddCIButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddCIButton(WebDriver driver, Properties properties){
if (getElement_AddCIButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_AddCISearchPg.PAGE, "AddCIButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddCIButton(driver, properties)==null) return null;
}
AddCIButton.isDisplayed();
return AddCIButton;
}

public WebElement verifyEnabled_AddCIButton(Properties properties) throws Exception {
try{
AddCIButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddCIButton.isEnabled()) {
throw new Exception("AddCIButton is not Enabled");
}
return AddCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddCIButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_AddCISearchPg.PAGE, "AddCIButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SearchResultsTableBodyWebElement(Properties properties){
SearchResultsTableBodyWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchResultsTableBodyWebElement(){
return SearchResultsTableBodyWebElement.getText();
}

public void assertText_SearchResultsTableBodyWebElement(String expectedValue){
Assert.assertEquals(expectedValue, SearchResultsTableBodyWebElement.getText());
}

public boolean verifyText_SearchResultsTableBodyWebElement(String expectedValue){
if(SearchResultsTableBodyWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchResultsTableBodyWebElement(String attributeName, String expectedValue){
if(SearchResultsTableBodyWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchResultsTableBodyWebElement(WebDriver driver, Properties properties){
if (getElement_SearchResultsTableBodyWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_AddCISearchPg.PAGE, "SearchResultsTableBodyWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchResultsTableBodyWebElement(driver, properties)==null) return null;
}
SearchResultsTableBodyWebElement.isDisplayed();
return SearchResultsTableBodyWebElement;
}

public WebElement verifyEnabled_SearchResultsTableBodyWebElement(Properties properties) throws Exception {
try{
SearchResultsTableBodyWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchResultsTableBodyWebElement.isEnabled()) {
throw new Exception("SearchResultsTableBodyWebElement is not Enabled");
}
return SearchResultsTableBodyWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchResultsTableBodyWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_AddCISearchPg.PAGE, "SearchResultsTableBodyWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_AddCISearchPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AddCISearchPg [CICodeTextBox]";
if (verifyPresent_CICodeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AddCISearchPg [ProductAlternateIdTextBox]";
if (verifyPresent_ProductAlternateIdTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AddCISearchPg [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AddCISearchPg [FirstRowSelectCheckBox]";
if (verifyPresent_FirstRowSelectCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AddCISearchPg [SelectAllButton]";
if (verifyPresent_SelectAllButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AddCISearchPg [AddCIButton]";
if (verifyPresent_AddCIButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AddCISearchPg [SearchResultsTableBodyWebElement]";
if (verifyPresent_SearchResultsTableBodyWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
