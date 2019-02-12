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

public class INV_SupplierMntnInfoPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_SupplierMntnInfoPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_SupplierMntnInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_SupplierMntnInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SupplierCodeTextBox")
private WebElement SupplierCodeTextBox;

@SearchWith (inPage = INV_SupplierMntnInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SupplierNameTextBox")
private WebElement SupplierNameTextBox;

@SearchWith (inPage = INV_SupplierMntnInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SupplierTypeDropDown")
private WebElement SupplierTypeDropDown;

@SearchWith (inPage = INV_SupplierMntnInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StatusLabel")
private WebElement StatusLabel;

@SearchWith (inPage = INV_SupplierMntnInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EffectiveFromYTextBox")
private WebElement EffectiveFromYTextBox;

@SearchWith (inPage = INV_SupplierMntnInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EffectiveFromMTextBox")
private WebElement EffectiveFromMTextBox;

@SearchWith (inPage = INV_SupplierMntnInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EffectiveFromDTextBox")
private WebElement EffectiveFromDTextBox;

@SearchWith (inPage = INV_SupplierMntnInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UpdateAddressButton")
private WebElement UpdateAddressButton;

@SearchWith (inPage = INV_SupplierMntnInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeleteAddressButton")
private WebElement DeleteAddressButton;

@SearchWith (inPage = INV_SupplierMntnInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddNewAddressButton")
private WebElement AddNewAddressButton;

@SearchWith (inPage = INV_SupplierMntnInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddressTableWebElement")
private WebElement AddressTableWebElement;

@SearchWith (inPage = INV_SupplierMntnInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UpdateContactButton")
private WebElement UpdateContactButton;

@SearchWith (inPage = INV_SupplierMntnInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeleteContactButton")
private WebElement DeleteContactButton;

@SearchWith (inPage = INV_SupplierMntnInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddNewContactButton")
private WebElement AddNewContactButton;

@SearchWith (inPage = INV_SupplierMntnInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContactTableWebElement")
private WebElement ContactTableWebElement;

@SearchWith (inPage = INV_SupplierMntnInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = INV_SupplierMntnInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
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
ObjectRepository.updateRepository(INV_SupplierMntnInfoPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_SupplierMntnInfoPg.PAGE, "PageTitleLabel");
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

public void fill_SupplierCodeTextBox(String expectedValue, long millis) throws Exception {
SupplierCodeTextBox.clear();
if(expectedValue.trim().length()>0){
SupplierCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SupplierCodeTextBox(Properties properties){
SupplierCodeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SupplierCodeTextBox(Properties properties){
SupplierCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SupplierCodeTextBox(){
return SupplierCodeTextBox.getAttribute("value");
}

public void assertText_SupplierCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SupplierCodeTextBox.getText());
}

public boolean verifyText_SupplierCodeTextBox(String expectedValue){
if(SupplierCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SupplierCodeTextBox(String attributeName, String expectedValue){
if(SupplierCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SupplierCodeTextBox(WebDriver driver, Properties properties){
if (getElement_SupplierCodeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SupplierMntnInfoPg.PAGE, "SupplierCodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SupplierCodeTextBox(driver, properties)==null) return null;
}
SupplierCodeTextBox.isDisplayed();
return SupplierCodeTextBox;
}

public WebElement verifyEnabled_SupplierCodeTextBox(Properties properties) throws Exception {
try{
SupplierCodeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SupplierCodeTextBox.isEnabled()) {
throw new Exception("SupplierCodeTextBox is not Enabled");
}
return SupplierCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SupplierCodeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SupplierMntnInfoPg.PAGE, "SupplierCodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SupplierCodeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SupplierCodeTextBox).perform();
SupplierCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_SupplierNameTextBox(String expectedValue, long millis) throws Exception {
SupplierNameTextBox.clear();
if(expectedValue.trim().length()>0){
SupplierNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SupplierNameTextBox(Properties properties){
SupplierNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SupplierNameTextBox(Properties properties){
SupplierNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SupplierNameTextBox(){
return SupplierNameTextBox.getAttribute("value");
}

public void assertText_SupplierNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SupplierNameTextBox.getText());
}

public boolean verifyText_SupplierNameTextBox(String expectedValue){
if(SupplierNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SupplierNameTextBox(String attributeName, String expectedValue){
if(SupplierNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SupplierNameTextBox(WebDriver driver, Properties properties){
if (getElement_SupplierNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SupplierMntnInfoPg.PAGE, "SupplierNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SupplierNameTextBox(driver, properties)==null) return null;
}
SupplierNameTextBox.isDisplayed();
return SupplierNameTextBox;
}

public WebElement verifyEnabled_SupplierNameTextBox(Properties properties) throws Exception {
try{
SupplierNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SupplierNameTextBox.isEnabled()) {
throw new Exception("SupplierNameTextBox is not Enabled");
}
return SupplierNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SupplierNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SupplierMntnInfoPg.PAGE, "SupplierNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SupplierNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SupplierNameTextBox).perform();
SupplierNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SupplierTypeDropDown(String attributeName, String expectedValue){
if(SupplierTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SupplierTypeDropDown(WebDriver driver, Properties properties){
if (getElement_SupplierTypeDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SupplierMntnInfoPg.PAGE, "SupplierTypeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SupplierTypeDropDown(driver, properties)==null) return null;
}
SupplierTypeDropDown.isDisplayed();
return SupplierTypeDropDown;
}

public WebElement verifyEnabled_SupplierTypeDropDown(Properties properties) throws Exception {
try{
SupplierTypeDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SupplierTypeDropDown.isEnabled()) {
throw new Exception("SupplierTypeDropDown is not Enabled");
}
return SupplierTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SupplierTypeDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SupplierMntnInfoPg.PAGE, "SupplierTypeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SupplierTypeDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (SupplierTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_SupplierTypeDropDown(String inputdata, Properties properties){
new Select (SupplierTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_SupplierTypeDropDown(){
return new Select (SupplierTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_SupplierTypeDropDown(){
return new Select (SupplierTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_StatusLabel(Properties properties){
StatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StatusLabel).click(StatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StatusLabel(){
return StatusLabel.getText();
}

public void assertText_StatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, StatusLabel.getText());
}

public boolean verifyText_StatusLabel(String expectedValue){
if(StatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StatusLabel(String attributeName, String expectedValue){
if(StatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StatusLabel(WebDriver driver, Properties properties){
if (getElement_StatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SupplierMntnInfoPg.PAGE, "StatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StatusLabel(driver, properties)==null) return null;
}
StatusLabel.isDisplayed();
return StatusLabel;
}

public WebElement verifyEnabled_StatusLabel(Properties properties) throws Exception {
try{
StatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StatusLabel.isEnabled()) {
throw new Exception("StatusLabel is not Enabled");
}
return StatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SupplierMntnInfoPg.PAGE, "StatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StatusLabel).perform();
StatusLabel.click();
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
ObjectRepository.updateRepository(INV_SupplierMntnInfoPg.PAGE, "EffectiveFromYTextBox");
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
return waitForObject(driver, properties, INV_SupplierMntnInfoPg.PAGE, "EffectiveFromYTextBox");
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
ObjectRepository.updateRepository(INV_SupplierMntnInfoPg.PAGE, "EffectiveFromMTextBox");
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
return waitForObject(driver, properties, INV_SupplierMntnInfoPg.PAGE, "EffectiveFromMTextBox");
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
ObjectRepository.updateRepository(INV_SupplierMntnInfoPg.PAGE, "EffectiveFromDTextBox");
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
return waitForObject(driver, properties, INV_SupplierMntnInfoPg.PAGE, "EffectiveFromDTextBox");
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

public void click_UpdateAddressButton(Properties properties){
UpdateAddressButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateAddressButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateAddressButton).click(UpdateAddressButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateAddressButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateAddressButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateAddressButton(String attributeName, String expectedValue){
if(UpdateAddressButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateAddressButton(WebDriver driver, Properties properties){
if (getElement_UpdateAddressButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SupplierMntnInfoPg.PAGE, "UpdateAddressButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UpdateAddressButton(driver, properties)==null) return null;
}
UpdateAddressButton.isDisplayed();
return UpdateAddressButton;
}

public WebElement verifyEnabled_UpdateAddressButton(Properties properties) throws Exception {
try{
UpdateAddressButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UpdateAddressButton.isEnabled()) {
throw new Exception("UpdateAddressButton is not Enabled");
}
return UpdateAddressButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UpdateAddressButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SupplierMntnInfoPg.PAGE, "UpdateAddressButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DeleteAddressButton(Properties properties){
DeleteAddressButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeleteAddressButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DeleteAddressButton).click(DeleteAddressButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeleteAddressButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeleteAddressButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeleteAddressButton(String attributeName, String expectedValue){
if(DeleteAddressButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeleteAddressButton(WebDriver driver, Properties properties){
if (getElement_DeleteAddressButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SupplierMntnInfoPg.PAGE, "DeleteAddressButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DeleteAddressButton(driver, properties)==null) return null;
}
DeleteAddressButton.isDisplayed();
return DeleteAddressButton;
}

public WebElement verifyEnabled_DeleteAddressButton(Properties properties) throws Exception {
try{
DeleteAddressButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DeleteAddressButton.isEnabled()) {
throw new Exception("DeleteAddressButton is not Enabled");
}
return DeleteAddressButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeleteAddressButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SupplierMntnInfoPg.PAGE, "DeleteAddressButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddNewAddressButton(Properties properties){
AddNewAddressButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddNewAddressButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddNewAddressButton).click(AddNewAddressButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddNewAddressButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddNewAddressButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddNewAddressButton(String attributeName, String expectedValue){
if(AddNewAddressButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddNewAddressButton(WebDriver driver, Properties properties){
if (getElement_AddNewAddressButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SupplierMntnInfoPg.PAGE, "AddNewAddressButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddNewAddressButton(driver, properties)==null) return null;
}
AddNewAddressButton.isDisplayed();
return AddNewAddressButton;
}

public WebElement verifyEnabled_AddNewAddressButton(Properties properties) throws Exception {
try{
AddNewAddressButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddNewAddressButton.isEnabled()) {
throw new Exception("AddNewAddressButton is not Enabled");
}
return AddNewAddressButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddNewAddressButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SupplierMntnInfoPg.PAGE, "AddNewAddressButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddressTableWebElement(Properties properties){
AddressTableWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddressTableWebElement(){
return AddressTableWebElement.getText();
}

public void assertText_AddressTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, AddressTableWebElement.getText());
}

public boolean verifyText_AddressTableWebElement(String expectedValue){
if(AddressTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddressTableWebElement(String attributeName, String expectedValue){
if(AddressTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressTableWebElement(WebDriver driver, Properties properties){
if (getElement_AddressTableWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SupplierMntnInfoPg.PAGE, "AddressTableWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddressTableWebElement(driver, properties)==null) return null;
}
AddressTableWebElement.isDisplayed();
return AddressTableWebElement;
}

public WebElement verifyEnabled_AddressTableWebElement(Properties properties) throws Exception {
try{
AddressTableWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddressTableWebElement.isEnabled()) {
throw new Exception("AddressTableWebElement is not Enabled");
}
return AddressTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddressTableWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SupplierMntnInfoPg.PAGE, "AddressTableWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_UpdateContactButton(Properties properties){
UpdateContactButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateContactButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateContactButton).click(UpdateContactButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateContactButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateContactButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateContactButton(String attributeName, String expectedValue){
if(UpdateContactButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateContactButton(WebDriver driver, Properties properties){
if (getElement_UpdateContactButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SupplierMntnInfoPg.PAGE, "UpdateContactButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UpdateContactButton(driver, properties)==null) return null;
}
UpdateContactButton.isDisplayed();
return UpdateContactButton;
}

public WebElement verifyEnabled_UpdateContactButton(Properties properties) throws Exception {
try{
UpdateContactButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UpdateContactButton.isEnabled()) {
throw new Exception("UpdateContactButton is not Enabled");
}
return UpdateContactButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UpdateContactButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SupplierMntnInfoPg.PAGE, "UpdateContactButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DeleteContactButton(Properties properties){
DeleteContactButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeleteContactButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DeleteContactButton).click(DeleteContactButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeleteContactButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeleteContactButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeleteContactButton(String attributeName, String expectedValue){
if(DeleteContactButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeleteContactButton(WebDriver driver, Properties properties){
if (getElement_DeleteContactButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SupplierMntnInfoPg.PAGE, "DeleteContactButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DeleteContactButton(driver, properties)==null) return null;
}
DeleteContactButton.isDisplayed();
return DeleteContactButton;
}

public WebElement verifyEnabled_DeleteContactButton(Properties properties) throws Exception {
try{
DeleteContactButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DeleteContactButton.isEnabled()) {
throw new Exception("DeleteContactButton is not Enabled");
}
return DeleteContactButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeleteContactButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SupplierMntnInfoPg.PAGE, "DeleteContactButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddNewContactButton(Properties properties){
AddNewContactButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddNewContactButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddNewContactButton).click(AddNewContactButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddNewContactButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddNewContactButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddNewContactButton(String attributeName, String expectedValue){
if(AddNewContactButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddNewContactButton(WebDriver driver, Properties properties){
if (getElement_AddNewContactButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SupplierMntnInfoPg.PAGE, "AddNewContactButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddNewContactButton(driver, properties)==null) return null;
}
AddNewContactButton.isDisplayed();
return AddNewContactButton;
}

public WebElement verifyEnabled_AddNewContactButton(Properties properties) throws Exception {
try{
AddNewContactButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddNewContactButton.isEnabled()) {
throw new Exception("AddNewContactButton is not Enabled");
}
return AddNewContactButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddNewContactButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SupplierMntnInfoPg.PAGE, "AddNewContactButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ContactTableWebElement(Properties properties){
ContactTableWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ContactTableWebElement(){
return ContactTableWebElement.getText();
}

public void assertText_ContactTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ContactTableWebElement.getText());
}

public boolean verifyText_ContactTableWebElement(String expectedValue){
if(ContactTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContactTableWebElement(String attributeName, String expectedValue){
if(ContactTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContactTableWebElement(WebDriver driver, Properties properties){
if (getElement_ContactTableWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SupplierMntnInfoPg.PAGE, "ContactTableWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContactTableWebElement(driver, properties)==null) return null;
}
ContactTableWebElement.isDisplayed();
return ContactTableWebElement;
}

public WebElement verifyEnabled_ContactTableWebElement(Properties properties) throws Exception {
try{
ContactTableWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContactTableWebElement.isEnabled()) {
throw new Exception("ContactTableWebElement is not Enabled");
}
return ContactTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContactTableWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SupplierMntnInfoPg.PAGE, "ContactTableWebElement");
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
ObjectRepository.updateRepository(INV_SupplierMntnInfoPg.PAGE, "SaveButton");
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
return waitForObject(driver, properties, INV_SupplierMntnInfoPg.PAGE, "SaveButton");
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
ObjectRepository.updateRepository(INV_SupplierMntnInfoPg.PAGE, "CancelButton");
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
return waitForObject(driver, properties, INV_SupplierMntnInfoPg.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_SupplierMntnInfoPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SupplierMntnInfoPg [SupplierCodeTextBox]";
if (verifyPresent_SupplierCodeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SupplierMntnInfoPg [SupplierNameTextBox]";
if (verifyPresent_SupplierNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SupplierMntnInfoPg [SupplierTypeDropDown]";
if (verifyPresent_SupplierTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SupplierMntnInfoPg [StatusLabel]";
if (verifyPresent_StatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SupplierMntnInfoPg [EffectiveFromYTextBox]";
if (verifyPresent_EffectiveFromYTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SupplierMntnInfoPg [EffectiveFromMTextBox]";
if (verifyPresent_EffectiveFromMTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SupplierMntnInfoPg [EffectiveFromDTextBox]";
if (verifyPresent_EffectiveFromDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SupplierMntnInfoPg [UpdateAddressButton]";
if (verifyPresent_UpdateAddressButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SupplierMntnInfoPg [DeleteAddressButton]";
if (verifyPresent_DeleteAddressButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SupplierMntnInfoPg [AddNewAddressButton]";
if (verifyPresent_AddNewAddressButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SupplierMntnInfoPg [UpdateContactButton]";
if (verifyPresent_UpdateContactButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SupplierMntnInfoPg [DeleteContactButton]";
if (verifyPresent_DeleteContactButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SupplierMntnInfoPg [AddNewContactButton]";
if (verifyPresent_AddNewContactButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SupplierMntnInfoPg [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SupplierMntnInfoPg [CancelButton]";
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
