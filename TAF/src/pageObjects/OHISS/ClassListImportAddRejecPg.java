package pageObjects.OHISS;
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

public class ClassListImportAddRejecPg extends  pageObjects.BasePage {

public static final String PAGE = "OHISS.ClassListImportAddRejecPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_OHISS.json";

@SearchWith (inPage = ClassListImportAddRejecPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddButton")
private WebElement AddButton;

@SearchWith (inPage = ClassListImportAddRejecPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RejectButton")
private WebElement RejectButton;

@SearchWith (inPage = ClassListImportAddRejecPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UpdateButton")
private WebElement UpdateButton;

@SearchWith (inPage = ClassListImportAddRejecPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectAllCheckBox")
private WebElement SelectAllCheckBox;

@SearchWith (inPage = ClassListImportAddRejecPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PanoramaIdLabel")
private WebElement PanoramaIdLabel;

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
ObjectRepository.updateRepository(ClassListImportAddRejecPg.PAGE, "AddButton");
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
return waitForObject(driver, properties, ClassListImportAddRejecPg.PAGE, "AddButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RejectButton(Properties properties){
RejectButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RejectButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RejectButton).click(RejectButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RejectButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RejectButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RejectButton(String attributeName, String expectedValue){
if(RejectButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RejectButton(WebDriver driver, Properties properties){
if (getElement_RejectButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClassListImportAddRejecPg.PAGE, "RejectButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RejectButton(driver, properties)==null) return null;
}
RejectButton.isDisplayed();
return RejectButton;
}

public WebElement verifyEnabled_RejectButton(Properties properties) throws Exception {
try{
RejectButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RejectButton.isEnabled()) {
throw new Exception("RejectButton is not Enabled");
}
return RejectButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RejectButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClassListImportAddRejecPg.PAGE, "RejectButton");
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
ObjectRepository.updateRepository(ClassListImportAddRejecPg.PAGE, "UpdateButton");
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
return waitForObject(driver, properties, ClassListImportAddRejecPg.PAGE, "UpdateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_SelectAllCheckBox(String attributeName, String expectedValue){
if(SelectAllCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectAllCheckBox(WebDriver driver, Properties properties){
if (getElement_SelectAllCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClassListImportAddRejecPg.PAGE, "SelectAllCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectAllCheckBox(driver, properties)==null) return null;
}
SelectAllCheckBox.isDisplayed();
return SelectAllCheckBox;
}

public WebElement verifyEnabled_SelectAllCheckBox(Properties properties) throws Exception {
try{
SelectAllCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectAllCheckBox.isEnabled()) {
throw new Exception("SelectAllCheckBox is not Enabled");
}
return SelectAllCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectAllCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClassListImportAddRejecPg.PAGE, "SelectAllCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_SelectAllCheckBox(Properties properties){
if(!SelectAllCheckBox.isSelected()){
SelectAllCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_SelectAllCheckBox(Properties properties){
if(SelectAllCheckBox.isSelected()){
SelectAllCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_SelectAllCheckBox(){
return SelectAllCheckBox.isSelected();
}

public void click_PanoramaIdLabel(Properties properties){
PanoramaIdLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaIdLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaIdLabel).click(PanoramaIdLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PanoramaIdLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PanoramaIdLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PanoramaIdLabel(){
return PanoramaIdLabel.getText();
}

public void assertText_PanoramaIdLabel(String expectedValue){
Assert.assertEquals(expectedValue, PanoramaIdLabel.getText());
}

public boolean verifyText_PanoramaIdLabel(String expectedValue){
if(PanoramaIdLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PanoramaIdLabel(String attributeName, String expectedValue){
if(PanoramaIdLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PanoramaIdLabel(WebDriver driver, Properties properties){
if (getElement_PanoramaIdLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClassListImportAddRejecPg.PAGE, "PanoramaIdLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PanoramaIdLabel(driver, properties)==null) return null;
}
PanoramaIdLabel.isDisplayed();
return PanoramaIdLabel;
}

public WebElement verifyEnabled_PanoramaIdLabel(Properties properties) throws Exception {
try{
PanoramaIdLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PanoramaIdLabel.isEnabled()) {
throw new Exception("PanoramaIdLabel is not Enabled");
}
return PanoramaIdLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PanoramaIdLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClassListImportAddRejecPg.PAGE, "PanoramaIdLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PanoramaIdLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PanoramaIdLabel).perform();
PanoramaIdLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "ClassListImportAddRejecPg [AddButton]";
if (verifyPresent_AddButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClassListImportAddRejecPg [RejectButton]";
if (verifyPresent_RejectButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClassListImportAddRejecPg [UpdateButton]";
if (verifyPresent_UpdateButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClassListImportAddRejecPg [SelectAllCheckBox]";
if (verifyPresent_SelectAllCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClassListImportAddRejecPg [PanoramaIdLabel]";
if (verifyPresent_PanoramaIdLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
