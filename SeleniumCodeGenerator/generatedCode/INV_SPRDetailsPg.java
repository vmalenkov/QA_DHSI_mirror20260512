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

public class INV_SPRDetailsPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_SPRDetailsPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_SPRDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_SPRDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SPRTypeDropDown")
private WebElement SPRTypeDropDown;

@SearchWith (inPage = INV_SPRDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SPRDateYTextBox")
private WebElement SPRDateYTextBox;

@SearchWith (inPage = INV_SPRDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SPRDateMTextBox")
private WebElement SPRDateMTextBox;

@SearchWith (inPage = INV_SPRDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SPRDateDTextBox")
private WebElement SPRDateDTextBox;

@SearchWith (inPage = INV_SPRDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReqByDateYTextBox")
private WebElement ReqByDateYTextBox;

@SearchWith (inPage = INV_SPRDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReqByDateMTextBox")
private WebElement ReqByDateMTextBox;

@SearchWith (inPage = INV_SPRDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReqByDateDTextBox")
private WebElement ReqByDateDTextBox;

@SearchWith (inPage = INV_SPRDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPNameDropDown")
private WebElement HPNameDropDown;

@SearchWith (inPage = INV_SPRDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeleteCIButton")
private WebElement DeleteCIButton;

@SearchWith (inPage = INV_SPRDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddCIButton")
private WebElement AddCIButton;

@SearchWith (inPage = INV_SPRDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ItemsTableWebElement")
private WebElement ItemsTableWebElement;

@SearchWith (inPage = INV_SPRDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelSPRButton")
private WebElement CancelSPRButton;

@SearchWith (inPage = INV_SPRDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReadyToSubmitSPRButton")
private WebElement ReadyToSubmitSPRButton;

@SearchWith (inPage = INV_SPRDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SuspendSPRButton")
private WebElement SuspendSPRButton;

@SearchWith (inPage = INV_SPRDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveSPRButton")
private WebElement SaveSPRButton;

@SearchWith (inPage = INV_SPRDetailsPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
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
ObjectRepository.updateRepository(INV_SPRDetailsPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_SPRDetailsPg.PAGE, "PageTitleLabel");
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

public boolean verifyAttribute_SPRTypeDropDown(String attributeName, String expectedValue){
if(SPRTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SPRTypeDropDown(WebDriver driver, Properties properties){
if (getElement_SPRTypeDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SPRDetailsPg.PAGE, "SPRTypeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SPRTypeDropDown(driver, properties)==null) return null;
}
SPRTypeDropDown.isDisplayed();
return SPRTypeDropDown;
}

public WebElement verifyEnabled_SPRTypeDropDown(Properties properties) throws Exception {
try{
SPRTypeDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SPRTypeDropDown.isEnabled()) {
throw new Exception("SPRTypeDropDown is not Enabled");
}
return SPRTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SPRTypeDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SPRDetailsPg.PAGE, "SPRTypeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SPRTypeDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (SPRTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_SPRTypeDropDown(String inputdata, Properties properties){
new Select (SPRTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_SPRTypeDropDown(){
return new Select (SPRTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_SPRTypeDropDown(){
return new Select (SPRTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_SPRDateYTextBox(String expectedValue, long millis) throws Exception {
SPRDateYTextBox.clear();
if(expectedValue.trim().length()>0){
SPRDateYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SPRDateYTextBox(Properties properties){
SPRDateYTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SPRDateYTextBox(Properties properties){
SPRDateYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SPRDateYTextBox(){
return SPRDateYTextBox.getAttribute("value");
}

public void assertText_SPRDateYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SPRDateYTextBox.getText());
}

public boolean verifyText_SPRDateYTextBox(String expectedValue){
if(SPRDateYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SPRDateYTextBox(String attributeName, String expectedValue){
if(SPRDateYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SPRDateYTextBox(WebDriver driver, Properties properties){
if (getElement_SPRDateYTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SPRDetailsPg.PAGE, "SPRDateYTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SPRDateYTextBox(driver, properties)==null) return null;
}
SPRDateYTextBox.isDisplayed();
return SPRDateYTextBox;
}

public WebElement verifyEnabled_SPRDateYTextBox(Properties properties) throws Exception {
try{
SPRDateYTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SPRDateYTextBox.isEnabled()) {
throw new Exception("SPRDateYTextBox is not Enabled");
}
return SPRDateYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SPRDateYTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SPRDetailsPg.PAGE, "SPRDateYTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SPRDateYTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SPRDateYTextBox).perform();
SPRDateYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_SPRDateMTextBox(String expectedValue, long millis) throws Exception {
SPRDateMTextBox.clear();
if(expectedValue.trim().length()>0){
SPRDateMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SPRDateMTextBox(Properties properties){
SPRDateMTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SPRDateMTextBox(Properties properties){
SPRDateMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SPRDateMTextBox(){
return SPRDateMTextBox.getAttribute("value");
}

public void assertText_SPRDateMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SPRDateMTextBox.getText());
}

public boolean verifyText_SPRDateMTextBox(String expectedValue){
if(SPRDateMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SPRDateMTextBox(String attributeName, String expectedValue){
if(SPRDateMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SPRDateMTextBox(WebDriver driver, Properties properties){
if (getElement_SPRDateMTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SPRDetailsPg.PAGE, "SPRDateMTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SPRDateMTextBox(driver, properties)==null) return null;
}
SPRDateMTextBox.isDisplayed();
return SPRDateMTextBox;
}

public WebElement verifyEnabled_SPRDateMTextBox(Properties properties) throws Exception {
try{
SPRDateMTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SPRDateMTextBox.isEnabled()) {
throw new Exception("SPRDateMTextBox is not Enabled");
}
return SPRDateMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SPRDateMTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SPRDetailsPg.PAGE, "SPRDateMTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SPRDateMTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SPRDateMTextBox).perform();
SPRDateMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_SPRDateDTextBox(String expectedValue, long millis) throws Exception {
SPRDateDTextBox.clear();
if(expectedValue.trim().length()>0){
SPRDateDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SPRDateDTextBox(Properties properties){
SPRDateDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SPRDateDTextBox(Properties properties){
SPRDateDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SPRDateDTextBox(){
return SPRDateDTextBox.getAttribute("value");
}

public void assertText_SPRDateDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SPRDateDTextBox.getText());
}

public boolean verifyText_SPRDateDTextBox(String expectedValue){
if(SPRDateDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SPRDateDTextBox(String attributeName, String expectedValue){
if(SPRDateDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SPRDateDTextBox(WebDriver driver, Properties properties){
if (getElement_SPRDateDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SPRDetailsPg.PAGE, "SPRDateDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SPRDateDTextBox(driver, properties)==null) return null;
}
SPRDateDTextBox.isDisplayed();
return SPRDateDTextBox;
}

public WebElement verifyEnabled_SPRDateDTextBox(Properties properties) throws Exception {
try{
SPRDateDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SPRDateDTextBox.isEnabled()) {
throw new Exception("SPRDateDTextBox is not Enabled");
}
return SPRDateDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SPRDateDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SPRDetailsPg.PAGE, "SPRDateDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SPRDateDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SPRDateDTextBox).perform();
SPRDateDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ReqByDateYTextBox(String expectedValue, long millis) throws Exception {
ReqByDateYTextBox.clear();
if(expectedValue.trim().length()>0){
ReqByDateYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ReqByDateYTextBox(Properties properties){
ReqByDateYTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReqByDateYTextBox(Properties properties){
ReqByDateYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReqByDateYTextBox(){
return ReqByDateYTextBox.getAttribute("value");
}

public void assertText_ReqByDateYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ReqByDateYTextBox.getText());
}

public boolean verifyText_ReqByDateYTextBox(String expectedValue){
if(ReqByDateYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReqByDateYTextBox(String attributeName, String expectedValue){
if(ReqByDateYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReqByDateYTextBox(WebDriver driver, Properties properties){
if (getElement_ReqByDateYTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SPRDetailsPg.PAGE, "ReqByDateYTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReqByDateYTextBox(driver, properties)==null) return null;
}
ReqByDateYTextBox.isDisplayed();
return ReqByDateYTextBox;
}

public WebElement verifyEnabled_ReqByDateYTextBox(Properties properties) throws Exception {
try{
ReqByDateYTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReqByDateYTextBox.isEnabled()) {
throw new Exception("ReqByDateYTextBox is not Enabled");
}
return ReqByDateYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReqByDateYTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SPRDetailsPg.PAGE, "ReqByDateYTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReqByDateYTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReqByDateYTextBox).perform();
ReqByDateYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ReqByDateMTextBox(String expectedValue, long millis) throws Exception {
ReqByDateMTextBox.clear();
if(expectedValue.trim().length()>0){
ReqByDateMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ReqByDateMTextBox(Properties properties){
ReqByDateMTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReqByDateMTextBox(Properties properties){
ReqByDateMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReqByDateMTextBox(){
return ReqByDateMTextBox.getAttribute("value");
}

public void assertText_ReqByDateMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ReqByDateMTextBox.getText());
}

public boolean verifyText_ReqByDateMTextBox(String expectedValue){
if(ReqByDateMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReqByDateMTextBox(String attributeName, String expectedValue){
if(ReqByDateMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReqByDateMTextBox(WebDriver driver, Properties properties){
if (getElement_ReqByDateMTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SPRDetailsPg.PAGE, "ReqByDateMTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReqByDateMTextBox(driver, properties)==null) return null;
}
ReqByDateMTextBox.isDisplayed();
return ReqByDateMTextBox;
}

public WebElement verifyEnabled_ReqByDateMTextBox(Properties properties) throws Exception {
try{
ReqByDateMTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReqByDateMTextBox.isEnabled()) {
throw new Exception("ReqByDateMTextBox is not Enabled");
}
return ReqByDateMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReqByDateMTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SPRDetailsPg.PAGE, "ReqByDateMTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReqByDateMTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReqByDateMTextBox).perform();
ReqByDateMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ReqByDateDTextBox(String expectedValue, long millis) throws Exception {
ReqByDateDTextBox.clear();
if(expectedValue.trim().length()>0){
ReqByDateDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ReqByDateDTextBox(Properties properties){
ReqByDateDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReqByDateDTextBox(Properties properties){
ReqByDateDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReqByDateDTextBox(){
return ReqByDateDTextBox.getAttribute("value");
}

public void assertText_ReqByDateDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ReqByDateDTextBox.getText());
}

public boolean verifyText_ReqByDateDTextBox(String expectedValue){
if(ReqByDateDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReqByDateDTextBox(String attributeName, String expectedValue){
if(ReqByDateDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReqByDateDTextBox(WebDriver driver, Properties properties){
if (getElement_ReqByDateDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SPRDetailsPg.PAGE, "ReqByDateDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReqByDateDTextBox(driver, properties)==null) return null;
}
ReqByDateDTextBox.isDisplayed();
return ReqByDateDTextBox;
}

public WebElement verifyEnabled_ReqByDateDTextBox(Properties properties) throws Exception {
try{
ReqByDateDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReqByDateDTextBox.isEnabled()) {
throw new Exception("ReqByDateDTextBox is not Enabled");
}
return ReqByDateDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReqByDateDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SPRDetailsPg.PAGE, "ReqByDateDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReqByDateDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReqByDateDTextBox).perform();
ReqByDateDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_HPNameDropDown(String attributeName, String expectedValue){
if(HPNameDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPNameDropDown(WebDriver driver, Properties properties){
if (getElement_HPNameDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SPRDetailsPg.PAGE, "HPNameDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPNameDropDown(driver, properties)==null) return null;
}
HPNameDropDown.isDisplayed();
return HPNameDropDown;
}

public WebElement verifyEnabled_HPNameDropDown(Properties properties) throws Exception {
try{
HPNameDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPNameDropDown.isEnabled()) {
throw new Exception("HPNameDropDown is not Enabled");
}
return HPNameDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPNameDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SPRDetailsPg.PAGE, "HPNameDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPNameDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (HPNameDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_HPNameDropDown(String inputdata, Properties properties){
new Select (HPNameDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_HPNameDropDown(){
return new Select (HPNameDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_HPNameDropDown(){
return new Select (HPNameDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_DeleteCIButton(Properties properties){
DeleteCIButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeleteCIButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DeleteCIButton).click(DeleteCIButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeleteCIButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeleteCIButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeleteCIButton(String attributeName, String expectedValue){
if(DeleteCIButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeleteCIButton(WebDriver driver, Properties properties){
if (getElement_DeleteCIButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SPRDetailsPg.PAGE, "DeleteCIButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DeleteCIButton(driver, properties)==null) return null;
}
DeleteCIButton.isDisplayed();
return DeleteCIButton;
}

public WebElement verifyEnabled_DeleteCIButton(Properties properties) throws Exception {
try{
DeleteCIButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DeleteCIButton.isEnabled()) {
throw new Exception("DeleteCIButton is not Enabled");
}
return DeleteCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeleteCIButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SPRDetailsPg.PAGE, "DeleteCIButton");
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
ObjectRepository.updateRepository(INV_SPRDetailsPg.PAGE, "AddCIButton");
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
return waitForObject(driver, properties, INV_SPRDetailsPg.PAGE, "AddCIButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ItemsTableWebElement(Properties properties){
ItemsTableWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ItemsTableWebElement(){
return ItemsTableWebElement.getText();
}

public void assertText_ItemsTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ItemsTableWebElement.getText());
}

public boolean verifyText_ItemsTableWebElement(String expectedValue){
if(ItemsTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ItemsTableWebElement(String attributeName, String expectedValue){
if(ItemsTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ItemsTableWebElement(WebDriver driver, Properties properties){
if (getElement_ItemsTableWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SPRDetailsPg.PAGE, "ItemsTableWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ItemsTableWebElement(driver, properties)==null) return null;
}
ItemsTableWebElement.isDisplayed();
return ItemsTableWebElement;
}

public WebElement verifyEnabled_ItemsTableWebElement(Properties properties) throws Exception {
try{
ItemsTableWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ItemsTableWebElement.isEnabled()) {
throw new Exception("ItemsTableWebElement is not Enabled");
}
return ItemsTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ItemsTableWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SPRDetailsPg.PAGE, "ItemsTableWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelSPRButton(Properties properties){
CancelSPRButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelSPRButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancelSPRButton).click(CancelSPRButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelSPRButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelSPRButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelSPRButton(String attributeName, String expectedValue){
if(CancelSPRButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelSPRButton(WebDriver driver, Properties properties){
if (getElement_CancelSPRButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SPRDetailsPg.PAGE, "CancelSPRButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CancelSPRButton(driver, properties)==null) return null;
}
CancelSPRButton.isDisplayed();
return CancelSPRButton;
}

public WebElement verifyEnabled_CancelSPRButton(Properties properties) throws Exception {
try{
CancelSPRButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CancelSPRButton.isEnabled()) {
throw new Exception("CancelSPRButton is not Enabled");
}
return CancelSPRButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelSPRButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SPRDetailsPg.PAGE, "CancelSPRButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReadyToSubmitSPRButton(Properties properties){
ReadyToSubmitSPRButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReadyToSubmitSPRButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReadyToSubmitSPRButton).click(ReadyToSubmitSPRButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReadyToSubmitSPRButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReadyToSubmitSPRButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReadyToSubmitSPRButton(String attributeName, String expectedValue){
if(ReadyToSubmitSPRButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReadyToSubmitSPRButton(WebDriver driver, Properties properties){
if (getElement_ReadyToSubmitSPRButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SPRDetailsPg.PAGE, "ReadyToSubmitSPRButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReadyToSubmitSPRButton(driver, properties)==null) return null;
}
ReadyToSubmitSPRButton.isDisplayed();
return ReadyToSubmitSPRButton;
}

public WebElement verifyEnabled_ReadyToSubmitSPRButton(Properties properties) throws Exception {
try{
ReadyToSubmitSPRButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReadyToSubmitSPRButton.isEnabled()) {
throw new Exception("ReadyToSubmitSPRButton is not Enabled");
}
return ReadyToSubmitSPRButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReadyToSubmitSPRButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SPRDetailsPg.PAGE, "ReadyToSubmitSPRButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SuspendSPRButton(Properties properties){
SuspendSPRButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SuspendSPRButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SuspendSPRButton).click(SuspendSPRButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SuspendSPRButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SuspendSPRButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SuspendSPRButton(String attributeName, String expectedValue){
if(SuspendSPRButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SuspendSPRButton(WebDriver driver, Properties properties){
if (getElement_SuspendSPRButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SPRDetailsPg.PAGE, "SuspendSPRButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SuspendSPRButton(driver, properties)==null) return null;
}
SuspendSPRButton.isDisplayed();
return SuspendSPRButton;
}

public WebElement verifyEnabled_SuspendSPRButton(Properties properties) throws Exception {
try{
SuspendSPRButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SuspendSPRButton.isEnabled()) {
throw new Exception("SuspendSPRButton is not Enabled");
}
return SuspendSPRButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SuspendSPRButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SPRDetailsPg.PAGE, "SuspendSPRButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveSPRButton(Properties properties){
SaveSPRButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveSPRButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveSPRButton).click(SaveSPRButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveSPRButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveSPRButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveSPRButton(String attributeName, String expectedValue){
if(SaveSPRButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveSPRButton(WebDriver driver, Properties properties){
if (getElement_SaveSPRButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SPRDetailsPg.PAGE, "SaveSPRButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveSPRButton(driver, properties)==null) return null;
}
SaveSPRButton.isDisplayed();
return SaveSPRButton;
}

public WebElement verifyEnabled_SaveSPRButton(Properties properties) throws Exception {
try{
SaveSPRButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveSPRButton.isEnabled()) {
throw new Exception("SaveSPRButton is not Enabled");
}
return SaveSPRButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveSPRButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SPRDetailsPg.PAGE, "SaveSPRButton");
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
ObjectRepository.updateRepository(INV_SPRDetailsPg.PAGE, "CancelButton");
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
return waitForObject(driver, properties, INV_SPRDetailsPg.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_SPRDetailsPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SPRDetailsPg [SPRTypeDropDown]";
if (verifyPresent_SPRTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SPRDetailsPg [SPRDateYTextBox]";
if (verifyPresent_SPRDateYTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SPRDetailsPg [SPRDateMTextBox]";
if (verifyPresent_SPRDateMTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SPRDetailsPg [SPRDateDTextBox]";
if (verifyPresent_SPRDateDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SPRDetailsPg [ReqByDateYTextBox]";
if (verifyPresent_ReqByDateYTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SPRDetailsPg [ReqByDateMTextBox]";
if (verifyPresent_ReqByDateMTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SPRDetailsPg [ReqByDateDTextBox]";
if (verifyPresent_ReqByDateDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SPRDetailsPg [HPNameDropDown]";
if (verifyPresent_HPNameDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SPRDetailsPg [DeleteCIButton]";
if (verifyPresent_DeleteCIButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SPRDetailsPg [AddCIButton]";
if (verifyPresent_AddCIButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SPRDetailsPg [ItemsTableWebElement]";
if (verifyPresent_ItemsTableWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SPRDetailsPg [CancelSPRButton]";
if (verifyPresent_CancelSPRButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SPRDetailsPg [ReadyToSubmitSPRButton]";
if (verifyPresent_ReadyToSubmitSPRButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SPRDetailsPg [SuspendSPRButton]";
if (verifyPresent_SuspendSPRButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SPRDetailsPg [SaveSPRButton]";
if (verifyPresent_SaveSPRButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SPRDetailsPg [CancelButton]";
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
