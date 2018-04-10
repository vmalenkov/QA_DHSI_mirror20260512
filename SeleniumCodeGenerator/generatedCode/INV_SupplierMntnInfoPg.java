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
public class INV_SupplierMntnInfoPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='supplierForm']/table[1]/tbody/tr/th[contains(.,'Maintain Supplier Information')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='supplierForm:supplierNumber_supplier_inTxt']")
private WebElement SupplierCodeTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='supplierForm:name_supplier_inTxt']")
private WebElement SupplierNameTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='supplierForm:supplierType_supplier_dLst']")
private WebElement SupplierTypeDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='supplierForm:newids10341']")
private WebElement StatusLabel;

@FindBy(how=How.XPATH, using=".//*[@id='supplierForm:suppEffectiveFromDate_inTxt_year']")
private WebElement EffectiveFromYTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='supplierForm:suppEffectiveFromDate_inTxt_month']")
private WebElement EffectiveFromMTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='supplierForm:suppEffectiveFromDate_inTxt']")
private WebElement EffectiveFromDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='supplierForm:newids10393']")
private WebElement UpdateAddressButton;

@FindBy(how=How.XPATH, using=".//*[@id='supplierForm:newids10394']")
private WebElement DeleteAddressButton;

@FindBy(how=How.XPATH, using=".//*[@id='supplierForm:newids10397']")
private WebElement AddNewAddressButton;

@FindBy(how=How.XPATH, using=".//table [@ id='supplierForm:supplierAddressTable']/tbody")
private WebElement AddressTableWebElement;

@FindBy(how=How.XPATH, using=".//*[@id='supplierForm:newids10437']")
private WebElement UpdateContactButton;

@FindBy(how=How.XPATH, using=".//*[@id='supplierForm:newids10438']")
private WebElement DeleteContactButton;

@FindBy(how=How.XPATH, using=".//*[@id='supplierForm:newids10441']")
private WebElement AddNewContactButton;

@FindBy(how=How.XPATH, using=".//table [@ id='supplierForm:supplierContactTablee']/tbody")
private WebElement ContactTableWebElement;

@FindBy(how=How.XPATH, using=".//*[@id='supplierForm:newids10543']")
private WebElement SaveButton;

@FindBy(how=How.XPATH, using=".//*[@id='supplierForm:newids10544']")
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

