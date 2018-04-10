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
public class ImmunizationsPage extends  pageObjects.BasePage {

@FindBy(how=How.XPATH, using=".//*[@id='immunizations-first-no-button']")
private WebElement ReceivedLetterNoRadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='immunizations-first-yes-button']")
private WebElement ReceivedLetterYesRadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='immunizations-second-yes-button']")
private WebElement OntarioImmsYesRadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='immunizations-second-no-button']")
private WebElement OntarioImmsNoRadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='immunizations-second-unsure-button']")
private WebElement OntarioImmsUnsureRadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='immunizations-fourth-groupbydate-button']")
private WebElement GroupedByDateYellowCardRadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='immunizations-fourth-groupbyimm-button']")
private WebElement GroupedByImmunizationRadioButton;

@FindBy(how=How.XPATH, using=".//*[@id='immunizations-add']")
private WebElement AddDateImmButton;

@FindBy(how=How.XPATH, using=".//*[@id='immunizations-date-input']")
private WebElement ImmunizationDateTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='is-date-approximate']")
private WebElement IsDateApproximateCheckBox;

@FindBy(how=How.XPATH, using=".//span [@class='fa fa-1x fa-toggle-off text-muted']")
private WebElement IsDateApproximateButton;

@FindBy(how=How.XPATH, using=".//*[@id='immunizations-immunization-input']")
private WebElement ImmunizationTextBox;

@FindBy(how=How.XPATH, using=".//*[@id='immunizations-save']")
private WebElement ImmunizationSaveButton;

@FindBy(how=How.XPATH, using=".//*[@id='immunizations-date-input-error']/div")
private WebElement ImmunizationDateInputErrorLabel;

@FindBy(how=How.XPATH, using=".//*[@id='immunization-error']")
private WebElement ImmunizationInputErrorLabel;

@FindBy(how=How.XPATH, using=".//div [@class='modal-dialog modal-lg']")
private WebElement ImmunizationInputModalDialogWebElement;

@FindBy(how=How.XPATH, using=".//ul [@class='dropdown-menu ng-isolate-scope']")
private WebElement ImmunizationsDropDown;

@FindBy(how=How.XPATH, using=".//datepicker/.//button")
private WebElement DatePickerButton;

@FindBy(how=How.XPATH, using=".//datepicker/.//button[.='Today']")
private WebElement DatePickerTodayButton;

@FindBy(how=How.XPATH, using=".//*[@id='pager-next-button'][./span='Documents']")
private WebElement SaveAndProceedToDocumentsButton;

@FindBy(how=How.XPATH, using=".//datepicker")
private WebElement DatePickerWebElement;

