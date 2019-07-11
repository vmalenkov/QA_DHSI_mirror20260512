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

public class INV_OrderSetDetailsPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_OrderSetDetailsPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_OrderSetDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_OrderSetDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OSNameTextBox")
private WebElement OSNameTextBox;

@SearchWith (inPage = INV_OrderSetDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EffectiveFromYTextBox")
private WebElement EffectiveFromYTextBox;

@SearchWith (inPage = INV_OrderSetDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EffectiveFromMTextBox")
private WebElement EffectiveFromMTextBox;

@SearchWith (inPage = INV_OrderSetDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EffectiveFromDTextBox")
private WebElement EffectiveFromDTextBox;

@SearchWith (inPage = INV_OrderSetDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SafetyStockLevelTextBox")
private WebElement SafetyStockLevelTextBox;

@SearchWith (inPage = INV_OrderSetDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SafetyStockMaximumMeasureDropDown")
private WebElement SafetyStockMaximumMeasureDropDown;

@SearchWith (inPage = INV_OrderSetDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UOMDropDown")
private WebElement UOMDropDown;

@SearchWith (inPage = INV_OrderSetDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InventoryGroupLink")
private WebElement InventoryGroupLink;

@SearchWith (inPage = INV_OrderSetDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MaxStockLevelTextBox")
private WebElement MaxStockLevelTextBox;

@SearchWith (inPage = INV_OrderSetDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RemoveCIButton")
private WebElement RemoveCIButton;

@SearchWith (inPage = INV_OrderSetDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddCIButton")
private WebElement AddCIButton;

@SearchWith (inPage = INV_OrderSetDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CITableWebElement")
private WebElement CITableWebElement;

@SearchWith (inPage = INV_OrderSetDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RemoveHPButton")
private WebElement RemoveHPButton;

@SearchWith (inPage = INV_OrderSetDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddHPButton")
private WebElement AddHPButton;

@SearchWith (inPage = INV_OrderSetDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPTableWebElement")
private WebElement HPTableWebElement;

@SearchWith (inPage = INV_OrderSetDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = INV_OrderSetDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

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
ObjectRepository.updateRepository(INV_OrderSetDetailsPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_OrderSetDetailsPg.PAGE, "PageTitleLabel");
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

public void fill_OSNameTextBox(String expectedValue, long millis) throws Exception {
OSNameTextBox.clear();
if(expectedValue.trim().length()>0){
OSNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OSNameTextBox(Properties properties){
OSNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OSNameTextBox(Properties properties){
OSNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OSNameTextBox(){
return OSNameTextBox.getAttribute("value");
}

public void assertText_OSNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OSNameTextBox.getText());
}

public boolean verifyText_OSNameTextBox(String expectedValue){
if(OSNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OSNameTextBox(String attributeName, String expectedValue){
if(OSNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OSNameTextBox(WebDriver driver, Properties properties){
if (getElement_OSNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_OrderSetDetailsPg.PAGE, "OSNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OSNameTextBox(driver, properties)==null) return null;
}
OSNameTextBox.isDisplayed();
return OSNameTextBox;
}

public WebElement verifyEnabled_OSNameTextBox(Properties properties) throws Exception {
try{
OSNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OSNameTextBox.isEnabled()) {
throw new Exception("OSNameTextBox is not Enabled");
}
return OSNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OSNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_OrderSetDetailsPg.PAGE, "OSNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OSNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OSNameTextBox).perform();
OSNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_EffectiveFromYTextBox(String expectedValue, long millis) throws Exception {
EffectiveFromYTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveFromYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveFromYTextBox(Properties properties){
EffectiveFromYTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveFromYTextBox(Properties properties){
EffectiveFromYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EffectiveFromYTextBox(){
return EffectiveFromYTextBox.getAttribute("value");
}

public void assertText_EffectiveFromYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EffectiveFromYTextBox.getText());
}

public boolean verifyText_EffectiveFromYTextBox(String expectedValue){
if(EffectiveFromYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EffectiveFromYTextBox(String attributeName, String expectedValue){
if(EffectiveFromYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EffectiveFromYTextBox(WebDriver driver, Properties properties){
if (getElement_EffectiveFromYTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_OrderSetDetailsPg.PAGE, "EffectiveFromYTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EffectiveFromYTextBox(driver, properties)==null) return null;
}
EffectiveFromYTextBox.isDisplayed();
return EffectiveFromYTextBox;
}

public WebElement verifyEnabled_EffectiveFromYTextBox(Properties properties) throws Exception {
try{
EffectiveFromYTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EffectiveFromYTextBox.isEnabled()) {
throw new Exception("EffectiveFromYTextBox is not Enabled");
}
return EffectiveFromYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EffectiveFromYTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_OrderSetDetailsPg.PAGE, "EffectiveFromYTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveFromYTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveFromYTextBox).perform();
EffectiveFromYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_EffectiveFromMTextBox(String expectedValue, long millis) throws Exception {
EffectiveFromMTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveFromMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveFromMTextBox(Properties properties){
EffectiveFromMTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveFromMTextBox(Properties properties){
EffectiveFromMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EffectiveFromMTextBox(){
return EffectiveFromMTextBox.getAttribute("value");
}

public void assertText_EffectiveFromMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EffectiveFromMTextBox.getText());
}

public boolean verifyText_EffectiveFromMTextBox(String expectedValue){
if(EffectiveFromMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EffectiveFromMTextBox(String attributeName, String expectedValue){
if(EffectiveFromMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EffectiveFromMTextBox(WebDriver driver, Properties properties){
if (getElement_EffectiveFromMTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_OrderSetDetailsPg.PAGE, "EffectiveFromMTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EffectiveFromMTextBox(driver, properties)==null) return null;
}
EffectiveFromMTextBox.isDisplayed();
return EffectiveFromMTextBox;
}

public WebElement verifyEnabled_EffectiveFromMTextBox(Properties properties) throws Exception {
try{
EffectiveFromMTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EffectiveFromMTextBox.isEnabled()) {
throw new Exception("EffectiveFromMTextBox is not Enabled");
}
return EffectiveFromMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EffectiveFromMTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_OrderSetDetailsPg.PAGE, "EffectiveFromMTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveFromMTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveFromMTextBox).perform();
EffectiveFromMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_EffectiveFromDTextBox(String expectedValue, long millis) throws Exception {
EffectiveFromDTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveFromDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveFromDTextBox(Properties properties){
EffectiveFromDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveFromDTextBox(Properties properties){
EffectiveFromDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EffectiveFromDTextBox(){
return EffectiveFromDTextBox.getAttribute("value");
}

public void assertText_EffectiveFromDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EffectiveFromDTextBox.getText());
}

public boolean verifyText_EffectiveFromDTextBox(String expectedValue){
if(EffectiveFromDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EffectiveFromDTextBox(String attributeName, String expectedValue){
if(EffectiveFromDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EffectiveFromDTextBox(WebDriver driver, Properties properties){
if (getElement_EffectiveFromDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_OrderSetDetailsPg.PAGE, "EffectiveFromDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EffectiveFromDTextBox(driver, properties)==null) return null;
}
EffectiveFromDTextBox.isDisplayed();
return EffectiveFromDTextBox;
}

public WebElement verifyEnabled_EffectiveFromDTextBox(Properties properties) throws Exception {
try{
EffectiveFromDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EffectiveFromDTextBox.isEnabled()) {
throw new Exception("EffectiveFromDTextBox is not Enabled");
}
return EffectiveFromDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EffectiveFromDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_OrderSetDetailsPg.PAGE, "EffectiveFromDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveFromDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveFromDTextBox).perform();
EffectiveFromDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_SafetyStockLevelTextBox(String expectedValue, long millis) throws Exception {
SafetyStockLevelTextBox.clear();
if(expectedValue.trim().length()>0){
SafetyStockLevelTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SafetyStockLevelTextBox(Properties properties){
SafetyStockLevelTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SafetyStockLevelTextBox(Properties properties){
SafetyStockLevelTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SafetyStockLevelTextBox(){
return SafetyStockLevelTextBox.getAttribute("value");
}

public void assertText_SafetyStockLevelTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SafetyStockLevelTextBox.getText());
}

public boolean verifyText_SafetyStockLevelTextBox(String expectedValue){
if(SafetyStockLevelTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SafetyStockLevelTextBox(String attributeName, String expectedValue){
if(SafetyStockLevelTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SafetyStockLevelTextBox(WebDriver driver, Properties properties){
if (getElement_SafetyStockLevelTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_OrderSetDetailsPg.PAGE, "SafetyStockLevelTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SafetyStockLevelTextBox(driver, properties)==null) return null;
}
SafetyStockLevelTextBox.isDisplayed();
return SafetyStockLevelTextBox;
}

public WebElement verifyEnabled_SafetyStockLevelTextBox(Properties properties) throws Exception {
try{
SafetyStockLevelTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SafetyStockLevelTextBox.isEnabled()) {
throw new Exception("SafetyStockLevelTextBox is not Enabled");
}
return SafetyStockLevelTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SafetyStockLevelTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_OrderSetDetailsPg.PAGE, "SafetyStockLevelTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SafetyStockLevelTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SafetyStockLevelTextBox).perform();
SafetyStockLevelTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SafetyStockMaximumMeasureDropDown(String attributeName, String expectedValue){
if(SafetyStockMaximumMeasureDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SafetyStockMaximumMeasureDropDown(WebDriver driver, Properties properties){
if (getElement_SafetyStockMaximumMeasureDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_OrderSetDetailsPg.PAGE, "SafetyStockMaximumMeasureDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SafetyStockMaximumMeasureDropDown(driver, properties)==null) return null;
}
SafetyStockMaximumMeasureDropDown.isDisplayed();
return SafetyStockMaximumMeasureDropDown;
}

public WebElement verifyEnabled_SafetyStockMaximumMeasureDropDown(Properties properties) throws Exception {
try{
SafetyStockMaximumMeasureDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SafetyStockMaximumMeasureDropDown.isEnabled()) {
throw new Exception("SafetyStockMaximumMeasureDropDown is not Enabled");
}
return SafetyStockMaximumMeasureDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SafetyStockMaximumMeasureDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_OrderSetDetailsPg.PAGE, "SafetyStockMaximumMeasureDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SafetyStockMaximumMeasureDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (SafetyStockMaximumMeasureDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_SafetyStockMaximumMeasureDropDown(String inputdata, Properties properties){
new Select (SafetyStockMaximumMeasureDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_SafetyStockMaximumMeasureDropDown(){
return new Select (SafetyStockMaximumMeasureDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_SafetyStockMaximumMeasureDropDown(){
return new Select (SafetyStockMaximumMeasureDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_UOMDropDown(String attributeName, String expectedValue){
if(UOMDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UOMDropDown(WebDriver driver, Properties properties){
if (getElement_UOMDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_OrderSetDetailsPg.PAGE, "UOMDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UOMDropDown(driver, properties)==null) return null;
}
UOMDropDown.isDisplayed();
return UOMDropDown;
}

public WebElement verifyEnabled_UOMDropDown(Properties properties) throws Exception {
try{
UOMDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UOMDropDown.isEnabled()) {
throw new Exception("UOMDropDown is not Enabled");
}
return UOMDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UOMDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_OrderSetDetailsPg.PAGE, "UOMDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_UOMDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (UOMDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_UOMDropDown(String inputdata, Properties properties){
new Select (UOMDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_UOMDropDown(){
return new Select (UOMDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_UOMDropDown(){
return new Select (UOMDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_InventoryGroupLink(Properties properties){
InventoryGroupLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryGroupLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InventoryGroupLink).click(InventoryGroupLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryGroupLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InventoryGroupLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InventoryGroupLink(){
return InventoryGroupLink.getText();
}

public void assertText_InventoryGroupLink(String expectedValue){
Assert.assertEquals(expectedValue, InventoryGroupLink.getText());
}

public boolean verifyText_InventoryGroupLink(String expectedValue){
if(InventoryGroupLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InventoryGroupLink(String attributeName, String expectedValue){
if(InventoryGroupLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InventoryGroupLink(WebDriver driver, Properties properties){
if (getElement_InventoryGroupLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_OrderSetDetailsPg.PAGE, "InventoryGroupLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InventoryGroupLink(driver, properties)==null) return null;
}
InventoryGroupLink.isDisplayed();
return InventoryGroupLink;
}

public WebElement verifyEnabled_InventoryGroupLink(Properties properties) throws Exception {
try{
InventoryGroupLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InventoryGroupLink.isEnabled()) {
throw new Exception("InventoryGroupLink is not Enabled");
}
return InventoryGroupLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InventoryGroupLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_OrderSetDetailsPg.PAGE, "InventoryGroupLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InventoryGroupLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InventoryGroupLink).perform();
InventoryGroupLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_MaxStockLevelTextBox(String expectedValue, long millis) throws Exception {
MaxStockLevelTextBox.clear();
if(expectedValue.trim().length()>0){
MaxStockLevelTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_MaxStockLevelTextBox(Properties properties){
MaxStockLevelTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MaxStockLevelTextBox(Properties properties){
MaxStockLevelTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_MaxStockLevelTextBox(){
return MaxStockLevelTextBox.getAttribute("value");
}

public void assertText_MaxStockLevelTextBox(String expectedValue){
Assert.assertEquals(expectedValue, MaxStockLevelTextBox.getText());
}

public boolean verifyText_MaxStockLevelTextBox(String expectedValue){
if(MaxStockLevelTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MaxStockLevelTextBox(String attributeName, String expectedValue){
if(MaxStockLevelTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MaxStockLevelTextBox(WebDriver driver, Properties properties){
if (getElement_MaxStockLevelTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_OrderSetDetailsPg.PAGE, "MaxStockLevelTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MaxStockLevelTextBox(driver, properties)==null) return null;
}
MaxStockLevelTextBox.isDisplayed();
return MaxStockLevelTextBox;
}

public WebElement verifyEnabled_MaxStockLevelTextBox(Properties properties) throws Exception {
try{
MaxStockLevelTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MaxStockLevelTextBox.isEnabled()) {
throw new Exception("MaxStockLevelTextBox is not Enabled");
}
return MaxStockLevelTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MaxStockLevelTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_OrderSetDetailsPg.PAGE, "MaxStockLevelTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MaxStockLevelTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MaxStockLevelTextBox).perform();
MaxStockLevelTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RemoveCIButton(Properties properties){
RemoveCIButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RemoveCIButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RemoveCIButton).click(RemoveCIButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RemoveCIButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RemoveCIButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RemoveCIButton(String attributeName, String expectedValue){
if(RemoveCIButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RemoveCIButton(WebDriver driver, Properties properties){
if (getElement_RemoveCIButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_OrderSetDetailsPg.PAGE, "RemoveCIButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RemoveCIButton(driver, properties)==null) return null;
}
RemoveCIButton.isDisplayed();
return RemoveCIButton;
}

public WebElement verifyEnabled_RemoveCIButton(Properties properties) throws Exception {
try{
RemoveCIButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RemoveCIButton.isEnabled()) {
throw new Exception("RemoveCIButton is not Enabled");
}
return RemoveCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RemoveCIButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_OrderSetDetailsPg.PAGE, "RemoveCIButton");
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
ObjectRepository.updateRepository(INV_OrderSetDetailsPg.PAGE, "AddCIButton");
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
return waitForObject(driver, properties, INV_OrderSetDetailsPg.PAGE, "AddCIButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CITableWebElement(Properties properties){
CITableWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CITableWebElement(){
return CITableWebElement.getText();
}

public void assertText_CITableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, CITableWebElement.getText());
}

public boolean verifyText_CITableWebElement(String expectedValue){
if(CITableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CITableWebElement(String attributeName, String expectedValue){
if(CITableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CITableWebElement(WebDriver driver, Properties properties){
if (getElement_CITableWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_OrderSetDetailsPg.PAGE, "CITableWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CITableWebElement(driver, properties)==null) return null;
}
CITableWebElement.isDisplayed();
return CITableWebElement;
}

public WebElement verifyEnabled_CITableWebElement(Properties properties) throws Exception {
try{
CITableWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CITableWebElement.isEnabled()) {
throw new Exception("CITableWebElement is not Enabled");
}
return CITableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CITableWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_OrderSetDetailsPg.PAGE, "CITableWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RemoveHPButton(Properties properties){
RemoveHPButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RemoveHPButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RemoveHPButton).click(RemoveHPButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RemoveHPButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RemoveHPButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RemoveHPButton(String attributeName, String expectedValue){
if(RemoveHPButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RemoveHPButton(WebDriver driver, Properties properties){
if (getElement_RemoveHPButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_OrderSetDetailsPg.PAGE, "RemoveHPButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RemoveHPButton(driver, properties)==null) return null;
}
RemoveHPButton.isDisplayed();
return RemoveHPButton;
}

public WebElement verifyEnabled_RemoveHPButton(Properties properties) throws Exception {
try{
RemoveHPButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RemoveHPButton.isEnabled()) {
throw new Exception("RemoveHPButton is not Enabled");
}
return RemoveHPButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RemoveHPButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_OrderSetDetailsPg.PAGE, "RemoveHPButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddHPButton(Properties properties){
AddHPButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddHPButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddHPButton).click(AddHPButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddHPButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddHPButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddHPButton(String attributeName, String expectedValue){
if(AddHPButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddHPButton(WebDriver driver, Properties properties){
if (getElement_AddHPButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_OrderSetDetailsPg.PAGE, "AddHPButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddHPButton(driver, properties)==null) return null;
}
AddHPButton.isDisplayed();
return AddHPButton;
}

public WebElement verifyEnabled_AddHPButton(Properties properties) throws Exception {
try{
AddHPButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddHPButton.isEnabled()) {
throw new Exception("AddHPButton is not Enabled");
}
return AddHPButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddHPButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_OrderSetDetailsPg.PAGE, "AddHPButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_HPTableWebElement(Properties properties){
HPTableWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HPTableWebElement(){
return HPTableWebElement.getText();
}

public void assertText_HPTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, HPTableWebElement.getText());
}

public boolean verifyText_HPTableWebElement(String expectedValue){
if(HPTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPTableWebElement(String attributeName, String expectedValue){
if(HPTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPTableWebElement(WebDriver driver, Properties properties){
if (getElement_HPTableWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_OrderSetDetailsPg.PAGE, "HPTableWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPTableWebElement(driver, properties)==null) return null;
}
HPTableWebElement.isDisplayed();
return HPTableWebElement;
}

public WebElement verifyEnabled_HPTableWebElement(Properties properties) throws Exception {
try{
HPTableWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPTableWebElement.isEnabled()) {
throw new Exception("HPTableWebElement is not Enabled");
}
return HPTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPTableWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_OrderSetDetailsPg.PAGE, "HPTableWebElement");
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
ObjectRepository.updateRepository(INV_OrderSetDetailsPg.PAGE, "SaveButton");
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
return waitForObject(driver, properties, INV_OrderSetDetailsPg.PAGE, "SaveButton");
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
ObjectRepository.updateRepository(INV_OrderSetDetailsPg.PAGE, "CancelButton");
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
return waitForObject(driver, properties, INV_OrderSetDetailsPg.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_OrderSetDetailsPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetDetailsPg [OSNameTextBox]";
if (verifyPresent_OSNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetDetailsPg [EffectiveFromYTextBox]";
if (verifyPresent_EffectiveFromYTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetDetailsPg [EffectiveFromMTextBox]";
if (verifyPresent_EffectiveFromMTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetDetailsPg [EffectiveFromDTextBox]";
if (verifyPresent_EffectiveFromDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetDetailsPg [SafetyStockLevelTextBox]";
if (verifyPresent_SafetyStockLevelTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetDetailsPg [SafetyStockMaximumMeasureDropDown]";
if (verifyPresent_SafetyStockMaximumMeasureDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetDetailsPg [UOMDropDown]";
if (verifyPresent_UOMDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetDetailsPg [InventoryGroupLink]";
if (verifyPresent_InventoryGroupLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetDetailsPg [MaxStockLevelTextBox]";
if (verifyPresent_MaxStockLevelTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetDetailsPg [RemoveCIButton]";
if (verifyPresent_RemoveCIButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetDetailsPg [AddCIButton]";
if (verifyPresent_AddCIButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetDetailsPg [CITableWebElement]";
if (verifyPresent_CITableWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetDetailsPg [RemoveHPButton]";
if (verifyPresent_RemoveHPButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetDetailsPg [AddHPButton]";
if (verifyPresent_AddHPButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetDetailsPg [HPTableWebElement]";
if (verifyPresent_HPTableWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetDetailsPg [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_OrderSetDetailsPg [CancelButton]";
if (verifyPresent_CancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
