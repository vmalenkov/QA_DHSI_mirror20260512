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
public class INV_HPPSearchPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form:HPSearchCriteriaSectionReqSearchCommonSection:ajaxCollapsableSection']/table[1]/tbody/tr/th[contains(., 'Holding Point Profile Search')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:HPSearchCriteriaSectionReqSearchCommonSection:holdingPointType_dLst']")
private WebElement HPTypeDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:HPSearchCriteriaSectionReqSearchCommonSection:hpTypeaheadSearch']")
private WebElement HPDescriptionTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:HoldingPointSearchResultsSectionHPSearchResultsSection:resultsTable:0:selection']")
private WebElement FirstRowSelectCheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:HoldingPointSearchResultsSectionHPSearchResultsSection:newids3516']")
private WebElement AddHPButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:HPSearchCriteriaSectionReqSearchCommonSection:overrideHPSecurityCheckbox']")
private WebElement OverrideHPSecurityCheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:searchBtnId']")
private WebElement SearchButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:clearBtnId']")
private WebElement ClearButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:HoldingPointSearchResultsSectionHPSearchResultsSection:resultsTableSelectAllButton']")
private WebElement SelectAllButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:HoldingPointSearchResultsSectionHPSearchResultsSection:newids3518']")
private WebElement ChangeParamForMultHPsButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:errorMsgs']/tbody/tr/td")
private WebElement ErrorMsgsLabel;

@FindBy(how=How.XPATH, using=".//table [@ id='form:HoldingPointSearchResultsSectionHPSearchResultsSection:resultsTable'] /tbody")
private WebElement SearchResultsTableBodyWebElement;

@FindBy(how=How.XPATH, using=".//table [@ id='form:HoldingPointSearchResultsSectionHPSearchResultsSection:resultsTable']/tbody/tr[1]/.//span[@ id='form:HoldingPointSearchResultsSectionHPSearchResultsSection:resultsTable:0:holdingPointDisplayMyPopupPanel']/div")
private WebElement SearchResultsFirstRowDescWebElement;

@FindBy(how=How.XPATH, using=".//input[@value='Update']")
private WebElement UpdateButton;

@FindBy(how=How.XPATH, using=".//div [@id='ajaxAuto_form:HPSearchCriteriaSectionReqSearchCommonSection:hpTypeaheadSearch']/ul/li[1]")
private WebElement HPDescriptionWebElement;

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

