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

public class ClassListImportPg extends  pageObjects.BasePage {

public static final String PAGE = "OHISS.ClassListImportPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_OHISS.json";

@SearchWith (inPage = ClassListImportPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ChooseFileButton")
private WebElement ChooseFileButton;

@SearchWith (inPage = ClassListImportPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ChooseFileTextBox")
private WebElement ChooseFileTextBox;

@SearchWith (inPage = ClassListImportPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImportButton")
private WebElement ImportButton;

@SearchWith (inPage = ClassListImportPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImportRadioButton")
private WebElement ImportRadioButton;

@SearchWith (inPage = ClassListImportPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ImportRadioButtonLabel")
private WebElement ImportRadioButtonLabel;

@SearchWith (inPage = ClassListImportPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ExistingFacilitiesInfoLabel")
private WebElement ExistingFacilitiesInfoLabel;

@SearchWith (inPage = ClassListImportPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContinueButton")
private WebElement ContinueButton;

@SearchWith (inPage = ClassListImportPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SuccessfulInfoLabel")
private WebElement SuccessfulInfoLabel;

public void click_ChooseFileButton(Properties properties){
ChooseFileButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChooseFileButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ChooseFileButton).click(ChooseFileButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChooseFileButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ChooseFileButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ChooseFileButton(String attributeName, String expectedValue){
if(ChooseFileButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ChooseFileButton(WebDriver driver, Properties properties){
if (getElement_ChooseFileButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClassListImportPg.PAGE, "ChooseFileButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ChooseFileButton(driver, properties)==null) return null;
}
ChooseFileButton.isDisplayed();
return ChooseFileButton;
}

public WebElement verifyEnabled_ChooseFileButton(Properties properties) throws Exception {
try{
ChooseFileButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ChooseFileButton.isEnabled()) {
throw new Exception("ChooseFileButton is not Enabled");
}
return ChooseFileButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ChooseFileButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClassListImportPg.PAGE, "ChooseFileButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_ChooseFileTextBox(String expectedValue, long millis) throws Exception {
ChooseFileTextBox.clear();
if(expectedValue.trim().length()>0){
ChooseFileTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ChooseFileTextBox(Properties properties){
ChooseFileTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChooseFileTextBox(Properties properties){
ChooseFileTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ChooseFileTextBox(){
return ChooseFileTextBox.getAttribute("value");
}

public void assertText_ChooseFileTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ChooseFileTextBox.getText());
}

public boolean verifyText_ChooseFileTextBox(String expectedValue){
if(ChooseFileTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ChooseFileTextBox(String attributeName, String expectedValue){
if(ChooseFileTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ChooseFileTextBox(WebDriver driver, Properties properties){
if (getElement_ChooseFileTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClassListImportPg.PAGE, "ChooseFileTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ChooseFileTextBox(driver, properties)==null) return null;
}
ChooseFileTextBox.isDisplayed();
return ChooseFileTextBox;
}

public WebElement verifyEnabled_ChooseFileTextBox(Properties properties) throws Exception {
try{
ChooseFileTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ChooseFileTextBox.isEnabled()) {
throw new Exception("ChooseFileTextBox is not Enabled");
}
return ChooseFileTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ChooseFileTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClassListImportPg.PAGE, "ChooseFileTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ChooseFileTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ChooseFileTextBox).perform();
ChooseFileTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImportButton(Properties properties){
ImportButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImportButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImportButton).click(ImportButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImportButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImportButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ImportButton(String attributeName, String expectedValue){
if(ImportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImportButton(WebDriver driver, Properties properties){
if (getElement_ImportButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClassListImportPg.PAGE, "ImportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImportButton(driver, properties)==null) return null;
}
ImportButton.isDisplayed();
return ImportButton;
}

public WebElement verifyEnabled_ImportButton(Properties properties) throws Exception {
try{
ImportButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImportButton.isEnabled()) {
throw new Exception("ImportButton is not Enabled");
}
return ImportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImportButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClassListImportPg.PAGE, "ImportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_ImportRadioButton(String attributeName, String expectedValue){
if(ImportRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImportRadioButton(WebDriver driver, Properties properties){
if (getElement_ImportRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClassListImportPg.PAGE, "ImportRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImportRadioButton(driver, properties)==null) return null;
}
ImportRadioButton.isDisplayed();
return ImportRadioButton;
}

public WebElement verifyEnabled_ImportRadioButton(Properties properties) throws Exception {
try{
ImportRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImportRadioButton.isEnabled()) {
throw new Exception("ImportRadioButton is not Enabled");
}
return ImportRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImportRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClassListImportPg.PAGE, "ImportRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ImportRadioButton(Properties properties){
if(!ImportRadioButton.isSelected()){
ImportRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ImportRadioButton(){
return ImportRadioButton.isSelected();
}

public void click_ImportRadioButtonLabel(Properties properties){
ImportRadioButtonLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImportRadioButtonLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImportRadioButtonLabel).click(ImportRadioButtonLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ImportRadioButtonLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImportRadioButtonLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ImportRadioButtonLabel(){
return ImportRadioButtonLabel.getText();
}

public void assertText_ImportRadioButtonLabel(String expectedValue){
Assert.assertEquals(expectedValue, ImportRadioButtonLabel.getText());
}

public boolean verifyText_ImportRadioButtonLabel(String expectedValue){
if(ImportRadioButtonLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImportRadioButtonLabel(String attributeName, String expectedValue){
if(ImportRadioButtonLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImportRadioButtonLabel(WebDriver driver, Properties properties){
if (getElement_ImportRadioButtonLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClassListImportPg.PAGE, "ImportRadioButtonLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ImportRadioButtonLabel(driver, properties)==null) return null;
}
ImportRadioButtonLabel.isDisplayed();
return ImportRadioButtonLabel;
}

public WebElement verifyEnabled_ImportRadioButtonLabel(Properties properties) throws Exception {
try{
ImportRadioButtonLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ImportRadioButtonLabel.isEnabled()) {
throw new Exception("ImportRadioButtonLabel is not Enabled");
}
return ImportRadioButtonLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ImportRadioButtonLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClassListImportPg.PAGE, "ImportRadioButtonLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImportRadioButtonLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ImportRadioButtonLabel).perform();
ImportRadioButtonLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExistingFacilitiesInfoLabel(Properties properties){
ExistingFacilitiesInfoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExistingFacilitiesInfoLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ExistingFacilitiesInfoLabel).click(ExistingFacilitiesInfoLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ExistingFacilitiesInfoLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ExistingFacilitiesInfoLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ExistingFacilitiesInfoLabel(){
return ExistingFacilitiesInfoLabel.getText();
}

public void assertText_ExistingFacilitiesInfoLabel(String expectedValue){
Assert.assertEquals(expectedValue, ExistingFacilitiesInfoLabel.getText());
}

public boolean verifyText_ExistingFacilitiesInfoLabel(String expectedValue){
if(ExistingFacilitiesInfoLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ExistingFacilitiesInfoLabel(String attributeName, String expectedValue){
if(ExistingFacilitiesInfoLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExistingFacilitiesInfoLabel(WebDriver driver, Properties properties){
if (getElement_ExistingFacilitiesInfoLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClassListImportPg.PAGE, "ExistingFacilitiesInfoLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ExistingFacilitiesInfoLabel(driver, properties)==null) return null;
}
ExistingFacilitiesInfoLabel.isDisplayed();
return ExistingFacilitiesInfoLabel;
}

public WebElement verifyEnabled_ExistingFacilitiesInfoLabel(Properties properties) throws Exception {
try{
ExistingFacilitiesInfoLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ExistingFacilitiesInfoLabel.isEnabled()) {
throw new Exception("ExistingFacilitiesInfoLabel is not Enabled");
}
return ExistingFacilitiesInfoLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ExistingFacilitiesInfoLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClassListImportPg.PAGE, "ExistingFacilitiesInfoLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ExistingFacilitiesInfoLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ExistingFacilitiesInfoLabel).perform();
ExistingFacilitiesInfoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinueButton(Properties properties){
ContinueButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinueButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContinueButton).click(ContinueButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContinueButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ContinueButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ContinueButton(String attributeName, String expectedValue){
if(ContinueButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContinueButton(WebDriver driver, Properties properties){
if (getElement_ContinueButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClassListImportPg.PAGE, "ContinueButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContinueButton(driver, properties)==null) return null;
}
ContinueButton.isDisplayed();
return ContinueButton;
}

public WebElement verifyEnabled_ContinueButton(Properties properties) throws Exception {
try{
ContinueButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContinueButton.isEnabled()) {
throw new Exception("ContinueButton is not Enabled");
}
return ContinueButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContinueButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClassListImportPg.PAGE, "ContinueButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SuccessfulInfoLabel(Properties properties){
SuccessfulInfoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SuccessfulInfoLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SuccessfulInfoLabel).click(SuccessfulInfoLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SuccessfulInfoLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SuccessfulInfoLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SuccessfulInfoLabel(){
return SuccessfulInfoLabel.getText();
}

public void assertText_SuccessfulInfoLabel(String expectedValue){
Assert.assertEquals(expectedValue, SuccessfulInfoLabel.getText());
}

public boolean verifyText_SuccessfulInfoLabel(String expectedValue){
if(SuccessfulInfoLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SuccessfulInfoLabel(String attributeName, String expectedValue){
if(SuccessfulInfoLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SuccessfulInfoLabel(WebDriver driver, Properties properties){
if (getElement_SuccessfulInfoLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(ClassListImportPg.PAGE, "SuccessfulInfoLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SuccessfulInfoLabel(driver, properties)==null) return null;
}
SuccessfulInfoLabel.isDisplayed();
return SuccessfulInfoLabel;
}

public WebElement verifyEnabled_SuccessfulInfoLabel(Properties properties) throws Exception {
try{
SuccessfulInfoLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SuccessfulInfoLabel.isEnabled()) {
throw new Exception("SuccessfulInfoLabel is not Enabled");
}
return SuccessfulInfoLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SuccessfulInfoLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, ClassListImportPg.PAGE, "SuccessfulInfoLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SuccessfulInfoLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SuccessfulInfoLabel).perform();
SuccessfulInfoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "ClassListImportPg [ChooseFileButton]";
if (verifyPresent_ChooseFileButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClassListImportPg [ChooseFileTextBox]";
if (verifyPresent_ChooseFileTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "ClassListImportPg [ImportButton]";
if (verifyPresent_ImportButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
