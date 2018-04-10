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
public class INV_RtnToHPPackPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form']/table[1]/tbody/tr/th[contains(.,'Pack Return')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids5186']")
private WebElement ShipFromHPLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids5176']")
private WebElement ShipToHPLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids5166']")
private WebElement ReturnTypeLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids5220']")
private WebElement RetStatusLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids5165']")
private WebElement RetIDLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:deliveryMethodReturn']")
private WebElement DeliveryMethodDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:carrierTrackingNumber']")
private WebElement CarrierTrackingNumberTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:shippingPaymentType']")
private WebElement ShippingPaymentTypeCheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:shippingComments']")
private WebElement ShippingCommentsTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:ContainerTable:0:selection']")
private WebElement Container1CheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:ContainerTable:0:actualWeight']")
private WebElement ContainerWaight1TextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:shippingContainerLabelNumberOfReportsTxtID']")
private WebElement ShippingLabelTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:shippingContainerLabelLabelMenuId']")
private WebElement ShippingLabelDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:shippingContainerLabelPrintLabelIdAjax']")
private WebElement ShippingLabelButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:packingReportLabelMenuId']")
private WebElement PackingReportDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:packingReportPrintLabelIdAjax']")
private WebElement PackingReportButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids6797']")
private WebElement NotDeliveredButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids6798']")
private WebElement ResetToPackedButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids6799']")
private WebElement DeliveredButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids5561']")
private WebElement CompletePackingButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids6796_b']")
private WebElement CompleteShippingButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids5559']")
private WebElement SaveAsDraftButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids5562_b']")
private WebElement CompletePackingToTransitShippingButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids6803']")
private WebElement GenerateShippingManifestButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids5563']")
private WebElement CancelButton;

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
try{
PageTitleLabel.isDisplayed();
return PageTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PageTitleLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).perform();
PageTitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipFromHPLabel(){
ShipFromHPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipFromHPLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShipFromHPLabel).click(ShipFromHPLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipFromHPLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipFromHPLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ShipFromHPLabel(){
return ShipFromHPLabel.getText();
}

public void assertText_ShipFromHPLabel(String expectedValue){
Assert.assertEquals(expectedValue, ShipFromHPLabel.getText());
}

public boolean verifyText_ShipFromHPLabel(String expectedValue){
if(ShipFromHPLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShipFromHPLabel(String attributeName, String expectedValue){
if(ShipFromHPLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipFromHPLabel(){
try{
ShipFromHPLabel.isDisplayed();
return ShipFromHPLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipFromHPLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShipFromHPLabel).perform();
ShipFromHPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPLabel(){
ShipToHPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToHPLabel).click(ShipToHPLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipToHPLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ShipToHPLabel(){
try{
ShipToHPLabel.isDisplayed();
return ShipToHPLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipToHPLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToHPLabel).perform();
ShipToHPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnTypeLabel(){
ReturnTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnTypeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnTypeLabel).click(ReturnTypeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnTypeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnTypeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ReturnTypeLabel(){
return ReturnTypeLabel.getText();
}

public void assertText_ReturnTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReturnTypeLabel.getText());
}

public boolean verifyText_ReturnTypeLabel(String expectedValue){
if(ReturnTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReturnTypeLabel(String attributeName, String expectedValue){
if(ReturnTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnTypeLabel(){
try{
ReturnTypeLabel.isDisplayed();
return ReturnTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReturnTypeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnTypeLabel).perform();
ReturnTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RetStatusLabel(){
RetStatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RetStatusLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RetStatusLabel).click(RetStatusLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RetStatusLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RetStatusLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RetStatusLabel(){
return RetStatusLabel.getText();
}

public void assertText_RetStatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, RetStatusLabel.getText());
}

public boolean verifyText_RetStatusLabel(String expectedValue){
if(RetStatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RetStatusLabel(String attributeName, String expectedValue){
if(RetStatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RetStatusLabel(){
try{
RetStatusLabel.isDisplayed();
return RetStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RetStatusLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RetStatusLabel).perform();
RetStatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RetIDLabel(){
RetIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RetIDLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RetIDLabel).click(RetIDLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RetIDLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RetIDLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RetIDLabel(){
return RetIDLabel.getText();
}

public void assertText_RetIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, RetIDLabel.getText());
}

public boolean verifyText_RetIDLabel(String expectedValue){
if(RetIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RetIDLabel(String attributeName, String expectedValue){
if(RetIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RetIDLabel(){
try{
RetIDLabel.isDisplayed();
return RetIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RetIDLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RetIDLabel).perform();
RetIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeliveryMethodDropDown(String attributeName, String expectedValue){
if(DeliveryMethodDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeliveryMethodDropDown(){
try{
DeliveryMethodDropDown.isDisplayed();
return DeliveryMethodDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DeliveryMethodDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (DeliveryMethodDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_DeliveryMethodDropDown(String inputdata){
new Select (DeliveryMethodDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_DeliveryMethodDropDown(){
return new Select (DeliveryMethodDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_DeliveryMethodDropDown(){
return new Select (DeliveryMethodDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_CarrierTrackingNumberTextBox(String expectedValue, long millis) throws Exception {
CarrierTrackingNumberTextBox.clear();
if(expectedValue.trim().length()>0){
CarrierTrackingNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CarrierTrackingNumberTextBox(){
CarrierTrackingNumberTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CarrierTrackingNumberTextBox(){
CarrierTrackingNumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CarrierTrackingNumberTextBox(){
return CarrierTrackingNumberTextBox.getAttribute("value");
}

public void assertText_CarrierTrackingNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CarrierTrackingNumberTextBox.getText());
}

public boolean verifyText_CarrierTrackingNumberTextBox(String expectedValue){
if(CarrierTrackingNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CarrierTrackingNumberTextBox(String attributeName, String expectedValue){
if(CarrierTrackingNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CarrierTrackingNumberTextBox(){
try{
CarrierTrackingNumberTextBox.isDisplayed();
return CarrierTrackingNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CarrierTrackingNumberTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CarrierTrackingNumberTextBox).perform();
CarrierTrackingNumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShippingPaymentTypeCheckBox(String attributeName, String expectedValue){
if(ShippingPaymentTypeCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShippingPaymentTypeCheckBox(){
try{
ShippingPaymentTypeCheckBox.isDisplayed();
return ShippingPaymentTypeCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ShippingPaymentTypeCheckBox(){
if(!ShippingPaymentTypeCheckBox.isSelected()){
ShippingPaymentTypeCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_ShippingPaymentTypeCheckBox(){
if(ShippingPaymentTypeCheckBox.isSelected()){
ShippingPaymentTypeCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ShippingPaymentTypeCheckBox(){
return ShippingPaymentTypeCheckBox.isSelected();
}

public void fill_ShippingCommentsTextBox(String expectedValue, long millis) throws Exception {
ShippingCommentsTextBox.clear();
if(expectedValue.trim().length()>0){
ShippingCommentsTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ShippingCommentsTextBox(){
ShippingCommentsTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShippingCommentsTextBox(){
ShippingCommentsTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ShippingCommentsTextBox(){
return ShippingCommentsTextBox.getAttribute("value");
}

public void assertText_ShippingCommentsTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ShippingCommentsTextBox.getText());
}

public boolean verifyText_ShippingCommentsTextBox(String expectedValue){
if(ShippingCommentsTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShippingCommentsTextBox(String attributeName, String expectedValue){
if(ShippingCommentsTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShippingCommentsTextBox(){
try{
ShippingCommentsTextBox.isDisplayed();
return ShippingCommentsTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShippingCommentsTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShippingCommentsTextBox).perform();
ShippingCommentsTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_Container1CheckBox(String attributeName, String expectedValue){
if(Container1CheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Container1CheckBox(){
try{
Container1CheckBox.isDisplayed();
return Container1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_Container1CheckBox(){
if(!Container1CheckBox.isSelected()){
Container1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_Container1CheckBox(){
if(Container1CheckBox.isSelected()){
Container1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_Container1CheckBox(){
return Container1CheckBox.isSelected();
}

public void fill_ContainerWaight1TextBox(String expectedValue, long millis) throws Exception {
ContainerWaight1TextBox.clear();
if(expectedValue.trim().length()>0){
ContainerWaight1TextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ContainerWaight1TextBox(){
ContainerWaight1TextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContainerWaight1TextBox(){
ContainerWaight1TextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ContainerWaight1TextBox(){
return ContainerWaight1TextBox.getAttribute("value");
}

public void assertText_ContainerWaight1TextBox(String expectedValue){
Assert.assertEquals(expectedValue, ContainerWaight1TextBox.getText());
}

public boolean verifyText_ContainerWaight1TextBox(String expectedValue){
if(ContainerWaight1TextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContainerWaight1TextBox(String attributeName, String expectedValue){
if(ContainerWaight1TextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContainerWaight1TextBox(){
try{
ContainerWaight1TextBox.isDisplayed();
return ContainerWaight1TextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContainerWaight1TextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContainerWaight1TextBox).perform();
ContainerWaight1TextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ShippingLabelTextBox(String expectedValue, long millis) throws Exception {
ShippingLabelTextBox.clear();
if(expectedValue.trim().length()>0){
ShippingLabelTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ShippingLabelTextBox(){
ShippingLabelTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShippingLabelTextBox(){
ShippingLabelTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ShippingLabelTextBox(){
return ShippingLabelTextBox.getAttribute("value");
}

public void assertText_ShippingLabelTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ShippingLabelTextBox.getText());
}

public boolean verifyText_ShippingLabelTextBox(String expectedValue){
if(ShippingLabelTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShippingLabelTextBox(String attributeName, String expectedValue){
if(ShippingLabelTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShippingLabelTextBox(){
try{
ShippingLabelTextBox.isDisplayed();
return ShippingLabelTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShippingLabelTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShippingLabelTextBox).perform();
ShippingLabelTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShippingLabelDropDown(String attributeName, String expectedValue){
if(ShippingLabelDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShippingLabelDropDown(){
try{
ShippingLabelDropDown.isDisplayed();
return ShippingLabelDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ShippingLabelDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ShippingLabelDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ShippingLabelDropDown(String inputdata){
new Select (ShippingLabelDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ShippingLabelDropDown(){
return new Select (ShippingLabelDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ShippingLabelDropDown(){
return new Select (ShippingLabelDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_ShippingLabelButton(){
ShippingLabelButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShippingLabelButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShippingLabelButton).click(ShippingLabelButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShippingLabelButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShippingLabelButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShippingLabelButton(String attributeName, String expectedValue){
if(ShippingLabelButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShippingLabelButton(){
try{
ShippingLabelButton.isDisplayed();
return ShippingLabelButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_PackingReportDropDown(String attributeName, String expectedValue){
if(PackingReportDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PackingReportDropDown(){
try{
PackingReportDropDown.isDisplayed();
return PackingReportDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PackingReportDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (PackingReportDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_PackingReportDropDown(String inputdata){
new Select (PackingReportDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PackingReportDropDown(){
return new Select (PackingReportDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PackingReportDropDown(){
return new Select (PackingReportDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_PackingReportButton(){
PackingReportButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PackingReportButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PackingReportButton).click(PackingReportButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PackingReportButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PackingReportButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PackingReportButton(String attributeName, String expectedValue){
if(PackingReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PackingReportButton(){
try{
PackingReportButton.isDisplayed();
return PackingReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NotDeliveredButton(){
NotDeliveredButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NotDeliveredButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(NotDeliveredButton).click(NotDeliveredButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NotDeliveredButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NotDeliveredButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NotDeliveredButton(String attributeName, String expectedValue){
if(NotDeliveredButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NotDeliveredButton(){
try{
NotDeliveredButton.isDisplayed();
return NotDeliveredButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
ResetToPackedButton.isDisplayed();
return ResetToPackedButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
DeliveredButton.isDisplayed();
return DeliveredButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CompletePackingButton(){
CompletePackingButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompletePackingButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CompletePackingButton).click(CompletePackingButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompletePackingButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CompletePackingButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CompletePackingButton(String attributeName, String expectedValue){
if(CompletePackingButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CompletePackingButton(){
try{
CompletePackingButton.isDisplayed();
return CompletePackingButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CompleteShippingButton(){
CompleteShippingButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompleteShippingButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CompleteShippingButton).click(CompleteShippingButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompleteShippingButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CompleteShippingButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CompleteShippingButton(String attributeName, String expectedValue){
if(CompleteShippingButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CompleteShippingButton(){
try{
CompleteShippingButton.isDisplayed();
return CompleteShippingButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveAsDraftButton(){
SaveAsDraftButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveAsDraftButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveAsDraftButton).click(SaveAsDraftButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveAsDraftButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveAsDraftButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveAsDraftButton(String attributeName, String expectedValue){
if(SaveAsDraftButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveAsDraftButton(){
try{
SaveAsDraftButton.isDisplayed();
return SaveAsDraftButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CompletePackingToTransitShippingButton(){
CompletePackingToTransitShippingButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompletePackingToTransitShippingButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CompletePackingToTransitShippingButton).click(CompletePackingToTransitShippingButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CompletePackingToTransitShippingButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CompletePackingToTransitShippingButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CompletePackingToTransitShippingButton(String attributeName, String expectedValue){
if(CompletePackingToTransitShippingButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CompletePackingToTransitShippingButton(){
try{
CompletePackingToTransitShippingButton.isDisplayed();
return CompletePackingToTransitShippingButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_GenerateShippingManifestButton(){
GenerateShippingManifestButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateShippingManifestButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(GenerateShippingManifestButton).click(GenerateShippingManifestButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateShippingManifestButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenerateShippingManifestButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenerateShippingManifestButton(String attributeName, String expectedValue){
if(GenerateShippingManifestButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenerateShippingManifestButton(){
try{
GenerateShippingManifestButton.isDisplayed();
return GenerateShippingManifestButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelButton(){
CancelButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CancelButton).click(CancelButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelButton(String attributeName, String expectedValue){
if(CancelButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelButton(){
try{
CancelButton.isDisplayed();
return CancelButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
