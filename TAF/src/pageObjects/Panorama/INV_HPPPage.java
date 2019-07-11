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

public class INV_HPPPage extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_HPPPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_HPPPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_HPPPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPCodeTextBox")
private WebElement HPCodeTextBox;

@SearchWith (inPage = INV_HPPPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPNameTextBox")
private WebElement HPNameTextBox;

@SearchWith (inPage = INV_HPPPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StatusDropDown")
private WebElement StatusDropDown;

@SearchWith (inPage = INV_HPPPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EffectiveFromYTextBox")
private WebElement EffectiveFromYTextBox;

@SearchWith (inPage = INV_HPPPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EffectiveFromMTextBox")
private WebElement EffectiveFromMTextBox;

@SearchWith (inPage = INV_HPPPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EffectiveFromDTextBox")
private WebElement EffectiveFromDTextBox;

@SearchWith (inPage = INV_HPPPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DefReplenishmentSourceDropDown")
private WebElement DefReplenishmentSourceDropDown;

@SearchWith (inPage = INV_HPPPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DefaultIncomingDeliveryFrequencyDropDown")
private WebElement DefaultIncomingDeliveryFrequencyDropDown;

@SearchWith (inPage = INV_HPPPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NextDefInDeliveryFrequencyDateYTextBox")
private WebElement NextDefInDeliveryFrequencyDateYTextBox;

@SearchWith (inPage = INV_HPPPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NextDefInDeliveryFrequencyDateMTextBox")
private WebElement NextDefInDeliveryFrequencyDateMTextBox;

@SearchWith (inPage = INV_HPPPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NextDefInDeliveryFrequencyDateDTextBox")
private WebElement NextDefInDeliveryFrequencyDateDTextBox;

@SearchWith (inPage = INV_HPPPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SystemInventoryControlDropDown")
private WebElement SystemInventoryControlDropDown;

@SearchWith (inPage = INV_HPPPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductDataTableWebElement")
private WebElement ProductDataTableWebElement;

@SearchWith (inPage = INV_HPPPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddCIButton")
private WebElement AddCIButton;

@SearchWith (inPage = INV_HPPPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddressDataTableWebElement")
private WebElement AddressDataTableWebElement;

@SearchWith (inPage = INV_HPPPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddNewAddressButton")
private WebElement AddNewAddressButton;

@SearchWith (inPage = INV_HPPPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContactDataTableWebElement")
private WebElement ContactDataTableWebElement;

@SearchWith (inPage = INV_HPPPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddNewContactButton")
private WebElement AddNewContactButton;

@SearchWith (inPage = INV_HPPPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = INV_HPPPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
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
ObjectRepository.updateRepository(INV_HPPPage.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_HPPPage.PAGE, "PageTitleLabel");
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

public void fill_HPCodeTextBox(String expectedValue, long millis) throws Exception {
HPCodeTextBox.clear();
if(expectedValue.trim().length()>0){
HPCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HPCodeTextBox(Properties properties){
HPCodeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPCodeTextBox(Properties properties){
HPCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HPCodeTextBox(){
return HPCodeTextBox.getAttribute("value");
}

public void assertText_HPCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HPCodeTextBox.getText());
}

public boolean verifyText_HPCodeTextBox(String expectedValue){
if(HPCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPCodeTextBox(String attributeName, String expectedValue){
if(HPCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPCodeTextBox(WebDriver driver, Properties properties){
if (getElement_HPCodeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPPPage.PAGE, "HPCodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPCodeTextBox(driver, properties)==null) return null;
}
HPCodeTextBox.isDisplayed();
return HPCodeTextBox;
}

public WebElement verifyEnabled_HPCodeTextBox(Properties properties) throws Exception {
try{
HPCodeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPCodeTextBox.isEnabled()) {
throw new Exception("HPCodeTextBox is not Enabled");
}
return HPCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPCodeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPPPage.PAGE, "HPCodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPCodeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HPCodeTextBox).perform();
HPCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_HPNameTextBox(String expectedValue, long millis) throws Exception {
HPNameTextBox.clear();
if(expectedValue.trim().length()>0){
HPNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HPNameTextBox(Properties properties){
HPNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPNameTextBox(Properties properties){
HPNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HPNameTextBox(){
return HPNameTextBox.getAttribute("value");
}

public void assertText_HPNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HPNameTextBox.getText());
}

public boolean verifyText_HPNameTextBox(String expectedValue){
if(HPNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPNameTextBox(String attributeName, String expectedValue){
if(HPNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPNameTextBox(WebDriver driver, Properties properties){
if (getElement_HPNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPPPage.PAGE, "HPNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPNameTextBox(driver, properties)==null) return null;
}
HPNameTextBox.isDisplayed();
return HPNameTextBox;
}

public WebElement verifyEnabled_HPNameTextBox(Properties properties) throws Exception {
try{
HPNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPNameTextBox.isEnabled()) {
throw new Exception("HPNameTextBox is not Enabled");
}
return HPNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPPPage.PAGE, "HPNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HPNameTextBox).perform();
HPNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_StatusDropDown(String attributeName, String expectedValue){
if(StatusDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StatusDropDown(WebDriver driver, Properties properties){
if (getElement_StatusDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPPPage.PAGE, "StatusDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StatusDropDown(driver, properties)==null) return null;
}
StatusDropDown.isDisplayed();
return StatusDropDown;
}

public WebElement verifyEnabled_StatusDropDown(Properties properties) throws Exception {
try{
StatusDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StatusDropDown.isEnabled()) {
throw new Exception("StatusDropDown is not Enabled");
}
return StatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StatusDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPPPage.PAGE, "StatusDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_StatusDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (StatusDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_StatusDropDown(String inputdata, Properties properties){
new Select (StatusDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_StatusDropDown(){
return new Select (StatusDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_StatusDropDown(){
return new Select (StatusDropDown).getFirstSelectedOption().getAttribute("value");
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
ObjectRepository.updateRepository(INV_HPPPage.PAGE, "EffectiveFromYTextBox");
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
return waitForObject(driver, properties, INV_HPPPage.PAGE, "EffectiveFromYTextBox");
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
ObjectRepository.updateRepository(INV_HPPPage.PAGE, "EffectiveFromMTextBox");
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
return waitForObject(driver, properties, INV_HPPPage.PAGE, "EffectiveFromMTextBox");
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
ObjectRepository.updateRepository(INV_HPPPage.PAGE, "EffectiveFromDTextBox");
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
return waitForObject(driver, properties, INV_HPPPage.PAGE, "EffectiveFromDTextBox");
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

public boolean verifyAttribute_DefReplenishmentSourceDropDown(String attributeName, String expectedValue){
if(DefReplenishmentSourceDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DefReplenishmentSourceDropDown(WebDriver driver, Properties properties){
if (getElement_DefReplenishmentSourceDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPPPage.PAGE, "DefReplenishmentSourceDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DefReplenishmentSourceDropDown(driver, properties)==null) return null;
}
DefReplenishmentSourceDropDown.isDisplayed();
return DefReplenishmentSourceDropDown;
}

public WebElement verifyEnabled_DefReplenishmentSourceDropDown(Properties properties) throws Exception {
try{
DefReplenishmentSourceDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DefReplenishmentSourceDropDown.isEnabled()) {
throw new Exception("DefReplenishmentSourceDropDown is not Enabled");
}
return DefReplenishmentSourceDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DefReplenishmentSourceDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPPPage.PAGE, "DefReplenishmentSourceDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DefReplenishmentSourceDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (DefReplenishmentSourceDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_DefReplenishmentSourceDropDown(String inputdata, Properties properties){
new Select (DefReplenishmentSourceDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_DefReplenishmentSourceDropDown(){
return new Select (DefReplenishmentSourceDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_DefReplenishmentSourceDropDown(){
return new Select (DefReplenishmentSourceDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_DefaultIncomingDeliveryFrequencyDropDown(String attributeName, String expectedValue){
if(DefaultIncomingDeliveryFrequencyDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DefaultIncomingDeliveryFrequencyDropDown(WebDriver driver, Properties properties){
if (getElement_DefaultIncomingDeliveryFrequencyDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPPPage.PAGE, "DefaultIncomingDeliveryFrequencyDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DefaultIncomingDeliveryFrequencyDropDown(driver, properties)==null) return null;
}
DefaultIncomingDeliveryFrequencyDropDown.isDisplayed();
return DefaultIncomingDeliveryFrequencyDropDown;
}

public WebElement verifyEnabled_DefaultIncomingDeliveryFrequencyDropDown(Properties properties) throws Exception {
try{
DefaultIncomingDeliveryFrequencyDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DefaultIncomingDeliveryFrequencyDropDown.isEnabled()) {
throw new Exception("DefaultIncomingDeliveryFrequencyDropDown is not Enabled");
}
return DefaultIncomingDeliveryFrequencyDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DefaultIncomingDeliveryFrequencyDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPPPage.PAGE, "DefaultIncomingDeliveryFrequencyDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DefaultIncomingDeliveryFrequencyDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (DefaultIncomingDeliveryFrequencyDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_DefaultIncomingDeliveryFrequencyDropDown(String inputdata, Properties properties){
new Select (DefaultIncomingDeliveryFrequencyDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_DefaultIncomingDeliveryFrequencyDropDown(){
return new Select (DefaultIncomingDeliveryFrequencyDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_DefaultIncomingDeliveryFrequencyDropDown(){
return new Select (DefaultIncomingDeliveryFrequencyDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_NextDefInDeliveryFrequencyDateYTextBox(String expectedValue, long millis) throws Exception {
NextDefInDeliveryFrequencyDateYTextBox.clear();
if(expectedValue.trim().length()>0){
NextDefInDeliveryFrequencyDateYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_NextDefInDeliveryFrequencyDateYTextBox(Properties properties){
NextDefInDeliveryFrequencyDateYTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextDefInDeliveryFrequencyDateYTextBox(Properties properties){
NextDefInDeliveryFrequencyDateYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NextDefInDeliveryFrequencyDateYTextBox(){
return NextDefInDeliveryFrequencyDateYTextBox.getAttribute("value");
}

public void assertText_NextDefInDeliveryFrequencyDateYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, NextDefInDeliveryFrequencyDateYTextBox.getText());
}

public boolean verifyText_NextDefInDeliveryFrequencyDateYTextBox(String expectedValue){
if(NextDefInDeliveryFrequencyDateYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NextDefInDeliveryFrequencyDateYTextBox(String attributeName, String expectedValue){
if(NextDefInDeliveryFrequencyDateYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NextDefInDeliveryFrequencyDateYTextBox(WebDriver driver, Properties properties){
if (getElement_NextDefInDeliveryFrequencyDateYTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPPPage.PAGE, "NextDefInDeliveryFrequencyDateYTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NextDefInDeliveryFrequencyDateYTextBox(driver, properties)==null) return null;
}
NextDefInDeliveryFrequencyDateYTextBox.isDisplayed();
return NextDefInDeliveryFrequencyDateYTextBox;
}

public WebElement verifyEnabled_NextDefInDeliveryFrequencyDateYTextBox(Properties properties) throws Exception {
try{
NextDefInDeliveryFrequencyDateYTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NextDefInDeliveryFrequencyDateYTextBox.isEnabled()) {
throw new Exception("NextDefInDeliveryFrequencyDateYTextBox is not Enabled");
}
return NextDefInDeliveryFrequencyDateYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NextDefInDeliveryFrequencyDateYTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPPPage.PAGE, "NextDefInDeliveryFrequencyDateYTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NextDefInDeliveryFrequencyDateYTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NextDefInDeliveryFrequencyDateYTextBox).perform();
NextDefInDeliveryFrequencyDateYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_NextDefInDeliveryFrequencyDateMTextBox(String expectedValue, long millis) throws Exception {
NextDefInDeliveryFrequencyDateMTextBox.clear();
if(expectedValue.trim().length()>0){
NextDefInDeliveryFrequencyDateMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_NextDefInDeliveryFrequencyDateMTextBox(Properties properties){
NextDefInDeliveryFrequencyDateMTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextDefInDeliveryFrequencyDateMTextBox(Properties properties){
NextDefInDeliveryFrequencyDateMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NextDefInDeliveryFrequencyDateMTextBox(){
return NextDefInDeliveryFrequencyDateMTextBox.getAttribute("value");
}

public void assertText_NextDefInDeliveryFrequencyDateMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, NextDefInDeliveryFrequencyDateMTextBox.getText());
}

public boolean verifyText_NextDefInDeliveryFrequencyDateMTextBox(String expectedValue){
if(NextDefInDeliveryFrequencyDateMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NextDefInDeliveryFrequencyDateMTextBox(String attributeName, String expectedValue){
if(NextDefInDeliveryFrequencyDateMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NextDefInDeliveryFrequencyDateMTextBox(WebDriver driver, Properties properties){
if (getElement_NextDefInDeliveryFrequencyDateMTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPPPage.PAGE, "NextDefInDeliveryFrequencyDateMTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NextDefInDeliveryFrequencyDateMTextBox(driver, properties)==null) return null;
}
NextDefInDeliveryFrequencyDateMTextBox.isDisplayed();
return NextDefInDeliveryFrequencyDateMTextBox;
}

public WebElement verifyEnabled_NextDefInDeliveryFrequencyDateMTextBox(Properties properties) throws Exception {
try{
NextDefInDeliveryFrequencyDateMTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NextDefInDeliveryFrequencyDateMTextBox.isEnabled()) {
throw new Exception("NextDefInDeliveryFrequencyDateMTextBox is not Enabled");
}
return NextDefInDeliveryFrequencyDateMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NextDefInDeliveryFrequencyDateMTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPPPage.PAGE, "NextDefInDeliveryFrequencyDateMTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NextDefInDeliveryFrequencyDateMTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NextDefInDeliveryFrequencyDateMTextBox).perform();
NextDefInDeliveryFrequencyDateMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_NextDefInDeliveryFrequencyDateDTextBox(String expectedValue, long millis) throws Exception {
NextDefInDeliveryFrequencyDateDTextBox.clear();
if(expectedValue.trim().length()>0){
NextDefInDeliveryFrequencyDateDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_NextDefInDeliveryFrequencyDateDTextBox(Properties properties){
NextDefInDeliveryFrequencyDateDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NextDefInDeliveryFrequencyDateDTextBox(Properties properties){
NextDefInDeliveryFrequencyDateDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NextDefInDeliveryFrequencyDateDTextBox(){
return NextDefInDeliveryFrequencyDateDTextBox.getAttribute("value");
}

public void assertText_NextDefInDeliveryFrequencyDateDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, NextDefInDeliveryFrequencyDateDTextBox.getText());
}

public boolean verifyText_NextDefInDeliveryFrequencyDateDTextBox(String expectedValue){
if(NextDefInDeliveryFrequencyDateDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NextDefInDeliveryFrequencyDateDTextBox(String attributeName, String expectedValue){
if(NextDefInDeliveryFrequencyDateDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NextDefInDeliveryFrequencyDateDTextBox(WebDriver driver, Properties properties){
if (getElement_NextDefInDeliveryFrequencyDateDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPPPage.PAGE, "NextDefInDeliveryFrequencyDateDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NextDefInDeliveryFrequencyDateDTextBox(driver, properties)==null) return null;
}
NextDefInDeliveryFrequencyDateDTextBox.isDisplayed();
return NextDefInDeliveryFrequencyDateDTextBox;
}

public WebElement verifyEnabled_NextDefInDeliveryFrequencyDateDTextBox(Properties properties) throws Exception {
try{
NextDefInDeliveryFrequencyDateDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NextDefInDeliveryFrequencyDateDTextBox.isEnabled()) {
throw new Exception("NextDefInDeliveryFrequencyDateDTextBox is not Enabled");
}
return NextDefInDeliveryFrequencyDateDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NextDefInDeliveryFrequencyDateDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPPPage.PAGE, "NextDefInDeliveryFrequencyDateDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NextDefInDeliveryFrequencyDateDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NextDefInDeliveryFrequencyDateDTextBox).perform();
NextDefInDeliveryFrequencyDateDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SystemInventoryControlDropDown(String attributeName, String expectedValue){
if(SystemInventoryControlDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SystemInventoryControlDropDown(WebDriver driver, Properties properties){
if (getElement_SystemInventoryControlDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPPPage.PAGE, "SystemInventoryControlDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SystemInventoryControlDropDown(driver, properties)==null) return null;
}
SystemInventoryControlDropDown.isDisplayed();
return SystemInventoryControlDropDown;
}

public WebElement verifyEnabled_SystemInventoryControlDropDown(Properties properties) throws Exception {
try{
SystemInventoryControlDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SystemInventoryControlDropDown.isEnabled()) {
throw new Exception("SystemInventoryControlDropDown is not Enabled");
}
return SystemInventoryControlDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SystemInventoryControlDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPPPage.PAGE, "SystemInventoryControlDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SystemInventoryControlDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (SystemInventoryControlDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_SystemInventoryControlDropDown(String inputdata, Properties properties){
new Select (SystemInventoryControlDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_SystemInventoryControlDropDown(){
return new Select (SystemInventoryControlDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_SystemInventoryControlDropDown(){
return new Select (SystemInventoryControlDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_ProductDataTableWebElement(Properties properties){
ProductDataTableWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProductDataTableWebElement(){
return ProductDataTableWebElement.getText();
}

public void assertText_ProductDataTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ProductDataTableWebElement.getText());
}

public boolean verifyText_ProductDataTableWebElement(String expectedValue){
if(ProductDataTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProductDataTableWebElement(String attributeName, String expectedValue){
if(ProductDataTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductDataTableWebElement(WebDriver driver, Properties properties){
if (getElement_ProductDataTableWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPPPage.PAGE, "ProductDataTableWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductDataTableWebElement(driver, properties)==null) return null;
}
ProductDataTableWebElement.isDisplayed();
return ProductDataTableWebElement;
}

public WebElement verifyEnabled_ProductDataTableWebElement(Properties properties) throws Exception {
try{
ProductDataTableWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductDataTableWebElement.isEnabled()) {
throw new Exception("ProductDataTableWebElement is not Enabled");
}
return ProductDataTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductDataTableWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPPPage.PAGE, "ProductDataTableWebElement");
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
ObjectRepository.updateRepository(INV_HPPPage.PAGE, "AddCIButton");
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
return waitForObject(driver, properties, INV_HPPPage.PAGE, "AddCIButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddressDataTableWebElement(Properties properties){
AddressDataTableWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddressDataTableWebElement(){
return AddressDataTableWebElement.getText();
}

public void assertText_AddressDataTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, AddressDataTableWebElement.getText());
}

public boolean verifyText_AddressDataTableWebElement(String expectedValue){
if(AddressDataTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddressDataTableWebElement(String attributeName, String expectedValue){
if(AddressDataTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressDataTableWebElement(WebDriver driver, Properties properties){
if (getElement_AddressDataTableWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPPPage.PAGE, "AddressDataTableWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddressDataTableWebElement(driver, properties)==null) return null;
}
AddressDataTableWebElement.isDisplayed();
return AddressDataTableWebElement;
}

public WebElement verifyEnabled_AddressDataTableWebElement(Properties properties) throws Exception {
try{
AddressDataTableWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddressDataTableWebElement.isEnabled()) {
throw new Exception("AddressDataTableWebElement is not Enabled");
}
return AddressDataTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddressDataTableWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPPPage.PAGE, "AddressDataTableWebElement");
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
ObjectRepository.updateRepository(INV_HPPPage.PAGE, "AddNewAddressButton");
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
return waitForObject(driver, properties, INV_HPPPage.PAGE, "AddNewAddressButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ContactDataTableWebElement(Properties properties){
ContactDataTableWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ContactDataTableWebElement(){
return ContactDataTableWebElement.getText();
}

public void assertText_ContactDataTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ContactDataTableWebElement.getText());
}

public boolean verifyText_ContactDataTableWebElement(String expectedValue){
if(ContactDataTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContactDataTableWebElement(String attributeName, String expectedValue){
if(ContactDataTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContactDataTableWebElement(WebDriver driver, Properties properties){
if (getElement_ContactDataTableWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPPPage.PAGE, "ContactDataTableWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContactDataTableWebElement(driver, properties)==null) return null;
}
ContactDataTableWebElement.isDisplayed();
return ContactDataTableWebElement;
}

public WebElement verifyEnabled_ContactDataTableWebElement(Properties properties) throws Exception {
try{
ContactDataTableWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContactDataTableWebElement.isEnabled()) {
throw new Exception("ContactDataTableWebElement is not Enabled");
}
return ContactDataTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContactDataTableWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPPPage.PAGE, "ContactDataTableWebElement");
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
ObjectRepository.updateRepository(INV_HPPPage.PAGE, "AddNewContactButton");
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
return waitForObject(driver, properties, INV_HPPPage.PAGE, "AddNewContactButton");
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
ObjectRepository.updateRepository(INV_HPPPage.PAGE, "SaveButton");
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
return waitForObject(driver, properties, INV_HPPPage.PAGE, "SaveButton");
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
ObjectRepository.updateRepository(INV_HPPPage.PAGE, "CancelButton");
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
return waitForObject(driver, properties, INV_HPPPage.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_HPPPage [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPPage [HPCodeTextBox]";
if (verifyPresent_HPCodeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPPage [HPNameTextBox]";
if (verifyPresent_HPNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPPage [StatusDropDown]";
if (verifyPresent_StatusDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPPage [EffectiveFromYTextBox]";
if (verifyPresent_EffectiveFromYTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPPage [EffectiveFromMTextBox]";
if (verifyPresent_EffectiveFromMTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPPage [EffectiveFromDTextBox]";
if (verifyPresent_EffectiveFromDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPPage [DefReplenishmentSourceDropDown]";
if (verifyPresent_DefReplenishmentSourceDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPPage [DefaultIncomingDeliveryFrequencyDropDown]";
if (verifyPresent_DefaultIncomingDeliveryFrequencyDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPPage [NextDefInDeliveryFrequencyDateYTextBox]";
if (verifyPresent_NextDefInDeliveryFrequencyDateYTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPPage [NextDefInDeliveryFrequencyDateMTextBox]";
if (verifyPresent_NextDefInDeliveryFrequencyDateMTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPPage [NextDefInDeliveryFrequencyDateDTextBox]";
if (verifyPresent_NextDefInDeliveryFrequencyDateDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPPage [SystemInventoryControlDropDown]";
if (verifyPresent_SystemInventoryControlDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPPage [ProductDataTableWebElement]";
if (verifyPresent_ProductDataTableWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPPage [AddCIButton]";
if (verifyPresent_AddCIButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPPage [AddressDataTableWebElement]";
if (verifyPresent_AddressDataTableWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPPage [AddNewAddressButton]";
if (verifyPresent_AddNewAddressButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPPage [ContactDataTableWebElement]";
if (verifyPresent_ContactDataTableWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPPage [AddNewContactButton]";
if (verifyPresent_AddNewContactButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPPage [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPPage [CancelButton]";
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
