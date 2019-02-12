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

public class INV_ReceiveShipmentPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_ReceiveShipmentPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_ReceiveShipmentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_ReceiveShipmentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShipToHPLabel")
private WebElement ShipToHPLabel;

@SearchWith (inPage = INV_ReceiveShipmentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RequisitionTypeLabel")
private WebElement RequisitionTypeLabel;

@SearchWith (inPage = INV_ReceiveShipmentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PickupDateDropDown")
private WebElement PickupDateDropDown;

@SearchWith (inPage = INV_ReceiveShipmentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReqStatusLabel")
private WebElement ReqStatusLabel;

@SearchWith (inPage = INV_ReceiveShipmentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReqIDLabel")
private WebElement ReqIDLabel;

@SearchWith (inPage = INV_ReceiveShipmentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeliveryMethodDropDown")
private WebElement DeliveryMethodDropDown;

@SearchWith (inPage = INV_ReceiveShipmentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ColdChainQuarCheckBox")
private WebElement ColdChainQuarCheckBox;

@SearchWith (inPage = INV_ReceiveShipmentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPLDropDown")
private WebElement HPLDropDown;

@SearchWith (inPage = INV_ReceiveShipmentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Container1CheckBox")
private WebElement Container1CheckBox;

@SearchWith (inPage = INV_ReceiveShipmentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ExpandContainer1Button")
private WebElement ExpandContainer1Button;

@SearchWith (inPage = INV_ReceiveShipmentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReceiveQTY1TextBox")
private WebElement ReceiveQTY1TextBox;

@SearchWith (inPage = INV_ReceiveShipmentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPL1DropDown")
private WebElement HPL1DropDown;

@SearchWith (inPage = INV_ReceiveShipmentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveAsDraftButton")
private WebElement SaveAsDraftButton;

@SearchWith (inPage = INV_ReceiveShipmentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReceiveCompleteButton")
private WebElement ReceiveCompleteButton;

@SearchWith (inPage = INV_ReceiveShipmentPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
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
ObjectRepository.updateRepository(INV_ReceiveShipmentPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_ReceiveShipmentPg.PAGE, "PageTitleLabel");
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

public void click_ShipToHPLabel(Properties properties){
ShipToHPLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToHPLabel).click(ShipToHPLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipToHPLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ShipToHPLabel(){
return ShipToHPLabel.getText();
}

public void assertText_ShipToHPLabel(String expectedValue){
Assert.assertEquals(expectedValue, ShipToHPLabel.getText());
}

public boolean verifyText_ShipToHPLabel(String expectedValue){
if(ShipToHPLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShipToHPLabel(String attributeName, String expectedValue){
if(ShipToHPLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipToHPLabel(WebDriver driver, Properties properties){
if (getElement_ShipToHPLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReceiveShipmentPg.PAGE, "ShipToHPLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShipToHPLabel(driver, properties)==null) return null;
}
ShipToHPLabel.isDisplayed();
return ShipToHPLabel;
}

public WebElement verifyEnabled_ShipToHPLabel(Properties properties) throws Exception {
try{
ShipToHPLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShipToHPLabel.isEnabled()) {
throw new Exception("ShipToHPLabel is not Enabled");
}
return ShipToHPLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipToHPLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReceiveShipmentPg.PAGE, "ShipToHPLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipToHPLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToHPLabel).perform();
ShipToHPLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionTypeLabel(Properties properties){
RequisitionTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionTypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionTypeLabel).click(RequisitionTypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionTypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RequisitionTypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RequisitionTypeLabel(){
return RequisitionTypeLabel.getText();
}

public void assertText_RequisitionTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RequisitionTypeLabel.getText());
}

public boolean verifyText_RequisitionTypeLabel(String expectedValue){
if(RequisitionTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequisitionTypeLabel(String attributeName, String expectedValue){
if(RequisitionTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequisitionTypeLabel(WebDriver driver, Properties properties){
if (getElement_RequisitionTypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReceiveShipmentPg.PAGE, "RequisitionTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RequisitionTypeLabel(driver, properties)==null) return null;
}
RequisitionTypeLabel.isDisplayed();
return RequisitionTypeLabel;
}

public WebElement verifyEnabled_RequisitionTypeLabel(Properties properties) throws Exception {
try{
RequisitionTypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RequisitionTypeLabel.isEnabled()) {
throw new Exception("RequisitionTypeLabel is not Enabled");
}
return RequisitionTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequisitionTypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReceiveShipmentPg.PAGE, "RequisitionTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequisitionTypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionTypeLabel).perform();
RequisitionTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PickupDateDropDown(String attributeName, String expectedValue){
if(PickupDateDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PickupDateDropDown(WebDriver driver, Properties properties){
if (getElement_PickupDateDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReceiveShipmentPg.PAGE, "PickupDateDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PickupDateDropDown(driver, properties)==null) return null;
}
PickupDateDropDown.isDisplayed();
return PickupDateDropDown;
}

public WebElement verifyEnabled_PickupDateDropDown(Properties properties) throws Exception {
try{
PickupDateDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PickupDateDropDown.isEnabled()) {
throw new Exception("PickupDateDropDown is not Enabled");
}
return PickupDateDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PickupDateDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReceiveShipmentPg.PAGE, "PickupDateDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PickupDateDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (PickupDateDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_PickupDateDropDown(String inputdata, Properties properties){
new Select (PickupDateDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PickupDateDropDown(){
return new Select (PickupDateDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PickupDateDropDown(){
return new Select (PickupDateDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_ReqStatusLabel(Properties properties){
ReqStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReqStatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReqStatusLabel).click(ReqStatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReqStatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReqStatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReqStatusLabel(){
return ReqStatusLabel.getText();
}

public void assertText_ReqStatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReqStatusLabel.getText());
}

public boolean verifyText_ReqStatusLabel(String expectedValue){
if(ReqStatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReqStatusLabel(String attributeName, String expectedValue){
if(ReqStatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReqStatusLabel(WebDriver driver, Properties properties){
if (getElement_ReqStatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReceiveShipmentPg.PAGE, "ReqStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReqStatusLabel(driver, properties)==null) return null;
}
ReqStatusLabel.isDisplayed();
return ReqStatusLabel;
}

public WebElement verifyEnabled_ReqStatusLabel(Properties properties) throws Exception {
try{
ReqStatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReqStatusLabel.isEnabled()) {
throw new Exception("ReqStatusLabel is not Enabled");
}
return ReqStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReqStatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReceiveShipmentPg.PAGE, "ReqStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReqStatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReqStatusLabel).perform();
ReqStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReqIDLabel(Properties properties){
ReqIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReqIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReqIDLabel).click(ReqIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReqIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReqIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReqIDLabel(){
return ReqIDLabel.getText();
}

public void assertText_ReqIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReqIDLabel.getText());
}

public boolean verifyText_ReqIDLabel(String expectedValue){
if(ReqIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReqIDLabel(String attributeName, String expectedValue){
if(ReqIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReqIDLabel(WebDriver driver, Properties properties){
if (getElement_ReqIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReceiveShipmentPg.PAGE, "ReqIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReqIDLabel(driver, properties)==null) return null;
}
ReqIDLabel.isDisplayed();
return ReqIDLabel;
}

public WebElement verifyEnabled_ReqIDLabel(Properties properties) throws Exception {
try{
ReqIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReqIDLabel.isEnabled()) {
throw new Exception("ReqIDLabel is not Enabled");
}
return ReqIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReqIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReceiveShipmentPg.PAGE, "ReqIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReqIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReqIDLabel).perform();
ReqIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeliveryMethodDropDown(String attributeName, String expectedValue){
if(DeliveryMethodDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeliveryMethodDropDown(WebDriver driver, Properties properties){
if (getElement_DeliveryMethodDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReceiveShipmentPg.PAGE, "DeliveryMethodDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DeliveryMethodDropDown(driver, properties)==null) return null;
}
DeliveryMethodDropDown.isDisplayed();
return DeliveryMethodDropDown;
}

public WebElement verifyEnabled_DeliveryMethodDropDown(Properties properties) throws Exception {
try{
DeliveryMethodDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DeliveryMethodDropDown.isEnabled()) {
throw new Exception("DeliveryMethodDropDown is not Enabled");
}
return DeliveryMethodDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeliveryMethodDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReceiveShipmentPg.PAGE, "DeliveryMethodDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DeliveryMethodDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (DeliveryMethodDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_DeliveryMethodDropDown(String inputdata, Properties properties){
new Select (DeliveryMethodDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_DeliveryMethodDropDown(){
return new Select (DeliveryMethodDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_DeliveryMethodDropDown(){
return new Select (DeliveryMethodDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_ColdChainQuarCheckBox(String attributeName, String expectedValue){
if(ColdChainQuarCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ColdChainQuarCheckBox(WebDriver driver, Properties properties){
if (getElement_ColdChainQuarCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReceiveShipmentPg.PAGE, "ColdChainQuarCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ColdChainQuarCheckBox(driver, properties)==null) return null;
}
ColdChainQuarCheckBox.isDisplayed();
return ColdChainQuarCheckBox;
}

public WebElement verifyEnabled_ColdChainQuarCheckBox(Properties properties) throws Exception {
try{
ColdChainQuarCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ColdChainQuarCheckBox.isEnabled()) {
throw new Exception("ColdChainQuarCheckBox is not Enabled");
}
return ColdChainQuarCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ColdChainQuarCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReceiveShipmentPg.PAGE, "ColdChainQuarCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ColdChainQuarCheckBox(Properties properties){
if(!ColdChainQuarCheckBox.isSelected()){
ColdChainQuarCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_ColdChainQuarCheckBox(Properties properties){
if(ColdChainQuarCheckBox.isSelected()){
ColdChainQuarCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ColdChainQuarCheckBox(){
return ColdChainQuarCheckBox.isSelected();
}

public boolean verifyAttribute_HPLDropDown(String attributeName, String expectedValue){
if(HPLDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPLDropDown(WebDriver driver, Properties properties){
if (getElement_HPLDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReceiveShipmentPg.PAGE, "HPLDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPLDropDown(driver, properties)==null) return null;
}
HPLDropDown.isDisplayed();
return HPLDropDown;
}

public WebElement verifyEnabled_HPLDropDown(Properties properties) throws Exception {
try{
HPLDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPLDropDown.isEnabled()) {
throw new Exception("HPLDropDown is not Enabled");
}
return HPLDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPLDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReceiveShipmentPg.PAGE, "HPLDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPLDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (HPLDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_HPLDropDown(String inputdata, Properties properties){
new Select (HPLDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_HPLDropDown(){
return new Select (HPLDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_HPLDropDown(){
return new Select (HPLDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_Container1CheckBox(String attributeName, String expectedValue){
if(Container1CheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Container1CheckBox(WebDriver driver, Properties properties){
if (getElement_Container1CheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReceiveShipmentPg.PAGE, "Container1CheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Container1CheckBox(driver, properties)==null) return null;
}
Container1CheckBox.isDisplayed();
return Container1CheckBox;
}

public WebElement verifyEnabled_Container1CheckBox(Properties properties) throws Exception {
try{
Container1CheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Container1CheckBox.isEnabled()) {
throw new Exception("Container1CheckBox is not Enabled");
}
return Container1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Container1CheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReceiveShipmentPg.PAGE, "Container1CheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_Container1CheckBox(Properties properties){
if(!Container1CheckBox.isSelected()){
Container1CheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_Container1CheckBox(Properties properties){
if(Container1CheckBox.isSelected()){
Container1CheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_Container1CheckBox(){
return Container1CheckBox.isSelected();
}

public void click_ExpandContainer1Button(Properties properties){
ExpandContainer1Button.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExpandContainer1Button_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ExpandContainer1Button).click(ExpandContainer1Button).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExpandContainer1Button_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ExpandContainer1Button);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ExpandContainer1Button(String attributeName, String expectedValue){
if(ExpandContainer1Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExpandContainer1Button(WebDriver driver, Properties properties){
if (getElement_ExpandContainer1Button(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReceiveShipmentPg.PAGE, "ExpandContainer1Button");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ExpandContainer1Button(driver, properties)==null) return null;
}
ExpandContainer1Button.isDisplayed();
return ExpandContainer1Button;
}

public WebElement verifyEnabled_ExpandContainer1Button(Properties properties) throws Exception {
try{
ExpandContainer1Button.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ExpandContainer1Button.isEnabled()) {
throw new Exception("ExpandContainer1Button is not Enabled");
}
return ExpandContainer1Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ExpandContainer1Button(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReceiveShipmentPg.PAGE, "ExpandContainer1Button");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_ReceiveQTY1TextBox(String expectedValue, long millis) throws Exception {
ReceiveQTY1TextBox.clear();
if(expectedValue.trim().length()>0){
ReceiveQTY1TextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ReceiveQTY1TextBox(Properties properties){
ReceiveQTY1TextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReceiveQTY1TextBox(Properties properties){
ReceiveQTY1TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReceiveQTY1TextBox(){
return ReceiveQTY1TextBox.getAttribute("value");
}

public void assertText_ReceiveQTY1TextBox(String expectedValue){
Assert.assertEquals(expectedValue, ReceiveQTY1TextBox.getText());
}

public boolean verifyText_ReceiveQTY1TextBox(String expectedValue){
if(ReceiveQTY1TextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReceiveQTY1TextBox(String attributeName, String expectedValue){
if(ReceiveQTY1TextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReceiveQTY1TextBox(WebDriver driver, Properties properties){
if (getElement_ReceiveQTY1TextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReceiveShipmentPg.PAGE, "ReceiveQTY1TextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReceiveQTY1TextBox(driver, properties)==null) return null;
}
ReceiveQTY1TextBox.isDisplayed();
return ReceiveQTY1TextBox;
}

public WebElement verifyEnabled_ReceiveQTY1TextBox(Properties properties) throws Exception {
try{
ReceiveQTY1TextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReceiveQTY1TextBox.isEnabled()) {
throw new Exception("ReceiveQTY1TextBox is not Enabled");
}
return ReceiveQTY1TextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReceiveQTY1TextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReceiveShipmentPg.PAGE, "ReceiveQTY1TextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReceiveQTY1TextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReceiveQTY1TextBox).perform();
ReceiveQTY1TextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_HPL1DropDown(String attributeName, String expectedValue){
if(HPL1DropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPL1DropDown(WebDriver driver, Properties properties){
if (getElement_HPL1DropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReceiveShipmentPg.PAGE, "HPL1DropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPL1DropDown(driver, properties)==null) return null;
}
HPL1DropDown.isDisplayed();
return HPL1DropDown;
}

public WebElement verifyEnabled_HPL1DropDown(Properties properties) throws Exception {
try{
HPL1DropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPL1DropDown.isEnabled()) {
throw new Exception("HPL1DropDown is not Enabled");
}
return HPL1DropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPL1DropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReceiveShipmentPg.PAGE, "HPL1DropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPL1DropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (HPL1DropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_HPL1DropDown(String inputdata, Properties properties){
new Select (HPL1DropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_HPL1DropDown(){
return new Select (HPL1DropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_HPL1DropDown(){
return new Select (HPL1DropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_SaveAsDraftButton(Properties properties){
SaveAsDraftButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAsDraftButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveAsDraftButton).click(SaveAsDraftButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAsDraftButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveAsDraftButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveAsDraftButton(String attributeName, String expectedValue){
if(SaveAsDraftButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveAsDraftButton(WebDriver driver, Properties properties){
if (getElement_SaveAsDraftButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReceiveShipmentPg.PAGE, "SaveAsDraftButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveAsDraftButton(driver, properties)==null) return null;
}
SaveAsDraftButton.isDisplayed();
return SaveAsDraftButton;
}

public WebElement verifyEnabled_SaveAsDraftButton(Properties properties) throws Exception {
try{
SaveAsDraftButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveAsDraftButton.isEnabled()) {
throw new Exception("SaveAsDraftButton is not Enabled");
}
return SaveAsDraftButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveAsDraftButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReceiveShipmentPg.PAGE, "SaveAsDraftButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReceiveCompleteButton(Properties properties){
ReceiveCompleteButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReceiveCompleteButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReceiveCompleteButton).click(ReceiveCompleteButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReceiveCompleteButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReceiveCompleteButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReceiveCompleteButton(String attributeName, String expectedValue){
if(ReceiveCompleteButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReceiveCompleteButton(WebDriver driver, Properties properties){
if (getElement_ReceiveCompleteButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReceiveShipmentPg.PAGE, "ReceiveCompleteButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReceiveCompleteButton(driver, properties)==null) return null;
}
ReceiveCompleteButton.isDisplayed();
return ReceiveCompleteButton;
}

public WebElement verifyEnabled_ReceiveCompleteButton(Properties properties) throws Exception {
try{
ReceiveCompleteButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReceiveCompleteButton.isEnabled()) {
throw new Exception("ReceiveCompleteButton is not Enabled");
}
return ReceiveCompleteButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReceiveCompleteButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReceiveShipmentPg.PAGE, "ReceiveCompleteButton");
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
ObjectRepository.updateRepository(INV_ReceiveShipmentPg.PAGE, "CancelButton");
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
return waitForObject(driver, properties, INV_ReceiveShipmentPg.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_ReceiveShipmentPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReceiveShipmentPg [ShipToHPLabel]";
if (verifyPresent_ShipToHPLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReceiveShipmentPg [RequisitionTypeLabel]";
if (verifyPresent_RequisitionTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReceiveShipmentPg [PickupDateDropDown]";
if (verifyPresent_PickupDateDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReceiveShipmentPg [ReqStatusLabel]";
if (verifyPresent_ReqStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReceiveShipmentPg [ReqIDLabel]";
if (verifyPresent_ReqIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReceiveShipmentPg [DeliveryMethodDropDown]";
if (verifyPresent_DeliveryMethodDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReceiveShipmentPg [ColdChainQuarCheckBox]";
if (verifyPresent_ColdChainQuarCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReceiveShipmentPg [HPLDropDown]";
if (verifyPresent_HPLDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReceiveShipmentPg [Container1CheckBox]";
if (verifyPresent_Container1CheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReceiveShipmentPg [ExpandContainer1Button]";
if (verifyPresent_ExpandContainer1Button(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReceiveShipmentPg [SaveAsDraftButton]";
if (verifyPresent_SaveAsDraftButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReceiveShipmentPg [ReceiveCompleteButton]";
if (verifyPresent_ReceiveCompleteButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReceiveShipmentPg [CancelButton]";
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
