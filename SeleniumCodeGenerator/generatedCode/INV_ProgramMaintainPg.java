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
public class INV_ProgramMaintainPg extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='mpForm:programDetail:ajaxCollapsableSection']/table[1]/tbody/tr/th[contains(.,'Maintain Program')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='mpForm:programDetail:mpProgramName']")
private WebElement ProgramNameTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='mpForm:programDetail:mpProgramCode']")
private WebElement ProgramCodeTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='mpForm:programDetail:programAddressTableUpdateButton']")
private WebElement UpdateAddressButton;

@FindBy(how=How.XPATH, using=".//*[@id='mpForm:programDetail:programAddressTableDeleteButton']")
private WebElement DeleteAddressButton;

@FindBy(how=How.XPATH, using=".//*[@id='mpForm:programDetail:addAddressButton']")
private WebElement AddAddressButton;

@FindBy(how=How.XPATH, using=".//table [@ id='mpForm:programDetail:programAddressTable']/tbody")
private WebElement AddressTableWebElement;

@FindBy(how=How.XPATH, using=".//*[@id='mpForm:saveButton']")
private WebElement SaveButton;

@FindBy(how=How.XPATH, using=".//*[@id='mpForm:cancelButton']")
private WebElement CancelButton;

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

public void fill_ProgramNameTextBox(String expectedValue, long millis) throws Exception {
ProgramNameTextBox.clear();
if(expectedValue.trim().length()>0){
ProgramNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProgramNameTextBox(){
ProgramNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProgramNameTextBox(){
ProgramNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ProgramNameTextBox(){
return ProgramNameTextBox.getAttribute("value");
}

public void assertText_ProgramNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProgramNameTextBox.getText());
}

public boolean verifyText_ProgramNameTextBox(String expectedValue){
if(ProgramNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProgramNameTextBox(String attributeName, String expectedValue){
if(ProgramNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProgramNameTextBox(){
try{
ProgramNameTextBox.isDisplayed();
return ProgramNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProgramNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProgramNameTextBox).perform();
ProgramNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ProgramCodeTextBox(String expectedValue, long millis) throws Exception {
ProgramCodeTextBox.clear();
if(expectedValue.trim().length()>0){
ProgramCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ProgramCodeTextBox(){
ProgramCodeTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ProgramCodeTextBox(){
ProgramCodeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ProgramCodeTextBox(){
return ProgramCodeTextBox.getAttribute("value");
}

public void assertText_ProgramCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ProgramCodeTextBox.getText());
}

public boolean verifyText_ProgramCodeTextBox(String expectedValue){
if(ProgramCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ProgramCodeTextBox(String attributeName, String expectedValue){
if(ProgramCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProgramCodeTextBox(){
try{
ProgramCodeTextBox.isDisplayed();
return ProgramCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ProgramCodeTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ProgramCodeTextBox).perform();
ProgramCodeTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateAddressButton(){
UpdateAddressButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateAddressButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(UpdateAddressButton).click(UpdateAddressButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_UpdateAddressButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", UpdateAddressButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_UpdateAddressButton(String attributeName, String expectedValue){
if(UpdateAddressButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UpdateAddressButton(){
try{
UpdateAddressButton.isDisplayed();
return UpdateAddressButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DeleteAddressButton(){
DeleteAddressButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeleteAddressButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DeleteAddressButton).click(DeleteAddressButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DeleteAddressButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DeleteAddressButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DeleteAddressButton(String attributeName, String expectedValue){
if(DeleteAddressButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DeleteAddressButton(){
try{
DeleteAddressButton.isDisplayed();
return DeleteAddressButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddAddressButton(){
AddAddressButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddAddressButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddAddressButton).click(AddAddressButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddAddressButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddAddressButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddAddressButton(String attributeName, String expectedValue){
if(AddAddressButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddAddressButton(){
try{
AddAddressButton.isDisplayed();
return AddAddressButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddressTableWebElement(){
AddressTableWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_AddressTableWebElement(){
return AddressTableWebElement.getText();
}

public void assertText_AddressTableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, AddressTableWebElement.getText());
}

public boolean verifyText_AddressTableWebElement(String expectedValue){
if(AddressTableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddressTableWebElement(String attributeName, String expectedValue){
if(AddressTableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressTableWebElement(){
try{
AddressTableWebElement.isDisplayed();
return AddressTableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveButton(){
SaveButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveButton).click(SaveButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveButton(String attributeName, String expectedValue){
if(SaveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveButton(){
try{
SaveButton.isDisplayed();
return SaveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CancelButton(){
CancelButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(CancelButton).click(CancelButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_CancelButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CancelButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CancelButton(String attributeName, String expectedValue){
if(CancelButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CancelButton(){
try{
CancelButton.isDisplayed();
return CancelButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
