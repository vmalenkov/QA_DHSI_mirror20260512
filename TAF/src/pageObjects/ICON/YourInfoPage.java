package pageObjects.ICON;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;
import utility.Properties;
public class YourInfoPage extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='patient-first-name']")
private WebElement PatientFistNameTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='patient-last-name']")
private WebElement PatientLastNameTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='patient-dob']")
private WebElement PatientDOBTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='patient-sex-male']")
private WebElement PatientSexMaleButton;

@FindBy(how=How.XPATH, using=".//*[@id='patient-sex-female']")
private WebElement PatientSexFemaleButton;

@FindBy(how=How.XPATH, using=".//*[@id='patient-sex-other']")
private WebElement PatientSexOtherButton;

@FindBy(how=How.XPATH, using=".//*[@id='patient-oiid'][1]")
private WebElement PatientOIIDTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='submitter-email']")
private WebElement SubmitterEmailTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='submitter-email-confirm']")
private WebElement SubmitterEmailConfirmTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='pager-next-button'][./span='Address']")
private WebElement SaveYourInfoButton;

@FindBy(how=How.XPATH, using=".//*[@id='submitter-phone']")
private WebElement PhoneTextBox;

@FindBy(how=How.XPATH, using=".//datepicker/.//button")
private WebElement DatePickerButton;

@FindBy(how=How.XPATH, using=".//datepicker/.//button[.='Today']")
private WebElement DatePickerTodayButton;

@FindBy(how=How.XPATH, using=".//datepicker/.//button[.='2001']")
private WebElement DatePicker2001Button;

@FindBy(how=How.XPATH, using=".//datepicker/.//button[.='May']")
private WebElement DatePickerMayButton;

@FindBy(how=How.XPATH, using=".//datepicker/.//button[.='22']")
private WebElement DatePicker22Button;

@FindBy(how=How.XPATH, using=".//datepicker")
private WebElement DatePickerWebElement;

@FindBy(how=How.XPATH, using=".//*[@id='patient-dob-error']/div")
private WebElement PatientDOBInputErrorLabel;

@FindBy(how=How.XPATH, using=".//*[@id='patient-first-name-error']/div")
private WebElement PatientFirstNameInputErrorLabel;

@FindBy(how=How.XPATH, using=".//*[@id='patient-last-name-error']/div")
private WebElement PatientLastNameInputErrorLabel;

@FindBy(how=How.XPATH, using=".//*[@id='patient-sex-error']/div")
private WebElement PatientSexInputErrorLabel;

@FindBy(how=How.XPATH, using=".//*[@id='submitter-phone-error']/div")
private WebElement PatientPhoneInputErrorLabel;

@FindBy(how=How.XPATH, using=".//*[@id='submitter-first-name']")
private WebElement SubmitterFistNameTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='submitter-last-name']")
private WebElement SubmitterLastNameTextBox;

