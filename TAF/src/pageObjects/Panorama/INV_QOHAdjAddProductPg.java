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
public class INV_QOHAdjAddProductPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='AdjustQOHAddProductForm']/table[1]/tbody/tr/th[contains(., 'Add Product')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='AdjustQOHAddProductForm:productRecallSearchResultsSection:resultsTable:0:lotNumberDropdownId']")
private WebElement LotNumberRow1DropDown;

@FindBy(how=How.XPATH, using=".//*[@id='AdjustQOHAddProductForm:productRecallSearchResultsSection:resultsTable:0:hplDropDownId']")
private WebElement HPLRow1DropDown;

@FindBy(how=How.XPATH, using=".//*[@id='AdjustQOHAddProductForm:productRecallSearchResultsSection:resultsTable:0:qtyToHPLInputId']")
private WebElement QtyToHPLRow1TextBox;

@FindBy(how=How.XPATH, using=".//*[@id='AdjustQOHAddProductForm:searchBtnId']")
private WebElement ConfirmButton;

@FindBy(how=How.XPATH, using=".//*[@id='AdjustQOHAddProductForm:cancelBtnId']")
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

public boolean verifyAttribute_LotNumberRow1DropDown(String attributeName, String expectedValue){
if(LotNumberRow1DropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotNumberRow1DropDown(){
try{
LotNumberRow1DropDown.isDisplayed();
return LotNumberRow1DropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_LotNumberRow1DropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (LotNumberRow1DropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_LotNumberRow1DropDown(String inputdata){
new Select (LotNumberRow1DropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_LotNumberRow1DropDown(){
return new Select (LotNumberRow1DropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_LotNumberRow1DropDown(){
return new Select (LotNumberRow1DropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_HPLRow1DropDown(String attributeName, String expectedValue){
if(HPLRow1DropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPLRow1DropDown(){
try{
HPLRow1DropDown.isDisplayed();
return HPLRow1DropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPLRow1DropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (HPLRow1DropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_HPLRow1DropDown(String inputdata){
new Select (HPLRow1DropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_HPLRow1DropDown(){
return new Select (HPLRow1DropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_HPLRow1DropDown(){
return new Select (HPLRow1DropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_QtyToHPLRow1TextBox(String expectedValue, long millis) throws Exception {
QtyToHPLRow1TextBox.clear();
if(expectedValue.trim().length()>0){
QtyToHPLRow1TextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_QtyToHPLRow1TextBox(){
QtyToHPLRow1TextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QtyToHPLRow1TextBox(){
QtyToHPLRow1TextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_QtyToHPLRow1TextBox(){
return QtyToHPLRow1TextBox.getAttribute("value");
}

public void assertText_QtyToHPLRow1TextBox(String expectedValue){
Assert.assertEquals(expectedValue, QtyToHPLRow1TextBox.getText());
}

public boolean verifyText_QtyToHPLRow1TextBox(String expectedValue){
if(QtyToHPLRow1TextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_QtyToHPLRow1TextBox(String attributeName, String expectedValue){
if(QtyToHPLRow1TextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_QtyToHPLRow1TextBox(){
try{
QtyToHPLRow1TextBox.isDisplayed();
return QtyToHPLRow1TextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_QtyToHPLRow1TextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(QtyToHPLRow1TextBox).perform();
QtyToHPLRow1TextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmButton(){
ConfirmButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ConfirmButton).click(ConfirmButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ConfirmButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ConfirmButton(String attributeName, String expectedValue){
if(ConfirmButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConfirmButton(){
try{
ConfirmButton.isDisplayed();
return ConfirmButton;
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
