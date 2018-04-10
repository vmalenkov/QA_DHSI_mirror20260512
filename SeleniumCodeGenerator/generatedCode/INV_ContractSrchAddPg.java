package pageObjects.Panorama;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;
import utility.Properties;
public class INV_ContractSrchAddPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='form1']/table[1]/tbody/tr/th[contains(.,'Search or Add Contract')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='form1:newids2105']")
private WebElement SupplierCodeTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form1:supplierNameSearch']")
private WebElement SupplierNameTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='form1:newids2098']")
private WebElement SupplierTypeDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form1:newids2110']")
private WebElement StatusDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form1:newids2120']")
private WebElement ContractNbDropDown;

@FindBy(how=How.XPATH, using=".//*[@id='form1:newids2138']")
private WebElement SearchButton;

@FindBy(how=How.XPATH, using=".//*[@id='form1:newids2148']")
private WebElement UpdateButton;

@FindBy(how=How.XPATH, using=".//*[@id='form1:resultsDataTable:0:newids2152']")
private WebElement SearchResultsRow1CheckBox;

@FindBy(how=How.XPATH, using=".//*[@id='form1:newids2150']")
private WebElement AddContractButton;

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
try{
PageTitleLabel.isDisplayed();
return PageTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PageTitleLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).perform();
PageTitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_SupplierCodeTextBox(String expectedValue, long millis) throws Exception {
SupplierCodeTextBox.clear();
if(expectedValue.trim().length()>0){
SupplierCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SupplierCodeTextBox(){
SupplierCodeTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SupplierCodeTextBox(){
SupplierCodeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_SupplierCodeTextBox(){
try{
SupplierCodeTextBox.isDisplayed();
return SupplierCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SupplierCodeTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SupplierCodeTextBox).perform();
SupplierCodeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_SupplierNameTextBox(String expectedValue, long millis) throws Exception {
SupplierNameTextBox.clear();
if(expectedValue.trim().length()>0){
SupplierNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SupplierNameTextBox(){
SupplierNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SupplierNameTextBox(){
SupplierNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_SupplierNameTextBox(){
try{
SupplierNameTextBox.isDisplayed();
return SupplierNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SupplierNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SupplierNameTextBox).perform();
SupplierNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SupplierTypeDropDown(String attributeName, String expectedValue){
if(SupplierTypeDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SupplierTypeDropDown(){
try{
SupplierTypeDropDown.isDisplayed();
return SupplierTypeDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SupplierTypeDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (SupplierTypeDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_SupplierTypeDropDown(String inputdata){
new Select (SupplierTypeDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_StatusDropDown(){
try{
StatusDropDown.isDisplayed();
return StatusDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_StatusDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (StatusDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_StatusDropDown(String inputdata){
new Select (StatusDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ContractNbDropDown(){
try{
ContractNbDropDown.isDisplayed();
return ContractNbDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ContractNbDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ContractNbDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ContractNbDropDown(String inputdata){
new Select (ContractNbDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ContractNbDropDown(){
return new Select (ContractNbDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ContractNbDropDown(){
return new Select (ContractNbDropDown).getFirstSelectedOption().getAttribute("value");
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
try{
SearchButton.isDisplayed();
return SearchButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
UpdateButton.isDisplayed();
return UpdateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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

public WebElement verifyPresent_SearchResultsRow1CheckBox(){
try{
SearchResultsRow1CheckBox.isDisplayed();
return SearchResultsRow1CheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SearchResultsRow1CheckBox(){
if(!SearchResultsRow1CheckBox.isSelected()){
SearchResultsRow1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_SearchResultsRow1CheckBox(){
if(SearchResultsRow1CheckBox.isSelected()){
SearchResultsRow1CheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SearchResultsRow1CheckBox(){
return SearchResultsRow1CheckBox.isSelected();
}

public void click_AddContractButton(){
AddContractButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddContractButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddContractButton).click(AddContractButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddContractButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddContractButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddContractButton(String attributeName, String expectedValue){
if(AddContractButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddContractButton(){
try{
AddContractButton.isDisplayed();
return AddContractButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
