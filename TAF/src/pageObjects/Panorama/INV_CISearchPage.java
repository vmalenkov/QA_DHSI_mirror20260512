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

public class INV_CISearchPage extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_CISearchPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_CISearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;
private String defaultvalue_PageTitleLabel = "Catalogue Item Information";
public String defaultvalue_PageTitleLabel (){
return defaultvalue_PageTitleLabel;
}


@SearchWith (inPage = INV_CISearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Level5RadioButton")
private WebElement Level5RadioButton;

@SearchWith (inPage = INV_CISearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "Level6RadioButton")
private WebElement Level6RadioButton;

@SearchWith (inPage = INV_CISearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CatalogueItemCodeTextBox")
private WebElement CatalogueItemCodeTextBox;

@SearchWith (inPage = INV_CISearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProductAlternateIdTextBox")
private WebElement ProductAlternateIdTextBox;

@SearchWith (inPage = INV_CISearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubmitButton")
private WebElement SubmitButton;

@SearchWith (inPage = INV_CISearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectAllButton")
private WebElement SelectAllButton;

@SearchWith (inPage = INV_CISearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DeselectAllButton")
private WebElement DeselectAllButton;

@SearchWith (inPage = INV_CISearchPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CICodeRow1Link")
private WebElement CICodeRow1Link;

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
ObjectRepository.updateRepository(INV_CISearchPage.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_CISearchPage.PAGE, "PageTitleLabel");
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

public boolean verifyAttribute_Level5RadioButton(String attributeName, String expectedValue){
if(Level5RadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level5RadioButton(WebDriver driver, Properties properties){
if (getElement_Level5RadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CISearchPage.PAGE, "Level5RadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Level5RadioButton(driver, properties)==null) return null;
}
Level5RadioButton.isDisplayed();
return Level5RadioButton;
}

public WebElement verifyEnabled_Level5RadioButton(Properties properties) throws Exception {
try{
Level5RadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Level5RadioButton.isEnabled()) {
throw new Exception("Level5RadioButton is not Enabled");
}
return Level5RadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Level5RadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CISearchPage.PAGE, "Level5RadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_Level5RadioButton(Properties properties){
if(!Level5RadioButton.isSelected()){
Level5RadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_Level5RadioButton(){
return Level5RadioButton.isSelected();
}

public boolean verifyAttribute_Level6RadioButton(String attributeName, String expectedValue){
if(Level6RadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Level6RadioButton(WebDriver driver, Properties properties){
if (getElement_Level6RadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CISearchPage.PAGE, "Level6RadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_Level6RadioButton(driver, properties)==null) return null;
}
Level6RadioButton.isDisplayed();
return Level6RadioButton;
}

public WebElement verifyEnabled_Level6RadioButton(Properties properties) throws Exception {
try{
Level6RadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!Level6RadioButton.isEnabled()) {
throw new Exception("Level6RadioButton is not Enabled");
}
return Level6RadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_Level6RadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CISearchPage.PAGE, "Level6RadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_Level6RadioButton(Properties properties){
if(!Level6RadioButton.isSelected()){
Level6RadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_Level6RadioButton(){
return Level6RadioButton.isSelected();
}

public void fill_CatalogueItemCodeTextBox(String expectedValue, long millis) throws Exception {
CatalogueItemCodeTextBox.clear();
if(expectedValue.trim().length()>0){
CatalogueItemCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CatalogueItemCodeTextBox(Properties properties){
CatalogueItemCodeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CatalogueItemCodeTextBox(Properties properties){
CatalogueItemCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CatalogueItemCodeTextBox(){
return CatalogueItemCodeTextBox.getAttribute("value");
}

public void assertText_CatalogueItemCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CatalogueItemCodeTextBox.getText());
}

public boolean verifyText_CatalogueItemCodeTextBox(String expectedValue){
if(CatalogueItemCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CatalogueItemCodeTextBox(String attributeName, String expectedValue){
if(CatalogueItemCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CatalogueItemCodeTextBox(WebDriver driver, Properties properties){
if (getElement_CatalogueItemCodeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CISearchPage.PAGE, "CatalogueItemCodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CatalogueItemCodeTextBox(driver, properties)==null) return null;
}
CatalogueItemCodeTextBox.isDisplayed();
return CatalogueItemCodeTextBox;
}

public WebElement verifyEnabled_CatalogueItemCodeTextBox(Properties properties) throws Exception {
try{
CatalogueItemCodeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CatalogueItemCodeTextBox.isEnabled()) {
throw new Exception("CatalogueItemCodeTextBox is not Enabled");
}
return CatalogueItemCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CatalogueItemCodeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CISearchPage.PAGE, "CatalogueItemCodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CatalogueItemCodeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CatalogueItemCodeTextBox).perform();
CatalogueItemCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ProductAlternateIdTextBox(String expectedValue, long millis) throws Exception {
ProductAlternateIdTextBox.clear();
if(expectedValue.trim().length()>0){
ProductAlternateIdTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProductAlternateIdTextBox(Properties properties){
ProductAlternateIdTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ProductAlternateIdTextBox(Properties properties){
ProductAlternateIdTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ProductAlternateIdTextBox(){
return ProductAlternateIdTextBox.getAttribute("value");
}

public void assertText_ProductAlternateIdTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProductAlternateIdTextBox.getText());
}

public boolean verifyText_ProductAlternateIdTextBox(String expectedValue){
if(ProductAlternateIdTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProductAlternateIdTextBox(String attributeName, String expectedValue){
if(ProductAlternateIdTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProductAlternateIdTextBox(WebDriver driver, Properties properties){
if (getElement_ProductAlternateIdTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CISearchPage.PAGE, "ProductAlternateIdTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProductAlternateIdTextBox(driver, properties)==null) return null;
}
ProductAlternateIdTextBox.isDisplayed();
return ProductAlternateIdTextBox;
}

public WebElement verifyEnabled_ProductAlternateIdTextBox(Properties properties) throws Exception {
try{
ProductAlternateIdTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProductAlternateIdTextBox.isEnabled()) {
throw new Exception("ProductAlternateIdTextBox is not Enabled");
}
return ProductAlternateIdTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProductAlternateIdTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CISearchPage.PAGE, "ProductAlternateIdTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProductAlternateIdTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ProductAlternateIdTextBox).perform();
ProductAlternateIdTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitButton(Properties properties){
SubmitButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitButton).click(SubmitButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubmitButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SubmitButton(String attributeName, String expectedValue){
if(SubmitButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitButton(WebDriver driver, Properties properties){
if (getElement_SubmitButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CISearchPage.PAGE, "SubmitButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SubmitButton(driver, properties)==null) return null;
}
SubmitButton.isDisplayed();
return SubmitButton;
}

public WebElement verifyEnabled_SubmitButton(Properties properties) throws Exception {
try{
SubmitButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SubmitButton.isEnabled()) {
throw new Exception("SubmitButton is not Enabled");
}
return SubmitButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubmitButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CISearchPage.PAGE, "SubmitButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SelectAllButton(Properties properties){
SelectAllButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectAllButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SelectAllButton).click(SelectAllButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectAllButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SelectAllButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SelectAllButton(String attributeName, String expectedValue){
if(SelectAllButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectAllButton(WebDriver driver, Properties properties){
if (getElement_SelectAllButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CISearchPage.PAGE, "SelectAllButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectAllButton(driver, properties)==null) return null;
}
SelectAllButton.isDisplayed();
return SelectAllButton;
}

public WebElement verifyEnabled_SelectAllButton(Properties properties) throws Exception {
try{
SelectAllButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectAllButton.isEnabled()) {
throw new Exception("SelectAllButton is not Enabled");
}
return SelectAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectAllButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CISearchPage.PAGE, "SelectAllButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DeselectAllButton(Properties properties){
DeselectAllButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeselectAllButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DeselectAllButton).click(DeselectAllButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DeselectAllButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeselectAllButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeselectAllButton(String attributeName, String expectedValue){
if(DeselectAllButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeselectAllButton(WebDriver driver, Properties properties){
if (getElement_DeselectAllButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CISearchPage.PAGE, "DeselectAllButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DeselectAllButton(driver, properties)==null) return null;
}
DeselectAllButton.isDisplayed();
return DeselectAllButton;
}

public WebElement verifyEnabled_DeselectAllButton(Properties properties) throws Exception {
try{
DeselectAllButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DeselectAllButton.isEnabled()) {
throw new Exception("DeselectAllButton is not Enabled");
}
return DeselectAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DeselectAllButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CISearchPage.PAGE, "DeselectAllButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CICodeRow1Link(Properties properties){
CICodeRow1Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CICodeRow1Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeRow1Link).click(CICodeRow1Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CICodeRow1Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CICodeRow1Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CICodeRow1Link(){
return CICodeRow1Link.getText();
}

public void assertText_CICodeRow1Link(String expectedValue){
Assert.assertEquals(expectedValue, CICodeRow1Link.getText());
}

public boolean verifyText_CICodeRow1Link(String expectedValue){
if(CICodeRow1Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CICodeRow1Link(String attributeName, String expectedValue){
if(CICodeRow1Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CICodeRow1Link(WebDriver driver, Properties properties){
if (getElement_CICodeRow1Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CISearchPage.PAGE, "CICodeRow1Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CICodeRow1Link(driver, properties)==null) return null;
}
CICodeRow1Link.isDisplayed();
return CICodeRow1Link;
}

public WebElement verifyEnabled_CICodeRow1Link(Properties properties) throws Exception {
try{
CICodeRow1Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CICodeRow1Link.isEnabled()) {
throw new Exception("CICodeRow1Link is not Enabled");
}
return CICodeRow1Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CICodeRow1Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CISearchPage.PAGE, "CICodeRow1Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CICodeRow1Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CICodeRow1Link).perform();
CICodeRow1Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_CISearchPage [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CISearchPage [Level5RadioButton]";
if (verifyPresent_Level5RadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CISearchPage [Level6RadioButton]";
if (verifyPresent_Level6RadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CISearchPage [CatalogueItemCodeTextBox]";
if (verifyPresent_CatalogueItemCodeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CISearchPage [ProductAlternateIdTextBox]";
if (verifyPresent_ProductAlternateIdTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CISearchPage [SubmitButton]";
if (verifyPresent_SubmitButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CISearchPage [SelectAllButton]";
if (verifyPresent_SelectAllButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CISearchPage [DeselectAllButton]";
if (verifyPresent_DeselectAllButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CISearchPage [CICodeRow1Link]";
if (verifyPresent_CICodeRow1Link(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
