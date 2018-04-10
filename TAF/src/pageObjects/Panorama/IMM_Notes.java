package pageObjects.Panorama;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import selenium_custom.support.pagefactory.FileBasedElementLocatorFactory;
import selenium_custom.support.pagefactory.SearchWith;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.PageFactory;
import utility.Properties;
import utility.ObjectRepository;

public class IMM_Notes extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.IMM_Notes";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = IMM_Notes.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NotesLabel")
private WebElement NotesLabel;
private String defaultvalue_NotesLabel = "Clinical Notes";
public String defaultvalue_NotesLabel (){
return defaultvalue_NotesLabel;
}


@SearchWith (inPage = IMM_Notes.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AuthorNoteButton")
private WebElement AuthorNoteButton;

@SearchWith (inPage = IMM_Notes.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AuthorNoteLabel")
private WebElement AuthorNoteLabel;
private String defaultvalue_AuthorNoteLabel = "Author Note";
public String defaultvalue_AuthorNoteLabel (){
return defaultvalue_AuthorNoteLabel;
}


@SearchWith (inPage = IMM_Notes.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubjectTextBox")
private WebElement SubjectTextBox;

@SearchWith (inPage = IMM_Notes.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NoteTextBox")
private WebElement NoteTextBox;

@SearchWith (inPage = IMM_Notes.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NoteCompleteButton")
private WebElement NoteCompleteButton;

@SearchWith (inPage = IMM_Notes.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NoteSavedLabel")
private WebElement NoteSavedLabel;
private String defaultvalue_NoteSavedLabel = "The note was successfully saved.";
public String defaultvalue_NoteSavedLabel (){
return defaultvalue_NoteSavedLabel;
}


public void click_NotesLabel(){
NotesLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NotesLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(NotesLabel).click(NotesLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NotesLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NotesLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_NotesLabel(){
return NotesLabel.getText();
}

public void assertText_NotesLabel(String expectedValue){
Assert.assertEquals(expectedValue, NotesLabel.getText());
}

public boolean verifyText_NotesLabel(String expectedValue){
if(NotesLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NotesLabel(String attributeName, String expectedValue){
if(NotesLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NotesLabel(){
if (getElement_NotesLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "NotesLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_NotesLabel()==null) return null;
}
NotesLabel.isDisplayed();
return NotesLabel;
}

public WebElement verifyEnabled_NotesLabel() throws Exception {
try{
NotesLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!NotesLabel.isEnabled()) {
throw new Exception("NotesLabel is not Enabled");
}
return NotesLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NotesLabel(){
try{
return waitForObject(this.PAGE, "NotesLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NotesLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(NotesLabel).perform();
NotesLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AuthorNoteButton(){
AuthorNoteButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AuthorNoteButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AuthorNoteButton).click(AuthorNoteButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AuthorNoteButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AuthorNoteButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AuthorNoteButton(String attributeName, String expectedValue){
if(AuthorNoteButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AuthorNoteButton(){
if (getElement_AuthorNoteButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AuthorNoteButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AuthorNoteButton()==null) return null;
}
AuthorNoteButton.isDisplayed();
return AuthorNoteButton;
}

public WebElement verifyEnabled_AuthorNoteButton() throws Exception {
try{
AuthorNoteButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AuthorNoteButton.isEnabled()) {
throw new Exception("AuthorNoteButton is not Enabled");
}
return AuthorNoteButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AuthorNoteButton(){
try{
return waitForObject(this.PAGE, "AuthorNoteButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AuthorNoteLabel(){
AuthorNoteLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AuthorNoteLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AuthorNoteLabel).click(AuthorNoteLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AuthorNoteLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AuthorNoteLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_AuthorNoteLabel(){
return AuthorNoteLabel.getText();
}

public void assertText_AuthorNoteLabel(String expectedValue){
Assert.assertEquals(expectedValue, AuthorNoteLabel.getText());
}

public boolean verifyText_AuthorNoteLabel(String expectedValue){
if(AuthorNoteLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AuthorNoteLabel(String attributeName, String expectedValue){
if(AuthorNoteLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AuthorNoteLabel(){
if (getElement_AuthorNoteLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "AuthorNoteLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_AuthorNoteLabel()==null) return null;
}
AuthorNoteLabel.isDisplayed();
return AuthorNoteLabel;
}

public WebElement verifyEnabled_AuthorNoteLabel() throws Exception {
try{
AuthorNoteLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!AuthorNoteLabel.isEnabled()) {
throw new Exception("AuthorNoteLabel is not Enabled");
}
return AuthorNoteLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AuthorNoteLabel(){
try{
return waitForObject(this.PAGE, "AuthorNoteLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AuthorNoteLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AuthorNoteLabel).perform();
AuthorNoteLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_SubjectTextBox(String expectedValue, long millis) throws Exception {
SubjectTextBox.clear();
if(expectedValue.trim().length()>0){
SubjectTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SubjectTextBox(){
SubjectTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubjectTextBox(){
SubjectTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SubjectTextBox(){
return SubjectTextBox.getAttribute("value");
}

public void assertText_SubjectTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SubjectTextBox.getText());
}

public boolean verifyText_SubjectTextBox(String expectedValue){
if(SubjectTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SubjectTextBox(String attributeName, String expectedValue){
if(SubjectTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubjectTextBox(){
if (getElement_SubjectTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "SubjectTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_SubjectTextBox()==null) return null;
}
SubjectTextBox.isDisplayed();
return SubjectTextBox;
}

public WebElement verifyEnabled_SubjectTextBox() throws Exception {
try{
SubjectTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!SubjectTextBox.isEnabled()) {
throw new Exception("SubjectTextBox is not Enabled");
}
return SubjectTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubjectTextBox(){
try{
return waitForObject(this.PAGE, "SubjectTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SubjectTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SubjectTextBox).perform();
SubjectTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_NoteTextBox(String expectedValue, long millis) throws Exception {
NoteTextBox.clear();
if(expectedValue.trim().length()>0){
NoteTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_NoteTextBox(){
NoteTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NoteTextBox(){
NoteTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_NoteTextBox(){
return NoteTextBox.getAttribute("value");
}

public void assertText_NoteTextBox(String expectedValue){
Assert.assertEquals(expectedValue, NoteTextBox.getText());
}

public boolean verifyText_NoteTextBox(String expectedValue){
if(NoteTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NoteTextBox(String attributeName, String expectedValue){
if(NoteTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NoteTextBox(){
if (getElement_NoteTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "NoteTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_NoteTextBox()==null) return null;
}
NoteTextBox.isDisplayed();
return NoteTextBox;
}

public WebElement verifyEnabled_NoteTextBox() throws Exception {
try{
NoteTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!NoteTextBox.isEnabled()) {
throw new Exception("NoteTextBox is not Enabled");
}
return NoteTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NoteTextBox(){
try{
return waitForObject(this.PAGE, "NoteTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NoteTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(NoteTextBox).perform();
NoteTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NoteCompleteButton(){
NoteCompleteButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NoteCompleteButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(NoteCompleteButton).click(NoteCompleteButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NoteCompleteButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NoteCompleteButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_NoteCompleteButton(String attributeName, String expectedValue){
if(NoteCompleteButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NoteCompleteButton(){
if (getElement_NoteCompleteButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "NoteCompleteButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_NoteCompleteButton()==null) return null;
}
NoteCompleteButton.isDisplayed();
return NoteCompleteButton;
}

public WebElement verifyEnabled_NoteCompleteButton() throws Exception {
try{
NoteCompleteButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!NoteCompleteButton.isEnabled()) {
throw new Exception("NoteCompleteButton is not Enabled");
}
return NoteCompleteButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NoteCompleteButton(){
try{
return waitForObject(this.PAGE, "NoteCompleteButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_NoteSavedLabel(){
NoteSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NoteSavedLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(NoteSavedLabel).click(NoteSavedLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_NoteSavedLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NoteSavedLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_NoteSavedLabel(){
return NoteSavedLabel.getText();
}

public void assertText_NoteSavedLabel(String expectedValue){
Assert.assertEquals(expectedValue, NoteSavedLabel.getText());
}

public boolean verifyText_NoteSavedLabel(String expectedValue){
if(NoteSavedLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NoteSavedLabel(String attributeName, String expectedValue){
if(NoteSavedLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NoteSavedLabel(){
if (getElement_NoteSavedLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "NoteSavedLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_NoteSavedLabel()==null) return null;
}
NoteSavedLabel.isDisplayed();
return NoteSavedLabel;
}

public WebElement verifyEnabled_NoteSavedLabel() throws Exception {
try{
NoteSavedLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!NoteSavedLabel.isEnabled()) {
throw new Exception("NoteSavedLabel is not Enabled");
}
return NoteSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NoteSavedLabel(){
try{
return waitForObject(this.PAGE, "NoteSavedLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NoteSavedLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(NoteSavedLabel).perform();
NoteSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "IMM_Notes [NotesLabel]";
if (verifyPresent_NotesLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Notes [AuthorNoteButton]";
if (verifyPresent_AuthorNoteButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Notes [AuthorNoteLabel]";
if (verifyPresent_AuthorNoteLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Notes [SubjectTextBox]";
if (verifyPresent_SubjectTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Notes [NoteTextBox]";
if (verifyPresent_NoteTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Notes [NoteCompleteButton]";
if (verifyPresent_NoteCompleteButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Notes [NoteSavedLabel]";
if (verifyPresent_NoteSavedLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
