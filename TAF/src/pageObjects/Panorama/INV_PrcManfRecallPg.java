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

public class INV_PrcManfRecallPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_PrcManfRecallPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_PrcManfRecallPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_PrcManfRecallPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CICodeLabel")
private WebElement CICodeLabel;

@SearchWith (inPage = INV_PrcManfRecallPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductAlternateIDLabel")
private WebElement ProductAlternateIDLabel;

@SearchWith (inPage = INV_PrcManfRecallPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CINameLabel")
private WebElement CINameLabel;

@SearchWith (inPage = INV_PrcManfRecallPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductTradeNameLabel")
private WebElement ProductTradeNameLabel;

@SearchWith (inPage = INV_PrcManfRecallPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LotNumberLabel")
private WebElement LotNumberLabel;

@SearchWith (inPage = INV_PrcManfRecallPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShowInventoryButton")
private WebElement ShowInventoryButton;

@SearchWith (inPage = INV_PrcManfRecallPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShowCurrentRequisitionsButton")
private WebElement ShowCurrentRequisitionsButton;

@SearchWith (inPage = INV_PrcManfRecallPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShowPreviousProductMovementsButton")
private WebElement ShowPreviousProductMovementsButton;

@SearchWith (inPage = INV_PrcManfRecallPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancellButton")
private WebElement CancellButton;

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
ObjectRepository.updateRepository(INV_PrcManfRecallPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_PrcManfRecallPg.PAGE, "PageTitleLabel");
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
ObjectRepository.updateRepository(INV_PrcManfRecallPg.PAGE, "CICodeLabel");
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
return waitForObject(driver, properties, INV_PrcManfRecallPg.PAGE, "CICodeLabel");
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

public void click_ProductAlternateIDLabel(Properties properties){
ProductAlternateIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductAlternateIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductAlternateIDLabel).click(ProductAlternateIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductAlternateIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductAlternateIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProductAlternateIDLabel(){
return ProductAlternateIDLabel.getText();
}

public void assertText_ProductAlternateIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, ProductAlternateIDLabel.getText());
}

public boolean verifyText_ProductAlternateIDLabel(String expectedValue){
if(ProductAlternateIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProductAlternateIDLabel(String attributeName, String expectedValue){
if(ProductAlternateIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductAlternateIDLabel(WebDriver driver, Properties properties){
if (getElement_ProductAlternateIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PrcManfRecallPg.PAGE, "ProductAlternateIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductAlternateIDLabel(driver, properties)==null) return null;
}
ProductAlternateIDLabel.isDisplayed();
return ProductAlternateIDLabel;
}

public WebElement verifyEnabled_ProductAlternateIDLabel(Properties properties) throws Exception {
try{
ProductAlternateIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductAlternateIDLabel.isEnabled()) {
throw new Exception("ProductAlternateIDLabel is not Enabled");
}
return ProductAlternateIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductAlternateIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PrcManfRecallPg.PAGE, "ProductAlternateIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProductAlternateIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductAlternateIDLabel).perform();
ProductAlternateIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CINameLabel(Properties properties){
CINameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CINameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CINameLabel).click(CINameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CINameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CINameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CINameLabel(){
return CINameLabel.getText();
}

public void assertText_CINameLabel(String expectedValue){
Assert.assertEquals(expectedValue, CINameLabel.getText());
}

public boolean verifyText_CINameLabel(String expectedValue){
if(CINameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CINameLabel(String attributeName, String expectedValue){
if(CINameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CINameLabel(WebDriver driver, Properties properties){
if (getElement_CINameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PrcManfRecallPg.PAGE, "CINameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CINameLabel(driver, properties)==null) return null;
}
CINameLabel.isDisplayed();
return CINameLabel;
}

public WebElement verifyEnabled_CINameLabel(Properties properties) throws Exception {
try{
CINameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CINameLabel.isEnabled()) {
throw new Exception("CINameLabel is not Enabled");
}
return CINameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CINameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PrcManfRecallPg.PAGE, "CINameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CINameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CINameLabel).perform();
CINameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductTradeNameLabel(Properties properties){
ProductTradeNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductTradeNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductTradeNameLabel).click(ProductTradeNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductTradeNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductTradeNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProductTradeNameLabel(){
return ProductTradeNameLabel.getText();
}

public void assertText_ProductTradeNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, ProductTradeNameLabel.getText());
}

public boolean verifyText_ProductTradeNameLabel(String expectedValue){
if(ProductTradeNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProductTradeNameLabel(String attributeName, String expectedValue){
if(ProductTradeNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductTradeNameLabel(WebDriver driver, Properties properties){
if (getElement_ProductTradeNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PrcManfRecallPg.PAGE, "ProductTradeNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductTradeNameLabel(driver, properties)==null) return null;
}
ProductTradeNameLabel.isDisplayed();
return ProductTradeNameLabel;
}

public WebElement verifyEnabled_ProductTradeNameLabel(Properties properties) throws Exception {
try{
ProductTradeNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductTradeNameLabel.isEnabled()) {
throw new Exception("ProductTradeNameLabel is not Enabled");
}
return ProductTradeNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductTradeNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PrcManfRecallPg.PAGE, "ProductTradeNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProductTradeNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductTradeNameLabel).perform();
ProductTradeNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberLabel(Properties properties){
LotNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LotNumberLabel).click(LotNumberLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LotNumberLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LotNumberLabel(){
return LotNumberLabel.getText();
}

public void assertText_LotNumberLabel(String expectedValue){
Assert.assertEquals(expectedValue, LotNumberLabel.getText());
}

public boolean verifyText_LotNumberLabel(String expectedValue){
if(LotNumberLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LotNumberLabel(String attributeName, String expectedValue){
if(LotNumberLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotNumberLabel(WebDriver driver, Properties properties){
if (getElement_LotNumberLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PrcManfRecallPg.PAGE, "LotNumberLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LotNumberLabel(driver, properties)==null) return null;
}
LotNumberLabel.isDisplayed();
return LotNumberLabel;
}

public WebElement verifyEnabled_LotNumberLabel(Properties properties) throws Exception {
try{
LotNumberLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LotNumberLabel.isEnabled()) {
throw new Exception("LotNumberLabel is not Enabled");
}
return LotNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LotNumberLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PrcManfRecallPg.PAGE, "LotNumberLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LotNumberLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LotNumberLabel).perform();
LotNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowInventoryButton(Properties properties){
ShowInventoryButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowInventoryButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShowInventoryButton).click(ShowInventoryButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowInventoryButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShowInventoryButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShowInventoryButton(String attributeName, String expectedValue){
if(ShowInventoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShowInventoryButton(WebDriver driver, Properties properties){
if (getElement_ShowInventoryButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PrcManfRecallPg.PAGE, "ShowInventoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShowInventoryButton(driver, properties)==null) return null;
}
ShowInventoryButton.isDisplayed();
return ShowInventoryButton;
}

public WebElement verifyEnabled_ShowInventoryButton(Properties properties) throws Exception {
try{
ShowInventoryButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShowInventoryButton.isEnabled()) {
throw new Exception("ShowInventoryButton is not Enabled");
}
return ShowInventoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShowInventoryButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PrcManfRecallPg.PAGE, "ShowInventoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ShowCurrentRequisitionsButton(Properties properties){
ShowCurrentRequisitionsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowCurrentRequisitionsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShowCurrentRequisitionsButton).click(ShowCurrentRequisitionsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowCurrentRequisitionsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShowCurrentRequisitionsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShowCurrentRequisitionsButton(String attributeName, String expectedValue){
if(ShowCurrentRequisitionsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShowCurrentRequisitionsButton(WebDriver driver, Properties properties){
if (getElement_ShowCurrentRequisitionsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PrcManfRecallPg.PAGE, "ShowCurrentRequisitionsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShowCurrentRequisitionsButton(driver, properties)==null) return null;
}
ShowCurrentRequisitionsButton.isDisplayed();
return ShowCurrentRequisitionsButton;
}

public WebElement verifyEnabled_ShowCurrentRequisitionsButton(Properties properties) throws Exception {
try{
ShowCurrentRequisitionsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShowCurrentRequisitionsButton.isEnabled()) {
throw new Exception("ShowCurrentRequisitionsButton is not Enabled");
}
return ShowCurrentRequisitionsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShowCurrentRequisitionsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PrcManfRecallPg.PAGE, "ShowCurrentRequisitionsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ShowPreviousProductMovementsButton(Properties properties){
ShowPreviousProductMovementsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowPreviousProductMovementsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShowPreviousProductMovementsButton).click(ShowPreviousProductMovementsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowPreviousProductMovementsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShowPreviousProductMovementsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShowPreviousProductMovementsButton(String attributeName, String expectedValue){
if(ShowPreviousProductMovementsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShowPreviousProductMovementsButton(WebDriver driver, Properties properties){
if (getElement_ShowPreviousProductMovementsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PrcManfRecallPg.PAGE, "ShowPreviousProductMovementsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShowPreviousProductMovementsButton(driver, properties)==null) return null;
}
ShowPreviousProductMovementsButton.isDisplayed();
return ShowPreviousProductMovementsButton;
}

public WebElement verifyEnabled_ShowPreviousProductMovementsButton(Properties properties) throws Exception {
try{
ShowPreviousProductMovementsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShowPreviousProductMovementsButton.isEnabled()) {
throw new Exception("ShowPreviousProductMovementsButton is not Enabled");
}
return ShowPreviousProductMovementsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShowPreviousProductMovementsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PrcManfRecallPg.PAGE, "ShowPreviousProductMovementsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancellButton(Properties properties){
CancellButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancellButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancellButton).click(CancellButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancellButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancellButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancellButton(String attributeName, String expectedValue){
if(CancellButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancellButton(WebDriver driver, Properties properties){
if (getElement_CancellButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PrcManfRecallPg.PAGE, "CancellButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CancellButton(driver, properties)==null) return null;
}
CancellButton.isDisplayed();
return CancellButton;
}

public WebElement verifyEnabled_CancellButton(Properties properties) throws Exception {
try{
CancellButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CancellButton.isEnabled()) {
throw new Exception("CancellButton is not Enabled");
}
return CancellButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancellButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PrcManfRecallPg.PAGE, "CancellButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_PrcManfRecallPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PrcManfRecallPg [CICodeLabel]";
if (verifyPresent_CICodeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PrcManfRecallPg [ProductAlternateIDLabel]";
if (verifyPresent_ProductAlternateIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PrcManfRecallPg [CINameLabel]";
if (verifyPresent_CINameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PrcManfRecallPg [ProductTradeNameLabel]";
if (verifyPresent_ProductTradeNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PrcManfRecallPg [LotNumberLabel]";
if (verifyPresent_LotNumberLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PrcManfRecallPg [ShowInventoryButton]";
if (verifyPresent_ShowInventoryButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PrcManfRecallPg [ShowCurrentRequisitionsButton]";
if (verifyPresent_ShowCurrentRequisitionsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PrcManfRecallPg [ShowPreviousProductMovementsButton]";
if (verifyPresent_ShowPreviousProductMovementsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PrcManfRecallPg [CancellButton]";
if (verifyPresent_CancellButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
