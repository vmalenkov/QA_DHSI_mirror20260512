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
public class INV_MoveInvExistMovePg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='moveItemsForm:MoveInventoryItemsSectionMoveInventoryItemProductSection:ajaxCollapsableSection']/table[1]/tbody/tr/th[contains(.,'Product Inventory and Original Location')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='moveItemsForm:MoveInventoryItemsSectionMoveInventoryItemProductSection:newids3920']")
private WebElement HPLFromLabel;

@FindBy(how=How.XPATH, using=".//*[@id='moveItemsForm:MoveInventoryItemsSectionMoveInventoryItemProductSection:hplCodedisabledReadOnlyValue']")
private WebElement HPLToLink;

@FindBy(how=How.XPATH, using=".//*[@id='moveItemsForm:MoveInventoryItemsSectionMoveInventoryItemProductSection:moveReason']")
private WebElement ReasonToMoveDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='moveItemsForm:MoveInventoryItemsSectionMoveInventoryItemProductSection:destTable:0:moveQuantityTextOutput']")
private WebElement QTYToMoveLabel;

@FindBy(how=How.XPATH, using=".//*[@id='moveItemsForm:NavigationButtonreport_btn_id']/input")
private WebElement PrintButton;

@FindBy(how=How.XPATH, using=".//*[@id='moveItemsForm:MoveInventoryItem_msgs_cancel_btn0']")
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

public void click_HPLFromLabel(){
HPLFromLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPLFromLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPLFromLabel).click(HPLFromLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPLFromLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HPLFromLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HPLFromLabel(){
return HPLFromLabel.getText();
}

public void assertText_HPLFromLabel(String expectedValue){
Assert.assertEquals(expectedValue, HPLFromLabel.getText());
}

public boolean verifyText_HPLFromLabel(String expectedValue){
if(HPLFromLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPLFromLabel(String attributeName, String expectedValue){
if(HPLFromLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPLFromLabel() throws Exception {
try{
HPLFromLabel.isDisplayed();
return HPLFromLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_HPLFromLabel() throws Exception {
try{
HPLFromLabel.isDisplayed();
if(!HPLFromLabel.isEnabled()) {
throw new Exception("HPLFromLabel is not Enabled");
}
return HPLFromLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPLFromLabel(){
try{
return HPLFromLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPLFromLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPLFromLabel).perform();
HPLFromLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPLToLink(){
HPLToLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPLToLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPLToLink).click(HPLToLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPLToLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HPLToLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HPLToLink(){
return HPLToLink.getText();
}

public void assertText_HPLToLink(String expectedValue){
Assert.assertEquals(expectedValue, HPLToLink.getText());
}

public boolean verifyText_HPLToLink(String expectedValue){
if(HPLToLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPLToLink(String attributeName, String expectedValue){
if(HPLToLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPLToLink() throws Exception {
try{
HPLToLink.isDisplayed();
return HPLToLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_HPLToLink() throws Exception {
try{
HPLToLink.isDisplayed();
if(!HPLToLink.isEnabled()) {
throw new Exception("HPLToLink is not Enabled");
}
return HPLToLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPLToLink(){
try{
return HPLToLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPLToLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPLToLink).perform();
HPLToLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReasonToMoveDropDown(String attributeName, String expectedValue){
if(ReasonToMoveDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReasonToMoveDropDown() throws Exception {
try{
ReasonToMoveDropDown.isDisplayed();
return ReasonToMoveDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ReasonToMoveDropDown() throws Exception {
try{
ReasonToMoveDropDown.isDisplayed();
if(!ReasonToMoveDropDown.isEnabled()) {
throw new Exception("ReasonToMoveDropDown is not Enabled");
}
return ReasonToMoveDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReasonToMoveDropDown(){
try{
return ReasonToMoveDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReasonToMoveDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ReasonToMoveDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ReasonToMoveDropDown(String inputdata){
new Select (ReasonToMoveDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ReasonToMoveDropDown(){
return new Select (ReasonToMoveDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ReasonToMoveDropDown(){
return new Select (ReasonToMoveDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_QTYToMoveLabel(){
QTYToMoveLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QTYToMoveLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(QTYToMoveLabel).click(QTYToMoveLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_QTYToMoveLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", QTYToMoveLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_QTYToMoveLabel(){
return QTYToMoveLabel.getText();
}

public void assertText_QTYToMoveLabel(String expectedValue){
Assert.assertEquals(expectedValue, QTYToMoveLabel.getText());
}

public boolean verifyText_QTYToMoveLabel(String expectedValue){
if(QTYToMoveLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_QTYToMoveLabel(String attributeName, String expectedValue){
if(QTYToMoveLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_QTYToMoveLabel() throws Exception {
try{
QTYToMoveLabel.isDisplayed();
return QTYToMoveLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_QTYToMoveLabel() throws Exception {
try{
QTYToMoveLabel.isDisplayed();
if(!QTYToMoveLabel.isEnabled()) {
throw new Exception("QTYToMoveLabel is not Enabled");
}
return QTYToMoveLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_QTYToMoveLabel(){
try{
return QTYToMoveLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_QTYToMoveLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(QTYToMoveLabel).perform();
QTYToMoveLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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
