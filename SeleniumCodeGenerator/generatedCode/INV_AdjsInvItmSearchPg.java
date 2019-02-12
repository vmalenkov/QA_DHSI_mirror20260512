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

public class INV_AdjsInvItmSearchPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_AdjsInvItmSearchPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_AdjsInvItmSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_AdjsInvItmSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReconciliationTypeDropDown")
private WebElement ReconciliationTypeDropDown;

@SearchWith (inPage = INV_AdjsInvItmSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPTextBox")
private WebElement HPTextBox;

@SearchWith (inPage = INV_AdjsInvItmSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPSearchLink")
private WebElement HPSearchLink;

@SearchWith (inPage = INV_AdjsInvItmSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProdAltIDTextBox")
private WebElement ProdAltIDTextBox;

@SearchWith (inPage = INV_AdjsInvItmSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CICodeTextBox")
private WebElement CICodeTextBox;

@SearchWith (inPage = INV_AdjsInvItmSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CICodeSearchLink")
private WebElement CICodeSearchLink;

@SearchWith (inPage = INV_AdjsInvItmSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OverrideHPSecurityCheckBox")
private WebElement OverrideHPSecurityCheckBox;

@SearchWith (inPage = INV_AdjsInvItmSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = INV_AdjsInvItmSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClearButton")
private WebElement ClearButton;

@SearchWith (inPage = INV_AdjsInvItmSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewAjustButton")
private WebElement NewAjustButton;

@SearchWith (inPage = INV_AdjsInvItmSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ErrorMsgsButton")
private WebElement ErrorMsgsButton;

@SearchWith (inPage = INV_AdjsInvItmSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchResultsTableWebElement")
private WebElement SearchResultsTableWebElement;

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
ObjectRepository.updateRepository(INV_AdjsInvItmSearchPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_AdjsInvItmSearchPg.PAGE, "PageTitleLabel");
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

public boolean verifyAttribute_ReconciliationTypeDropDown(String attributeName, String expectedValue){
if(ReconciliationTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReconciliationTypeDropDown(WebDriver driver, Properties properties){
if (getElement_ReconciliationTypeDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_AdjsInvItmSearchPg.PAGE, "ReconciliationTypeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReconciliationTypeDropDown(driver, properties)==null) return null;
}
ReconciliationTypeDropDown.isDisplayed();
return ReconciliationTypeDropDown;
}

public WebElement verifyEnabled_ReconciliationTypeDropDown(Properties properties) throws Exception {
try{
ReconciliationTypeDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReconciliationTypeDropDown.isEnabled()) {
throw new Exception("ReconciliationTypeDropDown is not Enabled");
}
return ReconciliationTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReconciliationTypeDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_AdjsInvItmSearchPg.PAGE, "ReconciliationTypeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReconciliationTypeDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ReconciliationTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ReconciliationTypeDropDown(String inputdata, Properties properties){
new Select (ReconciliationTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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
ObjectRepository.updateRepository(INV_AdjsInvItmSearchPg.PAGE, "HPTextBox");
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
return waitForObject(driver, properties, INV_AdjsInvItmSearchPg.PAGE, "HPTextBox");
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

public void click_HPSearchLink(Properties properties){
HPSearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPSearchLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HPSearchLink).click(HPSearchLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HPSearchLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HPSearchLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_HPSearchLink(WebDriver driver, Properties properties){
if (getElement_HPSearchLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_AdjsInvItmSearchPg.PAGE, "HPSearchLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPSearchLink(driver, properties)==null) return null;
}
HPSearchLink.isDisplayed();
return HPSearchLink;
}

public WebElement verifyEnabled_HPSearchLink(Properties properties) throws Exception {
try{
HPSearchLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPSearchLink.isEnabled()) {
throw new Exception("HPSearchLink is not Enabled");
}
return HPSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPSearchLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_AdjsInvItmSearchPg.PAGE, "HPSearchLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPSearchLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HPSearchLink).perform();
HPSearchLink.click();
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
ObjectRepository.updateRepository(INV_AdjsInvItmSearchPg.PAGE, "ProdAltIDTextBox");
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
return waitForObject(driver, properties, INV_AdjsInvItmSearchPg.PAGE, "ProdAltIDTextBox");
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

public void fill_CICodeTextBox(String expectedValue, long millis) throws Exception {
CICodeTextBox.clear();
if(expectedValue.trim().length()>0){
CICodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CICodeTextBox(Properties properties){
CICodeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CICodeTextBox(Properties properties){
CICodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_CICodeTextBox(WebDriver driver, Properties properties){
if (getElement_CICodeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_AdjsInvItmSearchPg.PAGE, "CICodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CICodeTextBox(driver, properties)==null) return null;
}
CICodeTextBox.isDisplayed();
return CICodeTextBox;
}

public WebElement verifyEnabled_CICodeTextBox(Properties properties) throws Exception {
try{
CICodeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CICodeTextBox.isEnabled()) {
throw new Exception("CICodeTextBox is not Enabled");
}
return CICodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CICodeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_AdjsInvItmSearchPg.PAGE, "CICodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CICodeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeTextBox).perform();
CICodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CICodeSearchLink(Properties properties){
CICodeSearchLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CICodeSearchLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeSearchLink).click(CICodeSearchLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CICodeSearchLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CICodeSearchLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_CICodeSearchLink(WebDriver driver, Properties properties){
if (getElement_CICodeSearchLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_AdjsInvItmSearchPg.PAGE, "CICodeSearchLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CICodeSearchLink(driver, properties)==null) return null;
}
CICodeSearchLink.isDisplayed();
return CICodeSearchLink;
}

public WebElement verifyEnabled_CICodeSearchLink(Properties properties) throws Exception {
try{
CICodeSearchLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CICodeSearchLink.isEnabled()) {
throw new Exception("CICodeSearchLink is not Enabled");
}
return CICodeSearchLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CICodeSearchLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_AdjsInvItmSearchPg.PAGE, "CICodeSearchLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CICodeSearchLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeSearchLink).perform();
CICodeSearchLink.click();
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
ObjectRepository.updateRepository(INV_AdjsInvItmSearchPg.PAGE, "OverrideHPSecurityCheckBox");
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
return waitForObject(driver, properties, INV_AdjsInvItmSearchPg.PAGE, "OverrideHPSecurityCheckBox");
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
ObjectRepository.updateRepository(INV_AdjsInvItmSearchPg.PAGE, "SearchButton");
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
return waitForObject(driver, properties, INV_AdjsInvItmSearchPg.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ClearButton(Properties properties){
ClearButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClearButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClearButton).click(ClearButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClearButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClearButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ClearButton(String attributeName, String expectedValue){
if(ClearButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClearButton(WebDriver driver, Properties properties){
if (getElement_ClearButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_AdjsInvItmSearchPg.PAGE, "ClearButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClearButton(driver, properties)==null) return null;
}
ClearButton.isDisplayed();
return ClearButton;
}

public WebElement verifyEnabled_ClearButton(Properties properties) throws Exception {
try{
ClearButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClearButton.isEnabled()) {
throw new Exception("ClearButton is not Enabled");
}
return ClearButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClearButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_AdjsInvItmSearchPg.PAGE, "ClearButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NewAjustButton(Properties properties){
NewAjustButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewAjustButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewAjustButton).click(NewAjustButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewAjustButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewAjustButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NewAjustButton(String attributeName, String expectedValue){
if(NewAjustButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewAjustButton(WebDriver driver, Properties properties){
if (getElement_NewAjustButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_AdjsInvItmSearchPg.PAGE, "NewAjustButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewAjustButton(driver, properties)==null) return null;
}
NewAjustButton.isDisplayed();
return NewAjustButton;
}

public WebElement verifyEnabled_NewAjustButton(Properties properties) throws Exception {
try{
NewAjustButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewAjustButton.isEnabled()) {
throw new Exception("NewAjustButton is not Enabled");
}
return NewAjustButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewAjustButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_AdjsInvItmSearchPg.PAGE, "NewAjustButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ErrorMsgsButton(Properties properties){
ErrorMsgsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ErrorMsgsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ErrorMsgsButton).click(ErrorMsgsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ErrorMsgsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ErrorMsgsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ErrorMsgsButton(String attributeName, String expectedValue){
if(ErrorMsgsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ErrorMsgsButton(WebDriver driver, Properties properties){
if (getElement_ErrorMsgsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_AdjsInvItmSearchPg.PAGE, "ErrorMsgsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ErrorMsgsButton(driver, properties)==null) return null;
}
ErrorMsgsButton.isDisplayed();
return ErrorMsgsButton;
}

public WebElement verifyEnabled_ErrorMsgsButton(Properties properties) throws Exception {
try{
ErrorMsgsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ErrorMsgsButton.isEnabled()) {
throw new Exception("ErrorMsgsButton is not Enabled");
}
return ErrorMsgsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ErrorMsgsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_AdjsInvItmSearchPg.PAGE, "ErrorMsgsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SearchResultsTableWebElement(Properties properties){
SearchResultsTableWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_SearchResultsTableWebElement(WebDriver driver, Properties properties){
if (getElement_SearchResultsTableWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_AdjsInvItmSearchPg.PAGE, "SearchResultsTableWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchResultsTableWebElement(driver, properties)==null) return null;
}
SearchResultsTableWebElement.isDisplayed();
return SearchResultsTableWebElement;
}

public WebElement verifyEnabled_SearchResultsTableWebElement(Properties properties) throws Exception {
try{
SearchResultsTableWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchResultsTableWebElement.isEnabled()) {
throw new Exception("SearchResultsTableWebElement is not Enabled");
}
return SearchResultsTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchResultsTableWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_AdjsInvItmSearchPg.PAGE, "SearchResultsTableWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_AdjsInvItmSearchPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AdjsInvItmSearchPg [ReconciliationTypeDropDown]";
if (verifyPresent_ReconciliationTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AdjsInvItmSearchPg [HPTextBox]";
if (verifyPresent_HPTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AdjsInvItmSearchPg [HPSearchLink]";
if (verifyPresent_HPSearchLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AdjsInvItmSearchPg [ProdAltIDTextBox]";
if (verifyPresent_ProdAltIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AdjsInvItmSearchPg [CICodeTextBox]";
if (verifyPresent_CICodeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AdjsInvItmSearchPg [CICodeSearchLink]";
if (verifyPresent_CICodeSearchLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AdjsInvItmSearchPg [OverrideHPSecurityCheckBox]";
if (verifyPresent_OverrideHPSecurityCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AdjsInvItmSearchPg [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AdjsInvItmSearchPg [ClearButton]";
if (verifyPresent_ClearButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AdjsInvItmSearchPg [NewAjustButton]";
if (verifyPresent_NewAjustButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AdjsInvItmSearchPg [ErrorMsgsButton]";
if (verifyPresent_ErrorMsgsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_AdjsInvItmSearchPg [SearchResultsTableWebElement]";
if (verifyPresent_SearchResultsTableWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
