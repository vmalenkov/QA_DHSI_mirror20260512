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
public class IMM_Warnings extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='layout-toolbar-title']")
private WebElement WarningsLabel;
private String defaultvalue_WarningsLabel = "Client Warnings";
public String defaultvalue_WarningsLabel (){
return defaultvalue_WarningsLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='clientWarningsForm:clientWarningsTableDataTable:clientWarningsTableFactoryAddButton:btnAdd']")
private WebElement AddButton;

@FindBy(how=How.XPATH, using=".//*[@id='clientWarningsForm:clientWarningsTableDataTable:clientWarningsTableFactory:factoryToolbarTop']/div[1]/span/div")
private WebElement AddWarningWindowLabel;
private String defaultvalue_AddWarningWindowLabel = "Add Client Warning";
public String defaultvalue_AddWarningWindowLabel (){
return defaultvalue_AddWarningWindowLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='clientWarningsForm:clientWarningsTableDataTable:clientWarningsTableFactory:messageId:inputTextarea']")
private WebElement MessageTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='clientWarningsForm:clientWarningsTableDataTable:clientWarningsTableFactory:Bottom_btnApplyAdd']")
private WebElement ApplyButton;

@FindBy(how=How.XPATH, using=".//*[@id='clientWarningsForm:clientWarningsTableDataTable:dataTable_data']/tr/td[1]/div/div[2]/span")
private WebElement SelectRadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='actionMenuSubmit:commandButtonId']")
private WebElement SaveButton;

@FindBy(how=How.XPATH, using=".//*[@id='infoMessage_container']/div/div/div[2]/span")
private WebElement WarningSavedLabel;
private String defaultvalue_WarningSavedLabel = "Client Warnings was successfully updated.";
public String defaultvalue_WarningSavedLabel (){
return defaultvalue_WarningSavedLabel;
}


public void click_WarningsLabel(){
WarningsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_WarningsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(WarningsLabel).click(WarningsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_WarningsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", WarningsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_WarningsLabel(){
return WarningsLabel.getText();
}

public void assertText_WarningsLabel(String expectedValue){
Assert.assertEquals(expectedValue, WarningsLabel.getText());
}

public boolean verifyText_WarningsLabel(String expectedValue){
if(WarningsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_WarningsLabel(String attributeName, String expectedValue){
if(WarningsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_WarningsLabel(){
try{
WarningsLabel.isDisplayed();
return WarningsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_WarningsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(WarningsLabel).perform();
WarningsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddButton(){
AddButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddButton).click(AddButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddButton(String attributeName, String expectedValue){
if(AddButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddButton(){
try{
AddButton.isDisplayed();
return AddButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddWarningWindowLabel(){
AddWarningWindowLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddWarningWindowLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddWarningWindowLabel).click(AddWarningWindowLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddWarningWindowLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddWarningWindowLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_AddWarningWindowLabel(){
return AddWarningWindowLabel.getText();
}

public void assertText_AddWarningWindowLabel(String expectedValue){
Assert.assertEquals(expectedValue, AddWarningWindowLabel.getText());
}

public boolean verifyText_AddWarningWindowLabel(String expectedValue){
if(AddWarningWindowLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddWarningWindowLabel(String attributeName, String expectedValue){
if(AddWarningWindowLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddWarningWindowLabel(){
try{
AddWarningWindowLabel.isDisplayed();
return AddWarningWindowLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddWarningWindowLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddWarningWindowLabel).perform();
AddWarningWindowLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_MessageTextBox(String expectedValue, long millis) throws Exception {
MessageTextBox.clear();
if(expectedValue.trim().length()>0){
MessageTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_MessageTextBox(){
MessageTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_MessageTextBox(){
MessageTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_MessageTextBox(){
return MessageTextBox.getAttribute("value");
}

public void assertText_MessageTextBox(String expectedValue){
Assert.assertEquals(expectedValue, MessageTextBox.getText());
}

public boolean verifyText_MessageTextBox(String expectedValue){
if(MessageTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MessageTextBox(String attributeName, String expectedValue){
if(MessageTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MessageTextBox(){
try{
MessageTextBox.isDisplayed();
return MessageTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MessageTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(MessageTextBox).perform();
MessageTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyButton(){
ApplyButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ApplyButton).click(ApplyButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ApplyButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApplyButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApplyButton(String attributeName, String expectedValue){
if(ApplyButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApplyButton(){
try{
ApplyButton.isDisplayed();
return ApplyButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SelectRadioButton(String attributeName, String expectedValue){
if(SelectRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectRadioButton(){
try{
SelectRadioButton.isDisplayed();
return SelectRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectRadioButton(){
if(!SelectRadioButton.isSelected()){
SelectRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectRadioButton(){
return SelectRadioButton.isSelected();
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

public void click_WarningSavedLabel(){
WarningSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_WarningSavedLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(WarningSavedLabel).click(WarningSavedLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_WarningSavedLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", WarningSavedLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_WarningSavedLabel(){
return WarningSavedLabel.getText();
}

public void assertText_WarningSavedLabel(String expectedValue){
Assert.assertEquals(expectedValue, WarningSavedLabel.getText());
}

public boolean verifyText_WarningSavedLabel(String expectedValue){
if(WarningSavedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_WarningSavedLabel(String attributeName, String expectedValue){
if(WarningSavedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_WarningSavedLabel(){
try{
WarningSavedLabel.isDisplayed();
return WarningSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_WarningSavedLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(WarningSavedLabel).perform();
WarningSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

}
