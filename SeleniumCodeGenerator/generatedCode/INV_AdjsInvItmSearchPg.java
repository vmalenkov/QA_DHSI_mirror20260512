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
public class INV_AdjsInvItmSearchPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form:AdjustSearchCriteriaSectionAdjustSearchCriteriaSection:ajaxCollapsableSection']/table[1]/tbody/tr/th[contains(., 'Inventory Item Search')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:AdjustSearchCriteriaSectionAdjustSearchCriteriaSection:newids1929']")
private WebElement ReconciliationTypeDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form:AdjustSearchCriteriaSectionAdjustSearchCriteriaSection:HoldingPoint']")
private WebElement HPTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:AdjustSearchCriteriaSectionAdjustSearchCriteriaSection:idsnew2603']")
private WebElement HPSearchLink;

@FindBy(how=How.XPATH, using=".//*[@id='form:AdjustSearchCriteriaSectionAdjustSearchCriteriaSection:productAlternateID_cbox']")
private WebElement ProdAltIDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:AdjustSearchCriteriaSectionAdjustSearchCriteriaSection:catalogueItemCode_cbox']")
private WebElement CICodeTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:AdjustSearchCriteriaSectionAdjustSearchCriteriaSection:newids2029']")
private WebElement CICodeSearchLink;

@FindBy(how=How.XPATH, using=".//*[@id='form:AdjustSearchCriteriaSectionAdjustSearchCriteriaSection:overrideHPSecurityCheckbox']")
private WebElement OverrideHPSecurityCheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:searchBtnId']")
private WebElement SearchButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:clearBtnId']")
private WebElement ClearButton;

@FindBy(how=How.XPATH, using=".//*[@value='New Adjust']")
private WebElement NewAjustButton;

@FindBy(how=How.XPATH, using=".//*[@id='errorMsgs']/tbody/tr/td")
private WebElement ErrorMsgsButton;

@FindBy(how=How.XPATH, using=".//table [@ id='form:AdjustCCQuantitySearchResultsSectionAdjustSearchResultsSection:resultsTable']")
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

public boolean verifyAttribute_ReconciliationTypeDropDown(String attributeName, String expectedValue){
if(ReconciliationTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReconciliationTypeDropDown(){
try{
ReconciliationTypeDropDown.isDisplayed();
return ReconciliationTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReconciliationTypeDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ReconciliationTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ReconciliationTypeDropDown(String inputdata){
new Select (ReconciliationTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ReconciliationTypeDropDown(){
return new Select (ReconciliationTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ReconciliationTypeDropDown(){
return new Select (ReconciliationTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_HPTextBox(String expectedValue, long millis) throws Exception {
HPTextBox.clear();
if(expectedValue.trim().length()>0){
HPTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HPTextBox(){
HPTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPTextBox(){
HPTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HPTextBox(){
return HPTextBox.getAttribute("value");
}

public void assertText_HPTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HPTextBox.getText());
}

public boolean verifyText_HPTextBox(String expectedValue){
if(HPTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPTextBox(String attributeName, String expectedValue){
if(HPTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPTextBox(){
try{
HPTextBox.isDisplayed();
return HPTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPTextBox).perform();
HPTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPSearchLink(){
HPSearchLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPSearchLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPSearchLink).click(HPSearchLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPSearchLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HPSearchLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HPSearchLink(){
return HPSearchLink.getText();
}

public void assertText_HPSearchLink(String expectedValue){
Assert.assertEquals(expectedValue, HPSearchLink.getText());
}

public boolean verifyText_HPSearchLink(String expectedValue){
if(HPSearchLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPSearchLink(String attributeName, String expectedValue){
if(HPSearchLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPSearchLink(){
try{
HPSearchLink.isDisplayed();
return HPSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPSearchLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPSearchLink).perform();
HPSearchLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ProdAltIDTextBox(String expectedValue, long millis) throws Exception {
ProdAltIDTextBox.clear();
if(expectedValue.trim().length()>0){
ProdAltIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProdAltIDTextBox(){
ProdAltIDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProdAltIDTextBox(){
ProdAltIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ProdAltIDTextBox(){
return ProdAltIDTextBox.getAttribute("value");
}

public void assertText_ProdAltIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProdAltIDTextBox.getText());
}

public boolean verifyText_ProdAltIDTextBox(String expectedValue){
if(ProdAltIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProdAltIDTextBox(String attributeName, String expectedValue){
if(ProdAltIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProdAltIDTextBox(){
try{
ProdAltIDTextBox.isDisplayed();
return ProdAltIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProdAltIDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProdAltIDTextBox).perform();
ProdAltIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_CICodeTextBox(String expectedValue, long millis) throws Exception {
CICodeTextBox.clear();
if(expectedValue.trim().length()>0){
CICodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CICodeTextBox(){
CICodeTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CICodeTextBox(){
CICodeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CICodeTextBox(){
return CICodeTextBox.getAttribute("value");
}

public void assertText_CICodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CICodeTextBox.getText());
}

public boolean verifyText_CICodeTextBox(String expectedValue){
if(CICodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CICodeTextBox(String attributeName, String expectedValue){
if(CICodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CICodeTextBox(){
try{
CICodeTextBox.isDisplayed();
return CICodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CICodeTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeTextBox).perform();
CICodeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CICodeSearchLink(){
CICodeSearchLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CICodeSearchLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeSearchLink).click(CICodeSearchLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CICodeSearchLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CICodeSearchLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_CICodeSearchLink(){
return CICodeSearchLink.getText();
}

public void assertText_CICodeSearchLink(String expectedValue){
Assert.assertEquals(expectedValue, CICodeSearchLink.getText());
}

public boolean verifyText_CICodeSearchLink(String expectedValue){
if(CICodeSearchLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CICodeSearchLink(String attributeName, String expectedValue){
if(CICodeSearchLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CICodeSearchLink(){
try{
CICodeSearchLink.isDisplayed();
return CICodeSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CICodeSearchLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeSearchLink).perform();
CICodeSearchLink.click();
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

public WebElement verifyPresent_ClearButton(){
try{
ClearButton.isDisplayed();
return ClearButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NewAjustButton(){
NewAjustButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NewAjustButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(NewAjustButton).click(NewAjustButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NewAjustButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewAjustButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NewAjustButton(String attributeName, String expectedValue){
if(NewAjustButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewAjustButton(){
try{
NewAjustButton.isDisplayed();
return NewAjustButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ErrorMsgsButton(){
ErrorMsgsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ErrorMsgsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ErrorMsgsButton).click(ErrorMsgsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ErrorMsgsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ErrorMsgsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ErrorMsgsButton(String attributeName, String expectedValue){
if(ErrorMsgsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ErrorMsgsButton(){
try{
ErrorMsgsButton.isDisplayed();
return ErrorMsgsButton;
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
