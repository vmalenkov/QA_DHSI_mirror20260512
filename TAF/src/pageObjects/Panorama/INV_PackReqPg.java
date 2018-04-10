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
public class INV_PackReqPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form']/table[1]/tbody/tr/th[contains(.,'Pack Requisition')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids5108']")
private WebElement ShipToHPLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids5096']")
private WebElement RequisitionTypeLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids5121']")
private WebElement PickupDateDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids5143']")
private WebElement ReqStatusLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids5095']")
private WebElement ReqIDLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:deliveryMethodRequisition']")
private WebElement DeliveryMethodDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:containerItemTable:0:packedQty']")
private WebElement PickedQTYTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:containerItemTable:0:remainingQuantityToPackOutput']")
private WebElement RemainingQTYToPackTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:addButton']")
private WebElement AddContainerButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:ContainerTable:0:selection']")
private WebElement Container1CheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:shippingContainerLabelLabelMenuId']")
private WebElement PrintShippingLabelDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:shippingContainerLabelPrintLabelIdAjax']")
private WebElement PrintLabelsButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:packingReportLabelMenuId']")
private WebElement PackingReportDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:packingReportPrintLabelIdAjax']")
private WebElement PrintReportButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:cancelReqBtnId']")
private WebElement CancelRequisitionButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids6797']")
private WebElement NotDeliveredButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids6798']")
private WebElement ResetToPackedButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids6799']")
private WebElement DeliveredButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids6802']")
private WebElement AttachDocumentButton;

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

