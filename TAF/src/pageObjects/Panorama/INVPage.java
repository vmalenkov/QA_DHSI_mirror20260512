package pageObjects.Panorama;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;
import utility.Properties;
public class INVPage extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='1_8'][text()='Mass Requisitions']")
private WebElement MassRequisitionsButton;

@FindBy(how=How.XPATH, using=".//*[@class='lev1br'][text()='Notifications']")
private WebElement NotificationsButton;

@FindBy(how=How.XPATH, using=".//*[@class='lev1brSel'][text()='Notifications']")
private WebElement NotificationsExpButton;

@FindBy(how=How.XPATH, using=".//*[@class='lev2br'][text()='Jurisdiction (JNs)']")
private WebElement JurisdictionNotificationsButton;

@FindBy(how=How.XPATH, using=".//*[@id='7_1_1'][text()='Search JNs']")
private WebElement SearchJNsButton;

@FindBy(how=How.XPATH, using=".//*[@id='7_1_2'][text()='View Draft JNs']")
private WebElement ViewDraftJNsButton;

@FindBy(how=How.XPATH, using=".//*[@id='7_1_3'][text()='Create New JN']")
private WebElement CreateNewJNButton;

@FindBy(how=How.XPATH, using=".//*[@id='7_1_4'][text()='View Posted JNs']")
private WebElement ViewPostedJNButton;

@FindBy(how=How.XPATH, using=".//*[@id='8'][text()='Workgroups']")
private WebElement WorkgroupsButton;

@FindBy(how=How.XPATH, using=".//*[@class='lev1br'] [text()='Inventory Maintenance']")
private WebElement InventoryMaintenanceButton;

@FindBy(how=How.XPATH, using=".//*[@id='2_1'] [text()='View Inventory']")
private WebElement ViewInventoryButton;

@FindBy(how=How.XPATH, using=".//*[@id='2_2'] [text()='Move Inventory']")
private WebElement MoveInventoryButton;

@FindBy(how=How.XPATH, using=".//*[@id='2_3'][text()='Adjust Inventory']")
private WebElement AdjustInventoryButton;

@FindBy(how=How.XPATH, using=".//*[@class='lev2br'] [text()='Physical Inventory']")
private WebElement PhysicalInventoryButton;

@FindBy(how=How.XPATH, using=".//*[@id='2_4_1'] [text()='Manage Count']")
private WebElement ManageCountButton;

@FindBy(how=How.XPATH, using=".//*[@id='2_4_2'] [text()='Enter Recount Data']")
private WebElement EnterRecountDataButton;

@FindBy(how=How.XPATH, using=".//*[@id='2_4_3'] [text()='Process Variance Report']")
private WebElement ProcessVarianceReportButton;

@FindBy(how=How.XPATH, using=".//*[@id='2_5'][text()='Manage Adverse Storage Conditions']")
private WebElement ManageAdverseStorageConditionsButton;

@FindBy(how=How.XPATH, using=".//*[@id='2_6'][text()='View Recall']")
private WebElement ViewRecallButton;

@FindBy(how=How.XPATH, using=".//*[@id='2_7'][text()='View Recall']")
private WebElement ProductRecallButton;

@FindBy(how=How.XPATH, using=".//*[@class='lev1br'] [text()='Inventory Setup']")
private WebElement InventorySetupButton;

@FindBy(how=How.XPATH, using=".//*[@id='3_5'][text()='Catalogue Item']")
private WebElement CatalogueItemButton;

@FindBy(how=How.XPATH, using=".//*[@id='3_8'][text()='Holding Point Profile']")
private WebElement HoldingPointProfileButton;

@FindBy(how=How.XPATH, using=".//*[@id='3_9'][text()='Holding Point Location']")
private WebElement HoldingPointLocationButton;

@FindBy(how=How.XPATH, using=".//*[@id='3_1'][text()='Product Lot']")
private WebElement ProductLotButton;

@FindBy(how=How.XPATH, using=".//*[@id='3_2'][text()='Contract']")
private WebElement ContractButton;

@FindBy(how=How.XPATH, using=".//*[@id='3_3'][text()='Supplier Purchase Requisitions']")
private WebElement SupplierPurchaseRequisitionsButton;

