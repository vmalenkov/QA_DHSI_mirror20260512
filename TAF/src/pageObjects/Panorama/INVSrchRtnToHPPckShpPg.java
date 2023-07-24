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

public class INVSrchRtnToHPPckShpPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INVSrchRtnToHPPckShpPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipFromHPDropDown")
private WebElement ShipFromHPDropDown;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipToHPSearchLink")
private WebElement ShipToHPSearchLink;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipToHPTextBox")
private WebElement ShipToHPTextBox;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RetStatusDropDown")
private WebElement RetStatusDropDown;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RetTypeDropDown")
private WebElement RetTypeDropDown;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RetIDTextBox")
private WebElement RetIDTextBox;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OverrideHPSecurityCheckBox")
private WebElement OverrideHPSecurityCheckBox;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeliveredButton")
private WebElement DeliveredButton;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PickListButton")
private WebElement PickListButton;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PrintPickListButton")
private WebElement PrintPickListButton;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PackShipButton")
private WebElement PackShipButton;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FastTrackPackButton")
private WebElement FastTrackPackButton;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateManifestButton")
private WebElement CreateManifestButton;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResetToPackedButton")
private WebElement ResetToPackedButton;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipButton")
private WebElement ShipButton;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipToTransitPointButton")
private WebElement ShipToTransitPointButton;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchResultRow1CheckBox")
private WebElement SearchResultRow1CheckBox;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PackingReportsDropDown")
private WebElement PackingReportsDropDown;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PackingReportsButton")
private WebElement PackingReportsButton;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShippingLabelsDropDown")
private WebElement ShippingLabelsDropDown;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShippingLabelsTextBox")
private WebElement ShippingLabelsTextBox;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShippingLabelsButton")
private WebElement ShippingLabelsButton;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ManifestReportsDropDown")
private WebElement ManifestReportsDropDown;

@SearchWith (inPage = INVSrchRtnToHPPckShpPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ManifestReportsButton")
private WebElement ManifestReportsButton;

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
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "PageTitleLabel");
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
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "ShipFromHPDropDown");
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
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "ShipFromHPDropDown");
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
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "ShipToHPSearchLink");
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
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "ShipToHPSearchLink");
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
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "ShipToHPTextBox");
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
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "ShipToHPTextBox");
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
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "RetStatusDropDown");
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
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "RetStatusDropDown");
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
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "RetTypeDropDown");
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
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "RetTypeDropDown");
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
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "RetIDTextBox");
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
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "RetIDTextBox");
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
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "OverrideHPSecurityCheckBox");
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
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "OverrideHPSecurityCheckBox");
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
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "SearchButton");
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
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "SearchButton");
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
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "DeliveredButton");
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
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "DeliveredButton");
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
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "PickListButton");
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
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "PickListButton");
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
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "PrintPickListButton");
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
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "PrintPickListButton");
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
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "PackShipButton");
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
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "PackShipButton");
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
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "FastTrackPackButton");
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
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "FastTrackPackButton");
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
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "CreateManifestButton");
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
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "CreateManifestButton");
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
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "ResetToPackedButton");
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
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "ResetToPackedButton");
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
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "ShipButton");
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
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "ShipButton");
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
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "ShipToTransitPointButton");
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
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "ShipToTransitPointButton");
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
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "SearchResultRow1CheckBox");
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
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "SearchResultRow1CheckBox");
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
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "PackingReportsDropDown");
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
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "PackingReportsDropDown");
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

