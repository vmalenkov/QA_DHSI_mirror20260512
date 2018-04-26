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

public class INVPage extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INVPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MassRequisitionsButton")
private WebElement MassRequisitionsButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NotificationsButton")
private WebElement NotificationsButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NotificationsExpButton")
private WebElement NotificationsExpButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "JurisdictionNotificationsButton")
private WebElement JurisdictionNotificationsButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchJNsButton")
private WebElement SearchJNsButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ViewDraftJNsButton")
private WebElement ViewDraftJNsButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateNewJNButton")
private WebElement CreateNewJNButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ViewPostedJNButton")
private WebElement ViewPostedJNButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "WorkgroupsButton")
private WebElement WorkgroupsButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InventoryMaintenanceButton")
private WebElement InventoryMaintenanceButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ViewInventoryButton")
private WebElement ViewInventoryButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MoveInventoryButton")
private WebElement MoveInventoryButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdjustInventoryButton")
private WebElement AdjustInventoryButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PhysicalInventoryButton")
private WebElement PhysicalInventoryButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ManageCountButton")
private WebElement ManageCountButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EnterRecountDataButton")
private WebElement EnterRecountDataButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProcessVarianceReportButton")
private WebElement ProcessVarianceReportButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ManageAdverseStorageConditionsButton")
private WebElement ManageAdverseStorageConditionsButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ViewRecallButton")
private WebElement ViewRecallButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductRecallButton")
private WebElement ProductRecallButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InventorySetupButton")
private WebElement InventorySetupButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CatalogueItemButton")
private WebElement CatalogueItemButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HoldingPointProfileButton")
private WebElement HoldingPointProfileButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HoldingPointLocationButton")
private WebElement HoldingPointLocationButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductLotButton")
private WebElement ProductLotButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContractButton")
private WebElement ContractButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SupplierPurchaseRequisitionsButton")
private WebElement SupplierPurchaseRequisitionsButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SupplierButton")
private WebElement SupplierButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProgramButton")
private WebElement ProgramButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OrderSetButton")
private WebElement OrderSetButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InventoryReplenishmentButton")
private WebElement InventoryReplenishmentButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductDeliveryRequestButton")
private WebElement ProductDeliveryRequestButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ManagePDRsButton")
private WebElement ManagePDRsButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReceivePDRProductButton")
private WebElement ReceivePDRProductButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductRequisitionsButton")
private WebElement ProductRequisitionsButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ManageRequisitionsButton")
private WebElement ManageRequisitionsButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AuthorizeApproveButton")
private WebElement AuthorizeApproveButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FullfillmentByProductButton")
private WebElement FullfillmentByProductButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PickPackShipProductButton")
private WebElement PickPackShipProductButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReceiveReqProductButton")
private WebElement ReceiveReqProductButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductReturnsToHPButton")
private WebElement ProductReturnsToHPButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnsToHPManageReturnButton")
private WebElement ReturnsToHPManageReturnButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnsToHPApproveButton")
private WebElement ReturnsToHPApproveButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnsToHPPickPackShipButton")
private WebElement ReturnsToHPPickPackShipButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnsToHPReceiveProductButton")
private WebElement ReturnsToHPReceiveProductButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductReturnsToSupplierButton")
private WebElement ProductReturnsToSupplierButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductReturnsToSupplierManageReturnButton")
private WebElement ProductReturnsToSupplierManageReturnButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductReturnsToSupplierPickPackShipButton")
private WebElement ProductReturnsToSupplierPickPackShipButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductReturnsFromExternalButton")
private WebElement ProductReturnsFromExternalButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductReturnsFromExternalManageReturnButton")
private WebElement ProductReturnsFromExternalManageReturnButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductReturnsFromExternalReceiveProductButton")
private WebElement ProductReturnsFromExternalReceiveProductButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ForecastProductDemandButton")
private WebElement ForecastProductDemandButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PlanReplenishmentButton")
private WebElement PlanReplenishmentButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportingAndAnalysisButton")
private WebElement ReportingAndAnalysisButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportsButton")
private WebElement ReportsButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportingAndAnalysis31Button")
private WebElement ReportingAndAnalysis31Button;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Reports31Button")
private WebElement Reports31Button;

