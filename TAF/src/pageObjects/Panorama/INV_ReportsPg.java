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

public class INV_ReportsPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_ReportsPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InventorySectionLabel")
private WebElement InventorySectionLabel;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InventoryReportsButton")
private WebElement InventoryReportsButton;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010Link")
private WebElement RO0010Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0020Link")
private WebElement RO0020Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030Link")
private WebElement RO0030Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0040Link")
private WebElement RO0040Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0050Link")
private WebElement RO0050Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0060Link")
private WebElement RO0060Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0070Link")
private WebElement RO0070Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0090Link")
private WebElement RO0090Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0100Link")
private WebElement RO0100Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0120Link")
private WebElement RO0120Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0150Link")
private WebElement RO0150Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0155Link")
private WebElement RO0155Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0158Link")
private WebElement RO0158Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0160Link")
private WebElement RO0160Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0180Link")
private WebElement RO0180Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0190Link")
private WebElement RO0190Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0200Link")
private WebElement RO0200Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0210Link")
private WebElement RO0210Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0219Link")
private WebElement RO0219Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0230Link")
private WebElement RO0230Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0260Link")
private WebElement RO0260Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0290Link")
private WebElement RO0290Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0295Link")
private WebElement RO0295Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0300Link")
private WebElement RO0300Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0315Link")
private WebElement RO0315Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0350Link")
private WebElement RO0350Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0365Link")
private WebElement RO0365Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0370Link")
private WebElement RO0370Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0374Link")
private WebElement RO0374Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0380Link")
private WebElement RO0380Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0385Link")
private WebElement RO0385Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0387Link")
private WebElement RO0387Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0390Link")
private WebElement RO0390Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0400Link")
private WebElement RO0400Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0410Link")
private WebElement RO0410Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0420Link")
private WebElement RO0420Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0430Link")
private WebElement RO0430Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0440Link")
private WebElement RO0440Link;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200ALink")
private WebElement RO9200ALink;

@SearchWith (inPage = INV_ReportsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200BLink")
private WebElement RO9200BLink;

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
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "PageTitleLabel");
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

