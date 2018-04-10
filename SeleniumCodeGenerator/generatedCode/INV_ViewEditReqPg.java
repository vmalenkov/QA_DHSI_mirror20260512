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
public class INV_ViewEditReqPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form']/table[2]/tbody/tr/th[contains(.,'View/Edit Requisition') ]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids84741']")
private WebElement SaveReqTopButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids84751']")
private WebElement SubmitReqTopButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids8483']")
private WebElement CreateNewReqTopButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids8484']")
private WebElement CancelTopButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:NavigationButtonreport_btn_id1']/input")
private WebElement PrintTopButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids8338']")
private WebElement ReqIDLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids8340b']")
private WebElement ReqTypeLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:requestorHPOutput']")
private WebElement ShipToHPTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids8350']")
private WebElement RequstorReqDateLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids8354']")
private WebElement ShipToAddressDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids8363']")
private WebElement BillToAddressDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids8372']")
private WebElement RequiredDeliveryDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids8377']")
private WebElement RequestedDateLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:preferred_delivery']")
private WebElement PreferredDeliveryMethodDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:replenishmentHP_dd']")
private WebElement ShipFromHPDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:replenishmentHP_dd']")
private WebElement ReqStatusLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids8409']")
private WebElement ShowHistoryButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids8410']")
private WebElement AddCatalogueItemsButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids8411']")
private WebElement AddOrderSetButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:ManageRequisitionsSelectAllButton']")
private WebElement SelectAllButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:ManageRequisitionsSelectNoneButton']")
private WebElement DeselectAllButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids8467']")
private WebElement ReconcileButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids8468']")
private WebElement RemoveLineItemsButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:invoiceStatusResetBtnId']")
private WebElement ResetInvoiceStatusButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:ManageRequisitions:0:selection']")
private WebElement FirstLineItemCheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids8474']")
private WebElement SaveReqButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids8475']")
private WebElement SubmitReqButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids8482']")
private WebElement CreateNewReqButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids8479']")
private WebElement CancelButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:NavigationButtonreport_btn_id']/input")
private WebElement PrintButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids8478']")
private WebElement CancelRequisitionButton;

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

