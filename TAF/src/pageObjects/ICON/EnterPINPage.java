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

public class EnterPINPage extends  pageObjects.BasePage {

public static final String PAGE = "ICON.EnterPINPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_icon.json";

@SearchWith (inPage = EnterPINPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientHCNLabel")
private WebElement PatientHCNLabel;

@SearchWith (inPage = EnterPINPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientOIIDTextBox")
private WebElement PatientOIIDTextBox;

@SearchWith (inPage = EnterPINPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BelongsToMeButton")
private WebElement BelongsToMeButton;

@SearchWith (inPage = EnterPINPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BelongsToDependantButton")
private WebElement BelongsToDependantButton;

@SearchWith (inPage = EnterPINPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PINTextBox")
private WebElement PINTextBox;

@SearchWith (inPage = EnterPINPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ForgotPINButton")
private WebElement ForgotPINButton;

@SearchWith (inPage = EnterPINPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubmitButton")
private WebElement SubmitButton;

@SearchWith (inPage = EnterPINPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LearnMoreButton")
private WebElement LearnMoreButton;

@SearchWith (inPage = EnterPINPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NotificationHeaderLabel")
private WebElement NotificationHeaderLabel;

@SearchWith (inPage = EnterPINPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NotificationOKButton")
private WebElement NotificationOKButton;

@SearchWith (inPage = EnterPINPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResetPINEmailTextBox")
private WebElement ResetPINEmailTextBox;

@SearchWith (inPage = EnterPINPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SendEmailToResetPINButton")
private WebElement SendEmailToResetPINButton;

@SearchWith (inPage = EnterPINPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResetPINReturnHomeButton")
private WebElement ResetPINReturnHomeButton;

public void click_PatientHCNLabel(Properties properties){
PatientHCNLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientHCNLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientHCNLabel).click(PatientHCNLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PatientHCNLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PatientHCNLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PatientHCNLabel(){
return PatientHCNLabel.getText();
}

public void assertText_PatientHCNLabel(String expectedValue){
Assert.assertEquals(expectedValue, PatientHCNLabel.getText());
}

public boolean verifyText_PatientHCNLabel(String expectedValue){
if(PatientHCNLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PatientHCNLabel(String attributeName, String expectedValue){
if(PatientHCNLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientHCNLabel(WebDriver driver, Properties properties){
if (getElement_PatientHCNLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EnterPINPage.PAGE, "PatientHCNLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PatientHCNLabel(driver, properties)==null) return null;
}
PatientHCNLabel.isDisplayed();
return PatientHCNLabel;
}

public WebElement verifyEnabled_PatientHCNLabel(Properties properties) throws Exception {
try{
PatientHCNLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PatientHCNLabel.isEnabled()) {
throw new Exception("PatientHCNLabel is not Enabled");
}
return PatientHCNLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientHCNLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EnterPINPage.PAGE, "PatientHCNLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientHCNLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PatientHCNLabel).perform();
PatientHCNLabel.click();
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
ObjectRepository.updateRepository(EnterPINPage.PAGE, "PatientOIIDTextBox");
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
return waitForObject(driver, properties, EnterPINPage.PAGE, "PatientOIIDTextBox");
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
ObjectRepository.updateRepository(EnterPINPage.PAGE, "BelongsToMeButton");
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
return waitForObject(driver, properties, EnterPINPage.PAGE, "BelongsToMeButton");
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
ObjectRepository.updateRepository(EnterPINPage.PAGE, "BelongsToDependantButton");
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
return waitForObject(driver, properties, EnterPINPage.PAGE, "BelongsToDependantButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_PINTextBox(String expectedValue, long millis) throws Exception {
PINTextBox.clear();
if(expectedValue.trim().length()>0){
PINTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PINTextBox(Properties properties){
PINTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PINTextBox(Properties properties){
PINTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PINTextBox(){
return PINTextBox.getAttribute("value");
}

public void assertText_PINTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PINTextBox.getText());
}

public boolean verifyText_PINTextBox(String expectedValue){
if(PINTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PINTextBox(String attributeName, String expectedValue){
if(PINTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PINTextBox(WebDriver driver, Properties properties){
if (getElement_PINTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EnterPINPage.PAGE, "PINTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PINTextBox(driver, properties)==null) return null;
}
PINTextBox.isDisplayed();
return PINTextBox;
}

public WebElement verifyEnabled_PINTextBox(Properties properties) throws Exception {
try{
PINTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PINTextBox.isEnabled()) {
throw new Exception("PINTextBox is not Enabled");
}
return PINTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PINTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EnterPINPage.PAGE, "PINTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PINTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PINTextBox).perform();
PINTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ForgotPINButton(Properties properties){
ForgotPINButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ForgotPINButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ForgotPINButton).click(ForgotPINButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ForgotPINButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ForgotPINButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ForgotPINButton(String attributeName, String expectedValue){
if(ForgotPINButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ForgotPINButton(WebDriver driver, Properties properties){
if (getElement_ForgotPINButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EnterPINPage.PAGE, "ForgotPINButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ForgotPINButton(driver, properties)==null) return null;
}
ForgotPINButton.isDisplayed();
return ForgotPINButton;
}

public WebElement verifyEnabled_ForgotPINButton(Properties properties) throws Exception {
try{
ForgotPINButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ForgotPINButton.isEnabled()) {
throw new Exception("ForgotPINButton is not Enabled");
}
return ForgotPINButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ForgotPINButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EnterPINPage.PAGE, "ForgotPINButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SubmitButton(Properties properties){
SubmitButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitButton).click(SubmitButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubmitButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubmitButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SubmitButton(String attributeName, String expectedValue){
if(SubmitButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitButton(WebDriver driver, Properties properties){
if (getElement_SubmitButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EnterPINPage.PAGE, "SubmitButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SubmitButton(driver, properties)==null) return null;
}
SubmitButton.isDisplayed();
return SubmitButton;
}

public WebElement verifyEnabled_SubmitButton(Properties properties) throws Exception {
try{
SubmitButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SubmitButton.isEnabled()) {
throw new Exception("SubmitButton is not Enabled");
}
return SubmitButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubmitButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EnterPINPage.PAGE, "SubmitButton");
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
ObjectRepository.updateRepository(EnterPINPage.PAGE, "LearnMoreButton");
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
return waitForObject(driver, properties, EnterPINPage.PAGE, "LearnMoreButton");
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
ObjectRepository.updateRepository(EnterPINPage.PAGE, "NotificationHeaderLabel");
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
return waitForObject(driver, properties, EnterPINPage.PAGE, "NotificationHeaderLabel");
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
ObjectRepository.updateRepository(EnterPINPage.PAGE, "NotificationOKButton");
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
return waitForObject(driver, properties, EnterPINPage.PAGE, "NotificationOKButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_ResetPINEmailTextBox(String expectedValue, long millis) throws Exception {
ResetPINEmailTextBox.clear();
if(expectedValue.trim().length()>0){
ResetPINEmailTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ResetPINEmailTextBox(Properties properties){
ResetPINEmailTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetPINEmailTextBox(Properties properties){
ResetPINEmailTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ResetPINEmailTextBox(){
return ResetPINEmailTextBox.getAttribute("value");
}

public void assertText_ResetPINEmailTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ResetPINEmailTextBox.getText());
}

public boolean verifyText_ResetPINEmailTextBox(String expectedValue){
if(ResetPINEmailTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ResetPINEmailTextBox(String attributeName, String expectedValue){
if(ResetPINEmailTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResetPINEmailTextBox(WebDriver driver, Properties properties){
if (getElement_ResetPINEmailTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EnterPINPage.PAGE, "ResetPINEmailTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ResetPINEmailTextBox(driver, properties)==null) return null;
}
ResetPINEmailTextBox.isDisplayed();
return ResetPINEmailTextBox;
}

public WebElement verifyEnabled_ResetPINEmailTextBox(Properties properties) throws Exception {
try{
ResetPINEmailTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ResetPINEmailTextBox.isEnabled()) {
throw new Exception("ResetPINEmailTextBox is not Enabled");
}
return ResetPINEmailTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResetPINEmailTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EnterPINPage.PAGE, "ResetPINEmailTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ResetPINEmailTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ResetPINEmailTextBox).perform();
ResetPINEmailTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SendEmailToResetPINButton(Properties properties){
SendEmailToResetPINButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SendEmailToResetPINButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SendEmailToResetPINButton).click(SendEmailToResetPINButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SendEmailToResetPINButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SendEmailToResetPINButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SendEmailToResetPINButton(String attributeName, String expectedValue){
if(SendEmailToResetPINButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SendEmailToResetPINButton(WebDriver driver, Properties properties){
if (getElement_SendEmailToResetPINButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EnterPINPage.PAGE, "SendEmailToResetPINButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SendEmailToResetPINButton(driver, properties)==null) return null;
}
SendEmailToResetPINButton.isDisplayed();
return SendEmailToResetPINButton;
}

public WebElement verifyEnabled_SendEmailToResetPINButton(Properties properties) throws Exception {
try{
SendEmailToResetPINButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SendEmailToResetPINButton.isEnabled()) {
throw new Exception("SendEmailToResetPINButton is not Enabled");
}
return SendEmailToResetPINButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SendEmailToResetPINButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EnterPINPage.PAGE, "SendEmailToResetPINButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ResetPINReturnHomeButton(Properties properties){
ResetPINReturnHomeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetPINReturnHomeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ResetPINReturnHomeButton).click(ResetPINReturnHomeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetPINReturnHomeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResetPINReturnHomeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ResetPINReturnHomeButton(String attributeName, String expectedValue){
if(ResetPINReturnHomeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResetPINReturnHomeButton(WebDriver driver, Properties properties){
if (getElement_ResetPINReturnHomeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(EnterPINPage.PAGE, "ResetPINReturnHomeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ResetPINReturnHomeButton(driver, properties)==null) return null;
}
ResetPINReturnHomeButton.isDisplayed();
return ResetPINReturnHomeButton;
}

public WebElement verifyEnabled_ResetPINReturnHomeButton(Properties properties) throws Exception {
try{
ResetPINReturnHomeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ResetPINReturnHomeButton.isEnabled()) {
throw new Exception("ResetPINReturnHomeButton is not Enabled");
}
return ResetPINReturnHomeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResetPINReturnHomeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, EnterPINPage.PAGE, "ResetPINReturnHomeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "EnterPINPage [PatientHCNLabel]";
if (verifyPresent_PatientHCNLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EnterPINPage [PatientOIIDTextBox]";
if (verifyPresent_PatientOIIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EnterPINPage [BelongsToMeButton]";
if (verifyPresent_BelongsToMeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EnterPINPage [BelongsToDependantButton]";
if (verifyPresent_BelongsToDependantButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EnterPINPage [PINTextBox]";
if (verifyPresent_PINTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EnterPINPage [ForgotPINButton]";
if (verifyPresent_ForgotPINButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EnterPINPage [SubmitButton]";
if (verifyPresent_SubmitButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EnterPINPage [LearnMoreButton]";
if (verifyPresent_LearnMoreButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EnterPINPage [NotificationHeaderLabel]";
if (verifyPresent_NotificationHeaderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EnterPINPage [NotificationOKButton]";
if (verifyPresent_NotificationOKButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EnterPINPage [ResetPINEmailTextBox]";
if (verifyPresent_ResetPINEmailTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EnterPINPage [SendEmailToResetPINButton]";
if (verifyPresent_SendEmailToResetPINButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "EnterPINPage [ResetPINReturnHomeButton]";
if (verifyPresent_ResetPINReturnHomeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
