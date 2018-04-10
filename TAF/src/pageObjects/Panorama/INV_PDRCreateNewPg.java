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
public class INV_PDRCreateNewPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form']/table[1]/tbody/tr/th[contains(.,'Create New PDR') or contains(.,'Edit PDR')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:HPCode']")
private WebElement RequestorDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:requestorName']")
private WebElement RequestorContactNameTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:requestorPhone.1']")
private WebElement RequestorPhoneAreaTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:requestorPhone.2']")
private WebElement RequestorPhone1TextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:requestorPhone.3']")
private WebElement RequestorPhone2TextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:requiredDeliveryDateId_year']")
private WebElement DeliveryDateYTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:requiredDeliveryDateId_month']")
private WebElement DeliveryDateMTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:requiredDeliveryDateId']")
private WebElement DeliveryDateDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:shippingAddress']")
private WebElement ShipToAddressDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:billingAddress']")
private WebElement BillToAddressDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:contractNumber']")
private WebElement ContractNbDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:RequestProductDelivery_lbls_cancel_line_item']")
private WebElement CancelLineItemButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:RequestProductDelivery_lbls_addLineItem0']")
private WebElement CISearchButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:RequestProductDelivery_lbls_history0']")
private WebElement ViewHistoryButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:RequestProductDelivery_lbls_submit0']")
private WebElement SubmitButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:RequestProductDelivery_lbls_save0']")
private WebElement SaveButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:RequestProductDelivery_lbls_cancelPdr0']")
private WebElement CancelPDRButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:RequestProductDelivery_lbls_cancel0']")
private WebElement CancelButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:NavigationButtonreport_btn_id']/input")
private WebElement PrintButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:RequestProductDelivery_pc_RequestProductDelivery_pdr_cancellingReasonCode0']")
private WebElement ReasonCodeCancelDropDown;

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

