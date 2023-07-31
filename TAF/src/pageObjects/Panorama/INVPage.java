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

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AdjustInventoryButton")
private WebElement AdjustInventoryButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AuthorizeApproveButton")
private WebElement AuthorizeApproveButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CatalogueItemButton")
private WebElement CatalogueItemButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContractButton")
private WebElement ContractButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateNewJNButton")
private WebElement CreateNewJNButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EnterRecountDataButton")
private WebElement EnterRecountDataButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ForecastProductDemandButton")
private WebElement ForecastProductDemandButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FullfillmentByProductButton")
private WebElement FullfillmentByProductButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HoldingPointLocationButton")
private WebElement HoldingPointLocationButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HoldingPointProfileButton")
private WebElement HoldingPointProfileButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InventoryMaintenanceAllButton")
private WebElement InventoryMaintenanceAllButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InventoryMaintenanceButton")
private WebElement InventoryMaintenanceButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InventoryMaintenanceExpButton")
private WebElement InventoryMaintenanceExpButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InventoryReplenishmentAllButton")
private WebElement InventoryReplenishmentAllButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InventoryReplenishmentButton")
private WebElement InventoryReplenishmentButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InventoryReplenishmentExpButton")
private WebElement InventoryReplenishmentExpButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InventorySetupAllButton")
private WebElement InventorySetupAllButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InventorySetupButton")
private WebElement InventorySetupButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InventorySetupExpButton")
private WebElement InventorySetupExpButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "JurisdictionNotificationsButton")
private WebElement JurisdictionNotificationsButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ManageAdverseStorageConditionsButton")
private WebElement ManageAdverseStorageConditionsButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ManageCountButton")
private WebElement ManageCountButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ManagePDRsButton")
private WebElement ManagePDRsButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ManageRequisitionsButton")
private WebElement ManageRequisitionsButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MassRequisitionsButton")
private WebElement MassRequisitionsButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MoveInventoryButton")
private WebElement MoveInventoryButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NotificationsButton")
private WebElement NotificationsButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NotificationsExpButton")
private WebElement NotificationsExpButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OrderSetButton")
private WebElement OrderSetButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PhysicalInventoryButton")
private WebElement PhysicalInventoryButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PickPackShipProductButton")
private WebElement PickPackShipProductButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PlanReplenishmentButton")
private WebElement PlanReplenishmentButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProcessVarianceReportButton")
private WebElement ProcessVarianceReportButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductDeliveryRequestButton")
private WebElement ProductDeliveryRequestButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductLotButton")
private WebElement ProductLotButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductRecallButton")
private WebElement ProductRecallButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductRequisitionsButton")
private WebElement ProductRequisitionsButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductReturnsFromExternalButton")
private WebElement ProductReturnsFromExternalButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductReturnsFromExternalManageReturnButton")
private WebElement ProductReturnsFromExternalManageReturnButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductReturnsFromExternalReceiveProductButton")
private WebElement ProductReturnsFromExternalReceiveProductButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductReturnsToHPButton")
private WebElement ProductReturnsToHPButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductReturnsToSupplierButton")
private WebElement ProductReturnsToSupplierButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductReturnsToSupplierManageReturnButton")
private WebElement ProductReturnsToSupplierManageReturnButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductReturnsToSupplierPickPackShipButton")
private WebElement ProductReturnsToSupplierPickPackShipButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProgramButton")
private WebElement ProgramButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReceivePDRProductButton")
private WebElement ReceivePDRProductButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReceiveReqProductButton")
private WebElement ReceiveReqProductButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportingAndAnalysisAllButton")
private WebElement ReportingAndAnalysisAllButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportingAndAnalysisButton")
private WebElement ReportingAndAnalysisButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportingAndAnalysisExpButton")
private WebElement ReportingAndAnalysisExpButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportingAndAnalysis31Button")
private WebElement ReportingAndAnalysis31Button;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportsButton")
private WebElement ReportsButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Reports31Button")
private WebElement Reports31Button;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnsToHPApproveButton")
private WebElement ReturnsToHPApproveButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnsToHPManageReturnButton")
private WebElement ReturnsToHPManageReturnButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnsToHPPickPackShipButton")
private WebElement ReturnsToHPPickPackShipButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnsToHPReceiveProductButton")
private WebElement ReturnsToHPReceiveProductButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchJNsButton")
private WebElement SearchJNsButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SupplierButton")
private WebElement SupplierButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SupplierPurchaseRequisitionsButton")
private WebElement SupplierPurchaseRequisitionsButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ViewDraftJNsButton")
private WebElement ViewDraftJNsButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ViewInventoryButton")
private WebElement ViewInventoryButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ViewPostedJNButton")
private WebElement ViewPostedJNButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ViewRecallButton")
private WebElement ViewRecallButton;

@SearchWith (inPage = INVPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "WorkgroupsButton")
private WebElement WorkgroupsButton;

