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
public class INVSrchRtnFrmExtlMngPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form:RetSearchCommonSectionReturnSearchCommonSection:ajaxCollapsableSection']/table[1]/tbody/tr/th[contains(.,'Return Product From External Customer Search')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:RetSearchCommonSectionReturnSearchCommonSection:returnToHPSearchTypeaheadSearch']")
private WebElement ShipFromHPTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:RetSearchCommonSectionReturnSearchCommonSection:idsnew2603']")
private WebElement ShipFromHPSearchLink;

@FindBy(how=How.XPATH, using=".//*[@id='form:RetSearchCommonSectionReturnSearchCommonSection:returnToHPSearchShipToList']")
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

@FindBy(how=How.XPATH, using=".//*[@id='form:ReturnSearchResultsSectionReturnResultsSection:newids8696']")
private WebElement CreateNewReturnFromExternalCustomerButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:ReturnSearchResultsSectionReturnResultsSection:resultsTable:0:returnIDOutputLink']")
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

public void click_CreateNewReturnFromExternalCustomerButton(){
CreateNewReturnFromExternalCustomerButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewReturnFromExternalCustomerButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CreateNewReturnFromExternalCustomerButton).click(CreateNewReturnFromExternalCustomerButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewReturnFromExternalCustomerButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateNewReturnFromExternalCustomerButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateNewReturnFromExternalCustomerButton(String attributeName, String expectedValue){
if(CreateNewReturnFromExternalCustomerButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateNewReturnFromExternalCustomerButton(){
try{
CreateNewReturnFromExternalCustomerButton.isDisplayed();
return CreateNewReturnFromExternalCustomerButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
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
