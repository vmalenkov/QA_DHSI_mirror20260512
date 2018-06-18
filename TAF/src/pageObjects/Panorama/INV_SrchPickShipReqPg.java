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

@SearchWith (inPage = INV_SrchPickShipReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipToHPDropDown")
private WebElement ShipToHPDropDown;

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

public void click_PageTitleLabel(){
PageTitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).click(PageTitleLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PageTitleLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PageTitleLabel(){
if (getElement_PageTitleLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PageTitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PageTitleLabel()==null) return null;
}
PageTitleLabel.isDisplayed();
return PageTitleLabel;
}

public WebElement verifyEnabled_PageTitleLabel() throws Exception {
try{
PageTitleLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PageTitleLabel.isEnabled()) {
throw new Exception("PageTitleLabel is not Enabled");
}
return PageTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PageTitleLabel(){
try{
return waitForObject(this.PAGE, "PageTitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PageTitleLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).perform();
PageTitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShipToHPDropDown(String attributeName, String expectedValue){
if(ShipToHPDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipToHPDropDown(){
if (getElement_ShipToHPDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ShipToHPDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ShipToHPDropDown()==null) return null;
}
ShipToHPDropDown.isDisplayed();
return ShipToHPDropDown;
}

public WebElement verifyEnabled_ShipToHPDropDown() throws Exception {
try{
ShipToHPDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ShipToHPDropDown.isEnabled()) {
throw new Exception("ShipToHPDropDown is not Enabled");
}
return ShipToHPDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipToHPDropDown(){
try{
return waitForObject(this.PAGE, "ShipToHPDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ShipToHPDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ShipToHPDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ShipToHPDropDown(String inputdata){
new Select (ShipToHPDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ShipToHPDropDown(){
return new Select (ShipToHPDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ShipToHPDropDown(){
return new Select (ShipToHPDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_ShipToHPSearchLink(){
ShipToHPSearchLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPSearchLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToHPSearchLink).click(ShipToHPSearchLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPSearchLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipToHPSearchLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ShipToHPSearchLink(){
if (getElement_ShipToHPSearchLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ShipToHPSearchLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ShipToHPSearchLink()==null) return null;
}
ShipToHPSearchLink.isDisplayed();
return ShipToHPSearchLink;
}

public WebElement verifyEnabled_ShipToHPSearchLink() throws Exception {
try{
ShipToHPSearchLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ShipToHPSearchLink.isEnabled()) {
throw new Exception("ShipToHPSearchLink is not Enabled");
}
return ShipToHPSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipToHPSearchLink(){
try{
return waitForObject(this.PAGE, "ShipToHPSearchLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipToHPSearchLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToHPSearchLink).perform();
ShipToHPSearchLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShipFromHPDropDown(String attributeName, String expectedValue){
if(ShipFromHPDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipFromHPDropDown(){
if (getElement_ShipFromHPDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ShipFromHPDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ShipFromHPDropDown()==null) return null;
}
ShipFromHPDropDown.isDisplayed();
return ShipFromHPDropDown;
}

public WebElement verifyEnabled_ShipFromHPDropDown() throws Exception {
try{
ShipFromHPDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ShipFromHPDropDown.isEnabled()) {
throw new Exception("ShipFromHPDropDown is not Enabled");
}
return ShipFromHPDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipFromHPDropDown(){
try{
return waitForObject(this.PAGE, "ShipFromHPDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ShipFromHPDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ShipFromHPDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ShipFromHPDropDown(String inputdata){
new Select (ShipFromHPDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ReqStatusDropDown(){
if (getElement_ReqStatusDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReqStatusDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReqStatusDropDown()==null) return null;
}
ReqStatusDropDown.isDisplayed();
return ReqStatusDropDown;
}

public WebElement verifyEnabled_ReqStatusDropDown() throws Exception {
try{
ReqStatusDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReqStatusDropDown.isEnabled()) {
throw new Exception("ReqStatusDropDown is not Enabled");
}
return ReqStatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReqStatusDropDown(){
try{
return waitForObject(this.PAGE, "ReqStatusDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReqStatusDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ReqStatusDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ReqStatusDropDown(String inputdata){
new Select (ReqStatusDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public  void clear_ReqIDTextBox(){
ReqIDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReqIDTextBox(){
ReqIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ReqIDTextBox(){
if (getElement_ReqIDTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReqIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReqIDTextBox()==null) return null;
}
ReqIDTextBox.isDisplayed();
return ReqIDTextBox;
}

public WebElement verifyEnabled_ReqIDTextBox() throws Exception {
try{
ReqIDTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReqIDTextBox.isEnabled()) {
throw new Exception("ReqIDTextBox is not Enabled");
}
return ReqIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReqIDTextBox(){
try{
return waitForObject(this.PAGE, "ReqIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReqIDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReqIDTextBox).perform();
ReqIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_OverrideHPSecurityCheckBox(String attributeName, String expectedValue){
if(OverrideHPSecurityCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OverrideHPSecurityCheckBox(){
if (getElement_OverrideHPSecurityCheckBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "OverrideHPSecurityCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_OverrideHPSecurityCheckBox()==null) return null;
}
OverrideHPSecurityCheckBox.isDisplayed();
return OverrideHPSecurityCheckBox;
}

public WebElement verifyEnabled_OverrideHPSecurityCheckBox() throws Exception {
try{
OverrideHPSecurityCheckBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!OverrideHPSecurityCheckBox.isEnabled()) {
throw new Exception("OverrideHPSecurityCheckBox is not Enabled");
}
return OverrideHPSecurityCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OverrideHPSecurityCheckBox(){
try{
return waitForObject(this.PAGE, "OverrideHPSecurityCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_OverrideHPSecurityCheckBox(){
if(!OverrideHPSecurityCheckBox.isSelected()){
OverrideHPSecurityCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_OverrideHPSecurityCheckBox(){
if(OverrideHPSecurityCheckBox.isSelected()){
OverrideHPSecurityCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_OverrideHPSecurityCheckBox(){
return OverrideHPSecurityCheckBox.isSelected();
}

public void click_SearchButton(){
SearchButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchButton).click(SearchButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchButton(String attributeName, String expectedValue){
if(SearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchButton(){
if (getElement_SearchButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SearchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SearchButton()==null) return null;
}
SearchButton.isDisplayed();
return SearchButton;
}

public WebElement verifyEnabled_SearchButton() throws Exception {
try{
SearchButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SearchButton.isEnabled()) {
throw new Exception("SearchButton is not Enabled");
}
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchButton(){
try{
return waitForObject(this.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelReqButton(){
CancelReqButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelReqButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CancelReqButton).click(CancelReqButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelReqButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelReqButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelReqButton(String attributeName, String expectedValue){
if(CancelReqButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelReqButton(){
if (getElement_CancelReqButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CancelReqButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CancelReqButton()==null) return null;
}
CancelReqButton.isDisplayed();
return CancelReqButton;
}

public WebElement verifyEnabled_CancelReqButton() throws Exception {
try{
CancelReqButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CancelReqButton.isEnabled()) {
throw new Exception("CancelReqButton is not Enabled");
}
return CancelReqButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelReqButton(){
try{
return waitForObject(this.PAGE, "CancelReqButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DeliveredButton(){
DeliveredButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeliveredButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DeliveredButton).click(DeliveredButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeliveredButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeliveredButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeliveredButton(String attributeName, String expectedValue){
if(DeliveredButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeliveredButton(){
if (getElement_DeliveredButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "DeliveredButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_DeliveredButton()==null) return null;
}
DeliveredButton.isDisplayed();
return DeliveredButton;
}

public WebElement verifyEnabled_DeliveredButton() throws Exception {
try{
DeliveredButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!DeliveredButton.isEnabled()) {
throw new Exception("DeliveredButton is not Enabled");
}
return DeliveredButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeliveredButton(){
try{
return waitForObject(this.PAGE, "DeliveredButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PickListButton(){
PickListButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PickListButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PickListButton).click(PickListButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PickListButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PickListButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PickListButton(String attributeName, String expectedValue){
if(PickListButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PickListButton(){
if (getElement_PickListButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PickListButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PickListButton()==null) return null;
}
PickListButton.isDisplayed();
return PickListButton;
}

public WebElement verifyEnabled_PickListButton() throws Exception {
try{
PickListButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PickListButton.isEnabled()) {
throw new Exception("PickListButton is not Enabled");
}
return PickListButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PickListButton(){
try{
return waitForObject(this.PAGE, "PickListButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PrintPickListButton(){
PrintPickListButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintPickListButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PrintPickListButton).click(PrintPickListButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintPickListButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintPickListButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintPickListButton(String attributeName, String expectedValue){
if(PrintPickListButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintPickListButton(){
if (getElement_PrintPickListButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PrintPickListButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PrintPickListButton()==null) return null;
}
PrintPickListButton.isDisplayed();
return PrintPickListButton;
}

public WebElement verifyEnabled_PrintPickListButton() throws Exception {
try{
PrintPickListButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PrintPickListButton.isEnabled()) {
throw new Exception("PrintPickListButton is not Enabled");
}
return PrintPickListButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintPickListButton(){
try{
return waitForObject(this.PAGE, "PrintPickListButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PackShipButton(){
PackShipButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PackShipButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PackShipButton).click(PackShipButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PackShipButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PackShipButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PackShipButton(String attributeName, String expectedValue){
if(PackShipButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PackShipButton(){
if (getElement_PackShipButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PackShipButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PackShipButton()==null) return null;
}
PackShipButton.isDisplayed();
return PackShipButton;
}

public WebElement verifyEnabled_PackShipButton() throws Exception {
try{
PackShipButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PackShipButton.isEnabled()) {
throw new Exception("PackShipButton is not Enabled");
}
return PackShipButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PackShipButton(){
try{
return waitForObject(this.PAGE, "PackShipButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_FastTrackPackButton(){
FastTrackPackButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FastTrackPackButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FastTrackPackButton).click(FastTrackPackButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FastTrackPackButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FastTrackPackButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_FastTrackPackButton(String attributeName, String expectedValue){
if(FastTrackPackButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FastTrackPackButton(){
if (getElement_FastTrackPackButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "FastTrackPackButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_FastTrackPackButton()==null) return null;
}
FastTrackPackButton.isDisplayed();
return FastTrackPackButton;
}

public WebElement verifyEnabled_FastTrackPackButton() throws Exception {
try{
FastTrackPackButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!FastTrackPackButton.isEnabled()) {
throw new Exception("FastTrackPackButton is not Enabled");
}
return FastTrackPackButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FastTrackPackButton(){
try{
return waitForObject(this.PAGE, "FastTrackPackButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateManifestButton(){
CreateManifestButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateManifestButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CreateManifestButton).click(CreateManifestButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateManifestButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateManifestButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateManifestButton(String attributeName, String expectedValue){
if(CreateManifestButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateManifestButton(){
if (getElement_CreateManifestButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CreateManifestButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CreateManifestButton()==null) return null;
}
CreateManifestButton.isDisplayed();
return CreateManifestButton;
}

public WebElement verifyEnabled_CreateManifestButton() throws Exception {
try{
CreateManifestButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CreateManifestButton.isEnabled()) {
throw new Exception("CreateManifestButton is not Enabled");
}
return CreateManifestButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateManifestButton(){
try{
return waitForObject(this.PAGE, "CreateManifestButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ResetToPackedButton(){
ResetToPackedButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResetToPackedButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ResetToPackedButton).click(ResetToPackedButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResetToPackedButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResetToPackedButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ResetToPackedButton(String attributeName, String expectedValue){
if(ResetToPackedButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResetToPackedButton(){
if (getElement_ResetToPackedButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ResetToPackedButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ResetToPackedButton()==null) return null;
}
ResetToPackedButton.isDisplayed();
return ResetToPackedButton;
}

public WebElement verifyEnabled_ResetToPackedButton() throws Exception {
try{
ResetToPackedButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ResetToPackedButton.isEnabled()) {
throw new Exception("ResetToPackedButton is not Enabled");
}
return ResetToPackedButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResetToPackedButton(){
try{
return waitForObject(this.PAGE, "ResetToPackedButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ShipButton(){
ShipButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShipButton).click(ShipButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShipButton(String attributeName, String expectedValue){
if(ShipButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipButton(){
if (getElement_ShipButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ShipButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ShipButton()==null) return null;
}
ShipButton.isDisplayed();
return ShipButton;
}

public WebElement verifyEnabled_ShipButton() throws Exception {
try{
ShipButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ShipButton.isEnabled()) {
throw new Exception("ShipButton is not Enabled");
}
return ShipButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipButton(){
try{
return waitForObject(this.PAGE, "ShipButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ShipToTransitPointButton(){
ShipToTransitPointButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipToTransitPointButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToTransitPointButton).click(ShipToTransitPointButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipToTransitPointButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipToTransitPointButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShipToTransitPointButton(String attributeName, String expectedValue){
if(ShipToTransitPointButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipToTransitPointButton(){
if (getElement_ShipToTransitPointButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ShipToTransitPointButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ShipToTransitPointButton()==null) return null;
}
ShipToTransitPointButton.isDisplayed();
return ShipToTransitPointButton;
}

public WebElement verifyEnabled_ShipToTransitPointButton() throws Exception {
try{
ShipToTransitPointButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ShipToTransitPointButton.isEnabled()) {
throw new Exception("ShipToTransitPointButton is not Enabled");
}
return ShipToTransitPointButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipToTransitPointButton(){
try{
return waitForObject(this.PAGE, "ShipToTransitPointButton");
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

public WebElement verifyPresent_PreferredDeliveryMethosDropDown(){
if (getElement_PreferredDeliveryMethosDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PreferredDeliveryMethosDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PreferredDeliveryMethosDropDown()==null) return null;
}
PreferredDeliveryMethosDropDown.isDisplayed();
return PreferredDeliveryMethosDropDown;
}

public WebElement verifyEnabled_PreferredDeliveryMethosDropDown() throws Exception {
try{
PreferredDeliveryMethosDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PreferredDeliveryMethosDropDown.isEnabled()) {
throw new Exception("PreferredDeliveryMethosDropDown is not Enabled");
}
return PreferredDeliveryMethosDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PreferredDeliveryMethosDropDown(){
try{
return waitForObject(this.PAGE, "PreferredDeliveryMethosDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PreferredDeliveryMethosDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (PreferredDeliveryMethosDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_PreferredDeliveryMethosDropDown(String inputdata){
new Select (PreferredDeliveryMethosDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PreferredDeliveryMethosDropDown(){
return new Select (PreferredDeliveryMethosDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PreferredDeliveryMethosDropDown(){
return new Select (PreferredDeliveryMethosDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_UpdateButton(){
UpdateButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateButton).click(UpdateButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateButton(String attributeName, String expectedValue){
if(UpdateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateButton(){
if (getElement_UpdateButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "UpdateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_UpdateButton()==null) return null;
}
UpdateButton.isDisplayed();
return UpdateButton;
}

public WebElement verifyEnabled_UpdateButton() throws Exception {
try{
UpdateButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!UpdateButton.isEnabled()) {
throw new Exception("UpdateButton is not Enabled");
}
return UpdateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UpdateButton(){
try{
return waitForObject(this.PAGE, "UpdateButton");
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

public WebElement verifyPresent_PackingReportsDropDown(){
if (getElement_PackingReportsDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PackingReportsDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PackingReportsDropDown()==null) return null;
}
PackingReportsDropDown.isDisplayed();
return PackingReportsDropDown;
}

public WebElement verifyEnabled_PackingReportsDropDown() throws Exception {
try{
PackingReportsDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PackingReportsDropDown.isEnabled()) {
throw new Exception("PackingReportsDropDown is not Enabled");
}
return PackingReportsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PackingReportsDropDown(){
try{
return waitForObject(this.PAGE, "PackingReportsDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PackingReportsDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (PackingReportsDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_PackingReportsDropDown(String inputdata){
new Select (PackingReportsDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PackingReportsDropDown(){
return new Select (PackingReportsDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PackingReportsDropDown(){
return new Select (PackingReportsDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_PrintPackingReportButton(){
PrintPackingReportButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintPackingReportButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PrintPackingReportButton).click(PrintPackingReportButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintPackingReportButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintPackingReportButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintPackingReportButton(String attributeName, String expectedValue){
if(PrintPackingReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintPackingReportButton(){
if (getElement_PrintPackingReportButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PrintPackingReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PrintPackingReportButton()==null) return null;
}
PrintPackingReportButton.isDisplayed();
return PrintPackingReportButton;
}

public WebElement verifyEnabled_PrintPackingReportButton() throws Exception {
try{
PrintPackingReportButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PrintPackingReportButton.isEnabled()) {
throw new Exception("PrintPackingReportButton is not Enabled");
}
return PrintPackingReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintPackingReportButton(){
try{
return waitForObject(this.PAGE, "PrintPackingReportButton");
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

public WebElement verifyPresent_SearchResultRow1CheckBox(){
if (getElement_SearchResultRow1CheckBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SearchResultRow1CheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SearchResultRow1CheckBox()==null) return null;
}
SearchResultRow1CheckBox.isDisplayed();
return SearchResultRow1CheckBox;
}

public WebElement verifyEnabled_SearchResultRow1CheckBox() throws Exception {
try{
SearchResultRow1CheckBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SearchResultRow1CheckBox.isEnabled()) {
throw new Exception("SearchResultRow1CheckBox is not Enabled");
}
return SearchResultRow1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchResultRow1CheckBox(){
try{
return waitForObject(this.PAGE, "SearchResultRow1CheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SearchResultRow1CheckBox(){
if(!SearchResultRow1CheckBox.isSelected()){
SearchResultRow1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_SearchResultRow1CheckBox(){
if(SearchResultRow1CheckBox.isSelected()){
SearchResultRow1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SearchResultRow1CheckBox(){
return SearchResultRow1CheckBox.isSelected();
}

public void click_SearchResultRow1Link(){
SearchResultRow1Link.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchResultRow1Link_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchResultRow1Link).click(SearchResultRow1Link).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchResultRow1Link_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchResultRow1Link);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_SearchResultRow1Link(){
if (getElement_SearchResultRow1Link() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SearchResultRow1Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SearchResultRow1Link()==null) return null;
}
SearchResultRow1Link.isDisplayed();
return SearchResultRow1Link;
}

public WebElement verifyEnabled_SearchResultRow1Link() throws Exception {
try{
SearchResultRow1Link.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SearchResultRow1Link.isEnabled()) {
throw new Exception("SearchResultRow1Link is not Enabled");
}
return SearchResultRow1Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchResultRow1Link(){
try{
return waitForObject(this.PAGE, "SearchResultRow1Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchResultRow1Link(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchResultRow1Link).perform();
SearchResultRow1Link.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShippingLabelsDropDown(String attributeName, String expectedValue){
if(ShippingLabelsDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShippingLabelsDropDown(){
if (getElement_ShippingLabelsDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ShippingLabelsDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ShippingLabelsDropDown()==null) return null;
}
ShippingLabelsDropDown.isDisplayed();
return ShippingLabelsDropDown;
}

public WebElement verifyEnabled_ShippingLabelsDropDown() throws Exception {
try{
ShippingLabelsDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ShippingLabelsDropDown.isEnabled()) {
throw new Exception("ShippingLabelsDropDown is not Enabled");
}
return ShippingLabelsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShippingLabelsDropDown(){
try{
return waitForObject(this.PAGE, "ShippingLabelsDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ShippingLabelsDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ShippingLabelsDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ShippingLabelsDropDown(String inputdata){
new Select (ShippingLabelsDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_NoOfLabelsDropDown(){
if (getElement_NoOfLabelsDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "NoOfLabelsDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_NoOfLabelsDropDown()==null) return null;
}
NoOfLabelsDropDown.isDisplayed();
return NoOfLabelsDropDown;
}

public WebElement verifyEnabled_NoOfLabelsDropDown() throws Exception {
try{
NoOfLabelsDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!NoOfLabelsDropDown.isEnabled()) {
throw new Exception("NoOfLabelsDropDown is not Enabled");
}
return NoOfLabelsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NoOfLabelsDropDown(){
try{
return waitForObject(this.PAGE, "NoOfLabelsDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_NoOfLabelsDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (NoOfLabelsDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_NoOfLabelsDropDown(String inputdata){
new Select (NoOfLabelsDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_NoOfLabelsDropDown(){
return new Select (NoOfLabelsDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_NoOfLabelsDropDown(){
return new Select (NoOfLabelsDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_PrintShippingLabelsButton(){
PrintShippingLabelsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintShippingLabelsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PrintShippingLabelsButton).click(PrintShippingLabelsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintShippingLabelsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintShippingLabelsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintShippingLabelsButton(String attributeName, String expectedValue){
if(PrintShippingLabelsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintShippingLabelsButton(){
if (getElement_PrintShippingLabelsButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PrintShippingLabelsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PrintShippingLabelsButton()==null) return null;
}
PrintShippingLabelsButton.isDisplayed();
return PrintShippingLabelsButton;
}

public WebElement verifyEnabled_PrintShippingLabelsButton() throws Exception {
try{
PrintShippingLabelsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PrintShippingLabelsButton.isEnabled()) {
throw new Exception("PrintShippingLabelsButton is not Enabled");
}
return PrintShippingLabelsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintShippingLabelsButton(){
try{
return waitForObject(this.PAGE, "PrintShippingLabelsButton");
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

public WebElement verifyPresent_ManifestReportsDropDown(){
if (getElement_ManifestReportsDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ManifestReportsDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ManifestReportsDropDown()==null) return null;
}
ManifestReportsDropDown.isDisplayed();
return ManifestReportsDropDown;
}

public WebElement verifyEnabled_ManifestReportsDropDown() throws Exception {
try{
ManifestReportsDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ManifestReportsDropDown.isEnabled()) {
throw new Exception("ManifestReportsDropDown is not Enabled");
}
return ManifestReportsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ManifestReportsDropDown(){
try{
return waitForObject(this.PAGE, "ManifestReportsDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ManifestReportsDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ManifestReportsDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ManifestReportsDropDown(String inputdata){
new Select (ManifestReportsDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ManifestReportsDropDown(){
return new Select (ManifestReportsDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ManifestReportsDropDown(){
return new Select (ManifestReportsDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_PrintManifestReportButton(){
PrintManifestReportButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintManifestReportButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PrintManifestReportButton).click(PrintManifestReportButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintManifestReportButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintManifestReportButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintManifestReportButton(String attributeName, String expectedValue){
if(PrintManifestReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintManifestReportButton(){
if (getElement_PrintManifestReportButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PrintManifestReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PrintManifestReportButton()==null) return null;
}
PrintManifestReportButton.isDisplayed();
return PrintManifestReportButton;
}

public WebElement verifyEnabled_PrintManifestReportButton() throws Exception {
try{
PrintManifestReportButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PrintManifestReportButton.isEnabled()) {
throw new Exception("PrintManifestReportButton is not Enabled");
}
return PrintManifestReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintManifestReportButton(){
try{
return waitForObject(this.PAGE, "PrintManifestReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_infoMessageLabel(){
infoMessageLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_infoMessageLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(infoMessageLabel).click(infoMessageLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_infoMessageLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", infoMessageLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_infoMessageLabel(){
if (getElement_infoMessageLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "infoMessageLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_infoMessageLabel()==null) return null;
}
infoMessageLabel.isDisplayed();
return infoMessageLabel;
}

public WebElement verifyEnabled_infoMessageLabel() throws Exception {
try{
infoMessageLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!infoMessageLabel.isEnabled()) {
throw new Exception("infoMessageLabel is not Enabled");
}
return infoMessageLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_infoMessageLabel(){
try{
return waitForObject(this.PAGE, "infoMessageLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_infoMessageLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(infoMessageLabel).perform();
infoMessageLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "INV_SrchPickShipReqPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [ShipToHPDropDown]";
if (verifyPresent_ShipToHPDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [ShipToHPSearchLink]";
if (verifyPresent_ShipToHPSearchLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [ShipFromHPDropDown]";
if (verifyPresent_ShipFromHPDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [ReqStatusDropDown]";
if (verifyPresent_ReqStatusDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [ReqIDTextBox]";
if (verifyPresent_ReqIDTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [OverrideHPSecurityCheckBox]";
if (verifyPresent_OverrideHPSecurityCheckBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [SearchButton]";
if (verifyPresent_SearchButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [CancelReqButton]";
if (verifyPresent_CancelReqButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [DeliveredButton]";
if (verifyPresent_DeliveredButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [PickListButton]";
if (verifyPresent_PickListButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [PrintPickListButton]";
if (verifyPresent_PrintPickListButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [PackShipButton]";
if (verifyPresent_PackShipButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [FastTrackPackButton]";
if (verifyPresent_FastTrackPackButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [CreateManifestButton]";
if (verifyPresent_CreateManifestButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [ResetToPackedButton]";
if (verifyPresent_ResetToPackedButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [ShipButton]";
if (verifyPresent_ShipButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [ShipToTransitPointButton]";
if (verifyPresent_ShipToTransitPointButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [PreferredDeliveryMethosDropDown]";
if (verifyPresent_PreferredDeliveryMethosDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [UpdateButton]";
if (verifyPresent_UpdateButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [PackingReportsDropDown]";
if (verifyPresent_PackingReportsDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [PrintPackingReportButton]";
if (verifyPresent_PrintPackingReportButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [ShippingLabelsDropDown]";
if (verifyPresent_ShippingLabelsDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [NoOfLabelsDropDown]";
if (verifyPresent_NoOfLabelsDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [PrintShippingLabelsButton]";
if (verifyPresent_PrintShippingLabelsButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [ManifestReportsDropDown]";
if (verifyPresent_ManifestReportsDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SrchPickShipReqPg [PrintManifestReportButton]";
if (verifyPresent_PrintManifestReportButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
