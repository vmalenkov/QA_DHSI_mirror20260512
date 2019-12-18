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

public class PINResetPage extends  pageObjects.BasePage {

public static final String PAGE = "ICON.PINResetPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_icon.json";

@SearchWith (inPage = PINResetPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PINResetLabel")
private WebElement PINResetLabel;
private String defaultvalue_PINResetLabel = "PIN Reset";
public String defaultvalue_PINResetLabel (){
return defaultvalue_PINResetLabel;
}


@SearchWith (inPage = PINResetPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientOIIDTextBox")
private WebElement PatientOIIDTextBox;

@SearchWith (inPage = PINResetPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BelongsToMeButton")
private WebElement BelongsToMeButton;

@SearchWith (inPage = PINResetPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BelongsToDependantButton")
private WebElement BelongsToDependantButton;

@SearchWith (inPage = PINResetPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SetPINTextBox")
private WebElement SetPINTextBox;

@SearchWith (inPage = PINResetPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ConfirmPINTextBox")
private WebElement ConfirmPINTextBox;

@SearchWith (inPage = PINResetPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResetPINButton")
private WebElement ResetPINButton;

@SearchWith (inPage = PINResetPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NotificationHeaderLabel")
private WebElement NotificationHeaderLabel;
private String defaultvalue_NotificationHeaderLabel = "PIN Set Successfully";
public String defaultvalue_NotificationHeaderLabel (){
return defaultvalue_NotificationHeaderLabel;
}


@SearchWith (inPage = PINResetPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NotificationOKButton")
private WebElement NotificationOKButton;

public void click_PINResetLabel(Properties properties){
PINResetLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PINResetLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PINResetLabel).click(PINResetLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PINResetLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PINResetLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PINResetLabel(){
return PINResetLabel.getText();
}

public void assertText_PINResetLabel(String expectedValue){
Assert.assertEquals(expectedValue, PINResetLabel.getText());
}

public boolean verifyText_PINResetLabel(String expectedValue){
if(PINResetLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PINResetLabel(String attributeName, String expectedValue){
if(PINResetLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PINResetLabel(WebDriver driver, Properties properties){
if (getElement_PINResetLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PINResetPage.PAGE, "PINResetLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PINResetLabel(driver, properties)==null) return null;
}
PINResetLabel.isDisplayed();
return PINResetLabel;
}

public WebElement verifyEnabled_PINResetLabel(Properties properties) throws Exception {
try{
PINResetLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PINResetLabel.isEnabled()) {
throw new Exception("PINResetLabel is not Enabled");
}
return PINResetLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PINResetLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PINResetPage.PAGE, "PINResetLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PINResetLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PINResetLabel).perform();
PINResetLabel.click();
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
ObjectRepository.updateRepository(PINResetPage.PAGE, "PatientOIIDTextBox");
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
return waitForObject(driver, properties, PINResetPage.PAGE, "PatientOIIDTextBox");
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
ObjectRepository.updateRepository(PINResetPage.PAGE, "BelongsToMeButton");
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
return waitForObject(driver, properties, PINResetPage.PAGE, "BelongsToMeButton");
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
ObjectRepository.updateRepository(PINResetPage.PAGE, "BelongsToDependantButton");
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
return waitForObject(driver, properties, PINResetPage.PAGE, "BelongsToDependantButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_SetPINTextBox(String expectedValue, long millis) throws Exception {
SetPINTextBox.clear();
if(expectedValue.trim().length()>0){
SetPINTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SetPINTextBox(Properties properties){
SetPINTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SetPINTextBox(Properties properties){
SetPINTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SetPINTextBox(){
return SetPINTextBox.getAttribute("value");
}

public void assertText_SetPINTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SetPINTextBox.getText());
}

public boolean verifyText_SetPINTextBox(String expectedValue){
if(SetPINTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SetPINTextBox(String attributeName, String expectedValue){
if(SetPINTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SetPINTextBox(WebDriver driver, Properties properties){
if (getElement_SetPINTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PINResetPage.PAGE, "SetPINTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SetPINTextBox(driver, properties)==null) return null;
}
SetPINTextBox.isDisplayed();
return SetPINTextBox;
}

public WebElement verifyEnabled_SetPINTextBox(Properties properties) throws Exception {
try{
SetPINTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SetPINTextBox.isEnabled()) {
throw new Exception("SetPINTextBox is not Enabled");
}
return SetPINTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SetPINTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PINResetPage.PAGE, "SetPINTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SetPINTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SetPINTextBox).perform();
SetPINTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ConfirmPINTextBox(String expectedValue, long millis) throws Exception {
ConfirmPINTextBox.clear();
if(expectedValue.trim().length()>0){
ConfirmPINTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ConfirmPINTextBox(Properties properties){
ConfirmPINTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ConfirmPINTextBox(Properties properties){
ConfirmPINTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ConfirmPINTextBox(){
return ConfirmPINTextBox.getAttribute("value");
}

public void assertText_ConfirmPINTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ConfirmPINTextBox.getText());
}

public boolean verifyText_ConfirmPINTextBox(String expectedValue){
if(ConfirmPINTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ConfirmPINTextBox(String attributeName, String expectedValue){
if(ConfirmPINTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ConfirmPINTextBox(WebDriver driver, Properties properties){
if (getElement_ConfirmPINTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PINResetPage.PAGE, "ConfirmPINTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ConfirmPINTextBox(driver, properties)==null) return null;
}
ConfirmPINTextBox.isDisplayed();
return ConfirmPINTextBox;
}

public WebElement verifyEnabled_ConfirmPINTextBox(Properties properties) throws Exception {
try{
ConfirmPINTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ConfirmPINTextBox.isEnabled()) {
throw new Exception("ConfirmPINTextBox is not Enabled");
}
return ConfirmPINTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ConfirmPINTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PINResetPage.PAGE, "ConfirmPINTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ConfirmPINTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ConfirmPINTextBox).perform();
ConfirmPINTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetPINButton(Properties properties){
ResetPINButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetPINButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ResetPINButton).click(ResetPINButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetPINButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResetPINButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ResetPINButton(String attributeName, String expectedValue){
if(ResetPINButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResetPINButton(WebDriver driver, Properties properties){
if (getElement_ResetPINButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(PINResetPage.PAGE, "ResetPINButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ResetPINButton(driver, properties)==null) return null;
}
ResetPINButton.isDisplayed();
return ResetPINButton;
}

public WebElement verifyEnabled_ResetPINButton(Properties properties) throws Exception {
try{
ResetPINButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ResetPINButton.isEnabled()) {
throw new Exception("ResetPINButton is not Enabled");
}
return ResetPINButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResetPINButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, PINResetPage.PAGE, "ResetPINButton");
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
ObjectRepository.updateRepository(PINResetPage.PAGE, "NotificationHeaderLabel");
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
return waitForObject(driver, properties, PINResetPage.PAGE, "NotificationHeaderLabel");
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
ObjectRepository.updateRepository(PINResetPage.PAGE, "NotificationOKButton");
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
return waitForObject(driver, properties, PINResetPage.PAGE, "NotificationOKButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "PINResetPage [PINResetLabel]";
if (verifyPresent_PINResetLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PINResetPage [PatientOIIDTextBox]";
if (verifyPresent_PatientOIIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PINResetPage [BelongsToMeButton]";
if (verifyPresent_BelongsToMeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PINResetPage [BelongsToDependantButton]";
if (verifyPresent_BelongsToDependantButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PINResetPage [SetPINTextBox]";
if (verifyPresent_SetPINTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PINResetPage [ConfirmPINTextBox]";
if (verifyPresent_ConfirmPINTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PINResetPage [ResetPINButton]";
if (verifyPresent_ResetPINButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PINResetPage [NotificationHeaderLabel]";
if (verifyPresent_NotificationHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "PINResetPage [NotificationOKButton]";
if (verifyPresent_NotificationOKButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