@FindBy(how=How.XPATH, using=".//*[@id='3_4'][text()='Supplier']")
private WebElement SupplierButton;

@FindBy(how=How.XPATH, using=".//*[@id='3_7'][text()='Program']")
private WebElement ProgramButton;

@FindBy(how=How.XPATH, using=".//*[@id='3_6'][text()='Order Set']")
private WebElement OrderSetButton;

@FindBy(how=How.XPATH, using=".//*[@class='lev2br'] [text()='Inventory Replenishment']")
private WebElement InventoryReplenishmentButton;

@FindBy(how=How.XPATH, using=".//*[@class='lev2br'] [text()='Product Delivery Request']")
private WebElement ProductDeliveryRequestButton;

@FindBy(how=How.XPATH, using=".//*[@id='1_2_1'][text()='Manage PDRs']")
private WebElement ManagePDRsButton;

@FindBy(how=How.XPATH, using=".//*[@id='1_2_2'][text()='Receive Product']")
private WebElement ReceivePDRProductButton;

@FindBy(how=How.XPATH, using=".//*[@class='lev2br'] [text()='Product Requisitions']")
private WebElement ProductRequisitionsButton;

@FindBy(how=How.XPATH, using=".//*[@id='1_1_1'][text()='Manage Requisitions']")
private WebElement ManageRequisitionsButton;

@FindBy(how=How.XPATH, using=".//*[@id='1_1_2'][text()='Authorize / Approve']")
private WebElement AuthorizeApproveButton;

@FindBy(how=How.XPATH, using=".//*[@id='1_1_3'][text()='Fullfillment by Product']")
private WebElement FullfillmentByProductButton;

@FindBy(how=How.XPATH, using=".//*[@id='1_1_4'][text()='Pick/Pack/Ship Product']")
private WebElement PickPackShipProductButton;

@FindBy(how=How.XPATH, using=".//*[@id='1_1_5'][text()='Receive Product']")
private WebElement ReceiveReqProductButton;

@FindBy(how=How.XPATH, using=".//*[@class='lev2br'] [text()='Product Returns To HP']")
private WebElement ProductReturnsToHPButton;

@FindBy(how=How.XPATH, using=".//*[@id='1_3_1'][text()='Manage Return']")
private WebElement ReturnsToHPManageReturnButton;

@FindBy(how=How.XPATH, using=".//*[@id='1_3_2'] [text()='Approve']")
private WebElement ReturnsToHPApproveButton;

@FindBy(how=How.XPATH, using=".//*[@id='1_3_3'] [text()='Pick/Pack/Ship']")
private WebElement ReturnsToHPPickPackShipButton;

@FindBy(how=How.XPATH, using=".//*[@id='1_3_4'] [text()='Receive Product']")
private WebElement ReturnsToHPReceiveProductButton;

@FindBy(how=How.XPATH, using=".//*[@class='lev2br'] [text()='Product Returns To Supplier']")
private WebElement ProductReturnsToSupplierButton;

@FindBy(how=How.XPATH, using=".//*[@id='1_4_1'][text()='Manage Return']")
private WebElement ProductReturnsToSupplierManageReturnButton;

@FindBy(how=How.XPATH, using=".//*[@id='1_4_1'] [text()='Pick/Pack/Ship']")
private WebElement ProductReturnsToSupplierPickPackShipButton;

@FindBy(how=How.XPATH, using=".//*[@class='lev2br'] [text()='Product Returns From External']")
private WebElement ProductReturnsFromExternalButton;

@FindBy(how=How.XPATH, using=".//*[@id='1_5_1'][text()='Manage Return']")
private WebElement ProductReturnsFromExternalManageReturnButton;

@FindBy(how=How.XPATH, using=".//*[@id='1_5_1'] [text()='Receive Product']")
private WebElement ProductReturnsFromExternalReceiveProductButton;

@FindBy(how=How.XPATH, using=".//*[@id='1_6'][text()='Forecast Product Demand']")
private WebElement ForecastProductDemandButton;

