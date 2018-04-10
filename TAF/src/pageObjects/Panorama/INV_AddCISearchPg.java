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
public class INV_AddCISearchPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form']/table[1]/tbody/tr/th[contains(., 'Catalogue Item Search')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:searchCatalogueItemCode']")
private WebElement CICodeTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:searchProductAlternateId']")
private WebElement ProductAlternateIdTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsnew1029']")
private WebElement SearchButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:catalogItemListTable:0:selection']")
private WebElement FirstRowSelectCheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:catalogItemListTableSelectAllButton']")
private WebElement SelectAllButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:idsnew1084']")
private WebElement AddCIButton;

@FindBy(how=How.XPATH, using=".//table [@ id='form:catalogItemListTable'] /tbody")
private WebElement SearchResultsTableBodyWebElement;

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

public void fill_CICodeTextBox(String expectedValue, long millis) throws Exception {
CICodeTextBox.clear();
if(expectedValue.trim().length()>0){
CICodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CICodeTextBox(){
CICodeTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CICodeTextBox(){
CICodeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CICodeTextBox(){
return CICodeTextBox.getAttribute("value");
}

public void assertText_CICodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CICodeTextBox.getText());
}

public boolean verifyText_CICodeTextBox(String expectedValue){
if(CICodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CICodeTextBox(String attributeName, String expectedValue){
if(CICodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CICodeTextBox(){
try{
CICodeTextBox.isDisplayed();
return CICodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CICodeTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeTextBox).perform();
CICodeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ProductAlternateIdTextBox(String expectedValue, long millis) throws Exception {
ProductAlternateIdTextBox.clear();
if(expectedValue.trim().length()>0){
ProductAlternateIdTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProductAlternateIdTextBox(){
ProductAlternateIdTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProductAlternateIdTextBox(){
ProductAlternateIdTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ProductAlternateIdTextBox(){
return ProductAlternateIdTextBox.getAttribute("value");
}

public void assertText_ProductAlternateIdTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProductAlternateIdTextBox.getText());
}

public boolean verifyText_ProductAlternateIdTextBox(String expectedValue){
if(ProductAlternateIdTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProductAlternateIdTextBox(String attributeName, String expectedValue){
if(ProductAlternateIdTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductAlternateIdTextBox(){
try{
ProductAlternateIdTextBox.isDisplayed();
return ProductAlternateIdTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProductAlternateIdTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProductAlternateIdTextBox).perform();
ProductAlternateIdTextBox.click();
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

public WebElement verifyPresent_SearchButton(){
try{
SearchButton.isDisplayed();
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_FirstRowSelectCheckBox(String attributeName, String expectedValue){
if(FirstRowSelectCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstRowSelectCheckBox(){
try{
FirstRowSelectCheckBox.isDisplayed();
return FirstRowSelectCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_FirstRowSelectCheckBox(){
if(!FirstRowSelectCheckBox.isSelected()){
FirstRowSelectCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_FirstRowSelectCheckBox(){
if(FirstRowSelectCheckBox.isSelected()){
FirstRowSelectCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_FirstRowSelectCheckBox(){
return FirstRowSelectCheckBox.isSelected();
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

public void click_SearchResultsTableBodyWebElement(){
SearchResultsTableBodyWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SearchResultsTableBodyWebElement(){
return SearchResultsTableBodyWebElement.getText();
}

public void assertText_SearchResultsTableBodyWebElement(String expectedValue){
Assert.assertEquals(expectedValue, SearchResultsTableBodyWebElement.getText());
}

public boolean verifyText_SearchResultsTableBodyWebElement(String expectedValue){
if(SearchResultsTableBodyWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchResultsTableBodyWebElement(String attributeName, String expectedValue){
if(SearchResultsTableBodyWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchResultsTableBodyWebElement(){
try{
SearchResultsTableBodyWebElement.isDisplayed();
return SearchResultsTableBodyWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
