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
public class INV_ApproveReqPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form']/table[1]/tbody/tr/th[contains(.,'Approve Requisition') ]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7700']")
private WebElement ReqIDLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7701']")
private WebElement ReqTypeLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7738']")
private WebElement ShipToHPLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7740']")
private WebElement RequstorReqDateLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:requestedDeliveryPickupDate_year']")
private WebElement PickDateYTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:requestedDeliveryPickupDate_month']")
private WebElement PickDateMTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:requestedDeliveryPickupDate']")
private WebElement PickDateDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7750']")
private WebElement RequiredDeliveryDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7754']")
private WebElement PreferredDeliveryMethodDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7770']")
private WebElement ShipFromHPLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7777']")
private WebElement ReqStatusLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:requisitionItemDataTableSelectAllButton']")
private WebElement SelectAllButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:requisitionItemDataTableSelectNoneButton']")
private WebElement DeselectAllButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:addLineItemButton']")
private WebElement AddLineItemButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7791']")
private WebElement CancelLineItemButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7949']")
private WebElement DenyLineItemButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7788']")
private WebElement AssignLotsHPLsButton;

@FindBy(how=How.XPATH, using=".//span[@id='form:requisitionItemDataTable:0:statusOutput']")
private WebElement FirstLIStatusLabel;

@FindBy(how=How.XPATH, using=".//input[@name='form:requisitionItemDataTable:0:j_id129']")
private WebElement FirstLIApprovedQTYTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:requisitionItemDataTable:0:selection']")
private WebElement FirstLineItemCheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7892']")
private WebElement SaveReqButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7893']")
private WebElement ApproveReqButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7894']")
private WebElement ApproveAndPickButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7897']")
private WebElement DenyReqButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7898']")
private WebElement CancelReqButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids7899']")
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

