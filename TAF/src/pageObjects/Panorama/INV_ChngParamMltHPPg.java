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

public class INV_ChngParamMltHPPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_ChngParamMltHPPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_ChngParamMltHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_ChngParamMltHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPListTableWebElement")
private WebElement HPListTableWebElement;

@SearchWith (inPage = INV_ChngParamMltHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectAllButton")
private WebElement SelectAllButton;

@SearchWith (inPage = INV_ChngParamMltHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPRow1CheckBox")
private WebElement HPRow1CheckBox;

@SearchWith (inPage = INV_ChngParamMltHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPTypeDropDown")
private WebElement HPTypeDropDown;

@SearchWith (inPage = INV_ChngParamMltHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPStatusDropDown")
private WebElement HPStatusDropDown;

@SearchWith (inPage = INV_ChngParamMltHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DefReplenishmentSourceDropDown")
private WebElement DefReplenishmentSourceDropDown;

@SearchWith (inPage = INV_ChngParamMltHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPPProductRow1CheckBox")
private WebElement HPPProductRow1CheckBox;

@SearchWith (inPage = INV_ChngParamMltHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UpdateButton")
private WebElement UpdateButton;

@SearchWith (inPage = INV_ChngParamMltHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ViewChangesButton")
private WebElement ViewChangesButton;

@SearchWith (inPage = INV_ChngParamMltHPPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CancelButton")
private WebElement CancelButton;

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
ObjectRepository.updateRepository(INV_ChngParamMltHPPg.PAGE, "PageTitleLabel");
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
return waitForObject(driver, properties, INV_ChngParamMltHPPg.PAGE, "PageTitleLabel");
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

public void click_HPListTableWebElement(Properties properties){
HPListTableWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HPListTableWebElement(){
return HPListTableWebElement.getText();
}

public void assertText_HPListTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, HPListTableWebElement.getText());
}

public boolean verifyText_HPListTableWebElement(String expectedValue){
if(HPListTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPListTableWebElement(String attributeName, String expectedValue){
if(HPListTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPListTableWebElement(WebDriver driver, Properties properties){
if (getElement_HPListTableWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ChngParamMltHPPg.PAGE, "HPListTableWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPListTableWebElement(driver, properties)==null) return null;
}
HPListTableWebElement.isDisplayed();
return HPListTableWebElement;
}

public WebElement verifyEnabled_HPListTableWebElement(Properties properties) throws Exception {
try{
HPListTableWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPListTableWebElement.isEnabled()) {
throw new Exception("HPListTableWebElement is not Enabled");
}
return HPListTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPListTableWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ChngParamMltHPPg.PAGE, "HPListTableWebElement");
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
ObjectRepository.updateRepository(INV_ChngParamMltHPPg.PAGE, "SelectAllButton");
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
return waitForObject(driver, properties, INV_ChngParamMltHPPg.PAGE, "SelectAllButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_HPRow1CheckBox(String attributeName, String expectedValue){
if(HPRow1CheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPRow1CheckBox(WebDriver driver, Properties properties){
if (getElement_HPRow1CheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ChngParamMltHPPg.PAGE, "HPRow1CheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPRow1CheckBox(driver, properties)==null) return null;
}
HPRow1CheckBox.isDisplayed();
return HPRow1CheckBox;
}

public WebElement verifyEnabled_HPRow1CheckBox(Properties properties) throws Exception {
try{
HPRow1CheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPRow1CheckBox.isEnabled()) {
throw new Exception("HPRow1CheckBox is not Enabled");
}
return HPRow1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPRow1CheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ChngParamMltHPPg.PAGE, "HPRow1CheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPRow1CheckBox(Properties properties){
if(!HPRow1CheckBox.isSelected()){
HPRow1CheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_HPRow1CheckBox(Properties properties){
if(HPRow1CheckBox.isSelected()){
HPRow1CheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_HPRow1CheckBox(){
return HPRow1CheckBox.isSelected();
}

public boolean verifyAttribute_HPTypeDropDown(String attributeName, String expectedValue){
if(HPTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPTypeDropDown(WebDriver driver, Properties properties){
if (getElement_HPTypeDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ChngParamMltHPPg.PAGE, "HPTypeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPTypeDropDown(driver, properties)==null) return null;
}
HPTypeDropDown.isDisplayed();
return HPTypeDropDown;
}

public WebElement verifyEnabled_HPTypeDropDown(Properties properties) throws Exception {
try{
HPTypeDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPTypeDropDown.isEnabled()) {
throw new Exception("HPTypeDropDown is not Enabled");
}
return HPTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPTypeDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ChngParamMltHPPg.PAGE, "HPTypeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPTypeDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (HPTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_HPTypeDropDown(String inputdata, Properties properties){
new Select (HPTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_HPTypeDropDown(){
return new Select (HPTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_HPTypeDropDown(){
return new Select (HPTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_HPStatusDropDown(String attributeName, String expectedValue){
if(HPStatusDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPStatusDropDown(WebDriver driver, Properties properties){
if (getElement_HPStatusDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ChngParamMltHPPg.PAGE, "HPStatusDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPStatusDropDown(driver, properties)==null) return null;
}
HPStatusDropDown.isDisplayed();
return HPStatusDropDown;
}

public WebElement verifyEnabled_HPStatusDropDown(Properties properties) throws Exception {
try{
HPStatusDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPStatusDropDown.isEnabled()) {
throw new Exception("HPStatusDropDown is not Enabled");
}
return HPStatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPStatusDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ChngParamMltHPPg.PAGE, "HPStatusDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPStatusDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (HPStatusDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_HPStatusDropDown(String inputdata, Properties properties){
new Select (HPStatusDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_HPStatusDropDown(){
return new Select (HPStatusDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_HPStatusDropDown(){
return new Select (HPStatusDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_DefReplenishmentSourceDropDown(String attributeName, String expectedValue){
if(DefReplenishmentSourceDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DefReplenishmentSourceDropDown(WebDriver driver, Properties properties){
if (getElement_DefReplenishmentSourceDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ChngParamMltHPPg.PAGE, "DefReplenishmentSourceDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DefReplenishmentSourceDropDown(driver, properties)==null) return null;
}
DefReplenishmentSourceDropDown.isDisplayed();
return DefReplenishmentSourceDropDown;
}

public WebElement verifyEnabled_DefReplenishmentSourceDropDown(Properties properties) throws Exception {
try{
DefReplenishmentSourceDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DefReplenishmentSourceDropDown.isEnabled()) {
throw new Exception("DefReplenishmentSourceDropDown is not Enabled");
}
return DefReplenishmentSourceDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DefReplenishmentSourceDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ChngParamMltHPPg.PAGE, "DefReplenishmentSourceDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DefReplenishmentSourceDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (DefReplenishmentSourceDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_DefReplenishmentSourceDropDown(String inputdata, Properties properties){
new Select (DefReplenishmentSourceDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_DefReplenishmentSourceDropDown(){
return new Select (DefReplenishmentSourceDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_DefReplenishmentSourceDropDown(){
return new Select (DefReplenishmentSourceDropDown).getFirstSelectedOption().getAttribute("value");
}

public boolean verifyAttribute_HPPProductRow1CheckBox(String attributeName, String expectedValue){
if(HPPProductRow1CheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPPProductRow1CheckBox(WebDriver driver, Properties properties){
if (getElement_HPPProductRow1CheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ChngParamMltHPPg.PAGE, "HPPProductRow1CheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HPPProductRow1CheckBox(driver, properties)==null) return null;
}
HPPProductRow1CheckBox.isDisplayed();
return HPPProductRow1CheckBox;
}

public WebElement verifyEnabled_HPPProductRow1CheckBox(Properties properties) throws Exception {
try{
HPPProductRow1CheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HPPProductRow1CheckBox.isEnabled()) {
throw new Exception("HPPProductRow1CheckBox is not Enabled");
}
return HPPProductRow1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPPProductRow1CheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ChngParamMltHPPg.PAGE, "HPPProductRow1CheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPPProductRow1CheckBox(Properties properties){
if(!HPPProductRow1CheckBox.isSelected()){
HPPProductRow1CheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_HPPProductRow1CheckBox(Properties properties){
if(HPPProductRow1CheckBox.isSelected()){
HPPProductRow1CheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_HPPProductRow1CheckBox(){
return HPPProductRow1CheckBox.isSelected();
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
ObjectRepository.updateRepository(INV_ChngParamMltHPPg.PAGE, "UpdateButton");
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
return waitForObject(driver, properties, INV_ChngParamMltHPPg.PAGE, "UpdateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ViewChangesButton(Properties properties){
ViewChangesButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewChangesButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ViewChangesButton).click(ViewChangesButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewChangesButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewChangesButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewChangesButton(String attributeName, String expectedValue){
if(ViewChangesButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewChangesButton(WebDriver driver, Properties properties){
if (getElement_ViewChangesButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ChngParamMltHPPg.PAGE, "ViewChangesButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ViewChangesButton(driver, properties)==null) return null;
}
ViewChangesButton.isDisplayed();
return ViewChangesButton;
}

public WebElement verifyEnabled_ViewChangesButton(Properties properties) throws Exception {
try{
ViewChangesButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ViewChangesButton.isEnabled()) {
throw new Exception("ViewChangesButton is not Enabled");
}
return ViewChangesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ViewChangesButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ChngParamMltHPPg.PAGE, "ViewChangesButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelButton(Properties properties){
CancelButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CancelButton).click(CancelButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelButton(String attributeName, String expectedValue){
if(CancelButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelButton(WebDriver driver, Properties properties){
if (getElement_CancelButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ChngParamMltHPPg.PAGE, "CancelButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CancelButton(driver, properties)==null) return null;
}
CancelButton.isDisplayed();
return CancelButton;
}

public WebElement verifyEnabled_CancelButton(Properties properties) throws Exception {
try{
CancelButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CancelButton.isEnabled()) {
throw new Exception("CancelButton is not Enabled");
}
return CancelButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CancelButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ChngParamMltHPPg.PAGE, "CancelButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_ChngParamMltHPPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ChngParamMltHPPg [HPListTableWebElement]";
if (verifyPresent_HPListTableWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ChngParamMltHPPg [SelectAllButton]";
if (verifyPresent_SelectAllButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ChngParamMltHPPg [HPRow1CheckBox]";
if (verifyPresent_HPRow1CheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ChngParamMltHPPg [HPTypeDropDown]";
if (verifyPresent_HPTypeDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ChngParamMltHPPg [HPStatusDropDown]";
if (verifyPresent_HPStatusDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ChngParamMltHPPg [DefReplenishmentSourceDropDown]";
if (verifyPresent_DefReplenishmentSourceDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ChngParamMltHPPg [HPPProductRow1CheckBox]";
if (verifyPresent_HPPProductRow1CheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ChngParamMltHPPg [UpdateButton]";
if (verifyPresent_UpdateButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ChngParamMltHPPg [ViewChangesButton]";
if (verifyPresent_ViewChangesButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ChngParamMltHPPg [CancelButton]";
if (verifyPresent_CancelButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
