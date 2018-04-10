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
public class INV_ProductLotSearchPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form']/table[1]/tbody/tr/th[contains(.,'Product Lot Search')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:searchCatLink']")
private WebElement CICodeSearchLink;

@FindBy(how=How.XPATH, using=".//*[@id='form:newids3782']")
private WebElement CICodeLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:ProductLotSearchLotInputId']")
private WebElement LonNumberTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:searchBtn']")
private WebElement SearchButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:updateLotBtn']")
private WebElement UpdateProductLotButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newCCSubBtn']")
private WebElement CreateCCSublotButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:newRePackSubBtn']")
private WebElement CreateNewRepackagedSublotButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:addNewLotBtn']")
private WebElement CreateNewLotButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:resultsDataTable:0:rdt_chk']")
private WebElement LotRow1CheckBox;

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
Thread.sleep(Properties.waitLong);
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

public void click_CICodeSearchLink(){
CICodeSearchLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CICodeSearchLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeSearchLink).click(CICodeSearchLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CICodeSearchLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CICodeSearchLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CICodeSearchLink(){
return CICodeSearchLink.getText();
}

public void assertText_CICodeSearchLink(String expectedValue){
Assert.assertEquals(expectedValue, CICodeSearchLink.getText());
}

public boolean verifyText_CICodeSearchLink(String expectedValue){
if(CICodeSearchLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CICodeSearchLink(String attributeName, String expectedValue){
if(CICodeSearchLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CICodeSearchLink() throws Exception {
try{
CICodeSearchLink.isDisplayed();
return CICodeSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_CICodeSearchLink() throws Exception {
try{
CICodeSearchLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CICodeSearchLink.isEnabled()) {
throw new Exception("CICodeSearchLink is not Enabled");
}
return CICodeSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CICodeSearchLink(){
try{
return CICodeSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CICodeSearchLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeSearchLink).perform();
CICodeSearchLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CICodeLabel(){
CICodeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CICodeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeLabel).click(CICodeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CICodeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CICodeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CICodeLabel(){
return CICodeLabel.getText();
}

public void assertText_CICodeLabel(String expectedValue){
Assert.assertEquals(expectedValue, CICodeLabel.getText());
}

public boolean verifyText_CICodeLabel(String expectedValue){
if(CICodeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CICodeLabel(String attributeName, String expectedValue){
if(CICodeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CICodeLabel() throws Exception {
try{
CICodeLabel.isDisplayed();
return CICodeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_CICodeLabel() throws Exception {
try{
CICodeLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CICodeLabel.isEnabled()) {
throw new Exception("CICodeLabel is not Enabled");
}
return CICodeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CICodeLabel(){
try{
return CICodeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CICodeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeLabel).perform();
CICodeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_LonNumberTextBox(String expectedValue, long millis) throws Exception {
LonNumberTextBox.clear();
if(expectedValue.trim().length()>0){
LonNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_LonNumberTextBox(){
LonNumberTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LonNumberTextBox(){
LonNumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_LonNumberTextBox(){
return LonNumberTextBox.getAttribute("value");
}

public void assertText_LonNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, LonNumberTextBox.getText());
}

public boolean verifyText_LonNumberTextBox(String expectedValue){
if(LonNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LonNumberTextBox(String attributeName, String expectedValue){
if(LonNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LonNumberTextBox() throws Exception {
try{
LonNumberTextBox.isDisplayed();
return LonNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_LonNumberTextBox() throws Exception {
try{
LonNumberTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!LonNumberTextBox.isEnabled()) {
throw new Exception("LonNumberTextBox is not Enabled");
}
return LonNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LonNumberTextBox(){
try{
return LonNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LonNumberTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LonNumberTextBox).perform();
LonNumberTextBox.click();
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
Thread.sleep(Properties.waitLong);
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

public void click_UpdateProductLotButton(){
UpdateProductLotButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateProductLotButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateProductLotButton).click(UpdateProductLotButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateProductLotButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateProductLotButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateProductLotButton(String attributeName, String expectedValue){
if(UpdateProductLotButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateProductLotButton() throws Exception {
try{
UpdateProductLotButton.isDisplayed();
return UpdateProductLotButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_UpdateProductLotButton() throws Exception {
try{
UpdateProductLotButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!UpdateProductLotButton.isEnabled()) {
throw new Exception("UpdateProductLotButton is not Enabled");
}
return UpdateProductLotButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UpdateProductLotButton(){
try{
return UpdateProductLotButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateCCSublotButton(){
CreateCCSublotButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateCCSublotButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CreateCCSublotButton).click(CreateCCSublotButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateCCSublotButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateCCSublotButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateCCSublotButton(String attributeName, String expectedValue){
if(CreateCCSublotButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateCCSublotButton() throws Exception {
try{
CreateCCSublotButton.isDisplayed();
return CreateCCSublotButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_CreateCCSublotButton() throws Exception {
try{
CreateCCSublotButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CreateCCSublotButton.isEnabled()) {
throw new Exception("CreateCCSublotButton is not Enabled");
}
return CreateCCSublotButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateCCSublotButton(){
try{
return CreateCCSublotButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateNewRepackagedSublotButton(){
CreateNewRepackagedSublotButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewRepackagedSublotButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CreateNewRepackagedSublotButton).click(CreateNewRepackagedSublotButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewRepackagedSublotButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateNewRepackagedSublotButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateNewRepackagedSublotButton(String attributeName, String expectedValue){
if(CreateNewRepackagedSublotButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateNewRepackagedSublotButton() throws Exception {
try{
CreateNewRepackagedSublotButton.isDisplayed();
return CreateNewRepackagedSublotButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_CreateNewRepackagedSublotButton() throws Exception {
try{
CreateNewRepackagedSublotButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CreateNewRepackagedSublotButton.isEnabled()) {
throw new Exception("CreateNewRepackagedSublotButton is not Enabled");
}
return CreateNewRepackagedSublotButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateNewRepackagedSublotButton(){
try{
return CreateNewRepackagedSublotButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateNewLotButton(){
CreateNewLotButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewLotButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CreateNewLotButton).click(CreateNewLotButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewLotButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateNewLotButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateNewLotButton(String attributeName, String expectedValue){
if(CreateNewLotButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateNewLotButton() throws Exception {
try{
CreateNewLotButton.isDisplayed();
return CreateNewLotButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_CreateNewLotButton() throws Exception {
try{
CreateNewLotButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!CreateNewLotButton.isEnabled()) {
throw new Exception("CreateNewLotButton is not Enabled");
}
return CreateNewLotButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateNewLotButton(){
try{
return CreateNewLotButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_LotRow1CheckBox(String attributeName, String expectedValue){
if(LotRow1CheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LotRow1CheckBox() throws Exception {
try{
LotRow1CheckBox.isDisplayed();
return LotRow1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_LotRow1CheckBox() throws Exception {
try{
LotRow1CheckBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!LotRow1CheckBox.isEnabled()) {
throw new Exception("LotRow1CheckBox is not Enabled");
}
return LotRow1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LotRow1CheckBox(){
try{
return LotRow1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_LotRow1CheckBox(){
if(!LotRow1CheckBox.isSelected()){
LotRow1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_LotRow1CheckBox(){
if(LotRow1CheckBox.isSelected()){
LotRow1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_LotRow1CheckBox(){
return LotRow1CheckBox.isSelected();
}

}
