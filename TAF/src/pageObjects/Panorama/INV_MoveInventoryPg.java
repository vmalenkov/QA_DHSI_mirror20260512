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
public class INV_MoveInventoryPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='pageTitle'][contains(.,'Move Inventory Items within a Holding Point')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='moveInventoryForm:MoveSearchCriteriaSectionMoveSearchCriteriaSection:hplCodedisabledInput']")
private WebElement HPLDisabledTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='moveInventoryForm:MoveSearchCriteriaSectionMoveSearchCriteriaSection:hplCode']")
private WebElement HPLTextBox;

@FindBy(how=How.XPATH, using=".//div[@ id='ajaxAuto_moveInventoryForm:MoveSearchCriteriaSectionMoveSearchCriteriaSection:hplCode']/ul/li[1]")
private WebElement HPLPopUpLink;

@FindBy(how=How.XPATH, using=".//*[@id='moveInventoryForm:MoveSearchCriteriaSectionMoveSearchCriteriaSection:HoldingPoint']")
private WebElement HPCodeTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='moveInventoryForm:MoveSearchCriteriaSectionMoveSearchCriteriaSection:idsnew2603']")
private WebElement HPSearchLink;

@FindBy(how=How.XPATH, using=".//*[@id='moveInventoryForm:MoveSearchCriteriaSectionMoveSearchCriteriaSection:overrideHPSecurityCheckbox']")
private WebElement OverrideHPSecurityCheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='moveInventoryForm:searchBtnId']")
private WebElement SearchButton;

@FindBy(how=How.XPATH, using=".//*[@id='moveInventoryForm:MoveSearchResultsSectionMoveSearchResultsSection:resultsTable:0:transactionIDOutputLink']")
private WebElement SearchResultRow1Link;

@FindBy(how=How.XPATH, using=".//*[@id='moveInventoryForm:MoveSearchResultsSectionMoveSearchResultsSection:displayItemsBtn']")
private WebElement NewMoveButton;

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

public void fill_HPLDisabledTextBox(String expectedValue, long millis) throws Exception {
HPLDisabledTextBox.clear();
if(expectedValue.trim().length()>0){
HPLDisabledTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HPLDisabledTextBox(){
HPLDisabledTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPLDisabledTextBox(){
HPLDisabledTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HPLDisabledTextBox(){
return HPLDisabledTextBox.getAttribute("value");
}

public void assertText_HPLDisabledTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HPLDisabledTextBox.getText());
}

public boolean verifyText_HPLDisabledTextBox(String expectedValue){
if(HPLDisabledTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPLDisabledTextBox(String attributeName, String expectedValue){
if(HPLDisabledTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPLDisabledTextBox(){
try{
HPLDisabledTextBox.isDisplayed();
return HPLDisabledTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPLDisabledTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPLDisabledTextBox).perform();
HPLDisabledTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_HPLTextBox(String expectedValue, long millis) throws Exception {
HPLTextBox.clear();
if(expectedValue.trim().length()>0){
HPLTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HPLTextBox(){
HPLTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPLTextBox(){
HPLTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HPLTextBox(){
return HPLTextBox.getAttribute("value");
}

public void assertText_HPLTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HPLTextBox.getText());
}

public boolean verifyText_HPLTextBox(String expectedValue){
if(HPLTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPLTextBox(String attributeName, String expectedValue){
if(HPLTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPLTextBox(){
try{
HPLTextBox.isDisplayed();
return HPLTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPLTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPLTextBox).perform();
HPLTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPLPopUpLink(){
HPLPopUpLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPLPopUpLink_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPLPopUpLink).click(HPLPopUpLink).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPLPopUpLink_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HPLPopUpLink);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HPLPopUpLink(){
return HPLPopUpLink.getText();
}

public void assertText_HPLPopUpLink(String expectedValue){
Assert.assertEquals(expectedValue, HPLPopUpLink.getText());
}

public boolean verifyText_HPLPopUpLink(String expectedValue){
if(HPLPopUpLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPLPopUpLink(String attributeName, String expectedValue){
if(HPLPopUpLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPLPopUpLink(){
try{
HPLPopUpLink.isDisplayed();
return HPLPopUpLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPLPopUpLink(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPLPopUpLink).perform();
HPLPopUpLink.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_HPCodeTextBox(String expectedValue, long millis) throws Exception {
HPCodeTextBox.clear();
if(expectedValue.trim().length()>0){
HPCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HPCodeTextBox(){
HPCodeTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPCodeTextBox(){
HPCodeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HPCodeTextBox(){
return HPCodeTextBox.getAttribute("value");
}

public void assertText_HPCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HPCodeTextBox.getText());
}

public boolean verifyText_HPCodeTextBox(String expectedValue){
if(HPCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPCodeTextBox(String attributeName, String expectedValue){
if(HPCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPCodeTextBox(){
try{
HPCodeTextBox.isDisplayed();
return HPCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPCodeTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPCodeTextBox).perform();
HPCodeTextBox.click();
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

public void click_NewMoveButton(){
NewMoveButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NewMoveButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(NewMoveButton).click(NewMoveButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NewMoveButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewMoveButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NewMoveButton(String attributeName, String expectedValue){
if(NewMoveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewMoveButton(){
try{
NewMoveButton.isDisplayed();
return NewMoveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