public boolean verifyAttribute_ReceivedLetterNoRadioButton(String attributeName, String expectedValue){
if(ReceivedLetterNoRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReceivedLetterNoRadioButton(){
try{
ReceivedLetterNoRadioButton.isDisplayed();
return ReceivedLetterNoRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReceivedLetterNoRadioButton(){
if(!ReceivedLetterNoRadioButton.isSelected()){
ReceivedLetterNoRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ReceivedLetterNoRadioButton(){
return ReceivedLetterNoRadioButton.isSelected();
}

public boolean verifyAttribute_ReceivedLetterYesRadioButton(String attributeName, String expectedValue){
if(ReceivedLetterYesRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReceivedLetterYesRadioButton(){
try{
ReceivedLetterYesRadioButton.isDisplayed();
return ReceivedLetterYesRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ReceivedLetterYesRadioButton(){
if(!ReceivedLetterYesRadioButton.isSelected()){
ReceivedLetterYesRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ReceivedLetterYesRadioButton(){
return ReceivedLetterYesRadioButton.isSelected();
}

public boolean verifyAttribute_OntarioImmsYesRadioButton(String attributeName, String expectedValue){
if(OntarioImmsYesRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OntarioImmsYesRadioButton(){
try{
OntarioImmsYesRadioButton.isDisplayed();
return OntarioImmsYesRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_OntarioImmsYesRadioButton(){
if(!OntarioImmsYesRadioButton.isSelected()){
OntarioImmsYesRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_OntarioImmsYesRadioButton(){
return OntarioImmsYesRadioButton.isSelected();
}

public boolean verifyAttribute_OntarioImmsNoRadioButton(String attributeName, String expectedValue){
if(OntarioImmsNoRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OntarioImmsNoRadioButton(){
try{
OntarioImmsNoRadioButton.isDisplayed();
return OntarioImmsNoRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_OntarioImmsNoRadioButton(){
if(!OntarioImmsNoRadioButton.isSelected()){
OntarioImmsNoRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_OntarioImmsNoRadioButton(){
return OntarioImmsNoRadioButton.isSelected();
}

public boolean verifyAttribute_OntarioImmsUnsureRadioButton(String attributeName, String expectedValue){
if(OntarioImmsUnsureRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OntarioImmsUnsureRadioButton(){
try{
OntarioImmsUnsureRadioButton.isDisplayed();
return OntarioImmsUnsureRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_OntarioImmsUnsureRadioButton(){
if(!OntarioImmsUnsureRadioButton.isSelected()){
OntarioImmsUnsureRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_OntarioImmsUnsureRadioButton(){
return OntarioImmsUnsureRadioButton.isSelected();
}

public boolean verifyAttribute_GroupedByDateYellowCardRadioButton(String attributeName, String expectedValue){
if(GroupedByDateYellowCardRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GroupedByDateYellowCardRadioButton(){
try{
GroupedByDateYellowCardRadioButton.isDisplayed();
return GroupedByDateYellowCardRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_GroupedByDateYellowCardRadioButton(){
if(!GroupedByDateYellowCardRadioButton.isSelected()){
GroupedByDateYellowCardRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_GroupedByDateYellowCardRadioButton(){
return GroupedByDateYellowCardRadioButton.isSelected();
}

public boolean verifyAttribute_GroupedByImmunizationRadioButton(String attributeName, String expectedValue){
if(GroupedByImmunizationRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GroupedByImmunizationRadioButton(){
try{
GroupedByImmunizationRadioButton.isDisplayed();
return GroupedByImmunizationRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_GroupedByImmunizationRadioButton(){
if(!GroupedByImmunizationRadioButton.isSelected()){
GroupedByImmunizationRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_GroupedByImmunizationRadioButton(){
return GroupedByImmunizationRadioButton.isSelected();
}

public void click_AddDateImmButton(){
AddDateImmButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddDateImmButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(AddDateImmButton).click(AddDateImmButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_AddDateImmButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddDateImmButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddDateImmButton(String attributeName, String expectedValue){
if(AddDateImmButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddDateImmButton(){
try{
AddDateImmButton.isDisplayed();
return AddDateImmButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_ImmunizationDateTextBox(String expectedValue, long millis) throws Exception {
ImmunizationDateTextBox.clear();
if(expectedValue.trim().length()>0){
ImmunizationDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ImmunizationDateTextBox(){
ImmunizationDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationDateTextBox(){
ImmunizationDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationDateTextBox(){
return ImmunizationDateTextBox.getAttribute("value");
}

public void assertText_ImmunizationDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationDateTextBox.getText());
}

public boolean verifyText_ImmunizationDateTextBox(String expectedValue){
if(ImmunizationDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationDateTextBox(String attributeName, String expectedValue){
if(ImmunizationDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationDateTextBox(){
try{
ImmunizationDateTextBox.isDisplayed();
return ImmunizationDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationDateTextBox).perform();
ImmunizationDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_IsDateApproximateCheckBox(String attributeName, String expectedValue){
if(IsDateApproximateCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_IsDateApproximateCheckBox(){
try{
IsDateApproximateCheckBox.isDisplayed();
return IsDateApproximateCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_IsDateApproximateCheckBox(){
if(!IsDateApproximateCheckBox.isSelected()){
IsDateApproximateCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_IsDateApproximateCheckBox(){
if(IsDateApproximateCheckBox.isSelected()){
IsDateApproximateCheckBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_IsDateApproximateCheckBox(){
return IsDateApproximateCheckBox.isSelected();
}

public void click_IsDateApproximateButton(){
IsDateApproximateButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_IsDateApproximateButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(IsDateApproximateButton).click(IsDateApproximateButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_IsDateApproximateButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", IsDateApproximateButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_IsDateApproximateButton(String attributeName, String expectedValue){
if(IsDateApproximateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_IsDateApproximateButton(){
try{
IsDateApproximateButton.isDisplayed();
return IsDateApproximateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_ImmunizationTextBox(String expectedValue, long millis) throws Exception {
ImmunizationTextBox.clear();
if(expectedValue.trim().length()>0){
ImmunizationTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ImmunizationTextBox(){
ImmunizationTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationTextBox(){
ImmunizationTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationTextBox(){
return ImmunizationTextBox.getAttribute("value");
}

public void assertText_ImmunizationTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationTextBox.getText());
}

public boolean verifyText_ImmunizationTextBox(String expectedValue){
if(ImmunizationTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationTextBox(String attributeName, String expectedValue){
if(ImmunizationTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationTextBox(){
try{
ImmunizationTextBox.isDisplayed();
return ImmunizationTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationTextBox).perform();
ImmunizationTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationSaveButton(){
ImmunizationSaveButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationSaveButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationSaveButton).click(ImmunizationSaveButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationSaveButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationSaveButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ImmunizationSaveButton(String attributeName, String expectedValue){
if(ImmunizationSaveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationSaveButton(){
try{
ImmunizationSaveButton.isDisplayed();
return ImmunizationSaveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ImmunizationDateInputErrorLabel(){
ImmunizationDateInputErrorLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationDateInputErrorLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationDateInputErrorLabel).click(ImmunizationDateInputErrorLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationDateInputErrorLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationDateInputErrorLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationDateInputErrorLabel(){
return ImmunizationDateInputErrorLabel.getText();
}

public void assertText_ImmunizationDateInputErrorLabel(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationDateInputErrorLabel.getText());
}

public boolean verifyText_ImmunizationDateInputErrorLabel(String expectedValue){
if(ImmunizationDateInputErrorLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationDateInputErrorLabel(String attributeName, String expectedValue){
if(ImmunizationDateInputErrorLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationDateInputErrorLabel(){
try{
ImmunizationDateInputErrorLabel.isDisplayed();
return ImmunizationDateInputErrorLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationDateInputErrorLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationDateInputErrorLabel).perform();
ImmunizationDateInputErrorLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationInputErrorLabel(){
ImmunizationInputErrorLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationInputErrorLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationInputErrorLabel).click(ImmunizationInputErrorLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationInputErrorLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ImmunizationInputErrorLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationInputErrorLabel(){
return ImmunizationInputErrorLabel.getText();
}

public void assertText_ImmunizationInputErrorLabel(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationInputErrorLabel.getText());
}

public boolean verifyText_ImmunizationInputErrorLabel(String expectedValue){
if(ImmunizationInputErrorLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationInputErrorLabel(String attributeName, String expectedValue){
if(ImmunizationInputErrorLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationInputErrorLabel(){
try{
ImmunizationInputErrorLabel.isDisplayed();
return ImmunizationInputErrorLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ImmunizationInputErrorLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ImmunizationInputErrorLabel).perform();
ImmunizationInputErrorLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ImmunizationInputModalDialogWebElement(){
ImmunizationInputModalDialogWebElement.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getText_ImmunizationInputModalDialogWebElement(){
return ImmunizationInputModalDialogWebElement.getText();
}

public void assertText_ImmunizationInputModalDialogWebElement(String expectedValue){
Assert.assertEquals(expectedValue, ImmunizationInputModalDialogWebElement.getText());
}

public boolean verifyText_ImmunizationInputModalDialogWebElement(String expectedValue){
if(ImmunizationInputModalDialogWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ImmunizationInputModalDialogWebElement(String attributeName, String expectedValue){
if(ImmunizationInputModalDialogWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationInputModalDialogWebElement(){
try{
ImmunizationInputModalDialogWebElement.isDisplayed();
return ImmunizationInputModalDialogWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_ImmunizationsDropDown(String attributeName, String expectedValue){
if(ImmunizationsDropDown.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ImmunizationsDropDown(){
try{
ImmunizationsDropDown.isDisplayed();
return ImmunizationsDropDown;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ImmunizationsDropDown(String inputdata){
if(inputdata.trim().length()==0)return;
new Select (ImmunizationsDropDown).selectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void deSelect_ImmunizationsDropDown(String inputdata){
new Select (ImmunizationsDropDown).deselectByVisibleText(inputdata);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public String getSelectedText_ImmunizationsDropDown(){
return new Select (ImmunizationsDropDown).getFirstSelectedOption().getText();
}

public String getSelectedID_ImmunizationsDropDown(){
return new Select (ImmunizationsDropDown).getFirstSelectedOption().getAttribute("value");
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

public void click_SaveAndProceedToDocumentsButton(){
SaveAndProceedToDocumentsButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToDocumentsButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(SaveAndProceedToDocumentsButton).click(SaveAndProceedToDocumentsButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_SaveAndProceedToDocumentsButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SaveAndProceedToDocumentsButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SaveAndProceedToDocumentsButton(String attributeName, String expectedValue){
if(SaveAndProceedToDocumentsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SaveAndProceedToDocumentsButton(){
try{
SaveAndProceedToDocumentsButton.isDisplayed();
return SaveAndProceedToDocumentsButton;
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

}
