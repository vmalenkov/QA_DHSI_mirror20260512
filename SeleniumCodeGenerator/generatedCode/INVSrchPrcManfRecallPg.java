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
public class INVSrchPrcManfRecallPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='productRecallSearchForm']/table[1]/tbody/tr/th[contains(.,'Search Process Manufacturer Recall')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='productRecallSearchForm:productRecallCommonSection:CatalagueItemNameInputId']")
private WebElement CINameTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='productRecallSearchForm:productRecallCommonSection:ProductAlternateInputId']")
private WebElement ProductAlternateIDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='productRecallSearchForm:productRecallCommonSection:ManufacturerCodeInputId']")
private WebElement ManufacturerCodeTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='productRecallSearchForm:productRecallCommonSection:ProductTradeNameInputId']")
private WebElement ProductTradeNameTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='productRecallSearchForm:productRecallCommonSection:lotNumber']")
private WebElement LotNumberTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='productRecallSearchForm:productRecallSearchResultsSection:resultsTable:0:selection:0']")
private WebElement SearchResultRow1RadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='productRecallSearchForm:searchBtnId']")
private WebElement SearchButton;

@FindBy(how=How.XPATH, using=".//*[@id='productRecallSearchForm:productRecallSearchResultsSection:RecallButtonId']")
private WebElement ViewRecallButton;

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

public void fill_CINameTextBox(String expectedValue, long millis) throws Exception {
CINameTextBox.clear();
if(expectedValue.trim().length()>0){
CINameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CINameTextBox(){
CINameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CINameTextBox(){
CINameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CINameTextBox(){
return CINameTextBox.getAttribute("value");
}

public void assertText_CINameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CINameTextBox.getText());
}

public boolean verifyText_CINameTextBox(String expectedValue){
if(CINameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CINameTextBox(String attributeName, String expectedValue){
if(CINameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CINameTextBox(){
try{
CINameTextBox.isDisplayed();
return CINameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CINameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CINameTextBox).perform();
CINameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ProductAlternateIDTextBox(String expectedValue, long millis) throws Exception {
ProductAlternateIDTextBox.clear();
if(expectedValue.trim().length()>0){
ProductAlternateIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProductAlternateIDTextBox(){
ProductAlternateIDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductAlternateIDTextBox(){
ProductAlternateIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ProductAlternateIDTextBox(){
return ProductAlternateIDTextBox.getAttribute("value");
}

public void assertText_ProductAlternateIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProductAlternateIDTextBox.getText());
}

public boolean verifyText_ProductAlternateIDTextBox(String expectedValue){
if(ProductAlternateIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProductAlternateIDTextBox(String attributeName, String expectedValue){
if(ProductAlternateIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductAlternateIDTextBox(){
try{
ProductAlternateIDTextBox.isDisplayed();
return ProductAlternateIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProductAlternateIDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProductAlternateIDTextBox).perform();
ProductAlternateIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ManufacturerCodeTextBox(String expectedValue, long millis) throws Exception {
ManufacturerCodeTextBox.clear();
if(expectedValue.trim().length()>0){
ManufacturerCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ManufacturerCodeTextBox(){
ManufacturerCodeTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ManufacturerCodeTextBox(){
ManufacturerCodeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ManufacturerCodeTextBox(){
return ManufacturerCodeTextBox.getAttribute("value");
}

public void assertText_ManufacturerCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ManufacturerCodeTextBox.getText());
}

public boolean verifyText_ManufacturerCodeTextBox(String expectedValue){
if(ManufacturerCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ManufacturerCodeTextBox(String attributeName, String expectedValue){
if(ManufacturerCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ManufacturerCodeTextBox(){
try{
ManufacturerCodeTextBox.isDisplayed();
return ManufacturerCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ManufacturerCodeTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ManufacturerCodeTextBox).perform();
ManufacturerCodeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ProductTradeNameTextBox(String expectedValue, long millis) throws Exception {
ProductTradeNameTextBox.clear();
if(expectedValue.trim().length()>0){
ProductTradeNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProductTradeNameTextBox(){
ProductTradeNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductTradeNameTextBox(){
ProductTradeNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ProductTradeNameTextBox(){
return ProductTradeNameTextBox.getAttribute("value");
}

public void assertText_ProductTradeNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProductTradeNameTextBox.getText());
}

public boolean verifyText_ProductTradeNameTextBox(String expectedValue){
if(ProductTradeNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProductTradeNameTextBox(String attributeName, String expectedValue){
if(ProductTradeNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductTradeNameTextBox(){
try{
ProductTradeNameTextBox.isDisplayed();
return ProductTradeNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProductTradeNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProductTradeNameTextBox).perform();
ProductTradeNameTextBox.click();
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

public boolean verifyAttribute_SearchResultRow1RadioButton(String attributeName, String expectedValue){
if(SearchResultRow1RadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchResultRow1RadioButton(){
try{
SearchResultRow1RadioButton.isDisplayed();
return SearchResultRow1RadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SearchResultRow1RadioButton(){
if(!SearchResultRow1RadioButton.isSelected()){
SearchResultRow1RadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SearchResultRow1RadioButton(){
return SearchResultRow1RadioButton.isSelected();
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

public WebElement verifyPresent_SearchButton(){
try{
SearchButton.isDisplayed();
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ViewRecallButton(){
ViewRecallButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewRecallButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ViewRecallButton).click(ViewRecallButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ViewRecallButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewRecallButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewRecallButton(String attributeName, String expectedValue){
if(ViewRecallButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewRecallButton(){
try{
ViewRecallButton.isDisplayed();
return ViewRecallButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
