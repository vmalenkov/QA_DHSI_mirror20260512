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

public class INV_ContractSrchAddPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_ContractSrchAddPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_ContractSrchAddPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_ContractSrchAddPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SupplierCodeTextBox")
private WebElement SupplierCodeTextBox;

@SearchWith (inPage = INV_ContractSrchAddPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SupplierNameTextBox")
private WebElement SupplierNameTextBox;

@SearchWith (inPage = INV_ContractSrchAddPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SupplierTypeDropDown")
private WebElement SupplierTypeDropDown;

@SearchWith (inPage = INV_ContractSrchAddPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StatusDropDown")
private WebElement StatusDropDown;

@SearchWith (inPage = INV_ContractSrchAddPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContractNbDropDown")
private WebElement ContractNbDropDown;

@SearchWith (inPage = INV_ContractSrchAddPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = INV_ContractSrchAddPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UpdateButton")
private WebElement UpdateButton;

@SearchWith (inPage = INV_ContractSrchAddPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchResultsRow1CheckBox")
private WebElement SearchResultsRow1CheckBox;

@SearchWith (inPage = INV_ContractSrchAddPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddContractButton")
private WebElement AddContractButton;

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
ObjectRepository.updateRepository(INV_ContractSrchAddPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_ContractSrchAddPg.PAGE, "PageTitleLabel");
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

public void fill_SupplierCodeTextBox(String expectedValue, long millis) throws Exception {
SupplierCodeTextBox.clear();
if(expectedValue.trim().length()>0){
SupplierCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SupplierCodeTextBox(Properties properties){
SupplierCodeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SupplierCodeTextBox(Properties properties){
SupplierCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SupplierCodeTextBox(){
return SupplierCodeTextBox.getAttribute("value");
}

public void assertText_SupplierCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SupplierCodeTextBox.getText());
}

public boolean verifyText_SupplierCodeTextBox(String expectedValue){
if(SupplierCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SupplierCodeTextBox(String attributeName, String expectedValue){
if(SupplierCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SupplierCodeTextBox(WebDriver driver, Properties properties){
if (getElement_SupplierCodeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractSrchAddPg.PAGE, "SupplierCodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SupplierCodeTextBox(driver, properties)==null) return null;
}
SupplierCodeTextBox.isDisplayed();
return SupplierCodeTextBox;
}

public WebElement verifyEnabled_SupplierCodeTextBox(Properties properties) throws Exception {
try{
SupplierCodeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SupplierCodeTextBox.isEnabled()) {
throw new Exception("SupplierCodeTextBox is not Enabled");
}
return SupplierCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SupplierCodeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractSrchAddPg.PAGE, "SupplierCodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SupplierCodeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SupplierCodeTextBox).perform();
SupplierCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_SupplierNameTextBox(String expectedValue, long millis) throws Exception {
SupplierNameTextBox.clear();
if(expectedValue.trim().length()>0){
SupplierNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SupplierNameTextBox(Properties properties){
SupplierNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SupplierNameTextBox(Properties properties){
SupplierNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SupplierNameTextBox(){
return SupplierNameTextBox.getAttribute("value");
}

public void assertText_SupplierNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SupplierNameTextBox.getText());
}

public boolean verifyText_SupplierNameTextBox(String expectedValue){
if(SupplierNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SupplierNameTextBox(String attributeName, String expectedValue){
if(SupplierNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SupplierNameTextBox(WebDriver driver, Properties properties){
if (getElement_SupplierNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractSrchAddPg.PAGE, "SupplierNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SupplierNameTextBox(driver, properties)==null) return null;
}
SupplierNameTextBox.isDisplayed();
return SupplierNameTextBox;
}

public WebElement verifyEnabled_SupplierNameTextBox(Properties properties) throws Exception {
try{
SupplierNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SupplierNameTextBox.isEnabled()) {
throw new Exception("SupplierNameTextBox is not Enabled");
}
return SupplierNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SupplierNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractSrchAddPg.PAGE, "SupplierNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SupplierNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SupplierNameTextBox).perform();
SupplierNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SupplierTypeDropDown(String attributeName, String expectedValue){
if(SupplierTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SupplierTypeDropDown(WebDriver driver, Properties properties){
if (getElement_SupplierTypeDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractSrchAddPg.PAGE, "SupplierTypeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SupplierTypeDropDown(driver, properties)==null) return null;
}
SupplierTypeDropDown.isDisplayed();
return SupplierTypeDropDown;
}

public WebElement verifyEnabled_SupplierTypeDropDown(Properties properties) throws Exception {
try{
SupplierTypeDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SupplierTypeDropDown.isEnabled()) {
throw new Exception("SupplierTypeDropDown is not Enabled");
}
return SupplierTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SupplierTypeDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractSrchAddPg.PAGE, "SupplierTypeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SupplierTypeDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (SupplierTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_SupplierTypeDropDown(String inputdata, Properties properties){
new Select (SupplierTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_SupplierTypeDropDown(){
return new Select (SupplierTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_SupplierTypeDropDown(){
return new Select (SupplierTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_StatusDropDown(String attributeName, String expectedValue){
if(StatusDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StatusDropDown(WebDriver driver, Properties properties){
if (getElement_StatusDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractSrchAddPg.PAGE, "StatusDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StatusDropDown(driver, properties)==null) return null;
}
StatusDropDown.isDisplayed();
return StatusDropDown;
}

public WebElement verifyEnabled_StatusDropDown(Properties properties) throws Exception {
try{
StatusDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StatusDropDown.isEnabled()) {
throw new Exception("StatusDropDown is not Enabled");
}
return StatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StatusDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractSrchAddPg.PAGE, "StatusDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_StatusDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (StatusDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_StatusDropDown(String inputdata, Properties properties){
new Select (StatusDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_StatusDropDown(){
return new Select (StatusDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_StatusDropDown(){
return new Select (StatusDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_ContractNbDropDown(String attributeName, String expectedValue){
if(ContractNbDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContractNbDropDown(WebDriver driver, Properties properties){
if (getElement_ContractNbDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractSrchAddPg.PAGE, "ContractNbDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContractNbDropDown(driver, properties)==null) return null;
}
ContractNbDropDown.isDisplayed();
return ContractNbDropDown;
}

public WebElement verifyEnabled_ContractNbDropDown(Properties properties) throws Exception {
try{
ContractNbDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContractNbDropDown.isEnabled()) {
throw new Exception("ContractNbDropDown is not Enabled");
}
return ContractNbDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContractNbDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractSrchAddPg.PAGE, "ContractNbDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ContractNbDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ContractNbDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ContractNbDropDown(String inputdata, Properties properties){
new Select (ContractNbDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ContractNbDropDown(){
return new Select (ContractNbDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ContractNbDropDown(){
return new Select (ContractNbDropDown).getFirstSelectedOption().getAttribute("value");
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
ObjectRepository.updateRepository(INV_ContractSrchAddPg.PAGE, "SearchButton");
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
return waitForObject(driver, properties, INV_ContractSrchAddPg.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_UpdateButton(Properties properties){
UpdateButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateButton).click(UpdateButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateButton(String attributeName, String expectedValue){
if(UpdateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateButton(WebDriver driver, Properties properties){
if (getElement_UpdateButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractSrchAddPg.PAGE, "UpdateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UpdateButton(driver, properties)==null) return null;
}
UpdateButton.isDisplayed();
return UpdateButton;
}

public WebElement verifyEnabled_UpdateButton(Properties properties) throws Exception {
try{
UpdateButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UpdateButton.isEnabled()) {
throw new Exception("UpdateButton is not Enabled");
}
return UpdateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UpdateButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractSrchAddPg.PAGE, "UpdateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SearchResultsRow1CheckBox(String attributeName, String expectedValue){
if(SearchResultsRow1CheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchResultsRow1CheckBox(WebDriver driver, Properties properties){
if (getElement_SearchResultsRow1CheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractSrchAddPg.PAGE, "SearchResultsRow1CheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SearchResultsRow1CheckBox(driver, properties)==null) return null;
}
SearchResultsRow1CheckBox.isDisplayed();
return SearchResultsRow1CheckBox;
}

public WebElement verifyEnabled_SearchResultsRow1CheckBox(Properties properties) throws Exception {
try{
SearchResultsRow1CheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SearchResultsRow1CheckBox.isEnabled()) {
throw new Exception("SearchResultsRow1CheckBox is not Enabled");
}
return SearchResultsRow1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchResultsRow1CheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractSrchAddPg.PAGE, "SearchResultsRow1CheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SearchResultsRow1CheckBox(Properties properties){
if(!SearchResultsRow1CheckBox.isSelected()){
SearchResultsRow1CheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_SearchResultsRow1CheckBox(Properties properties){
if(SearchResultsRow1CheckBox.isSelected()){
SearchResultsRow1CheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SearchResultsRow1CheckBox(){
return SearchResultsRow1CheckBox.isSelected();
}

public void click_AddContractButton(Properties properties){
AddContractButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddContractButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddContractButton).click(AddContractButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddContractButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddContractButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddContractButton(String attributeName, String expectedValue){
if(AddContractButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddContractButton(WebDriver driver, Properties properties){
if (getElement_AddContractButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ContractSrchAddPg.PAGE, "AddContractButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddContractButton(driver, properties)==null) return null;
}
AddContractButton.isDisplayed();
return AddContractButton;
}

public WebElement verifyEnabled_AddContractButton(Properties properties) throws Exception {
try{
AddContractButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddContractButton.isEnabled()) {
throw new Exception("AddContractButton is not Enabled");
}
return AddContractButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddContractButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ContractSrchAddPg.PAGE, "AddContractButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_ContractSrchAddPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractSrchAddPg [SupplierCodeTextBox]";
if (verifyPresent_SupplierCodeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractSrchAddPg [SupplierNameTextBox]";
if (verifyPresent_SupplierNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractSrchAddPg [SupplierTypeDropDown]";
if (verifyPresent_SupplierTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractSrchAddPg [StatusDropDown]";
if (verifyPresent_StatusDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractSrchAddPg [ContractNbDropDown]";
if (verifyPresent_ContractNbDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractSrchAddPg [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractSrchAddPg [UpdateButton]";
if (verifyPresent_UpdateButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ContractSrchAddPg [AddContractButton]";
if (verifyPresent_AddContractButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
