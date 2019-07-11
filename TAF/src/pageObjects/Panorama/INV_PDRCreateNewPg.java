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

public class INV_PDRCreateNewPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_PDRCreateNewPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_PDRCreateNewPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_PDRCreateNewPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequestorDropDown")
private WebElement RequestorDropDown;

@SearchWith (inPage = INV_PDRCreateNewPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequestorContactNameTextBox")
private WebElement RequestorContactNameTextBox;

@SearchWith (inPage = INV_PDRCreateNewPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequestorPhoneAreaTextBox")
private WebElement RequestorPhoneAreaTextBox;

@SearchWith (inPage = INV_PDRCreateNewPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequestorPhone1TextBox")
private WebElement RequestorPhone1TextBox;

@SearchWith (inPage = INV_PDRCreateNewPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequestorPhone2TextBox")
private WebElement RequestorPhone2TextBox;

@SearchWith (inPage = INV_PDRCreateNewPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeliveryDateYTextBox")
private WebElement DeliveryDateYTextBox;

@SearchWith (inPage = INV_PDRCreateNewPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeliveryDateMTextBox")
private WebElement DeliveryDateMTextBox;

@SearchWith (inPage = INV_PDRCreateNewPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeliveryDateDTextBox")
private WebElement DeliveryDateDTextBox;

@SearchWith (inPage = INV_PDRCreateNewPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipToAddressDropDown")
private WebElement ShipToAddressDropDown;

@SearchWith (inPage = INV_PDRCreateNewPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BillToAddressDropDown")
private WebElement BillToAddressDropDown;

@SearchWith (inPage = INV_PDRCreateNewPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContractNbDropDown")
private WebElement ContractNbDropDown;

@SearchWith (inPage = INV_PDRCreateNewPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelLineItemButton")
private WebElement CancelLineItemButton;

@SearchWith (inPage = INV_PDRCreateNewPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CISearchButton")
private WebElement CISearchButton;

@SearchWith (inPage = INV_PDRCreateNewPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ViewHistoryButton")
private WebElement ViewHistoryButton;

@SearchWith (inPage = INV_PDRCreateNewPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubmitButton")
private WebElement SubmitButton;

@SearchWith (inPage = INV_PDRCreateNewPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = INV_PDRCreateNewPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelPDRButton")
private WebElement CancelPDRButton;

@SearchWith (inPage = INV_PDRCreateNewPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

@SearchWith (inPage = INV_PDRCreateNewPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PrintButton")
private WebElement PrintButton;

@SearchWith (inPage = INV_PDRCreateNewPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReasonCodeCancelDropDown")
private WebElement ReasonCodeCancelDropDown;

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
ObjectRepository.updateRepository(INV_PDRCreateNewPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_PDRCreateNewPg.PAGE, "PageTitleLabel");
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

public boolean verifyAttribute_RequestorDropDown(String attributeName, String expectedValue){
if(RequestorDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequestorDropDown(WebDriver driver, Properties properties){
if (getElement_RequestorDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRCreateNewPg.PAGE, "RequestorDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RequestorDropDown(driver, properties)==null) return null;
}
RequestorDropDown.isDisplayed();
return RequestorDropDown;
}

public WebElement verifyEnabled_RequestorDropDown(Properties properties) throws Exception {
try{
RequestorDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RequestorDropDown.isEnabled()) {
throw new Exception("RequestorDropDown is not Enabled");
}
return RequestorDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequestorDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRCreateNewPg.PAGE, "RequestorDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RequestorDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (RequestorDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_RequestorDropDown(String inputdata, Properties properties){
new Select (RequestorDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_RequestorDropDown(){
return new Select (RequestorDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_RequestorDropDown(){
return new Select (RequestorDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_RequestorContactNameTextBox(String expectedValue, long millis) throws Exception {
RequestorContactNameTextBox.clear();
if(expectedValue.trim().length()>0){
RequestorContactNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RequestorContactNameTextBox(Properties properties){
RequestorContactNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequestorContactNameTextBox(Properties properties){
RequestorContactNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RequestorContactNameTextBox(){
return RequestorContactNameTextBox.getAttribute("value");
}

public void assertText_RequestorContactNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RequestorContactNameTextBox.getText());
}

public boolean verifyText_RequestorContactNameTextBox(String expectedValue){
if(RequestorContactNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequestorContactNameTextBox(String attributeName, String expectedValue){
if(RequestorContactNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequestorContactNameTextBox(WebDriver driver, Properties properties){
if (getElement_RequestorContactNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRCreateNewPg.PAGE, "RequestorContactNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RequestorContactNameTextBox(driver, properties)==null) return null;
}
RequestorContactNameTextBox.isDisplayed();
return RequestorContactNameTextBox;
}

public WebElement verifyEnabled_RequestorContactNameTextBox(Properties properties) throws Exception {
try{
RequestorContactNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RequestorContactNameTextBox.isEnabled()) {
throw new Exception("RequestorContactNameTextBox is not Enabled");
}
return RequestorContactNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequestorContactNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRCreateNewPg.PAGE, "RequestorContactNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequestorContactNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequestorContactNameTextBox).perform();
RequestorContactNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RequestorPhoneAreaTextBox(String expectedValue, long millis) throws Exception {
RequestorPhoneAreaTextBox.clear();
if(expectedValue.trim().length()>0){
RequestorPhoneAreaTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RequestorPhoneAreaTextBox(Properties properties){
RequestorPhoneAreaTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequestorPhoneAreaTextBox(Properties properties){
RequestorPhoneAreaTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RequestorPhoneAreaTextBox(){
return RequestorPhoneAreaTextBox.getAttribute("value");
}

public void assertText_RequestorPhoneAreaTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RequestorPhoneAreaTextBox.getText());
}

public boolean verifyText_RequestorPhoneAreaTextBox(String expectedValue){
if(RequestorPhoneAreaTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequestorPhoneAreaTextBox(String attributeName, String expectedValue){
if(RequestorPhoneAreaTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequestorPhoneAreaTextBox(WebDriver driver, Properties properties){
if (getElement_RequestorPhoneAreaTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRCreateNewPg.PAGE, "RequestorPhoneAreaTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RequestorPhoneAreaTextBox(driver, properties)==null) return null;
}
RequestorPhoneAreaTextBox.isDisplayed();
return RequestorPhoneAreaTextBox;
}

public WebElement verifyEnabled_RequestorPhoneAreaTextBox(Properties properties) throws Exception {
try{
RequestorPhoneAreaTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RequestorPhoneAreaTextBox.isEnabled()) {
throw new Exception("RequestorPhoneAreaTextBox is not Enabled");
}
return RequestorPhoneAreaTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequestorPhoneAreaTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRCreateNewPg.PAGE, "RequestorPhoneAreaTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequestorPhoneAreaTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequestorPhoneAreaTextBox).perform();
RequestorPhoneAreaTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RequestorPhone1TextBox(String expectedValue, long millis) throws Exception {
RequestorPhone1TextBox.clear();
if(expectedValue.trim().length()>0){
RequestorPhone1TextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RequestorPhone1TextBox(Properties properties){
RequestorPhone1TextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequestorPhone1TextBox(Properties properties){
RequestorPhone1TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RequestorPhone1TextBox(){
return RequestorPhone1TextBox.getAttribute("value");
}

public void assertText_RequestorPhone1TextBox(String expectedValue){
Assert.assertEquals(expectedValue, RequestorPhone1TextBox.getText());
}

public boolean verifyText_RequestorPhone1TextBox(String expectedValue){
if(RequestorPhone1TextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequestorPhone1TextBox(String attributeName, String expectedValue){
if(RequestorPhone1TextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequestorPhone1TextBox(WebDriver driver, Properties properties){
if (getElement_RequestorPhone1TextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRCreateNewPg.PAGE, "RequestorPhone1TextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RequestorPhone1TextBox(driver, properties)==null) return null;
}
RequestorPhone1TextBox.isDisplayed();
return RequestorPhone1TextBox;
}

public WebElement verifyEnabled_RequestorPhone1TextBox(Properties properties) throws Exception {
try{
RequestorPhone1TextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RequestorPhone1TextBox.isEnabled()) {
throw new Exception("RequestorPhone1TextBox is not Enabled");
}
return RequestorPhone1TextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequestorPhone1TextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRCreateNewPg.PAGE, "RequestorPhone1TextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequestorPhone1TextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequestorPhone1TextBox).perform();
RequestorPhone1TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RequestorPhone2TextBox(String expectedValue, long millis) throws Exception {
RequestorPhone2TextBox.clear();
if(expectedValue.trim().length()>0){
RequestorPhone2TextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RequestorPhone2TextBox(Properties properties){
RequestorPhone2TextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequestorPhone2TextBox(Properties properties){
RequestorPhone2TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RequestorPhone2TextBox(){
return RequestorPhone2TextBox.getAttribute("value");
}

public void assertText_RequestorPhone2TextBox(String expectedValue){
Assert.assertEquals(expectedValue, RequestorPhone2TextBox.getText());
}

public boolean verifyText_RequestorPhone2TextBox(String expectedValue){
if(RequestorPhone2TextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequestorPhone2TextBox(String attributeName, String expectedValue){
if(RequestorPhone2TextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequestorPhone2TextBox(WebDriver driver, Properties properties){
if (getElement_RequestorPhone2TextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRCreateNewPg.PAGE, "RequestorPhone2TextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RequestorPhone2TextBox(driver, properties)==null) return null;
}
RequestorPhone2TextBox.isDisplayed();
return RequestorPhone2TextBox;
}

public WebElement verifyEnabled_RequestorPhone2TextBox(Properties properties) throws Exception {
try{
RequestorPhone2TextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RequestorPhone2TextBox.isEnabled()) {
throw new Exception("RequestorPhone2TextBox is not Enabled");
}
return RequestorPhone2TextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequestorPhone2TextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRCreateNewPg.PAGE, "RequestorPhone2TextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequestorPhone2TextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequestorPhone2TextBox).perform();
RequestorPhone2TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DeliveryDateYTextBox(String expectedValue, long millis) throws Exception {
DeliveryDateYTextBox.clear();
if(expectedValue.trim().length()>0){
DeliveryDateYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DeliveryDateYTextBox(Properties properties){
DeliveryDateYTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeliveryDateYTextBox(Properties properties){
DeliveryDateYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DeliveryDateYTextBox(){
return DeliveryDateYTextBox.getAttribute("value");
}

public void assertText_DeliveryDateYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DeliveryDateYTextBox.getText());
}

public boolean verifyText_DeliveryDateYTextBox(String expectedValue){
if(DeliveryDateYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DeliveryDateYTextBox(String attributeName, String expectedValue){
if(DeliveryDateYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeliveryDateYTextBox(WebDriver driver, Properties properties){
if (getElement_DeliveryDateYTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRCreateNewPg.PAGE, "DeliveryDateYTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DeliveryDateYTextBox(driver, properties)==null) return null;
}
DeliveryDateYTextBox.isDisplayed();
return DeliveryDateYTextBox;
}

public WebElement verifyEnabled_DeliveryDateYTextBox(Properties properties) throws Exception {
try{
DeliveryDateYTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DeliveryDateYTextBox.isEnabled()) {
throw new Exception("DeliveryDateYTextBox is not Enabled");
}
return DeliveryDateYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeliveryDateYTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRCreateNewPg.PAGE, "DeliveryDateYTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DeliveryDateYTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DeliveryDateYTextBox).perform();
DeliveryDateYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DeliveryDateMTextBox(String expectedValue, long millis) throws Exception {
DeliveryDateMTextBox.clear();
if(expectedValue.trim().length()>0){
DeliveryDateMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DeliveryDateMTextBox(Properties properties){
DeliveryDateMTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeliveryDateMTextBox(Properties properties){
DeliveryDateMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DeliveryDateMTextBox(){
return DeliveryDateMTextBox.getAttribute("value");
}

public void assertText_DeliveryDateMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DeliveryDateMTextBox.getText());
}

public boolean verifyText_DeliveryDateMTextBox(String expectedValue){
if(DeliveryDateMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DeliveryDateMTextBox(String attributeName, String expectedValue){
if(DeliveryDateMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeliveryDateMTextBox(WebDriver driver, Properties properties){
if (getElement_DeliveryDateMTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRCreateNewPg.PAGE, "DeliveryDateMTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DeliveryDateMTextBox(driver, properties)==null) return null;
}
DeliveryDateMTextBox.isDisplayed();
return DeliveryDateMTextBox;
}

public WebElement verifyEnabled_DeliveryDateMTextBox(Properties properties) throws Exception {
try{
DeliveryDateMTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DeliveryDateMTextBox.isEnabled()) {
throw new Exception("DeliveryDateMTextBox is not Enabled");
}
return DeliveryDateMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeliveryDateMTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRCreateNewPg.PAGE, "DeliveryDateMTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DeliveryDateMTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DeliveryDateMTextBox).perform();
DeliveryDateMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DeliveryDateDTextBox(String expectedValue, long millis) throws Exception {
DeliveryDateDTextBox.clear();
if(expectedValue.trim().length()>0){
DeliveryDateDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DeliveryDateDTextBox(Properties properties){
DeliveryDateDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeliveryDateDTextBox(Properties properties){
DeliveryDateDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DeliveryDateDTextBox(){
return DeliveryDateDTextBox.getAttribute("value");
}

public void assertText_DeliveryDateDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DeliveryDateDTextBox.getText());
}

public boolean verifyText_DeliveryDateDTextBox(String expectedValue){
if(DeliveryDateDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DeliveryDateDTextBox(String attributeName, String expectedValue){
if(DeliveryDateDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeliveryDateDTextBox(WebDriver driver, Properties properties){
if (getElement_DeliveryDateDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRCreateNewPg.PAGE, "DeliveryDateDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DeliveryDateDTextBox(driver, properties)==null) return null;
}
DeliveryDateDTextBox.isDisplayed();
return DeliveryDateDTextBox;
}

public WebElement verifyEnabled_DeliveryDateDTextBox(Properties properties) throws Exception {
try{
DeliveryDateDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DeliveryDateDTextBox.isEnabled()) {
throw new Exception("DeliveryDateDTextBox is not Enabled");
}
return DeliveryDateDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeliveryDateDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRCreateNewPg.PAGE, "DeliveryDateDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DeliveryDateDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DeliveryDateDTextBox).perform();
DeliveryDateDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShipToAddressDropDown(String attributeName, String expectedValue){
if(ShipToAddressDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipToAddressDropDown(WebDriver driver, Properties properties){
if (getElement_ShipToAddressDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRCreateNewPg.PAGE, "ShipToAddressDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShipToAddressDropDown(driver, properties)==null) return null;
}
ShipToAddressDropDown.isDisplayed();
return ShipToAddressDropDown;
}

public WebElement verifyEnabled_ShipToAddressDropDown(Properties properties) throws Exception {
try{
ShipToAddressDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShipToAddressDropDown.isEnabled()) {
throw new Exception("ShipToAddressDropDown is not Enabled");
}
return ShipToAddressDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipToAddressDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRCreateNewPg.PAGE, "ShipToAddressDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ShipToAddressDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ShipToAddressDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ShipToAddressDropDown(String inputdata, Properties properties){
new Select (ShipToAddressDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ShipToAddressDropDown(){
return new Select (ShipToAddressDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ShipToAddressDropDown(){
return new Select (ShipToAddressDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_BillToAddressDropDown(String attributeName, String expectedValue){
if(BillToAddressDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BillToAddressDropDown(WebDriver driver, Properties properties){
if (getElement_BillToAddressDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRCreateNewPg.PAGE, "BillToAddressDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BillToAddressDropDown(driver, properties)==null) return null;
}
BillToAddressDropDown.isDisplayed();
return BillToAddressDropDown;
}

public WebElement verifyEnabled_BillToAddressDropDown(Properties properties) throws Exception {
try{
BillToAddressDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BillToAddressDropDown.isEnabled()) {
throw new Exception("BillToAddressDropDown is not Enabled");
}
return BillToAddressDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BillToAddressDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRCreateNewPg.PAGE, "BillToAddressDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_BillToAddressDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (BillToAddressDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_BillToAddressDropDown(String inputdata, Properties properties){
new Select (BillToAddressDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_BillToAddressDropDown(){
return new Select (BillToAddressDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_BillToAddressDropDown(){
return new Select (BillToAddressDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_ContractNbDropDown(String attributeName, String expectedValue){
if(ContractNbDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContractNbDropDown(WebDriver driver, Properties properties){
if (getElement_ContractNbDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRCreateNewPg.PAGE, "ContractNbDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContractNbDropDown(driver, properties)==null) return null;
}
ContractNbDropDown.isDisplayed();
return ContractNbDropDown;
}

public WebElement verifyEnabled_ContractNbDropDown(Properties properties) throws Exception {
try{
ContractNbDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContractNbDropDown.isEnabled()) {
throw new Exception("ContractNbDropDown is not Enabled");
}
return ContractNbDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContractNbDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRCreateNewPg.PAGE, "ContractNbDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ContractNbDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ContractNbDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ContractNbDropDown(String inputdata, Properties properties){
new Select (ContractNbDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ContractNbDropDown(){
return new Select (ContractNbDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ContractNbDropDown(){
return new Select (ContractNbDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_CancelLineItemButton(Properties properties){
CancelLineItemButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelLineItemButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancelLineItemButton).click(CancelLineItemButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelLineItemButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelLineItemButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelLineItemButton(String attributeName, String expectedValue){
if(CancelLineItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelLineItemButton(WebDriver driver, Properties properties){
if (getElement_CancelLineItemButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRCreateNewPg.PAGE, "CancelLineItemButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CancelLineItemButton(driver, properties)==null) return null;
}
CancelLineItemButton.isDisplayed();
return CancelLineItemButton;
}

public WebElement verifyEnabled_CancelLineItemButton(Properties properties) throws Exception {
try{
CancelLineItemButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CancelLineItemButton.isEnabled()) {
throw new Exception("CancelLineItemButton is not Enabled");
}
return CancelLineItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelLineItemButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRCreateNewPg.PAGE, "CancelLineItemButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CISearchButton(Properties properties){
CISearchButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CISearchButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CISearchButton).click(CISearchButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CISearchButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CISearchButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CISearchButton(String attributeName, String expectedValue){
if(CISearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CISearchButton(WebDriver driver, Properties properties){
if (getElement_CISearchButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRCreateNewPg.PAGE, "CISearchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CISearchButton(driver, properties)==null) return null;
}
CISearchButton.isDisplayed();
return CISearchButton;
}

public WebElement verifyEnabled_CISearchButton(Properties properties) throws Exception {
try{
CISearchButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CISearchButton.isEnabled()) {
throw new Exception("CISearchButton is not Enabled");
}
return CISearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CISearchButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRCreateNewPg.PAGE, "CISearchButton");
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
ObjectRepository.updateRepository(INV_PDRCreateNewPg.PAGE, "ViewHistoryButton");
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
return waitForObject(driver, properties, INV_PDRCreateNewPg.PAGE, "ViewHistoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SubmitButton(Properties properties){
SubmitButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitButton).click(SubmitButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubmitButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SubmitButton(String attributeName, String expectedValue){
if(SubmitButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitButton(WebDriver driver, Properties properties){
if (getElement_SubmitButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRCreateNewPg.PAGE, "SubmitButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SubmitButton(driver, properties)==null) return null;
}
SubmitButton.isDisplayed();
return SubmitButton;
}

public WebElement verifyEnabled_SubmitButton(Properties properties) throws Exception {
try{
SubmitButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SubmitButton.isEnabled()) {
throw new Exception("SubmitButton is not Enabled");
}
return SubmitButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubmitButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRCreateNewPg.PAGE, "SubmitButton");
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
ObjectRepository.updateRepository(INV_PDRCreateNewPg.PAGE, "SaveButton");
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
return waitForObject(driver, properties, INV_PDRCreateNewPg.PAGE, "SaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelPDRButton(Properties properties){
CancelPDRButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelPDRButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancelPDRButton).click(CancelPDRButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelPDRButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelPDRButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelPDRButton(String attributeName, String expectedValue){
if(CancelPDRButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelPDRButton(WebDriver driver, Properties properties){
if (getElement_CancelPDRButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRCreateNewPg.PAGE, "CancelPDRButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CancelPDRButton(driver, properties)==null) return null;
}
CancelPDRButton.isDisplayed();
return CancelPDRButton;
}

public WebElement verifyEnabled_CancelPDRButton(Properties properties) throws Exception {
try{
CancelPDRButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CancelPDRButton.isEnabled()) {
throw new Exception("CancelPDRButton is not Enabled");
}
return CancelPDRButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelPDRButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRCreateNewPg.PAGE, "CancelPDRButton");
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
ObjectRepository.updateRepository(INV_PDRCreateNewPg.PAGE, "CancelButton");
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
return waitForObject(driver, properties, INV_PDRCreateNewPg.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PrintButton(Properties properties){
PrintButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PrintButton).click(PrintButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintButton(String attributeName, String expectedValue){
if(PrintButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintButton(WebDriver driver, Properties properties){
if (getElement_PrintButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRCreateNewPg.PAGE, "PrintButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PrintButton(driver, properties)==null) return null;
}
PrintButton.isDisplayed();
return PrintButton;
}

public WebElement verifyEnabled_PrintButton(Properties properties) throws Exception {
try{
PrintButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PrintButton.isEnabled()) {
throw new Exception("PrintButton is not Enabled");
}
return PrintButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRCreateNewPg.PAGE, "PrintButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_ReasonCodeCancelDropDown(String attributeName, String expectedValue){
if(ReasonCodeCancelDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReasonCodeCancelDropDown(WebDriver driver, Properties properties){
if (getElement_ReasonCodeCancelDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRCreateNewPg.PAGE, "ReasonCodeCancelDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReasonCodeCancelDropDown(driver, properties)==null) return null;
}
ReasonCodeCancelDropDown.isDisplayed();
return ReasonCodeCancelDropDown;
}

public WebElement verifyEnabled_ReasonCodeCancelDropDown(Properties properties) throws Exception {
try{
ReasonCodeCancelDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReasonCodeCancelDropDown.isEnabled()) {
throw new Exception("ReasonCodeCancelDropDown is not Enabled");
}
return ReasonCodeCancelDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReasonCodeCancelDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRCreateNewPg.PAGE, "ReasonCodeCancelDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReasonCodeCancelDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ReasonCodeCancelDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ReasonCodeCancelDropDown(String inputdata, Properties properties){
new Select (ReasonCodeCancelDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ReasonCodeCancelDropDown(){
return new Select (ReasonCodeCancelDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ReasonCodeCancelDropDown(){
return new Select (ReasonCodeCancelDropDown).getFirstSelectedOption().getAttribute("value");
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_PDRCreateNewPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRCreateNewPg [RequestorDropDown]";
if (verifyPresent_RequestorDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRCreateNewPg [RequestorContactNameTextBox]";
if (verifyPresent_RequestorContactNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRCreateNewPg [RequestorPhoneAreaTextBox]";
if (verifyPresent_RequestorPhoneAreaTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRCreateNewPg [RequestorPhone1TextBox]";
if (verifyPresent_RequestorPhone1TextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRCreateNewPg [RequestorPhone2TextBox]";
if (verifyPresent_RequestorPhone2TextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRCreateNewPg [DeliveryDateYTextBox]";
if (verifyPresent_DeliveryDateYTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRCreateNewPg [DeliveryDateMTextBox]";
if (verifyPresent_DeliveryDateMTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRCreateNewPg [DeliveryDateDTextBox]";
if (verifyPresent_DeliveryDateDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRCreateNewPg [ShipToAddressDropDown]";
if (verifyPresent_ShipToAddressDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRCreateNewPg [BillToAddressDropDown]";
if (verifyPresent_BillToAddressDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRCreateNewPg [ContractNbDropDown]";
if (verifyPresent_ContractNbDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRCreateNewPg [CancelLineItemButton]";
if (verifyPresent_CancelLineItemButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRCreateNewPg [CISearchButton]";
if (verifyPresent_CISearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRCreateNewPg [ViewHistoryButton]";
if (verifyPresent_ViewHistoryButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRCreateNewPg [SubmitButton]";
if (verifyPresent_SubmitButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRCreateNewPg [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRCreateNewPg [CancelPDRButton]";
if (verifyPresent_CancelPDRButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRCreateNewPg [CancelButton]";
if (verifyPresent_CancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRCreateNewPg [PrintButton]";
if (verifyPresent_PrintButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRCreateNewPg [ReasonCodeCancelDropDown]";
if (verifyPresent_ReasonCodeCancelDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
