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
public class INV_OrderSetSearchPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form']/table[1]/tbody/tr/th[contains(.,'Order Set Search')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsnew1252']")
private WebElement OSNameDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsnew1256']")
private WebElement OSStatusDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsnewrepsrc3']")
private WebElement ReplenishmentSrsDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsnew1261']")
private WebElement HPSearchLink;

@FindBy(how=How.XPATH, using=".//*[@id='form:searchCatLink']")
private WebElement CISearchLink;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsnew1265']")
private WebElement SearchButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsnew1271']")
private WebElement UpdateOSButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:deleteBtn']")
private WebElement DeleteOSButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsnew1273']")
private WebElement CreateOSButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:resultsTable:0:selection']")
private WebElement SearchResultRow1CheckBox;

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

public boolean verifyAttribute_OSNameDropDown(String attributeName, String expectedValue){
if(OSNameDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OSNameDropDown() throws Exception {
try{
OSNameDropDown.isDisplayed();
return OSNameDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_OSNameDropDown() throws Exception {
try{
OSNameDropDown.isDisplayed();
if(!OSNameDropDown.isEnabled()) {
throw new Exception("OSNameDropDown is not Enabled");
}
return OSNameDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OSNameDropDown(){
try{
return OSNameDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_OSNameDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (OSNameDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_OSNameDropDown(String inputdata){
new Select (OSNameDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_OSNameDropDown(){
return new Select (OSNameDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_OSNameDropDown(){
return new Select (OSNameDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_OSStatusDropDown(String attributeName, String expectedValue){
if(OSStatusDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OSStatusDropDown() throws Exception {
try{
OSStatusDropDown.isDisplayed();
return OSStatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_OSStatusDropDown() throws Exception {
try{
OSStatusDropDown.isDisplayed();
if(!OSStatusDropDown.isEnabled()) {
throw new Exception("OSStatusDropDown is not Enabled");
}
return OSStatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OSStatusDropDown(){
try{
return OSStatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_OSStatusDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (OSStatusDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_OSStatusDropDown(String inputdata){
new Select (OSStatusDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_OSStatusDropDown(){
return new Select (OSStatusDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_OSStatusDropDown(){
return new Select (OSStatusDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_ReplenishmentSrsDropDown(String attributeName, String expectedValue){
if(ReplenishmentSrsDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReplenishmentSrsDropDown() throws Exception {
try{
ReplenishmentSrsDropDown.isDisplayed();
return ReplenishmentSrsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ReplenishmentSrsDropDown() throws Exception {
try{
ReplenishmentSrsDropDown.isDisplayed();
if(!ReplenishmentSrsDropDown.isEnabled()) {
throw new Exception("ReplenishmentSrsDropDown is not Enabled");
}
return ReplenishmentSrsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReplenishmentSrsDropDown(){
try{
return ReplenishmentSrsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReplenishmentSrsDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ReplenishmentSrsDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ReplenishmentSrsDropDown(String inputdata){
new Select (ReplenishmentSrsDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ReplenishmentSrsDropDown(){
return new Select (ReplenishmentSrsDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ReplenishmentSrsDropDown(){
return new Select (ReplenishmentSrsDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_HPSearchLink(){
HPSearchLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPSearchLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPSearchLink).click(HPSearchLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPSearchLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HPSearchLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HPSearchLink(){
return HPSearchLink.getText();
}

public void assertText_HPSearchLink(String expectedValue){
Assert.assertEquals(expectedValue, HPSearchLink.getText());
}

public boolean verifyText_HPSearchLink(String expectedValue){
if(HPSearchLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPSearchLink(String attributeName, String expectedValue){
if(HPSearchLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPSearchLink() throws Exception {
try{
HPSearchLink.isDisplayed();
return HPSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_HPSearchLink() throws Exception {
try{
HPSearchLink.isDisplayed();
if(!HPSearchLink.isEnabled()) {
throw new Exception("HPSearchLink is not Enabled");
}
return HPSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPSearchLink(){
try{
return HPSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPSearchLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPSearchLink).perform();
HPSearchLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CISearchLink(){
CISearchLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CISearchLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CISearchLink).click(CISearchLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CISearchLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CISearchLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CISearchLink(){
return CISearchLink.getText();
}

public void assertText_CISearchLink(String expectedValue){
Assert.assertEquals(expectedValue, CISearchLink.getText());
}

public boolean verifyText_CISearchLink(String expectedValue){
if(CISearchLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CISearchLink(String attributeName, String expectedValue){
if(CISearchLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CISearchLink() throws Exception {
try{
CISearchLink.isDisplayed();
return CISearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_CISearchLink() throws Exception {
try{
CISearchLink.isDisplayed();
if(!CISearchLink.isEnabled()) {
throw new Exception("CISearchLink is not Enabled");
}
return CISearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CISearchLink(){
try{
return CISearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CISearchLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CISearchLink).perform();
CISearchLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton(){
SearchButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchButton).click(SearchButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchButton(String attributeName, String expectedValue){
if(SearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchButton() throws Exception {
try{
SearchButton.isDisplayed();
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_SearchButton() throws Exception {
try{
SearchButton.isDisplayed();
if(!SearchButton.isEnabled()) {
throw new Exception("SearchButton is not Enabled");
}
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchButton(){
try{
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_UpdateOSButton(){
UpdateOSButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateOSButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateOSButton).click(UpdateOSButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateOSButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateOSButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateOSButton(String attributeName, String expectedValue){
if(UpdateOSButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateOSButton() throws Exception {
try{
UpdateOSButton.isDisplayed();
return UpdateOSButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_UpdateOSButton() throws Exception {
try{
UpdateOSButton.isDisplayed();
if(!UpdateOSButton.isEnabled()) {
throw new Exception("UpdateOSButton is not Enabled");
}
return UpdateOSButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UpdateOSButton(){
try{
return UpdateOSButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DeleteOSButton(){
DeleteOSButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeleteOSButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DeleteOSButton).click(DeleteOSButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeleteOSButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeleteOSButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeleteOSButton(String attributeName, String expectedValue){
if(DeleteOSButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeleteOSButton() throws Exception {
try{
DeleteOSButton.isDisplayed();
return DeleteOSButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_DeleteOSButton() throws Exception {
try{
DeleteOSButton.isDisplayed();
if(!DeleteOSButton.isEnabled()) {
throw new Exception("DeleteOSButton is not Enabled");
}
return DeleteOSButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeleteOSButton(){
try{
return DeleteOSButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateOSButton(){
CreateOSButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateOSButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CreateOSButton).click(CreateOSButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateOSButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateOSButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateOSButton(String attributeName, String expectedValue){
if(CreateOSButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateOSButton() throws Exception {
try{
CreateOSButton.isDisplayed();
return CreateOSButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_CreateOSButton() throws Exception {
try{
CreateOSButton.isDisplayed();
if(!CreateOSButton.isEnabled()) {
throw new Exception("CreateOSButton is not Enabled");
}
return CreateOSButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateOSButton(){
try{
return CreateOSButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SearchResultRow1CheckBox(String attributeName, String expectedValue){
if(SearchResultRow1CheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchResultRow1CheckBox() throws Exception {
try{
SearchResultRow1CheckBox.isDisplayed();
return SearchResultRow1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_SearchResultRow1CheckBox() throws Exception {
try{
SearchResultRow1CheckBox.isDisplayed();
if(!SearchResultRow1CheckBox.isEnabled()) {
throw new Exception("SearchResultRow1CheckBox is not Enabled");
}
return SearchResultRow1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchResultRow1CheckBox(){
try{
return SearchResultRow1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SearchResultRow1CheckBox(){
if(!SearchResultRow1CheckBox.isSelected()){
SearchResultRow1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_SearchResultRow1CheckBox(){
if(SearchResultRow1CheckBox.isSelected()){
SearchResultRow1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SearchResultRow1CheckBox(){
return SearchResultRow1CheckBox.isSelected();
}

}