public void fill_PatientFistNameTextBox(String expectedValue, long millis) throws Exception {
PatientFistNameTextBox.clear();
if(expectedValue.trim().length()>0){
PatientFistNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PatientFistNameTextBox(){
PatientFistNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientFistNameTextBox(){
PatientFistNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PatientFistNameTextBox(){
try{
PatientFistNameTextBox.isDisplayed();
return PatientFistNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientFistNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PatientFistNameTextBox).perform();
PatientFistNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_PatientLastNameTextBox(String expectedValue, long millis) throws Exception {
PatientLastNameTextBox.clear();
if(expectedValue.trim().length()>0){
PatientLastNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PatientLastNameTextBox(){
PatientLastNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientLastNameTextBox(){
PatientLastNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PatientLastNameTextBox(){
try{
PatientLastNameTextBox.isDisplayed();
return PatientLastNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientLastNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PatientLastNameTextBox).perform();
PatientLastNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_PatientDOBTextBox(String expectedValue, long millis) throws Exception {
PatientDOBTextBox.clear();
if(expectedValue.trim().length()>0){
PatientDOBTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PatientDOBTextBox(){
PatientDOBTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientDOBTextBox(){
PatientDOBTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PatientDOBTextBox(){
try{
PatientDOBTextBox.isDisplayed();
return PatientDOBTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientDOBTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PatientDOBTextBox).perform();
PatientDOBTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientSexMaleButton(){
PatientSexMaleButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientSexMaleButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PatientSexMaleButton).click(PatientSexMaleButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientSexMaleButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PatientSexMaleButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PatientSexMaleButton(String attributeName, String expectedValue){
if(PatientSexMaleButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientSexMaleButton(){
try{
PatientSexMaleButton.isDisplayed();
return PatientSexMaleButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PatientSexFemaleButton(){
PatientSexFemaleButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientSexFemaleButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PatientSexFemaleButton).click(PatientSexFemaleButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientSexFemaleButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PatientSexFemaleButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PatientSexFemaleButton(String attributeName, String expectedValue){
if(PatientSexFemaleButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientSexFemaleButton(){
try{
PatientSexFemaleButton.isDisplayed();
return PatientSexFemaleButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PatientSexOtherButton(){
PatientSexOtherButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientSexOtherButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PatientSexOtherButton).click(PatientSexOtherButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientSexOtherButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PatientSexOtherButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PatientSexOtherButton(String attributeName, String expectedValue){
if(PatientSexOtherButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PatientSexOtherButton(){
try{
PatientSexOtherButton.isDisplayed();
return PatientSexOtherButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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
try{
PatientOIIDTextBox.isDisplayed();
return PatientOIIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientOIIDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PatientOIIDTextBox).perform();
PatientOIIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_SubmitterEmailTextBox(String expectedValue, long millis) throws Exception {
SubmitterEmailTextBox.clear();
if(expectedValue.trim().length()>0){
SubmitterEmailTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SubmitterEmailTextBox(){
SubmitterEmailTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitterEmailTextBox(){
SubmitterEmailTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_SubmitterEmailTextBox(){
try{
SubmitterEmailTextBox.isDisplayed();
return SubmitterEmailTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SubmitterEmailTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitterEmailTextBox).perform();
SubmitterEmailTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_SubmitterEmailConfirmTextBox(String expectedValue, long millis) throws Exception {
SubmitterEmailConfirmTextBox.clear();
if(expectedValue.trim().length()>0){
SubmitterEmailConfirmTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SubmitterEmailConfirmTextBox(){
SubmitterEmailConfirmTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitterEmailConfirmTextBox(){
SubmitterEmailConfirmTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_SubmitterEmailConfirmTextBox(){
try{
SubmitterEmailConfirmTextBox.isDisplayed();
return SubmitterEmailConfirmTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SubmitterEmailConfirmTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitterEmailConfirmTextBox).perform();
SubmitterEmailConfirmTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveYourInfoButton(){
SaveYourInfoButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveYourInfoButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveYourInfoButton).click(SaveYourInfoButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveYourInfoButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveYourInfoButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveYourInfoButton(String attributeName, String expectedValue){
if(SaveYourInfoButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveYourInfoButton(){
try{
SaveYourInfoButton.isDisplayed();
return SaveYourInfoButton;
}catch (org.openqa.selenium.NoSuchElementException e){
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

public  void clear_PhoneTextBox(){
PhoneTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PhoneTextBox(){
PhoneTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PhoneTextBox(){
try{
PhoneTextBox.isDisplayed();
return PhoneTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PhoneTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PhoneTextBox).perform();
PhoneTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DatePickerButton(){
DatePickerButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DatePickerButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DatePickerButton).click(DatePickerButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DatePickerButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DatePickerButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DatePickerButton(String attributeName, String expectedValue){
if(DatePickerButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DatePickerButton(){
try{
DatePickerButton.isDisplayed();
return DatePickerButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DatePickerTodayButton(){
DatePickerTodayButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DatePickerTodayButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DatePickerTodayButton).click(DatePickerTodayButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DatePickerTodayButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DatePickerTodayButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DatePickerTodayButton(String attributeName, String expectedValue){
if(DatePickerTodayButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DatePickerTodayButton(){
try{
DatePickerTodayButton.isDisplayed();
return DatePickerTodayButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DatePicker2001Button(){
DatePicker2001Button.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DatePicker2001Button_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DatePicker2001Button).click(DatePicker2001Button).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DatePicker2001Button_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DatePicker2001Button);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DatePicker2001Button(String attributeName, String expectedValue){
if(DatePicker2001Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DatePicker2001Button(){
try{
DatePicker2001Button.isDisplayed();
return DatePicker2001Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DatePickerMayButton(){
DatePickerMayButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DatePickerMayButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DatePickerMayButton).click(DatePickerMayButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DatePickerMayButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DatePickerMayButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DatePickerMayButton(String attributeName, String expectedValue){
if(DatePickerMayButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DatePickerMayButton(){
try{
DatePickerMayButton.isDisplayed();
return DatePickerMayButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DatePicker22Button(){
DatePicker22Button.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DatePicker22Button_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(DatePicker22Button).click(DatePicker22Button).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_DatePicker22Button_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DatePicker22Button);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_DatePicker22Button(String attributeName, String expectedValue){
if(DatePicker22Button.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DatePicker22Button(){
try{
DatePicker22Button.isDisplayed();
return DatePicker22Button;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_DatePickerWebElement(){
DatePickerWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_DatePickerWebElement(){
try{
DatePickerWebElement.isDisplayed();
return DatePickerWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PatientDOBInputErrorLabel(){
PatientDOBInputErrorLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientDOBInputErrorLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PatientDOBInputErrorLabel).click(PatientDOBInputErrorLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientDOBInputErrorLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PatientDOBInputErrorLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PatientDOBInputErrorLabel(){
try{
PatientDOBInputErrorLabel.isDisplayed();
return PatientDOBInputErrorLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientDOBInputErrorLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PatientDOBInputErrorLabel).perform();
PatientDOBInputErrorLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientFirstNameInputErrorLabel(){
PatientFirstNameInputErrorLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientFirstNameInputErrorLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PatientFirstNameInputErrorLabel).click(PatientFirstNameInputErrorLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientFirstNameInputErrorLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PatientFirstNameInputErrorLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PatientFirstNameInputErrorLabel(){
try{
PatientFirstNameInputErrorLabel.isDisplayed();
return PatientFirstNameInputErrorLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientFirstNameInputErrorLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PatientFirstNameInputErrorLabel).perform();
PatientFirstNameInputErrorLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientLastNameInputErrorLabel(){
PatientLastNameInputErrorLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientLastNameInputErrorLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PatientLastNameInputErrorLabel).click(PatientLastNameInputErrorLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientLastNameInputErrorLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PatientLastNameInputErrorLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PatientLastNameInputErrorLabel(){
try{
PatientLastNameInputErrorLabel.isDisplayed();
return PatientLastNameInputErrorLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientLastNameInputErrorLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PatientLastNameInputErrorLabel).perform();
PatientLastNameInputErrorLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientSexInputErrorLabel(){
PatientSexInputErrorLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientSexInputErrorLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PatientSexInputErrorLabel).click(PatientSexInputErrorLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientSexInputErrorLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PatientSexInputErrorLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PatientSexInputErrorLabel(){
try{
PatientSexInputErrorLabel.isDisplayed();
return PatientSexInputErrorLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientSexInputErrorLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PatientSexInputErrorLabel).perform();
PatientSexInputErrorLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientPhoneInputErrorLabel(){
PatientPhoneInputErrorLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientPhoneInputErrorLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PatientPhoneInputErrorLabel).click(PatientPhoneInputErrorLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_PatientPhoneInputErrorLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PatientPhoneInputErrorLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_PatientPhoneInputErrorLabel(){
try{
PatientPhoneInputErrorLabel.isDisplayed();
return PatientPhoneInputErrorLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PatientPhoneInputErrorLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(PatientPhoneInputErrorLabel).perform();
PatientPhoneInputErrorLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_SubmitterFistNameTextBox(String expectedValue, long millis) throws Exception {
SubmitterFistNameTextBox.clear();
if(expectedValue.trim().length()>0){
SubmitterFistNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SubmitterFistNameTextBox(){
SubmitterFistNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitterFistNameTextBox(){
SubmitterFistNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_SubmitterFistNameTextBox(){
try{
SubmitterFistNameTextBox.isDisplayed();
return SubmitterFistNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SubmitterFistNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitterFistNameTextBox).perform();
SubmitterFistNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_SubmitterLastNameTextBox(String expectedValue, long millis) throws Exception {
SubmitterLastNameTextBox.clear();
if(expectedValue.trim().length()>0){
SubmitterLastNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SubmitterLastNameTextBox(){
SubmitterLastNameTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SubmitterLastNameTextBox(){
SubmitterLastNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_SubmitterLastNameTextBox(){
try{
SubmitterLastNameTextBox.isDisplayed();
return SubmitterLastNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SubmitterLastNameTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SubmitterLastNameTextBox).perform();
SubmitterLastNameTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

}
