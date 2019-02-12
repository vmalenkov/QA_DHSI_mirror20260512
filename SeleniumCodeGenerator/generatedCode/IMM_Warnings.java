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

public class IMM_Warnings extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.IMM_Warnings";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = IMM_Warnings.PAGE, locatorsFile = ObjectRepositoryJSON, name = "WarningsLabel")
private WebElement WarningsLabel;
private String defaultvalue_WarningsLabel = "Client Warnings";
public String defaultvalue_WarningsLabel (){
return defaultvalue_WarningsLabel;
}


@SearchWith (inPage = IMM_Warnings.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddButton")
private WebElement AddButton;

@SearchWith (inPage = IMM_Warnings.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddWarningWindowLabel")
private WebElement AddWarningWindowLabel;
private String defaultvalue_AddWarningWindowLabel = "Add Client Warning";
public String defaultvalue_AddWarningWindowLabel (){
return defaultvalue_AddWarningWindowLabel;
}


@SearchWith (inPage = IMM_Warnings.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MessageTextBox")
private WebElement MessageTextBox;

@SearchWith (inPage = IMM_Warnings.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ApplyButton")
private WebElement ApplyButton;

@SearchWith (inPage = IMM_Warnings.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectRadioButton")
private WebElement SelectRadioButton;

@SearchWith (inPage = IMM_Warnings.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveButton")
private WebElement SaveButton;

@SearchWith (inPage = IMM_Warnings.PAGE, locatorsFile = ObjectRepositoryJSON, name = "WarningSavedLabel")
private WebElement WarningSavedLabel;
private String defaultvalue_WarningSavedLabel = "Client Warnings was successfully updated.";
public String defaultvalue_WarningSavedLabel (){
return defaultvalue_WarningSavedLabel;
}


public void click_WarningsLabel(Properties properties){
WarningsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WarningsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WarningsLabel).click(WarningsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WarningsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", WarningsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_WarningsLabel(WebDriver driver, Properties properties){
if (getElement_WarningsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Warnings.PAGE, "WarningsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_WarningsLabel(driver, properties)==null) return null;
}
WarningsLabel.isDisplayed();
return WarningsLabel;
}

public WebElement verifyEnabled_WarningsLabel(Properties properties) throws Exception {
try{
WarningsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!WarningsLabel.isEnabled()) {
throw new Exception("WarningsLabel is not Enabled");
}
return WarningsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_WarningsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Warnings.PAGE, "WarningsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_WarningsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WarningsLabel).perform();
WarningsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddButton(Properties properties){
AddButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddButton).click(AddButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddButton(String attributeName, String expectedValue){
if(AddButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddButton(WebDriver driver, Properties properties){
if (getElement_AddButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Warnings.PAGE, "AddButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddButton(driver, properties)==null) return null;
}
AddButton.isDisplayed();
return AddButton;
}

public WebElement verifyEnabled_AddButton(Properties properties) throws Exception {
try{
AddButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddButton.isEnabled()) {
throw new Exception("AddButton is not Enabled");
}
return AddButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Warnings.PAGE, "AddButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddWarningWindowLabel(Properties properties){
AddWarningWindowLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddWarningWindowLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddWarningWindowLabel).click(AddWarningWindowLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddWarningWindowLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddWarningWindowLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_AddWarningWindowLabel(WebDriver driver, Properties properties){
if (getElement_AddWarningWindowLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Warnings.PAGE, "AddWarningWindowLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddWarningWindowLabel(driver, properties)==null) return null;
}
AddWarningWindowLabel.isDisplayed();
return AddWarningWindowLabel;
}

public WebElement verifyEnabled_AddWarningWindowLabel(Properties properties) throws Exception {
try{
AddWarningWindowLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddWarningWindowLabel.isEnabled()) {
throw new Exception("AddWarningWindowLabel is not Enabled");
}
return AddWarningWindowLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddWarningWindowLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Warnings.PAGE, "AddWarningWindowLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddWarningWindowLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddWarningWindowLabel).perform();
AddWarningWindowLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_MessageTextBox(String expectedValue, long millis) throws Exception {
MessageTextBox.clear();
if(expectedValue.trim().length()>0){
MessageTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_MessageTextBox(Properties properties){
MessageTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MessageTextBox(Properties properties){
MessageTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_MessageTextBox(WebDriver driver, Properties properties){
if (getElement_MessageTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Warnings.PAGE, "MessageTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MessageTextBox(driver, properties)==null) return null;
}
MessageTextBox.isDisplayed();
return MessageTextBox;
}

public WebElement verifyEnabled_MessageTextBox(Properties properties) throws Exception {
try{
MessageTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MessageTextBox.isEnabled()) {
throw new Exception("MessageTextBox is not Enabled");
}
return MessageTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MessageTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Warnings.PAGE, "MessageTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MessageTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MessageTextBox).perform();
MessageTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyButton(Properties properties){
ApplyButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ApplyButton).click(ApplyButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ApplyButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ApplyButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ApplyButton(String attributeName, String expectedValue){
if(ApplyButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ApplyButton(WebDriver driver, Properties properties){
if (getElement_ApplyButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Warnings.PAGE, "ApplyButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ApplyButton(driver, properties)==null) return null;
}
ApplyButton.isDisplayed();
return ApplyButton;
}

public WebElement verifyEnabled_ApplyButton(Properties properties) throws Exception {
try{
ApplyButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ApplyButton.isEnabled()) {
throw new Exception("ApplyButton is not Enabled");
}
return ApplyButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ApplyButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Warnings.PAGE, "ApplyButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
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

public WebElement verifyPresent_SelectRadioButton(WebDriver driver, Properties properties){
if (getElement_SelectRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Warnings.PAGE, "SelectRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectRadioButton(driver, properties)==null) return null;
}
SelectRadioButton.isDisplayed();
return SelectRadioButton;
}

public WebElement verifyEnabled_SelectRadioButton(Properties properties) throws Exception {
try{
SelectRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectRadioButton.isEnabled()) {
throw new Exception("SelectRadioButton is not Enabled");
}
return SelectRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Warnings.PAGE, "SelectRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectRadioButton(Properties properties){
if(!SelectRadioButton.isSelected()){
SelectRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectRadioButton(){
return SelectRadioButton.isSelected();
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
ObjectRepository.updateRepository(IMM_Warnings.PAGE, "SaveButton");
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
return waitForObject(driver, properties, IMM_Warnings.PAGE, "SaveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_WarningSavedLabel(Properties properties){
WarningSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WarningSavedLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WarningSavedLabel).click(WarningSavedLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WarningSavedLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", WarningSavedLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_WarningSavedLabel(WebDriver driver, Properties properties){
if (getElement_WarningSavedLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Warnings.PAGE, "WarningSavedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_WarningSavedLabel(driver, properties)==null) return null;
}
WarningSavedLabel.isDisplayed();
return WarningSavedLabel;
}

public WebElement verifyEnabled_WarningSavedLabel(Properties properties) throws Exception {
try{
WarningSavedLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!WarningSavedLabel.isEnabled()) {
throw new Exception("WarningSavedLabel is not Enabled");
}
return WarningSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_WarningSavedLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Warnings.PAGE, "WarningSavedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_WarningSavedLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WarningSavedLabel).perform();
WarningSavedLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "IMM_Warnings [WarningsLabel]";
if (verifyPresent_WarningsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Warnings [AddButton]";
if (verifyPresent_AddButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Warnings [AddWarningWindowLabel]";
if (verifyPresent_AddWarningWindowLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Warnings [MessageTextBox]";
if (verifyPresent_MessageTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Warnings [ApplyButton]";
if (verifyPresent_ApplyButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Warnings [SelectRadioButton]";
if (verifyPresent_SelectRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Warnings [SaveButton]";
if (verifyPresent_SaveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Warnings [WarningSavedLabel]";
if (verifyPresent_WarningSavedLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
