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

public class INV_SrchPickShipReqPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_SrchPickShipReqPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipToHPTextBox")
private WebElement ShipToHPTextBox;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipToHPSearchLink")
private WebElement ShipToHPSearchLink;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipFromHPDropDown")
private WebElement ShipFromHPDropDown;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReqStatusDropDown")
private WebElement ReqStatusDropDown;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReqIDTextBox")
private WebElement ReqIDTextBox;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OverrideHPSecurityCheckBox")
private WebElement OverrideHPSecurityCheckBox;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelReqButton")
private WebElement CancelReqButton;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeliveredButton")
private WebElement DeliveredButton;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PickListButton")
private WebElement PickListButton;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PrintPickListButton")
private WebElement PrintPickListButton;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PackShipButton")
private WebElement PackShipButton;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FastTrackPackButton")
private WebElement FastTrackPackButton;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateManifestButton")
private WebElement CreateManifestButton;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResetToPackedButton")
private WebElement ResetToPackedButton;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipButton")
private WebElement ShipButton;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipToTransitPointButton")
private WebElement ShipToTransitPointButton;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PreferredDeliveryMethosDropDown")
private WebElement PreferredDeliveryMethosDropDown;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UpdateButton")
private WebElement UpdateButton;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PackingReportsDropDown")
private WebElement PackingReportsDropDown;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PrintPackingReportButton")
private WebElement PrintPackingReportButton;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchResultRow1CheckBox")
private WebElement SearchResultRow1CheckBox;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchResultRow1Link")
private WebElement SearchResultRow1Link;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShippingLabelsDropDown")
private WebElement ShippingLabelsDropDown;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NoOfLabelsDropDown")
private WebElement NoOfLabelsDropDown;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PrintShippingLabelsButton")
private WebElement PrintShippingLabelsButton;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ManifestReportsDropDown")
private WebElement ManifestReportsDropDown;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PrintManifestReportButton")
private WebElement PrintManifestReportButton;

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "infoMessageLabel")
private WebElement infoMessageLabel;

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
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "PageTitleLabel");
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
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "ShipToHPTextBox");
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
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "ShipToHPTextBox");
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
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "ShipToHPSearchLink");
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
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "ShipToHPSearchLink");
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
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "ShipFromHPDropDown");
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
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "ShipFromHPDropDown");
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
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "ReqStatusDropDown");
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
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "ReqStatusDropDown");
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
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "ReqIDTextBox");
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
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "ReqIDTextBox");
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
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "OverrideHPSecurityCheckBox");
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
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "OverrideHPSecurityCheckBox");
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
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "SearchButton");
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
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelReqButton(Properties properties){
CancelReqButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelReqButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancelReqButton).click(CancelReqButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelReqButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelReqButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelReqButton(String attributeName, String expectedValue){
if(CancelReqButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelReqButton(WebDriver driver, Properties properties){
if (getElement_CancelReqButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "CancelReqButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CancelReqButton(driver, properties)==null) return null;
}
CancelReqButton.isDisplayed();
return CancelReqButton;
}

public WebElement verifyEnabled_CancelReqButton(Properties properties) throws Exception {
try{
CancelReqButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CancelReqButton.isEnabled()) {
throw new Exception("CancelReqButton is not Enabled");
}
return CancelReqButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelReqButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "CancelReqButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DeliveredButton(Properties properties){
DeliveredButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeliveredButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DeliveredButton).click(DeliveredButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeliveredButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeliveredButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeliveredButton(String attributeName, String expectedValue){
if(DeliveredButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeliveredButton(WebDriver driver, Properties properties){
if (getElement_DeliveredButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "DeliveredButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DeliveredButton(driver, properties)==null) return null;
}
DeliveredButton.isDisplayed();
return DeliveredButton;
}

public WebElement verifyEnabled_DeliveredButton(Properties properties) throws Exception {
try{
DeliveredButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DeliveredButton.isEnabled()) {
throw new Exception("DeliveredButton is not Enabled");
}
return DeliveredButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeliveredButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "DeliveredButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PickListButton(Properties properties){
PickListButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PickListButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PickListButton).click(PickListButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PickListButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PickListButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PickListButton(String attributeName, String expectedValue){
if(PickListButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PickListButton(WebDriver driver, Properties properties){
if (getElement_PickListButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "PickListButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PickListButton(driver, properties)==null) return null;
}
PickListButton.isDisplayed();
return PickListButton;
}

public WebElement verifyEnabled_PickListButton(Properties properties) throws Exception {
try{
PickListButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PickListButton.isEnabled()) {
throw new Exception("PickListButton is not Enabled");
}
return PickListButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PickListButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "PickListButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PrintPickListButton(Properties properties){
PrintPickListButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintPickListButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PrintPickListButton).click(PrintPickListButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintPickListButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintPickListButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintPickListButton(String attributeName, String expectedValue){
if(PrintPickListButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintPickListButton(WebDriver driver, Properties properties){
if (getElement_PrintPickListButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "PrintPickListButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PrintPickListButton(driver, properties)==null) return null;
}
PrintPickListButton.isDisplayed();
return PrintPickListButton;
}

public WebElement verifyEnabled_PrintPickListButton(Properties properties) throws Exception {
try{
PrintPickListButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PrintPickListButton.isEnabled()) {
throw new Exception("PrintPickListButton is not Enabled");
}
return PrintPickListButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintPickListButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "PrintPickListButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PackShipButton(Properties properties){
PackShipButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PackShipButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PackShipButton).click(PackShipButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PackShipButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PackShipButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PackShipButton(String attributeName, String expectedValue){
if(PackShipButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PackShipButton(WebDriver driver, Properties properties){
if (getElement_PackShipButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "PackShipButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PackShipButton(driver, properties)==null) return null;
}
PackShipButton.isDisplayed();
return PackShipButton;
}

public WebElement verifyEnabled_PackShipButton(Properties properties) throws Exception {
try{
PackShipButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PackShipButton.isEnabled()) {
throw new Exception("PackShipButton is not Enabled");
}
return PackShipButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PackShipButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "PackShipButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_FastTrackPackButton(Properties properties){
FastTrackPackButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FastTrackPackButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FastTrackPackButton).click(FastTrackPackButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FastTrackPackButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FastTrackPackButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_FastTrackPackButton(String attributeName, String expectedValue){
if(FastTrackPackButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FastTrackPackButton(WebDriver driver, Properties properties){
if (getElement_FastTrackPackButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "FastTrackPackButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FastTrackPackButton(driver, properties)==null) return null;
}
FastTrackPackButton.isDisplayed();
return FastTrackPackButton;
}

public WebElement verifyEnabled_FastTrackPackButton(Properties properties) throws Exception {
try{
FastTrackPackButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FastTrackPackButton.isEnabled()) {
throw new Exception("FastTrackPackButton is not Enabled");
}
return FastTrackPackButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FastTrackPackButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "FastTrackPackButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateManifestButton(Properties properties){
CreateManifestButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateManifestButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreateManifestButton).click(CreateManifestButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateManifestButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateManifestButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateManifestButton(String attributeName, String expectedValue){
if(CreateManifestButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateManifestButton(WebDriver driver, Properties properties){
if (getElement_CreateManifestButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "CreateManifestButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CreateManifestButton(driver, properties)==null) return null;
}
CreateManifestButton.isDisplayed();
return CreateManifestButton;
}

public WebElement verifyEnabled_CreateManifestButton(Properties properties) throws Exception {
try{
CreateManifestButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CreateManifestButton.isEnabled()) {
throw new Exception("CreateManifestButton is not Enabled");
}
return CreateManifestButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateManifestButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "CreateManifestButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ResetToPackedButton(Properties properties){
ResetToPackedButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetToPackedButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ResetToPackedButton).click(ResetToPackedButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetToPackedButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResetToPackedButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ResetToPackedButton(String attributeName, String expectedValue){
if(ResetToPackedButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResetToPackedButton(WebDriver driver, Properties properties){
if (getElement_ResetToPackedButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "ResetToPackedButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ResetToPackedButton(driver, properties)==null) return null;
}
ResetToPackedButton.isDisplayed();
return ResetToPackedButton;
}

public WebElement verifyEnabled_ResetToPackedButton(Properties properties) throws Exception {
try{
ResetToPackedButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ResetToPackedButton.isEnabled()) {
throw new Exception("ResetToPackedButton is not Enabled");
}
return ResetToPackedButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResetToPackedButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "ResetToPackedButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ShipButton(Properties properties){
ShipButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipButton).click(ShipButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShipButton(String attributeName, String expectedValue){
if(ShipButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipButton(WebDriver driver, Properties properties){
if (getElement_ShipButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "ShipButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShipButton(driver, properties)==null) return null;
}
ShipButton.isDisplayed();
return ShipButton;
}

public WebElement verifyEnabled_ShipButton(Properties properties) throws Exception {
try{
ShipButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShipButton.isEnabled()) {
throw new Exception("ShipButton is not Enabled");
}
return ShipButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "ShipButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ShipToTransitPointButton(Properties properties){
ShipToTransitPointButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipToTransitPointButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToTransitPointButton).click(ShipToTransitPointButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipToTransitPointButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipToTransitPointButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShipToTransitPointButton(String attributeName, String expectedValue){
if(ShipToTransitPointButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipToTransitPointButton(WebDriver driver, Properties properties){
if (getElement_ShipToTransitPointButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "ShipToTransitPointButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShipToTransitPointButton(driver, properties)==null) return null;
}
ShipToTransitPointButton.isDisplayed();
return ShipToTransitPointButton;
}

public WebElement verifyEnabled_ShipToTransitPointButton(Properties properties) throws Exception {
try{
ShipToTransitPointButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShipToTransitPointButton.isEnabled()) {
throw new Exception("ShipToTransitPointButton is not Enabled");
}
return ShipToTransitPointButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipToTransitPointButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "ShipToTransitPointButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_PreferredDeliveryMethosDropDown(String attributeName, String expectedValue){
if(PreferredDeliveryMethosDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PreferredDeliveryMethosDropDown(WebDriver driver, Properties properties){
if (getElement_PreferredDeliveryMethosDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "PreferredDeliveryMethosDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PreferredDeliveryMethosDropDown(driver, properties)==null) return null;
}
PreferredDeliveryMethosDropDown.isDisplayed();
return PreferredDeliveryMethosDropDown;
}

public WebElement verifyEnabled_PreferredDeliveryMethosDropDown(Properties properties) throws Exception {
try{
PreferredDeliveryMethosDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PreferredDeliveryMethosDropDown.isEnabled()) {
throw new Exception("PreferredDeliveryMethosDropDown is not Enabled");
}
return PreferredDeliveryMethosDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PreferredDeliveryMethosDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "PreferredDeliveryMethosDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PreferredDeliveryMethosDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (PreferredDeliveryMethosDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_PreferredDeliveryMethosDropDown(String inputdata, Properties properties){
new Select (PreferredDeliveryMethosDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PreferredDeliveryMethosDropDown(){
return new Select (PreferredDeliveryMethosDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PreferredDeliveryMethosDropDown(){
return new Select (PreferredDeliveryMethosDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_UpdateButton(Properties properties){
UpdateButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateButton).click(UpdateButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateButton(String attributeName, String expectedValue){
if(UpdateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateButton(WebDriver driver, Properties properties){
if (getElement_UpdateButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "UpdateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UpdateButton(driver, properties)==null) return null;
}
UpdateButton.isDisplayed();
return UpdateButton;
}

public WebElement verifyEnabled_UpdateButton(Properties properties) throws Exception {
try{
UpdateButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UpdateButton.isEnabled()) {
throw new Exception("UpdateButton is not Enabled");
}
return UpdateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UpdateButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "UpdateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_PackingReportsDropDown(String attributeName, String expectedValue){
if(PackingReportsDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PackingReportsDropDown(WebDriver driver, Properties properties){
if (getElement_PackingReportsDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "PackingReportsDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PackingReportsDropDown(driver, properties)==null) return null;
}
PackingReportsDropDown.isDisplayed();
return PackingReportsDropDown;
}

public WebElement verifyEnabled_PackingReportsDropDown(Properties properties) throws Exception {
try{
PackingReportsDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PackingReportsDropDown.isEnabled()) {
throw new Exception("PackingReportsDropDown is not Enabled");
}
return PackingReportsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PackingReportsDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "PackingReportsDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PackingReportsDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (PackingReportsDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_PackingReportsDropDown(String inputdata, Properties properties){
new Select (PackingReportsDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PackingReportsDropDown(){
return new Select (PackingReportsDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PackingReportsDropDown(){
return new Select (PackingReportsDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_PrintPackingReportButton(Properties properties){
PrintPackingReportButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintPackingReportButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PrintPackingReportButton).click(PrintPackingReportButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintPackingReportButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintPackingReportButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintPackingReportButton(String attributeName, String expectedValue){
if(PrintPackingReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintPackingReportButton(WebDriver driver, Properties properties){
if (getElement_PrintPackingReportButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "PrintPackingReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PrintPackingReportButton(driver, properties)==null) return null;
}
PrintPackingReportButton.isDisplayed();
return PrintPackingReportButton;
}

public WebElement verifyEnabled_PrintPackingReportButton(Properties properties) throws Exception {
try{
PrintPackingReportButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PrintPackingReportButton.isEnabled()) {
throw new Exception("PrintPackingReportButton is not Enabled");
}
return PrintPackingReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintPackingReportButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "PrintPackingReportButton");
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
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "SearchResultRow1CheckBox");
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
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "SearchResultRow1CheckBox");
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
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "SearchResultRow1Link");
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
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "SearchResultRow1Link");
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

public boolean verifyAttribute_ShippingLabelsDropDown(String attributeName, String expectedValue){
if(ShippingLabelsDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShippingLabelsDropDown(WebDriver driver, Properties properties){
if (getElement_ShippingLabelsDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "ShippingLabelsDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShippingLabelsDropDown(driver, properties)==null) return null;
}
ShippingLabelsDropDown.isDisplayed();
return ShippingLabelsDropDown;
}

public WebElement verifyEnabled_ShippingLabelsDropDown(Properties properties) throws Exception {
try{
ShippingLabelsDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShippingLabelsDropDown.isEnabled()) {
throw new Exception("ShippingLabelsDropDown is not Enabled");
}
return ShippingLabelsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShippingLabelsDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "ShippingLabelsDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ShippingLabelsDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ShippingLabelsDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ShippingLabelsDropDown(String inputdata, Properties properties){
new Select (ShippingLabelsDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ShippingLabelsDropDown(){
return new Select (ShippingLabelsDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ShippingLabelsDropDown(){
return new Select (ShippingLabelsDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_NoOfLabelsDropDown(String attributeName, String expectedValue){
if(NoOfLabelsDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NoOfLabelsDropDown(WebDriver driver, Properties properties){
if (getElement_NoOfLabelsDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "NoOfLabelsDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NoOfLabelsDropDown(driver, properties)==null) return null;
}
NoOfLabelsDropDown.isDisplayed();
return NoOfLabelsDropDown;
}

public WebElement verifyEnabled_NoOfLabelsDropDown(Properties properties) throws Exception {
try{
NoOfLabelsDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NoOfLabelsDropDown.isEnabled()) {
throw new Exception("NoOfLabelsDropDown is not Enabled");
}
return NoOfLabelsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NoOfLabelsDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "NoOfLabelsDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_NoOfLabelsDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (NoOfLabelsDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_NoOfLabelsDropDown(String inputdata, Properties properties){
new Select (NoOfLabelsDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_NoOfLabelsDropDown(){
return new Select (NoOfLabelsDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_NoOfLabelsDropDown(){
return new Select (NoOfLabelsDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_PrintShippingLabelsButton(Properties properties){
PrintShippingLabelsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintShippingLabelsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PrintShippingLabelsButton).click(PrintShippingLabelsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintShippingLabelsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintShippingLabelsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintShippingLabelsButton(String attributeName, String expectedValue){
if(PrintShippingLabelsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintShippingLabelsButton(WebDriver driver, Properties properties){
if (getElement_PrintShippingLabelsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "PrintShippingLabelsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PrintShippingLabelsButton(driver, properties)==null) return null;
}
PrintShippingLabelsButton.isDisplayed();
return PrintShippingLabelsButton;
}

public WebElement verifyEnabled_PrintShippingLabelsButton(Properties properties) throws Exception {
try{
PrintShippingLabelsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PrintShippingLabelsButton.isEnabled()) {
throw new Exception("PrintShippingLabelsButton is not Enabled");
}
return PrintShippingLabelsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintShippingLabelsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "PrintShippingLabelsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_ManifestReportsDropDown(String attributeName, String expectedValue){
if(ManifestReportsDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ManifestReportsDropDown(WebDriver driver, Properties properties){
if (getElement_ManifestReportsDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "ManifestReportsDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ManifestReportsDropDown(driver, properties)==null) return null;
}
ManifestReportsDropDown.isDisplayed();
return ManifestReportsDropDown;
}

public WebElement verifyEnabled_ManifestReportsDropDown(Properties properties) throws Exception {
try{
ManifestReportsDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ManifestReportsDropDown.isEnabled()) {
throw new Exception("ManifestReportsDropDown is not Enabled");
}
return ManifestReportsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ManifestReportsDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "ManifestReportsDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ManifestReportsDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ManifestReportsDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ManifestReportsDropDown(String inputdata, Properties properties){
new Select (ManifestReportsDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ManifestReportsDropDown(){
return new Select (ManifestReportsDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ManifestReportsDropDown(){
return new Select (ManifestReportsDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_PrintManifestReportButton(Properties properties){
PrintManifestReportButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintManifestReportButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PrintManifestReportButton).click(PrintManifestReportButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PrintManifestReportButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintManifestReportButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintManifestReportButton(String attributeName, String expectedValue){
if(PrintManifestReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintManifestReportButton(WebDriver driver, Properties properties){
if (getElement_PrintManifestReportButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "PrintManifestReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PrintManifestReportButton(driver, properties)==null) return null;
}
PrintManifestReportButton.isDisplayed();
return PrintManifestReportButton;
}

public WebElement verifyEnabled_PrintManifestReportButton(Properties properties) throws Exception {
try{
PrintManifestReportButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PrintManifestReportButton.isEnabled()) {
throw new Exception("PrintManifestReportButton is not Enabled");
}
return PrintManifestReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintManifestReportButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "PrintManifestReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_infoMessageLabel(Properties properties){
infoMessageLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_infoMessageLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(infoMessageLabel).click(infoMessageLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_infoMessageLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", infoMessageLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_infoMessageLabel(){
return infoMessageLabel.getText();
}

public void assertText_infoMessageLabel(String expectedValue){
Assert.assertEquals(expectedValue, infoMessageLabel.getText());
}

public boolean verifyText_infoMessageLabel(String expectedValue){
if(infoMessageLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_infoMessageLabel(String attributeName, String expectedValue){
if(infoMessageLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_infoMessageLabel(WebDriver driver, Properties properties){
if (getElement_infoMessageLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SrchPickShipReqPg.PAGE, "infoMessageLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_infoMessageLabel(driver, properties)==null) return null;
}
infoMessageLabel.isDisplayed();
return infoMessageLabel;
}

public WebElement verifyEnabled_infoMessageLabel(Properties properties) throws Exception {
try{
infoMessageLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!infoMessageLabel.isEnabled()) {
throw new Exception("infoMessageLabel is not Enabled");
}
return infoMessageLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_infoMessageLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SrchPickShipReqPg.PAGE, "infoMessageLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_infoMessageLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(infoMessageLabel).perform();
infoMessageLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_SrchPickShipReqPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [ShipToHPTextBox]";
if (verifyPresent_ShipToHPTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [ShipToHPSearchLink]";
if (verifyPresent_ShipToHPSearchLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [ShipFromHPDropDown]";
if (verifyPresent_ShipFromHPDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [ReqStatusDropDown]";
if (verifyPresent_ReqStatusDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [ReqIDTextBox]";
if (verifyPresent_ReqIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [OverrideHPSecurityCheckBox]";
if (verifyPresent_OverrideHPSecurityCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [CancelReqButton]";
if (verifyPresent_CancelReqButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [DeliveredButton]";
if (verifyPresent_DeliveredButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [PickListButton]";
if (verifyPresent_PickListButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [PrintPickListButton]";
if (verifyPresent_PrintPickListButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [PackShipButton]";
if (verifyPresent_PackShipButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [FastTrackPackButton]";
if (verifyPresent_FastTrackPackButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [CreateManifestButton]";
if (verifyPresent_CreateManifestButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [ResetToPackedButton]";
if (verifyPresent_ResetToPackedButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [ShipButton]";
if (verifyPresent_ShipButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [ShipToTransitPointButton]";
if (verifyPresent_ShipToTransitPointButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [PreferredDeliveryMethosDropDown]";
if (verifyPresent_PreferredDeliveryMethosDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [UpdateButton]";
if (verifyPresent_UpdateButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [PackingReportsDropDown]";
if (verifyPresent_PackingReportsDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [PrintPackingReportButton]";
if (verifyPresent_PrintPackingReportButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [ShippingLabelsDropDown]";
if (verifyPresent_ShippingLabelsDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [NoOfLabelsDropDown]";
if (verifyPresent_NoOfLabelsDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [PrintShippingLabelsButton]";
if (verifyPresent_PrintShippingLabelsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [ManifestReportsDropDown]";
if (verifyPresent_ManifestReportsDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [PrintManifestReportButton]";
if (verifyPresent_PrintManifestReportButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