@FindBy(how=How.XPATH, using=".//*[@id='1_7'][text()='Plan Replenishment']")
private WebElement PlanReplenishmentButton;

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
try{
MassRequisitionsButton.isDisplayed();
return MassRequisitionsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
NotificationsButton.isDisplayed();
return NotificationsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
NotificationsExpButton.isDisplayed();
return NotificationsExpButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
JurisdictionNotificationsButton.isDisplayed();
return JurisdictionNotificationsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SearchJNsButton.isDisplayed();
return SearchJNsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ViewDraftJNsButton.isDisplayed();
return ViewDraftJNsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
CreateNewJNButton.isDisplayed();
return CreateNewJNButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ViewPostedJNButton.isDisplayed();
return ViewPostedJNButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
WorkgroupsButton.isDisplayed();
return WorkgroupsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
InventoryMaintenanceButton.isDisplayed();
return InventoryMaintenanceButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ViewInventoryButton.isDisplayed();
return ViewInventoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
MoveInventoryButton.isDisplayed();
return MoveInventoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
AdjustInventoryButton.isDisplayed();
return AdjustInventoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
PhysicalInventoryButton.isDisplayed();
return PhysicalInventoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ManageCountButton.isDisplayed();
return ManageCountButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
EnterRecountDataButton.isDisplayed();
return EnterRecountDataButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ProcessVarianceReportButton.isDisplayed();
return ProcessVarianceReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ManageAdverseStorageConditionsButton.isDisplayed();
return ManageAdverseStorageConditionsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ViewRecallButton.isDisplayed();
return ViewRecallButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ProductRecallButton.isDisplayed();
return ProductRecallButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
InventorySetupButton.isDisplayed();
return InventorySetupButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
CatalogueItemButton.isDisplayed();
return CatalogueItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
HoldingPointProfileButton.isDisplayed();
return HoldingPointProfileButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
HoldingPointLocationButton.isDisplayed();
return HoldingPointLocationButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ProductLotButton.isDisplayed();
return ProductLotButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ContractButton.isDisplayed();
return ContractButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SupplierPurchaseRequisitionsButton.isDisplayed();
return SupplierPurchaseRequisitionsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SupplierButton.isDisplayed();
return SupplierButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ProgramButton.isDisplayed();
return ProgramButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
OrderSetButton.isDisplayed();
return OrderSetButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
InventoryReplenishmentButton.isDisplayed();
return InventoryReplenishmentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ProductDeliveryRequestButton.isDisplayed();
return ProductDeliveryRequestButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ManagePDRsButton.isDisplayed();
return ManagePDRsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ReceivePDRProductButton.isDisplayed();
return ReceivePDRProductButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ProductRequisitionsButton.isDisplayed();
return ProductRequisitionsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ManageRequisitionsButton.isDisplayed();
return ManageRequisitionsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
AuthorizeApproveButton.isDisplayed();
return AuthorizeApproveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
FullfillmentByProductButton.isDisplayed();
return FullfillmentByProductButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
PickPackShipProductButton.isDisplayed();
return PickPackShipProductButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ReceiveReqProductButton.isDisplayed();
return ReceiveReqProductButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ProductReturnsToHPButton.isDisplayed();
return ProductReturnsToHPButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ReturnsToHPManageReturnButton.isDisplayed();
return ReturnsToHPManageReturnButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ReturnsToHPApproveButton.isDisplayed();
return ReturnsToHPApproveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ReturnsToHPPickPackShipButton.isDisplayed();
return ReturnsToHPPickPackShipButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ReturnsToHPReceiveProductButton.isDisplayed();
return ReturnsToHPReceiveProductButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ProductReturnsToSupplierButton.isDisplayed();
return ProductReturnsToSupplierButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ProductReturnsToSupplierManageReturnButton.isDisplayed();
return ProductReturnsToSupplierManageReturnButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ProductReturnsToSupplierPickPackShipButton.isDisplayed();
return ProductReturnsToSupplierPickPackShipButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ProductReturnsFromExternalButton.isDisplayed();
return ProductReturnsFromExternalButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ProductReturnsFromExternalManageReturnButton.isDisplayed();
return ProductReturnsFromExternalManageReturnButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ProductReturnsFromExternalReceiveProductButton.isDisplayed();
return ProductReturnsFromExternalReceiveProductButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ForecastProductDemandButton.isDisplayed();
return ForecastProductDemandButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
PlanReplenishmentButton.isDisplayed();
return PlanReplenishmentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