public void fill_SupplierCodeTextBox(String expectedValue, long millis) throws Exception {
SupplierCodeTextBox.clear();
if(expectedValue.trim().length()>0){
SupplierCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SupplierCodeTextBox(){
SupplierCodeTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SupplierCodeTextBox(){
SupplierCodeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SupplierCodeTextBox(){
return SupplierCodeTextBox.getAttribute("value");
}

public void assertText_SupplierCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SupplierCodeTextBox.getText());
}

public boolean verifyText_SupplierCodeTextBox(String expectedValue){
if(SupplierCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SupplierCodeTextBox(String attributeName, String expectedValue){
if(SupplierCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SupplierCodeTextBox(){
try{
SupplierCodeTextBox.isDisplayed();
return SupplierCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SupplierCodeTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SupplierCodeTextBox).perform();
SupplierCodeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_SupplierNameTextBox(String expectedValue, long millis) throws Exception {
SupplierNameTextBox.clear();
if(expectedValue.trim().length()>0){
SupplierNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SupplierNameTextBox(){
SupplierNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SupplierNameTextBox(){
SupplierNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SupplierNameTextBox(){
return SupplierNameTextBox.getAttribute("value");
}

public void assertText_SupplierNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SupplierNameTextBox.getText());
}

public boolean verifyText_SupplierNameTextBox(String expectedValue){
if(SupplierNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SupplierNameTextBox(String attributeName, String expectedValue){
if(SupplierNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SupplierNameTextBox(){
try{
SupplierNameTextBox.isDisplayed();
return SupplierNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SupplierNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SupplierNameTextBox).perform();
SupplierNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SupplierTypeDropDown(String attributeName, String expectedValue){
if(SupplierTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SupplierTypeDropDown(){
try{
SupplierTypeDropDown.isDisplayed();
return SupplierTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SupplierTypeDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (SupplierTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_SupplierTypeDropDown(String inputdata){
new Select (SupplierTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_SupplierTypeDropDown(){
return new Select (SupplierTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_SupplierTypeDropDown(){
return new Select (SupplierTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_StatusLabel(){
StatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StatusLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StatusLabel).click(StatusLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_StatusLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StatusLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_StatusLabel(){
return StatusLabel.getText();
}

public void assertText_StatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, StatusLabel.getText());
}

public boolean verifyText_StatusLabel(String expectedValue){
if(StatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StatusLabel(String attributeName, String expectedValue){
if(StatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StatusLabel(){
try{
StatusLabel.isDisplayed();
return StatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StatusLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(StatusLabel).perform();
StatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_EffectiveFromYTextBox(String expectedValue, long millis) throws Exception {
EffectiveFromYTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveFromYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveFromYTextBox(){
EffectiveFromYTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveFromYTextBox(){
EffectiveFromYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_EffectiveFromYTextBox(){
return EffectiveFromYTextBox.getAttribute("value");
}

public void assertText_EffectiveFromYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EffectiveFromYTextBox.getText());
}

public boolean verifyText_EffectiveFromYTextBox(String expectedValue){
if(EffectiveFromYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EffectiveFromYTextBox(String attributeName, String expectedValue){
if(EffectiveFromYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EffectiveFromYTextBox(){
try{
EffectiveFromYTextBox.isDisplayed();
return EffectiveFromYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveFromYTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveFromYTextBox).perform();
EffectiveFromYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_EffectiveFromMTextBox(String expectedValue, long millis) throws Exception {
EffectiveFromMTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveFromMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveFromMTextBox(){
EffectiveFromMTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveFromMTextBox(){
EffectiveFromMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_EffectiveFromMTextBox(){
return EffectiveFromMTextBox.getAttribute("value");
}

public void assertText_EffectiveFromMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EffectiveFromMTextBox.getText());
}

public boolean verifyText_EffectiveFromMTextBox(String expectedValue){
if(EffectiveFromMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EffectiveFromMTextBox(String attributeName, String expectedValue){
if(EffectiveFromMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EffectiveFromMTextBox(){
try{
EffectiveFromMTextBox.isDisplayed();
return EffectiveFromMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveFromMTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveFromMTextBox).perform();
EffectiveFromMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_EffectiveFromDTextBox(String expectedValue, long millis) throws Exception {
EffectiveFromDTextBox.clear();
if(expectedValue.trim().length()>0){
EffectiveFromDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EffectiveFromDTextBox(){
EffectiveFromDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_EffectiveFromDTextBox(){
EffectiveFromDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_EffectiveFromDTextBox(){
return EffectiveFromDTextBox.getAttribute("value");
}

public void assertText_EffectiveFromDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EffectiveFromDTextBox.getText());
}

public boolean verifyText_EffectiveFromDTextBox(String expectedValue){
if(EffectiveFromDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EffectiveFromDTextBox(String attributeName, String expectedValue){
if(EffectiveFromDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EffectiveFromDTextBox(){
try{
EffectiveFromDTextBox.isDisplayed();
return EffectiveFromDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EffectiveFromDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(EffectiveFromDTextBox).perform();
EffectiveFromDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateAddressButton(){
UpdateAddressButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateAddressButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateAddressButton).click(UpdateAddressButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateAddressButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateAddressButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateAddressButton(String attributeName, String expectedValue){
if(UpdateAddressButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateAddressButton(){
try{
UpdateAddressButton.isDisplayed();
return UpdateAddressButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DeleteAddressButton(){
DeleteAddressButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeleteAddressButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DeleteAddressButton).click(DeleteAddressButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeleteAddressButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeleteAddressButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeleteAddressButton(String attributeName, String expectedValue){
if(DeleteAddressButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeleteAddressButton(){
try{
DeleteAddressButton.isDisplayed();
return DeleteAddressButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddNewAddressButton(){
AddNewAddressButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddNewAddressButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddNewAddressButton).click(AddNewAddressButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddNewAddressButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddNewAddressButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddNewAddressButton(String attributeName, String expectedValue){
if(AddNewAddressButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddNewAddressButton(){
try{
AddNewAddressButton.isDisplayed();
return AddNewAddressButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddressTableWebElement(){
AddressTableWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_AddressTableWebElement(){
return AddressTableWebElement.getText();
}

public void assertText_AddressTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, AddressTableWebElement.getText());
}

public boolean verifyText_AddressTableWebElement(String expectedValue){
if(AddressTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddressTableWebElement(String attributeName, String expectedValue){
if(AddressTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressTableWebElement(){
try{
AddressTableWebElement.isDisplayed();
return AddressTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_UpdateContactButton(){
UpdateContactButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateContactButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateContactButton).click(UpdateContactButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateContactButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateContactButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateContactButton(String attributeName, String expectedValue){
if(UpdateContactButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateContactButton(){
try{
UpdateContactButton.isDisplayed();
return UpdateContactButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DeleteContactButton(){
DeleteContactButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeleteContactButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DeleteContactButton).click(DeleteContactButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeleteContactButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeleteContactButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeleteContactButton(String attributeName, String expectedValue){
if(DeleteContactButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeleteContactButton(){
try{
DeleteContactButton.isDisplayed();
return DeleteContactButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddNewContactButton(){
AddNewContactButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddNewContactButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddNewContactButton).click(AddNewContactButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddNewContactButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddNewContactButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddNewContactButton(String attributeName, String expectedValue){
if(AddNewContactButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddNewContactButton(){
try{
AddNewContactButton.isDisplayed();
return AddNewContactButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ContactTableWebElement(){
ContactTableWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ContactTableWebElement(){
return ContactTableWebElement.getText();
}

public void assertText_ContactTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ContactTableWebElement.getText());
}

public boolean verifyText_ContactTableWebElement(String expectedValue){
if(ContactTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContactTableWebElement(String attributeName, String expectedValue){
if(ContactTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContactTableWebElement(){
try{
ContactTableWebElement.isDisplayed();
return ContactTableWebElement;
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
