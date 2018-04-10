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
public class INV_ProductLotCrtEdtPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='lotForm']/table[1]/tbody/tr/th[contains(.,'Create/Edit Product Lot')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='lotForm:j_id105:0:lotNoTxt']")
private WebElement LotNumberTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='lotForm:j_id105:0:originalExpiryDate_inTxt2_year']")
private WebElement OrigExpiryDateYTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='lotForm:j_id105:0:originalExpiryDate_inTxt2_month']")
private WebElement OrigExpiryDateMTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='lotForm:j_id105:0:originalExpiryDate_inTxt2']")
private WebElement OrigExpiryDateDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='lotForm:j_id105:0:operationalExpiryDate_inTxt_year']")
private WebElement CurrentExpiryDateYTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='lotForm:j_id105:0:operationalExpiryDate_inTxt_month']")
private WebElement CurrentExpiryDateMTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='lotForm:j_id105:0:operationalExpiryDate_inTxt']")
private WebElement CurrentExpiryDateDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='lotForm:save_btn1']")
private WebElement SaveButton;

@FindBy(how=How.XPATH, using=".//*[@id='lotForm:attachDocument_btn']")
private WebElement AttachDocumentButton;

@FindBy(how=How.XPATH, using=".//*[@id='lotForm:viewHistory_btn']")
private WebElement ViewHistoryButton;

@FindBy(how=How.XPATH, using=".//*[@id='lotForm:NavigationButtonreport_btn_id']/input")
private WebElement PrintLotDetailsButton;

@FindBy(how=How.XPATH, using=".//*[@id='lotForm:cancel_btn']")
private WebElement CancelButton;

@FindBy(how=How.XPATH, using=".//*[@id='lotForm:j_id105:0:lotTypeTxt']")
private WebElement LotTypeLabel;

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

