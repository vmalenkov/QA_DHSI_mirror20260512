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

public class INV_CreateNewJNsPage extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_CreateNewJNsPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_CreateNewJNsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_CreateNewJNsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PostJN1Button")
private WebElement PostJN1Button;

@SearchWith (inPage = INV_CreateNewJNsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveAsDraft1Button")
private WebElement SaveAsDraft1Button;

@SearchWith (inPage = INV_CreateNewJNsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Cancel1Button")
private WebElement Cancel1Button;

@SearchWith (inPage = INV_CreateNewJNsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportingSourceLabel")
private WebElement ReportingSourceLabel;

@SearchWith (inPage = INV_CreateNewJNsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContactPersonTextBox")
private WebElement ContactPersonTextBox;

@SearchWith (inPage = INV_CreateNewJNsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SourceEmailTextBox")
private WebElement SourceEmailTextBox;

@SearchWith (inPage = INV_CreateNewJNsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SourcePhone_areaTextBox")
private WebElement SourcePhone_areaTextBox;

@SearchWith (inPage = INV_CreateNewJNsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SourcePhone_local1TextBox")
private WebElement SourcePhone_local1TextBox;

@SearchWith (inPage = INV_CreateNewJNsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SourcePhone_local2TextBox")
private WebElement SourcePhone_local2TextBox;

@SearchWith (inPage = INV_CreateNewJNsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SensitivityPriorityLabel")
private WebElement SensitivityPriorityLabel;

@SearchWith (inPage = INV_CreateNewJNsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RecipientsTOLabel")
private WebElement RecipientsTOLabel;

@SearchWith (inPage = INV_CreateNewJNsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "JrNotificationDetailsLabel")
private WebElement JrNotificationDetailsLabel;

@SearchWith (inPage = INV_CreateNewJNsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PostJN2Button")
private WebElement PostJN2Button;

@SearchWith (inPage = INV_CreateNewJNsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveAsDraft2Button")
private WebElement SaveAsDraft2Button;

@SearchWith (inPage = INV_CreateNewJNsPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Cancel2Button")
private WebElement Cancel2Button;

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
ObjectRepository.updateRepository(INV_CreateNewJNsPage.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_CreateNewJNsPage.PAGE, "PageTitleLabel");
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

public void click_PostJN1Button(Properties properties){
PostJN1Button.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PostJN1Button_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PostJN1Button).click(PostJN1Button).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PostJN1Button_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PostJN1Button);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PostJN1Button(String attributeName, String expectedValue){
if(PostJN1Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PostJN1Button(WebDriver driver, Properties properties){
if (getElement_PostJN1Button(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewJNsPage.PAGE, "PostJN1Button");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PostJN1Button(driver, properties)==null) return null;
}
PostJN1Button.isDisplayed();
return PostJN1Button;
}

public WebElement verifyEnabled_PostJN1Button(Properties properties) throws Exception {
try{
PostJN1Button.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PostJN1Button.isEnabled()) {
throw new Exception("PostJN1Button is not Enabled");
}
return PostJN1Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PostJN1Button(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewJNsPage.PAGE, "PostJN1Button");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveAsDraft1Button(Properties properties){
SaveAsDraft1Button.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAsDraft1Button_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveAsDraft1Button).click(SaveAsDraft1Button).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAsDraft1Button_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveAsDraft1Button);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveAsDraft1Button(String attributeName, String expectedValue){
if(SaveAsDraft1Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveAsDraft1Button(WebDriver driver, Properties properties){
if (getElement_SaveAsDraft1Button(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewJNsPage.PAGE, "SaveAsDraft1Button");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveAsDraft1Button(driver, properties)==null) return null;
}
SaveAsDraft1Button.isDisplayed();
return SaveAsDraft1Button;
}

public WebElement verifyEnabled_SaveAsDraft1Button(Properties properties) throws Exception {
try{
SaveAsDraft1Button.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveAsDraft1Button.isEnabled()) {
throw new Exception("SaveAsDraft1Button is not Enabled");
}
return SaveAsDraft1Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveAsDraft1Button(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewJNsPage.PAGE, "SaveAsDraft1Button");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_Cancel1Button(Properties properties){
Cancel1Button.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Cancel1Button_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Cancel1Button).click(Cancel1Button).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Cancel1Button_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Cancel1Button);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_Cancel1Button(String attributeName, String expectedValue){
if(Cancel1Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Cancel1Button(WebDriver driver, Properties properties){
if (getElement_Cancel1Button(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewJNsPage.PAGE, "Cancel1Button");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Cancel1Button(driver, properties)==null) return null;
}
Cancel1Button.isDisplayed();
return Cancel1Button;
}

public WebElement verifyEnabled_Cancel1Button(Properties properties) throws Exception {
try{
Cancel1Button.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Cancel1Button.isEnabled()) {
throw new Exception("Cancel1Button is not Enabled");
}
return Cancel1Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Cancel1Button(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewJNsPage.PAGE, "Cancel1Button");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReportingSourceLabel(Properties properties){
ReportingSourceLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportingSourceLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportingSourceLabel).click(ReportingSourceLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportingSourceLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReportingSourceLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReportingSourceLabel(){
return ReportingSourceLabel.getText();
}

public void assertText_ReportingSourceLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReportingSourceLabel.getText());
}

public boolean verifyText_ReportingSourceLabel(String expectedValue){
if(ReportingSourceLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReportingSourceLabel(String attributeName, String expectedValue){
if(ReportingSourceLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportingSourceLabel(WebDriver driver, Properties properties){
if (getElement_ReportingSourceLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewJNsPage.PAGE, "ReportingSourceLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReportingSourceLabel(driver, properties)==null) return null;
}
ReportingSourceLabel.isDisplayed();
return ReportingSourceLabel;
}

public WebElement verifyEnabled_ReportingSourceLabel(Properties properties) throws Exception {
try{
ReportingSourceLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReportingSourceLabel.isEnabled()) {
throw new Exception("ReportingSourceLabel is not Enabled");
}
return ReportingSourceLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportingSourceLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewJNsPage.PAGE, "ReportingSourceLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReportingSourceLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportingSourceLabel).perform();
ReportingSourceLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ContactPersonTextBox(String expectedValue, long millis) throws Exception {
ContactPersonTextBox.clear();
if(expectedValue.trim().length()>0){
ContactPersonTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ContactPersonTextBox(Properties properties){
ContactPersonTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContactPersonTextBox(Properties properties){
ContactPersonTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ContactPersonTextBox(){
return ContactPersonTextBox.getAttribute("value");
}

public void assertText_ContactPersonTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ContactPersonTextBox.getText());
}

public boolean verifyText_ContactPersonTextBox(String expectedValue){
if(ContactPersonTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContactPersonTextBox(String attributeName, String expectedValue){
if(ContactPersonTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContactPersonTextBox(WebDriver driver, Properties properties){
if (getElement_ContactPersonTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewJNsPage.PAGE, "ContactPersonTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContactPersonTextBox(driver, properties)==null) return null;
}
ContactPersonTextBox.isDisplayed();
return ContactPersonTextBox;
}

public WebElement verifyEnabled_ContactPersonTextBox(Properties properties) throws Exception {
try{
ContactPersonTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContactPersonTextBox.isEnabled()) {
throw new Exception("ContactPersonTextBox is not Enabled");
}
return ContactPersonTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContactPersonTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewJNsPage.PAGE, "ContactPersonTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContactPersonTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContactPersonTextBox).perform();
ContactPersonTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_SourceEmailTextBox(String expectedValue, long millis) throws Exception {
SourceEmailTextBox.clear();
if(expectedValue.trim().length()>0){
SourceEmailTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SourceEmailTextBox(Properties properties){
SourceEmailTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SourceEmailTextBox(Properties properties){
SourceEmailTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SourceEmailTextBox(){
return SourceEmailTextBox.getAttribute("value");
}

public void assertText_SourceEmailTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SourceEmailTextBox.getText());
}

public boolean verifyText_SourceEmailTextBox(String expectedValue){
if(SourceEmailTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SourceEmailTextBox(String attributeName, String expectedValue){
if(SourceEmailTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SourceEmailTextBox(WebDriver driver, Properties properties){
if (getElement_SourceEmailTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewJNsPage.PAGE, "SourceEmailTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SourceEmailTextBox(driver, properties)==null) return null;
}
SourceEmailTextBox.isDisplayed();
return SourceEmailTextBox;
}

public WebElement verifyEnabled_SourceEmailTextBox(Properties properties) throws Exception {
try{
SourceEmailTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SourceEmailTextBox.isEnabled()) {
throw new Exception("SourceEmailTextBox is not Enabled");
}
return SourceEmailTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SourceEmailTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewJNsPage.PAGE, "SourceEmailTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SourceEmailTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SourceEmailTextBox).perform();
SourceEmailTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_SourcePhone_areaTextBox(String expectedValue, long millis) throws Exception {
SourcePhone_areaTextBox.clear();
if(expectedValue.trim().length()>0){
SourcePhone_areaTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SourcePhone_areaTextBox(Properties properties){
SourcePhone_areaTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SourcePhone_areaTextBox(Properties properties){
SourcePhone_areaTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SourcePhone_areaTextBox(){
return SourcePhone_areaTextBox.getAttribute("value");
}

public void assertText_SourcePhone_areaTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SourcePhone_areaTextBox.getText());
}

public boolean verifyText_SourcePhone_areaTextBox(String expectedValue){
if(SourcePhone_areaTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SourcePhone_areaTextBox(String attributeName, String expectedValue){
if(SourcePhone_areaTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SourcePhone_areaTextBox(WebDriver driver, Properties properties){
if (getElement_SourcePhone_areaTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewJNsPage.PAGE, "SourcePhone_areaTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SourcePhone_areaTextBox(driver, properties)==null) return null;
}
SourcePhone_areaTextBox.isDisplayed();
return SourcePhone_areaTextBox;
}

public WebElement verifyEnabled_SourcePhone_areaTextBox(Properties properties) throws Exception {
try{
SourcePhone_areaTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SourcePhone_areaTextBox.isEnabled()) {
throw new Exception("SourcePhone_areaTextBox is not Enabled");
}
return SourcePhone_areaTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SourcePhone_areaTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewJNsPage.PAGE, "SourcePhone_areaTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SourcePhone_areaTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SourcePhone_areaTextBox).perform();
SourcePhone_areaTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_SourcePhone_local1TextBox(String expectedValue, long millis) throws Exception {
SourcePhone_local1TextBox.clear();
if(expectedValue.trim().length()>0){
SourcePhone_local1TextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SourcePhone_local1TextBox(Properties properties){
SourcePhone_local1TextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SourcePhone_local1TextBox(Properties properties){
SourcePhone_local1TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SourcePhone_local1TextBox(){
return SourcePhone_local1TextBox.getAttribute("value");
}

public void assertText_SourcePhone_local1TextBox(String expectedValue){
Assert.assertEquals(expectedValue, SourcePhone_local1TextBox.getText());
}

public boolean verifyText_SourcePhone_local1TextBox(String expectedValue){
if(SourcePhone_local1TextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SourcePhone_local1TextBox(String attributeName, String expectedValue){
if(SourcePhone_local1TextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SourcePhone_local1TextBox(WebDriver driver, Properties properties){
if (getElement_SourcePhone_local1TextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewJNsPage.PAGE, "SourcePhone_local1TextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SourcePhone_local1TextBox(driver, properties)==null) return null;
}
SourcePhone_local1TextBox.isDisplayed();
return SourcePhone_local1TextBox;
}

public WebElement verifyEnabled_SourcePhone_local1TextBox(Properties properties) throws Exception {
try{
SourcePhone_local1TextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SourcePhone_local1TextBox.isEnabled()) {
throw new Exception("SourcePhone_local1TextBox is not Enabled");
}
return SourcePhone_local1TextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SourcePhone_local1TextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewJNsPage.PAGE, "SourcePhone_local1TextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SourcePhone_local1TextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SourcePhone_local1TextBox).perform();
SourcePhone_local1TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_SourcePhone_local2TextBox(String expectedValue, long millis) throws Exception {
SourcePhone_local2TextBox.clear();
if(expectedValue.trim().length()>0){
SourcePhone_local2TextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SourcePhone_local2TextBox(Properties properties){
SourcePhone_local2TextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SourcePhone_local2TextBox(Properties properties){
SourcePhone_local2TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SourcePhone_local2TextBox(){
return SourcePhone_local2TextBox.getAttribute("value");
}

public void assertText_SourcePhone_local2TextBox(String expectedValue){
Assert.assertEquals(expectedValue, SourcePhone_local2TextBox.getText());
}

public boolean verifyText_SourcePhone_local2TextBox(String expectedValue){
if(SourcePhone_local2TextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SourcePhone_local2TextBox(String attributeName, String expectedValue){
if(SourcePhone_local2TextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SourcePhone_local2TextBox(WebDriver driver, Properties properties){
if (getElement_SourcePhone_local2TextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewJNsPage.PAGE, "SourcePhone_local2TextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SourcePhone_local2TextBox(driver, properties)==null) return null;
}
SourcePhone_local2TextBox.isDisplayed();
return SourcePhone_local2TextBox;
}

public WebElement verifyEnabled_SourcePhone_local2TextBox(Properties properties) throws Exception {
try{
SourcePhone_local2TextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SourcePhone_local2TextBox.isEnabled()) {
throw new Exception("SourcePhone_local2TextBox is not Enabled");
}
return SourcePhone_local2TextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SourcePhone_local2TextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewJNsPage.PAGE, "SourcePhone_local2TextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SourcePhone_local2TextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SourcePhone_local2TextBox).perform();
SourcePhone_local2TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SensitivityPriorityLabel(Properties properties){
SensitivityPriorityLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SensitivityPriorityLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SensitivityPriorityLabel).click(SensitivityPriorityLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SensitivityPriorityLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SensitivityPriorityLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SensitivityPriorityLabel(){
return SensitivityPriorityLabel.getText();
}

public void assertText_SensitivityPriorityLabel(String expectedValue){
Assert.assertEquals(expectedValue, SensitivityPriorityLabel.getText());
}

public boolean verifyText_SensitivityPriorityLabel(String expectedValue){
if(SensitivityPriorityLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SensitivityPriorityLabel(String attributeName, String expectedValue){
if(SensitivityPriorityLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SensitivityPriorityLabel(WebDriver driver, Properties properties){
if (getElement_SensitivityPriorityLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewJNsPage.PAGE, "SensitivityPriorityLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SensitivityPriorityLabel(driver, properties)==null) return null;
}
SensitivityPriorityLabel.isDisplayed();
return SensitivityPriorityLabel;
}

public WebElement verifyEnabled_SensitivityPriorityLabel(Properties properties) throws Exception {
try{
SensitivityPriorityLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SensitivityPriorityLabel.isEnabled()) {
throw new Exception("SensitivityPriorityLabel is not Enabled");
}
return SensitivityPriorityLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SensitivityPriorityLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewJNsPage.PAGE, "SensitivityPriorityLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SensitivityPriorityLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SensitivityPriorityLabel).perform();
SensitivityPriorityLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecipientsTOLabel(Properties properties){
RecipientsTOLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecipientsTOLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RecipientsTOLabel).click(RecipientsTOLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecipientsTOLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RecipientsTOLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RecipientsTOLabel(){
return RecipientsTOLabel.getText();
}

public void assertText_RecipientsTOLabel(String expectedValue){
Assert.assertEquals(expectedValue, RecipientsTOLabel.getText());
}

public boolean verifyText_RecipientsTOLabel(String expectedValue){
if(RecipientsTOLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RecipientsTOLabel(String attributeName, String expectedValue){
if(RecipientsTOLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RecipientsTOLabel(WebDriver driver, Properties properties){
if (getElement_RecipientsTOLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewJNsPage.PAGE, "RecipientsTOLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RecipientsTOLabel(driver, properties)==null) return null;
}
RecipientsTOLabel.isDisplayed();
return RecipientsTOLabel;
}

public WebElement verifyEnabled_RecipientsTOLabel(Properties properties) throws Exception {
try{
RecipientsTOLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RecipientsTOLabel.isEnabled()) {
throw new Exception("RecipientsTOLabel is not Enabled");
}
return RecipientsTOLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RecipientsTOLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewJNsPage.PAGE, "RecipientsTOLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RecipientsTOLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RecipientsTOLabel).perform();
RecipientsTOLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_JrNotificationDetailsLabel(Properties properties){
JrNotificationDetailsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_JrNotificationDetailsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(JrNotificationDetailsLabel).click(JrNotificationDetailsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_JrNotificationDetailsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", JrNotificationDetailsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_JrNotificationDetailsLabel(){
return JrNotificationDetailsLabel.getText();
}

public void assertText_JrNotificationDetailsLabel(String expectedValue){
Assert.assertEquals(expectedValue, JrNotificationDetailsLabel.getText());
}

public boolean verifyText_JrNotificationDetailsLabel(String expectedValue){
if(JrNotificationDetailsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_JrNotificationDetailsLabel(String attributeName, String expectedValue){
if(JrNotificationDetailsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_JrNotificationDetailsLabel(WebDriver driver, Properties properties){
if (getElement_JrNotificationDetailsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewJNsPage.PAGE, "JrNotificationDetailsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_JrNotificationDetailsLabel(driver, properties)==null) return null;
}
JrNotificationDetailsLabel.isDisplayed();
return JrNotificationDetailsLabel;
}

public WebElement verifyEnabled_JrNotificationDetailsLabel(Properties properties) throws Exception {
try{
JrNotificationDetailsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!JrNotificationDetailsLabel.isEnabled()) {
throw new Exception("JrNotificationDetailsLabel is not Enabled");
}
return JrNotificationDetailsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_JrNotificationDetailsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewJNsPage.PAGE, "JrNotificationDetailsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_JrNotificationDetailsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(JrNotificationDetailsLabel).perform();
JrNotificationDetailsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PostJN2Button(Properties properties){
PostJN2Button.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PostJN2Button_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PostJN2Button).click(PostJN2Button).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PostJN2Button_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PostJN2Button);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PostJN2Button(String attributeName, String expectedValue){
if(PostJN2Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PostJN2Button(WebDriver driver, Properties properties){
if (getElement_PostJN2Button(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewJNsPage.PAGE, "PostJN2Button");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PostJN2Button(driver, properties)==null) return null;
}
PostJN2Button.isDisplayed();
return PostJN2Button;
}

public WebElement verifyEnabled_PostJN2Button(Properties properties) throws Exception {
try{
PostJN2Button.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PostJN2Button.isEnabled()) {
throw new Exception("PostJN2Button is not Enabled");
}
return PostJN2Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PostJN2Button(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewJNsPage.PAGE, "PostJN2Button");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveAsDraft2Button(Properties properties){
SaveAsDraft2Button.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAsDraft2Button_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveAsDraft2Button).click(SaveAsDraft2Button).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAsDraft2Button_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveAsDraft2Button);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveAsDraft2Button(String attributeName, String expectedValue){
if(SaveAsDraft2Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveAsDraft2Button(WebDriver driver, Properties properties){
if (getElement_SaveAsDraft2Button(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewJNsPage.PAGE, "SaveAsDraft2Button");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveAsDraft2Button(driver, properties)==null) return null;
}
SaveAsDraft2Button.isDisplayed();
return SaveAsDraft2Button;
}

public WebElement verifyEnabled_SaveAsDraft2Button(Properties properties) throws Exception {
try{
SaveAsDraft2Button.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveAsDraft2Button.isEnabled()) {
throw new Exception("SaveAsDraft2Button is not Enabled");
}
return SaveAsDraft2Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveAsDraft2Button(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewJNsPage.PAGE, "SaveAsDraft2Button");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_Cancel2Button(Properties properties){
Cancel2Button.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Cancel2Button_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Cancel2Button).click(Cancel2Button).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Cancel2Button_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Cancel2Button);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_Cancel2Button(String attributeName, String expectedValue){
if(Cancel2Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Cancel2Button(WebDriver driver, Properties properties){
if (getElement_Cancel2Button(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateNewJNsPage.PAGE, "Cancel2Button");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Cancel2Button(driver, properties)==null) return null;
}
Cancel2Button.isDisplayed();
return Cancel2Button;
}

public WebElement verifyEnabled_Cancel2Button(Properties properties) throws Exception {
try{
Cancel2Button.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Cancel2Button.isEnabled()) {
throw new Exception("Cancel2Button is not Enabled");
}
return Cancel2Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Cancel2Button(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateNewJNsPage.PAGE, "Cancel2Button");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_CreateNewJNsPage [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewJNsPage [PostJN1Button]";
if (verifyPresent_PostJN1Button(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewJNsPage [SaveAsDraft1Button]";
if (verifyPresent_SaveAsDraft1Button(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewJNsPage [Cancel1Button]";
if (verifyPresent_Cancel1Button(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewJNsPage [ReportingSourceLabel]";
if (verifyPresent_ReportingSourceLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewJNsPage [ContactPersonTextBox]";
if (verifyPresent_ContactPersonTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewJNsPage [SourceEmailTextBox]";
if (verifyPresent_SourceEmailTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewJNsPage [SourcePhone_areaTextBox]";
if (verifyPresent_SourcePhone_areaTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewJNsPage [SourcePhone_local1TextBox]";
if (verifyPresent_SourcePhone_local1TextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewJNsPage [SourcePhone_local2TextBox]";
if (verifyPresent_SourcePhone_local2TextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewJNsPage [SensitivityPriorityLabel]";
if (verifyPresent_SensitivityPriorityLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewJNsPage [RecipientsTOLabel]";
if (verifyPresent_RecipientsTOLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewJNsPage [JrNotificationDetailsLabel]";
if (verifyPresent_JrNotificationDetailsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewJNsPage [PostJN2Button]";
if (verifyPresent_PostJN2Button(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewJNsPage [SaveAsDraft2Button]";
if (verifyPresent_SaveAsDraft2Button(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateNewJNsPage [Cancel2Button]";
if (verifyPresent_Cancel2Button(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
