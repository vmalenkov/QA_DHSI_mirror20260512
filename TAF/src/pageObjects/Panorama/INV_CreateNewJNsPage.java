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
public class INV_CreateNewJNsPage extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='pageTitle'][contains(., 'Create JN')]")
private WebElement PageTitleLabel;

@FindBy(how=How.XPATH, using=".//*[@id='pageForm:buttonPostJN1']")
private WebElement PostJN1Button;

@FindBy(how=How.XPATH, using=".//*[@id='pageForm:buttonSaveAsDraft1']")
private WebElement SaveAsDraft1Button;

@FindBy(how=How.XPATH, using=".//*[@id='pageForm:buttonCancel1']")
private WebElement Cancel1Button;

@FindBy(how=How.XPATH, using=".//*[@id='pageForm']/table[3]/tbody/tr/th[text()='*Reporting Source - FROM']")
private WebElement ReportingSourceLabel;

@FindBy(how=How.XPATH, using=".//*[@id='pageForm:reportingSourceSubview:reportingSourceContactPerson']")
private WebElement ContactPersonTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='pageForm:reportingSourceSubview:reportingSourceEmail']")
private WebElement SourceEmailTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='pageForm:reportingSourceSubview:reportingSourcePhone_area']")
private WebElement SourcePhone_areaTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='pageForm:reportingSourceSubview:reportingSourcePhone_local1']")
private WebElement SourcePhone_local1TextBox;

@FindBy(how=How.XPATH, using=".//*[@id='pageForm:reportingSourceSubview:reportingSourcePhone_local2']")
private WebElement SourcePhone_local2TextBox;

@FindBy(how=How.XPATH, using=".//*[@id='pageForm']/table[4]/tbody/tr/th[text()='*Sensitivity and Priority']")
private WebElement SensitivityPriorityLabel;

@FindBy(how=How.XPATH, using=".//*[@id='pageForm:recipientsSubview:ajaxCollapsableSection']/table[1]/tbody/tr/th[contains(.,'*Recipients - TO')]")
private WebElement RecipientsTOLabel;

@FindBy(how=How.XPATH, using=".//*[@id='pageForm']/table[5]/tbody/tr/th[contains(.,'*Jurisdiction Notification Details')]")
private WebElement JrNotificationDetailsLabel;

@FindBy(how=How.XPATH, using=".//*[@id='pageForm:buttonPostJN2']")
private WebElement PostJN2Button;

@FindBy(how=How.XPATH, using=".//*[@id='pageForm:buttonSaveAsDraft2']")
private WebElement SaveAsDraft2Button;

@FindBy(how=How.XPATH, using=".//*[@id='pageForm:buttonCancel2']")
private WebElement Cancel2Button;

