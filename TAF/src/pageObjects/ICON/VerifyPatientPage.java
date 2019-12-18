package pageObjects.ICON;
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

public class VerifyPatientPage extends  pageObjects.BasePage {

public static final String PAGE = "ICON.VerifyPatientPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_icon.json";

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientHCNTextBox")
private WebElement PatientHCNTextBox;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientHCNCodeTextBox")
private WebElement PatientHCNCodeTextBox;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientOIIDTextBox")
private WebElement PatientOIIDTextBox;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubmitPatientOIIDButton")
private WebElement SubmitPatientOIIDButton;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientSCNTextBox")
private WebElement PatientSCNTextBox;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BelongsToMeButton")
private WebElement BelongsToMeButton;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BelongsToDependantButton")
private WebElement BelongsToDependantButton;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientFirstNameTextBox")
private WebElement PatientFirstNameTextBox;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientLastNameTextBox")
private WebElement PatientLastNameTextBox;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientSexMaleButton")
private WebElement PatientSexMaleButton;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientSexFemaleButton")
private WebElement PatientSexFemaleButton;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientSexOtherButton")
private WebElement PatientSexOtherButton;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientDOBTextBox")
private WebElement PatientDOBTextBox;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientPostalCodeTextBox")
private WebElement PatientPostalCodeTextBox;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DatePickerButton")
private WebElement DatePickerButton;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DatePickerTodayButton")
private WebElement DatePickerTodayButton;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DatePicker2001Button")
private WebElement DatePicker2001Button;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DatePickerMayButton")
private WebElement DatePickerMayButton;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DatePicker22Button")
private WebElement DatePicker22Button;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DatePickerWebElement")
private WebElement DatePickerWebElement;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubmitPatientHCNButton")
private WebElement SubmitPatientHCNButton;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientHCNInputErrorLabel")
private WebElement PatientHCNInputErrorLabel;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientHCNCodeInputErrorLabel")
private WebElement PatientHCNCodeInputErrorLabel;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientDOBInputErrorLabel")
private WebElement PatientDOBInputErrorLabel;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientFirstNameInputErrorLabel")
private WebElement PatientFirstNameInputErrorLabel;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientSCNInputErrorLabel")
private WebElement PatientSCNInputErrorLabel;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientBelongsToInputErrorLabel")
private WebElement PatientBelongsToInputErrorLabel;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientLastNameInputErrorLabel")
private WebElement PatientLastNameInputErrorLabel;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientSexInputErrorLabel")
private WebElement PatientSexInputErrorLabel;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientPostalCodeInputErrorLabel")
private WebElement PatientPostalCodeInputErrorLabel;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientOIIDInputErrorLabel")
private WebElement PatientOIIDInputErrorLabel;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ViewSCNExampleButton")
private WebElement ViewSCNExampleButton;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ViewHCNCodeExampleButton")
private WebElement ViewHCNCodeExampleButton;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LearnMoreButton")
private WebElement LearnMoreButton;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NotificationBodyWebElement")
private WebElement NotificationBodyWebElement;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NotificationOKButton")
private WebElement NotificationOKButton;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NotificationHeaderLabel")
private WebElement NotificationHeaderLabel;

@SearchWith (inPage = VerifyPatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NotificationImgWebElement")
private WebElement NotificationImgWebElement;

public void fill_PatientHCNTextBox(String expectedValue, long millis) throws Exception {
PatientHCNTextBox.clear();
if(expectedValue.trim().length()>0){
PatientHCNTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PatientHCNTextBox(Properties properties){
PatientHCNTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientHCNTextBox(Properties properties){
PatientHCNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PatientHCNTextBox(){
return PatientHCNTextBox.getAttribute("value");
}

public void assertText_PatientHCNTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PatientHCNTextBox.getText());
}

public boolean verifyText_PatientHCNTextBox(String expectedValue){
if(PatientHCNTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PatientHCNTextBox(String attributeName, String expectedValue){
if(PatientHCNTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientHCNTextBox(WebDriver driver, Properties properties){
if (getElement_PatientHCNTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "PatientHCNTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientHCNTextBox(driver, properties)==null) return null;
}
PatientHCNTextBox.isDisplayed();
return PatientHCNTextBox;
}

public WebElement verifyEnabled_PatientHCNTextBox(Properties properties) throws Exception {
try{
PatientHCNTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientHCNTextBox.isEnabled()) {
throw new Exception("PatientHCNTextBox is not Enabled");
}
return PatientHCNTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientHCNTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "PatientHCNTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientHCNTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientHCNTextBox).perform();
PatientHCNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PatientHCNCodeTextBox(String expectedValue, long millis) throws Exception {
PatientHCNCodeTextBox.clear();
if(expectedValue.trim().length()>0){
PatientHCNCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PatientHCNCodeTextBox(Properties properties){
PatientHCNCodeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientHCNCodeTextBox(Properties properties){
PatientHCNCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PatientHCNCodeTextBox(){
return PatientHCNCodeTextBox.getAttribute("value");
}

public void assertText_PatientHCNCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PatientHCNCodeTextBox.getText());
}

public boolean verifyText_PatientHCNCodeTextBox(String expectedValue){
if(PatientHCNCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PatientHCNCodeTextBox(String attributeName, String expectedValue){
if(PatientHCNCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientHCNCodeTextBox(WebDriver driver, Properties properties){
if (getElement_PatientHCNCodeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "PatientHCNCodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientHCNCodeTextBox(driver, properties)==null) return null;
}
PatientHCNCodeTextBox.isDisplayed();
return PatientHCNCodeTextBox;
}

public WebElement verifyEnabled_PatientHCNCodeTextBox(Properties properties) throws Exception {
try{
PatientHCNCodeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientHCNCodeTextBox.isEnabled()) {
throw new Exception("PatientHCNCodeTextBox is not Enabled");
}
return PatientHCNCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientHCNCodeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "PatientHCNCodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientHCNCodeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientHCNCodeTextBox).perform();
PatientHCNCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PatientOIIDTextBox(String expectedValue, long millis) throws Exception {
PatientOIIDTextBox.clear();
if(expectedValue.trim().length()>0){
PatientOIIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PatientOIIDTextBox(Properties properties){
PatientOIIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientOIIDTextBox(Properties properties){
PatientOIIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PatientOIIDTextBox(){
return PatientOIIDTextBox.getAttribute("value");
}

public void assertText_PatientOIIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PatientOIIDTextBox.getText());
}

public boolean verifyText_PatientOIIDTextBox(String expectedValue){
if(PatientOIIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PatientOIIDTextBox(String attributeName, String expectedValue){
if(PatientOIIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientOIIDTextBox(WebDriver driver, Properties properties){
if (getElement_PatientOIIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "PatientOIIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientOIIDTextBox(driver, properties)==null) return null;
}
PatientOIIDTextBox.isDisplayed();
return PatientOIIDTextBox;
}

public WebElement verifyEnabled_PatientOIIDTextBox(Properties properties) throws Exception {
try{
PatientOIIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientOIIDTextBox.isEnabled()) {
throw new Exception("PatientOIIDTextBox is not Enabled");
}
return PatientOIIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientOIIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "PatientOIIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientOIIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientOIIDTextBox).perform();
PatientOIIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitPatientOIIDButton(Properties properties){
SubmitPatientOIIDButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitPatientOIIDButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitPatientOIIDButton).click(SubmitPatientOIIDButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitPatientOIIDButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubmitPatientOIIDButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SubmitPatientOIIDButton(String attributeName, String expectedValue){
if(SubmitPatientOIIDButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitPatientOIIDButton(WebDriver driver, Properties properties){
if (getElement_SubmitPatientOIIDButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "SubmitPatientOIIDButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SubmitPatientOIIDButton(driver, properties)==null) return null;
}
SubmitPatientOIIDButton.isDisplayed();
return SubmitPatientOIIDButton;
}

public WebElement verifyEnabled_SubmitPatientOIIDButton(Properties properties) throws Exception {
try{
SubmitPatientOIIDButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SubmitPatientOIIDButton.isEnabled()) {
throw new Exception("SubmitPatientOIIDButton is not Enabled");
}
return SubmitPatientOIIDButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubmitPatientOIIDButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "SubmitPatientOIIDButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_PatientSCNTextBox(String expectedValue, long millis) throws Exception {
PatientSCNTextBox.clear();
if(expectedValue.trim().length()>0){
PatientSCNTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PatientSCNTextBox(Properties properties){
PatientSCNTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientSCNTextBox(Properties properties){
PatientSCNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PatientSCNTextBox(){
return PatientSCNTextBox.getAttribute("value");
}

public void assertText_PatientSCNTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PatientSCNTextBox.getText());
}

public boolean verifyText_PatientSCNTextBox(String expectedValue){
if(PatientSCNTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PatientSCNTextBox(String attributeName, String expectedValue){
if(PatientSCNTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientSCNTextBox(WebDriver driver, Properties properties){
if (getElement_PatientSCNTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "PatientSCNTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientSCNTextBox(driver, properties)==null) return null;
}
PatientSCNTextBox.isDisplayed();
return PatientSCNTextBox;
}

public WebElement verifyEnabled_PatientSCNTextBox(Properties properties) throws Exception {
try{
PatientSCNTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientSCNTextBox.isEnabled()) {
throw new Exception("PatientSCNTextBox is not Enabled");
}
return PatientSCNTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientSCNTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "PatientSCNTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientSCNTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientSCNTextBox).perform();
PatientSCNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BelongsToMeButton(Properties properties){
BelongsToMeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BelongsToMeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BelongsToMeButton).click(BelongsToMeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BelongsToMeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BelongsToMeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_BelongsToMeButton(String attributeName, String expectedValue){
if(BelongsToMeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BelongsToMeButton(WebDriver driver, Properties properties){
if (getElement_BelongsToMeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "BelongsToMeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BelongsToMeButton(driver, properties)==null) return null;
}
BelongsToMeButton.isDisplayed();
return BelongsToMeButton;
}

public WebElement verifyEnabled_BelongsToMeButton(Properties properties) throws Exception {
try{
BelongsToMeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BelongsToMeButton.isEnabled()) {
throw new Exception("BelongsToMeButton is not Enabled");
}
return BelongsToMeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BelongsToMeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "BelongsToMeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_BelongsToDependantButton(Properties properties){
BelongsToDependantButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BelongsToDependantButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BelongsToDependantButton).click(BelongsToDependantButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BelongsToDependantButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BelongsToDependantButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_BelongsToDependantButton(String attributeName, String expectedValue){
if(BelongsToDependantButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BelongsToDependantButton(WebDriver driver, Properties properties){
if (getElement_BelongsToDependantButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "BelongsToDependantButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BelongsToDependantButton(driver, properties)==null) return null;
}
BelongsToDependantButton.isDisplayed();
return BelongsToDependantButton;
}

public WebElement verifyEnabled_BelongsToDependantButton(Properties properties) throws Exception {
try{
BelongsToDependantButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BelongsToDependantButton.isEnabled()) {
throw new Exception("BelongsToDependantButton is not Enabled");
}
return BelongsToDependantButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BelongsToDependantButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "BelongsToDependantButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_PatientFirstNameTextBox(String expectedValue, long millis) throws Exception {
PatientFirstNameTextBox.clear();
if(expectedValue.trim().length()>0){
PatientFirstNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PatientFirstNameTextBox(Properties properties){
PatientFirstNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientFirstNameTextBox(Properties properties){
PatientFirstNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PatientFirstNameTextBox(){
return PatientFirstNameTextBox.getAttribute("value");
}

public void assertText_PatientFirstNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PatientFirstNameTextBox.getText());
}

public boolean verifyText_PatientFirstNameTextBox(String expectedValue){
if(PatientFirstNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PatientFirstNameTextBox(String attributeName, String expectedValue){
if(PatientFirstNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientFirstNameTextBox(WebDriver driver, Properties properties){
if (getElement_PatientFirstNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "PatientFirstNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientFirstNameTextBox(driver, properties)==null) return null;
}
PatientFirstNameTextBox.isDisplayed();
return PatientFirstNameTextBox;
}

public WebElement verifyEnabled_PatientFirstNameTextBox(Properties properties) throws Exception {
try{
PatientFirstNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientFirstNameTextBox.isEnabled()) {
throw new Exception("PatientFirstNameTextBox is not Enabled");
}
return PatientFirstNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientFirstNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "PatientFirstNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientFirstNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientFirstNameTextBox).perform();
PatientFirstNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PatientLastNameTextBox(String expectedValue, long millis) throws Exception {
PatientLastNameTextBox.clear();
if(expectedValue.trim().length()>0){
PatientLastNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PatientLastNameTextBox(Properties properties){
PatientLastNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientLastNameTextBox(Properties properties){
PatientLastNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PatientLastNameTextBox(){
return PatientLastNameTextBox.getAttribute("value");
}

public void assertText_PatientLastNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PatientLastNameTextBox.getText());
}

public boolean verifyText_PatientLastNameTextBox(String expectedValue){
if(PatientLastNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PatientLastNameTextBox(String attributeName, String expectedValue){
if(PatientLastNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientLastNameTextBox(WebDriver driver, Properties properties){
if (getElement_PatientLastNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "PatientLastNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientLastNameTextBox(driver, properties)==null) return null;
}
PatientLastNameTextBox.isDisplayed();
return PatientLastNameTextBox;
}

public WebElement verifyEnabled_PatientLastNameTextBox(Properties properties) throws Exception {
try{
PatientLastNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientLastNameTextBox.isEnabled()) {
throw new Exception("PatientLastNameTextBox is not Enabled");
}
return PatientLastNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientLastNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "PatientLastNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientLastNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientLastNameTextBox).perform();
PatientLastNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientSexMaleButton(Properties properties){
PatientSexMaleButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientSexMaleButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientSexMaleButton).click(PatientSexMaleButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientSexMaleButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PatientSexMaleButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PatientSexMaleButton(String attributeName, String expectedValue){
if(PatientSexMaleButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientSexMaleButton(WebDriver driver, Properties properties){
if (getElement_PatientSexMaleButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "PatientSexMaleButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientSexMaleButton(driver, properties)==null) return null;
}
PatientSexMaleButton.isDisplayed();
return PatientSexMaleButton;
}

public WebElement verifyEnabled_PatientSexMaleButton(Properties properties) throws Exception {
try{
PatientSexMaleButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientSexMaleButton.isEnabled()) {
throw new Exception("PatientSexMaleButton is not Enabled");
}
return PatientSexMaleButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientSexMaleButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "PatientSexMaleButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PatientSexFemaleButton(Properties properties){
PatientSexFemaleButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientSexFemaleButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientSexFemaleButton).click(PatientSexFemaleButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientSexFemaleButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PatientSexFemaleButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PatientSexFemaleButton(String attributeName, String expectedValue){
if(PatientSexFemaleButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientSexFemaleButton(WebDriver driver, Properties properties){
if (getElement_PatientSexFemaleButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "PatientSexFemaleButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientSexFemaleButton(driver, properties)==null) return null;
}
PatientSexFemaleButton.isDisplayed();
return PatientSexFemaleButton;
}

public WebElement verifyEnabled_PatientSexFemaleButton(Properties properties) throws Exception {
try{
PatientSexFemaleButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientSexFemaleButton.isEnabled()) {
throw new Exception("PatientSexFemaleButton is not Enabled");
}
return PatientSexFemaleButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientSexFemaleButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "PatientSexFemaleButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PatientSexOtherButton(Properties properties){
PatientSexOtherButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientSexOtherButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientSexOtherButton).click(PatientSexOtherButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientSexOtherButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PatientSexOtherButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PatientSexOtherButton(String attributeName, String expectedValue){
if(PatientSexOtherButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientSexOtherButton(WebDriver driver, Properties properties){
if (getElement_PatientSexOtherButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "PatientSexOtherButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientSexOtherButton(driver, properties)==null) return null;
}
PatientSexOtherButton.isDisplayed();
return PatientSexOtherButton;
}

public WebElement verifyEnabled_PatientSexOtherButton(Properties properties) throws Exception {
try{
PatientSexOtherButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientSexOtherButton.isEnabled()) {
throw new Exception("PatientSexOtherButton is not Enabled");
}
return PatientSexOtherButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientSexOtherButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "PatientSexOtherButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_PatientDOBTextBox(String expectedValue, long millis) throws Exception {
PatientDOBTextBox.clear();
if(expectedValue.trim().length()>0){
PatientDOBTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PatientDOBTextBox(Properties properties){
PatientDOBTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientDOBTextBox(Properties properties){
PatientDOBTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PatientDOBTextBox(){
return PatientDOBTextBox.getAttribute("value");
}

public void assertText_PatientDOBTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PatientDOBTextBox.getText());
}

public boolean verifyText_PatientDOBTextBox(String expectedValue){
if(PatientDOBTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PatientDOBTextBox(String attributeName, String expectedValue){
if(PatientDOBTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientDOBTextBox(WebDriver driver, Properties properties){
if (getElement_PatientDOBTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "PatientDOBTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientDOBTextBox(driver, properties)==null) return null;
}
PatientDOBTextBox.isDisplayed();
return PatientDOBTextBox;
}

public WebElement verifyEnabled_PatientDOBTextBox(Properties properties) throws Exception {
try{
PatientDOBTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientDOBTextBox.isEnabled()) {
throw new Exception("PatientDOBTextBox is not Enabled");
}
return PatientDOBTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientDOBTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "PatientDOBTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientDOBTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientDOBTextBox).perform();
PatientDOBTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PatientPostalCodeTextBox(String expectedValue, long millis) throws Exception {
PatientPostalCodeTextBox.clear();
if(expectedValue.trim().length()>0){
PatientPostalCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PatientPostalCodeTextBox(Properties properties){
PatientPostalCodeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientPostalCodeTextBox(Properties properties){
PatientPostalCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PatientPostalCodeTextBox(){
return PatientPostalCodeTextBox.getAttribute("value");
}

public void assertText_PatientPostalCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PatientPostalCodeTextBox.getText());
}

public boolean verifyText_PatientPostalCodeTextBox(String expectedValue){
if(PatientPostalCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PatientPostalCodeTextBox(String attributeName, String expectedValue){
if(PatientPostalCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientPostalCodeTextBox(WebDriver driver, Properties properties){
if (getElement_PatientPostalCodeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "PatientPostalCodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientPostalCodeTextBox(driver, properties)==null) return null;
}
PatientPostalCodeTextBox.isDisplayed();
return PatientPostalCodeTextBox;
}

public WebElement verifyEnabled_PatientPostalCodeTextBox(Properties properties) throws Exception {
try{
PatientPostalCodeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientPostalCodeTextBox.isEnabled()) {
throw new Exception("PatientPostalCodeTextBox is not Enabled");
}
return PatientPostalCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientPostalCodeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "PatientPostalCodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientPostalCodeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientPostalCodeTextBox).perform();
PatientPostalCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DatePickerButton(Properties properties){
DatePickerButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DatePickerButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DatePickerButton).click(DatePickerButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DatePickerButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DatePickerButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DatePickerButton(String attributeName, String expectedValue){
if(DatePickerButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DatePickerButton(WebDriver driver, Properties properties){
if (getElement_DatePickerButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "DatePickerButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DatePickerButton(driver, properties)==null) return null;
}
DatePickerButton.isDisplayed();
return DatePickerButton;
}

public WebElement verifyEnabled_DatePickerButton(Properties properties) throws Exception {
try{
DatePickerButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DatePickerButton.isEnabled()) {
throw new Exception("DatePickerButton is not Enabled");
}
return DatePickerButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DatePickerButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "DatePickerButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DatePickerTodayButton(Properties properties){
DatePickerTodayButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DatePickerTodayButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DatePickerTodayButton).click(DatePickerTodayButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DatePickerTodayButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DatePickerTodayButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DatePickerTodayButton(String attributeName, String expectedValue){
if(DatePickerTodayButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DatePickerTodayButton(WebDriver driver, Properties properties){
if (getElement_DatePickerTodayButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "DatePickerTodayButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DatePickerTodayButton(driver, properties)==null) return null;
}
DatePickerTodayButton.isDisplayed();
return DatePickerTodayButton;
}

public WebElement verifyEnabled_DatePickerTodayButton(Properties properties) throws Exception {
try{
DatePickerTodayButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DatePickerTodayButton.isEnabled()) {
throw new Exception("DatePickerTodayButton is not Enabled");
}
return DatePickerTodayButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DatePickerTodayButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "DatePickerTodayButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DatePicker2001Button(Properties properties){
DatePicker2001Button.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DatePicker2001Button_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DatePicker2001Button).click(DatePicker2001Button).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DatePicker2001Button_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DatePicker2001Button);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DatePicker2001Button(String attributeName, String expectedValue){
if(DatePicker2001Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DatePicker2001Button(WebDriver driver, Properties properties){
if (getElement_DatePicker2001Button(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "DatePicker2001Button");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DatePicker2001Button(driver, properties)==null) return null;
}
DatePicker2001Button.isDisplayed();
return DatePicker2001Button;
}

public WebElement verifyEnabled_DatePicker2001Button(Properties properties) throws Exception {
try{
DatePicker2001Button.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DatePicker2001Button.isEnabled()) {
throw new Exception("DatePicker2001Button is not Enabled");
}
return DatePicker2001Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DatePicker2001Button(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "DatePicker2001Button");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DatePickerMayButton(Properties properties){
DatePickerMayButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DatePickerMayButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DatePickerMayButton).click(DatePickerMayButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DatePickerMayButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DatePickerMayButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DatePickerMayButton(String attributeName, String expectedValue){
if(DatePickerMayButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DatePickerMayButton(WebDriver driver, Properties properties){
if (getElement_DatePickerMayButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "DatePickerMayButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DatePickerMayButton(driver, properties)==null) return null;
}
DatePickerMayButton.isDisplayed();
return DatePickerMayButton;
}

public WebElement verifyEnabled_DatePickerMayButton(Properties properties) throws Exception {
try{
DatePickerMayButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DatePickerMayButton.isEnabled()) {
throw new Exception("DatePickerMayButton is not Enabled");
}
return DatePickerMayButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DatePickerMayButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "DatePickerMayButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DatePicker22Button(Properties properties){
DatePicker22Button.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DatePicker22Button_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DatePicker22Button).click(DatePicker22Button).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DatePicker22Button_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DatePicker22Button);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DatePicker22Button(String attributeName, String expectedValue){
if(DatePicker22Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DatePicker22Button(WebDriver driver, Properties properties){
if (getElement_DatePicker22Button(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "DatePicker22Button");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DatePicker22Button(driver, properties)==null) return null;
}
DatePicker22Button.isDisplayed();
return DatePicker22Button;
}

public WebElement verifyEnabled_DatePicker22Button(Properties properties) throws Exception {
try{
DatePicker22Button.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DatePicker22Button.isEnabled()) {
throw new Exception("DatePicker22Button is not Enabled");
}
return DatePicker22Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DatePicker22Button(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "DatePicker22Button");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DatePickerWebElement(Properties properties){
DatePickerWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DatePickerWebElement(){
return DatePickerWebElement.getText();
}

public void assertText_DatePickerWebElement(String expectedValue){
Assert.assertEquals(expectedValue, DatePickerWebElement.getText());
}

public boolean verifyText_DatePickerWebElement(String expectedValue){
if(DatePickerWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DatePickerWebElement(String attributeName, String expectedValue){
if(DatePickerWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DatePickerWebElement(WebDriver driver, Properties properties){
if (getElement_DatePickerWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "DatePickerWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DatePickerWebElement(driver, properties)==null) return null;
}
DatePickerWebElement.isDisplayed();
return DatePickerWebElement;
}

public WebElement verifyEnabled_DatePickerWebElement(Properties properties) throws Exception {
try{
DatePickerWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DatePickerWebElement.isEnabled()) {
throw new Exception("DatePickerWebElement is not Enabled");
}
return DatePickerWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DatePickerWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "DatePickerWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SubmitPatientHCNButton(Properties properties){
SubmitPatientHCNButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitPatientHCNButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitPatientHCNButton).click(SubmitPatientHCNButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitPatientHCNButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubmitPatientHCNButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SubmitPatientHCNButton(String attributeName, String expectedValue){
if(SubmitPatientHCNButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitPatientHCNButton(WebDriver driver, Properties properties){
if (getElement_SubmitPatientHCNButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "SubmitPatientHCNButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SubmitPatientHCNButton(driver, properties)==null) return null;
}
SubmitPatientHCNButton.isDisplayed();
return SubmitPatientHCNButton;
}

public WebElement verifyEnabled_SubmitPatientHCNButton(Properties properties) throws Exception {
try{
SubmitPatientHCNButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SubmitPatientHCNButton.isEnabled()) {
throw new Exception("SubmitPatientHCNButton is not Enabled");
}
return SubmitPatientHCNButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubmitPatientHCNButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "SubmitPatientHCNButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PatientHCNInputErrorLabel(Properties properties){
PatientHCNInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientHCNInputErrorLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientHCNInputErrorLabel).click(PatientHCNInputErrorLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientHCNInputErrorLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PatientHCNInputErrorLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PatientHCNInputErrorLabel(){
return PatientHCNInputErrorLabel.getText();
}

public void assertText_PatientHCNInputErrorLabel(String expectedValue){
Assert.assertEquals(expectedValue, PatientHCNInputErrorLabel.getText());
}

public boolean verifyText_PatientHCNInputErrorLabel(String expectedValue){
if(PatientHCNInputErrorLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PatientHCNInputErrorLabel(String attributeName, String expectedValue){
if(PatientHCNInputErrorLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientHCNInputErrorLabel(WebDriver driver, Properties properties){
if (getElement_PatientHCNInputErrorLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "PatientHCNInputErrorLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientHCNInputErrorLabel(driver, properties)==null) return null;
}
PatientHCNInputErrorLabel.isDisplayed();
return PatientHCNInputErrorLabel;
}

public WebElement verifyEnabled_PatientHCNInputErrorLabel(Properties properties) throws Exception {
try{
PatientHCNInputErrorLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientHCNInputErrorLabel.isEnabled()) {
throw new Exception("PatientHCNInputErrorLabel is not Enabled");
}
return PatientHCNInputErrorLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientHCNInputErrorLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "PatientHCNInputErrorLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientHCNInputErrorLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientHCNInputErrorLabel).perform();
PatientHCNInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientHCNCodeInputErrorLabel(Properties properties){
PatientHCNCodeInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientHCNCodeInputErrorLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientHCNCodeInputErrorLabel).click(PatientHCNCodeInputErrorLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientHCNCodeInputErrorLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PatientHCNCodeInputErrorLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PatientHCNCodeInputErrorLabel(){
return PatientHCNCodeInputErrorLabel.getText();
}

public void assertText_PatientHCNCodeInputErrorLabel(String expectedValue){
Assert.assertEquals(expectedValue, PatientHCNCodeInputErrorLabel.getText());
}

public boolean verifyText_PatientHCNCodeInputErrorLabel(String expectedValue){
if(PatientHCNCodeInputErrorLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PatientHCNCodeInputErrorLabel(String attributeName, String expectedValue){
if(PatientHCNCodeInputErrorLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientHCNCodeInputErrorLabel(WebDriver driver, Properties properties){
if (getElement_PatientHCNCodeInputErrorLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "PatientHCNCodeInputErrorLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientHCNCodeInputErrorLabel(driver, properties)==null) return null;
}
PatientHCNCodeInputErrorLabel.isDisplayed();
return PatientHCNCodeInputErrorLabel;
}

public WebElement verifyEnabled_PatientHCNCodeInputErrorLabel(Properties properties) throws Exception {
try{
PatientHCNCodeInputErrorLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientHCNCodeInputErrorLabel.isEnabled()) {
throw new Exception("PatientHCNCodeInputErrorLabel is not Enabled");
}
return PatientHCNCodeInputErrorLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientHCNCodeInputErrorLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "PatientHCNCodeInputErrorLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientHCNCodeInputErrorLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientHCNCodeInputErrorLabel).perform();
PatientHCNCodeInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientDOBInputErrorLabel(Properties properties){
PatientDOBInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientDOBInputErrorLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientDOBInputErrorLabel).click(PatientDOBInputErrorLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientDOBInputErrorLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PatientDOBInputErrorLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PatientDOBInputErrorLabel(){
return PatientDOBInputErrorLabel.getText();
}

public void assertText_PatientDOBInputErrorLabel(String expectedValue){
Assert.assertEquals(expectedValue, PatientDOBInputErrorLabel.getText());
}

public boolean verifyText_PatientDOBInputErrorLabel(String expectedValue){
if(PatientDOBInputErrorLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PatientDOBInputErrorLabel(String attributeName, String expectedValue){
if(PatientDOBInputErrorLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientDOBInputErrorLabel(WebDriver driver, Properties properties){
if (getElement_PatientDOBInputErrorLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "PatientDOBInputErrorLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientDOBInputErrorLabel(driver, properties)==null) return null;
}
PatientDOBInputErrorLabel.isDisplayed();
return PatientDOBInputErrorLabel;
}

public WebElement verifyEnabled_PatientDOBInputErrorLabel(Properties properties) throws Exception {
try{
PatientDOBInputErrorLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientDOBInputErrorLabel.isEnabled()) {
throw new Exception("PatientDOBInputErrorLabel is not Enabled");
}
return PatientDOBInputErrorLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientDOBInputErrorLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "PatientDOBInputErrorLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientDOBInputErrorLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientDOBInputErrorLabel).perform();
PatientDOBInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientFirstNameInputErrorLabel(Properties properties){
PatientFirstNameInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientFirstNameInputErrorLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientFirstNameInputErrorLabel).click(PatientFirstNameInputErrorLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientFirstNameInputErrorLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PatientFirstNameInputErrorLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PatientFirstNameInputErrorLabel(){
return PatientFirstNameInputErrorLabel.getText();
}

public void assertText_PatientFirstNameInputErrorLabel(String expectedValue){
Assert.assertEquals(expectedValue, PatientFirstNameInputErrorLabel.getText());
}

public boolean verifyText_PatientFirstNameInputErrorLabel(String expectedValue){
if(PatientFirstNameInputErrorLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PatientFirstNameInputErrorLabel(String attributeName, String expectedValue){
if(PatientFirstNameInputErrorLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientFirstNameInputErrorLabel(WebDriver driver, Properties properties){
if (getElement_PatientFirstNameInputErrorLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "PatientFirstNameInputErrorLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientFirstNameInputErrorLabel(driver, properties)==null) return null;
}
PatientFirstNameInputErrorLabel.isDisplayed();
return PatientFirstNameInputErrorLabel;
}

public WebElement verifyEnabled_PatientFirstNameInputErrorLabel(Properties properties) throws Exception {
try{
PatientFirstNameInputErrorLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientFirstNameInputErrorLabel.isEnabled()) {
throw new Exception("PatientFirstNameInputErrorLabel is not Enabled");
}
return PatientFirstNameInputErrorLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientFirstNameInputErrorLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "PatientFirstNameInputErrorLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientFirstNameInputErrorLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientFirstNameInputErrorLabel).perform();
PatientFirstNameInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientSCNInputErrorLabel(Properties properties){
PatientSCNInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientSCNInputErrorLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientSCNInputErrorLabel).click(PatientSCNInputErrorLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientSCNInputErrorLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PatientSCNInputErrorLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PatientSCNInputErrorLabel(){
return PatientSCNInputErrorLabel.getText();
}

public void assertText_PatientSCNInputErrorLabel(String expectedValue){
Assert.assertEquals(expectedValue, PatientSCNInputErrorLabel.getText());
}

public boolean verifyText_PatientSCNInputErrorLabel(String expectedValue){
if(PatientSCNInputErrorLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PatientSCNInputErrorLabel(String attributeName, String expectedValue){
if(PatientSCNInputErrorLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientSCNInputErrorLabel(WebDriver driver, Properties properties){
if (getElement_PatientSCNInputErrorLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "PatientSCNInputErrorLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientSCNInputErrorLabel(driver, properties)==null) return null;
}
PatientSCNInputErrorLabel.isDisplayed();
return PatientSCNInputErrorLabel;
}

public WebElement verifyEnabled_PatientSCNInputErrorLabel(Properties properties) throws Exception {
try{
PatientSCNInputErrorLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientSCNInputErrorLabel.isEnabled()) {
throw new Exception("PatientSCNInputErrorLabel is not Enabled");
}
return PatientSCNInputErrorLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientSCNInputErrorLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "PatientSCNInputErrorLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientSCNInputErrorLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientSCNInputErrorLabel).perform();
PatientSCNInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientBelongsToInputErrorLabel(Properties properties){
PatientBelongsToInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientBelongsToInputErrorLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientBelongsToInputErrorLabel).click(PatientBelongsToInputErrorLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientBelongsToInputErrorLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PatientBelongsToInputErrorLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PatientBelongsToInputErrorLabel(){
return PatientBelongsToInputErrorLabel.getText();
}

public void assertText_PatientBelongsToInputErrorLabel(String expectedValue){
Assert.assertEquals(expectedValue, PatientBelongsToInputErrorLabel.getText());
}

public boolean verifyText_PatientBelongsToInputErrorLabel(String expectedValue){
if(PatientBelongsToInputErrorLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PatientBelongsToInputErrorLabel(String attributeName, String expectedValue){
if(PatientBelongsToInputErrorLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientBelongsToInputErrorLabel(WebDriver driver, Properties properties){
if (getElement_PatientBelongsToInputErrorLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "PatientBelongsToInputErrorLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientBelongsToInputErrorLabel(driver, properties)==null) return null;
}
PatientBelongsToInputErrorLabel.isDisplayed();
return PatientBelongsToInputErrorLabel;
}

public WebElement verifyEnabled_PatientBelongsToInputErrorLabel(Properties properties) throws Exception {
try{
PatientBelongsToInputErrorLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientBelongsToInputErrorLabel.isEnabled()) {
throw new Exception("PatientBelongsToInputErrorLabel is not Enabled");
}
return PatientBelongsToInputErrorLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientBelongsToInputErrorLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "PatientBelongsToInputErrorLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientBelongsToInputErrorLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientBelongsToInputErrorLabel).perform();
PatientBelongsToInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientLastNameInputErrorLabel(Properties properties){
PatientLastNameInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientLastNameInputErrorLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientLastNameInputErrorLabel).click(PatientLastNameInputErrorLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientLastNameInputErrorLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PatientLastNameInputErrorLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PatientLastNameInputErrorLabel(){
return PatientLastNameInputErrorLabel.getText();
}

public void assertText_PatientLastNameInputErrorLabel(String expectedValue){
Assert.assertEquals(expectedValue, PatientLastNameInputErrorLabel.getText());
}

public boolean verifyText_PatientLastNameInputErrorLabel(String expectedValue){
if(PatientLastNameInputErrorLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PatientLastNameInputErrorLabel(String attributeName, String expectedValue){
if(PatientLastNameInputErrorLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientLastNameInputErrorLabel(WebDriver driver, Properties properties){
if (getElement_PatientLastNameInputErrorLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "PatientLastNameInputErrorLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientLastNameInputErrorLabel(driver, properties)==null) return null;
}
PatientLastNameInputErrorLabel.isDisplayed();
return PatientLastNameInputErrorLabel;
}

public WebElement verifyEnabled_PatientLastNameInputErrorLabel(Properties properties) throws Exception {
try{
PatientLastNameInputErrorLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientLastNameInputErrorLabel.isEnabled()) {
throw new Exception("PatientLastNameInputErrorLabel is not Enabled");
}
return PatientLastNameInputErrorLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientLastNameInputErrorLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "PatientLastNameInputErrorLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientLastNameInputErrorLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientLastNameInputErrorLabel).perform();
PatientLastNameInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientSexInputErrorLabel(Properties properties){
PatientSexInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientSexInputErrorLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientSexInputErrorLabel).click(PatientSexInputErrorLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientSexInputErrorLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PatientSexInputErrorLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PatientSexInputErrorLabel(){
return PatientSexInputErrorLabel.getText();
}

public void assertText_PatientSexInputErrorLabel(String expectedValue){
Assert.assertEquals(expectedValue, PatientSexInputErrorLabel.getText());
}

public boolean verifyText_PatientSexInputErrorLabel(String expectedValue){
if(PatientSexInputErrorLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PatientSexInputErrorLabel(String attributeName, String expectedValue){
if(PatientSexInputErrorLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientSexInputErrorLabel(WebDriver driver, Properties properties){
if (getElement_PatientSexInputErrorLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "PatientSexInputErrorLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientSexInputErrorLabel(driver, properties)==null) return null;
}
PatientSexInputErrorLabel.isDisplayed();
return PatientSexInputErrorLabel;
}

public WebElement verifyEnabled_PatientSexInputErrorLabel(Properties properties) throws Exception {
try{
PatientSexInputErrorLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientSexInputErrorLabel.isEnabled()) {
throw new Exception("PatientSexInputErrorLabel is not Enabled");
}
return PatientSexInputErrorLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientSexInputErrorLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "PatientSexInputErrorLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientSexInputErrorLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientSexInputErrorLabel).perform();
PatientSexInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientPostalCodeInputErrorLabel(Properties properties){
PatientPostalCodeInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientPostalCodeInputErrorLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientPostalCodeInputErrorLabel).click(PatientPostalCodeInputErrorLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientPostalCodeInputErrorLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PatientPostalCodeInputErrorLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PatientPostalCodeInputErrorLabel(){
return PatientPostalCodeInputErrorLabel.getText();
}

public void assertText_PatientPostalCodeInputErrorLabel(String expectedValue){
Assert.assertEquals(expectedValue, PatientPostalCodeInputErrorLabel.getText());
}

public boolean verifyText_PatientPostalCodeInputErrorLabel(String expectedValue){
if(PatientPostalCodeInputErrorLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PatientPostalCodeInputErrorLabel(String attributeName, String expectedValue){
if(PatientPostalCodeInputErrorLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientPostalCodeInputErrorLabel(WebDriver driver, Properties properties){
if (getElement_PatientPostalCodeInputErrorLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "PatientPostalCodeInputErrorLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientPostalCodeInputErrorLabel(driver, properties)==null) return null;
}
PatientPostalCodeInputErrorLabel.isDisplayed();
return PatientPostalCodeInputErrorLabel;
}

public WebElement verifyEnabled_PatientPostalCodeInputErrorLabel(Properties properties) throws Exception {
try{
PatientPostalCodeInputErrorLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientPostalCodeInputErrorLabel.isEnabled()) {
throw new Exception("PatientPostalCodeInputErrorLabel is not Enabled");
}
return PatientPostalCodeInputErrorLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientPostalCodeInputErrorLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "PatientPostalCodeInputErrorLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientPostalCodeInputErrorLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientPostalCodeInputErrorLabel).perform();
PatientPostalCodeInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientOIIDInputErrorLabel(Properties properties){
PatientOIIDInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientOIIDInputErrorLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientOIIDInputErrorLabel).click(PatientOIIDInputErrorLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientOIIDInputErrorLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PatientOIIDInputErrorLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PatientOIIDInputErrorLabel(){
return PatientOIIDInputErrorLabel.getText();
}

public void assertText_PatientOIIDInputErrorLabel(String expectedValue){
Assert.assertEquals(expectedValue, PatientOIIDInputErrorLabel.getText());
}

public boolean verifyText_PatientOIIDInputErrorLabel(String expectedValue){
if(PatientOIIDInputErrorLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PatientOIIDInputErrorLabel(String attributeName, String expectedValue){
if(PatientOIIDInputErrorLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientOIIDInputErrorLabel(WebDriver driver, Properties properties){
if (getElement_PatientOIIDInputErrorLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "PatientOIIDInputErrorLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientOIIDInputErrorLabel(driver, properties)==null) return null;
}
PatientOIIDInputErrorLabel.isDisplayed();
return PatientOIIDInputErrorLabel;
}

public WebElement verifyEnabled_PatientOIIDInputErrorLabel(Properties properties) throws Exception {
try{
PatientOIIDInputErrorLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientOIIDInputErrorLabel.isEnabled()) {
throw new Exception("PatientOIIDInputErrorLabel is not Enabled");
}
return PatientOIIDInputErrorLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientOIIDInputErrorLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "PatientOIIDInputErrorLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientOIIDInputErrorLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientOIIDInputErrorLabel).perform();
PatientOIIDInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewSCNExampleButton(Properties properties){
ViewSCNExampleButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewSCNExampleButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ViewSCNExampleButton).click(ViewSCNExampleButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewSCNExampleButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewSCNExampleButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewSCNExampleButton(String attributeName, String expectedValue){
if(ViewSCNExampleButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewSCNExampleButton(WebDriver driver, Properties properties){
if (getElement_ViewSCNExampleButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "ViewSCNExampleButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ViewSCNExampleButton(driver, properties)==null) return null;
}
ViewSCNExampleButton.isDisplayed();
return ViewSCNExampleButton;
}

public WebElement verifyEnabled_ViewSCNExampleButton(Properties properties) throws Exception {
try{
ViewSCNExampleButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ViewSCNExampleButton.isEnabled()) {
throw new Exception("ViewSCNExampleButton is not Enabled");
}
return ViewSCNExampleButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ViewSCNExampleButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "ViewSCNExampleButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ViewHCNCodeExampleButton(Properties properties){
ViewHCNCodeExampleButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewHCNCodeExampleButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ViewHCNCodeExampleButton).click(ViewHCNCodeExampleButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ViewHCNCodeExampleButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ViewHCNCodeExampleButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ViewHCNCodeExampleButton(String attributeName, String expectedValue){
if(ViewHCNCodeExampleButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ViewHCNCodeExampleButton(WebDriver driver, Properties properties){
if (getElement_ViewHCNCodeExampleButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "ViewHCNCodeExampleButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ViewHCNCodeExampleButton(driver, properties)==null) return null;
}
ViewHCNCodeExampleButton.isDisplayed();
return ViewHCNCodeExampleButton;
}

public WebElement verifyEnabled_ViewHCNCodeExampleButton(Properties properties) throws Exception {
try{
ViewHCNCodeExampleButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ViewHCNCodeExampleButton.isEnabled()) {
throw new Exception("ViewHCNCodeExampleButton is not Enabled");
}
return ViewHCNCodeExampleButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ViewHCNCodeExampleButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "ViewHCNCodeExampleButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_LearnMoreButton(Properties properties){
LearnMoreButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LearnMoreButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LearnMoreButton).click(LearnMoreButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LearnMoreButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LearnMoreButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LearnMoreButton(String attributeName, String expectedValue){
if(LearnMoreButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LearnMoreButton(WebDriver driver, Properties properties){
if (getElement_LearnMoreButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "LearnMoreButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LearnMoreButton(driver, properties)==null) return null;
}
LearnMoreButton.isDisplayed();
return LearnMoreButton;
}

public WebElement verifyEnabled_LearnMoreButton(Properties properties) throws Exception {
try{
LearnMoreButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LearnMoreButton.isEnabled()) {
throw new Exception("LearnMoreButton is not Enabled");
}
return LearnMoreButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LearnMoreButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "LearnMoreButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NotificationBodyWebElement(Properties properties){
NotificationBodyWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NotificationBodyWebElement(){
return NotificationBodyWebElement.getText();
}

public void assertText_NotificationBodyWebElement(String expectedValue){
Assert.assertEquals(expectedValue, NotificationBodyWebElement.getText());
}

public boolean verifyText_NotificationBodyWebElement(String expectedValue){
if(NotificationBodyWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NotificationBodyWebElement(String attributeName, String expectedValue){
if(NotificationBodyWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NotificationBodyWebElement(WebDriver driver, Properties properties){
if (getElement_NotificationBodyWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "NotificationBodyWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NotificationBodyWebElement(driver, properties)==null) return null;
}
NotificationBodyWebElement.isDisplayed();
return NotificationBodyWebElement;
}

public WebElement verifyEnabled_NotificationBodyWebElement(Properties properties) throws Exception {
try{
NotificationBodyWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NotificationBodyWebElement.isEnabled()) {
throw new Exception("NotificationBodyWebElement is not Enabled");
}
return NotificationBodyWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NotificationBodyWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "NotificationBodyWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NotificationOKButton(Properties properties){
NotificationOKButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NotificationOKButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NotificationOKButton).click(NotificationOKButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NotificationOKButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NotificationOKButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NotificationOKButton(String attributeName, String expectedValue){
if(NotificationOKButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NotificationOKButton(WebDriver driver, Properties properties){
if (getElement_NotificationOKButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "NotificationOKButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NotificationOKButton(driver, properties)==null) return null;
}
NotificationOKButton.isDisplayed();
return NotificationOKButton;
}

public WebElement verifyEnabled_NotificationOKButton(Properties properties) throws Exception {
try{
NotificationOKButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NotificationOKButton.isEnabled()) {
throw new Exception("NotificationOKButton is not Enabled");
}
return NotificationOKButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NotificationOKButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "NotificationOKButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NotificationHeaderLabel(Properties properties){
NotificationHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NotificationHeaderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NotificationHeaderLabel).click(NotificationHeaderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NotificationHeaderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NotificationHeaderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NotificationHeaderLabel(){
return NotificationHeaderLabel.getText();
}

public void assertText_NotificationHeaderLabel(String expectedValue){
Assert.assertEquals(expectedValue, NotificationHeaderLabel.getText());
}

public boolean verifyText_NotificationHeaderLabel(String expectedValue){
if(NotificationHeaderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NotificationHeaderLabel(String attributeName, String expectedValue){
if(NotificationHeaderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NotificationHeaderLabel(WebDriver driver, Properties properties){
if (getElement_NotificationHeaderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "NotificationHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NotificationHeaderLabel(driver, properties)==null) return null;
}
NotificationHeaderLabel.isDisplayed();
return NotificationHeaderLabel;
}

public WebElement verifyEnabled_NotificationHeaderLabel(Properties properties) throws Exception {
try{
NotificationHeaderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NotificationHeaderLabel.isEnabled()) {
throw new Exception("NotificationHeaderLabel is not Enabled");
}
return NotificationHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NotificationHeaderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "NotificationHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NotificationHeaderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NotificationHeaderLabel).perform();
NotificationHeaderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NotificationImgWebElement(Properties properties){
NotificationImgWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NotificationImgWebElement(){
return NotificationImgWebElement.getText();
}

public void assertText_NotificationImgWebElement(String expectedValue){
Assert.assertEquals(expectedValue, NotificationImgWebElement.getText());
}

public boolean verifyText_NotificationImgWebElement(String expectedValue){
if(NotificationImgWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NotificationImgWebElement(String attributeName, String expectedValue){
if(NotificationImgWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NotificationImgWebElement(WebDriver driver, Properties properties){
if (getElement_NotificationImgWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(VerifyPatientPage.PAGE, "NotificationImgWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NotificationImgWebElement(driver, properties)==null) return null;
}
NotificationImgWebElement.isDisplayed();
return NotificationImgWebElement;
}

public WebElement verifyEnabled_NotificationImgWebElement(Properties properties) throws Exception {
try{
NotificationImgWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NotificationImgWebElement.isEnabled()) {
throw new Exception("NotificationImgWebElement is not Enabled");
}
return NotificationImgWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NotificationImgWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, VerifyPatientPage.PAGE, "NotificationImgWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "VerifyPatientPage [PatientHCNTextBox]";
if (verifyPresent_PatientHCNTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [PatientHCNCodeTextBox]";
if (verifyPresent_PatientHCNCodeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [PatientOIIDTextBox]";
if (verifyPresent_PatientOIIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [SubmitPatientOIIDButton]";
if (verifyPresent_SubmitPatientOIIDButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [PatientSCNTextBox]";
if (verifyPresent_PatientSCNTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [BelongsToMeButton]";
if (verifyPresent_BelongsToMeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [BelongsToDependantButton]";
if (verifyPresent_BelongsToDependantButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [PatientFirstNameTextBox]";
if (verifyPresent_PatientFirstNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [PatientLastNameTextBox]";
if (verifyPresent_PatientLastNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [PatientSexMaleButton]";
if (verifyPresent_PatientSexMaleButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [PatientSexFemaleButton]";
if (verifyPresent_PatientSexFemaleButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [PatientSexOtherButton]";
if (verifyPresent_PatientSexOtherButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [PatientDOBTextBox]";
if (verifyPresent_PatientDOBTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [PatientPostalCodeTextBox]";
if (verifyPresent_PatientPostalCodeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [DatePickerButton]";
if (verifyPresent_DatePickerButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [DatePickerTodayButton]";
if (verifyPresent_DatePickerTodayButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [DatePicker2001Button]";
if (verifyPresent_DatePicker2001Button(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [DatePickerMayButton]";
if (verifyPresent_DatePickerMayButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [DatePicker22Button]";
if (verifyPresent_DatePicker22Button(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [DatePickerWebElement]";
if (verifyPresent_DatePickerWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [SubmitPatientHCNButton]";
if (verifyPresent_SubmitPatientHCNButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [PatientHCNInputErrorLabel]";
if (verifyPresent_PatientHCNInputErrorLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [PatientHCNCodeInputErrorLabel]";
if (verifyPresent_PatientHCNCodeInputErrorLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [PatientDOBInputErrorLabel]";
if (verifyPresent_PatientDOBInputErrorLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [PatientFirstNameInputErrorLabel]";
if (verifyPresent_PatientFirstNameInputErrorLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [PatientSCNInputErrorLabel]";
if (verifyPresent_PatientSCNInputErrorLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [PatientBelongsToInputErrorLabel]";
if (verifyPresent_PatientBelongsToInputErrorLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [PatientLastNameInputErrorLabel]";
if (verifyPresent_PatientLastNameInputErrorLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [PatientSexInputErrorLabel]";
if (verifyPresent_PatientSexInputErrorLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [PatientPostalCodeInputErrorLabel]";
if (verifyPresent_PatientPostalCodeInputErrorLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [PatientOIIDInputErrorLabel]";
if (verifyPresent_PatientOIIDInputErrorLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [ViewSCNExampleButton]";
if (verifyPresent_ViewSCNExampleButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [ViewHCNCodeExampleButton]";
if (verifyPresent_ViewHCNCodeExampleButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [LearnMoreButton]";
if (verifyPresent_LearnMoreButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [NotificationBodyWebElement]";
if (verifyPresent_NotificationBodyWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [NotificationOKButton]";
if (verifyPresent_NotificationOKButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [NotificationHeaderLabel]";
if (verifyPresent_NotificationHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "VerifyPatientPage [NotificationImgWebElement]";
if (verifyPresent_NotificationImgWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
