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
public class INV_HPInventorySearchP extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form:ViewInventorySearchCriteriaSectionViewInventorySearchCriteriaSection:ajaxCollapsableSection']/table[1]/tbody/tr/th[contains(.,'Search Holding Point Inventory')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form:ViewInventorySearchCriteriaSectionViewInventorySearchCriteriaSection:productAlternateID_cbox']")
private WebElement ProdAltIDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:ViewInventorySearchCriteriaSectionViewInventorySearchCriteriaSection:searchCatalogueCommandLink']")
private WebElement SearchCIButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:ViewInventorySearchCriteriaSectionViewInventorySearchCriteriaSection:HoldingPoint']")
private WebElement HPTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:ViewInventorySearchCriteriaSectionViewInventorySearchCriteriaSection:idsnew2603']")
private WebElement HPSearchLink;

@FindBy(how=How.XPATH, using=".//*[@id='form:ViewInventorySearchCriteriaSectionViewInventorySearchCriteriaSection:overrideHPSecurityCheckbox']")
private WebElement OverrideHPSecurityCheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:searchBtnId']")
private WebElement SearchButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:ViewInventorySearchResultsSectionViewInventorySearchResultsSection:resultsTable:0:selection:0']")
private WebElement SearchResultRow1Link;

@FindBy(how=How.XPATH, using=".//*[@id='form:ViewInventorySearchResultsSectionViewInventorySearchResultsSection:ViewProductInventory_holdingPointLocationDetails_btn_id']")
private WebElement ShowHPLDetailsButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:ViewInventorySearchResultsSectionViewInventorySearchResultsSection:ViewProductInventory_productDetails_btn_id']")
private WebElement ShowProductDetailsButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:ViewInventorySearchResultsSectionViewInventorySearchResultsSection:ViewProductInventory_quantityInDoses_btn_id']")
private WebElement ShowQTYInDosesButton;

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

public void click_SearchCIButton(){
SearchCIButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchCIButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SearchCIButton).click(SearchCIButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchCIButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchCIButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchCIButton(String attributeName, String expectedValue){
if(SearchCIButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchCIButton(){
try{
SearchCIButton.isDisplayed();
return SearchCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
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

public void click_ShowHPLDetailsButton(){
ShowHPLDetailsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowHPLDetailsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShowHPLDetailsButton).click(ShowHPLDetailsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowHPLDetailsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShowHPLDetailsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShowHPLDetailsButton(String attributeName, String expectedValue){
if(ShowHPLDetailsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShowHPLDetailsButton(){
try{
ShowHPLDetailsButton.isDisplayed();
return ShowHPLDetailsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ShowProductDetailsButton(){
ShowProductDetailsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowProductDetailsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShowProductDetailsButton).click(ShowProductDetailsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowProductDetailsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShowProductDetailsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShowProductDetailsButton(String attributeName, String expectedValue){
if(ShowProductDetailsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShowProductDetailsButton(){
try{
ShowProductDetailsButton.isDisplayed();
return ShowProductDetailsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ShowQTYInDosesButton(){
ShowQTYInDosesButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowQTYInDosesButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ShowQTYInDosesButton).click(ShowQTYInDosesButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ShowQTYInDosesButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShowQTYInDosesButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShowQTYInDosesButton(String attributeName, String expectedValue){
if(ShowQTYInDosesButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShowQTYInDosesButton(){
try{
ShowQTYInDosesButton.isDisplayed();
return ShowQTYInDosesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
