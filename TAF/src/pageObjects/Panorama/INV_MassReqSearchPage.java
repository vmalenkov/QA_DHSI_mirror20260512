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
public class INV_MassReqSearchPage extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='massRequisitionSearchForm:massReqSearchHeaderCollapsibleSection:massRequisitionId']")
private WebElement RequisitionIdTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='massRequisitionSearchForm:massReqSearchHeaderCollapsibleSection:MassRequisitionStatusId']")
private WebElement MassRequisitionStatusDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='massRequisitionSearchForm:SearchButtonId']")
private WebElement SearchButton;

@FindBy(how=How.XPATH, using=".//*[@id='massRequisitionSearchForm:errorMsgs']/tbody/tr/td")
private WebElement errorMsgsLabel;

@FindBy(how=How.XPATH, using=".//*[@id='massRequisitionSearchForm:massReqSearchResultsCollapsibleSection:massReqCreateButtonId']")
private WebElement MassReqCreateButton;

public void fill_RequisitionIdTextBox(String expectedValue, long millis) throws Exception {
RequisitionIdTextBox.clear();
if(expectedValue.trim().length()>0){
RequisitionIdTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RequisitionIdTextBox(){
RequisitionIdTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RequisitionIdTextBox(){
RequisitionIdTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RequisitionIdTextBox(){
return RequisitionIdTextBox.getAttribute("value");
}

public void assertText_RequisitionIdTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RequisitionIdTextBox.getText());
}

public boolean verifyText_RequisitionIdTextBox(String expectedValue){
if(RequisitionIdTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RequisitionIdTextBox(String attributeName, String expectedValue){
if(RequisitionIdTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RequisitionIdTextBox(){
try{
RequisitionIdTextBox.isDisplayed();
return RequisitionIdTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RequisitionIdTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RequisitionIdTextBox).perform();
RequisitionIdTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_MassRequisitionStatusDropDown(String attributeName, String expectedValue){
if(MassRequisitionStatusDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MassRequisitionStatusDropDown(){
try{
MassRequisitionStatusDropDown.isDisplayed();
return MassRequisitionStatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_MassRequisitionStatusDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (MassRequisitionStatusDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_MassRequisitionStatusDropDown(String inputdata){
new Select (MassRequisitionStatusDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_MassRequisitionStatusDropDown(){
return new Select (MassRequisitionStatusDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_MassRequisitionStatusDropDown(){
return new Select (MassRequisitionStatusDropDown).getFirstSelectedOption().getAttribute("value");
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

public void click_errorMsgsLabel(){
errorMsgsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_errorMsgsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(errorMsgsLabel).click(errorMsgsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_errorMsgsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", errorMsgsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_errorMsgsLabel(){
return errorMsgsLabel.getText();
}

public void assertText_errorMsgsLabel(String expectedValue){
Assert.assertEquals(expectedValue, errorMsgsLabel.getText());
}

public boolean verifyText_errorMsgsLabel(String expectedValue){
if(errorMsgsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_errorMsgsLabel(String attributeName, String expectedValue){
if(errorMsgsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_errorMsgsLabel(){
try{
errorMsgsLabel.isDisplayed();
return errorMsgsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_errorMsgsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(errorMsgsLabel).perform();
errorMsgsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MassReqCreateButton(){
MassReqCreateButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MassReqCreateButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MassReqCreateButton).click(MassReqCreateButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MassReqCreateButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MassReqCreateButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_MassReqCreateButton(String attributeName, String expectedValue){
if(MassReqCreateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MassReqCreateButton(){
try{
MassReqCreateButton.isDisplayed();
return MassReqCreateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