public WebElement verifyPresent_ReqIDLabel(){
try{
ReqIDLabel.isDisplayed();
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

public WebElement verifyPresent_ReqTypeLabel(){
try{
ReqTypeLabel.isDisplayed();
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

public WebElement verifyPresent_RequstorReqDateLabel(){
try{
RequstorReqDateLabel.isDisplayed();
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

public void fill_PickDateYTextBox(String expectedValue, long millis) throws Exception {
PickDateYTextBox.clear();
if(expectedValue.trim().length()>0){
PickDateYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PickDateYTextBox(){
PickDateYTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PickDateYTextBox(){
PickDateYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PickDateYTextBox(){
return PickDateYTextBox.getAttribute("value");
}

public void assertText_PickDateYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PickDateYTextBox.getText());
}

public boolean verifyText_PickDateYTextBox(String expectedValue){
if(PickDateYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PickDateYTextBox(String attributeName, String expectedValue){
if(PickDateYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PickDateYTextBox(){
try{
PickDateYTextBox.isDisplayed();
return PickDateYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PickDateYTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PickDateYTextBox).perform();
PickDateYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_PickDateMTextBox(String expectedValue, long millis) throws Exception {
PickDateMTextBox.clear();
if(expectedValue.trim().length()>0){
PickDateMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PickDateMTextBox(){
PickDateMTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PickDateMTextBox(){
PickDateMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PickDateMTextBox(){
return PickDateMTextBox.getAttribute("value");
}

public void assertText_PickDateMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PickDateMTextBox.getText());
}

public boolean verifyText_PickDateMTextBox(String expectedValue){
if(PickDateMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PickDateMTextBox(String attributeName, String expectedValue){
if(PickDateMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PickDateMTextBox(){
try{
PickDateMTextBox.isDisplayed();
return PickDateMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PickDateMTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PickDateMTextBox).perform();
PickDateMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_PickDateDTextBox(String expectedValue, long millis) throws Exception {
PickDateDTextBox.clear();
if(expectedValue.trim().length()>0){
PickDateDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PickDateDTextBox(){
PickDateDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PickDateDTextBox(){
PickDateDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PickDateDTextBox(){
return PickDateDTextBox.getAttribute("value");
}

public void assertText_PickDateDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PickDateDTextBox.getText());
}

public boolean verifyText_PickDateDTextBox(String expectedValue){
if(PickDateDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PickDateDTextBox(String attributeName, String expectedValue){
if(PickDateDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PickDateDTextBox(){
try{
PickDateDTextBox.isDisplayed();
return PickDateDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PickDateDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PickDateDTextBox).perform();
PickDateDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RequiredDeliveryDropDown(String attributeName, String expectedValue){
if(RequiredDeliveryDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequiredDeliveryDropDown(){
try{
RequiredDeliveryDropDown.isDisplayed();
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

public boolean verifyAttribute_PreferredDeliveryMethodDropDown(String attributeName, String expectedValue){
if(PreferredDeliveryMethodDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PreferredDeliveryMethodDropDown(){
try{
PreferredDeliveryMethodDropDown.isDisplayed();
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

public WebElement verifyPresent_ReqStatusLabel(){
try{
ReqStatusLabel.isDisplayed();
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

public WebElement verifyPresent_SelectAllButton(){
try{
SelectAllButton.isDisplayed();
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

public WebElement verifyPresent_DeselectAllButton(){
try{
DeselectAllButton.isDisplayed();
return DeselectAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddLineItemButton(){
AddLineItemButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddLineItemButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddLineItemButton).click(AddLineItemButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddLineItemButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddLineItemButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddLineItemButton(String attributeName, String expectedValue){
if(AddLineItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddLineItemButton(){
try{
AddLineItemButton.isDisplayed();
return AddLineItemButton;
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

public void click_DenyLineItemButton(){
DenyLineItemButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DenyLineItemButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DenyLineItemButton).click(DenyLineItemButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DenyLineItemButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DenyLineItemButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DenyLineItemButton(String attributeName, String expectedValue){
if(DenyLineItemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DenyLineItemButton(){
try{
DenyLineItemButton.isDisplayed();
return DenyLineItemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AssignLotsHPLsButton(){
AssignLotsHPLsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AssignLotsHPLsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AssignLotsHPLsButton).click(AssignLotsHPLsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AssignLotsHPLsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AssignLotsHPLsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AssignLotsHPLsButton(String attributeName, String expectedValue){
if(AssignLotsHPLsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AssignLotsHPLsButton(){
try{
AssignLotsHPLsButton.isDisplayed();
return AssignLotsHPLsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_FirstLIStatusLabel(){
FirstLIStatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FirstLIStatusLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FirstLIStatusLabel).click(FirstLIStatusLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FirstLIStatusLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FirstLIStatusLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_FirstLIStatusLabel(){
return FirstLIStatusLabel.getText();
}

public void assertText_FirstLIStatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, FirstLIStatusLabel.getText());
}

public boolean verifyText_FirstLIStatusLabel(String expectedValue){
if(FirstLIStatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FirstLIStatusLabel(String attributeName, String expectedValue){
if(FirstLIStatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstLIStatusLabel(){
try{
FirstLIStatusLabel.isDisplayed();
return FirstLIStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FirstLIStatusLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FirstLIStatusLabel).perform();
FirstLIStatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_FirstLIApprovedQTYTextBox(String expectedValue, long millis) throws Exception {
FirstLIApprovedQTYTextBox.clear();
if(expectedValue.trim().length()>0){
FirstLIApprovedQTYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_FirstLIApprovedQTYTextBox(){
FirstLIApprovedQTYTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_FirstLIApprovedQTYTextBox(){
FirstLIApprovedQTYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_FirstLIApprovedQTYTextBox(){
return FirstLIApprovedQTYTextBox.getAttribute("value");
}

public void assertText_FirstLIApprovedQTYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, FirstLIApprovedQTYTextBox.getText());
}

public boolean verifyText_FirstLIApprovedQTYTextBox(String expectedValue){
if(FirstLIApprovedQTYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FirstLIApprovedQTYTextBox(String attributeName, String expectedValue){
if(FirstLIApprovedQTYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstLIApprovedQTYTextBox(){
try{
FirstLIApprovedQTYTextBox.isDisplayed();
return FirstLIApprovedQTYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FirstLIApprovedQTYTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(FirstLIApprovedQTYTextBox).perform();
FirstLIApprovedQTYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_FirstLineItemCheckBox(String attributeName, String expectedValue){
if(FirstLineItemCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstLineItemCheckBox(){
try{
FirstLineItemCheckBox.isDisplayed();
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

public WebElement verifyPresent_SaveReqButton(){
try{
SaveReqButton.isDisplayed();
return SaveReqButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ApproveReqButton(){
ApproveReqButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApproveReqButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ApproveReqButton).click(ApproveReqButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApproveReqButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApproveReqButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApproveReqButton(String attributeName, String expectedValue){
if(ApproveReqButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApproveReqButton(){
try{
ApproveReqButton.isDisplayed();
return ApproveReqButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ApproveAndPickButton(){
ApproveAndPickButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApproveAndPickButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ApproveAndPickButton).click(ApproveAndPickButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApproveAndPickButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApproveAndPickButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApproveAndPickButton(String attributeName, String expectedValue){
if(ApproveAndPickButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApproveAndPickButton(){
try{
ApproveAndPickButton.isDisplayed();
return ApproveAndPickButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DenyReqButton(){
DenyReqButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DenyReqButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DenyReqButton).click(DenyReqButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DenyReqButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DenyReqButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DenyReqButton(String attributeName, String expectedValue){
if(DenyReqButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DenyReqButton(){
try{
DenyReqButton.isDisplayed();
return DenyReqButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelReqButton(){
CancelReqButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelReqButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CancelReqButton).click(CancelReqButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelReqButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelReqButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelReqButton(String attributeName, String expectedValue){
if(CancelReqButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelReqButton(){
try{
CancelReqButton.isDisplayed();
return CancelReqButton;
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
