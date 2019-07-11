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

public class INVSrchPrcManfRecallPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INVSrchPrcManfRecallPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INVSrchPrcManfRecallPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INVSrchPrcManfRecallPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CINameTextBox")
private WebElement CINameTextBox;

@SearchWith (inPage = INVSrchPrcManfRecallPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductAlternateIDTextBox")
private WebElement ProductAlternateIDTextBox;

@SearchWith (inPage = INVSrchPrcManfRecallPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ManufacturerCodeTextBox")
private WebElement ManufacturerCodeTextBox;

@SearchWith (inPage = INVSrchPrcManfRecallPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductTradeNameTextBox")
private WebElement ProductTradeNameTextBox;

@SearchWith (inPage = INVSrchPrcManfRecallPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LotNumberTextBox")
private WebElement LotNumberTextBox;

@SearchWith (inPage = INVSrchPrcManfRecallPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchResultRow1RadioButton")
private WebElement SearchResultRow1RadioButton;

@SearchWith (inPage = INVSrchPrcManfRecallPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = INVSrchPrcManfRecallPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ViewRecallButton")
private WebElement ViewRecallButton;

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
ObjectRepository.updateRepository(INVSrchPrcManfRecallPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INVSrchPrcManfRecallPg.PAGE, "PageTitleLabel");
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

public void fill_CINameTextBox(String expectedValue, long millis) throws Exception {
CINameTextBox.clear();
if(expectedValue.trim().length()>0){
CINameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CINameTextBox(Properties properties){
CINameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CINameTextBox(Properties properties){
CINameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CINameTextBox(){
return CINameTextBox.getAttribute("value");
}

public void assertText_CINameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CINameTextBox.getText());
}

public boolean verifyText_CINameTextBox(String expectedValue){
if(CINameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CINameTextBox(String attributeName, String expectedValue){
if(CINameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CINameTextBox(WebDriver driver, Properties properties){
if (getElement_CINameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchPrcManfRecallPg.PAGE, "CINameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CINameTextBox(driver, properties)==null) return null;
}
CINameTextBox.isDisplayed();
return CINameTextBox;
}

public WebElement verifyEnabled_CINameTextBox(Properties properties) throws Exception {
try{
CINameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CINameTextBox.isEnabled()) {
throw new Exception("CINameTextBox is not Enabled");
}
return CINameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CINameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchPrcManfRecallPg.PAGE, "CINameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CINameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CINameTextBox).perform();
CINameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ProductAlternateIDTextBox(String expectedValue, long millis) throws Exception {
ProductAlternateIDTextBox.clear();
if(expectedValue.trim().length()>0){
ProductAlternateIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProductAlternateIDTextBox(Properties properties){
ProductAlternateIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductAlternateIDTextBox(Properties properties){
ProductAlternateIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProductAlternateIDTextBox(){
return ProductAlternateIDTextBox.getAttribute("value");
}

public void assertText_ProductAlternateIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProductAlternateIDTextBox.getText());
}

public boolean verifyText_ProductAlternateIDTextBox(String expectedValue){
if(ProductAlternateIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProductAlternateIDTextBox(String attributeName, String expectedValue){
if(ProductAlternateIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductAlternateIDTextBox(WebDriver driver, Properties properties){
if (getElement_ProductAlternateIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchPrcManfRecallPg.PAGE, "ProductAlternateIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductAlternateIDTextBox(driver, properties)==null) return null;
}
ProductAlternateIDTextBox.isDisplayed();
return ProductAlternateIDTextBox;
}

public WebElement verifyEnabled_ProductAlternateIDTextBox(Properties properties) throws Exception {
try{
ProductAlternateIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductAlternateIDTextBox.isEnabled()) {
throw new Exception("ProductAlternateIDTextBox is not Enabled");
}
return ProductAlternateIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductAlternateIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchPrcManfRecallPg.PAGE, "ProductAlternateIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProductAlternateIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductAlternateIDTextBox).perform();
ProductAlternateIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ManufacturerCodeTextBox(String expectedValue, long millis) throws Exception {
ManufacturerCodeTextBox.clear();
if(expectedValue.trim().length()>0){
ManufacturerCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ManufacturerCodeTextBox(Properties properties){
ManufacturerCodeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManufacturerCodeTextBox(Properties properties){
ManufacturerCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ManufacturerCodeTextBox(){
return ManufacturerCodeTextBox.getAttribute("value");
}

public void assertText_ManufacturerCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ManufacturerCodeTextBox.getText());
}

public boolean verifyText_ManufacturerCodeTextBox(String expectedValue){
if(ManufacturerCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ManufacturerCodeTextBox(String attributeName, String expectedValue){
if(ManufacturerCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ManufacturerCodeTextBox(WebDriver driver, Properties properties){
if (getElement_ManufacturerCodeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchPrcManfRecallPg.PAGE, "ManufacturerCodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ManufacturerCodeTextBox(driver, properties)==null) return null;
}
ManufacturerCodeTextBox.isDisplayed();
return ManufacturerCodeTextBox;
}

public WebElement verifyEnabled_ManufacturerCodeTextBox(Properties properties) throws Exception {
try{
ManufacturerCodeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ManufacturerCodeTextBox.isEnabled()) {
throw new Exception("ManufacturerCodeTextBox is not Enabled");
}
return ManufacturerCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ManufacturerCodeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchPrcManfRecallPg.PAGE, "ManufacturerCodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ManufacturerCodeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ManufacturerCodeTextBox).perform();
ManufacturerCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ProductTradeNameTextBox(String expectedValue, long millis) throws Exception {
ProductTradeNameTextBox.clear();
if(expectedValue.trim().length()>0){
ProductTradeNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProductTradeNameTextBox(Properties properties){
ProductTradeNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductTradeNameTextBox(Properties properties){
ProductTradeNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProductTradeNameTextBox(){
return ProductTradeNameTextBox.getAttribute("value");
}

public void assertText_ProductTradeNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProductTradeNameTextBox.getText());
}

public boolean verifyText_ProductTradeNameTextBox(String expectedValue){
if(ProductTradeNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProductTradeNameTextBox(String attributeName, String expectedValue){
if(ProductTradeNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductTradeNameTextBox(WebDriver driver, Properties properties){
if (getElement_ProductTradeNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchPrcManfRecallPg.PAGE, "ProductTradeNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductTradeNameTextBox(driver, properties)==null) return null;
}
ProductTradeNameTextBox.isDisplayed();
return ProductTradeNameTextBox;
}

public WebElement verifyEnabled_ProductTradeNameTextBox(Properties properties) throws Exception {
try{
ProductTradeNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductTradeNameTextBox.isEnabled()) {
throw new Exception("ProductTradeNameTextBox is not Enabled");
}
return ProductTradeNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductTradeNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchPrcManfRecallPg.PAGE, "ProductTradeNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProductTradeNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductTradeNameTextBox).perform();
ProductTradeNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_LotNumberTextBox(String expectedValue, long millis) throws Exception {
LotNumberTextBox.clear();
if(expectedValue.trim().length()>0){
LotNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_LotNumberTextBox(Properties properties){
LotNumberTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberTextBox(Properties properties){
LotNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LotNumberTextBox(){
return LotNumberTextBox.getAttribute("value");
}

public void assertText_LotNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, LotNumberTextBox.getText());
}

public boolean verifyText_LotNumberTextBox(String expectedValue){
if(LotNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LotNumberTextBox(String attributeName, String expectedValue){
if(LotNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotNumberTextBox(WebDriver driver, Properties properties){
if (getElement_LotNumberTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchPrcManfRecallPg.PAGE, "LotNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LotNumberTextBox(driver, properties)==null) return null;
}
LotNumberTextBox.isDisplayed();
return LotNumberTextBox;
}

public WebElement verifyEnabled_LotNumberTextBox(Properties properties) throws Exception {
try{
LotNumberTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LotNumberTextBox.isEnabled()) {
throw new Exception("LotNumberTextBox is not Enabled");
}
return LotNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LotNumberTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchPrcManfRecallPg.PAGE, "LotNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LotNumberTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LotNumberTextBox).perform();
LotNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchResultRow1RadioButton(String attributeName, String expectedValue){
if(SearchResultRow1RadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchResultRow1RadioButton(WebDriver driver, Properties properties){
if (getElement_SearchResultRow1RadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchPrcManfRecallPg.PAGE, "SearchResultRow1RadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchResultRow1RadioButton(driver, properties)==null) return null;
}
SearchResultRow1RadioButton.isDisplayed();
return SearchResultRow1RadioButton;
}

public WebElement verifyEnabled_SearchResultRow1RadioButton(Properties properties) throws Exception {
try{
SearchResultRow1RadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchResultRow1RadioButton.isEnabled()) {
throw new Exception("SearchResultRow1RadioButton is not Enabled");
}
return SearchResultRow1RadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchResultRow1RadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchPrcManfRecallPg.PAGE, "SearchResultRow1RadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SearchResultRow1RadioButton(Properties properties){
if(!SearchResultRow1RadioButton.isSelected()){
SearchResultRow1RadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SearchResultRow1RadioButton(){
return SearchResultRow1RadioButton.isSelected();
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
ObjectRepository.updateRepository(INVSrchPrcManfRecallPg.PAGE, "SearchButton");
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
return waitForObject(driver, properties, INVSrchPrcManfRecallPg.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ViewRecallButton(Properties properties){
ViewRecallButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewRecallButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ViewRecallButton).click(ViewRecallButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewRecallButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewRecallButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewRecallButton(String attributeName, String expectedValue){
if(ViewRecallButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewRecallButton(WebDriver driver, Properties properties){
if (getElement_ViewRecallButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchPrcManfRecallPg.PAGE, "ViewRecallButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ViewRecallButton(driver, properties)==null) return null;
}
ViewRecallButton.isDisplayed();
return ViewRecallButton;
}

public WebElement verifyEnabled_ViewRecallButton(Properties properties) throws Exception {
try{
ViewRecallButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ViewRecallButton.isEnabled()) {
throw new Exception("ViewRecallButton is not Enabled");
}
return ViewRecallButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ViewRecallButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchPrcManfRecallPg.PAGE, "ViewRecallButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INVSrchPrcManfRecallPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchPrcManfRecallPg [CINameTextBox]";
if (verifyPresent_CINameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchPrcManfRecallPg [ProductAlternateIDTextBox]";
if (verifyPresent_ProductAlternateIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchPrcManfRecallPg [ManufacturerCodeTextBox]";
if (verifyPresent_ManufacturerCodeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchPrcManfRecallPg [ProductTradeNameTextBox]";
if (verifyPresent_ProductTradeNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchPrcManfRecallPg [LotNumberTextBox]";
if (verifyPresent_LotNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchPrcManfRecallPg [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchPrcManfRecallPg [ViewRecallButton]";
if (verifyPresent_ViewRecallButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
