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

public class INV_CreateEditCntPrPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_CreateEditCntPrPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_CreateEditCntPrPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_CreateEditCntPrPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CountDateYTextBox")
private WebElement CountDateYTextBox;

@SearchWith (inPage = INV_CreateEditCntPrPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CountDateMTextBox")
private WebElement CountDateMTextBox;

@SearchWith (inPage = INV_CreateEditCntPrPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CountDateDTextBox")
private WebElement CountDateDTextBox;

@SearchWith (inPage = INV_CreateEditCntPrPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPDropDown")
private WebElement HPDropDown;

@SearchWith (inPage = INV_CreateEditCntPrPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CountTypeDropDown")
private WebElement CountTypeDropDown;

@SearchWith (inPage = INV_CreateEditCntPrPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = INV_CreateEditCntPrPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddCatalogueItemsButton")
private WebElement AddCatalogueItemsButton;

@SearchWith (inPage = INV_CreateEditCntPrPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShowSelectedParametersButton")
private WebElement ShowSelectedParametersButton;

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
ObjectRepository.updateRepository(INV_CreateEditCntPrPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_CreateEditCntPrPg.PAGE, "PageTitleLabel");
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

public void fill_CountDateYTextBox(String expectedValue, long millis) throws Exception {
CountDateYTextBox.clear();
if(expectedValue.trim().length()>0){
CountDateYTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CountDateYTextBox(Properties properties){
CountDateYTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CountDateYTextBox(Properties properties){
CountDateYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CountDateYTextBox(){
return CountDateYTextBox.getAttribute("value");
}

public void assertText_CountDateYTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CountDateYTextBox.getText());
}

public boolean verifyText_CountDateYTextBox(String expectedValue){
if(CountDateYTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CountDateYTextBox(String attributeName, String expectedValue){
if(CountDateYTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CountDateYTextBox(WebDriver driver, Properties properties){
if (getElement_CountDateYTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateEditCntPrPg.PAGE, "CountDateYTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CountDateYTextBox(driver, properties)==null) return null;
}
CountDateYTextBox.isDisplayed();
return CountDateYTextBox;
}

public WebElement verifyEnabled_CountDateYTextBox(Properties properties) throws Exception {
try{
CountDateYTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CountDateYTextBox.isEnabled()) {
throw new Exception("CountDateYTextBox is not Enabled");
}
return CountDateYTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CountDateYTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateEditCntPrPg.PAGE, "CountDateYTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CountDateYTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CountDateYTextBox).perform();
CountDateYTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CountDateMTextBox(String expectedValue, long millis) throws Exception {
CountDateMTextBox.clear();
if(expectedValue.trim().length()>0){
CountDateMTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CountDateMTextBox(Properties properties){
CountDateMTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CountDateMTextBox(Properties properties){
CountDateMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CountDateMTextBox(){
return CountDateMTextBox.getAttribute("value");
}

public void assertText_CountDateMTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CountDateMTextBox.getText());
}

public boolean verifyText_CountDateMTextBox(String expectedValue){
if(CountDateMTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CountDateMTextBox(String attributeName, String expectedValue){
if(CountDateMTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CountDateMTextBox(WebDriver driver, Properties properties){
if (getElement_CountDateMTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateEditCntPrPg.PAGE, "CountDateMTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CountDateMTextBox(driver, properties)==null) return null;
}
CountDateMTextBox.isDisplayed();
return CountDateMTextBox;
}

public WebElement verifyEnabled_CountDateMTextBox(Properties properties) throws Exception {
try{
CountDateMTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CountDateMTextBox.isEnabled()) {
throw new Exception("CountDateMTextBox is not Enabled");
}
return CountDateMTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CountDateMTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateEditCntPrPg.PAGE, "CountDateMTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CountDateMTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CountDateMTextBox).perform();
CountDateMTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CountDateDTextBox(String expectedValue, long millis) throws Exception {
CountDateDTextBox.clear();
if(expectedValue.trim().length()>0){
CountDateDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CountDateDTextBox(Properties properties){
CountDateDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CountDateDTextBox(Properties properties){
CountDateDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CountDateDTextBox(){
return CountDateDTextBox.getAttribute("value");
}

public void assertText_CountDateDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CountDateDTextBox.getText());
}

public boolean verifyText_CountDateDTextBox(String expectedValue){
if(CountDateDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CountDateDTextBox(String attributeName, String expectedValue){
if(CountDateDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CountDateDTextBox(WebDriver driver, Properties properties){
if (getElement_CountDateDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateEditCntPrPg.PAGE, "CountDateDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CountDateDTextBox(driver, properties)==null) return null;
}
CountDateDTextBox.isDisplayed();
return CountDateDTextBox;
}

public WebElement verifyEnabled_CountDateDTextBox(Properties properties) throws Exception {
try{
CountDateDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CountDateDTextBox.isEnabled()) {
throw new Exception("CountDateDTextBox is not Enabled");
}
return CountDateDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CountDateDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateEditCntPrPg.PAGE, "CountDateDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CountDateDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CountDateDTextBox).perform();
CountDateDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_HPDropDown(String attributeName, String expectedValue){
if(HPDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPDropDown(WebDriver driver, Properties properties){
if (getElement_HPDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateEditCntPrPg.PAGE, "HPDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPDropDown(driver, properties)==null) return null;
}
HPDropDown.isDisplayed();
return HPDropDown;
}

public WebElement verifyEnabled_HPDropDown(Properties properties) throws Exception {
try{
HPDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPDropDown.isEnabled()) {
throw new Exception("HPDropDown is not Enabled");
}
return HPDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateEditCntPrPg.PAGE, "HPDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (HPDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_HPDropDown(String inputdata, Properties properties){
new Select (HPDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_HPDropDown(){
return new Select (HPDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_HPDropDown(){
return new Select (HPDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_CountTypeDropDown(String attributeName, String expectedValue){
if(CountTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CountTypeDropDown(WebDriver driver, Properties properties){
if (getElement_CountTypeDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateEditCntPrPg.PAGE, "CountTypeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CountTypeDropDown(driver, properties)==null) return null;
}
CountTypeDropDown.isDisplayed();
return CountTypeDropDown;
}

public WebElement verifyEnabled_CountTypeDropDown(Properties properties) throws Exception {
try{
CountTypeDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CountTypeDropDown.isEnabled()) {
throw new Exception("CountTypeDropDown is not Enabled");
}
return CountTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CountTypeDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateEditCntPrPg.PAGE, "CountTypeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_CountTypeDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (CountTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_CountTypeDropDown(String inputdata, Properties properties){
new Select (CountTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_CountTypeDropDown(){
return new Select (CountTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_CountTypeDropDown(){
return new Select (CountTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void click_SaveButton(Properties properties){
SaveButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveButton).click(SaveButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveButton(String attributeName, String expectedValue){
if(SaveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveButton(WebDriver driver, Properties properties){
if (getElement_SaveButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateEditCntPrPg.PAGE, "SaveButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveButton(driver, properties)==null) return null;
}
SaveButton.isDisplayed();
return SaveButton;
}

public WebElement verifyEnabled_SaveButton(Properties properties) throws Exception {
try{
SaveButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveButton.isEnabled()) {
throw new Exception("SaveButton is not Enabled");
}
return SaveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateEditCntPrPg.PAGE, "SaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddCatalogueItemsButton(Properties properties){
AddCatalogueItemsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddCatalogueItemsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddCatalogueItemsButton).click(AddCatalogueItemsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddCatalogueItemsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddCatalogueItemsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddCatalogueItemsButton(String attributeName, String expectedValue){
if(AddCatalogueItemsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddCatalogueItemsButton(WebDriver driver, Properties properties){
if (getElement_AddCatalogueItemsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateEditCntPrPg.PAGE, "AddCatalogueItemsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddCatalogueItemsButton(driver, properties)==null) return null;
}
AddCatalogueItemsButton.isDisplayed();
return AddCatalogueItemsButton;
}

public WebElement verifyEnabled_AddCatalogueItemsButton(Properties properties) throws Exception {
try{
AddCatalogueItemsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddCatalogueItemsButton.isEnabled()) {
throw new Exception("AddCatalogueItemsButton is not Enabled");
}
return AddCatalogueItemsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddCatalogueItemsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateEditCntPrPg.PAGE, "AddCatalogueItemsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ShowSelectedParametersButton(Properties properties){
ShowSelectedParametersButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowSelectedParametersButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShowSelectedParametersButton).click(ShowSelectedParametersButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowSelectedParametersButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShowSelectedParametersButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShowSelectedParametersButton(String attributeName, String expectedValue){
if(ShowSelectedParametersButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShowSelectedParametersButton(WebDriver driver, Properties properties){
if (getElement_ShowSelectedParametersButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_CreateEditCntPrPg.PAGE, "ShowSelectedParametersButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShowSelectedParametersButton(driver, properties)==null) return null;
}
ShowSelectedParametersButton.isDisplayed();
return ShowSelectedParametersButton;
}

public WebElement verifyEnabled_ShowSelectedParametersButton(Properties properties) throws Exception {
try{
ShowSelectedParametersButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShowSelectedParametersButton.isEnabled()) {
throw new Exception("ShowSelectedParametersButton is not Enabled");
}
return ShowSelectedParametersButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShowSelectedParametersButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_CreateEditCntPrPg.PAGE, "ShowSelectedParametersButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_CreateEditCntPrPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateEditCntPrPg [CountDateYTextBox]";
if (verifyPresent_CountDateYTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateEditCntPrPg [CountDateMTextBox]";
if (verifyPresent_CountDateMTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateEditCntPrPg [CountDateDTextBox]";
if (verifyPresent_CountDateDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateEditCntPrPg [HPDropDown]";
if (verifyPresent_HPDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateEditCntPrPg [CountTypeDropDown]";
if (verifyPresent_CountTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateEditCntPrPg [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateEditCntPrPg [AddCatalogueItemsButton]";
if (verifyPresent_AddCatalogueItemsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_CreateEditCntPrPg [ShowSelectedParametersButton]";
if (verifyPresent_ShowSelectedParametersButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
