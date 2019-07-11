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

public class INV_PDRSearchReceivePg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_PDRSearchReceivePg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_PDRSearchReceivePg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_PDRSearchReceivePg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProdAltIDTextBox")
private WebElement ProdAltIDTextBox;

@SearchWith (inPage = INV_PDRSearchReceivePg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OverrideHPSecurityCheckBox")
private WebElement OverrideHPSecurityCheckBox;

@SearchWith (inPage = INV_PDRSearchReceivePg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PDRNumberTextBox")
private WebElement PDRNumberTextBox;

@SearchWith (inPage = INV_PDRSearchReceivePg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPTextBox")
private WebElement HPTextBox;

@SearchWith (inPage = INV_PDRSearchReceivePg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddHPSearchLink")
private WebElement AddHPSearchLink;

@SearchWith (inPage = INV_PDRSearchReceivePg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = INV_PDRSearchReceivePg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchResultRow1Link")
private WebElement SearchResultRow1Link;

@SearchWith (inPage = INV_PDRSearchReceivePg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateNewPDRButton")
private WebElement CreateNewPDRButton;

@SearchWith (inPage = INV_PDRSearchReceivePg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PDRStatusDropDown")
private WebElement PDRStatusDropDown;

public void click_PageTitleLabel(Properties properties){
PageTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).click(PageTitleLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PageTitleLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PageTitleLabel(WebDriver driver, Properties properties){
if (getElement_PageTitleLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRSearchReceivePg.PAGE, "PageTitleLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PageTitleLabel(driver, properties)==null) return null;
}
PageTitleLabel.isDisplayed();
return PageTitleLabel;
}

public WebElement verifyEnabled_PageTitleLabel(Properties properties) throws Exception {
try{
PageTitleLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PageTitleLabel.isEnabled()) {
throw new Exception("PageTitleLabel is not Enabled");
}
return PageTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PageTitleLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRSearchReceivePg.PAGE, "PageTitleLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PageTitleLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).perform();
PageTitleLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ProdAltIDTextBox(String expectedValue, long millis) throws Exception {
ProdAltIDTextBox.clear();
if(expectedValue.trim().length()>0){
ProdAltIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProdAltIDTextBox(Properties properties){
ProdAltIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProdAltIDTextBox(Properties properties){
ProdAltIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ProdAltIDTextBox(WebDriver driver, Properties properties){
if (getElement_ProdAltIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRSearchReceivePg.PAGE, "ProdAltIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProdAltIDTextBox(driver, properties)==null) return null;
}
ProdAltIDTextBox.isDisplayed();
return ProdAltIDTextBox;
}

public WebElement verifyEnabled_ProdAltIDTextBox(Properties properties) throws Exception {
try{
ProdAltIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProdAltIDTextBox.isEnabled()) {
throw new Exception("ProdAltIDTextBox is not Enabled");
}
return ProdAltIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProdAltIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRSearchReceivePg.PAGE, "ProdAltIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProdAltIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProdAltIDTextBox).perform();
ProdAltIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_OverrideHPSecurityCheckBox(String attributeName, String expectedValue){
if(OverrideHPSecurityCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OverrideHPSecurityCheckBox(WebDriver driver, Properties properties){
if (getElement_OverrideHPSecurityCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRSearchReceivePg.PAGE, "OverrideHPSecurityCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OverrideHPSecurityCheckBox(driver, properties)==null) return null;
}
OverrideHPSecurityCheckBox.isDisplayed();
return OverrideHPSecurityCheckBox;
}

public WebElement verifyEnabled_OverrideHPSecurityCheckBox(Properties properties) throws Exception {
try{
OverrideHPSecurityCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OverrideHPSecurityCheckBox.isEnabled()) {
throw new Exception("OverrideHPSecurityCheckBox is not Enabled");
}
return OverrideHPSecurityCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OverrideHPSecurityCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRSearchReceivePg.PAGE, "OverrideHPSecurityCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_OverrideHPSecurityCheckBox(Properties properties){
if(!OverrideHPSecurityCheckBox.isSelected()){
OverrideHPSecurityCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_OverrideHPSecurityCheckBox(Properties properties){
if(OverrideHPSecurityCheckBox.isSelected()){
OverrideHPSecurityCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_OverrideHPSecurityCheckBox(){
return OverrideHPSecurityCheckBox.isSelected();
}

public void fill_PDRNumberTextBox(String expectedValue, long millis) throws Exception {
PDRNumberTextBox.clear();
if(expectedValue.trim().length()>0){
PDRNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PDRNumberTextBox(Properties properties){
PDRNumberTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PDRNumberTextBox(Properties properties){
PDRNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PDRNumberTextBox(){
return PDRNumberTextBox.getAttribute("value");
}

public void assertText_PDRNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PDRNumberTextBox.getText());
}

public boolean verifyText_PDRNumberTextBox(String expectedValue){
if(PDRNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PDRNumberTextBox(String attributeName, String expectedValue){
if(PDRNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PDRNumberTextBox(WebDriver driver, Properties properties){
if (getElement_PDRNumberTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRSearchReceivePg.PAGE, "PDRNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PDRNumberTextBox(driver, properties)==null) return null;
}
PDRNumberTextBox.isDisplayed();
return PDRNumberTextBox;
}

public WebElement verifyEnabled_PDRNumberTextBox(Properties properties) throws Exception {
try{
PDRNumberTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PDRNumberTextBox.isEnabled()) {
throw new Exception("PDRNumberTextBox is not Enabled");
}
return PDRNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PDRNumberTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRSearchReceivePg.PAGE, "PDRNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PDRNumberTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PDRNumberTextBox).perform();
PDRNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_HPTextBox(String expectedValue, long millis) throws Exception {
HPTextBox.clear();
if(expectedValue.trim().length()>0){
HPTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HPTextBox(Properties properties){
HPTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPTextBox(Properties properties){
HPTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_HPTextBox(WebDriver driver, Properties properties){
if (getElement_HPTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRSearchReceivePg.PAGE, "HPTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPTextBox(driver, properties)==null) return null;
}
HPTextBox.isDisplayed();
return HPTextBox;
}

public WebElement verifyEnabled_HPTextBox(Properties properties) throws Exception {
try{
HPTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPTextBox.isEnabled()) {
throw new Exception("HPTextBox is not Enabled");
}
return HPTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRSearchReceivePg.PAGE, "HPTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HPTextBox).perform();
HPTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddHPSearchLink(Properties properties){
AddHPSearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddHPSearchLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddHPSearchLink).click(AddHPSearchLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddHPSearchLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddHPSearchLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddHPSearchLink(){
return AddHPSearchLink.getText();
}

public void assertText_AddHPSearchLink(String expectedValue){
Assert.assertEquals(expectedValue, AddHPSearchLink.getText());
}

public boolean verifyText_AddHPSearchLink(String expectedValue){
if(AddHPSearchLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddHPSearchLink(String attributeName, String expectedValue){
if(AddHPSearchLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddHPSearchLink(WebDriver driver, Properties properties){
if (getElement_AddHPSearchLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRSearchReceivePg.PAGE, "AddHPSearchLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddHPSearchLink(driver, properties)==null) return null;
}
AddHPSearchLink.isDisplayed();
return AddHPSearchLink;
}

public WebElement verifyEnabled_AddHPSearchLink(Properties properties) throws Exception {
try{
AddHPSearchLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddHPSearchLink.isEnabled()) {
throw new Exception("AddHPSearchLink is not Enabled");
}
return AddHPSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddHPSearchLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRSearchReceivePg.PAGE, "AddHPSearchLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddHPSearchLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddHPSearchLink).perform();
AddHPSearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton(Properties properties){
SearchButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchButton).click(SearchButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchButton(String attributeName, String expectedValue){
if(SearchButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchButton(WebDriver driver, Properties properties){
if (getElement_SearchButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRSearchReceivePg.PAGE, "SearchButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchButton(driver, properties)==null) return null;
}
SearchButton.isDisplayed();
return SearchButton;
}

public WebElement verifyEnabled_SearchButton(Properties properties) throws Exception {
try{
SearchButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchButton.isEnabled()) {
throw new Exception("SearchButton is not Enabled");
}
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRSearchReceivePg.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SearchResultRow1Link(Properties properties){
SearchResultRow1Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchResultRow1Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchResultRow1Link).click(SearchResultRow1Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchResultRow1Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchResultRow1Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_SearchResultRow1Link(WebDriver driver, Properties properties){
if (getElement_SearchResultRow1Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRSearchReceivePg.PAGE, "SearchResultRow1Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchResultRow1Link(driver, properties)==null) return null;
}
SearchResultRow1Link.isDisplayed();
return SearchResultRow1Link;
}

public WebElement verifyEnabled_SearchResultRow1Link(Properties properties) throws Exception {
try{
SearchResultRow1Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchResultRow1Link.isEnabled()) {
throw new Exception("SearchResultRow1Link is not Enabled");
}
return SearchResultRow1Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchResultRow1Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRSearchReceivePg.PAGE, "SearchResultRow1Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SearchResultRow1Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchResultRow1Link).perform();
SearchResultRow1Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewPDRButton(Properties properties){
CreateNewPDRButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewPDRButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreateNewPDRButton).click(CreateNewPDRButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewPDRButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateNewPDRButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateNewPDRButton(String attributeName, String expectedValue){
if(CreateNewPDRButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateNewPDRButton(WebDriver driver, Properties properties){
if (getElement_CreateNewPDRButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRSearchReceivePg.PAGE, "CreateNewPDRButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CreateNewPDRButton(driver, properties)==null) return null;
}
CreateNewPDRButton.isDisplayed();
return CreateNewPDRButton;
}

public WebElement verifyEnabled_CreateNewPDRButton(Properties properties) throws Exception {
try{
CreateNewPDRButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CreateNewPDRButton.isEnabled()) {
throw new Exception("CreateNewPDRButton is not Enabled");
}
return CreateNewPDRButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateNewPDRButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRSearchReceivePg.PAGE, "CreateNewPDRButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_PDRStatusDropDown(String attributeName, String expectedValue){
if(PDRStatusDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PDRStatusDropDown(WebDriver driver, Properties properties){
if (getElement_PDRStatusDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_PDRSearchReceivePg.PAGE, "PDRStatusDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PDRStatusDropDown(driver, properties)==null) return null;
}
PDRStatusDropDown.isDisplayed();
return PDRStatusDropDown;
}

public WebElement verifyEnabled_PDRStatusDropDown(Properties properties) throws Exception {
try{
PDRStatusDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PDRStatusDropDown.isEnabled()) {
throw new Exception("PDRStatusDropDown is not Enabled");
}
return PDRStatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PDRStatusDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_PDRSearchReceivePg.PAGE, "PDRStatusDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PDRStatusDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (PDRStatusDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_PDRStatusDropDown(String inputdata, Properties properties){
new Select (PDRStatusDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_PDRStatusDropDown(){
return new Select (PDRStatusDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_PDRStatusDropDown(){
return new Select (PDRStatusDropDown).getFirstSelectedOption().getAttribute("value");
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_PDRSearchReceivePg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRSearchReceivePg [ProdAltIDTextBox]";
if (verifyPresent_ProdAltIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRSearchReceivePg [OverrideHPSecurityCheckBox]";
if (verifyPresent_OverrideHPSecurityCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRSearchReceivePg [PDRNumberTextBox]";
if (verifyPresent_PDRNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRSearchReceivePg [HPTextBox]";
if (verifyPresent_HPTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRSearchReceivePg [AddHPSearchLink]";
if (verifyPresent_AddHPSearchLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRSearchReceivePg [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRSearchReceivePg [CreateNewPDRButton]";
if (verifyPresent_CreateNewPDRButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_PDRSearchReceivePg [PDRStatusDropDown]";
if (verifyPresent_PDRStatusDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