public void click_MassRequisitionsButton(){
MassRequisitionsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MassRequisitionsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MassRequisitionsButton).click(MassRequisitionsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MassRequisitionsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MassRequisitionsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_MassRequisitionsButton(String attributeName, String expectedValue){
if(MassRequisitionsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MassRequisitionsButton(){
if (getElement_MassRequisitionsButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "MassRequisitionsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_MassRequisitionsButton()==null) return null;
}
MassRequisitionsButton.isDisplayed();
return MassRequisitionsButton;
}

public WebElement verifyEnabled_MassRequisitionsButton() throws Exception {
try{
MassRequisitionsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!MassRequisitionsButton.isEnabled()) {
throw new Exception("MassRequisitionsButton is not Enabled");
}
return MassRequisitionsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MassRequisitionsButton(){
try{
return waitForObject(this.PAGE, "MassRequisitionsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NotificationsButton(){
NotificationsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NotificationsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(NotificationsButton).click(NotificationsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NotificationsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NotificationsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NotificationsButton(String attributeName, String expectedValue){
if(NotificationsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NotificationsButton(){
if (getElement_NotificationsButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "NotificationsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_NotificationsButton()==null) return null;
}
NotificationsButton.isDisplayed();
return NotificationsButton;
}

public WebElement verifyEnabled_NotificationsButton() throws Exception {
try{
NotificationsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!NotificationsButton.isEnabled()) {
throw new Exception("NotificationsButton is not Enabled");
}
return NotificationsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NotificationsButton(){
try{
return waitForObject(this.PAGE, "NotificationsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NotificationsExpButton(){
NotificationsExpButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NotificationsExpButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(NotificationsExpButton).click(NotificationsExpButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NotificationsExpButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NotificationsExpButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NotificationsExpButton(String attributeName, String expectedValue){
if(NotificationsExpButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NotificationsExpButton(){
if (getElement_NotificationsExpButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "NotificationsExpButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_NotificationsExpButton()==null) return null;
}
NotificationsExpButton.isDisplayed();
return NotificationsExpButton;
}

public WebElement verifyEnabled_NotificationsExpButton() throws Exception {
try{
NotificationsExpButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!NotificationsExpButton.isEnabled()) {
throw new Exception("NotificationsExpButton is not Enabled");
}
return NotificationsExpButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NotificationsExpButton(){
try{
return waitForObject(this.PAGE, "NotificationsExpButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_JurisdictionNotificationsButton(){
JurisdictionNotificationsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_JurisdictionNotificationsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(JurisdictionNotificationsButton).click(JurisdictionNotificationsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_JurisdictionNotificationsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", JurisdictionNotificationsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_JurisdictionNotificationsButton(String attributeName, String expectedValue){
if(JurisdictionNotificationsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_JurisdictionNotificationsButton(){
if (getElement_JurisdictionNotificationsButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "JurisdictionNotificationsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_JurisdictionNotificationsButton()==null) return null;
}
JurisdictionNotificationsButton.isDisplayed();
return JurisdictionNotificationsButton;
}

public WebElement verifyEnabled_JurisdictionNotificationsButton() throws Exception {
try{
JurisdictionNotificationsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!JurisdictionNotificationsButton.isEnabled()) {
throw new Exception("JurisdictionNotificationsButton is not Enabled");
}
return JurisdictionNotificationsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_JurisdictionNotificationsButton(){
try{
return waitForObject(this.PAGE, "JurisdictionNotificationsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SearchJNsButton(){
SearchJNsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchJNsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchJNsButton).click(SearchJNsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchJNsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchJNsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchJNsButton(String attributeName, String expectedValue){
if(SearchJNsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchJNsButton(){
if (getElement_SearchJNsButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SearchJNsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SearchJNsButton()==null) return null;
}
SearchJNsButton.isDisplayed();
return SearchJNsButton;
}

public WebElement verifyEnabled_SearchJNsButton() throws Exception {
try{
SearchJNsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SearchJNsButton.isEnabled()) {
throw new Exception("SearchJNsButton is not Enabled");
}
return SearchJNsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchJNsButton(){
try{
return waitForObject(this.PAGE, "SearchJNsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ViewDraftJNsButton(){
ViewDraftJNsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewDraftJNsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ViewDraftJNsButton).click(ViewDraftJNsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewDraftJNsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewDraftJNsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewDraftJNsButton(String attributeName, String expectedValue){
if(ViewDraftJNsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewDraftJNsButton(){
if (getElement_ViewDraftJNsButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ViewDraftJNsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ViewDraftJNsButton()==null) return null;
}
ViewDraftJNsButton.isDisplayed();
return ViewDraftJNsButton;
}

public WebElement verifyEnabled_ViewDraftJNsButton() throws Exception {
try{
ViewDraftJNsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ViewDraftJNsButton.isEnabled()) {
throw new Exception("ViewDraftJNsButton is not Enabled");
}
return ViewDraftJNsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ViewDraftJNsButton(){
try{
return waitForObject(this.PAGE, "ViewDraftJNsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateNewJNButton(){
CreateNewJNButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewJNButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CreateNewJNButton).click(CreateNewJNButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewJNButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateNewJNButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateNewJNButton(String attributeName, String expectedValue){
if(CreateNewJNButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateNewJNButton(){
if (getElement_CreateNewJNButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CreateNewJNButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CreateNewJNButton()==null) return null;
}
CreateNewJNButton.isDisplayed();
return CreateNewJNButton;
}

public WebElement verifyEnabled_CreateNewJNButton() throws Exception {
try{
CreateNewJNButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CreateNewJNButton.isEnabled()) {
throw new Exception("CreateNewJNButton is not Enabled");
}
return CreateNewJNButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateNewJNButton(){
try{
return waitForObject(this.PAGE, "CreateNewJNButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ViewPostedJNButton(){
ViewPostedJNButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewPostedJNButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ViewPostedJNButton).click(ViewPostedJNButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewPostedJNButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewPostedJNButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewPostedJNButton(String attributeName, String expectedValue){
if(ViewPostedJNButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewPostedJNButton(){
if (getElement_ViewPostedJNButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ViewPostedJNButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ViewPostedJNButton()==null) return null;
}
ViewPostedJNButton.isDisplayed();
return ViewPostedJNButton;
}

public WebElement verifyEnabled_ViewPostedJNButton() throws Exception {
try{
ViewPostedJNButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ViewPostedJNButton.isEnabled()) {
throw new Exception("ViewPostedJNButton is not Enabled");
}
return ViewPostedJNButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ViewPostedJNButton(){
try{
return waitForObject(this.PAGE, "ViewPostedJNButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_WorkgroupsButton(){
WorkgroupsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_WorkgroupsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(WorkgroupsButton).click(WorkgroupsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_WorkgroupsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", WorkgroupsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_WorkgroupsButton(String attributeName, String expectedValue){
if(WorkgroupsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_WorkgroupsButton(){
if (getElement_WorkgroupsButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "WorkgroupsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_WorkgroupsButton()==null) return null;
}
WorkgroupsButton.isDisplayed();
return WorkgroupsButton;
}

public WebElement verifyEnabled_WorkgroupsButton() throws Exception {
try{
WorkgroupsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!WorkgroupsButton.isEnabled()) {
throw new Exception("WorkgroupsButton is not Enabled");
}
return WorkgroupsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_WorkgroupsButton(){
try{
return waitForObject(this.PAGE, "WorkgroupsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_InventoryMaintenanceButton(){
InventoryMaintenanceButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_InventoryMaintenanceButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(InventoryMaintenanceButton).click(InventoryMaintenanceButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_InventoryMaintenanceButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InventoryMaintenanceButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_InventoryMaintenanceButton(String attributeName, String expectedValue){
if(InventoryMaintenanceButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InventoryMaintenanceButton(){
if (getElement_InventoryMaintenanceButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "InventoryMaintenanceButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_InventoryMaintenanceButton()==null) return null;
}
InventoryMaintenanceButton.isDisplayed();
return InventoryMaintenanceButton;
}

public WebElement verifyEnabled_InventoryMaintenanceButton() throws Exception {
try{
InventoryMaintenanceButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!InventoryMaintenanceButton.isEnabled()) {
throw new Exception("InventoryMaintenanceButton is not Enabled");
}
return InventoryMaintenanceButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InventoryMaintenanceButton(){
try{
return waitForObject(this.PAGE, "InventoryMaintenanceButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ViewInventoryButton(){
ViewInventoryButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewInventoryButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ViewInventoryButton).click(ViewInventoryButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewInventoryButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewInventoryButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewInventoryButton(String attributeName, String expectedValue){
if(ViewInventoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewInventoryButton(){
if (getElement_ViewInventoryButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ViewInventoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ViewInventoryButton()==null) return null;
}
ViewInventoryButton.isDisplayed();
return ViewInventoryButton;
}

public WebElement verifyEnabled_ViewInventoryButton() throws Exception {
try{
ViewInventoryButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ViewInventoryButton.isEnabled()) {
throw new Exception("ViewInventoryButton is not Enabled");
}
return ViewInventoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ViewInventoryButton(){
try{
return waitForObject(this.PAGE, "ViewInventoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_MoveInventoryButton(){
MoveInventoryButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MoveInventoryButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MoveInventoryButton).click(MoveInventoryButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MoveInventoryButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MoveInventoryButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_MoveInventoryButton(String attributeName, String expectedValue){
if(MoveInventoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MoveInventoryButton(){
if (getElement_MoveInventoryButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "MoveInventoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_MoveInventoryButton()==null) return null;
}
MoveInventoryButton.isDisplayed();
return MoveInventoryButton;
}

public WebElement verifyEnabled_MoveInventoryButton() throws Exception {
try{
MoveInventoryButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!MoveInventoryButton.isEnabled()) {
throw new Exception("MoveInventoryButton is not Enabled");
}
return MoveInventoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MoveInventoryButton(){
try{
return waitForObject(this.PAGE, "MoveInventoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AdjustInventoryButton(){
AdjustInventoryButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AdjustInventoryButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AdjustInventoryButton).click(AdjustInventoryButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AdjustInventoryButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AdjustInventoryButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AdjustInventoryButton(String attributeName, String expectedValue){
if(AdjustInventoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdjustInventoryButton(){
if (getElement_AdjustInventoryButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AdjustInventoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AdjustInventoryButton()==null) return null;
}
AdjustInventoryButton.isDisplayed();
return AdjustInventoryButton;
}

public WebElement verifyEnabled_AdjustInventoryButton() throws Exception {
try{
AdjustInventoryButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AdjustInventoryButton.isEnabled()) {
throw new Exception("AdjustInventoryButton is not Enabled");
}
return AdjustInventoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdjustInventoryButton(){
try{
return waitForObject(this.PAGE, "AdjustInventoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PhysicalInventoryButton(){
PhysicalInventoryButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PhysicalInventoryButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PhysicalInventoryButton).click(PhysicalInventoryButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PhysicalInventoryButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PhysicalInventoryButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PhysicalInventoryButton(String attributeName, String expectedValue){
if(PhysicalInventoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PhysicalInventoryButton(){
if (getElement_PhysicalInventoryButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PhysicalInventoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PhysicalInventoryButton()==null) return null;
}
PhysicalInventoryButton.isDisplayed();
return PhysicalInventoryButton;
}

public WebElement verifyEnabled_PhysicalInventoryButton() throws Exception {
try{
PhysicalInventoryButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PhysicalInventoryButton.isEnabled()) {
throw new Exception("PhysicalInventoryButton is not Enabled");
}
return PhysicalInventoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PhysicalInventoryButton(){
try{
return waitForObject(this.PAGE, "PhysicalInventoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ManageCountButton(){
ManageCountButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ManageCountButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ManageCountButton).click(ManageCountButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ManageCountButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ManageCountButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ManageCountButton(String attributeName, String expectedValue){
if(ManageCountButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ManageCountButton(){
if (getElement_ManageCountButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ManageCountButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ManageCountButton()==null) return null;
}
ManageCountButton.isDisplayed();
return ManageCountButton;
}

public WebElement verifyEnabled_ManageCountButton() throws Exception {
try{
ManageCountButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ManageCountButton.isEnabled()) {
throw new Exception("ManageCountButton is not Enabled");
}
return ManageCountButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ManageCountButton(){
try{
return waitForObject(this.PAGE, "ManageCountButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_EnterRecountDataButton(){
EnterRecountDataButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EnterRecountDataButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EnterRecountDataButton).click(EnterRecountDataButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EnterRecountDataButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EnterRecountDataButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EnterRecountDataButton(String attributeName, String expectedValue){
if(EnterRecountDataButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EnterRecountDataButton(){
if (getElement_EnterRecountDataButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "EnterRecountDataButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_EnterRecountDataButton()==null) return null;
}
EnterRecountDataButton.isDisplayed();
return EnterRecountDataButton;
}

public WebElement verifyEnabled_EnterRecountDataButton() throws Exception {
try{
EnterRecountDataButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!EnterRecountDataButton.isEnabled()) {
throw new Exception("EnterRecountDataButton is not Enabled");
}
return EnterRecountDataButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EnterRecountDataButton(){
try{
return waitForObject(this.PAGE, "EnterRecountDataButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProcessVarianceReportButton(){
ProcessVarianceReportButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProcessVarianceReportButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProcessVarianceReportButton).click(ProcessVarianceReportButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProcessVarianceReportButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProcessVarianceReportButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProcessVarianceReportButton(String attributeName, String expectedValue){
if(ProcessVarianceReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProcessVarianceReportButton(){
if (getElement_ProcessVarianceReportButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ProcessVarianceReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ProcessVarianceReportButton()==null) return null;
}
ProcessVarianceReportButton.isDisplayed();
return ProcessVarianceReportButton;
}

public WebElement verifyEnabled_ProcessVarianceReportButton() throws Exception {
try{
ProcessVarianceReportButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ProcessVarianceReportButton.isEnabled()) {
throw new Exception("ProcessVarianceReportButton is not Enabled");
}
return ProcessVarianceReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProcessVarianceReportButton(){
try{
return waitForObject(this.PAGE, "ProcessVarianceReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ManageAdverseStorageConditionsButton(){
ManageAdverseStorageConditionsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ManageAdverseStorageConditionsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ManageAdverseStorageConditionsButton).click(ManageAdverseStorageConditionsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ManageAdverseStorageConditionsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ManageAdverseStorageConditionsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ManageAdverseStorageConditionsButton(String attributeName, String expectedValue){
if(ManageAdverseStorageConditionsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ManageAdverseStorageConditionsButton(){
if (getElement_ManageAdverseStorageConditionsButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ManageAdverseStorageConditionsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ManageAdverseStorageConditionsButton()==null) return null;
}
ManageAdverseStorageConditionsButton.isDisplayed();
return ManageAdverseStorageConditionsButton;
}

public WebElement verifyEnabled_ManageAdverseStorageConditionsButton() throws Exception {
try{
ManageAdverseStorageConditionsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ManageAdverseStorageConditionsButton.isEnabled()) {
throw new Exception("ManageAdverseStorageConditionsButton is not Enabled");
}
return ManageAdverseStorageConditionsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ManageAdverseStorageConditionsButton(){
try{
return waitForObject(this.PAGE, "ManageAdverseStorageConditionsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ViewRecallButton(){
ViewRecallButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewRecallButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ViewRecallButton).click(ViewRecallButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewRecallButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewRecallButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewRecallButton(String attributeName, String expectedValue){
if(ViewRecallButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewRecallButton(){
if (getElement_ViewRecallButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ViewRecallButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ViewRecallButton()==null) return null;
}
ViewRecallButton.isDisplayed();
return ViewRecallButton;
}

public WebElement verifyEnabled_ViewRecallButton() throws Exception {
try{
ViewRecallButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ViewRecallButton.isEnabled()) {
throw new Exception("ViewRecallButton is not Enabled");
}
return ViewRecallButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ViewRecallButton(){
try{
return waitForObject(this.PAGE, "ViewRecallButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductRecallButton(){
ProductRecallButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductRecallButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProductRecallButton).click(ProductRecallButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductRecallButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductRecallButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductRecallButton(String attributeName, String expectedValue){
if(ProductRecallButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductRecallButton(){
if (getElement_ProductRecallButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ProductRecallButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ProductRecallButton()==null) return null;
}
ProductRecallButton.isDisplayed();
return ProductRecallButton;
}

public WebElement verifyEnabled_ProductRecallButton() throws Exception {
try{
ProductRecallButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ProductRecallButton.isEnabled()) {
throw new Exception("ProductRecallButton is not Enabled");
}
return ProductRecallButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductRecallButton(){
try{
return waitForObject(this.PAGE, "ProductRecallButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_InventorySetupButton(){
InventorySetupButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_InventorySetupButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(InventorySetupButton).click(InventorySetupButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_InventorySetupButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InventorySetupButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_InventorySetupButton(String attributeName, String expectedValue){
if(InventorySetupButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InventorySetupButton(){
if (getElement_InventorySetupButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "InventorySetupButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_InventorySetupButton()==null) return null;
}
InventorySetupButton.isDisplayed();
return InventorySetupButton;
}

public WebElement verifyEnabled_InventorySetupButton() throws Exception {
try{
InventorySetupButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!InventorySetupButton.isEnabled()) {
throw new Exception("InventorySetupButton is not Enabled");
}
return InventorySetupButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InventorySetupButton(){
try{
return waitForObject(this.PAGE, "InventorySetupButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CatalogueItemButton(){
CatalogueItemButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CatalogueItemButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CatalogueItemButton).click(CatalogueItemButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CatalogueItemButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CatalogueItemButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CatalogueItemButton(String attributeName, String expectedValue){
if(CatalogueItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CatalogueItemButton(){
if (getElement_CatalogueItemButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "CatalogueItemButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_CatalogueItemButton()==null) return null;
}
CatalogueItemButton.isDisplayed();
return CatalogueItemButton;
}

public WebElement verifyEnabled_CatalogueItemButton() throws Exception {
try{
CatalogueItemButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CatalogueItemButton.isEnabled()) {
throw new Exception("CatalogueItemButton is not Enabled");
}
return CatalogueItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CatalogueItemButton(){
try{
return waitForObject(this.PAGE, "CatalogueItemButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_HoldingPointProfileButton(){
HoldingPointProfileButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HoldingPointProfileButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HoldingPointProfileButton).click(HoldingPointProfileButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HoldingPointProfileButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HoldingPointProfileButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_HoldingPointProfileButton(String attributeName, String expectedValue){
if(HoldingPointProfileButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HoldingPointProfileButton(){
if (getElement_HoldingPointProfileButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HoldingPointProfileButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HoldingPointProfileButton()==null) return null;
}
HoldingPointProfileButton.isDisplayed();
return HoldingPointProfileButton;
}

public WebElement verifyEnabled_HoldingPointProfileButton() throws Exception {
try{
HoldingPointProfileButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HoldingPointProfileButton.isEnabled()) {
throw new Exception("HoldingPointProfileButton is not Enabled");
}
return HoldingPointProfileButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HoldingPointProfileButton(){
try{
return waitForObject(this.PAGE, "HoldingPointProfileButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_HoldingPointLocationButton(){
HoldingPointLocationButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HoldingPointLocationButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HoldingPointLocationButton).click(HoldingPointLocationButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HoldingPointLocationButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HoldingPointLocationButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_HoldingPointLocationButton(String attributeName, String expectedValue){
if(HoldingPointLocationButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HoldingPointLocationButton(){
if (getElement_HoldingPointLocationButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HoldingPointLocationButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HoldingPointLocationButton()==null) return null;
}
HoldingPointLocationButton.isDisplayed();
return HoldingPointLocationButton;
}

public WebElement verifyEnabled_HoldingPointLocationButton() throws Exception {
try{
HoldingPointLocationButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HoldingPointLocationButton.isEnabled()) {
throw new Exception("HoldingPointLocationButton is not Enabled");
}
return HoldingPointLocationButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HoldingPointLocationButton(){
try{
return waitForObject(this.PAGE, "HoldingPointLocationButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductLotButton(){
ProductLotButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductLotButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProductLotButton).click(ProductLotButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductLotButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductLotButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductLotButton(String attributeName, String expectedValue){
if(ProductLotButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductLotButton(){
if (getElement_ProductLotButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ProductLotButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ProductLotButton()==null) return null;
}
ProductLotButton.isDisplayed();
return ProductLotButton;
}

public WebElement verifyEnabled_ProductLotButton() throws Exception {
try{
ProductLotButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ProductLotButton.isEnabled()) {
throw new Exception("ProductLotButton is not Enabled");
}
return ProductLotButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductLotButton(){
try{
return waitForObject(this.PAGE, "ProductLotButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ContractButton(){
ContractButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContractButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContractButton).click(ContractButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContractButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContractButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ContractButton(String attributeName, String expectedValue){
if(ContractButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContractButton(){
if (getElement_ContractButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ContractButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ContractButton()==null) return null;
}
ContractButton.isDisplayed();
return ContractButton;
}

public WebElement verifyEnabled_ContractButton() throws Exception {
try{
ContractButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ContractButton.isEnabled()) {
throw new Exception("ContractButton is not Enabled");
}
return ContractButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContractButton(){
try{
return waitForObject(this.PAGE, "ContractButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SupplierPurchaseRequisitionsButton(){
SupplierPurchaseRequisitionsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SupplierPurchaseRequisitionsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SupplierPurchaseRequisitionsButton).click(SupplierPurchaseRequisitionsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SupplierPurchaseRequisitionsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SupplierPurchaseRequisitionsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SupplierPurchaseRequisitionsButton(String attributeName, String expectedValue){
if(SupplierPurchaseRequisitionsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SupplierPurchaseRequisitionsButton(){
if (getElement_SupplierPurchaseRequisitionsButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SupplierPurchaseRequisitionsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SupplierPurchaseRequisitionsButton()==null) return null;
}
SupplierPurchaseRequisitionsButton.isDisplayed();
return SupplierPurchaseRequisitionsButton;
}

public WebElement verifyEnabled_SupplierPurchaseRequisitionsButton() throws Exception {
try{
SupplierPurchaseRequisitionsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SupplierPurchaseRequisitionsButton.isEnabled()) {
throw new Exception("SupplierPurchaseRequisitionsButton is not Enabled");
}
return SupplierPurchaseRequisitionsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SupplierPurchaseRequisitionsButton(){
try{
return waitForObject(this.PAGE, "SupplierPurchaseRequisitionsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SupplierButton(){
SupplierButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SupplierButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SupplierButton).click(SupplierButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SupplierButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SupplierButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SupplierButton(String attributeName, String expectedValue){
if(SupplierButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SupplierButton(){
if (getElement_SupplierButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SupplierButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SupplierButton()==null) return null;
}
SupplierButton.isDisplayed();
return SupplierButton;
}

public WebElement verifyEnabled_SupplierButton() throws Exception {
try{
SupplierButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SupplierButton.isEnabled()) {
throw new Exception("SupplierButton is not Enabled");
}
return SupplierButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SupplierButton(){
try{
return waitForObject(this.PAGE, "SupplierButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProgramButton(){
ProgramButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProgramButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProgramButton).click(ProgramButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProgramButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProgramButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProgramButton(String attributeName, String expectedValue){
if(ProgramButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProgramButton(){
if (getElement_ProgramButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ProgramButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ProgramButton()==null) return null;
}
ProgramButton.isDisplayed();
return ProgramButton;
}

public WebElement verifyEnabled_ProgramButton() throws Exception {
try{
ProgramButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ProgramButton.isEnabled()) {
throw new Exception("ProgramButton is not Enabled");
}
return ProgramButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProgramButton(){
try{
return waitForObject(this.PAGE, "ProgramButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_OrderSetButton(){
OrderSetButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OrderSetButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OrderSetButton).click(OrderSetButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OrderSetButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OrderSetButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_OrderSetButton(String attributeName, String expectedValue){
if(OrderSetButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OrderSetButton(){
if (getElement_OrderSetButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "OrderSetButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_OrderSetButton()==null) return null;
}
OrderSetButton.isDisplayed();
return OrderSetButton;
}

public WebElement verifyEnabled_OrderSetButton() throws Exception {
try{
OrderSetButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!OrderSetButton.isEnabled()) {
throw new Exception("OrderSetButton is not Enabled");
}
return OrderSetButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OrderSetButton(){
try{
return waitForObject(this.PAGE, "OrderSetButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_InventoryReplenishmentButton(){
InventoryReplenishmentButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_InventoryReplenishmentButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(InventoryReplenishmentButton).click(InventoryReplenishmentButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_InventoryReplenishmentButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InventoryReplenishmentButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_InventoryReplenishmentButton(String attributeName, String expectedValue){
if(InventoryReplenishmentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InventoryReplenishmentButton(){
if (getElement_InventoryReplenishmentButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "InventoryReplenishmentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_InventoryReplenishmentButton()==null) return null;
}
InventoryReplenishmentButton.isDisplayed();
return InventoryReplenishmentButton;
}

public WebElement verifyEnabled_InventoryReplenishmentButton() throws Exception {
try{
InventoryReplenishmentButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!InventoryReplenishmentButton.isEnabled()) {
throw new Exception("InventoryReplenishmentButton is not Enabled");
}
return InventoryReplenishmentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InventoryReplenishmentButton(){
try{
return waitForObject(this.PAGE, "InventoryReplenishmentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductDeliveryRequestButton(){
ProductDeliveryRequestButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductDeliveryRequestButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProductDeliveryRequestButton).click(ProductDeliveryRequestButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductDeliveryRequestButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductDeliveryRequestButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductDeliveryRequestButton(String attributeName, String expectedValue){
if(ProductDeliveryRequestButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductDeliveryRequestButton(){
if (getElement_ProductDeliveryRequestButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ProductDeliveryRequestButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ProductDeliveryRequestButton()==null) return null;
}
ProductDeliveryRequestButton.isDisplayed();
return ProductDeliveryRequestButton;
}

public WebElement verifyEnabled_ProductDeliveryRequestButton() throws Exception {
try{
ProductDeliveryRequestButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ProductDeliveryRequestButton.isEnabled()) {
throw new Exception("ProductDeliveryRequestButton is not Enabled");
}
return ProductDeliveryRequestButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductDeliveryRequestButton(){
try{
return waitForObject(this.PAGE, "ProductDeliveryRequestButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ManagePDRsButton(){
ManagePDRsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ManagePDRsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ManagePDRsButton).click(ManagePDRsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ManagePDRsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ManagePDRsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ManagePDRsButton(String attributeName, String expectedValue){
if(ManagePDRsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ManagePDRsButton(){
if (getElement_ManagePDRsButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ManagePDRsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ManagePDRsButton()==null) return null;
}
ManagePDRsButton.isDisplayed();
return ManagePDRsButton;
}

public WebElement verifyEnabled_ManagePDRsButton() throws Exception {
try{
ManagePDRsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ManagePDRsButton.isEnabled()) {
throw new Exception("ManagePDRsButton is not Enabled");
}
return ManagePDRsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ManagePDRsButton(){
try{
return waitForObject(this.PAGE, "ManagePDRsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReceivePDRProductButton(){
ReceivePDRProductButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReceivePDRProductButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReceivePDRProductButton).click(ReceivePDRProductButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReceivePDRProductButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReceivePDRProductButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReceivePDRProductButton(String attributeName, String expectedValue){
if(ReceivePDRProductButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReceivePDRProductButton(){
if (getElement_ReceivePDRProductButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReceivePDRProductButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReceivePDRProductButton()==null) return null;
}
ReceivePDRProductButton.isDisplayed();
return ReceivePDRProductButton;
}

public WebElement verifyEnabled_ReceivePDRProductButton() throws Exception {
try{
ReceivePDRProductButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReceivePDRProductButton.isEnabled()) {
throw new Exception("ReceivePDRProductButton is not Enabled");
}
return ReceivePDRProductButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReceivePDRProductButton(){
try{
return waitForObject(this.PAGE, "ReceivePDRProductButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductRequisitionsButton(){
ProductRequisitionsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductRequisitionsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProductRequisitionsButton).click(ProductRequisitionsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductRequisitionsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductRequisitionsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductRequisitionsButton(String attributeName, String expectedValue){
if(ProductRequisitionsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductRequisitionsButton(){
if (getElement_ProductRequisitionsButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ProductRequisitionsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ProductRequisitionsButton()==null) return null;
}
ProductRequisitionsButton.isDisplayed();
return ProductRequisitionsButton;
}

public WebElement verifyEnabled_ProductRequisitionsButton() throws Exception {
try{
ProductRequisitionsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ProductRequisitionsButton.isEnabled()) {
throw new Exception("ProductRequisitionsButton is not Enabled");
}
return ProductRequisitionsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductRequisitionsButton(){
try{
return waitForObject(this.PAGE, "ProductRequisitionsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ManageRequisitionsButton(){
ManageRequisitionsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ManageRequisitionsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ManageRequisitionsButton).click(ManageRequisitionsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ManageRequisitionsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ManageRequisitionsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ManageRequisitionsButton(String attributeName, String expectedValue){
if(ManageRequisitionsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ManageRequisitionsButton(){
if (getElement_ManageRequisitionsButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ManageRequisitionsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ManageRequisitionsButton()==null) return null;
}
ManageRequisitionsButton.isDisplayed();
return ManageRequisitionsButton;
}

public WebElement verifyEnabled_ManageRequisitionsButton() throws Exception {
try{
ManageRequisitionsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ManageRequisitionsButton.isEnabled()) {
throw new Exception("ManageRequisitionsButton is not Enabled");
}
return ManageRequisitionsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ManageRequisitionsButton(){
try{
return waitForObject(this.PAGE, "ManageRequisitionsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AuthorizeApproveButton(){
AuthorizeApproveButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AuthorizeApproveButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AuthorizeApproveButton).click(AuthorizeApproveButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AuthorizeApproveButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AuthorizeApproveButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AuthorizeApproveButton(String attributeName, String expectedValue){
if(AuthorizeApproveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AuthorizeApproveButton(){
if (getElement_AuthorizeApproveButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AuthorizeApproveButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AuthorizeApproveButton()==null) return null;
}
AuthorizeApproveButton.isDisplayed();
return AuthorizeApproveButton;
}

public WebElement verifyEnabled_AuthorizeApproveButton() throws Exception {
try{
AuthorizeApproveButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AuthorizeApproveButton.isEnabled()) {
throw new Exception("AuthorizeApproveButton is not Enabled");
}
return AuthorizeApproveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AuthorizeApproveButton(){
try{
return waitForObject(this.PAGE, "AuthorizeApproveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_FullfillmentByProductButton(){
FullfillmentByProductButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FullfillmentByProductButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FullfillmentByProductButton).click(FullfillmentByProductButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FullfillmentByProductButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FullfillmentByProductButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_FullfillmentByProductButton(String attributeName, String expectedValue){
if(FullfillmentByProductButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FullfillmentByProductButton(){
if (getElement_FullfillmentByProductButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "FullfillmentByProductButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_FullfillmentByProductButton()==null) return null;
}
FullfillmentByProductButton.isDisplayed();
return FullfillmentByProductButton;
}

public WebElement verifyEnabled_FullfillmentByProductButton() throws Exception {
try{
FullfillmentByProductButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!FullfillmentByProductButton.isEnabled()) {
throw new Exception("FullfillmentByProductButton is not Enabled");
}
return FullfillmentByProductButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FullfillmentByProductButton(){
try{
return waitForObject(this.PAGE, "FullfillmentByProductButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PickPackShipProductButton(){
PickPackShipProductButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PickPackShipProductButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PickPackShipProductButton).click(PickPackShipProductButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PickPackShipProductButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PickPackShipProductButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PickPackShipProductButton(String attributeName, String expectedValue){
if(PickPackShipProductButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PickPackShipProductButton(){
if (getElement_PickPackShipProductButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PickPackShipProductButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PickPackShipProductButton()==null) return null;
}
PickPackShipProductButton.isDisplayed();
return PickPackShipProductButton;
}

public WebElement verifyEnabled_PickPackShipProductButton() throws Exception {
try{
PickPackShipProductButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PickPackShipProductButton.isEnabled()) {
throw new Exception("PickPackShipProductButton is not Enabled");
}
return PickPackShipProductButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PickPackShipProductButton(){
try{
return waitForObject(this.PAGE, "PickPackShipProductButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReceiveReqProductButton(){
ReceiveReqProductButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReceiveReqProductButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReceiveReqProductButton).click(ReceiveReqProductButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReceiveReqProductButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReceiveReqProductButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReceiveReqProductButton(String attributeName, String expectedValue){
if(ReceiveReqProductButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReceiveReqProductButton(){
if (getElement_ReceiveReqProductButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReceiveReqProductButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReceiveReqProductButton()==null) return null;
}
ReceiveReqProductButton.isDisplayed();
return ReceiveReqProductButton;
}

public WebElement verifyEnabled_ReceiveReqProductButton() throws Exception {
try{
ReceiveReqProductButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReceiveReqProductButton.isEnabled()) {
throw new Exception("ReceiveReqProductButton is not Enabled");
}
return ReceiveReqProductButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReceiveReqProductButton(){
try{
return waitForObject(this.PAGE, "ReceiveReqProductButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductReturnsToHPButton(){
ProductReturnsToHPButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsToHPButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProductReturnsToHPButton).click(ProductReturnsToHPButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsToHPButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductReturnsToHPButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductReturnsToHPButton(String attributeName, String expectedValue){
if(ProductReturnsToHPButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductReturnsToHPButton(){
if (getElement_ProductReturnsToHPButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ProductReturnsToHPButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ProductReturnsToHPButton()==null) return null;
}
ProductReturnsToHPButton.isDisplayed();
return ProductReturnsToHPButton;
}

public WebElement verifyEnabled_ProductReturnsToHPButton() throws Exception {
try{
ProductReturnsToHPButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ProductReturnsToHPButton.isEnabled()) {
throw new Exception("ProductReturnsToHPButton is not Enabled");
}
return ProductReturnsToHPButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductReturnsToHPButton(){
try{
return waitForObject(this.PAGE, "ProductReturnsToHPButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReturnsToHPManageReturnButton(){
ReturnsToHPManageReturnButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnsToHPManageReturnButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnsToHPManageReturnButton).click(ReturnsToHPManageReturnButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnsToHPManageReturnButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnsToHPManageReturnButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReturnsToHPManageReturnButton(String attributeName, String expectedValue){
if(ReturnsToHPManageReturnButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnsToHPManageReturnButton(){
if (getElement_ReturnsToHPManageReturnButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReturnsToHPManageReturnButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReturnsToHPManageReturnButton()==null) return null;
}
ReturnsToHPManageReturnButton.isDisplayed();
return ReturnsToHPManageReturnButton;
}

public WebElement verifyEnabled_ReturnsToHPManageReturnButton() throws Exception {
try{
ReturnsToHPManageReturnButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReturnsToHPManageReturnButton.isEnabled()) {
throw new Exception("ReturnsToHPManageReturnButton is not Enabled");
}
return ReturnsToHPManageReturnButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnsToHPManageReturnButton(){
try{
return waitForObject(this.PAGE, "ReturnsToHPManageReturnButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReturnsToHPApproveButton(){
ReturnsToHPApproveButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnsToHPApproveButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnsToHPApproveButton).click(ReturnsToHPApproveButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnsToHPApproveButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnsToHPApproveButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReturnsToHPApproveButton(String attributeName, String expectedValue){
if(ReturnsToHPApproveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnsToHPApproveButton(){
if (getElement_ReturnsToHPApproveButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReturnsToHPApproveButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReturnsToHPApproveButton()==null) return null;
}
ReturnsToHPApproveButton.isDisplayed();
return ReturnsToHPApproveButton;
}

public WebElement verifyEnabled_ReturnsToHPApproveButton() throws Exception {
try{
ReturnsToHPApproveButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReturnsToHPApproveButton.isEnabled()) {
throw new Exception("ReturnsToHPApproveButton is not Enabled");
}
return ReturnsToHPApproveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnsToHPApproveButton(){
try{
return waitForObject(this.PAGE, "ReturnsToHPApproveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReturnsToHPPickPackShipButton(){
ReturnsToHPPickPackShipButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnsToHPPickPackShipButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnsToHPPickPackShipButton).click(ReturnsToHPPickPackShipButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnsToHPPickPackShipButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnsToHPPickPackShipButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReturnsToHPPickPackShipButton(String attributeName, String expectedValue){
if(ReturnsToHPPickPackShipButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnsToHPPickPackShipButton(){
if (getElement_ReturnsToHPPickPackShipButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReturnsToHPPickPackShipButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReturnsToHPPickPackShipButton()==null) return null;
}
ReturnsToHPPickPackShipButton.isDisplayed();
return ReturnsToHPPickPackShipButton;
}

public WebElement verifyEnabled_ReturnsToHPPickPackShipButton() throws Exception {
try{
ReturnsToHPPickPackShipButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReturnsToHPPickPackShipButton.isEnabled()) {
throw new Exception("ReturnsToHPPickPackShipButton is not Enabled");
}
return ReturnsToHPPickPackShipButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnsToHPPickPackShipButton(){
try{
return waitForObject(this.PAGE, "ReturnsToHPPickPackShipButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReturnsToHPReceiveProductButton(){
ReturnsToHPReceiveProductButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnsToHPReceiveProductButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnsToHPReceiveProductButton).click(ReturnsToHPReceiveProductButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnsToHPReceiveProductButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnsToHPReceiveProductButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReturnsToHPReceiveProductButton(String attributeName, String expectedValue){
if(ReturnsToHPReceiveProductButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnsToHPReceiveProductButton(){
if (getElement_ReturnsToHPReceiveProductButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReturnsToHPReceiveProductButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReturnsToHPReceiveProductButton()==null) return null;
}
ReturnsToHPReceiveProductButton.isDisplayed();
return ReturnsToHPReceiveProductButton;
}

public WebElement verifyEnabled_ReturnsToHPReceiveProductButton() throws Exception {
try{
ReturnsToHPReceiveProductButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReturnsToHPReceiveProductButton.isEnabled()) {
throw new Exception("ReturnsToHPReceiveProductButton is not Enabled");
}
return ReturnsToHPReceiveProductButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnsToHPReceiveProductButton(){
try{
return waitForObject(this.PAGE, "ReturnsToHPReceiveProductButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductReturnsToSupplierButton(){
ProductReturnsToSupplierButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsToSupplierButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProductReturnsToSupplierButton).click(ProductReturnsToSupplierButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsToSupplierButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductReturnsToSupplierButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductReturnsToSupplierButton(String attributeName, String expectedValue){
if(ProductReturnsToSupplierButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductReturnsToSupplierButton(){
if (getElement_ProductReturnsToSupplierButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ProductReturnsToSupplierButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ProductReturnsToSupplierButton()==null) return null;
}
ProductReturnsToSupplierButton.isDisplayed();
return ProductReturnsToSupplierButton;
}

public WebElement verifyEnabled_ProductReturnsToSupplierButton() throws Exception {
try{
ProductReturnsToSupplierButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ProductReturnsToSupplierButton.isEnabled()) {
throw new Exception("ProductReturnsToSupplierButton is not Enabled");
}
return ProductReturnsToSupplierButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductReturnsToSupplierButton(){
try{
return waitForObject(this.PAGE, "ProductReturnsToSupplierButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductReturnsToSupplierManageReturnButton(){
ProductReturnsToSupplierManageReturnButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsToSupplierManageReturnButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProductReturnsToSupplierManageReturnButton).click(ProductReturnsToSupplierManageReturnButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsToSupplierManageReturnButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductReturnsToSupplierManageReturnButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductReturnsToSupplierManageReturnButton(String attributeName, String expectedValue){
if(ProductReturnsToSupplierManageReturnButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductReturnsToSupplierManageReturnButton(){
if (getElement_ProductReturnsToSupplierManageReturnButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ProductReturnsToSupplierManageReturnButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ProductReturnsToSupplierManageReturnButton()==null) return null;
}
ProductReturnsToSupplierManageReturnButton.isDisplayed();
return ProductReturnsToSupplierManageReturnButton;
}

public WebElement verifyEnabled_ProductReturnsToSupplierManageReturnButton() throws Exception {
try{
ProductReturnsToSupplierManageReturnButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ProductReturnsToSupplierManageReturnButton.isEnabled()) {
throw new Exception("ProductReturnsToSupplierManageReturnButton is not Enabled");
}
return ProductReturnsToSupplierManageReturnButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductReturnsToSupplierManageReturnButton(){
try{
return waitForObject(this.PAGE, "ProductReturnsToSupplierManageReturnButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductReturnsToSupplierPickPackShipButton(){
ProductReturnsToSupplierPickPackShipButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsToSupplierPickPackShipButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProductReturnsToSupplierPickPackShipButton).click(ProductReturnsToSupplierPickPackShipButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsToSupplierPickPackShipButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductReturnsToSupplierPickPackShipButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductReturnsToSupplierPickPackShipButton(String attributeName, String expectedValue){
if(ProductReturnsToSupplierPickPackShipButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductReturnsToSupplierPickPackShipButton(){
if (getElement_ProductReturnsToSupplierPickPackShipButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ProductReturnsToSupplierPickPackShipButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ProductReturnsToSupplierPickPackShipButton()==null) return null;
}
ProductReturnsToSupplierPickPackShipButton.isDisplayed();
return ProductReturnsToSupplierPickPackShipButton;
}

public WebElement verifyEnabled_ProductReturnsToSupplierPickPackShipButton() throws Exception {
try{
ProductReturnsToSupplierPickPackShipButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ProductReturnsToSupplierPickPackShipButton.isEnabled()) {
throw new Exception("ProductReturnsToSupplierPickPackShipButton is not Enabled");
}
return ProductReturnsToSupplierPickPackShipButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductReturnsToSupplierPickPackShipButton(){
try{
return waitForObject(this.PAGE, "ProductReturnsToSupplierPickPackShipButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductReturnsFromExternalButton(){
ProductReturnsFromExternalButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsFromExternalButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProductReturnsFromExternalButton).click(ProductReturnsFromExternalButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsFromExternalButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductReturnsFromExternalButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductReturnsFromExternalButton(String attributeName, String expectedValue){
if(ProductReturnsFromExternalButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductReturnsFromExternalButton(){
if (getElement_ProductReturnsFromExternalButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ProductReturnsFromExternalButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ProductReturnsFromExternalButton()==null) return null;
}
ProductReturnsFromExternalButton.isDisplayed();
return ProductReturnsFromExternalButton;
}

public WebElement verifyEnabled_ProductReturnsFromExternalButton() throws Exception {
try{
ProductReturnsFromExternalButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ProductReturnsFromExternalButton.isEnabled()) {
throw new Exception("ProductReturnsFromExternalButton is not Enabled");
}
return ProductReturnsFromExternalButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductReturnsFromExternalButton(){
try{
return waitForObject(this.PAGE, "ProductReturnsFromExternalButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductReturnsFromExternalManageReturnButton(){
ProductReturnsFromExternalManageReturnButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsFromExternalManageReturnButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProductReturnsFromExternalManageReturnButton).click(ProductReturnsFromExternalManageReturnButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsFromExternalManageReturnButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductReturnsFromExternalManageReturnButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductReturnsFromExternalManageReturnButton(String attributeName, String expectedValue){
if(ProductReturnsFromExternalManageReturnButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductReturnsFromExternalManageReturnButton(){
if (getElement_ProductReturnsFromExternalManageReturnButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ProductReturnsFromExternalManageReturnButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ProductReturnsFromExternalManageReturnButton()==null) return null;
}
ProductReturnsFromExternalManageReturnButton.isDisplayed();
return ProductReturnsFromExternalManageReturnButton;
}

public WebElement verifyEnabled_ProductReturnsFromExternalManageReturnButton() throws Exception {
try{
ProductReturnsFromExternalManageReturnButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ProductReturnsFromExternalManageReturnButton.isEnabled()) {
throw new Exception("ProductReturnsFromExternalManageReturnButton is not Enabled");
}
return ProductReturnsFromExternalManageReturnButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductReturnsFromExternalManageReturnButton(){
try{
return waitForObject(this.PAGE, "ProductReturnsFromExternalManageReturnButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductReturnsFromExternalReceiveProductButton(){
ProductReturnsFromExternalReceiveProductButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsFromExternalReceiveProductButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProductReturnsFromExternalReceiveProductButton).click(ProductReturnsFromExternalReceiveProductButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsFromExternalReceiveProductButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductReturnsFromExternalReceiveProductButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductReturnsFromExternalReceiveProductButton(String attributeName, String expectedValue){
if(ProductReturnsFromExternalReceiveProductButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductReturnsFromExternalReceiveProductButton(){
if (getElement_ProductReturnsFromExternalReceiveProductButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ProductReturnsFromExternalReceiveProductButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ProductReturnsFromExternalReceiveProductButton()==null) return null;
}
ProductReturnsFromExternalReceiveProductButton.isDisplayed();
return ProductReturnsFromExternalReceiveProductButton;
}

public WebElement verifyEnabled_ProductReturnsFromExternalReceiveProductButton() throws Exception {
try{
ProductReturnsFromExternalReceiveProductButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ProductReturnsFromExternalReceiveProductButton.isEnabled()) {
throw new Exception("ProductReturnsFromExternalReceiveProductButton is not Enabled");
}
return ProductReturnsFromExternalReceiveProductButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductReturnsFromExternalReceiveProductButton(){
try{
return waitForObject(this.PAGE, "ProductReturnsFromExternalReceiveProductButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ForecastProductDemandButton(){
ForecastProductDemandButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ForecastProductDemandButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ForecastProductDemandButton).click(ForecastProductDemandButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ForecastProductDemandButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ForecastProductDemandButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ForecastProductDemandButton(String attributeName, String expectedValue){
if(ForecastProductDemandButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ForecastProductDemandButton(){
if (getElement_ForecastProductDemandButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ForecastProductDemandButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ForecastProductDemandButton()==null) return null;
}
ForecastProductDemandButton.isDisplayed();
return ForecastProductDemandButton;
}

public WebElement verifyEnabled_ForecastProductDemandButton() throws Exception {
try{
ForecastProductDemandButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ForecastProductDemandButton.isEnabled()) {
throw new Exception("ForecastProductDemandButton is not Enabled");
}
return ForecastProductDemandButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ForecastProductDemandButton(){
try{
return waitForObject(this.PAGE, "ForecastProductDemandButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PlanReplenishmentButton(){
PlanReplenishmentButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PlanReplenishmentButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PlanReplenishmentButton).click(PlanReplenishmentButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PlanReplenishmentButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PlanReplenishmentButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PlanReplenishmentButton(String attributeName, String expectedValue){
if(PlanReplenishmentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PlanReplenishmentButton(){
if (getElement_PlanReplenishmentButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PlanReplenishmentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PlanReplenishmentButton()==null) return null;
}
PlanReplenishmentButton.isDisplayed();
return PlanReplenishmentButton;
}

public WebElement verifyEnabled_PlanReplenishmentButton() throws Exception {
try{
PlanReplenishmentButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PlanReplenishmentButton.isEnabled()) {
throw new Exception("PlanReplenishmentButton is not Enabled");
}
return PlanReplenishmentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PlanReplenishmentButton(){
try{
return waitForObject(this.PAGE, "PlanReplenishmentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReportingAndAnalysisButton(){
ReportingAndAnalysisButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReportingAndAnalysisButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReportingAndAnalysisButton).click(ReportingAndAnalysisButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReportingAndAnalysisButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReportingAndAnalysisButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReportingAndAnalysisButton(String attributeName, String expectedValue){
if(ReportingAndAnalysisButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportingAndAnalysisButton(){
if (getElement_ReportingAndAnalysisButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReportingAndAnalysisButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReportingAndAnalysisButton()==null) return null;
}
ReportingAndAnalysisButton.isDisplayed();
return ReportingAndAnalysisButton;
}

public WebElement verifyEnabled_ReportingAndAnalysisButton() throws Exception {
try{
ReportingAndAnalysisButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReportingAndAnalysisButton.isEnabled()) {
throw new Exception("ReportingAndAnalysisButton is not Enabled");
}
return ReportingAndAnalysisButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportingAndAnalysisButton(){
try{
return waitForObject(this.PAGE, "ReportingAndAnalysisButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReportsButton(){
ReportsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReportsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReportsButton).click(ReportsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReportsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReportsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReportsButton(String attributeName, String expectedValue){
if(ReportsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportsButton(){
if (getElement_ReportsButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReportsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReportsButton()==null) return null;
}
ReportsButton.isDisplayed();
return ReportsButton;
}

public WebElement verifyEnabled_ReportsButton() throws Exception {
try{
ReportsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReportsButton.isEnabled()) {
throw new Exception("ReportsButton is not Enabled");
}
return ReportsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportsButton(){
try{
return waitForObject(this.PAGE, "ReportsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReportingAndAnalysis31Button(){
ReportingAndAnalysis31Button.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReportingAndAnalysis31Button_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReportingAndAnalysis31Button).click(ReportingAndAnalysis31Button).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReportingAndAnalysis31Button_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReportingAndAnalysis31Button);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReportingAndAnalysis31Button(String attributeName, String expectedValue){
if(ReportingAndAnalysis31Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportingAndAnalysis31Button(){
if (getElement_ReportingAndAnalysis31Button() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReportingAndAnalysis31Button");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReportingAndAnalysis31Button()==null) return null;
}
ReportingAndAnalysis31Button.isDisplayed();
return ReportingAndAnalysis31Button;
}

public WebElement verifyEnabled_ReportingAndAnalysis31Button() throws Exception {
try{
ReportingAndAnalysis31Button.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReportingAndAnalysis31Button.isEnabled()) {
throw new Exception("ReportingAndAnalysis31Button is not Enabled");
}
return ReportingAndAnalysis31Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportingAndAnalysis31Button(){
try{
return waitForObject(this.PAGE, "ReportingAndAnalysis31Button");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_Reports31Button(){
Reports31Button.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Reports31Button_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Reports31Button).click(Reports31Button).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Reports31Button_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Reports31Button);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_Reports31Button(String attributeName, String expectedValue){
if(Reports31Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Reports31Button(){
if (getElement_Reports31Button() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "Reports31Button");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_Reports31Button()==null) return null;
}
Reports31Button.isDisplayed();
return Reports31Button;
}

public WebElement verifyEnabled_Reports31Button() throws Exception {
try{
Reports31Button.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!Reports31Button.isEnabled()) {
throw new Exception("Reports31Button is not Enabled");
}
return Reports31Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Reports31Button(){
try{
return waitForObject(this.PAGE, "Reports31Button");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "INVPage [MassRequisitionsButton]";
if (verifyPresent_MassRequisitionsButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [NotificationsButton]";
if (verifyPresent_NotificationsButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [NotificationsExpButton]";
if (verifyPresent_NotificationsExpButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [JurisdictionNotificationsButton]";
if (verifyPresent_JurisdictionNotificationsButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [SearchJNsButton]";
if (verifyPresent_SearchJNsButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ViewDraftJNsButton]";
if (verifyPresent_ViewDraftJNsButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [CreateNewJNButton]";
if (verifyPresent_CreateNewJNButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ViewPostedJNButton]";
if (verifyPresent_ViewPostedJNButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [WorkgroupsButton]";
if (verifyPresent_WorkgroupsButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [InventoryMaintenanceButton]";
if (verifyPresent_InventoryMaintenanceButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ViewInventoryButton]";
if (verifyPresent_ViewInventoryButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [MoveInventoryButton]";
if (verifyPresent_MoveInventoryButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [AdjustInventoryButton]";
if (verifyPresent_AdjustInventoryButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [PhysicalInventoryButton]";
if (verifyPresent_PhysicalInventoryButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ManageCountButton]";
if (verifyPresent_ManageCountButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [EnterRecountDataButton]";
if (verifyPresent_EnterRecountDataButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ProcessVarianceReportButton]";
if (verifyPresent_ProcessVarianceReportButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ManageAdverseStorageConditionsButton]";
if (verifyPresent_ManageAdverseStorageConditionsButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ViewRecallButton]";
if (verifyPresent_ViewRecallButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ProductRecallButton]";
if (verifyPresent_ProductRecallButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [InventorySetupButton]";
if (verifyPresent_InventorySetupButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [CatalogueItemButton]";
if (verifyPresent_CatalogueItemButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [HoldingPointProfileButton]";
if (verifyPresent_HoldingPointProfileButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [HoldingPointLocationButton]";
if (verifyPresent_HoldingPointLocationButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ProductLotButton]";
if (verifyPresent_ProductLotButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ContractButton]";
if (verifyPresent_ContractButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [SupplierPurchaseRequisitionsButton]";
if (verifyPresent_SupplierPurchaseRequisitionsButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [SupplierButton]";
if (verifyPresent_SupplierButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ProgramButton]";
if (verifyPresent_ProgramButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [OrderSetButton]";
if (verifyPresent_OrderSetButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [InventoryReplenishmentButton]";
if (verifyPresent_InventoryReplenishmentButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ProductDeliveryRequestButton]";
if (verifyPresent_ProductDeliveryRequestButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ManagePDRsButton]";
if (verifyPresent_ManagePDRsButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ReceivePDRProductButton]";
if (verifyPresent_ReceivePDRProductButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ProductRequisitionsButton]";
if (verifyPresent_ProductRequisitionsButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ManageRequisitionsButton]";
if (verifyPresent_ManageRequisitionsButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [AuthorizeApproveButton]";
if (verifyPresent_AuthorizeApproveButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [FullfillmentByProductButton]";
if (verifyPresent_FullfillmentByProductButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [PickPackShipProductButton]";
if (verifyPresent_PickPackShipProductButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ReceiveReqProductButton]";
if (verifyPresent_ReceiveReqProductButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ProductReturnsToHPButton]";
if (verifyPresent_ProductReturnsToHPButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ReturnsToHPManageReturnButton]";
if (verifyPresent_ReturnsToHPManageReturnButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ReturnsToHPApproveButton]";
if (verifyPresent_ReturnsToHPApproveButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ReturnsToHPPickPackShipButton]";
if (verifyPresent_ReturnsToHPPickPackShipButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ReturnsToHPReceiveProductButton]";
if (verifyPresent_ReturnsToHPReceiveProductButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ProductReturnsToSupplierButton]";
if (verifyPresent_ProductReturnsToSupplierButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ProductReturnsToSupplierManageReturnButton]";
if (verifyPresent_ProductReturnsToSupplierManageReturnButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ProductReturnsToSupplierPickPackShipButton]";
if (verifyPresent_ProductReturnsToSupplierPickPackShipButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ProductReturnsFromExternalButton]";
if (verifyPresent_ProductReturnsFromExternalButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ProductReturnsFromExternalManageReturnButton]";
if (verifyPresent_ProductReturnsFromExternalManageReturnButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ProductReturnsFromExternalReceiveProductButton]";
if (verifyPresent_ProductReturnsFromExternalReceiveProductButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ForecastProductDemandButton]";
if (verifyPresent_ForecastProductDemandButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [PlanReplenishmentButton]";
if (verifyPresent_PlanReplenishmentButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ReportingAndAnalysisButton]";
if (verifyPresent_ReportingAndAnalysisButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ReportsButton]";
if (verifyPresent_ReportsButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ReportingAndAnalysis31Button]";
if (verifyPresent_ReportingAndAnalysis31Button() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [Reports31Button]";
if (verifyPresent_Reports31Button() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
