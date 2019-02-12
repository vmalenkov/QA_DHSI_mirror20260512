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

public class INV_ProdInvQTYInDssPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_ProdInvQTYInDssPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_ProdInvQTYInDssPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_ProdInvQTYInDssPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProdAltIDLabel")
private WebElement ProdAltIDLabel;

@SearchWith (inPage = INV_ProdInvQTYInDssPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CICodeLabel")
private WebElement CICodeLabel;

@SearchWith (inPage = INV_ProdInvQTYInDssPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchResultRow1Button")
private WebElement SearchResultRow1Button;

@SearchWith (inPage = INV_ProdInvQTYInDssPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CloseButton")
private WebElement CloseButton;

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
ObjectRepository.updateRepository(INV_ProdInvQTYInDssPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_ProdInvQTYInDssPg.PAGE, "PageTitleLabel");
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

public void click_ProdAltIDLabel(Properties properties){
ProdAltIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProdAltIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProdAltIDLabel).click(ProdAltIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProdAltIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProdAltIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProdAltIDLabel(){
return ProdAltIDLabel.getText();
}

public void assertText_ProdAltIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, ProdAltIDLabel.getText());
}

public boolean verifyText_ProdAltIDLabel(String expectedValue){
if(ProdAltIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProdAltIDLabel(String attributeName, String expectedValue){
if(ProdAltIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProdAltIDLabel(WebDriver driver, Properties properties){
if (getElement_ProdAltIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProdInvQTYInDssPg.PAGE, "ProdAltIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProdAltIDLabel(driver, properties)==null) return null;
}
ProdAltIDLabel.isDisplayed();
return ProdAltIDLabel;
}

public WebElement verifyEnabled_ProdAltIDLabel(Properties properties) throws Exception {
try{
ProdAltIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProdAltIDLabel.isEnabled()) {
throw new Exception("ProdAltIDLabel is not Enabled");
}
return ProdAltIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProdAltIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProdInvQTYInDssPg.PAGE, "ProdAltIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProdAltIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProdAltIDLabel).perform();
ProdAltIDLabel.click();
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
ObjectRepository.updateRepository(INV_ProdInvQTYInDssPg.PAGE, "CICodeLabel");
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
return waitForObject(driver, properties, INV_ProdInvQTYInDssPg.PAGE, "CICodeLabel");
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

public void click_SearchResultRow1Button(Properties properties){
SearchResultRow1Button.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchResultRow1Button_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchResultRow1Button).click(SearchResultRow1Button).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchResultRow1Button_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchResultRow1Button);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchResultRow1Button(String attributeName, String expectedValue){
if(SearchResultRow1Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchResultRow1Button(WebDriver driver, Properties properties){
if (getElement_SearchResultRow1Button(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProdInvQTYInDssPg.PAGE, "SearchResultRow1Button");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchResultRow1Button(driver, properties)==null) return null;
}
SearchResultRow1Button.isDisplayed();
return SearchResultRow1Button;
}

public WebElement verifyEnabled_SearchResultRow1Button(Properties properties) throws Exception {
try{
SearchResultRow1Button.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchResultRow1Button.isEnabled()) {
throw new Exception("SearchResultRow1Button is not Enabled");
}
return SearchResultRow1Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchResultRow1Button(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProdInvQTYInDssPg.PAGE, "SearchResultRow1Button");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CloseButton(Properties properties){
CloseButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CloseButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CloseButton).click(CloseButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CloseButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CloseButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CloseButton(String attributeName, String expectedValue){
if(CloseButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CloseButton(WebDriver driver, Properties properties){
if (getElement_CloseButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProdInvQTYInDssPg.PAGE, "CloseButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CloseButton(driver, properties)==null) return null;
}
CloseButton.isDisplayed();
return CloseButton;
}

public WebElement verifyEnabled_CloseButton(Properties properties) throws Exception {
try{
CloseButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CloseButton.isEnabled()) {
throw new Exception("CloseButton is not Enabled");
}
return CloseButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CloseButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProdInvQTYInDssPg.PAGE, "CloseButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_ProdInvQTYInDssPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProdInvQTYInDssPg [ProdAltIDLabel]";
if (verifyPresent_ProdAltIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProdInvQTYInDssPg [CICodeLabel]";
if (verifyPresent_CICodeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProdInvQTYInDssPg [SearchResultRow1Button]";
if (verifyPresent_SearchResultRow1Button(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProdInvQTYInDssPg [CloseButton]";
if (verifyPresent_CloseButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
