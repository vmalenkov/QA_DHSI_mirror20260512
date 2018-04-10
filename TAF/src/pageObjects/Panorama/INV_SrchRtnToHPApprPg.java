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
public class INV_SrchRtnToHPApprPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form:RetSearchCommonSectionReturnSearchCommonSection:ajaxCollapsableSection']/table[1]/tbody/tr/th[contains(.,'Search Returns')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:RetSearchCommonSectionReturnSearchCommonSection:returnToHPSearchTypeaheadSearch']")
private WebElement ShipFromHPTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:RetSearchCommonSectionReturnSearchCommonSection:idsnew2603']")
private WebElement ShipFromHPSearchLink;

@FindBy(how=How.XPATH, using=".//*[@id='form:RetSearchCommonSectionReturnSearchCommonSection:approveReturnSearchList']")
private WebElement ShipToHPDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:RetSearchCommonSectionReturnSearchCommonSection:newids33']")
private WebElement RetStatusDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:RetSearchCommonSectionReturnSearchCommonSection:newids22']")
private WebElement RetTypeDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:RetSearchCommonSectionReturnSearchCommonSection:newids8']")
private WebElement RetIDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:RetSearchCommonSectionReturnSearchCommonSection:overrideHPSecurityCheckbox']")
private WebElement OverrideHPSecurityCheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:searchBtnId']")
private WebElement SearchButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:ReturnSearchResultsSectionApproveReturnResultsSection:newids8277']")
private WebElement ApproveButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:ReturnSearchResultsSectionApproveReturnResultsSection:resultsTable:0:selection:0']")
private WebElement SearchResultRow1RadioButton;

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

public void fill_ShipFromHPTextBox(String expectedValue, long millis) throws Exception {
ShipFromHPTextBox.clear();
if(expectedValue.trim().length()>0){
ShipFromHPTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ShipFromHPTextBox(){
ShipFromHPTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipFromHPTextBox(){
ShipFromHPTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ShipFromHPTextBox(){
return ShipFromHPTextBox.getAttribute("value");
}

public void assertText_ShipFromHPTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ShipFromHPTextBox.getText());
}

public boolean verifyText_ShipFromHPTextBox(String expectedValue){
if(ShipFromHPTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShipFromHPTextBox(String attributeName, String expectedValue){
if(ShipFromHPTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipFromHPTextBox(){
try{
ShipFromHPTextBox.isDisplayed();
return ShipFromHPTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipFromHPTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShipFromHPTextBox).perform();
ShipFromHPTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipFromHPSearchLink(){
ShipFromHPSearchLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipFromHPSearchLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShipFromHPSearchLink).click(ShipFromHPSearchLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipFromHPSearchLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipFromHPSearchLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ShipFromHPSearchLink(){
return ShipFromHPSearchLink.getText();
}

public void assertText_ShipFromHPSearchLink(String expectedValue){
Assert.assertEquals(expectedValue, ShipFromHPSearchLink.getText());
}

public boolean verifyText_ShipFromHPSearchLink(String expectedValue){
if(ShipFromHPSearchLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShipFromHPSearchLink(String attributeName, String expectedValue){
if(ShipFromHPSearchLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipFromHPSearchLink(){
try{
ShipFromHPSearchLink.isDisplayed();
return ShipFromHPSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipFromHPSearchLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShipFromHPSearchLink).perform();
ShipFromHPSearchLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShipToHPDropDown(String attributeName, String expectedValue){
if(ShipToHPDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipToHPDropDown(){
try{
ShipToHPDropDown.isDisplayed();
return ShipToHPDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ShipToHPDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ShipToHPDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ShipToHPDropDown(String inputdata){
new Select (ShipToHPDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ShipToHPDropDown(){
return new Select (ShipToHPDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ShipToHPDropDown(){
return new Select (ShipToHPDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_RetStatusDropDown(String attributeName, String expectedValue){
if(RetStatusDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RetStatusDropDown(){
try{
RetStatusDropDown.isDisplayed();
return RetStatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RetStatusDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (RetStatusDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_RetStatusDropDown(String inputdata){
new Select (RetStatusDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_RetStatusDropDown(){
return new Select (RetStatusDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_RetStatusDropDown(){
return new Select (RetStatusDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_RetTypeDropDown(String attributeName, String expectedValue){
if(RetTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RetTypeDropDown(){
try{
RetTypeDropDown.isDisplayed();
return RetTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RetTypeDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (RetTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_RetTypeDropDown(String inputdata){
new Select (RetTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_RetTypeDropDown(){
return new Select (RetTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_RetTypeDropDown(){
return new Select (RetTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_RetIDTextBox(String expectedValue, long millis) throws Exception {
RetIDTextBox.clear();
if(expectedValue.trim().length()>0){
RetIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RetIDTextBox(){
RetIDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RetIDTextBox(){
RetIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RetIDTextBox(){
return RetIDTextBox.getAttribute("value");
}

public void assertText_RetIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RetIDTextBox.getText());
}

public boolean verifyText_RetIDTextBox(String expectedValue){
if(RetIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RetIDTextBox(String attributeName, String expectedValue){
if(RetIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RetIDTextBox(){
try{
RetIDTextBox.isDisplayed();
return RetIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RetIDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RetIDTextBox).perform();
RetIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_OverrideHPSecurityCheckBox(String attributeName, String expectedValue){
if(OverrideHPSecurityCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OverrideHPSecurityCheckBox(){
try{
OverrideHPSecurityCheckBox.isDisplayed();
return OverrideHPSecurityCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_OverrideHPSecurityCheckBox(){
if(!OverrideHPSecurityCheckBox.isSelected()){
OverrideHPSecurityCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_OverrideHPSecurityCheckBox(){
if(OverrideHPSecurityCheckBox.isSelected()){
OverrideHPSecurityCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_OverrideHPSecurityCheckBox(){
return OverrideHPSecurityCheckBox.isSelected();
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

public void click_ApproveButton(){
ApproveButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApproveButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ApproveButton).click(ApproveButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApproveButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApproveButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApproveButton(String attributeName, String expectedValue){
if(ApproveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApproveButton(){
try{
ApproveButton.isDisplayed();
return ApproveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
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

}
