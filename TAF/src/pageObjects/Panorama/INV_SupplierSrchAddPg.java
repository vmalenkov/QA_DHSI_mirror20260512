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

public class INV_SupplierSrchAddPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_SupplierSrchAddPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_SupplierSrchAddPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_SupplierSrchAddPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SupplierCodeTextBox")
private WebElement SupplierCodeTextBox;

@SearchWith (inPage = INV_SupplierSrchAddPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SupplierNameTextBox")
private WebElement SupplierNameTextBox;

@SearchWith (inPage = INV_SupplierSrchAddPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SupplierTypeDropDown")
private WebElement SupplierTypeDropDown;

@SearchWith (inPage = INV_SupplierSrchAddPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StatusDropDown")
private WebElement StatusDropDown;

@SearchWith (inPage = INV_SupplierSrchAddPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UpdateSupplierButton")
private WebElement UpdateSupplierButton;

@SearchWith (inPage = INV_SupplierSrchAddPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PlanButton")
private WebElement PlanButton;

@SearchWith (inPage = INV_SupplierSrchAddPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreateNewSupplierButton")
private WebElement CreateNewSupplierButton;

@SearchWith (inPage = INV_SupplierSrchAddPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchResultsRow1CheckBox")
private WebElement SearchResultsRow1CheckBox;

@SearchWith (inPage = INV_SupplierSrchAddPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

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
ObjectRepository.updateRepository(INV_SupplierSrchAddPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_SupplierSrchAddPg.PAGE, "PageTitleLabel");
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
ObjectRepository.updateRepository(INV_SupplierSrchAddPg.PAGE, "SupplierCodeTextBox");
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
return waitForObject(driver, properties, INV_SupplierSrchAddPg.PAGE, "SupplierCodeTextBox");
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
ObjectRepository.updateRepository(INV_SupplierSrchAddPg.PAGE, "SupplierNameTextBox");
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
return waitForObject(driver, properties, INV_SupplierSrchAddPg.PAGE, "SupplierNameTextBox");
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
ObjectRepository.updateRepository(INV_SupplierSrchAddPg.PAGE, "SupplierTypeDropDown");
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
return waitForObject(driver, properties, INV_SupplierSrchAddPg.PAGE, "SupplierTypeDropDown");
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
ObjectRepository.updateRepository(INV_SupplierSrchAddPg.PAGE, "StatusDropDown");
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
return waitForObject(driver, properties, INV_SupplierSrchAddPg.PAGE, "StatusDropDown");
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

public void click_UpdateSupplierButton(Properties properties){
UpdateSupplierButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateSupplierButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateSupplierButton).click(UpdateSupplierButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UpdateSupplierButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateSupplierButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateSupplierButton(String attributeName, String expectedValue){
if(UpdateSupplierButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateSupplierButton(WebDriver driver, Properties properties){
if (getElement_UpdateSupplierButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SupplierSrchAddPg.PAGE, "UpdateSupplierButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UpdateSupplierButton(driver, properties)==null) return null;
}
UpdateSupplierButton.isDisplayed();
return UpdateSupplierButton;
}

public WebElement verifyEnabled_UpdateSupplierButton(Properties properties) throws Exception {
try{
UpdateSupplierButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UpdateSupplierButton.isEnabled()) {
throw new Exception("UpdateSupplierButton is not Enabled");
}
return UpdateSupplierButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UpdateSupplierButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SupplierSrchAddPg.PAGE, "UpdateSupplierButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PlanButton(Properties properties){
PlanButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PlanButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PlanButton).click(PlanButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PlanButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PlanButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PlanButton(String attributeName, String expectedValue){
if(PlanButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PlanButton(WebDriver driver, Properties properties){
if (getElement_PlanButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SupplierSrchAddPg.PAGE, "PlanButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PlanButton(driver, properties)==null) return null;
}
PlanButton.isDisplayed();
return PlanButton;
}

public WebElement verifyEnabled_PlanButton(Properties properties) throws Exception {
try{
PlanButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PlanButton.isEnabled()) {
throw new Exception("PlanButton is not Enabled");
}
return PlanButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PlanButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SupplierSrchAddPg.PAGE, "PlanButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CreateNewSupplierButton(Properties properties){
CreateNewSupplierButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewSupplierButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreateNewSupplierButton).click(CreateNewSupplierButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreateNewSupplierButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CreateNewSupplierButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CreateNewSupplierButton(String attributeName, String expectedValue){
if(CreateNewSupplierButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreateNewSupplierButton(WebDriver driver, Properties properties){
if (getElement_CreateNewSupplierButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_SupplierSrchAddPg.PAGE, "CreateNewSupplierButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CreateNewSupplierButton(driver, properties)==null) return null;
}
CreateNewSupplierButton.isDisplayed();
return CreateNewSupplierButton;
}

public WebElement verifyEnabled_CreateNewSupplierButton(Properties properties) throws Exception {
try{
CreateNewSupplierButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CreateNewSupplierButton.isEnabled()) {
throw new Exception("CreateNewSupplierButton is not Enabled");
}
return CreateNewSupplierButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreateNewSupplierButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_SupplierSrchAddPg.PAGE, "CreateNewSupplierButton");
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
ObjectRepository.updateRepository(INV_SupplierSrchAddPg.PAGE, "SearchResultsRow1CheckBox");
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
return waitForObject(driver, properties, INV_SupplierSrchAddPg.PAGE, "SearchResultsRow1CheckBox");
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
ObjectRepository.updateRepository(INV_SupplierSrchAddPg.PAGE, "SearchButton");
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
return waitForObject(driver, properties, INV_SupplierSrchAddPg.PAGE, "SearchButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_SupplierSrchAddPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SupplierSrchAddPg [SupplierCodeTextBox]";
if (verifyPresent_SupplierCodeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SupplierSrchAddPg [SupplierNameTextBox]";
if (verifyPresent_SupplierNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SupplierSrchAddPg [SupplierTypeDropDown]";
if (verifyPresent_SupplierTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SupplierSrchAddPg [StatusDropDown]";
if (verifyPresent_StatusDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SupplierSrchAddPg [UpdateSupplierButton]";
if (verifyPresent_UpdateSupplierButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SupplierSrchAddPg [PlanButton]";
if (verifyPresent_PlanButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SupplierSrchAddPg [CreateNewSupplierButton]";
if (verifyPresent_CreateNewSupplierButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_SupplierSrchAddPg [SearchButton]";
if (verifyPresent_SearchButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
