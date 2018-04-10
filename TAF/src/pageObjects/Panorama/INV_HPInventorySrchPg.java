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
public class INV_HPInventorySrchPg extends  pageObjects.BasePage {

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
private WebElement SearchResultRow1RadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:ViewInventorySearchResultsSectionViewInventorySearchResultsSection:ViewProductInventory_holdingPointLocationDetails_btn_id']")
private WebElement ShowHPLDetailsButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:ViewInventorySearchResultsSectionViewInventorySearchResultsSection:ViewProductInventory_productDetails_btn_id']")
private WebElement ShowProductDetailsButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:ViewInventorySearchResultsSectionViewInventorySearchResultsSection:ViewProductInventory_quantityInDoses_btn_id']")
private WebElement ShowQTYInDosesButton;

@FindBy(how=How.XPATH, using=".//*[@id='form:ViewInventorySearchCriteriaSectionViewInventorySearchCriteriaSection:VPI_expiryFromDate_year']")
private WebElement ExpiryFromYTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:ViewInventorySearchCriteriaSectionViewInventorySearchCriteriaSection:VPI_expiryFromDate_month']")
private WebElement ExpiryFromMTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form:ViewInventorySearchCriteriaSectionViewInventorySearchCriteriaSection:VPI_expiryFromDate']")
private WebElement ExpiryFromDTextBox;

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
Thread.sleep(Properties.waitLong);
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

public WebElement verifyPresent_ProdAltIDTextBox() throws Exception {
try{
ProdAltIDTextBox.isDisplayed();
return ProdAltIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ProdAltIDTextBox() throws Exception {
try{
ProdAltIDTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ProdAltIDTextBox.isEnabled()) {
throw new Exception("ProdAltIDTextBox is not Enabled");
}
return ProdAltIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProdAltIDTextBox(){
try{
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

public WebElement verifyPresent_SearchCIButton() throws Exception {
try{
SearchCIButton.isDisplayed();
return SearchCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_SearchCIButton() throws Exception {
try{
SearchCIButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SearchCIButton.isEnabled()) {
throw new Exception("SearchCIButton is not Enabled");
}
return SearchCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchCIButton(){
try{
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

public WebElement verifyPresent_HPTextBox() throws Exception {
try{
HPTextBox.isDisplayed();
return HPTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_HPTextBox() throws Exception {
try{
HPTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HPTextBox.isEnabled()) {
throw new Exception("HPTextBox is not Enabled");
}
return HPTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPTextBox(){
try{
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

public WebElement verifyPresent_HPSearchLink() throws Exception {
try{
HPSearchLink.isDisplayed();
return HPSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_HPSearchLink() throws Exception {
try{
HPSearchLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HPSearchLink.isEnabled()) {
throw new Exception("HPSearchLink is not Enabled");
}
return HPSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPSearchLink(){
try{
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
Thread.sleep(Properties.waitLong);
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
Thread.sleep(Properties.waitLong);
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

public boolean verifyAttribute_SearchResultRow1RadioButton(String attributeName, String expectedValue){
if(SearchResultRow1RadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchResultRow1RadioButton() throws Exception {
try{
SearchResultRow1RadioButton.isDisplayed();
return SearchResultRow1RadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_SearchResultRow1RadioButton() throws Exception {
try{
SearchResultRow1RadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SearchResultRow1RadioButton.isEnabled()) {
throw new Exception("SearchResultRow1RadioButton is not Enabled");
}
return SearchResultRow1RadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchResultRow1RadioButton(){
try{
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

public WebElement verifyPresent_ShowHPLDetailsButton() throws Exception {
try{
ShowHPLDetailsButton.isDisplayed();
return ShowHPLDetailsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ShowHPLDetailsButton() throws Exception {
try{
ShowHPLDetailsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ShowHPLDetailsButton.isEnabled()) {
throw new Exception("ShowHPLDetailsButton is not Enabled");
}
return ShowHPLDetailsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShowHPLDetailsButton(){
try{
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

public WebElement verifyPresent_ShowProductDetailsButton() throws Exception {
try{
ShowProductDetailsButton.isDisplayed();
return ShowProductDetailsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ShowProductDetailsButton() throws Exception {
try{
ShowProductDetailsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ShowProductDetailsButton.isEnabled()) {
throw new Exception("ShowProductDetailsButton is not Enabled");
}
return ShowProductDetailsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShowProductDetailsButton(){
try{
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

public WebElement verifyPresent_ShowQTYInDosesButton() throws Exception {
try{
ShowQTYInDosesButton.isDisplayed();
return ShowQTYInDosesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ShowQTYInDosesButton() throws Exception {
try{
ShowQTYInDosesButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ShowQTYInDosesButton.isEnabled()) {
throw new Exception("ShowQTYInDosesButton is not Enabled");
}
return ShowQTYInDosesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShowQTYInDosesButton(){
try{
return ShowQTYInDosesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_ExpiryFromYTextBox(String expectedValue, long millis) throws Exception {
ExpiryFromYTextBox.clear();
if(expectedValue.trim().length()>0){
ExpiryFromYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ExpiryFromYTextBox(){
ExpiryFromYTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ExpiryFromYTextBox(){
ExpiryFromYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ExpiryFromYTextBox(){
return ExpiryFromYTextBox.getAttribute("value");
}

public void assertText_ExpiryFromYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ExpiryFromYTextBox.getText());
}

public boolean verifyText_ExpiryFromYTextBox(String expectedValue){
if(ExpiryFromYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ExpiryFromYTextBox(String attributeName, String expectedValue){
if(ExpiryFromYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExpiryFromYTextBox() throws Exception {
try{
ExpiryFromYTextBox.isDisplayed();
return ExpiryFromYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ExpiryFromYTextBox() throws Exception {
try{
ExpiryFromYTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ExpiryFromYTextBox.isEnabled()) {
throw new Exception("ExpiryFromYTextBox is not Enabled");
}
return ExpiryFromYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ExpiryFromYTextBox(){
try{
return ExpiryFromYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ExpiryFromYTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ExpiryFromYTextBox).perform();
ExpiryFromYTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ExpiryFromMTextBox(String expectedValue, long millis) throws Exception {
ExpiryFromMTextBox.clear();
if(expectedValue.trim().length()>0){
ExpiryFromMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ExpiryFromMTextBox(){
ExpiryFromMTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ExpiryFromMTextBox(){
ExpiryFromMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ExpiryFromMTextBox(){
return ExpiryFromMTextBox.getAttribute("value");
}

public void assertText_ExpiryFromMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ExpiryFromMTextBox.getText());
}

public boolean verifyText_ExpiryFromMTextBox(String expectedValue){
if(ExpiryFromMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ExpiryFromMTextBox(String attributeName, String expectedValue){
if(ExpiryFromMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExpiryFromMTextBox() throws Exception {
try{
ExpiryFromMTextBox.isDisplayed();
return ExpiryFromMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ExpiryFromMTextBox() throws Exception {
try{
ExpiryFromMTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ExpiryFromMTextBox.isEnabled()) {
throw new Exception("ExpiryFromMTextBox is not Enabled");
}
return ExpiryFromMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ExpiryFromMTextBox(){
try{
return ExpiryFromMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ExpiryFromMTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ExpiryFromMTextBox).perform();
ExpiryFromMTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ExpiryFromDTextBox(String expectedValue, long millis) throws Exception {
ExpiryFromDTextBox.clear();
if(expectedValue.trim().length()>0){
ExpiryFromDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ExpiryFromDTextBox(){
ExpiryFromDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ExpiryFromDTextBox(){
ExpiryFromDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ExpiryFromDTextBox(){
return ExpiryFromDTextBox.getAttribute("value");
}

public void assertText_ExpiryFromDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ExpiryFromDTextBox.getText());
}

public boolean verifyText_ExpiryFromDTextBox(String expectedValue){
if(ExpiryFromDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ExpiryFromDTextBox(String attributeName, String expectedValue){
if(ExpiryFromDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExpiryFromDTextBox() throws Exception {
try{
ExpiryFromDTextBox.isDisplayed();
return ExpiryFromDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement verifyEnabled_ExpiryFromDTextBox() throws Exception {
try{
ExpiryFromDTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ExpiryFromDTextBox.isEnabled()) {
throw new Exception("ExpiryFromDTextBox is not Enabled");
}
return ExpiryFromDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ExpiryFromDTextBox(){
try{
return ExpiryFromDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ExpiryFromDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ExpiryFromDTextBox).perform();
ExpiryFromDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

}
