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

public class INV_HPPSearchPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_HPPSearchPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_HPPSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PageTitleLabel")
private WebElement PageTitleLabel;

@SearchWith (inPage = INV_HPPSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPTypeDropDown")
private WebElement HPTypeDropDown;

@SearchWith (inPage = INV_HPPSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPDescriptionTextBox")
private WebElement HPDescriptionTextBox;

@SearchWith (inPage = INV_HPPSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstRowSelectCheckBox")
private WebElement FirstRowSelectCheckBox;

@SearchWith (inPage = INV_HPPSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddHPButton")
private WebElement AddHPButton;

@SearchWith (inPage = INV_HPPSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OverrideHPSecurityCheckBox")
private WebElement OverrideHPSecurityCheckBox;

@SearchWith (inPage = INV_HPPSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchButton")
private WebElement SearchButton;

@SearchWith (inPage = INV_HPPSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClearButton")
private WebElement ClearButton;

@SearchWith (inPage = INV_HPPSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectAllButton")
private WebElement SelectAllButton;

@SearchWith (inPage = INV_HPPSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ChangeParamForMultHPsButton")
private WebElement ChangeParamForMultHPsButton;

@SearchWith (inPage = INV_HPPSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ErrorMsgsLabel")
private WebElement ErrorMsgsLabel;

@SearchWith (inPage = INV_HPPSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchResultsTableBodyWebElement")
private WebElement SearchResultsTableBodyWebElement;

@SearchWith (inPage = INV_HPPSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SearchResultsFirstRowDescWebElement")
private WebElement SearchResultsFirstRowDescWebElement;

@SearchWith (inPage = INV_HPPSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UpdateButton")
private WebElement UpdateButton;

@SearchWith (inPage = INV_HPPSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPDescriptionWebElement")
private WebElement HPDescriptionWebElement;

@SearchWith (inPage = INV_HPPSearchPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HPStatusDropDown")
private WebElement HPStatusDropDown;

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

public boolean verifyAttribute_HPTypeDropDown(String attributeName, String expectedValue){
if(HPTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPTypeDropDown(){
if (getElement_HPTypeDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HPTypeDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HPTypeDropDown()==null) return null;
}
HPTypeDropDown.isDisplayed();
return HPTypeDropDown;
}

public WebElement verifyEnabled_HPTypeDropDown() throws Exception {
try{
HPTypeDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HPTypeDropDown.isEnabled()) {
throw new Exception("HPTypeDropDown is not Enabled");
}
return HPTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPTypeDropDown(){
try{
return waitForObject(this.PAGE, "HPTypeDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPTypeDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (HPTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_HPTypeDropDown(String inputdata){
new Select (HPTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_HPTypeDropDown(){
return new Select (HPTypeDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_HPTypeDropDown(){
return new Select (HPTypeDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_HPDescriptionTextBox(String expectedValue, long millis) throws Exception {
HPDescriptionTextBox.clear();
if(expectedValue.trim().length()>0){
HPDescriptionTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_HPDescriptionTextBox(){
HPDescriptionTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_HPDescriptionTextBox(){
HPDescriptionTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HPDescriptionTextBox(){
return HPDescriptionTextBox.getAttribute("value");
}

public void assertText_HPDescriptionTextBox(String expectedValue){
Assert.assertEquals(expectedValue, HPDescriptionTextBox.getText());
}

public boolean verifyText_HPDescriptionTextBox(String expectedValue){
if(HPDescriptionTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPDescriptionTextBox(String attributeName, String expectedValue){
if(HPDescriptionTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPDescriptionTextBox(){
if (getElement_HPDescriptionTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HPDescriptionTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HPDescriptionTextBox()==null) return null;
}
HPDescriptionTextBox.isDisplayed();
return HPDescriptionTextBox;
}

public WebElement verifyEnabled_HPDescriptionTextBox() throws Exception {
try{
HPDescriptionTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HPDescriptionTextBox.isEnabled()) {
throw new Exception("HPDescriptionTextBox is not Enabled");
}
return HPDescriptionTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPDescriptionTextBox(){
try{
return waitForObject(this.PAGE, "HPDescriptionTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HPDescriptionTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(HPDescriptionTextBox).perform();
HPDescriptionTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_FirstRowSelectCheckBox(String attributeName, String expectedValue){
if(FirstRowSelectCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstRowSelectCheckBox(){
if (getElement_FirstRowSelectCheckBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "FirstRowSelectCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_FirstRowSelectCheckBox()==null) return null;
}
FirstRowSelectCheckBox.isDisplayed();
return FirstRowSelectCheckBox;
}

public WebElement verifyEnabled_FirstRowSelectCheckBox() throws Exception {
try{
FirstRowSelectCheckBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!FirstRowSelectCheckBox.isEnabled()) {
throw new Exception("FirstRowSelectCheckBox is not Enabled");
}
return FirstRowSelectCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstRowSelectCheckBox(){
try{
return waitForObject(this.PAGE, "FirstRowSelectCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_FirstRowSelectCheckBox(){
if(!FirstRowSelectCheckBox.isSelected()){
FirstRowSelectCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_FirstRowSelectCheckBox(){
if(FirstRowSelectCheckBox.isSelected()){
FirstRowSelectCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_FirstRowSelectCheckBox(){
return FirstRowSelectCheckBox.isSelected();
}

public void click_AddHPButton(){
AddHPButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddHPButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddHPButton).click(AddHPButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddHPButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddHPButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddHPButton(String attributeName, String expectedValue){
if(AddHPButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddHPButton(){
if (getElement_AddHPButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AddHPButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AddHPButton()==null) return null;
}
AddHPButton.isDisplayed();
return AddHPButton;
}

public WebElement verifyEnabled_AddHPButton() throws Exception {
try{
AddHPButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AddHPButton.isEnabled()) {
throw new Exception("AddHPButton is not Enabled");
}
return AddHPButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddHPButton(){
try{
return waitForObject(this.PAGE, "AddHPButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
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

public void click_ClearButton(){
ClearButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClearButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ClearButton).click(ClearButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ClearButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClearButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ClearButton(String attributeName, String expectedValue){
if(ClearButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClearButton(){
if (getElement_ClearButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ClearButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ClearButton()==null) return null;
}
ClearButton.isDisplayed();
return ClearButton;
}

public WebElement verifyEnabled_ClearButton() throws Exception {
try{
ClearButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ClearButton.isEnabled()) {
throw new Exception("ClearButton is not Enabled");
}
return ClearButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClearButton(){
try{
return waitForObject(this.PAGE, "ClearButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SelectAllButton(){
SelectAllButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SelectAllButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SelectAllButton).click(SelectAllButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SelectAllButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SelectAllButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SelectAllButton(String attributeName, String expectedValue){
if(SelectAllButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectAllButton(){
if (getElement_SelectAllButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SelectAllButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SelectAllButton()==null) return null;
}
SelectAllButton.isDisplayed();
return SelectAllButton;
}

public WebElement verifyEnabled_SelectAllButton() throws Exception {
try{
SelectAllButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SelectAllButton.isEnabled()) {
throw new Exception("SelectAllButton is not Enabled");
}
return SelectAllButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectAllButton(){
try{
return waitForObject(this.PAGE, "SelectAllButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ChangeParamForMultHPsButton(){
ChangeParamForMultHPsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ChangeParamForMultHPsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ChangeParamForMultHPsButton).click(ChangeParamForMultHPsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ChangeParamForMultHPsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ChangeParamForMultHPsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ChangeParamForMultHPsButton(String attributeName, String expectedValue){
if(ChangeParamForMultHPsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ChangeParamForMultHPsButton(){
if (getElement_ChangeParamForMultHPsButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ChangeParamForMultHPsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ChangeParamForMultHPsButton()==null) return null;
}
ChangeParamForMultHPsButton.isDisplayed();
return ChangeParamForMultHPsButton;
}

public WebElement verifyEnabled_ChangeParamForMultHPsButton() throws Exception {
try{
ChangeParamForMultHPsButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ChangeParamForMultHPsButton.isEnabled()) {
throw new Exception("ChangeParamForMultHPsButton is not Enabled");
}
return ChangeParamForMultHPsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ChangeParamForMultHPsButton(){
try{
return waitForObject(this.PAGE, "ChangeParamForMultHPsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ErrorMsgsLabel(){
ErrorMsgsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ErrorMsgsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ErrorMsgsLabel).click(ErrorMsgsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ErrorMsgsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ErrorMsgsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ErrorMsgsLabel(){
return ErrorMsgsLabel.getText();
}

public void assertText_ErrorMsgsLabel(String expectedValue){
Assert.assertEquals(expectedValue, ErrorMsgsLabel.getText());
}

public boolean verifyText_ErrorMsgsLabel(String expectedValue){
if(ErrorMsgsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ErrorMsgsLabel(String attributeName, String expectedValue){
if(ErrorMsgsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ErrorMsgsLabel(){
if (getElement_ErrorMsgsLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ErrorMsgsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ErrorMsgsLabel()==null) return null;
}
ErrorMsgsLabel.isDisplayed();
return ErrorMsgsLabel;
}

public WebElement verifyEnabled_ErrorMsgsLabel() throws Exception {
try{
ErrorMsgsLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ErrorMsgsLabel.isEnabled()) {
throw new Exception("ErrorMsgsLabel is not Enabled");
}
return ErrorMsgsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ErrorMsgsLabel(){
try{
return waitForObject(this.PAGE, "ErrorMsgsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ErrorMsgsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ErrorMsgsLabel).perform();
ErrorMsgsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SearchResultsTableBodyWebElement(){
SearchResultsTableBodyWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SearchResultsTableBodyWebElement(){
return SearchResultsTableBodyWebElement.getText();
}

public void assertText_SearchResultsTableBodyWebElement(String expectedValue){
Assert.assertEquals(expectedValue, SearchResultsTableBodyWebElement.getText());
}

public boolean verifyText_SearchResultsTableBodyWebElement(String expectedValue){
if(SearchResultsTableBodyWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchResultsTableBodyWebElement(String attributeName, String expectedValue){
if(SearchResultsTableBodyWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchResultsTableBodyWebElement(){
if (getElement_SearchResultsTableBodyWebElement() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SearchResultsTableBodyWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SearchResultsTableBodyWebElement()==null) return null;
}
SearchResultsTableBodyWebElement.isDisplayed();
return SearchResultsTableBodyWebElement;
}

public WebElement verifyEnabled_SearchResultsTableBodyWebElement() throws Exception {
try{
SearchResultsTableBodyWebElement.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SearchResultsTableBodyWebElement.isEnabled()) {
throw new Exception("SearchResultsTableBodyWebElement is not Enabled");
}
return SearchResultsTableBodyWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchResultsTableBodyWebElement(){
try{
return waitForObject(this.PAGE, "SearchResultsTableBodyWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SearchResultsFirstRowDescWebElement(){
SearchResultsFirstRowDescWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SearchResultsFirstRowDescWebElement(){
return SearchResultsFirstRowDescWebElement.getText();
}

public void assertText_SearchResultsFirstRowDescWebElement(String expectedValue){
Assert.assertEquals(expectedValue, SearchResultsFirstRowDescWebElement.getText());
}

public boolean verifyText_SearchResultsFirstRowDescWebElement(String expectedValue){
if(SearchResultsFirstRowDescWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SearchResultsFirstRowDescWebElement(String attributeName, String expectedValue){
if(SearchResultsFirstRowDescWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SearchResultsFirstRowDescWebElement(){
if (getElement_SearchResultsFirstRowDescWebElement() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SearchResultsFirstRowDescWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SearchResultsFirstRowDescWebElement()==null) return null;
}
SearchResultsFirstRowDescWebElement.isDisplayed();
return SearchResultsFirstRowDescWebElement;
}

public WebElement verifyEnabled_SearchResultsFirstRowDescWebElement() throws Exception {
try{
SearchResultsFirstRowDescWebElement.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SearchResultsFirstRowDescWebElement.isEnabled()) {
throw new Exception("SearchResultsFirstRowDescWebElement is not Enabled");
}
return SearchResultsFirstRowDescWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SearchResultsFirstRowDescWebElement(){
try{
return waitForObject(this.PAGE, "SearchResultsFirstRowDescWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_UpdateButton(){
UpdateButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateButton).click(UpdateButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateButton(String attributeName, String expectedValue){
if(UpdateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateButton(){
if (getElement_UpdateButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "UpdateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_UpdateButton()==null) return null;
}
UpdateButton.isDisplayed();
return UpdateButton;
}

public WebElement verifyEnabled_UpdateButton() throws Exception {
try{
UpdateButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!UpdateButton.isEnabled()) {
throw new Exception("UpdateButton is not Enabled");
}
return UpdateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UpdateButton(){
try{
return waitForObject(this.PAGE, "UpdateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_HPDescriptionWebElement(){
HPDescriptionWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_HPDescriptionWebElement(){
return HPDescriptionWebElement.getText();
}

public void assertText_HPDescriptionWebElement(String expectedValue){
Assert.assertEquals(expectedValue, HPDescriptionWebElement.getText());
}

public boolean verifyText_HPDescriptionWebElement(String expectedValue){
if(HPDescriptionWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HPDescriptionWebElement(String attributeName, String expectedValue){
if(HPDescriptionWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPDescriptionWebElement(){
if (getElement_HPDescriptionWebElement() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HPDescriptionWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HPDescriptionWebElement()==null) return null;
}
HPDescriptionWebElement.isDisplayed();
return HPDescriptionWebElement;
}

public WebElement verifyEnabled_HPDescriptionWebElement() throws Exception {
try{
HPDescriptionWebElement.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HPDescriptionWebElement.isEnabled()) {
throw new Exception("HPDescriptionWebElement is not Enabled");
}
return HPDescriptionWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPDescriptionWebElement(){
try{
return waitForObject(this.PAGE, "HPDescriptionWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_HPStatusDropDown(String attributeName, String expectedValue){
if(HPStatusDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HPStatusDropDown(){
if (getElement_HPStatusDropDown() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "HPStatusDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_HPStatusDropDown()==null) return null;
}
HPStatusDropDown.isDisplayed();
return HPStatusDropDown;
}

public WebElement verifyEnabled_HPStatusDropDown() throws Exception {
try{
HPStatusDropDown.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!HPStatusDropDown.isEnabled()) {
throw new Exception("HPStatusDropDown is not Enabled");
}
return HPStatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HPStatusDropDown(){
try{
return waitForObject(this.PAGE, "HPStatusDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HPStatusDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (HPStatusDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_HPStatusDropDown(String inputdata){
new Select (HPStatusDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_HPStatusDropDown(){
return new Select (HPStatusDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_HPStatusDropDown(){
return new Select (HPStatusDropDown).getFirstSelectedOption().getAttribute("value");
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "INV_HPPSearchPg [PageTitleLabel]";
if (verifyPresent_PageTitleLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPSearchPg [HPTypeDropDown]";
if (verifyPresent_HPTypeDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPSearchPg [HPDescriptionTextBox]";
if (verifyPresent_HPDescriptionTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPSearchPg [OverrideHPSecurityCheckBox]";
if (verifyPresent_OverrideHPSecurityCheckBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPSearchPg [SearchButton]";
if (verifyPresent_SearchButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPSearchPg [ClearButton]";
if (verifyPresent_ClearButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPSearchPg [SelectAllButton]";
if (verifyPresent_SelectAllButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPSearchPg [ChangeParamForMultHPsButton]";
if (verifyPresent_ChangeParamForMultHPsButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_HPPSearchPg [HPStatusDropDown]";
if (verifyPresent_HPStatusDropDown() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
