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
public class INV_hysInvCntRecountPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form1']/table[1]/tbody/tr/th[contains(., 'Recount')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form1:section:countNumber_input_id']")
private WebElement CountNumberTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form1:section:search_button_id']")
private WebElement SearchButton;

@FindBy(how=How.XPATH, using=".//table [@ id='form1:section:returnItemTableId']")
private WebElement ReturnItemTableWebElement;

@FindBy(how=How.XPATH, using=".//*[@id='form1:save_btn_id']")
private WebElement SaveButton;

@FindBy(how=How.XPATH, using=".//*[@id='form1:complete_btn_id']")
private WebElement CountIsCompleteButton;

@FindBy(how=How.XPATH, using=".//*[@id='form1:report_btn_id']")
private WebElement CreateVarianceReportButton;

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

public void fill_CountNumberTextBox(String expectedValue, long millis) throws Exception {
CountNumberTextBox.clear();
if(expectedValue.trim().length()>0){
CountNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CountNumberTextBox(){
CountNumberTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CountNumberTextBox(){
CountNumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CountNumberTextBox(){
return CountNumberTextBox.getAttribute("value");
}

public void assertText_CountNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CountNumberTextBox.getText());
}

public boolean verifyText_CountNumberTextBox(String expectedValue){
if(CountNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CountNumberTextBox(String attributeName, String expectedValue){
if(CountNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CountNumberTextBox(){
try{
CountNumberTextBox.isDisplayed();
return CountNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CountNumberTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CountNumberTextBox).perform();
CountNumberTextBox.click();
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

public void click_ReturnItemTableWebElement(){
ReturnItemTableWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ReturnItemTableWebElement(){
return ReturnItemTableWebElement.getText();
}

public void assertText_ReturnItemTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ReturnItemTableWebElement.getText());
}

public boolean verifyText_ReturnItemTableWebElement(String expectedValue){
if(ReturnItemTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReturnItemTableWebElement(String attributeName, String expectedValue){
if(ReturnItemTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnItemTableWebElement(){
try{
ReturnItemTableWebElement.isDisplayed();
return ReturnItemTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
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

public void click_CountIsCompleteButton(){
CountIsCompleteButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CountIsCompleteButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CountIsCompleteButton).click(CountIsCompleteButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CountIsCompleteButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CountIsCompleteButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CountIsCompleteButton(String attributeName, String expectedValue){
if(CountIsCompleteButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CountIsCompleteButton(){
try{
CountIsCompleteButton.isDisplayed();
return CountIsCompleteButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateVarianceReportButton(){
CreateVarianceReportButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateVarianceReportButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CreateVarianceReportButton).click(CreateVarianceReportButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateVarianceReportButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateVarianceReportButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateVarianceReportButton(String attributeName, String expectedValue){
if(CreateVarianceReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateVarianceReportButton(){
try{
CreateVarianceReportButton.isDisplayed();
return CreateVarianceReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