public WebElement verifyPresent_PageTitleLabel() throws Exception {
try{
PageTitleLabel.isDisplayed();
return PageTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_PageTitleLabel() throws Exception {
try{
PageTitleLabel.isDisplayed();
if(!PageTitleLabel.isEnabled()) {
throw new Exception("PageTitleLabel is not Enabled");
}
return PageTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PageTitleLabel(){
try{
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

public boolean verifyAttribute_HPTypeDropDown(String attributeName, String expectedValue){
if(HPTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPTypeDropDown() throws Exception {
try{
HPTypeDropDown.isDisplayed();
return HPTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_HPTypeDropDown() throws Exception {
try{
HPTypeDropDown.isDisplayed();
if(!HPTypeDropDown.isEnabled()) {
throw new Exception("HPTypeDropDown is not Enabled");
}
return HPTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPTypeDropDown(){
try{
return HPTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPTypeDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (HPTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_HPTypeDropDown(String inputdata){
new Select (HPTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_HPTypeDropDown(){
return new Select (HPTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_HPTypeDropDown(){
return new Select (HPTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_HPDescriptionTextBox(String expectedValue, long millis) throws Exception {
HPDescriptionTextBox.clear();
if(expectedValue.trim().length()>0){
HPDescriptionTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HPDescriptionTextBox(){
HPDescriptionTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPDescriptionTextBox(){
HPDescriptionTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HPDescriptionTextBox(){
return HPDescriptionTextBox.getAttribute("value");
}

public void assertText_HPDescriptionTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HPDescriptionTextBox.getText());
}

public boolean verifyText_HPDescriptionTextBox(String expectedValue){
if(HPDescriptionTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPDescriptionTextBox(String attributeName, String expectedValue){
if(HPDescriptionTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPDescriptionTextBox() throws Exception {
try{
HPDescriptionTextBox.isDisplayed();
return HPDescriptionTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_HPDescriptionTextBox() throws Exception {
try{
HPDescriptionTextBox.isDisplayed();
if(!HPDescriptionTextBox.isEnabled()) {
throw new Exception("HPDescriptionTextBox is not Enabled");
}
return HPDescriptionTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPDescriptionTextBox(){
try{
return HPDescriptionTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPDescriptionTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPDescriptionTextBox).perform();
HPDescriptionTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_FirstRowSelectCheckBox(String attributeName, String expectedValue){
if(FirstRowSelectCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstRowSelectCheckBox() throws Exception {
try{
FirstRowSelectCheckBox.isDisplayed();
return FirstRowSelectCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_FirstRowSelectCheckBox() throws Exception {
try{
FirstRowSelectCheckBox.isDisplayed();
if(!FirstRowSelectCheckBox.isEnabled()) {
throw new Exception("FirstRowSelectCheckBox is not Enabled");
}
return FirstRowSelectCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstRowSelectCheckBox(){
try{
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

public void click_AddHPButton(){
AddHPButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddHPButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddHPButton).click(AddHPButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddHPButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddHPButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddHPButton(String attributeName, String expectedValue){
if(AddHPButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddHPButton() throws Exception {
try{
AddHPButton.isDisplayed();
return AddHPButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_AddHPButton() throws Exception {
try{
AddHPButton.isDisplayed();
if(!AddHPButton.isEnabled()) {
throw new Exception("AddHPButton is not Enabled");
}
return AddHPButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddHPButton(){
try{
return AddHPButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_OverrideHPSecurityCheckBox(String attributeName, String expectedValue){
if(OverrideHPSecurityCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OverrideHPSecurityCheckBox() throws Exception {
try{
OverrideHPSecurityCheckBox.isDisplayed();
return OverrideHPSecurityCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_OverrideHPSecurityCheckBox() throws Exception {
try{
OverrideHPSecurityCheckBox.isDisplayed();
if(!OverrideHPSecurityCheckBox.isEnabled()) {
throw new Exception("OverrideHPSecurityCheckBox is not Enabled");
}
return OverrideHPSecurityCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OverrideHPSecurityCheckBox(){
try{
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

public WebElement verifyPresent_SearchButton() throws Exception {
try{
SearchButton.isDisplayed();
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_SearchButton() throws Exception {
try{
SearchButton.isDisplayed();
if(!SearchButton.isEnabled()) {
throw new Exception("SearchButton is not Enabled");
}
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchButton(){
try{
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ClearButton(){
ClearButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClearButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClearButton).click(ClearButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClearButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClearButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ClearButton(String attributeName, String expectedValue){
if(ClearButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClearButton() throws Exception {
try{
ClearButton.isDisplayed();
return ClearButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ClearButton() throws Exception {
try{
ClearButton.isDisplayed();
if(!ClearButton.isEnabled()) {
throw new Exception("ClearButton is not Enabled");
}
return ClearButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClearButton(){
try{
return ClearButton;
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

public WebElement verifyPresent_SelectAllButton() throws Exception {
try{
SelectAllButton.isDisplayed();
return SelectAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_SelectAllButton() throws Exception {
try{
SelectAllButton.isDisplayed();
if(!SelectAllButton.isEnabled()) {
throw new Exception("SelectAllButton is not Enabled");
}
return SelectAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectAllButton(){
try{
return SelectAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ChangeParamForMultHPsButton(){
ChangeParamForMultHPsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ChangeParamForMultHPsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ChangeParamForMultHPsButton).click(ChangeParamForMultHPsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ChangeParamForMultHPsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ChangeParamForMultHPsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ChangeParamForMultHPsButton(String attributeName, String expectedValue){
if(ChangeParamForMultHPsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ChangeParamForMultHPsButton() throws Exception {
try{
ChangeParamForMultHPsButton.isDisplayed();
return ChangeParamForMultHPsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ChangeParamForMultHPsButton() throws Exception {
try{
ChangeParamForMultHPsButton.isDisplayed();
if(!ChangeParamForMultHPsButton.isEnabled()) {
throw new Exception("ChangeParamForMultHPsButton is not Enabled");
}
return ChangeParamForMultHPsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ChangeParamForMultHPsButton(){
try{
return ChangeParamForMultHPsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ErrorMsgsLabel(){
ErrorMsgsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ErrorMsgsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ErrorMsgsLabel).click(ErrorMsgsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ErrorMsgsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ErrorMsgsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ErrorMsgsLabel(){
return ErrorMsgsLabel.getText();
}

public void assertText_ErrorMsgsLabel(String expectedValue){
Assert.assertEquals(expectedValue, ErrorMsgsLabel.getText());
}

public boolean verifyText_ErrorMsgsLabel(String expectedValue){
if(ErrorMsgsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ErrorMsgsLabel(String attributeName, String expectedValue){
if(ErrorMsgsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ErrorMsgsLabel() throws Exception {
try{
ErrorMsgsLabel.isDisplayed();
return ErrorMsgsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ErrorMsgsLabel() throws Exception {
try{
ErrorMsgsLabel.isDisplayed();
if(!ErrorMsgsLabel.isEnabled()) {
throw new Exception("ErrorMsgsLabel is not Enabled");
}
return ErrorMsgsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ErrorMsgsLabel(){
try{
return ErrorMsgsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ErrorMsgsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ErrorMsgsLabel).perform();
ErrorMsgsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_SearchResultsTableBodyWebElement() throws Exception {
try{
SearchResultsTableBodyWebElement.isDisplayed();
return SearchResultsTableBodyWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_SearchResultsTableBodyWebElement() throws Exception {
try{
SearchResultsTableBodyWebElement.isDisplayed();
if(!SearchResultsTableBodyWebElement.isEnabled()) {
throw new Exception("SearchResultsTableBodyWebElement is not Enabled");
}
return SearchResultsTableBodyWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchResultsTableBodyWebElement(){
try{
return SearchResultsTableBodyWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SearchResultsFirstRowDescWebElement(){
SearchResultsFirstRowDescWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SearchResultsFirstRowDescWebElement(){
return SearchResultsFirstRowDescWebElement.getText();
}

public void assertText_SearchResultsFirstRowDescWebElement(String expectedValue){
Assert.assertEquals(expectedValue, SearchResultsFirstRowDescWebElement.getText());
}

public boolean verifyText_SearchResultsFirstRowDescWebElement(String expectedValue){
if(SearchResultsFirstRowDescWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchResultsFirstRowDescWebElement(String attributeName, String expectedValue){
if(SearchResultsFirstRowDescWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchResultsFirstRowDescWebElement() throws Exception {
try{
SearchResultsFirstRowDescWebElement.isDisplayed();
return SearchResultsFirstRowDescWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_SearchResultsFirstRowDescWebElement() throws Exception {
try{
SearchResultsFirstRowDescWebElement.isDisplayed();
if(!SearchResultsFirstRowDescWebElement.isEnabled()) {
throw new Exception("SearchResultsFirstRowDescWebElement is not Enabled");
}
return SearchResultsFirstRowDescWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchResultsFirstRowDescWebElement(){
try{
return SearchResultsFirstRowDescWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_UpdateButton(){
UpdateButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateButton).click(UpdateButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateButton(String attributeName, String expectedValue){
if(UpdateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateButton() throws Exception {
try{
UpdateButton.isDisplayed();
return UpdateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_UpdateButton() throws Exception {
try{
UpdateButton.isDisplayed();
if(!UpdateButton.isEnabled()) {
throw new Exception("UpdateButton is not Enabled");
}
return UpdateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UpdateButton(){
try{
return UpdateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_HPDescriptionWebElement(){
HPDescriptionWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HPDescriptionWebElement(){
return HPDescriptionWebElement.getText();
}

public void assertText_HPDescriptionWebElement(String expectedValue){
Assert.assertEquals(expectedValue, HPDescriptionWebElement.getText());
}

public boolean verifyText_HPDescriptionWebElement(String expectedValue){
if(HPDescriptionWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPDescriptionWebElement(String attributeName, String expectedValue){
if(HPDescriptionWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPDescriptionWebElement() throws Exception {
try{
HPDescriptionWebElement.isDisplayed();
return HPDescriptionWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_HPDescriptionWebElement() throws Exception {
try{
HPDescriptionWebElement.isDisplayed();
if(!HPDescriptionWebElement.isEnabled()) {
throw new Exception("HPDescriptionWebElement is not Enabled");
}
return HPDescriptionWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPDescriptionWebElement(){
try{
return HPDescriptionWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