public WebElement verifyPresent_ShipToHPLabel() throws Exception {
try{
ShipToHPLabel.isDisplayed();
return ShipToHPLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ShipToHPLabel() throws Exception {
try{
ShipToHPLabel.isDisplayed();
if(!ShipToHPLabel.isEnabled()) {
throw new Exception("ShipToHPLabel is not Enabled");
}
return ShipToHPLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShipToHPLabel(){
try{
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

public void click_RequisitionTypeLabel(){
RequisitionTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionTypeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionTypeLabel).click(RequisitionTypeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionTypeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RequisitionTypeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RequisitionTypeLabel() throws Exception {
try{
RequisitionTypeLabel.isDisplayed();
return RequisitionTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_RequisitionTypeLabel() throws Exception {
try{
RequisitionTypeLabel.isDisplayed();
if(!RequisitionTypeLabel.isEnabled()) {
throw new Exception("RequisitionTypeLabel is not Enabled");
}
return RequisitionTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RequisitionTypeLabel(){
try{
return RequisitionTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequisitionTypeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionTypeLabel).perform();
RequisitionTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PickupDateDropDown(String attributeName, String expectedValue){
if(PickupDateDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PickupDateDropDown() throws Exception {
try{
PickupDateDropDown.isDisplayed();
return PickupDateDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_PickupDateDropDown() throws Exception {
try{
PickupDateDropDown.isDisplayed();
if(!PickupDateDropDown.isEnabled()) {
throw new Exception("PickupDateDropDown is not Enabled");
}
return PickupDateDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PickupDateDropDown(){
try{
return PickupDateDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PickupDateDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (PickupDateDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_PickupDateDropDown(String inputdata){
new Select (PickupDateDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PickupDateDropDown(){
return new Select (PickupDateDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PickupDateDropDown(){
return new Select (PickupDateDropDown).getFirstSelectedOption().getAttribute("value");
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

public boolean verifyAttribute_DeliveryMethodDropDown(String attributeName, String expectedValue){
if(DeliveryMethodDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeliveryMethodDropDown() throws Exception {
try{
DeliveryMethodDropDown.isDisplayed();
return DeliveryMethodDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_DeliveryMethodDropDown() throws Exception {
try{
DeliveryMethodDropDown.isDisplayed();
if(!DeliveryMethodDropDown.isEnabled()) {
throw new Exception("DeliveryMethodDropDown is not Enabled");
}
return DeliveryMethodDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeliveryMethodDropDown(){
try{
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

public void fill_PickedQTYTextBox(String expectedValue, long millis) throws Exception {
PickedQTYTextBox.clear();
if(expectedValue.trim().length()>0){
PickedQTYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PickedQTYTextBox(){
PickedQTYTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PickedQTYTextBox(){
PickedQTYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PickedQTYTextBox(){
return PickedQTYTextBox.getAttribute("value");
}

public void assertText_PickedQTYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PickedQTYTextBox.getText());
}

public boolean verifyText_PickedQTYTextBox(String expectedValue){
if(PickedQTYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PickedQTYTextBox(String attributeName, String expectedValue){
if(PickedQTYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PickedQTYTextBox() throws Exception {
try{
PickedQTYTextBox.isDisplayed();
return PickedQTYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_PickedQTYTextBox() throws Exception {
try{
PickedQTYTextBox.isDisplayed();
if(!PickedQTYTextBox.isEnabled()) {
throw new Exception("PickedQTYTextBox is not Enabled");
}
return PickedQTYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PickedQTYTextBox(){
try{
return PickedQTYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PickedQTYTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PickedQTYTextBox).perform();
PickedQTYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RemainingQTYToPackTextBox(String expectedValue, long millis) throws Exception {
RemainingQTYToPackTextBox.clear();
if(expectedValue.trim().length()>0){
RemainingQTYToPackTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RemainingQTYToPackTextBox(){
RemainingQTYToPackTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RemainingQTYToPackTextBox(){
RemainingQTYToPackTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RemainingQTYToPackTextBox(){
return RemainingQTYToPackTextBox.getAttribute("value");
}

public void assertText_RemainingQTYToPackTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RemainingQTYToPackTextBox.getText());
}

public boolean verifyText_RemainingQTYToPackTextBox(String expectedValue){
if(RemainingQTYToPackTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RemainingQTYToPackTextBox(String attributeName, String expectedValue){
if(RemainingQTYToPackTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RemainingQTYToPackTextBox() throws Exception {
try{
RemainingQTYToPackTextBox.isDisplayed();
return RemainingQTYToPackTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_RemainingQTYToPackTextBox() throws Exception {
try{
RemainingQTYToPackTextBox.isDisplayed();
if(!RemainingQTYToPackTextBox.isEnabled()) {
throw new Exception("RemainingQTYToPackTextBox is not Enabled");
}
return RemainingQTYToPackTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RemainingQTYToPackTextBox(){
try{
return RemainingQTYToPackTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RemainingQTYToPackTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RemainingQTYToPackTextBox).perform();
RemainingQTYToPackTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddContainerButton(){
AddContainerButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddContainerButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddContainerButton).click(AddContainerButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddContainerButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddContainerButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddContainerButton(String attributeName, String expectedValue){
if(AddContainerButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddContainerButton() throws Exception {
try{
AddContainerButton.isDisplayed();
return AddContainerButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_AddContainerButton() throws Exception {
try{
AddContainerButton.isDisplayed();
if(!AddContainerButton.isEnabled()) {
throw new Exception("AddContainerButton is not Enabled");
}
return AddContainerButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddContainerButton(){
try{
return AddContainerButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_Container1CheckBox(String attributeName, String expectedValue){
if(Container1CheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Container1CheckBox() throws Exception {
try{
Container1CheckBox.isDisplayed();
return Container1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_Container1CheckBox() throws Exception {
try{
Container1CheckBox.isDisplayed();
if(!Container1CheckBox.isEnabled()) {
throw new Exception("Container1CheckBox is not Enabled");
}
return Container1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Container1CheckBox(){
try{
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

public boolean verifyAttribute_PrintShippingLabelDropDown(String attributeName, String expectedValue){
if(PrintShippingLabelDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintShippingLabelDropDown() throws Exception {
try{
PrintShippingLabelDropDown.isDisplayed();
return PrintShippingLabelDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_PrintShippingLabelDropDown() throws Exception {
try{
PrintShippingLabelDropDown.isDisplayed();
if(!PrintShippingLabelDropDown.isEnabled()) {
throw new Exception("PrintShippingLabelDropDown is not Enabled");
}
return PrintShippingLabelDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintShippingLabelDropDown(){
try{
return PrintShippingLabelDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PrintShippingLabelDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (PrintShippingLabelDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_PrintShippingLabelDropDown(String inputdata){
new Select (PrintShippingLabelDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PrintShippingLabelDropDown(){
return new Select (PrintShippingLabelDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PrintShippingLabelDropDown(){
return new Select (PrintShippingLabelDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_PrintLabelsButton(){
PrintLabelsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintLabelsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PrintLabelsButton).click(PrintLabelsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintLabelsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintLabelsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintLabelsButton(String attributeName, String expectedValue){
if(PrintLabelsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintLabelsButton() throws Exception {
try{
PrintLabelsButton.isDisplayed();
return PrintLabelsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_PrintLabelsButton() throws Exception {
try{
PrintLabelsButton.isDisplayed();
if(!PrintLabelsButton.isEnabled()) {
throw new Exception("PrintLabelsButton is not Enabled");
}
return PrintLabelsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintLabelsButton(){
try{
return PrintLabelsButton;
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

public WebElement verifyPresent_PackingReportDropDown() throws Exception {
try{
PackingReportDropDown.isDisplayed();
return PackingReportDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_PackingReportDropDown() throws Exception {
try{
PackingReportDropDown.isDisplayed();
if(!PackingReportDropDown.isEnabled()) {
throw new Exception("PackingReportDropDown is not Enabled");
}
return PackingReportDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PackingReportDropDown(){
try{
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

public void click_PrintReportButton(){
PrintReportButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintReportButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PrintReportButton).click(PrintReportButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintReportButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintReportButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintReportButton(String attributeName, String expectedValue){
if(PrintReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintReportButton() throws Exception {
try{
PrintReportButton.isDisplayed();
return PrintReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_PrintReportButton() throws Exception {
try{
PrintReportButton.isDisplayed();
if(!PrintReportButton.isEnabled()) {
throw new Exception("PrintReportButton is not Enabled");
}
return PrintReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PrintReportButton(){
try{
return PrintReportButton;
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

public WebElement verifyPresent_NotDeliveredButton() throws Exception {
try{
NotDeliveredButton.isDisplayed();
return NotDeliveredButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_NotDeliveredButton() throws Exception {
try{
NotDeliveredButton.isDisplayed();
if(!NotDeliveredButton.isEnabled()) {
throw new Exception("NotDeliveredButton is not Enabled");
}
return NotDeliveredButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NotDeliveredButton(){
try{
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

public WebElement verifyPresent_ResetToPackedButton() throws Exception {
try{
ResetToPackedButton.isDisplayed();
return ResetToPackedButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ResetToPackedButton() throws Exception {
try{
ResetToPackedButton.isDisplayed();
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

public WebElement verifyPresent_DeliveredButton() throws Exception {
try{
DeliveredButton.isDisplayed();
return DeliveredButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_DeliveredButton() throws Exception {
try{
DeliveredButton.isDisplayed();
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
return DeliveredButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AttachDocumentButton(){
AttachDocumentButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AttachDocumentButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AttachDocumentButton).click(AttachDocumentButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AttachDocumentButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AttachDocumentButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AttachDocumentButton(String attributeName, String expectedValue){
if(AttachDocumentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AttachDocumentButton() throws Exception {
try{
AttachDocumentButton.isDisplayed();
return AttachDocumentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_AttachDocumentButton() throws Exception {
try{
AttachDocumentButton.isDisplayed();
if(!AttachDocumentButton.isEnabled()) {
throw new Exception("AttachDocumentButton is not Enabled");
}
return AttachDocumentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AttachDocumentButton(){
try{
return AttachDocumentButton;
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

public WebElement verifyPresent_CompletePackingButton() throws Exception {
try{
CompletePackingButton.isDisplayed();
return CompletePackingButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_CompletePackingButton() throws Exception {
try{
CompletePackingButton.isDisplayed();
if(!CompletePackingButton.isEnabled()) {
throw new Exception("CompletePackingButton is not Enabled");
}
return CompletePackingButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CompletePackingButton(){
try{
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

public WebElement verifyPresent_CompleteShippingButton() throws Exception {
try{
CompleteShippingButton.isDisplayed();
return CompleteShippingButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_CompleteShippingButton() throws Exception {
try{
CompleteShippingButton.isDisplayed();
if(!CompleteShippingButton.isEnabled()) {
throw new Exception("CompleteShippingButton is not Enabled");
}
return CompleteShippingButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CompleteShippingButton(){
try{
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

public WebElement verifyPresent_SaveAsDraftButton() throws Exception {
try{
SaveAsDraftButton.isDisplayed();
return SaveAsDraftButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_SaveAsDraftButton() throws Exception {
try{
SaveAsDraftButton.isDisplayed();
if(!SaveAsDraftButton.isEnabled()) {
throw new Exception("SaveAsDraftButton is not Enabled");
}
return SaveAsDraftButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveAsDraftButton(){
try{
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

public WebElement verifyPresent_CompletePackingToTransitShippingButton() throws Exception {
try{
CompletePackingToTransitShippingButton.isDisplayed();
return CompletePackingToTransitShippingButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_CompletePackingToTransitShippingButton() throws Exception {
try{
CompletePackingToTransitShippingButton.isDisplayed();
if(!CompletePackingToTransitShippingButton.isEnabled()) {
throw new Exception("CompletePackingToTransitShippingButton is not Enabled");
}
return CompletePackingToTransitShippingButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CompletePackingToTransitShippingButton(){
try{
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

public WebElement verifyPresent_GenerateShippingManifestButton() throws Exception {
try{
GenerateShippingManifestButton.isDisplayed();
return GenerateShippingManifestButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_GenerateShippingManifestButton() throws Exception {
try{
GenerateShippingManifestButton.isDisplayed();
if(!GenerateShippingManifestButton.isEnabled()) {
throw new Exception("GenerateShippingManifestButton is not Enabled");
}
return GenerateShippingManifestButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenerateShippingManifestButton(){
try{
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

}
