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

public class PatientPage extends  pageObjects.BasePage {

public static final String PAGE = "ICON.PatientPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_icon.json";

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FirstNameLabel")
private WebElement FirstNameLabel;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MiddleNameLabel")
private WebElement MiddleNameLabel;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastNameLabel")
private WebElement LastNameLabel;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SexLabel")
private WebElement SexLabel;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DOBLabel")
private WebElement DOBLabel;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PhoneNumTextBox")
private WebElement PhoneNumTextBox;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PhoneExtTextBox")
private WebElement PhoneExtTextBox;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientHCNTextBox")
private WebElement PatientHCNTextBox;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EmailTextBox")
private WebElement EmailTextBox;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ConfirmEmailTextBox")
private WebElement ConfirmEmailTextBox;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BackToDocumentsButton")
private WebElement BackToDocumentsButton;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveAndProceedToReviewButton")
private WebElement SaveAndProceedToReviewButton;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveAndProceedToSubmitterButton")
private WebElement SaveAndProceedToSubmitterButton;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ModalHeaderWebElement")
private WebElement ModalHeaderWebElement;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ModalOKButton")
private WebElement ModalOKButton;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewPatientFirstNameLabel")
private WebElement NewPatientFirstNameLabel;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewPatientLastNameLabel")
private WebElement NewPatientLastNameLabel;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewPatientSexLabel")
private WebElement NewPatientSexLabel;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewPatientDOBLabel")
private WebElement NewPatientDOBLabel;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetAddressTypeButton")
private WebElement StreetAddressTypeButton;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RuralAddressTypeButton")
private WebElement RuralAddressTypeButton;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "POBoxAddressTypeButton")
private WebElement POBoxAddressTypeButton;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PostalCodeTextBox")
private WebElement PostalCodeTextBox;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetNumTextBox")
private WebElement StreetNumTextBox;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "UnitNumTextBox")
private WebElement UnitNumTextBox;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetNameTextBox")
private WebElement StreetNameTextBox;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetTypeTextBox")
private WebElement StreetTypeTextBox;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StreetDirectionTextBox")
private WebElement StreetDirectionTextBox;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CityTextBox")
private WebElement CityTextBox;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProvinceDropDown")
private WebElement ProvinceDropDown;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddressPostalTextBox")
private WebElement AddressPostalTextBox;

@SearchWith (inPage = PatientPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveAndProceedToImmunizationButton")
private WebElement SaveAndProceedToImmunizationButton;

public void click_FirstNameLabel(Properties properties){
FirstNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FirstNameLabel).click(FirstNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FirstNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FirstNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FirstNameLabel(){
return FirstNameLabel.getText();
}

public void assertText_FirstNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, FirstNameLabel.getText());
}

