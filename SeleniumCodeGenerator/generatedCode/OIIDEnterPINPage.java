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

public class OIIDEnterPINPage extends  pageObjects.BasePage {

public static final String PAGE = "ICON.OIIDEnterPINPage";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = OIIDEnterPINPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PatientOIIDTextBox")
private WebElement PatientOIIDTextBox;

@SearchWith (inPage = OIIDEnterPINPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BelongsToMeButton")
private WebElement BelongsToMeButton;

@SearchWith (inPage = OIIDEnterPINPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BelongsToDependantButton")
private WebElement BelongsToDependantButton;

@SearchWith (inPage = OIIDEnterPINPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PINTextBox")
private WebElement PINTextBox;

@SearchWith (inPage = OIIDEnterPINPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ForgotPINButton")
private WebElement ForgotPINButton;

@SearchWith (inPage = OIIDEnterPINPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubmitButton")
private WebElement SubmitButton;

@SearchWith (inPage = OIIDEnterPINPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LearnMoreButton")
private WebElement LearnMoreButton;

@SearchWith (inPage = OIIDEnterPINPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NotificationHeaderLabel")
private WebElement NotificationHeaderLabel;

@SearchWith (inPage = OIIDEnterPINPage.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NotificationOKButton")
private WebElement NotificationOKButton;

public void fill_PatientOIIDTextBox(String expectedValue, long millis) throws Exception {
PatientOIIDTextBox.clear();
if(expectedValue.trim().length()>0){
PatientOIIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PatientOIIDTextBox(){
PatientOIIDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientOIIDTextBox(){
PatientOIIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PatientOIIDTextBox(){
if (getElement_PatientOIIDTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PatientOIIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PatientOIIDTextBox()==null) return null;
}
PatientOIIDTextBox.isDisplayed();
return PatientOIIDTextBox;
}

public WebElement verifyEnabled_PatientOIIDTextBox() throws Exception {
try{
PatientOIIDTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PatientOIIDTextBox.isEnabled()) {
throw new Exception("PatientOIIDTextBox is not Enabled");
}
return PatientOIIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PatientOIIDTextBox(){
try{
return waitForObject(this.PAGE, "PatientOIIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientOIIDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PatientOIIDTextBox).perform();
PatientOIIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_BelongsToMeButton(){
BelongsToMeButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_BelongsToMeButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(BelongsToMeButton).click(BelongsToMeButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_BelongsToMeButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BelongsToMeButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_BelongsToMeButton(String attributeName, String expectedValue){
if(BelongsToMeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BelongsToMeButton(){
if (getElement_BelongsToMeButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "BelongsToMeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_BelongsToMeButton()==null) return null;
}
BelongsToMeButton.isDisplayed();
return BelongsToMeButton;
}

public WebElement verifyEnabled_BelongsToMeButton() throws Exception {
try{
BelongsToMeButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!BelongsToMeButton.isEnabled()) {
throw new Exception("BelongsToMeButton is not Enabled");
}
return BelongsToMeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BelongsToMeButton(){
try{
return waitForObject(this.PAGE, "BelongsToMeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_BelongsToDependantButton(){
BelongsToDependantButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_BelongsToDependantButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(BelongsToDependantButton).click(BelongsToDependantButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_BelongsToDependantButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", BelongsToDependantButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_BelongsToDependantButton(String attributeName, String expectedValue){
if(BelongsToDependantButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BelongsToDependantButton(){
if (getElement_BelongsToDependantButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "BelongsToDependantButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_BelongsToDependantButton()==null) return null;
}
BelongsToDependantButton.isDisplayed();
return BelongsToDependantButton;
}

public WebElement verifyEnabled_BelongsToDependantButton() throws Exception {
try{
BelongsToDependantButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!BelongsToDependantButton.isEnabled()) {
throw new Exception("BelongsToDependantButton is not Enabled");
}
return BelongsToDependantButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BelongsToDependantButton(){
try{
return waitForObject(this.PAGE, "BelongsToDependantButton");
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

public  void clear_PINTextBox(){
PINTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PINTextBox(){
PINTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PINTextBox(){
if (getElement_PINTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "PINTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_PINTextBox()==null) return null;
}
PINTextBox.isDisplayed();
return PINTextBox;
}

public WebElement verifyEnabled_PINTextBox() throws Exception {
try{
PINTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!PINTextBox.isEnabled()) {
throw new Exception("PINTextBox is not Enabled");
}
return PINTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PINTextBox(){
try{
return waitForObject(this.PAGE, "PINTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PINTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PINTextBox).perform();
PINTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ForgotPINButton(){
ForgotPINButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ForgotPINButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ForgotPINButton).click(ForgotPINButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ForgotPINButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ForgotPINButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ForgotPINButton(String attributeName, String expectedValue){
if(ForgotPINButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ForgotPINButton(){
if (getElement_ForgotPINButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ForgotPINButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ForgotPINButton()==null) return null;
}
ForgotPINButton.isDisplayed();
return ForgotPINButton;
}

public WebElement verifyEnabled_ForgotPINButton() throws Exception {
try{
ForgotPINButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ForgotPINButton.isEnabled()) {
throw new Exception("ForgotPINButton is not Enabled");
}
return ForgotPINButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ForgotPINButton(){
try{
return waitForObject(this.PAGE, "ForgotPINButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SubmitButton(){
SubmitButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitButton).click(SubmitButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SubmitButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SubmitButton(String attributeName, String expectedValue){
if(SubmitButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubmitButton(){
if (getElement_SubmitButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SubmitButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SubmitButton()==null) return null;
}
SubmitButton.isDisplayed();
return SubmitButton;
}

public WebElement verifyEnabled_SubmitButton() throws Exception {
try{
SubmitButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SubmitButton.isEnabled()) {
throw new Exception("SubmitButton is not Enabled");
}
return SubmitButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubmitButton(){
try{
return waitForObject(this.PAGE, "SubmitButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_LearnMoreButton(){
LearnMoreButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LearnMoreButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(LearnMoreButton).click(LearnMoreButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_LearnMoreButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LearnMoreButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_LearnMoreButton(String attributeName, String expectedValue){
if(LearnMoreButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LearnMoreButton(){
if (getElement_LearnMoreButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "LearnMoreButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_LearnMoreButton()==null) return null;
}
LearnMoreButton.isDisplayed();
return LearnMoreButton;
}

public WebElement verifyEnabled_LearnMoreButton() throws Exception {
try{
LearnMoreButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!LearnMoreButton.isEnabled()) {
throw new Exception("LearnMoreButton is not Enabled");
}
return LearnMoreButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LearnMoreButton(){
try{
return waitForObject(this.PAGE, "LearnMoreButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NotificationHeaderLabel(){
NotificationHeaderLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NotificationHeaderLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(NotificationHeaderLabel).click(NotificationHeaderLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NotificationHeaderLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NotificationHeaderLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_NotificationHeaderLabel(){
if (getElement_NotificationHeaderLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "NotificationHeaderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_NotificationHeaderLabel()==null) return null;
}
NotificationHeaderLabel.isDisplayed();
return NotificationHeaderLabel;
}

public WebElement verifyEnabled_NotificationHeaderLabel() throws Exception {
try{
NotificationHeaderLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!NotificationHeaderLabel.isEnabled()) {
throw new Exception("NotificationHeaderLabel is not Enabled");
}
return NotificationHeaderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NotificationHeaderLabel(){
try{
return waitForObject(this.PAGE, "NotificationHeaderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NotificationHeaderLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(NotificationHeaderLabel).perform();
NotificationHeaderLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NotificationOKButton(){
NotificationOKButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NotificationOKButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(NotificationOKButton).click(NotificationOKButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NotificationOKButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NotificationOKButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NotificationOKButton(String attributeName, String expectedValue){
if(NotificationOKButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NotificationOKButton(){
if (getElement_NotificationOKButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "NotificationOKButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_NotificationOKButton()==null) return null;
}
NotificationOKButton.isDisplayed();
return NotificationOKButton;
}

public WebElement verifyEnabled_NotificationOKButton() throws Exception {
try{
NotificationOKButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!NotificationOKButton.isEnabled()) {
throw new Exception("NotificationOKButton is not Enabled");
}
return NotificationOKButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NotificationOKButton(){
try{
return waitForObject(this.PAGE, "NotificationOKButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "OIIDEnterPINPage [PatientOIIDTextBox]";
if (verifyPresent_PatientOIIDTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OIIDEnterPINPage [BelongsToMeButton]";
if (verifyPresent_BelongsToMeButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OIIDEnterPINPage [BelongsToDependantButton]";
if (verifyPresent_BelongsToDependantButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OIIDEnterPINPage [PINTextBox]";
if (verifyPresent_PINTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OIIDEnterPINPage [ForgotPINButton]";
if (verifyPresent_ForgotPINButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OIIDEnterPINPage [SubmitButton]";
if (verifyPresent_SubmitButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OIIDEnterPINPage [LearnMoreButton]";
if (verifyPresent_LearnMoreButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OIIDEnterPINPage [NotificationHeaderLabel]";
if (verifyPresent_NotificationHeaderLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "OIIDEnterPINPage [NotificationOKButton]";
if (verifyPresent_NotificationOKButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
