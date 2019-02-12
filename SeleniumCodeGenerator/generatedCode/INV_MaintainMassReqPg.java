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

public class INV_MaintainMassReqPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_MaintainMassReqPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_MaintainMassReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MaintainMassRequisitionLabel")
private WebElement MaintainMassRequisitionLabel;
private String defaultvalue_MaintainMassRequisitionLabel = "* Maintain Mass Requisition";
public String defaultvalue_MaintainMassRequisitionLabel (){
return defaultvalue_MaintainMassRequisitionLabel;
}


@SearchWith (inPage = INV_MaintainMassReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReplenishmentHPTextBox")
private WebElement ReplenishmentHPTextBox;

@SearchWith (inPage = INV_MaintainMassReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReplenishmentHPSearchLink")
private WebElement ReplenishmentHPSearchLink;

@SearchWith (inPage = INV_MaintainMassReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequisitionUpdateTableLabel")
private WebElement RequisitionUpdateTableLabel;
private String defaultvalue_RequisitionUpdateTableLabel = "Requisition Update Table";
public String defaultvalue_RequisitionUpdateTableLabel (){
return defaultvalue_RequisitionUpdateTableLabel;
}


@SearchWith (inPage = INV_MaintainMassReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddCatalogueItemButton")
private WebElement AddCatalogueItemButton;

@SearchWith (inPage = INV_MaintainMassReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddHPButton")
private WebElement AddHPButton;

@SearchWith (inPage = INV_MaintainMassReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequisitionSummaryTableLabel")
private WebElement RequisitionSummaryTableLabel;
private String defaultvalue_RequisitionSummaryTableLabel = "Mass Requisition Summary";
public String defaultvalue_RequisitionSummaryTableLabel (){
return defaultvalue_RequisitionSummaryTableLabel;
}


@SearchWith (inPage = INV_MaintainMassReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReqSaveButton")
private WebElement ReqSaveButton;

@SearchWith (inPage = INV_MaintainMassReqPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReqCancelButton")
private WebElement ReqCancelButton;

public void click_MaintainMassRequisitionLabel(Properties properties){
MaintainMassRequisitionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MaintainMassRequisitionLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MaintainMassRequisitionLabel).click(MaintainMassRequisitionLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MaintainMassRequisitionLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MaintainMassRequisitionLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_MaintainMassRequisitionLabel(){
return MaintainMassRequisitionLabel.getText();
}

public void assertText_MaintainMassRequisitionLabel(String expectedValue){
Assert.assertEquals(expectedValue, MaintainMassRequisitionLabel.getText());
}

public boolean verifyText_MaintainMassRequisitionLabel(String expectedValue){
if(MaintainMassRequisitionLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MaintainMassRequisitionLabel(String attributeName, String expectedValue){
if(MaintainMassRequisitionLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MaintainMassRequisitionLabel(WebDriver driver, Properties properties){
if (getElement_MaintainMassRequisitionLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MaintainMassReqPg.PAGE, "MaintainMassRequisitionLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MaintainMassRequisitionLabel(driver, properties)==null) return null;
}
MaintainMassRequisitionLabel.isDisplayed();
return MaintainMassRequisitionLabel;
}

public WebElement verifyEnabled_MaintainMassRequisitionLabel(Properties properties) throws Exception {
try{
MaintainMassRequisitionLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MaintainMassRequisitionLabel.isEnabled()) {
throw new Exception("MaintainMassRequisitionLabel is not Enabled");
}
return MaintainMassRequisitionLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MaintainMassRequisitionLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MaintainMassReqPg.PAGE, "MaintainMassRequisitionLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MaintainMassRequisitionLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MaintainMassRequisitionLabel).perform();
MaintainMassRequisitionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ReplenishmentHPTextBox(String expectedValue, long millis) throws Exception {
ReplenishmentHPTextBox.clear();
if(expectedValue.trim().length()>0){
ReplenishmentHPTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ReplenishmentHPTextBox(Properties properties){
ReplenishmentHPTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReplenishmentHPTextBox(Properties properties){
ReplenishmentHPTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReplenishmentHPTextBox(){
return ReplenishmentHPTextBox.getAttribute("value");
}

public void assertText_ReplenishmentHPTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ReplenishmentHPTextBox.getText());
}

public boolean verifyText_ReplenishmentHPTextBox(String expectedValue){
if(ReplenishmentHPTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReplenishmentHPTextBox(String attributeName, String expectedValue){
if(ReplenishmentHPTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReplenishmentHPTextBox(WebDriver driver, Properties properties){
if (getElement_ReplenishmentHPTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MaintainMassReqPg.PAGE, "ReplenishmentHPTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReplenishmentHPTextBox(driver, properties)==null) return null;
}
ReplenishmentHPTextBox.isDisplayed();
return ReplenishmentHPTextBox;
}

public WebElement verifyEnabled_ReplenishmentHPTextBox(Properties properties) throws Exception {
try{
ReplenishmentHPTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReplenishmentHPTextBox.isEnabled()) {
throw new Exception("ReplenishmentHPTextBox is not Enabled");
}
return ReplenishmentHPTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReplenishmentHPTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MaintainMassReqPg.PAGE, "ReplenishmentHPTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReplenishmentHPTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReplenishmentHPTextBox).perform();
ReplenishmentHPTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReplenishmentHPSearchLink(Properties properties){
ReplenishmentHPSearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReplenishmentHPSearchLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReplenishmentHPSearchLink).click(ReplenishmentHPSearchLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReplenishmentHPSearchLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReplenishmentHPSearchLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReplenishmentHPSearchLink(){
return ReplenishmentHPSearchLink.getText();
}

public void assertText_ReplenishmentHPSearchLink(String expectedValue){
Assert.assertEquals(expectedValue, ReplenishmentHPSearchLink.getText());
}

public boolean verifyText_ReplenishmentHPSearchLink(String expectedValue){
if(ReplenishmentHPSearchLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReplenishmentHPSearchLink(String attributeName, String expectedValue){
if(ReplenishmentHPSearchLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReplenishmentHPSearchLink(WebDriver driver, Properties properties){
if (getElement_ReplenishmentHPSearchLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MaintainMassReqPg.PAGE, "ReplenishmentHPSearchLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReplenishmentHPSearchLink(driver, properties)==null) return null;
}
ReplenishmentHPSearchLink.isDisplayed();
return ReplenishmentHPSearchLink;
}

public WebElement verifyEnabled_ReplenishmentHPSearchLink(Properties properties) throws Exception {
try{
ReplenishmentHPSearchLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReplenishmentHPSearchLink.isEnabled()) {
throw new Exception("ReplenishmentHPSearchLink is not Enabled");
}
return ReplenishmentHPSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReplenishmentHPSearchLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MaintainMassReqPg.PAGE, "ReplenishmentHPSearchLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReplenishmentHPSearchLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReplenishmentHPSearchLink).perform();
ReplenishmentHPSearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionUpdateTableLabel(Properties properties){
RequisitionUpdateTableLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionUpdateTableLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionUpdateTableLabel).click(RequisitionUpdateTableLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionUpdateTableLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RequisitionUpdateTableLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RequisitionUpdateTableLabel(){
return RequisitionUpdateTableLabel.getText();
}

public void assertText_RequisitionUpdateTableLabel(String expectedValue){
Assert.assertEquals(expectedValue, RequisitionUpdateTableLabel.getText());
}

public boolean verifyText_RequisitionUpdateTableLabel(String expectedValue){
if(RequisitionUpdateTableLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequisitionUpdateTableLabel(String attributeName, String expectedValue){
if(RequisitionUpdateTableLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequisitionUpdateTableLabel(WebDriver driver, Properties properties){
if (getElement_RequisitionUpdateTableLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MaintainMassReqPg.PAGE, "RequisitionUpdateTableLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RequisitionUpdateTableLabel(driver, properties)==null) return null;
}
RequisitionUpdateTableLabel.isDisplayed();
return RequisitionUpdateTableLabel;
}

public WebElement verifyEnabled_RequisitionUpdateTableLabel(Properties properties) throws Exception {
try{
RequisitionUpdateTableLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RequisitionUpdateTableLabel.isEnabled()) {
throw new Exception("RequisitionUpdateTableLabel is not Enabled");
}
return RequisitionUpdateTableLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequisitionUpdateTableLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MaintainMassReqPg.PAGE, "RequisitionUpdateTableLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequisitionUpdateTableLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionUpdateTableLabel).perform();
RequisitionUpdateTableLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddCatalogueItemButton(Properties properties){
AddCatalogueItemButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddCatalogueItemButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddCatalogueItemButton).click(AddCatalogueItemButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddCatalogueItemButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddCatalogueItemButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddCatalogueItemButton(String attributeName, String expectedValue){
if(AddCatalogueItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddCatalogueItemButton(WebDriver driver, Properties properties){
if (getElement_AddCatalogueItemButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MaintainMassReqPg.PAGE, "AddCatalogueItemButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddCatalogueItemButton(driver, properties)==null) return null;
}
AddCatalogueItemButton.isDisplayed();
return AddCatalogueItemButton;
}

public WebElement verifyEnabled_AddCatalogueItemButton(Properties properties) throws Exception {
try{
AddCatalogueItemButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddCatalogueItemButton.isEnabled()) {
throw new Exception("AddCatalogueItemButton is not Enabled");
}
return AddCatalogueItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddCatalogueItemButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MaintainMassReqPg.PAGE, "AddCatalogueItemButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddHPButton(Properties properties){
AddHPButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddHPButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddHPButton).click(AddHPButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddHPButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddHPButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddHPButton(String attributeName, String expectedValue){
if(AddHPButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddHPButton(WebDriver driver, Properties properties){
if (getElement_AddHPButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MaintainMassReqPg.PAGE, "AddHPButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddHPButton(driver, properties)==null) return null;
}
AddHPButton.isDisplayed();
return AddHPButton;
}

public WebElement verifyEnabled_AddHPButton(Properties properties) throws Exception {
try{
AddHPButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddHPButton.isEnabled()) {
throw new Exception("AddHPButton is not Enabled");
}
return AddHPButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddHPButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MaintainMassReqPg.PAGE, "AddHPButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RequisitionSummaryTableLabel(Properties properties){
RequisitionSummaryTableLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionSummaryTableLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionSummaryTableLabel).click(RequisitionSummaryTableLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionSummaryTableLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RequisitionSummaryTableLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RequisitionSummaryTableLabel(){
return RequisitionSummaryTableLabel.getText();
}

public void assertText_RequisitionSummaryTableLabel(String expectedValue){
Assert.assertEquals(expectedValue, RequisitionSummaryTableLabel.getText());
}

public boolean verifyText_RequisitionSummaryTableLabel(String expectedValue){
if(RequisitionSummaryTableLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequisitionSummaryTableLabel(String attributeName, String expectedValue){
if(RequisitionSummaryTableLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequisitionSummaryTableLabel(WebDriver driver, Properties properties){
if (getElement_RequisitionSummaryTableLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MaintainMassReqPg.PAGE, "RequisitionSummaryTableLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RequisitionSummaryTableLabel(driver, properties)==null) return null;
}
RequisitionSummaryTableLabel.isDisplayed();
return RequisitionSummaryTableLabel;
}

public WebElement verifyEnabled_RequisitionSummaryTableLabel(Properties properties) throws Exception {
try{
RequisitionSummaryTableLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RequisitionSummaryTableLabel.isEnabled()) {
throw new Exception("RequisitionSummaryTableLabel is not Enabled");
}
return RequisitionSummaryTableLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequisitionSummaryTableLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MaintainMassReqPg.PAGE, "RequisitionSummaryTableLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequisitionSummaryTableLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionSummaryTableLabel).perform();
RequisitionSummaryTableLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReqSaveButton(Properties properties){
ReqSaveButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReqSaveButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReqSaveButton).click(ReqSaveButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReqSaveButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReqSaveButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReqSaveButton(String attributeName, String expectedValue){
if(ReqSaveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReqSaveButton(WebDriver driver, Properties properties){
if (getElement_ReqSaveButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MaintainMassReqPg.PAGE, "ReqSaveButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReqSaveButton(driver, properties)==null) return null;
}
ReqSaveButton.isDisplayed();
return ReqSaveButton;
}

public WebElement verifyEnabled_ReqSaveButton(Properties properties) throws Exception {
try{
ReqSaveButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReqSaveButton.isEnabled()) {
throw new Exception("ReqSaveButton is not Enabled");
}
return ReqSaveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReqSaveButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MaintainMassReqPg.PAGE, "ReqSaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReqCancelButton(Properties properties){
ReqCancelButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReqCancelButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReqCancelButton).click(ReqCancelButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReqCancelButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReqCancelButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReqCancelButton(String attributeName, String expectedValue){
if(ReqCancelButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReqCancelButton(WebDriver driver, Properties properties){
if (getElement_ReqCancelButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_MaintainMassReqPg.PAGE, "ReqCancelButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReqCancelButton(driver, properties)==null) return null;
}
ReqCancelButton.isDisplayed();
return ReqCancelButton;
}

public WebElement verifyEnabled_ReqCancelButton(Properties properties) throws Exception {
try{
ReqCancelButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReqCancelButton.isEnabled()) {
throw new Exception("ReqCancelButton is not Enabled");
}
return ReqCancelButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReqCancelButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_MaintainMassReqPg.PAGE, "ReqCancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_MaintainMassReqPg [MaintainMassRequisitionLabel]";
if (verifyPresent_MaintainMassRequisitionLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MaintainMassReqPg [ReplenishmentHPTextBox]";
if (verifyPresent_ReplenishmentHPTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MaintainMassReqPg [ReplenishmentHPSearchLink]";
if (verifyPresent_ReplenishmentHPSearchLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MaintainMassReqPg [RequisitionUpdateTableLabel]";
if (verifyPresent_RequisitionUpdateTableLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MaintainMassReqPg [AddCatalogueItemButton]";
if (verifyPresent_AddCatalogueItemButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MaintainMassReqPg [AddHPButton]";
if (verifyPresent_AddHPButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MaintainMassReqPg [RequisitionSummaryTableLabel]";
if (verifyPresent_RequisitionSummaryTableLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MaintainMassReqPg [ReqSaveButton]";
if (verifyPresent_ReqSaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MaintainMassReqPg [ReqCancelButton]";
if (verifyPresent_ReqCancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
