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
public class INV_ProdInvHPLDetPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='hplDetailsForm']/table[1]/tbody/tr/th[contains(.,'Holding Point Location Details')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='hplDetailsForm:catalogueItemAlternateIdId']")
private WebElement ProdAltIDLabel;

@FindBy(how=How.XPATH, using=".//*[@id='hplDetailsForm:CatalogueItemCodeId']")
private WebElement CICodeLabel;

@FindBy(how=How.XPATH, using=".//*[@id='hplDetailsForm:ViewInventoryByHPLTable:0:closedDetailsImage']")
private WebElement SearchResultRow1Button;

@FindBy(how=How.XPATH, using=".//*[@id='hplDetailsForm:newids7205']")
private WebElement CloseButton;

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

public void click_ProdAltIDLabel(){
ProdAltIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProdAltIDLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProdAltIDLabel).click(ProdAltIDLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProdAltIDLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ProdAltIDLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ProdAltIDLabel(){
return ProdAltIDLabel.getText();
}

public void assertText_ProdAltIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, ProdAltIDLabel.getText());
}

public boolean verifyText_ProdAltIDLabel(String expectedValue){
if(ProdAltIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProdAltIDLabel(String attributeName, String expectedValue){
if(ProdAltIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProdAltIDLabel(){
try{
ProdAltIDLabel.isDisplayed();
return ProdAltIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProdAltIDLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProdAltIDLabel).perform();
ProdAltIDLabel.click();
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

public WebElement verifyPresent_CICodeLabel(){
try{
CICodeLabel.isDisplayed();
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

public void click_SearchResultRow1Button(){
SearchResultRow1Button.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchResultRow1Button_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchResultRow1Button).click(SearchResultRow1Button).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchResultRow1Button_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchResultRow1Button);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchResultRow1Button(String attributeName, String expectedValue){
if(SearchResultRow1Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchResultRow1Button(){
try{
SearchResultRow1Button.isDisplayed();
return SearchResultRow1Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CloseButton(){
CloseButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CloseButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CloseButton).click(CloseButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CloseButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CloseButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CloseButton(String attributeName, String expectedValue){
if(CloseButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CloseButton(){
try{
CloseButton.isDisplayed();
return CloseButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
