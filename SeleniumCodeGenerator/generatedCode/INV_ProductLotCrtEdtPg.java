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

public class INV_ProductLotCrtEdtPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_ProductLotCrtEdtPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_ProductLotCrtEdtPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_ProductLotCrtEdtPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LotNumberTextBox")
private WebElement LotNumberTextBox;

@SearchWith (inPage = INV_ProductLotCrtEdtPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OrigExpiryDateYTextBox")
private WebElement OrigExpiryDateYTextBox;

@SearchWith (inPage = INV_ProductLotCrtEdtPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OrigExpiryDateMTextBox")
private WebElement OrigExpiryDateMTextBox;

@SearchWith (inPage = INV_ProductLotCrtEdtPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OrigExpiryDateDTextBox")
private WebElement OrigExpiryDateDTextBox;

@SearchWith (inPage = INV_ProductLotCrtEdtPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CurrentExpiryDateYTextBox")
private WebElement CurrentExpiryDateYTextBox;

@SearchWith (inPage = INV_ProductLotCrtEdtPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CurrentExpiryDateMTextBox")
private WebElement CurrentExpiryDateMTextBox;

@SearchWith (inPage = INV_ProductLotCrtEdtPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CurrentExpiryDateDTextBox")
private WebElement CurrentExpiryDateDTextBox;

@SearchWith (inPage = INV_ProductLotCrtEdtPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = INV_ProductLotCrtEdtPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AttachDocumentButton")
private WebElement AttachDocumentButton;

@SearchWith (inPage = INV_ProductLotCrtEdtPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ViewHistoryButton")
private WebElement ViewHistoryButton;

@SearchWith (inPage = INV_ProductLotCrtEdtPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PrintLotDetailsButton")
private WebElement PrintLotDetailsButton;

@SearchWith (inPage = INV_ProductLotCrtEdtPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

@SearchWith (inPage = INV_ProductLotCrtEdtPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LotTypeLabel")
private WebElement LotTypeLabel;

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
ObjectRepository.updateRepository(INV_ProductLotCrtEdtPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_ProductLotCrtEdtPg.PAGE, "PageTitleLabel");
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
ObjectRepository.updateRepository(INV_ProductLotCrtEdtPg.PAGE, "LotNumberTextBox");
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
return waitForObject(driver, properties, INV_ProductLotCrtEdtPg.PAGE, "LotNumberTextBox");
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

public void fill_OrigExpiryDateYTextBox(String expectedValue, long millis) throws Exception {
OrigExpiryDateYTextBox.clear();
if(expectedValue.trim().length()>0){
OrigExpiryDateYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OrigExpiryDateYTextBox(Properties properties){
OrigExpiryDateYTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OrigExpiryDateYTextBox(Properties properties){
OrigExpiryDateYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OrigExpiryDateYTextBox(){
return OrigExpiryDateYTextBox.getAttribute("value");
}

public void assertText_OrigExpiryDateYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OrigExpiryDateYTextBox.getText());
}

public boolean verifyText_OrigExpiryDateYTextBox(String expectedValue){
if(OrigExpiryDateYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OrigExpiryDateYTextBox(String attributeName, String expectedValue){
if(OrigExpiryDateYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OrigExpiryDateYTextBox(WebDriver driver, Properties properties){
if (getElement_OrigExpiryDateYTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProductLotCrtEdtPg.PAGE, "OrigExpiryDateYTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OrigExpiryDateYTextBox(driver, properties)==null) return null;
}
OrigExpiryDateYTextBox.isDisplayed();
return OrigExpiryDateYTextBox;
}

public WebElement verifyEnabled_OrigExpiryDateYTextBox(Properties properties) throws Exception {
try{
OrigExpiryDateYTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OrigExpiryDateYTextBox.isEnabled()) {
throw new Exception("OrigExpiryDateYTextBox is not Enabled");
}
return OrigExpiryDateYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OrigExpiryDateYTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProductLotCrtEdtPg.PAGE, "OrigExpiryDateYTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OrigExpiryDateYTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OrigExpiryDateYTextBox).perform();
OrigExpiryDateYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_OrigExpiryDateMTextBox(String expectedValue, long millis) throws Exception {
OrigExpiryDateMTextBox.clear();
if(expectedValue.trim().length()>0){
OrigExpiryDateMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OrigExpiryDateMTextBox(Properties properties){
OrigExpiryDateMTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OrigExpiryDateMTextBox(Properties properties){
OrigExpiryDateMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OrigExpiryDateMTextBox(){
return OrigExpiryDateMTextBox.getAttribute("value");
}

public void assertText_OrigExpiryDateMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OrigExpiryDateMTextBox.getText());
}

public boolean verifyText_OrigExpiryDateMTextBox(String expectedValue){
if(OrigExpiryDateMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OrigExpiryDateMTextBox(String attributeName, String expectedValue){
if(OrigExpiryDateMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OrigExpiryDateMTextBox(WebDriver driver, Properties properties){
if (getElement_OrigExpiryDateMTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProductLotCrtEdtPg.PAGE, "OrigExpiryDateMTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OrigExpiryDateMTextBox(driver, properties)==null) return null;
}
OrigExpiryDateMTextBox.isDisplayed();
return OrigExpiryDateMTextBox;
}

public WebElement verifyEnabled_OrigExpiryDateMTextBox(Properties properties) throws Exception {
try{
OrigExpiryDateMTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OrigExpiryDateMTextBox.isEnabled()) {
throw new Exception("OrigExpiryDateMTextBox is not Enabled");
}
return OrigExpiryDateMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OrigExpiryDateMTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProductLotCrtEdtPg.PAGE, "OrigExpiryDateMTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OrigExpiryDateMTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OrigExpiryDateMTextBox).perform();
OrigExpiryDateMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_OrigExpiryDateDTextBox(String expectedValue, long millis) throws Exception {
OrigExpiryDateDTextBox.clear();
if(expectedValue.trim().length()>0){
OrigExpiryDateDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OrigExpiryDateDTextBox(Properties properties){
OrigExpiryDateDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OrigExpiryDateDTextBox(Properties properties){
OrigExpiryDateDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OrigExpiryDateDTextBox(){
return OrigExpiryDateDTextBox.getAttribute("value");
}

public void assertText_OrigExpiryDateDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OrigExpiryDateDTextBox.getText());
}

public boolean verifyText_OrigExpiryDateDTextBox(String expectedValue){
if(OrigExpiryDateDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OrigExpiryDateDTextBox(String attributeName, String expectedValue){
if(OrigExpiryDateDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OrigExpiryDateDTextBox(WebDriver driver, Properties properties){
if (getElement_OrigExpiryDateDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProductLotCrtEdtPg.PAGE, "OrigExpiryDateDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OrigExpiryDateDTextBox(driver, properties)==null) return null;
}
OrigExpiryDateDTextBox.isDisplayed();
return OrigExpiryDateDTextBox;
}

public WebElement verifyEnabled_OrigExpiryDateDTextBox(Properties properties) throws Exception {
try{
OrigExpiryDateDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OrigExpiryDateDTextBox.isEnabled()) {
throw new Exception("OrigExpiryDateDTextBox is not Enabled");
}
return OrigExpiryDateDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OrigExpiryDateDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProductLotCrtEdtPg.PAGE, "OrigExpiryDateDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OrigExpiryDateDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OrigExpiryDateDTextBox).perform();
OrigExpiryDateDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CurrentExpiryDateYTextBox(String expectedValue, long millis) throws Exception {
CurrentExpiryDateYTextBox.clear();
if(expectedValue.trim().length()>0){
CurrentExpiryDateYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CurrentExpiryDateYTextBox(Properties properties){
CurrentExpiryDateYTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CurrentExpiryDateYTextBox(Properties properties){
CurrentExpiryDateYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CurrentExpiryDateYTextBox(){
return CurrentExpiryDateYTextBox.getAttribute("value");
}

public void assertText_CurrentExpiryDateYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CurrentExpiryDateYTextBox.getText());
}

public boolean verifyText_CurrentExpiryDateYTextBox(String expectedValue){
if(CurrentExpiryDateYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CurrentExpiryDateYTextBox(String attributeName, String expectedValue){
if(CurrentExpiryDateYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CurrentExpiryDateYTextBox(WebDriver driver, Properties properties){
if (getElement_CurrentExpiryDateYTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProductLotCrtEdtPg.PAGE, "CurrentExpiryDateYTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CurrentExpiryDateYTextBox(driver, properties)==null) return null;
}
CurrentExpiryDateYTextBox.isDisplayed();
return CurrentExpiryDateYTextBox;
}

public WebElement verifyEnabled_CurrentExpiryDateYTextBox(Properties properties) throws Exception {
try{
CurrentExpiryDateYTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CurrentExpiryDateYTextBox.isEnabled()) {
throw new Exception("CurrentExpiryDateYTextBox is not Enabled");
}
return CurrentExpiryDateYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CurrentExpiryDateYTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProductLotCrtEdtPg.PAGE, "CurrentExpiryDateYTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CurrentExpiryDateYTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CurrentExpiryDateYTextBox).perform();
CurrentExpiryDateYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CurrentExpiryDateMTextBox(String expectedValue, long millis) throws Exception {
CurrentExpiryDateMTextBox.clear();
if(expectedValue.trim().length()>0){
CurrentExpiryDateMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CurrentExpiryDateMTextBox(Properties properties){
CurrentExpiryDateMTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CurrentExpiryDateMTextBox(Properties properties){
CurrentExpiryDateMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CurrentExpiryDateMTextBox(){
return CurrentExpiryDateMTextBox.getAttribute("value");
}

public void assertText_CurrentExpiryDateMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CurrentExpiryDateMTextBox.getText());
}

public boolean verifyText_CurrentExpiryDateMTextBox(String expectedValue){
if(CurrentExpiryDateMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CurrentExpiryDateMTextBox(String attributeName, String expectedValue){
if(CurrentExpiryDateMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CurrentExpiryDateMTextBox(WebDriver driver, Properties properties){
if (getElement_CurrentExpiryDateMTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProductLotCrtEdtPg.PAGE, "CurrentExpiryDateMTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CurrentExpiryDateMTextBox(driver, properties)==null) return null;
}
CurrentExpiryDateMTextBox.isDisplayed();
return CurrentExpiryDateMTextBox;
}

public WebElement verifyEnabled_CurrentExpiryDateMTextBox(Properties properties) throws Exception {
try{
CurrentExpiryDateMTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CurrentExpiryDateMTextBox.isEnabled()) {
throw new Exception("CurrentExpiryDateMTextBox is not Enabled");
}
return CurrentExpiryDateMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CurrentExpiryDateMTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProductLotCrtEdtPg.PAGE, "CurrentExpiryDateMTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CurrentExpiryDateMTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CurrentExpiryDateMTextBox).perform();
CurrentExpiryDateMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CurrentExpiryDateDTextBox(String expectedValue, long millis) throws Exception {
CurrentExpiryDateDTextBox.clear();
if(expectedValue.trim().length()>0){
CurrentExpiryDateDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CurrentExpiryDateDTextBox(Properties properties){
CurrentExpiryDateDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CurrentExpiryDateDTextBox(Properties properties){
CurrentExpiryDateDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CurrentExpiryDateDTextBox(){
return CurrentExpiryDateDTextBox.getAttribute("value");
}

public void assertText_CurrentExpiryDateDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CurrentExpiryDateDTextBox.getText());
}

public boolean verifyText_CurrentExpiryDateDTextBox(String expectedValue){
if(CurrentExpiryDateDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CurrentExpiryDateDTextBox(String attributeName, String expectedValue){
if(CurrentExpiryDateDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CurrentExpiryDateDTextBox(WebDriver driver, Properties properties){
if (getElement_CurrentExpiryDateDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProductLotCrtEdtPg.PAGE, "CurrentExpiryDateDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CurrentExpiryDateDTextBox(driver, properties)==null) return null;
}
CurrentExpiryDateDTextBox.isDisplayed();
return CurrentExpiryDateDTextBox;
}

public WebElement verifyEnabled_CurrentExpiryDateDTextBox(Properties properties) throws Exception {
try{
CurrentExpiryDateDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CurrentExpiryDateDTextBox.isEnabled()) {
throw new Exception("CurrentExpiryDateDTextBox is not Enabled");
}
return CurrentExpiryDateDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CurrentExpiryDateDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProductLotCrtEdtPg.PAGE, "CurrentExpiryDateDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CurrentExpiryDateDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CurrentExpiryDateDTextBox).perform();
CurrentExpiryDateDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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
ObjectRepository.updateRepository(INV_ProductLotCrtEdtPg.PAGE, "SaveButton");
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
return waitForObject(driver, properties, INV_ProductLotCrtEdtPg.PAGE, "SaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AttachDocumentButton(Properties properties){
AttachDocumentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AttachDocumentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AttachDocumentButton).click(AttachDocumentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AttachDocumentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AttachDocumentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AttachDocumentButton(String attributeName, String expectedValue){
if(AttachDocumentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AttachDocumentButton(WebDriver driver, Properties properties){
if (getElement_AttachDocumentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProductLotCrtEdtPg.PAGE, "AttachDocumentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AttachDocumentButton(driver, properties)==null) return null;
}
AttachDocumentButton.isDisplayed();
return AttachDocumentButton;
}

public WebElement verifyEnabled_AttachDocumentButton(Properties properties) throws Exception {
try{
AttachDocumentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AttachDocumentButton.isEnabled()) {
throw new Exception("AttachDocumentButton is not Enabled");
}
return AttachDocumentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AttachDocumentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProductLotCrtEdtPg.PAGE, "AttachDocumentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ViewHistoryButton(Properties properties){
ViewHistoryButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewHistoryButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ViewHistoryButton).click(ViewHistoryButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewHistoryButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewHistoryButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewHistoryButton(String attributeName, String expectedValue){
if(ViewHistoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewHistoryButton(WebDriver driver, Properties properties){
if (getElement_ViewHistoryButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProductLotCrtEdtPg.PAGE, "ViewHistoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ViewHistoryButton(driver, properties)==null) return null;
}
ViewHistoryButton.isDisplayed();
return ViewHistoryButton;
}

public WebElement verifyEnabled_ViewHistoryButton(Properties properties) throws Exception {
try{
ViewHistoryButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ViewHistoryButton.isEnabled()) {
throw new Exception("ViewHistoryButton is not Enabled");
}
return ViewHistoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ViewHistoryButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProductLotCrtEdtPg.PAGE, "ViewHistoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PrintLotDetailsButton(Properties properties){
PrintLotDetailsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintLotDetailsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PrintLotDetailsButton).click(PrintLotDetailsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintLotDetailsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintLotDetailsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintLotDetailsButton(String attributeName, String expectedValue){
if(PrintLotDetailsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintLotDetailsButton(WebDriver driver, Properties properties){
if (getElement_PrintLotDetailsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProductLotCrtEdtPg.PAGE, "PrintLotDetailsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PrintLotDetailsButton(driver, properties)==null) return null;
}
PrintLotDetailsButton.isDisplayed();
return PrintLotDetailsButton;
}

public WebElement verifyEnabled_PrintLotDetailsButton(Properties properties) throws Exception {
try{
PrintLotDetailsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PrintLotDetailsButton.isEnabled()) {
throw new Exception("PrintLotDetailsButton is not Enabled");
}
return PrintLotDetailsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintLotDetailsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProductLotCrtEdtPg.PAGE, "PrintLotDetailsButton");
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
ObjectRepository.updateRepository(INV_ProductLotCrtEdtPg.PAGE, "CancelButton");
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
return waitForObject(driver, properties, INV_ProductLotCrtEdtPg.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_LotTypeLabel(Properties properties){
LotTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotTypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LotTypeLabel).click(LotTypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LotTypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LotTypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LotTypeLabel(){
return LotTypeLabel.getText();
}

public void assertText_LotTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, LotTypeLabel.getText());
}

public boolean verifyText_LotTypeLabel(String expectedValue){
if(LotTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LotTypeLabel(String attributeName, String expectedValue){
if(LotTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotTypeLabel(WebDriver driver, Properties properties){
if (getElement_LotTypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ProductLotCrtEdtPg.PAGE, "LotTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LotTypeLabel(driver, properties)==null) return null;
}
LotTypeLabel.isDisplayed();
return LotTypeLabel;
}

public WebElement verifyEnabled_LotTypeLabel(Properties properties) throws Exception {
try{
LotTypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LotTypeLabel.isEnabled()) {
throw new Exception("LotTypeLabel is not Enabled");
}
return LotTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LotTypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ProductLotCrtEdtPg.PAGE, "LotTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LotTypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LotTypeLabel).perform();
LotTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_ProductLotCrtEdtPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProductLotCrtEdtPg [LotNumberTextBox]";
if (verifyPresent_LotNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProductLotCrtEdtPg [CurrentExpiryDateYTextBox]";
if (verifyPresent_CurrentExpiryDateYTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProductLotCrtEdtPg [CurrentExpiryDateMTextBox]";
if (verifyPresent_CurrentExpiryDateMTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProductLotCrtEdtPg [CurrentExpiryDateDTextBox]";
if (verifyPresent_CurrentExpiryDateDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProductLotCrtEdtPg [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProductLotCrtEdtPg [AttachDocumentButton]";
if (verifyPresent_AttachDocumentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProductLotCrtEdtPg [ViewHistoryButton]";
if (verifyPresent_ViewHistoryButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProductLotCrtEdtPg [PrintLotDetailsButton]";
if (verifyPresent_PrintLotDetailsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProductLotCrtEdtPg [CancelButton]";
if (verifyPresent_CancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ProductLotCrtEdtPg [LotTypeLabel]";
if (verifyPresent_LotTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
