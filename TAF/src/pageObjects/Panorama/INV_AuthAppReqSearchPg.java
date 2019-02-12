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

public class INV_AuthAppReqSearchPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_AuthAppReqSearchPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_AuthAppReqSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_AuthAppReqSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipToHPTextBox")
private WebElement ShipToHPTextBox;

@SearchWith (inPage = INV_AuthAppReqSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipToHPSearchLink")
private WebElement ShipToHPSearchLink;

@SearchWith (inPage = INV_AuthAppReqSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipFromHPDropDown")
private WebElement ShipFromHPDropDown;

@SearchWith (inPage = INV_AuthAppReqSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReqStatusDropDown")
private WebElement ReqStatusDropDown;

@SearchWith (inPage = INV_AuthAppReqSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReqIDTextBox")
private WebElement ReqIDTextBox;

@SearchWith (inPage = INV_AuthAppReqSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OverrideHPSecurityCheckBox")
private WebElement OverrideHPSecurityCheckBox;

@SearchWith (inPage = INV_AuthAppReqSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = INV_AuthAppReqSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchResultRow1CheckBox")
private WebElement SearchResultRow1CheckBox;

@SearchWith (inPage = INV_AuthAppReqSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ApproveButton")
private WebElement ApproveButton;

@SearchWith (inPage = INV_AuthAppReqSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AuthorizeButton")
private WebElement AuthorizeButton;

@SearchWith (inPage = INV_AuthAppReqSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ChangeToPendingApprovalButton")
private WebElement ChangeToPendingApprovalButton;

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
ObjectRepository.updateRepository(INV_AuthAppReqSearchPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_AuthAppReqSearchPg.PAGE, "PageTitleLabel");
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

public void fill_ShipToHPTextBox(String expectedValue, long millis) throws Exception {
ShipToHPTextBox.clear();
if(expectedValue.trim().length()>0){
ShipToHPTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ShipToHPTextBox(Properties properties){
ShipToHPTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPTextBox(Properties properties){
ShipToHPTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ShipToHPTextBox(){
return ShipToHPTextBox.getAttribute("value");
}

public void assertText_ShipToHPTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ShipToHPTextBox.getText());
}

public boolean verifyText_ShipToHPTextBox(String expectedValue){
if(ShipToHPTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShipToHPTextBox(String attributeName, String expectedValue){
if(ShipToHPTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipToHPTextBox(WebDriver driver, Properties properties){
if (getElement_ShipToHPTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_AuthAppReqSearchPg.PAGE, "ShipToHPTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShipToHPTextBox(driver, properties)==null) return null;
}
ShipToHPTextBox.isDisplayed();
return ShipToHPTextBox;
}

public WebElement verifyEnabled_ShipToHPTextBox(Properties properties) throws Exception {
try{
ShipToHPTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShipToHPTextBox.isEnabled()) {
throw new Exception("ShipToHPTextBox is not Enabled");
}
return ShipToHPTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipToHPTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_AuthAppReqSearchPg.PAGE, "ShipToHPTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipToHPTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToHPTextBox).perform();
ShipToHPTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPSearchLink(Properties properties){
ShipToHPSearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPSearchLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToHPSearchLink).click(ShipToHPSearchLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPSearchLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipToHPSearchLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ShipToHPSearchLink(){
return ShipToHPSearchLink.getText();
}

public void assertText_ShipToHPSearchLink(String expectedValue){
Assert.assertEquals(expectedValue, ShipToHPSearchLink.getText());
}

public boolean verifyText_ShipToHPSearchLink(String expectedValue){
if(ShipToHPSearchLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShipToHPSearchLink(String attributeName, String expectedValue){
if(ShipToHPSearchLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipToHPSearchLink(WebDriver driver, Properties properties){
if (getElement_ShipToHPSearchLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_AuthAppReqSearchPg.PAGE, "ShipToHPSearchLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShipToHPSearchLink(driver, properties)==null) return null;
}
ShipToHPSearchLink.isDisplayed();
return ShipToHPSearchLink;
}

public WebElement verifyEnabled_ShipToHPSearchLink(Properties properties) throws Exception {
try{
ShipToHPSearchLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShipToHPSearchLink.isEnabled()) {
throw new Exception("ShipToHPSearchLink is not Enabled");
}
return ShipToHPSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipToHPSearchLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_AuthAppReqSearchPg.PAGE, "ShipToHPSearchLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipToHPSearchLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToHPSearchLink).perform();
ShipToHPSearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShipFromHPDropDown(String attributeName, String expectedValue){
if(ShipFromHPDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipFromHPDropDown(WebDriver driver, Properties properties){
if (getElement_ShipFromHPDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_AuthAppReqSearchPg.PAGE, "ShipFromHPDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShipFromHPDropDown(driver, properties)==null) return null;
}
ShipFromHPDropDown.isDisplayed();
return ShipFromHPDropDown;
}

public WebElement verifyEnabled_ShipFromHPDropDown(Properties properties) throws Exception {
try{
ShipFromHPDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShipFromHPDropDown.isEnabled()) {
throw new Exception("ShipFromHPDropDown is not Enabled");
}
return ShipFromHPDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipFromHPDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_AuthAppReqSearchPg.PAGE, "ShipFromHPDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ShipFromHPDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ShipFromHPDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ShipFromHPDropDown(String inputdata, Properties properties){
new Select (ShipFromHPDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ShipFromHPDropDown(){
return new Select (ShipFromHPDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ShipFromHPDropDown(){
return new Select (ShipFromHPDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_ReqStatusDropDown(String attributeName, String expectedValue){
if(ReqStatusDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReqStatusDropDown(WebDriver driver, Properties properties){
if (getElement_ReqStatusDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_AuthAppReqSearchPg.PAGE, "ReqStatusDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReqStatusDropDown(driver, properties)==null) return null;
}
ReqStatusDropDown.isDisplayed();
return ReqStatusDropDown;
}

public WebElement verifyEnabled_ReqStatusDropDown(Properties properties) throws Exception {
try{
ReqStatusDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReqStatusDropDown.isEnabled()) {
throw new Exception("ReqStatusDropDown is not Enabled");
}
return ReqStatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReqStatusDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_AuthAppReqSearchPg.PAGE, "ReqStatusDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReqStatusDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ReqStatusDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ReqStatusDropDown(String inputdata, Properties properties){
new Select (ReqStatusDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ReqStatusDropDown(){
return new Select (ReqStatusDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ReqStatusDropDown(){
return new Select (ReqStatusDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_ReqIDTextBox(String expectedValue, long millis) throws Exception {
ReqIDTextBox.clear();
if(expectedValue.trim().length()>0){
ReqIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ReqIDTextBox(Properties properties){
ReqIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReqIDTextBox(Properties properties){
ReqIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReqIDTextBox(){
return ReqIDTextBox.getAttribute("value");
}

public void assertText_ReqIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ReqIDTextBox.getText());
}

public boolean verifyText_ReqIDTextBox(String expectedValue){
if(ReqIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReqIDTextBox(String attributeName, String expectedValue){
if(ReqIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReqIDTextBox(WebDriver driver, Properties properties){
if (getElement_ReqIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_AuthAppReqSearchPg.PAGE, "ReqIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReqIDTextBox(driver, properties)==null) return null;
}
ReqIDTextBox.isDisplayed();
return ReqIDTextBox;
}

public WebElement verifyEnabled_ReqIDTextBox(Properties properties) throws Exception {
try{
ReqIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReqIDTextBox.isEnabled()) {
throw new Exception("ReqIDTextBox is not Enabled");
}
return ReqIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReqIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_AuthAppReqSearchPg.PAGE, "ReqIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReqIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReqIDTextBox).perform();
ReqIDTextBox.click();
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
ObjectRepository.updateRepository(INV_AuthAppReqSearchPg.PAGE, "OverrideHPSecurityCheckBox");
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
return waitForObject(driver, properties, INV_AuthAppReqSearchPg.PAGE, "OverrideHPSecurityCheckBox");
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
ObjectRepository.updateRepository(INV_AuthAppReqSearchPg.PAGE, "SearchButton");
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
return waitForObject(driver, properties, INV_AuthAppReqSearchPg.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SearchResultRow1CheckBox(String attributeName, String expectedValue){
if(SearchResultRow1CheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchResultRow1CheckBox(WebDriver driver, Properties properties){
if (getElement_SearchResultRow1CheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_AuthAppReqSearchPg.PAGE, "SearchResultRow1CheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchResultRow1CheckBox(driver, properties)==null) return null;
}
SearchResultRow1CheckBox.isDisplayed();
return SearchResultRow1CheckBox;
}

public WebElement verifyEnabled_SearchResultRow1CheckBox(Properties properties) throws Exception {
try{
SearchResultRow1CheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchResultRow1CheckBox.isEnabled()) {
throw new Exception("SearchResultRow1CheckBox is not Enabled");
}
return SearchResultRow1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchResultRow1CheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_AuthAppReqSearchPg.PAGE, "SearchResultRow1CheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SearchResultRow1CheckBox(Properties properties){
if(!SearchResultRow1CheckBox.isSelected()){
SearchResultRow1CheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_SearchResultRow1CheckBox(Properties properties){
if(SearchResultRow1CheckBox.isSelected()){
SearchResultRow1CheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SearchResultRow1CheckBox(){
return SearchResultRow1CheckBox.isSelected();
}

public void click_ApproveButton(Properties properties){
ApproveButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApproveButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ApproveButton).click(ApproveButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApproveButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApproveButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApproveButton(String attributeName, String expectedValue){
if(ApproveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApproveButton(WebDriver driver, Properties properties){
if (getElement_ApproveButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_AuthAppReqSearchPg.PAGE, "ApproveButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ApproveButton(driver, properties)==null) return null;
}
ApproveButton.isDisplayed();
return ApproveButton;
}

public WebElement verifyEnabled_ApproveButton(Properties properties) throws Exception {
try{
ApproveButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ApproveButton.isEnabled()) {
throw new Exception("ApproveButton is not Enabled");
}
return ApproveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ApproveButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_AuthAppReqSearchPg.PAGE, "ApproveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AuthorizeButton(Properties properties){
AuthorizeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AuthorizeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AuthorizeButton).click(AuthorizeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AuthorizeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AuthorizeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AuthorizeButton(String attributeName, String expectedValue){
if(AuthorizeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AuthorizeButton(WebDriver driver, Properties properties){
if (getElement_AuthorizeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_AuthAppReqSearchPg.PAGE, "AuthorizeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AuthorizeButton(driver, properties)==null) return null;
}
AuthorizeButton.isDisplayed();
return AuthorizeButton;
}

public WebElement verifyEnabled_AuthorizeButton(Properties properties) throws Exception {
try{
AuthorizeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AuthorizeButton.isEnabled()) {
throw new Exception("AuthorizeButton is not Enabled");
}
return AuthorizeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AuthorizeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_AuthAppReqSearchPg.PAGE, "AuthorizeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ChangeToPendingApprovalButton(Properties properties){
ChangeToPendingApprovalButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChangeToPendingApprovalButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ChangeToPendingApprovalButton).click(ChangeToPendingApprovalButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChangeToPendingApprovalButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ChangeToPendingApprovalButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ChangeToPendingApprovalButton(String attributeName, String expectedValue){
if(ChangeToPendingApprovalButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ChangeToPendingApprovalButton(WebDriver driver, Properties properties){
if (getElement_ChangeToPendingApprovalButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_AuthAppReqSearchPg.PAGE, "ChangeToPendingApprovalButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ChangeToPendingApprovalButton(driver, properties)==null) return null;
}
ChangeToPendingApprovalButton.isDisplayed();
return ChangeToPendingApprovalButton;
}

public WebElement verifyEnabled_ChangeToPendingApprovalButton(Properties properties) throws Exception {
try{
ChangeToPendingApprovalButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ChangeToPendingApprovalButton.isEnabled()) {
throw new Exception("ChangeToPendingApprovalButton is not Enabled");
}
return ChangeToPendingApprovalButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ChangeToPendingApprovalButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_AuthAppReqSearchPg.PAGE, "ChangeToPendingApprovalButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_AuthAppReqSearchPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AuthAppReqSearchPg [ShipToHPTextBox]";
if (verifyPresent_ShipToHPTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AuthAppReqSearchPg [ShipToHPSearchLink]";
if (verifyPresent_ShipToHPSearchLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AuthAppReqSearchPg [ShipFromHPDropDown]";
if (verifyPresent_ShipFromHPDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AuthAppReqSearchPg [ReqStatusDropDown]";
if (verifyPresent_ReqStatusDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AuthAppReqSearchPg [ReqIDTextBox]";
if (verifyPresent_ReqIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AuthAppReqSearchPg [OverrideHPSecurityCheckBox]";
if (verifyPresent_OverrideHPSecurityCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AuthAppReqSearchPg [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AuthAppReqSearchPg [ApproveButton]";
if (verifyPresent_ApproveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AuthAppReqSearchPg [AuthorizeButton]";
if (verifyPresent_AuthorizeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AuthAppReqSearchPg [ChangeToPendingApprovalButton]";
if (verifyPresent_ChangeToPendingApprovalButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