public boolean verifyText_FirstNameLabel(String expectedValue){
if(FirstNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FirstNameLabel(String attributeName, String expectedValue){
if(FirstNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FirstNameLabel(WebDriver driver, Properties properties){
if (getElement_FirstNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "FirstNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FirstNameLabel(driver, properties)==null) return null;
}
FirstNameLabel.isDisplayed();
return FirstNameLabel;
}

public WebElement verifyEnabled_FirstNameLabel(Properties properties) throws Exception {
try{
FirstNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FirstNameLabel.isEnabled()) {
throw new Exception("FirstNameLabel is not Enabled");
}
return FirstNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FirstNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "FirstNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FirstNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FirstNameLabel).perform();
FirstNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MiddleNameLabel(Properties properties){
MiddleNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MiddleNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MiddleNameLabel).click(MiddleNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MiddleNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MiddleNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_MiddleNameLabel(){
return MiddleNameLabel.getText();
}

public void assertText_MiddleNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, MiddleNameLabel.getText());
}

public boolean verifyText_MiddleNameLabel(String expectedValue){
if(MiddleNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MiddleNameLabel(String attributeName, String expectedValue){
if(MiddleNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MiddleNameLabel(WebDriver driver, Properties properties){
if (getElement_MiddleNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "MiddleNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MiddleNameLabel(driver, properties)==null) return null;
}
MiddleNameLabel.isDisplayed();
return MiddleNameLabel;
}

public WebElement verifyEnabled_MiddleNameLabel(Properties properties) throws Exception {
try{
MiddleNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MiddleNameLabel.isEnabled()) {
throw new Exception("MiddleNameLabel is not Enabled");
}
return MiddleNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MiddleNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "MiddleNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MiddleNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MiddleNameLabel).perform();
MiddleNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastNameLabel(Properties properties){
LastNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastNameLabel).click(LastNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LastNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LastNameLabel(){
return LastNameLabel.getText();
}

public void assertText_LastNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, LastNameLabel.getText());
}

public boolean verifyText_LastNameLabel(String expectedValue){
if(LastNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LastNameLabel(String attributeName, String expectedValue){
if(LastNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LastNameLabel(WebDriver driver, Properties properties){
if (getElement_LastNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "LastNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LastNameLabel(driver, properties)==null) return null;
}
LastNameLabel.isDisplayed();
return LastNameLabel;
}

public WebElement verifyEnabled_LastNameLabel(Properties properties) throws Exception {
try{
LastNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LastNameLabel.isEnabled()) {
throw new Exception("LastNameLabel is not Enabled");
}
return LastNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "LastNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastNameLabel).perform();
LastNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SexLabel(Properties properties){
SexLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SexLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SexLabel).click(SexLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SexLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SexLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SexLabel(){
return SexLabel.getText();
}

public void assertText_SexLabel(String expectedValue){
Assert.assertEquals(expectedValue, SexLabel.getText());
}

public boolean verifyText_SexLabel(String expectedValue){
if(SexLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SexLabel(String attributeName, String expectedValue){
if(SexLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SexLabel(WebDriver driver, Properties properties){
if (getElement_SexLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "SexLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SexLabel(driver, properties)==null) return null;
}
SexLabel.isDisplayed();
return SexLabel;
}

public WebElement verifyEnabled_SexLabel(Properties properties) throws Exception {
try{
SexLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SexLabel.isEnabled()) {
throw new Exception("SexLabel is not Enabled");
}
return SexLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SexLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "SexLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SexLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SexLabel).perform();
SexLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DOBLabel(Properties properties){
DOBLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DOBLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DOBLabel).click(DOBLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DOBLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DOBLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DOBLabel(){
return DOBLabel.getText();
}

public void assertText_DOBLabel(String expectedValue){
Assert.assertEquals(expectedValue, DOBLabel.getText());
}

public boolean verifyText_DOBLabel(String expectedValue){
if(DOBLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DOBLabel(String attributeName, String expectedValue){
if(DOBLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DOBLabel(WebDriver driver, Properties properties){
if (getElement_DOBLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "DOBLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DOBLabel(driver, properties)==null) return null;
}
DOBLabel.isDisplayed();
return DOBLabel;
}

public WebElement verifyEnabled_DOBLabel(Properties properties) throws Exception {
try{
DOBLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DOBLabel.isEnabled()) {
throw new Exception("DOBLabel is not Enabled");
}
return DOBLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DOBLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "DOBLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DOBLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DOBLabel).perform();
DOBLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PhoneNumTextBox(String expectedValue, long millis) throws Exception {
PhoneNumTextBox.clear();
if(expectedValue.trim().length()>0){
PhoneNumTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PhoneNumTextBox(Properties properties){
PhoneNumTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PhoneNumTextBox(Properties properties){
PhoneNumTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PhoneNumTextBox(){
return PhoneNumTextBox.getAttribute("value");
}

public void assertText_PhoneNumTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PhoneNumTextBox.getText());
}

public boolean verifyText_PhoneNumTextBox(String expectedValue){
if(PhoneNumTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PhoneNumTextBox(String attributeName, String expectedValue){
if(PhoneNumTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PhoneNumTextBox(WebDriver driver, Properties properties){
if (getElement_PhoneNumTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "PhoneNumTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PhoneNumTextBox(driver, properties)==null) return null;
}
PhoneNumTextBox.isDisplayed();
return PhoneNumTextBox;
}

public WebElement verifyEnabled_PhoneNumTextBox(Properties properties) throws Exception {
try{
PhoneNumTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PhoneNumTextBox.isEnabled()) {
throw new Exception("PhoneNumTextBox is not Enabled");
}
return PhoneNumTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PhoneNumTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "PhoneNumTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PhoneNumTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PhoneNumTextBox).perform();
PhoneNumTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PhoneExtTextBox(String expectedValue, long millis) throws Exception {
PhoneExtTextBox.clear();
if(expectedValue.trim().length()>0){
PhoneExtTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PhoneExtTextBox(Properties properties){
PhoneExtTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PhoneExtTextBox(Properties properties){
PhoneExtTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PhoneExtTextBox(){
return PhoneExtTextBox.getAttribute("value");
}

public void assertText_PhoneExtTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PhoneExtTextBox.getText());
}

public boolean verifyText_PhoneExtTextBox(String expectedValue){
if(PhoneExtTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PhoneExtTextBox(String attributeName, String expectedValue){
if(PhoneExtTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PhoneExtTextBox(WebDriver driver, Properties properties){
if (getElement_PhoneExtTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "PhoneExtTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PhoneExtTextBox(driver, properties)==null) return null;
}
PhoneExtTextBox.isDisplayed();
return PhoneExtTextBox;
}

public WebElement verifyEnabled_PhoneExtTextBox(Properties properties) throws Exception {
try{
PhoneExtTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PhoneExtTextBox.isEnabled()) {
throw new Exception("PhoneExtTextBox is not Enabled");
}
return PhoneExtTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PhoneExtTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "PhoneExtTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PhoneExtTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PhoneExtTextBox).perform();
PhoneExtTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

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
ObjectRepository.updateRepository(PatientPage.PAGE, "PatientHCNTextBox");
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
return waitForObject(driver, properties, PatientPage.PAGE, "PatientHCNTextBox");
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

public void fill_EmailTextBox(String expectedValue, long millis) throws Exception {
EmailTextBox.clear();
if(expectedValue.trim().length()>0){
EmailTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EmailTextBox(Properties properties){
EmailTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EmailTextBox(Properties properties){
EmailTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EmailTextBox(){
return EmailTextBox.getAttribute("value");
}

public void assertText_EmailTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EmailTextBox.getText());
}

public boolean verifyText_EmailTextBox(String expectedValue){
if(EmailTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EmailTextBox(String attributeName, String expectedValue){
if(EmailTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EmailTextBox(WebDriver driver, Properties properties){
if (getElement_EmailTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "EmailTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EmailTextBox(driver, properties)==null) return null;
}
EmailTextBox.isDisplayed();
return EmailTextBox;
}

public WebElement verifyEnabled_EmailTextBox(Properties properties) throws Exception {
try{
EmailTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EmailTextBox.isEnabled()) {
throw new Exception("EmailTextBox is not Enabled");
}
return EmailTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EmailTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "EmailTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EmailTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EmailTextBox).perform();
EmailTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ConfirmEmailTextBox(String expectedValue, long millis) throws Exception {
ConfirmEmailTextBox.clear();
if(expectedValue.trim().length()>0){
ConfirmEmailTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ConfirmEmailTextBox(Properties properties){
ConfirmEmailTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmEmailTextBox(Properties properties){
ConfirmEmailTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ConfirmEmailTextBox(){
return ConfirmEmailTextBox.getAttribute("value");
}

public void assertText_ConfirmEmailTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ConfirmEmailTextBox.getText());
}

public boolean verifyText_ConfirmEmailTextBox(String expectedValue){
if(ConfirmEmailTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ConfirmEmailTextBox(String attributeName, String expectedValue){
if(ConfirmEmailTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConfirmEmailTextBox(WebDriver driver, Properties properties){
if (getElement_ConfirmEmailTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "ConfirmEmailTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ConfirmEmailTextBox(driver, properties)==null) return null;
}
ConfirmEmailTextBox.isDisplayed();
return ConfirmEmailTextBox;
}

public WebElement verifyEnabled_ConfirmEmailTextBox(Properties properties) throws Exception {
try{
ConfirmEmailTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ConfirmEmailTextBox.isEnabled()) {
throw new Exception("ConfirmEmailTextBox is not Enabled");
}
return ConfirmEmailTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConfirmEmailTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "ConfirmEmailTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ConfirmEmailTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConfirmEmailTextBox).perform();
ConfirmEmailTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToDocumentsButton(Properties properties){
BackToDocumentsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToDocumentsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(BackToDocumentsButton).click(BackToDocumentsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_BackToDocumentsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BackToDocumentsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_BackToDocumentsButton(String attributeName, String expectedValue){
if(BackToDocumentsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BackToDocumentsButton(WebDriver driver, Properties properties){
if (getElement_BackToDocumentsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "BackToDocumentsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BackToDocumentsButton(driver, properties)==null) return null;
}
BackToDocumentsButton.isDisplayed();
return BackToDocumentsButton;
}

public WebElement verifyEnabled_BackToDocumentsButton(Properties properties) throws Exception {
try{
BackToDocumentsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BackToDocumentsButton.isEnabled()) {
throw new Exception("BackToDocumentsButton is not Enabled");
}
return BackToDocumentsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BackToDocumentsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "BackToDocumentsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveAndProceedToReviewButton(Properties properties){
SaveAndProceedToReviewButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToReviewButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveAndProceedToReviewButton).click(SaveAndProceedToReviewButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToReviewButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveAndProceedToReviewButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveAndProceedToReviewButton(String attributeName, String expectedValue){
if(SaveAndProceedToReviewButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveAndProceedToReviewButton(WebDriver driver, Properties properties){
if (getElement_SaveAndProceedToReviewButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "SaveAndProceedToReviewButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveAndProceedToReviewButton(driver, properties)==null) return null;
}
SaveAndProceedToReviewButton.isDisplayed();
return SaveAndProceedToReviewButton;
}

public WebElement verifyEnabled_SaveAndProceedToReviewButton(Properties properties) throws Exception {
try{
SaveAndProceedToReviewButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveAndProceedToReviewButton.isEnabled()) {
throw new Exception("SaveAndProceedToReviewButton is not Enabled");
}
return SaveAndProceedToReviewButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveAndProceedToReviewButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "SaveAndProceedToReviewButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveAndProceedToSubmitterButton(Properties properties){
SaveAndProceedToSubmitterButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToSubmitterButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveAndProceedToSubmitterButton).click(SaveAndProceedToSubmitterButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToSubmitterButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveAndProceedToSubmitterButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveAndProceedToSubmitterButton(String attributeName, String expectedValue){
if(SaveAndProceedToSubmitterButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveAndProceedToSubmitterButton(WebDriver driver, Properties properties){
if (getElement_SaveAndProceedToSubmitterButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "SaveAndProceedToSubmitterButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveAndProceedToSubmitterButton(driver, properties)==null) return null;
}
SaveAndProceedToSubmitterButton.isDisplayed();
return SaveAndProceedToSubmitterButton;
}

public WebElement verifyEnabled_SaveAndProceedToSubmitterButton(Properties properties) throws Exception {
try{
SaveAndProceedToSubmitterButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveAndProceedToSubmitterButton.isEnabled()) {
throw new Exception("SaveAndProceedToSubmitterButton is not Enabled");
}
return SaveAndProceedToSubmitterButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveAndProceedToSubmitterButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "SaveAndProceedToSubmitterButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ModalHeaderWebElement(Properties properties){
ModalHeaderWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ModalHeaderWebElement(){
return ModalHeaderWebElement.getText();
}

public void assertText_ModalHeaderWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ModalHeaderWebElement.getText());
}

public boolean verifyText_ModalHeaderWebElement(String expectedValue){
if(ModalHeaderWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ModalHeaderWebElement(String attributeName, String expectedValue){
if(ModalHeaderWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ModalHeaderWebElement(WebDriver driver, Properties properties){
if (getElement_ModalHeaderWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "ModalHeaderWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ModalHeaderWebElement(driver, properties)==null) return null;
}
ModalHeaderWebElement.isDisplayed();
return ModalHeaderWebElement;
}

public WebElement verifyEnabled_ModalHeaderWebElement(Properties properties) throws Exception {
try{
ModalHeaderWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ModalHeaderWebElement.isEnabled()) {
throw new Exception("ModalHeaderWebElement is not Enabled");
}
return ModalHeaderWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ModalHeaderWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "ModalHeaderWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ModalOKButton(Properties properties){
ModalOKButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ModalOKButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ModalOKButton).click(ModalOKButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ModalOKButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ModalOKButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ModalOKButton(String attributeName, String expectedValue){
if(ModalOKButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ModalOKButton(WebDriver driver, Properties properties){
if (getElement_ModalOKButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "ModalOKButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ModalOKButton(driver, properties)==null) return null;
}
ModalOKButton.isDisplayed();
return ModalOKButton;
}

public WebElement verifyEnabled_ModalOKButton(Properties properties) throws Exception {
try{
ModalOKButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ModalOKButton.isEnabled()) {
throw new Exception("ModalOKButton is not Enabled");
}
return ModalOKButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ModalOKButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "ModalOKButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NewPatientFirstNameLabel(Properties properties){
NewPatientFirstNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewPatientFirstNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewPatientFirstNameLabel).click(NewPatientFirstNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewPatientFirstNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewPatientFirstNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NewPatientFirstNameLabel(){
return NewPatientFirstNameLabel.getText();
}

public void assertText_NewPatientFirstNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, NewPatientFirstNameLabel.getText());
}

public boolean verifyText_NewPatientFirstNameLabel(String expectedValue){
if(NewPatientFirstNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NewPatientFirstNameLabel(String attributeName, String expectedValue){
if(NewPatientFirstNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewPatientFirstNameLabel(WebDriver driver, Properties properties){
if (getElement_NewPatientFirstNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "NewPatientFirstNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewPatientFirstNameLabel(driver, properties)==null) return null;
}
NewPatientFirstNameLabel.isDisplayed();
return NewPatientFirstNameLabel;
}

public WebElement verifyEnabled_NewPatientFirstNameLabel(Properties properties) throws Exception {
try{
NewPatientFirstNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewPatientFirstNameLabel.isEnabled()) {
throw new Exception("NewPatientFirstNameLabel is not Enabled");
}
return NewPatientFirstNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewPatientFirstNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "NewPatientFirstNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NewPatientFirstNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewPatientFirstNameLabel).perform();
NewPatientFirstNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewPatientLastNameLabel(Properties properties){
NewPatientLastNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewPatientLastNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewPatientLastNameLabel).click(NewPatientLastNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewPatientLastNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewPatientLastNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NewPatientLastNameLabel(){
return NewPatientLastNameLabel.getText();
}

public void assertText_NewPatientLastNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, NewPatientLastNameLabel.getText());
}

public boolean verifyText_NewPatientLastNameLabel(String expectedValue){
if(NewPatientLastNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NewPatientLastNameLabel(String attributeName, String expectedValue){
if(NewPatientLastNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewPatientLastNameLabel(WebDriver driver, Properties properties){
if (getElement_NewPatientLastNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "NewPatientLastNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewPatientLastNameLabel(driver, properties)==null) return null;
}
NewPatientLastNameLabel.isDisplayed();
return NewPatientLastNameLabel;
}

public WebElement verifyEnabled_NewPatientLastNameLabel(Properties properties) throws Exception {
try{
NewPatientLastNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewPatientLastNameLabel.isEnabled()) {
throw new Exception("NewPatientLastNameLabel is not Enabled");
}
return NewPatientLastNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewPatientLastNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "NewPatientLastNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NewPatientLastNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewPatientLastNameLabel).perform();
NewPatientLastNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewPatientSexLabel(Properties properties){
NewPatientSexLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewPatientSexLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewPatientSexLabel).click(NewPatientSexLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewPatientSexLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewPatientSexLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NewPatientSexLabel(){
return NewPatientSexLabel.getText();
}

public void assertText_NewPatientSexLabel(String expectedValue){
Assert.assertEquals(expectedValue, NewPatientSexLabel.getText());
}

public boolean verifyText_NewPatientSexLabel(String expectedValue){
if(NewPatientSexLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NewPatientSexLabel(String attributeName, String expectedValue){
if(NewPatientSexLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewPatientSexLabel(WebDriver driver, Properties properties){
if (getElement_NewPatientSexLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "NewPatientSexLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewPatientSexLabel(driver, properties)==null) return null;
}
NewPatientSexLabel.isDisplayed();
return NewPatientSexLabel;
}

public WebElement verifyEnabled_NewPatientSexLabel(Properties properties) throws Exception {
try{
NewPatientSexLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewPatientSexLabel.isEnabled()) {
throw new Exception("NewPatientSexLabel is not Enabled");
}
return NewPatientSexLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewPatientSexLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "NewPatientSexLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NewPatientSexLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewPatientSexLabel).perform();
NewPatientSexLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewPatientDOBLabel(Properties properties){
NewPatientDOBLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewPatientDOBLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewPatientDOBLabel).click(NewPatientDOBLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewPatientDOBLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NewPatientDOBLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NewPatientDOBLabel(){
return NewPatientDOBLabel.getText();
}

public void assertText_NewPatientDOBLabel(String expectedValue){
Assert.assertEquals(expectedValue, NewPatientDOBLabel.getText());
}

public boolean verifyText_NewPatientDOBLabel(String expectedValue){
if(NewPatientDOBLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NewPatientDOBLabel(String attributeName, String expectedValue){
if(NewPatientDOBLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewPatientDOBLabel(WebDriver driver, Properties properties){
if (getElement_NewPatientDOBLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "NewPatientDOBLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewPatientDOBLabel(driver, properties)==null) return null;
}
NewPatientDOBLabel.isDisplayed();
return NewPatientDOBLabel;
}

public WebElement verifyEnabled_NewPatientDOBLabel(Properties properties) throws Exception {
try{
NewPatientDOBLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewPatientDOBLabel.isEnabled()) {
throw new Exception("NewPatientDOBLabel is not Enabled");
}
return NewPatientDOBLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewPatientDOBLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "NewPatientDOBLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NewPatientDOBLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NewPatientDOBLabel).perform();
NewPatientDOBLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StreetAddressTypeButton(Properties properties){
StreetAddressTypeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StreetAddressTypeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StreetAddressTypeButton).click(StreetAddressTypeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StreetAddressTypeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StreetAddressTypeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_StreetAddressTypeButton(String attributeName, String expectedValue){
if(StreetAddressTypeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetAddressTypeButton(WebDriver driver, Properties properties){
if (getElement_StreetAddressTypeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "StreetAddressTypeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StreetAddressTypeButton(driver, properties)==null) return null;
}
StreetAddressTypeButton.isDisplayed();
return StreetAddressTypeButton;
}

public WebElement verifyEnabled_StreetAddressTypeButton(Properties properties) throws Exception {
try{
StreetAddressTypeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StreetAddressTypeButton.isEnabled()) {
throw new Exception("StreetAddressTypeButton is not Enabled");
}
return StreetAddressTypeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetAddressTypeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "StreetAddressTypeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RuralAddressTypeButton(Properties properties){
RuralAddressTypeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RuralAddressTypeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RuralAddressTypeButton).click(RuralAddressTypeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RuralAddressTypeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RuralAddressTypeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RuralAddressTypeButton(String attributeName, String expectedValue){
if(RuralAddressTypeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RuralAddressTypeButton(WebDriver driver, Properties properties){
if (getElement_RuralAddressTypeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "RuralAddressTypeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RuralAddressTypeButton(driver, properties)==null) return null;
}
RuralAddressTypeButton.isDisplayed();
return RuralAddressTypeButton;
}

public WebElement verifyEnabled_RuralAddressTypeButton(Properties properties) throws Exception {
try{
RuralAddressTypeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RuralAddressTypeButton.isEnabled()) {
throw new Exception("RuralAddressTypeButton is not Enabled");
}
return RuralAddressTypeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RuralAddressTypeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "RuralAddressTypeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_POBoxAddressTypeButton(Properties properties){
POBoxAddressTypeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_POBoxAddressTypeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(POBoxAddressTypeButton).click(POBoxAddressTypeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_POBoxAddressTypeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", POBoxAddressTypeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_POBoxAddressTypeButton(String attributeName, String expectedValue){
if(POBoxAddressTypeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_POBoxAddressTypeButton(WebDriver driver, Properties properties){
if (getElement_POBoxAddressTypeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "POBoxAddressTypeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_POBoxAddressTypeButton(driver, properties)==null) return null;
}
POBoxAddressTypeButton.isDisplayed();
return POBoxAddressTypeButton;
}

public WebElement verifyEnabled_POBoxAddressTypeButton(Properties properties) throws Exception {
try{
POBoxAddressTypeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!POBoxAddressTypeButton.isEnabled()) {
throw new Exception("POBoxAddressTypeButton is not Enabled");
}
return POBoxAddressTypeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_POBoxAddressTypeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "POBoxAddressTypeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_PostalCodeTextBox(String expectedValue, long millis) throws Exception {
PostalCodeTextBox.clear();
if(expectedValue.trim().length()>0){
PostalCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PostalCodeTextBox(Properties properties){
PostalCodeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PostalCodeTextBox(Properties properties){
PostalCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PostalCodeTextBox(){
return PostalCodeTextBox.getAttribute("value");
}

public void assertText_PostalCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PostalCodeTextBox.getText());
}

public boolean verifyText_PostalCodeTextBox(String expectedValue){
if(PostalCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PostalCodeTextBox(String attributeName, String expectedValue){
if(PostalCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PostalCodeTextBox(WebDriver driver, Properties properties){
if (getElement_PostalCodeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "PostalCodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PostalCodeTextBox(driver, properties)==null) return null;
}
PostalCodeTextBox.isDisplayed();
return PostalCodeTextBox;
}

public WebElement verifyEnabled_PostalCodeTextBox(Properties properties) throws Exception {
try{
PostalCodeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PostalCodeTextBox.isEnabled()) {
throw new Exception("PostalCodeTextBox is not Enabled");
}
return PostalCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PostalCodeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "PostalCodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PostalCodeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PostalCodeTextBox).perform();
PostalCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_StreetNumTextBox(String expectedValue, long millis) throws Exception {
StreetNumTextBox.clear();
if(expectedValue.trim().length()>0){
StreetNumTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StreetNumTextBox(Properties properties){
StreetNumTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StreetNumTextBox(Properties properties){
StreetNumTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StreetNumTextBox(){
return StreetNumTextBox.getAttribute("value");
}

public void assertText_StreetNumTextBox(String expectedValue){
Assert.assertEquals(expectedValue, StreetNumTextBox.getText());
}

public boolean verifyText_StreetNumTextBox(String expectedValue){
if(StreetNumTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StreetNumTextBox(String attributeName, String expectedValue){
if(StreetNumTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetNumTextBox(WebDriver driver, Properties properties){
if (getElement_StreetNumTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "StreetNumTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StreetNumTextBox(driver, properties)==null) return null;
}
StreetNumTextBox.isDisplayed();
return StreetNumTextBox;
}

public WebElement verifyEnabled_StreetNumTextBox(Properties properties) throws Exception {
try{
StreetNumTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StreetNumTextBox.isEnabled()) {
throw new Exception("StreetNumTextBox is not Enabled");
}
return StreetNumTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetNumTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "StreetNumTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StreetNumTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StreetNumTextBox).perform();
StreetNumTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_UnitNumTextBox(String expectedValue, long millis) throws Exception {
UnitNumTextBox.clear();
if(expectedValue.trim().length()>0){
UnitNumTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_UnitNumTextBox(Properties properties){
UnitNumTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_UnitNumTextBox(Properties properties){
UnitNumTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_UnitNumTextBox(){
return UnitNumTextBox.getAttribute("value");
}

public void assertText_UnitNumTextBox(String expectedValue){
Assert.assertEquals(expectedValue, UnitNumTextBox.getText());
}

public boolean verifyText_UnitNumTextBox(String expectedValue){
if(UnitNumTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_UnitNumTextBox(String attributeName, String expectedValue){
if(UnitNumTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_UnitNumTextBox(WebDriver driver, Properties properties){
if (getElement_UnitNumTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "UnitNumTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_UnitNumTextBox(driver, properties)==null) return null;
}
UnitNumTextBox.isDisplayed();
return UnitNumTextBox;
}

public WebElement verifyEnabled_UnitNumTextBox(Properties properties) throws Exception {
try{
UnitNumTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!UnitNumTextBox.isEnabled()) {
throw new Exception("UnitNumTextBox is not Enabled");
}
return UnitNumTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_UnitNumTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "UnitNumTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_UnitNumTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(UnitNumTextBox).perform();
UnitNumTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_StreetNameTextBox(String expectedValue, long millis) throws Exception {
StreetNameTextBox.clear();
if(expectedValue.trim().length()>0){
StreetNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StreetNameTextBox(Properties properties){
StreetNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StreetNameTextBox(Properties properties){
StreetNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StreetNameTextBox(){
return StreetNameTextBox.getAttribute("value");
}

public void assertText_StreetNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, StreetNameTextBox.getText());
}

public boolean verifyText_StreetNameTextBox(String expectedValue){
if(StreetNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StreetNameTextBox(String attributeName, String expectedValue){
if(StreetNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetNameTextBox(WebDriver driver, Properties properties){
if (getElement_StreetNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "StreetNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StreetNameTextBox(driver, properties)==null) return null;
}
StreetNameTextBox.isDisplayed();
return StreetNameTextBox;
}

public WebElement verifyEnabled_StreetNameTextBox(Properties properties) throws Exception {
try{
StreetNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StreetNameTextBox.isEnabled()) {
throw new Exception("StreetNameTextBox is not Enabled");
}
return StreetNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "StreetNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StreetNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StreetNameTextBox).perform();
StreetNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_StreetTypeTextBox(String expectedValue, long millis) throws Exception {
StreetTypeTextBox.clear();
if(expectedValue.trim().length()>0){
StreetTypeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StreetTypeTextBox(Properties properties){
StreetTypeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StreetTypeTextBox(Properties properties){
StreetTypeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StreetTypeTextBox(){
return StreetTypeTextBox.getAttribute("value");
}

public void assertText_StreetTypeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, StreetTypeTextBox.getText());
}

public boolean verifyText_StreetTypeTextBox(String expectedValue){
if(StreetTypeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StreetTypeTextBox(String attributeName, String expectedValue){
if(StreetTypeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetTypeTextBox(WebDriver driver, Properties properties){
if (getElement_StreetTypeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "StreetTypeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StreetTypeTextBox(driver, properties)==null) return null;
}
StreetTypeTextBox.isDisplayed();
return StreetTypeTextBox;
}

public WebElement verifyEnabled_StreetTypeTextBox(Properties properties) throws Exception {
try{
StreetTypeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StreetTypeTextBox.isEnabled()) {
throw new Exception("StreetTypeTextBox is not Enabled");
}
return StreetTypeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetTypeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "StreetTypeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StreetTypeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StreetTypeTextBox).perform();
StreetTypeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_StreetDirectionTextBox(String expectedValue, long millis) throws Exception {
StreetDirectionTextBox.clear();
if(expectedValue.trim().length()>0){
StreetDirectionTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StreetDirectionTextBox(Properties properties){
StreetDirectionTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StreetDirectionTextBox(Properties properties){
StreetDirectionTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StreetDirectionTextBox(){
return StreetDirectionTextBox.getAttribute("value");
}

public void assertText_StreetDirectionTextBox(String expectedValue){
Assert.assertEquals(expectedValue, StreetDirectionTextBox.getText());
}

public boolean verifyText_StreetDirectionTextBox(String expectedValue){
if(StreetDirectionTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StreetDirectionTextBox(String attributeName, String expectedValue){
if(StreetDirectionTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StreetDirectionTextBox(WebDriver driver, Properties properties){
if (getElement_StreetDirectionTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "StreetDirectionTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StreetDirectionTextBox(driver, properties)==null) return null;
}
StreetDirectionTextBox.isDisplayed();
return StreetDirectionTextBox;
}

public WebElement verifyEnabled_StreetDirectionTextBox(Properties properties) throws Exception {
try{
StreetDirectionTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StreetDirectionTextBox.isEnabled()) {
throw new Exception("StreetDirectionTextBox is not Enabled");
}
return StreetDirectionTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StreetDirectionTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "StreetDirectionTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StreetDirectionTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StreetDirectionTextBox).perform();
StreetDirectionTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CityTextBox(String expectedValue, long millis) throws Exception {
CityTextBox.clear();
if(expectedValue.trim().length()>0){
CityTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CityTextBox(Properties properties){
CityTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CityTextBox(Properties properties){
CityTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CityTextBox(){
return CityTextBox.getAttribute("value");
}

public void assertText_CityTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CityTextBox.getText());
}

public boolean verifyText_CityTextBox(String expectedValue){
if(CityTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CityTextBox(String attributeName, String expectedValue){
if(CityTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CityTextBox(WebDriver driver, Properties properties){
if (getElement_CityTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "CityTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CityTextBox(driver, properties)==null) return null;
}
CityTextBox.isDisplayed();
return CityTextBox;
}

public WebElement verifyEnabled_CityTextBox(Properties properties) throws Exception {
try{
CityTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CityTextBox.isEnabled()) {
throw new Exception("CityTextBox is not Enabled");
}
return CityTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CityTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "CityTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CityTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CityTextBox).perform();
CityTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ProvinceDropDown(String attributeName, String expectedValue){
if(ProvinceDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProvinceDropDown(WebDriver driver, Properties properties){
if (getElement_ProvinceDropDown(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "ProvinceDropDown");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProvinceDropDown(driver, properties)==null) return null;
}
ProvinceDropDown.isDisplayed();
return ProvinceDropDown;
}

public WebElement verifyEnabled_ProvinceDropDown(Properties properties) throws Exception {
try{
ProvinceDropDown.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProvinceDropDown.isEnabled()) {
throw new Exception("ProvinceDropDown is not Enabled");
}
return ProvinceDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProvinceDropDown(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "ProvinceDropDown");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ProvinceDropDown(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
new Select (ProvinceDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void deSelect_ProvinceDropDown(String inputdata, Properties properties){
new Select (ProvinceDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ProvinceDropDown(){
return new Select (ProvinceDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ProvinceDropDown(){
return new Select (ProvinceDropDown).getFirstSelectedOption().getAttribute("value");
}

public void fill_AddressPostalTextBox(String expectedValue, long millis) throws Exception {
AddressPostalTextBox.clear();
if(expectedValue.trim().length()>0){
AddressPostalTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AddressPostalTextBox(Properties properties){
AddressPostalTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddressPostalTextBox(Properties properties){
AddressPostalTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddressPostalTextBox(){
return AddressPostalTextBox.getAttribute("value");
}

public void assertText_AddressPostalTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AddressPostalTextBox.getText());
}

public boolean verifyText_AddressPostalTextBox(String expectedValue){
if(AddressPostalTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddressPostalTextBox(String attributeName, String expectedValue){
if(AddressPostalTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressPostalTextBox(WebDriver driver, Properties properties){
if (getElement_AddressPostalTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "AddressPostalTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddressPostalTextBox(driver, properties)==null) return null;
}
AddressPostalTextBox.isDisplayed();
return AddressPostalTextBox;
}

public WebElement verifyEnabled_AddressPostalTextBox(Properties properties) throws Exception {
try{
AddressPostalTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddressPostalTextBox.isEnabled()) {
throw new Exception("AddressPostalTextBox is not Enabled");
}
return AddressPostalTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddressPostalTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "AddressPostalTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddressPostalTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddressPostalTextBox).perform();
AddressPostalTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToImmunizationButton(Properties properties){
SaveAndProceedToImmunizationButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToImmunizationButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveAndProceedToImmunizationButton).click(SaveAndProceedToImmunizationButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToImmunizationButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveAndProceedToImmunizationButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveAndProceedToImmunizationButton(String attributeName, String expectedValue){
if(SaveAndProceedToImmunizationButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveAndProceedToImmunizationButton(WebDriver driver, Properties properties){
if (getElement_SaveAndProceedToImmunizationButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PatientPage.PAGE, "SaveAndProceedToImmunizationButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveAndProceedToImmunizationButton(driver, properties)==null) return null;
}
SaveAndProceedToImmunizationButton.isDisplayed();
return SaveAndProceedToImmunizationButton;
}

public WebElement verifyEnabled_SaveAndProceedToImmunizationButton(Properties properties) throws Exception {
try{
SaveAndProceedToImmunizationButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveAndProceedToImmunizationButton.isEnabled()) {
throw new Exception("SaveAndProceedToImmunizationButton is not Enabled");
}
return SaveAndProceedToImmunizationButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveAndProceedToImmunizationButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PatientPage.PAGE, "SaveAndProceedToImmunizationButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "PatientPage [FirstNameLabel]";
if (verifyPresent_FirstNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [MiddleNameLabel]";
if (verifyPresent_MiddleNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [LastNameLabel]";
if (verifyPresent_LastNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [SexLabel]";
if (verifyPresent_SexLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [DOBLabel]";
if (verifyPresent_DOBLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [PhoneNumTextBox]";
if (verifyPresent_PhoneNumTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [PhoneExtTextBox]";
if (verifyPresent_PhoneExtTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [PatientHCNTextBox]";
if (verifyPresent_PatientHCNTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [EmailTextBox]";
if (verifyPresent_EmailTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [ConfirmEmailTextBox]";
if (verifyPresent_ConfirmEmailTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [BackToDocumentsButton]";
if (verifyPresent_BackToDocumentsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [SaveAndProceedToReviewButton]";
if (verifyPresent_SaveAndProceedToReviewButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [SaveAndProceedToSubmitterButton]";
if (verifyPresent_SaveAndProceedToSubmitterButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [ModalHeaderWebElement]";
if (verifyPresent_ModalHeaderWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [ModalOKButton]";
if (verifyPresent_ModalOKButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [NewPatientFirstNameLabel]";
if (verifyPresent_NewPatientFirstNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [NewPatientLastNameLabel]";
if (verifyPresent_NewPatientLastNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [NewPatientSexLabel]";
if (verifyPresent_NewPatientSexLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [NewPatientDOBLabel]";
if (verifyPresent_NewPatientDOBLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [StreetAddressTypeButton]";
if (verifyPresent_StreetAddressTypeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [RuralAddressTypeButton]";
if (verifyPresent_RuralAddressTypeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [POBoxAddressTypeButton]";
if (verifyPresent_POBoxAddressTypeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [PostalCodeTextBox]";
if (verifyPresent_PostalCodeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [StreetNumTextBox]";
if (verifyPresent_StreetNumTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [UnitNumTextBox]";
if (verifyPresent_UnitNumTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [StreetNameTextBox]";
if (verifyPresent_StreetNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [StreetTypeTextBox]";
if (verifyPresent_StreetTypeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [StreetDirectionTextBox]";
if (verifyPresent_StreetDirectionTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [CityTextBox]";
if (verifyPresent_CityTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [ProvinceDropDown]";
if (verifyPresent_ProvinceDropDown(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [AddressPostalTextBox]";
if (verifyPresent_AddressPostalTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PatientPage [SaveAndProceedToImmunizationButton]";
if (verifyPresent_SaveAndProceedToImmunizationButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
