package pageObjects.Panorama;
import java.util.List;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.By;
import selenium_custom.support.pagefactory.FileBasedElementLocatorFactory;
import selenium_custom.support.pagefactory.SearchWith;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.PageFactory;
import utility.Properties;
import utility.ObjectRepository;

public class INV_MoveInventoryPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_MoveInventoryPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_MoveInventoryPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_MoveInventoryPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPLDisabledTextBox")
private WebElement HPLDisabledTextBox;

@SearchWith (inPage = INV_MoveInventoryPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPLTextBox")
private WebElement HPLTextBox;

@SearchWith (inPage = INV_MoveInventoryPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPLPopUpLink")
private WebElement HPLPopUpLink;

@SearchWith (inPage = INV_MoveInventoryPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPCodeTextBox")
private WebElement HPCodeTextBox;

@SearchWith (inPage = INV_MoveInventoryPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPSearchLink")
private WebElement HPSearchLink;

@SearchWith (inPage = INV_MoveInventoryPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OverrideHPSecurityCheckBox")
private WebElement OverrideHPSecurityCheckBox;

@SearchWith (inPage = INV_MoveInventoryPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = INV_MoveInventoryPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchResultRow1Link")
private WebElement SearchResultRow1Link;

@SearchWith (inPage = INV_MoveInventoryPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewMoveButton")
private WebElement NewMoveButton;

@SearchWith (inPage = INV_MoveInventoryPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchCIButton")
private WebElement SearchCIButton;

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
if (getElement_PageTitleLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PageTitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PageTitleLabel()==null) return null;
}
PageTitleLabel.isDisplayed();
return PageTitleLabel;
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
return waitForObject(this.PAGE, "PageTitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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
if (getElement_HPLDisabledTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HPLDisabledTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HPLDisabledTextBox()==null) return null;
}
HPLDisabledTextBox.isDisplayed();
return HPLDisabledTextBox;
}

public WebElement verifyEnabled_HPLDisabledTextBox() throws Exception {
try{
HPLDisabledTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HPLDisabledTextBox.isEnabled()) {
throw new Exception("HPLDisabledTextBox is not Enabled");
}
return HPLDisabledTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPLDisabledTextBox(){
try{
return waitForObject(this.PAGE, "HPLDisabledTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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
if (getElement_HPLTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HPLTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HPLTextBox()==null) return null;
}
HPLTextBox.isDisplayed();
return HPLTextBox;
}

public WebElement verifyEnabled_HPLTextBox() throws Exception {
try{
HPLTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HPLTextBox.isEnabled()) {
throw new Exception("HPLTextBox is not Enabled");
}
return HPLTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPLTextBox(){
try{
return waitForObject(this.PAGE, "HPLTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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
if (getElement_HPLPopUpLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HPLPopUpLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HPLPopUpLink()==null) return null;
}
HPLPopUpLink.isDisplayed();
return HPLPopUpLink;
}

public WebElement verifyEnabled_HPLPopUpLink() throws Exception {
try{
HPLPopUpLink.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HPLPopUpLink.isEnabled()) {
throw new Exception("HPLPopUpLink is not Enabled");
}
return HPLPopUpLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPLPopUpLink(){
try{
return waitForObject(this.PAGE, "HPLPopUpLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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
if (getElement_HPCodeTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HPCodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HPCodeTextBox()==null) return null;
}
HPCodeTextBox.isDisplayed();
return HPCodeTextBox;
}

public WebElement verifyEnabled_HPCodeTextBox() throws Exception {
try{
HPCodeTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HPCodeTextBox.isEnabled()) {
throw new Exception("HPCodeTextBox is not Enabled");
}
return HPCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPCodeTextBox(){
try{
return waitForObject(this.PAGE, "HPCodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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
if (getElement_HPSearchLink() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HPSearchLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HPSearchLink()==null) return null;
}
HPSearchLink.isDisplayed();
return HPSearchLink;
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
return waitForObject(this.PAGE, "HPSearchLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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
if (getElement_OverrideHPSecurityCheckBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "OverrideHPSecurityCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_OverrideHPSecurityCheckBox()==null) return null;
}
OverrideHPSecurityCheckBox.isDisplayed();
return OverrideHPSecurityCheckBox;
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
return waitForObject(this.PAGE, "OverrideHPSecurityCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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
if (getElement_SearchButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SearchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SearchButton()==null) return null;
}
SearchButton.isDisplayed();
return SearchButton;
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
return waitForObject(this.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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
if (getElement_SearchResultRow1Link() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SearchResultRow1Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SearchResultRow1Link()==null) return null;
}
SearchResultRow1Link.isDisplayed();
return SearchResultRow1Link;
}

public WebElement verifyEnabled_SearchResultRow1Link() throws Exception {
try{
SearchResultRow1Link.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SearchResultRow1Link.isEnabled()) {
throw new Exception("SearchResultRow1Link is not Enabled");
}
return SearchResultRow1Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchResultRow1Link(){
try{
return waitForObject(this.PAGE, "SearchResultRow1Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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
if (getElement_NewMoveButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "NewMoveButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_NewMoveButton()==null) return null;
}
NewMoveButton.isDisplayed();
return NewMoveButton;
}

public WebElement verifyEnabled_NewMoveButton() throws Exception {
try{
NewMoveButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!NewMoveButton.isEnabled()) {
throw new Exception("NewMoveButton is not Enabled");
}
return NewMoveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewMoveButton(){
try{
return waitForObject(this.PAGE, "NewMoveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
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
if (getElement_SearchCIButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SearchCIButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SearchCIButton()==null) return null;
}
SearchCIButton.isDisplayed();
return SearchCIButton;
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
return waitForObject(this.PAGE, "SearchCIButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "INV_MoveInventoryPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MoveInventoryPg [HPLDisabledTextBox]";
if (verifyPresent_HPLDisabledTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MoveInventoryPg [HPCodeTextBox]";
if (verifyPresent_HPCodeTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MoveInventoryPg [HPSearchLink]";
if (verifyPresent_HPSearchLink() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MoveInventoryPg [OverrideHPSecurityCheckBox]";
if (verifyPresent_OverrideHPSecurityCheckBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MoveInventoryPg [SearchButton]";
if (verifyPresent_SearchButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_MoveInventoryPg [NewMoveButton]";
if (verifyPresent_NewMoveButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