public WebElement verifyPresent_PageTitleLabel() throws Exception {
try{
PageTitleLabel.isDisplayed();
return PageTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_PageTitleLabel() throws Exception {
try{
PageTitleLabel.isDisplayed();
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

public void click_SaveReqTopButton(){
SaveReqTopButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveReqTopButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveReqTopButton).click(SaveReqTopButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveReqTopButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveReqTopButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveReqTopButton(String attributeName, String expectedValue){
if(SaveReqTopButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveReqTopButton() throws Exception {
try{
SaveReqTopButton.isDisplayed();
return SaveReqTopButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_SaveReqTopButton() throws Exception {
try{
SaveReqTopButton.isDisplayed();
if(!SaveReqTopButton.isEnabled()) {
throw new Exception("SaveReqTopButton is not Enabled");
}
return SaveReqTopButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveReqTopButton(){
try{
return SaveReqTopButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SubmitReqTopButton(){
SubmitReqTopButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitReqTopButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitReqTopButton).click(SubmitReqTopButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitReqTopButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubmitReqTopButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SubmitReqTopButton(String attributeName, String expectedValue){
if(SubmitReqTopButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitReqTopButton() throws Exception {
try{
SubmitReqTopButton.isDisplayed();
return SubmitReqTopButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_SubmitReqTopButton() throws Exception {
try{
SubmitReqTopButton.isDisplayed();
if(!SubmitReqTopButton.isEnabled()) {
throw new Exception("SubmitReqTopButton is not Enabled");
}
return SubmitReqTopButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubmitReqTopButton(){
try{
return SubmitReqTopButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateNewReqTopButton(){
CreateNewReqTopButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewReqTopButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CreateNewReqTopButton).click(CreateNewReqTopButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewReqTopButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateNewReqTopButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateNewReqTopButton(String attributeName, String expectedValue){
if(CreateNewReqTopButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateNewReqTopButton() throws Exception {
try{
CreateNewReqTopButton.isDisplayed();
return CreateNewReqTopButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_CreateNewReqTopButton() throws Exception {
try{
CreateNewReqTopButton.isDisplayed();
if(!CreateNewReqTopButton.isEnabled()) {
throw new Exception("CreateNewReqTopButton is not Enabled");
}
return CreateNewReqTopButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateNewReqTopButton(){
try{
return CreateNewReqTopButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelTopButton(){
CancelTopButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelTopButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CancelTopButton).click(CancelTopButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelTopButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelTopButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelTopButton(String attributeName, String expectedValue){
if(CancelTopButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelTopButton() throws Exception {
try{
CancelTopButton.isDisplayed();
return CancelTopButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_CancelTopButton() throws Exception {
try{
CancelTopButton.isDisplayed();
if(!CancelTopButton.isEnabled()) {
throw new Exception("CancelTopButton is not Enabled");
}
return CancelTopButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelTopButton(){
try{
return CancelTopButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PrintTopButton(){
PrintTopButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintTopButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PrintTopButton).click(PrintTopButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintTopButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintTopButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintTopButton(String attributeName, String expectedValue){
if(PrintTopButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintTopButton() throws Exception {
try{
PrintTopButton.isDisplayed();
return PrintTopButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_PrintTopButton() throws Exception {
try{
PrintTopButton.isDisplayed();
if(!PrintTopButton.isEnabled()) {
throw new Exception("PrintTopButton is not Enabled");
}
return PrintTopButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintTopButton(){
try{
return PrintTopButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReqIDLabel(){
ReqIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReqIDLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReqIDLabel).click(ReqIDLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReqIDLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReqIDLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ReqIDLabel() throws Exception {
try{
ReqIDLabel.isDisplayed();
return ReqIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ReqIDLabel() throws Exception {
try{
ReqIDLabel.isDisplayed();
if(!ReqIDLabel.isEnabled()) {
throw new Exception("ReqIDLabel is not Enabled");
}
return ReqIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReqIDLabel(){
try{
return ReqIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReqIDLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReqIDLabel).perform();
ReqIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReqTypeLabel(){
ReqTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReqTypeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReqTypeLabel).click(ReqTypeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReqTypeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReqTypeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ReqTypeLabel(){
return ReqTypeLabel.getText();
}

public void assertText_ReqTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReqTypeLabel.getText());
}

public boolean verifyText_ReqTypeLabel(String expectedValue){
if(ReqTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReqTypeLabel(String attributeName, String expectedValue){
if(ReqTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReqTypeLabel() throws Exception {
try{
ReqTypeLabel.isDisplayed();
return ReqTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ReqTypeLabel() throws Exception {
try{
ReqTypeLabel.isDisplayed();
if(!ReqTypeLabel.isEnabled()) {
throw new Exception("ReqTypeLabel is not Enabled");
}
return ReqTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReqTypeLabel(){
try{
return ReqTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReqTypeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReqTypeLabel).perform();
ReqTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ShipToHPTextBox(String expectedValue, long millis) throws Exception {
ShipToHPTextBox.clear();
if(expectedValue.trim().length()>0){
ShipToHPTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ShipToHPTextBox(){
ShipToHPTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPTextBox(){
ShipToHPTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ShipToHPTextBox() throws Exception {
try{
ShipToHPTextBox.isDisplayed();
return ShipToHPTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ShipToHPTextBox() throws Exception {
try{
ShipToHPTextBox.isDisplayed();
if(!ShipToHPTextBox.isEnabled()) {
throw new Exception("ShipToHPTextBox is not Enabled");
}
return ShipToHPTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipToHPTextBox(){
try{
return ShipToHPTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipToHPTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToHPTextBox).perform();
ShipToHPTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequstorReqDateLabel(){
RequstorReqDateLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequstorReqDateLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequstorReqDateLabel).click(RequstorReqDateLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequstorReqDateLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RequstorReqDateLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RequstorReqDateLabel(){
return RequstorReqDateLabel.getText();
}

public void assertText_RequstorReqDateLabel(String expectedValue){
Assert.assertEquals(expectedValue, RequstorReqDateLabel.getText());
}

public boolean verifyText_RequstorReqDateLabel(String expectedValue){
if(RequstorReqDateLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequstorReqDateLabel(String attributeName, String expectedValue){
if(RequstorReqDateLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequstorReqDateLabel() throws Exception {
try{
RequstorReqDateLabel.isDisplayed();
return RequstorReqDateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_RequstorReqDateLabel() throws Exception {
try{
RequstorReqDateLabel.isDisplayed();
if(!RequstorReqDateLabel.isEnabled()) {
throw new Exception("RequstorReqDateLabel is not Enabled");
}
return RequstorReqDateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequstorReqDateLabel(){
try{
return RequstorReqDateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequstorReqDateLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequstorReqDateLabel).perform();
RequstorReqDateLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShipToAddressDropDown(String attributeName, String expectedValue){
if(ShipToAddressDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipToAddressDropDown() throws Exception {
try{
ShipToAddressDropDown.isDisplayed();
return ShipToAddressDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ShipToAddressDropDown() throws Exception {
try{
ShipToAddressDropDown.isDisplayed();
if(!ShipToAddressDropDown.isEnabled()) {
throw new Exception("ShipToAddressDropDown is not Enabled");
}
return ShipToAddressDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipToAddressDropDown(){
try{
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

public WebElement verifyPresent_BillToAddressDropDown() throws Exception {
try{
BillToAddressDropDown.isDisplayed();
return BillToAddressDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_BillToAddressDropDown() throws Exception {
try{
BillToAddressDropDown.isDisplayed();
if(!BillToAddressDropDown.isEnabled()) {
throw new Exception("BillToAddressDropDown is not Enabled");
}
return BillToAddressDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BillToAddressDropDown(){
try{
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

public boolean verifyAttribute_RequiredDeliveryDropDown(String attributeName, String expectedValue){
if(RequiredDeliveryDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequiredDeliveryDropDown() throws Exception {
try{
RequiredDeliveryDropDown.isDisplayed();
return RequiredDeliveryDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_RequiredDeliveryDropDown() throws Exception {
try{
RequiredDeliveryDropDown.isDisplayed();
if(!RequiredDeliveryDropDown.isEnabled()) {
throw new Exception("RequiredDeliveryDropDown is not Enabled");
}
return RequiredDeliveryDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequiredDeliveryDropDown(){
try{
return RequiredDeliveryDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RequiredDeliveryDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (RequiredDeliveryDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_RequiredDeliveryDropDown(String inputdata){
new Select (RequiredDeliveryDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_RequiredDeliveryDropDown(){
return new Select (RequiredDeliveryDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_RequiredDeliveryDropDown(){
return new Select (RequiredDeliveryDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_RequestedDateLabel(){
RequestedDateLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequestedDateLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequestedDateLabel).click(RequestedDateLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequestedDateLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RequestedDateLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RequestedDateLabel(){
return RequestedDateLabel.getText();
}

public void assertText_RequestedDateLabel(String expectedValue){
Assert.assertEquals(expectedValue, RequestedDateLabel.getText());
}

public boolean verifyText_RequestedDateLabel(String expectedValue){
if(RequestedDateLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequestedDateLabel(String attributeName, String expectedValue){
if(RequestedDateLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequestedDateLabel() throws Exception {
try{
RequestedDateLabel.isDisplayed();
return RequestedDateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_RequestedDateLabel() throws Exception {
try{
RequestedDateLabel.isDisplayed();
if(!RequestedDateLabel.isEnabled()) {
throw new Exception("RequestedDateLabel is not Enabled");
}
return RequestedDateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequestedDateLabel(){
try{
return RequestedDateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequestedDateLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequestedDateLabel).perform();
RequestedDateLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PreferredDeliveryMethodDropDown(String attributeName, String expectedValue){
if(PreferredDeliveryMethodDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PreferredDeliveryMethodDropDown() throws Exception {
try{
PreferredDeliveryMethodDropDown.isDisplayed();
return PreferredDeliveryMethodDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_PreferredDeliveryMethodDropDown() throws Exception {
try{
PreferredDeliveryMethodDropDown.isDisplayed();
if(!PreferredDeliveryMethodDropDown.isEnabled()) {
throw new Exception("PreferredDeliveryMethodDropDown is not Enabled");
}
return PreferredDeliveryMethodDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PreferredDeliveryMethodDropDown(){
try{
return PreferredDeliveryMethodDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PreferredDeliveryMethodDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (PreferredDeliveryMethodDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_PreferredDeliveryMethodDropDown(String inputdata){
new Select (PreferredDeliveryMethodDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PreferredDeliveryMethodDropDown(){
return new Select (PreferredDeliveryMethodDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PreferredDeliveryMethodDropDown(){
return new Select (PreferredDeliveryMethodDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_ShipFromHPDropDown(String attributeName, String expectedValue){
if(ShipFromHPDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipFromHPDropDown() throws Exception {
try{
ShipFromHPDropDown.isDisplayed();
return ShipFromHPDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ShipFromHPDropDown() throws Exception {
try{
ShipFromHPDropDown.isDisplayed();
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
return ShipFromHPDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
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

public void click_ReqStatusLabel(){
ReqStatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReqStatusLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReqStatusLabel).click(ReqStatusLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReqStatusLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReqStatusLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ReqStatusLabel() throws Exception {
try{
ReqStatusLabel.isDisplayed();
return ReqStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ReqStatusLabel() throws Exception {
try{
ReqStatusLabel.isDisplayed();
if(!ReqStatusLabel.isEnabled()) {
throw new Exception("ReqStatusLabel is not Enabled");
}
return ReqStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReqStatusLabel(){
try{
return ReqStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReqStatusLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReqStatusLabel).perform();
ReqStatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowHistoryButton(){
ShowHistoryButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowHistoryButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShowHistoryButton).click(ShowHistoryButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowHistoryButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShowHistoryButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShowHistoryButton(String attributeName, String expectedValue){
if(ShowHistoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShowHistoryButton() throws Exception {
try{
ShowHistoryButton.isDisplayed();
return ShowHistoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ShowHistoryButton() throws Exception {
try{
ShowHistoryButton.isDisplayed();
if(!ShowHistoryButton.isEnabled()) {
throw new Exception("ShowHistoryButton is not Enabled");
}
return ShowHistoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShowHistoryButton(){
try{
return ShowHistoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddCatalogueItemsButton(){
AddCatalogueItemsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddCatalogueItemsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddCatalogueItemsButton).click(AddCatalogueItemsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddCatalogueItemsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddCatalogueItemsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddCatalogueItemsButton(String attributeName, String expectedValue){
if(AddCatalogueItemsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddCatalogueItemsButton() throws Exception {
try{
AddCatalogueItemsButton.isDisplayed();
return AddCatalogueItemsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_AddCatalogueItemsButton() throws Exception {
try{
AddCatalogueItemsButton.isDisplayed();
if(!AddCatalogueItemsButton.isEnabled()) {
throw new Exception("AddCatalogueItemsButton is not Enabled");
}
return AddCatalogueItemsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddCatalogueItemsButton(){
try{
return AddCatalogueItemsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddOrderSetButton(){
AddOrderSetButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddOrderSetButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddOrderSetButton).click(AddOrderSetButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddOrderSetButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddOrderSetButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddOrderSetButton(String attributeName, String expectedValue){
if(AddOrderSetButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddOrderSetButton() throws Exception {
try{
AddOrderSetButton.isDisplayed();
return AddOrderSetButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_AddOrderSetButton() throws Exception {
try{
AddOrderSetButton.isDisplayed();
if(!AddOrderSetButton.isEnabled()) {
throw new Exception("AddOrderSetButton is not Enabled");
}
return AddOrderSetButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddOrderSetButton(){
try{
return AddOrderSetButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SelectAllButton(){
SelectAllButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SelectAllButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SelectAllButton).click(SelectAllButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SelectAllButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SelectAllButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SelectAllButton(String attributeName, String expectedValue){
if(SelectAllButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectAllButton() throws Exception {
try{
SelectAllButton.isDisplayed();
return SelectAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_SelectAllButton() throws Exception {
try{
SelectAllButton.isDisplayed();
if(!SelectAllButton.isEnabled()) {
throw new Exception("SelectAllButton is not Enabled");
}
return SelectAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectAllButton(){
try{
return SelectAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DeselectAllButton(){
DeselectAllButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeselectAllButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DeselectAllButton).click(DeselectAllButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeselectAllButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeselectAllButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeselectAllButton(String attributeName, String expectedValue){
if(DeselectAllButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeselectAllButton() throws Exception {
try{
DeselectAllButton.isDisplayed();
return DeselectAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_DeselectAllButton() throws Exception {
try{
DeselectAllButton.isDisplayed();
if(!DeselectAllButton.isEnabled()) {
throw new Exception("DeselectAllButton is not Enabled");
}
return DeselectAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeselectAllButton(){
try{
return DeselectAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReconcileButton(){
ReconcileButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReconcileButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReconcileButton).click(ReconcileButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReconcileButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReconcileButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReconcileButton(String attributeName, String expectedValue){
if(ReconcileButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReconcileButton() throws Exception {
try{
ReconcileButton.isDisplayed();
return ReconcileButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ReconcileButton() throws Exception {
try{
ReconcileButton.isDisplayed();
if(!ReconcileButton.isEnabled()) {
throw new Exception("ReconcileButton is not Enabled");
}
return ReconcileButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReconcileButton(){
try{
return ReconcileButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RemoveLineItemsButton(){
RemoveLineItemsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RemoveLineItemsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RemoveLineItemsButton).click(RemoveLineItemsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RemoveLineItemsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RemoveLineItemsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RemoveLineItemsButton(String attributeName, String expectedValue){
if(RemoveLineItemsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RemoveLineItemsButton() throws Exception {
try{
RemoveLineItemsButton.isDisplayed();
return RemoveLineItemsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_RemoveLineItemsButton() throws Exception {
try{
RemoveLineItemsButton.isDisplayed();
if(!RemoveLineItemsButton.isEnabled()) {
throw new Exception("RemoveLineItemsButton is not Enabled");
}
return RemoveLineItemsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RemoveLineItemsButton(){
try{
return RemoveLineItemsButton;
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

public WebElement verifyPresent_ResetInvoiceStatusButton() throws Exception {
try{
ResetInvoiceStatusButton.isDisplayed();
return ResetInvoiceStatusButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ResetInvoiceStatusButton() throws Exception {
try{
ResetInvoiceStatusButton.isDisplayed();
if(!ResetInvoiceStatusButton.isEnabled()) {
throw new Exception("ResetInvoiceStatusButton is not Enabled");
}
return ResetInvoiceStatusButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResetInvoiceStatusButton(){
try{
return ResetInvoiceStatusButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_FirstLineItemCheckBox(String attributeName, String expectedValue){
if(FirstLineItemCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstLineItemCheckBox() throws Exception {
try{
FirstLineItemCheckBox.isDisplayed();
return FirstLineItemCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_FirstLineItemCheckBox() throws Exception {
try{
FirstLineItemCheckBox.isDisplayed();
if(!FirstLineItemCheckBox.isEnabled()) {
throw new Exception("FirstLineItemCheckBox is not Enabled");
}
return FirstLineItemCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstLineItemCheckBox(){
try{
return FirstLineItemCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_FirstLineItemCheckBox(){
if(!FirstLineItemCheckBox.isSelected()){
FirstLineItemCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_FirstLineItemCheckBox(){
if(FirstLineItemCheckBox.isSelected()){
FirstLineItemCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_FirstLineItemCheckBox(){
return FirstLineItemCheckBox.isSelected();
}

public void click_SaveReqButton(){
SaveReqButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveReqButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveReqButton).click(SaveReqButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveReqButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveReqButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveReqButton(String attributeName, String expectedValue){
if(SaveReqButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveReqButton() throws Exception {
try{
SaveReqButton.isDisplayed();
return SaveReqButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_SaveReqButton() throws Exception {
try{
SaveReqButton.isDisplayed();
if(!SaveReqButton.isEnabled()) {
throw new Exception("SaveReqButton is not Enabled");
}
return SaveReqButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveReqButton(){
try{
return SaveReqButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SubmitReqButton(){
SubmitReqButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitReqButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitReqButton).click(SubmitReqButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitReqButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubmitReqButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SubmitReqButton(String attributeName, String expectedValue){
if(SubmitReqButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitReqButton() throws Exception {
try{
SubmitReqButton.isDisplayed();
return SubmitReqButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_SubmitReqButton() throws Exception {
try{
SubmitReqButton.isDisplayed();
if(!SubmitReqButton.isEnabled()) {
throw new Exception("SubmitReqButton is not Enabled");
}
return SubmitReqButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubmitReqButton(){
try{
return SubmitReqButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateNewReqButton(){
CreateNewReqButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewReqButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CreateNewReqButton).click(CreateNewReqButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewReqButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateNewReqButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateNewReqButton(String attributeName, String expectedValue){
if(CreateNewReqButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateNewReqButton() throws Exception {
try{
CreateNewReqButton.isDisplayed();
return CreateNewReqButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_CreateNewReqButton() throws Exception {
try{
CreateNewReqButton.isDisplayed();
if(!CreateNewReqButton.isEnabled()) {
throw new Exception("CreateNewReqButton is not Enabled");
}
return CreateNewReqButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateNewReqButton(){
try{
return CreateNewReqButton;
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

public WebElement verifyPresent_CancelButton() throws Exception {
try{
CancelButton.isDisplayed();
return CancelButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_CancelButton() throws Exception {
try{
CancelButton.isDisplayed();
if(!CancelButton.isEnabled()) {
throw new Exception("CancelButton is not Enabled");
}
return CancelButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelButton(){
try{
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

public WebElement verifyPresent_PrintButton() throws Exception {
try{
PrintButton.isDisplayed();
return PrintButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_PrintButton() throws Exception {
try{
PrintButton.isDisplayed();
if(!PrintButton.isEnabled()) {
throw new Exception("PrintButton is not Enabled");
}
return PrintButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintButton(){
try{
return PrintButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelRequisitionButton(){
CancelRequisitionButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelRequisitionButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CancelRequisitionButton).click(CancelRequisitionButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelRequisitionButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelRequisitionButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelRequisitionButton(String attributeName, String expectedValue){
if(CancelRequisitionButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelRequisitionButton() throws Exception {
try{
CancelRequisitionButton.isDisplayed();
return CancelRequisitionButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_CancelRequisitionButton() throws Exception {
try{
CancelRequisitionButton.isDisplayed();
if(!CancelRequisitionButton.isEnabled()) {
throw new Exception("CancelRequisitionButton is not Enabled");
}
return CancelRequisitionButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelRequisitionButton(){
try{
return CancelRequisitionButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