public void click_AdjustInventoryButton(Properties properties){
AdjustInventoryButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdjustInventoryButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AdjustInventoryButton).click(AdjustInventoryButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AdjustInventoryButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AdjustInventoryButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AdjustInventoryButton(String attributeName, String expectedValue){
if(AdjustInventoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AdjustInventoryButton(WebDriver driver, Properties properties){
if (getElement_AdjustInventoryButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "AdjustInventoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AdjustInventoryButton(driver, properties)==null) return null;
}
AdjustInventoryButton.isDisplayed();
return AdjustInventoryButton;
}

public WebElement verifyEnabled_AdjustInventoryButton(Properties properties) throws Exception {
try{
AdjustInventoryButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AdjustInventoryButton.isEnabled()) {
throw new Exception("AdjustInventoryButton is not Enabled");
}
return AdjustInventoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AdjustInventoryButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "AdjustInventoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AuthorizeApproveButton(Properties properties){
AuthorizeApproveButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AuthorizeApproveButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AuthorizeApproveButton).click(AuthorizeApproveButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AuthorizeApproveButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AuthorizeApproveButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AuthorizeApproveButton(String attributeName, String expectedValue){
if(AuthorizeApproveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AuthorizeApproveButton(WebDriver driver, Properties properties){
if (getElement_AuthorizeApproveButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "AuthorizeApproveButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AuthorizeApproveButton(driver, properties)==null) return null;
}
AuthorizeApproveButton.isDisplayed();
return AuthorizeApproveButton;
}

public WebElement verifyEnabled_AuthorizeApproveButton(Properties properties) throws Exception {
try{
AuthorizeApproveButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AuthorizeApproveButton.isEnabled()) {
throw new Exception("AuthorizeApproveButton is not Enabled");
}
return AuthorizeApproveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AuthorizeApproveButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "AuthorizeApproveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CatalogueItemButton(Properties properties){
CatalogueItemButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CatalogueItemButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CatalogueItemButton).click(CatalogueItemButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CatalogueItemButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CatalogueItemButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CatalogueItemButton(String attributeName, String expectedValue){
if(CatalogueItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CatalogueItemButton(WebDriver driver, Properties properties){
if (getElement_CatalogueItemButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "CatalogueItemButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CatalogueItemButton(driver, properties)==null) return null;
}
CatalogueItemButton.isDisplayed();
return CatalogueItemButton;
}

public WebElement verifyEnabled_CatalogueItemButton(Properties properties) throws Exception {
try{
CatalogueItemButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CatalogueItemButton.isEnabled()) {
throw new Exception("CatalogueItemButton is not Enabled");
}
return CatalogueItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CatalogueItemButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "CatalogueItemButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ContractButton(Properties properties){
ContractButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContractButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContractButton).click(ContractButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContractButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContractButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ContractButton(String attributeName, String expectedValue){
if(ContractButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContractButton(WebDriver driver, Properties properties){
if (getElement_ContractButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ContractButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContractButton(driver, properties)==null) return null;
}
ContractButton.isDisplayed();
return ContractButton;
}

public WebElement verifyEnabled_ContractButton(Properties properties) throws Exception {
try{
ContractButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContractButton.isEnabled()) {
throw new Exception("ContractButton is not Enabled");
}
return ContractButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContractButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ContractButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateNewJNButton(Properties properties){
CreateNewJNButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewJNButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreateNewJNButton).click(CreateNewJNButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewJNButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateNewJNButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateNewJNButton(String attributeName, String expectedValue){
if(CreateNewJNButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateNewJNButton(WebDriver driver, Properties properties){
if (getElement_CreateNewJNButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "CreateNewJNButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CreateNewJNButton(driver, properties)==null) return null;
}
CreateNewJNButton.isDisplayed();
return CreateNewJNButton;
}

public WebElement verifyEnabled_CreateNewJNButton(Properties properties) throws Exception {
try{
CreateNewJNButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CreateNewJNButton.isEnabled()) {
throw new Exception("CreateNewJNButton is not Enabled");
}
return CreateNewJNButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateNewJNButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "CreateNewJNButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_EnterRecountDataButton(Properties properties){
EnterRecountDataButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EnterRecountDataButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EnterRecountDataButton).click(EnterRecountDataButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EnterRecountDataButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EnterRecountDataButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EnterRecountDataButton(String attributeName, String expectedValue){
if(EnterRecountDataButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EnterRecountDataButton(WebDriver driver, Properties properties){
if (getElement_EnterRecountDataButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "EnterRecountDataButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EnterRecountDataButton(driver, properties)==null) return null;
}
EnterRecountDataButton.isDisplayed();
return EnterRecountDataButton;
}

public WebElement verifyEnabled_EnterRecountDataButton(Properties properties) throws Exception {
try{
EnterRecountDataButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EnterRecountDataButton.isEnabled()) {
throw new Exception("EnterRecountDataButton is not Enabled");
}
return EnterRecountDataButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EnterRecountDataButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "EnterRecountDataButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ForecastProductDemandButton(Properties properties){
ForecastProductDemandButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ForecastProductDemandButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ForecastProductDemandButton).click(ForecastProductDemandButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ForecastProductDemandButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ForecastProductDemandButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ForecastProductDemandButton(String attributeName, String expectedValue){
if(ForecastProductDemandButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ForecastProductDemandButton(WebDriver driver, Properties properties){
if (getElement_ForecastProductDemandButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ForecastProductDemandButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ForecastProductDemandButton(driver, properties)==null) return null;
}
ForecastProductDemandButton.isDisplayed();
return ForecastProductDemandButton;
}

public WebElement verifyEnabled_ForecastProductDemandButton(Properties properties) throws Exception {
try{
ForecastProductDemandButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ForecastProductDemandButton.isEnabled()) {
throw new Exception("ForecastProductDemandButton is not Enabled");
}
return ForecastProductDemandButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ForecastProductDemandButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ForecastProductDemandButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_FullfillmentByProductButton(Properties properties){
FullfillmentByProductButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FullfillmentByProductButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FullfillmentByProductButton).click(FullfillmentByProductButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FullfillmentByProductButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FullfillmentByProductButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_FullfillmentByProductButton(String attributeName, String expectedValue){
if(FullfillmentByProductButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FullfillmentByProductButton(WebDriver driver, Properties properties){
if (getElement_FullfillmentByProductButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "FullfillmentByProductButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FullfillmentByProductButton(driver, properties)==null) return null;
}
FullfillmentByProductButton.isDisplayed();
return FullfillmentByProductButton;
}

public WebElement verifyEnabled_FullfillmentByProductButton(Properties properties) throws Exception {
try{
FullfillmentByProductButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FullfillmentByProductButton.isEnabled()) {
throw new Exception("FullfillmentByProductButton is not Enabled");
}
return FullfillmentByProductButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FullfillmentByProductButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "FullfillmentByProductButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_HoldingPointLocationButton(Properties properties){
HoldingPointLocationButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HoldingPointLocationButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HoldingPointLocationButton).click(HoldingPointLocationButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HoldingPointLocationButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HoldingPointLocationButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_HoldingPointLocationButton(String attributeName, String expectedValue){
if(HoldingPointLocationButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HoldingPointLocationButton(WebDriver driver, Properties properties){
if (getElement_HoldingPointLocationButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "HoldingPointLocationButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HoldingPointLocationButton(driver, properties)==null) return null;
}
HoldingPointLocationButton.isDisplayed();
return HoldingPointLocationButton;
}

public WebElement verifyEnabled_HoldingPointLocationButton(Properties properties) throws Exception {
try{
HoldingPointLocationButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HoldingPointLocationButton.isEnabled()) {
throw new Exception("HoldingPointLocationButton is not Enabled");
}
return HoldingPointLocationButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HoldingPointLocationButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "HoldingPointLocationButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_HoldingPointProfileButton(Properties properties){
HoldingPointProfileButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HoldingPointProfileButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HoldingPointProfileButton).click(HoldingPointProfileButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HoldingPointProfileButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HoldingPointProfileButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_HoldingPointProfileButton(String attributeName, String expectedValue){
if(HoldingPointProfileButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HoldingPointProfileButton(WebDriver driver, Properties properties){
if (getElement_HoldingPointProfileButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "HoldingPointProfileButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HoldingPointProfileButton(driver, properties)==null) return null;
}
HoldingPointProfileButton.isDisplayed();
return HoldingPointProfileButton;
}

public WebElement verifyEnabled_HoldingPointProfileButton(Properties properties) throws Exception {
try{
HoldingPointProfileButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HoldingPointProfileButton.isEnabled()) {
throw new Exception("HoldingPointProfileButton is not Enabled");
}
return HoldingPointProfileButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HoldingPointProfileButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "HoldingPointProfileButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_InventoryMaintenanceAllButton(Properties properties){
InventoryMaintenanceAllButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryMaintenanceAllButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InventoryMaintenanceAllButton).click(InventoryMaintenanceAllButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryMaintenanceAllButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InventoryMaintenanceAllButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_InventoryMaintenanceAllButton(String attributeName, String expectedValue){
if(InventoryMaintenanceAllButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InventoryMaintenanceAllButton(WebDriver driver, Properties properties){
if (getElement_InventoryMaintenanceAllButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "InventoryMaintenanceAllButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InventoryMaintenanceAllButton(driver, properties)==null) return null;
}
InventoryMaintenanceAllButton.isDisplayed();
return InventoryMaintenanceAllButton;
}

public WebElement verifyEnabled_InventoryMaintenanceAllButton(Properties properties) throws Exception {
try{
InventoryMaintenanceAllButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InventoryMaintenanceAllButton.isEnabled()) {
throw new Exception("InventoryMaintenanceAllButton is not Enabled");
}
return InventoryMaintenanceAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InventoryMaintenanceAllButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "InventoryMaintenanceAllButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_InventoryMaintenanceButton(Properties properties){
InventoryMaintenanceButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryMaintenanceButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InventoryMaintenanceButton).click(InventoryMaintenanceButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryMaintenanceButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InventoryMaintenanceButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_InventoryMaintenanceButton(String attributeName, String expectedValue){
if(InventoryMaintenanceButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InventoryMaintenanceButton(WebDriver driver, Properties properties){
if (getElement_InventoryMaintenanceButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "InventoryMaintenanceButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InventoryMaintenanceButton(driver, properties)==null) return null;
}
InventoryMaintenanceButton.isDisplayed();
return InventoryMaintenanceButton;
}

public WebElement verifyEnabled_InventoryMaintenanceButton(Properties properties) throws Exception {
try{
InventoryMaintenanceButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InventoryMaintenanceButton.isEnabled()) {
throw new Exception("InventoryMaintenanceButton is not Enabled");
}
return InventoryMaintenanceButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InventoryMaintenanceButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "InventoryMaintenanceButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_InventoryMaintenanceExpButton(Properties properties){
InventoryMaintenanceExpButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryMaintenanceExpButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InventoryMaintenanceExpButton).click(InventoryMaintenanceExpButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryMaintenanceExpButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InventoryMaintenanceExpButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_InventoryMaintenanceExpButton(String attributeName, String expectedValue){
if(InventoryMaintenanceExpButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InventoryMaintenanceExpButton(WebDriver driver, Properties properties){
if (getElement_InventoryMaintenanceExpButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "InventoryMaintenanceExpButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InventoryMaintenanceExpButton(driver, properties)==null) return null;
}
InventoryMaintenanceExpButton.isDisplayed();
return InventoryMaintenanceExpButton;
}

public WebElement verifyEnabled_InventoryMaintenanceExpButton(Properties properties) throws Exception {
try{
InventoryMaintenanceExpButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InventoryMaintenanceExpButton.isEnabled()) {
throw new Exception("InventoryMaintenanceExpButton is not Enabled");
}
return InventoryMaintenanceExpButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InventoryMaintenanceExpButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "InventoryMaintenanceExpButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_InventoryReplenishmentAllButton(Properties properties){
InventoryReplenishmentAllButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryReplenishmentAllButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InventoryReplenishmentAllButton).click(InventoryReplenishmentAllButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryReplenishmentAllButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InventoryReplenishmentAllButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_InventoryReplenishmentAllButton(String attributeName, String expectedValue){
if(InventoryReplenishmentAllButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InventoryReplenishmentAllButton(WebDriver driver, Properties properties){
if (getElement_InventoryReplenishmentAllButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "InventoryReplenishmentAllButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InventoryReplenishmentAllButton(driver, properties)==null) return null;
}
InventoryReplenishmentAllButton.isDisplayed();
return InventoryReplenishmentAllButton;
}

public WebElement verifyEnabled_InventoryReplenishmentAllButton(Properties properties) throws Exception {
try{
InventoryReplenishmentAllButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InventoryReplenishmentAllButton.isEnabled()) {
throw new Exception("InventoryReplenishmentAllButton is not Enabled");
}
return InventoryReplenishmentAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InventoryReplenishmentAllButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "InventoryReplenishmentAllButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_InventoryReplenishmentButton(Properties properties){
InventoryReplenishmentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryReplenishmentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InventoryReplenishmentButton).click(InventoryReplenishmentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryReplenishmentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InventoryReplenishmentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_InventoryReplenishmentButton(String attributeName, String expectedValue){
if(InventoryReplenishmentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InventoryReplenishmentButton(WebDriver driver, Properties properties){
if (getElement_InventoryReplenishmentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "InventoryReplenishmentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InventoryReplenishmentButton(driver, properties)==null) return null;
}
InventoryReplenishmentButton.isDisplayed();
return InventoryReplenishmentButton;
}

public WebElement verifyEnabled_InventoryReplenishmentButton(Properties properties) throws Exception {
try{
InventoryReplenishmentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InventoryReplenishmentButton.isEnabled()) {
throw new Exception("InventoryReplenishmentButton is not Enabled");
}
return InventoryReplenishmentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InventoryReplenishmentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "InventoryReplenishmentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_InventoryReplenishmentExpButton(Properties properties){
InventoryReplenishmentExpButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryReplenishmentExpButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InventoryReplenishmentExpButton).click(InventoryReplenishmentExpButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventoryReplenishmentExpButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InventoryReplenishmentExpButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_InventoryReplenishmentExpButton(String attributeName, String expectedValue){
if(InventoryReplenishmentExpButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InventoryReplenishmentExpButton(WebDriver driver, Properties properties){
if (getElement_InventoryReplenishmentExpButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "InventoryReplenishmentExpButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InventoryReplenishmentExpButton(driver, properties)==null) return null;
}
InventoryReplenishmentExpButton.isDisplayed();
return InventoryReplenishmentExpButton;
}

public WebElement verifyEnabled_InventoryReplenishmentExpButton(Properties properties) throws Exception {
try{
InventoryReplenishmentExpButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InventoryReplenishmentExpButton.isEnabled()) {
throw new Exception("InventoryReplenishmentExpButton is not Enabled");
}
return InventoryReplenishmentExpButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InventoryReplenishmentExpButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "InventoryReplenishmentExpButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_InventorySetupAllButton(Properties properties){
InventorySetupAllButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventorySetupAllButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InventorySetupAllButton).click(InventorySetupAllButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventorySetupAllButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InventorySetupAllButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_InventorySetupAllButton(String attributeName, String expectedValue){
if(InventorySetupAllButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InventorySetupAllButton(WebDriver driver, Properties properties){
if (getElement_InventorySetupAllButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "InventorySetupAllButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InventorySetupAllButton(driver, properties)==null) return null;
}
InventorySetupAllButton.isDisplayed();
return InventorySetupAllButton;
}

public WebElement verifyEnabled_InventorySetupAllButton(Properties properties) throws Exception {
try{
InventorySetupAllButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InventorySetupAllButton.isEnabled()) {
throw new Exception("InventorySetupAllButton is not Enabled");
}
return InventorySetupAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InventorySetupAllButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "InventorySetupAllButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_InventorySetupButton(Properties properties){
InventorySetupButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventorySetupButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InventorySetupButton).click(InventorySetupButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventorySetupButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InventorySetupButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_InventorySetupButton(String attributeName, String expectedValue){
if(InventorySetupButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InventorySetupButton(WebDriver driver, Properties properties){
if (getElement_InventorySetupButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "InventorySetupButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InventorySetupButton(driver, properties)==null) return null;
}
InventorySetupButton.isDisplayed();
return InventorySetupButton;
}

public WebElement verifyEnabled_InventorySetupButton(Properties properties) throws Exception {
try{
InventorySetupButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InventorySetupButton.isEnabled()) {
throw new Exception("InventorySetupButton is not Enabled");
}
return InventorySetupButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InventorySetupButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "InventorySetupButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_InventorySetupExpButton(Properties properties){
InventorySetupExpButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventorySetupExpButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InventorySetupExpButton).click(InventorySetupExpButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InventorySetupExpButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InventorySetupExpButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_InventorySetupExpButton(String attributeName, String expectedValue){
if(InventorySetupExpButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InventorySetupExpButton(WebDriver driver, Properties properties){
if (getElement_InventorySetupExpButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "InventorySetupExpButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InventorySetupExpButton(driver, properties)==null) return null;
}
InventorySetupExpButton.isDisplayed();
return InventorySetupExpButton;
}

public WebElement verifyEnabled_InventorySetupExpButton(Properties properties) throws Exception {
try{
InventorySetupExpButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InventorySetupExpButton.isEnabled()) {
throw new Exception("InventorySetupExpButton is not Enabled");
}
return InventorySetupExpButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InventorySetupExpButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "InventorySetupExpButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_JurisdictionNotificationsButton(Properties properties){
JurisdictionNotificationsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_JurisdictionNotificationsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(JurisdictionNotificationsButton).click(JurisdictionNotificationsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_JurisdictionNotificationsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", JurisdictionNotificationsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_JurisdictionNotificationsButton(String attributeName, String expectedValue){
if(JurisdictionNotificationsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_JurisdictionNotificationsButton(WebDriver driver, Properties properties){
if (getElement_JurisdictionNotificationsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "JurisdictionNotificationsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_JurisdictionNotificationsButton(driver, properties)==null) return null;
}
JurisdictionNotificationsButton.isDisplayed();
return JurisdictionNotificationsButton;
}

public WebElement verifyEnabled_JurisdictionNotificationsButton(Properties properties) throws Exception {
try{
JurisdictionNotificationsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!JurisdictionNotificationsButton.isEnabled()) {
throw new Exception("JurisdictionNotificationsButton is not Enabled");
}
return JurisdictionNotificationsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_JurisdictionNotificationsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "JurisdictionNotificationsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ManageAdverseStorageConditionsButton(Properties properties){
ManageAdverseStorageConditionsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManageAdverseStorageConditionsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ManageAdverseStorageConditionsButton).click(ManageAdverseStorageConditionsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManageAdverseStorageConditionsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ManageAdverseStorageConditionsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ManageAdverseStorageConditionsButton(String attributeName, String expectedValue){
if(ManageAdverseStorageConditionsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ManageAdverseStorageConditionsButton(WebDriver driver, Properties properties){
if (getElement_ManageAdverseStorageConditionsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ManageAdverseStorageConditionsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ManageAdverseStorageConditionsButton(driver, properties)==null) return null;
}
ManageAdverseStorageConditionsButton.isDisplayed();
return ManageAdverseStorageConditionsButton;
}

public WebElement verifyEnabled_ManageAdverseStorageConditionsButton(Properties properties) throws Exception {
try{
ManageAdverseStorageConditionsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ManageAdverseStorageConditionsButton.isEnabled()) {
throw new Exception("ManageAdverseStorageConditionsButton is not Enabled");
}
return ManageAdverseStorageConditionsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ManageAdverseStorageConditionsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ManageAdverseStorageConditionsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ManageCountButton(Properties properties){
ManageCountButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManageCountButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ManageCountButton).click(ManageCountButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManageCountButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ManageCountButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ManageCountButton(String attributeName, String expectedValue){
if(ManageCountButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ManageCountButton(WebDriver driver, Properties properties){
if (getElement_ManageCountButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ManageCountButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ManageCountButton(driver, properties)==null) return null;
}
ManageCountButton.isDisplayed();
return ManageCountButton;
}

public WebElement verifyEnabled_ManageCountButton(Properties properties) throws Exception {
try{
ManageCountButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ManageCountButton.isEnabled()) {
throw new Exception("ManageCountButton is not Enabled");
}
return ManageCountButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ManageCountButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ManageCountButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ManagePDRsButton(Properties properties){
ManagePDRsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManagePDRsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ManagePDRsButton).click(ManagePDRsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManagePDRsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ManagePDRsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ManagePDRsButton(String attributeName, String expectedValue){
if(ManagePDRsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ManagePDRsButton(WebDriver driver, Properties properties){
if (getElement_ManagePDRsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ManagePDRsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ManagePDRsButton(driver, properties)==null) return null;
}
ManagePDRsButton.isDisplayed();
return ManagePDRsButton;
}

public WebElement verifyEnabled_ManagePDRsButton(Properties properties) throws Exception {
try{
ManagePDRsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ManagePDRsButton.isEnabled()) {
throw new Exception("ManagePDRsButton is not Enabled");
}
return ManagePDRsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ManagePDRsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ManagePDRsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ManageRequisitionsButton(Properties properties){
ManageRequisitionsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManageRequisitionsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ManageRequisitionsButton).click(ManageRequisitionsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ManageRequisitionsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ManageRequisitionsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ManageRequisitionsButton(String attributeName, String expectedValue){
if(ManageRequisitionsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ManageRequisitionsButton(WebDriver driver, Properties properties){
if (getElement_ManageRequisitionsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ManageRequisitionsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ManageRequisitionsButton(driver, properties)==null) return null;
}
ManageRequisitionsButton.isDisplayed();
return ManageRequisitionsButton;
}

public WebElement verifyEnabled_ManageRequisitionsButton(Properties properties) throws Exception {
try{
ManageRequisitionsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ManageRequisitionsButton.isEnabled()) {
throw new Exception("ManageRequisitionsButton is not Enabled");
}
return ManageRequisitionsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ManageRequisitionsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ManageRequisitionsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_MassRequisitionsButton(Properties properties){
MassRequisitionsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MassRequisitionsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MassRequisitionsButton).click(MassRequisitionsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MassRequisitionsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MassRequisitionsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_MassRequisitionsButton(String attributeName, String expectedValue){
if(MassRequisitionsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MassRequisitionsButton(WebDriver driver, Properties properties){
if (getElement_MassRequisitionsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "MassRequisitionsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MassRequisitionsButton(driver, properties)==null) return null;
}
MassRequisitionsButton.isDisplayed();
return MassRequisitionsButton;
}

public WebElement verifyEnabled_MassRequisitionsButton(Properties properties) throws Exception {
try{
MassRequisitionsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MassRequisitionsButton.isEnabled()) {
throw new Exception("MassRequisitionsButton is not Enabled");
}
return MassRequisitionsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MassRequisitionsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "MassRequisitionsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_MoveInventoryButton(Properties properties){
MoveInventoryButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MoveInventoryButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MoveInventoryButton).click(MoveInventoryButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MoveInventoryButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MoveInventoryButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_MoveInventoryButton(String attributeName, String expectedValue){
if(MoveInventoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MoveInventoryButton(WebDriver driver, Properties properties){
if (getElement_MoveInventoryButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "MoveInventoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MoveInventoryButton(driver, properties)==null) return null;
}
MoveInventoryButton.isDisplayed();
return MoveInventoryButton;
}

public WebElement verifyEnabled_MoveInventoryButton(Properties properties) throws Exception {
try{
MoveInventoryButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MoveInventoryButton.isEnabled()) {
throw new Exception("MoveInventoryButton is not Enabled");
}
return MoveInventoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MoveInventoryButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "MoveInventoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NotificationsButton(Properties properties){
NotificationsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NotificationsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NotificationsButton).click(NotificationsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NotificationsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NotificationsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NotificationsButton(String attributeName, String expectedValue){
if(NotificationsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NotificationsButton(WebDriver driver, Properties properties){
if (getElement_NotificationsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "NotificationsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NotificationsButton(driver, properties)==null) return null;
}
NotificationsButton.isDisplayed();
return NotificationsButton;
}

public WebElement verifyEnabled_NotificationsButton(Properties properties) throws Exception {
try{
NotificationsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NotificationsButton.isEnabled()) {
throw new Exception("NotificationsButton is not Enabled");
}
return NotificationsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NotificationsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "NotificationsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NotificationsExpButton(Properties properties){
NotificationsExpButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NotificationsExpButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NotificationsExpButton).click(NotificationsExpButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NotificationsExpButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NotificationsExpButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NotificationsExpButton(String attributeName, String expectedValue){
if(NotificationsExpButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NotificationsExpButton(WebDriver driver, Properties properties){
if (getElement_NotificationsExpButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "NotificationsExpButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NotificationsExpButton(driver, properties)==null) return null;
}
NotificationsExpButton.isDisplayed();
return NotificationsExpButton;
}

public WebElement verifyEnabled_NotificationsExpButton(Properties properties) throws Exception {
try{
NotificationsExpButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NotificationsExpButton.isEnabled()) {
throw new Exception("NotificationsExpButton is not Enabled");
}
return NotificationsExpButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NotificationsExpButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "NotificationsExpButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_OrderSetButton(Properties properties){
OrderSetButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OrderSetButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OrderSetButton).click(OrderSetButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OrderSetButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OrderSetButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_OrderSetButton(String attributeName, String expectedValue){
if(OrderSetButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OrderSetButton(WebDriver driver, Properties properties){
if (getElement_OrderSetButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "OrderSetButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OrderSetButton(driver, properties)==null) return null;
}
OrderSetButton.isDisplayed();
return OrderSetButton;
}

public WebElement verifyEnabled_OrderSetButton(Properties properties) throws Exception {
try{
OrderSetButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OrderSetButton.isEnabled()) {
throw new Exception("OrderSetButton is not Enabled");
}
return OrderSetButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OrderSetButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "OrderSetButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PhysicalInventoryButton(Properties properties){
PhysicalInventoryButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PhysicalInventoryButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PhysicalInventoryButton).click(PhysicalInventoryButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PhysicalInventoryButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PhysicalInventoryButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PhysicalInventoryButton(String attributeName, String expectedValue){
if(PhysicalInventoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PhysicalInventoryButton(WebDriver driver, Properties properties){
if (getElement_PhysicalInventoryButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "PhysicalInventoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PhysicalInventoryButton(driver, properties)==null) return null;
}
PhysicalInventoryButton.isDisplayed();
return PhysicalInventoryButton;
}

public WebElement verifyEnabled_PhysicalInventoryButton(Properties properties) throws Exception {
try{
PhysicalInventoryButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PhysicalInventoryButton.isEnabled()) {
throw new Exception("PhysicalInventoryButton is not Enabled");
}
return PhysicalInventoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PhysicalInventoryButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "PhysicalInventoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PickPackShipProductButton(Properties properties){
PickPackShipProductButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PickPackShipProductButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PickPackShipProductButton).click(PickPackShipProductButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PickPackShipProductButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PickPackShipProductButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PickPackShipProductButton(String attributeName, String expectedValue){
if(PickPackShipProductButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PickPackShipProductButton(WebDriver driver, Properties properties){
if (getElement_PickPackShipProductButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "PickPackShipProductButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PickPackShipProductButton(driver, properties)==null) return null;
}
PickPackShipProductButton.isDisplayed();
return PickPackShipProductButton;
}

public WebElement verifyEnabled_PickPackShipProductButton(Properties properties) throws Exception {
try{
PickPackShipProductButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PickPackShipProductButton.isEnabled()) {
throw new Exception("PickPackShipProductButton is not Enabled");
}
return PickPackShipProductButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PickPackShipProductButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "PickPackShipProductButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PlanReplenishmentButton(Properties properties){
PlanReplenishmentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PlanReplenishmentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PlanReplenishmentButton).click(PlanReplenishmentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PlanReplenishmentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PlanReplenishmentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PlanReplenishmentButton(String attributeName, String expectedValue){
if(PlanReplenishmentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PlanReplenishmentButton(WebDriver driver, Properties properties){
if (getElement_PlanReplenishmentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "PlanReplenishmentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PlanReplenishmentButton(driver, properties)==null) return null;
}
PlanReplenishmentButton.isDisplayed();
return PlanReplenishmentButton;
}

public WebElement verifyEnabled_PlanReplenishmentButton(Properties properties) throws Exception {
try{
PlanReplenishmentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PlanReplenishmentButton.isEnabled()) {
throw new Exception("PlanReplenishmentButton is not Enabled");
}
return PlanReplenishmentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PlanReplenishmentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "PlanReplenishmentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProcessVarianceReportButton(Properties properties){
ProcessVarianceReportButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProcessVarianceReportButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProcessVarianceReportButton).click(ProcessVarianceReportButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProcessVarianceReportButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProcessVarianceReportButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProcessVarianceReportButton(String attributeName, String expectedValue){
if(ProcessVarianceReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProcessVarianceReportButton(WebDriver driver, Properties properties){
if (getElement_ProcessVarianceReportButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ProcessVarianceReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProcessVarianceReportButton(driver, properties)==null) return null;
}
ProcessVarianceReportButton.isDisplayed();
return ProcessVarianceReportButton;
}

public WebElement verifyEnabled_ProcessVarianceReportButton(Properties properties) throws Exception {
try{
ProcessVarianceReportButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProcessVarianceReportButton.isEnabled()) {
throw new Exception("ProcessVarianceReportButton is not Enabled");
}
return ProcessVarianceReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProcessVarianceReportButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ProcessVarianceReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductDeliveryRequestButton(Properties properties){
ProductDeliveryRequestButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductDeliveryRequestButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductDeliveryRequestButton).click(ProductDeliveryRequestButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductDeliveryRequestButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductDeliveryRequestButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductDeliveryRequestButton(String attributeName, String expectedValue){
if(ProductDeliveryRequestButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductDeliveryRequestButton(WebDriver driver, Properties properties){
if (getElement_ProductDeliveryRequestButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ProductDeliveryRequestButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductDeliveryRequestButton(driver, properties)==null) return null;
}
ProductDeliveryRequestButton.isDisplayed();
return ProductDeliveryRequestButton;
}

public WebElement verifyEnabled_ProductDeliveryRequestButton(Properties properties) throws Exception {
try{
ProductDeliveryRequestButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductDeliveryRequestButton.isEnabled()) {
throw new Exception("ProductDeliveryRequestButton is not Enabled");
}
return ProductDeliveryRequestButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductDeliveryRequestButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ProductDeliveryRequestButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductLotButton(Properties properties){
ProductLotButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductLotButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductLotButton).click(ProductLotButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductLotButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductLotButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductLotButton(String attributeName, String expectedValue){
if(ProductLotButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductLotButton(WebDriver driver, Properties properties){
if (getElement_ProductLotButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ProductLotButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductLotButton(driver, properties)==null) return null;
}
ProductLotButton.isDisplayed();
return ProductLotButton;
}

public WebElement verifyEnabled_ProductLotButton(Properties properties) throws Exception {
try{
ProductLotButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductLotButton.isEnabled()) {
throw new Exception("ProductLotButton is not Enabled");
}
return ProductLotButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductLotButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ProductLotButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductRecallButton(Properties properties){
ProductRecallButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductRecallButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductRecallButton).click(ProductRecallButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductRecallButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductRecallButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductRecallButton(String attributeName, String expectedValue){
if(ProductRecallButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductRecallButton(WebDriver driver, Properties properties){
if (getElement_ProductRecallButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ProductRecallButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductRecallButton(driver, properties)==null) return null;
}
ProductRecallButton.isDisplayed();
return ProductRecallButton;
}

public WebElement verifyEnabled_ProductRecallButton(Properties properties) throws Exception {
try{
ProductRecallButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductRecallButton.isEnabled()) {
throw new Exception("ProductRecallButton is not Enabled");
}
return ProductRecallButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductRecallButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ProductRecallButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductRequisitionsButton(Properties properties){
ProductRequisitionsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductRequisitionsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductRequisitionsButton).click(ProductRequisitionsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductRequisitionsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductRequisitionsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductRequisitionsButton(String attributeName, String expectedValue){
if(ProductRequisitionsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductRequisitionsButton(WebDriver driver, Properties properties){
if (getElement_ProductRequisitionsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ProductRequisitionsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductRequisitionsButton(driver, properties)==null) return null;
}
ProductRequisitionsButton.isDisplayed();
return ProductRequisitionsButton;
}

public WebElement verifyEnabled_ProductRequisitionsButton(Properties properties) throws Exception {
try{
ProductRequisitionsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductRequisitionsButton.isEnabled()) {
throw new Exception("ProductRequisitionsButton is not Enabled");
}
return ProductRequisitionsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductRequisitionsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ProductRequisitionsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductReturnsFromExternalButton(Properties properties){
ProductReturnsFromExternalButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsFromExternalButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductReturnsFromExternalButton).click(ProductReturnsFromExternalButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsFromExternalButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductReturnsFromExternalButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductReturnsFromExternalButton(String attributeName, String expectedValue){
if(ProductReturnsFromExternalButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductReturnsFromExternalButton(WebDriver driver, Properties properties){
if (getElement_ProductReturnsFromExternalButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ProductReturnsFromExternalButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductReturnsFromExternalButton(driver, properties)==null) return null;
}
ProductReturnsFromExternalButton.isDisplayed();
return ProductReturnsFromExternalButton;
}

public WebElement verifyEnabled_ProductReturnsFromExternalButton(Properties properties) throws Exception {
try{
ProductReturnsFromExternalButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductReturnsFromExternalButton.isEnabled()) {
throw new Exception("ProductReturnsFromExternalButton is not Enabled");
}
return ProductReturnsFromExternalButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductReturnsFromExternalButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ProductReturnsFromExternalButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductReturnsFromExternalManageReturnButton(Properties properties){
ProductReturnsFromExternalManageReturnButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsFromExternalManageReturnButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductReturnsFromExternalManageReturnButton).click(ProductReturnsFromExternalManageReturnButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsFromExternalManageReturnButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductReturnsFromExternalManageReturnButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductReturnsFromExternalManageReturnButton(String attributeName, String expectedValue){
if(ProductReturnsFromExternalManageReturnButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductReturnsFromExternalManageReturnButton(WebDriver driver, Properties properties){
if (getElement_ProductReturnsFromExternalManageReturnButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ProductReturnsFromExternalManageReturnButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductReturnsFromExternalManageReturnButton(driver, properties)==null) return null;
}
ProductReturnsFromExternalManageReturnButton.isDisplayed();
return ProductReturnsFromExternalManageReturnButton;
}

public WebElement verifyEnabled_ProductReturnsFromExternalManageReturnButton(Properties properties) throws Exception {
try{
ProductReturnsFromExternalManageReturnButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductReturnsFromExternalManageReturnButton.isEnabled()) {
throw new Exception("ProductReturnsFromExternalManageReturnButton is not Enabled");
}
return ProductReturnsFromExternalManageReturnButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductReturnsFromExternalManageReturnButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ProductReturnsFromExternalManageReturnButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductReturnsFromExternalReceiveProductButton(Properties properties){
ProductReturnsFromExternalReceiveProductButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsFromExternalReceiveProductButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductReturnsFromExternalReceiveProductButton).click(ProductReturnsFromExternalReceiveProductButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsFromExternalReceiveProductButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductReturnsFromExternalReceiveProductButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductReturnsFromExternalReceiveProductButton(String attributeName, String expectedValue){
if(ProductReturnsFromExternalReceiveProductButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductReturnsFromExternalReceiveProductButton(WebDriver driver, Properties properties){
if (getElement_ProductReturnsFromExternalReceiveProductButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ProductReturnsFromExternalReceiveProductButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductReturnsFromExternalReceiveProductButton(driver, properties)==null) return null;
}
ProductReturnsFromExternalReceiveProductButton.isDisplayed();
return ProductReturnsFromExternalReceiveProductButton;
}

public WebElement verifyEnabled_ProductReturnsFromExternalReceiveProductButton(Properties properties) throws Exception {
try{
ProductReturnsFromExternalReceiveProductButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductReturnsFromExternalReceiveProductButton.isEnabled()) {
throw new Exception("ProductReturnsFromExternalReceiveProductButton is not Enabled");
}
return ProductReturnsFromExternalReceiveProductButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductReturnsFromExternalReceiveProductButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ProductReturnsFromExternalReceiveProductButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductReturnsToHPButton(Properties properties){
ProductReturnsToHPButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsToHPButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductReturnsToHPButton).click(ProductReturnsToHPButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsToHPButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductReturnsToHPButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductReturnsToHPButton(String attributeName, String expectedValue){
if(ProductReturnsToHPButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductReturnsToHPButton(WebDriver driver, Properties properties){
if (getElement_ProductReturnsToHPButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ProductReturnsToHPButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductReturnsToHPButton(driver, properties)==null) return null;
}
ProductReturnsToHPButton.isDisplayed();
return ProductReturnsToHPButton;
}

public WebElement verifyEnabled_ProductReturnsToHPButton(Properties properties) throws Exception {
try{
ProductReturnsToHPButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductReturnsToHPButton.isEnabled()) {
throw new Exception("ProductReturnsToHPButton is not Enabled");
}
return ProductReturnsToHPButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductReturnsToHPButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ProductReturnsToHPButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductReturnsToSupplierButton(Properties properties){
ProductReturnsToSupplierButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsToSupplierButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductReturnsToSupplierButton).click(ProductReturnsToSupplierButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsToSupplierButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductReturnsToSupplierButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductReturnsToSupplierButton(String attributeName, String expectedValue){
if(ProductReturnsToSupplierButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductReturnsToSupplierButton(WebDriver driver, Properties properties){
if (getElement_ProductReturnsToSupplierButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ProductReturnsToSupplierButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductReturnsToSupplierButton(driver, properties)==null) return null;
}
ProductReturnsToSupplierButton.isDisplayed();
return ProductReturnsToSupplierButton;
}

public WebElement verifyEnabled_ProductReturnsToSupplierButton(Properties properties) throws Exception {
try{
ProductReturnsToSupplierButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductReturnsToSupplierButton.isEnabled()) {
throw new Exception("ProductReturnsToSupplierButton is not Enabled");
}
return ProductReturnsToSupplierButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductReturnsToSupplierButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ProductReturnsToSupplierButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductReturnsToSupplierManageReturnButton(Properties properties){
ProductReturnsToSupplierManageReturnButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsToSupplierManageReturnButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductReturnsToSupplierManageReturnButton).click(ProductReturnsToSupplierManageReturnButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsToSupplierManageReturnButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductReturnsToSupplierManageReturnButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductReturnsToSupplierManageReturnButton(String attributeName, String expectedValue){
if(ProductReturnsToSupplierManageReturnButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductReturnsToSupplierManageReturnButton(WebDriver driver, Properties properties){
if (getElement_ProductReturnsToSupplierManageReturnButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ProductReturnsToSupplierManageReturnButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductReturnsToSupplierManageReturnButton(driver, properties)==null) return null;
}
ProductReturnsToSupplierManageReturnButton.isDisplayed();
return ProductReturnsToSupplierManageReturnButton;
}

public WebElement verifyEnabled_ProductReturnsToSupplierManageReturnButton(Properties properties) throws Exception {
try{
ProductReturnsToSupplierManageReturnButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductReturnsToSupplierManageReturnButton.isEnabled()) {
throw new Exception("ProductReturnsToSupplierManageReturnButton is not Enabled");
}
return ProductReturnsToSupplierManageReturnButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductReturnsToSupplierManageReturnButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ProductReturnsToSupplierManageReturnButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProductReturnsToSupplierPickPackShipButton(Properties properties){
ProductReturnsToSupplierPickPackShipButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsToSupplierPickPackShipButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductReturnsToSupplierPickPackShipButton).click(ProductReturnsToSupplierPickPackShipButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductReturnsToSupplierPickPackShipButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProductReturnsToSupplierPickPackShipButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProductReturnsToSupplierPickPackShipButton(String attributeName, String expectedValue){
if(ProductReturnsToSupplierPickPackShipButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductReturnsToSupplierPickPackShipButton(WebDriver driver, Properties properties){
if (getElement_ProductReturnsToSupplierPickPackShipButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ProductReturnsToSupplierPickPackShipButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductReturnsToSupplierPickPackShipButton(driver, properties)==null) return null;
}
ProductReturnsToSupplierPickPackShipButton.isDisplayed();
return ProductReturnsToSupplierPickPackShipButton;
}

public WebElement verifyEnabled_ProductReturnsToSupplierPickPackShipButton(Properties properties) throws Exception {
try{
ProductReturnsToSupplierPickPackShipButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductReturnsToSupplierPickPackShipButton.isEnabled()) {
throw new Exception("ProductReturnsToSupplierPickPackShipButton is not Enabled");
}
return ProductReturnsToSupplierPickPackShipButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductReturnsToSupplierPickPackShipButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ProductReturnsToSupplierPickPackShipButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ProgramButton(Properties properties){
ProgramButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProgramButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProgramButton).click(ProgramButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProgramButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProgramButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProgramButton(String attributeName, String expectedValue){
if(ProgramButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProgramButton(WebDriver driver, Properties properties){
if (getElement_ProgramButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ProgramButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProgramButton(driver, properties)==null) return null;
}
ProgramButton.isDisplayed();
return ProgramButton;
}

public WebElement verifyEnabled_ProgramButton(Properties properties) throws Exception {
try{
ProgramButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProgramButton.isEnabled()) {
throw new Exception("ProgramButton is not Enabled");
}
return ProgramButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProgramButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ProgramButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReceivePDRProductButton(Properties properties){
ReceivePDRProductButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReceivePDRProductButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReceivePDRProductButton).click(ReceivePDRProductButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReceivePDRProductButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReceivePDRProductButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReceivePDRProductButton(String attributeName, String expectedValue){
if(ReceivePDRProductButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReceivePDRProductButton(WebDriver driver, Properties properties){
if (getElement_ReceivePDRProductButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ReceivePDRProductButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReceivePDRProductButton(driver, properties)==null) return null;
}
ReceivePDRProductButton.isDisplayed();
return ReceivePDRProductButton;
}

public WebElement verifyEnabled_ReceivePDRProductButton(Properties properties) throws Exception {
try{
ReceivePDRProductButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReceivePDRProductButton.isEnabled()) {
throw new Exception("ReceivePDRProductButton is not Enabled");
}
return ReceivePDRProductButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReceivePDRProductButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ReceivePDRProductButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReceiveReqProductButton(Properties properties){
ReceiveReqProductButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReceiveReqProductButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReceiveReqProductButton).click(ReceiveReqProductButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReceiveReqProductButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReceiveReqProductButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReceiveReqProductButton(String attributeName, String expectedValue){
if(ReceiveReqProductButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReceiveReqProductButton(WebDriver driver, Properties properties){
if (getElement_ReceiveReqProductButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ReceiveReqProductButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReceiveReqProductButton(driver, properties)==null) return null;
}
ReceiveReqProductButton.isDisplayed();
return ReceiveReqProductButton;
}

public WebElement verifyEnabled_ReceiveReqProductButton(Properties properties) throws Exception {
try{
ReceiveReqProductButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReceiveReqProductButton.isEnabled()) {
throw new Exception("ReceiveReqProductButton is not Enabled");
}
return ReceiveReqProductButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReceiveReqProductButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ReceiveReqProductButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReportingAndAnalysisAllButton(Properties properties){
ReportingAndAnalysisAllButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportingAndAnalysisAllButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportingAndAnalysisAllButton).click(ReportingAndAnalysisAllButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportingAndAnalysisAllButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReportingAndAnalysisAllButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReportingAndAnalysisAllButton(String attributeName, String expectedValue){
if(ReportingAndAnalysisAllButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportingAndAnalysisAllButton(WebDriver driver, Properties properties){
if (getElement_ReportingAndAnalysisAllButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ReportingAndAnalysisAllButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReportingAndAnalysisAllButton(driver, properties)==null) return null;
}
ReportingAndAnalysisAllButton.isDisplayed();
return ReportingAndAnalysisAllButton;
}

public WebElement verifyEnabled_ReportingAndAnalysisAllButton(Properties properties) throws Exception {
try{
ReportingAndAnalysisAllButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReportingAndAnalysisAllButton.isEnabled()) {
throw new Exception("ReportingAndAnalysisAllButton is not Enabled");
}
return ReportingAndAnalysisAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportingAndAnalysisAllButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ReportingAndAnalysisAllButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReportingAndAnalysisButton(Properties properties){
ReportingAndAnalysisButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportingAndAnalysisButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportingAndAnalysisButton).click(ReportingAndAnalysisButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportingAndAnalysisButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReportingAndAnalysisButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReportingAndAnalysisButton(String attributeName, String expectedValue){
if(ReportingAndAnalysisButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportingAndAnalysisButton(WebDriver driver, Properties properties){
if (getElement_ReportingAndAnalysisButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ReportingAndAnalysisButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReportingAndAnalysisButton(driver, properties)==null) return null;
}
ReportingAndAnalysisButton.isDisplayed();
return ReportingAndAnalysisButton;
}

public WebElement verifyEnabled_ReportingAndAnalysisButton(Properties properties) throws Exception {
try{
ReportingAndAnalysisButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReportingAndAnalysisButton.isEnabled()) {
throw new Exception("ReportingAndAnalysisButton is not Enabled");
}
return ReportingAndAnalysisButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportingAndAnalysisButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ReportingAndAnalysisButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReportingAndAnalysisExpButton(Properties properties){
ReportingAndAnalysisExpButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportingAndAnalysisExpButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportingAndAnalysisExpButton).click(ReportingAndAnalysisExpButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportingAndAnalysisExpButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReportingAndAnalysisExpButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReportingAndAnalysisExpButton(String attributeName, String expectedValue){
if(ReportingAndAnalysisExpButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportingAndAnalysisExpButton(WebDriver driver, Properties properties){
if (getElement_ReportingAndAnalysisExpButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ReportingAndAnalysisExpButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReportingAndAnalysisExpButton(driver, properties)==null) return null;
}
ReportingAndAnalysisExpButton.isDisplayed();
return ReportingAndAnalysisExpButton;
}

public WebElement verifyEnabled_ReportingAndAnalysisExpButton(Properties properties) throws Exception {
try{
ReportingAndAnalysisExpButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReportingAndAnalysisExpButton.isEnabled()) {
throw new Exception("ReportingAndAnalysisExpButton is not Enabled");
}
return ReportingAndAnalysisExpButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportingAndAnalysisExpButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ReportingAndAnalysisExpButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReportingAndAnalysis31Button(Properties properties){
ReportingAndAnalysis31Button.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportingAndAnalysis31Button_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportingAndAnalysis31Button).click(ReportingAndAnalysis31Button).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportingAndAnalysis31Button_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReportingAndAnalysis31Button);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReportingAndAnalysis31Button(String attributeName, String expectedValue){
if(ReportingAndAnalysis31Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportingAndAnalysis31Button(WebDriver driver, Properties properties){
if (getElement_ReportingAndAnalysis31Button(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ReportingAndAnalysis31Button");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReportingAndAnalysis31Button(driver, properties)==null) return null;
}
ReportingAndAnalysis31Button.isDisplayed();
return ReportingAndAnalysis31Button;
}

public WebElement verifyEnabled_ReportingAndAnalysis31Button(Properties properties) throws Exception {
try{
ReportingAndAnalysis31Button.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReportingAndAnalysis31Button.isEnabled()) {
throw new Exception("ReportingAndAnalysis31Button is not Enabled");
}
return ReportingAndAnalysis31Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportingAndAnalysis31Button(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ReportingAndAnalysis31Button");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReportsButton(Properties properties){
ReportsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportsButton).click(ReportsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReportsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReportsButton(String attributeName, String expectedValue){
if(ReportsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportsButton(WebDriver driver, Properties properties){
if (getElement_ReportsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ReportsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReportsButton(driver, properties)==null) return null;
}
ReportsButton.isDisplayed();
return ReportsButton;
}

public WebElement verifyEnabled_ReportsButton(Properties properties) throws Exception {
try{
ReportsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReportsButton.isEnabled()) {
throw new Exception("ReportsButton is not Enabled");
}
return ReportsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ReportsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_Reports31Button(Properties properties){
Reports31Button.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Reports31Button_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(Reports31Button).click(Reports31Button).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_Reports31Button_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Reports31Button);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_Reports31Button(String attributeName, String expectedValue){
if(Reports31Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Reports31Button(WebDriver driver, Properties properties){
if (getElement_Reports31Button(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "Reports31Button");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Reports31Button(driver, properties)==null) return null;
}
Reports31Button.isDisplayed();
return Reports31Button;
}

public WebElement verifyEnabled_Reports31Button(Properties properties) throws Exception {
try{
Reports31Button.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Reports31Button.isEnabled()) {
throw new Exception("Reports31Button is not Enabled");
}
return Reports31Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Reports31Button(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "Reports31Button");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReturnsToHPApproveButton(Properties properties){
ReturnsToHPApproveButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnsToHPApproveButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnsToHPApproveButton).click(ReturnsToHPApproveButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnsToHPApproveButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnsToHPApproveButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReturnsToHPApproveButton(String attributeName, String expectedValue){
if(ReturnsToHPApproveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnsToHPApproveButton(WebDriver driver, Properties properties){
if (getElement_ReturnsToHPApproveButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ReturnsToHPApproveButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReturnsToHPApproveButton(driver, properties)==null) return null;
}
ReturnsToHPApproveButton.isDisplayed();
return ReturnsToHPApproveButton;
}

public WebElement verifyEnabled_ReturnsToHPApproveButton(Properties properties) throws Exception {
try{
ReturnsToHPApproveButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReturnsToHPApproveButton.isEnabled()) {
throw new Exception("ReturnsToHPApproveButton is not Enabled");
}
return ReturnsToHPApproveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnsToHPApproveButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ReturnsToHPApproveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReturnsToHPManageReturnButton(Properties properties){
ReturnsToHPManageReturnButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnsToHPManageReturnButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnsToHPManageReturnButton).click(ReturnsToHPManageReturnButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnsToHPManageReturnButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnsToHPManageReturnButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReturnsToHPManageReturnButton(String attributeName, String expectedValue){
if(ReturnsToHPManageReturnButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnsToHPManageReturnButton(WebDriver driver, Properties properties){
if (getElement_ReturnsToHPManageReturnButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ReturnsToHPManageReturnButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReturnsToHPManageReturnButton(driver, properties)==null) return null;
}
ReturnsToHPManageReturnButton.isDisplayed();
return ReturnsToHPManageReturnButton;
}

public WebElement verifyEnabled_ReturnsToHPManageReturnButton(Properties properties) throws Exception {
try{
ReturnsToHPManageReturnButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReturnsToHPManageReturnButton.isEnabled()) {
throw new Exception("ReturnsToHPManageReturnButton is not Enabled");
}
return ReturnsToHPManageReturnButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnsToHPManageReturnButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ReturnsToHPManageReturnButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReturnsToHPPickPackShipButton(Properties properties){
ReturnsToHPPickPackShipButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnsToHPPickPackShipButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnsToHPPickPackShipButton).click(ReturnsToHPPickPackShipButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnsToHPPickPackShipButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnsToHPPickPackShipButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReturnsToHPPickPackShipButton(String attributeName, String expectedValue){
if(ReturnsToHPPickPackShipButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnsToHPPickPackShipButton(WebDriver driver, Properties properties){
if (getElement_ReturnsToHPPickPackShipButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ReturnsToHPPickPackShipButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReturnsToHPPickPackShipButton(driver, properties)==null) return null;
}
ReturnsToHPPickPackShipButton.isDisplayed();
return ReturnsToHPPickPackShipButton;
}

public WebElement verifyEnabled_ReturnsToHPPickPackShipButton(Properties properties) throws Exception {
try{
ReturnsToHPPickPackShipButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReturnsToHPPickPackShipButton.isEnabled()) {
throw new Exception("ReturnsToHPPickPackShipButton is not Enabled");
}
return ReturnsToHPPickPackShipButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnsToHPPickPackShipButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ReturnsToHPPickPackShipButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReturnsToHPReceiveProductButton(Properties properties){
ReturnsToHPReceiveProductButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnsToHPReceiveProductButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnsToHPReceiveProductButton).click(ReturnsToHPReceiveProductButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnsToHPReceiveProductButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnsToHPReceiveProductButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReturnsToHPReceiveProductButton(String attributeName, String expectedValue){
if(ReturnsToHPReceiveProductButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnsToHPReceiveProductButton(WebDriver driver, Properties properties){
if (getElement_ReturnsToHPReceiveProductButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ReturnsToHPReceiveProductButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReturnsToHPReceiveProductButton(driver, properties)==null) return null;
}
ReturnsToHPReceiveProductButton.isDisplayed();
return ReturnsToHPReceiveProductButton;
}

public WebElement verifyEnabled_ReturnsToHPReceiveProductButton(Properties properties) throws Exception {
try{
ReturnsToHPReceiveProductButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReturnsToHPReceiveProductButton.isEnabled()) {
throw new Exception("ReturnsToHPReceiveProductButton is not Enabled");
}
return ReturnsToHPReceiveProductButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnsToHPReceiveProductButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ReturnsToHPReceiveProductButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SearchJNsButton(Properties properties){
SearchJNsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchJNsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchJNsButton).click(SearchJNsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchJNsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchJNsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchJNsButton(String attributeName, String expectedValue){
if(SearchJNsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchJNsButton(WebDriver driver, Properties properties){
if (getElement_SearchJNsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "SearchJNsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchJNsButton(driver, properties)==null) return null;
}
SearchJNsButton.isDisplayed();
return SearchJNsButton;
}

public WebElement verifyEnabled_SearchJNsButton(Properties properties) throws Exception {
try{
SearchJNsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchJNsButton.isEnabled()) {
throw new Exception("SearchJNsButton is not Enabled");
}
return SearchJNsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchJNsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "SearchJNsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SupplierButton(Properties properties){
SupplierButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SupplierButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SupplierButton).click(SupplierButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SupplierButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SupplierButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SupplierButton(String attributeName, String expectedValue){
if(SupplierButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SupplierButton(WebDriver driver, Properties properties){
if (getElement_SupplierButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "SupplierButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SupplierButton(driver, properties)==null) return null;
}
SupplierButton.isDisplayed();
return SupplierButton;
}

public WebElement verifyEnabled_SupplierButton(Properties properties) throws Exception {
try{
SupplierButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SupplierButton.isEnabled()) {
throw new Exception("SupplierButton is not Enabled");
}
return SupplierButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SupplierButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "SupplierButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SupplierPurchaseRequisitionsButton(Properties properties){
SupplierPurchaseRequisitionsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SupplierPurchaseRequisitionsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SupplierPurchaseRequisitionsButton).click(SupplierPurchaseRequisitionsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SupplierPurchaseRequisitionsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SupplierPurchaseRequisitionsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SupplierPurchaseRequisitionsButton(String attributeName, String expectedValue){
if(SupplierPurchaseRequisitionsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SupplierPurchaseRequisitionsButton(WebDriver driver, Properties properties){
if (getElement_SupplierPurchaseRequisitionsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "SupplierPurchaseRequisitionsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SupplierPurchaseRequisitionsButton(driver, properties)==null) return null;
}
SupplierPurchaseRequisitionsButton.isDisplayed();
return SupplierPurchaseRequisitionsButton;
}

public WebElement verifyEnabled_SupplierPurchaseRequisitionsButton(Properties properties) throws Exception {
try{
SupplierPurchaseRequisitionsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SupplierPurchaseRequisitionsButton.isEnabled()) {
throw new Exception("SupplierPurchaseRequisitionsButton is not Enabled");
}
return SupplierPurchaseRequisitionsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SupplierPurchaseRequisitionsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "SupplierPurchaseRequisitionsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ViewDraftJNsButton(Properties properties){
ViewDraftJNsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewDraftJNsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ViewDraftJNsButton).click(ViewDraftJNsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewDraftJNsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewDraftJNsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewDraftJNsButton(String attributeName, String expectedValue){
if(ViewDraftJNsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewDraftJNsButton(WebDriver driver, Properties properties){
if (getElement_ViewDraftJNsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ViewDraftJNsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ViewDraftJNsButton(driver, properties)==null) return null;
}
ViewDraftJNsButton.isDisplayed();
return ViewDraftJNsButton;
}

public WebElement verifyEnabled_ViewDraftJNsButton(Properties properties) throws Exception {
try{
ViewDraftJNsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ViewDraftJNsButton.isEnabled()) {
throw new Exception("ViewDraftJNsButton is not Enabled");
}
return ViewDraftJNsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ViewDraftJNsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ViewDraftJNsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ViewInventoryButton(Properties properties){
ViewInventoryButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewInventoryButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ViewInventoryButton).click(ViewInventoryButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewInventoryButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewInventoryButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewInventoryButton(String attributeName, String expectedValue){
if(ViewInventoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewInventoryButton(WebDriver driver, Properties properties){
if (getElement_ViewInventoryButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ViewInventoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ViewInventoryButton(driver, properties)==null) return null;
}
ViewInventoryButton.isDisplayed();
return ViewInventoryButton;
}

public WebElement verifyEnabled_ViewInventoryButton(Properties properties) throws Exception {
try{
ViewInventoryButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ViewInventoryButton.isEnabled()) {
throw new Exception("ViewInventoryButton is not Enabled");
}
return ViewInventoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ViewInventoryButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ViewInventoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ViewPostedJNButton(Properties properties){
ViewPostedJNButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewPostedJNButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ViewPostedJNButton).click(ViewPostedJNButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewPostedJNButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewPostedJNButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewPostedJNButton(String attributeName, String expectedValue){
if(ViewPostedJNButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewPostedJNButton(WebDriver driver, Properties properties){
if (getElement_ViewPostedJNButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ViewPostedJNButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ViewPostedJNButton(driver, properties)==null) return null;
}
ViewPostedJNButton.isDisplayed();
return ViewPostedJNButton;
}

public WebElement verifyEnabled_ViewPostedJNButton(Properties properties) throws Exception {
try{
ViewPostedJNButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ViewPostedJNButton.isEnabled()) {
throw new Exception("ViewPostedJNButton is not Enabled");
}
return ViewPostedJNButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ViewPostedJNButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ViewPostedJNButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ViewRecallButton(Properties properties){
ViewRecallButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewRecallButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ViewRecallButton).click(ViewRecallButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewRecallButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewRecallButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewRecallButton(String attributeName, String expectedValue){
if(ViewRecallButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewRecallButton(WebDriver driver, Properties properties){
if (getElement_ViewRecallButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "ViewRecallButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ViewRecallButton(driver, properties)==null) return null;
}
ViewRecallButton.isDisplayed();
return ViewRecallButton;
}

public WebElement verifyEnabled_ViewRecallButton(Properties properties) throws Exception {
try{
ViewRecallButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ViewRecallButton.isEnabled()) {
throw new Exception("ViewRecallButton is not Enabled");
}
return ViewRecallButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ViewRecallButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "ViewRecallButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_WorkgroupsButton(Properties properties){
WorkgroupsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WorkgroupsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WorkgroupsButton).click(WorkgroupsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WorkgroupsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", WorkgroupsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_WorkgroupsButton(String attributeName, String expectedValue){
if(WorkgroupsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_WorkgroupsButton(WebDriver driver, Properties properties){
if (getElement_WorkgroupsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INVPage.PAGE, "WorkgroupsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_WorkgroupsButton(driver, properties)==null) return null;
}
WorkgroupsButton.isDisplayed();
return WorkgroupsButton;
}

public WebElement verifyEnabled_WorkgroupsButton(Properties properties) throws Exception {
try{
WorkgroupsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!WorkgroupsButton.isEnabled()) {
throw new Exception("WorkgroupsButton is not Enabled");
}
return WorkgroupsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_WorkgroupsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INVPage.PAGE, "WorkgroupsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INVPage [InventoryMaintenanceAllButton]";
if (verifyPresent_InventoryMaintenanceAllButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [InventoryReplenishmentAllButton]";
if (verifyPresent_InventoryReplenishmentAllButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [InventorySetupAllButton]";
if (verifyPresent_InventorySetupAllButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INVPage [ReportingAndAnalysisAllButton]";
if (verifyPresent_ReportingAndAnalysisAllButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
