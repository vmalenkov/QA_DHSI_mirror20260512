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
public class INV_SrchReceiveReqPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form:ReqSearchCommonSectionReqSearchCommonSection:ajaxCollapsableSection']/table[1]/tbody/tr/th[contains(.,'Search Receive Requisition')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:ReqSearchCommonSectionReqSearchCommonSection:receiveReqSearchTypeaheadSearch']")
private WebElement ShipToHPDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:ReqSearchCommonSectionReqSearchCommonSection:idsnew2603']")
private WebElement ShipToHPSearchLink;

@FindBy(how=How.XPATH, using=".//*[@id='form:ReqSearchCommonSectionReqSearchCommonSection:receiveReqSearchShipFromList']")
private WebElement ShipFromHPDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:ReqSearchCommonSectionReqSearchCommonSection:newids8657']")
private WebElement ReqStatusDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:ReqSearchCommonSectionReqSearchCommonSection:newids8680']")
private WebElement ReqTypeDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:ReqSearchCommonSectionReqSearchCommonSection:newids8676']")
private WebElement ReqIDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:ReqSearchCommonSectionReqSearchCommonSection:overrideHPSecurityCheckbox']")
private WebElement OverrideHPSecurityCheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:searchBtnId']")
private WebElement SearchButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:RequisitionSearchResultsSectionReceiveReqResultsSection:newids8598']")
private WebElement ReceiveRequsitionButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:RequisitionSearchResultsSectionReceiveReqResultsSection:resultsTable:0:selection:0']")
private WebElement SearchResultRow1RadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:RequisitionSearchResultsSectionReceiveReqResultsSection:resultsTable:0:requisitionIDOutputLink']")
private WebElement SearchResultRow1Link;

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

public void click_ShipToHPSearchLink(){
ShipToHPSearchLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPSearchLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToHPSearchLink).click(ShipToHPSearchLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPSearchLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShipToHPSearchLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ShipToHPSearchLink(){
return ShipToHPSearchLink.getText();
}

public void assertText_ShipToHPSearchLink(String expectedValue){
Assert.assertEquals(expectedValue, ShipToHPSearchLink.getText());
}

public boolean verifyText_ShipToHPSearchLink(String expectedValue){
if(ShipToHPSearchLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShipToHPSearchLink(String attributeName, String expectedValue){
if(ShipToHPSearchLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipToHPSearchLink(){
try{
ShipToHPSearchLink.isDisplayed();
return ShipToHPSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipToHPSearchLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToHPSearchLink).perform();
ShipToHPSearchLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShipFromHPDropDown(String attributeName, String expectedValue){
if(ShipFromHPDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipFromHPDropDown(){
try{
ShipFromHPDropDown.isDisplayed();
return ShipFromHPDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ShipFromHPDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ShipFromHPDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ShipFromHPDropDown(String inputdata){
new Select (ShipFromHPDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ShipFromHPDropDown(){
return new Select (ShipFromHPDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ShipFromHPDropDown(){
return new Select (ShipFromHPDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_ReqStatusDropDown(String attributeName, String expectedValue){
if(ReqStatusDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReqStatusDropDown(){
try{
ReqStatusDropDown.isDisplayed();
return ReqStatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReqStatusDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ReqStatusDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ReqStatusDropDown(String inputdata){
new Select (ReqStatusDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ReqStatusDropDown(){
return new Select (ReqStatusDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ReqStatusDropDown(){
return new Select (ReqStatusDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_ReqTypeDropDown(String attributeName, String expectedValue){
if(ReqTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReqTypeDropDown(){
try{
ReqTypeDropDown.isDisplayed();
return ReqTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReqTypeDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ReqTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ReqTypeDropDown(String inputdata){
new Select (ReqTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ReqTypeDropDown(){
return new Select (ReqTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ReqTypeDropDown(){
return new Select (ReqTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_ReqIDTextBox(String expectedValue, long millis) throws Exception {
ReqIDTextBox.clear();
if(expectedValue.trim().length()>0){
ReqIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ReqIDTextBox(){
ReqIDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReqIDTextBox(){
ReqIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ReqIDTextBox(){
return ReqIDTextBox.getAttribute("value");
}

public void assertText_ReqIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ReqIDTextBox.getText());
}

public boolean verifyText_ReqIDTextBox(String expectedValue){
if(ReqIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReqIDTextBox(String attributeName, String expectedValue){
if(ReqIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReqIDTextBox(){
try{
ReqIDTextBox.isDisplayed();
return ReqIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReqIDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReqIDTextBox).perform();
ReqIDTextBox.click();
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

public void click_ReceiveRequsitionButton(){
ReceiveRequsitionButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReceiveRequsitionButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReceiveRequsitionButton).click(ReceiveRequsitionButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReceiveRequsitionButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReceiveRequsitionButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReceiveRequsitionButton(String attributeName, String expectedValue){
if(ReceiveRequsitionButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReceiveRequsitionButton(){
try{
ReceiveRequsitionButton.isDisplayed();
return ReceiveRequsitionButton;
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

public void click_SearchResultRow1Link(){
SearchResultRow1Link.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchResultRow1Link_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchResultRow1Link).click(SearchResultRow1Link).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchResultRow1Link_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchResultRow1Link);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SearchResultRow1Link(){
return SearchResultRow1Link.getText();
}

public void assertText_SearchResultRow1Link(String expectedValue){
Assert.assertEquals(expectedValue, SearchResultRow1Link.getText());
}

public boolean verifyText_SearchResultRow1Link(String expectedValue){
if(SearchResultRow1Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchResultRow1Link(String attributeName, String expectedValue){
if(SearchResultRow1Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchResultRow1Link(){
try{
SearchResultRow1Link.isDisplayed();
return SearchResultRow1Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchResultRow1Link(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchResultRow1Link).perform();
SearchResultRow1Link.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

}
