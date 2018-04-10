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
public class INV_AuthAppReqSearchPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='pageTitle'][contains(.,'Approve / Authorize')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:ReqSearchCommonSectionReqSearchCommonSection:approveReqSearchTypeaheadSearch']")
private WebElement ShipToHPTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:ReqSearchCommonSectionReqSearchCommonSection:idsnew2603']")
private WebElement ShipToHPSearchLink;

@FindBy(how=How.XPATH, using=".//*[@id='form:ReqSearchCommonSectionReqSearchCommonSection:approveReqSearchShipFromList']")
private WebElement ShipFromHPDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:ReqSearchCommonSectionReqSearchCommonSection:newids8657']")
private WebElement ReqStatusDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:ReqSearchCommonSectionReqSearchCommonSection:newids8676']")
private WebElement ReqIDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:ReqSearchCommonSectionReqSearchCommonSection:overrideHPSecurityCheckbox']")
private WebElement OverrideHPSecurityCheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:searchBtnId']")
private WebElement SearchButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:RequisitionSearchResultsSectionApproveReqResultsSection:resultsTable:0:selection']")
private WebElement SearchResultRow1CheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:RequisitionSearchResultsSectionApproveReqResultsSection:newids8277']")
private WebElement ApproveButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:RequisitionSearchResultsSectionApproveReqResultsSection:newids8278']")
private WebElement AuthorizeButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:RequisitionSearchResultsSectionApproveReqResultsSection:newids8279']")
private WebElement ChangeToPendingApprovalButton;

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

public void fill_ShipToHPTextBox(String expectedValue, long millis) throws Exception {
ShipToHPTextBox.clear();
if(expectedValue.trim().length()>0){
ShipToHPTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ShipToHPTextBox(){
ShipToHPTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShipToHPTextBox(){
ShipToHPTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ShipToHPTextBox(){
return ShipToHPTextBox.getAttribute("value");
}

public void assertText_ShipToHPTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ShipToHPTextBox.getText());
}

public boolean verifyText_ShipToHPTextBox(String expectedValue){
if(ShipToHPTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ShipToHPTextBox(String attributeName, String expectedValue){
if(ShipToHPTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShipToHPTextBox(){
try{
ShipToHPTextBox.isDisplayed();
return ShipToHPTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ShipToHPTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShipToHPTextBox).perform();
ShipToHPTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public boolean verifyAttribute_SearchResultRow1CheckBox(String attributeName, String expectedValue){
if(SearchResultRow1CheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchResultRow1CheckBox(){
try{
SearchResultRow1CheckBox.isDisplayed();
return SearchResultRow1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SearchResultRow1CheckBox(){
if(!SearchResultRow1CheckBox.isSelected()){
SearchResultRow1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_SearchResultRow1CheckBox(){
if(SearchResultRow1CheckBox.isSelected()){
SearchResultRow1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SearchResultRow1CheckBox(){
return SearchResultRow1CheckBox.isSelected();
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

public void click_AuthorizeButton(){
AuthorizeButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AuthorizeButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AuthorizeButton).click(AuthorizeButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AuthorizeButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AuthorizeButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AuthorizeButton(String attributeName, String expectedValue){
if(AuthorizeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AuthorizeButton(){
try{
AuthorizeButton.isDisplayed();
return AuthorizeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ChangeToPendingApprovalButton(){
ChangeToPendingApprovalButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ChangeToPendingApprovalButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ChangeToPendingApprovalButton).click(ChangeToPendingApprovalButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ChangeToPendingApprovalButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ChangeToPendingApprovalButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ChangeToPendingApprovalButton(String attributeName, String expectedValue){
if(ChangeToPendingApprovalButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ChangeToPendingApprovalButton(){
try{
ChangeToPendingApprovalButton.isDisplayed();
return ChangeToPendingApprovalButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
