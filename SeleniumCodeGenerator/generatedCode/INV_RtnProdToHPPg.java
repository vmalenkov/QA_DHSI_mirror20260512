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
public class INV_RtnProdToHPPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form']/table[1]/tbody/tr/th[contains(.,'Return Product to Holding Point')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids9475']")
private WebElement ShipFromHPLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids9476']")
private WebElement ShipToHPLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids9485']")
private WebElement ReturnTypeDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids9489']")
private WebElement RequisitionReturnDateLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids9466']")
private WebElement RetStatusLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids9465']")
private WebElement RetIDLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids9548']")
private WebElement AddAdditionalLineItemButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids9549']")
private WebElement CancelLineItemButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:resetInvoiceButtonId']")
private WebElement ResetInvoiceStatusButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsanew253']")
private WebElement DuplicateLineItemButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:savePayerCodeBtnId']")
private WebElement SaveLineItemButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids9551']")
private WebElement FilterLineItemButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:lineItemListTable:0:multiSelectCatItem']")
private WebElement SelectLineItem1CheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:lineItemListTable:0:closedDetailsImage']")
private WebElement ExpandLineItem1Button;

@FindBy(how=How.XPATH, using=".//*[@id='form:lineItemListTable:0:requestedQty']")
private WebElement RequestedRetQTY1TextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids9639']")
private WebElement SubmitReturnButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids9641']")
private WebElement CancelButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids9640']")
private WebElement CancelReturnButton;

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

public boolean verifyAttribute_ReturnTypeDropDown(String attributeName, String expectedValue){
if(ReturnTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnTypeDropDown(){
try{
ReturnTypeDropDown.isDisplayed();
return ReturnTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReturnTypeDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ReturnTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ReturnTypeDropDown(String inputdata){
new Select (ReturnTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ReturnTypeDropDown(){
return new Select (ReturnTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ReturnTypeDropDown(){
return new Select (ReturnTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_RequisitionReturnDateLabel(){
RequisitionReturnDateLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionReturnDateLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionReturnDateLabel).click(RequisitionReturnDateLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionReturnDateLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RequisitionReturnDateLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RequisitionReturnDateLabel(){
return RequisitionReturnDateLabel.getText();
}

public void assertText_RequisitionReturnDateLabel(String expectedValue){
Assert.assertEquals(expectedValue, RequisitionReturnDateLabel.getText());
}

public boolean verifyText_RequisitionReturnDateLabel(String expectedValue){
if(RequisitionReturnDateLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequisitionReturnDateLabel(String attributeName, String expectedValue){
if(RequisitionReturnDateLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequisitionReturnDateLabel(){
try{
RequisitionReturnDateLabel.isDisplayed();
return RequisitionReturnDateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequisitionReturnDateLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionReturnDateLabel).perform();
RequisitionReturnDateLabel.click();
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

public void click_AddAdditionalLineItemButton(){
AddAdditionalLineItemButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddAdditionalLineItemButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddAdditionalLineItemButton).click(AddAdditionalLineItemButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddAdditionalLineItemButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddAdditionalLineItemButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddAdditionalLineItemButton(String attributeName, String expectedValue){
if(AddAdditionalLineItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddAdditionalLineItemButton(){
try{
AddAdditionalLineItemButton.isDisplayed();
return AddAdditionalLineItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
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

public void click_ResetInvoiceStatusButton(){
ResetInvoiceStatusButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResetInvoiceStatusButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ResetInvoiceStatusButton).click(ResetInvoiceStatusButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResetInvoiceStatusButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResetInvoiceStatusButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ResetInvoiceStatusButton(String attributeName, String expectedValue){
if(ResetInvoiceStatusButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResetInvoiceStatusButton(){
try{
ResetInvoiceStatusButton.isDisplayed();
return ResetInvoiceStatusButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DuplicateLineItemButton(){
DuplicateLineItemButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DuplicateLineItemButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DuplicateLineItemButton).click(DuplicateLineItemButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DuplicateLineItemButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DuplicateLineItemButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DuplicateLineItemButton(String attributeName, String expectedValue){
if(DuplicateLineItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DuplicateLineItemButton(){
try{
DuplicateLineItemButton.isDisplayed();
return DuplicateLineItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveLineItemButton(){
SaveLineItemButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveLineItemButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveLineItemButton).click(SaveLineItemButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveLineItemButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveLineItemButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveLineItemButton(String attributeName, String expectedValue){
if(SaveLineItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveLineItemButton(){
try{
SaveLineItemButton.isDisplayed();
return SaveLineItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_FilterLineItemButton(){
FilterLineItemButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FilterLineItemButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FilterLineItemButton).click(FilterLineItemButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FilterLineItemButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FilterLineItemButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_FilterLineItemButton(String attributeName, String expectedValue){
if(FilterLineItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FilterLineItemButton(){
try{
FilterLineItemButton.isDisplayed();
return FilterLineItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SelectLineItem1CheckBox(String attributeName, String expectedValue){
if(SelectLineItem1CheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectLineItem1CheckBox(){
try{
SelectLineItem1CheckBox.isDisplayed();
return SelectLineItem1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectLineItem1CheckBox(){
if(!SelectLineItem1CheckBox.isSelected()){
SelectLineItem1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_SelectLineItem1CheckBox(){
if(SelectLineItem1CheckBox.isSelected()){
SelectLineItem1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectLineItem1CheckBox(){
return SelectLineItem1CheckBox.isSelected();
}

public void click_ExpandLineItem1Button(){
ExpandLineItem1Button.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ExpandLineItem1Button_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ExpandLineItem1Button).click(ExpandLineItem1Button).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ExpandLineItem1Button_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ExpandLineItem1Button);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ExpandLineItem1Button(String attributeName, String expectedValue){
if(ExpandLineItem1Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExpandLineItem1Button(){
try{
ExpandLineItem1Button.isDisplayed();
return ExpandLineItem1Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_RequestedRetQTY1TextBox(String expectedValue, long millis) throws Exception {
RequestedRetQTY1TextBox.clear();
if(expectedValue.trim().length()>0){
RequestedRetQTY1TextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RequestedRetQTY1TextBox(){
RequestedRetQTY1TextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequestedRetQTY1TextBox(){
RequestedRetQTY1TextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RequestedRetQTY1TextBox(){
return RequestedRetQTY1TextBox.getAttribute("value");
}

public void assertText_RequestedRetQTY1TextBox(String expectedValue){
Assert.assertEquals(expectedValue, RequestedRetQTY1TextBox.getText());
}

public boolean verifyText_RequestedRetQTY1TextBox(String expectedValue){
if(RequestedRetQTY1TextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequestedRetQTY1TextBox(String attributeName, String expectedValue){
if(RequestedRetQTY1TextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequestedRetQTY1TextBox(){
try{
RequestedRetQTY1TextBox.isDisplayed();
return RequestedRetQTY1TextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequestedRetQTY1TextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequestedRetQTY1TextBox).perform();
RequestedRetQTY1TextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitReturnButton(){
SubmitReturnButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitReturnButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitReturnButton).click(SubmitReturnButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitReturnButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubmitReturnButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SubmitReturnButton(String attributeName, String expectedValue){
if(SubmitReturnButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitReturnButton(){
try{
SubmitReturnButton.isDisplayed();
return SubmitReturnButton;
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

public void click_CancelReturnButton(){
CancelReturnButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelReturnButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CancelReturnButton).click(CancelReturnButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelReturnButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelReturnButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelReturnButton(String attributeName, String expectedValue){
if(CancelReturnButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelReturnButton(){
try{
CancelReturnButton.isDisplayed();
return CancelReturnButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