public boolean verifyAttribute_RequestorDropDown(String attributeName, String expectedValue){
if(RequestorDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequestorDropDown(){
try{
RequestorDropDown.isDisplayed();
return RequestorDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RequestorDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (RequestorDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_RequestorDropDown(String inputdata){
new Select (RequestorDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_RequestorDropDown(){
return new Select (RequestorDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_RequestorDropDown(){
return new Select (RequestorDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_RequestorContactNameTextBox(String expectedValue, long millis) throws Exception {
RequestorContactNameTextBox.clear();
if(expectedValue.trim().length()>0){
RequestorContactNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RequestorContactNameTextBox(){
RequestorContactNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequestorContactNameTextBox(){
RequestorContactNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RequestorContactNameTextBox(){
return RequestorContactNameTextBox.getAttribute("value");
}

public void assertText_RequestorContactNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RequestorContactNameTextBox.getText());
}

public boolean verifyText_RequestorContactNameTextBox(String expectedValue){
if(RequestorContactNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequestorContactNameTextBox(String attributeName, String expectedValue){
if(RequestorContactNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequestorContactNameTextBox(){
try{
RequestorContactNameTextBox.isDisplayed();
return RequestorContactNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequestorContactNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequestorContactNameTextBox).perform();
RequestorContactNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RequestorPhoneAreaTextBox(String expectedValue, long millis) throws Exception {
RequestorPhoneAreaTextBox.clear();
if(expectedValue.trim().length()>0){
RequestorPhoneAreaTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RequestorPhoneAreaTextBox(){
RequestorPhoneAreaTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequestorPhoneAreaTextBox(){
RequestorPhoneAreaTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RequestorPhoneAreaTextBox(){
return RequestorPhoneAreaTextBox.getAttribute("value");
}

public void assertText_RequestorPhoneAreaTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RequestorPhoneAreaTextBox.getText());
}

public boolean verifyText_RequestorPhoneAreaTextBox(String expectedValue){
if(RequestorPhoneAreaTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequestorPhoneAreaTextBox(String attributeName, String expectedValue){
if(RequestorPhoneAreaTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequestorPhoneAreaTextBox(){
try{
RequestorPhoneAreaTextBox.isDisplayed();
return RequestorPhoneAreaTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequestorPhoneAreaTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequestorPhoneAreaTextBox).perform();
RequestorPhoneAreaTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RequestorPhone1TextBox(String expectedValue, long millis) throws Exception {
RequestorPhone1TextBox.clear();
if(expectedValue.trim().length()>0){
RequestorPhone1TextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RequestorPhone1TextBox(){
RequestorPhone1TextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequestorPhone1TextBox(){
RequestorPhone1TextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RequestorPhone1TextBox(){
return RequestorPhone1TextBox.getAttribute("value");
}

public void assertText_RequestorPhone1TextBox(String expectedValue){
Assert.assertEquals(expectedValue, RequestorPhone1TextBox.getText());
}

public boolean verifyText_RequestorPhone1TextBox(String expectedValue){
if(RequestorPhone1TextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequestorPhone1TextBox(String attributeName, String expectedValue){
if(RequestorPhone1TextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequestorPhone1TextBox(){
try{
RequestorPhone1TextBox.isDisplayed();
return RequestorPhone1TextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequestorPhone1TextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequestorPhone1TextBox).perform();
RequestorPhone1TextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RequestorPhone2TextBox(String expectedValue, long millis) throws Exception {
RequestorPhone2TextBox.clear();
if(expectedValue.trim().length()>0){
RequestorPhone2TextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RequestorPhone2TextBox(){
RequestorPhone2TextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequestorPhone2TextBox(){
RequestorPhone2TextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RequestorPhone2TextBox(){
return RequestorPhone2TextBox.getAttribute("value");
}

public void assertText_RequestorPhone2TextBox(String expectedValue){
Assert.assertEquals(expectedValue, RequestorPhone2TextBox.getText());
}

public boolean verifyText_RequestorPhone2TextBox(String expectedValue){
if(RequestorPhone2TextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequestorPhone2TextBox(String attributeName, String expectedValue){
if(RequestorPhone2TextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequestorPhone2TextBox(){
try{
RequestorPhone2TextBox.isDisplayed();
return RequestorPhone2TextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequestorPhone2TextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequestorPhone2TextBox).perform();
RequestorPhone2TextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_DeliveryDateYTextBox(String expectedValue, long millis) throws Exception {
DeliveryDateYTextBox.clear();
if(expectedValue.trim().length()>0){
DeliveryDateYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DeliveryDateYTextBox(){
DeliveryDateYTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeliveryDateYTextBox(){
DeliveryDateYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_DeliveryDateYTextBox(){
return DeliveryDateYTextBox.getAttribute("value");
}

public void assertText_DeliveryDateYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DeliveryDateYTextBox.getText());
}

public boolean verifyText_DeliveryDateYTextBox(String expectedValue){
if(DeliveryDateYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DeliveryDateYTextBox(String attributeName, String expectedValue){
if(DeliveryDateYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeliveryDateYTextBox(){
try{
DeliveryDateYTextBox.isDisplayed();
return DeliveryDateYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DeliveryDateYTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DeliveryDateYTextBox).perform();
DeliveryDateYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_DeliveryDateMTextBox(String expectedValue, long millis) throws Exception {
DeliveryDateMTextBox.clear();
if(expectedValue.trim().length()>0){
DeliveryDateMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DeliveryDateMTextBox(){
DeliveryDateMTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeliveryDateMTextBox(){
DeliveryDateMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_DeliveryDateMTextBox(){
return DeliveryDateMTextBox.getAttribute("value");
}

public void assertText_DeliveryDateMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DeliveryDateMTextBox.getText());
}

public boolean verifyText_DeliveryDateMTextBox(String expectedValue){
if(DeliveryDateMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DeliveryDateMTextBox(String attributeName, String expectedValue){
if(DeliveryDateMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeliveryDateMTextBox(){
try{
DeliveryDateMTextBox.isDisplayed();
return DeliveryDateMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DeliveryDateMTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DeliveryDateMTextBox).perform();
DeliveryDateMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_DeliveryDateDTextBox(String expectedValue, long millis) throws Exception {
DeliveryDateDTextBox.clear();
if(expectedValue.trim().length()>0){
DeliveryDateDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DeliveryDateDTextBox(){
DeliveryDateDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeliveryDateDTextBox(){
DeliveryDateDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_DeliveryDateDTextBox(){
return DeliveryDateDTextBox.getAttribute("value");
}

public void assertText_DeliveryDateDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DeliveryDateDTextBox.getText());
}

public boolean verifyText_DeliveryDateDTextBox(String expectedValue){
if(DeliveryDateDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DeliveryDateDTextBox(String attributeName, String expectedValue){
if(DeliveryDateDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeliveryDateDTextBox(){
try{
DeliveryDateDTextBox.isDisplayed();
return DeliveryDateDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DeliveryDateDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DeliveryDateDTextBox).perform();
DeliveryDateDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShipToAddressDropDown(String attributeName, String expectedValue){
if(ShipToAddressDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipToAddressDropDown(){
try{
ShipToAddressDropDown.isDisplayed();
return ShipToAddressDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ShipToAddressDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ShipToAddressDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ShipToAddressDropDown(String inputdata){
new Select (ShipToAddressDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ShipToAddressDropDown(){
return new Select (ShipToAddressDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ShipToAddressDropDown(){
return new Select (ShipToAddressDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_BillToAddressDropDown(String attributeName, String expectedValue){
if(BillToAddressDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BillToAddressDropDown(){
try{
BillToAddressDropDown.isDisplayed();
return BillToAddressDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_BillToAddressDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (BillToAddressDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_BillToAddressDropDown(String inputdata){
new Select (BillToAddressDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_BillToAddressDropDown(){
return new Select (BillToAddressDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_BillToAddressDropDown(){
return new Select (BillToAddressDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_ContractNbDropDown(String attributeName, String expectedValue){
if(ContractNbDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContractNbDropDown(){
try{
ContractNbDropDown.isDisplayed();
return ContractNbDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ContractNbDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ContractNbDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ContractNbDropDown(String inputdata){
new Select (ContractNbDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ContractNbDropDown(){
return new Select (ContractNbDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ContractNbDropDown(){
return new Select (ContractNbDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_CancelLineItemButton(){
CancelLineItemButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelLineItemButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CancelLineItemButton).click(CancelLineItemButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelLineItemButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelLineItemButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelLineItemButton(String attributeName, String expectedValue){
if(CancelLineItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelLineItemButton(){
try{
CancelLineItemButton.isDisplayed();
return CancelLineItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CISearchButton(){
CISearchButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CISearchButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CISearchButton).click(CISearchButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CISearchButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CISearchButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CISearchButton(String attributeName, String expectedValue){
if(CISearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CISearchButton(){
try{
CISearchButton.isDisplayed();
return CISearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ViewHistoryButton(){
ViewHistoryButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewHistoryButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ViewHistoryButton).click(ViewHistoryButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewHistoryButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewHistoryButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewHistoryButton(String attributeName, String expectedValue){
if(ViewHistoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewHistoryButton(){
try{
ViewHistoryButton.isDisplayed();
return ViewHistoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SubmitButton(){
SubmitButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitButton).click(SubmitButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubmitButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SubmitButton(String attributeName, String expectedValue){
if(SubmitButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitButton(){
try{
SubmitButton.isDisplayed();
return SubmitButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveButton(){
SaveButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveButton).click(SaveButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveButton(String attributeName, String expectedValue){
if(SaveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveButton(){
try{
SaveButton.isDisplayed();
return SaveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelPDRButton(){
CancelPDRButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelPDRButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CancelPDRButton).click(CancelPDRButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelPDRButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelPDRButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelPDRButton(String attributeName, String expectedValue){
if(CancelPDRButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelPDRButton(){
try{
CancelPDRButton.isDisplayed();
return CancelPDRButton;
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

public void click_PrintButton(){
PrintButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PrintButton).click(PrintButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintButton(String attributeName, String expectedValue){
if(PrintButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintButton(){
try{
PrintButton.isDisplayed();
return PrintButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_ReasonCodeCancelDropDown(String attributeName, String expectedValue){
if(ReasonCodeCancelDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReasonCodeCancelDropDown(){
try{
ReasonCodeCancelDropDown.isDisplayed();
return ReasonCodeCancelDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReasonCodeCancelDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ReasonCodeCancelDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ReasonCodeCancelDropDown(String inputdata){
new Select (ReasonCodeCancelDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ReasonCodeCancelDropDown(){
return new Select (ReasonCodeCancelDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ReasonCodeCancelDropDown(){
return new Select (ReasonCodeCancelDropDown).getFirstSelectedOption().getAttribute("value");
}

}
