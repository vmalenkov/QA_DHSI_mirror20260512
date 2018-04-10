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
public class INV_SPRDetailsPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form']/table[1]/tbody/tr/th[contains(.,'Supplier Purchase Requisition')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1765a']")
private WebElement SPRTypeDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:supplierPurchaseRequisitionDatea_year']")
private WebElement SPRDateYTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:supplierPurchaseRequisitionDatea_month']")
private WebElement SPRDateMTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:supplierPurchaseRequisitionDatea']")
private WebElement SPRDateDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:requiredByDatea_year']")
private WebElement ReqByDateYTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:requiredByDatea_month']")
private WebElement ReqByDateMTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:requiredByDatea']")
private WebElement ReqByDateDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1781a']")
private WebElement HPNameDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1870']")
private WebElement DeleteCIButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1872']")
private WebElement AddCIButton;

@FindBy(how=How.XPATH, using=".//table [@ id='form:supplierRequisitionItemTable']/tbody")
private WebElement ItemsTableWebElement;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1915b']")
private WebElement CancelSPRButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1915c']")
private WebElement ReadyToSubmitSPRButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1915e']")
private WebElement SuspendSPRButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1918']")
private WebElement SaveSPRButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids1919']")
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

public boolean verifyAttribute_SPRTypeDropDown(String attributeName, String expectedValue){
if(SPRTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SPRTypeDropDown(){
try{
SPRTypeDropDown.isDisplayed();
return SPRTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SPRTypeDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (SPRTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_SPRTypeDropDown(String inputdata){
new Select (SPRTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_SPRTypeDropDown(){
return new Select (SPRTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_SPRTypeDropDown(){
return new Select (SPRTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_SPRDateYTextBox(String expectedValue, long millis) throws Exception {
SPRDateYTextBox.clear();
if(expectedValue.trim().length()>0){
SPRDateYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SPRDateYTextBox(){
SPRDateYTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SPRDateYTextBox(){
SPRDateYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SPRDateYTextBox(){
return SPRDateYTextBox.getAttribute("value");
}

public void assertText_SPRDateYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SPRDateYTextBox.getText());
}

public boolean verifyText_SPRDateYTextBox(String expectedValue){
if(SPRDateYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SPRDateYTextBox(String attributeName, String expectedValue){
if(SPRDateYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SPRDateYTextBox(){
try{
SPRDateYTextBox.isDisplayed();
return SPRDateYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SPRDateYTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SPRDateYTextBox).perform();
SPRDateYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_SPRDateMTextBox(String expectedValue, long millis) throws Exception {
SPRDateMTextBox.clear();
if(expectedValue.trim().length()>0){
SPRDateMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SPRDateMTextBox(){
SPRDateMTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SPRDateMTextBox(){
SPRDateMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SPRDateMTextBox(){
return SPRDateMTextBox.getAttribute("value");
}

public void assertText_SPRDateMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SPRDateMTextBox.getText());
}

public boolean verifyText_SPRDateMTextBox(String expectedValue){
if(SPRDateMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SPRDateMTextBox(String attributeName, String expectedValue){
if(SPRDateMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SPRDateMTextBox(){
try{
SPRDateMTextBox.isDisplayed();
return SPRDateMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SPRDateMTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SPRDateMTextBox).perform();
SPRDateMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_SPRDateDTextBox(String expectedValue, long millis) throws Exception {
SPRDateDTextBox.clear();
if(expectedValue.trim().length()>0){
SPRDateDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SPRDateDTextBox(){
SPRDateDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SPRDateDTextBox(){
SPRDateDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SPRDateDTextBox(){
return SPRDateDTextBox.getAttribute("value");
}

public void assertText_SPRDateDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SPRDateDTextBox.getText());
}

public boolean verifyText_SPRDateDTextBox(String expectedValue){
if(SPRDateDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SPRDateDTextBox(String attributeName, String expectedValue){
if(SPRDateDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SPRDateDTextBox(){
try{
SPRDateDTextBox.isDisplayed();
return SPRDateDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SPRDateDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SPRDateDTextBox).perform();
SPRDateDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ReqByDateYTextBox(String expectedValue, long millis) throws Exception {
ReqByDateYTextBox.clear();
if(expectedValue.trim().length()>0){
ReqByDateYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ReqByDateYTextBox(){
ReqByDateYTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReqByDateYTextBox(){
ReqByDateYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ReqByDateYTextBox(){
return ReqByDateYTextBox.getAttribute("value");
}

public void assertText_ReqByDateYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ReqByDateYTextBox.getText());
}

public boolean verifyText_ReqByDateYTextBox(String expectedValue){
if(ReqByDateYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReqByDateYTextBox(String attributeName, String expectedValue){
if(ReqByDateYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReqByDateYTextBox(){
try{
ReqByDateYTextBox.isDisplayed();
return ReqByDateYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReqByDateYTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReqByDateYTextBox).perform();
ReqByDateYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ReqByDateMTextBox(String expectedValue, long millis) throws Exception {
ReqByDateMTextBox.clear();
if(expectedValue.trim().length()>0){
ReqByDateMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ReqByDateMTextBox(){
ReqByDateMTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReqByDateMTextBox(){
ReqByDateMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ReqByDateMTextBox(){
return ReqByDateMTextBox.getAttribute("value");
}

public void assertText_ReqByDateMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ReqByDateMTextBox.getText());
}

public boolean verifyText_ReqByDateMTextBox(String expectedValue){
if(ReqByDateMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReqByDateMTextBox(String attributeName, String expectedValue){
if(ReqByDateMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReqByDateMTextBox(){
try{
ReqByDateMTextBox.isDisplayed();
return ReqByDateMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReqByDateMTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReqByDateMTextBox).perform();
ReqByDateMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ReqByDateDTextBox(String expectedValue, long millis) throws Exception {
ReqByDateDTextBox.clear();
if(expectedValue.trim().length()>0){
ReqByDateDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ReqByDateDTextBox(){
ReqByDateDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReqByDateDTextBox(){
ReqByDateDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ReqByDateDTextBox(){
return ReqByDateDTextBox.getAttribute("value");
}

public void assertText_ReqByDateDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ReqByDateDTextBox.getText());
}

public boolean verifyText_ReqByDateDTextBox(String expectedValue){
if(ReqByDateDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReqByDateDTextBox(String attributeName, String expectedValue){
if(ReqByDateDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReqByDateDTextBox(){
try{
ReqByDateDTextBox.isDisplayed();
return ReqByDateDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReqByDateDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReqByDateDTextBox).perform();
ReqByDateDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_HPNameDropDown(String attributeName, String expectedValue){
if(HPNameDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPNameDropDown(){
try{
HPNameDropDown.isDisplayed();
return HPNameDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPNameDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (HPNameDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_HPNameDropDown(String inputdata){
new Select (HPNameDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_HPNameDropDown(){
return new Select (HPNameDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_HPNameDropDown(){
return new Select (HPNameDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_DeleteCIButton(){
DeleteCIButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeleteCIButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DeleteCIButton).click(DeleteCIButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeleteCIButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeleteCIButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeleteCIButton(String attributeName, String expectedValue){
if(DeleteCIButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeleteCIButton(){
try{
DeleteCIButton.isDisplayed();
return DeleteCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddCIButton(){
AddCIButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddCIButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddCIButton).click(AddCIButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddCIButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddCIButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddCIButton(String attributeName, String expectedValue){
if(AddCIButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddCIButton(){
try{
AddCIButton.isDisplayed();
return AddCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ItemsTableWebElement(){
ItemsTableWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ItemsTableWebElement(){
return ItemsTableWebElement.getText();
}

public void assertText_ItemsTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ItemsTableWebElement.getText());
}

public boolean verifyText_ItemsTableWebElement(String expectedValue){
if(ItemsTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ItemsTableWebElement(String attributeName, String expectedValue){
if(ItemsTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ItemsTableWebElement(){
try{
ItemsTableWebElement.isDisplayed();
return ItemsTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelSPRButton(){
CancelSPRButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelSPRButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CancelSPRButton).click(CancelSPRButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelSPRButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelSPRButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelSPRButton(String attributeName, String expectedValue){
if(CancelSPRButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelSPRButton(){
try{
CancelSPRButton.isDisplayed();
return CancelSPRButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReadyToSubmitSPRButton(){
ReadyToSubmitSPRButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReadyToSubmitSPRButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReadyToSubmitSPRButton).click(ReadyToSubmitSPRButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReadyToSubmitSPRButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReadyToSubmitSPRButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReadyToSubmitSPRButton(String attributeName, String expectedValue){
if(ReadyToSubmitSPRButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReadyToSubmitSPRButton(){
try{
ReadyToSubmitSPRButton.isDisplayed();
return ReadyToSubmitSPRButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SuspendSPRButton(){
SuspendSPRButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SuspendSPRButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SuspendSPRButton).click(SuspendSPRButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SuspendSPRButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SuspendSPRButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SuspendSPRButton(String attributeName, String expectedValue){
if(SuspendSPRButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SuspendSPRButton(){
try{
SuspendSPRButton.isDisplayed();
return SuspendSPRButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveSPRButton(){
SaveSPRButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveSPRButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveSPRButton).click(SaveSPRButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveSPRButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveSPRButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveSPRButton(String attributeName, String expectedValue){
if(SaveSPRButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveSPRButton(){
try{
SaveSPRButton.isDisplayed();
return SaveSPRButton;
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
