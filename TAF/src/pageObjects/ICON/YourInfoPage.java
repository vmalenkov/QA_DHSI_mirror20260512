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

public class YourInfoPage extends  pageObjects.BasePage {

public static final String PAGE = "ICON.YourInfoPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_icon.json";

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientFistNameTextBox")
private WebElement PatientFistNameTextBox;

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientLastNameTextBox")
private WebElement PatientLastNameTextBox;

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientDOBTextBox")
private WebElement PatientDOBTextBox;

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientSexMaleButton")
private WebElement PatientSexMaleButton;

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientSexFemaleButton")
private WebElement PatientSexFemaleButton;

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientSexOtherButton")
private WebElement PatientSexOtherButton;

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientOIIDTextBox")
private WebElement PatientOIIDTextBox;

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubmitterEmailTextBox")
private WebElement SubmitterEmailTextBox;

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubmitterEmailConfirmTextBox")
private WebElement SubmitterEmailConfirmTextBox;

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SaveYourInfoButton")
private WebElement SaveYourInfoButton;

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PhoneTextBox")
private WebElement PhoneTextBox;

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DatePickerButton")
private WebElement DatePickerButton;

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DatePickerTodayButton")
private WebElement DatePickerTodayButton;

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DatePicker2001Button")
private WebElement DatePicker2001Button;

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DatePickerMayButton")
private WebElement DatePickerMayButton;

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DatePicker22Button")
private WebElement DatePicker22Button;

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DatePickerWebElement")
private WebElement DatePickerWebElement;

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientDOBInputErrorLabel")
private WebElement PatientDOBInputErrorLabel;

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientFirstNameInputErrorLabel")
private WebElement PatientFirstNameInputErrorLabel;

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientLastNameInputErrorLabel")
private WebElement PatientLastNameInputErrorLabel;

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientSexInputErrorLabel")
private WebElement PatientSexInputErrorLabel;

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientPhoneInputErrorLabel")
private WebElement PatientPhoneInputErrorLabel;

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubmitterFistNameTextBox")
private WebElement SubmitterFistNameTextBox;

@SearchWith (inPage = YourInfoPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubmitterLastNameTextBox")
private WebElement SubmitterLastNameTextBox;

public void fill_PatientFistNameTextBox(String expectedValue, long millis) throws Exception {
PatientFistNameTextBox.clear();
if(expectedValue.trim().length()>0){
PatientFistNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PatientFistNameTextBox(Properties properties){
PatientFistNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientFistNameTextBox(Properties properties){
PatientFistNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PatientFistNameTextBox(){
return PatientFistNameTextBox.getAttribute("value");
}

public void assertText_PatientFistNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PatientFistNameTextBox.getText());
}

public boolean verifyText_PatientFistNameTextBox(String expectedValue){
if(PatientFistNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PatientFistNameTextBox(String attributeName, String expectedValue){
if(PatientFistNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientFistNameTextBox(WebDriver driver, Properties properties){
if (getElement_PatientFistNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(YourInfoPage.PAGE, "PatientFistNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientFistNameTextBox(driver, properties)==null) return null;
}
PatientFistNameTextBox.isDisplayed();
return PatientFistNameTextBox;
}

public WebElement verifyEnabled_PatientFistNameTextBox(Properties properties) throws Exception {
try{
PatientFistNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientFistNameTextBox.isEnabled()) {
throw new Exception("PatientFistNameTextBox is not Enabled");
}
return PatientFistNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientFistNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, YourInfoPage.PAGE, "PatientFistNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientFistNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientFistNameTextBox).perform();
PatientFistNameTextBox.click();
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
ObjectRepository.updateRepository(YourInfoPage.PAGE, "PatientLastNameTextBox");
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
return waitForObject(driver, properties, YourInfoPage.PAGE, "PatientLastNameTextBox");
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
ObjectRepository.updateRepository(YourInfoPage.PAGE, "PatientDOBTextBox");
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
return waitForObject(driver, properties, YourInfoPage.PAGE, "PatientDOBTextBox");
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
ObjectRepository.updateRepository(YourInfoPage.PAGE, "PatientSexMaleButton");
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
return waitForObject(driver, properties, YourInfoPage.PAGE, "PatientSexMaleButton");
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
ObjectRepository.updateRepository(YourInfoPage.PAGE, "PatientSexFemaleButton");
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
return waitForObject(driver, properties, YourInfoPage.PAGE, "PatientSexFemaleButton");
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
ObjectRepository.updateRepository(YourInfoPage.PAGE, "PatientSexOtherButton");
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
return waitForObject(driver, properties, YourInfoPage.PAGE, "PatientSexOtherButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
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
ObjectRepository.updateRepository(YourInfoPage.PAGE, "PatientOIIDTextBox");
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
return waitForObject(driver, properties, YourInfoPage.PAGE, "PatientOIIDTextBox");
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

public void fill_SubmitterEmailTextBox(String expectedValue, long millis) throws Exception {
SubmitterEmailTextBox.clear();
if(expectedValue.trim().length()>0){
SubmitterEmailTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SubmitterEmailTextBox(Properties properties){
SubmitterEmailTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitterEmailTextBox(Properties properties){
SubmitterEmailTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SubmitterEmailTextBox(){
return SubmitterEmailTextBox.getAttribute("value");
}

public void assertText_SubmitterEmailTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SubmitterEmailTextBox.getText());
}

public boolean verifyText_SubmitterEmailTextBox(String expectedValue){
if(SubmitterEmailTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SubmitterEmailTextBox(String attributeName, String expectedValue){
if(SubmitterEmailTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitterEmailTextBox(WebDriver driver, Properties properties){
if (getElement_SubmitterEmailTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(YourInfoPage.PAGE, "SubmitterEmailTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SubmitterEmailTextBox(driver, properties)==null) return null;
}
SubmitterEmailTextBox.isDisplayed();
return SubmitterEmailTextBox;
}

public WebElement verifyEnabled_SubmitterEmailTextBox(Properties properties) throws Exception {
try{
SubmitterEmailTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SubmitterEmailTextBox.isEnabled()) {
throw new Exception("SubmitterEmailTextBox is not Enabled");
}
return SubmitterEmailTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubmitterEmailTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, YourInfoPage.PAGE, "SubmitterEmailTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SubmitterEmailTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitterEmailTextBox).perform();
SubmitterEmailTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_SubmitterEmailConfirmTextBox(String expectedValue, long millis) throws Exception {
SubmitterEmailConfirmTextBox.clear();
if(expectedValue.trim().length()>0){
SubmitterEmailConfirmTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SubmitterEmailConfirmTextBox(Properties properties){
SubmitterEmailConfirmTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitterEmailConfirmTextBox(Properties properties){
SubmitterEmailConfirmTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SubmitterEmailConfirmTextBox(){
return SubmitterEmailConfirmTextBox.getAttribute("value");
}

public void assertText_SubmitterEmailConfirmTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SubmitterEmailConfirmTextBox.getText());
}

public boolean verifyText_SubmitterEmailConfirmTextBox(String expectedValue){
if(SubmitterEmailConfirmTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SubmitterEmailConfirmTextBox(String attributeName, String expectedValue){
if(SubmitterEmailConfirmTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitterEmailConfirmTextBox(WebDriver driver, Properties properties){
if (getElement_SubmitterEmailConfirmTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(YourInfoPage.PAGE, "SubmitterEmailConfirmTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SubmitterEmailConfirmTextBox(driver, properties)==null) return null;
}
SubmitterEmailConfirmTextBox.isDisplayed();
return SubmitterEmailConfirmTextBox;
}

public WebElement verifyEnabled_SubmitterEmailConfirmTextBox(Properties properties) throws Exception {
try{
SubmitterEmailConfirmTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SubmitterEmailConfirmTextBox.isEnabled()) {
throw new Exception("SubmitterEmailConfirmTextBox is not Enabled");
}
return SubmitterEmailConfirmTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubmitterEmailConfirmTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, YourInfoPage.PAGE, "SubmitterEmailConfirmTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SubmitterEmailConfirmTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitterEmailConfirmTextBox).perform();
SubmitterEmailConfirmTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveYourInfoButton(Properties properties){
SaveYourInfoButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveYourInfoButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SaveYourInfoButton).click(SaveYourInfoButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SaveYourInfoButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveYourInfoButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveYourInfoButton(String attributeName, String expectedValue){
if(SaveYourInfoButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveYourInfoButton(WebDriver driver, Properties properties){
if (getElement_SaveYourInfoButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(YourInfoPage.PAGE, "SaveYourInfoButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SaveYourInfoButton(driver, properties)==null) return null;
}
SaveYourInfoButton.isDisplayed();
return SaveYourInfoButton;
}

public WebElement verifyEnabled_SaveYourInfoButton(Properties properties) throws Exception {
try{
SaveYourInfoButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SaveYourInfoButton.isEnabled()) {
throw new Exception("SaveYourInfoButton is not Enabled");
}
return SaveYourInfoButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SaveYourInfoButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, YourInfoPage.PAGE, "SaveYourInfoButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_PhoneTextBox(String expectedValue, long millis) throws Exception {
PhoneTextBox.clear();
if(expectedValue.trim().length()>0){
PhoneTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PhoneTextBox(Properties properties){
PhoneTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PhoneTextBox(Properties properties){
PhoneTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PhoneTextBox(){
return PhoneTextBox.getAttribute("value");
}

public void assertText_PhoneTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PhoneTextBox.getText());
}

public boolean verifyText_PhoneTextBox(String expectedValue){
if(PhoneTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PhoneTextBox(String attributeName, String expectedValue){
if(PhoneTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PhoneTextBox(WebDriver driver, Properties properties){
if (getElement_PhoneTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(YourInfoPage.PAGE, "PhoneTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PhoneTextBox(driver, properties)==null) return null;
}
PhoneTextBox.isDisplayed();
return PhoneTextBox;
}

public WebElement verifyEnabled_PhoneTextBox(Properties properties) throws Exception {
try{
PhoneTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PhoneTextBox.isEnabled()) {
throw new Exception("PhoneTextBox is not Enabled");
}
return PhoneTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PhoneTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, YourInfoPage.PAGE, "PhoneTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PhoneTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PhoneTextBox).perform();
PhoneTextBox.click();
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
ObjectRepository.updateRepository(YourInfoPage.PAGE, "DatePickerButton");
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
return waitForObject(driver, properties, YourInfoPage.PAGE, "DatePickerButton");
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
ObjectRepository.updateRepository(YourInfoPage.PAGE, "DatePickerTodayButton");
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
return waitForObject(driver, properties, YourInfoPage.PAGE, "DatePickerTodayButton");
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
ObjectRepository.updateRepository(YourInfoPage.PAGE, "DatePicker2001Button");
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
return waitForObject(driver, properties, YourInfoPage.PAGE, "DatePicker2001Button");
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
ObjectRepository.updateRepository(YourInfoPage.PAGE, "DatePickerMayButton");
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
return waitForObject(driver, properties, YourInfoPage.PAGE, "DatePickerMayButton");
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
ObjectRepository.updateRepository(YourInfoPage.PAGE, "DatePicker22Button");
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
return waitForObject(driver, properties, YourInfoPage.PAGE, "DatePicker22Button");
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
ObjectRepository.updateRepository(YourInfoPage.PAGE, "DatePickerWebElement");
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
return waitForObject(driver, properties, YourInfoPage.PAGE, "DatePickerWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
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
ObjectRepository.updateRepository(YourInfoPage.PAGE, "PatientDOBInputErrorLabel");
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
return waitForObject(driver, properties, YourInfoPage.PAGE, "PatientDOBInputErrorLabel");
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
ObjectRepository.updateRepository(YourInfoPage.PAGE, "PatientFirstNameInputErrorLabel");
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
return waitForObject(driver, properties, YourInfoPage.PAGE, "PatientFirstNameInputErrorLabel");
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
ObjectRepository.updateRepository(YourInfoPage.PAGE, "PatientLastNameInputErrorLabel");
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
return waitForObject(driver, properties, YourInfoPage.PAGE, "PatientLastNameInputErrorLabel");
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
ObjectRepository.updateRepository(YourInfoPage.PAGE, "PatientSexInputErrorLabel");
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
return waitForObject(driver, properties, YourInfoPage.PAGE, "PatientSexInputErrorLabel");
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

public void click_PatientPhoneInputErrorLabel(Properties properties){
PatientPhoneInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientPhoneInputErrorLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientPhoneInputErrorLabel).click(PatientPhoneInputErrorLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientPhoneInputErrorLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PatientPhoneInputErrorLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PatientPhoneInputErrorLabel(){
return PatientPhoneInputErrorLabel.getText();
}

public void assertText_PatientPhoneInputErrorLabel(String expectedValue){
Assert.assertEquals(expectedValue, PatientPhoneInputErrorLabel.getText());
}

public boolean verifyText_PatientPhoneInputErrorLabel(String expectedValue){
if(PatientPhoneInputErrorLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PatientPhoneInputErrorLabel(String attributeName, String expectedValue){
if(PatientPhoneInputErrorLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientPhoneInputErrorLabel(WebDriver driver, Properties properties){
if (getElement_PatientPhoneInputErrorLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(YourInfoPage.PAGE, "PatientPhoneInputErrorLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientPhoneInputErrorLabel(driver, properties)==null) return null;
}
PatientPhoneInputErrorLabel.isDisplayed();
return PatientPhoneInputErrorLabel;
}

public WebElement verifyEnabled_PatientPhoneInputErrorLabel(Properties properties) throws Exception {
try{
PatientPhoneInputErrorLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientPhoneInputErrorLabel.isEnabled()) {
throw new Exception("PatientPhoneInputErrorLabel is not Enabled");
}
return PatientPhoneInputErrorLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientPhoneInputErrorLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, YourInfoPage.PAGE, "PatientPhoneInputErrorLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientPhoneInputErrorLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientPhoneInputErrorLabel).perform();
PatientPhoneInputErrorLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_SubmitterFistNameTextBox(String expectedValue, long millis) throws Exception {
SubmitterFistNameTextBox.clear();
if(expectedValue.trim().length()>0){
SubmitterFistNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SubmitterFistNameTextBox(Properties properties){
SubmitterFistNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitterFistNameTextBox(Properties properties){
SubmitterFistNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SubmitterFistNameTextBox(){
return SubmitterFistNameTextBox.getAttribute("value");
}

public void assertText_SubmitterFistNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SubmitterFistNameTextBox.getText());
}

public boolean verifyText_SubmitterFistNameTextBox(String expectedValue){
if(SubmitterFistNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SubmitterFistNameTextBox(String attributeName, String expectedValue){
if(SubmitterFistNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitterFistNameTextBox(WebDriver driver, Properties properties){
if (getElement_SubmitterFistNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(YourInfoPage.PAGE, "SubmitterFistNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SubmitterFistNameTextBox(driver, properties)==null) return null;
}
SubmitterFistNameTextBox.isDisplayed();
return SubmitterFistNameTextBox;
}

public WebElement verifyEnabled_SubmitterFistNameTextBox(Properties properties) throws Exception {
try{
SubmitterFistNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SubmitterFistNameTextBox.isEnabled()) {
throw new Exception("SubmitterFistNameTextBox is not Enabled");
}
return SubmitterFistNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubmitterFistNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, YourInfoPage.PAGE, "SubmitterFistNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SubmitterFistNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitterFistNameTextBox).perform();
SubmitterFistNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_SubmitterLastNameTextBox(String expectedValue, long millis) throws Exception {
SubmitterLastNameTextBox.clear();
if(expectedValue.trim().length()>0){
SubmitterLastNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SubmitterLastNameTextBox(Properties properties){
SubmitterLastNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitterLastNameTextBox(Properties properties){
SubmitterLastNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SubmitterLastNameTextBox(){
return SubmitterLastNameTextBox.getAttribute("value");
}

public void assertText_SubmitterLastNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SubmitterLastNameTextBox.getText());
}

public boolean verifyText_SubmitterLastNameTextBox(String expectedValue){
if(SubmitterLastNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SubmitterLastNameTextBox(String attributeName, String expectedValue){
if(SubmitterLastNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitterLastNameTextBox(WebDriver driver, Properties properties){
if (getElement_SubmitterLastNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(YourInfoPage.PAGE, "SubmitterLastNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SubmitterLastNameTextBox(driver, properties)==null) return null;
}
SubmitterLastNameTextBox.isDisplayed();
return SubmitterLastNameTextBox;
}

public WebElement verifyEnabled_SubmitterLastNameTextBox(Properties properties) throws Exception {
try{
SubmitterLastNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SubmitterLastNameTextBox.isEnabled()) {
throw new Exception("SubmitterLastNameTextBox is not Enabled");
}
return SubmitterLastNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubmitterLastNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, YourInfoPage.PAGE, "SubmitterLastNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SubmitterLastNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitterLastNameTextBox).perform();
SubmitterLastNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "YourInfoPage [PatientFistNameTextBox]";
if (verifyPresent_PatientFistNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourInfoPage [PatientLastNameTextBox]";
if (verifyPresent_PatientLastNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourInfoPage [PatientDOBTextBox]";
if (verifyPresent_PatientDOBTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourInfoPage [PatientSexMaleButton]";
if (verifyPresent_PatientSexMaleButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourInfoPage [PatientSexFemaleButton]";
if (verifyPresent_PatientSexFemaleButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourInfoPage [PatientSexOtherButton]";
if (verifyPresent_PatientSexOtherButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourInfoPage [PatientOIIDTextBox]";
if (verifyPresent_PatientOIIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourInfoPage [SubmitterEmailTextBox]";
if (verifyPresent_SubmitterEmailTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourInfoPage [SubmitterEmailConfirmTextBox]";
if (verifyPresent_SubmitterEmailConfirmTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourInfoPage [SaveYourInfoButton]";
if (verifyPresent_SaveYourInfoButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourInfoPage [PhoneTextBox]";
if (verifyPresent_PhoneTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourInfoPage [DatePickerButton]";
if (verifyPresent_DatePickerButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourInfoPage [DatePickerTodayButton]";
if (verifyPresent_DatePickerTodayButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourInfoPage [DatePicker2001Button]";
if (verifyPresent_DatePicker2001Button(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourInfoPage [DatePickerMayButton]";
if (verifyPresent_DatePickerMayButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourInfoPage [DatePicker22Button]";
if (verifyPresent_DatePicker22Button(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourInfoPage [DatePickerWebElement]";
if (verifyPresent_DatePickerWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourInfoPage [PatientDOBInputErrorLabel]";
if (verifyPresent_PatientDOBInputErrorLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourInfoPage [PatientFirstNameInputErrorLabel]";
if (verifyPresent_PatientFirstNameInputErrorLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourInfoPage [PatientLastNameInputErrorLabel]";
if (verifyPresent_PatientLastNameInputErrorLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourInfoPage [PatientSexInputErrorLabel]";
if (verifyPresent_PatientSexInputErrorLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourInfoPage [PatientPhoneInputErrorLabel]";
if (verifyPresent_PatientPhoneInputErrorLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourInfoPage [SubmitterFistNameTextBox]";
if (verifyPresent_SubmitterFistNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "YourInfoPage [SubmitterLastNameTextBox]";
if (verifyPresent_SubmitterLastNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
