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
public class INV_CISearchPage extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='pageTitle']")
private WebElement PageTitleLabel;
private String defaultvalue_PageTitleLabel = "Catalogue Item Information";
public String defaultvalue_PageTitleLabel (){
return defaultvalue_PageTitleLabel;
}


@FindBy(how=How.XPATH, using=".//input[@value='5']")
private WebElement Level5RadioButton;

@FindBy(how=How.XPATH, using=".//input[@value='6']")
private WebElement Level6RadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:searchCatalogueItemCode']")
private WebElement CatalogueItemCodeTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:searchProductAlternateId']")
private WebElement ProductAlternateIdTextBox;

@FindBy(how=How.XPATH, using=".//*[@class='buttonSubmit']")
private WebElement SubmitButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:catalogItemListTableSelectAllButton']")
private WebElement SelectAllButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:catalogItemListTableSelectNoneButton']")
private WebElement DeselectAllButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:catalogItemListTable:0:idsnew1044']")
private WebElement CICodeRow1Link;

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

public boolean verifyAttribute_Level5RadioButton(String attributeName, String expectedValue){
if(Level5RadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level5RadioButton(){
try{
Level5RadioButton.isDisplayed();
return Level5RadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_Level5RadioButton(){
if(!Level5RadioButton.isSelected()){
Level5RadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_Level5RadioButton(){
return Level5RadioButton.isSelected();
}

public boolean verifyAttribute_Level6RadioButton(String attributeName, String expectedValue){
if(Level6RadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level6RadioButton(){
try{
Level6RadioButton.isDisplayed();
return Level6RadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_Level6RadioButton(){
if(!Level6RadioButton.isSelected()){
Level6RadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_Level6RadioButton(){
return Level6RadioButton.isSelected();
}

public void fill_CatalogueItemCodeTextBox(String expectedValue, long millis) throws Exception {
CatalogueItemCodeTextBox.clear();
if(expectedValue.trim().length()>0){
CatalogueItemCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CatalogueItemCodeTextBox(){
CatalogueItemCodeTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CatalogueItemCodeTextBox(){
CatalogueItemCodeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CatalogueItemCodeTextBox(){
return CatalogueItemCodeTextBox.getAttribute("value");
}

public void assertText_CatalogueItemCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CatalogueItemCodeTextBox.getText());
}

public boolean verifyText_CatalogueItemCodeTextBox(String expectedValue){
if(CatalogueItemCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CatalogueItemCodeTextBox(String attributeName, String expectedValue){
if(CatalogueItemCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CatalogueItemCodeTextBox(){
try{
CatalogueItemCodeTextBox.isDisplayed();
return CatalogueItemCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CatalogueItemCodeTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CatalogueItemCodeTextBox).perform();
CatalogueItemCodeTextBox.click();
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

public void click_SubmitButton(){
SubmitButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitButton).click(SubmitButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubmitButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SubmitButton(String attributeName, String expectedValue){
if(SubmitButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitButton(){
try{
SubmitButton.isDisplayed();
return SubmitButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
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

public void click_CICodeRow1Link(){
CICodeRow1Link.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CICodeRow1Link_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeRow1Link).click(CICodeRow1Link).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CICodeRow1Link_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CICodeRow1Link);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CICodeRow1Link(){
return CICodeRow1Link.getText();
}

public void assertText_CICodeRow1Link(String expectedValue){
Assert.assertEquals(expectedValue, CICodeRow1Link.getText());
}

public boolean verifyText_CICodeRow1Link(String expectedValue){
if(CICodeRow1Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CICodeRow1Link(String attributeName, String expectedValue){
if(CICodeRow1Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CICodeRow1Link(){
try{
CICodeRow1Link.isDisplayed();
return CICodeRow1Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CICodeRow1Link(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeRow1Link).perform();
CICodeRow1Link.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

}
