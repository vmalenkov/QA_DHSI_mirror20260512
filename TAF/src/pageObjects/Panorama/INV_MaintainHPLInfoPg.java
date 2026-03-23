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

public class INV_MaintainHPLInfoPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_MaintainHPLInfoPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_MaintainHPLInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_MaintainHPLInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPTextBox")
private WebElement HPTextBox;

@SearchWith (inPage = INV_MaintainHPLInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPSearchLink")
private WebElement HPSearchLink;

@SearchWith (inPage = INV_MaintainHPLInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPLCodeTextBox")
private WebElement HPLCodeTextBox;

@SearchWith (inPage = INV_MaintainHPLInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPLTypeCheckBox")
private WebElement HPLTypeCheckBox;

@SearchWith (inPage = INV_MaintainHPLInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CCCapableCheckBox")
private WebElement CCCapableCheckBox;

@SearchWith (inPage = INV_MaintainHPLInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = INV_MaintainHPLInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

@SearchWith (inPage = INV_MaintainHPLInfoPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPLink")
private WebElement HPLink;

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
ObjectRepository.updateRepository(INV_MaintainHPLInfoPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_MaintainHPLInfoPg.PAGE, "PageTitleLabel");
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

public void fill_HPTextBox(String expectedValue, long millis) throws Exception {
HPTextBox.clear();
if(expectedValue.trim().length()>0){
HPTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HPTextBox(Properties properties){
HPTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPTextBox(Properties properties){
HPTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HPTextBox(){
return HPTextBox.getAttribute("value");
}

public void assertText_HPTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HPTextBox.getText());
}

public boolean verifyText_HPTextBox(String expectedValue){
if(HPTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPTextBox(String attributeName, String expectedValue){
if(HPTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPTextBox(WebDriver driver, Properties properties){
if (getElement_HPTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MaintainHPLInfoPg.PAGE, "HPTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPTextBox(driver, properties)==null) return null;
}
HPTextBox.isDisplayed();
return HPTextBox;
}

public WebElement verifyEnabled_HPTextBox(Properties properties) throws Exception {
try{
HPTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPTextBox.isEnabled()) {
throw new Exception("HPTextBox is not Enabled");
}
return HPTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MaintainHPLInfoPg.PAGE, "HPTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HPTextBox).perform();
HPTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPSearchLink(Properties properties){
HPSearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPSearchLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HPSearchLink).click(HPSearchLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPSearchLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HPSearchLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HPSearchLink(){
return HPSearchLink.getText();
}

public void assertText_HPSearchLink(String expectedValue){
Assert.assertEquals(expectedValue, HPSearchLink.getText());
}

public boolean verifyText_HPSearchLink(String expectedValue){
if(HPSearchLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPSearchLink(String attributeName, String expectedValue){
if(HPSearchLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPSearchLink(WebDriver driver, Properties properties){
if (getElement_HPSearchLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MaintainHPLInfoPg.PAGE, "HPSearchLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPSearchLink(driver, properties)==null) return null;
}
HPSearchLink.isDisplayed();
return HPSearchLink;
}

public WebElement verifyEnabled_HPSearchLink(Properties properties) throws Exception {
try{
HPSearchLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPSearchLink.isEnabled()) {
throw new Exception("HPSearchLink is not Enabled");
}
return HPSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPSearchLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MaintainHPLInfoPg.PAGE, "HPSearchLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPSearchLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HPSearchLink).perform();
HPSearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_HPLCodeTextBox(String expectedValue, long millis) throws Exception {
HPLCodeTextBox.clear();
if(expectedValue.trim().length()>0){
HPLCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HPLCodeTextBox(Properties properties){
HPLCodeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPLCodeTextBox(Properties properties){
HPLCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HPLCodeTextBox(){
return HPLCodeTextBox.getAttribute("value");
}

public void assertText_HPLCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HPLCodeTextBox.getText());
}

public boolean verifyText_HPLCodeTextBox(String expectedValue){
if(HPLCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPLCodeTextBox(String attributeName, String expectedValue){
if(HPLCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPLCodeTextBox(WebDriver driver, Properties properties){
if (getElement_HPLCodeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MaintainHPLInfoPg.PAGE, "HPLCodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPLCodeTextBox(driver, properties)==null) return null;
}
HPLCodeTextBox.isDisplayed();
return HPLCodeTextBox;
}

public WebElement verifyEnabled_HPLCodeTextBox(Properties properties) throws Exception {
try{
HPLCodeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPLCodeTextBox.isEnabled()) {
throw new Exception("HPLCodeTextBox is not Enabled");
}
return HPLCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPLCodeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MaintainHPLInfoPg.PAGE, "HPLCodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPLCodeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HPLCodeTextBox).perform();
HPLCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_HPLTypeCheckBox(String attributeName, String expectedValue){
if(HPLTypeCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPLTypeCheckBox(WebDriver driver, Properties properties){
if (getElement_HPLTypeCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MaintainHPLInfoPg.PAGE, "HPLTypeCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPLTypeCheckBox(driver, properties)==null) return null;
}
HPLTypeCheckBox.isDisplayed();
return HPLTypeCheckBox;
}

public WebElement verifyEnabled_HPLTypeCheckBox(Properties properties) throws Exception {
try{
HPLTypeCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPLTypeCheckBox.isEnabled()) {
throw new Exception("HPLTypeCheckBox is not Enabled");
}
return HPLTypeCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPLTypeCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MaintainHPLInfoPg.PAGE, "HPLTypeCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPLTypeCheckBox(Properties properties){
if(!HPLTypeCheckBox.isSelected()){
HPLTypeCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_HPLTypeCheckBox(Properties properties){
if(HPLTypeCheckBox.isSelected()){
HPLTypeCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_HPLTypeCheckBox(){
return HPLTypeCheckBox.isSelected();
}

public boolean verifyAttribute_CCCapableCheckBox(String attributeName, String expectedValue){
if(CCCapableCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CCCapableCheckBox(WebDriver driver, Properties properties){
if (getElement_CCCapableCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MaintainHPLInfoPg.PAGE, "CCCapableCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CCCapableCheckBox(driver, properties)==null) return null;
}
CCCapableCheckBox.isDisplayed();
return CCCapableCheckBox;
}

public WebElement verifyEnabled_CCCapableCheckBox(Properties properties) throws Exception {
try{
CCCapableCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CCCapableCheckBox.isEnabled()) {
throw new Exception("CCCapableCheckBox is not Enabled");
}
return CCCapableCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CCCapableCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MaintainHPLInfoPg.PAGE, "CCCapableCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_CCCapableCheckBox(Properties properties){
if(!CCCapableCheckBox.isSelected()){
CCCapableCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_CCCapableCheckBox(Properties properties){
if(CCCapableCheckBox.isSelected()){
CCCapableCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_CCCapableCheckBox(){
return CCCapableCheckBox.isSelected();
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
ObjectRepository.updateRepository(INV_MaintainHPLInfoPg.PAGE, "SaveButton");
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
return waitForObject(driver, properties, INV_MaintainHPLInfoPg.PAGE, "SaveButton");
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
ObjectRepository.updateRepository(INV_MaintainHPLInfoPg.PAGE, "CancelButton");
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
return waitForObject(driver, properties, INV_MaintainHPLInfoPg.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_HPLink(Properties properties){
HPLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HPLink).click(HPLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HPLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HPLink(){
return HPLink.getText();
}

public void assertText_HPLink(String expectedValue){
Assert.assertEquals(expectedValue, HPLink.getText());
}

public boolean verifyText_HPLink(String expectedValue){
if(HPLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPLink(String attributeName, String expectedValue){
if(HPLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPLink(WebDriver driver, Properties properties){
if (getElement_HPLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MaintainHPLInfoPg.PAGE, "HPLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPLink(driver, properties)==null) return null;
}
HPLink.isDisplayed();
return HPLink;
}

public WebElement verifyEnabled_HPLink(Properties properties) throws Exception {
try{
HPLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPLink.isEnabled()) {
throw new Exception("HPLink is not Enabled");
}
return HPLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MaintainHPLInfoPg.PAGE, "HPLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HPLink).perform();
HPLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_MaintainHPLInfoPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MaintainHPLInfoPg [HPLCodeTextBox]";
if (verifyPresent_HPLCodeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MaintainHPLInfoPg [HPLTypeCheckBox]";
if (verifyPresent_HPLTypeCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MaintainHPLInfoPg [CCCapableCheckBox]";
if (verifyPresent_CCCapableCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MaintainHPLInfoPg [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MaintainHPLInfoPg [CancelButton]";
if (verifyPresent_CancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MaintainHPLInfoPg [HPLink]";
if (verifyPresent_HPLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
