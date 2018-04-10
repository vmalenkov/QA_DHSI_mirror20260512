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
public class INV_AdjustCldChnQtyPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='adjustCCForm:adjustCCSection:ajaxCollapsableSection']/table[1]/tbody/tr/th[contains(., 'Adjust Cold-Chain Quantity')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='adjustCCForm:AdjustCCDetails_Cancel_btn_id']")
private WebElement CancelButton;

@FindBy(how=How.XPATH, using=".//*[@id='adjustCCForm:adjustCCSection:AdjustCCDetails_CreateSublot_btn_id']")
private WebElement CreateSubLotButton;

@FindBy(how=How.XPATH, using=".//table [@ id='adjustCCForm:adjustCCSection:adjustCCTable']")
private WebElement SearchResultsTableWebElement;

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

public void click_CreateSubLotButton(){
CreateSubLotButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateSubLotButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CreateSubLotButton).click(CreateSubLotButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateSubLotButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateSubLotButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateSubLotButton(String attributeName, String expectedValue){
if(CreateSubLotButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateSubLotButton(){
try{
CreateSubLotButton.isDisplayed();
return CreateSubLotButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SearchResultsTableWebElement(){
SearchResultsTableWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SearchResultsTableWebElement(){
return SearchResultsTableWebElement.getText();
}

public void assertText_SearchResultsTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, SearchResultsTableWebElement.getText());
}

public boolean verifyText_SearchResultsTableWebElement(String expectedValue){
if(SearchResultsTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchResultsTableWebElement(String attributeName, String expectedValue){
if(SearchResultsTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchResultsTableWebElement(){
try{
SearchResultsTableWebElement.isDisplayed();
return SearchResultsTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