public void click_InventorySectionLabel(Properties properties){
InventorySectionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventorySectionLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InventorySectionLabel).click(InventorySectionLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventorySectionLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InventorySectionLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InventorySectionLabel(){
return InventorySectionLabel.getText();
}

public void assertText_InventorySectionLabel(String expectedValue){
Assert.assertEquals(expectedValue, InventorySectionLabel.getText());
}

public boolean verifyText_InventorySectionLabel(String expectedValue){
if(InventorySectionLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InventorySectionLabel(String attributeName, String expectedValue){
if(InventorySectionLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InventorySectionLabel(WebDriver driver, Properties properties){
if (getElement_InventorySectionLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "InventorySectionLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InventorySectionLabel(driver, properties)==null) return null;
}
InventorySectionLabel.isDisplayed();
return InventorySectionLabel;
}

public WebElement verifyEnabled_InventorySectionLabel(Properties properties) throws Exception {
try{
InventorySectionLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InventorySectionLabel.isEnabled()) {
throw new Exception("InventorySectionLabel is not Enabled");
}
return InventorySectionLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InventorySectionLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "InventorySectionLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InventorySectionLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InventorySectionLabel).perform();
InventorySectionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryReportsButton(Properties properties){
InventoryReportsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryReportsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InventoryReportsButton).click(InventoryReportsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryReportsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InventoryReportsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_InventoryReportsButton(String attributeName, String expectedValue){
if(InventoryReportsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InventoryReportsButton(WebDriver driver, Properties properties){
if (getElement_InventoryReportsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "InventoryReportsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InventoryReportsButton(driver, properties)==null) return null;
}
InventoryReportsButton.isDisplayed();
return InventoryReportsButton;
}

public WebElement verifyEnabled_InventoryReportsButton(Properties properties) throws Exception {
try{
InventoryReportsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InventoryReportsButton.isEnabled()) {
throw new Exception("InventoryReportsButton is not Enabled");
}
return InventoryReportsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InventoryReportsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "InventoryReportsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0010Link(Properties properties){
RO0010Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0010Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010Link).click(RO0010Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0010Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0010Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0010Link(){
return RO0010Link.getText();
}

public void assertText_RO0010Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0010Link.getText());
}

public boolean verifyText_RO0010Link(String expectedValue){
if(RO0010Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0010Link(String attributeName, String expectedValue){
if(RO0010Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010Link(WebDriver driver, Properties properties){
if (getElement_RO0010Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0010Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0010Link(driver, properties)==null) return null;
}
RO0010Link.isDisplayed();
return RO0010Link;
}

public WebElement verifyEnabled_RO0010Link(Properties properties) throws Exception {
try{
RO0010Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0010Link.isEnabled()) {
throw new Exception("RO0010Link is not Enabled");
}
return RO0010Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0010Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0010Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010Link).perform();
RO0010Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0020Link(Properties properties){
RO0020Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0020Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0020Link).click(RO0020Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0020Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0020Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0020Link(){
return RO0020Link.getText();
}

public void assertText_RO0020Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0020Link.getText());
}

public boolean verifyText_RO0020Link(String expectedValue){
if(RO0020Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0020Link(String attributeName, String expectedValue){
if(RO0020Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0020Link(WebDriver driver, Properties properties){
if (getElement_RO0020Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0020Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0020Link(driver, properties)==null) return null;
}
RO0020Link.isDisplayed();
return RO0020Link;
}

public WebElement verifyEnabled_RO0020Link(Properties properties) throws Exception {
try{
RO0020Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0020Link.isEnabled()) {
throw new Exception("RO0020Link is not Enabled");
}
return RO0020Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0020Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0020Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0020Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0020Link).perform();
RO0020Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0030Link(Properties properties){
RO0030Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0030Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030Link).click(RO0030Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0030Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0030Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0030Link(){
return RO0030Link.getText();
}

public void assertText_RO0030Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0030Link.getText());
}

public boolean verifyText_RO0030Link(String expectedValue){
if(RO0030Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0030Link(String attributeName, String expectedValue){
if(RO0030Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030Link(WebDriver driver, Properties properties){
if (getElement_RO0030Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0030Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0030Link(driver, properties)==null) return null;
}
RO0030Link.isDisplayed();
return RO0030Link;
}

public WebElement verifyEnabled_RO0030Link(Properties properties) throws Exception {
try{
RO0030Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0030Link.isEnabled()) {
throw new Exception("RO0030Link is not Enabled");
}
return RO0030Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0030Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0030Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030Link).perform();
RO0030Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0040Link(Properties properties){
RO0040Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0040Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040Link).click(RO0040Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0040Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0040Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0040Link(){
return RO0040Link.getText();
}

public void assertText_RO0040Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0040Link.getText());
}

public boolean verifyText_RO0040Link(String expectedValue){
if(RO0040Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0040Link(String attributeName, String expectedValue){
if(RO0040Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040Link(WebDriver driver, Properties properties){
if (getElement_RO0040Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0040Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0040Link(driver, properties)==null) return null;
}
RO0040Link.isDisplayed();
return RO0040Link;
}

public WebElement verifyEnabled_RO0040Link(Properties properties) throws Exception {
try{
RO0040Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0040Link.isEnabled()) {
throw new Exception("RO0040Link is not Enabled");
}
return RO0040Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0040Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0040Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040Link).perform();
RO0040Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0050Link(Properties properties){
RO0050Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0050Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0050Link).click(RO0050Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0050Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0050Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0050Link(){
return RO0050Link.getText();
}

public void assertText_RO0050Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0050Link.getText());
}

public boolean verifyText_RO0050Link(String expectedValue){
if(RO0050Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0050Link(String attributeName, String expectedValue){
if(RO0050Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0050Link(WebDriver driver, Properties properties){
if (getElement_RO0050Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0050Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0050Link(driver, properties)==null) return null;
}
RO0050Link.isDisplayed();
return RO0050Link;
}

public WebElement verifyEnabled_RO0050Link(Properties properties) throws Exception {
try{
RO0050Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0050Link.isEnabled()) {
throw new Exception("RO0050Link is not Enabled");
}
return RO0050Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0050Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0050Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0050Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0050Link).perform();
RO0050Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0060Link(Properties properties){
RO0060Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0060Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0060Link).click(RO0060Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0060Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0060Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0060Link(){
return RO0060Link.getText();
}

public void assertText_RO0060Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0060Link.getText());
}

public boolean verifyText_RO0060Link(String expectedValue){
if(RO0060Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0060Link(String attributeName, String expectedValue){
if(RO0060Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060Link(WebDriver driver, Properties properties){
if (getElement_RO0060Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0060Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0060Link(driver, properties)==null) return null;
}
RO0060Link.isDisplayed();
return RO0060Link;
}

public WebElement verifyEnabled_RO0060Link(Properties properties) throws Exception {
try{
RO0060Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0060Link.isEnabled()) {
throw new Exception("RO0060Link is not Enabled");
}
return RO0060Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0060Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0060Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0060Link).perform();
RO0060Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0070Link(Properties properties){
RO0070Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0070Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0070Link).click(RO0070Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0070Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0070Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0070Link(){
return RO0070Link.getText();
}

public void assertText_RO0070Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0070Link.getText());
}

public boolean verifyText_RO0070Link(String expectedValue){
if(RO0070Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0070Link(String attributeName, String expectedValue){
if(RO0070Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0070Link(WebDriver driver, Properties properties){
if (getElement_RO0070Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0070Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0070Link(driver, properties)==null) return null;
}
RO0070Link.isDisplayed();
return RO0070Link;
}

public WebElement verifyEnabled_RO0070Link(Properties properties) throws Exception {
try{
RO0070Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0070Link.isEnabled()) {
throw new Exception("RO0070Link is not Enabled");
}
return RO0070Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0070Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0070Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0070Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0070Link).perform();
RO0070Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0090Link(Properties properties){
RO0090Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0090Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0090Link).click(RO0090Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0090Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0090Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0090Link(){
return RO0090Link.getText();
}

public void assertText_RO0090Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0090Link.getText());
}

public boolean verifyText_RO0090Link(String expectedValue){
if(RO0090Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0090Link(String attributeName, String expectedValue){
if(RO0090Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0090Link(WebDriver driver, Properties properties){
if (getElement_RO0090Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0090Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0090Link(driver, properties)==null) return null;
}
RO0090Link.isDisplayed();
return RO0090Link;
}

public WebElement verifyEnabled_RO0090Link(Properties properties) throws Exception {
try{
RO0090Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0090Link.isEnabled()) {
throw new Exception("RO0090Link is not Enabled");
}
return RO0090Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0090Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0090Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0090Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0090Link).perform();
RO0090Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0100Link(Properties properties){
RO0100Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0100Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0100Link).click(RO0100Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0100Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0100Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0100Link(){
return RO0100Link.getText();
}

public void assertText_RO0100Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0100Link.getText());
}

public boolean verifyText_RO0100Link(String expectedValue){
if(RO0100Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0100Link(String attributeName, String expectedValue){
if(RO0100Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0100Link(WebDriver driver, Properties properties){
if (getElement_RO0100Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0100Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0100Link(driver, properties)==null) return null;
}
RO0100Link.isDisplayed();
return RO0100Link;
}

public WebElement verifyEnabled_RO0100Link(Properties properties) throws Exception {
try{
RO0100Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0100Link.isEnabled()) {
throw new Exception("RO0100Link is not Enabled");
}
return RO0100Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0100Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0100Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0100Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0100Link).perform();
RO0100Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0120Link(Properties properties){
RO0120Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0120Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0120Link).click(RO0120Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0120Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0120Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0120Link(){
return RO0120Link.getText();
}

public void assertText_RO0120Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0120Link.getText());
}

public boolean verifyText_RO0120Link(String expectedValue){
if(RO0120Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0120Link(String attributeName, String expectedValue){
if(RO0120Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0120Link(WebDriver driver, Properties properties){
if (getElement_RO0120Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0120Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0120Link(driver, properties)==null) return null;
}
RO0120Link.isDisplayed();
return RO0120Link;
}

public WebElement verifyEnabled_RO0120Link(Properties properties) throws Exception {
try{
RO0120Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0120Link.isEnabled()) {
throw new Exception("RO0120Link is not Enabled");
}
return RO0120Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0120Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0120Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0120Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0120Link).perform();
RO0120Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0150Link(Properties properties){
RO0150Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0150Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150Link).click(RO0150Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0150Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0150Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0150Link(){
return RO0150Link.getText();
}

public void assertText_RO0150Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0150Link.getText());
}

public boolean verifyText_RO0150Link(String expectedValue){
if(RO0150Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0150Link(String attributeName, String expectedValue){
if(RO0150Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150Link(WebDriver driver, Properties properties){
if (getElement_RO0150Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0150Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0150Link(driver, properties)==null) return null;
}
RO0150Link.isDisplayed();
return RO0150Link;
}

public WebElement verifyEnabled_RO0150Link(Properties properties) throws Exception {
try{
RO0150Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0150Link.isEnabled()) {
throw new Exception("RO0150Link is not Enabled");
}
return RO0150Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0150Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0150Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150Link).perform();
RO0150Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0155Link(Properties properties){
RO0155Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0155Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0155Link).click(RO0155Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0155Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0155Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0155Link(){
return RO0155Link.getText();
}

public void assertText_RO0155Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0155Link.getText());
}

public boolean verifyText_RO0155Link(String expectedValue){
if(RO0155Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0155Link(String attributeName, String expectedValue){
if(RO0155Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0155Link(WebDriver driver, Properties properties){
if (getElement_RO0155Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0155Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0155Link(driver, properties)==null) return null;
}
RO0155Link.isDisplayed();
return RO0155Link;
}

public WebElement verifyEnabled_RO0155Link(Properties properties) throws Exception {
try{
RO0155Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0155Link.isEnabled()) {
throw new Exception("RO0155Link is not Enabled");
}
return RO0155Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0155Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0155Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0155Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0155Link).perform();
RO0155Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158Link(Properties properties){
RO0158Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158Link).click(RO0158Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0158Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0158Link(){
return RO0158Link.getText();
}

public void assertText_RO0158Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0158Link.getText());
}

public boolean verifyText_RO0158Link(String expectedValue){
if(RO0158Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0158Link(String attributeName, String expectedValue){
if(RO0158Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158Link(WebDriver driver, Properties properties){
if (getElement_RO0158Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0158Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0158Link(driver, properties)==null) return null;
}
RO0158Link.isDisplayed();
return RO0158Link;
}

public WebElement verifyEnabled_RO0158Link(Properties properties) throws Exception {
try{
RO0158Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0158Link.isEnabled()) {
throw new Exception("RO0158Link is not Enabled");
}
return RO0158Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0158Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0158Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158Link).perform();
RO0158Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0160Link(Properties properties){
RO0160Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0160Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0160Link).click(RO0160Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0160Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0160Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0160Link(){
return RO0160Link.getText();
}

public void assertText_RO0160Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0160Link.getText());
}

public boolean verifyText_RO0160Link(String expectedValue){
if(RO0160Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0160Link(String attributeName, String expectedValue){
if(RO0160Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0160Link(WebDriver driver, Properties properties){
if (getElement_RO0160Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0160Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0160Link(driver, properties)==null) return null;
}
RO0160Link.isDisplayed();
return RO0160Link;
}

public WebElement verifyEnabled_RO0160Link(Properties properties) throws Exception {
try{
RO0160Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0160Link.isEnabled()) {
throw new Exception("RO0160Link is not Enabled");
}
return RO0160Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0160Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0160Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0160Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0160Link).perform();
RO0160Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0180Link(Properties properties){
RO0180Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0180Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180Link).click(RO0180Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0180Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0180Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0180Link(){
return RO0180Link.getText();
}

public void assertText_RO0180Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0180Link.getText());
}

public boolean verifyText_RO0180Link(String expectedValue){
if(RO0180Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0180Link(String attributeName, String expectedValue){
if(RO0180Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180Link(WebDriver driver, Properties properties){
if (getElement_RO0180Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0180Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0180Link(driver, properties)==null) return null;
}
RO0180Link.isDisplayed();
return RO0180Link;
}

public WebElement verifyEnabled_RO0180Link(Properties properties) throws Exception {
try{
RO0180Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0180Link.isEnabled()) {
throw new Exception("RO0180Link is not Enabled");
}
return RO0180Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0180Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0180Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180Link).perform();
RO0180Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0190Link(Properties properties){
RO0190Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0190Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0190Link).click(RO0190Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0190Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0190Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0190Link(){
return RO0190Link.getText();
}

public void assertText_RO0190Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0190Link.getText());
}

public boolean verifyText_RO0190Link(String expectedValue){
if(RO0190Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0190Link(String attributeName, String expectedValue){
if(RO0190Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0190Link(WebDriver driver, Properties properties){
if (getElement_RO0190Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0190Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0190Link(driver, properties)==null) return null;
}
RO0190Link.isDisplayed();
return RO0190Link;
}

public WebElement verifyEnabled_RO0190Link(Properties properties) throws Exception {
try{
RO0190Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0190Link.isEnabled()) {
throw new Exception("RO0190Link is not Enabled");
}
return RO0190Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0190Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0190Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0190Link).perform();
RO0190Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0200Link(Properties properties){
RO0200Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0200Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0200Link).click(RO0200Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0200Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0200Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0200Link(){
return RO0200Link.getText();
}

public void assertText_RO0200Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0200Link.getText());
}

public boolean verifyText_RO0200Link(String expectedValue){
if(RO0200Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0200Link(String attributeName, String expectedValue){
if(RO0200Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0200Link(WebDriver driver, Properties properties){
if (getElement_RO0200Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0200Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0200Link(driver, properties)==null) return null;
}
RO0200Link.isDisplayed();
return RO0200Link;
}

public WebElement verifyEnabled_RO0200Link(Properties properties) throws Exception {
try{
RO0200Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0200Link.isEnabled()) {
throw new Exception("RO0200Link is not Enabled");
}
return RO0200Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0200Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0200Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0200Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0200Link).perform();
RO0200Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0210Link(Properties properties){
RO0210Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0210Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0210Link).click(RO0210Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0210Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0210Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0210Link(){
return RO0210Link.getText();
}

public void assertText_RO0210Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0210Link.getText());
}

public boolean verifyText_RO0210Link(String expectedValue){
if(RO0210Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0210Link(String attributeName, String expectedValue){
if(RO0210Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0210Link(WebDriver driver, Properties properties){
if (getElement_RO0210Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0210Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0210Link(driver, properties)==null) return null;
}
RO0210Link.isDisplayed();
return RO0210Link;
}

public WebElement verifyEnabled_RO0210Link(Properties properties) throws Exception {
try{
RO0210Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0210Link.isEnabled()) {
throw new Exception("RO0210Link is not Enabled");
}
return RO0210Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0210Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0210Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0210Link).perform();
RO0210Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0219Link(Properties properties){
RO0219Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0219Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0219Link).click(RO0219Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0219Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0219Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0219Link(){
return RO0219Link.getText();
}

public void assertText_RO0219Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0219Link.getText());
}

public boolean verifyText_RO0219Link(String expectedValue){
if(RO0219Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0219Link(String attributeName, String expectedValue){
if(RO0219Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0219Link(WebDriver driver, Properties properties){
if (getElement_RO0219Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0219Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0219Link(driver, properties)==null) return null;
}
RO0219Link.isDisplayed();
return RO0219Link;
}

public WebElement verifyEnabled_RO0219Link(Properties properties) throws Exception {
try{
RO0219Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0219Link.isEnabled()) {
throw new Exception("RO0219Link is not Enabled");
}
return RO0219Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0219Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0219Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0219Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0219Link).perform();
RO0219Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0230Link(Properties properties){
RO0230Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0230Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0230Link).click(RO0230Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0230Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0230Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0230Link(){
return RO0230Link.getText();
}

public void assertText_RO0230Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0230Link.getText());
}

public boolean verifyText_RO0230Link(String expectedValue){
if(RO0230Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0230Link(String attributeName, String expectedValue){
if(RO0230Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0230Link(WebDriver driver, Properties properties){
if (getElement_RO0230Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0230Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0230Link(driver, properties)==null) return null;
}
RO0230Link.isDisplayed();
return RO0230Link;
}

public WebElement verifyEnabled_RO0230Link(Properties properties) throws Exception {
try{
RO0230Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0230Link.isEnabled()) {
throw new Exception("RO0230Link is not Enabled");
}
return RO0230Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0230Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0230Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0230Link).perform();
RO0230Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0260Link(Properties properties){
RO0260Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0260Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0260Link).click(RO0260Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0260Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0260Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0260Link(){
return RO0260Link.getText();
}

public void assertText_RO0260Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0260Link.getText());
}

public boolean verifyText_RO0260Link(String expectedValue){
if(RO0260Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0260Link(String attributeName, String expectedValue){
if(RO0260Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0260Link(WebDriver driver, Properties properties){
if (getElement_RO0260Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0260Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0260Link(driver, properties)==null) return null;
}
RO0260Link.isDisplayed();
return RO0260Link;
}

public WebElement verifyEnabled_RO0260Link(Properties properties) throws Exception {
try{
RO0260Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0260Link.isEnabled()) {
throw new Exception("RO0260Link is not Enabled");
}
return RO0260Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0260Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0260Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0260Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0260Link).perform();
RO0260Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0290Link(Properties properties){
RO0290Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0290Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0290Link).click(RO0290Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0290Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0290Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0290Link(){
return RO0290Link.getText();
}

public void assertText_RO0290Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0290Link.getText());
}

public boolean verifyText_RO0290Link(String expectedValue){
if(RO0290Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0290Link(String attributeName, String expectedValue){
if(RO0290Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0290Link(WebDriver driver, Properties properties){
if (getElement_RO0290Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0290Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0290Link(driver, properties)==null) return null;
}
RO0290Link.isDisplayed();
return RO0290Link;
}

public WebElement verifyEnabled_RO0290Link(Properties properties) throws Exception {
try{
RO0290Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0290Link.isEnabled()) {
throw new Exception("RO0290Link is not Enabled");
}
return RO0290Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0290Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0290Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0290Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0290Link).perform();
RO0290Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0295Link(Properties properties){
RO0295Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0295Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0295Link).click(RO0295Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0295Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0295Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0295Link(){
return RO0295Link.getText();
}

public void assertText_RO0295Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0295Link.getText());
}

public boolean verifyText_RO0295Link(String expectedValue){
if(RO0295Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0295Link(String attributeName, String expectedValue){
if(RO0295Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0295Link(WebDriver driver, Properties properties){
if (getElement_RO0295Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0295Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0295Link(driver, properties)==null) return null;
}
RO0295Link.isDisplayed();
return RO0295Link;
}

public WebElement verifyEnabled_RO0295Link(Properties properties) throws Exception {
try{
RO0295Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0295Link.isEnabled()) {
throw new Exception("RO0295Link is not Enabled");
}
return RO0295Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0295Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0295Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0295Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0295Link).perform();
RO0295Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0300Link(Properties properties){
RO0300Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0300Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0300Link).click(RO0300Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0300Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0300Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0300Link(){
return RO0300Link.getText();
}

public void assertText_RO0300Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0300Link.getText());
}

public boolean verifyText_RO0300Link(String expectedValue){
if(RO0300Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0300Link(String attributeName, String expectedValue){
if(RO0300Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0300Link(WebDriver driver, Properties properties){
if (getElement_RO0300Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0300Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0300Link(driver, properties)==null) return null;
}
RO0300Link.isDisplayed();
return RO0300Link;
}

public WebElement verifyEnabled_RO0300Link(Properties properties) throws Exception {
try{
RO0300Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0300Link.isEnabled()) {
throw new Exception("RO0300Link is not Enabled");
}
return RO0300Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0300Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0300Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0300Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0300Link).perform();
RO0300Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0315Link(Properties properties){
RO0315Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0315Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315Link).click(RO0315Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0315Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0315Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0315Link(){
return RO0315Link.getText();
}

public void assertText_RO0315Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0315Link.getText());
}

public boolean verifyText_RO0315Link(String expectedValue){
if(RO0315Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0315Link(String attributeName, String expectedValue){
if(RO0315Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0315Link(WebDriver driver, Properties properties){
if (getElement_RO0315Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0315Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0315Link(driver, properties)==null) return null;
}
RO0315Link.isDisplayed();
return RO0315Link;
}

public WebElement verifyEnabled_RO0315Link(Properties properties) throws Exception {
try{
RO0315Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0315Link.isEnabled()) {
throw new Exception("RO0315Link is not Enabled");
}
return RO0315Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0315Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0315Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315Link).perform();
RO0315Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0350Link(Properties properties){
RO0350Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0350Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0350Link).click(RO0350Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0350Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0350Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0350Link(){
return RO0350Link.getText();
}

public void assertText_RO0350Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0350Link.getText());
}

public boolean verifyText_RO0350Link(String expectedValue){
if(RO0350Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0350Link(String attributeName, String expectedValue){
if(RO0350Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0350Link(WebDriver driver, Properties properties){
if (getElement_RO0350Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0350Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0350Link(driver, properties)==null) return null;
}
RO0350Link.isDisplayed();
return RO0350Link;
}

public WebElement verifyEnabled_RO0350Link(Properties properties) throws Exception {
try{
RO0350Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0350Link.isEnabled()) {
throw new Exception("RO0350Link is not Enabled");
}
return RO0350Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0350Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0350Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0350Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0350Link).perform();
RO0350Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0365Link(Properties properties){
RO0365Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0365Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0365Link).click(RO0365Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0365Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0365Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0365Link(){
return RO0365Link.getText();
}

public void assertText_RO0365Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0365Link.getText());
}

public boolean verifyText_RO0365Link(String expectedValue){
if(RO0365Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0365Link(String attributeName, String expectedValue){
if(RO0365Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0365Link(WebDriver driver, Properties properties){
if (getElement_RO0365Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0365Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0365Link(driver, properties)==null) return null;
}
RO0365Link.isDisplayed();
return RO0365Link;
}

public WebElement verifyEnabled_RO0365Link(Properties properties) throws Exception {
try{
RO0365Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0365Link.isEnabled()) {
throw new Exception("RO0365Link is not Enabled");
}
return RO0365Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0365Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0365Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0365Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0365Link).perform();
RO0365Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0370Link(Properties properties){
RO0370Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0370Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0370Link).click(RO0370Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0370Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0370Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0370Link(){
return RO0370Link.getText();
}

public void assertText_RO0370Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0370Link.getText());
}

public boolean verifyText_RO0370Link(String expectedValue){
if(RO0370Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0370Link(String attributeName, String expectedValue){
if(RO0370Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0370Link(WebDriver driver, Properties properties){
if (getElement_RO0370Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0370Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0370Link(driver, properties)==null) return null;
}
RO0370Link.isDisplayed();
return RO0370Link;
}

public WebElement verifyEnabled_RO0370Link(Properties properties) throws Exception {
try{
RO0370Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0370Link.isEnabled()) {
throw new Exception("RO0370Link is not Enabled");
}
return RO0370Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0370Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0370Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0370Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0370Link).perform();
RO0370Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0374Link(Properties properties){
RO0374Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0374Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0374Link).click(RO0374Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0374Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0374Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0374Link(){
return RO0374Link.getText();
}

public void assertText_RO0374Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0374Link.getText());
}

public boolean verifyText_RO0374Link(String expectedValue){
if(RO0374Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0374Link(String attributeName, String expectedValue){
if(RO0374Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0374Link(WebDriver driver, Properties properties){
if (getElement_RO0374Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0374Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0374Link(driver, properties)==null) return null;
}
RO0374Link.isDisplayed();
return RO0374Link;
}

public WebElement verifyEnabled_RO0374Link(Properties properties) throws Exception {
try{
RO0374Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0374Link.isEnabled()) {
throw new Exception("RO0374Link is not Enabled");
}
return RO0374Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0374Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0374Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0374Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0374Link).perform();
RO0374Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0380Link(Properties properties){
RO0380Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0380Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0380Link).click(RO0380Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0380Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0380Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0380Link(){
return RO0380Link.getText();
}

public void assertText_RO0380Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0380Link.getText());
}

public boolean verifyText_RO0380Link(String expectedValue){
if(RO0380Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0380Link(String attributeName, String expectedValue){
if(RO0380Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0380Link(WebDriver driver, Properties properties){
if (getElement_RO0380Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0380Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0380Link(driver, properties)==null) return null;
}
RO0380Link.isDisplayed();
return RO0380Link;
}

public WebElement verifyEnabled_RO0380Link(Properties properties) throws Exception {
try{
RO0380Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0380Link.isEnabled()) {
throw new Exception("RO0380Link is not Enabled");
}
return RO0380Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0380Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0380Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0380Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0380Link).perform();
RO0380Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0385Link(Properties properties){
RO0385Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0385Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0385Link).click(RO0385Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0385Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0385Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0385Link(){
return RO0385Link.getText();
}

public void assertText_RO0385Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0385Link.getText());
}

public boolean verifyText_RO0385Link(String expectedValue){
if(RO0385Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0385Link(String attributeName, String expectedValue){
if(RO0385Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0385Link(WebDriver driver, Properties properties){
if (getElement_RO0385Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0385Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0385Link(driver, properties)==null) return null;
}
RO0385Link.isDisplayed();
return RO0385Link;
}

public WebElement verifyEnabled_RO0385Link(Properties properties) throws Exception {
try{
RO0385Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0385Link.isEnabled()) {
throw new Exception("RO0385Link is not Enabled");
}
return RO0385Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0385Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0385Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0385Link).perform();
RO0385Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0387Link(Properties properties){
RO0387Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0387Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0387Link).click(RO0387Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0387Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0387Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0387Link(){
return RO0387Link.getText();
}

public void assertText_RO0387Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0387Link.getText());
}

public boolean verifyText_RO0387Link(String expectedValue){
if(RO0387Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0387Link(String attributeName, String expectedValue){
if(RO0387Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0387Link(WebDriver driver, Properties properties){
if (getElement_RO0387Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0387Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0387Link(driver, properties)==null) return null;
}
RO0387Link.isDisplayed();
return RO0387Link;
}

public WebElement verifyEnabled_RO0387Link(Properties properties) throws Exception {
try{
RO0387Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0387Link.isEnabled()) {
throw new Exception("RO0387Link is not Enabled");
}
return RO0387Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0387Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0387Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0387Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0387Link).perform();
RO0387Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0390Link(Properties properties){
RO0390Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0390Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0390Link).click(RO0390Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0390Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0390Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0390Link(){
return RO0390Link.getText();
}

public void assertText_RO0390Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0390Link.getText());
}

public boolean verifyText_RO0390Link(String expectedValue){
if(RO0390Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0390Link(String attributeName, String expectedValue){
if(RO0390Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0390Link(WebDriver driver, Properties properties){
if (getElement_RO0390Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0390Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0390Link(driver, properties)==null) return null;
}
RO0390Link.isDisplayed();
return RO0390Link;
}

public WebElement verifyEnabled_RO0390Link(Properties properties) throws Exception {
try{
RO0390Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0390Link.isEnabled()) {
throw new Exception("RO0390Link is not Enabled");
}
return RO0390Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0390Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0390Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0390Link).perform();
RO0390Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0400Link(Properties properties){
RO0400Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0400Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0400Link).click(RO0400Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0400Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0400Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0400Link(){
return RO0400Link.getText();
}

public void assertText_RO0400Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0400Link.getText());
}

public boolean verifyText_RO0400Link(String expectedValue){
if(RO0400Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0400Link(String attributeName, String expectedValue){
if(RO0400Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0400Link(WebDriver driver, Properties properties){
if (getElement_RO0400Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0400Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0400Link(driver, properties)==null) return null;
}
RO0400Link.isDisplayed();
return RO0400Link;
}

public WebElement verifyEnabled_RO0400Link(Properties properties) throws Exception {
try{
RO0400Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0400Link.isEnabled()) {
throw new Exception("RO0400Link is not Enabled");
}
return RO0400Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0400Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0400Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0400Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0400Link).perform();
RO0400Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0410Link(Properties properties){
RO0410Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0410Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0410Link).click(RO0410Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0410Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0410Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0410Link(){
return RO0410Link.getText();
}

public void assertText_RO0410Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0410Link.getText());
}

public boolean verifyText_RO0410Link(String expectedValue){
if(RO0410Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0410Link(String attributeName, String expectedValue){
if(RO0410Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0410Link(WebDriver driver, Properties properties){
if (getElement_RO0410Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0410Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0410Link(driver, properties)==null) return null;
}
RO0410Link.isDisplayed();
return RO0410Link;
}

public WebElement verifyEnabled_RO0410Link(Properties properties) throws Exception {
try{
RO0410Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0410Link.isEnabled()) {
throw new Exception("RO0410Link is not Enabled");
}
return RO0410Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0410Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0410Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0410Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0410Link).perform();
RO0410Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0420Link(Properties properties){
RO0420Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0420Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0420Link).click(RO0420Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0420Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0420Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0420Link(){
return RO0420Link.getText();
}

public void assertText_RO0420Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0420Link.getText());
}

public boolean verifyText_RO0420Link(String expectedValue){
if(RO0420Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0420Link(String attributeName, String expectedValue){
if(RO0420Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0420Link(WebDriver driver, Properties properties){
if (getElement_RO0420Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0420Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0420Link(driver, properties)==null) return null;
}
RO0420Link.isDisplayed();
return RO0420Link;
}

public WebElement verifyEnabled_RO0420Link(Properties properties) throws Exception {
try{
RO0420Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0420Link.isEnabled()) {
throw new Exception("RO0420Link is not Enabled");
}
return RO0420Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0420Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0420Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0420Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0420Link).perform();
RO0420Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0430Link(Properties properties){
RO0430Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0430Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0430Link).click(RO0430Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0430Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0430Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0430Link(){
return RO0430Link.getText();
}

public void assertText_RO0430Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0430Link.getText());
}

public boolean verifyText_RO0430Link(String expectedValue){
if(RO0430Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0430Link(String attributeName, String expectedValue){
if(RO0430Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0430Link(WebDriver driver, Properties properties){
if (getElement_RO0430Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0430Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0430Link(driver, properties)==null) return null;
}
RO0430Link.isDisplayed();
return RO0430Link;
}

public WebElement verifyEnabled_RO0430Link(Properties properties) throws Exception {
try{
RO0430Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0430Link.isEnabled()) {
throw new Exception("RO0430Link is not Enabled");
}
return RO0430Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0430Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0430Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0430Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0430Link).perform();
RO0430Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0440Link(Properties properties){
RO0440Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0440Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0440Link).click(RO0440Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0440Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0440Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0440Link(){
return RO0440Link.getText();
}

public void assertText_RO0440Link(String expectedValue){
Assert.assertEquals(expectedValue, RO0440Link.getText());
}

public boolean verifyText_RO0440Link(String expectedValue){
if(RO0440Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0440Link(String attributeName, String expectedValue){
if(RO0440Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0440Link(WebDriver driver, Properties properties){
if (getElement_RO0440Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO0440Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0440Link(driver, properties)==null) return null;
}
RO0440Link.isDisplayed();
return RO0440Link;
}

public WebElement verifyEnabled_RO0440Link(Properties properties) throws Exception {
try{
RO0440Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0440Link.isEnabled()) {
throw new Exception("RO0440Link is not Enabled");
}
return RO0440Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0440Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO0440Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0440Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0440Link).perform();
RO0440Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200ALink(Properties properties){
RO9200ALink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200ALink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200ALink).click(RO9200ALink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200ALink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO9200ALink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO9200ALink(){
return RO9200ALink.getText();
}

public void assertText_RO9200ALink(String expectedValue){
Assert.assertEquals(expectedValue, RO9200ALink.getText());
}

public boolean verifyText_RO9200ALink(String expectedValue){
if(RO9200ALink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO9200ALink(String attributeName, String expectedValue){
if(RO9200ALink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200ALink(WebDriver driver, Properties properties){
if (getElement_RO9200ALink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO9200ALink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200ALink(driver, properties)==null) return null;
}
RO9200ALink.isDisplayed();
return RO9200ALink;
}

public WebElement verifyEnabled_RO9200ALink(Properties properties) throws Exception {
try{
RO9200ALink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200ALink.isEnabled()) {
throw new Exception("RO9200ALink is not Enabled");
}
return RO9200ALink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200ALink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO9200ALink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200ALink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200ALink).perform();
RO9200ALink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BLink(Properties properties){
RO9200BLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BLink).click(RO9200BLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO9200BLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO9200BLink(){
return RO9200BLink.getText();
}

public void assertText_RO9200BLink(String expectedValue){
Assert.assertEquals(expectedValue, RO9200BLink.getText());
}

public boolean verifyText_RO9200BLink(String expectedValue){
if(RO9200BLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO9200BLink(String attributeName, String expectedValue){
if(RO9200BLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200BLink(WebDriver driver, Properties properties){
if (getElement_RO9200BLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportsPg.PAGE, "RO9200BLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200BLink(driver, properties)==null) return null;
}
RO9200BLink.isDisplayed();
return RO9200BLink;
}

public WebElement verifyEnabled_RO9200BLink(Properties properties) throws Exception {
try{
RO9200BLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200BLink.isEnabled()) {
throw new Exception("RO9200BLink is not Enabled");
}
return RO9200BLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportsPg.PAGE, "RO9200BLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200BLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BLink).perform();
RO9200BLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_ReportsPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportsPg [InventorySectionLabel]";
if (verifyPresent_InventorySectionLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportsPg [InventoryReportsButton]";
if (verifyPresent_InventoryReportsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
