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

public class INVSrchRtnFrmExtlMngPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INVSrchRtnFrmExtlMngPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INVSrchRtnFrmExtlMngPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INVSrchRtnFrmExtlMngPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipFromHPTextBox")
private WebElement ShipFromHPTextBox;

@SearchWith (inPage = INVSrchRtnFrmExtlMngPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipFromHPSearchLink")
private WebElement ShipFromHPSearchLink;

@SearchWith (inPage = INVSrchRtnFrmExtlMngPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipToHPDropDown")
private WebElement ShipToHPDropDown;

@SearchWith (inPage = INVSrchRtnFrmExtlMngPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RetStatusDropDown")
private WebElement RetStatusDropDown;

@SearchWith (inPage = INVSrchRtnFrmExtlMngPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RetTypeDropDown")
private WebElement RetTypeDropDown;

@SearchWith (inPage = INVSrchRtnFrmExtlMngPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RetIDTextBox")
private WebElement RetIDTextBox;

@SearchWith (inPage = INVSrchRtnFrmExtlMngPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OverrideHPSecurityCheckBox")
private WebElement OverrideHPSecurityCheckBox;

@SearchWith (inPage = INVSrchRtnFrmExtlMngPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = INVSrchRtnFrmExtlMngPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateNewReturnFromExternalCustomerButton")
private WebElement CreateNewReturnFromExternalCustomerButton;

@SearchWith (inPage = INVSrchRtnFrmExtlMngPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchResultRow1Link")
private WebElement SearchResultRow1Link;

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
ObjectRepository.updateRepository(INVSrchRtnFrmExtlMngPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INVSrchRtnFrmExtlMngPg.PAGE, "PageTitleLabel");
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

public void fill_ShipFromHPTextBox(String expectedValue, long millis) throws Exception {
ShipFromHPTextBox.clear();
if(expectedValue.trim().length()>0){
ShipFromHPTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ShipFromHPTextBox(Properties properties){
ShipFromHPTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipFromHPTextBox(Properties properties){
ShipFromHPTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ShipFromHPTextBox(){
return ShipFromHPTextBox.getAttribute("value");
}

public void assertText_ShipFromHPTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ShipFromHPTextBox.getText());
}

public boolean verifyText_ShipFromHPTextBox(String expectedValue){
if(ShipFromHPTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShipFromHPTextBox(String attributeName, String expectedValue){
if(ShipFromHPTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipFromHPTextBox(WebDriver driver, Properties properties){
if (getElement_ShipFromHPTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchRtnFrmExtlMngPg.PAGE, "ShipFromHPTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShipFromHPTextBox(driver, properties)==null) return null;
}
ShipFromHPTextBox.isDisplayed();
return ShipFromHPTextBox;
}

public WebElement verifyEnabled_ShipFromHPTextBox(Properties properties) throws Exception {
try{
ShipFromHPTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShipFromHPTextBox.isEnabled()) {
throw new Exception("ShipFromHPTextBox is not Enabled");
}
return ShipFromHPTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipFromHPTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchRtnFrmExtlMngPg.PAGE, "ShipFromHPTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipFromHPTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipFromHPTextBox).perform();
ShipFromHPTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipFromHPSearchLink(Properties properties){
ShipFromHPSearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipFromHPSearchLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipFromHPSearchLink).click(ShipFromHPSearchLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipFromHPSearchLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipFromHPSearchLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ShipFromHPSearchLink(){
return ShipFromHPSearchLink.getText();
}

public void assertText_ShipFromHPSearchLink(String expectedValue){
Assert.assertEquals(expectedValue, ShipFromHPSearchLink.getText());
}

public boolean verifyText_ShipFromHPSearchLink(String expectedValue){
if(ShipFromHPSearchLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShipFromHPSearchLink(String attributeName, String expectedValue){
if(ShipFromHPSearchLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipFromHPSearchLink(WebDriver driver, Properties properties){
if (getElement_ShipFromHPSearchLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchRtnFrmExtlMngPg.PAGE, "ShipFromHPSearchLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShipFromHPSearchLink(driver, properties)==null) return null;
}
ShipFromHPSearchLink.isDisplayed();
return ShipFromHPSearchLink;
}

public WebElement verifyEnabled_ShipFromHPSearchLink(Properties properties) throws Exception {
try{
ShipFromHPSearchLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShipFromHPSearchLink.isEnabled()) {
throw new Exception("ShipFromHPSearchLink is not Enabled");
}
return ShipFromHPSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipFromHPSearchLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchRtnFrmExtlMngPg.PAGE, "ShipFromHPSearchLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipFromHPSearchLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipFromHPSearchLink).perform();
ShipFromHPSearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShipToHPDropDown(String attributeName, String expectedValue){
if(ShipToHPDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipToHPDropDown(WebDriver driver, Properties properties){
if (getElement_ShipToHPDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchRtnFrmExtlMngPg.PAGE, "ShipToHPDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShipToHPDropDown(driver, properties)==null) return null;
}
ShipToHPDropDown.isDisplayed();
return ShipToHPDropDown;
}

public WebElement verifyEnabled_ShipToHPDropDown(Properties properties) throws Exception {
try{
ShipToHPDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShipToHPDropDown.isEnabled()) {
throw new Exception("ShipToHPDropDown is not Enabled");
}
return ShipToHPDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipToHPDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchRtnFrmExtlMngPg.PAGE, "ShipToHPDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ShipToHPDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ShipToHPDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ShipToHPDropDown(String inputdata, Properties properties){
new Select (ShipToHPDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ShipToHPDropDown(){
return new Select (ShipToHPDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ShipToHPDropDown(){
return new Select (ShipToHPDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_RetStatusDropDown(String attributeName, String expectedValue){
if(RetStatusDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RetStatusDropDown(WebDriver driver, Properties properties){
if (getElement_RetStatusDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchRtnFrmExtlMngPg.PAGE, "RetStatusDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RetStatusDropDown(driver, properties)==null) return null;
}
RetStatusDropDown.isDisplayed();
return RetStatusDropDown;
}

public WebElement verifyEnabled_RetStatusDropDown(Properties properties) throws Exception {
try{
RetStatusDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RetStatusDropDown.isEnabled()) {
throw new Exception("RetStatusDropDown is not Enabled");
}
return RetStatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RetStatusDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchRtnFrmExtlMngPg.PAGE, "RetStatusDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RetStatusDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (RetStatusDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_RetStatusDropDown(String inputdata, Properties properties){
new Select (RetStatusDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_RetStatusDropDown(){
return new Select (RetStatusDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_RetStatusDropDown(){
return new Select (RetStatusDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_RetTypeDropDown(String attributeName, String expectedValue){
if(RetTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RetTypeDropDown(WebDriver driver, Properties properties){
if (getElement_RetTypeDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchRtnFrmExtlMngPg.PAGE, "RetTypeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RetTypeDropDown(driver, properties)==null) return null;
}
RetTypeDropDown.isDisplayed();
return RetTypeDropDown;
}

public WebElement verifyEnabled_RetTypeDropDown(Properties properties) throws Exception {
try{
RetTypeDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RetTypeDropDown.isEnabled()) {
throw new Exception("RetTypeDropDown is not Enabled");
}
return RetTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RetTypeDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchRtnFrmExtlMngPg.PAGE, "RetTypeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RetTypeDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (RetTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_RetTypeDropDown(String inputdata, Properties properties){
new Select (RetTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_RetTypeDropDown(){
return new Select (RetTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_RetTypeDropDown(){
return new Select (RetTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_RetIDTextBox(String expectedValue, long millis) throws Exception {
RetIDTextBox.clear();
if(expectedValue.trim().length()>0){
RetIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RetIDTextBox(Properties properties){
RetIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RetIDTextBox(Properties properties){
RetIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RetIDTextBox(){
return RetIDTextBox.getAttribute("value");
}

public void assertText_RetIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RetIDTextBox.getText());
}

public boolean verifyText_RetIDTextBox(String expectedValue){
if(RetIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RetIDTextBox(String attributeName, String expectedValue){
if(RetIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RetIDTextBox(WebDriver driver, Properties properties){
if (getElement_RetIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchRtnFrmExtlMngPg.PAGE, "RetIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RetIDTextBox(driver, properties)==null) return null;
}
RetIDTextBox.isDisplayed();
return RetIDTextBox;
}

public WebElement verifyEnabled_RetIDTextBox(Properties properties) throws Exception {
try{
RetIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RetIDTextBox.isEnabled()) {
throw new Exception("RetIDTextBox is not Enabled");
}
return RetIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RetIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchRtnFrmExtlMngPg.PAGE, "RetIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RetIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RetIDTextBox).perform();
RetIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_OverrideHPSecurityCheckBox(String attributeName, String expectedValue){
if(OverrideHPSecurityCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OverrideHPSecurityCheckBox(WebDriver driver, Properties properties){
if (getElement_OverrideHPSecurityCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchRtnFrmExtlMngPg.PAGE, "OverrideHPSecurityCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OverrideHPSecurityCheckBox(driver, properties)==null) return null;
}
OverrideHPSecurityCheckBox.isDisplayed();
return OverrideHPSecurityCheckBox;
}

public WebElement verifyEnabled_OverrideHPSecurityCheckBox(Properties properties) throws Exception {
try{
OverrideHPSecurityCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OverrideHPSecurityCheckBox.isEnabled()) {
throw new Exception("OverrideHPSecurityCheckBox is not Enabled");
}
return OverrideHPSecurityCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OverrideHPSecurityCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchRtnFrmExtlMngPg.PAGE, "OverrideHPSecurityCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_OverrideHPSecurityCheckBox(Properties properties){
if(!OverrideHPSecurityCheckBox.isSelected()){
OverrideHPSecurityCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_OverrideHPSecurityCheckBox(Properties properties){
if(OverrideHPSecurityCheckBox.isSelected()){
OverrideHPSecurityCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_OverrideHPSecurityCheckBox(){
return OverrideHPSecurityCheckBox.isSelected();
}

public void click_SearchButton(Properties properties){
SearchButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchButton).click(SearchButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchButton(String attributeName, String expectedValue){
if(SearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchButton(WebDriver driver, Properties properties){
if (getElement_SearchButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchRtnFrmExtlMngPg.PAGE, "SearchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchButton(driver, properties)==null) return null;
}
SearchButton.isDisplayed();
return SearchButton;
}

public WebElement verifyEnabled_SearchButton(Properties properties) throws Exception {
try{
SearchButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchButton.isEnabled()) {
throw new Exception("SearchButton is not Enabled");
}
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchRtnFrmExtlMngPg.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateNewReturnFromExternalCustomerButton(Properties properties){
CreateNewReturnFromExternalCustomerButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewReturnFromExternalCustomerButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreateNewReturnFromExternalCustomerButton).click(CreateNewReturnFromExternalCustomerButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewReturnFromExternalCustomerButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateNewReturnFromExternalCustomerButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateNewReturnFromExternalCustomerButton(String attributeName, String expectedValue){
if(CreateNewReturnFromExternalCustomerButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateNewReturnFromExternalCustomerButton(WebDriver driver, Properties properties){
if (getElement_CreateNewReturnFromExternalCustomerButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchRtnFrmExtlMngPg.PAGE, "CreateNewReturnFromExternalCustomerButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CreateNewReturnFromExternalCustomerButton(driver, properties)==null) return null;
}
CreateNewReturnFromExternalCustomerButton.isDisplayed();
return CreateNewReturnFromExternalCustomerButton;
}

public WebElement verifyEnabled_CreateNewReturnFromExternalCustomerButton(Properties properties) throws Exception {
try{
CreateNewReturnFromExternalCustomerButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CreateNewReturnFromExternalCustomerButton.isEnabled()) {
throw new Exception("CreateNewReturnFromExternalCustomerButton is not Enabled");
}
return CreateNewReturnFromExternalCustomerButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateNewReturnFromExternalCustomerButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchRtnFrmExtlMngPg.PAGE, "CreateNewReturnFromExternalCustomerButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SearchResultRow1Link(Properties properties){
SearchResultRow1Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchResultRow1Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchResultRow1Link).click(SearchResultRow1Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchResultRow1Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchResultRow1Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SearchResultRow1Link(){
return SearchResultRow1Link.getText();
}

public void assertText_SearchResultRow1Link(String expectedValue){
Assert.assertEquals(expectedValue, SearchResultRow1Link.getText());
}

public boolean verifyText_SearchResultRow1Link(String expectedValue){
if(SearchResultRow1Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchResultRow1Link(String attributeName, String expectedValue){
if(SearchResultRow1Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchResultRow1Link(WebDriver driver, Properties properties){
if (getElement_SearchResultRow1Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchRtnFrmExtlMngPg.PAGE, "SearchResultRow1Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchResultRow1Link(driver, properties)==null) return null;
}
SearchResultRow1Link.isDisplayed();
return SearchResultRow1Link;
}

public WebElement verifyEnabled_SearchResultRow1Link(Properties properties) throws Exception {
try{
SearchResultRow1Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchResultRow1Link.isEnabled()) {
throw new Exception("SearchResultRow1Link is not Enabled");
}
return SearchResultRow1Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchResultRow1Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchRtnFrmExtlMngPg.PAGE, "SearchResultRow1Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchResultRow1Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchResultRow1Link).perform();
SearchResultRow1Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INVSrchRtnFrmExtlMngPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnFrmExtlMngPg [ShipFromHPTextBox]";
if (verifyPresent_ShipFromHPTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnFrmExtlMngPg [ShipFromHPSearchLink]";
if (verifyPresent_ShipFromHPSearchLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnFrmExtlMngPg [ShipToHPDropDown]";
if (verifyPresent_ShipToHPDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnFrmExtlMngPg [RetStatusDropDown]";
if (verifyPresent_RetStatusDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnFrmExtlMngPg [RetTypeDropDown]";
if (verifyPresent_RetTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnFrmExtlMngPg [RetIDTextBox]";
if (verifyPresent_RetIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnFrmExtlMngPg [OverrideHPSecurityCheckBox]";
if (verifyPresent_OverrideHPSecurityCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnFrmExtlMngPg [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnFrmExtlMngPg [CreateNewReturnFromExternalCustomerButton]";
if (verifyPresent_CreateNewReturnFromExternalCustomerButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