public void click_PackingReportsButton(Properties properties){
PackingReportsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PackingReportsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PackingReportsButton).click(PackingReportsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PackingReportsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PackingReportsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PackingReportsButton(String attributeName, String expectedValue){
if(PackingReportsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PackingReportsButton(WebDriver driver, Properties properties){
if (getElement_PackingReportsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "PackingReportsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PackingReportsButton(driver, properties)==null) return null;
}
PackingReportsButton.isDisplayed();
return PackingReportsButton;
}

public WebElement verifyEnabled_PackingReportsButton(Properties properties) throws Exception {
try{
PackingReportsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PackingReportsButton.isEnabled()) {
throw new Exception("PackingReportsButton is not Enabled");
}
return PackingReportsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PackingReportsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "PackingReportsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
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
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "ShippingLabelsDropDown");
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
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "ShippingLabelsDropDown");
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

public void fill_ShippingLabelsTextBox(String expectedValue, long millis) throws Exception {
ShippingLabelsTextBox.clear();
if(expectedValue.trim().length()>0){
ShippingLabelsTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ShippingLabelsTextBox(Properties properties){
ShippingLabelsTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShippingLabelsTextBox(Properties properties){
ShippingLabelsTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ShippingLabelsTextBox(){
return ShippingLabelsTextBox.getAttribute("value");
}

public void assertText_ShippingLabelsTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ShippingLabelsTextBox.getText());
}

public boolean verifyText_ShippingLabelsTextBox(String expectedValue){
if(ShippingLabelsTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShippingLabelsTextBox(String attributeName, String expectedValue){
if(ShippingLabelsTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShippingLabelsTextBox(WebDriver driver, Properties properties){
if (getElement_ShippingLabelsTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "ShippingLabelsTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShippingLabelsTextBox(driver, properties)==null) return null;
}
ShippingLabelsTextBox.isDisplayed();
return ShippingLabelsTextBox;
}

public WebElement verifyEnabled_ShippingLabelsTextBox(Properties properties) throws Exception {
try{
ShippingLabelsTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShippingLabelsTextBox.isEnabled()) {
throw new Exception("ShippingLabelsTextBox is not Enabled");
}
return ShippingLabelsTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShippingLabelsTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "ShippingLabelsTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShippingLabelsTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShippingLabelsTextBox).perform();
ShippingLabelsTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShippingLabelsButton(Properties properties){
ShippingLabelsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShippingLabelsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShippingLabelsButton).click(ShippingLabelsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShippingLabelsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShippingLabelsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShippingLabelsButton(String attributeName, String expectedValue){
if(ShippingLabelsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShippingLabelsButton(WebDriver driver, Properties properties){
if (getElement_ShippingLabelsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "ShippingLabelsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShippingLabelsButton(driver, properties)==null) return null;
}
ShippingLabelsButton.isDisplayed();
return ShippingLabelsButton;
}

public WebElement verifyEnabled_ShippingLabelsButton(Properties properties) throws Exception {
try{
ShippingLabelsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShippingLabelsButton.isEnabled()) {
throw new Exception("ShippingLabelsButton is not Enabled");
}
return ShippingLabelsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShippingLabelsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "ShippingLabelsButton");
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
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "ManifestReportsDropDown");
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
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "ManifestReportsDropDown");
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

public void click_ManifestReportsButton(Properties properties){
ManifestReportsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManifestReportsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ManifestReportsButton).click(ManifestReportsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManifestReportsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ManifestReportsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ManifestReportsButton(String attributeName, String expectedValue){
if(ManifestReportsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ManifestReportsButton(WebDriver driver, Properties properties){
if (getElement_ManifestReportsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVSrchRtnToHPPckShpPg.PAGE, "ManifestReportsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ManifestReportsButton(driver, properties)==null) return null;
}
ManifestReportsButton.isDisplayed();
return ManifestReportsButton;
}

public WebElement verifyEnabled_ManifestReportsButton(Properties properties) throws Exception {
try{
ManifestReportsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ManifestReportsButton.isEnabled()) {
throw new Exception("ManifestReportsButton is not Enabled");
}
return ManifestReportsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ManifestReportsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVSrchRtnToHPPckShpPg.PAGE, "ManifestReportsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INVSrchRtnToHPPckShpPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [ShipFromHPDropDown]";
if (verifyPresent_ShipFromHPDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [ShipToHPSearchLink]";
if (verifyPresent_ShipToHPSearchLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [ShipToHPTextBox]";
if (verifyPresent_ShipToHPTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [RetStatusDropDown]";
if (verifyPresent_RetStatusDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [RetTypeDropDown]";
if (verifyPresent_RetTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [RetIDTextBox]";
if (verifyPresent_RetIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [OverrideHPSecurityCheckBox]";
if (verifyPresent_OverrideHPSecurityCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [DeliveredButton]";
if (verifyPresent_DeliveredButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [PickListButton]";
if (verifyPresent_PickListButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [PrintPickListButton]";
if (verifyPresent_PrintPickListButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [PackShipButton]";
if (verifyPresent_PackShipButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [FastTrackPackButton]";
if (verifyPresent_FastTrackPackButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [CreateManifestButton]";
if (verifyPresent_CreateManifestButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [ResetToPackedButton]";
if (verifyPresent_ResetToPackedButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [ShipButton]";
if (verifyPresent_ShipButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [ShipToTransitPointButton]";
if (verifyPresent_ShipToTransitPointButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [PackingReportsDropDown]";
if (verifyPresent_PackingReportsDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [PackingReportsButton]";
if (verifyPresent_PackingReportsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [ShippingLabelsDropDown]";
if (verifyPresent_ShippingLabelsDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [ShippingLabelsTextBox]";
if (verifyPresent_ShippingLabelsTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [ShippingLabelsButton]";
if (verifyPresent_ShippingLabelsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [ManifestReportsDropDown]";
if (verifyPresent_ManifestReportsDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVSrchRtnToHPPckShpPg [ManifestReportsButton]";
if (verifyPresent_ManifestReportsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
