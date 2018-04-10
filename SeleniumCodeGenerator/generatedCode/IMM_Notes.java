package pageObjects.Panorama;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;
import utility.Properties;
public class IMM_Notes extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='pageTitle']")
private WebElement NotesLabel;
private String defaultvalue_NotesLabel = "Clinical Notes";
public String defaultvalue_NotesLabel (){
return defaultvalue_NotesLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='pageForm:noteContentCollapsableSection:authorButtonIdCompact']")
private WebElement AuthorNoteButton;

@FindBy(how=How.XPATH, using=".//*[@id='pageTitle']")
private WebElement AuthorNoteLabel;
private String defaultvalue_AuthorNoteLabel = "Author Note";
public String defaultvalue_AuthorNoteLabel (){
return defaultvalue_AuthorNoteLabel;
}


@FindBy(how=How.XPATH, using=".//*[@id='pageForm:subject']")
private WebElement SubjectTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='pageForm_richTextEditor']")
private WebElement NoteTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='pageForm:validateButton']")
private WebElement NoteCompleteButton;

@FindBy(how=How.XPATH, using=".//*[@id='pageForm:messages1']/tbody/tr/td")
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
try{
NotesLabel.isDisplayed();
return NotesLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
AuthorNoteButton.isDisplayed();
return AuthorNoteButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
AuthorNoteLabel.isDisplayed();
return AuthorNoteLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
SubjectTextBox.isDisplayed();
return SubjectTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
NoteTextBox.isDisplayed();
return NoteTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
NoteCompleteButton.isDisplayed();
return NoteCompleteButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
NoteSavedLabel.isDisplayed();
return NoteSavedLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NoteSavedLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(NoteSavedLabel).perform();
NoteSavedLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

}