public void fill_LotNumberTextBox(String expectedValue, long millis) throws Exception {
LotNumberTextBox.clear();
if(expectedValue.trim().length()>0){
LotNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_LotNumberTextBox(){
LotNumberTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LotNumberTextBox(){
LotNumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_LotNumberTextBox(){
return LotNumberTextBox.getAttribute("value");
}

public void assertText_LotNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, LotNumberTextBox.getText());
}

public boolean verifyText_LotNumberTextBox(String expectedValue){
if(LotNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LotNumberTextBox(String attributeName, String expectedValue){
if(LotNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotNumberTextBox(){
try{
LotNumberTextBox.isDisplayed();
return LotNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LotNumberTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LotNumberTextBox).perform();
LotNumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_OrigExpiryDateYTextBox(String expectedValue, long millis) throws Exception {
OrigExpiryDateYTextBox.clear();
if(expectedValue.trim().length()>0){
OrigExpiryDateYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OrigExpiryDateYTextBox(){
OrigExpiryDateYTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OrigExpiryDateYTextBox(){
OrigExpiryDateYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_OrigExpiryDateYTextBox(){
return OrigExpiryDateYTextBox.getAttribute("value");
}

public void assertText_OrigExpiryDateYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OrigExpiryDateYTextBox.getText());
}

public boolean verifyText_OrigExpiryDateYTextBox(String expectedValue){
if(OrigExpiryDateYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OrigExpiryDateYTextBox(String attributeName, String expectedValue){
if(OrigExpiryDateYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OrigExpiryDateYTextBox(){
try{
OrigExpiryDateYTextBox.isDisplayed();
return OrigExpiryDateYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OrigExpiryDateYTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OrigExpiryDateYTextBox).perform();
OrigExpiryDateYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_OrigExpiryDateMTextBox(String expectedValue, long millis) throws Exception {
OrigExpiryDateMTextBox.clear();
if(expectedValue.trim().length()>0){
OrigExpiryDateMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OrigExpiryDateMTextBox(){
OrigExpiryDateMTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OrigExpiryDateMTextBox(){
OrigExpiryDateMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_OrigExpiryDateMTextBox(){
return OrigExpiryDateMTextBox.getAttribute("value");
}

public void assertText_OrigExpiryDateMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OrigExpiryDateMTextBox.getText());
}

public boolean verifyText_OrigExpiryDateMTextBox(String expectedValue){
if(OrigExpiryDateMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OrigExpiryDateMTextBox(String attributeName, String expectedValue){
if(OrigExpiryDateMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OrigExpiryDateMTextBox(){
try{
OrigExpiryDateMTextBox.isDisplayed();
return OrigExpiryDateMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OrigExpiryDateMTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OrigExpiryDateMTextBox).perform();
OrigExpiryDateMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_OrigExpiryDateDTextBox(String expectedValue, long millis) throws Exception {
OrigExpiryDateDTextBox.clear();
if(expectedValue.trim().length()>0){
OrigExpiryDateDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OrigExpiryDateDTextBox(){
OrigExpiryDateDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_OrigExpiryDateDTextBox(){
OrigExpiryDateDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_OrigExpiryDateDTextBox(){
return OrigExpiryDateDTextBox.getAttribute("value");
}

public void assertText_OrigExpiryDateDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OrigExpiryDateDTextBox.getText());
}

public boolean verifyText_OrigExpiryDateDTextBox(String expectedValue){
if(OrigExpiryDateDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OrigExpiryDateDTextBox(String attributeName, String expectedValue){
if(OrigExpiryDateDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OrigExpiryDateDTextBox(){
try{
OrigExpiryDateDTextBox.isDisplayed();
return OrigExpiryDateDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OrigExpiryDateDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(OrigExpiryDateDTextBox).perform();
OrigExpiryDateDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_CurrentExpiryDateYTextBox(String expectedValue, long millis) throws Exception {
CurrentExpiryDateYTextBox.clear();
if(expectedValue.trim().length()>0){
CurrentExpiryDateYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CurrentExpiryDateYTextBox(){
CurrentExpiryDateYTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CurrentExpiryDateYTextBox(){
CurrentExpiryDateYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CurrentExpiryDateYTextBox(){
return CurrentExpiryDateYTextBox.getAttribute("value");
}

public void assertText_CurrentExpiryDateYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CurrentExpiryDateYTextBox.getText());
}

public boolean verifyText_CurrentExpiryDateYTextBox(String expectedValue){
if(CurrentExpiryDateYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CurrentExpiryDateYTextBox(String attributeName, String expectedValue){
if(CurrentExpiryDateYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CurrentExpiryDateYTextBox(){
try{
CurrentExpiryDateYTextBox.isDisplayed();
return CurrentExpiryDateYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CurrentExpiryDateYTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CurrentExpiryDateYTextBox).perform();
CurrentExpiryDateYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_CurrentExpiryDateMTextBox(String expectedValue, long millis) throws Exception {
CurrentExpiryDateMTextBox.clear();
if(expectedValue.trim().length()>0){
CurrentExpiryDateMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CurrentExpiryDateMTextBox(){
CurrentExpiryDateMTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CurrentExpiryDateMTextBox(){
CurrentExpiryDateMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CurrentExpiryDateMTextBox(){
return CurrentExpiryDateMTextBox.getAttribute("value");
}

public void assertText_CurrentExpiryDateMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CurrentExpiryDateMTextBox.getText());
}

public boolean verifyText_CurrentExpiryDateMTextBox(String expectedValue){
if(CurrentExpiryDateMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CurrentExpiryDateMTextBox(String attributeName, String expectedValue){
if(CurrentExpiryDateMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CurrentExpiryDateMTextBox(){
try{
CurrentExpiryDateMTextBox.isDisplayed();
return CurrentExpiryDateMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CurrentExpiryDateMTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CurrentExpiryDateMTextBox).perform();
CurrentExpiryDateMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_CurrentExpiryDateDTextBox(String expectedValue, long millis) throws Exception {
CurrentExpiryDateDTextBox.clear();
if(expectedValue.trim().length()>0){
CurrentExpiryDateDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CurrentExpiryDateDTextBox(){
CurrentExpiryDateDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CurrentExpiryDateDTextBox(){
CurrentExpiryDateDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CurrentExpiryDateDTextBox(){
return CurrentExpiryDateDTextBox.getAttribute("value");
}

public void assertText_CurrentExpiryDateDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CurrentExpiryDateDTextBox.getText());
}

public boolean verifyText_CurrentExpiryDateDTextBox(String expectedValue){
if(CurrentExpiryDateDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CurrentExpiryDateDTextBox(String attributeName, String expectedValue){
if(CurrentExpiryDateDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CurrentExpiryDateDTextBox(){
try{
CurrentExpiryDateDTextBox.isDisplayed();
return CurrentExpiryDateDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CurrentExpiryDateDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CurrentExpiryDateDTextBox).perform();
CurrentExpiryDateDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_AttachDocumentButton(){
try{
AttachDocumentButton.isDisplayed();
return AttachDocumentButton;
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

public void click_PrintLotDetailsButton(){
PrintLotDetailsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintLotDetailsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PrintLotDetailsButton).click(PrintLotDetailsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PrintLotDetailsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PrintLotDetailsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PrintLotDetailsButton(String attributeName, String expectedValue){
if(PrintLotDetailsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PrintLotDetailsButton(){
try{
PrintLotDetailsButton.isDisplayed();
return PrintLotDetailsButton;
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

public void click_LotTypeLabel(){
LotTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LotTypeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LotTypeLabel).click(LotTypeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LotTypeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LotTypeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_LotTypeLabel(){
return LotTypeLabel.getText();
}

public void assertText_LotTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, LotTypeLabel.getText());
}

public boolean verifyText_LotTypeLabel(String expectedValue){
if(LotTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LotTypeLabel(String attributeName, String expectedValue){
if(LotTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotTypeLabel(){
try{
LotTypeLabel.isDisplayed();
return LotTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LotTypeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LotTypeLabel).perform();
LotTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

}