public void click_PageTitleLabel(){
PageTitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).click(PageTitleLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PageTitleLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PageTitleLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_PageTitleLabel(){
return PageTitleLabel.getText();
}

public void assertText_PageTitleLabel(String expectedValue){
Assert.assertEquals(expectedValue, PageTitleLabel.getText());
}

public boolean verifyText_PageTitleLabel(String expectedValue){
if(PageTitleLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PageTitleLabel(String attributeName, String expectedValue){
if(PageTitleLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PageTitleLabel(){
try{
PageTitleLabel.isDisplayed();
return PageTitleLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PageTitleLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PageTitleLabel).perform();
PageTitleLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PostJN1Button(){
PostJN1Button.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PostJN1Button_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PostJN1Button).click(PostJN1Button).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PostJN1Button_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PostJN1Button);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PostJN1Button(String attributeName, String expectedValue){
if(PostJN1Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PostJN1Button(){
try{
PostJN1Button.isDisplayed();
return PostJN1Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveAsDraft1Button(){
SaveAsDraft1Button.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveAsDraft1Button_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveAsDraft1Button).click(SaveAsDraft1Button).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveAsDraft1Button_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveAsDraft1Button);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveAsDraft1Button(String attributeName, String expectedValue){
if(SaveAsDraft1Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveAsDraft1Button(){
try{
SaveAsDraft1Button.isDisplayed();
return SaveAsDraft1Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_Cancel1Button(){
Cancel1Button.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Cancel1Button_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Cancel1Button).click(Cancel1Button).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Cancel1Button_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Cancel1Button);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_Cancel1Button(String attributeName, String expectedValue){
if(Cancel1Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Cancel1Button(){
try{
Cancel1Button.isDisplayed();
return Cancel1Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReportingSourceLabel(){
ReportingSourceLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReportingSourceLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReportingSourceLabel).click(ReportingSourceLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReportingSourceLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReportingSourceLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ReportingSourceLabel(){
return ReportingSourceLabel.getText();
}

public void assertText_ReportingSourceLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReportingSourceLabel.getText());
}

public boolean verifyText_ReportingSourceLabel(String expectedValue){
if(ReportingSourceLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReportingSourceLabel(String attributeName, String expectedValue){
if(ReportingSourceLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportingSourceLabel(){
try{
ReportingSourceLabel.isDisplayed();
return ReportingSourceLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReportingSourceLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReportingSourceLabel).perform();
ReportingSourceLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_ContactPersonTextBox(String expectedValue, long millis) throws Exception {
ContactPersonTextBox.clear();
if(expectedValue.trim().length()>0){
ContactPersonTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ContactPersonTextBox(){
ContactPersonTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ContactPersonTextBox(){
ContactPersonTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ContactPersonTextBox(){
return ContactPersonTextBox.getAttribute("value");
}

public void assertText_ContactPersonTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ContactPersonTextBox.getText());
}

public boolean verifyText_ContactPersonTextBox(String expectedValue){
if(ContactPersonTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContactPersonTextBox(String attributeName, String expectedValue){
if(ContactPersonTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContactPersonTextBox(){
try{
ContactPersonTextBox.isDisplayed();
return ContactPersonTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContactPersonTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ContactPersonTextBox).perform();
ContactPersonTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_SourceEmailTextBox(String expectedValue, long millis) throws Exception {
SourceEmailTextBox.clear();
if(expectedValue.trim().length()>0){
SourceEmailTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SourceEmailTextBox(){
SourceEmailTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SourceEmailTextBox(){
SourceEmailTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SourceEmailTextBox(){
return SourceEmailTextBox.getAttribute("value");
}

public void assertText_SourceEmailTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SourceEmailTextBox.getText());
}

public boolean verifyText_SourceEmailTextBox(String expectedValue){
if(SourceEmailTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SourceEmailTextBox(String attributeName, String expectedValue){
if(SourceEmailTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SourceEmailTextBox(){
try{
SourceEmailTextBox.isDisplayed();
return SourceEmailTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SourceEmailTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SourceEmailTextBox).perform();
SourceEmailTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_SourcePhone_areaTextBox(String expectedValue, long millis) throws Exception {
SourcePhone_areaTextBox.clear();
if(expectedValue.trim().length()>0){
SourcePhone_areaTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SourcePhone_areaTextBox(){
SourcePhone_areaTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SourcePhone_areaTextBox(){
SourcePhone_areaTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SourcePhone_areaTextBox(){
return SourcePhone_areaTextBox.getAttribute("value");
}

public void assertText_SourcePhone_areaTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SourcePhone_areaTextBox.getText());
}

public boolean verifyText_SourcePhone_areaTextBox(String expectedValue){
if(SourcePhone_areaTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SourcePhone_areaTextBox(String attributeName, String expectedValue){
if(SourcePhone_areaTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SourcePhone_areaTextBox(){
try{
SourcePhone_areaTextBox.isDisplayed();
return SourcePhone_areaTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SourcePhone_areaTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SourcePhone_areaTextBox).perform();
SourcePhone_areaTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_SourcePhone_local1TextBox(String expectedValue, long millis) throws Exception {
SourcePhone_local1TextBox.clear();
if(expectedValue.trim().length()>0){
SourcePhone_local1TextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SourcePhone_local1TextBox(){
SourcePhone_local1TextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SourcePhone_local1TextBox(){
SourcePhone_local1TextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SourcePhone_local1TextBox(){
return SourcePhone_local1TextBox.getAttribute("value");
}

public void assertText_SourcePhone_local1TextBox(String expectedValue){
Assert.assertEquals(expectedValue, SourcePhone_local1TextBox.getText());
}

public boolean verifyText_SourcePhone_local1TextBox(String expectedValue){
if(SourcePhone_local1TextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SourcePhone_local1TextBox(String attributeName, String expectedValue){
if(SourcePhone_local1TextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SourcePhone_local1TextBox(){
try{
SourcePhone_local1TextBox.isDisplayed();
return SourcePhone_local1TextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SourcePhone_local1TextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SourcePhone_local1TextBox).perform();
SourcePhone_local1TextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_SourcePhone_local2TextBox(String expectedValue, long millis) throws Exception {
SourcePhone_local2TextBox.clear();
if(expectedValue.trim().length()>0){
SourcePhone_local2TextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SourcePhone_local2TextBox(){
SourcePhone_local2TextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SourcePhone_local2TextBox(){
SourcePhone_local2TextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SourcePhone_local2TextBox(){
return SourcePhone_local2TextBox.getAttribute("value");
}

public void assertText_SourcePhone_local2TextBox(String expectedValue){
Assert.assertEquals(expectedValue, SourcePhone_local2TextBox.getText());
}

public boolean verifyText_SourcePhone_local2TextBox(String expectedValue){
if(SourcePhone_local2TextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SourcePhone_local2TextBox(String attributeName, String expectedValue){
if(SourcePhone_local2TextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SourcePhone_local2TextBox(){
try{
SourcePhone_local2TextBox.isDisplayed();
return SourcePhone_local2TextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SourcePhone_local2TextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SourcePhone_local2TextBox).perform();
SourcePhone_local2TextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SensitivityPriorityLabel(){
SensitivityPriorityLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SensitivityPriorityLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SensitivityPriorityLabel).click(SensitivityPriorityLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SensitivityPriorityLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SensitivityPriorityLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_SensitivityPriorityLabel(){
return SensitivityPriorityLabel.getText();
}

public void assertText_SensitivityPriorityLabel(String expectedValue){
Assert.assertEquals(expectedValue, SensitivityPriorityLabel.getText());
}

public boolean verifyText_SensitivityPriorityLabel(String expectedValue){
if(SensitivityPriorityLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SensitivityPriorityLabel(String attributeName, String expectedValue){
if(SensitivityPriorityLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SensitivityPriorityLabel(){
try{
SensitivityPriorityLabel.isDisplayed();
return SensitivityPriorityLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SensitivityPriorityLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SensitivityPriorityLabel).perform();
SensitivityPriorityLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RecipientsTOLabel(){
RecipientsTOLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RecipientsTOLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RecipientsTOLabel).click(RecipientsTOLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RecipientsTOLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RecipientsTOLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_RecipientsTOLabel(){
return RecipientsTOLabel.getText();
}

public void assertText_RecipientsTOLabel(String expectedValue){
Assert.assertEquals(expectedValue, RecipientsTOLabel.getText());
}

public boolean verifyText_RecipientsTOLabel(String expectedValue){
if(RecipientsTOLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RecipientsTOLabel(String attributeName, String expectedValue){
if(RecipientsTOLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RecipientsTOLabel(){
try{
RecipientsTOLabel.isDisplayed();
return RecipientsTOLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RecipientsTOLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RecipientsTOLabel).perform();
RecipientsTOLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_JrNotificationDetailsLabel(){
JrNotificationDetailsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_JrNotificationDetailsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(JrNotificationDetailsLabel).click(JrNotificationDetailsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_JrNotificationDetailsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", JrNotificationDetailsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_JrNotificationDetailsLabel(){
return JrNotificationDetailsLabel.getText();
}

public void assertText_JrNotificationDetailsLabel(String expectedValue){
Assert.assertEquals(expectedValue, JrNotificationDetailsLabel.getText());
}

public boolean verifyText_JrNotificationDetailsLabel(String expectedValue){
if(JrNotificationDetailsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_JrNotificationDetailsLabel(String attributeName, String expectedValue){
if(JrNotificationDetailsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_JrNotificationDetailsLabel(){
try{
JrNotificationDetailsLabel.isDisplayed();
return JrNotificationDetailsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_JrNotificationDetailsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(JrNotificationDetailsLabel).perform();
JrNotificationDetailsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PostJN2Button(){
PostJN2Button.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PostJN2Button_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PostJN2Button).click(PostJN2Button).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PostJN2Button_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PostJN2Button);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PostJN2Button(String attributeName, String expectedValue){
if(PostJN2Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PostJN2Button(){
try{
PostJN2Button.isDisplayed();
return PostJN2Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SaveAsDraft2Button(){
SaveAsDraft2Button.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveAsDraft2Button_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveAsDraft2Button).click(SaveAsDraft2Button).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveAsDraft2Button_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveAsDraft2Button);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveAsDraft2Button(String attributeName, String expectedValue){
if(SaveAsDraft2Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveAsDraft2Button(){
try{
SaveAsDraft2Button.isDisplayed();
return SaveAsDraft2Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_Cancel2Button(){
Cancel2Button.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Cancel2Button_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(Cancel2Button).click(Cancel2Button).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_Cancel2Button_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", Cancel2Button);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_Cancel2Button(String attributeName, String expectedValue){
if(Cancel2Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_Cancel2Button(){
try{
Cancel2Button.isDisplayed();
return Cancel2Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

}
