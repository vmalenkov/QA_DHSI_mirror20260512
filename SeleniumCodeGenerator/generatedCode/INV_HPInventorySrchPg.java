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

public class INV_HPInventorySrchPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_HPInventorySrchPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_HPInventorySrchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_HPInventorySrchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProdAltIDTextBox")
private WebElement ProdAltIDTextBox;

@SearchWith (inPage = INV_HPInventorySrchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchCIButton")
private WebElement SearchCIButton;

@SearchWith (inPage = INV_HPInventorySrchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPTextBox")
private WebElement HPTextBox;

@SearchWith (inPage = INV_HPInventorySrchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPSearchLink")
private WebElement HPSearchLink;

@SearchWith (inPage = INV_HPInventorySrchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OverrideHPSecurityCheckBox")
private WebElement OverrideHPSecurityCheckBox;

@SearchWith (inPage = INV_HPInventorySrchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = INV_HPInventorySrchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchResultRow1RadioButton")
private WebElement SearchResultRow1RadioButton;

@SearchWith (inPage = INV_HPInventorySrchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShowHPLDetailsButton")
private WebElement ShowHPLDetailsButton;

@SearchWith (inPage = INV_HPInventorySrchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShowProductDetailsButton")
private WebElement ShowProductDetailsButton;

@SearchWith (inPage = INV_HPInventorySrchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShowQTYInDosesButton")
private WebElement ShowQTYInDosesButton;

@SearchWith (inPage = INV_HPInventorySrchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ExpiryFromYTextBox")
private WebElement ExpiryFromYTextBox;

@SearchWith (inPage = INV_HPInventorySrchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ExpiryFromMTextBox")
private WebElement ExpiryFromMTextBox;

@SearchWith (inPage = INV_HPInventorySrchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ExpiryFromDTextBox")
private WebElement ExpiryFromDTextBox;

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
ObjectRepository.updateRepository(INV_HPInventorySrchPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_HPInventorySrchPg.PAGE, "PageTitleLabel");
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
ObjectRepository.updateRepository(INV_HPInventorySrchPg.PAGE, "ProdAltIDTextBox");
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
return waitForObject(driver, properties, INV_HPInventorySrchPg.PAGE, "ProdAltIDTextBox");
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

public void click_SearchCIButton(Properties properties){
SearchCIButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchCIButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SearchCIButton).click(SearchCIButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SearchCIButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SearchCIButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SearchCIButton(String attributeName, String expectedValue){
if(SearchCIButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchCIButton(WebDriver driver, Properties properties){
if (getElement_SearchCIButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPInventorySrchPg.PAGE, "SearchCIButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchCIButton(driver, properties)==null) return null;
}
SearchCIButton.isDisplayed();
return SearchCIButton;
}

public WebElement verifyEnabled_SearchCIButton(Properties properties) throws Exception {
try{
SearchCIButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchCIButton.isEnabled()) {
throw new Exception("SearchCIButton is not Enabled");
}
return SearchCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchCIButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPInventorySrchPg.PAGE, "SearchCIButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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
ObjectRepository.updateRepository(INV_HPInventorySrchPg.PAGE, "HPTextBox");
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
return waitForObject(driver, properties, INV_HPInventorySrchPg.PAGE, "HPTextBox");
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
ObjectRepository.updateRepository(INV_HPInventorySrchPg.PAGE, "HPSearchLink");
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
return waitForObject(driver, properties, INV_HPInventorySrchPg.PAGE, "HPSearchLink");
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
ObjectRepository.updateRepository(INV_HPInventorySrchPg.PAGE, "OverrideHPSecurityCheckBox");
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
return waitForObject(driver, properties, INV_HPInventorySrchPg.PAGE, "OverrideHPSecurityCheckBox");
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
ObjectRepository.updateRepository(INV_HPInventorySrchPg.PAGE, "SearchButton");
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
return waitForObject(driver, properties, INV_HPInventorySrchPg.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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

public WebElement verifyPresent_SearchResultRow1RadioButton(WebDriver driver, Properties properties){
if (getElement_SearchResultRow1RadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPInventorySrchPg.PAGE, "SearchResultRow1RadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchResultRow1RadioButton(driver, properties)==null) return null;
}
SearchResultRow1RadioButton.isDisplayed();
return SearchResultRow1RadioButton;
}

public WebElement verifyEnabled_SearchResultRow1RadioButton(Properties properties) throws Exception {
try{
SearchResultRow1RadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchResultRow1RadioButton.isEnabled()) {
throw new Exception("SearchResultRow1RadioButton is not Enabled");
}
return SearchResultRow1RadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchResultRow1RadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPInventorySrchPg.PAGE, "SearchResultRow1RadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SearchResultRow1RadioButton(Properties properties){
if(!SearchResultRow1RadioButton.isSelected()){
SearchResultRow1RadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SearchResultRow1RadioButton(){
return SearchResultRow1RadioButton.isSelected();
}

public void click_ShowHPLDetailsButton(Properties properties){
ShowHPLDetailsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowHPLDetailsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShowHPLDetailsButton).click(ShowHPLDetailsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowHPLDetailsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShowHPLDetailsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShowHPLDetailsButton(String attributeName, String expectedValue){
if(ShowHPLDetailsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShowHPLDetailsButton(WebDriver driver, Properties properties){
if (getElement_ShowHPLDetailsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPInventorySrchPg.PAGE, "ShowHPLDetailsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShowHPLDetailsButton(driver, properties)==null) return null;
}
ShowHPLDetailsButton.isDisplayed();
return ShowHPLDetailsButton;
}

public WebElement verifyEnabled_ShowHPLDetailsButton(Properties properties) throws Exception {
try{
ShowHPLDetailsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShowHPLDetailsButton.isEnabled()) {
throw new Exception("ShowHPLDetailsButton is not Enabled");
}
return ShowHPLDetailsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShowHPLDetailsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPInventorySrchPg.PAGE, "ShowHPLDetailsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ShowProductDetailsButton(Properties properties){
ShowProductDetailsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowProductDetailsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShowProductDetailsButton).click(ShowProductDetailsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowProductDetailsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShowProductDetailsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShowProductDetailsButton(String attributeName, String expectedValue){
if(ShowProductDetailsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShowProductDetailsButton(WebDriver driver, Properties properties){
if (getElement_ShowProductDetailsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPInventorySrchPg.PAGE, "ShowProductDetailsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShowProductDetailsButton(driver, properties)==null) return null;
}
ShowProductDetailsButton.isDisplayed();
return ShowProductDetailsButton;
}

public WebElement verifyEnabled_ShowProductDetailsButton(Properties properties) throws Exception {
try{
ShowProductDetailsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShowProductDetailsButton.isEnabled()) {
throw new Exception("ShowProductDetailsButton is not Enabled");
}
return ShowProductDetailsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShowProductDetailsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPInventorySrchPg.PAGE, "ShowProductDetailsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ShowQTYInDosesButton(Properties properties){
ShowQTYInDosesButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowQTYInDosesButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShowQTYInDosesButton).click(ShowQTYInDosesButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowQTYInDosesButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShowQTYInDosesButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShowQTYInDosesButton(String attributeName, String expectedValue){
if(ShowQTYInDosesButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShowQTYInDosesButton(WebDriver driver, Properties properties){
if (getElement_ShowQTYInDosesButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPInventorySrchPg.PAGE, "ShowQTYInDosesButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShowQTYInDosesButton(driver, properties)==null) return null;
}
ShowQTYInDosesButton.isDisplayed();
return ShowQTYInDosesButton;
}

public WebElement verifyEnabled_ShowQTYInDosesButton(Properties properties) throws Exception {
try{
ShowQTYInDosesButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShowQTYInDosesButton.isEnabled()) {
throw new Exception("ShowQTYInDosesButton is not Enabled");
}
return ShowQTYInDosesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShowQTYInDosesButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPInventorySrchPg.PAGE, "ShowQTYInDosesButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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

public  void clear_ExpiryFromYTextBox(Properties properties){
ExpiryFromYTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExpiryFromYTextBox(Properties properties){
ExpiryFromYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ExpiryFromYTextBox(WebDriver driver, Properties properties){
if (getElement_ExpiryFromYTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPInventorySrchPg.PAGE, "ExpiryFromYTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ExpiryFromYTextBox(driver, properties)==null) return null;
}
ExpiryFromYTextBox.isDisplayed();
return ExpiryFromYTextBox;
}

public WebElement verifyEnabled_ExpiryFromYTextBox(Properties properties) throws Exception {
try{
ExpiryFromYTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ExpiryFromYTextBox.isEnabled()) {
throw new Exception("ExpiryFromYTextBox is not Enabled");
}
return ExpiryFromYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ExpiryFromYTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPInventorySrchPg.PAGE, "ExpiryFromYTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ExpiryFromYTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ExpiryFromYTextBox).perform();
ExpiryFromYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ExpiryFromMTextBox(String expectedValue, long millis) throws Exception {
ExpiryFromMTextBox.clear();
if(expectedValue.trim().length()>0){
ExpiryFromMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ExpiryFromMTextBox(Properties properties){
ExpiryFromMTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExpiryFromMTextBox(Properties properties){
ExpiryFromMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ExpiryFromMTextBox(WebDriver driver, Properties properties){
if (getElement_ExpiryFromMTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPInventorySrchPg.PAGE, "ExpiryFromMTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ExpiryFromMTextBox(driver, properties)==null) return null;
}
ExpiryFromMTextBox.isDisplayed();
return ExpiryFromMTextBox;
}

public WebElement verifyEnabled_ExpiryFromMTextBox(Properties properties) throws Exception {
try{
ExpiryFromMTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ExpiryFromMTextBox.isEnabled()) {
throw new Exception("ExpiryFromMTextBox is not Enabled");
}
return ExpiryFromMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ExpiryFromMTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPInventorySrchPg.PAGE, "ExpiryFromMTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ExpiryFromMTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ExpiryFromMTextBox).perform();
ExpiryFromMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ExpiryFromDTextBox(String expectedValue, long millis) throws Exception {
ExpiryFromDTextBox.clear();
if(expectedValue.trim().length()>0){
ExpiryFromDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ExpiryFromDTextBox(Properties properties){
ExpiryFromDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExpiryFromDTextBox(Properties properties){
ExpiryFromDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ExpiryFromDTextBox(WebDriver driver, Properties properties){
if (getElement_ExpiryFromDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_HPInventorySrchPg.PAGE, "ExpiryFromDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ExpiryFromDTextBox(driver, properties)==null) return null;
}
ExpiryFromDTextBox.isDisplayed();
return ExpiryFromDTextBox;
}

public WebElement verifyEnabled_ExpiryFromDTextBox(Properties properties) throws Exception {
try{
ExpiryFromDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ExpiryFromDTextBox.isEnabled()) {
throw new Exception("ExpiryFromDTextBox is not Enabled");
}
return ExpiryFromDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ExpiryFromDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_HPInventorySrchPg.PAGE, "ExpiryFromDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ExpiryFromDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ExpiryFromDTextBox).perform();
ExpiryFromDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_HPInventorySrchPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPInventorySrchPg [ProdAltIDTextBox]";
if (verifyPresent_ProdAltIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPInventorySrchPg [SearchCIButton]";
if (verifyPresent_SearchCIButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPInventorySrchPg [HPTextBox]";
if (verifyPresent_HPTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPInventorySrchPg [HPSearchLink]";
if (verifyPresent_HPSearchLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPInventorySrchPg [OverrideHPSecurityCheckBox]";
if (verifyPresent_OverrideHPSecurityCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPInventorySrchPg [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPInventorySrchPg [ShowHPLDetailsButton]";
if (verifyPresent_ShowHPLDetailsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPInventorySrchPg [ShowProductDetailsButton]";
if (verifyPresent_ShowProductDetailsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPInventorySrchPg [ShowQTYInDosesButton]";
if (verifyPresent_ShowQTYInDosesButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPInventorySrchPg [ExpiryFromYTextBox]";
if (verifyPresent_ExpiryFromYTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPInventorySrchPg [ExpiryFromMTextBox]";
if (verifyPresent_ExpiryFromMTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPInventorySrchPg [ExpiryFromDTextBox]";
if (verifyPresent_ExpiryFromDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
